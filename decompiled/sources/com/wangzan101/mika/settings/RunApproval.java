package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.action.ApprovalSettings;
import com.wangzan101.mika.core.safety.gate.ConfirmationGate;
import kotlin.Metadata;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: ApprovalControl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u0003H\u0016J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0003J\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/settings/RunApproval;", "Lcom/wangzan101/mika/core/action/ApprovalSettings;", "startAutonomous", "", "<init>", "(Z)V", "startedAutonomous", "getStartedAutonomous", "()Z", DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "autonomous", "set", "", "gate", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunApproval implements ApprovalSettings {
    public static final int $stable = 8;
    private volatile boolean auto;
    private final boolean startedAutonomous;

    public RunApproval(boolean z) {
        this.startedAutonomous = z;
        this.auto = z;
    }

    public final boolean getStartedAutonomous() {
        return this.startedAutonomous;
    }

    @Override // com.wangzan101.mika.core.action.ApprovalSettings
    /* JADX INFO: renamed from: autonomous, reason: from getter */
    public boolean getAuto() {
        return this.auto;
    }

    public final void set(boolean autonomous) {
        this.auto = autonomous;
    }

    public final ConfirmationGate gate() {
        if (this.startedAutonomous) {
            return null;
        }
        return new ConfirmationGate();
    }
}
