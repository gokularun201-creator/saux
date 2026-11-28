package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperHandoff.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/HandoffDiagnostics;", "", "<init>", "()V", "value", "", "lastRejection", "getLastRejection", "()Ljava/lang/String;", "launchStarted", "", "clear", "reject", "why", "Lcom/wangzan101/mika/core/device/shell/HelperHandoff$Reject;", "callingUid", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HandoffDiagnostics {
    private volatile String lastRejection;

    public final String getLastRejection() {
        return this.lastRejection;
    }

    public final synchronized void launchStarted() {
        this.lastRejection = null;
    }

    public final synchronized void clear() {
        this.lastRejection = null;
    }

    public final synchronized void reject(HelperHandoff.Reject why, int callingUid) {
        String strName;
        Intrinsics.checkNotNullParameter(why, "why");
        if (why == HelperHandoff.Reject.NotShell) {
            strName = why.name() + "(caller=" + HelperHandoff.INSTANCE.callerClass(callingUid).name() + ")";
        } else {
            strName = why.name();
        }
        this.lastRejection = strName;
    }
}
