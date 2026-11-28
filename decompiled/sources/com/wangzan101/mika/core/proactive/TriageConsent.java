package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TriageConsent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageConsent;", "", "providerId", "", ProviderStore.USE_MODEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getProviderId", "()Ljava/lang/String;", "getModel", "covers", "", "target", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TriageConsent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String model;
    private final String providerId;

    public static /* synthetic */ TriageConsent copy$default(TriageConsent triageConsent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = triageConsent.providerId;
        }
        if ((i & 2) != 0) {
            str2 = triageConsent.model;
        }
        return triageConsent.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public final TriageConsent copy(String providerId, String model) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        return new TriageConsent(providerId, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriageConsent)) {
            return false;
        }
        TriageConsent triageConsent = (TriageConsent) other;
        return Intrinsics.areEqual(this.providerId, triageConsent.providerId) && Intrinsics.areEqual(this.model, triageConsent.model);
    }

    public int hashCode() {
        return (this.providerId.hashCode() * 31) + this.model.hashCode();
    }

    public String toString() {
        return "TriageConsent(providerId=" + this.providerId + ", model=" + this.model + ")";
    }

    public TriageConsent(String providerId, String model) {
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

    public final boolean covers(TriageTarget target) {
        return target != null && Intrinsics.areEqual(target.getProviderId(), this.providerId) && Intrinsics.areEqual(target.getModel(), this.model);
    }

    /* JADX INFO: compiled from: TriageConsent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J$\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0005¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageConsent$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/core/proactive/TriageConsent;", "target", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", "afterSwitch", "on", "", "confirmed", "current", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TriageConsent of(TriageTarget target) {
            Intrinsics.checkNotNullParameter(target, "target");
            return new TriageConsent(target.getProviderId(), target.getModel());
        }

        public final TriageConsent afterSwitch(boolean on, TriageTarget confirmed, TriageConsent current) {
            if (on) {
                return confirmed != null ? of(confirmed) : current;
            }
            return null;
        }
    }
}
