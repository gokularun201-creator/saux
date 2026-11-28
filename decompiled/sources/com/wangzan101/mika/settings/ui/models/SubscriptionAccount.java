package com.wangzan101.mika.settings.ui.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupUiState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/SubscriptionAccount;", "", "label", "", "signedIn", "", "<init>", "(Ljava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getSignedIn", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SubscriptionAccount {
    public static final int $stable = 0;
    private final String label;
    private final boolean signedIn;

    public static /* synthetic */ SubscriptionAccount copy$default(SubscriptionAccount subscriptionAccount, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subscriptionAccount.label;
        }
        if ((i & 2) != 0) {
            z = subscriptionAccount.signedIn;
        }
        return subscriptionAccount.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSignedIn() {
        return this.signedIn;
    }

    public final SubscriptionAccount copy(String label, boolean signedIn) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new SubscriptionAccount(label, signedIn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionAccount)) {
            return false;
        }
        SubscriptionAccount subscriptionAccount = (SubscriptionAccount) other;
        return Intrinsics.areEqual(this.label, subscriptionAccount.label) && this.signedIn == subscriptionAccount.signedIn;
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + Boolean.hashCode(this.signedIn);
    }

    public String toString() {
        return "SubscriptionAccount(label=" + this.label + ", signedIn=" + this.signedIn + ")";
    }

    public SubscriptionAccount(String label, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.signedIn = z;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getSignedIn() {
        return this.signedIn;
    }
}
