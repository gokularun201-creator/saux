package com.wangzan101.mika.settings.ui.models;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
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

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupScreenKt$ModelSetupScreen$2$1", f = "ModelSetupScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupScreenKt$ModelSetupScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<SignInKind> $signInSheet$delegate;
    final /* synthetic */ State<ModelSetupUi> $ui$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupScreenKt$ModelSetupScreen$2$1(MutableState<SignInKind> mutableState, State<ModelSetupUi> state, Continuation<? super ModelSetupScreenKt$ModelSetupScreen$2$1> continuation) {
        super(2, continuation);
        this.$signInSheet$delegate = mutableState;
        this.$ui$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelSetupScreenKt$ModelSetupScreen$2$1(this.$signInSheet$delegate, this.$ui$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ModelSetupScreenKt$ModelSetupScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ChatGptAccount chatGptAccount;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (ModelSetupScreenKt.ModelSetupScreen$lambda$43(this.$signInSheet$delegate) == SignInKind.ChatGpt && (chatGptAccount = ModelSetupScreenKt.ModelSetupScreen$lambda$3(this.$ui$delegate).getChatGptAccount()) != null && chatGptAccount.getSignedIn() && Intrinsics.areEqual(ModelSetupScreenKt.ModelSetupScreen$lambda$3(this.$ui$delegate).getChatGptSignIn(), ListState.Idle.INSTANCE)) {
                ModelSetupScreenKt.ModelSetupScreen$lambda$44(this.$signInSheet$delegate, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
