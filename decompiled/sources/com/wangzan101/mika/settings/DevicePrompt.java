package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatGptSignIns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/settings/DevicePrompt;", "", "userCode", "", "openUrl", "expiresAtMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getUserCode", "()Ljava/lang/String;", "getOpenUrl", "getExpiresAtMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DevicePrompt {
    public static final int $stable = 0;
    private final long expiresAtMs;
    private final String openUrl;
    private final String userCode;

    public static /* synthetic */ DevicePrompt copy$default(DevicePrompt devicePrompt, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = devicePrompt.userCode;
        }
        if ((i & 2) != 0) {
            str2 = devicePrompt.openUrl;
        }
        if ((i & 4) != 0) {
            j = devicePrompt.expiresAtMs;
        }
        return devicePrompt.copy(str, str2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserCode() {
        return this.userCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOpenUrl() {
        return this.openUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final DevicePrompt copy(String userCode, String openUrl, long expiresAtMs) {
        Intrinsics.checkNotNullParameter(userCode, "userCode");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        return new DevicePrompt(userCode, openUrl, expiresAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevicePrompt)) {
            return false;
        }
        DevicePrompt devicePrompt = (DevicePrompt) other;
        return Intrinsics.areEqual(this.userCode, devicePrompt.userCode) && Intrinsics.areEqual(this.openUrl, devicePrompt.openUrl) && this.expiresAtMs == devicePrompt.expiresAtMs;
    }

    public int hashCode() {
        return (((this.userCode.hashCode() * 31) + this.openUrl.hashCode()) * 31) + Long.hashCode(this.expiresAtMs);
    }

    public String toString() {
        return "DevicePrompt(userCode=" + this.userCode + ", openUrl=" + this.openUrl + ", expiresAtMs=" + this.expiresAtMs + ")";
    }

    public DevicePrompt(String userCode, String openUrl, long j) {
        Intrinsics.checkNotNullParameter(userCode, "userCode");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        this.userCode = userCode;
        this.openUrl = openUrl;
        this.expiresAtMs = j;
    }

    public /* synthetic */ DevicePrompt(String str, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? 0L : j);
    }

    public final long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getUserCode() {
        return this.userCode;
    }
}
