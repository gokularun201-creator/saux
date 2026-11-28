package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallControlOpsKt;
import com.wangzan101.mika.calls.CallRuntime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;", "expectedCallId", "", "digits"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$16$1$9$1", f = "CallSettingsScreen.kt", i = {}, l = {TarConstants.VERSION_OFFSET}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$16$1$9$1 extends SuspendLambda implements Function3<String, String, Continuation<? super CallActionResult>, Object> {
    final /* synthetic */ CallRuntime $runtime;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$9$1(CallRuntime callRuntime, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$16$1$9$1> continuation) {
        super(3, continuation);
        this.$runtime = callRuntime;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, String str2, Continuation<? super CallActionResult> continuation) {
        CallSettingsScreenKt$CallSettingsWorkspace$16$1$9$1 callSettingsScreenKt$CallSettingsWorkspace$16$1$9$1 = new CallSettingsScreenKt$CallSettingsWorkspace$16$1$9$1(this.$runtime, continuation);
        callSettingsScreenKt$CallSettingsWorkspace$16$1$9$1.L$0 = str;
        callSettingsScreenKt$CallSettingsWorkspace$16$1$9$1.L$1 = str2;
        return callSettingsScreenKt$CallSettingsWorkspace$16$1$9$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            this.L$0 = null;
            this.label = 1;
            obj = CallControlOpsKt.sendDtmf(this.$runtime, str, str2, this);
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
