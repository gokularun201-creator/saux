package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ChatTurn.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatTurnKt$rememberElapsed$now$2$1", f = "ChatTurn.kt", i = {0}, l = {386}, m = "invokeSuspend", n = {"$this$produceState"}, s = {"L$0"})
final class ChatTurnKt$rememberElapsed$now$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Long>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    ChatTurnKt$rememberElapsed$now$2$1(Continuation<? super ChatTurnKt$rememberElapsed$now$2$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChatTurnKt$rememberElapsed$now$2$1 chatTurnKt$rememberElapsed$now$2$1 = new ChatTurnKt$rememberElapsed$now$2$1(continuation);
        chatTurnKt$rememberElapsed$now$2$1.L$0 = obj;
        return chatTurnKt$rememberElapsed$now$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Long> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ChatTurnKt$rememberElapsed$now$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            produceStateScope = (ProduceStateScope) this.L$0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            produceStateScope.setValue(Boxing.boxLong(System.currentTimeMillis()));
            this.L$0 = produceStateScope;
            this.label = 1;
        } while (DelayKt.delay(1000 - (((Number) produceStateScope.getValue()).longValue() % 1000), this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
