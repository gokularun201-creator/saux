package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DoubaoSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/DoubaoProtocol$Response;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$runSession$2$first$1", f = "DoubaoSpeech.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
final class DoubaoSpeech$runSession$2$first$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DoubaoProtocol.Response>, Object> {
    final /* synthetic */ DoubaoSocket $connection;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DoubaoSpeech$runSession$2$first$1(DoubaoSocket doubaoSocket, Continuation<? super DoubaoSpeech$runSession$2$first$1> continuation) {
        super(2, continuation);
        this.$connection = doubaoSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DoubaoSpeech$runSession$2$first$1(this.$connection, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DoubaoProtocol.Response> continuation) {
        return ((DoubaoSpeech$runSession$2$first$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DoubaoProtocol doubaoProtocol;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DoubaoProtocol doubaoProtocol2 = DoubaoProtocol.INSTANCE;
            this.L$0 = doubaoProtocol2;
            this.label = 1;
            Object objReceive = this.$connection.getIncoming().receive(this);
            if (objReceive == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objReceive;
            doubaoProtocol = doubaoProtocol2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            doubaoProtocol = (DoubaoProtocol) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return doubaoProtocol.response((byte[]) obj);
    }
}
