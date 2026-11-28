package com.wangzan101.mika.ui;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.about.ReleaseInfo;
import com.wangzan101.mika.about.UpdateMirror;
import com.wangzan101.mika.about.UpdateState;
import com.wangzan101.mika.about.ui.AboutCopy;
import com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt;
import com.wangzan101.mika.chat.ConversationSearch;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.chat.ui.ChatWithDrawerKt;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.settings.Prerequisites;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.settings.ui.Fix;
import com.wangzan101.mika.setup.ui.OnboardingState;
import com.wangzan101.mika.setup.ui.OnboardingStep;
import com.wangzan101.mika.task.TaskCenterState;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.voicecall.ui.VoiceCallController;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class MainActivityKt$MikaRoot$12$2$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ State<Boolean> $autoUpdate$delegate;
    final /* synthetic */ Function0<Unit> $back;
    final /* synthetic */ MutableState<Boolean> $browserReturn$delegate;
    final /* synthetic */ Prerequisites.Check $check;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $filesConversation$delegate;
    final /* synthetic */ MutableState<Boolean> $filesFromDrawer$delegate;
    final /* synthetic */ MutableState<String> $focusedCallHistoryId$delegate;
    final /* synthetic */ MutableIntState $localVoiceCall$delegate;
    final /* synthetic */ MemoryRuntime $memoryRuntime;
    final /* synthetic */ State<Boolean> $mirrorEnabled$delegate;
    final /* synthetic */ CoroutineScope $mirrorScope;
    final /* synthetic */ State<List<UpdateMirror>> $mirrors$delegate;
    final /* synthetic */ NavStack $nav;
    final /* synthetic */ Function1<Fix, Unit> $onFix;
    final /* synthetic */ MutableState<OnboardingStep> $onboarding$delegate;
    final /* synthetic */ OnboardingState $onboardingState;
    final /* synthetic */ MutableState<Boolean> $openPhoneOps$delegate;
    final /* synthetic */ boolean $personasOn;
    final /* synthetic */ PhoneSetupPrompt $phoneSetup;
    final /* synthetic */ State<PhoneSetupPrompt.Need> $phoneSetupNeed$delegate;
    final /* synthetic */ MutableState<Integer> $playbackScreenshotId$delegate;
    final /* synthetic */ State<ReleaseInfo> $readyUpdate$delegate;
    final /* synthetic */ String $release;
    final /* synthetic */ MutableState<String> $reportRunId$delegate;
    final /* synthetic */ MutableState<String> $runId$delegate;
    final /* synthetic */ SaveableStateHolder $screenStates;
    final /* synthetic */ MutableState<Boolean> $setupRepair$delegate;
    final /* synthetic */ boolean $sidebarPage;
    final /* synthetic */ MutableState<String> $sourceLegacyText$delegate;
    final /* synthetic */ MutableState<String> $sourceRunId$delegate;
    final /* synthetic */ State<SystemStatus> $status$delegate;
    final /* synthetic */ ProviderStore $store;
    final /* synthetic */ State<UpdateState> $updateState$delegate;
    final /* synthetic */ VoiceCallController $voiceCall;
    final /* synthetic */ CoroutineScope $voiceCallScope;

    /* JADX WARN: Multi-variable type inference failed */
    MainActivityKt$MikaRoot$12$2$1(NavStack navStack, boolean z, MikaApp mikaApp, Context context, Prerequisites.Check check, Function1<? super Fix, Unit> function1, PhoneSetupPrompt phoneSetupPrompt, MutableState<OnboardingStep> mutableState, MutableState<Boolean> mutableState2, ProviderStore providerStore, OnboardingState onboardingState, State<SystemStatus> state, SaveableStateHolder saveableStateHolder, VoiceCallController voiceCallController, Function0<Unit> function0, MutableState<Integer> mutableState3, MutableState<String> mutableState4, State<ReleaseInfo> state2, State<Boolean> state3, State<UpdateState> state4, MemoryRuntime memoryRuntime, CoroutineScope coroutineScope, State<PhoneSetupPrompt.Need> state5, MutableIntState mutableIntState, String str, boolean z2, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, CoroutineScope coroutineScope2, State<Boolean> state6, State<? extends List<UpdateMirror>> state7, MutableState<Boolean> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12) {
        this.$nav = navStack;
        this.$sidebarPage = z;
        this.$app = mikaApp;
        this.$context = context;
        this.$check = check;
        this.$onFix = function1;
        this.$phoneSetup = phoneSetupPrompt;
        this.$onboarding$delegate = mutableState;
        this.$setupRepair$delegate = mutableState2;
        this.$store = providerStore;
        this.$onboardingState = onboardingState;
        this.$status$delegate = state;
        this.$screenStates = saveableStateHolder;
        this.$voiceCall = voiceCallController;
        this.$back = function0;
        this.$playbackScreenshotId$delegate = mutableState3;
        this.$runId$delegate = mutableState4;
        this.$readyUpdate$delegate = state2;
        this.$autoUpdate$delegate = state3;
        this.$updateState$delegate = state4;
        this.$memoryRuntime = memoryRuntime;
        this.$voiceCallScope = coroutineScope;
        this.$phoneSetupNeed$delegate = state5;
        this.$localVoiceCall$delegate = mutableIntState;
        this.$release = str;
        this.$personasOn = z2;
        this.$filesFromDrawer$delegate = mutableState5;
        this.$filesConversation$delegate = mutableState6;
        this.$openPhoneOps$delegate = mutableState7;
        this.$mirrorScope = coroutineScope2;
        this.$mirrorEnabled$delegate = state6;
        this.$mirrors$delegate = state7;
        this.$browserReturn$delegate = mutableState8;
        this.$reportRunId$delegate = mutableState9;
        this.$sourceRunId$delegate = mutableState10;
        this.$sourceLegacyText$delegate = mutableState11;
        this.$focusedCallHistoryId$delegate = mutableState12;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    private static final void invoke$openFromSidebar(boolean z, NavStack navStack, Route route) {
        if (z && navStack.getCurrent() != Route.Chat && navStack.getCurrent() != Route.Personal) {
            navStack.reset();
        }
        navStack.pushFromDrawer(route);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List invoke$lambda$4$lambda$3(Context context) {
        return ConversationStore.INSTANCE.shared(context).list(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$lambda$6$lambda$5(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConversationStore.INSTANCE.shared(context).title(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$22$lambda$21(boolean z, NavStack navStack) {
        invoke$openFromSidebar(z, navStack, Route.Settings);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$19(boolean z, NavStack navStack) {
        invoke$openFromSidebar(z, navStack, Route.Screens);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$24$lambda$23(boolean z, NavStack navStack) {
        invoke$openFromSidebar(z, navStack, Route.About);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(NavStack navStack) {
        navStack.show(Route.Personal);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(boolean z, NavStack navStack) {
        invoke$openFromSidebar(z, navStack, Route.Plans);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11(boolean z, NavStack navStack) {
        invoke$openFromSidebar(z, navStack, Route.Memory);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$14$lambda$13(boolean z, NavStack navStack) {
        invoke$openFromSidebar(z, navStack, Route.Browser);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$16$lambda$15(MikaApp mikaApp, boolean z, NavStack navStack) {
        mikaApp.getTeach().prefill("");
        invoke$openFromSidebar(z, navStack, Route.Teach);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$18$lambda$17(boolean z, NavStack navStack) {
        invoke$openFromSidebar(z, navStack, Route.Calls);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(132712403, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:695)");
        }
        boolean z = true;
        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1514973000, true, new MainActivityKt$MikaRoot$12$2$1$page$1(this.$nav, this.$onFix, this.$phoneSetup, this.$onboarding$delegate, this.$setupRepair$delegate, this.$store, this.$onboardingState, this.$status$delegate, this.$screenStates, this.$app, this.$voiceCall, this.$back, this.$playbackScreenshotId$delegate, this.$runId$delegate, this.$readyUpdate$delegate, this.$autoUpdate$delegate, this.$updateState$delegate, this.$memoryRuntime, this.$check, this.$context, this.$voiceCallScope, this.$phoneSetupNeed$delegate, this.$localVoiceCall$delegate, this.$release, this.$personasOn, this.$filesFromDrawer$delegate, this.$filesConversation$delegate, this.$openPhoneOps$delegate, this.$mirrorScope, this.$mirrorEnabled$delegate, this.$mirrors$delegate, this.$browserReturn$delegate, this.$reportRunId$delegate, this.$sourceRunId$delegate, this.$sourceLegacyText$delegate, this.$focusedCallHistoryId$delegate), composer, 54);
        ProvidableCompositionLocal<AdaptiveLayout> localAdaptiveLayout = AdaptiveWindowKt.getLocalAdaptiveLayout();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localAdaptiveLayout);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final boolean hasNavigation = ((AdaptiveLayout) objConsume).getHasNavigation();
        if (this.$nav.getCurrent() == Route.Chat || this.$nav.getCurrent() == Route.Personal || (hasNavigation && this.$sidebarPage)) {
            composer.startReplaceGroup(-2013301720);
            ChatViewModel chat = this.$app.getChat();
            boolean reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composer, 6);
            SharedFlow<String> changes = ConversationStore.INSTANCE.shared(this.$context).getChanges();
            ConversationSearch search = ConversationStore.INSTANCE.shared(this.$context).getSearch();
            boolean zDrawerDot = AboutCopy.INSTANCE.drawerDot(MainActivityKt.MikaRoot$lambda$73(this.$updateState$delegate));
            boolean reopenDrawer = this.$nav.getReopenDrawer();
            NavStack navStack = this.$nav;
            composer.startReplaceGroup(5004770);
            boolean zChanged = composer.changed(navStack);
            MainActivityKt$MikaRoot$12$2$1$1$1 mainActivityKt$MikaRoot$12$2$1$1$1RememberedValue = composer.rememberedValue();
            if (zChanged || mainActivityKt$MikaRoot$12$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mainActivityKt$MikaRoot$12$2$1$1$1RememberedValue = new MainActivityKt$MikaRoot$12$2$1$1$1(navStack);
                composer.updateRememberedValue(mainActivityKt$MikaRoot$12$2$1$1$1RememberedValue);
            }
            KFunction kFunction = (KFunction) mainActivityKt$MikaRoot$12$2$1$1$1RememberedValue;
            composer.endReplaceGroup();
            NavStack navStack2 = this.$nav;
            composer.startReplaceGroup(5004770);
            boolean zChanged2 = composer.changed(navStack2);
            MainActivityKt$MikaRoot$12$2$1$2$1 mainActivityKt$MikaRoot$12$2$1$2$1RememberedValue = composer.rememberedValue();
            if (zChanged2 || mainActivityKt$MikaRoot$12$2$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mainActivityKt$MikaRoot$12$2$1$2$1RememberedValue = new MainActivityKt$MikaRoot$12$2$1$2$1(navStack2);
                composer.updateRememberedValue(mainActivityKt$MikaRoot$12$2$1$2$1RememberedValue);
            }
            KFunction kFunction2 = (KFunction) mainActivityKt$MikaRoot$12$2$1$2$1RememberedValue;
            composer.endReplaceGroup();
            int resetSerial = this.$nav.getResetSerial();
            StateFlow<Bitmap> frames = this.$nav.getCurrent() == Route.Chat ? this.$app.getTaskState().getFrames() : null;
            TaskCenterState taskState = this.$app.getTaskState();
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(taskState);
            MainActivityKt$MikaRoot$12$2$1$3$1 mainActivityKt$MikaRoot$12$2$1$3$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || mainActivityKt$MikaRoot$12$2$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mainActivityKt$MikaRoot$12$2$1$3$1RememberedValue = new MainActivityKt$MikaRoot$12$2$1$3$1(taskState);
                composer.updateRememberedValue(mainActivityKt$MikaRoot$12$2$1$3$1RememberedValue);
            }
            KFunction kFunction3 = (KFunction) mainActivityKt$MikaRoot$12$2$1$3$1RememberedValue;
            composer.endReplaceGroup();
            if (this.$nav.getCurrent() != Route.Chat && this.$nav.getCurrent() != Route.Personal) {
                z = false;
            }
            boolean z2 = z;
            Prerequisites.Check check = this.$check;
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance2 = composer.changedInstance(this.$context);
            final Context context = this.$context;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$4$lambda$3(context);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            SharedFlow<String> sharedFlow = changes;
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance3 = composer.changedInstance(this.$context);
            final Context context2 = this.$context;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$6$lambda$5(context2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            composer.endReplaceGroup();
            composer.startReplaceGroup(5004770);
            boolean zChanged3 = composer.changed(this.$nav);
            final NavStack navStack3 = this.$nav;
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$8$lambda$7(navStack3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function0 function2 = (Function0) objRememberedValue3;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged4 = composer.changed(this.$nav) | composer.changed(hasNavigation);
            final NavStack navStack4 = this.$nav;
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$10$lambda$9(hasNavigation, navStack4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            Function0 function3 = (Function0) objRememberedValue4;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged5 = composer.changed(hasNavigation) | composer.changed(this.$nav);
            final NavStack navStack5 = this.$nav;
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$12$lambda$11(hasNavigation, navStack5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            Function0 function4 = (Function0) objRememberedValue5;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged6 = composer.changed(hasNavigation) | composer.changed(this.$nav);
            final NavStack navStack6 = this.$nav;
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$14$lambda$13(hasNavigation, navStack6);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            Function0 function5 = (Function0) objRememberedValue6;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance4 = composer.changedInstance(this.$app) | composer.changed(hasNavigation) | composer.changed(this.$nav);
            final MikaApp mikaApp = this.$app;
            final NavStack navStack7 = this.$nav;
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$16$lambda$15(mikaApp, hasNavigation, navStack7);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            Function0 function6 = (Function0) objRememberedValue7;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged7 = composer.changed(hasNavigation) | composer.changed(this.$nav);
            final NavStack navStack8 = this.$nav;
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChanged7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$18$lambda$17(hasNavigation, navStack8);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            Function0 function7 = (Function0) objRememberedValue8;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged8 = composer.changed(hasNavigation) | composer.changed(this.$nav);
            final NavStack navStack9 = this.$nav;
            Object objRememberedValue9 = composer.rememberedValue();
            if (zChanged8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$20$lambda$19(hasNavigation, navStack9);
                    }
                };
                composer.updateRememberedValue(objRememberedValue9);
            }
            Function0 function8 = (Function0) objRememberedValue9;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged9 = composer.changed(hasNavigation) | composer.changed(this.$nav);
            final NavStack navStack10 = this.$nav;
            Object objRememberedValue10 = composer.rememberedValue();
            if (zChanged9 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$22$lambda$21(hasNavigation, navStack10);
                    }
                };
                composer.updateRememberedValue(objRememberedValue10);
            }
            Function0 function9 = (Function0) objRememberedValue10;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged10 = composer.changed(hasNavigation) | composer.changed(this.$nav);
            final NavStack navStack11 = this.$nav;
            Object objRememberedValue11 = composer.rememberedValue();
            if (zChanged10 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt$MikaRoot$12$2$1.invoke$lambda$24$lambda$23(hasNavigation, navStack11);
                    }
                };
                composer.updateRememberedValue(objRememberedValue11);
            }
            composer.endReplaceGroup();
            ChatWithDrawerKt.ChatWithDrawer(chat, check, reduceMotion, function0, sharedFlow, function1, search, function2, function3, function4, function5, function6, function7, function8, function9, (Function0) objRememberedValue11, zDrawerDot, reopenDrawer, (Function0) kFunction, frames, (Function1) kFunction3, z2, (Function0) kFunction2, resetSerial, composableLambdaRememberComposableLambda, composer, 0, 0, CpioConstants.C_ISBLK, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1311815237);
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue12 = composer.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue12);
            }
            composer.endReplaceGroup();
            composableLambdaRememberComposableLambda.invoke((Function0) objRememberedValue12, composer, 54);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
