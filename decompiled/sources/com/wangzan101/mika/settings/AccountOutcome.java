package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatGptSignIns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/settings/AccountOutcome;", "", "target", "Lcom/wangzan101/mika/settings/SignInTarget;", "providerId", "", "failure", "<init>", "(Lcom/wangzan101/mika/settings/SignInTarget;Ljava/lang/String;Ljava/lang/String;)V", "getTarget", "()Lcom/wangzan101/mika/settings/SignInTarget;", "getProviderId", "()Ljava/lang/String;", "getFailure", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AccountOutcome {
    public static final int $stable = 0;
    private final String failure;
    private final String providerId;
    private final SignInTarget target;

    public static /* synthetic */ AccountOutcome copy$default(AccountOutcome accountOutcome, SignInTarget signInTarget, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            signInTarget = accountOutcome.target;
        }
        if ((i & 2) != 0) {
            str = accountOutcome.providerId;
        }
        if ((i & 4) != 0) {
            str2 = accountOutcome.failure;
        }
        return accountOutcome.copy(signInTarget, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SignInTarget getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProviderId() {
        return this.providerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFailure() {
        return this.failure;
    }

    public final AccountOutcome copy(SignInTarget target, String providerId, String failure) {
        Intrinsics.checkNotNullParameter(target, "target");
        return new AccountOutcome(target, providerId, failure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountOutcome)) {
            return false;
        }
        AccountOutcome accountOutcome = (AccountOutcome) other;
        return this.target == accountOutcome.target && Intrinsics.areEqual(this.providerId, accountOutcome.providerId) && Intrinsics.areEqual(this.failure, accountOutcome.failure);
    }

    public int hashCode() {
        int iHashCode = this.target.hashCode() * 31;
        String str = this.providerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.failure;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AccountOutcome(target=" + this.target + ", providerId=" + this.providerId + ", failure=" + this.failure + ")";
    }

    public AccountOutcome(SignInTarget target, String str, String str2) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.target = target;
        this.providerId = str;
        this.failure = str2;
    }

    public /* synthetic */ AccountOutcome(SignInTarget signInTarget, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(signInTarget, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public final String getFailure() {
        return this.failure;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final SignInTarget getTarget() {
        return this.target;
    }
}
