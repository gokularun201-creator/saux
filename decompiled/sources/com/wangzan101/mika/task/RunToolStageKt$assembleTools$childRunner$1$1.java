package com.wangzan101.mika.task;

import com.wangzan101.mika.plugin.PluginPromptHook;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RunToolStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunToolStageKt$assembleTools$childRunner$1$1", f = "RunToolStage.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
final class RunToolStageKt$assembleTools$childRunner$1$1 extends SuspendLambda implements Function2<String, Continuation<? super String>, Object> {
    final /* synthetic */ PluginPromptHook $promptHook;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunToolStageKt$assembleTools$childRunner$1$1(PluginPromptHook pluginPromptHook, Continuation<? super RunToolStageKt$assembleTools$childRunner$1$1> continuation) {
        super(2, continuation);
        this.$promptHook = pluginPromptHook;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunToolStageKt$assembleTools$childRunner$1$1 runToolStageKt$assembleTools$childRunner$1$1 = new RunToolStageKt$assembleTools$childRunner$1$1(this.$promptHook, continuation);
        runToolStageKt$assembleTools$childRunner$1$1.L$0 = obj;
        return runToolStageKt$assembleTools$childRunner$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super String> continuation) {
        return ((RunToolStageKt$assembleTools$childRunner$1$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            obj = this.$promptHook.transform(str, this);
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
