package com.wangzan101.mika.task;

import android.util.Log;
import com.wangzan101.mika.core.learn.memory.ProfileEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/learn/memory/ProfileEntry;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleMemory$profileSnapshot$1", f = "RunPrepStages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPrepStagesKt$assembleMemory$profileSnapshot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ProfileEntry>>, Object> {
    final /* synthetic */ TaskRun $this_assembleMemory;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPrepStagesKt$assembleMemory$profileSnapshot$1(TaskRun taskRun, Continuation<? super RunPrepStagesKt$assembleMemory$profileSnapshot$1> continuation) {
        super(2, continuation);
        this.$this_assembleMemory = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunPrepStagesKt$assembleMemory$profileSnapshot$1 runPrepStagesKt$assembleMemory$profileSnapshot$1 = new RunPrepStagesKt$assembleMemory$profileSnapshot$1(this.$this_assembleMemory, continuation);
        runPrepStagesKt$assembleMemory$profileSnapshot$1.L$0 = obj;
        return runPrepStagesKt$assembleMemory$profileSnapshot$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ProfileEntry>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<ProfileEntry>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ProfileEntry>> continuation) {
        return ((RunPrepStagesKt$assembleMemory$profileSnapshot$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TaskRun taskRun = this.$this_assembleMemory;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(taskRun.getMemoryRuntime().profile().snapshot());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaTask", "profile unavailable", thM9752exceptionOrNullimpl);
        }
        return Result.m9755isFailureimpl(objM9749constructorimpl) ? CollectionsKt.emptyList() : objM9749constructorimpl;
    }
}
