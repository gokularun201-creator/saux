package com.wangzan101.mika.task;

import com.wangzan101.mika.media.ShareableFile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/media/ShareableFile;", "path", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$screen$9", f = "RunPhoneStage.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$connectPhone$screen$9 extends SuspendLambda implements Function2<String, Continuation<? super ShareableFile>, Object> {
    final /* synthetic */ TaskRun $this_connectPhone;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$connectPhone$screen$9(TaskRun taskRun, Continuation<? super RunPhoneStageKt$connectPhone$screen$9> continuation) {
        super(2, continuation);
        this.$this_connectPhone = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunPhoneStageKt$connectPhone$screen$9 runPhoneStageKt$connectPhone$screen$9 = new RunPhoneStageKt$connectPhone$screen$9(this.$this_connectPhone, continuation);
        runPhoneStageKt$connectPhone$screen$9.L$0 = obj;
        return runPhoneStageKt$connectPhone$screen$9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super ShareableFile> continuation) {
        return ((RunPhoneStageKt$connectPhone$screen$9) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            obj = this.$this_connectPhone.getPhoneRuntime().shareWorkspaceAudio$app_release(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
