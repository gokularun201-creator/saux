package com.wangzan101.mika.settings;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApprovalControl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/ApprovalControl;", "", "store", "Lcom/wangzan101/mika/settings/ApprovalStore;", "<init>", "(Lcom/wangzan101/mika/settings/ApprovalStore;)V", "runs", "", "Lcom/wangzan101/mika/settings/RunApproval;", RootControl.KEY_START, "alwaysAsk", "", "end", "", "run", "setAutonomous", "on", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApprovalControl {
    public static final int $stable = 8;
    private final Set<RunApproval> runs;
    private final ApprovalStore store;

    public ApprovalControl(ApprovalStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        this.runs = new LinkedHashSet();
    }

    public static /* synthetic */ RunApproval start$default(ApprovalControl approvalControl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return approvalControl.start(z);
    }

    public final synchronized RunApproval start(boolean alwaysAsk) {
        RunApproval runApproval;
        try {
            if (alwaysAsk) {
                runApproval = new RunApproval(false);
            } else {
                runApproval = new RunApproval(this.store.getAutonomous().getValue().booleanValue());
                this.runs.add(runApproval);
            }
        } catch (Throwable th) {
            throw th;
        }
        return runApproval;
    }

    public final synchronized void end(RunApproval run) {
        Intrinsics.checkNotNullParameter(run, "run");
        this.runs.remove(run);
    }

    public final synchronized void setAutonomous(boolean on) {
        this.store.setAutonomous(on);
        Iterator<T> it = this.runs.iterator();
        while (it.hasNext()) {
            ((RunApproval) it.next()).set(on);
        }
    }
}
