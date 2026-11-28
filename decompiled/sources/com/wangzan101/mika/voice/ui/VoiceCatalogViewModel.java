package com.wangzan101.mika.voice.ui;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.plugin.PluginErrors;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.MigrationResult;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.SttBinding;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsSelectionController;
import com.wangzan101.mika.voice.model.VoiceAccountManager;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceCatalogStore;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceErrorCategory;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelProbe;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceProbeState;
import com.wangzan101.mika.voice.model.VoiceService;
import com.wangzan101.mika.voice.model.VoiceVerification;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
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

/* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012(\u0010\n\u001a$\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J\u001a\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/J\u000e\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020\u000f2\u0006\u00101\u001a\u000202J\u000e\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u000206J\u000e\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\rJ\u0014\u00109\u001a\b\u0012\u0004\u0012\u0002060:2\u0006\u0010;\u001a\u00020\rJ\u0014\u0010<\u001a\b\u0012\u0004\u0012\u0002060:2\u0006\u0010;\u001a\u00020\rJ\u0016\u0010=\u001a\u00020\u000f2\u0006\u00105\u001a\u0002062\u0006\u0010>\u001a\u00020\rJ\u0010\u0010?\u001a\u0004\u0018\u00010\r2\u0006\u00105\u001a\u000206J\u000e\u0010@\u001a\u00020(2\u0006\u00105\u001a\u000206J\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020C0B2\u0006\u00105\u001a\u000206J\"\u0010D\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B\u0012\u0004\u0012\u00020\r0E2\u0006\u00105\u001a\u000206H\u0002J\u0018\u0010F\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\r2\u0006\u0010H\u001a\u00020(H\u0002J\u000e\u0010I\u001a\u00020\u000f2\u0006\u00105\u001a\u000206J\u0016\u0010J\u001a\u00020\u000f2\u0006\u00105\u001a\u0002062\u0006\u0010K\u001a\u00020LJ\u000e\u0010M\u001a\u00020\u000f2\u0006\u00105\u001a\u000206R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\n\u001a$\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R \u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020(0'0&X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020(0'0\u001a¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001d¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceCatalogViewModel;", "", "environment", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "manager", "Lcom/wangzan101/mika/voice/model/VoiceAccountManager;", ProviderStore.PROBE_ID, "Lcom/wangzan101/mika/voice/model/VoiceModelProbe;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "playAudio", "Lkotlin/Function3;", "", "", "Lkotlin/coroutines/Continuation;", "", PluginErrors.IO, "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Lcom/wangzan101/mika/voice/model/VoiceAccountManager;Lcom/wangzan101/mika/voice/model/VoiceModelProbe;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function3;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Lkotlin/jvm/functions/Function3;", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "getCatalog", "()Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "snapshot", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "getSnapshot", "()Lkotlinx/coroutines/flow/StateFlow;", "migrationError", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "getMigrationError", "()Lcom/wangzan101/mika/voice/model/VoiceModelError;", "repairCorruptCatalog", "Lcom/wangzan101/mika/voice/model/MigrationResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "_probes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/voice/ui/VoiceProbeUi;", "probes", "getProbes", "saveService", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/model/VoiceService;", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "upsertModel", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", "saveUnverified", "deleteModel", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "deleteService", "serviceId", "deleteProvider", "", "providerId", "providerVoiceUsage", "updateEndpoint", "endpoint", "probeFingerprint", "probeState", "probeAsync", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/wangzan101/mika/voice/ui/ProbeResult;", "startProbe", "Lkotlin/Pair;", "setProbe", "fingerprint", "state", "verifyStt", "verifyTts", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "verifyRealtime", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCatalogViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Map<String, VoiceProbeUi>> _probes;
    private final VoiceCatalogStore catalog;
    private final VoiceModelEnvironment environment;
    private final CoroutineDispatcher io;
    private final VoiceAccountManager manager;
    private final Function3<byte[], String, Continuation<? super Unit>, Object> playAudio;
    private final VoiceModelProbe probe;
    private final StateFlow<Map<String, VoiceProbeUi>> probes;
    private final CoroutineScope scope;
    private final StateFlow<VoiceCatalogSnapshot> snapshot;

    /* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VoiceCapability.values().length];
            try {
                iArr[VoiceCapability.STT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VoiceCapability.TTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VoiceCapability.REALTIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCatalogViewModel(VoiceModelEnvironment environment, VoiceAccountManager manager, VoiceModelProbe probe, CoroutineScope scope, Function3<? super byte[], ? super String, ? super Continuation<? super Unit>, ? extends Object> playAudio, CoroutineDispatcher io2) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(probe, "probe");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(playAudio, "playAudio");
        Intrinsics.checkNotNullParameter(io2, "io");
        this.environment = environment;
        this.manager = manager;
        this.probe = probe;
        this.scope = scope;
        this.playAudio = playAudio;
        this.io = io2;
        VoiceCatalogStore catalog = environment.getCatalog();
        this.catalog = catalog;
        this.snapshot = catalog.getState();
        MutableStateFlow<Map<String, VoiceProbeUi>> MutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._probes = MutableStateFlow;
        this.probes = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ VoiceCatalogViewModel(VoiceModelEnvironment voiceModelEnvironment, VoiceAccountManager voiceAccountManager, VoiceModelProbe voiceModelProbe, CoroutineScope coroutineScope, Function3 function3, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceModelEnvironment, voiceAccountManager, voiceModelProbe, coroutineScope, function3, (i & 32) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    public final VoiceCatalogStore getCatalog() {
        return this.catalog;
    }

    public final StateFlow<VoiceCatalogSnapshot> getSnapshot() {
        return this.snapshot;
    }

    public final VoiceModelError getMigrationError() {
        return this.environment.getMigrationError();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$repairCorruptCatalog$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/model/MigrationResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$repairCorruptCatalog$2", f = "VoiceCatalogViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MigrationResult>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceCatalogViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MigrationResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return VoiceCatalogViewModel.this.environment.repairCorruptCatalog();
        }
    }

    public final Object repairCorruptCatalog(Continuation<? super MigrationResult> continuation) {
        return BuildersKt.withContext(this.io, new AnonymousClass2(null), continuation);
    }

    public final StateFlow<Map<String, VoiceProbeUi>> getProbes() {
        return this.probes;
    }

    public static /* synthetic */ void saveService$default(VoiceCatalogViewModel voiceCatalogViewModel, VoiceService voiceService, VoiceCredentials voiceCredentials, int i, Object obj) {
        if ((i & 2) != 0) {
            voiceCredentials = null;
        }
        voiceCatalogViewModel.saveService(voiceService, voiceCredentials);
    }

    public final void saveService(VoiceService service, VoiceCredentials credentials) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.manager.saveVoiceAccount(service, credentials);
    }

    public final void upsertModel(VoiceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.catalog.upsertModel(model);
    }

    public final void saveUnverified(VoiceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.catalog.upsertModel(model);
    }

    public final void deleteModel(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        if (Intrinsics.areEqual(ref, SttSelectionController.INSTANCE.getSYSTEM_STT_REF()) || Intrinsics.areEqual(ref, TtsSelectionController.INSTANCE.getSYSTEM_TTS_REF())) {
            return;
        }
        this.catalog.deleteModel(ref);
    }

    public final void deleteService(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        if (Intrinsics.areEqual(serviceId, SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE().getId())) {
            return;
        }
        this.catalog.deleteService(serviceId);
    }

    public final List<VoiceModelRef> deleteProvider(String providerId) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        return this.manager.deleteProviderWithVoiceUsage(providerId);
    }

    public final List<VoiceModelRef> providerVoiceUsage(String providerId) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        return this.manager.providerVoiceUsage(providerId);
    }

    public final void updateEndpoint(VoiceModelRef ref, String endpoint) {
        VoiceModel voiceModelCopy;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        VoiceModel voiceModelRequireModel = this.catalog.requireModel(ref);
        int i = WhenMappings.$EnumSwitchMapping$0[ref.getCapability().ordinal()];
        if (i == 1) {
            SttBinding stt = voiceModelRequireModel.getStt();
            voiceModelCopy = voiceModelRequireModel.copy((254 & 1) != 0 ? voiceModelRequireModel.serviceId : null, (254 & 2) != 0 ? voiceModelRequireModel.id : null, (254 & 4) != 0 ? voiceModelRequireModel.displayName : null, (254 & 8) != 0 ? voiceModelRequireModel.stt : stt != null ? stt.copy((253 & 1) != 0 ? stt.protocol : null, (253 & 2) != 0 ? stt.endpoint : endpoint, (253 & 4) != 0 ? stt.region : null, (253 & 8) != 0 ? stt.resourceId : null, (253 & 16) != 0 ? stt.businessSpace : null, (253 & 32) != 0 ? stt.chatInputData : null, (253 & 64) != 0 ? stt.includeTranscriptionInstruction : false, (253 & 128) != 0 ? stt.language : null) : null, (254 & 16) != 0 ? voiceModelRequireModel.tts : null, (254 & 32) != 0 ? voiceModelRequireModel.realtime : null, (254 & 64) != 0 ? voiceModelRequireModel.origin : null, (254 & 128) != 0 ? voiceModelRequireModel.guessed : false);
        } else if (i == 2) {
            TtsBinding tts = voiceModelRequireModel.getTts();
            voiceModelCopy = voiceModelRequireModel.copy((254 & 1) != 0 ? voiceModelRequireModel.serviceId : null, (254 & 2) != 0 ? voiceModelRequireModel.id : null, (254 & 4) != 0 ? voiceModelRequireModel.displayName : null, (254 & 8) != 0 ? voiceModelRequireModel.stt : null, (254 & 16) != 0 ? voiceModelRequireModel.tts : tts != null ? TtsBinding.copy$default(tts, null, endpoint, null, null, null, null, 61, null) : null, (254 & 32) != 0 ? voiceModelRequireModel.realtime : null, (254 & 64) != 0 ? voiceModelRequireModel.origin : null, (254 & 128) != 0 ? voiceModelRequireModel.guessed : false);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            RealtimeBinding realtime = voiceModelRequireModel.getRealtime();
            voiceModelCopy = voiceModelRequireModel.copy((254 & 1) != 0 ? voiceModelRequireModel.serviceId : null, (254 & 2) != 0 ? voiceModelRequireModel.id : null, (254 & 4) != 0 ? voiceModelRequireModel.displayName : null, (254 & 8) != 0 ? voiceModelRequireModel.stt : null, (254 & 16) != 0 ? voiceModelRequireModel.tts : null, (254 & 32) != 0 ? voiceModelRequireModel.realtime : realtime != null ? RealtimeBinding.copy$default(realtime, null, endpoint, null, 5, null) : null, (254 & 64) != 0 ? voiceModelRequireModel.origin : null, (254 & 128) != 0 ? voiceModelRequireModel.guessed : false);
        }
        this.catalog.upsertModel(voiceModelCopy);
    }

    public final String probeFingerprint(VoiceModelRef ref) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(ref, "ref");
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCatalogViewModel voiceCatalogViewModel = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.probe.connection(ref));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (String) objM9749constructorimpl;
    }

    public final VoiceProbeUi probeState(VoiceModelRef ref) {
        VoiceProbeUi voiceProbeUi;
        Intrinsics.checkNotNullParameter(ref, "ref");
        String strProbeFingerprint = probeFingerprint(ref);
        return (strProbeFingerprint == null || (voiceProbeUi = this._probes.getValue().get(strProbeFingerprint)) == null) ? VoiceProbeUi.Idle.INSTANCE : voiceProbeUi;
    }

    public final CompletableDeferred<ProbeResult> probeAsync(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        return startProbe(ref).getFirst();
    }

    private final Pair<CompletableDeferred<ProbeResult>, String> startProbe(final VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        final String strConnection = this.probe.connection(ref);
        setProbe(strConnection, VoiceProbeUi.Running.INSTANCE);
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        completableDeferredCompletableDeferred$default.invokeOnCompletion(new Function1() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogViewModel.startProbe$lambda$2(completableDeferredCompletableDeferred$default, this, ref, strConnection, (Throwable) obj);
            }
        });
        return TuplesKt.to(completableDeferredCompletableDeferred$default, strConnection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startProbe$lambda$2(CompletableDeferred completableDeferred, VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelRef voiceModelRef, String str, Throwable th) {
        Object objM9749constructorimpl;
        if (completableDeferred.isCancelled()) {
            return Unit.INSTANCE;
        }
        ProbeResult probeResult = (ProbeResult) completableDeferred.getCompleted();
        if (probeResult instanceof ProbeResult.Success) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(Intrinsics.areEqual(voiceCatalogViewModel.probe.connection(voiceModelRef), str)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
            if (zBooleanValue) {
                VoiceCatalogStore.markVerification$default(voiceCatalogViewModel.catalog, voiceModelRef, VoiceVerification.Verified, null, 4, null);
            }
            voiceCatalogViewModel.setProbe(str, zBooleanValue ? VoiceProbeUi.Verified.INSTANCE : VoiceProbeUi.Idle.INSTANCE);
        } else {
            if (!(probeResult instanceof ProbeResult.Failed)) {
                throw new NoWhenBranchMatchedException();
            }
            voiceCatalogViewModel.setProbe(str, new VoiceProbeUi.Failed(((ProbeResult.Failed) probeResult).getError()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProbe(String fingerprint, VoiceProbeUi state) {
        Map<String, VoiceProbeUi> value;
        MutableStateFlow<Map<String, VoiceProbeUi>> mutableStateFlow = this._probes;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.plus(value, TuplesKt.to(fingerprint, state))));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyStt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyStt$1", f = "VoiceCatalogViewModel.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
    static final class C18241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $fingerprint;
        final /* synthetic */ CompletableDeferred<ProbeResult> $pending;
        final /* synthetic */ VoiceModelRef $ref;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18241(VoiceModelRef voiceModelRef, CompletableDeferred<ProbeResult> completableDeferred, String str, Continuation<? super C18241> continuation) {
            super(2, continuation);
            this.$ref = voiceModelRef;
            this.$pending = completableDeferred;
            this.$fingerprint = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceCatalogViewModel.this.new C18241(this.$ref, this.$pending, this.$fingerprint, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v11 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow<VoiceProbeState> flowVerifyStt = VoiceCatalogViewModel.this.probe.verifyStt(this.$ref);
                    final VoiceCatalogViewModel voiceCatalogViewModel = VoiceCatalogViewModel.this;
                    final String str = this.$fingerprint;
                    final CompletableDeferred<ProbeResult> completableDeferred = this.$pending;
                    this.label = 1;
                    Object objCollect = flowVerifyStt.collect(new FlowCollector() { // from class: com.wangzan101.mika.voice.ui.VoiceCatalogViewModel.verifyStt.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((VoiceProbeState) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(VoiceProbeState voiceProbeState, Continuation<? super Unit> continuation) {
                            if (Intrinsics.areEqual(voiceProbeState, VoiceProbeState.Capturing.INSTANCE)) {
                                voiceCatalogViewModel.setProbe(str, new VoiceProbeUi.Listening(""));
                            } else if (voiceProbeState instanceof VoiceProbeState.Transcribing) {
                                voiceCatalogViewModel.setProbe(str, new VoiceProbeUi.Listening(((VoiceProbeState.Transcribing) voiceProbeState).getText()));
                            } else if (voiceProbeState instanceof VoiceProbeState.Verified) {
                                Boxing.boxBoolean(completableDeferred.complete(ProbeResult.Success.INSTANCE));
                            } else {
                                if (!(voiceProbeState instanceof VoiceProbeState.Failed)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Boxing.boxBoolean(completableDeferred.complete(new ProbeResult.Failed(((VoiceProbeState.Failed) voiceProbeState).getError())));
                            }
                            return Unit.INSTANCE;
                        }
                    }, this);
                    this = objCollect;
                    if (objCollect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (CancellationException e) {
                Job.DefaultImpls.cancel$default((Job) this.$pending, (CancellationException) null, 1, (Object) null);
                throw e;
            } catch (Exception e2) {
                this.$pending.complete(new ProbeResult.Failed(VoiceModelError.INSTANCE.from(e2)));
            }
            return Unit.INSTANCE;
        }
    }

    public final void verifyStt(VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Pair<CompletableDeferred<ProbeResult>, String> pairStartProbe = startProbe(ref);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C18241(ref, pairStartProbe.component1(), pairStartProbe.component2(), null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyTts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyTts$1", f = "VoiceCatalogViewModel.kt", i = {}, l = {182, 191}, m = "invokeSuspend", n = {}, s = {})
    static final class C18251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<ProbeResult> $pending;
        final /* synthetic */ VoiceModelRef $ref;
        final /* synthetic */ TtsRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18251(CompletableDeferred<ProbeResult> completableDeferred, VoiceModelRef voiceModelRef, TtsRequest ttsRequest, Continuation<? super C18251> continuation) {
            super(2, continuation);
            this.$pending = completableDeferred;
            this.$ref = voiceModelRef;
            this.$request = ttsRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceCatalogViewModel.this.new C18251(this.$pending, this.$ref, this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        obj = BuildersKt.withContext(VoiceCatalogViewModel.this.io, new VoiceCatalogViewModel$verifyTts$1$response$1(VoiceCatalogViewModel.this, this.$ref, this.$request, null), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this.$pending.complete(ProbeResult.Success.INSTANCE);
                        this = Unit.INSTANCE;
                        return this;
                    }
                    TtsResponse ttsResponse = (TtsResponse) obj;
                    this.label = 2;
                    if (BuildersKt.withContext(VoiceCatalogViewModel.this.io, new C02981(VoiceCatalogViewModel.this, ttsResponse, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.$pending.complete(ProbeResult.Success.INSTANCE);
                    this = Unit.INSTANCE;
                    return this;
                } catch (CancellationException e) {
                    Job.DefaultImpls.cancel$default((Job) this.$pending, (CancellationException) null, 1, (Object) null);
                    throw e;
                } catch (Exception e2) {
                    this.$pending.complete(new ProbeResult.Failed(VoiceModelError.INSTANCE.from(e2)));
                    return Unit.INSTANCE;
                }
            } catch (CancellationException e3) {
                Job.DefaultImpls.cancel$default((Job) this.$pending, (CancellationException) null, 1, (Object) null);
                throw e3;
            } catch (Exception e4) {
                CompletableDeferred<ProbeResult> completableDeferred = this.$pending;
                VoiceErrorCategory voiceErrorCategory = VoiceErrorCategory.SYSTEM_UNAVAILABLE;
                String message = e4.getMessage();
                if (message == null) {
                    message = "";
                }
                completableDeferred.complete(new ProbeResult.Failed(new VoiceModelError.Protocol(voiceErrorCategory, "Playback failed: " + message, null, 4, null)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyTts$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyTts$1$1", f = "VoiceCatalogViewModel.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
        static final class C02981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ TtsResponse $response;
            int label;
            final /* synthetic */ VoiceCatalogViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02981(VoiceCatalogViewModel voiceCatalogViewModel, TtsResponse ttsResponse, Continuation<? super C02981> continuation) {
                super(2, continuation);
                this.this$0 = voiceCatalogViewModel;
                this.$response = ttsResponse;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02981(this.this$0, this.$response, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function3 function3 = this.this$0.playAudio;
                    byte[] bytes = this.$response.getBytes();
                    String mime = this.$response.getMime();
                    this.label = 1;
                    if (function3.invoke(bytes, mime, this) == coroutine_suspended) {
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
    }

    public final void verifyTts(VoiceModelRef ref, TtsRequest request) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(request, "request");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C18251(startProbe(ref).component1(), ref, request, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyRealtime$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyRealtime$1", f = "VoiceCatalogViewModel.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<ProbeResult> $pending;
        final /* synthetic */ VoiceModelRef $ref;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CompletableDeferred<ProbeResult> completableDeferred, VoiceModelRef voiceModelRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pending = completableDeferred;
            this.$ref = voiceModelRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceCatalogViewModel.this.new AnonymousClass1(this.$pending, this.$ref, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (BuildersKt.withContext(VoiceCatalogViewModel.this.io, new C02961(VoiceCatalogViewModel.this, this.$ref, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$pending.complete(ProbeResult.Success.INSTANCE);
                this = Unit.INSTANCE;
                return this;
            } catch (CancellationException e) {
                Job.DefaultImpls.cancel$default((Job) this.$pending, (CancellationException) null, 1, (Object) null);
                throw e;
            } catch (Exception e2) {
                this.$pending.complete(new ProbeResult.Failed(VoiceModelError.INSTANCE.from(e2)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyRealtime$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyRealtime$1$1", f = "VoiceCatalogViewModel.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
        static final class C02961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ VoiceModelRef $ref;
            int label;
            final /* synthetic */ VoiceCatalogViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02961(VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelRef voiceModelRef, Continuation<? super C02961> continuation) {
                super(2, continuation);
                this.this$0 = voiceCatalogViewModel;
                this.$ref = voiceModelRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02961(this.this$0, this.$ref, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.probe.verifyRealtimeConnection(this.$ref, this) == coroutine_suspended) {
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
    }

    public final void verifyRealtime(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(startProbe(ref).component1(), ref, null), 3, null);
    }
}
