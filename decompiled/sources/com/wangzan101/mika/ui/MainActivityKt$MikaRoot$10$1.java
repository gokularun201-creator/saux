package com.wangzan101.mika.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.setup.ui.Onboarding;
import com.wangzan101.mika.setup.ui.OnboardingState;
import com.wangzan101.mika.setup.ui.OnboardingStep;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$10$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$MikaRoot$10$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavStack $nav;
    final /* synthetic */ MutableState<OnboardingStep> $onboarding$delegate;
    final /* synthetic */ OnboardingState $onboardingState;
    final /* synthetic */ PhoneSetupPrompt $phoneSetup;
    final /* synthetic */ String $requestedConversation;
    final /* synthetic */ MutableState<Boolean> $setupRepair$delegate;
    final /* synthetic */ State<SystemStatus> $status$delegate;
    final /* synthetic */ ProviderStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$MikaRoot$10$1(String str, NavStack navStack, MutableState<OnboardingStep> mutableState, ProviderStore providerStore, OnboardingState onboardingState, PhoneSetupPrompt phoneSetupPrompt, State<SystemStatus> state, MutableState<Boolean> mutableState2, Continuation<? super MainActivityKt$MikaRoot$10$1> continuation) {
        super(2, continuation);
        this.$requestedConversation = str;
        this.$nav = navStack;
        this.$onboarding$delegate = mutableState;
        this.$store = providerStore;
        this.$onboardingState = onboardingState;
        this.$phoneSetup = phoneSetupPrompt;
        this.$status$delegate = state;
        this.$setupRepair$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$MikaRoot$10$1(this.$requestedConversation, this.$nav, this.$onboarding$delegate, this.$store, this.$onboardingState, this.$phoneSetup, this.$status$delegate, this.$setupRepair$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$MikaRoot$10$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OnboardingStep onboardingStepStart;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (MainActivityKt.MikaRoot$lambda$18(this.$onboarding$delegate) == null && this.$requestedConversation == null && this.$nav.getCurrent() != Route.Personal && (onboardingStepStart = Onboarding.INSTANCE.start(MainActivityKt.MikaRoot$onboardingInputs(this.$store, this.$onboardingState, this.$phoneSetup, this.$status$delegate))) != null) {
                MainActivityKt.MikaRoot$goOnboarding(this.$nav, this.$onboarding$delegate, this.$setupRepair$delegate, onboardingStepStart);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
