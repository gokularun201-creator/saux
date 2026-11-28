package com.wangzan101.mika.core.self;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/self/SelfResult;", "", "ok", "", "opened", "requested", "notified", "foreground", HelperHandoff.KEY_REASON, "", "<init>", "(ZZZZZLjava/lang/String;)V", "getOk", "()Z", "getOpened", "getRequested", "getNotified", "getForeground", "getReason", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfResult {
    private final boolean foreground;
    private final boolean notified;
    private final boolean ok;
    private final boolean opened;
    private final String reason;
    private final boolean requested;

    public static /* synthetic */ SelfResult copy$default(SelfResult selfResult, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = selfResult.ok;
        }
        if ((i & 2) != 0) {
            z2 = selfResult.opened;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = selfResult.requested;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = selfResult.notified;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            z5 = selfResult.foreground;
        }
        boolean z9 = z5;
        if ((i & 32) != 0) {
            str = selfResult.reason;
        }
        return selfResult.copy(z, z6, z7, z8, z9, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOpened() {
        return this.opened;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRequested() {
        return this.requested;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNotified() {
        return this.notified;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final SelfResult copy(boolean ok, boolean opened, boolean requested, boolean notified, boolean foreground, String reason) {
        return new SelfResult(ok, opened, requested, notified, foreground, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfResult)) {
            return false;
        }
        SelfResult selfResult = (SelfResult) other;
        return this.ok == selfResult.ok && this.opened == selfResult.opened && this.requested == selfResult.requested && this.notified == selfResult.notified && this.foreground == selfResult.foreground && Intrinsics.areEqual(this.reason, selfResult.reason);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.ok) * 31) + Boolean.hashCode(this.opened)) * 31) + Boolean.hashCode(this.requested)) * 31) + Boolean.hashCode(this.notified)) * 31) + Boolean.hashCode(this.foreground)) * 31;
        String str = this.reason;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SelfResult(ok=" + this.ok + ", opened=" + this.opened + ", requested=" + this.requested + ", notified=" + this.notified + ", foreground=" + this.foreground + ", reason=" + this.reason + ")";
    }

    public SelfResult(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str) {
        this.ok = z;
        this.opened = z2;
        this.requested = z3;
        this.notified = z4;
        this.foreground = z5;
        this.reason = str;
    }

    public /* synthetic */ SelfResult(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) == 0 ? z5 : false, (i & 32) != 0 ? null : str);
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final boolean getOpened() {
        return this.opened;
    }

    public final boolean getRequested() {
        return this.requested;
    }

    public final boolean getNotified() {
        return this.notified;
    }

    public final boolean getForeground() {
        return this.foreground;
    }

    public final String getReason() {
        return this.reason;
    }
}
