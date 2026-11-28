package com.wangzan101.mika.takeover;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HandoverActivityCounter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002 !B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0001J\u001a\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/takeover/HandoverActivityCounter;", "", "packageName", "", "<init>", "(Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "count", "", "scrollBurst", "Lcom/wangzan101/mika/takeover/HandoverActivityCounter$Burst;", "typingBurst", "typingSource", MainScreenWatch.KEY_ACTIVITY, "inputCount", "getInputCount", "()I", "lastActivity", "getLastActivity", "onEvent", "", "displayId", "eventPackage", "", "eventType", "className", "timeMs", "", TaskService.EXTRA_SOURCE, "advance", "burst", "Burst", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HandoverActivityCounter {
    public static final long BURST_CAP_MS = 5000;
    public static final long MERGE_MS = 1000;
    private String activity;
    private int count;
    private final String packageName;
    private Burst scrollBurst;
    private Burst typingBurst;
    private Object typingSource;
    public static final int $stable = 8;

    public HandoverActivityCounter(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.packageName = packageName;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final synchronized int getInputCount() {
        return this.count;
    }

    public final synchronized String getLastActivity() {
        return this.activity;
    }

    public final synchronized void onEvent(int displayId, CharSequence eventPackage, int eventType, CharSequence className, long timeMs, Object source) {
        String string;
        String string2;
        String strSubstringAfterLast$default;
        if (displayId == 0) {
            if (eventPackage != null) {
                try {
                    string = eventPackage.toString();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, this.packageName)) {
                if (eventType == 1) {
                    this.count++;
                } else if (eventType == 16) {
                    if (!Intrinsics.areEqual(this.typingSource, source)) {
                        this.typingBurst = null;
                    }
                    this.typingSource = source;
                    this.typingBurst = advance(this.typingBurst, timeMs);
                } else if (eventType != 32) {
                    if (eventType == 4096) {
                        this.scrollBurst = advance(this.scrollBurst, timeMs);
                    }
                } else if (className != null && (string2 = className.toString()) != null && (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string2, '.', (String) null, 2, (Object) null)) != null) {
                    String str = strSubstringAfterLast$default.length() > 0 ? strSubstringAfterLast$default : null;
                    if (str != null) {
                        this.activity = str;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: HandoverActivityCounter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\b\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/takeover/HandoverActivityCounter$Burst;", "", "startAt", "", "lastAt", "<init>", "(JJ)V", "getStartAt", "()J", "getLastAt", "setLastAt", "(J)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Burst {
        private long lastAt;
        private final long startAt;

        public Burst(long j, long j2) {
            this.startAt = j;
            this.lastAt = j2;
        }

        public final long getLastAt() {
            return this.lastAt;
        }

        public final long getStartAt() {
            return this.startAt;
        }

        public final void setLastAt(long j) {
            this.lastAt = j;
        }
    }

    private final Burst advance(Burst burst, long timeMs) {
        if (burst != null && timeMs - burst.getLastAt() < 1000 && timeMs - burst.getStartAt() < 5000) {
            burst.setLastAt(timeMs);
            return burst;
        }
        this.count++;
        return new Burst(timeMs, timeMs);
    }
}
