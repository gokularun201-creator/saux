package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.model.usage.ModelUsage;
import com.wangzan101.mika.core.model.usage.ProviderUsage;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/settings/ui/ModelRank;", "", "provider", "Lcom/wangzan101/mika/core/model/usage/ProviderUsage;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/usage/ModelUsage;", "share", "", "<init>", "(Lcom/wangzan101/mika/core/model/usage/ProviderUsage;Lcom/wangzan101/mika/core/model/usage/ModelUsage;D)V", "getProvider", "()Lcom/wangzan101/mika/core/model/usage/ProviderUsage;", "getModel", "()Lcom/wangzan101/mika/core/model/usage/ModelUsage;", "getShare", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelRank {
    public static final int $stable = 8;
    private final ModelUsage model;
    private final ProviderUsage provider;
    private final double share;

    public static /* synthetic */ ModelRank copy$default(ModelRank modelRank, ProviderUsage providerUsage, ModelUsage modelUsage, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            providerUsage = modelRank.provider;
        }
        if ((i & 2) != 0) {
            modelUsage = modelRank.model;
        }
        if ((i & 4) != 0) {
            d = modelRank.share;
        }
        return modelRank.copy(providerUsage, modelUsage, d);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProviderUsage getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModelUsage getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getShare() {
        return this.share;
    }

    public final ModelRank copy(ProviderUsage provider, ModelUsage model, double share) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(model, "model");
        return new ModelRank(provider, model, share);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelRank)) {
            return false;
        }
        ModelRank modelRank = (ModelRank) other;
        return Intrinsics.areEqual(this.provider, modelRank.provider) && Intrinsics.areEqual(this.model, modelRank.model) && Double.compare(this.share, modelRank.share) == 0;
    }

    public int hashCode() {
        return (((this.provider.hashCode() * 31) + this.model.hashCode()) * 31) + Double.hashCode(this.share);
    }

    public String toString() {
        return "ModelRank(provider=" + this.provider + ", model=" + this.model + ", share=" + this.share + ")";
    }

    public ModelRank(ProviderUsage provider, ModelUsage model, double d) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(model, "model");
        this.provider = provider;
        this.model = model;
        this.share = d;
    }

    public final ModelUsage getModel() {
        return this.model;
    }

    public final ProviderUsage getProvider() {
        return this.provider;
    }

    public final double getShare() {
        return this.share;
    }
}
