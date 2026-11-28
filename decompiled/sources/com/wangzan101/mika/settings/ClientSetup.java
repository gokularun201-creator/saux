package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.OpenAiServiceTier;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003Jf\u0010!\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/wangzan101/mika/settings/ClientSetup;", "", "headers", "", "", "maxOutputTokens", "", "reasoningEffort", "thinkingTypes", "", "readTimeoutSeconds", "serviceTier", "Lcom/wangzan101/mika/core/model/OpenAiServiceTier;", "<init>", "(Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lcom/wangzan101/mika/core/model/OpenAiServiceTier;)V", "getHeaders", "()Ljava/util/Map;", "getMaxOutputTokens", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReasoningEffort", "()Ljava/lang/String;", "getThinkingTypes", "()Ljava/util/List;", "getReadTimeoutSeconds", "getServiceTier", "()Lcom/wangzan101/mika/core/model/OpenAiServiceTier;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Lcom/wangzan101/mika/core/model/OpenAiServiceTier;)Lcom/wangzan101/mika/settings/ClientSetup;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ClientSetup {
    public static final int $stable = 8;
    private final Map<String, String> headers;
    private final Integer maxOutputTokens;
    private final Integer readTimeoutSeconds;
    private final String reasoningEffort;
    private final OpenAiServiceTier serviceTier;
    private final List<String> thinkingTypes;

    public ClientSetup() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClientSetup copy$default(ClientSetup clientSetup, Map map, Integer num, String str, List list, Integer num2, OpenAiServiceTier openAiServiceTier, int i, Object obj) {
        if ((i & 1) != 0) {
            map = clientSetup.headers;
        }
        if ((i & 2) != 0) {
            num = clientSetup.maxOutputTokens;
        }
        Integer num3 = num;
        if ((i & 4) != 0) {
            str = clientSetup.reasoningEffort;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            list = clientSetup.thinkingTypes;
        }
        List list2 = list;
        if ((i & 16) != 0) {
            num2 = clientSetup.readTimeoutSeconds;
        }
        Integer num4 = num2;
        if ((i & 32) != 0) {
            openAiServiceTier = clientSetup.serviceTier;
        }
        return clientSetup.copy(map, num3, str2, list2, num4, openAiServiceTier);
    }

    public final Map<String, String> component1() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReasoningEffort() {
        return this.reasoningEffort;
    }

    public final List<String> component4() {
        return this.thinkingTypes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getReadTimeoutSeconds() {
        return this.readTimeoutSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OpenAiServiceTier getServiceTier() {
        return this.serviceTier;
    }

    public final ClientSetup copy(Map<String, String> headers, Integer maxOutputTokens, String reasoningEffort, List<String> thinkingTypes, Integer readTimeoutSeconds, OpenAiServiceTier serviceTier) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new ClientSetup(headers, maxOutputTokens, reasoningEffort, thinkingTypes, readTimeoutSeconds, serviceTier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientSetup)) {
            return false;
        }
        ClientSetup clientSetup = (ClientSetup) other;
        return Intrinsics.areEqual(this.headers, clientSetup.headers) && Intrinsics.areEqual(this.maxOutputTokens, clientSetup.maxOutputTokens) && Intrinsics.areEqual(this.reasoningEffort, clientSetup.reasoningEffort) && Intrinsics.areEqual(this.thinkingTypes, clientSetup.thinkingTypes) && Intrinsics.areEqual(this.readTimeoutSeconds, clientSetup.readTimeoutSeconds) && this.serviceTier == clientSetup.serviceTier;
    }

    public int hashCode() {
        int iHashCode = this.headers.hashCode() * 31;
        Integer num = this.maxOutputTokens;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.reasoningEffort;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.thinkingTypes;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.readTimeoutSeconds;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        OpenAiServiceTier openAiServiceTier = this.serviceTier;
        return iHashCode5 + (openAiServiceTier != null ? openAiServiceTier.hashCode() : 0);
    }

    public String toString() {
        return "ClientSetup(headers=" + this.headers + ", maxOutputTokens=" + this.maxOutputTokens + ", reasoningEffort=" + this.reasoningEffort + ", thinkingTypes=" + this.thinkingTypes + ", readTimeoutSeconds=" + this.readTimeoutSeconds + ", serviceTier=" + this.serviceTier + ")";
    }

    public ClientSetup(Map<String, String> headers, Integer num, String str, List<String> list, Integer num2, OpenAiServiceTier openAiServiceTier) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.headers = headers;
        this.maxOutputTokens = num;
        this.reasoningEffort = str;
        this.thinkingTypes = list;
        this.readTimeoutSeconds = num2;
        this.serviceTier = openAiServiceTier;
    }

    public /* synthetic */ ClientSetup(Map map, Integer num, String str, List list, Integer num2, OpenAiServiceTier openAiServiceTier, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : num2, (i & 32) == 0 ? openAiServiceTier : null);
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Integer getMaxOutputTokens() {
        return this.maxOutputTokens;
    }

    public final String getReasoningEffort() {
        return this.reasoningEffort;
    }

    public final List<String> getThinkingTypes() {
        return this.thinkingTypes;
    }

    public final Integer getReadTimeoutSeconds() {
        return this.readTimeoutSeconds;
    }

    public final OpenAiServiceTier getServiceTier() {
        return this.serviceTier;
    }
}
