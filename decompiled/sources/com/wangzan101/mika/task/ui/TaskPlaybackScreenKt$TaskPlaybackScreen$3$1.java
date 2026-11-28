package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$TaskPlaybackScreen$3$1", f = "TaskPlaybackScreen.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
final class TaskPlaybackScreenKt$TaskPlaybackScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $current;
    final /* synthetic */ List<ReplayFrame> $frames;
    final /* synthetic */ MutableState<Boolean> $playing$delegate;
    final /* synthetic */ MutableIntState $position$delegate;
    final /* synthetic */ MutableIntState $ready$delegate;
    final /* synthetic */ MutableIntState $speedIndex$delegate;
    final /* synthetic */ List<Float> $speeds;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskPlaybackScreenKt$TaskPlaybackScreen$3$1(int i, List<ReplayFrame> list, List<Float> list2, MutableState<Boolean> mutableState, MutableIntState mutableIntState, MutableIntState mutableIntState2, MutableIntState mutableIntState3, Continuation<? super TaskPlaybackScreenKt$TaskPlaybackScreen$3$1> continuation) {
        super(2, continuation);
        this.$current = i;
        this.$frames = list;
        this.$speeds = list2;
        this.$playing$delegate = mutableState;
        this.$ready$delegate = mutableIntState;
        this.$speedIndex$delegate = mutableIntState2;
        this.$position$delegate = mutableIntState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskPlaybackScreenKt$TaskPlaybackScreen$3$1(this.$current, this.$frames, this.$speeds, this.$playing$delegate, this.$ready$delegate, this.$speedIndex$delegate, this.$position$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskPlaybackScreenKt$TaskPlaybackScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$10(this.$playing$delegate) && TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$13(this.$ready$delegate) == this.$current && !this.$frames.isEmpty()) {
                this.label = 1;
                if (DelayKt.delay((long) (TaskReportViewModel.INSTANCE.frameDuration$app_release(this.$frames.get(this.$current)) / this.$speeds.get(TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$7(this.$speedIndex$delegate)).floatValue()), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$current >= CollectionsKt.getLastIndex(this.$frames)) {
            TaskPlaybackScreenKt.TaskPlaybackScreen$lambda$11(this.$playing$delegate, false);
        } else {
            this.$position$delegate.setIntValue(this.$current + 1);
        }
        return Unit.INSTANCE;
    }
}
