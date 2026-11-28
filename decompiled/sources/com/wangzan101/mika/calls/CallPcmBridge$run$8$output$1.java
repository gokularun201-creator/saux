package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8$output$1", f = "CallPcmBridge.kt", i = {0, 1, 1, 1}, l = {73, 359}, m = "invokeSuspend", n = {"pcm", "pcm", "block", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$1", "L$2"})
final class CallPcmBridge$run$8$output$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CallMediaCounters $counters;
    final /* synthetic */ CallPlaybackQueue $playbackQueue;
    final /* synthetic */ Mutex $writerLock;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ CallPcmBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallPcmBridge$run$8$output$1(CallPlaybackQueue callPlaybackQueue, Mutex mutex, CallMediaCounters callMediaCounters, CallPcmBridge callPcmBridge, Continuation<? super CallPcmBridge$run$8$output$1> continuation) {
        super(2, continuation);
        this.$playbackQueue = callPlaybackQueue;
        this.$writerLock = mutex;
        this.$counters = callMediaCounters;
        this.this$0 = callPcmBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallPcmBridge$run$8$output$1(this.$playbackQueue, this.$writerLock, this.$counters, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallPcmBridge$run$8$output$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x002c, blocks: (B:7:0x0027, B:37:0x00ba, B:23:0x006b, B:40:0x00c4, B:41:0x00c7, B:26:0x008b, B:28:0x0091, B:29:0x0098, B:30:0x00a6, B:32:0x00ab, B:34:0x00b4, B:35:0x00b7, B:36:0x00b8), top: B:48:0x0027, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0091 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #0 {all -> 0x00c3, blocks: (B:26:0x008b, B:28:0x0091, B:29:0x0098, B:30:0x00a6, B:32:0x00ab, B:34:0x00b4, B:35:0x00b7, B:36:0x00b8), top: B:44:0x008b, outer: #2, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab A[Catch: all -> 0x00c3, TryCatch #0 {all -> 0x00c3, blocks: (B:26:0x008b, B:28:0x0091, B:29:0x0098, B:30:0x00a6, B:32:0x00ab, B:34:0x00b4, B:35:0x00b7, B:36:0x00b8), top: B:44:0x008b, outer: #2, inners: #1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0088 -> B:8:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.CallPcmBridge$run$8$output$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
