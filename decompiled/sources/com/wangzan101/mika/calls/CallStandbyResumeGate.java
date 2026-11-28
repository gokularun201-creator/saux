package com.wangzan101.mika.calls;

import kotlin.Metadata;

/* JADX INFO: compiled from: CallStandbyPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/calls/CallStandbyResumeGate;", "", "<init>", "()V", "attemptedWhileVisible", "", "take", "visible", "eligible", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallStandbyResumeGate {
    public static final int $stable = 8;
    private boolean attemptedWhileVisible;

    public final boolean take(boolean visible, boolean eligible) {
        if (!visible) {
            this.attemptedWhileVisible = false;
        }
        if (!visible || !eligible || this.attemptedWhileVisible) {
            return false;
        }
        this.attemptedWhileVisible = true;
        return true;
    }
}
