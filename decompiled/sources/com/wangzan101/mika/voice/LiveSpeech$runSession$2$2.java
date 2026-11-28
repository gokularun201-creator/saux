package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.LiveSpeech$runSession$2$2", f = "LiveAsr.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
final class LiveSpeech$runSession$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LiveAsrSocket $connection;
    final /* synthetic */ Ref.ObjectRef<LiveAsrUpdate.Text> $text;
    final /* synthetic */ LiveSpeech $this_run;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LiveSpeech$runSession$2$2(LiveSpeech liveSpeech, LiveAsrSocket liveAsrSocket, Ref.ObjectRef<LiveAsrUpdate.Text> objectRef, Continuation<? super LiveSpeech$runSession$2$2> continuation) {
        super(2, continuation);
        this.$this_run = liveSpeech;
        this.$connection = liveAsrSocket;
        this.$text = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveSpeech$runSession$2$2(this.$this_run, this.$connection, this.$text, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LiveSpeech$runSession$2$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Type inference failed for: r5v7, types: [T, com.wangzan101.mika.voice.LiveAsrUpdate, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:12:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x004f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r4.L$0
            com.wangzan101.mika.voice.LiveAsrProtocol r1 = (com.wangzan101.mika.voice.LiveAsrProtocol) r1
            kotlin.ResultKt.throwOnFailure(r5)
            goto L38
        L13:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L1b:
            kotlin.ResultKt.throwOnFailure(r5)
        L1e:
            com.wangzan101.mika.voice.LiveSpeech r5 = r4.$this_run
            com.wangzan101.mika.voice.LiveAsrProtocol r1 = com.wangzan101.mika.voice.LiveSpeech.access$getProtocol$p(r5)
            com.wangzan101.mika.voice.LiveAsrSocket r5 = r4.$connection
            kotlinx.coroutines.channels.ReceiveChannel r5 = r5.getIncoming()
            r3 = r4
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4.L$0 = r1
            r4.label = r2
            java.lang.Object r5 = r5.receive(r3)
            if (r5 != r0) goto L38
            return r0
        L38:
            java.lang.String r5 = (java.lang.String) r5
            com.wangzan101.mika.voice.LiveAsrUpdate r5 = r1.read(r5)
            com.wangzan101.mika.voice.LiveAsrUpdate$Started r1 = com.wangzan101.mika.voice.LiveAsrUpdate.Started.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 != 0) goto L6a
            boolean r1 = r5 instanceof com.wangzan101.mika.voice.LiveAsrUpdate.Text
            if (r1 == 0) goto L4f
            kotlin.jvm.internal.Ref$ObjectRef<com.wangzan101.mika.voice.LiveAsrUpdate$Text> r1 = r4.$text
            r1.element = r5
            goto L1e
        L4f:
            boolean r1 = r5 instanceof com.wangzan101.mika.voice.LiveAsrUpdate.Ended
            if (r1 != 0) goto L62
            com.wangzan101.mika.voice.LiveAsrUpdate$None r1 = com.wangzan101.mika.voice.LiveAsrUpdate.None.INSTANCE
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r5 == 0) goto L5c
            goto L1e
        L5c:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L62:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "ASR ended before start"
            r4.<init>(r5)
            throw r4
        L6a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.LiveSpeech$runSession$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
