package com.wangzan101.mika.task;

import android.content.Context;
import android.os.PowerManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeepAwake.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u001e\u0010\u0006\u001a\u0012 \t*\b\u0018\u00010\u0007R\u00020\b0\u0007R\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/task/ScreenWakeLock;", "Lcom/wangzan101/mika/task/WakeLockPort;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "lock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "kotlin.jvm.PlatformType", "acquire", "", "release", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenWakeLock implements WakeLockPort {
    public static final int LEVEL = 6;
    private static final long MAX_HOLD_MS = 21600000;
    private final PowerManager.WakeLock lock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ScreenWakeLock(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService(PowerManager.class)).newWakeLock(6, "Mika:task");
        wakeLockNewWakeLock.setReferenceCounted(false);
        this.lock = wakeLockNewWakeLock;
    }

    @Override // com.wangzan101.mika.task.WakeLockPort
    public void acquire() {
        this.lock.acquire(MAX_HOLD_MS);
    }

    @Override // com.wangzan101.mika.task.WakeLockPort
    public void release() {
        if (this.lock.isHeld()) {
            this.lock.release();
        }
    }

    /* JADX INFO: compiled from: KeepAwake.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/task/ScreenWakeLock$Companion;", "", "<init>", "()V", "LEVEL", "", "getLEVEL$annotations", "MAX_HOLD_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getLEVEL$annotations() {
        }

        private Companion() {
        }
    }
}
