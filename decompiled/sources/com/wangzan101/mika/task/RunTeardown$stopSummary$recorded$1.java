package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.record.RunStore;
import java.util.List;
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

/* JADX INFO: compiled from: RunTeardown.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown$stopSummary$recorded$1", f = "RunTeardown.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunTeardown$stopSummary$recorded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RunEvent>>, Object> {
    final /* synthetic */ LearnKit $k;
    final /* synthetic */ String $runId;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunTeardown$stopSummary$recorded$1(String str, LearnKit learnKit, Continuation<? super RunTeardown$stopSummary$recorded$1> continuation) {
        super(2, continuation);
        this.$runId = str;
        this.$k = learnKit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunTeardown$stopSummary$recorded$1 runTeardown$stopSummary$recorded$1 = new RunTeardown$stopSummary$recorded$1(this.$runId, this.$k, continuation);
        runTeardown$stopSummary$recorded$1.L$0 = obj;
        return runTeardown$stopSummary$recorded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RunEvent>> continuation) {
        return ((RunTeardown$stopSummary$recorded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        RunStore runStore;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$runId;
        if (str == null) {
            return null;
        }
        LearnKit learnKit = this.$k;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl((learnKit == null || (runStore = learnKit.getRunStore()) == null) ? null : runStore.events(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (List) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }
}
