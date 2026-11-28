package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u0003H\u0016J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/model/MemberKey;", "", "providerId", "", ProviderStore.USE_MODEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProviderId", "()Ljava/lang/String;", "getModel", "toString", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemberKey {
    private final String model;
    private final String providerId;

    public static /* synthetic */ MemberKey copy$default(MemberKey memberKey, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memberKey.providerId;
        }
        if ((i & 2) != 0) {
            str2 = memberKey.model;
        }
        return memberKey.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public final MemberKey copy(String providerId, String model) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        return new MemberKey(providerId, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberKey)) {
            return false;
        }
        MemberKey memberKey = (MemberKey) other;
        return Intrinsics.areEqual(this.providerId, memberKey.providerId) && Intrinsics.areEqual(this.model, memberKey.model);
    }

    public int hashCode() {
        return (this.providerId.hashCode() * 31) + this.model.hashCode();
    }

    public MemberKey(String providerId, String model) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        this.providerId = providerId;
        this.model = model;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public String toString() {
        if (this.providerId.length() == 0) {
            return this.model;
        }
        return this.providerId + "/" + this.model;
    }
}
