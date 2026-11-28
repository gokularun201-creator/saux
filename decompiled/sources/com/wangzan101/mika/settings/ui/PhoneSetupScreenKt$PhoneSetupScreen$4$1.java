package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.device.shell.SetupPhase;
import com.wangzan101.mika.core.device.shell.SetupStep;
import com.wangzan101.mika.core.device.shell.SetupView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PhoneSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.PhoneSetupScreenKt$PhoneSetupScreen$4$1", f = "PhoneSetupScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PhoneSetupScreenKt$PhoneSetupScreen$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<SetupStep> $revisit$delegate;
    final /* synthetic */ SetupView $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhoneSetupScreenKt$PhoneSetupScreen$4$1(SetupView setupView, MutableState<SetupStep> mutableState, Continuation<? super PhoneSetupScreenKt$PhoneSetupScreen$4$1> continuation) {
        super(2, continuation);
        this.$view = setupView;
        this.$revisit$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhoneSetupScreenKt$PhoneSetupScreen$4$1(this.$view, this.$revisit$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhoneSetupScreenKt$PhoneSetupScreen$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$view.getPhase() == SetupPhase.Working || this.$view.getPhase() == SetupPhase.Success) {
            this.$revisit$delegate.setValue(null);
        }
        return Unit.INSTANCE;
    }
}
