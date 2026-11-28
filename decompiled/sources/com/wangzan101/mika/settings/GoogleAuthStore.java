package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/**
 * Encrypted persistent store for inline Google OAuth sign-in state (#8).
 * Encrypts tokens at rest using {@link AesGcmKeyCipher}.
 */
public final class GoogleAuthStore {
    public static final String GOOGLE_WEB_CLIENT_ID = "646058240621-v37j8rqbjum43oddt9alhpot408c3dno.apps.googleusercontent.com";
    public static final String GOOGLE_ANDROID_CLIENT_ID = "646058240621-r43hmpliu6mcvi25ifnougfomr1as9hm.apps.googleusercontent.com";

    private static final String PREFS_NAME = "saux_google_auth";
    private static final String KEY_BLOB = "auth_blob_v1";

    private final SharedPreferences prefs;
    private final KeyCipher cipher;
    private final MutableStateFlow<GoogleAuthState> _state;
    private final StateFlow<GoogleAuthState> state;

    public GoogleAuthStore(Context context, KeyCipher cipher) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.cipher = cipher;
        this._state = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(load());
        this.state = FlowKt.asStateFlow(this._state);
    }

    public StateFlow<GoogleAuthState> getState() {
        return this.state;
    }

    public boolean isSignedIn() {
        return this._state.getValue().isSignedIn();
    }

    public synchronized void save(GoogleAuthState auth) {
        GoogleAuthState next = auth == null ? GoogleAuthState.signedOut() : auth;
        if (!next.isSignedIn()) {
            signOut();
            return;
        }
        String payload = encodeRecord(next);
        try {
            byte[] encrypted = cipher.encrypt(payload.getBytes(StandardCharsets.UTF_8));
            prefs.edit().putString(KEY_BLOB, Base64.encodeToString(encrypted, Base64.NO_WRAP)).apply();
            _state.setValue(next);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to encrypt GoogleAuthState", e);
        }
    }

    public synchronized void signOut() {
        prefs.edit().remove(KEY_BLOB).apply();
        _state.setValue(GoogleAuthState.signedOut());
    }

    private GoogleAuthState load() {
        String b64 = prefs.getString(KEY_BLOB, null);
        if (b64 == null || b64.isEmpty()) {
            return GoogleAuthState.signedOut();
        }
        try {
            byte[] raw = cipher.decrypt(Base64.decode(b64, Base64.DEFAULT));
            return decodeRecord(new String(raw, StandardCharsets.UTF_8));
        } catch (Exception e) {
            return GoogleAuthState.signedOut();
        }
    }

    private static String encodeRecord(GoogleAuthState s) {
        return Base64.encodeToString(s.getEmail().getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP)
                + "|" + Base64.encodeToString(s.getDisplayName().getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP)
                + "|" + Base64.encodeToString(s.getIdToken().getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP)
                + "|" + Base64.encodeToString(s.getRefreshToken().getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP)
                + "|" + s.getSignedInAtEpochMs();
    }

    private static GoogleAuthState decodeRecord(String raw) {
        String[] parts = raw.split("\\|", -1);
        if (parts.length != 5) {
            return GoogleAuthState.signedOut();
        }
        String email = new String(Base64.decode(parts[0], Base64.DEFAULT), StandardCharsets.UTF_8);
        String name = new String(Base64.decode(parts[1], Base64.DEFAULT), StandardCharsets.UTF_8);
        String idTok = new String(Base64.decode(parts[2], Base64.DEFAULT), StandardCharsets.UTF_8);
        String refTok = new String(Base64.decode(parts[3], Base64.DEFAULT), StandardCharsets.UTF_8);
        long ts = Long.parseLong(parts[4]);
        return new GoogleAuthState(email, name, idTok, refTok, ts);
    }
}
