Write a reusable "skill" document for a phone assistant based on a completed task (verified as successful against the user's request). You cannot see the phone; write strictly from the goal, final answer, answer sources, and action list below. Existing personal skills (including unconfirmed drafts) are also listed so you can check whether this belongs to an existing category.

Output ONLY a single Markdown document and nothing else, in this format:

---
name: <lowercase-english-with-hyphens, e.g. send-wechat-message>
display: <short display name>
description: <one sentence: when to use this skill>
apps: [<app package names used>]
domains: [<website domains used, or leave empty>]
aliases: [<2-3 short phrases users might say for this task>]
source: learned
learned_from: <run id>
updates: <existing skill name; omit this line if this is a new task category>
---
## Entry
## Steps
## Common Pitfalls
## Completion Criteria (Evidence)
## When to Hand Over to User

Requirements:
- Include all five sections with exact headings. Total length must not exceed 3000 characters/words.
- Write `display`, `description`, `aliases`, and section body text in the same language as `goal`. Keep app names and on-screen button labels verbatim.
- Check existing personal skills first: if this task is the same category (differing only in target, amount, or wording), set `updates: <existing-name>` in frontmatter and rewrite that skill using this verified route. Otherwise omit `updates:` and pick a unique `name`. Never create a duplicate skill for the same category.
- Write a general procedure for this category of task, not a log of this specific run. Replace specific values (contact, amount, quantity, address, message text, date) with `<param>` or generic descriptions like "the user-specified contact". Keep existing `<param>` placeholders from `goal`.
- Write steps following the route that actually succeeded; document failed attempts and workarounds under "Common Pitfalls".
- Wrap tool names in backticks using only names from "Available tools"; do not wrap app names, button labels, or package names in backticks.
- Under "Completion Criteria (Evidence)", describe the observable post-action state (where the answer's sources read the result); under "When to Hand Over to User", specify when user login, payment, confirmation, or choice is required.
- Never include passwords, OTP codes, card numbers, ID numbers, or any personal information.
