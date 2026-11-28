package com.wangzan101.mika.calls;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallDtmfExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/calls/CallDtmfResult;", "", NotificationCompat.CATEGORY_STATUS, "", "sentDigits", "", "requestedDigits", "<init>", "(Ljava/lang/String;II)V", "getStatus", "()Ljava/lang/String;", "getSentDigits", "()I", "getRequestedDigits", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallDtmfResult {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int requestedDigits;
    private final int sentDigits;
    private final String status;

    public static /* synthetic */ CallDtmfResult copy$default(CallDtmfResult callDtmfResult, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = callDtmfResult.status;
        }
        if ((i3 & 2) != 0) {
            i = callDtmfResult.sentDigits;
        }
        if ((i3 & 4) != 0) {
            i2 = callDtmfResult.requestedDigits;
        }
        return callDtmfResult.copy(str, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSentDigits() {
        return this.sentDigits;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRequestedDigits() {
        return this.requestedDigits;
    }

    public final CallDtmfResult copy(String status, int sentDigits, int requestedDigits) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new CallDtmfResult(status, sentDigits, requestedDigits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallDtmfResult)) {
            return false;
        }
        CallDtmfResult callDtmfResult = (CallDtmfResult) other;
        return Intrinsics.areEqual(this.status, callDtmfResult.status) && this.sentDigits == callDtmfResult.sentDigits && this.requestedDigits == callDtmfResult.requestedDigits;
    }

    public int hashCode() {
        return (((this.status.hashCode() * 31) + Integer.hashCode(this.sentDigits)) * 31) + Integer.hashCode(this.requestedDigits);
    }

    public String toString() {
        return "CallDtmfResult(status=" + this.status + ", sentDigits=" + this.sentDigits + ", requestedDigits=" + this.requestedDigits + ")";
    }

    /* JADX INFO: compiled from: CallDtmfExecutor.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/calls/CallDtmfResult$Companion;", "", "<init>", "()V", "rejected", "Lcom/wangzan101/mika/calls/CallDtmfResult;", NotificationCompat.CATEGORY_STATUS, "", "requestedDigits", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ CallDtmfResult rejected$default(Companion companion, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.rejected(str, i);
        }

        public final CallDtmfResult rejected(String status, int requestedDigits) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new CallDtmfResult(status, 0, requestedDigits);
        }
    }

    public CallDtmfResult(String status, int i, int i2) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.sentDigits = i;
        this.requestedDigits = i2;
    }

    public final int getRequestedDigits() {
        return this.requestedDigits;
    }

    public final int getSentDigits() {
        return this.sentDigits;
    }

    public final String getStatus() {
        return this.status;
    }
}
