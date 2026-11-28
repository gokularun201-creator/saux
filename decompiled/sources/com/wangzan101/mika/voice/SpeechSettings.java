package com.wangzan101.mika.voice;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.LegacySpeechSnapshot;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SpeechChoice.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001KB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0002\b\u001bJ\u0006\u0010\u001c\u001a\u00020\u0014J\u0018\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020!J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)J\u001d\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020,H\u0000¢\u0006\u0002\b-J\u000e\u0010.\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)J\u000e\u0010/\u001a\u00020!2\u0006\u0010(\u001a\u00020)J\u000e\u00100\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)J\u0017\u00101\u001a\u0004\u0018\u00010\u00182\u0006\u0010(\u001a\u00020)H\u0000¢\u0006\u0002\b2J\u000e\u00103\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)J\r\u00109\u001a\u00020:H\u0000¢\u0006\u0002\b;J\u000e\u0010?\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010@\u001a\u00020\u0014J\u0006\u0010A\u001a\u00020\u0014J\u0012\u0010D\u001a\u00020\u00142\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0018J\b\u0010F\u001a\u00020\nH\u0002J\u0010\u0010G\u001a\u00020H2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010I\u001a\u0004\u0018\u00010\n2\u0006\u0010J\u001a\u00020HH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0013\u00104\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00107\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b8\u0010\u0012R\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00100\f¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u000eR\u0013\u0010B\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\bC\u0010\u001f¨\u0006L"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechSettings;", "", "prefs", "Landroid/content/SharedPreferences;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Landroid/content/SharedPreferences;Lcom/wangzan101/mika/settings/KeyCipher;)V", "_choice", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/voice/SpeechChoice;", "choice", "Lkotlinx/coroutines/flow/StateFlow;", "getChoice", "()Lkotlinx/coroutines/flow/StateFlow;", "hasDoubaoCredentials", "", "getHasDoubaoCredentials", "()Z", "saveDoubao", "", "credentials", "Lcom/wangzan101/mika/voice/DoubaoCredentials;", "resourceId", "", "saveDoubao$app_release", "doubaoCredentials", "doubaoCredentials$app_release", "clearDoubao", "funAsrUrl", "getFunAsrUrl", "()Ljava/lang/String;", "funAsrLanguage", "Lcom/wangzan101/mika/voice/AsrLanguage;", "getFunAsrLanguage", "()Lcom/wangzan101/mika/voice/AsrLanguage;", "saveFunAsr", ImagesContract.URL, "language", "hasBailianKey", VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", "saveBailian", VoiceVendors.F_API_KEY, "Lcom/wangzan101/mika/voice/SpeechChoice$Bailian;", "saveBailian$app_release", "bailianModel", "bailianLanguage", "bailianWorkspace", "bailianKey", "bailianKey$app_release", "clearBailian", "lastLive", "getLastLive", "()Lcom/wangzan101/mika/voice/SpeechChoice;", "hasLive", "getHasLive", "legacySnapshot", "Lcom/wangzan101/mika/voice/model/LegacySpeechSnapshot;", "legacySnapshot$app_release", "_systemSilent", "systemSilent", "getSystemSilent", "set", "retrySystem", "noteSystemSilent", "systemService", "getSystemService", "noteSystemAnswered", NotificationCompat.CATEGORY_SERVICE, "read", "encode", "Lkotlinx/serialization/json/JsonObject;", "decode", "obj", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechSettings {
    private static final String DOUBAO_KEY = "speech_doubao_credentials_encrypted";
    private static final String FUNASR_LANGUAGE = "speech_funasr_language";
    private static final String FUNASR_URL = "speech_funasr_url";
    private static final String KEY = "speech_choice";
    private static final String LIVE_LAST = "speech_live_last";
    private static final String SERVICE = "speech_system_service";
    private static final String SILENT = "speech_system_silent";
    public static final int SILENT_STRIKES = 2;
    private static final String STRIKES = "speech_system_silent_strikes";
    private static final String TYPE = "type";
    private final MutableStateFlow<SpeechChoice> _choice;
    private final MutableStateFlow<Boolean> _systemSilent;
    private final StateFlow<SpeechChoice> choice;
    private final KeyCipher cipher;
    private final SharedPreferences prefs;
    private final StateFlow<Boolean> systemSilent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SpeechSettings(SharedPreferences prefs, KeyCipher cipher) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.prefs = prefs;
        this.cipher = cipher;
        MutableStateFlow<SpeechChoice> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this._choice = MutableStateFlow;
        this.choice = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.valueOf(prefs.getBoolean(SILENT, false)));
        this._systemSilent = MutableStateFlow2;
        this.systemSilent = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public /* synthetic */ SpeechSettings(SharedPreferences sharedPreferences, KeyCipher keyCipher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, (i & 2) != 0 ? KeyCipherKt.KeystoreKeyCipher("mika-speech-keys") : keyCipher);
    }

    public final StateFlow<SpeechChoice> getChoice() {
        return this.choice;
    }

    public final boolean getHasDoubaoCredentials() {
        return this.prefs.contains(DOUBAO_KEY);
    }

    public final void saveDoubao$app_release(DoubaoCredentials credentials, String resourceId) {
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        if (!credentials.getValid() || !DoubaoProtocol.INSTANCE.getResources().contains(resourceId)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put(VoiceVendors.F_API_KEY, JsonElementKt.JsonPrimitive(credentials.getApiKey()));
        jsonObjectBuilder.put(VoiceVendors.F_APP_ID, JsonElementKt.JsonPrimitive(credentials.getAppId()));
        jsonObjectBuilder.put("accessKey", JsonElementKt.JsonPrimitive(credentials.getAccessKey()));
        byte[] bytes = jsonObjectBuilder.build().toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.getEncoder().encodeToString(this.cipher.encrypt(bytes));
        SpeechChoice.Doubao doubao = new SpeechChoice.Doubao(resourceId);
        this.prefs.edit().putString(DOUBAO_KEY, strEncodeToString).putString(KEY, encode(doubao).toString()).apply();
        this._choice.setValue(doubao);
    }

    public final DoubaoCredentials doubaoCredentials$app_release() {
        Object objM9749constructorimpl;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        try {
            Result.Companion companion = Result.INSTANCE;
            SpeechSettings speechSettings = this;
            String string = this.prefs.getString(DOUBAO_KEY, null);
            if (string == null) {
                return null;
            }
            Json.Companion companion2 = Json.INSTANCE;
            KeyCipher keyCipher = this.cipher;
            byte[] bArrDecode = Base64.getDecoder().decode(string);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            JsonObject jsonObject = JsonElementKt.getJsonObject(companion2.parseToJsonElement(new String(keyCipher.decrypt(bArrDecode), Charsets.UTF_8)));
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) VoiceVendors.F_API_KEY);
            String contentOrNull = (jsonElement == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive3);
            String str = "";
            if (contentOrNull == null) {
                contentOrNull = "";
            }
            JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) VoiceVendors.F_APP_ID);
            String contentOrNull2 = (jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive2);
            if (contentOrNull2 == null) {
                contentOrNull2 = "";
            }
            JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "accessKey");
            String contentOrNull3 = (jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive);
            if (contentOrNull3 != null) {
                str = contentOrNull3;
            }
            DoubaoCredentials doubaoCredentials = new DoubaoCredentials(contentOrNull, contentOrNull2, str);
            if (!doubaoCredentials.getValid()) {
                doubaoCredentials = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(doubaoCredentials);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (DoubaoCredentials) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final void clearDoubao() {
        this.prefs.edit().remove(DOUBAO_KEY).apply();
        if (this._choice.getValue() instanceof SpeechChoice.Doubao) {
            set(SpeechChoice.Off.INSTANCE);
        }
    }

    public final String getFunAsrUrl() {
        String string = this.prefs.getString(FUNASR_URL, null);
        if (string != null) {
            return FunAsrProtocol.INSTANCE.normalize(string);
        }
        return null;
    }

    public final AsrLanguage getFunAsrLanguage() {
        return AsrLanguage.INSTANCE.of(this.prefs.getString(FUNASR_LANGUAGE, null));
    }

    public static /* synthetic */ void saveFunAsr$default(SpeechSettings speechSettings, String str, AsrLanguage asrLanguage, int i, Object obj) {
        if ((i & 2) != 0) {
            asrLanguage = AsrLanguage.Auto;
        }
        speechSettings.saveFunAsr(str, asrLanguage);
    }

    public final void saveFunAsr(String url, AsrLanguage language) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(language, "language");
        String strNormalize = FunAsrProtocol.INSTANCE.normalize(url);
        if (strNormalize != null) {
            SpeechChoice.FunAsr funAsr = new SpeechChoice.FunAsr(strNormalize, language);
            SharedPreferences.Editor editorPutString = this.prefs.edit().putString(FUNASR_URL, funAsr.getUrl()).putString(FUNASR_LANGUAGE, language.getCode());
            SpeechChoice.FunAsr funAsr2 = funAsr;
            editorPutString.putString(KEY, encode(funAsr2).toString()).putString(LIVE_LAST, encode(funAsr2).toString()).apply();
            this._choice.setValue(funAsr);
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final boolean hasBailianKey(BailianRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        return this.prefs.contains(INSTANCE.bailianKeyName(region));
    }

    public final void saveBailian$app_release(String apiKey, SpeechChoice.Bailian choice) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(choice, "choice");
        if (!BailianProtocol.INSTANCE.validModel(choice.getModel()) || !Intrinsics.areEqual(BailianProtocol.INSTANCE.workspace(choice.getWorkspace()), choice.getWorkspace())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        String str = apiKey;
        if (!StringsKt.isBlank(str)) {
            Base64.Encoder encoder = Base64.getEncoder();
            KeyCipher keyCipher = this.cipher;
            byte[] bytes = StringsKt.trim((CharSequence) str).toString().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            editorEdit.putString(INSTANCE.bailianKeyName(choice.getRegion()), encoder.encodeToString(keyCipher.encrypt(bytes)));
        } else if (!hasBailianKey(choice.getRegion())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String string = encode(choice).toString();
        SharedPreferences.Editor editorPutString = editorEdit.putString(KEY, string).putString(LIVE_LAST, string);
        Companion companion = INSTANCE;
        editorPutString.putString(companion.bailianModelName(choice.getRegion()), choice.getModel()).putString(companion.bailianWorkspaceName(choice.getRegion()), choice.getWorkspace()).putString(companion.bailianLanguageName(choice.getRegion()), choice.getLanguage().getCode()).apply();
        this._choice.setValue(choice);
    }

    public final String bailianModel(BailianRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        String string = this.prefs.getString(INSTANCE.bailianModelName(region), null);
        if (string != null) {
            String str = BailianProtocol.INSTANCE.validModel(string) ? string : null;
            if (str != null) {
                return str;
            }
        }
        return BailianProtocol.DEFAULT_MODEL;
    }

    public final AsrLanguage bailianLanguage(BailianRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        return AsrLanguage.INSTANCE.of(this.prefs.getString(INSTANCE.bailianLanguageName(region), null));
    }

    public final String bailianWorkspace(BailianRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        String string = this.prefs.getString(INSTANCE.bailianWorkspaceName(region), null);
        String strWorkspace = string != null ? BailianProtocol.INSTANCE.workspace(string) : null;
        return strWorkspace == null ? "" : strWorkspace;
    }

    public final String bailianKey$app_release(BailianRegion region) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(region, "region");
        try {
            Result.Companion companion = Result.INSTANCE;
            SpeechSettings speechSettings = this;
            String string = this.prefs.getString(INSTANCE.bailianKeyName(region), null);
            if (string == null) {
                return null;
            }
            KeyCipher keyCipher = this.cipher;
            byte[] bArrDecode = Base64.getDecoder().decode(string);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            String str = new String(keyCipher.decrypt(bArrDecode), Charsets.UTF_8);
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final void clearBailian(BailianRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Companion companion = INSTANCE;
        editorEdit.remove(companion.bailianKeyName(region)).remove(companion.bailianModelName(region)).remove(companion.bailianWorkspaceName(region)).remove(companion.bailianLanguageName(region)).apply();
        SpeechChoice value = this._choice.getValue();
        SpeechChoice.Bailian bailian = value instanceof SpeechChoice.Bailian ? (SpeechChoice.Bailian) value : null;
        if ((bailian != null ? bailian.getRegion() : null) == region) {
            set(SpeechChoice.Off.INSTANCE);
        }
    }

    public final SpeechChoice getLastLive() {
        Object objM9749constructorimpl;
        SpeechChoice value;
        try {
            Result.Companion companion = Result.INSTANCE;
            SpeechSettings speechSettings = this;
            String string = this.prefs.getString(LIVE_LAST, null);
            if (string == null || (value = decode(JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(string)))) == null) {
                value = this._choice.getValue();
            }
            if (!(value instanceof SpeechChoice.FunAsr) && (!(value instanceof SpeechChoice.Bailian) || !hasBailianKey(((SpeechChoice.Bailian) value).getRegion()))) {
                value = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(value);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (SpeechChoice) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final boolean getHasLive() {
        return getLastLive() != null;
    }

    public final LegacySpeechSnapshot legacySnapshot$app_release() {
        SpeechChoice value = this._choice.getValue();
        DoubaoCredentials doubaoCredentialsDoubaoCredentials$app_release = doubaoCredentials$app_release();
        if (getHasDoubaoCredentials() && doubaoCredentialsDoubaoCredentials$app_release == null) {
            throw new IllegalStateException("Legacy Doubao credentials are unreadable".toString());
        }
        VoiceCredentials voiceCredentials = doubaoCredentialsDoubaoCredentials$app_release != null ? new VoiceCredentials(doubaoCredentialsDoubaoCredentials$app_release.getApiKey(), doubaoCredentialsDoubaoCredentials$app_release.getAppId(), doubaoCredentialsDoubaoCredentials$app_release.getAccessKey()) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        EnumEntries<BailianRegion> entries = BailianRegion.getEntries();
        ArrayList arrayList = new ArrayList();
        for (BailianRegion bailianRegion : entries) {
            SpeechChoice.Bailian bailian = value instanceof SpeechChoice.Bailian ? (SpeechChoice.Bailian) value : null;
            if (bailian == null || bailian.getRegion() != bailianRegion) {
                bailian = null;
            }
            boolean zHasBailianKey = hasBailianKey(bailianRegion);
            String strBailianKey$app_release = zHasBailianKey ? bailianKey$app_release(bailianRegion) : null;
            if (zHasBailianKey && strBailianKey$app_release == null) {
                throw new IllegalStateException("Legacy Bailian credentials are unreadable".toString());
            }
            if (strBailianKey$app_release != null) {
                linkedHashMap.put(bailianRegion, new VoiceCredentials(strBailianKey$app_release, null, null, 6, null));
            }
            if (bailian == null && !zHasBailianKey) {
                bailian = null;
            } else if (bailian == null) {
                bailian = new SpeechChoice.Bailian(bailianModel(bailianRegion), bailianRegion, bailianWorkspace(bailianRegion), bailianLanguage(bailianRegion));
            }
            if (bailian != null) {
                arrayList.add(bailian);
            }
        }
        ArrayList arrayList2 = arrayList;
        String funAsrUrl = getFunAsrUrl();
        return new LegacySpeechSnapshot(value, CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(funAsrUrl != null ? new SpeechChoice.FunAsr(funAsrUrl, getFunAsrLanguage()) : null), (Iterable) arrayList2), (Iterable) CollectionsKt.listOfNotNull(getLastLive()))), voiceCredentials, linkedHashMap);
    }

    public final StateFlow<Boolean> getSystemSilent() {
        return this.systemSilent;
    }

    public final void set(SpeechChoice choice) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        boolean z = Intrinsics.areEqual(choice, SpeechChoice.System.INSTANCE) || Intrinsics.areEqual(choice, SpeechChoice.Auto.INSTANCE);
        SharedPreferences.Editor editorPutString = this.prefs.edit().putString(KEY, encode(choice).toString());
        if (z) {
            editorPutString.remove(SILENT).remove(STRIKES);
        }
        editorPutString.apply();
        this._choice.setValue(choice);
        if (z) {
            this._systemSilent.setValue(false);
        }
    }

    public final void retrySystem() {
        this.prefs.edit().remove(SILENT).remove(STRIKES).apply();
        this._systemSilent.setValue(false);
    }

    public final void noteSystemSilent() {
        int i = this.prefs.getInt(STRIKES, 0) + 1;
        SharedPreferences.Editor editorPutInt = this.prefs.edit().putInt(STRIKES, i);
        if (i >= 2) {
            editorPutInt.putBoolean(SILENT, true);
        }
        editorPutInt.apply();
        if (i >= 2) {
            this._systemSilent.setValue(true);
        }
    }

    public final String getSystemService() {
        return this.prefs.getString(SERVICE, null);
    }

    public static /* synthetic */ void noteSystemAnswered$default(SpeechSettings speechSettings, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        speechSettings.noteSystemAnswered(str);
    }

    public final void noteSystemAnswered(String service) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        boolean z = false;
        boolean z2 = true;
        if (this.prefs.getInt(STRIKES, 0) != 0) {
            editorEdit.remove(STRIKES);
            z = true;
        }
        if (Intrinsics.areEqual(service, getSystemService())) {
            z2 = z;
        } else if (service == null) {
            editorEdit.remove(SERVICE);
        } else {
            editorEdit.putString(SERVICE, service);
        }
        if (z2) {
            editorEdit.apply();
        }
    }

    private final SpeechChoice read() {
        Object objM9749constructorimpl;
        String string = this.prefs.getString(KEY, null);
        if (string == null) {
            return SpeechChoice.Auto.INSTANCE;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SpeechSettings speechSettings = this;
            objM9749constructorimpl = Result.m9749constructorimpl(decode(JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(string))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        SpeechChoice speechChoice = (SpeechChoice) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        return speechChoice == null ? SpeechChoice.Auto.INSTANCE : speechChoice;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e2  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final SpeechChoice decode(JsonObject obj) {
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonPrimitive jsonPrimitive2;
        String contentOrNull2;
        String strNormalize;
        JsonPrimitive jsonPrimitive3;
        TranscribeMethod next;
        TranscribeMethod transcribeMethod;
        String strName;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive4;
        JsonPrimitive jsonPrimitive5;
        JsonPrimitive jsonPrimitive6;
        String contentOrNull3;
        BailianRegion next2;
        BailianRegion bailianRegion;
        JsonElement jsonElement2;
        String contentOrNull4;
        String strWorkspace;
        JsonElement jsonElement3;
        String contentOrNull5;
        AsrLanguage asrLanguageOf;
        JsonPrimitive jsonPrimitive7;
        JsonPrimitive jsonPrimitive8;
        String strName2;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitive9;
        JsonPrimitive jsonPrimitive10;
        JsonPrimitive jsonPrimitive11;
        JsonElement jsonElement5 = (JsonElement) obj.get(TYPE);
        SpeechChoice.Doubao doubao = null;
        bailian = null;
        bailian = null;
        SpeechChoice.Bailian bailian = null;
        provider = null;
        provider = null;
        SpeechChoice.Provider provider = null;
        contentOrNull = null;
        String contentOrNull6 = null;
        funAsr = null;
        funAsr = null;
        funAsr = null;
        SpeechChoice.FunAsr funAsr = null;
        doubao = null;
        doubao = null;
        doubao = null;
        String contentOrNull7 = (jsonElement5 == null || (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive11);
        if (contentOrNull7 == null) {
            return null;
        }
        switch (contentOrNull7.hashCode()) {
            case -1325958522:
                if (!contentOrNull7.equals("doubao")) {
                    return null;
                }
                JsonElement jsonElement6 = (JsonElement) obj.get("resourceId");
                if (jsonElement6 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement6)) != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                    if (!DoubaoProtocol.INSTANCE.getResources().contains(contentOrNull)) {
                        contentOrNull = null;
                    }
                    if (contentOrNull != null) {
                        doubao = new SpeechChoice.Doubao(contentOrNull);
                    }
                }
                return doubao;
            case -1263368031:
                if (!contentOrNull7.equals("funasr")) {
                    return null;
                }
                JsonElement jsonElement7 = (JsonElement) obj.get(ImagesContract.URL);
                if (jsonElement7 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement7)) != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null && (strNormalize = FunAsrProtocol.INSTANCE.normalize(contentOrNull2)) != null) {
                    AsrLanguage.Companion companion = AsrLanguage.INSTANCE;
                    JsonElement jsonElement8 = (JsonElement) obj.get("language");
                    if (jsonElement8 != null && (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement8)) != null) {
                        contentOrNull6 = JsonElementKt.getContentOrNull(jsonPrimitive3);
                    }
                    funAsr = new SpeechChoice.FunAsr(strNormalize, companion.of(contentOrNull6));
                }
                return funAsr;
            case -987494927:
                if (!contentOrNull7.equals("provider")) {
                    return null;
                }
                JsonElement jsonElement9 = (JsonElement) obj.get("providerId");
                String contentOrNull8 = (jsonElement9 == null || (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement9)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive6);
                JsonElement jsonElement10 = (JsonElement) obj.get(ProviderStore.USE_MODEL);
                String contentOrNull9 = (jsonElement10 == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement10)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive5);
                Iterator<TranscribeMethod> it = TranscribeMethod.getEntries().iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                        strName = next.name();
                        jsonElement = (JsonElement) obj.get("method");
                    } else {
                        next = null;
                    }
                    transcribeMethod = next;
                    if (contentOrNull8 != null && contentOrNull9 != null && transcribeMethod != null) {
                        provider = new SpeechChoice.Provider(contentOrNull8, contentOrNull9, transcribeMethod);
                    }
                    return provider;
                } while (!Intrinsics.areEqual(strName, (jsonElement == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive4)));
                transcribeMethod = next;
                if (contentOrNull8 != null) {
                    provider = new SpeechChoice.Provider(contentOrNull8, contentOrNull9, transcribeMethod);
                }
                return provider;
            case -887328209:
                if (contentOrNull7.equals("system")) {
                    return SpeechChoice.System.INSTANCE;
                }
                return null;
            case -341633676:
                if (!contentOrNull7.equals("bailian")) {
                    return null;
                }
                JsonElement jsonElement11 = (JsonElement) obj.get(ProviderStore.USE_MODEL);
                if (jsonElement11 == null || (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement11)) == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive10)) == null || !BailianProtocol.INSTANCE.validModel(contentOrNull3)) {
                    contentOrNull3 = null;
                }
                Iterator<BailianRegion> it2 = BailianRegion.getEntries().iterator();
                do {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        strName2 = next2.name();
                        jsonElement4 = (JsonElement) obj.get(VoiceVendors.F_REGION);
                    } else {
                        next2 = null;
                    }
                    bailianRegion = next2;
                    BailianProtocol.Companion companion2 = BailianProtocol.INSTANCE;
                    jsonElement2 = (JsonElement) obj.get(VoiceVendors.F_WORKSPACE);
                    if (jsonElement2 != null || (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) {
                        contentOrNull4 = null;
                    } else {
                        contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive8);
                    }
                    if (contentOrNull4 == null) {
                        contentOrNull4 = "";
                    }
                    strWorkspace = companion2.workspace(contentOrNull4);
                    AsrLanguage.Companion companion3 = AsrLanguage.INSTANCE;
                    jsonElement3 = (JsonElement) obj.get("language");
                    if (jsonElement3 != null || (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) {
                        contentOrNull5 = null;
                    } else {
                        contentOrNull5 = JsonElementKt.getContentOrNull(jsonPrimitive7);
                    }
                    asrLanguageOf = companion3.of(contentOrNull5);
                    if (contentOrNull3 != null && bailianRegion != null && strWorkspace != null) {
                        bailian = new SpeechChoice.Bailian(contentOrNull3, bailianRegion, strWorkspace, asrLanguageOf);
                    }
                    return bailian;
                } while (!Intrinsics.areEqual(strName2, (jsonElement4 == null || (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive9)));
                bailianRegion = next2;
                BailianProtocol.Companion companion4 = BailianProtocol.INSTANCE;
                jsonElement2 = (JsonElement) obj.get(VoiceVendors.F_WORKSPACE);
                if (jsonElement2 != null) {
                    contentOrNull4 = null;
                } else {
                    contentOrNull4 = null;
                }
                if (contentOrNull4 == null) {
                    contentOrNull4 = "";
                }
                strWorkspace = companion4.workspace(contentOrNull4);
                AsrLanguage.Companion companion5 = AsrLanguage.INSTANCE;
                jsonElement3 = (JsonElement) obj.get("language");
                if (jsonElement3 != null) {
                    contentOrNull5 = null;
                } else {
                    contentOrNull5 = null;
                }
                asrLanguageOf = companion5.of(contentOrNull5);
                if (contentOrNull3 != null) {
                    bailian = new SpeechChoice.Bailian(contentOrNull3, bailianRegion, strWorkspace, asrLanguageOf);
                }
                return bailian;
            case 109935:
                if (contentOrNull7.equals("off")) {
                    return SpeechChoice.Off.INSTANCE;
                }
                return null;
            case 3005871:
                if (contentOrNull7.equals(DebugKt.DEBUG_PROPERTY_VALUE_AUTO)) {
                    return SpeechChoice.Auto.INSTANCE;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: compiled from: SpeechChoice.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechSettings$Companion;", "", "<init>", "()V", "KEY", "", "DOUBAO_KEY", "FUNASR_URL", "LIVE_LAST", "bailianKeyName", VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", "bailianModelName", "bailianWorkspaceName", "bailianLanguageName", "FUNASR_LANGUAGE", "TYPE", "SILENT", "STRIKES", "SERVICE", "SILENT_STRIKES", "", "get", "Lcom/wangzan101/mika/voice/SpeechSettings;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String bailianKeyName(BailianRegion region) {
            String lowerCase = region.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return "speech_bailian_key_encrypted_" + lowerCase;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String bailianModelName(BailianRegion region) {
            String lowerCase = region.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return "speech_bailian_model_" + lowerCase;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String bailianWorkspaceName(BailianRegion region) {
            String lowerCase = region.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return "speech_bailian_workspace_" + lowerCase;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String bailianLanguageName(BailianRegion region) {
            String lowerCase = region.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return "speech_bailian_language_" + lowerCase;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final SpeechSettings get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(FeatureFlags.PREFS, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new SpeechSettings(sharedPreferences, null, 2, 0 == true ? 1 : 0);
        }
    }

    private final JsonObject encode(SpeechChoice choice) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (Intrinsics.areEqual(choice, SpeechChoice.Auto.INSTANCE)) {
            jsonObjectBuilder.put(TYPE, JsonElementKt.JsonPrimitive(DebugKt.DEBUG_PROPERTY_VALUE_AUTO));
        } else if (Intrinsics.areEqual(choice, SpeechChoice.System.INSTANCE)) {
            jsonObjectBuilder.put(TYPE, JsonElementKt.JsonPrimitive("system"));
        } else if (Intrinsics.areEqual(choice, SpeechChoice.Off.INSTANCE)) {
            jsonObjectBuilder.put(TYPE, JsonElementKt.JsonPrimitive("off"));
        } else if (choice instanceof SpeechChoice.Doubao) {
            jsonObjectBuilder.put(TYPE, JsonElementKt.JsonPrimitive("doubao"));
            jsonObjectBuilder.put("resourceId", JsonElementKt.JsonPrimitive(((SpeechChoice.Doubao) choice).getResourceId()));
        } else if (choice instanceof SpeechChoice.FunAsr) {
            jsonObjectBuilder.put(TYPE, JsonElementKt.JsonPrimitive("funasr"));
            SpeechChoice.FunAsr funAsr = (SpeechChoice.FunAsr) choice;
            jsonObjectBuilder.put(ImagesContract.URL, JsonElementKt.JsonPrimitive(funAsr.getUrl()));
            if (funAsr.getLanguage() != AsrLanguage.Auto) {
                jsonObjectBuilder.put("language", JsonElementKt.JsonPrimitive(funAsr.getLanguage().getCode()));
            }
            Unit unit = Unit.INSTANCE;
        } else if (choice instanceof SpeechChoice.Bailian) {
            jsonObjectBuilder.put(TYPE, JsonElementKt.JsonPrimitive("bailian"));
            SpeechChoice.Bailian bailian = (SpeechChoice.Bailian) choice;
            jsonObjectBuilder.put(ProviderStore.USE_MODEL, JsonElementKt.JsonPrimitive(bailian.getModel()));
            jsonObjectBuilder.put(VoiceVendors.F_REGION, JsonElementKt.JsonPrimitive(bailian.getRegion().name()));
            if (bailian.getWorkspace().length() > 0) {
                jsonObjectBuilder.put(VoiceVendors.F_WORKSPACE, JsonElementKt.JsonPrimitive(bailian.getWorkspace()));
            }
            if (bailian.getLanguage() != AsrLanguage.Auto) {
                jsonObjectBuilder.put("language", JsonElementKt.JsonPrimitive(bailian.getLanguage().getCode()));
            }
            Unit unit2 = Unit.INSTANCE;
        } else {
            if (!(choice instanceof SpeechChoice.Provider)) {
                throw new NoWhenBranchMatchedException();
            }
            jsonObjectBuilder.put(TYPE, JsonElementKt.JsonPrimitive("provider"));
            SpeechChoice.Provider provider = (SpeechChoice.Provider) choice;
            jsonObjectBuilder.put("providerId", JsonElementKt.JsonPrimitive(provider.getProviderId()));
            jsonObjectBuilder.put(ProviderStore.USE_MODEL, JsonElementKt.JsonPrimitive(provider.getModel()));
            jsonObjectBuilder.put("method", JsonElementKt.JsonPrimitive(provider.getMethod().name()));
        }
        return jsonObjectBuilder.build();
    }
}
