package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/**
 * Encrypted persistent store for RFC 6238 TOTP MFA and session unlock state (#8).
 * Encrypts the Base32 secret at rest using {@link AesGcmKeyCipher} and stores
 * backup recovery codes only as SHA-256 hex digests.
 */
public final class MfaStore {
    private static final String PREFS_NAME = "saux_mfa_store";
    private static final String KEY_ENABLED = "mfa_enabled";
    private static final String KEY_SECRET_ENC = "mfa_secret_enc";
    private static final String KEY_BACKUP_HASHES = "mfa_backup_hashes";

    private final SharedPreferences prefs;
    private final KeyCipher cipher;
    private final MutableStateFlow<Boolean> _mfaEnabled;
    private final StateFlow<Boolean> mfaEnabled;
    private volatile boolean sessionUnlocked;

    public MfaStore(Context context, KeyCipher cipher) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.cipher = cipher;
        boolean enabled = prefs.getBoolean(KEY_ENABLED, false) && loadSecret() != null;
        this._mfaEnabled = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(enabled);
        this.mfaEnabled = FlowKt.asStateFlow(this._mfaEnabled);
        this.sessionUnlocked = !enabled;
    }

    public StateFlow<Boolean> getMfaEnabled() {
        return this.mfaEnabled;
    }

    public boolean isMfaEnabled() {
        return this._mfaEnabled.getValue();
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
            byte[] enc = cipher.encrypt(base32Secret.getBytes(StandardCharsets.UTF_8));
            prefs.edit()
                    .putBoolean(KEY_ENABLED, true)
                    .putString(KEY_SECRET_ENC, Base64.encodeToString(enc, Base64.NO_WRAP))
                    .putString(KEY_BACKUP_HASHES, String.join(",", hashes))
                    .apply();
            this._mfaEnabled.setValue(true);
            this.sessionUnlocked = true;
            return backupCodes;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to persist encrypted MFA secret", e);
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
        this._mfaEnabled.setValue(false);
        this.sessionUnlocked = true;
        return true;
    }

    private String loadSecret() {
        String b64 = prefs.getString(KEY_SECRET_ENC, null);
        if (b64 == null || b64.isEmpty()) {
            return null;
        }
        try {
            byte[] plain = cipher.decrypt(Base64.decode(b64, Base64.DEFAULT));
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
