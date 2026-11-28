package com.wangzan101.mika.core.frontdesk;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: DeskBrain.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.LlmBrain$complete$6$speaker$1", f = "DeskBrain.kt", i = {}, l = {170, 176}, m = "invokeSuspend", n = {}, s = {})
final class LlmBrain$complete$6$speaker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReplyContext $ctx;
    final /* synthetic */ Ref.IntRef $spoken;
    final /* synthetic */ Channel<String> $texts;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LlmBrain$complete$6$speaker$1(Channel<String> channel, Ref.IntRef intRef, ReplyContext replyContext, Continuation<? super LlmBrain$complete$6$speaker$1> continuation) {
        super(2, continuation);
        this.$texts = channel;
        this.$spoken = intRef;
        this.$ctx = replyContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LlmBrain$complete$6$speaker$1(this.$texts, this.$spoken, this.$ctx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LlmBrain$complete$6$speaker$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0066 -> B:25:0x008d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008a -> B:25:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8d
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L41
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.Channel<java.lang.String> r8 = r7.$texts
            kotlinx.coroutines.channels.ChannelIterator r8 = r8.iterator()
        L30:
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r1 = r8.hasNext(r1)
            if (r1 != r0) goto L3e
            return r0
        L3e:
            r6 = r1
            r1 = r8
            r8 = r6
        L41:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L8f
            java.lang.Object r8 = r1.next()
            java.lang.String r8 = (java.lang.String) r8
            int r4 = r8.length()
            kotlin.jvm.internal.Ref$IntRef r5 = r7.$spoken
            int r5 = r5.element
            if (r4 >= r5) goto L5e
            kotlin.jvm.internal.Ref$IntRef r4 = r7.$spoken
            r5 = 0
            r4.element = r5
        L5e:
            int r4 = r8.length()
            kotlin.jvm.internal.Ref$IntRef r5 = r7.$spoken
            int r5 = r5.element
            if (r4 <= r5) goto L8d
            kotlin.jvm.internal.Ref$IntRef r4 = r7.$spoken
            int r4 = r4.element
            java.lang.String r4 = r8.substring(r4)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            kotlin.jvm.internal.Ref$IntRef r5 = r7.$spoken
            int r8 = r8.length()
            r5.element = r8
            com.wangzan101.mika.core.frontdesk.ReplyContext r8 = r7.$ctx
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.L$0 = r1
            r7.label = r2
            java.lang.Object r8 = r8.say(r4, r5)
            if (r8 != r0) goto L8d
            return r0
        L8d:
            r8 = r1
            goto L30
        L8f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.frontdesk.LlmBrain$complete$6$speaker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
