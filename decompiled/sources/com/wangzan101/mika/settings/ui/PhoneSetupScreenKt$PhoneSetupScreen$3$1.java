package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.device.shell.SetupStep;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PhoneSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.PhoneSetupScreenKt$PhoneSetupScreen$3$1", f = "PhoneSetupScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PhoneSetupScreenKt$PhoneSetupScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<SetupStep> $revisit$delegate;
    final /* synthetic */ Boolean $revisitDetected;
    final /* synthetic */ MutableState<Boolean> $revisitSawOff$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhoneSetupScreenKt$PhoneSetupScreen$3$1(Boolean bool, MutableState<Boolean> mutableState, MutableState<SetupStep> mutableState2, Continuation<? super PhoneSetupScreenKt$PhoneSetupScreen$3$1> continuation) {
        super(2, continuation);
        this.$revisitDetected = bool;
        this.$revisitSawOff$delegate = mutableState;
        this.$revisit$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhoneSetupScreenKt$PhoneSetupScreen$3$1(this.$revisitDetected, this.$revisitSawOff$delegate, this.$revisit$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhoneSetupScreenKt$PhoneSetupScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (Intrinsics.areEqual(this.$revisitDetected, Boxing.boxBoolean(false))) {
            PhoneSetupScreenKt.PhoneSetupScreen$lambda$46(this.$revisitSawOff$delegate, true);
        } else if (Intrinsics.areEqual(this.$revisitDetected, Boxing.boxBoolean(true)) && PhoneSetupScreenKt.PhoneSetupScreen$lambda$45(this.$revisitSawOff$delegate)) {
            this.$revisit$delegate.setValue(null);
        }
        return Unit.INSTANCE;
    }
}
