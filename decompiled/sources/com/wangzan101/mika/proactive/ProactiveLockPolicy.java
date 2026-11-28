package com.wangzan101.mika.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: ProactiveLockPolicy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tJ\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\tJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00020\tJ\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\tJ\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0003J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\u0006\u0010\u0019\u001a\u00020\u001aJ\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tR\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockPolicy;", "", "lockedAtMs", "", "<init>", "(J)V", "value", "getLockedAtMs", "()J", "", "inLockedSpell", "getInLockedSpell", "()Z", "catchUpOwed", "getCatchUpOwed", RootControl.KEY_START, "", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action;", "locked", "connected", "nowMs", "unlocked", "ignoredWhileLocked", "postedAtMs", "catchUp", "caughtUp", "", "retry", "Action", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProactiveLockPolicy {
    public static final int $stable = 8;
    private boolean catchUpOwed = true;
    private boolean inLockedSpell;
    private long lockedAtMs;

    public ProactiveLockPolicy(long j) {
        this.lockedAtMs = j;
    }

    /* JADX INFO: compiled from: ProactiveLockPolicy.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action;", "", "PersistLockedAt", "Unbind", "Rebind", "CatchUp", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action$CatchUp;", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action$PersistLockedAt;", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action$Rebind;", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action$Unbind;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Action {

        /* JADX INFO: compiled from: ProactiveLockPolicy.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action$PersistLockedAt;", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action;", "atMs", "", "<init>", "(J)V", "getAtMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PersistLockedAt implements Action {
            public static final int $stable = 0;
            private final long atMs;

            public static /* synthetic */ PersistLockedAt copy$default(PersistLockedAt persistLockedAt, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = persistLockedAt.atMs;
                }
                return persistLockedAt.copy(j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getAtMs() {
                return this.atMs;
            }

            public final PersistLockedAt copy(long atMs) {
                return new PersistLockedAt(atMs);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PersistLockedAt) && this.atMs == ((PersistLockedAt) other).atMs;
            }

            public int hashCode() {
                return Long.hashCode(this.atMs);
            }

            public String toString() {
                return "PersistLockedAt(atMs=" + this.atMs + ")";
            }

            public PersistLockedAt(long j) {
                this.atMs = j;
            }

            public final long getAtMs() {
                return this.atMs;
            }
        }

        /* JADX INFO: compiled from: ProactiveLockPolicy.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action$Unbind;", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unbind implements Action {
            public static final int $stable = 0;
            public static final Unbind INSTANCE = new Unbind();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unbind)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1784283052;
            }

            public String toString() {
                return "Unbind";
            }

            private Unbind() {
            }
        }

        /* JADX INFO: compiled from: ProactiveLockPolicy.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action$Rebind;", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Rebind implements Action {
            public static final int $stable = 0;
            public static final Rebind INSTANCE = new Rebind();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Rebind)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1690083910;
            }

            public String toString() {
                return "Rebind";
            }

            private Rebind() {
            }
        }

        /* JADX INFO: compiled from: ProactiveLockPolicy.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action$CatchUp;", "Lcom/wangzan101/mika/proactive/ProactiveLockPolicy$Action;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class CatchUp implements Action {
            public static final int $stable = 0;
            public static final CatchUp INSTANCE = new CatchUp();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CatchUp)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 327262240;
            }

            public String toString() {
                return "CatchUp";
            }

            private CatchUp() {
            }
        }
    }

    public final long getLockedAtMs() {
        return this.lockedAtMs;
    }

    public final boolean getInLockedSpell() {
        return this.inLockedSpell;
    }

    public final boolean getCatchUpOwed() {
        return this.catchUpOwed;
    }

    public final List<Action> start(boolean locked, boolean connected) {
        this.catchUpOwed = true;
        if (locked) {
            this.inLockedSpell = true;
            return connected ? CollectionsKt.listOf(Action.Unbind.INSTANCE) : CollectionsKt.emptyList();
        }
        this.inLockedSpell = false;
        return CollectionsKt.listOf(connected ? catchUp() : Action.Rebind.INSTANCE);
    }

    public final List<Action> locked(long nowMs, boolean connected) {
        ArrayList arrayList = new ArrayList();
        if (!this.inLockedSpell) {
            this.inLockedSpell = true;
            if (!this.catchUpOwed) {
                this.catchUpOwed = true;
                this.lockedAtMs = nowMs;
                arrayList.add(new Action.PersistLockedAt(nowMs));
            }
        }
        if (connected) {
            arrayList.add(Action.Unbind.INSTANCE);
        }
        return arrayList;
    }

    public final List<Action> unlocked(boolean connected) {
        if (!this.inLockedSpell) {
            return CollectionsKt.emptyList();
        }
        this.inLockedSpell = false;
        return CollectionsKt.listOf(connected ? catchUp() : Action.Rebind.INSTANCE);
    }

    public final List<Action> ignoredWhileLocked(long postedAtMs, boolean connected) {
        long j = postedAtMs - 1;
        ArrayList arrayList = new ArrayList();
        if (!this.inLockedSpell) {
            this.inLockedSpell = true;
            if (!this.catchUpOwed || j < this.lockedAtMs) {
                this.lockedAtMs = j;
                arrayList.add(new Action.PersistLockedAt(j));
            }
            this.catchUpOwed = true;
        } else if (j < this.lockedAtMs) {
            this.lockedAtMs = j;
            arrayList.add(new Action.PersistLockedAt(j));
        }
        if (connected) {
            arrayList.add(Action.Unbind.INSTANCE);
        }
        return arrayList;
    }

    public final List<Action> connected(boolean locked, long nowMs) {
        return locked ? locked(nowMs, true) : CollectionsKt.listOf(catchUp());
    }

    private final Action catchUp() {
        return Action.CatchUp.INSTANCE;
    }

    public final void caughtUp() {
        this.catchUpOwed = false;
    }

    public final List<Action> retry(boolean locked, boolean connected) {
        return (!this.catchUpOwed || locked || this.inLockedSpell || !connected) ? CollectionsKt.emptyList() : CollectionsKt.listOf(catchUp());
    }
}
