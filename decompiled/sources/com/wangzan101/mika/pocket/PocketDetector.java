package com.wangzan101.mika.pocket;

/* JADX INFO: loaded from: classes2.dex */
public final class PocketDetector {
    private boolean fired;
    private long since = -1;
    private boolean suppressed;

    public boolean update(boolean z, boolean z2, boolean z3, long j) {
        if (!z2) {
            this.since = -1L;
            return false;
        }
        if (this.suppressed) {
            if (z3) {
                this.since = -1L;
                this.fired = false;
                this.suppressed = false;
            }
            return false;
        }
        if (!z) {
            this.since = -1L;
            this.fired = false;
            return false;
        }
        if (this.fired) {
            return false;
        }
        long j2 = this.since;
        if (j2 < 0) {
            this.since = j;
            return false;
        }
        if (j - j2 < 2000) {
            return false;
        }
        this.fired = true;
        return true;
    }

    public void dismiss() {
        this.suppressed = true;
    }

    public void failed() {
        this.fired = false;
        this.since = -1L;
    }
}
