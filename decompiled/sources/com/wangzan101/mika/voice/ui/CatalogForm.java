package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.wangzan101.mika.voice.model.RealtimeProtocol;
import com.wangzan101.mika.voice.model.SttProtocol;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCatalogScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R+\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R+\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R+\u0010#\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\f\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R+\u0010'\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\f\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R+\u0010+\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\f\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010\u0019R+\u0010/\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010\f\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R+\u00103\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010\f\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u0010\u0019R+\u00107\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010\f\u001a\u0004\b8\u0010\b\"\u0004\b9\u0010\nR+\u0010<\u001a\u00020;2\u0006\u0010\u0004\u001a\u00020;8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010\f\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R+\u0010B\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010\f\u001a\u0004\bC\u0010\u0017\"\u0004\bD\u0010\u0019R+\u0010F\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010\f\u001a\u0004\bG\u0010\b\"\u0004\bH\u0010\nR+\u0010K\u001a\u00020J2\u0006\u0010\u0004\u001a\u00020J8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bP\u0010\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR+\u0010Q\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010\f\u001a\u0004\bR\u0010\u0017\"\u0004\bS\u0010\u0019R+\u0010U\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010\f\u001a\u0004\bV\u0010\b\"\u0004\bW\u0010\nR+\u0010Z\u001a\u00020Y2\u0006\u0010\u0004\u001a\u00020Y8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R+\u0010`\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010\f\u001a\u0004\ba\u0010\u0017\"\u0004\bb\u0010\u0019¨\u0006d"}, d2 = {"Lcom/wangzan101/mika/voice/ui/CatalogForm;", "", "<init>", "()V", "<set-?>", "", "error", "getError", "()Z", "setError", "(Z)V", "error$delegate", "Landroidx/compose/runtime/MutableState;", "Lcom/wangzan101/mika/voice/ui/AccountSource;", "accountSource", "getAccountSource", "()Lcom/wangzan101/mika/voice/ui/AccountSource;", "setAccountSource", "(Lcom/wangzan101/mika/voice/ui/AccountSource;)V", "accountSource$delegate", "", "serviceName", "getServiceName", "()Ljava/lang/String;", "setServiceName", "(Ljava/lang/String;)V", "serviceName$delegate", "providerId", "getProviderId", "setProviderId", "providerId$delegate", VoiceVendors.F_SECRET_ID, "getSecretId", "setSecretId", "secretId$delegate", VoiceVendors.F_API_KEY, "getApiKey", "setApiKey", "apiKey$delegate", VoiceVendors.F_APP_ID, "getAppId", "setAppId", "appId$delegate", "accessKey", "getAccessKey", "setAccessKey", "accessKey$delegate", "modelId", "getModelId", "setModelId", "modelId$delegate", "displayName", "getDisplayName", "setDisplayName", "displayName$delegate", "sttOn", "getSttOn", "setSttOn", "sttOn$delegate", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "sttProtocol", "getSttProtocol", "()Lcom/wangzan101/mika/voice/model/SttProtocol;", "setSttProtocol", "(Lcom/wangzan101/mika/voice/model/SttProtocol;)V", "sttProtocol$delegate", "sttEndpoint", "getSttEndpoint", "setSttEndpoint", "sttEndpoint$delegate", "ttsOn", "getTtsOn", "setTtsOn", "ttsOn$delegate", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "ttsProtocol", "getTtsProtocol", "()Lcom/wangzan101/mika/voice/model/TtsProtocol;", "setTtsProtocol", "(Lcom/wangzan101/mika/voice/model/TtsProtocol;)V", "ttsProtocol$delegate", "ttsEndpoint", "getTtsEndpoint", "setTtsEndpoint", "ttsEndpoint$delegate", "realtimeOn", "getRealtimeOn", "setRealtimeOn", "realtimeOn$delegate", "Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "realtimeProtocol", "getRealtimeProtocol", "()Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "setRealtimeProtocol", "(Lcom/wangzan101/mika/voice/model/RealtimeProtocol;)V", "realtimeProtocol$delegate", "realtimeEndpoint", "getRealtimeEndpoint", "setRealtimeEndpoint", "realtimeEndpoint$delegate", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CatalogForm {

    /* JADX INFO: renamed from: error$delegate, reason: from kotlin metadata */
    private final MutableState error = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: accountSource$delegate, reason: from kotlin metadata */
    private final MutableState accountSource = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AccountSource.None, null, 2, null);

    /* JADX INFO: renamed from: serviceName$delegate, reason: from kotlin metadata */
    private final MutableState serviceName = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: providerId$delegate, reason: from kotlin metadata */
    private final MutableState providerId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: secretId$delegate, reason: from kotlin metadata */
    private final MutableState secretId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: apiKey$delegate, reason: from kotlin metadata */
    private final MutableState apiKey = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: appId$delegate, reason: from kotlin metadata */
    private final MutableState appId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: accessKey$delegate, reason: from kotlin metadata */
    private final MutableState accessKey = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: modelId$delegate, reason: from kotlin metadata */
    private final MutableState modelId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: displayName$delegate, reason: from kotlin metadata */
    private final MutableState displayName = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: sttOn$delegate, reason: from kotlin metadata */
    private final MutableState sttOn = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: sttProtocol$delegate, reason: from kotlin metadata */
    private final MutableState sttProtocol = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SttProtocol.AudioTranscriptions, null, 2, null);

    /* JADX INFO: renamed from: sttEndpoint$delegate, reason: from kotlin metadata */
    private final MutableState sttEndpoint = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: ttsOn$delegate, reason: from kotlin metadata */
    private final MutableState ttsOn = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: ttsProtocol$delegate, reason: from kotlin metadata */
    private final MutableState ttsProtocol = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TtsProtocol.OpenAiSpeech, null, 2, null);

    /* JADX INFO: renamed from: ttsEndpoint$delegate, reason: from kotlin metadata */
    private final MutableState ttsEndpoint = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: realtimeOn$delegate, reason: from kotlin metadata */
    private final MutableState realtimeOn = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: realtimeProtocol$delegate, reason: from kotlin metadata */
    private final MutableState realtimeProtocol = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(RealtimeProtocol.VolcDuplex, null, 2, null);

    /* JADX INFO: renamed from: realtimeEndpoint$delegate, reason: from kotlin metadata */
    private final MutableState realtimeEndpoint = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getError() {
        return ((Boolean) this.error.getValue()).booleanValue();
    }

    public final void setError(boolean z) {
        this.error.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AccountSource getAccountSource() {
        return (AccountSource) this.accountSource.getValue();
    }

    public final void setAccountSource(AccountSource accountSource) {
        Intrinsics.checkNotNullParameter(accountSource, "<set-?>");
        this.accountSource.setValue(accountSource);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getServiceName() {
        return (String) this.serviceName.getValue();
    }

    public final void setServiceName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serviceName.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getProviderId() {
        return (String) this.providerId.getValue();
    }

    public final void setProviderId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.providerId.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSecretId() {
        return (String) this.secretId.getValue();
    }

    public final void setSecretId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secretId.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getApiKey() {
        return (String) this.apiKey.getValue();
    }

    public final void setApiKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.apiKey.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getAppId() {
        return (String) this.appId.getValue();
    }

    public final void setAppId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appId.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getAccessKey() {
        return (String) this.accessKey.getValue();
    }

    public final void setAccessKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessKey.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getModelId() {
        return (String) this.modelId.getValue();
    }

    public final void setModelId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modelId.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDisplayName() {
        return (String) this.displayName.getValue();
    }

    public final void setDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayName.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getSttOn() {
        return ((Boolean) this.sttOn.getValue()).booleanValue();
    }

    public final void setSttOn(boolean z) {
        this.sttOn.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final SttProtocol getSttProtocol() {
        return (SttProtocol) this.sttProtocol.getValue();
    }

    public final void setSttProtocol(SttProtocol sttProtocol) {
        Intrinsics.checkNotNullParameter(sttProtocol, "<set-?>");
        this.sttProtocol.setValue(sttProtocol);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSttEndpoint() {
        return (String) this.sttEndpoint.getValue();
    }

    public final void setSttEndpoint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sttEndpoint.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getTtsOn() {
        return ((Boolean) this.ttsOn.getValue()).booleanValue();
    }

    public final void setTtsOn(boolean z) {
        this.ttsOn.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TtsProtocol getTtsProtocol() {
        return (TtsProtocol) this.ttsProtocol.getValue();
    }

    public final void setTtsProtocol(TtsProtocol ttsProtocol) {
        Intrinsics.checkNotNullParameter(ttsProtocol, "<set-?>");
        this.ttsProtocol.setValue(ttsProtocol);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getTtsEndpoint() {
        return (String) this.ttsEndpoint.getValue();
    }

    public final void setTtsEndpoint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ttsEndpoint.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getRealtimeOn() {
        return ((Boolean) this.realtimeOn.getValue()).booleanValue();
    }

    public final void setRealtimeOn(boolean z) {
        this.realtimeOn.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RealtimeProtocol getRealtimeProtocol() {
        return (RealtimeProtocol) this.realtimeProtocol.getValue();
    }

    public final void setRealtimeProtocol(RealtimeProtocol realtimeProtocol) {
        Intrinsics.checkNotNullParameter(realtimeProtocol, "<set-?>");
        this.realtimeProtocol.setValue(realtimeProtocol);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getRealtimeEndpoint() {
        return (String) this.realtimeEndpoint.getValue();
    }

    public final void setRealtimeEndpoint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.realtimeEndpoint.setValue(str);
    }
}
