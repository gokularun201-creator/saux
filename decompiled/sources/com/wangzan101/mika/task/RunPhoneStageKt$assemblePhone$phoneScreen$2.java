package com.wangzan101.mika.task;

import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$assemblePhone$phoneScreen$2", f = "RunPhoneStage.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$assemblePhone$phoneScreen$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends AppCopy>>, Object> {
    final /* synthetic */ TaskRun $this_assemblePhone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$assemblePhone$phoneScreen$2(TaskRun taskRun, Continuation<? super RunPhoneStageKt$assemblePhone$phoneScreen$2> continuation) {
        super(1, continuation);
        this.$this_assemblePhone = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPhoneStageKt$assemblePhone$phoneScreen$2(this.$this_assemblePhone, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends AppCopy>> continuation) {
        return invoke2((Continuation<? super List<AppCopy>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<AppCopy>> continuation) {
        return ((RunPhoneStageKt$assemblePhone$phoneScreen$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IMikaShell value = this.$this_assemblePhone.getPhoneServices().getHub().getShell().getValue();
            list = null;
            if (value != null) {
                TaskRun taskRun = this.$this_assemblePhone;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1 runPhoneStageKt$assemblePhone$phoneScreen$2$1$1 = new RunPhoneStageKt$assemblePhone$phoneScreen$2$1$1(value, taskRun, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, runPhoneStageKt$assemblePhone$phoneScreen$2$1$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        list = (List) obj;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }
}
