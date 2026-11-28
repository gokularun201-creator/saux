package com.wangzan101.mika.browser.ui;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.capsule.CapsuleRun;
import com.wangzan101.mika.task.TaskRun;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.browser.ui.PageChat$watch$$inlined$flatMapLatest$1", f = "BrowserPageAsk.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
public final class PageChat$watch$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Pair<? extends TaskRun, ? extends CapsuleRun>>, TaskRun, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PageChat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageChat$watch$$inlined$flatMapLatest$1(Continuation continuation, PageChat pageChat) {
        super(3, continuation);
        this.this$0 = pageChat;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Pair<? extends TaskRun, ? extends CapsuleRun>> flowCollector, TaskRun taskRun, Continuation<? super Unit> continuation) {
        PageChat$watch$$inlined$flatMapLatest$1 pageChat$watch$$inlined$flatMapLatest$1 = new PageChat$watch$$inlined$flatMapLatest$1(continuation, this.this$0);
        pageChat$watch$$inlined$flatMapLatest$1.L$0 = flowCollector;
        pageChat$watch$$inlined$flatMapLatest$1.L$1 = taskRun;
        return pageChat$watch$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowCombine;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            PageChat$watch$$inlined$flatMapLatest$1 pageChat$watch$$inlined$flatMapLatest$1 = this;
            TaskRun taskRun = (TaskRun) this.L$1;
            if (taskRun == null) {
                flowCombine = FlowKt.flowOf((Object) null);
            } else {
                flowCombine = FlowKt.combine(taskRun.getState(), taskRun.getTakeoverStage(), taskRun.getActivities(), taskRun.getSteers(), new PageChat$watch$3$1(taskRun, this.this$0, null));
            }
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCombine, pageChat$watch$$inlined$flatMapLatest$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
