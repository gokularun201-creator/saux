package com.wangzan101.mika.settings;

import java.util.Objects;

/**
 * Immutable Google OAuth account session model (#8), intended to be serialized and
 * encrypted at rest using {@link AesGcmKeyCipher}.
 */
public final class GoogleAuthState {
    private final String email;
    private final String displayName;
    private final String idToken;
    private final String refreshToken;
    private final long signedInAtEpochMs;

    public GoogleAuthState(String email, String displayName, String idToken, String refreshToken, long signedInAtEpochMs) {
        this.email = email == null ? "" : email.trim();
        this.displayName = displayName == null ? "" : displayName.trim();
        this.idToken = idToken == null ? "" : idToken;
        this.refreshToken = refreshToken == null ? "" : refreshToken;
        this.signedInAtEpochMs = signedInAtEpochMs;
    }

    public static GoogleAuthState signedOut() {
        return new GoogleAuthState("", "", "", "", 0L);
    }

    public boolean isSignedIn() {
        return !email.isEmpty() && (!idToken.isEmpty() || !refreshToken.isEmpty());
    }

    public String getEmail() {
        return email;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getIdToken() {
        return idToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public long getSignedInAtEpochMs() {
        return signedInAtEpochMs;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GoogleAuthState)) return false;
        GoogleAuthState that = (GoogleAuthState) o;
        return signedInAtEpochMs == that.signedInAtEpochMs
                && email.equals(that.email)
                && displayName.equals(that.displayName)
                && idToken.equals(that.idToken)
                && refreshToken.equals(that.refreshToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email, displayName, idToken, refreshToken, signedInAtEpochMs);
    }
}
