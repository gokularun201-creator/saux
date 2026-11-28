package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/calls/CallActionResult;", "", "ok", "", "message", "", "<init>", "(ZLjava/lang/String;)V", "getOk", "()Z", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallActionResult {
    public static final int $stable = 0;
    private final String message;
    private final boolean ok;

    public static /* synthetic */ CallActionResult copy$default(CallActionResult callActionResult, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = callActionResult.ok;
        }
        if ((i & 2) != 0) {
            str = callActionResult.message;
        }
        return callActionResult.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final CallActionResult copy(boolean ok, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new CallActionResult(ok, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallActionResult)) {
            return false;
        }
        CallActionResult callActionResult = (CallActionResult) other;
        return this.ok == callActionResult.ok && Intrinsics.areEqual(this.message, callActionResult.message);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.ok) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "CallActionResult(ok=" + this.ok + ", message=" + this.message + ")";
    }

    public CallActionResult(boolean z, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.ok = z;
        this.message = message;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getOk() {
        return this.ok;
    }
}
