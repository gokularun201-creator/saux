package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/calls/CallStopReason;", "", "<init>", "()V", "value", "", "getValue", "()Ljava/lang/String;", "record", "", HelperHandoff.KEY_REASON, "refine", "", "expected", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallStopReason {
    public static final int $stable = 8;
    private String value;

    public final String getValue() {
        return this.value;
    }

    public final boolean record(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.value != null) {
            return false;
        }
        this.value = reason;
        return true;
    }

    public final void refine(String expected, String reason) {
        Intrinsics.checkNotNullParameter(expected, "expected");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(this.value, expected)) {
            this.value = reason;
        }
    }
}
