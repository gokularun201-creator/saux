package com.wangzan101.mika.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.about.AutomaticUpdates;
import com.wangzan101.mika.about.Diagnostics;
import com.wangzan101.mika.about.DiagnosticsCollector;
import com.wangzan101.mika.about.MikaLinks;
import com.wangzan101.mika.about.QrImage;
import com.wangzan101.mika.about.ReleaseInfo;
import com.wangzan101.mika.about.UpdateChecker;
import com.wangzan101.mika.about.UpdateMirror;
import com.wangzan101.mika.about.UpdateState;
import com.wangzan101.mika.about.ui.AboutScreenKt;
import com.wangzan101.mika.about.ui.LicensesScreenKt;
import com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt;
import com.wangzan101.mika.about.ui.UpdateReadyCapsuleKt;
import com.wangzan101.mika.browser.UserBrowser;
import com.wangzan101.mika.browser.ui.BrowserScreenKt;
import com.wangzan101.mika.browser.ui.WebSitesState;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.ui.CallModeScreenKt;
import com.wangzan101.mika.calls.ui.CallSettingsScreenKt;
import com.wangzan101.mika.cap.phone.display.PipInput;
import com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt;
import com.wangzan101.mika.cap.web.SiteEntry;
import com.wangzan101.mika.cap.web.SiteRegistry;
import com.wangzan101.mika.cap.web.WebHandover;
import com.wangzan101.mika.cap.web.WebSites;
import com.wangzan101.mika.chat.ui.ChatScreenKt;
import com.wangzan101.mika.chat.ui.ChatTarget;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.chat.ui.ScreensScreenKt;
import com.wangzan101.mika.chat.ui.SourceScreenKt;
import com.wangzan101.mika.chat.ui.SourceViewModel;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.files.ui.FileLibraryScreenKt;
import com.wangzan101.mika.knowledge.FileRouteStore;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.memory.ui.MemoryScreenKt;
import com.wangzan101.mika.memory.ui.MemoryViewModel;
import com.wangzan101.mika.personal.PersonalRuntime;
import com.wangzan101.mika.personal.ui.PersonalAgentScreenKt;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.settings.ApprovalControl;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.settings.Prerequisites;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.settings.ui.Fix;
import com.wangzan101.mika.settings.ui.PersonaScreenKt;
import com.wangzan101.mika.settings.ui.PhoneSetupScreenKt;
import com.wangzan101.mika.settings.ui.SettingsScreenKt;
import com.wangzan101.mika.settings.ui.UsageScreenKt;
import com.wangzan101.mika.settings.ui.models.ImageModelScreenKt;
import com.wangzan101.mika.settings.ui.models.ModelSetupScreenKt;
import com.wangzan101.mika.settings.ui.models.ModelsScreenKt;
import com.wangzan101.mika.setup.ui.Onboarding;
import com.wangzan101.mika.setup.ui.OnboardingState;
import com.wangzan101.mika.setup.ui.OnboardingStep;
import com.wangzan101.mika.setup.ui.WelcomeScreenKt;
import com.wangzan101.mika.task.ConfirmationNotifier;
import com.wangzan101.mika.task.TaskCenterState;
import com.wangzan101.mika.task.TaskCenterStateKt;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.ui.PlansScreenKt;
import com.wangzan101.mika.task.ui.RunTimelineScreenKt;
import com.wangzan101.mika.task.ui.RunTimelineViewModel;
import com.wangzan101.mika.task.ui.TaskPlaybackScreenKt;
import com.wangzan101.mika.task.ui.TaskReportScreenKt;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import com.wangzan101.mika.teach.TeachRuntime;
import com.wangzan101.mika.teach.ui.TeachScreenKt;
import com.wangzan101.mika.ui.components.GlassBackdrop;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.voice.VoiceInput;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.ui.SpeechModelScreenKt;
import com.wangzan101.mika.voice.ui.VoiceCatalogScreenKt;
import com.wangzan101.mika.voice.ui.VoiceModelScreenKt;
import com.wangzan101.mika.voice.ui.VoiceServicesScreenKt;
import com.wangzan101.mika.voice.ui.VoiceSetupKt;
import com.wangzan101.mika.voicecall.ui.VoiceCallController;
import com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt;
import java.io.UnsupportedEncodingException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class MainActivityKt$MikaRoot$12$2$1$page$1 implements Function3<Function0<? extends Unit>, Composer, Integer, Unit> {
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
    final /* synthetic */ MutableState<String> $sourceLegacyText$delegate;
    final /* synthetic */ MutableState<String> $sourceRunId$delegate;
    final /* synthetic */ State<SystemStatus> $status$delegate;
    final /* synthetic */ ProviderStore $store;
    final /* synthetic */ State<UpdateState> $updateState$delegate;
    final /* synthetic */ VoiceCallController $voiceCall;
    final /* synthetic */ CoroutineScope $voiceCallScope;

    /* JADX WARN: Multi-variable type inference failed */
    MainActivityKt$MikaRoot$12$2$1$page$1(NavStack navStack, Function1<? super Fix, Unit> function1, PhoneSetupPrompt phoneSetupPrompt, MutableState<OnboardingStep> mutableState, MutableState<Boolean> mutableState2, ProviderStore providerStore, OnboardingState onboardingState, State<SystemStatus> state, SaveableStateHolder saveableStateHolder, MikaApp mikaApp, VoiceCallController voiceCallController, Function0<Unit> function0, MutableState<Integer> mutableState3, MutableState<String> mutableState4, State<ReleaseInfo> state2, State<Boolean> state3, State<UpdateState> state4, MemoryRuntime memoryRuntime, Prerequisites.Check check, Context context, CoroutineScope coroutineScope, State<PhoneSetupPrompt.Need> state5, MutableIntState mutableIntState, String str, boolean z, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, CoroutineScope coroutineScope2, State<Boolean> state6, State<? extends List<UpdateMirror>> state7, MutableState<Boolean> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12) {
        this.$nav = navStack;
        this.$onFix = function1;
        this.$phoneSetup = phoneSetupPrompt;
        this.$onboarding$delegate = mutableState;
        this.$setupRepair$delegate = mutableState2;
        this.$store = providerStore;
        this.$onboardingState = onboardingState;
        this.$status$delegate = state;
        this.$screenStates = saveableStateHolder;
        this.$app = mikaApp;
        this.$voiceCall = voiceCallController;
        this.$back = function0;
        this.$playbackScreenshotId$delegate = mutableState3;
        this.$runId$delegate = mutableState4;
        this.$readyUpdate$delegate = state2;
        this.$autoUpdate$delegate = state3;
        this.$updateState$delegate = state4;
        this.$memoryRuntime = memoryRuntime;
        this.$check = check;
        this.$context = context;
        this.$voiceCallScope = coroutineScope;
        this.$phoneSetupNeed$delegate = state5;
        this.$localVoiceCall$delegate = mutableIntState;
        this.$release = str;
        this.$personasOn = z;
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

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, Composer composer, Integer num) {
        invoke((Function0<Unit>) function0, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function4<AnimatedContentScope, List<? extends Route>, Composer, Integer, Unit> {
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
        final /* synthetic */ Function0<Unit> $openDrawer;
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
        final /* synthetic */ MutableState<String> $sourceLegacyText$delegate;
        final /* synthetic */ MutableState<String> $sourceRunId$delegate;
        final /* synthetic */ State<SystemStatus> $status$delegate;
        final /* synthetic */ ProviderStore $store;
        final /* synthetic */ State<UpdateState> $updateState$delegate;
        final /* synthetic */ VoiceCallController $voiceCall;
        final /* synthetic */ CoroutineScope $voiceCallScope;

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$WhenMappings */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Route.values().length];
                try {
                    iArr[Route.PhoneSetup.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Route.Welcome.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Route.ModelSetup.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Route.Chat.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Route.Personal.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Route.Settings.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Route.Models.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Route.VoiceModel.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Route.VoiceCall.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Route.CallMode.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Route.RealtimeVoice.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Route.VoiceServices.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[Route.VoiceCatalog.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[Route.ImageModel.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[Route.Persona.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[Route.Usage.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[Route.SpeechModel.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[Route.About.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[Route.UpdateMirrors.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[Route.License.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[Route.Browser.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr[Route.Files.ordinal()] = 22;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr[Route.Memory.ordinal()] = 23;
                } catch (NoSuchFieldError unused23) {
                }
                try {
                    iArr[Route.Run.ordinal()] = 24;
                } catch (NoSuchFieldError unused24) {
                }
                try {
                    iArr[Route.Report.ordinal()] = 25;
                } catch (NoSuchFieldError unused25) {
                }
                try {
                    iArr[Route.Playback.ordinal()] = 26;
                } catch (NoSuchFieldError unused26) {
                }
                try {
                    iArr[Route.Source.ordinal()] = 27;
                } catch (NoSuchFieldError unused27) {
                }
                try {
                    iArr[Route.Plans.ordinal()] = 28;
                } catch (NoSuchFieldError unused28) {
                }
                try {
                    iArr[Route.Teach.ordinal()] = 29;
                } catch (NoSuchFieldError unused29) {
                }
                try {
                    iArr[Route.Screens.ordinal()] = 30;
                } catch (NoSuchFieldError unused30) {
                }
                try {
                    iArr[Route.Calls.ordinal()] = 31;
                } catch (NoSuchFieldError unused31) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Fix, Unit> function1, PhoneSetupPrompt phoneSetupPrompt, MutableState<OnboardingStep> mutableState, NavStack navStack, MutableState<Boolean> mutableState2, ProviderStore providerStore, OnboardingState onboardingState, State<SystemStatus> state, SaveableStateHolder saveableStateHolder, MikaApp mikaApp, VoiceCallController voiceCallController, Function0<Unit> function0, MutableState<Integer> mutableState3, MutableState<String> mutableState4, State<ReleaseInfo> state2, State<Boolean> state3, State<UpdateState> state4, Function0<Unit> function2, MemoryRuntime memoryRuntime, Prerequisites.Check check, Context context, CoroutineScope coroutineScope, State<PhoneSetupPrompt.Need> state5, MutableIntState mutableIntState, String str, boolean z, MutableState<Boolean> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, CoroutineScope coroutineScope2, State<Boolean> state6, State<? extends List<UpdateMirror>> state7, MutableState<Boolean> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12) {
            this.$onFix = function1;
            this.$phoneSetup = phoneSetupPrompt;
            this.$onboarding$delegate = mutableState;
            this.$nav = navStack;
            this.$setupRepair$delegate = mutableState2;
            this.$store = providerStore;
            this.$onboardingState = onboardingState;
            this.$status$delegate = state;
            this.$screenStates = saveableStateHolder;
            this.$app = mikaApp;
            this.$voiceCall = voiceCallController;
            this.$back = function0;
            this.$playbackScreenshotId$delegate = mutableState3;
            this.$runId$delegate = mutableState4;
            this.$readyUpdate$delegate = state2;
            this.$autoUpdate$delegate = state3;
            this.$updateState$delegate = state4;
            this.$openDrawer = function2;
            this.$memoryRuntime = memoryRuntime;
            this.$check = check;
            this.$context = context;
            this.$voiceCallScope = coroutineScope;
            this.$phoneSetupNeed$delegate = state5;
            this.$localVoiceCall$delegate = mutableIntState;
            this.$release = str;
            this.$personasOn = z;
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

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, List<? extends Route> list, Composer composer, Integer num) {
            invoke(animatedContentScope, list, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(AnimatedContentScope NavSlide, List<? extends Route> stack, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(NavSlide, "$this$NavSlide");
            Intrinsics.checkNotNullParameter(stack, "stack");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-266613252, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:698)");
            }
            Route route = (Route) CollectionsKt.last((List) stack);
            switch (WhenMappings.$EnumSwitchMapping$0[route.ordinal()]) {
                case 1:
                    composer.startReplaceGroup(1482705603);
                    SystemStatus systemStatusMikaRoot$lambda$46 = MainActivityKt.MikaRoot$lambda$46(this.$status$delegate);
                    boolean zMikaRoot$lambda$14 = MainActivityKt.MikaRoot$lambda$14(this.$setupRepair$delegate);
                    Function1<Fix, Unit> function1 = this.$onFix;
                    boolean z = MainActivityKt.MikaRoot$lambda$18(this.$onboarding$delegate) == OnboardingStep.Phone;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChangedInstance = composer.changedInstance(this.$phoneSetup) | composer.changed(this.$onboarding$delegate) | composer.changed(this.$nav) | composer.changed(this.$setupRepair$delegate);
                    final PhoneSetupPrompt phoneSetupPrompt = this.$phoneSetup;
                    final NavStack navStack = this.$nav;
                    final MutableState<OnboardingStep> mutableState = this.$onboarding$delegate;
                    final MutableState<Boolean> mutableState2 = this.$setupRepair$delegate;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$1$lambda$0(phoneSetupPrompt, navStack, mutableState, mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    PhoneSetupScreenKt.PhoneSetupScreen(systemStatusMikaRoot$lambda$46, zMikaRoot$lambda$14, function1, z, (Function0) objRememberedValue, composer, 0, 0);
                    composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    break;
                case 2:
                    composer.startReplaceGroup(1482713648);
                    composer.startReplaceGroup(-1746271574);
                    boolean zChanged = composer.changed(this.$onboarding$delegate) | composer.changed(this.$nav) | composer.changed(this.$setupRepair$delegate);
                    final NavStack navStack2 = this.$nav;
                    final MutableState<OnboardingStep> mutableState3 = this.$onboarding$delegate;
                    final MutableState<Boolean> mutableState4 = this.$setupRepair$delegate;
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$3$lambda$2(navStack2, mutableState3, mutableState4);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    composer.endReplaceGroup();
                    WelcomeScreenKt.WelcomeScreen((Function0) objRememberedValue2, composer, 0);
                    composer.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    break;
                case 3:
                    composer.startReplaceGroup(-1280421283);
                    final boolean z2 = MainActivityKt.MikaRoot$lambda$18(this.$onboarding$delegate) == OnboardingStep.Model;
                    ProviderStore providerStore = this.$store;
                    composer.startReplaceGroup(-1224400529);
                    boolean zChanged2 = composer.changed(z2) | composer.changed(this.$onboarding$delegate) | composer.changed(this.$nav) | composer.changed(this.$setupRepair$delegate);
                    final NavStack navStack3 = this.$nav;
                    final MutableState<OnboardingStep> mutableState5 = this.$onboarding$delegate;
                    final MutableState<Boolean> mutableState6 = this.$setupRepair$delegate;
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$5$lambda$4(z2, navStack3, mutableState5, mutableState6);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function0 = (Function0) objRememberedValue3;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1224400529);
                    boolean zChanged3 = composer.changed(z2) | composer.changedInstance(this.$onboardingState) | composer.changed(this.$onboarding$delegate) | composer.changed(this.$nav) | composer.changed(this.$setupRepair$delegate) | composer.changedInstance(this.$store) | composer.changed(this.$status$delegate) | composer.changedInstance(this.$phoneSetup);
                    final OnboardingState onboardingState = this.$onboardingState;
                    final NavStack navStack4 = this.$nav;
                    final ProviderStore providerStore2 = this.$store;
                    final PhoneSetupPrompt phoneSetupPrompt2 = this.$phoneSetup;
                    final State<SystemStatus> state = this.$status$delegate;
                    final MutableState<OnboardingStep> mutableState7 = this.$onboarding$delegate;
                    final MutableState<Boolean> mutableState8 = this.$setupRepair$delegate;
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        final boolean z3 = z2;
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$7$lambda$6(z3, onboardingState, navStack4, providerStore2, phoneSetupPrompt2, state, mutableState7, mutableState8);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    composer.endReplaceGroup();
                    ModelSetupScreenKt.ModelSetupScreen(providerStore, z2, function0, (Function0) objRememberedValue4, null, null, null, null, null, null, composer, 0, PointerIconCompat.TYPE_TEXT);
                    composer.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                    break;
                case 4:
                case 5:
                    composer.startReplaceGroup(1482740361);
                    this.$screenStates.SaveableStateProvider(route.name(), ComposableLambdaKt.rememberComposableLambda(-1415681062, true, new AnonymousClass5(this.$app, route, this.$readyUpdate$delegate, this.$autoUpdate$delegate, this.$updateState$delegate, this.$openDrawer, this.$nav, this.$memoryRuntime, this.$check, this.$context, this.$runId$delegate, this.$onFix, this.$voiceCallScope, this.$status$delegate, this.$phoneSetupNeed$delegate, this.$localVoiceCall$delegate), composer, 54), composer, 48);
                    composer.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                    break;
                case 6:
                    composer.startReplaceGroup(-1275001057);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(-710375384, true, new AnonymousClass6(this.$release, this.$personasOn, this.$nav, this.$app, this.$store, this.$onFix, this.$back, this.$filesFromDrawer$delegate, this.$filesConversation$delegate, this.$openPhoneOps$delegate, this.$status$delegate, SnapshotStateKt.collectAsState(this.$app.getApprovals().getAutonomous(), null, composer, 0, 1), this.$updateState$delegate), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                    break;
                case 7:
                    composer.startReplaceGroup(1482930765);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(-734066233, true, new AnonymousClass7(this.$store, this.$back, this.$nav), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                    break;
                case 8:
                    composer.startReplaceGroup(1482943337);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(-757757082, true, new AnonymousClass8(this.$store, this.$back, this.$nav), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                    break;
                case 9:
                    composer.startReplaceGroup(1482947679);
                    VoiceCallController voiceCallController = this.$voiceCall;
                    composer.startReplaceGroup(5004770);
                    boolean zChanged4 = composer.changed(this.$nav);
                    final NavStack navStack5 = this.$nav;
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChanged4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$10$lambda$9(navStack5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    composer.endReplaceGroup();
                    VoiceCallControllerKt.VoiceCallScreen(voiceCallController, (Function0) objRememberedValue5, composer, 0);
                    composer.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                    break;
                case 10:
                    composer.startReplaceGroup(1482951897);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(-805138780, true, new AnonymousClass10(this.$back, this.$nav), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit9 = Unit.INSTANCE;
                    break;
                case 11:
                    composer.startReplaceGroup(1482960021);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(-828829629, true, new AnonymousClass11(this.$store, this.$back, this.$nav), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                    break;
                case 12:
                    composer.startReplaceGroup(1482966985);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(994096337, true, new AnonymousClass12(this.$store, this.$back, this.$nav), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit11 = Unit.INSTANCE;
                    break;
                case 13:
                    composer.startReplaceGroup(1482972564);
                    final Context context = this.$context;
                    final Function0<Unit> function2 = this.$back;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(970405488, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MainActivityKt.MikaRoot.12.2.1.page.1.2.13
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(970405488, i2, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:820)");
                            }
                            VoiceCatalogScreenKt.VoiceCatalogScreen(VoiceModelEnvironment.INSTANCE.get(context), function2, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit12 = Unit.INSTANCE;
                    break;
                case 14:
                    composer.startReplaceGroup(1482978357);
                    final ProviderStore providerStore3 = this.$store;
                    final Function0<Unit> function3 = this.$back;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(946714639, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MainActivityKt.MikaRoot.12.2.1.page.1.2.14
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(946714639, i2, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:821)");
                            }
                            ImageModelScreenKt.ImageModelScreen(providerStore3, function3, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit13 = Unit.INSTANCE;
                    break;
                case 15:
                    composer.startReplaceGroup(1482982162);
                    final boolean z4 = this.$personasOn;
                    final MikaApp mikaApp = this.$app;
                    final Function0<Unit> function4 = this.$back;
                    final NavStack navStack6 = this.$nav;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(923023790, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MainActivityKt.MikaRoot.12.2.1.page.1.2.15
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(923023790, i2, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:822)");
                            }
                            if (z4) {
                                composer2.startReplaceGroup(-2032367464);
                                PersonaScreenKt.PersonaScreen(mikaApp.getPersonas(), function4, composer2, 0);
                            } else {
                                composer2.startReplaceGroup(-2032365935);
                                Unit unit14 = Unit.INSTANCE;
                                composer2.startReplaceGroup(5004770);
                                boolean zChanged5 = composer2.changed(navStack6);
                                NavStack navStack7 = navStack6;
                                MainActivityKt$MikaRoot$12$2$1$page$1$2$15$1$1 mainActivityKt$MikaRoot$12$2$1$page$1$2$15$1$1RememberedValue = composer2.rememberedValue();
                                if (zChanged5 || mainActivityKt$MikaRoot$12$2$1$page$1$2$15$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    mainActivityKt$MikaRoot$12$2$1$page$1$2$15$1$1RememberedValue = new MainActivityKt$MikaRoot$12$2$1$page$1$2$15$1$1(navStack7, null);
                                    composer2.updateRememberedValue(mainActivityKt$MikaRoot$12$2$1$page$1$2$15$1$1RememberedValue);
                                }
                                composer2.endReplaceGroup();
                                EffectsKt.LaunchedEffect(unit14, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$12$2$1$page$1$2$15$1$1RememberedValue, composer2, 6);
                            }
                            composer2.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit14 = Unit.INSTANCE;
                    break;
                case 16:
                    composer.startReplaceGroup(1482987739);
                    final MikaApp mikaApp2 = this.$app;
                    final ProviderStore providerStore4 = this.$store;
                    final Function0<Unit> function5 = this.$back;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(899332941, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MainActivityKt.MikaRoot.12.2.1.page.1.2.16
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(899332941, i2, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:823)");
                            }
                            UsageScreenKt.UsageScreen(mikaApp2.getUsage(), providerStore4, function5, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit15 = Unit.INSTANCE;
                    break;
                case 17:
                    composer.startReplaceGroup(1482991850);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(875642092, true, new AnonymousClass17(this.$store, this.$back, this.$nav), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit16 = Unit.INSTANCE;
                    break;
                case 18:
                    composer.startReplaceGroup(1482998591);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(851951243, true, new AnonymousClass18(this.$app, this.$context, this.$nav, this.$back, this.$status$delegate, this.$mirrorScope, this.$updateState$delegate, this.$autoUpdate$delegate, this.$mirrorEnabled$delegate, this.$mirrors$delegate), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit17 = Unit.INSTANCE;
                    break;
                case 19:
                    composer.startReplaceGroup(1483046500);
                    final MikaApp mikaApp3 = this.$app;
                    final Function0<Unit> function6 = this.$back;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(828260394, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MainActivityKt.MikaRoot.12.2.1.page.1.2.19
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(828260394, i2, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:856)");
                            }
                            UpdateMirrorsScreenKt.UpdateMirrorsScreen(mikaApp3.getUpdateMirrors(), function6, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit18 = Unit.INSTANCE;
                    break;
                case 20:
                    composer.startReplaceGroup(1483050700);
                    final Function0<Unit> function7 = this.$back;
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(804569545, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MainActivityKt.MikaRoot.12.2.1.page.1.2.20
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(804569545, i2, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:857)");
                            }
                            LicensesScreenKt.LicensesScreen(function7, composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit19 = Unit.INSTANCE;
                    break;
                case 21:
                    composer.startReplaceGroup(1483054253);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(780878696, true, new AnonymousClass21(this.$back, this.$context, this.$browserReturn$delegate), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit20 = Unit.INSTANCE;
                    break;
                case 22:
                    composer.startReplaceGroup(1483061104);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(259680018, true, new AnonymousClass22(this.$app, this.$back, this.$nav, this.$filesConversation$delegate, this.$filesFromDrawer$delegate), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit21 = Unit.INSTANCE;
                    break;
                case 23:
                    composer.startReplaceGroup(1483080928);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(235989169, true, new AnonymousClass23(this.$context, this.$memoryRuntime, this.$app, this.$nav), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit22 = Unit.INSTANCE;
                    break;
                case 24:
                    composer.startReplaceGroup(-1266755956);
                    String strMikaRoot$lambda$28 = MainActivityKt.MikaRoot$lambda$28(this.$runId$delegate);
                    composer.startReplaceGroup(5004770);
                    boolean zChanged5 = composer.changed(strMikaRoot$lambda$28);
                    Context context2 = this.$context;
                    final MikaApp mikaApp4 = this.$app;
                    Object objRememberedValue6 = composer.rememberedValue();
                    if (zChanged5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = strMikaRoot$lambda$28 != null ? new RunTimelineViewModel(new RunStore(context2, 0, 2, null), strMikaRoot$lambda$28, null, new MainActivityKt$MikaRoot$12$2$1$page$1$2$vm$1$1$1(mikaApp4.getChat()), new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$14$lambda$13$lambda$12(mikaApp4, (String) obj));
                            }
                        }, 4, null) : null;
                        composer.updateRememberedValue(objRememberedValue6);
                    }
                    RunTimelineViewModel runTimelineViewModel = (RunTimelineViewModel) objRememberedValue6;
                    composer.endReplaceGroup();
                    if (runTimelineViewModel != null) {
                        composer.startReplaceGroup(1483167799);
                        RunTimelineScreenKt.RunTimelineScreen(runTimelineViewModel, this.$back, composer, 0);
                    } else {
                        composer.startReplaceGroup(1483168863);
                        Unit unit23 = Unit.INSTANCE;
                        composer.startReplaceGroup(5004770);
                        boolean zChanged6 = composer.changed(this.$nav);
                        NavStack navStack7 = this.$nav;
                        Object objRememberedValue7 = composer.rememberedValue();
                        if (zChanged6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = (Function2) new MainActivityKt$MikaRoot$12$2$1$page$1$2$24$1(navStack7, null);
                            composer.updateRememberedValue(objRememberedValue7);
                        }
                        composer.endReplaceGroup();
                        EffectsKt.LaunchedEffect(unit23, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composer, 6);
                    }
                    composer.endReplaceGroup();
                    composer.endReplaceGroup();
                    Unit unit24 = Unit.INSTANCE;
                    break;
                case 25:
                case 26:
                    composer.startReplaceGroup(-1266306084);
                    final String strMikaRoot$lambda$32 = MainActivityKt.MikaRoot$lambda$32(this.$reportRunId$delegate);
                    composer.startReplaceGroup(5004770);
                    boolean zChanged7 = composer.changed(strMikaRoot$lambda$32);
                    Context context3 = this.$context;
                    Object objRememberedValue8 = composer.rememberedValue();
                    if (zChanged7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = strMikaRoot$lambda$32 != null ? new TaskReportViewModel(new RunStore(context3, 0, 2, null), strMikaRoot$lambda$32) : null;
                        composer.updateRememberedValue(objRememberedValue8);
                    }
                    TaskReportViewModel taskReportViewModel = (TaskReportViewModel) objRememberedValue8;
                    composer.endReplaceGroup();
                    if (taskReportViewModel == null) {
                        composer.startReplaceGroup(1483176607);
                        Unit unit25 = Unit.INSTANCE;
                        composer.startReplaceGroup(5004770);
                        boolean zChanged8 = composer.changed(this.$nav);
                        NavStack navStack8 = this.$nav;
                        Object objRememberedValue9 = composer.rememberedValue();
                        if (zChanged8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = (Function2) new MainActivityKt$MikaRoot$12$2$1$page$1$2$25$1(navStack8, null);
                            composer.updateRememberedValue(objRememberedValue9);
                        }
                        composer.endReplaceGroup();
                        EffectsKt.LaunchedEffect(unit25, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue9, composer, 6);
                        composer.endReplaceGroup();
                    } else if (route == Route.Report) {
                        composer.startReplaceGroup(1483179308);
                        Function0<Unit> function8 = this.$back;
                        composer.startReplaceGroup(-1633490746);
                        boolean zChanged9 = composer.changed(this.$playbackScreenshotId$delegate) | composer.changed(this.$nav);
                        final NavStack navStack9 = this.$nav;
                        final MutableState<Integer> mutableState9 = this.$playbackScreenshotId$delegate;
                        Object objRememberedValue10 = composer.rememberedValue();
                        if (zChanged9 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$20$lambda$19(navStack9, mutableState9, (Integer) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue10);
                        }
                        Function1 function9 = (Function1) objRememberedValue10;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1746271574);
                        boolean zChanged10 = composer.changed(this.$runId$delegate) | composer.changed(strMikaRoot$lambda$32) | composer.changed(this.$nav);
                        final NavStack navStack10 = this.$nav;
                        final MutableState<String> mutableState10 = this.$runId$delegate;
                        Object objRememberedValue11 = composer.rememberedValue();
                        if (zChanged10 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$22$lambda$21(strMikaRoot$lambda$32, navStack10, mutableState10);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue11);
                        }
                        composer.endReplaceGroup();
                        TaskReportScreenKt.TaskReportScreen(taskReportViewModel, function8, function9, (Function0) objRememberedValue11, composer, 0);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(1483185390);
                        TaskPlaybackScreenKt.TaskPlaybackScreen(taskReportViewModel, MainActivityKt.MikaRoot$lambda$36(this.$playbackScreenshotId$delegate), this.$back, composer, 0);
                        composer.endReplaceGroup();
                    }
                    composer.endReplaceGroup();
                    Unit unit26 = Unit.INSTANCE;
                    break;
                case 27:
                    composer.startReplaceGroup(-1265802582);
                    Object objMikaRoot$lambda$40 = MainActivityKt.MikaRoot$lambda$40(this.$sourceRunId$delegate);
                    Object objMikaRoot$lambda$44 = MainActivityKt.MikaRoot$lambda$44(this.$sourceLegacyText$delegate);
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged11 = composer.changed(objMikaRoot$lambda$40) | composer.changed(objMikaRoot$lambda$44);
                    final Context context4 = this.$context;
                    MutableState<String> mutableState11 = this.$sourceRunId$delegate;
                    MutableState<String> mutableState12 = this.$sourceLegacyText$delegate;
                    Object objRememberedValue12 = composer.rememberedValue();
                    if (zChanged11 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new SourceViewModel(new RunStore(context4, 0, 2, null), MainActivityKt.MikaRoot$lambda$40(mutableState11), MainActivityKt.MikaRoot$lambda$44(mutableState12), new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$24$lambda$23(context4, (String) obj);
                            }
                        });
                        composer.updateRememberedValue(objRememberedValue12);
                    }
                    composer.endReplaceGroup();
                    SourceScreenKt.SourceScreen((SourceViewModel) objRememberedValue12, this.$back, composer, 0);
                    composer.endReplaceGroup();
                    Unit unit27 = Unit.INSTANCE;
                    break;
                case MotionEventCompat.AXIS_RELATIVE_Y /* 28 */:
                    composer.startReplaceGroup(1483198134);
                    SurfacesKt.PlainListTheme(ComposableLambdaKt.rememberComposableLambda(141225773, true, new AnonymousClass28(this.$context, this.$back, this.$app, this.$nav), composer, 54), composer, 6);
                    composer.endReplaceGroup();
                    Unit unit28 = Unit.INSTANCE;
                    break;
                case 29:
                    composer.startReplaceGroup(1483203758);
                    TeachRuntime teach = this.$app.getTeach();
                    composer.startReplaceGroup(5004770);
                    boolean zChanged12 = composer.changed(this.$nav);
                    final NavStack navStack11 = this.$nav;
                    Object objRememberedValue13 = composer.rememberedValue();
                    if (zChanged12 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$26$lambda$25(navStack11);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue13);
                    }
                    composer.endReplaceGroup();
                    TeachScreenKt.TeachScreen(teach, (Function0) objRememberedValue13, composer, 0);
                    composer.endReplaceGroup();
                    Unit unit29 = Unit.INSTANCE;
                    break;
                case 30:
                    composer.startReplaceGroup(1483207275);
                    TaskCenterState taskState = this.$app.getTaskState();
                    Function0<Unit> function10 = this.$back;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance2 = composer.changedInstance(this.$app) | composer.changed(this.$nav);
                    final MikaApp mikaApp5 = this.$app;
                    final NavStack navStack12 = this.$nav;
                    Object objRememberedValue14 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue14 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$28$lambda$27(mikaApp5, navStack12, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue14);
                    }
                    composer.endReplaceGroup();
                    ScreensScreenKt.ScreensScreen(taskState, function10, (Function1) objRememberedValue14, composer, 0);
                    composer.endReplaceGroup();
                    Unit unit30 = Unit.INSTANCE;
                    break;
                case 31:
                    composer.startReplaceGroup(1483212621);
                    CallRuntime calls = this.$app.getCalls();
                    Function0<Unit> function11 = this.$back;
                    String strMikaRoot$lambda$1 = MainActivityKt.MikaRoot$lambda$1(this.$focusedCallHistoryId$delegate);
                    composer.startReplaceGroup(5004770);
                    boolean zChanged13 = composer.changed(this.$nav);
                    final NavStack navStack13 = this.$nav;
                    Object objRememberedValue15 = composer.rememberedValue();
                    if (zChanged13 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.invoke$lambda$30$lambda$29(navStack13);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue15);
                    }
                    composer.endReplaceGroup();
                    CallSettingsScreenKt.CallSettingsScreen(calls, null, function11, false, null, null, strMikaRoot$lambda$1, false, 0, (Function0) objRememberedValue15, composer, 0, 442);
                    composer.endReplaceGroup();
                    Unit unit31 = Unit.INSTANCE;
                    break;
                default:
                    composer.startReplaceGroup(1482720037);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(PhoneSetupPrompt phoneSetupPrompt, NavStack navStack, MutableState mutableState, MutableState mutableState2) {
            phoneSetupPrompt.markGuideSeen();
            if (MainActivityKt.MikaRoot$lambda$18(mutableState) == OnboardingStep.Phone) {
                MainActivityKt.MikaRoot$goOnboarding(navStack, mutableState, mutableState2, null);
            } else {
                navStack.back();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(NavStack navStack, MutableState mutableState, MutableState mutableState2) {
            MainActivityKt.MikaRoot$goOnboarding(navStack, mutableState, mutableState2, OnboardingStep.Model);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(boolean z, NavStack navStack, MutableState mutableState, MutableState mutableState2) {
            if (z) {
                MainActivityKt.MikaRoot$goOnboarding(navStack, mutableState, mutableState2, OnboardingStep.Welcome);
            } else {
                navStack.back();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(boolean z, OnboardingState onboardingState, NavStack navStack, ProviderStore providerStore, PhoneSetupPrompt phoneSetupPrompt, State state, MutableState mutableState, MutableState mutableState2) {
            if (z) {
                onboardingState.markModelSetupDone();
                MainActivityKt.MikaRoot$goOnboarding(navStack, mutableState, mutableState2, Onboarding.INSTANCE.next(OnboardingStep.Model, MainActivityKt.MikaRoot$onboardingInputs(providerStore, onboardingState, phoneSetupPrompt, state)));
            } else {
                navStack.back();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MikaApp $app;
            final /* synthetic */ State<Boolean> $autoUpdate$delegate;
            final /* synthetic */ Prerequisites.Check $check;
            final /* synthetic */ Context $context;
            final /* synthetic */ MutableIntState $localVoiceCall$delegate;
            final /* synthetic */ MemoryRuntime $memoryRuntime;
            final /* synthetic */ NavStack $nav;
            final /* synthetic */ Function1<Fix, Unit> $onFix;
            final /* synthetic */ Function0<Unit> $openDrawer;
            final /* synthetic */ State<PhoneSetupPrompt.Need> $phoneSetupNeed$delegate;
            final /* synthetic */ State<ReleaseInfo> $readyUpdate$delegate;
            final /* synthetic */ Route $route;
            final /* synthetic */ MutableState<String> $runId$delegate;
            final /* synthetic */ State<SystemStatus> $status$delegate;
            final /* synthetic */ State<UpdateState> $updateState$delegate;
            final /* synthetic */ CoroutineScope $voiceCallScope;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass5(MikaApp mikaApp, Route route, State<ReleaseInfo> state, State<Boolean> state2, State<UpdateState> state3, Function0<Unit> function0, NavStack navStack, MemoryRuntime memoryRuntime, Prerequisites.Check check, Context context, MutableState<String> mutableState, Function1<? super Fix, Unit> function1, CoroutineScope coroutineScope, State<SystemStatus> state4, State<PhoneSetupPrompt.Need> state5, MutableIntState mutableIntState) {
                this.$app = mikaApp;
                this.$route = route;
                this.$readyUpdate$delegate = state;
                this.$autoUpdate$delegate = state2;
                this.$updateState$delegate = state3;
                this.$openDrawer = function0;
                this.$nav = navStack;
                this.$memoryRuntime = memoryRuntime;
                this.$check = check;
                this.$context = context;
                this.$runId$delegate = mutableState;
                this.$onFix = function1;
                this.$voiceCallScope = coroutineScope;
                this.$status$delegate = state4;
                this.$phoneSetupNeed$delegate = state5;
                this.$localVoiceCall$delegate = mutableIntState;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final LifecycleStopOrDisposeEffectResult invoke$lambda$2$lambda$1(MikaApp mikaApp, final LifecycleStartStopEffectScope LifecycleStartEffect) {
                Intrinsics.checkNotNullParameter(LifecycleStartEffect, "$this$LifecycleStartEffect");
                mikaApp.getChat().refresh();
                return new LifecycleStopOrDisposeEffectResult() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$invoke$lambda$2$lambda$1$$inlined$onStopOrDispose$1
                    @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
                    public void runStopOrDisposeEffect() {
                        LifecycleStartStopEffectScope lifecycleStartStopEffectScope = LifecycleStartEffect;
                    }
                };
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final LifecycleStopOrDisposeEffectResult invoke$lambda$5$lambda$4(final MikaApp mikaApp, Route route, final LifecycleStartStopEffectScope LifecycleStartEffect) {
                Intrinsics.checkNotNullParameter(LifecycleStartEffect, "$this$LifecycleStartEffect");
                mikaApp.getChat().pageShown(route == Route.Chat);
                return new LifecycleStopOrDisposeEffectResult() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$invoke$lambda$5$lambda$4$$inlined$onStopOrDispose$1
                    @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
                    public void runStopOrDisposeEffect() {
                        LifecycleStartStopEffectScope lifecycleStartStopEffectScope = LifecycleStartEffect;
                        mikaApp.getChat().pageShown(false);
                    }
                };
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$8$lambda$7(MikaApp mikaApp, NavStack navStack, String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                mikaApp.getChat().openPersonalTask(id);
                navStack.reset();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$10$lambda$9(NavStack navStack) {
                navStack.push(Route.Models);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$12$lambda$11(NavStack navStack) {
                navStack.push(Route.SpeechModel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$15$lambda$14(NavStack navStack) {
                navStack.push(Route.Settings);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$17$lambda$16(NavStack navStack) {
                navStack.push(Route.Browser);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$19$lambda$18(NavStack navStack, MutableState mutableState, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                mutableState.setValue(it);
                navStack.push(Route.Run);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$21$lambda$20(Function1 function1) {
                function1.invoke(Fix.OpenPhoneSetup);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$23$lambda$22(NavStack navStack) {
                navStack.push(Route.SpeechModel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$25$lambda$24(MikaApp mikaApp, NavStack navStack, String hint) {
                Intrinsics.checkNotNullParameter(hint, "hint");
                mikaApp.getTeach().prefill(hint);
                navStack.push(Route.Teach);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$27$lambda$26(MutableIntState mutableIntState) {
                mutableIntState.setIntValue(MainActivityKt.MikaRoot$lambda$49(mutableIntState) + 1);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$29$lambda$28(CoroutineScope coroutineScope, MikaApp mikaApp, NavStack navStack, Context context, MutableState mutableState, String id, DeskTaskPhase phase) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(phase, "phase");
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1(mikaApp, id, navStack, phase, context, mutableState, null), 3, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$32$lambda$31$lambda$30(NavStack navStack) {
                navStack.push(Route.CallMode);
                return Unit.INSTANCE;
            }

            private static final ReleaseInfo invoke$lambda$48$lambda$34(MutableState<ReleaseInfo> mutableState) {
                return mutableState.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$42$lambda$37$lambda$36(ReleaseInfo releaseInfo, MikaApp mikaApp, MutableState mutableState) {
                mutableState.setValue(releaseInfo);
                mikaApp.getAutomaticUpdates$app_release().dismiss(releaseInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$42$lambda$39$lambda$38(MikaApp mikaApp, ReleaseInfo releaseInfo) {
                mikaApp.getAutomaticUpdates$app_release().dismiss(releaseInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$42$lambda$41$lambda$40(MikaApp mikaApp) {
                mikaApp.getAutomaticUpdates$app_release().setEnabled(false);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$47$lambda$44$lambda$43(Context context, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MainActivityKt.openInBrowser(context, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$48$lambda$47$lambda$46$lambda$45(MutableState mutableState) {
                mutableState.setValue(null);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:103:0x040c  */
            /* JADX WARN: Code duplicated, block: B:104:0x0416  */
            /* JADX WARN: Code duplicated, block: B:109:0x0434  */
            /* JADX WARN: Code duplicated, block: B:114:0x0463  */
            /* JADX WARN: Code duplicated, block: B:119:0x048f  */
            /* JADX WARN: Code duplicated, block: B:122:0x04b0  */
            /* JADX WARN: Code duplicated, block: B:127:0x04f3  */
            /* JADX WARN: Code duplicated, block: B:132:0x0526  */
            /* JADX WARN: Code duplicated, block: B:44:0x01a7  */
            public final void invoke(Composer composer, int i) {
                ReleaseInfo releaseInfo;
                Function0 function0;
                int i2;
                PhoneSetupPrompt.Need needMikaRoot$lambda$100;
                boolean zChanged;
                Object objRememberedValue;
                boolean zChanged2;
                Object objRememberedValue2;
                boolean zChangedInstance;
                Object objRememberedValue3;
                Object objRememberedValue4;
                boolean zChangedInstance2;
                Object objRememberedValue5;
                boolean zChanged3;
                Object objRememberedValue6;
                ReleaseInfo releaseInfo2;
                BoxScopeInstance boxScopeInstance;
                MikaApp mikaApp;
                Context context;
                int i3;
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1415681062, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:720)");
                }
                Unit unit = Unit.INSTANCE;
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance3 = composer.changedInstance(this.$app);
                final MikaApp mikaApp2 = this.$app;
                Object objRememberedValue7 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$2$lambda$1(mikaApp2, (LifecycleStartStopEffectScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                composer.endReplaceGroup();
                LifecycleEffectKt.LifecycleStartEffect(unit, (LifecycleOwner) null, (Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult>) objRememberedValue7, composer, 6, 2);
                Route route = this.$route;
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance4 = composer.changedInstance(this.$app) | composer.changed(this.$route.ordinal());
                final MikaApp mikaApp3 = this.$app;
                final Route route2 = this.$route;
                Object objRememberedValue8 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$5$lambda$4(mikaApp3, route2, (LifecycleStartStopEffectScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue8);
                }
                composer.endReplaceGroup();
                LifecycleEffectKt.LifecycleStartEffect(route, (LifecycleOwner) null, (Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult>) objRememberedValue8, composer, 0, 2);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                State<ReleaseInfo> state = this.$readyUpdate$delegate;
                State<Boolean> state2 = this.$autoUpdate$delegate;
                State<UpdateState> state3 = this.$updateState$delegate;
                Route route3 = this.$route;
                final MikaApp mikaApp4 = this.$app;
                Function0<Unit> function1 = this.$openDrawer;
                final NavStack navStack = this.$nav;
                MemoryRuntime memoryRuntime = this.$memoryRuntime;
                Prerequisites.Check check = this.$check;
                final Context context2 = this.$context;
                final MutableState<String> mutableState = this.$runId$delegate;
                final Function1<Fix, Unit> function2 = this.$onFix;
                final CoroutineScope coroutineScope = this.$voiceCallScope;
                State<SystemStatus> state4 = this.$status$delegate;
                State<PhoneSetupPrompt.Need> state5 = this.$phoneSetupNeed$delegate;
                final MutableIntState mutableIntState = this.$localVoiceCall$delegate;
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ReleaseInfo releaseInfoMikaRoot$lambda$75 = MainActivityKt.MikaRoot$lambda$75(state);
                if (releaseInfoMikaRoot$lambda$75 == null || !MainActivityKt.MikaRoot$lambda$74(state2)) {
                    releaseInfo = null;
                } else {
                    String apkUrl = releaseInfoMikaRoot$lambda$75.getApkUrl();
                    ReleaseInfo update = MainActivityKt.MikaRoot$lambda$73(state3).getUpdate();
                    if (Intrinsics.areEqual(apkUrl, update != null ? update.getApkUrl() : null)) {
                        releaseInfo = releaseInfoMikaRoot$lambda$75;
                    } else {
                        releaseInfo = null;
                    }
                }
                composer.startReplaceGroup(1088203855);
                GlassBackdrop glassBackdropRememberGlassBackdrop = releaseInfo != null ? SurfacesKt.rememberGlassBackdrop(composer, 0) : null;
                composer.endReplaceGroup();
                Modifier modifierGlassSource = SurfacesKt.glassSource(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), glassBackdropRememberGlassBackdrop);
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierGlassSource);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                if (route3 == Route.Personal) {
                    composer.startReplaceGroup(1053861407);
                    PersonalRuntime personal = mikaApp4.getPersonal();
                    VoiceInput voice = mikaApp4.getVoice();
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance5 = composer.changedInstance(mikaApp4) | composer.changed(navStack);
                    Object objRememberedValue9 = composer.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$8$lambda$7(mikaApp4, navStack, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue9);
                    }
                    Function1 function3 = (Function1) objRememberedValue9;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    boolean zChanged4 = composer.changed(navStack);
                    Object objRememberedValue10 = composer.rememberedValue();
                    if (zChanged4 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$10$lambda$9(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue10);
                    }
                    Function0 function4 = (Function0) objRememberedValue10;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    boolean zChanged5 = composer.changed(navStack);
                    Object objRememberedValue11 = composer.rememberedValue();
                    if (zChanged5 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$12$lambda$11(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue11);
                    }
                    composer.endReplaceGroup();
                    PersonalAgentScreenKt.PersonalAgentScreen(personal, voice, function1, function3, memoryRuntime, function4, (Function0) objRememberedValue11, composer, 0);
                    composer.endReplaceGroup();
                    mikaApp = mikaApp4;
                    releaseInfo2 = releaseInfo;
                    boxScopeInstance = boxScopeInstance2;
                    context = context2;
                } else {
                    composer.startReplaceGroup(1053879350);
                    ChatViewModel chat = mikaApp4.getChat();
                    StateFlow<Bitmap> frames = mikaApp4.getTaskState().getFrames();
                    MutableStateFlow<Boolean> webScreenOpen = mikaApp4.getTasks().getWebScreenOpen();
                    StateFlow<PipInput> pipInput = mikaApp4.getTaskState().getPipInput();
                    composer.startReplaceGroup(5004770);
                    boolean zChanged6 = composer.changed(mikaApp4);
                    Object objRememberedValue12 = composer.rememberedValue();
                    if (zChanged6 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = TaskCenterStateKt.screenConversations(mikaApp4.getTaskState(), mikaApp4.getScope());
                        composer.updateRememberedValue(objRememberedValue12);
                    }
                    StateFlow stateFlow = (StateFlow) objRememberedValue12;
                    composer.endReplaceGroup();
                    StateFlow<Boolean> pipSoundOn = mikaApp4.getTaskState().getPipSoundOn();
                    boolean zPipOperate = FeatureFlags.INSTANCE.get(context2).pipOperate();
                    boolean reduceMotion = MikaTheme.INSTANCE.getReduceMotion(composer, 6);
                    composer.startReplaceGroup(5004770);
                    boolean zChanged7 = composer.changed(navStack);
                    ReleaseInfo releaseInfo3 = releaseInfo;
                    Object objRememberedValue13 = composer.rememberedValue();
                    if (zChanged7 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$15$lambda$14(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue13);
                    }
                    Function0 function5 = (Function0) objRememberedValue13;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    boolean zChanged8 = composer.changed(navStack);
                    Object objRememberedValue14 = composer.rememberedValue();
                    if (zChanged8 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$17$lambda$16(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue14);
                    }
                    Function0 function6 = (Function0) objRememberedValue14;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1633490746);
                    boolean zChanged9 = composer.changed(mutableState) | composer.changed(navStack);
                    Object objRememberedValue15 = composer.rememberedValue();
                    if (zChanged9) {
                        function0 = function5;
                    } else {
                        function0 = function5;
                        if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        }
                        Function1 function7 = (Function1) objRememberedValue15;
                        composer.endReplaceGroup();
                        if (Intrinsics.areEqual(MainActivityKt.MikaRoot$lambda$46(state4).getBuiltinShell(), BuiltinShellStatus.Running.INSTANCE)) {
                            i2 = 5004770;
                            needMikaRoot$lambda$100 = null;
                        } else {
                            needMikaRoot$lambda$100 = MainActivityKt.MikaRoot$lambda$100(state5);
                            i2 = 5004770;
                        }
                        composer.startReplaceGroup(i2);
                        zChanged = composer.changed(function2);
                        objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$21$lambda$20(function2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        Function0 function8 = (Function0) objRememberedValue;
                        composer.endReplaceGroup();
                        VoiceInput voice2 = mikaApp4.getVoice();
                        composer.startReplaceGroup(5004770);
                        zChanged2 = composer.changed(navStack);
                        objRememberedValue2 = composer.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$23$lambda$22(navStack);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        Function0 function9 = (Function0) objRememberedValue2;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1633490746);
                        zChangedInstance = composer.changedInstance(mikaApp4) | composer.changed(navStack);
                        objRememberedValue3 = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$25$lambda$24(mikaApp4, navStack, (String) obj);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        Function1 function10 = (Function1) objRememberedValue3;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(5004770);
                        objRememberedValue4 = composer.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$27$lambda$26(mutableIntState);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function11 = (Function0) objRememberedValue4;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(-1224400529);
                        zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(mikaApp4) | composer.changedInstance(context2) | composer.changed(mutableState) | composer.changed(navStack);
                        objRememberedValue5 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function2() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$29$lambda$28(coroutineScope, mikaApp4, navStack, context2, mutableState, (String) obj, (DeskTaskPhase) obj2);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue5);
                        }
                        Function2 function12 = (Function2) objRememberedValue5;
                        composer.endReplaceGroup();
                        composer.startReplaceGroup(5004770);
                        zChanged3 = composer.changed(navStack);
                        objRememberedValue6 = composer.rememberedValue();
                        if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$31$lambda$30(navStack);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue6);
                        }
                        composer.endReplaceGroup();
                        releaseInfo2 = releaseInfo3;
                        boxScopeInstance = boxScopeInstance2;
                        mikaApp = mikaApp4;
                        context = context2;
                        ChatScreenKt.ChatScreen(chat, check, frames, webScreenOpen, pipInput, stateFlow, pipSoundOn, zPipOperate, reduceMotion, function1, function0, function6, function7, needMikaRoot$lambda$100, function8, voice2, function9, function10, null, null, null, null, function11, function12, (Function0) objRememberedValue6, composer, 0, 0, 384, 3932160);
                        composer.endReplaceGroup();
                    }
                    objRememberedValue15 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$19$lambda$18(navStack, mutableState, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue15);
                    Function1 function13 = (Function1) objRememberedValue15;
                    composer.endReplaceGroup();
                    if (Intrinsics.areEqual(MainActivityKt.MikaRoot$lambda$46(state4).getBuiltinShell(), BuiltinShellStatus.Running.INSTANCE)) {
                        needMikaRoot$lambda$100 = MainActivityKt.MikaRoot$lambda$100(state5);
                        i2 = 5004770;
                    } else {
                        i2 = 5004770;
                        needMikaRoot$lambda$100 = null;
                    }
                    composer.startReplaceGroup(i2);
                    zChanged = composer.changed(function2);
                    objRememberedValue = composer.rememberedValue();
                    if (zChanged) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$21$lambda$20(function2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$21$lambda$20(function2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    Function0 function14 = (Function0) objRememberedValue;
                    composer.endReplaceGroup();
                    VoiceInput voice3 = mikaApp4.getVoice();
                    composer.startReplaceGroup(5004770);
                    zChanged2 = composer.changed(navStack);
                    objRememberedValue2 = composer.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$23$lambda$22(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$23$lambda$22(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function15 = (Function0) objRememberedValue2;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1633490746);
                    zChangedInstance = composer.changedInstance(mikaApp4) | composer.changed(navStack);
                    objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$25$lambda$24(mikaApp4, navStack, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$25$lambda$24(mikaApp4, navStack, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    Function1 function16 = (Function1) objRememberedValue3;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    objRememberedValue4 = composer.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$27$lambda$26(mutableIntState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function17 = (Function0) objRememberedValue4;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1224400529);
                    zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(mikaApp4) | composer.changedInstance(context2) | composer.changed(mutableState) | composer.changed(navStack);
                    objRememberedValue5 = composer.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue5 = new Function2() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$29$lambda$28(coroutineScope, mikaApp4, navStack, context2, mutableState, (String) obj, (DeskTaskPhase) obj2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new Function2() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$29$lambda$28(coroutineScope, mikaApp4, navStack, context2, mutableState, (String) obj, (DeskTaskPhase) obj2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    Function2 function18 = (Function2) objRememberedValue5;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(5004770);
                    zChanged3 = composer.changed(navStack);
                    objRememberedValue6 = composer.rememberedValue();
                    if (zChanged3) {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$31$lambda$30(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$32$lambda$31$lambda$30(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                    }
                    composer.endReplaceGroup();
                    releaseInfo2 = releaseInfo3;
                    boxScopeInstance = boxScopeInstance2;
                    mikaApp = mikaApp4;
                    context = context2;
                    ChatScreenKt.ChatScreen(chat, check, frames, webScreenOpen, pipInput, stateFlow, pipSoundOn, zPipOperate, reduceMotion, function1, function0, function6, function13, needMikaRoot$lambda$100, function14, voice3, function15, function16, null, null, null, null, function17, function18, (Function0) objRememberedValue6, composer, 0, 0, 384, 3932160);
                    composer.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.startReplaceGroup(1849434622);
                Object objRememberedValue16 = composer.rememberedValue();
                if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composer.updateRememberedValue(objRememberedValue16);
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue16;
                composer.endReplaceGroup();
                composer.startReplaceGroup(1088306367);
                final ReleaseInfo releaseInfo4 = releaseInfo2;
                if (releaseInfo4 == null) {
                    i3 = 5004770;
                } else {
                    composer.startReplaceGroup(-1746271574);
                    final MikaApp mikaApp5 = mikaApp;
                    boolean zChanged10 = composer.changed(releaseInfo4) | composer.changedInstance(mikaApp5);
                    Object objRememberedValue17 = composer.rememberedValue();
                    if (zChanged10 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$42$lambda$37$lambda$36(releaseInfo4, mikaApp5, mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue17);
                    }
                    Function0 function19 = (Function0) objRememberedValue17;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance6 = composer.changedInstance(mikaApp5) | composer.changed(releaseInfo4);
                    Object objRememberedValue18 = composer.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue18 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$42$lambda$39$lambda$38(mikaApp5, releaseInfo4);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue18);
                    }
                    Function0 function20 = (Function0) objRememberedValue18;
                    composer.endReplaceGroup();
                    i3 = 5004770;
                    composer.startReplaceGroup(5004770);
                    boolean zChangedInstance7 = composer.changedInstance(mikaApp5);
                    Object objRememberedValue19 = composer.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue19 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$42$lambda$41$lambda$40(mikaApp5);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue19);
                    }
                    composer.endReplaceGroup();
                    BoxScopeInstance boxScopeInstance4 = boxScopeInstance;
                    UpdateReadyCapsuleKt.UpdateReadyCapsule(boxScopeInstance4, releaseInfo4, function19, function20, (Function0) objRememberedValue19, glassBackdropRememberGlassBackdrop, PaddingKt.m687paddingqDBjuR0$default(WindowInsetsPadding_androidKt.statusBarsPadding(boxScopeInstance4.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter())), 0.0f, Dp.m6302constructorimpl(54), 0.0f, 0.0f, 13, null), composer, 6, 0);
                    Unit unit2 = Unit.INSTANCE;
                    Unit unit3 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                ReleaseInfo releaseInfoInvoke$lambda$48$lambda$34 = invoke$lambda$48$lambda$34(mutableState2);
                composer.startReplaceGroup(1088328929);
                if (releaseInfoInvoke$lambda$48$lambda$34 != null) {
                    composer.startReplaceGroup(i3);
                    final Context context3 = context;
                    boolean zChangedInstance8 = composer.changedInstance(context3);
                    Object objRememberedValue20 = composer.rememberedValue();
                    if (zChangedInstance8 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue20 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$47$lambda$44$lambda$43(context3, (String) obj);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue20);
                    }
                    Function1 function21 = (Function1) objRememberedValue20;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(i3);
                    Object objRememberedValue21 = composer.rememberedValue();
                    if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue21 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass5.invoke$lambda$48$lambda$47$lambda$46$lambda$45(mutableState2);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue21);
                    }
                    composer.endReplaceGroup();
                    AboutScreenKt.UpdateSheet(releaseInfoInvoke$lambda$48$lambda$34, BuildConfig.VERSION_NAME, true, function21, (Function0) objRememberedValue21, composer, 25008);
                    Unit unit4 = Unit.INSTANCE;
                    Unit unit5 = Unit.INSTANCE;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MikaApp $app;
            final /* synthetic */ State<Boolean> $autonomous$delegate;
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ MutableState<String> $filesConversation$delegate;
            final /* synthetic */ MutableState<Boolean> $filesFromDrawer$delegate;
            final /* synthetic */ NavStack $nav;
            final /* synthetic */ Function1<Fix, Unit> $onFix;
            final /* synthetic */ MutableState<Boolean> $openPhoneOps$delegate;
            final /* synthetic */ boolean $personasOn;
            final /* synthetic */ String $release;
            final /* synthetic */ State<SystemStatus> $status$delegate;
            final /* synthetic */ ProviderStore $store;
            final /* synthetic */ State<UpdateState> $updateState$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass6(String str, boolean z, NavStack navStack, MikaApp mikaApp, ProviderStore providerStore, Function1<? super Fix, Unit> function1, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, State<SystemStatus> state, State<Boolean> state2, State<UpdateState> state3) {
                this.$release = str;
                this.$personasOn = z;
                this.$nav = navStack;
                this.$app = mikaApp;
                this.$store = providerStore;
                this.$onFix = function1;
                this.$back = function0;
                this.$filesFromDrawer$delegate = mutableState;
                this.$filesConversation$delegate = mutableState2;
                this.$openPhoneOps$delegate = mutableState3;
                this.$status$delegate = state;
                this.$autonomous$delegate = state2;
                this.$updateState$delegate = state3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$6$lambda$5(NavStack navStack) {
                navStack.push(Route.Memory);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                Function0 function0;
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-710375384, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:800)");
                }
                SystemStatus systemStatusMikaRoot$lambda$46 = MainActivityKt.MikaRoot$lambda$46(this.$status$delegate);
                String str = this.$release;
                Intrinsics.checkNotNull(str);
                composer.startReplaceGroup(229072575);
                if (this.$personasOn) {
                    composer.startReplaceGroup(5004770);
                    boolean zChanged = composer.changed(this.$nav);
                    final NavStack navStack = this.$nav;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$1$lambda$0(navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    composer.endReplaceGroup();
                    function0 = (Function0) objRememberedValue;
                } else {
                    function0 = null;
                }
                composer.endReplaceGroup();
                boolean zInvoke$lambda$8 = AnonymousClass2.invoke$lambda$8(this.$autonomous$delegate);
                ApprovalControl approvalControl = this.$app.getApprovalControl();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(approvalControl);
                MainActivityKt$MikaRoot$12$2$1$page$1$2$6$2$1 mainActivityKt$MikaRoot$12$2$1$page$1$2$6$2$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || mainActivityKt$MikaRoot$12$2$1$page$1$2$6$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivityKt$MikaRoot$12$2$1$page$1$2$6$2$1RememberedValue = new MainActivityKt$MikaRoot$12$2$1$page$1$2$6$2$1(approvalControl);
                    composer.updateRememberedValue(mainActivityKt$MikaRoot$12$2$1$page$1$2$6$2$1RememberedValue);
                }
                KFunction kFunction = (KFunction) mainActivityKt$MikaRoot$12$2$1$page$1$2$6$2$1RememberedValue;
                composer.endReplaceGroup();
                ReleaseInfo update = MainActivityKt.MikaRoot$lambda$73(this.$updateState$delegate).getUpdate();
                String version = update != null ? update.getVersion() : null;
                McpServerStore mcpServers = this.$app.getMcpServers();
                boolean zMikaRoot$lambda$22 = MainActivityKt.MikaRoot$lambda$22(this.$openPhoneOps$delegate);
                ProviderStore providerStore = this.$store;
                Function1<Fix, Unit> function1 = this.$onFix;
                Function0<Unit> function2 = this.$back;
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$nav);
                final NavStack navStack2 = this.$nav;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$4$lambda$3(navStack2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function0 function3 = (Function0) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged3 = composer.changed(this.$nav);
                final NavStack navStack3 = this.$nav;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$6$lambda$5(navStack3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function0 function4 = (Function0) objRememberedValue3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged4 = composer.changed(this.$nav);
                final NavStack navStack4 = this.$nav;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$8$lambda$7(navStack4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function0 function5 = (Function0) objRememberedValue4;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1224400529);
                boolean zChanged5 = composer.changed(this.$filesFromDrawer$delegate) | composer.changed(this.$filesConversation$delegate) | composer.changedInstance(this.$app) | composer.changed(this.$nav);
                final MikaApp mikaApp = this.$app;
                final NavStack navStack5 = this.$nav;
                String str2 = version;
                final MutableState<Boolean> mutableState = this.$filesFromDrawer$delegate;
                final MutableState<String> mutableState2 = this.$filesConversation$delegate;
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$10$lambda$9(mikaApp, navStack5, mutableState, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                Function0 function6 = (Function0) objRememberedValue5;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged6 = composer.changed(this.$nav);
                final NavStack navStack6 = this.$nav;
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$12$lambda$11(navStack6);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                Function0 function7 = (Function0) objRememberedValue6;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged7 = composer.changed(this.$nav);
                final NavStack navStack7 = this.$nav;
                Object objRememberedValue7 = composer.rememberedValue();
                if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$14$lambda$13(navStack7);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                Function0 function8 = (Function0) objRememberedValue7;
                composer.endReplaceGroup();
                Function1 function9 = (Function1) kFunction;
                composer.startReplaceGroup(5004770);
                boolean zChanged8 = composer.changed(this.$nav);
                final NavStack navStack8 = this.$nav;
                Object objRememberedValue8 = composer.rememberedValue();
                if (zChanged8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$16$lambda$15(navStack8);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue8);
                }
                Function0 function10 = (Function0) objRememberedValue8;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged9 = composer.changed(this.$nav);
                final NavStack navStack9 = this.$nav;
                Object objRememberedValue9 = composer.rememberedValue();
                if (zChanged9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$18$lambda$17(navStack9);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue9);
                }
                Function0 function11 = (Function0) objRememberedValue9;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged10 = composer.changed(this.$openPhoneOps$delegate);
                final MutableState<Boolean> mutableState3 = this.$openPhoneOps$delegate;
                Object objRememberedValue10 = composer.rememberedValue();
                if (zChanged10 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$6$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass6.invoke$lambda$20$lambda$19(mutableState3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue10);
                }
                composer.endReplaceGroup();
                SettingsScreenKt.SettingsScreen(providerStore, systemStatusMikaRoot$lambda$46, str, function1, function2, function3, function4, function5, function6, function7, function8, zInvoke$lambda$8, function9, str2, function10, function11, mcpServers, function0, zMikaRoot$lambda$22, (Function0) objRememberedValue10, composer, 0, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(NavStack navStack) {
                navStack.push(Route.Models);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7(NavStack navStack) {
                navStack.push(Route.Browser);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$10$lambda$9(MikaApp mikaApp, NavStack navStack, MutableState mutableState, MutableState mutableState2) {
                MainActivityKt.MikaRoot$lambda$7(mutableState, false);
                mutableState2.setValue(mikaApp.getChat().getUi().getValue().getConversationId());
                navStack.push(Route.Files);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$12$lambda$11(NavStack navStack) {
                navStack.show(Route.Personal);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$14$lambda$13(NavStack navStack) {
                navStack.push(Route.Plans);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(NavStack navStack) {
                navStack.push(Route.Persona);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$16$lambda$15(NavStack navStack) {
                navStack.push(Route.About);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$18$lambda$17(NavStack navStack) {
                navStack.push(Route.VoiceServices);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$20$lambda$19(MutableState mutableState) {
                MainActivityKt.MikaRoot$lambda$23(mutableState, false);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ NavStack $nav;
            final /* synthetic */ ProviderStore $store;

            AnonymousClass7(ProviderStore providerStore, Function0<Unit> function0, NavStack navStack) {
                this.$store = providerStore;
                this.$back = function0;
                this.$nav = navStack;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(NavStack navStack) {
                navStack.push(Route.SpeechModel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$11$lambda$10(NavStack navStack) {
                navStack.push(Route.CallMode);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(NavStack navStack) {
                navStack.push(Route.VoiceModel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(NavStack navStack) {
                navStack.push(Route.ImageModel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6(NavStack navStack) {
                navStack.push(Route.Usage);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$9$lambda$8(NavStack navStack) {
                navStack.push(Route.VoiceServices);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-734066233, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:814)");
                }
                ProviderStore providerStore = this.$store;
                Function0<Unit> function0 = this.$back;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$nav);
                final NavStack navStack = this.$nav;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$7$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass7.invoke$lambda$1$lambda$0(navStack);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function1 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$nav);
                final NavStack navStack2 = this.$nav;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$7$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass7.invoke$lambda$3$lambda$2(navStack2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function0 function2 = (Function0) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged3 = composer.changed(this.$nav);
                final NavStack navStack3 = this.$nav;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$7$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass7.invoke$lambda$5$lambda$4(navStack3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function0 function3 = (Function0) objRememberedValue3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged4 = composer.changed(this.$nav);
                final NavStack navStack4 = this.$nav;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$7$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass7.invoke$lambda$7$lambda$6(navStack4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function0 function4 = (Function0) objRememberedValue4;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged5 = composer.changed(this.$nav);
                final NavStack navStack5 = this.$nav;
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$7$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass7.invoke$lambda$9$lambda$8(navStack5);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                Function0 function5 = (Function0) objRememberedValue5;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged6 = composer.changed(this.$nav);
                final NavStack navStack6 = this.$nav;
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$7$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass7.invoke$lambda$11$lambda$10(navStack6);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                composer.endReplaceGroup();
                ModelsScreenKt.ModelsScreen(providerStore, function0, function1, function2, function3, function4, function5, (Function0) objRememberedValue6, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$8, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ NavStack $nav;
            final /* synthetic */ ProviderStore $store;

            AnonymousClass8(ProviderStore providerStore, Function0<Unit> function0, NavStack navStack) {
                this.$store = providerStore;
                this.$back = function0;
                this.$nav = navStack;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(NavStack navStack) {
                navStack.push(Route.VoiceServices);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-757757082, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:815)");
                }
                ProviderStore providerStore = this.$store;
                Function0<Unit> function0 = this.$back;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$nav);
                final NavStack navStack = this.$nav;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$8$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass8.invoke$lambda$1$lambda$0(navStack);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                VoiceModelScreenKt.VoiceModelScreen(providerStore, function0, (Function0) objRememberedValue, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$10, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ NavStack $nav;

            AnonymousClass10(Function0<Unit> function0, NavStack navStack) {
                this.$back = function0;
                this.$nav = navStack;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(NavStack navStack) {
                navStack.push(Route.SpeechModel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(NavStack navStack) {
                navStack.push(Route.VoiceModel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(NavStack navStack) {
                navStack.push(Route.RealtimeVoice);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-805138780, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:817)");
                }
                Function0<Unit> function0 = this.$back;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$nav);
                final NavStack navStack = this.$nav;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$10$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass10.invoke$lambda$1$lambda$0(navStack);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function1 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$nav);
                final NavStack navStack2 = this.$nav;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$10$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass10.invoke$lambda$3$lambda$2(navStack2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function0 function2 = (Function0) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged3 = composer.changed(this.$nav);
                final NavStack navStack3 = this.$nav;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$10$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass10.invoke$lambda$5$lambda$4(navStack3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                CallModeScreenKt.CallModeScreen(function0, function1, function2, (Function0) objRememberedValue3, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9(NavStack navStack) {
            navStack.leave(Route.VoiceCall);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$11, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass11 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ NavStack $nav;
            final /* synthetic */ ProviderStore $store;

            AnonymousClass11(ProviderStore providerStore, Function0<Unit> function0, NavStack navStack) {
                this.$store = providerStore;
                this.$back = function0;
                this.$nav = navStack;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(NavStack navStack) {
                navStack.push(Route.Calls);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(NavStack navStack) {
                navStack.push(Route.VoiceServices);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-828829629, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:818)");
                }
                ProviderStore providerStore = this.$store;
                Function0<Unit> function0 = this.$back;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$nav);
                final NavStack navStack = this.$nav;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$11$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass11.invoke$lambda$1$lambda$0(navStack);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function1 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$nav);
                final NavStack navStack2 = this.$nav;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$11$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass11.invoke$lambda$3$lambda$2(navStack2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                VoiceSetupKt.RealtimeVoiceScreen(providerStore, function0, function1, (Function0) objRememberedValue2, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$12, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ NavStack $nav;
            final /* synthetic */ ProviderStore $store;

            AnonymousClass12(ProviderStore providerStore, Function0<Unit> function0, NavStack navStack) {
                this.$store = providerStore;
                this.$back = function0;
                this.$nav = navStack;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(NavStack navStack) {
                navStack.push(Route.VoiceCatalog);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(994096337, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:819)");
                }
                ProviderStore providerStore = this.$store;
                Function0<Unit> function0 = this.$back;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$nav);
                final NavStack navStack = this.$nav;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$12$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass12.invoke$lambda$1$lambda$0(navStack);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                VoiceServicesScreenKt.VoiceServicesScreen(providerStore, function0, (Function0) objRememberedValue, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$17, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass17 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ NavStack $nav;
            final /* synthetic */ ProviderStore $store;

            AnonymousClass17(ProviderStore providerStore, Function0<Unit> function0, NavStack navStack) {
                this.$store = providerStore;
                this.$back = function0;
                this.$nav = navStack;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(NavStack navStack) {
                navStack.push(Route.VoiceServices);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(875642092, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:824)");
                }
                ProviderStore providerStore = this.$store;
                Function0<Unit> function0 = this.$back;
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$nav);
                final NavStack navStack = this.$nav;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$17$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass17.invoke$lambda$1$lambda$0(navStack);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                SpeechModelScreenKt.SpeechModelScreen(providerStore, function0, (Function0) objRememberedValue, composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$18, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass18 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MikaApp $app;
            final /* synthetic */ State<Boolean> $autoUpdate$delegate;
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ Context $context;
            final /* synthetic */ State<Boolean> $mirrorEnabled$delegate;
            final /* synthetic */ CoroutineScope $mirrorScope;
            final /* synthetic */ State<List<UpdateMirror>> $mirrors$delegate;
            final /* synthetic */ NavStack $nav;
            final /* synthetic */ State<SystemStatus> $status$delegate;
            final /* synthetic */ State<UpdateState> $updateState$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass18(MikaApp mikaApp, Context context, NavStack navStack, Function0<Unit> function0, State<SystemStatus> state, CoroutineScope coroutineScope, State<UpdateState> state2, State<Boolean> state3, State<Boolean> state4, State<? extends List<UpdateMirror>> state5) {
                this.$app = mikaApp;
                this.$context = context;
                this.$nav = navStack;
                this.$back = function0;
                this.$status$delegate = state;
                this.$mirrorScope = coroutineScope;
                this.$updateState$delegate = state2;
                this.$autoUpdate$delegate = state3;
                this.$mirrorEnabled$delegate = state4;
                this.$mirrors$delegate = state5;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws UnsupportedEncodingException {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) throws UnsupportedEncodingException {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(851951243, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:825)");
                }
                UpdateState updateStateMikaRoot$lambda$73 = MainActivityKt.MikaRoot$lambda$73(this.$updateState$delegate);
                composer.startReplaceGroup(1849434622);
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    MikaLinks mikaLinks = MikaLinks.INSTANCE;
                    String MANUFACTURER = Build.MANUFACTURER;
                    Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                    String MODEL = Build.MODEL;
                    Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                    String RELEASE = Build.VERSION.RELEASE;
                    Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                    objRememberedValue = mikaLinks.issueUrl(new MikaLinks.Device(MANUFACTURER, MODEL, RELEASE, Build.VERSION.SDK_INT, BuildConfig.VERSION_NAME, BuildConfig.GIT_HASH));
                    composer.updateRememberedValue(objRememberedValue);
                }
                String str = (String) objRememberedValue;
                composer.endReplaceGroup();
                UpdateChecker updates = this.$app.getUpdates();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(updates);
                MainActivityKt$MikaRoot$12$2$1$page$1$2$18$2$1 mainActivityKt$MikaRoot$12$2$1$page$1$2$18$2$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || mainActivityKt$MikaRoot$12$2$1$page$1$2$18$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivityKt$MikaRoot$12$2$1$page$1$2$18$2$1RememberedValue = new MainActivityKt$MikaRoot$12$2$1$page$1$2$18$2$1(updates);
                    composer.updateRememberedValue(mainActivityKt$MikaRoot$12$2$1$page$1$2$18$2$1RememberedValue);
                }
                KFunction kFunction = (KFunction) mainActivityKt$MikaRoot$12$2$1$page$1$2$18$2$1RememberedValue;
                composer.endReplaceGroup();
                boolean zMikaRoot$lambda$74 = MainActivityKt.MikaRoot$lambda$74(this.$autoUpdate$delegate);
                AutomaticUpdates automaticUpdates$app_release = this.$app.getAutomaticUpdates$app_release();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance2 = composer.changedInstance(automaticUpdates$app_release);
                MainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1 mainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance2 || mainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1RememberedValue = new MainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1(automaticUpdates$app_release);
                    composer.updateRememberedValue(mainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1RememberedValue);
                }
                KFunction kFunction2 = (KFunction) mainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1RememberedValue;
                composer.endReplaceGroup();
                boolean zMikaRoot$lambda$76 = MainActivityKt.MikaRoot$lambda$76(this.$mirrorEnabled$delegate);
                int size = MainActivityKt.MikaRoot$lambda$77(this.$mirrors$delegate).size();
                Function0 function0 = (Function0) kFunction;
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance3 = composer.changedInstance(this.$context);
                final Context context = this.$context;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$18$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass18.invoke$lambda$4$lambda$3(context, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance4 = composer.changedInstance(this.$context);
                final Context context2 = this.$context;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$18$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass18.invoke$lambda$6$lambda$5(context2));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function0 function2 = (Function0) objRememberedValue3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged = composer.changed(this.$nav);
                final NavStack navStack = this.$nav;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$18$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass18.invoke$lambda$8$lambda$7(navStack);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                Function0 function3 = (Function0) objRememberedValue4;
                composer.endReplaceGroup();
                Function0<Unit> function4 = this.$back;
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance5 = composer.changedInstance(this.$context) | composer.changed(this.$status$delegate);
                final Context context3 = this.$context;
                final State<SystemStatus> state = this.$status$delegate;
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$18$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass18.invoke$lambda$10$lambda$9(context3, state);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                Function0 function5 = (Function0) objRememberedValue5;
                composer.endReplaceGroup();
                Function1 function6 = (Function1) kFunction2;
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance6 = composer.changedInstance(this.$mirrorScope) | composer.changedInstance(this.$app) | composer.changedInstance(this.$context);
                final CoroutineScope coroutineScope = this.$mirrorScope;
                final Context context4 = this.$context;
                final MikaApp mikaApp = this.$app;
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$18$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass18.invoke$lambda$12$lambda$11(coroutineScope, context4, mikaApp, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                Function1 function7 = (Function1) objRememberedValue6;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChanged2 = composer.changed(this.$nav);
                final NavStack navStack2 = this.$nav;
                Object objRememberedValue7 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$18$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass18.invoke$lambda$14$lambda$13(navStack2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                composer.endReplaceGroup();
                AboutScreenKt.AboutScreen(BuildConfig.VERSION_NAME, BuildConfig.GIT_HASH, true, updateStateMikaRoot$lambda$73, str, function0, function1, function2, function3, function4, function5, zMikaRoot$lambda$74, function6, zMikaRoot$lambda$76, size, function7, (Function0) objRememberedValue7, composer, 25014, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$12$lambda$11(CoroutineScope coroutineScope, Context context, MikaApp mikaApp, boolean z) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MainActivityKt$MikaRoot$12$2$1$page$1$2$18$8$1$1(context, mikaApp, z, null), 3, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$14$lambda$13(NavStack navStack) {
                navStack.push(Route.UpdateMirrors);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(Context context, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MainActivityKt.openInBrowser(context, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$6$lambda$5(Context context) {
                return QrImage.INSTANCE.saveToPictures(context);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$8$lambda$7(NavStack navStack) {
                navStack.push(Route.License);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String invoke$lambda$10$lambda$9(Context context, State state) {
                return Diagnostics.INSTANCE.render(DiagnosticsCollector.collect$default(DiagnosticsCollector.INSTANCE, context, MainActivityKt.MikaRoot$lambda$46(state), null, 4, null));
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$21, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass21 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ MutableState<Boolean> $browserReturn$delegate;
            final /* synthetic */ Context $context;

            AnonymousClass21(Function0<Unit> function0, Context context, MutableState<Boolean> mutableState) {
                this.$back = function0;
                this.$context = context;
                this.$browserReturn$delegate = mutableState;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(Function0 function0, MutableState mutableState) {
                MainActivityKt.MikaRoot$lambda$85(mutableState, false);
                function0.invoke();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(780878696, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:858)");
                }
                composer.startReplaceGroup(1849434622);
                Context context = this.$context;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = UserBrowser.INSTANCE.of(context);
                    composer.updateRememberedValue(objRememberedValue);
                }
                UserBrowser userBrowser = (UserBrowser) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$back);
                final Function0<Unit> function0 = this.$back;
                final MutableState<Boolean> mutableState = this.$browserReturn$delegate;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$21$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass21.invoke$lambda$2$lambda$1(function0, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                BrowserScreenKt.BrowserScreen(userBrowser, (Function0) objRememberedValue2, MainActivityKt.MikaRoot$lambda$84(this.$browserReturn$delegate), composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$22, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass22 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MikaApp $app;
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ MutableState<String> $filesConversation$delegate;
            final /* synthetic */ MutableState<Boolean> $filesFromDrawer$delegate;
            final /* synthetic */ NavStack $nav;

            AnonymousClass22(MikaApp mikaApp, Function0<Unit> function0, NavStack navStack, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
                this.$app = mikaApp;
                this.$back = function0;
                this.$nav = navStack;
                this.$filesConversation$delegate = mutableState;
                this.$filesFromDrawer$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(259680018, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:859)");
                }
                ChatViewModel chat = this.$app.getChat();
                String strMikaRoot$lambda$10 = MainActivityKt.MikaRoot$lambda$10(this.$filesConversation$delegate);
                boolean zMikaRoot$lambda$6 = MainActivityKt.MikaRoot$lambda$6(this.$filesFromDrawer$delegate);
                Function0<Unit> function0 = this.$back;
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(this.$app) | composer.changed(this.$nav);
                final MikaApp mikaApp = this.$app;
                final NavStack navStack = this.$nav;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$22$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass22.invoke$lambda$1$lambda$0(mikaApp, navStack, (String) obj));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance2 = composer.changedInstance(this.$app) | composer.changed(this.$nav);
                final MikaApp mikaApp2 = this.$app;
                final NavStack navStack2 = this.$nav;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function2() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$22$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Boolean.valueOf(MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass22.invoke$lambda$3$lambda$2(mikaApp2, navStack2, (String) obj, (ChatTarget) obj2));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                FileLibraryScreenKt.FileLibraryScreen(chat, strMikaRoot$lambda$10, zMikaRoot$lambda$6, function0, function1, (Function2) objRememberedValue2, null, null, null, composer, 0, 448);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$1$lambda$0(MikaApp mikaApp, NavStack navStack, String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                mikaApp.getChat().openConversation(id);
                boolean zAreEqual = Intrinsics.areEqual(mikaApp.getChat().getUi().getValue().getConversationId(), id);
                if (zAreEqual) {
                    navStack.reset();
                }
                return zAreEqual;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invoke$lambda$3$lambda$2(MikaApp mikaApp, NavStack navStack, String id, ChatTarget target) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(target, "target");
                mikaApp.getChat().openConversationAt(id, target);
                boolean zAreEqual = Intrinsics.areEqual(mikaApp.getChat().getUi().getValue().getConversationId(), id);
                if (zAreEqual) {
                    navStack.reset();
                }
                return zAreEqual;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass23 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MikaApp $app;
            final /* synthetic */ Context $context;
            final /* synthetic */ MemoryRuntime $memoryRuntime;
            final /* synthetic */ NavStack $nav;

            AnonymousClass23(Context context, MemoryRuntime memoryRuntime, MikaApp mikaApp, NavStack navStack) {
                this.$context = context;
                this.$memoryRuntime = memoryRuntime;
                this.$app = mikaApp;
                this.$nav = navStack;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(Context context, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                WebHandover.showLogin$default(WebHandover.INSTANCE, context, it, null, 4, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int invoke$lambda$5$lambda$4(Context context, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return WebSites.INSTANCE.login(context).logout(it);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$7$lambda$6(Context context) {
                WebSites.INSTANCE.logoutAll(context);
                return Unit.INSTANCE;
            }

            private static final Integer invoke$lambda$10(MutableState<Integer> mutableState) {
                return mutableState.getValue();
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(235989169, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:871)");
                }
                composer.startReplaceGroup(1849434622);
                Context context = this.$context;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = WebSites.INSTANCE.registry(context);
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                List<SiteEntry> listInvoke$lambda$1 = invoke$lambda$1(SnapshotStateKt.collectAsState(((SiteRegistry) objRememberedValue).getEntries(), null, composer, 0, 1));
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$context);
                final Context context2 = this.$context;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass23.invoke$lambda$3$lambda$2(context2, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance2 = composer.changedInstance(this.$context);
                final Context context3 = this.$context;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass23.invoke$lambda$5$lambda$4(context3, (String) obj));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                Function1 function2 = (Function1) objRememberedValue3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance3 = composer.changedInstance(this.$context);
                final Context context4 = this.$context;
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass23.invoke$lambda$7$lambda$6(context4);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                composer.endReplaceGroup();
                WebSitesState webSitesState = new WebSitesState(listInvoke$lambda$1, function1, function2, (Function0) objRememberedValue4);
                composer.startReplaceGroup(1849434622);
                Context context5 = this.$context;
                Object objRememberedValue5 = composer.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = FileRouteStore.INSTANCE.shared(context5);
                    composer.updateRememberedValue(objRememberedValue5);
                }
                final FileRouteStore fileRouteStore = (FileRouteStore) objRememberedValue5;
                composer.endReplaceGroup();
                composer.startReplaceGroup(1849434622);
                Object objRememberedValue6 = composer.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composer.updateRememberedValue(objRememberedValue6);
                }
                final MutableState mutableState = (MutableState) objRememberedValue6;
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composer, -954367824, "CC(remember):Effects.kt#9igjgp");
                Object objRememberedValue7 = composer.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer));
                    composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue7 = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue7).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composer);
                Unit unit = Unit.INSTANCE;
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance4 = composer.changedInstance(fileRouteStore);
                Object objRememberedValue8 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = (Function2) new MainActivityKt$MikaRoot$12$2$1$page$1$2$23$1$1(fileRouteStore, mutableState, null);
                    composer.updateRememberedValue(objRememberedValue8);
                }
                composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composer, 6);
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance5 = composer.changedInstance(this.$memoryRuntime) | composer.changedInstance(coroutineScope) | composer.changedInstance(this.$app);
                MemoryRuntime memoryRuntime = this.$memoryRuntime;
                MikaApp mikaApp = this.$app;
                Object objRememberedValue9 = composer.rememberedValue();
                if (zChangedInstance5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = (Function2) new MainActivityKt$MikaRoot$12$2$1$page$1$2$23$vm$2$1(memoryRuntime, coroutineScope, mikaApp, null);
                    composer.updateRememberedValue(objRememberedValue9);
                }
                composer.endReplaceGroup();
                MemoryViewModel memoryViewModelInvoke$lambda$14 = invoke$lambda$14(SnapshotStateKt.produceState(null, (Function2) objRememberedValue9, composer, 6));
                if (memoryViewModelInvoke$lambda$14 != null) {
                    final MemoryRuntime memoryRuntime2 = this.$memoryRuntime;
                    final NavStack navStack = this.$nav;
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance6 = composer.changedInstance(memoryRuntime2) | composer.changedInstance(memoryViewModelInvoke$lambda$14);
                    Object objRememberedValue10 = composer.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = (Function2) new MainActivityKt$MikaRoot$12$2$1$page$1$2$23$2$1$1(memoryRuntime2, memoryViewModelInvoke$lambda$14, null);
                        composer.updateRememberedValue(objRememberedValue10);
                    }
                    composer.endReplaceGroup();
                    EffectsKt.LaunchedEffect(memoryViewModelInvoke$lambda$14, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue10, composer, 0);
                    Integer numInvoke$lambda$10 = invoke$lambda$10(mutableState);
                    composer.startReplaceGroup(-1746271574);
                    boolean zChangedInstance7 = composer.changedInstance(coroutineScope) | composer.changedInstance(fileRouteStore);
                    Object objRememberedValue11 = composer.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass23.invoke$lambda$20$lambda$17$lambda$16(coroutineScope, fileRouteStore, mutableState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue11);
                    }
                    Function0 function0 = (Function0) objRememberedValue11;
                    composer.endReplaceGroup();
                    composer.startReplaceGroup(-1633490746);
                    boolean zChangedInstance8 = composer.changedInstance(memoryRuntime2) | composer.changed(navStack);
                    Object objRememberedValue12 = composer.rememberedValue();
                    if (zChangedInstance8 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$23$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass23.invoke$lambda$20$lambda$19$lambda$18(memoryRuntime2, navStack);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue12);
                    }
                    composer.endReplaceGroup();
                    MemoryScreenKt.MemoryDataScreen(memoryViewModelInvoke$lambda$14, webSitesState, numInvoke$lambda$10, function0, (Function0) objRememberedValue12, composer, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$20$lambda$17$lambda$16(CoroutineScope coroutineScope, FileRouteStore fileRouteStore, MutableState mutableState) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MainActivityKt$MikaRoot$12$2$1$page$1$2$23$2$2$1$1(fileRouteStore, mutableState, null), 3, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$20$lambda$19$lambda$18(MemoryRuntime memoryRuntime, NavStack navStack) {
                memoryRuntime.requestOpen(null);
                navStack.back();
                return Unit.INSTANCE;
            }

            private static final List<SiteEntry> invoke$lambda$1(State<? extends List<SiteEntry>> state) {
                return state.getValue();
            }

            private static final MemoryViewModel invoke$lambda$14(State<MemoryViewModel> state) {
                return state.getValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$14$lambda$13$lambda$12(MikaApp mikaApp, String run) {
            Intrinsics.checkNotNullParameter(run, "run");
            List<TaskRun> value = mikaApp.getTaskState().getRuns().getValue();
            if ((value instanceof Collection) && value.isEmpty()) {
                return false;
            }
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((TaskRun) it.next()).getRunId().getValue(), run)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$19(NavStack navStack, MutableState mutableState, Integer num) {
            mutableState.setValue(num);
            navStack.push(Route.Playback);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21(String str, NavStack navStack, MutableState mutableState) {
            mutableState.setValue(str);
            navStack.push(Route.Run);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invoke$lambda$24$lambda$23(Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ConfirmationNotifier.INSTANCE.appLabel(context, it);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$28, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass28 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MikaApp $app;
            final /* synthetic */ Function0<Unit> $back;
            final /* synthetic */ Context $context;
            final /* synthetic */ NavStack $nav;

            AnonymousClass28(Context context, Function0<Unit> function0, MikaApp mikaApp, NavStack navStack) {
                this.$context = context;
                this.$back = function0;
                this.$app = mikaApp;
                this.$nav = navStack;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(141225773, i, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:937)");
                }
                Context context = this.$context;
                Function0<Unit> function0 = this.$back;
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(this.$app) | composer.changed(this.$nav);
                final MikaApp mikaApp = this.$app;
                final NavStack navStack = this.$nav;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$28$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt$MikaRoot$12$2$1$page$1.AnonymousClass2.AnonymousClass28.invoke$lambda$1$lambda$0(mikaApp, navStack, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                PlansScreenKt.PlansScreen(context, function0, (Function1) objRememberedValue, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MikaApp mikaApp, NavStack navStack, String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                mikaApp.getChat().openConversation(it);
                navStack.reset();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$25(NavStack navStack) {
            navStack.back();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$28$lambda$27(MikaApp mikaApp, NavStack navStack, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            mikaApp.getChat().openConversation(it);
            navStack.reset();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$29(NavStack navStack) {
            navStack.push(Route.VoiceServices);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$8(State<Boolean> state) {
            return state.getValue().booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$1$lambda$0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.size();
    }

    public final void invoke(Function0<Unit> openDrawer, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(openDrawer, "openDrawer");
        if ((i & 6) == 0) {
            i2 = i | (composer.changedInstance(openDrawer) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1514973000, i2, -1, "com.wangzan101.mika.ui.MikaRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:697)");
        }
        List<Route> stack = this.$nav.getStack();
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(MainActivityKt$MikaRoot$12$2$1$page$1.invoke$lambda$1$lambda$0((List) obj));
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        NavigationKt.NavSlide(stack, (Function1) objRememberedValue, null, ComposableLambdaKt.rememberComposableLambda(-266613252, true, new AnonymousClass2(this.$onFix, this.$phoneSetup, this.$onboarding$delegate, this.$nav, this.$setupRepair$delegate, this.$store, this.$onboardingState, this.$status$delegate, this.$screenStates, this.$app, this.$voiceCall, this.$back, this.$playbackScreenshotId$delegate, this.$runId$delegate, this.$readyUpdate$delegate, this.$autoUpdate$delegate, this.$updateState$delegate, openDrawer, this.$memoryRuntime, this.$check, this.$context, this.$voiceCallScope, this.$phoneSetupNeed$delegate, this.$localVoiceCall$delegate, this.$release, this.$personasOn, this.$filesFromDrawer$delegate, this.$filesConversation$delegate, this.$openPhoneOps$delegate, this.$mirrorScope, this.$mirrorEnabled$delegate, this.$mirrors$delegate, this.$browserReturn$delegate, this.$reportRunId$delegate, this.$sourceRunId$delegate, this.$sourceLegacyText$delegate, this.$focusedCallHistoryId$delegate), composer, 54), composer, 3120, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
