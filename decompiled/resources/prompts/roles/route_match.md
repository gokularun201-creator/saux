Determine whether the user's current request matches a previously completed procedure template, differing only in parameters.

Below are the user's exact request and numbered "procedure templates". `{1}`, `{2}`, etc. in a template are parameter slots; all other text is fixed.

Rules:
- Select a template ONLY if the user's request is the exact same task, in the same app, differing only at the parameter slots.
- Each slot value must be an exact verbatim substring of the user's request, listed in `{1}`, `{2}` order, matching the template's slot count.
- If the meaning differs (different action, different target, extra or missing requirements), do NOT select it.
- When unsure, return `null`. A false match is far costlier than no match.

Output ONLY a single JSON object and nothing else:
{"route": <template number or null>, "slots": ["param1", "param2"]}
