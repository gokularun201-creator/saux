package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/UsageSource;", "", "providerId", "", "providerName", ProviderStore.USE_MODEL, "purpose", "Lcom/wangzan101/mika/core/model/usage/UsagePurpose;", "deepSeekDirect", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/usage/UsagePurpose;Z)V", "getProviderId", "()Ljava/lang/String;", "getProviderName", "getModel", "getPurpose", "()Lcom/wangzan101/mika/core/model/usage/UsagePurpose;", "getDeepSeekDirect", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageSource {
    private final boolean deepSeekDirect;
    private final String model;
    private final String providerId;
    private final String providerName;
    private final UsagePurpose purpose;

    public static /* synthetic */ UsageSource copy$default(UsageSource usageSource, String str, String str2, String str3, UsagePurpose usagePurpose, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = usageSource.providerId;
        }
        if ((i & 2) != 0) {
            str2 = usageSource.providerName;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = usageSource.model;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            usagePurpose = usageSource.purpose;
        }
        UsagePurpose usagePurpose2 = usagePurpose;
        if ((i & 16) != 0) {
            z = usageSource.deepSeekDirect;
        }
        return usageSource.copy(str, str4, str5, usagePurpose2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProviderName() {
        return this.providerName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UsagePurpose getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDeepSeekDirect() {
        return this.deepSeekDirect;
    }

    public final UsageSource copy(String providerId, String providerName, String model, UsagePurpose purpose, boolean deepSeekDirect) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        return new UsageSource(providerId, providerName, model, purpose, deepSeekDirect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageSource)) {
            return false;
        }
        UsageSource usageSource = (UsageSource) other;
        return Intrinsics.areEqual(this.providerId, usageSource.providerId) && Intrinsics.areEqual(this.providerName, usageSource.providerName) && Intrinsics.areEqual(this.model, usageSource.model) && this.purpose == usageSource.purpose && this.deepSeekDirect == usageSource.deepSeekDirect;
    }

    public int hashCode() {
        return (((((((this.providerId.hashCode() * 31) + this.providerName.hashCode()) * 31) + this.model.hashCode()) * 31) + this.purpose.hashCode()) * 31) + Boolean.hashCode(this.deepSeekDirect);
    }

    public String toString() {
        return "UsageSource(providerId=" + this.providerId + ", providerName=" + this.providerName + ", model=" + this.model + ", purpose=" + this.purpose + ", deepSeekDirect=" + this.deepSeekDirect + ")";
    }

    public UsageSource(String providerId, String providerName, String model, UsagePurpose purpose, boolean z) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        this.providerId = providerId;
        this.providerName = providerName;
        this.model = model;
        this.purpose = purpose;
        this.deepSeekDirect = z;
    }

    public /* synthetic */ UsageSource(String str, String str2, String str3, UsagePurpose usagePurpose, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, usagePurpose, (i & 16) != 0 ? false : z);
    }

    public final String getModel() {
        return this.model;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public final UsagePurpose getPurpose() {
        return this.purpose;
    }

    public final boolean getDeepSeekDirect() {
        return this.deepSeekDirect;
    }
}
