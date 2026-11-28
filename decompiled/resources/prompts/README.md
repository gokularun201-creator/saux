# prompts/: System & Role Prompts Bundled with Saux

All static prompt templates used by the model live here and are loaded via `core.prompt.Prompts` and `core.prompt.Feedback`.
Placeholders like `{{name}}` are populated at runtime by the calling code; missing placeholders fail fast.

## Structure
- `system/identity.md`: P0 assistant identity and core posture (`SystemPrompt.identity()`).
- `system/principles.md`: P1 universal operating principles across all screens and tools.
- `persona/layer.md` & `persona/style.md`: Persona tone/style wrapper and option presets (`PersonaPrompt.layer()`).
- `capabilities/`: P2 capability instructions per tool group (`general.md`, `groups.md`, `handover.md`, etc.).
- `tools/` & `entries/`: P3 per-tool descriptions and collapsed group entry descriptions (`ToolRegistry`).
- `feedback/`: Tool result hints (`failure.<code>`) and main-loop reminders (`AgentLoop`).
- `roles/`: Internal role prompts (`verifier.md`, `describe.md`, `memory_extract.md`, `route_match.md`, `skill_draft.md`, `teach_skill.md`, `app_knowledge.md`, `outcome_judge.md`, etc.).
