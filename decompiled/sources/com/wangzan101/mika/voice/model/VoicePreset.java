package com.wangzan101.mika.voice.model;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.BailianProtocol;
import com.wangzan101.mika.voice.BailianRegion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoicePresets.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoicePreset;", "", "Volc", "Bailian", "OpenAiCompatible", "SelfHostedStt", "Lcom/wangzan101/mika/voice/model/VoicePreset$Bailian;", "Lcom/wangzan101/mika/voice/model/VoicePreset$OpenAiCompatible;", "Lcom/wangzan101/mika/voice/model/VoicePreset$SelfHostedStt;", "Lcom/wangzan101/mika/voice/model/VoicePreset$Volc;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoicePreset {

    /* JADX INFO: compiled from: VoicePresets.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoicePreset$Volc;", "Lcom/wangzan101/mika/voice/model/VoicePreset;", VoiceVendors.F_API_KEY, "", VoiceVendors.F_APP_ID, VoiceVendors.F_ACCESS_TOKEN, "stt", "", "sttPlan", "Lcom/wangzan101/mika/voice/model/VolcSttPlan;", "realtime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/voice/model/VolcSttPlan;Z)V", "getApiKey", "()Ljava/lang/String;", "getAppId", "getAccessToken", "getStt", "()Z", "getSttPlan", "()Lcom/wangzan101/mika/voice/model/VolcSttPlan;", "getRealtime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Volc implements VoicePreset {
        public static final int $stable = 0;
        private final String accessToken;
        private final String apiKey;
        private final String appId;
        private final boolean realtime;
        private final boolean stt;
        private final VolcSttPlan sttPlan;

        public Volc() {
            this(null, null, null, false, null, false, 63, null);
        }

        public static /* synthetic */ Volc copy$default(Volc volc, String str, String str2, String str3, boolean z, VolcSttPlan volcSttPlan, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = volc.apiKey;
            }
            if ((i & 2) != 0) {
                str2 = volc.appId;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                str3 = volc.accessToken;
            }
            String str5 = str3;
            if ((i & 8) != 0) {
                z = volc.stt;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                volcSttPlan = volc.sttPlan;
            }
            VolcSttPlan volcSttPlan2 = volcSttPlan;
            if ((i & 32) != 0) {
                z2 = volc.realtime;
            }
            return volc.copy(str, str4, str5, z3, volcSttPlan2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getApiKey() {
            return this.apiKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAppId() {
            return this.appId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getStt() {
            return this.stt;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final VolcSttPlan getSttPlan() {
            return this.sttPlan;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getRealtime() {
            return this.realtime;
        }

        public final Volc copy(String apiKey, String appId, String accessToken, boolean stt, VolcSttPlan sttPlan, boolean realtime) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            Intrinsics.checkNotNullParameter(sttPlan, "sttPlan");
            return new Volc(apiKey, appId, accessToken, stt, sttPlan, realtime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Volc)) {
                return false;
            }
            Volc volc = (Volc) other;
            return Intrinsics.areEqual(this.apiKey, volc.apiKey) && Intrinsics.areEqual(this.appId, volc.appId) && Intrinsics.areEqual(this.accessToken, volc.accessToken) && this.stt == volc.stt && this.sttPlan == volc.sttPlan && this.realtime == volc.realtime;
        }

        public int hashCode() {
            return (((((((((this.apiKey.hashCode() * 31) + this.appId.hashCode()) * 31) + this.accessToken.hashCode()) * 31) + Boolean.hashCode(this.stt)) * 31) + this.sttPlan.hashCode()) * 31) + Boolean.hashCode(this.realtime);
        }

        public String toString() {
            return "Volc(apiKey=" + this.apiKey + ", appId=" + this.appId + ", accessToken=" + this.accessToken + ", stt=" + this.stt + ", sttPlan=" + this.sttPlan + ", realtime=" + this.realtime + ")";
        }

        public Volc(String apiKey, String appId, String accessToken, boolean z, VolcSttPlan sttPlan, boolean z2) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            Intrinsics.checkNotNullParameter(sttPlan, "sttPlan");
            this.apiKey = apiKey;
            this.appId = appId;
            this.accessToken = accessToken;
            this.stt = z;
            this.sttPlan = sttPlan;
            this.realtime = z2;
        }

        public /* synthetic */ Volc(String str, String str2, String str3, boolean z, VolcSttPlan volcSttPlan, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? true : z, (i & 16) != 0 ? VolcSttPlan.Duration : volcSttPlan, (i & 32) != 0 ? true : z2);
        }

        public final String getApiKey() {
            return this.apiKey;
        }

        public final String getAppId() {
            return this.appId;
        }

        public final String getAccessToken() {
            return this.accessToken;
        }

        public final boolean getStt() {
            return this.stt;
        }

        public final VolcSttPlan getSttPlan() {
            return this.sttPlan;
        }

        public final boolean getRealtime() {
            return this.realtime;
        }
    }

    /* JADX INFO: compiled from: VoicePresets.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoicePreset$Bailian;", "Lcom/wangzan101/mika/voice/model/VoicePreset;", VoiceVendors.F_API_KEY, "", VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", VoiceVendors.F_WORKSPACE, ProviderStore.USE_MODEL, "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/voice/BailianRegion;Ljava/lang/String;Ljava/lang/String;)V", "getApiKey", "()Ljava/lang/String;", "getRegion", "()Lcom/wangzan101/mika/voice/BailianRegion;", "getWorkspace", "getModel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bailian implements VoicePreset {
        public static final int $stable = 0;
        private final String apiKey;
        private final String model;
        private final BailianRegion region;
        private final String workspace;

        public static /* synthetic */ Bailian copy$default(Bailian bailian, String str, BailianRegion bailianRegion, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bailian.apiKey;
            }
            if ((i & 2) != 0) {
                bailianRegion = bailian.region;
            }
            if ((i & 4) != 0) {
                str2 = bailian.workspace;
            }
            if ((i & 8) != 0) {
                str3 = bailian.model;
            }
            return bailian.copy(str, bailianRegion, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getApiKey() {
            return this.apiKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BailianRegion getRegion() {
            return this.region;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getWorkspace() {
            return this.workspace;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        public final Bailian copy(String apiKey, BailianRegion region, String workspace, String model) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(workspace, "workspace");
            Intrinsics.checkNotNullParameter(model, "model");
            return new Bailian(apiKey, region, workspace, model);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bailian)) {
                return false;
            }
            Bailian bailian = (Bailian) other;
            return Intrinsics.areEqual(this.apiKey, bailian.apiKey) && this.region == bailian.region && Intrinsics.areEqual(this.workspace, bailian.workspace) && Intrinsics.areEqual(this.model, bailian.model);
        }

        public int hashCode() {
            return (((((this.apiKey.hashCode() * 31) + this.region.hashCode()) * 31) + this.workspace.hashCode()) * 31) + this.model.hashCode();
        }

        public String toString() {
            return "Bailian(apiKey=" + this.apiKey + ", region=" + this.region + ", workspace=" + this.workspace + ", model=" + this.model + ")";
        }

        public Bailian(String apiKey, BailianRegion region, String workspace, String model) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(workspace, "workspace");
            Intrinsics.checkNotNullParameter(model, "model");
            this.apiKey = apiKey;
            this.region = region;
            this.workspace = workspace;
            this.model = model;
        }

        public final String getApiKey() {
            return this.apiKey;
        }

        public /* synthetic */ Bailian(String str, BailianRegion bailianRegion, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? BailianRegion.Beijing : bailianRegion, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? BailianProtocol.DEFAULT_MODEL : str3);
        }

        public final BailianRegion getRegion() {
            return this.region;
        }

        public final String getWorkspace() {
            return this.workspace;
        }

        public final String getModel() {
            return this.model;
        }
    }

    /* JADX INFO: compiled from: VoicePresets.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/voice/model/VoicePreset$OpenAiCompatible;", "Lcom/wangzan101/mika/voice/model/VoicePreset;", "name", "", "baseUrl", VoiceVendors.F_API_KEY, "sttModel", "ttsModel", "realtimeModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getBaseUrl", "getApiKey", "getSttModel", "getTtsModel", "getRealtimeModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenAiCompatible implements VoicePreset {
        public static final int $stable = 0;
        private final String apiKey;
        private final String baseUrl;
        private final String name;
        private final String realtimeModel;
        private final String sttModel;
        private final String ttsModel;

        public static /* synthetic */ OpenAiCompatible copy$default(OpenAiCompatible openAiCompatible, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openAiCompatible.name;
            }
            if ((i & 2) != 0) {
                str2 = openAiCompatible.baseUrl;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = openAiCompatible.apiKey;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = openAiCompatible.sttModel;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                str5 = openAiCompatible.ttsModel;
            }
            String str10 = str5;
            if ((i & 32) != 0) {
                str6 = openAiCompatible.realtimeModel;
            }
            return openAiCompatible.copy(str, str7, str8, str9, str10, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getApiKey() {
            return this.apiKey;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSttModel() {
            return this.sttModel;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTtsModel() {
            return this.ttsModel;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRealtimeModel() {
            return this.realtimeModel;
        }

        public final OpenAiCompatible copy(String name, String baseUrl, String apiKey, String sttModel, String ttsModel, String realtimeModel) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(sttModel, "sttModel");
            Intrinsics.checkNotNullParameter(ttsModel, "ttsModel");
            Intrinsics.checkNotNullParameter(realtimeModel, "realtimeModel");
            return new OpenAiCompatible(name, baseUrl, apiKey, sttModel, ttsModel, realtimeModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenAiCompatible)) {
                return false;
            }
            OpenAiCompatible openAiCompatible = (OpenAiCompatible) other;
            return Intrinsics.areEqual(this.name, openAiCompatible.name) && Intrinsics.areEqual(this.baseUrl, openAiCompatible.baseUrl) && Intrinsics.areEqual(this.apiKey, openAiCompatible.apiKey) && Intrinsics.areEqual(this.sttModel, openAiCompatible.sttModel) && Intrinsics.areEqual(this.ttsModel, openAiCompatible.ttsModel) && Intrinsics.areEqual(this.realtimeModel, openAiCompatible.realtimeModel);
        }

        public int hashCode() {
            return (((((((((this.name.hashCode() * 31) + this.baseUrl.hashCode()) * 31) + this.apiKey.hashCode()) * 31) + this.sttModel.hashCode()) * 31) + this.ttsModel.hashCode()) * 31) + this.realtimeModel.hashCode();
        }

        public String toString() {
            return "OpenAiCompatible(name=" + this.name + ", baseUrl=" + this.baseUrl + ", apiKey=" + this.apiKey + ", sttModel=" + this.sttModel + ", ttsModel=" + this.ttsModel + ", realtimeModel=" + this.realtimeModel + ")";
        }

        public OpenAiCompatible(String name, String baseUrl, String apiKey, String sttModel, String ttsModel, String realtimeModel) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(sttModel, "sttModel");
            Intrinsics.checkNotNullParameter(ttsModel, "ttsModel");
            Intrinsics.checkNotNullParameter(realtimeModel, "realtimeModel");
            this.name = name;
            this.baseUrl = baseUrl;
            this.apiKey = apiKey;
            this.sttModel = sttModel;
            this.ttsModel = ttsModel;
            this.realtimeModel = realtimeModel;
        }

        public /* synthetic */ OpenAiCompatible(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
        }

        public final String getName() {
            return this.name;
        }

        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final String getApiKey() {
            return this.apiKey;
        }

        public final String getSttModel() {
            return this.sttModel;
        }

        public final String getTtsModel() {
            return this.ttsModel;
        }

        public final String getRealtimeModel() {
            return this.realtimeModel;
        }
    }

    /* JADX INFO: compiled from: VoicePresets.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoicePreset$SelfHostedStt;", "Lcom/wangzan101/mika/voice/model/VoicePreset;", ImagesContract.URL, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SelfHostedStt implements VoicePreset {
        public static final int $stable = 0;
        private final String url;

        public static /* synthetic */ SelfHostedStt copy$default(SelfHostedStt selfHostedStt, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = selfHostedStt.url;
            }
            return selfHostedStt.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final SelfHostedStt copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new SelfHostedStt(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelfHostedStt) && Intrinsics.areEqual(this.url, ((SelfHostedStt) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "SelfHostedStt(url=" + this.url + ")";
        }

        public SelfHostedStt(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public final String getUrl() {
            return this.url;
        }
    }
}
