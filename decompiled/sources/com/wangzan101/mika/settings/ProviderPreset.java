package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.Capabilities;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderPresets.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003Jq\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001b¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderPreset;", "", "label", "", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "baseUrl", "capabilities", "Lcom/wangzan101/mika/core/model/Capabilities;", "sessionHeader", "selfHosted", "", "familyTokens", "", "reasoningLevels", "urlEditable", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Lcom/wangzan101/mika/core/model/Capabilities;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Z)V", "getLabel", "()Ljava/lang/String;", "getKind", "()Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "getBaseUrl", "getCapabilities", "()Lcom/wangzan101/mika/core/model/Capabilities;", "getSessionHeader", "getSelfHosted", "()Z", "getFamilyTokens", "()Ljava/util/List;", "getReasoningLevels", "getUrlEditable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderPreset {
    public static final int $stable = 8;
    private final String baseUrl;
    private final Capabilities capabilities;
    private final List<String> familyTokens;
    private final ProviderConfig.Kind kind;
    private final String label;
    private final List<String> reasoningLevels;
    private final boolean selfHosted;
    private final String sessionHeader;
    private final boolean urlEditable;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProviderConfig.Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSessionHeader() {
        return this.sessionHeader;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSelfHosted() {
        return this.selfHosted;
    }

    public final List<String> component7() {
        return this.familyTokens;
    }

    public final List<String> component8() {
        return this.reasoningLevels;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getUrlEditable() {
        return this.urlEditable;
    }

    public final ProviderPreset copy(String label, ProviderConfig.Kind kind, String baseUrl, Capabilities capabilities, String sessionHeader, boolean selfHosted, List<String> familyTokens, List<String> reasoningLevels, boolean urlEditable) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(familyTokens, "familyTokens");
        Intrinsics.checkNotNullParameter(reasoningLevels, "reasoningLevels");
        return new ProviderPreset(label, kind, baseUrl, capabilities, sessionHeader, selfHosted, familyTokens, reasoningLevels, urlEditable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderPreset)) {
            return false;
        }
        ProviderPreset providerPreset = (ProviderPreset) other;
        return Intrinsics.areEqual(this.label, providerPreset.label) && this.kind == providerPreset.kind && Intrinsics.areEqual(this.baseUrl, providerPreset.baseUrl) && Intrinsics.areEqual(this.capabilities, providerPreset.capabilities) && Intrinsics.areEqual(this.sessionHeader, providerPreset.sessionHeader) && this.selfHosted == providerPreset.selfHosted && Intrinsics.areEqual(this.familyTokens, providerPreset.familyTokens) && Intrinsics.areEqual(this.reasoningLevels, providerPreset.reasoningLevels) && this.urlEditable == providerPreset.urlEditable;
    }

    public int hashCode() {
        int iHashCode = ((((((this.label.hashCode() * 31) + this.kind.hashCode()) * 31) + this.baseUrl.hashCode()) * 31) + this.capabilities.hashCode()) * 31;
        String str = this.sessionHeader;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.selfHosted)) * 31) + this.familyTokens.hashCode()) * 31) + this.reasoningLevels.hashCode()) * 31) + Boolean.hashCode(this.urlEditable);
    }

    public String toString() {
        return "ProviderPreset(label=" + this.label + ", kind=" + this.kind + ", baseUrl=" + this.baseUrl + ", capabilities=" + this.capabilities + ", sessionHeader=" + this.sessionHeader + ", selfHosted=" + this.selfHosted + ", familyTokens=" + this.familyTokens + ", reasoningLevels=" + this.reasoningLevels + ", urlEditable=" + this.urlEditable + ")";
    }

    public ProviderPreset(String label, ProviderConfig.Kind kind, String baseUrl, Capabilities capabilities, String str, boolean z, List<String> familyTokens, List<String> reasoningLevels, boolean z2) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(familyTokens, "familyTokens");
        Intrinsics.checkNotNullParameter(reasoningLevels, "reasoningLevels");
        this.label = label;
        this.kind = kind;
        this.baseUrl = baseUrl;
        this.capabilities = capabilities;
        this.sessionHeader = str;
        this.selfHosted = z;
        this.familyTokens = familyTokens;
        this.reasoningLevels = reasoningLevels;
        this.urlEditable = z2;
    }

    public final String getLabel() {
        return this.label;
    }

    public final ProviderConfig.Kind getKind() {
        return this.kind;
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final Capabilities getCapabilities() {
        return this.capabilities;
    }

    public final String getSessionHeader() {
        return this.sessionHeader;
    }

    public final boolean getSelfHosted() {
        return this.selfHosted;
    }

    public /* synthetic */ ProviderPreset(String str, ProviderConfig.Kind kind, String str2, Capabilities capabilities, String str3, boolean z, List list, List list2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kind, str2, capabilities, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? false : z, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? CollectionsKt.emptyList() : list2, (i & 256) != 0 ? false : z2);
    }

    public final List<String> getFamilyTokens() {
        return this.familyTokens;
    }

    public final List<String> getReasoningLevels() {
        return this.reasoningLevels;
    }

    public final boolean getUrlEditable() {
        return this.urlEditable;
    }
}
