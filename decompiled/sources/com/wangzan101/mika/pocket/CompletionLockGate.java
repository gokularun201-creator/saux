package com.wangzan101.mika.pocket;

/* JADX INFO: loaded from: classes2.dex */
public final class CompletionLockGate {
    private long started = -1;

    public boolean begin(boolean z, boolean z2, boolean z3, boolean z4, long j) {
        if (!z || !z2 || !z3 || !z4) {
            j = -1;
        }
        this.started = j;
        return j >= 0;
    }

    public boolean observe(boolean z, boolean z2, boolean z3, long j) {
        long j2 = this.started;
        if (j2 < 0) {
            return false;
        }
        if (!z || !z2 || !z3 || j < j2) {
            cancel();
            return false;
        }
        if (j - j2 < 500) {
            return false;
        }
        cancel();
        return true;
    }

    public void cancel() {
        this.started = -1L;
    }
}
