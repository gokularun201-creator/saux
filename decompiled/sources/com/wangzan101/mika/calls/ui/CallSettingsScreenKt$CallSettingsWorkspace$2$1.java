package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$2$1", f = "CallSettingsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallSettingsScreenKt$CallSettingsWorkspace$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $focusRequest;
    final /* synthetic */ MutableIntState $handledFocusRequest$delegate;
    final /* synthetic */ MutableIntState $liveNavigation$delegate;
    final /* synthetic */ MutableState<CallWorkspaceTab> $tab$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CallSettingsWorkspace$2$1(int i, MutableIntState mutableIntState, MutableState<CallWorkspaceTab> mutableState, MutableIntState mutableIntState2, Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$2$1> continuation) {
        super(2, continuation);
        this.$focusRequest = i;
        this.$handledFocusRequest$delegate = mutableIntState;
        this.$tab$delegate = mutableState;
        this.$liveNavigation$delegate = mutableIntState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallSettingsScreenKt$CallSettingsWorkspace$2$1(this.$focusRequest, this.$handledFocusRequest$delegate, this.$tab$delegate, this.$liveNavigation$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallSettingsScreenKt$CallSettingsWorkspace$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        int i = this.$focusRequest;
        if (i > 0 && i != CallSettingsScreenKt.CallSettingsWorkspace$lambda$58(this.$handledFocusRequest$delegate)) {
            CallSettingsScreenKt.CallSettingsWorkspace$lambda$48(this.$tab$delegate, CallWorkspaceTab.Receive);
            CallSettingsScreenKt.CallSettingsWorkspace$lambda$52(this.$liveNavigation$delegate, CallSettingsScreenKt.CallSettingsWorkspace$lambda$51(this.$liveNavigation$delegate) + 1);
            this.$handledFocusRequest$delegate.setIntValue(this.$focusRequest);
        }
        return Unit.INSTANCE;
    }
}
