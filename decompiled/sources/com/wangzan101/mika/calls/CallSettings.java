package com.wangzan101.mika.calls;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Base64;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.KeyCipher;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CallSettings.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nJ\u001d\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u001aJ\r\u0010\u001b\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u001cJ\u001e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fJ\u000f\u0010\"\u001a\u0004\u0018\u00010#H\u0000¢\u0006\u0002\b$J\b\u0010%\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/calls/CallSettings;", "", "prefs", "Landroid/content/SharedPreferences;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Landroid/content/SharedPreferences;Lcom/wangzan101/mika/settings/KeyCipher;)V", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/calls/CallConfig;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "credentialsRevision", "", "getCredentialsRevision$app_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "save", "config", "mirrorRealtimeState", "", "credentialsConfigured", "", "audioVerified", "mirrorRealtimeState$app_release", "authorizeBackgroundStandby", "authorizeBackgroundStandby$app_release", "saveCredentials", VoiceVendors.F_APP_ID, "", "accessKey", VoiceVendors.F_API_KEY, "readLegacyCredentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "readLegacyCredentials$app_release", "read", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallSettings {
    public static final String BACKGROUND_AUTHORIZED = "background_standby_authorized";
    private static final String CREDENTIALS = "volc_credentials_v1";
    private final KeyCipher cipher;
    private final MutableStateFlow<Long> credentialsRevision;
    private final MutableStateFlow<CallConfig> mutable;
    private final SharedPreferences prefs;
    private final StateFlow<CallConfig> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public CallSettings(SharedPreferences prefs, KeyCipher cipher) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.prefs = prefs;
        this.cipher = cipher;
        MutableStateFlow<CallConfig> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.credentialsRevision = StateFlowKt.MutableStateFlow(0L);
    }

    public /* synthetic */ CallSettings(SharedPreferences sharedPreferences, KeyCipher keyCipher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, (i & 2) != 0 ? KeyCipherKt.KeystoreKeyCipher("mika-volc-realtime-calls") : keyCipher);
    }

    public final StateFlow<CallConfig> getState() {
        return this.state;
    }

    public final MutableStateFlow<Long> getCredentialsRevision$app_release() {
        return this.credentialsRevision;
    }

    public final synchronized CallConfig save(CallConfig config) {
        CallConfig callConfigCopy;
        Intrinsics.checkNotNullParameter(config, "config");
        CallConfig callConfig = new CallConfig(false, false, null, null, 0, null, false, false, false, null, null, null, 0, null, null, null, null, false, null, 524287, null);
        CallConfig value = this.mutable.getValue();
        if (config.getDefaultOutgoingSimId() != null && !CallPolicy.INSTANCE.isRememberedSimId(config.getDefaultOutgoingSimId())) {
            throw new IllegalArgumentException("保存的拨号 SIM 无效，请重新选择".toString());
        }
        if (config.getAllowedIncomingNumbers().size() > 100) {
            throw new IllegalArgumentException("最多可设置 100 个来电号码".toString());
        }
        Set<String> allowedIncomingNumbers = config.getAllowedIncomingNumbers();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allowedIncomingNumbers, 10));
        Iterator<T> it = allowedIncomingNumbers.iterator();
        while (it.hasNext()) {
            String strIncomingNumber = CallPolicy.INSTANCE.incomingNumber((String) it.next());
            if (strIncomingNumber == null) {
                throw new IllegalArgumentException("自动接听名单中包含无效号码".toString());
            }
            arrayList.add(strIncomingNumber);
        }
        CallPolicy callPolicy = CallPolicy.INSTANCE;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(callPolicy.incomingMatchKey((String) obj))) {
                arrayList2.add(obj);
            }
        }
        Set<String> set = CollectionsKt.toSet(arrayList2);
        if (config.getBypassIncomingNumbers().size() > 100) {
            throw new IllegalArgumentException("最多可设置 100 个本人接听号码".toString());
        }
        Set<String> bypassIncomingNumbers = config.getBypassIncomingNumbers();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(bypassIncomingNumbers, 10));
        Iterator<T> it2 = bypassIncomingNumbers.iterator();
        while (it2.hasNext()) {
            String strIncomingNumber2 = CallPolicy.INSTANCE.incomingNumber((String) it2.next());
            if (strIncomingNumber2 == null) {
                throw new IllegalArgumentException("本人接听名单中包含无效号码".toString());
            }
            arrayList3.add(strIncomingNumber2);
        }
        CallPolicy callPolicy2 = CallPolicy.INSTANCE;
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (hashSet2.add(callPolicy2.incomingMatchKey((String) obj2))) {
                arrayList4.add(obj2);
            }
        }
        Set<String> set2 = CollectionsKt.toSet(arrayList4);
        if (config.getGreeting().length() > 180) {
            throw new IllegalArgumentException("开场白过长".toString());
        }
        if (config.getSystemPrompt().length() > 1200) {
            throw new IllegalArgumentException("通话说明过长".toString());
        }
        if (!new Regex("[A-Za-z0-9_-]{1,100}").matches(config.getActiveVoiceProfileId())) {
            throw new IllegalArgumentException("实时语音配置无效".toString());
        }
        String string = StringsKt.trim((CharSequence) config.getSpeaker()).toString();
        if (StringsKt.isBlank(string)) {
            string = callConfig.getSpeaker();
        }
        String str = string;
        if (str.length() <= 100) {
            String str2 = str;
            for (int i = 0; i < str2.length(); i++) {
                char cCharAt = str2.charAt(i);
                if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && (('0' > cCharAt || cCharAt >= ':') && !StringsKt.contains$default((CharSequence) "_-", cCharAt, false, 2, (Object) null)))) {
                }
            }
            boolean z = config.getAudioVerified() && config.getAudioMode() == value.getAudioMode();
            Long autoAnswerPausedUntilMs = config.getAutoAnswerPausedUntilMs();
            callConfigCopy = config.copy((393215 & 1) != 0 ? config.enabled : false, (393215 & 2) != 0 ? config.autoAnswer : config.getEnabled() && z && config.getAutoAnswer(), (393215 & 4) != 0 ? config.incomingScope : null, (393215 & 8) != 0 ? config.allowedIncomingNumbers : set, (393215 & 16) != 0 ? config.maxCallSeconds : CallPolicy.INSTANCE.clampCallSeconds(config.getMaxCallSeconds()), (393215 & 32) != 0 ? config.audioMode : null, (393215 & 64) != 0 ? config.audioVerified : z, (393215 & 128) != 0 ? config.credentialsConfigured : config.getCredentialsConfigured(), (393215 & 256) != 0 ? config.summaryEnabled : false, (393215 & 512) != 0 ? config.greeting : StringsKt.trim((CharSequence) config.getGreeting()).toString(), (393215 & 1024) != 0 ? config.systemPrompt : StringsKt.trim((CharSequence) config.getSystemPrompt()).toString(), (393215 & 2048) != 0 ? config.speaker : str, (393215 & 4096) != 0 ? config.autoAnswerDelaySeconds : RangesKt.coerceIn(config.getAutoAnswerDelaySeconds(), 3, 15), (393215 & 8192) != 0 ? config.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? config.bypassIncomingNumbers : set2, (393215 & 32768) != 0 ? config.autoAnswerPausedUntilMs : (autoAnswerPausedUntilMs == null || autoAnswerPausedUntilMs.longValue() <= System.currentTimeMillis()) ? null : autoAnswerPausedUntilMs, (393215 & 65536) != 0 ? config.activeVoiceProfileId : null, (393215 & 131072) != 0 ? config.backgroundStandbyAuthorized : value.getBackgroundStandbyAuthorized$app_release() && config.getEnabled() && z && config.getAutoAnswer(), (393215 & 262144) != 0 ? config.allowedCallTypes : null);
            SharedPreferences.Editor editorPutString = this.prefs.edit().putBoolean(PocketGuardManager.ENABLED, callConfigCopy.getEnabled()).putBoolean("summary_enabled", callConfigCopy.getSummaryEnabled()).putBoolean("auto_answer", callConfigCopy.getAutoAnswer()).putBoolean(BACKGROUND_AUTHORIZED, callConfigCopy.getBackgroundStandbyAuthorized$app_release()).putInt("auto_answer_delay_seconds", callConfigCopy.getAutoAnswerDelaySeconds()).putString("default_outgoing_sim_id", callConfigCopy.getDefaultOutgoingSimId()).putBoolean("allow_all", callConfigCopy.getIncomingScope() == IncomingScope.ALL).putString("incoming_scope", callConfigCopy.getIncomingScope().name());
            Set<IncomingCallType> allowedCallTypes = callConfigCopy.getAllowedCallTypes();
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(allowedCallTypes, 10));
            Iterator<T> it3 = allowedCallTypes.iterator();
            while (it3.hasNext()) {
                arrayList5.add(((IncomingCallType) it3.next()).name());
            }
            SharedPreferences.Editor editorPutStringSet = editorPutString.putStringSet("incoming_types", CollectionsKt.toSet(arrayList5)).putStringSet("allowlist", set).putStringSet("bypass_incoming", set2);
            Long autoAnswerPausedUntilMs2 = callConfigCopy.getAutoAnswerPausedUntilMs();
            SharedPreferences.Editor editorPutString2 = editorPutStringSet.putLong("auto_answer_paused_until_ms", autoAnswerPausedUntilMs2 != null ? autoAnswerPausedUntilMs2.longValue() : 0L).putInt("max_seconds", callConfigCopy.getMaxCallSeconds()).putString("audio_mode", callConfigCopy.getAudioMode().name());
            String str3 = Build.FINGERPRINT;
            if (!callConfigCopy.getAudioVerified()) {
                str3 = null;
            }
            boolean zCommit = editorPutString2.putString("audio_verified_build", str3).putString("greeting", callConfigCopy.getGreeting()).putString(PageDialog.PROMPT, callConfigCopy.getSystemPrompt()).putString("speaker", callConfigCopy.getSpeaker()).putString("active_voice_profile_id", callConfigCopy.getActiveVoiceProfileId()).commit();
            this.mutable.setValue(zCommit ? callConfigCopy : value.copy((393215 & 1) != 0 ? value.enabled : callConfigCopy.getEnabled() && value.getEnabled(), (393215 & 2) != 0 ? value.autoAnswer : false, (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : false, (393215 & 128) != 0 ? value.credentialsConfigured : false, (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
            if (!zCommit) {
                throw new IllegalStateException("无法保存电话设置".toString());
            }
        }
        throw new IllegalArgumentException("无效的火山音色编号".toString());
        return callConfigCopy;
    }

    public final synchronized void mirrorRealtimeState$app_release(boolean credentialsConfigured, boolean audioVerified) {
        CallConfig value = this.mutable.getValue();
        if (value.getCredentialsConfigured() == credentialsConfigured && value.getAudioVerified() == audioVerified) {
            return;
        }
        save(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : value.getEnabled() && audioVerified && value.getAutoAnswer(), (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : audioVerified, (393215 & 128) != 0 ? value.credentialsConfigured : credentialsConfigured, (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : false, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
    }

    public final synchronized boolean authorizeBackgroundStandby$app_release() {
        CallConfig value = this.mutable.getValue();
        if (value.getEnabled() && value.getAutoAnswer() && value.getAudioVerified() && value.getCredentialsConfigured()) {
            if (value.getBackgroundStandbyAuthorized$app_release()) {
                return true;
            }
            if (!this.prefs.edit().putBoolean(BACKGROUND_AUTHORIZED, true).commit()) {
                return false;
            }
            this.mutable.setValue(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : false, (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : false, (393215 & 128) != 0 ? value.credentialsConfigured : false, (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : true, (393215 & 262144) != 0 ? value.allowedCallTypes : null));
            return true;
        }
        return false;
    }

    public final synchronized void saveCredentials(String appId, String accessKey, String apiKey) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        String string = StringsKt.trim((CharSequence) appId).toString();
        String string2 = StringsKt.trim((CharSequence) accessKey).toString();
        String string3 = StringsKt.trim((CharSequence) apiKey).toString();
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{string, string2, string3});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            for (String str : listListOf) {
                if (str.length() <= 1024) {
                    String str2 = str;
                    for (int i = 0; i < str2.length(); i++) {
                        char cCharAt = str2.charAt(i);
                        if ('!' <= cCharAt && cCharAt < 127) {
                        }
                    }
                }
                throw new IllegalArgumentException("火山凭据格式无效".toString());
            }
        }
        boolean z = string.length() == 0 && string2.length() == 0 && string3.length() == 0;
        if (!z && ((string3.length() <= 0 || string.length() != 0 || string2.length() != 0) && (string3.length() != 0 || string.length() <= 0 || string2.length() <= 0))) {
            throw new IllegalArgumentException("请仅填写 API Key，或同时填写旧版 App ID 和 Access Key".toString());
        }
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        if (z) {
            editorEdit.remove(CREDENTIALS).putBoolean("auto_answer", false).putBoolean(BACKGROUND_AUTHORIZED, false);
        } else {
            byte[] bytes = (string3 + StringUtils.LF + string + StringUtils.LF + string2).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            try {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    CallSettings callSettings = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(this.cipher.encrypt(bytes));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) == null) {
                    editorEdit.putString(CREDENTIALS, Base64.encodeToString((byte[]) objM9749constructorimpl, 2));
                    ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                } else {
                    throw new IllegalStateException("无法加密火山凭据".toString());
                }
            } catch (Throwable th2) {
                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                throw th2;
            }
        }
        boolean zCommit = editorEdit.commit();
        if (zCommit || z) {
            MutableStateFlow<CallConfig> mutableStateFlow = this.mutable;
            CallConfig value = mutableStateFlow.getValue();
            mutableStateFlow.setValue(value.copy((393215 & 1) != 0 ? value.enabled : false, (393215 & 2) != 0 ? value.autoAnswer : !z && this.mutable.getValue().getAutoAnswer(), (393215 & 4) != 0 ? value.incomingScope : null, (393215 & 8) != 0 ? value.allowedIncomingNumbers : null, (393215 & 16) != 0 ? value.maxCallSeconds : 0, (393215 & 32) != 0 ? value.audioMode : null, (393215 & 64) != 0 ? value.audioVerified : false, (393215 & 128) != 0 ? value.credentialsConfigured : !z, (393215 & 256) != 0 ? value.summaryEnabled : false, (393215 & 512) != 0 ? value.greeting : null, (393215 & 1024) != 0 ? value.systemPrompt : null, (393215 & 2048) != 0 ? value.speaker : null, (393215 & 4096) != 0 ? value.autoAnswerDelaySeconds : 0, (393215 & 8192) != 0 ? value.defaultOutgoingSimId : null, (393215 & 16384) != 0 ? value.bypassIncomingNumbers : null, (393215 & 32768) != 0 ? value.autoAnswerPausedUntilMs : null, (393215 & 65536) != 0 ? value.activeVoiceProfileId : null, (393215 & 131072) != 0 ? value.backgroundStandbyAuthorized : !z && this.mutable.getValue().getBackgroundStandbyAuthorized$app_release(), (393215 & 262144) != 0 ? value.allowedCallTypes : null));
            MutableStateFlow<Long> mutableStateFlow2 = this.credentialsRevision;
            mutableStateFlow2.setValue(Long.valueOf(mutableStateFlow2.getValue().longValue() + 1));
        }
        if (!zCommit) {
            throw new IllegalStateException("无法保存火山凭据".toString());
        }
    }

    public final synchronized VolcRealtimeCredentials readLegacyCredentials$app_release() {
        String string = this.prefs.getString(CREDENTIALS, null);
        if (string == null) {
            return null;
        }
        KeyCipher keyCipher = this.cipher;
        byte[] bArrDecode = Base64.decode(string, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        byte[] bArrDecrypt = keyCipher.decrypt(bArrDecode);
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) new String(bArrDecrypt, Charsets.UTF_8), new char[]{'\n'}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 3) {
                VolcRealtimeCredentials volcRealtimeCredentials = new VolcRealtimeCredentials((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2));
                VolcRealtimeCredentials volcRealtimeCredentials2 = volcRealtimeCredentials.getValid() ? volcRealtimeCredentials : null;
                ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
                return volcRealtimeCredentials2;
            }
            ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
            return null;
        } catch (Throwable th) {
            ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5 A[Catch: all -> 0x0317, TryCatch #1 {all -> 0x0317, blocks: (B:3:0x0002, B:5:0x0041, B:12:0x0052, B:18:0x0061, B:20:0x0069, B:24:0x0078, B:26:0x009d, B:27:0x00a7, B:29:0x00ad, B:33:0x00c0, B:35:0x00c4, B:44:0x00db, B:46:0x00e9, B:47:0x00ed, B:48:0x00fa, B:50:0x0100, B:51:0x0110, B:53:0x0116, B:57:0x0129, B:59:0x012d, B:60:0x0131, B:62:0x0147, B:63:0x014b, B:64:0x015a, B:66:0x0160, B:68:0x016c, B:69:0x0170, B:70:0x0184, B:72:0x018a, B:74:0x019b, B:75:0x019f, B:77:0x01bd, B:78:0x01c1, B:79:0x01d0, B:81:0x01d6, B:83:0x01e2, B:84:0x01e6, B:85:0x01fa, B:87:0x0200, B:89:0x0211, B:90:0x0215, B:94:0x0245, B:96:0x025f, B:104:0x0280, B:110:0x028c, B:114:0x02a7, B:117:0x02bc, B:121:0x02d2, B:123:0x02e6, B:128:0x02fc, B:130:0x0305, B:103:0x0276, B:98:0x0265, B:39:0x00cb, B:41:0x00d5, B:42:0x00d8, B:100:0x026a), top: B:141:0x0002, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8 A[Catch: all -> 0x0317, TryCatch #1 {all -> 0x0317, blocks: (B:3:0x0002, B:5:0x0041, B:12:0x0052, B:18:0x0061, B:20:0x0069, B:24:0x0078, B:26:0x009d, B:27:0x00a7, B:29:0x00ad, B:33:0x00c0, B:35:0x00c4, B:44:0x00db, B:46:0x00e9, B:47:0x00ed, B:48:0x00fa, B:50:0x0100, B:51:0x0110, B:53:0x0116, B:57:0x0129, B:59:0x012d, B:60:0x0131, B:62:0x0147, B:63:0x014b, B:64:0x015a, B:66:0x0160, B:68:0x016c, B:69:0x0170, B:70:0x0184, B:72:0x018a, B:74:0x019b, B:75:0x019f, B:77:0x01bd, B:78:0x01c1, B:79:0x01d0, B:81:0x01d6, B:83:0x01e2, B:84:0x01e6, B:85:0x01fa, B:87:0x0200, B:89:0x0211, B:90:0x0215, B:94:0x0245, B:96:0x025f, B:104:0x0280, B:110:0x028c, B:114:0x02a7, B:117:0x02bc, B:121:0x02d2, B:123:0x02e6, B:128:0x02fc, B:130:0x0305, B:103:0x0276, B:98:0x0265, B:39:0x00cb, B:41:0x00d5, B:42:0x00d8, B:100:0x026a), top: B:141:0x0002, inners: #0 }] */
    private final CallConfig read() {
        Object objM9749constructorimpl;
        IncomingScope incomingScope;
        IncomingScope incomingScope2;
        CallAudioMode audioMode;
        Object objM9749constructorimpl2;
        String str;
        IncomingCallType next;
        IncomingScope next2;
        try {
            Result.Companion companion = Result.INSTANCE;
            CallSettings callSettings = this;
            CallConfig callConfig = new CallConfig(false, false, null, null, 0, null, false, false, false, null, null, null, 0, null, null, null, null, false, null, 524287, null);
            boolean z = this.prefs.getBoolean(PocketGuardManager.ENABLED, false);
            String string = this.prefs.getString("audio_verified_build", null);
            boolean z2 = string != null && Intrinsics.areEqual(string, Build.FINGERPRINT);
            boolean z3 = z && z2 && this.prefs.getBoolean("auto_answer", false);
            boolean z4 = z && z2 && this.prefs.getBoolean("auto_answer", false) && this.prefs.getBoolean(BACKGROUND_AUTHORIZED, false);
            int iCoerceIn = RangesKt.coerceIn(this.prefs.getInt("auto_answer_delay_seconds", callConfig.getAutoAnswerDelaySeconds()), 3, 15);
            String string2 = this.prefs.getString("default_outgoing_sim_id", null);
            String string3 = this.prefs.getString("incoming_scope", null);
            if (string3 != null) {
                Iterator<IncomingScope> it = IncomingScope.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!Intrinsics.areEqual(next2.name(), string3));
                IncomingScope incomingScope3 = next2;
                if (incomingScope3 == null) {
                    incomingScope3 = IncomingScope.LIST;
                }
                if (incomingScope3 == null) {
                    if (this.prefs.getBoolean("allow_all", false)) {
                        incomingScope = IncomingScope.ALL;
                    } else {
                        incomingScope = IncomingScope.LIST;
                    }
                    incomingScope2 = incomingScope;
                } else {
                    incomingScope2 = incomingScope3;
                }
            } else {
                if (this.prefs.getBoolean("allow_all", false)) {
                    incomingScope = IncomingScope.ALL;
                } else {
                    incomingScope = IncomingScope.LIST;
                }
                incomingScope2 = incomingScope;
            }
            Set<String> stringSet = this.prefs.getStringSet("incoming_types", SetsKt.emptySet());
            if (stringSet == null) {
                stringSet = SetsKt.emptySet();
            }
            ArrayList arrayList = new ArrayList();
            for (String str2 : stringSet) {
                Iterator<IncomingCallType> it2 = IncomingCallType.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(next.name(), str2));
                IncomingCallType incomingCallType = next;
                if (incomingCallType != null) {
                    arrayList.add(incomingCallType);
                }
            }
            Set set = CollectionsKt.toSet(arrayList);
            Set<String> stringSet2 = this.prefs.getStringSet("allowlist", SetsKt.emptySet());
            if (stringSet2 == null) {
                stringSet2 = SetsKt.emptySet();
            }
            CallPolicy callPolicy = CallPolicy.INSTANCE;
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it3 = stringSet2.iterator();
            while (it3.hasNext()) {
                String strIncomingNumber = callPolicy.incomingNumber((String) it3.next());
                if (strIncomingNumber != null) {
                    arrayList2.add(strIncomingNumber);
                }
            }
            CallPolicy callPolicy2 = CallPolicy.INSTANCE;
            HashSet hashSet = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (hashSet.add(callPolicy2.incomingMatchKey((String) obj))) {
                    arrayList3.add(obj);
                }
            }
            Set set2 = CollectionsKt.toSet(CollectionsKt.take(arrayList3, 100));
            Set<String> stringSet3 = this.prefs.getStringSet("bypass_incoming", SetsKt.emptySet());
            if (stringSet3 == null) {
                stringSet3 = SetsKt.emptySet();
            }
            CallPolicy callPolicy3 = CallPolicy.INSTANCE;
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it4 = stringSet3.iterator();
            while (it4.hasNext()) {
                String strIncomingNumber2 = callPolicy3.incomingNumber((String) it4.next());
                if (strIncomingNumber2 != null) {
                    arrayList4.add(strIncomingNumber2);
                }
            }
            CallPolicy callPolicy4 = CallPolicy.INSTANCE;
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : arrayList4) {
                if (hashSet2.add(callPolicy4.incomingMatchKey((String) obj2))) {
                    arrayList5.add(obj2);
                }
            }
            Set set3 = CollectionsKt.toSet(CollectionsKt.take(arrayList5, 100));
            Long lValueOf = Long.valueOf(this.prefs.getLong("auto_answer_paused_until_ms", 0L));
            Long l = lValueOf.longValue() > System.currentTimeMillis() ? lValueOf : null;
            int iClampCallSeconds = CallPolicy.INSTANCE.clampCallSeconds(this.prefs.getInt("max_seconds", 600));
            String string4 = this.prefs.getString("audio_mode", null);
            if (string4 == null || (audioMode = CallAudioMode.valueOf(string4)) == null) {
                audioMode = callConfig.getAudioMode();
            }
            CallAudioMode callAudioMode = audioMode;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(readLegacyCredentials$app_release());
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
            boolean z5 = objM9749constructorimpl2 != null;
            boolean z6 = this.prefs.getBoolean("summary_enabled", false);
            CallPolicy callPolicy5 = CallPolicy.INSTANCE;
            String string5 = this.prefs.getString("greeting", callConfig.getGreeting());
            String str3 = "";
            if (string5 == null) {
                string5 = "";
            }
            String strTake = StringsKt.take(callPolicy5.migrateDefaultGreeting(string5), 180);
            String string6 = this.prefs.getString(PageDialog.PROMPT, "");
            if (string6 == null) {
                string6 = "";
            }
            String strTake2 = StringsKt.take(string6, CallPolicy.MAX_PROMPT_CHARS);
            String string7 = this.prefs.getString("speaker", callConfig.getSpeaker());
            if (string7 != null) {
                str3 = string7;
            }
            String strTake3 = StringsKt.take(str3, 100);
            String string8 = this.prefs.getString("active_voice_profile_id", callConfig.getActiveVoiceProfileId());
            if (string8 == null) {
                str = null;
            } else if (new Regex("[A-Za-z0-9_-]{1,100}").matches(string8)) {
                str = string8;
            } else {
                str = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(new CallConfig(z, z3, incomingScope2, set2, iClampCallSeconds, callAudioMode, z2, z5, z6, strTake, strTake2, strTake3, iCoerceIn, string2, set3, l, str == null ? callConfig.getActiveVoiceProfileId() : str, z4, set));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        CallConfig callConfig2 = new CallConfig(false, false, null, null, 0, null, false, false, false, null, null, null, 0, null, null, null, null, false, null, 524287, null);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = callConfig2;
        }
        return (CallConfig) objM9749constructorimpl;
    }

    /* JADX INFO: compiled from: CallSettings.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/calls/CallSettings$Companion;", "", "<init>", "()V", "CREDENTIALS", "", "BACKGROUND_AUTHORIZED", "create", "Lcom/wangzan101/mika/calls/CallSettings;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final CallSettings create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("mika_call_settings", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new CallSettings(sharedPreferences, null, 2, 0 == true ? 1 : 0);
        }
    }
}
