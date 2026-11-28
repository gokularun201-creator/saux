package com.wangzan101.mika.settings.ui.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupUiState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/AccountSignInUi;", "", "provider", "Lcom/wangzan101/mika/settings/ui/models/AccountProvider;", "running", "", "userCode", "", "openUrl", "expiresAtMs", "", "failure", "<init>", "(Lcom/wangzan101/mika/settings/ui/models/AccountProvider;ZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getProvider", "()Lcom/wangzan101/mika/settings/ui/models/AccountProvider;", "getRunning", "()Z", "getUserCode", "()Ljava/lang/String;", "getOpenUrl", "getExpiresAtMs", "()J", "getFailure", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AccountSignInUi {
    public static final int $stable = 0;
    private final long expiresAtMs;
    private final String failure;
    private final String openUrl;
    private final AccountProvider provider;
    private final boolean running;
    private final String userCode;

    public AccountSignInUi() {
        this(null, false, null, null, 0L, null, 63, null);
    }

    public static /* synthetic */ AccountSignInUi copy$default(AccountSignInUi accountSignInUi, AccountProvider accountProvider, boolean z, String str, String str2, long j, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            accountProvider = accountSignInUi.provider;
        }
        if ((i & 2) != 0) {
            z = accountSignInUi.running;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            str = accountSignInUi.userCode;
        }
        String str4 = str;
        if ((i & 8) != 0) {
            str2 = accountSignInUi.openUrl;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            j = accountSignInUi.expiresAtMs;
        }
        long j2 = j;
        if ((i & 32) != 0) {
            str3 = accountSignInUi.failure;
        }
        return accountSignInUi.copy(accountProvider, z2, str4, str5, j2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccountProvider getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserCode() {
        return this.userCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOpenUrl() {
        return this.openUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFailure() {
        return this.failure;
    }

    public final AccountSignInUi copy(AccountProvider provider, boolean running, String userCode, String openUrl, long expiresAtMs, String failure) {
        Intrinsics.checkNotNullParameter(userCode, "userCode");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        return new AccountSignInUi(provider, running, userCode, openUrl, expiresAtMs, failure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountSignInUi)) {
            return false;
        }
        AccountSignInUi accountSignInUi = (AccountSignInUi) other;
        return this.provider == accountSignInUi.provider && this.running == accountSignInUi.running && Intrinsics.areEqual(this.userCode, accountSignInUi.userCode) && Intrinsics.areEqual(this.openUrl, accountSignInUi.openUrl) && this.expiresAtMs == accountSignInUi.expiresAtMs && Intrinsics.areEqual(this.failure, accountSignInUi.failure);
    }

    public int hashCode() {
        AccountProvider accountProvider = this.provider;
        int iHashCode = (((((((((accountProvider == null ? 0 : accountProvider.hashCode()) * 31) + Boolean.hashCode(this.running)) * 31) + this.userCode.hashCode()) * 31) + this.openUrl.hashCode()) * 31) + Long.hashCode(this.expiresAtMs)) * 31;
        String str = this.failure;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "AccountSignInUi(provider=" + this.provider + ", running=" + this.running + ", userCode=" + this.userCode + ", openUrl=" + this.openUrl + ", expiresAtMs=" + this.expiresAtMs + ", failure=" + this.failure + ")";
    }

    public AccountSignInUi(AccountProvider accountProvider, boolean z, String userCode, String openUrl, long j, String str) {
        Intrinsics.checkNotNullParameter(userCode, "userCode");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        this.provider = accountProvider;
        this.running = z;
        this.userCode = userCode;
        this.openUrl = openUrl;
        this.expiresAtMs = j;
        this.failure = str;
    }

    public /* synthetic */ AccountSignInUi(AccountProvider accountProvider, boolean z, String str, String str2, long j, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : accountProvider, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? 0L : j, (i & 32) != 0 ? null : str3);
    }

    public final AccountProvider getProvider() {
        return this.provider;
    }

    public final boolean getRunning() {
        return this.running;
    }

    public final String getUserCode() {
        return this.userCode;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final String getFailure() {
        return this.failure;
    }
}
