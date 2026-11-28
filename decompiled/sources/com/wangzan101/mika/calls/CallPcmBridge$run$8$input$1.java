package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8$input$1", f = "CallPcmBridge.kt", i = {0, 0, 0}, l = {100}, m = "invokeSuspend", n = {"inputPacer", "frame", "position"}, s = {"L$0", "L$1", "L$2"})
final class CallPcmBridge$run$8$input$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CallMediaCounters $counters;
    final /* synthetic */ CallRealtimeSession $session;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CallPcmBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallPcmBridge$run$8$input$1(CallRealtimeSession callRealtimeSession, CallMediaCounters callMediaCounters, CallPcmBridge callPcmBridge, Continuation<? super CallPcmBridge$run$8$input$1> continuation) {
        super(2, continuation);
        this.$session = callRealtimeSession;
        this.$counters = callMediaCounters;
        this.this$0 = callPcmBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallPcmBridge$run$8$input$1(this.$session, this.$counters, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallPcmBridge$run$8$input$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    /* JADX WARN: Code duplicated, block: B:23:0x009c  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x004f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x008d -> B:19:0x0090). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0098
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r11.L$2
            kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
            java.lang.Object r3 = r11.L$1
            byte[] r3 = (byte[]) r3
            java.lang.Object r4 = r11.L$0
            com.wangzan101.mika.calls.CallInputPacer r4 = (com.wangzan101.mika.calls.CallInputPacer) r4
            kotlin.ResultKt.throwOnFailure(r12)
            goto L90
        L1c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L24:
            kotlin.ResultKt.throwOnFailure(r12)
            com.wangzan101.mika.calls.CallInputPacer r12 = new com.wangzan101.mika.calls.CallInputPacer
            com.wangzan101.mika.calls.CallRealtimeSession r1 = r11.$session
            int r4 = r1.getInputChunkBytes()
            com.wangzan101.mika.calls.CallRealtimeSession r1 = r11.$session
            int r5 = r1.getInputSampleRate()
            r8 = 12
            r9 = 0
            r6 = 0
            r7 = 0
            r3 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.wangzan101.mika.calls.CallRealtimeSession r1 = r11.$session
            int r1 = r1.getInputChunkBytes()
            byte[] r1 = new byte[r1]
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef
            r3.<init>()
            r4 = r12
            r10 = r3
            r3 = r1
            r1 = r10
        L4f:
            com.wangzan101.mika.calls.CallPcmBridge r12 = r11.this$0
            kotlin.coroutines.CoroutineContext r5 = r11.get$context()
            kotlinx.coroutines.JobKt.ensureActive(r5)
            java.io.InputStream r12 = com.wangzan101.mika.calls.CallPcmBridge.access$getCapture$p(r12)     // Catch: java.io.IOException -> Lb7
            int r6 = r1.element     // Catch: java.io.IOException -> Lb7
            int r7 = r3.length     // Catch: java.io.IOException -> Lb7
            int r8 = r1.element     // Catch: java.io.IOException -> Lb7
            int r7 = r7 - r8
            int r12 = r12.read(r3, r6, r7)     // Catch: java.io.IOException -> Lb7
            kotlinx.coroutines.JobKt.ensureActive(r5)
            if (r12 < 0) goto Laf
            if (r12 == 0) goto L4f
            int r5 = r1.element
            int r5 = r5 + r12
            r1.element = r5
            int r12 = r1.element
            int r5 = r3.length
            if (r12 != r5) goto L4f
            com.wangzan101.mika.calls.CallRealtimeSession r12 = r11.$session
            com.wangzan101.mika.calls.CallPcmBridge$run$8$input$1$$ExternalSyntheticLambda0 r5 = new com.wangzan101.mika.calls.CallPcmBridge$run$8$input$1$$ExternalSyntheticLambda0
            r5.<init>()
            r12 = r11
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
            r11.L$0 = r4
            r11.L$1 = r3
            r11.L$2 = r1
            r11.label = r2
            java.lang.Object r12 = r4.send(r5, r12)
            if (r12 != r0) goto L90
            return r0
        L90:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto La7
            com.wangzan101.mika.calls.CallMediaCounters r12 = r11.$counters
            if (r12 == 0) goto La3
            long r5 = java.lang.System.nanoTime()
            r12.inputAccepted(r3, r5)
        La3:
            r12 = 0
            r1.element = r12
            goto L4f
        La7:
            com.wangzan101.mika.calls.CallMediaFailure r11 = new com.wangzan101.mika.calls.CallMediaFailure
            java.lang.String r12 = "语音服务音频输入已中断"
            r11.<init>(r12)
            throw r11
        Laf:
            com.wangzan101.mika.calls.CallMediaFailure r11 = new com.wangzan101.mika.calls.CallMediaFailure
            java.lang.String r12 = "运营商音频输入已断开"
            r11.<init>(r12)
            throw r11
        Lb7:
            r11 = move-exception
            kotlinx.coroutines.JobKt.ensureActive(r5)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.CallPcmBridge$run$8$input$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1(CallRealtimeSession callRealtimeSession, byte[] bArr) {
        return CallRealtimeSession.DefaultImpls.sendPcm16$default(callRealtimeSession, bArr, 0, 2, null);
    }
}
