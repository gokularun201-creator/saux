package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallTaskBinding.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\"\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/calls/CallTaskBinding;", "", "callIdentity", "<init>", "(Ljava/lang/Object;)V", "snapshot", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "ended", "", "bind", "", "task", "visibleFor", "soleLiveCall", "serviceTracksCall", "isCarrierCall", "end", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallTaskBinding {
    public static final int $stable = 8;
    private final Object callIdentity;
    private boolean ended;
    private CallTaskBrief snapshot;

    public CallTaskBinding(Object callIdentity) {
        Intrinsics.checkNotNullParameter(callIdentity, "callIdentity");
        this.callIdentity = callIdentity;
    }

    public final void bind(CallTaskBrief task) {
        if (this.ended || this.snapshot != null) {
            return;
        }
        this.snapshot = task != null ? task.validatedSnapshot() : null;
    }

    public final CallTaskBrief visibleFor(Object soleLiveCall, boolean serviceTracksCall, boolean isCarrierCall) {
        CallTaskBrief callTaskBrief = this.snapshot;
        if (!this.ended && soleLiveCall == this.callIdentity && serviceTracksCall && isCarrierCall) {
            return callTaskBrief;
        }
        return null;
    }

    public final void end() {
        this.ended = true;
        this.snapshot = null;
    }
}
