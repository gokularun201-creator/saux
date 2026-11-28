package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.ImageBitmap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1", f = "TaskPlaybackScreen.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
final class TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<LoadedPlayback> $displayed$delegate;
    final /* synthetic */ ReplayFrame $frame;
    final /* synthetic */ State<Function0<Unit>> $ready$delegate;
    final /* synthetic */ TaskReportViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1(ReplayFrame replayFrame, TaskReportViewModel taskReportViewModel, MutableState<LoadedPlayback> mutableState, State<? extends Function0<Unit>> state, Continuation<? super TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1> continuation) {
        super(2, continuation);
        this.$frame = replayFrame;
        this.$vm = taskReportViewModel;
        this.$displayed$delegate = mutableState;
        this.$ready$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1(this.$frame, this.$vm, this.$displayed$delegate, this.$ready$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new TaskPlaybackScreenKt$AnimatedPlaybackImage$1$1$bitmap$1(this.$vm, this.$frame, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$displayed$delegate.setValue(new LoadedPlayback(this.$frame, (ImageBitmap) obj));
        TaskPlaybackScreenKt.AnimatedPlaybackImage$lambda$32(this.$ready$delegate).invoke();
        return Unit.INSTANCE;
    }
}
