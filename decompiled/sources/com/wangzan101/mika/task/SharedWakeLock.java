package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeepAwake.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/task/SharedWakeLock;", "", "lock", "Lcom/wangzan101/mika/task/WakeLockPort;", "<init>", "(Lcom/wangzan101/mika/task/WakeLockPort;)V", "count", "", "lease", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedWakeLock {
    public static final int $stable = 8;
    private int count;
    private final WakeLockPort lock;

    public SharedWakeLock(WakeLockPort lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.lock = lock;
    }

    public final WakeLockPort lease() {
        return new WakeLockPort() { // from class: com.wangzan101.mika.task.SharedWakeLock.lease.1
            private boolean held;

            @Override // com.wangzan101.mika.task.WakeLockPort
            public void acquire() {
                SharedWakeLock sharedWakeLock = SharedWakeLock.this;
                synchronized (sharedWakeLock) {
                    if (this.held) {
                        return;
                    }
                    this.held = true;
                    int i = sharedWakeLock.count;
                    sharedWakeLock.count = i + 1;
                    if (i == 0) {
                        sharedWakeLock.lock.acquire();
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }

            @Override // com.wangzan101.mika.task.WakeLockPort
            public void release() {
                SharedWakeLock sharedWakeLock = SharedWakeLock.this;
                synchronized (sharedWakeLock) {
                    if (this.held) {
                        this.held = false;
                        sharedWakeLock.count--;
                        if (sharedWakeLock.count == 0) {
                            sharedWakeLock.lock.release();
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        };
    }
}
