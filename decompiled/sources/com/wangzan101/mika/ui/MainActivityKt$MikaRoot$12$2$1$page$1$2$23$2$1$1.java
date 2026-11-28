package com.wangzan101.mika.ui;

import com.wangzan101.mika.memory.MemoryOpen;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.memory.ui.MemoryViewModel;
import com.wangzan101.mika.memory.ui.Segment;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$2$1$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$MikaRoot$12$2$1$page$1$2$23$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MemoryViewModel $m;
    final /* synthetic */ MemoryRuntime $memoryRuntime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$MikaRoot$12$2$1$page$1$2$23$2$1$1(MemoryRuntime memoryRuntime, MemoryViewModel memoryViewModel, Continuation<? super MainActivityKt$MikaRoot$12$2$1$page$1$2$23$2$1$1> continuation) {
        super(2, continuation);
        this.$memoryRuntime = memoryRuntime;
        this.$m = memoryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$MikaRoot$12$2$1$page$1$2$23$2$1$1(this.$memoryRuntime, this.$m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$MikaRoot$12$2$1$page$1$2$23$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MemoryOpen value = this.$memoryRuntime.getOpenRequest().getValue();
        if (value != null) {
            this.$m.select(value.getDraftId() != null ? Segment.Pending : Segment.Skills);
        }
        return Unit.INSTANCE;
    }
}
