package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DoubaoSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$runSession$2$1$result$1", f = "DoubaoSpeech.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
final class DoubaoSpeech$runSession$2$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ DoubaoSocket $connection;
    final /* synthetic */ Ref.ObjectRef<String> $text;
    Object L$0;
    int label;
    final /* synthetic */ DoubaoSpeech this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DoubaoSpeech$runSession$2$1$result$1(DoubaoSocket doubaoSocket, Ref.ObjectRef<String> objectRef, DoubaoSpeech doubaoSpeech, Continuation<? super DoubaoSpeech$runSession$2$1$result$1> continuation) {
        super(2, continuation);
        this.$connection = doubaoSocket;
        this.$text = objectRef;
        this.this$0 = doubaoSpeech;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DoubaoSpeech$runSession$2$1$result$1(this.$connection, this.$text, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((DoubaoSpeech$runSession$2$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0034 -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0036
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L37
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.wangzan101.mika.voice.DoubaoSocket r8 = r7.$connection
            kotlinx.coroutines.channels.ReceiveChannel r8 = r8.getIncoming()
            kotlinx.coroutines.channels.ChannelIterator r8 = r8.iterator()
            r1 = r8
        L29:
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r8 = r1.hasNext(r8)
            if (r8 != r0) goto L37
            return r0
        L37:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L78
            java.lang.Object r8 = r1.next()
            byte[] r8 = (byte[]) r8
            com.wangzan101.mika.voice.DoubaoProtocol r3 = com.wangzan101.mika.voice.DoubaoProtocol.INSTANCE
            com.wangzan101.mika.voice.DoubaoProtocol$Response r8 = r3.response(r8)
            java.lang.String r3 = r8.getText()
            if (r3 == 0) goto L6d
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r4 = r7.$text
            com.wangzan101.mika.voice.DoubaoSpeech r5 = r7.this$0
            r4.element = r3
            boolean r4 = r8.getLast()
            if (r4 != 0) goto L6d
            com.wangzan101.mika.voice.SessionEvents r4 = com.wangzan101.mika.voice.DoubaoSpeech.access$getOut$p(r5)
            com.wangzan101.mika.voice.SpeechEvent$Partial r5 = new com.wangzan101.mika.voice.SpeechEvent$Partial
            java.lang.String r6 = ""
            r5.<init>(r6, r3)
            com.wangzan101.mika.voice.SpeechEvent r5 = (com.wangzan101.mika.voice.SpeechEvent) r5
            r4.send(r5)
        L6d:
            boolean r8 = r8.getLast()
            if (r8 == 0) goto L29
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r7 = r7.$text
            T r7 = r7.element
            return r7
        L78:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = "ASR closed before final result"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.DoubaoSpeech$runSession$2$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
