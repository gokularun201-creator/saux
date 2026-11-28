package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.lazy.LazyListState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$1$1", f = "TaskPlaybackScreen.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
final class TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TaskReport $r;
    final /* synthetic */ PlaybackStage $stage;
    final /* synthetic */ LazyListState $stageScroll;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$1$1(LazyListState lazyListState, TaskReport taskReport, PlaybackStage playbackStage, Continuation<? super TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$1$1> continuation) {
        super(2, continuation);
        this.$stageScroll = lazyListState;
        this.$r = taskReport;
        this.$stage = playbackStage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$1$1(this.$stageScroll, this.$r, this.$stage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskPlaybackScreenKt$TaskPlaybackScreen$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (LazyListState.animateScrollToItem$default(this.$stageScroll, RangesKt.coerceAtLeast(CollectionsKt.indexOf((List<? extends PlaybackStage>) this.$r.getStages(), this.$stage), 0), 0, this, 2, null) == coroutine_suspended) {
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
