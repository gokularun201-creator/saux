#!/usr/bin/env python3
"""Unit tests for scripts/issue_watcher.py."""

from __future__ import annotations

import json
import sys
import tempfile
import unittest
from pathlib import Path
from unittest import mock

sys.path.insert(0, str(Path(__file__).resolve().parent))
import issue_watcher  # noqa: E402


class IssueWatcherTests(unittest.TestCase):
    def test_selects_lowest_numbered_issue_first_and_gates_sequentially(self) -> None:
        with tempfile.TemporaryDirectory() as tmpdir:
            state_path = Path(tmpdir) / "state.json"
            workspace_dir = Path(tmpdir)

            # Unsorted open issues returned by gh: #25, #21, #23
            mock_issues = [
                {"number": 25, "title": "Third", "url": "u25", "createdAt": "2026-11-28T00:00:00Z"},
                {"number": 21, "title": "First", "url": "u21", "createdAt": "2026-11-28T00:00:00Z"},
                {"number": 23, "title": "Second", "url": "u23", "createdAt": "2026-11-28T00:00:00Z"},
            ]
            dispatched_calls: list[int] = []

            def fake_run_gh_json(args: list[str]) -> object:
                if args[1] == "list":
                    return list(mock_issues)
                if args[1] == "view":
                    num = int(args[2])
                    return {"number": num, "title": f"Title {num}", "body": f"Body {num}", "url": f"u{num}", "labels": []}
                raise AssertionError(f"Unexpected gh args: {args}")

            def fake_call_cs(method: str, payload: dict, ls_address: str, csrf_token: str, timeout: int = 15) -> dict:
                if method == "CreateConversation":
                    tags = payload["tags"]
                    issue_num = int(tags[1].split("-")[1])
                    dispatched_calls.append(issue_num)
                    return {"conversation": {"id": f"conv-{issue_num}"}}
                if method == "GetConversation":
                    cid = payload["conversationId"]
                    if cid == "conv-21" and len(dispatched_calls) == 1 and run_states["conv-21"] == "RUN_STATE_RUNNING":
                        return {"state": {"runState": "RUN_STATE_RUNNING"}}
                    return {"state": {"runState": "RUN_STATE_IDLE"}}
                raise AssertionError(f"Unexpected method: {method}")

            run_states = {"conv-21": "RUN_STATE_RUNNING"}

            with (
                mock.patch.object(issue_watcher, "run_gh_json", side_effect=fake_run_gh_json),
                mock.patch.object(issue_watcher, "call_conversation_service", side_effect=fake_call_cs),
            ):
                # Cycle 1: dispatches #21 (lowest), NOT #23 or #25
                issue_watcher.process_cycle(
                    repo="Arvindvincentz/mika-phone",
                    workspace_dir=workspace_dir,
                    state_path=state_path,
                    ls_address="127.0.0.1:9999",
                    csrf_token="tok",
                    project_id="proj-1",
                    model="flash",
                    dry_run=False,
                    retry_idle=False,
                )
                self.assertEqual(dispatched_calls, [21])

                # Cycle 2: conv-21 is still RUNNING -> must NOT dispatch #23 yet
                issue_watcher.process_cycle(
                    repo="Arvindvincentz/mika-phone",
                    workspace_dir=workspace_dir,
                    state_path=state_path,
                    ls_address="127.0.0.1:9999",
                    csrf_token="tok",
                    project_id="proj-1",
                    model="flash",
                    dry_run=False,
                    retry_idle=False,
                )
                self.assertEqual(dispatched_calls, [21])

                # Simulate #21 finished and closed, conv-21 now IDLE
                run_states["conv-21"] = "RUN_STATE_IDLE"
                mock_issues.pop(1)  # remove #21

                # Cycle 3: dispatches #23 (next lowest), NOT #25
                issue_watcher.process_cycle(
                    repo="Arvindvincentz/mika-phone",
                    workspace_dir=workspace_dir,
                    state_path=state_path,
                    ls_address="127.0.0.1:9999",
                    csrf_token="tok",
                    project_id="proj-1",
                    model="flash",
                    dry_run=False,
                    retry_idle=False,
                )
                self.assertEqual(dispatched_calls, [21, 23])

                saved = json.loads(state_path.read_text(encoding="utf-8"))
                self.assertEqual(saved["active_issue"], 23)
                self.assertEqual(saved["active_conversation_id"], "conv-23")


if __name__ == "__main__":
    unittest.main()
