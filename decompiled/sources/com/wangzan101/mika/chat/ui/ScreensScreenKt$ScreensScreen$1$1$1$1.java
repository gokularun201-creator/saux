package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.task.TaskRun;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: ScreensScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/chat/ui/ScreenRow;", "s", "Lcom/wangzan101/mika/core/agent/TaskState;", "id", "", "web", "", "acts", "", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ScreensScreenKt$ScreensScreen$1$1$1$1", f = "ScreensScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ScreensScreenKt$ScreensScreen$1$1$1$1 extends SuspendLambda implements Function5<TaskState, Integer, Boolean, List<? extends RunEvent.Activity>, Continuation<? super ScreenRow>, Object> {
    final /* synthetic */ TaskRun $run;
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreensScreenKt$ScreensScreen$1$1$1$1(TaskRun taskRun, Continuation<? super ScreensScreenKt$ScreensScreen$1$1$1$1> continuation) {
        super(5, continuation);
        this.$run = taskRun;
    }

    public final Object invoke(TaskState taskState, int i, boolean z, List<RunEvent.Activity> list, Continuation<? super ScreenRow> continuation) {
        ScreensScreenKt$ScreensScreen$1$1$1$1 screensScreenKt$ScreensScreen$1$1$1$1 = new ScreensScreenKt$ScreensScreen$1$1$1$1(this.$run, continuation);
        screensScreenKt$ScreensScreen$1$1$1$1.L$0 = taskState;
        screensScreenKt$ScreensScreen$1$1$1$1.I$0 = i;
        screensScreenKt$ScreensScreen$1$1$1$1.Z$0 = z;
        screensScreenKt$ScreensScreen$1$1$1$1.L$1 = list;
        return screensScreenKt$ScreensScreen$1$1$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(TaskState taskState, Integer num, Boolean bool, List<? extends RunEvent.Activity> list, Continuation<? super ScreenRow> continuation) {
        return invoke(taskState, num.intValue(), bool.booleanValue(), (List<RunEvent.Activity>) list, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TaskState taskState = (TaskState) this.L$0;
        return new ScreenRow(this.$run.getKey(), this.$run.getConversationId(), this.$run.getGoal(), this.I$0, taskState, null, this.Z$0, ((List) this.L$1).size(), 32, null);
    }
}
