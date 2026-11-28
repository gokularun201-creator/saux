package com.wangzan101.mika.task;

import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.settings.AppAccessStore;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2$1$2", f = "RunPhoneStage.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$connectPhone$agentDisplay$2$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunAssembly $a;
    final /* synthetic */ AppAccessStore $appAccess;
    final /* synthetic */ RunAssembly $dispatcher$delegate;
    final /* synthetic */ TaskRun $this_connectPhone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$connectPhone$agentDisplay$2$1$2(AppAccessStore appAccessStore, RunAssembly runAssembly, TaskRun taskRun, RunAssembly runAssembly2, Continuation<? super RunPhoneStageKt$connectPhone$agentDisplay$2$1$2> continuation) {
        super(2, continuation);
        this.$appAccess = appAccessStore;
        this.$a = runAssembly;
        this.$this_connectPhone = taskRun;
        this.$dispatcher$delegate = runAssembly2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunPhoneStageKt$connectPhone$agentDisplay$2$1$2(this.$appAccess, this.$a, this.$this_connectPhone, this.$dispatcher$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RunPhoneStageKt$connectPhone$agentDisplay$2$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ RunAssembly $a;
        final /* synthetic */ RunAssembly $dispatcher$delegate;
        final /* synthetic */ TaskRun $this_connectPhone;

        AnonymousClass1(RunAssembly runAssembly, TaskRun taskRun, RunAssembly runAssembly2) {
            this.$a = runAssembly;
            this.$this_connectPhone = taskRun;
            this.$dispatcher$delegate = runAssembly2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object emit(AppAccessState appAccessState, Continuation<? super Unit> continuation) {
            RunPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1 runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1;
            if (continuation instanceof RunPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1) {
                runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1 = (RunPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1) continuation;
                if ((runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                    runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1 = new RunPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1(this, continuation);
                }
            } else {
                runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1 = new RunPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1(this, continuation);
            }
            Object objPreviewAllowed = runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objPreviewAllowed);
                ToolDispatcher dispatcher = this.$dispatcher$delegate.getDispatcher();
                if (!Intrinsics.areEqual(dispatcher != null ? dispatcher.getSurface() : null, "web")) {
                    RunAssembly runAssembly = this.$a;
                    runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1.label = 1;
                    objPreviewAllowed = runAssembly.previewAllowed(runPhoneStageKt$connectPhone$agentDisplay$2$1$2$1$emit$1);
                    if (objPreviewAllowed == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPreviewAllowed);
            if (!((Boolean) objPreviewAllowed).booleanValue()) {
                this.$this_connectPhone.getRunState().get_frames$app_release().setValue(null);
                this.$this_connectPhone.getRunState().get_phoneFrames$app_release().setValue(null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((AppAccessState) obj, (Continuation<? super Unit>) continuation);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$appAccess.getState().collect(new AnonymousClass1(this.$a, this.$this_connectPhone, this.$dispatcher$delegate), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
