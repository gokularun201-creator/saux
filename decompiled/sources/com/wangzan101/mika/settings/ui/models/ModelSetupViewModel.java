package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.chatgpt.ChatGptSession;
import com.wangzan101.mika.core.model.oauth.AccountSession;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.settings.AccountOutcome;
import com.wangzan101.mika.settings.ChatGptSignIns;
import com.wangzan101.mika.settings.DevicePrompt;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderAccountsKt;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.ProviderPreset;
import com.wangzan101.mika.settings.ProviderPresets;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RoleChoices;
import com.wangzan101.mika.settings.SignInTarget;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechSettings;
import com.wangzan101.mika.voice.SystemCapability;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.VoiceAccountManager;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceCatalogStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ModelSetupViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 I2\u00020\u0001:\u0002HIBk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010B\u001a\u00020+2\u0006\u0010C\u001a\u00020+H\u0000¢\u0006\u0002\bDJ\r\u0010E\u001a\u00020FH\u0000¢\u0006\u0002\bGR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020+0/¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R&\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000204030*X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010-R#\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000204030/¢\u0006\b\n\u0000\u001a\u0004\b7\u00101R\u001c\u00108\u001a\u0004\u0018\u000109X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R \u0010>\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002090?X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010A¨\u0006J"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;", "", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "scope", "Lkotlinx/coroutines/CoroutineScope;", PluginErrors.IO, "Lkotlinx/coroutines/CoroutineDispatcher;", LazyWebPort.UNAVAILABLE, "Lcom/wangzan101/mika/settings/ui/models/SignInBrowser;", "signIns", "Lcom/wangzan101/mika/settings/ChatGptSignIns;", "speech", "Lcom/wangzan101/mika/voice/SpeechSettings;", "systemSpeech", "Lkotlin/Function0;", "Lcom/wangzan101/mika/voice/SystemCapability;", "stt", "Lcom/wangzan101/mika/voice/model/SttSelectionController;", "voiceAccounts", "Lcom/wangzan101/mika/voice/model/VoiceAccountManager;", "<init>", "(Lcom/wangzan101/mika/settings/ProviderStore;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/wangzan101/mika/settings/ui/models/SignInBrowser;Lcom/wangzan101/mika/settings/ChatGptSignIns;Lcom/wangzan101/mika/voice/SpeechSettings;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/voice/model/SttSelectionController;Lcom/wangzan101/mika/voice/model/VoiceAccountManager;)V", "getStore$app_release", "()Lcom/wangzan101/mika/settings/ProviderStore;", "getScope$app_release", "()Lkotlinx/coroutines/CoroutineScope;", "getIo$app_release", "()Lkotlinx/coroutines/CoroutineDispatcher;", "getBrowser$app_release", "()Lcom/wangzan101/mika/settings/ui/models/SignInBrowser;", "getSignIns$app_release", "()Lcom/wangzan101/mika/settings/ChatGptSignIns;", "getSpeech$app_release", "()Lcom/wangzan101/mika/voice/SpeechSettings;", "getSystemSpeech$app_release", "()Lkotlin/jvm/functions/Function0;", "getStt$app_release", "()Lcom/wangzan101/mika/voice/model/SttSelectionController;", "getVoiceAccounts$app_release", "()Lcom/wangzan101/mika/voice/model/VoiceAccountManager;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupUi;", "get_state$app_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_speechProbe", "", "", "get_speechProbe$app_release", "speechProbe", "getSpeechProbe", "testJob", "Lkotlinx/coroutines/Job;", "getTestJob$app_release", "()Lkotlinx/coroutines/Job;", "setTestJob$app_release", "(Lkotlinx/coroutines/Job;)V", "refreshJobs", "", "getRefreshJobs$app_release", "()Ljava/util/Map;", "snapshot", "ui", "snapshot$app_release", "sync", "", "sync$app_release", "ProbeOutcome", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupViewModel {
    public static final int MAX_NAME = 32;
    public static final long PROBE_TIMEOUT_MS = 20000;
    private final MutableStateFlow<Map<String, String>> _speechProbe;
    private final MutableStateFlow<ModelSetupUi> _state;
    private final SignInBrowser browser;
    private final CoroutineDispatcher io;
    private final Map<String, Job> refreshJobs;
    private final CoroutineScope scope;
    private final ChatGptSignIns signIns;
    private final SpeechSettings speech;
    private final StateFlow<Map<String, String>> speechProbe;
    private final StateFlow<ModelSetupUi> state;
    private final ProviderStore store;
    private final SttSelectionController stt;
    private final Function0<SystemCapability> systemSpeech;
    private Job testJob;
    private final VoiceAccountManager voiceAccounts;
    public static final int $stable = 8;

    public ModelSetupViewModel(ProviderStore store, CoroutineScope scope, CoroutineDispatcher io2, SignInBrowser signInBrowser, ChatGptSignIns signIns, SpeechSettings speechSettings, Function0<SystemCapability> systemSpeech, SttSelectionController sttSelectionController, VoiceAccountManager voiceAccountManager) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(io2, "io");
        Intrinsics.checkNotNullParameter(signIns, "signIns");
        Intrinsics.checkNotNullParameter(systemSpeech, "systemSpeech");
        this.store = store;
        this.scope = scope;
        this.io = io2;
        this.browser = signInBrowser;
        this.signIns = signIns;
        this.speech = speechSettings;
        this.systemSpeech = systemSpeech;
        this.stt = sttSelectionController;
        this.voiceAccounts = voiceAccountManager;
        MutableStateFlow<ModelSetupUi> MutableStateFlow = StateFlowKt.MutableStateFlow(snapshot$app_release(new ModelSetupUi(AddForm.INSTANCE.of((ProviderPreset) CollectionsKt.first((List) ProviderPresets.INSTANCE.getAll())), false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, 33554430, null)));
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Map<String, String>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._speechProbe = MutableStateFlow2;
        this.speechProbe = FlowKt.asStateFlow(MutableStateFlow2);
        this.refreshJobs = new LinkedHashMap();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(null), 3, null);
        if (speechSettings != null) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ModelSetupViewModel$3$1(speechSettings, this, null), 3, null);
        }
        if (sttSelectionController != null) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new ModelSetupViewModel$4$1(sttSelectionController, this, null), 3, null);
        }
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass5(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass6(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass7(null), 3, null);
    }

    /* JADX INFO: renamed from: getStore$app_release, reason: from getter */
    public final ProviderStore getStore() {
        return this.store;
    }

    /* JADX INFO: renamed from: getScope$app_release, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    public /* synthetic */ ModelSetupViewModel(ProviderStore providerStore, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SignInBrowser signInBrowser, ChatGptSignIns chatGptSignIns, SpeechSettings speechSettings, Function0 function0, SttSelectionController sttSelectionController, VoiceAccountManager voiceAccountManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(providerStore, coroutineScope, (i & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher, (i & 8) != 0 ? null : signInBrowser, (i & 16) != 0 ? new ChatGptSignIns(coroutineScope, null, null, null, 14, null) : chatGptSignIns, (i & 32) != 0 ? null : speechSettings, (i & 64) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ModelSetupViewModel._init_$lambda$0();
            }
        } : function0, (i & 128) != 0 ? null : sttSelectionController, (i & 256) != 0 ? null : voiceAccountManager);
    }

    /* JADX INFO: renamed from: getIo$app_release, reason: from getter */
    public final CoroutineDispatcher getIo() {
        return this.io;
    }

    /* JADX INFO: renamed from: getBrowser$app_release, reason: from getter */
    public final SignInBrowser getBrowser() {
        return this.browser;
    }

    /* JADX INFO: renamed from: getSignIns$app_release, reason: from getter */
    public final ChatGptSignIns getSignIns() {
        return this.signIns;
    }

    /* JADX INFO: renamed from: getSpeech$app_release, reason: from getter */
    public final SpeechSettings getSpeech() {
        return this.speech;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemCapability _init_$lambda$0() {
        return new SystemCapability(false, false, false, 4, null);
    }

    public final Function0<SystemCapability> getSystemSpeech$app_release() {
        return this.systemSpeech;
    }

    /* JADX INFO: renamed from: getStt$app_release, reason: from getter */
    public final SttSelectionController getStt() {
        return this.stt;
    }

    /* JADX INFO: renamed from: getVoiceAccounts$app_release, reason: from getter */
    public final VoiceAccountManager getVoiceAccounts() {
        return this.voiceAccounts;
    }

    public final MutableStateFlow<ModelSetupUi> get_state$app_release() {
        return this._state;
    }

    public final StateFlow<ModelSetupUi> getState() {
        return this.state;
    }

    public final MutableStateFlow<Map<String, String>> get_speechProbe$app_release() {
        return this._speechProbe;
    }

    public final StateFlow<Map<String, String>> getSpeechProbe() {
        return this.speechProbe;
    }

    /* JADX INFO: renamed from: getTestJob$app_release, reason: from getter */
    public final Job getTestJob() {
        return this.testJob;
    }

    public final void setTestJob$app_release(Job job) {
        this.testJob = job;
    }

    public final Map<String, Job> getRefreshJobs$app_release() {
        return this.refreshJobs;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$2", f = "ModelSetupViewModel.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModelSetupViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowMerge = FlowKt.merge(ModelSetupViewModel.this.getStore().getProviders(), ModelSetupViewModel.this.getStore().getConfigs(), ModelSetupViewModel.this.getStore().getRoles(), ModelSetupViewModel.this.getStore().getGroups());
                final ModelSetupViewModel modelSetupViewModel = ModelSetupViewModel.this;
                this.label = 1;
                if (flowMerge.collect(new FlowCollector() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                        modelSetupViewModel.sync$app_release();
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$5", f = "ModelSetupViewModel.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModelSetupViewModel.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> running = ModelSetupViewModel.this.getSignIns().getRunning();
                final ModelSetupViewModel modelSetupViewModel = ModelSetupViewModel.this;
                this.label = 1;
                if (running.collect(new FlowCollector() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel.5.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        ModelSetupUi value;
                        ModelSetupUi modelSetupUiSnapshot$app_release;
                        String userCode;
                        String openUrl;
                        DevicePrompt devicePrompt = modelSetupViewModel.getSignIns().getDevicePrompt();
                        SignInTarget target = modelSetupViewModel.getSignIns().getTarget();
                        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
                        ModelSetupViewModel modelSetupViewModel2 = modelSetupViewModel;
                        do {
                            value = mutableStateFlow.getValue();
                            modelSetupUiSnapshot$app_release = value;
                            if (z && target == SignInTarget.ChatGpt && Intrinsics.areEqual(modelSetupUiSnapshot$app_release.getChatGptSignIn(), ListState.Idle.INSTANCE)) {
                                modelSetupUiSnapshot$app_release = modelSetupUiSnapshot$app_release.copy((33423356 & 1) != 0 ? modelSetupUiSnapshot$app_release.form : null, (33423356 & 2) != 0 ? modelSetupUiSnapshot$app_release.formOpen : false, (33423356 & 4) != 0 ? modelSetupUiSnapshot$app_release.providers : null, (33423356 & 8) != 0 ? modelSetupUiSnapshot$app_release.configs : null, (33423356 & 16) != 0 ? modelSetupUiSnapshot$app_release.roles : null, (33423356 & 32) != 0 ? modelSetupUiSnapshot$app_release.groups : null, (33423356 & 64) != 0 ? modelSetupUiSnapshot$app_release.keyed : null, (33423356 & 128) != 0 ? modelSetupUiSnapshot$app_release.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUiSnapshot$app_release.listing : null, (33423356 & 512) != 0 ? modelSetupUiSnapshot$app_release.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUiSnapshot$app_release.chatGptSignIn : ListState.Running.INSTANCE, (33423356 & 2048) != 0 ? modelSetupUiSnapshot$app_release.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUiSnapshot$app_release.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUiSnapshot$app_release.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUiSnapshot$app_release.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUiSnapshot$app_release.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUiSnapshot$app_release.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUiSnapshot$app_release.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUiSnapshot$app_release.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUiSnapshot$app_release.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUiSnapshot$app_release.retest : null, (33423356 & 2097152) != 0 ? modelSetupUiSnapshot$app_release.speech : null, (33423356 & 4194304) != 0 ? modelSetupUiSnapshot$app_release.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUiSnapshot$app_release.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUiSnapshot$app_release.speechTesting : null);
                            } else if (!z && Intrinsics.areEqual(modelSetupUiSnapshot$app_release.getChatGptSignIn(), ListState.Running.INSTANCE)) {
                                modelSetupUiSnapshot$app_release = modelSetupViewModel2.snapshot$app_release(modelSetupUiSnapshot$app_release.copy((33423356 & 1) != 0 ? modelSetupUiSnapshot$app_release.form : null, (33423356 & 2) != 0 ? modelSetupUiSnapshot$app_release.formOpen : false, (33423356 & 4) != 0 ? modelSetupUiSnapshot$app_release.providers : null, (33423356 & 8) != 0 ? modelSetupUiSnapshot$app_release.configs : null, (33423356 & 16) != 0 ? modelSetupUiSnapshot$app_release.roles : null, (33423356 & 32) != 0 ? modelSetupUiSnapshot$app_release.groups : null, (33423356 & 64) != 0 ? modelSetupUiSnapshot$app_release.keyed : null, (33423356 & 128) != 0 ? modelSetupUiSnapshot$app_release.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUiSnapshot$app_release.listing : null, (33423356 & 512) != 0 ? modelSetupUiSnapshot$app_release.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUiSnapshot$app_release.chatGptSignIn : ListState.Idle.INSTANCE, (33423356 & 2048) != 0 ? modelSetupUiSnapshot$app_release.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUiSnapshot$app_release.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUiSnapshot$app_release.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUiSnapshot$app_release.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUiSnapshot$app_release.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUiSnapshot$app_release.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUiSnapshot$app_release.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUiSnapshot$app_release.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUiSnapshot$app_release.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUiSnapshot$app_release.retest : null, (33423356 & 2097152) != 0 ? modelSetupUiSnapshot$app_release.speech : null, (33423356 & 4194304) != 0 ? modelSetupUiSnapshot$app_release.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUiSnapshot$app_release.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUiSnapshot$app_release.speechTesting : null));
                            } else if (z && AccountProvider.INSTANCE.of(target) != null) {
                                AccountSignInUi accountSignIn = modelSetupUiSnapshot$app_release.getAccountSignIn();
                                AccountProvider accountProviderOf = AccountProvider.INSTANCE.of(target);
                                if (devicePrompt == null || (userCode = devicePrompt.getUserCode()) == null) {
                                    userCode = modelSetupUiSnapshot$app_release.getAccountSignIn().getUserCode();
                                }
                                String str = userCode;
                                if (devicePrompt == null || (openUrl = devicePrompt.getOpenUrl()) == null) {
                                    openUrl = modelSetupUiSnapshot$app_release.getAccountSignIn().getOpenUrl();
                                }
                                modelSetupUiSnapshot$app_release = modelSetupUiSnapshot$app_release.copy((33423356 & 1) != 0 ? modelSetupUiSnapshot$app_release.form : null, (33423356 & 2) != 0 ? modelSetupUiSnapshot$app_release.formOpen : false, (33423356 & 4) != 0 ? modelSetupUiSnapshot$app_release.providers : null, (33423356 & 8) != 0 ? modelSetupUiSnapshot$app_release.configs : null, (33423356 & 16) != 0 ? modelSetupUiSnapshot$app_release.roles : null, (33423356 & 32) != 0 ? modelSetupUiSnapshot$app_release.groups : null, (33423356 & 64) != 0 ? modelSetupUiSnapshot$app_release.keyed : null, (33423356 & 128) != 0 ? modelSetupUiSnapshot$app_release.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUiSnapshot$app_release.listing : null, (33423356 & 512) != 0 ? modelSetupUiSnapshot$app_release.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUiSnapshot$app_release.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUiSnapshot$app_release.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUiSnapshot$app_release.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUiSnapshot$app_release.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUiSnapshot$app_release.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUiSnapshot$app_release.accountSignIn : AccountSignInUi.copy$default(accountSignIn, accountProviderOf, true, str, openUrl, devicePrompt != null ? devicePrompt.getExpiresAtMs() : modelSetupUiSnapshot$app_release.getAccountSignIn().getExpiresAtMs(), null, 32, null), (33423356 & 65536) != 0 ? modelSetupUiSnapshot$app_release.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUiSnapshot$app_release.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUiSnapshot$app_release.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUiSnapshot$app_release.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUiSnapshot$app_release.retest : null, (33423356 & 2097152) != 0 ? modelSetupUiSnapshot$app_release.speech : null, (33423356 & 4194304) != 0 ? modelSetupUiSnapshot$app_release.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUiSnapshot$app_release.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUiSnapshot$app_release.speechTesting : null);
                            } else if (!z && modelSetupUiSnapshot$app_release.getAccountSignIn().getRunning()) {
                                modelSetupUiSnapshot$app_release = modelSetupViewModel2.snapshot$app_release(modelSetupUiSnapshot$app_release.copy((33423356 & 1) != 0 ? modelSetupUiSnapshot$app_release.form : null, (33423356 & 2) != 0 ? modelSetupUiSnapshot$app_release.formOpen : false, (33423356 & 4) != 0 ? modelSetupUiSnapshot$app_release.providers : null, (33423356 & 8) != 0 ? modelSetupUiSnapshot$app_release.configs : null, (33423356 & 16) != 0 ? modelSetupUiSnapshot$app_release.roles : null, (33423356 & 32) != 0 ? modelSetupUiSnapshot$app_release.groups : null, (33423356 & 64) != 0 ? modelSetupUiSnapshot$app_release.keyed : null, (33423356 & 128) != 0 ? modelSetupUiSnapshot$app_release.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUiSnapshot$app_release.listing : null, (33423356 & 512) != 0 ? modelSetupUiSnapshot$app_release.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUiSnapshot$app_release.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUiSnapshot$app_release.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUiSnapshot$app_release.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUiSnapshot$app_release.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUiSnapshot$app_release.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUiSnapshot$app_release.accountSignIn : new AccountSignInUi(null, false, null, null, 0L, null, 63, null), (33423356 & 65536) != 0 ? modelSetupUiSnapshot$app_release.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUiSnapshot$app_release.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUiSnapshot$app_release.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUiSnapshot$app_release.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUiSnapshot$app_release.retest : null, (33423356 & 2097152) != 0 ? modelSetupUiSnapshot$app_release.speech : null, (33423356 & 4194304) != 0 ? modelSetupUiSnapshot$app_release.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUiSnapshot$app_release.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUiSnapshot$app_release.speechTesting : null));
                            }
                        } while (!mutableStateFlow.compareAndSet(value, modelSetupUiSnapshot$app_release));
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$6", f = "ModelSetupViewModel.kt", i = {}, l = {SkinSpec.MAX_SCRIM}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModelSetupViewModel.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<DevicePrompt> device = ModelSetupViewModel.this.getSignIns().getDevice();
                final ModelSetupViewModel modelSetupViewModel = ModelSetupViewModel.this;
                this.label = 1;
                if (device.collect(new FlowCollector() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel.6.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((DevicePrompt) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(DevicePrompt devicePrompt, Continuation<? super Unit> continuation) {
                        ModelSetupUi value;
                        ModelSetupUi modelSetupUi;
                        if (devicePrompt == null) {
                            return Unit.INSTANCE;
                        }
                        AccountProvider accountProviderOf = AccountProvider.INSTANCE.of(modelSetupViewModel.getSignIns().getTarget());
                        if (accountProviderOf == null) {
                            return Unit.INSTANCE;
                        }
                        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
                        do {
                            value = mutableStateFlow.getValue();
                            modelSetupUi = value;
                        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : AccountSignInUi.copy$default(modelSetupUi.getAccountSignIn(), accountProviderOf, true, devicePrompt.getUserCode(), devicePrompt.getOpenUrl(), devicePrompt.getExpiresAtMs(), null, 32, null), (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$7, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupViewModel$7", f = "ModelSetupViewModel.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModelSetupViewModel.this.new AnonymousClass7(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<AccountOutcome> outcome = ModelSetupViewModel.this.getSignIns().getOutcome();
                final ModelSetupViewModel modelSetupViewModel = ModelSetupViewModel.this;
                this.label = 1;
                if (outcome.collect(new FlowCollector() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupViewModel.7.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AccountOutcome) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AccountOutcome accountOutcome, Continuation<? super Unit> continuation) {
                        ModelSetupUi value;
                        ModelSetupUi modelSetupUi;
                        if (accountOutcome == null) {
                            return Unit.INSTANCE;
                        }
                        AccountProvider accountProviderOf = AccountProvider.INSTANCE.of(accountOutcome.getTarget());
                        if (accountProviderOf == null) {
                            return Unit.INSTANCE;
                        }
                        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
                        ModelSetupViewModel modelSetupViewModel2 = modelSetupViewModel;
                        do {
                            value = mutableStateFlow.getValue();
                            modelSetupUi = value;
                        } while (!mutableStateFlow.compareAndSet(value, accountOutcome.getProviderId() != null ? modelSetupViewModel2.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : new AccountSignInUi(null, false, null, null, 0L, null, 63, null), (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : accountOutcome.getProviderId(), (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)) : modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : new AccountSignInUi(accountProviderOf, false, null, null, 0L, accountOutcome.getFailure(), 30, null), (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
                        modelSetupViewModel.getSignIns().consumeOutcome(accountOutcome);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01a5  */
    public final ModelSetupUi snapshot$app_release(ModelSetupUi ui) {
        ChatGptAccount chatGptAccount;
        SubscriptionAccount subscriptionAccount;
        SpeechChoice.Auto value;
        VoiceCatalogSnapshot value2;
        VoiceCatalogStore catalog$app_release;
        StateFlow<VoiceCatalogSnapshot> state;
        StateFlow<SpeechChoice> choice;
        Intrinsics.checkNotNullParameter(ui, "ui");
        List<Provider> value3 = this.store.getProviders().getValue();
        List<ProviderConfig> value4 = this.store.getConfigs().getValue();
        RoleChoices value5 = this.store.getRoles().getValue();
        List<ModelGroup> value6 = this.store.getGroups().getValue();
        List<Provider> list = value3;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (ProviderKeysKt.hasKey(this.store, ((Provider) obj).getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((Provider) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList3);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Provider provider : list) {
            Pair pair = TuplesKt.to(provider.getId(), ProviderKeysKt.providerKeys(this.store, provider.getId()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Provider providerChatGptProvider = ProviderAccountsKt.chatGptProvider(this.store);
        if (providerChatGptProvider != null) {
            ChatGptSession chatGptSession = ProviderAccountsKt.chatGptSession(this.store, providerChatGptProvider.getId());
            String email = chatGptSession != null ? chatGptSession.getEmail() : null;
            if (email == null) {
                email = "";
            }
            chatGptAccount = new ChatGptAccount(email, chatGptSession != null && chatGptSession.getSignedIn());
        } else {
            chatGptAccount = null;
        }
        Provider providerXaiProvider = ProviderAccountsKt.xaiProvider(this.store);
        if (providerXaiProvider != null) {
            AccountSession accountSession = ProviderAccountsKt.accountSession(this.store, providerXaiProvider.getId());
            String label = accountSession != null ? accountSession.getLabel() : null;
            if (label == null) {
                label = "";
            }
            subscriptionAccount = new SubscriptionAccount(label, accountSession != null && accountSession.getSignedIn());
        } else {
            subscriptionAccount = null;
        }
        Provider providerOpenRouterAccount = ProviderAccountsKt.openRouterAccount(this.store);
        SubscriptionAccount subscriptionAccount2 = providerOpenRouterAccount != null ? new SubscriptionAccount("", ProviderKeysKt.hasKey(this.store, providerOpenRouterAccount.getId())) : null;
        SpeechSettings speechSettings = this.speech;
        if (speechSettings == null || (choice = speechSettings.getChoice()) == null || (value = choice.getValue()) == null) {
            value = SpeechChoice.Auto.INSTANCE;
        }
        SpeechChoice speechChoice = value;
        SystemCapability systemCapabilityInvoke = this.systemSpeech.invoke();
        SttSelectionController sttSelectionController = this.stt;
        if (sttSelectionController == null) {
            value2 = null;
        } else {
            if (!sttSelectionController.getMigrated()) {
                sttSelectionController = null;
            }
            if (sttSelectionController == null || (catalog$app_release = sttSelectionController.getCatalog$app_release()) == null || (state = catalog$app_release.getState()) == null) {
                value2 = null;
            } else {
                value2 = state.getValue();
            }
        }
        return ui.copy((33423356 & 1) != 0 ? ui.form : null, (33423356 & 2) != 0 ? ui.formOpen : false, (33423356 & 4) != 0 ? ui.providers : value3, (33423356 & 8) != 0 ? ui.configs : value4, (33423356 & 16) != 0 ? ui.roles : value5, (33423356 & 32) != 0 ? ui.groups : value6, (33423356 & 64) != 0 ? ui.keyed : set, (33423356 & 128) != 0 ? ui.providerKeyMap : linkedHashMap, (33423356 & 256) != 0 ? ui.listing : null, (33423356 & 512) != 0 ? ui.chatGptAccount : chatGptAccount, (33423356 & 1024) != 0 ? ui.chatGptSignIn : null, (33423356 & 2048) != 0 ? ui.chatGptWelcome : false, (33423356 & 4096) != 0 ? ui.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? ui.xaiAccount : subscriptionAccount, (33423356 & 16384) != 0 ? ui.openRouterAccount : subscriptionAccount2, (33423356 & 32768) != 0 ? ui.accountSignIn : null, (33423356 & 65536) != 0 ? ui.signedInProvider : null, (33423356 & 131072) != 0 ? ui.probeNote : null, (33423356 & 262144) != 0 ? ui.pickToProbe : null, (33423356 & 524288) != 0 ? ui.manualPick : null, (33423356 & 1048576) != 0 ? ui.retest : null, (33423356 & 2097152) != 0 ? ui.speech : speechChoice, (33423356 & 4194304) != 0 ? ui.systemSpeech : systemCapabilityInvoke, (33423356 & 8388608) != 0 ? ui.sttCatalog : value2, (33423356 & 16777216) != 0 ? ui.speechTesting : null);
    }

    public final void sync$app_release() {
        ModelSetupUi value;
        MutableStateFlow<ModelSetupUi> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, snapshot$app_release(value)));
    }

    /* JADX INFO: compiled from: ModelSetupViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome;", "", "Passed", "NoToolCall", "Failed", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome$Failed;", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome$NoToolCall;", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome$Passed;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ProbeOutcome {

        /* JADX INFO: compiled from: ModelSetupViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome$Passed;", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Passed implements ProbeOutcome {
            public static final int $stable = 0;
            public static final Passed INSTANCE = new Passed();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Passed)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -172811086;
            }

            public String toString() {
                return "Passed";
            }

            private Passed() {
            }
        }

        /* JADX INFO: compiled from: ModelSetupViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome$NoToolCall;", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome;", ProviderStore.USE_MODEL, "", "<init>", "(Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NoToolCall implements ProbeOutcome {
            public static final int $stable = 0;
            private final String model;

            public static /* synthetic */ NoToolCall copy$default(NoToolCall noToolCall, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = noToolCall.model;
                }
                return noToolCall.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getModel() {
                return this.model;
            }

            public final NoToolCall copy(String model) {
                Intrinsics.checkNotNullParameter(model, "model");
                return new NoToolCall(model);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NoToolCall) && Intrinsics.areEqual(this.model, ((NoToolCall) other).model);
            }

            public int hashCode() {
                return this.model.hashCode();
            }

            public String toString() {
                return "NoToolCall(model=" + this.model + ")";
            }

            public NoToolCall(String model) {
                Intrinsics.checkNotNullParameter(model, "model");
                this.model = model;
            }

            public final String getModel() {
                return this.model;
            }
        }

        /* JADX INFO: compiled from: ModelSetupViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome$Failed;", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel$ProbeOutcome;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements ProbeOutcome {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.message;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Failed copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Failed(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.message, ((Failed) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Failed(message=" + this.message + ")";
            }

            public Failed(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }
}
