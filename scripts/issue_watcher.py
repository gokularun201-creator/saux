#!/usr/bin/env python3
"""Ordered GitHub issue watcher that dispatches issues one-by-one to Antigravity.

Polls a GitHub repository for open issues, selects ONLY the single lowest-numbered
open issue, and sends it to Antigravity via ConversationService/CreateConversation.
Waits until the active conversation becomes idle before dispatching the next issue
so issues are always processed sequentially in ascending order—never in bulk.
"""

from __future__ import annotations

import argparse
import json
import os
import subprocess
import sys
import time
import urllib.error
import urllib.request
from datetime import datetime, timezone
from pathlib import Path
from typing import Any


DEFAULT_REPO = "gokularun201-creator/saux"
DEFAULT_INTERVAL_SECONDS = 15
DEFAULT_MODEL = "flash"
STATE_FILE = Path(__file__).resolve().parent / ".issue_watcher_state.json"


def utc_now() -> str:
    return datetime.now(timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ")


def log(msg: str) -> None:
    print(f"[{utc_now()}] {msg}", flush=True)


def load_state(state_path: Path) -> dict[str, Any]:
    if not state_path.exists():
        return {
            "active_issue": None,
            "active_conversation_id": None,
            "dispatched_issues": {},
        }
    try:
        data = json.loads(state_path.read_text(encoding="utf-8"))
        if not isinstance(data, dict):
            raise ValueError("State root must be a JSON object")
        data.setdefault("active_issue", None)
        data.setdefault("active_conversation_id", None)
        data.setdefault("dispatched_issues", {})
        return data
    except Exception as exc:
        log(f"Warning: failed to read state file ({exc}); starting with clean state.")
        return {
            "active_issue": None,
            "active_conversation_id": None,
            "dispatched_issues": {},
        }


def save_state(state_path: Path, state: dict[str, Any]) -> None:
    state_path.parent.mkdir(parents=True, exist_ok=True)
    tmp_path = state_path.with_suffix(".tmp")
    tmp_path.write_text(json.dumps(state, indent=2) + "\n", encoding="utf-8")
    tmp_path.replace(state_path)


def run_gh_json(args: list[str]) -> Any:
    cmd = ["gh", *args]
    proc = subprocess.run(cmd, capture_output=True, text=True, check=False)
    if proc.returncode != 0:
        stderr = proc.stderr.strip() or proc.stdout.strip()
        raise RuntimeError(f"`{' '.join(cmd)}` failed (exit {proc.returncode}): {stderr}")
    output = proc.stdout.strip()
    return json.loads(output) if output else None


def fetch_oldest_open_issue(repo: str) -> dict[str, Any] | None:
    issues = run_gh_json(
        [
            "issue",
            "list",
            "--repo",
            repo,
            "--state",
            "open",
            "--json",
            "number,title,url,createdAt",
            "--limit",
            "100",
        ]
    )
    if not issues:
        return None
    issues.sort(key=lambda item: int(item["number"]))
    return issues[0]


def fetch_issue_details(repo: str, number: int) -> dict[str, Any]:
    details = run_gh_json(
        [
            "issue",
            "view",
            str(number),
            "--repo",
            repo,
            "--json",
            "number,title,body,url,labels",
        ]
    )
    if not isinstance(details, dict):
        raise RuntimeError(f"Unexpected response for issue #{number}: {details}")
    return details


def call_conversation_service(
    method: str,
    payload: dict[str, Any],
    ls_address: str,
    csrf_token: str,
    timeout: int = 15,
) -> dict[str, Any]:
    url = f"http://{ls_address}/product.v1.ConversationService/{method}"
    body = json.dumps(payload).encode("utf-8")
    req = urllib.request.Request(
        url,
        data=body,
        method="POST",
        headers={
            "Content-Type": "application/json",
            "Connect-Protocol-Version": "1",
            "x-antigravity-csrf-token": csrf_token,
        },
    )
    try:
        with urllib.request.urlopen(req, timeout=timeout) as resp:
            raw = resp.read().decode("utf-8")
            return json.loads(raw) if raw else {}
    except urllib.error.HTTPError as exc:
        err_body = exc.read().decode("utf-8", errors="replace")
        raise RuntimeError(f"ConversationService/{method} HTTP {exc.code}: {err_body}") from exc
    except urllib.error.URLError as exc:
        raise RuntimeError(f"ConversationService/{method} connection failed: {exc}") from exc


def get_conversation_run_state(
    conversation_id: str,
    ls_address: str,
    csrf_token: str,
) -> str | None:
    try:
        resp = call_conversation_service(
            "GetConversation",
            {"conversationId": conversation_id},
            ls_address=ls_address,
            csrf_token=csrf_token,
        )
    except RuntimeError as exc:
        log(f"Warning: could not query conversation {conversation_id}: {exc}")
        return None
    state = resp.get("state") or {}
    return state.get("runState")


def build_issue_prompt(issue: dict[str, Any], repo: str, workspace_dir: Path) -> str:
    number = issue["number"]
    title = issue.get("title", "")
    url = issue.get("url", "")
    labels = ", ".join(lbl.get("name", "") for lbl in (issue.get("labels") or []) if lbl.get("name"))
    body = (issue.get("body") or "").strip() or "(No issue description provided.)"

    return (
        f"Process ONLY GitHub issue #{number} from `{repo}` (do not process other issues in bulk).\n\n"
        f"- **Issue:** #{number} — {title}\n"
        f"- **URL:** {url}\n"
        f"- **Labels:** {labels or 'none'}\n"
        f"- **Local Repo:** `{workspace_dir}`\n\n"
        f"### Issue Body\n"
        f"{body}\n\n"
        f"### Required Steps\n"
        f"1. Pull latest `main` in `{workspace_dir}`.\n"
        f"2. Analyze the issue and implement the fix cleanly.\n"
        f"3. Run the relevant tests/verification checks and confirm they pass.\n"
        f"4. Commit your changes, push to `main`, and close issue #{number} with `gh issue close {number} --repo {repo}`.\n"
    )


def dispatch_issue_to_antigravity(
    issue: dict[str, Any],
    repo: str,
    workspace_dir: Path,
    ls_address: str,
    csrf_token: str,
    project_id: str | None,
    model: str,
) -> str:
    number = issue["number"]
    title = issue.get("title", "")
    conv_title = f"Fix #{number}: {title}"
    if len(conv_title) > 120:
        conv_title = conv_title[:117] + "..."

    payload: dict[str, Any] = {
        "title": conv_title,
        "model": model,
        "tags": ["issue-trigger", f"issue-{number}"],
        "prompt": [{"text": build_issue_prompt(issue, repo, workspace_dir)}],
    }
    if project_id:
        payload["projectId"] = project_id

    resp = call_conversation_service(
        "CreateConversation",
        payload,
        ls_address=ls_address,
        csrf_token=csrf_token,
    )
    conv = resp.get("conversation") or {}
    conv_id = conv.get("id")
    if not conv_id:
        raise RuntimeError(f"CreateConversation did not return a conversation id: {resp}")
    return conv_id


def process_cycle(
    repo: str,
    workspace_dir: Path,
    state_path: Path,
    ls_address: str,
    csrf_token: str,
    project_id: str | None,
    model: str,
    dry_run: bool,
    retry_idle: bool,
) -> None:
    state = load_state(state_path)
    active_conv_id = state.get("active_conversation_id")
    active_issue = state.get("active_issue")

    if active_conv_id:
        run_state = get_conversation_run_state(active_conv_id, ls_address, csrf_token)
        if run_state in ("RUN_STATE_RUNNING", "RUN_STATE_CANCELLING"):
            log(f"Issue #{active_issue} is still active ({run_state}) in conversation {active_conv_id}; waiting.")
            return
        log(f"Previous conversation {active_conv_id} for issue #{active_issue} is now {run_state or 'unavailable'}.")
        state["active_conversation_id"] = None
        state["active_issue"] = None
        save_state(state_path, state)

    oldest = fetch_oldest_open_issue(repo)
    if not oldest:
        log(f"No open issues in {repo}.")
        return

    number = int(oldest["number"])
    issue_key = str(number)
    dispatched = state.get("dispatched_issues", {})
    if issue_key in dispatched and not retry_idle:
        prev = dispatched[issue_key]
        log(
            f"Lowest open issue #{number} was already dispatched to conversation "
            f"{prev.get('conversation_id')} at {prev.get('dispatched_at')}; skipping (pass --retry-idle to re-send)."
        )
        return

    details = fetch_issue_details(repo, number)
    log(f"Selected next ordered issue #{number}: {details.get('title')}")

    if dry_run:
        log(f"[DRY-RUN] Would dispatch issue #{number} to Antigravity (model={model}, project={project_id}).")
        return

    conv_id = dispatch_issue_to_antigravity(
        issue=details,
        repo=repo,
        workspace_dir=workspace_dir,
        ls_address=ls_address,
        csrf_token=csrf_token,
        project_id=project_id,
        model=model,
    )
    state["active_issue"] = number
    state["active_conversation_id"] = conv_id
    dispatched[issue_key] = {
        "conversation_id": conv_id,
        "title": details.get("title", ""),
        "dispatched_at": utc_now(),
    }
    state["dispatched_issues"] = dispatched
    save_state(state_path, state)
    log(f"Dispatched issue #{number} -> conversation {conv_id}.")


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(
        description="Watch a GitHub repo and trigger Antigravity on open issues one-by-one in ascending order."
    )
    parser.add_argument("--repo", default=DEFAULT_REPO, help=f"GitHub repo owner/name (default: {DEFAULT_REPO})")
    parser.add_argument(
        "--interval",
        type=int,
        default=DEFAULT_INTERVAL_SECONDS,
        help=f"Polling interval in seconds (default: {DEFAULT_INTERVAL_SECONDS})",
    )
    parser.add_argument("--model", default=DEFAULT_MODEL, help=f"Antigravity model tier or ID (default: {DEFAULT_MODEL})")
    parser.add_argument("--once", action="store_true", help="Run a single check cycle and exit")
    parser.add_argument("--dry-run", action="store_true", help="Inspect the next issue without creating a conversation")
    parser.add_argument(
        "--retry-idle",
        action="store_true",
        help="Re-dispatch an issue if it is still open after its prior conversation became idle",
    )
    parser.add_argument("--state-file", type=Path, default=STATE_FILE, help="Path to local watcher state JSON")
    parser.add_argument("--ls-address", default=os.environ.get("ANTIGRAVITY_LS_ADDRESS", ""), help="Antigravity LS address")
    parser.add_argument("--csrf-token", default=os.environ.get("ANTIGRAVITY_CSRF_TOKEN", ""), help="Antigravity CSRF token")
    parser.add_argument("--project-id", default=os.environ.get("ANTIGRAVITY_PROJECT_ID", ""), help="Antigravity project ID")
    return parser.parse_args()


def main() -> int:
    args = parse_args()
    workspace_dir = Path(__file__).resolve().parent.parent

    if not args.dry_run and (not args.ls_address or not args.csrf_token):
        log("Error: ANTIGRAVITY_LS_ADDRESS and ANTIGRAVITY_CSRF_TOKEN must be set (or passed via flags).")
        return 1

    log(f"Issue watcher started for {args.repo} (interval={args.interval}s, model={args.model}, dry_run={args.dry_run}).")
    while True:
        try:
            process_cycle(
                repo=args.repo,
                workspace_dir=workspace_dir,
                state_path=args.state_file,
                ls_address=args.ls_address,
                csrf_token=args.csrf_token,
                project_id=args.project_id or None,
                model=args.model,
                dry_run=args.dry_run,
                retry_idle=args.retry_idle,
            )
        except Exception as exc:
            log(f"Error during watcher cycle: {exc}")

        if args.once:
            break
        time.sleep(max(1, args.interval))

    return 0


if __name__ == "__main__":
    sys.exit(main())
