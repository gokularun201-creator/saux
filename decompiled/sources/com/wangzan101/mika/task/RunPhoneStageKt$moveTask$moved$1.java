package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$moveTask$moved$1", f = "RunPhoneStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$moveTask$moved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ PhoneSide $p;
    final /* synthetic */ int $taskId;
    final /* synthetic */ int $to;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$moveTask$moved$1(PhoneSide phoneSide, int i, int i2, Continuation<? super RunPhoneStageKt$moveTask$moved$1> continuation) {
        super(2, continuation);
        this.$p = phoneSide;
        this.$taskId = i;
        this.$to = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunPhoneStageKt$moveTask$moved$1 runPhoneStageKt$moveTask$moved$1 = new RunPhoneStageKt$moveTask$moved$1(this.$p, this.$taskId, this.$to, continuation);
        runPhoneStageKt$moveTask$moved$1.L$0 = obj;
        return runPhoneStageKt$moveTask$moved$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((RunPhoneStageKt$moveTask$moved$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PhoneSide phoneSide = this.$p;
        int i = this.$taskId;
        int i2 = this.$to;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(phoneSide.getShell().moveTask(i, i2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9755isFailureimpl(objM9749constructorimpl) ? Boxing.boxBoolean(false) : objM9749constructorimpl;
    }
}
