package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CallFarewellPlayback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bJ\u0006\u0010\u0017\u001a\u00020\u0012J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\f\u001a\u00020\u0012J\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/calls/CallFarewellPlayback;", "", "<init>", "()V", "epoch", "", "totalBytes", "haveCallerTurn", "", "explicit", "responseStartBytes", "Ljava/lang/Long;", "audioEnded", "goodbyeSpoken", "hasPlaybackSinceFlush", "getHasPlaybackSinceFlush", "()Z", "afterPairedFlush", "", "callerFinal", "text", "", "complete", "audioStarted", AudioCapabilityKt.AUDIO, "bytes", "", "assistantFinal", "takeFence", "Lcom/wangzan101/mika/calls/CallFarewellFence;", "cancelCandidate", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallFarewellPlayback {
    public static final int $stable = 8;
    private boolean audioEnded;
    private long epoch;
    private boolean explicit;
    private boolean goodbyeSpoken;
    private boolean haveCallerTurn;
    private Long responseStartBytes;
    private long totalBytes;

    public final boolean getHasPlaybackSinceFlush() {
        return this.totalBytes > 0;
    }

    public final void afterPairedFlush() {
        this.epoch += (long) 2;
        this.totalBytes = 0L;
        cancelCandidate();
    }

    public final void callerFinal(String text, boolean complete) {
        Intrinsics.checkNotNullParameter(text, "text");
        cancelCandidate();
        boolean z = complete && !StringsKt.isBlank(text);
        this.haveCallerTurn = z;
        this.explicit = z && CallFarewellPolicy.INSTANCE.isExplicitCallerFarewell(text);
    }

    public final void audioStarted() {
        if (this.responseStartBytes != null) {
            cancelCandidate();
        }
        if (this.haveCallerTurn) {
            this.responseStartBytes = Long.valueOf(this.totalBytes);
        }
    }

    public final void audio(int bytes) {
        this.totalBytes += (long) bytes;
    }

    public final void audioEnded() {
        Long l = this.responseStartBytes;
        boolean z = false;
        if (l != null) {
            if (this.totalBytes > l.longValue()) {
                z = true;
            }
        }
        this.audioEnded = z;
    }

    public final void assistantFinal(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.haveCallerTurn && CallFarewellPolicy.INSTANCE.isAssistantClosing(text)) {
            this.goodbyeSpoken = true;
        } else {
            cancelCandidate();
        }
    }

    public final CallFarewellFence takeFence() {
        if (!this.haveCallerTurn || !this.audioEnded || !this.goodbyeSpoken) {
            return null;
        }
        CallFarewellFence callFarewellFence = new CallFarewellFence(this.epoch, this.totalBytes, this.explicit);
        cancelCandidate();
        return callFarewellFence;
    }

    public final void cancelCandidate() {
        this.haveCallerTurn = false;
        this.explicit = false;
        this.responseStartBytes = null;
        this.audioEnded = false;
        this.goodbyeSpoken = false;
    }
}
