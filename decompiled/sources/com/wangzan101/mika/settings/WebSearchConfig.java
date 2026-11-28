package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.search.WebSearchProvider;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebSearchSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J=\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/settings/WebSearchConfig;", "", PocketGuardManager.ENABLED, "", "provider", "Lcom/wangzan101/mika/core/search/WebSearchProvider;", "entries", "", "Lcom/wangzan101/mika/settings/WebSearchEntry;", "grounding", "Lcom/wangzan101/mika/settings/GroundingStatus;", "<init>", "(ZLcom/wangzan101/mika/core/search/WebSearchProvider;Ljava/util/Map;Lcom/wangzan101/mika/settings/GroundingStatus;)V", "getEnabled", "()Z", "getProvider", "()Lcom/wangzan101/mika/core/search/WebSearchProvider;", "getEntries", "()Ljava/util/Map;", "getGrounding", "()Lcom/wangzan101/mika/settings/GroundingStatus;", "current", "getCurrent", "()Lcom/wangzan101/mika/settings/WebSearchEntry;", "problem", "Lcom/wangzan101/mika/core/search/WebSearchProvider$Problem;", "getProblem", "()Lcom/wangzan101/mika/core/search/WebSearchProvider$Problem;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WebSearchConfig {
    public static final int $stable = 8;
    private final boolean enabled;
    private final Map<WebSearchProvider, WebSearchEntry> entries;
    private final GroundingStatus grounding;
    private final WebSearchProvider provider;

    public WebSearchConfig() {
        this(false, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebSearchConfig copy$default(WebSearchConfig webSearchConfig, boolean z, WebSearchProvider webSearchProvider, Map map, GroundingStatus groundingStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            z = webSearchConfig.enabled;
        }
        if ((i & 2) != 0) {
            webSearchProvider = webSearchConfig.provider;
        }
        if ((i & 4) != 0) {
            map = webSearchConfig.entries;
        }
        if ((i & 8) != 0) {
            groundingStatus = webSearchConfig.grounding;
        }
        return webSearchConfig.copy(z, webSearchProvider, map, groundingStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WebSearchProvider getProvider() {
        return this.provider;
    }

    public final Map<WebSearchProvider, WebSearchEntry> component3() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GroundingStatus getGrounding() {
        return this.grounding;
    }

    public final WebSearchConfig copy(boolean enabled, WebSearchProvider provider, Map<WebSearchProvider, WebSearchEntry> entries, GroundingStatus grounding) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(grounding, "grounding");
        return new WebSearchConfig(enabled, provider, entries, grounding);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebSearchConfig)) {
            return false;
        }
        WebSearchConfig webSearchConfig = (WebSearchConfig) other;
        return this.enabled == webSearchConfig.enabled && this.provider == webSearchConfig.provider && Intrinsics.areEqual(this.entries, webSearchConfig.entries) && Intrinsics.areEqual(this.grounding, webSearchConfig.grounding);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.enabled) * 31) + this.provider.hashCode()) * 31) + this.entries.hashCode()) * 31) + this.grounding.hashCode();
    }

    public String toString() {
        return "WebSearchConfig(enabled=" + this.enabled + ", provider=" + this.provider + ", entries=" + this.entries + ", grounding=" + this.grounding + ")";
    }

    public WebSearchConfig(boolean z, WebSearchProvider provider, Map<WebSearchProvider, WebSearchEntry> entries, GroundingStatus grounding) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(grounding, "grounding");
        this.enabled = z;
        this.provider = provider;
        this.entries = entries;
        this.grounding = grounding;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public /* synthetic */ WebSearchConfig(boolean z, WebSearchProvider webSearchProvider, Map map, GroundingStatus groundingStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? WebSearchProvider.You : webSearchProvider, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? new GroundingStatus(false, null, 3, null) : groundingStatus);
    }

    public final WebSearchProvider getProvider() {
        return this.provider;
    }

    public final Map<WebSearchProvider, WebSearchEntry> getEntries() {
        return this.entries;
    }

    public final GroundingStatus getGrounding() {
        return this.grounding;
    }

    public final WebSearchEntry getCurrent() {
        WebSearchEntry webSearchEntry = this.entries.get(this.provider);
        return webSearchEntry == null ? new WebSearchEntry(null, null, 3, null) : webSearchEntry;
    }

    public final WebSearchProvider.Problem getProblem() {
        if (this.provider.getKeyRequired() && StringsKt.isBlank(getCurrent().getApiKey())) {
            return WebSearchProvider.Problem.Key;
        }
        if (this.enabled) {
            return this.provider.problem(getCurrent().getEndpoint(), getCurrent().getApiKey(), this.grounding.getAvailable());
        }
        return null;
    }
}
