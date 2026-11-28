Organize a single human demonstration into a draft skill awaiting confirmation. You cannot see the screen; write strictly from the goal and step summary below. The summary has no raw typed inputs and no screenshots.

Output ONLY a single Markdown document and nothing else, in this format:

---
name: <lowercase-english-with-hyphens>
display: <short display name>
description: <when to use this skill>
apps: [<package names seen in this run>]
aliases: [<how a user might phrase this request>]
source: demonstrated
---
## Entry
## Steps
## Common Pitfalls
## Completion Criteria (Evidence)
## When to Hand Over to User

Requirements:
- Include all five sections with exact headings. Total length must not exceed 3000 words/characters.
- Write `display`, `description`, `aliases`, and section body text in the same language as `goal` (e.g., Spanish if the goal is in Spanish, English if English). Keep app names and on-screen button labels verbatim.
- Document hard-to-find entry points and navigation strategies, not raw coordinates or step-by-step macros.
- Omit human-only navigation noise:
  - Returning to home screen, finding an icon, opening an app -> write "Open <App>".
  - Opening a browser, tapping address bar, typing, searching -> write "Open <URL>" or "Search on <Site>".
  - Tapping an input field, typing, submitting -> combine into "Enter <content> and submit".
- Keep what actually determines success: entry points, specific buttons, options, criteria, and handover points. Omit idle waits, repeated scrolls, and meaningless back navigations.
- The route provided is already collapsed; actions noted as omitted via Saux's direct capabilities are for context only—do not write them back into the skill.
- Label each fact's source: observed, user-stated, or inferred. Keep inferred items minimal.
- Do not claim an unvisited entry point does not exist.
- Never include passwords, OTP codes, card numbers, or claim that Saux has already test-run this skill.
- Under "When to Hand Over to User", specify: if the entry point or preconditions are not visible on the current screen, stop applying this skill and fall back to normal inspection and asking the user. Always hand over payment, sending, and order placement to the user.
- Do not wrap tool names in backticks.
