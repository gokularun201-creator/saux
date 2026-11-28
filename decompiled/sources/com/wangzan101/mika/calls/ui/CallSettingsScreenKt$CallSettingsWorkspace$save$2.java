package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallSettings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallConfig;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$save$2", f = "CallSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$save$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CallConfig>, Object> {
    final /* synthetic */ Function1<CallConfig, CallConfig> $change;
    final /* synthetic */ CallRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallSettingsScreenKt$CallSettingsWorkspace$save$2(CallRuntime callRuntime, Function1<? super CallConfig, CallConfig> function1, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$save$2> continuation) {
        super(2, continuation);
        this.$runtime = callRuntime;
        this.$change = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallSettingsScreenKt$CallSettingsWorkspace$save$2(this.$runtime, this.$change, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CallConfig> continuation) {
        return ((CallSettingsScreenKt$CallSettingsWorkspace$save$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CallConfig callConfigSave;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CallSettings settings = this.$runtime.getSettings();
        CallRuntime callRuntime = this.$runtime;
        Function1<CallConfig, CallConfig> function1 = this.$change;
        synchronized (settings) {
            callConfigSave = callRuntime.getSettings().save(function1.invoke(callRuntime.getSettings().getState().getValue()));
        }
        return callConfigSave;
    }
}
