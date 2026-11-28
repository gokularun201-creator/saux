package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TaskRelock.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\nJ\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\bR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/task/TaskRelock;", "", "<init>", "()V", "baseline", "", "Ljava/lang/Long;", "hasPending", "", "unlocked", "", "interactions", "confirmed", "acceptIdle", RootControl.KEY_START, "current", "decide", "Lcom/wangzan101/mika/task/TaskRelock$Decision;", "runsRemain", "locked", "canLock", "Decision", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskRelock {
    public static final int $stable = 8;
    private Long baseline;

    /* JADX INFO: compiled from: TaskRelock.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/task/TaskRelock$Decision;", "", "<init>", "(Ljava/lang/String;I)V", AppKnowledgeDrafter.NOTHING, "WAIT", "WAIT_IDLE", "WARN", "LOCK", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Decision {
        NONE,
        WAIT,
        WAIT_IDLE,
        WARN,
        LOCK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Decision> getEntries() {
            return $ENTRIES;
        }
    }

    public final synchronized boolean hasPending() {
        return this.baseline != null;
    }

    public final synchronized void unlocked(long interactions) {
        if (this.baseline == null) {
            this.baseline = Long.valueOf(interactions);
        }
    }

    public final synchronized void confirmed() {
        this.baseline = null;
    }

    public final synchronized boolean acceptIdle(long start, long current) {
        if (this.baseline != null && start == current) {
            this.baseline = Long.valueOf(current);
            return true;
        }
        return false;
    }

    public final synchronized Decision decide(boolean runsRemain, boolean locked, long interactions, boolean canLock) {
        Decision decision;
        Long l = this.baseline;
        if (l == null) {
            return Decision.NONE;
        }
        long jLongValue = l.longValue();
        if (runsRemain) {
            return Decision.WAIT;
        }
        if (locked) {
            this.baseline = null;
            return Decision.NONE;
        }
        if (!canLock) {
            decision = Decision.WARN;
        } else if (interactions != jLongValue) {
            decision = Decision.WAIT_IDLE;
        } else {
            decision = Decision.LOCK;
        }
        return decision;
    }
}
