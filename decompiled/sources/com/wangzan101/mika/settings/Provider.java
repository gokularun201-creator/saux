package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelEndpoint;
import com.wangzan101.mika.core.model.ModelProtocol;
import com.wangzan101.mika.core.model.OpenAiServiceTier;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: ProviderTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00190\u0013\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u00032\n\b\u0002\u00108\u001a\u0004\u0018\u000109J!\u0010:\u001a\u0004\u0018\u00010\u00192\u0006\u00107\u001a\u00020\u00032\b\u00108\u001a\u0004\u0018\u000109H\u0000¢\u0006\u0002\b;J\u000e\u0010<\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0006HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0011HÆ\u0003J\u0015\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\u0015\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0013HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u00100J\u0015\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00190\u0013HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003Jè\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u00132\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00190\u00132\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0001¢\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020\u00112\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020QHÖ\u0001J\t\u0010R\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00190\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u0010-R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u0011\u00104\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b5\u0010\u001e¨\u0006S"}, d2 = {"Lcom/wangzan101/mika/settings/Provider;", "", "id", "", "name", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "baseUrl", "models", "", "Lcom/wangzan101/mika/core/model/ListedModel;", "sessionHeader", "verifiedModels", "", "typedModels", "signIn", "savedUntested", "", "contextSettings", "", "Lcom/wangzan101/mika/settings/ModelContextSettings;", "visionOverrides", "dailyTokenBudget", "", "serviceTiers", "Lcom/wangzan101/mika/core/model/OpenAiServiceTier;", "ttsModels", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;Ljava/lang/Long;Ljava/util/Map;Ljava/util/Set;)V", "getId", "()Ljava/lang/String;", "getName", "getKind", "()Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "getBaseUrl", "getModels", "()Ljava/util/List;", "getSessionHeader", "getVerifiedModels", "()Ljava/util/Set;", "getTypedModels", "getSignIn", "getSavedUntested", "()Z", "getContextSettings", "()Ljava/util/Map;", "getVisionOverrides", "getDailyTokenBudget", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getServiceTiers", "getTtsModels", "key", "getKey", "supportsServiceTier", ProviderStore.USE_MODEL, "endpoint", "Lcom/wangzan101/mika/core/model/ModelEndpoint;", "requestedServiceTier", "requestedServiceTier$app_release", "untested", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;Ljava/lang/Long;Ljava/util/Map;Ljava/util/Set;)Lcom/wangzan101/mika/settings/Provider;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Provider {
    public static final int $stable = 8;
    private final String baseUrl;
    private final Map<String, ModelContextSettings> contextSettings;
    private final Long dailyTokenBudget;
    private final String id;
    private final ProviderConfig.Kind kind;
    private final List<ListedModel> models;
    private final String name;
    private final boolean savedUntested;
    private final Map<String, OpenAiServiceTier> serviceTiers;
    private final String sessionHeader;
    private final String signIn;
    private final Set<String> ttsModels;
    private final Set<String> typedModels;
    private final Set<String> verifiedModels;
    private final Map<String, Boolean> visionOverrides;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getSavedUntested() {
        return this.savedUntested;
    }

    public final Map<String, ModelContextSettings> component11() {
        return this.contextSettings;
    }

    public final Map<String, Boolean> component12() {
        return this.visionOverrides;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getDailyTokenBudget() {
        return this.dailyTokenBudget;
    }

    public final Map<String, OpenAiServiceTier> component14() {
        return this.serviceTiers;
    }

    public final Set<String> component15() {
        return this.ttsModels;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProviderConfig.Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final List<ListedModel> component5() {
        return this.models;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSessionHeader() {
        return this.sessionHeader;
    }

    public final Set<String> component7() {
        return this.verifiedModels;
    }

    public final Set<String> component8() {
        return this.typedModels;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSignIn() {
        return this.signIn;
    }

    public final Provider copy(String id, String name, ProviderConfig.Kind kind, String baseUrl, List<ListedModel> models, String sessionHeader, Set<String> verifiedModels, Set<String> typedModels, String signIn, boolean savedUntested, Map<String, ModelContextSettings> contextSettings, Map<String, Boolean> visionOverrides, Long dailyTokenBudget, Map<String, ? extends OpenAiServiceTier> serviceTiers, Set<String> ttsModels) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(verifiedModels, "verifiedModels");
        Intrinsics.checkNotNullParameter(typedModels, "typedModels");
        Intrinsics.checkNotNullParameter(contextSettings, "contextSettings");
        Intrinsics.checkNotNullParameter(visionOverrides, "visionOverrides");
        Intrinsics.checkNotNullParameter(serviceTiers, "serviceTiers");
        Intrinsics.checkNotNullParameter(ttsModels, "ttsModels");
        return new Provider(id, name, kind, baseUrl, models, sessionHeader, verifiedModels, typedModels, signIn, savedUntested, contextSettings, visionOverrides, dailyTokenBudget, serviceTiers, ttsModels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Provider)) {
            return false;
        }
        Provider provider = (Provider) other;
        return Intrinsics.areEqual(this.id, provider.id) && Intrinsics.areEqual(this.name, provider.name) && this.kind == provider.kind && Intrinsics.areEqual(this.baseUrl, provider.baseUrl) && Intrinsics.areEqual(this.models, provider.models) && Intrinsics.areEqual(this.sessionHeader, provider.sessionHeader) && Intrinsics.areEqual(this.verifiedModels, provider.verifiedModels) && Intrinsics.areEqual(this.typedModels, provider.typedModels) && Intrinsics.areEqual(this.signIn, provider.signIn) && this.savedUntested == provider.savedUntested && Intrinsics.areEqual(this.contextSettings, provider.contextSettings) && Intrinsics.areEqual(this.visionOverrides, provider.visionOverrides) && Intrinsics.areEqual(this.dailyTokenBudget, provider.dailyTokenBudget) && Intrinsics.areEqual(this.serviceTiers, provider.serviceTiers) && Intrinsics.areEqual(this.ttsModels, provider.ttsModels);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.baseUrl.hashCode()) * 31;
        List<ListedModel> list = this.models;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.sessionHeader;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.verifiedModels.hashCode()) * 31) + this.typedModels.hashCode()) * 31;
        String str2 = this.signIn;
        int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.savedUntested)) * 31) + this.contextSettings.hashCode()) * 31) + this.visionOverrides.hashCode()) * 31;
        Long l = this.dailyTokenBudget;
        return ((((iHashCode4 + (l != null ? l.hashCode() : 0)) * 31) + this.serviceTiers.hashCode()) * 31) + this.ttsModels.hashCode();
    }

    public String toString() {
        return "Provider(id=" + this.id + ", name=" + this.name + ", kind=" + this.kind + ", baseUrl=" + this.baseUrl + ", models=" + this.models + ", sessionHeader=" + this.sessionHeader + ", verifiedModels=" + this.verifiedModels + ", typedModels=" + this.typedModels + ", signIn=" + this.signIn + ", savedUntested=" + this.savedUntested + ", contextSettings=" + this.contextSettings + ", visionOverrides=" + this.visionOverrides + ", dailyTokenBudget=" + this.dailyTokenBudget + ", serviceTiers=" + this.serviceTiers + ", ttsModels=" + this.ttsModels + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Provider(String id, String name, ProviderConfig.Kind kind, String baseUrl, List<ListedModel> list, String str, Set<String> verifiedModels, Set<String> typedModels, String str2, boolean z, Map<String, ModelContextSettings> contextSettings, Map<String, Boolean> visionOverrides, Long l, Map<String, ? extends OpenAiServiceTier> serviceTiers, Set<String> ttsModels) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(verifiedModels, "verifiedModels");
        Intrinsics.checkNotNullParameter(typedModels, "typedModels");
        Intrinsics.checkNotNullParameter(contextSettings, "contextSettings");
        Intrinsics.checkNotNullParameter(visionOverrides, "visionOverrides");
        Intrinsics.checkNotNullParameter(serviceTiers, "serviceTiers");
        Intrinsics.checkNotNullParameter(ttsModels, "ttsModels");
        this.id = id;
        this.name = name;
        this.kind = kind;
        this.baseUrl = baseUrl;
        this.models = list;
        this.sessionHeader = str;
        this.verifiedModels = verifiedModels;
        this.typedModels = typedModels;
        this.signIn = str2;
        this.savedUntested = z;
        this.contextSettings = contextSettings;
        this.visionOverrides = visionOverrides;
        this.dailyTokenBudget = l;
        this.serviceTiers = serviceTiers;
        this.ttsModels = ttsModels;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final ProviderConfig.Kind getKind() {
        return this.kind;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final List<ListedModel> getModels() {
        return this.models;
    }

    public final String getSessionHeader() {
        return this.sessionHeader;
    }

    public /* synthetic */ Provider(String str, String str2, ProviderConfig.Kind kind, String str3, List list, String str4, Set set, Set set2, String str5, boolean z, Map map, Map map2, Long l, Map map3, Set set3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, kind, str3, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? SetsKt.emptySet() : set, (i & 128) != 0 ? SetsKt.emptySet() : set2, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? false : z, (i & 1024) != 0 ? MapsKt.emptyMap() : map, (i & 2048) != 0 ? MapsKt.emptyMap() : map2, (i & 4096) != 0 ? null : l, (i & 8192) != 0 ? MapsKt.emptyMap() : map3, (i & 16384) != 0 ? SetsKt.emptySet() : set3);
    }

    public final Set<String> getVerifiedModels() {
        return this.verifiedModels;
    }

    public final Set<String> getTypedModels() {
        return this.typedModels;
    }

    public final String getSignIn() {
        return this.signIn;
    }

    public final boolean getSavedUntested() {
        return this.savedUntested;
    }

    public final Map<String, ModelContextSettings> getContextSettings() {
        return this.contextSettings;
    }

    public final Map<String, Boolean> getVisionOverrides() {
        return this.visionOverrides;
    }

    public final Long getDailyTokenBudget() {
        return this.dailyTokenBudget;
    }

    public final Map<String, OpenAiServiceTier> getServiceTiers() {
        return this.serviceTiers;
    }

    public final Set<String> getTtsModels() {
        return this.ttsModels;
    }

    public final String getKey() {
        return ProviderConnection.INSTANCE.keyOf(this.kind, this.baseUrl, this.name);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public static /* synthetic */ boolean supportsServiceTier$default(Provider provider, String str, ModelEndpoint modelEndpoint, int i, Object obj) {
        Object next;
        if ((i & 2) != 0) {
            List<ListedModel> list = provider.models;
            if (list != null) {
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ListedModel) next).getId(), str));
                ListedModel listedModel = (ListedModel) next;
                if (listedModel != null) {
                    modelEndpoint = listedModel.getEndpoint();
                } else {
                    modelEndpoint = null;
                }
            } else {
                modelEndpoint = null;
            }
        }
        return provider.supportsServiceTier(str, modelEndpoint);
    }

    public final boolean supportsServiceTier(String model, ModelEndpoint endpoint) {
        String adapterBaseUrl;
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.kind != ProviderConfig.Kind.OpenAiResponses && this.kind != ProviderConfig.Kind.ChatGpt) {
            return false;
        }
        if (endpoint != null && endpoint.getProtocol() != ModelProtocol.Responses) {
            return false;
        }
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        if (endpoint == null || (adapterBaseUrl = endpoint.getAdapterBaseUrl()) == null) {
            adapterBaseUrl = this.baseUrl;
        }
        HttpUrl httpUrl = companion.parse(adapterBaseUrl);
        return httpUrl != null && httpUrl.getIsHttps() && Intrinsics.areEqual(httpUrl.host(), "api.openai.com");
    }

    public final OpenAiServiceTier requestedServiceTier$app_release(String model, ModelEndpoint endpoint) {
        Intrinsics.checkNotNullParameter(model, "model");
        OpenAiServiceTier openAiServiceTier = this.serviceTiers.get(model);
        if (openAiServiceTier == null || !supportsServiceTier(model, endpoint)) {
            return null;
        }
        return openAiServiceTier;
    }

    public final boolean untested(String model) {
        List<ListedModel> list;
        Intrinsics.checkNotNullParameter(model, "model");
        return (this.kind == ProviderConfig.Kind.ChatGpt || this.kind == ProviderConfig.Kind.Xai || (list = this.models) == null || !list.isEmpty() || this.verifiedModels.contains(model)) ? false : true;
    }
}
