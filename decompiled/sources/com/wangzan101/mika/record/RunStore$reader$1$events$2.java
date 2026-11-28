package com.wangzan101.mika.record;

import com.wangzan101.mika.core.run.record.RunEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.record.RunStore$reader$1$events$2", f = "RunStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunStore$reader$1$events$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RunEvent>>, Object> {
    final /* synthetic */ String $runId;
    int label;
    final /* synthetic */ RunStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunStore$reader$1$events$2(RunStore runStore, String str, Continuation<? super RunStore$reader$1$events$2> continuation) {
        super(2, continuation);
        this.this$0 = runStore;
        this.$runId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunStore$reader$1$events$2(this.this$0, this.$runId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RunEvent>> continuation) {
        return ((RunStore$reader$1$events$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.events(this.$runId);
    }
}
