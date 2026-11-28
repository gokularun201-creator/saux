package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlow;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$assembleGate$taskGate$6", f = "RunPhoneStage.kt", i = {}, l = {LZMA2Options.NICE_LEN_MAX}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$assembleGate$taskGate$6 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ TaskRun $this_assembleGate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$assembleGate$taskGate$6(TaskRun taskRun, Continuation<? super RunPhoneStageKt$assembleGate$taskGate$6> continuation) {
        super(1, continuation);
        this.$this_assembleGate = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPhoneStageKt$assembleGate$taskGate$6(this.$this_assembleGate, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((RunPhoneStageKt$assembleGate$taskGate$6) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AndroidScreen screen;
        StateFlow<AndroidScreen.TargetApp> target;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PhoneSide phone = this.$this_assembleGate.getPhone();
            AndroidScreen.TargetApp value = (phone == null || (screen = phone.getScreen()) == null || (target = screen.getTarget()) == null) ? null : target.getValue();
            if (value != null && value.getTaskId() >= 0) {
                this.label = 1;
                obj = RunPhoneStageKt.moveBackToAgent(this.$this_assembleGate, value.getTaskId(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = ((Boolean) obj).booleanValue();
        return Boxing.boxBoolean(z);
    }
}
