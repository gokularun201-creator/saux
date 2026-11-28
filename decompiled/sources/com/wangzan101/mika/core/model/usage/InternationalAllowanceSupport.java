package com.wangzan101.mika.core.model.usage;

/**
 * International provider allowance handler (#19) so providers without public
 * balance endpoints (OpenAI, Claude, Gemini, Groq) return a clean ConsoleManaged
 * status instead of throwing NoWhenBranchMatchedException.
 */
public final class InternationalAllowanceSupport {
    public enum Status {
        BALANCE_API_SUPPORTED,
        CONSOLE_MANAGED
    }

    public static final class Result {
        public final Status status;
        public final String providerName;
        public final String message;

        public Result(Status status, String providerName, String message) {
            this.status = status;
            this.providerName = providerName;
            this.message = message;
        }
    }

    private InternationalAllowanceSupport() {
    }

    public static Result resolve(String providerId) {
        String id = providerId == null ? "" : providerId.trim().toLowerCase();
        switch (id) {
            case "deepseek":
            case "kimi":
            case "siliconflow":
            case "openrouter":
                return new Result(Status.BALANCE_API_SUPPORTED, id, "Balance API supported");
            case "openai":
            case "claude":
            case "anthropic":
            case "gemini":
            case "google":
            case "groq":
            default:
                return new Result(Status.CONSOLE_MANAGED, id, "Manage in Provider Console");
        }
    }
}
