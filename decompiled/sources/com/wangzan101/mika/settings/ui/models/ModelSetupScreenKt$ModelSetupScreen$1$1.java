package com.wangzan101.mika.settings.ui.models;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.core.model.ModelRole;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupScreenKt$ModelSetupScreen$1$1", f = "ModelSetupScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupScreenKt$ModelSetupScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $allModels$delegate;
    final /* synthetic */ MutableState<String> $openProvider$delegate;
    final /* synthetic */ MutableState<ModelRole> $picking$delegate;
    final /* synthetic */ MutableState<Integer> $pickingFallbackSlot$delegate;
    final /* synthetic */ MutableState<Boolean> $showProviders$delegate;
    final /* synthetic */ MutableState<SignInKind> $signInSheet$delegate;
    final /* synthetic */ State<ModelSetupUi> $ui$delegate;
    final /* synthetic */ ModelSetupViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupScreenKt$ModelSetupScreen$1$1(ModelSetupViewModel modelSetupViewModel, State<ModelSetupUi> state, MutableState<SignInKind> mutableState, MutableState<ModelRole> mutableState2, MutableState<Integer> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, Continuation<? super ModelSetupScreenKt$ModelSetupScreen$1$1> continuation) {
        super(2, continuation);
        this.$vm = modelSetupViewModel;
        this.$ui$delegate = state;
        this.$signInSheet$delegate = mutableState;
        this.$picking$delegate = mutableState2;
        this.$pickingFallbackSlot$delegate = mutableState3;
        this.$openProvider$delegate = mutableState4;
        this.$allModels$delegate = mutableState5;
        this.$showProviders$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelSetupScreenKt$ModelSetupScreen$1$1(this.$vm, this.$ui$delegate, this.$signInSheet$delegate, this.$picking$delegate, this.$pickingFallbackSlot$delegate, this.$openProvider$delegate, this.$allModels$delegate, this.$showProviders$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ModelSetupScreenKt$ModelSetupScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String signedInProvider = ModelSetupScreenKt.ModelSetupScreen$lambda$3(this.$ui$delegate).getSignedInProvider();
            if (signedInProvider == null) {
                return Unit.INSTANCE;
            }
            ModelSetupScreenKt.ModelSetupScreen$lambda$44(this.$signInSheet$delegate, null);
            if (ModelSetupScreenKt.ModelSetupScreen$lambda$7(this.$picking$delegate) == null && ModelSetupScreenKt.ModelSetupScreen$lambda$15(this.$pickingFallbackSlot$delegate) == null) {
                ModelSetupScreenKt.ModelSetupScreen$lambda$28(this.$openProvider$delegate, signedInProvider);
                ModelSetupScreenKt.ModelSetupScreen$lambda$32(this.$allModels$delegate, false);
                ModelSetupScreenKt.ModelSetupScreen$lambda$40(this.$showProviders$delegate, false);
            }
            ModelSetupSignInOpsKt.signedInShown(this.$vm);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
