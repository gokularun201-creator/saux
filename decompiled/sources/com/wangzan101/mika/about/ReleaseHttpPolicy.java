package com.wangzan101.mika.about;

/**
 * Graceful HTTP 404 handler for GitHub Releases API in UpdateChecker (#17).
 * When a repository has no published GitHub Releases yet, GitHub returns HTTP 404;
 * this must be treated as "up to date / no releases published" rather than an error.
 */
public final class ReleaseHttpPolicy {
    public enum Status {
        UP_TO_DATE,
        UPDATE_AVAILABLE,
        FAILED
    }

    private ReleaseHttpPolicy() {
    }

    public static Status classifyResponse(int httpStatusCode, boolean hasNewerRelease) {
        if (httpStatusCode == 404) {
            return Status.UP_TO_DATE;
        }
        if (httpStatusCode >= 200 && httpStatusCode < 300) {
            return hasNewerRelease ? Status.UPDATE_AVAILABLE : Status.UP_TO_DATE;
        }
        return Status.FAILED;
    }

    public static boolean shouldRecordFailure(int httpStatusCode) {
        return httpStatusCode != 404 && (httpStatusCode < 200 || httpStatusCode >= 300);
    }
}
