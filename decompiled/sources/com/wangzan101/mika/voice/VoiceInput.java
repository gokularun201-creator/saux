package com.wangzan101.mika.voice;

import android.content.Context;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.SttSelection;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.adapters.SttHooks;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: VoiceInput.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0012\u0010\u001f\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n \u0015*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/voice/VoiceInput;", "Lcom/wangzan101/mika/voice/VoiceSource;", "context", "Landroid/content/Context;", "settings", "Lcom/wangzan101/mika/voice/SpeechSettings;", "providers", "Lcom/wangzan101/mika/settings/ProviderStore;", "transcriber", "Lkotlin/Function1;", "Lcom/wangzan101/mika/settings/Provider;", "Lcom/wangzan101/mika/voice/Transcriber;", "voiceModels", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "systemCapability", "Lkotlin/Function0;", "Lcom/wangzan101/mika/voice/SystemCapability;", "systemCompatibility", "", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/voice/SpeechSettings;Lcom/wangzan101/mika/settings/ProviderStore;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "kotlin.jvm.PlatformType", "spec", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "legacySpec", "migratedSpec", RootControl.KEY_START, "Lcom/wangzan101/mika/voice/SpeechSession;", "language", "", "startMigrated", "startLegacy", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceInput implements VoiceSource {
    public static final int $stable = 8;
    private final Context context;
    private final ProviderStore providers;
    private final SpeechSettings settings;
    private final Function0<SystemCapability> systemCapability;
    private final Function0<Boolean> systemCompatibility;
    private final Function1<Provider, Transcriber> transcriber;
    private final VoiceModelEnvironment voiceModels;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceInput(Context context, SpeechSettings settings, ProviderStore providers, Function1<? super Provider, Transcriber> transcriber, VoiceModelEnvironment voiceModels, Function0<SystemCapability> systemCapability, Function0<Boolean> systemCompatibility) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(transcriber, "transcriber");
        Intrinsics.checkNotNullParameter(voiceModels, "voiceModels");
        Intrinsics.checkNotNullParameter(systemCapability, "systemCapability");
        Intrinsics.checkNotNullParameter(systemCompatibility, "systemCompatibility");
        this.settings = settings;
        this.providers = providers;
        this.transcriber = transcriber;
        this.voiceModels = voiceModels;
        this.systemCapability = systemCapability;
        this.systemCompatibility = systemCompatibility;
        this.context = context.getApplicationContext();
    }

    public /* synthetic */ VoiceInput(final Context context, final SpeechSettings speechSettings, final ProviderStore providerStore, Function1 function1, VoiceModelEnvironment voiceModelEnvironment, Function0 function0, Function0 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, speechSettings, providerStore, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.VoiceInput$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceInput._init_$lambda$0(providerStore, (Provider) obj);
            }
        } : function1, (i & 16) != 0 ? VoiceModelEnvironment.INSTANCE.get(context) : voiceModelEnvironment, (i & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.VoiceInput$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceInput._init_$lambda$1(context, speechSettings);
            }
        } : function0, (i & 64) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.VoiceInput$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VoiceInput._init_$lambda$2());
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Transcriber _init_$lambda$0(ProviderStore providerStore, Provider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return new Transcriber(ProviderStore.INSTANCE.getModelHttp(), ProviderModelFactoryKt.clientHeaders(providerStore, p));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemCapability _init_$lambda$1(Context context, SpeechSettings speechSettings) {
        return SystemSpeech.INSTANCE.capability(context, speechSettings.getSystemSilent().getValue().booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2() {
        return SystemSpeech.serviceCompatibility$default(SystemSpeech.INSTANCE, null, null, 0, 7, null);
    }

    @Override // com.wangzan101.mika.voice.VoiceSource
    public SpeechEngineSpec spec() {
        if (!this.voiceModels.getStt().getMigrated()) {
            return legacySpec();
        }
        try {
            return migratedSpec();
        } catch (VoiceModelError unused) {
            return new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.ProviderGone);
        }
    }

    private final SpeechEngineSpec legacySpec() {
        return SpeechResolver.INSTANCE.resolve(this.settings.getChoice().getValue(), this.systemCapability.invoke(), this.providers.getProviders().getValue());
    }

    private final SpeechEngineSpec migratedSpec() throws VoiceModelError.IncompleteConfig {
        if (this.voiceModels.getStt().getCatalog$app_release().getState().getValue().getError() != null) {
            throw new VoiceModelError.IncompleteConfig("Voice catalog is not readable");
        }
        SttSelection sttSelectionCurrent = this.voiceModels.getStt().current();
        if (Intrinsics.areEqual(sttSelectionCurrent, SttSelection.Auto.INSTANCE)) {
            return SpeechResolver.INSTANCE.resolve(SpeechChoice.Auto.INSTANCE, this.systemCapability.invoke(), CollectionsKt.emptyList());
        }
        if (Intrinsics.areEqual(sttSelectionCurrent, SttSelection.Off.INSTANCE)) {
            return new SpeechEngineSpec.Unavailable(SpeechEngineSpec.Why.Off);
        }
        if (!(sttSelectionCurrent instanceof SttSelection.Model)) {
            throw new NoWhenBranchMatchedException();
        }
        SttSelection.Model model = (SttSelection.Model) sttSelectionCurrent;
        if (Intrinsics.areEqual(model.getRef(), SttSelectionController.INSTANCE.getSYSTEM_STT_REF())) {
            return SpeechResolver.INSTANCE.resolve(SpeechChoice.System.INSTANCE, this.systemCapability.invoke(), CollectionsKt.emptyList());
        }
        return this.voiceModels.getStt().spec(model.getRef());
    }

    @Override // com.wangzan101.mika.voice.VoiceSource
    public SpeechSession start(String language) {
        return this.voiceModels.getStt().getMigrated() ? startMigrated(language) : startLegacy(language);
    }

    private final SpeechSession startMigrated(String language) {
        String strSpeechTag$default;
        VoiceModelRef ref;
        SttHooks sttHooks;
        try {
            SpeechEngineSpec speechEngineSpecMigratedSpec = migratedSpec();
            if (speechEngineSpecMigratedSpec instanceof SpeechEngineSpec.Unavailable) {
                return new FailedSession(new SpeechFailure.Unavailable(((SpeechEngineSpec.Unavailable) speechEngineSpecMigratedSpec).getWhy()));
            }
            if (this.context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                return new FailedSession(SpeechFailure.NoPermission.INSTANCE);
            }
            if (language == null) {
                SystemSpeech systemSpeech = SystemSpeech.INSTANCE;
                AppLanguage.Companion companion = AppLanguage.INSTANCE;
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                strSpeechTag$default = SystemSpeech.speechTag$default(systemSpeech, companion.current(context), null, 2, null);
            } else {
                strSpeechTag$default = language;
            }
            SttSelection sttSelectionCurrent = this.voiceModels.getStt().current();
            if (Intrinsics.areEqual(sttSelectionCurrent, SttSelection.Auto.INSTANCE)) {
                ref = SttSelectionController.INSTANCE.getSYSTEM_STT_REF();
            } else {
                if (Intrinsics.areEqual(sttSelectionCurrent, SttSelection.Off.INSTANCE)) {
                    return new FailedSession(new SpeechFailure.Unavailable(SpeechEngineSpec.Why.Off));
                }
                if (!(sttSelectionCurrent instanceof SttSelection.Model)) {
                    throw new NoWhenBranchMatchedException();
                }
                ref = ((SttSelection.Model) sttSelectionCurrent).getRef();
            }
            if (Intrinsics.areEqual(ref, SttSelectionController.INSTANCE.getSYSTEM_STT_REF())) {
                sttHooks = new SttHooks(new VoiceInput$startMigrated$hooks$1(this.settings), new VoiceInput$startMigrated$hooks$2(this.settings), this.systemCapability.invoke(), this.settings.getSystemService(), null, this.systemCompatibility.invoke().booleanValue(), new Function2() { // from class: com.wangzan101.mika.voice.VoiceInput$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VoiceInput.startMigrated$lambda$3(this.f$0, (String) obj, ((Boolean) obj2).booleanValue());
                    }
                }, null, 144, null);
            } else {
                sttHooks = new SttHooks(null, null, null, null, null, false, null, null, 255, null);
            }
            try {
                SttSelectionController stt = this.voiceModels.getStt();
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                return stt.start(context2, ref, strSpeechTag$default, sttHooks);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                return new FailedSession(new SpeechFailure.Provider(VoiceModelError.INSTANCE.from(e2)));
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            return new FailedSession(new SpeechFailure.Provider(VoiceModelError.INSTANCE.from(e4)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechServiceTarget startMigrated$lambda$3(VoiceInput voiceInput, String str, boolean z) {
        SpeechServiceMic speechServiceMic = SpeechServiceMic.INSTANCE;
        Context context = voiceInput.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return speechServiceMic.missing(context, str, z);
    }

    private final SpeechSession startLegacy(String language) {
        String strSpeechTag$default;
        SpeechEngineSpec speechEngineSpecLegacySpec = legacySpec();
        boolean z = speechEngineSpecLegacySpec instanceof SpeechEngineSpec.Unavailable;
        if (z) {
            return new FailedSession(new SpeechFailure.Unavailable(((SpeechEngineSpec.Unavailable) speechEngineSpecLegacySpec).getWhy()));
        }
        if (this.context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            return new FailedSession(SpeechFailure.NoPermission.INSTANCE);
        }
        if (language == null) {
            SystemSpeech systemSpeech = SystemSpeech.INSTANCE;
            AppLanguage.Companion companion = AppLanguage.INSTANCE;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            strSpeechTag$default = SystemSpeech.speechTag$default(systemSpeech, companion.current(context), null, 2, null);
        } else {
            strSpeechTag$default = language;
        }
        if (speechEngineSpecLegacySpec instanceof SpeechEngineSpec.Doubao) {
            DoubaoCredentials doubaoCredentialsDoubaoCredentials$app_release = this.settings.doubaoCredentials$app_release();
            if (doubaoCredentialsDoubaoCredentials$app_release == null) {
                return new FailedSession(new SpeechFailure.Unavailable(SpeechEngineSpec.Why.DoubaoNotConfigured));
            }
            return new DoubaoSpeech(new PcmRecorder(0, true, false, 0, 0, 29, null), new AnonymousClass1(doubaoCredentialsDoubaoCredentials$app_release, speechEngineSpecLegacySpec, null), null, 0L, 0L, 28, null);
        }
        if (speechEngineSpecLegacySpec instanceof SpeechEngineSpec.FunAsr) {
            return new LiveSpeech(new PcmRecorder(0, true, true, 0, 0, 25, null), new FunAsrProtocol(((SpeechEngineSpec.FunAsr) speechEngineSpecLegacySpec).getLanguage()), new AnonymousClass2(speechEngineSpecLegacySpec, null), null, 0L, 0L, 0, 120, null);
        }
        if (speechEngineSpecLegacySpec instanceof SpeechEngineSpec.Bailian) {
            SpeechEngineSpec.Bailian bailian = (SpeechEngineSpec.Bailian) speechEngineSpecLegacySpec;
            String strBailianKey$app_release = this.settings.bailianKey$app_release(bailian.getRegion());
            if (strBailianKey$app_release == null) {
                return new FailedSession(new SpeechFailure.Unavailable(SpeechEngineSpec.Why.BailianNotConfigured));
            }
            return new LiveSpeech(new PcmRecorder(0, true, true, 0, 0, 25, null), new BailianProtocol(bailian.getModel(), bailian.getLanguage()), new AnonymousClass3(speechEngineSpecLegacySpec, strBailianKey$app_release, null), null, 0L, 0L, 0, 120, null);
        }
        if (speechEngineSpecLegacySpec instanceof SpeechEngineSpec.System) {
            boolean zServiceCompatibility$default = SystemSpeech.serviceCompatibility$default(SystemSpeech.INSTANCE, null, null, 0, 7, null);
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            boolean onDevice = ((SpeechEngineSpec.System) speechEngineSpecLegacySpec).getOnDevice();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.settings);
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.settings);
            SystemSpeech systemSpeech2 = SystemSpeech.INSTANCE;
            SystemSpeech systemSpeech3 = SystemSpeech.INSTANCE;
            Context context3 = this.context;
            Intrinsics.checkNotNullExpressionValue(context3, "context");
            return new SystemSpeechSession(context2, onDevice, strSpeechTag$default, anonymousClass4, anonymousClass5, systemSpeech2.attempts(systemSpeech3.services(context3), this.settings.getSystemService(), zServiceCompatibility$default), zServiceCompatibility$default, new Function2() { // from class: com.wangzan101.mika.voice.VoiceInput$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceInput.startLegacy$lambda$4(this.f$0, (String) obj, ((Boolean) obj2).booleanValue());
                }
            });
        }
        if (speechEngineSpecLegacySpec instanceof SpeechEngineSpec.Provider) {
            return new ProviderSpeech(new PcmRecorder(0, false, false, 0, 0, 31, null), new AnonymousClass7(speechEngineSpecLegacySpec, SystemSpeech.INSTANCE.isoCode(strSpeechTag$default), null), null, 0L, 12, null);
        }
        if (z) {
            return new FailedSession(new SpeechFailure.Unavailable(((SpeechEngineSpec.Unavailable) speechEngineSpecLegacySpec).getWhy()));
        }
        if (speechEngineSpecLegacySpec instanceof SpeechEngineSpec.Vendor) {
            return new FailedSession(new SpeechFailure.Unavailable(SpeechEngineSpec.Why.SystemGone));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoiceInput$startLegacy$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceInput.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/DoubaoSocket;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoiceInput$startLegacy$1", f = "VoiceInput.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super DoubaoSocket>, Object> {
        final /* synthetic */ DoubaoCredentials $credentials;
        final /* synthetic */ SpeechEngineSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DoubaoCredentials doubaoCredentials, SpeechEngineSpec speechEngineSpec, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$credentials = doubaoCredentials;
            this.$spec = speechEngineSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$credentials, this.$spec, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super DoubaoSocket> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = new DoubaoTransport(null, null, 3, null).connect(this.$credentials, ((SpeechEngineSpec.Doubao) this.$spec).getResourceId(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoiceInput$startLegacy$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceInput.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/LiveAsrSocket;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoiceInput$startLegacy$2", f = "VoiceInput.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super LiveAsrSocket>, Object> {
        final /* synthetic */ SpeechEngineSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(SpeechEngineSpec speechEngineSpec, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$spec = speechEngineSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$spec, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super LiveAsrSocket> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = LiveAsrTransport.connect$default(new LiveAsrTransport(null, 1, null), ((SpeechEngineSpec.FunAsr) this.$spec).getUrl(), null, this, 2, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoiceInput$startLegacy$3, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceInput.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/LiveAsrSocket;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoiceInput$startLegacy$3", f = "VoiceInput.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super LiveAsrSocket>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ SpeechEngineSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(SpeechEngineSpec speechEngineSpec, String str, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$spec = speechEngineSpec;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$spec, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super LiveAsrSocket> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LiveAsrTransport liveAsrTransport = new LiveAsrTransport(null, 1, null);
                String strEndpoint = ((SpeechEngineSpec.Bailian) this.$spec).getRegion().endpoint(((SpeechEngineSpec.Bailian) this.$spec).getWorkspace());
                String str = this.$key;
                this.label = 1;
                obj = liveAsrTransport.connect(strEndpoint, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + str)), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoiceInput$startLegacy$4, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass4(Object obj) {
            super(0, obj, SpeechSettings.class, "noteSystemSilent", "noteSystemSilent()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((SpeechSettings) this.receiver).noteSystemSilent();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoiceInput$startLegacy$5, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<String, Unit> {
        AnonymousClass5(Object obj) {
            super(1, obj, SpeechSettings.class, "noteSystemAnswered", "noteSystemAnswered(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str) {
            ((SpeechSettings) this.receiver).noteSystemAnswered(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechServiceTarget startLegacy$lambda$4(VoiceInput voiceInput, String str, boolean z) {
        SpeechServiceMic speechServiceMic = SpeechServiceMic.INSTANCE;
        Context context = voiceInput.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return speechServiceMic.missing(context, str, z);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoiceInput$startLegacy$7, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "wav", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoiceInput$startLegacy$7", f = "VoiceInput.kt", i = {}, l = {TarConstants.PREFIXLEN}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<byte[], Continuation<? super String>, Object> {
        final /* synthetic */ String $iso;
        final /* synthetic */ SpeechEngineSpec $spec;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(SpeechEngineSpec speechEngineSpec, String str, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$spec = speechEngineSpec;
            this.$iso = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass7 anonymousClass7 = VoiceInput.this.new AnonymousClass7(this.$spec, this.$iso, continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(byte[] bArr, Continuation<? super String> continuation) {
            return ((AnonymousClass7) create(bArr, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ModelError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            byte[] bArr = (byte[]) this.L$0;
            Provider provider = VoiceInput.this.providers.provider(((SpeechEngineSpec.Provider) this.$spec).getProvider().getId());
            if (provider != null) {
                this.label = 1;
                Object objTranscribe = ((Transcriber) VoiceInput.this.transcriber.invoke(provider)).transcribe(provider, ProviderKeysKt.providerKey(VoiceInput.this.providers, provider.getId()), ((SpeechEngineSpec.Provider) this.$spec).getModel(), ((SpeechEngineSpec.Provider) this.$spec).getMethod(), bArr, this.$iso, (192 & 64) != 0 ? "audio/wav" : null, (192 & 128) != 0 ? "audio.wav" : null, this);
                return objTranscribe == coroutine_suspended ? coroutine_suspended : objTranscribe;
            }
            throw new ModelError.BadResponse(UiTextKt.tr(R.string.voice_unavailable_provider_gone, new Object[0]), null, 2, null);
        }
    }
}
