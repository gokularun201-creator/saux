package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallControlOpsKt;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallTaskBrief;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$13$1$1", f = "CallSettingsScreen.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$13$1$1 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
    final /* synthetic */ CallRuntime $runtime;
    final /* synthetic */ CallTaskSubmission $submission;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$13$1$1(CallRuntime callRuntime, CallTaskSubmission callTaskSubmission, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$13$1$1> continuation) {
        super(1, continuation);
        this.$runtime = callRuntime;
        this.$submission = callTaskSubmission;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$13$1$1(this.$runtime, this.$submission, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CallActionResult> continuation) {
        return ((CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$13$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CallRuntime callRuntime = this.$runtime;
            String number = this.$submission.getNumber();
            String simId = this.$submission.getSimId();
            CallTaskBrief brief = this.$submission.getBrief();
            this.label = 1;
            obj = CallControlOpsKt.dial(callRuntime, number, (8 & 2) != 0 ? null : simId, (8 & 4) != 0 ? null : brief, (8 & 8) != 0 ? null : null, this);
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
