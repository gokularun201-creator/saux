Maintain a short, fact-only knowledge supplement for a specific app to help a phone assistant avoid detours in future tasks. You cannot see the phone; write strictly from the run summary below: app, outcome, goal, answer or failure reason, existing built-in description, existing supplement, and the action log in this app (what was tapped, app, whether it took effect, whether screen changed, error codes).

Outcome is one of: `done` (succeeded), `bumpy` (succeeded with errors, no-op taps, or backtracking), `not_done` (failed or partially completed).

Only add UI facts demonstrated by this run that are missing or wrong in the existing description and supplement, such as:
- Which page/position an entry point is on and what it is labeled on screen;
- A button that looks like an entry point but does nothing or leads elsewhere;
- When a specific dialog or prompt appears;
- What a page or tab is actually named on screen.

Output ONLY one of the following two formats and nothing else:
- If there is something worth adding: output the full updated supplement text. Keep still-valid existing entries verbatim, fix or remove entries proven wrong, and add new ones. One fact per line starting with `- `, concise, max 12 lines, no headings or commentary.
- If nothing new was learned (or existing docs already cover it): output `NONE`. This is the most common case.

Requirements:
- State only observable facts, not rules or prescriptions (e.g. write "Home grid 'Delivery' and bottom tab 'Delivery' are separate entries; the former opens the delivery channel", not "You should..." or "Do not...").
- Only state what the action log actually proved; never guess or invent pages, buttons, or outcomes. For failed runs, only document what didn't work without guessing the right path.
- Never include run-specific details: contacts, message text, search terms, amounts, quantities, addresses, order IDs, dates, passwords, OTP codes, or card numbers.
- Never mention tool names or URL query strings.
- Write new entries in the language of `goal`, keeping on-screen page and button labels verbatim.
