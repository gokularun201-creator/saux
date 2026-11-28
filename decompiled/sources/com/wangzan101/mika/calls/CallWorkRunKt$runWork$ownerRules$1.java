package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallWorkRun.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$runWork$ownerRules$1", f = "CallWorkRun.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallWorkRunKt$runWork$ownerRules$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ CallRuntime $this_runWork;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallWorkRunKt$runWork$ownerRules$1(CallRuntime callRuntime, Continuation<? super CallWorkRunKt$runWork$ownerRules$1> continuation) {
        super(2, continuation);
        this.$this_runWork = callRuntime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CallWorkRunKt$runWork$ownerRules$1 callWorkRunKt$runWork$ownerRules$1 = new CallWorkRunKt$runWork$ownerRules$1(this.$this_runWork, continuation);
        callWorkRunKt$runWork$ownerRules$1.L$0 = obj;
        return callWorkRunKt$runWork$ownerRules$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((CallWorkRunKt$runWork$ownerRules$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CallRuntime.CallProblem {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CallRuntime callRuntime = this.$this_runWork;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(callRuntime.getInstructions().promptSnapshot());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) == null) {
            return objM9749constructorimpl;
        }
        throw new CallRuntime.CallProblem("无法读取电话交代，未由 AI 操作电话");
    }
}
