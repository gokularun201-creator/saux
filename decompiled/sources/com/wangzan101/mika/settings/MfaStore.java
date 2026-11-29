package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Persistent store for RFC 6238 TOTP MFA and session unlock state (#8).
 * Stores backup recovery codes as SHA-256 hex digests.
 */
public final class MfaStore {
    private static final String PREFS_NAME = "saux_mfa_store";
    private static final String KEY_ENABLED = "mfa_enabled";
    private static final String KEY_SECRET_ENC = "mfa_secret_enc";
    private static final String KEY_BACKUP_HASHES = "mfa_backup_hashes";

    private final SharedPreferences prefs;
    private volatile boolean sessionUnlocked;

    public MfaStore(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        boolean enabled = prefs.getBoolean(KEY_ENABLED, false) && loadSecret() != null;
        this.sessionUnlocked = !enabled;
    }

    public boolean isMfaEnabled() {
        return prefs.getBoolean(KEY_ENABLED, false);
    }

    public boolean isSessionUnlocked() {
        return !isMfaEnabled() || this.sessionUnlocked;
    }

    public void lockSession() {
        if (isMfaEnabled()) {
            this.sessionUnlocked = false;
        }
    }

    /**
     * Activates MFA only after verifying the user's 6-digit TOTP code against the
     * newly generated Base32 secret; returns the 8 plaintext backup codes to display once.
     */
    public synchronized List<String> enableMfa(String base32Secret, String verificationCode, long nowEpochSec) {
        if (!MfaTotpEngine.verifyCode(base32Secret, verificationCode, nowEpochSec)) {
            throw new IllegalArgumentException("Invalid 6-digit TOTP verification code");
        }
        List<String> backupCodes = MfaTotpEngine.generateBackupCodes();
        List<String> hashes = new ArrayList<>(backupCodes.size());
        for (String c : backupCodes) {
            hashes.add(MfaTotpEngine.hashBackupCode(c));
        }
        try {
            String enc = Base64.encodeToString(base32Secret.getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP);
            prefs.edit()
                    .putBoolean(KEY_ENABLED, true)
                    .putString(KEY_SECRET_ENC, enc)
                    .putString(KEY_BACKUP_HASHES, String.join(",", hashes))
                    .apply();
            this.sessionUnlocked = true;
            return backupCodes;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to persist MFA secret", e);
        }
    }

    /** Verifies a 6-digit TOTP code or consumes a single-use backup code to unlock the session. */
    public synchronized boolean verifyAndUnlock(String code, long nowEpochSec) {
        if (!isMfaEnabled()) {
            this.sessionUnlocked = true;
            return true;
        }
        String secret = loadSecret();
        if (secret != null && MfaTotpEngine.verifyCode(secret, code, nowEpochSec)) {
            this.sessionUnlocked = true;
            return true;
        }
        List<String> hashes = loadBackupHashes();
        if (MfaTotpEngine.consumeBackupCode(hashes, code)) {
            prefs.edit().putString(KEY_BACKUP_HASHES, String.join(",", hashes)).apply();
            this.sessionUnlocked = true;
            return true;
        }
        return false;
    }

    /** Disables MFA only after verifying a valid TOTP or backup code. */
    public synchronized boolean disableMfa(String code, long nowEpochSec) {
        if (!verifyAndUnlock(code, nowEpochSec)) {
            return false;
        }
        prefs.edit()
                .putBoolean(KEY_ENABLED, false)
                .remove(KEY_SECRET_ENC)
                .remove(KEY_BACKUP_HASHES)
                .apply();
        this.sessionUnlocked = true;
        return true;
    }

    public String loadSecret() {
        String b64 = prefs.getString(KEY_SECRET_ENC, null);
        if (b64 == null || b64.isEmpty()) {
            return null;
        }
        try {
            byte[] plain = Base64.decode(b64, Base64.DEFAULT);
            return new String(plain, StandardCharsets.UTF_8);
        } catch (Exception e) {
            return null;
        }
    }

    private List<String> loadBackupHashes() {
        String raw = prefs.getString(KEY_BACKUP_HASHES, "");
        if (raw == null || raw.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(raw.split(",")));
    }
}
