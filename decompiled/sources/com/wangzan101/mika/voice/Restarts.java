package com.wangzan101.mika.voice;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;

/* JADX INFO: compiled from: Restarts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/voice/Restarts;", "", "<init>", "()V", "quick", "", "last", "", "onEmpty", "Lcom/wangzan101/mika/voice/Restarts$Decision;", MainScreenWatch.KEY_NOW, "onSpeech", "", "Decision", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Restarts {
    public static final long BACKOFF_MS = 250;
    public static final int MAX_QUICK = 8;
    public static final int QUICK = 3;
    public static final long WINDOW_MS = 2000;
    private long last = Long.MIN_VALUE;
    private int quick;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Restarts.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/Restarts$Decision;", "", "Restart", "GiveUp", "Lcom/wangzan101/mika/voice/Restarts$Decision$GiveUp;", "Lcom/wangzan101/mika/voice/Restarts$Decision$Restart;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Decision {

        /* JADX INFO: compiled from: Restarts.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/Restarts$Decision$Restart;", "Lcom/wangzan101/mika/voice/Restarts$Decision;", "delayMs", "", "<init>", "(J)V", "getDelayMs", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Restart implements Decision {
            public static final int $stable = 0;
            private final long delayMs;

            public static /* synthetic */ Restart copy$default(Restart restart, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = restart.delayMs;
                }
                return restart.copy(j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getDelayMs() {
                return this.delayMs;
            }

            public final Restart copy(long delayMs) {
                return new Restart(delayMs);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Restart) && this.delayMs == ((Restart) other).delayMs;
            }

            public int hashCode() {
                return Long.hashCode(this.delayMs);
            }

            public String toString() {
                return "Restart(delayMs=" + this.delayMs + ")";
            }

            public Restart(long j) {
                this.delayMs = j;
            }

            public final long getDelayMs() {
                return this.delayMs;
            }
        }

        /* JADX INFO: compiled from: Restarts.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/Restarts$Decision$GiveUp;", "Lcom/wangzan101/mika/voice/Restarts$Decision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class GiveUp implements Decision {
            public static final int $stable = 0;
            public static final GiveUp INSTANCE = new GiveUp();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GiveUp)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1953586855;
            }

            public String toString() {
                return "GiveUp";
            }

            private GiveUp() {
            }
        }
    }

    public final Decision onEmpty(long now) {
        long j = this.last;
        int i = 1;
        if (j != Long.MIN_VALUE && now - j <= 2000) {
            i = 1 + this.quick;
        }
        this.quick = i;
        this.last = now;
        if (i > 8) {
            return Decision.GiveUp.INSTANCE;
        }
        if (i > 3) {
            return new Decision.Restart(250L);
        }
        return new Decision.Restart(0L);
    }

    public final void onSpeech() {
        this.quick = 0;
        this.last = Long.MIN_VALUE;
    }
}
