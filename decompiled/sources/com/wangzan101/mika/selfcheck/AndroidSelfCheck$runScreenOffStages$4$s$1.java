package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$4$s$1", f = "AndroidSelfCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$runScreenOffStages$4$s$1 extends SuspendLambda implements Function1<Continuation<? super AgentDisplay>, Object> {
    final /* synthetic */ AgentDisplay $d;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$runScreenOffStages$4$s$1(AgentDisplay agentDisplay, Continuation<? super AndroidSelfCheck$runScreenOffStages$4$s$1> continuation) {
        super(1, continuation);
        this.$d = agentDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSelfCheck$runScreenOffStages$4$s$1(this.$d, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AgentDisplay> continuation) {
        return ((AndroidSelfCheck$runScreenOffStages$4$s$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$d;
    }
}
