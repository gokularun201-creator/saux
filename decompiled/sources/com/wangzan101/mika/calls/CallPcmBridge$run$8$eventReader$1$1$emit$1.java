package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8$eventReader$1$1", f = "CallPcmBridge.kt", i = {0, 1, 1, 2, 2}, l = {128, TarConstants.PREFIXLEN_XSTAR, TarConstants.PREFIXLEN_XSTAR}, m = "emit", n = {"truncation", "truncation", "heardFrames", "truncation", "heardFrames"}, s = {"L$0", "L$0", "J$0", "L$0", "J$0"})
final class CallPcmBridge$run$8$eventReader$1$1$emit$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CallPcmBridge$run$8$eventReader$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallPcmBridge$run$8$eventReader$1$1$emit$1(CallPcmBridge$run$8$eventReader$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super CallPcmBridge$run$8$eventReader$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((VolcRealtimeEvent) null, (Continuation<? super Unit>) this);
    }
}
