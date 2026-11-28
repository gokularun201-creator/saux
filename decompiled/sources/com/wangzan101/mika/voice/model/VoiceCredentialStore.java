package com.wangzan101.mika.voice.model;

import android.content.Context;
import android.content.SharedPreferences;
import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.settings.KeyCipherKt;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: VoiceCredentials.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u0015\u001a\u00020\r*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;", "Lcom/wangzan101/mika/voice/model/VoiceOwnedAccountSource;", "backend", "Lcom/wangzan101/mika/voice/model/VoiceCredentialBackend;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceCredentialBackend;Lcom/wangzan101/mika/settings/KeyCipher;)V", "json", "Lkotlinx/serialization/json/Json;", "save", "", VoiceVendors.F_SECRET_ID, "", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "read", "credentialsConfigured", "", "configurationToken", "delete", "string", "Lkotlinx/serialization/json/JsonObject;", "name", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCredentialStore implements VoiceOwnedAccountSource {
    private final VoiceCredentialBackend backend;
    private final KeyCipher cipher;
    private final Json json;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex SECRET_ID = new Regex("[A-Za-z0-9._:-]{1,160}");

    public VoiceCredentialStore(VoiceCredentialBackend backend, KeyCipher cipher) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.backend = backend;
        this.cipher = cipher;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCredentialStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCredentialStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final synchronized void save(String secretId, VoiceCredentials credentials) {
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        if (!INSTANCE.validSecretId(secretId)) {
            throw new IllegalArgumentException("Invalid voice credential ID".toString());
        }
        if (!credentials.getConfigured()) {
            throw new IllegalArgumentException("Voice credentials are incomplete".toString());
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, VoiceVendors.F_API_KEY, credentials.getApiKey());
        JsonElementBuildersKt.put(jsonObjectBuilder, VoiceVendors.F_APP_ID, credentials.getAppId());
        JsonElementBuildersKt.put(jsonObjectBuilder, "accessKey", credentials.getAccessKey());
        byte[] bytes = jsonObjectBuilder.build().toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        try {
            String strEncodeToString = Base64.getEncoder().encodeToString(this.cipher.encrypt(bytes));
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            VoiceCredentialBackend voiceCredentialBackend = this.backend;
            Intrinsics.checkNotNull(strEncodeToString);
            if (!voiceCredentialBackend.write(secretId, strEncodeToString)) {
                throw new IllegalStateException("Voice credential write failed".toString());
            }
        } catch (Throwable th) {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    @Override // com.wangzan101.mika.voice.model.VoiceOwnedAccountSource
    public synchronized VoiceCredentials read(String secretId) {
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        VoiceCredentials voiceCredentials = null;
        if (!INSTANCE.validSecretId(secretId)) {
            return null;
        }
        String str = this.backend.read(secretId);
        if (str == null) {
            return null;
        }
        try {
            KeyCipher keyCipher = this.cipher;
            byte[] bArrDecode = Base64.getDecoder().decode(str);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            byte[] bArrDecrypt = keyCipher.decrypt(bArrDecode);
            try {
                JsonObject jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(new String(bArrDecrypt, Charsets.UTF_8)));
                VoiceCredentials voiceCredentials2 = new VoiceCredentials(string(jsonObject, VoiceVendors.F_API_KEY), string(jsonObject, VoiceVendors.F_APP_ID), string(jsonObject, "accessKey"));
                voiceCredentials = voiceCredentials2.getConfigured() ? voiceCredentials2 : null;
                ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
            } catch (Exception unused) {
                ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
            } catch (Throwable th) {
                ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                throw th;
            }
            return voiceCredentials;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.wangzan101.mika.voice.model.VoiceOwnedAccountSource
    public boolean credentialsConfigured(String secretId) {
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        return read(secretId) != null;
    }

    @Override // com.wangzan101.mika.voice.model.VoiceOwnedAccountSource
    public synchronized String configurationToken(String secretId) {
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        if (!INSTANCE.validSecretId(secretId)) {
            return "";
        }
        String str = this.backend.read(secretId);
        if (str == null) {
            return "";
        }
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCredentialStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCredentialStore.configurationToken$lambda$6(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence configurationToken$lambda$6(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final synchronized void delete(String secretId) {
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        if (INSTANCE.validSecretId(secretId)) {
            this.backend.delete(secretId);
        }
    }

    private final String string(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        return contentOrNull == null ? "" : contentOrNull;
    }

    /* JADX INFO: compiled from: VoiceCredentials.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCredentialStore$Companion;", "", "<init>", "()V", "SECRET_ID", "Lkotlin/text/Regex;", "create", "Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;", "context", "Landroid/content/Context;", "validSecretId", "", VoiceVendors.F_SECRET_ID, "", "key", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceCredentialStore create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            final SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("mika_voice_model_accounts", 0);
            return new VoiceCredentialStore(new VoiceCredentialBackend() { // from class: com.wangzan101.mika.voice.model.VoiceCredentialStore$Companion$create$1
                @Override // com.wangzan101.mika.voice.model.VoiceCredentialBackend
                public String read(String secretId) {
                    Intrinsics.checkNotNullParameter(secretId, "secretId");
                    return sharedPreferences.getString(VoiceCredentialStore.INSTANCE.key(secretId), null);
                }

                @Override // com.wangzan101.mika.voice.model.VoiceCredentialBackend
                public boolean write(String secretId, String value) {
                    Intrinsics.checkNotNullParameter(secretId, "secretId");
                    Intrinsics.checkNotNullParameter(value, "value");
                    return sharedPreferences.edit().putString(VoiceCredentialStore.INSTANCE.key(secretId), value).commit();
                }

                @Override // com.wangzan101.mika.voice.model.VoiceCredentialBackend
                public void delete(String secretId) {
                    Intrinsics.checkNotNullParameter(secretId, "secretId");
                    sharedPreferences.edit().remove(VoiceCredentialStore.INSTANCE.key(secretId)).apply();
                }
            }, KeyCipherKt.KeystoreKeyCipher("mika-voice-model-accounts"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean validSecretId(String secretId) {
            return VoiceCredentialStore.SECRET_ID.matches(secretId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String key(String secretId) {
            return "voice_owned_" + secretId;
        }
    }
}
