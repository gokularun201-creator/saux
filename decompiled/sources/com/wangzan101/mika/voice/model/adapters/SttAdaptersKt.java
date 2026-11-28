package com.wangzan101.mika.voice.model.adapters;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.AsrLanguage;
import com.wangzan101.mika.voice.BailianProtocol;
import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.DoubaoCredentials;
import com.wangzan101.mika.voice.DoubaoProtocol;
import com.wangzan101.mika.voice.DoubaoSpeech;
import com.wangzan101.mika.voice.FunAsrProtocol;
import com.wangzan101.mika.voice.LiveSpeech;
import com.wangzan101.mika.voice.PcmRecorder;
import com.wangzan101.mika.voice.ProviderSpeech;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.SystemCapability;
import com.wangzan101.mika.voice.SystemSpeech;
import com.wangzan101.mika.voice.SystemSpeechSession;
import com.wangzan101.mika.voice.Transcriber;
import com.wangzan101.mika.voice.model.ResolvedAccount;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.SttBinding;
import com.wangzan101.mika.voice.model.SttProtocol;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0000\u001a\u001a\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0000\u001a\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002\u001a\u0014\u0010\u001a\u001a\u00020\u0019*\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH\u0000\u001a\u001e\u0010\u001d\u001a\u0002H\u001e\"\n\b\u0000\u0010\u001e\u0018\u0001*\u00020\u001f*\u00020\u0003H\u0082\b¢\u0006\u0002\u0010 \u001a\f\u0010!\u001a\u00020\"*\u00020\u0003H\u0002\u001a\u001e\u0010#\u001a\u00020$*\u00020\u00032\u0006\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020'H\u0000\"0\u0010\n\u001a$\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"0\u0010\f\u001a$\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"0\u0010\r\u001a$\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"0\u0010\u000e\u001a$\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"0\u0010\u000f\u001a$\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000*F\u0010\u0000\" \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00012 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001¨\u0006("}, d2 = {"SttSessionFactory", "Lkotlin/Function4;", "Landroid/content/Context;", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "", "Lcom/wangzan101/mika/voice/model/adapters/SttHooks;", "Lcom/wangzan101/mika/voice/SpeechSession;", "categorizedSession", "factory", "Lkotlin/Function0;", "defaultSystemSession", "Lcom/wangzan101/mika/voice/model/adapters/SttSessionFactory;", "defaultProviderSession", "defaultDoubaoSession", "defaultFunAsrSession", "defaultBailianSession", "languageTag", "context", "language", "asrLanguage", "Lcom/wangzan101/mika/voice/AsrLanguage;", "tag", "bailianRegion", "Lcom/wangzan101/mika/voice/BailianRegion;", "binding", "Lcom/wangzan101/mika/voice/model/SttBinding;", "sttBinding", "protocol", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "speechSpec", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "(Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;)Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "doubaoCredentials", "Lcom/wangzan101/mika/voice/DoubaoCredentials;", "legacyProvider", "Lcom/wangzan101/mika/settings/Provider;", "endpoint", "forceGemini", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SttAdaptersKt {
    private static final Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> defaultSystemSession = new Function4() { // from class: com.wangzan101.mika.voice.model.adapters.SttAdaptersKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return SttAdaptersKt.defaultSystemSession$lambda$0((Context) obj, (ResolvedVoiceModel) obj2, (String) obj3, (SttHooks) obj4);
        }
    };
    private static final Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> defaultProviderSession = new Function4() { // from class: com.wangzan101.mika.voice.model.adapters.SttAdaptersKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return SttAdaptersKt.defaultProviderSession$lambda$2((Context) obj, (ResolvedVoiceModel) obj2, (String) obj3, (SttHooks) obj4);
        }
    };
    private static final Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> defaultDoubaoSession = new Function4() { // from class: com.wangzan101.mika.voice.model.adapters.SttAdaptersKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return SttAdaptersKt.defaultDoubaoSession$lambda$4((Context) obj, (ResolvedVoiceModel) obj2, (String) obj3, (SttHooks) obj4);
        }
    };
    private static final Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> defaultFunAsrSession = new Function4() { // from class: com.wangzan101.mika.voice.model.adapters.SttAdaptersKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return SttAdaptersKt.defaultFunAsrSession$lambda$5((Context) obj, (ResolvedVoiceModel) obj2, (String) obj3, (SttHooks) obj4);
        }
    };
    private static final Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> defaultBailianSession = new Function4() { // from class: com.wangzan101.mika.voice.model.adapters.SttAdaptersKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return SttAdaptersKt.defaultBailianSession$lambda$7((Context) obj, (ResolvedVoiceModel) obj2, (String) obj3, (SttHooks) obj4);
        }
    };

    /* JADX INFO: compiled from: SttAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SttProtocol.values().length];
            try {
                iArr[SttProtocol.AndroidSystem.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SttProtocol.AudioTranscriptions.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SttProtocol.ChatInputAudio.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SttProtocol.GeminiInline.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SttProtocol.DoubaoStreaming.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SttProtocol.FunAsrStreaming.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SttProtocol.BailianStreaming.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final SpeechSession categorizedSession(Function0<? extends SpeechSession> factory) throws VoiceModelError {
        Intrinsics.checkNotNullParameter(factory, "factory");
        try {
            return new CategorizedSpeechSession(factory.invoke());
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            throw VoiceModelError.INSTANCE.from(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemSpeechSession defaultSystemSession$lambda$0(Context context, ResolvedVoiceModel resolvedVoiceModel, String tag, SttHooks hooks) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resolvedVoiceModel, "<unused var>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        SystemCapability systemCapability = hooks.getSystemCapability();
        if (systemCapability == null) {
            systemCapability = SystemSpeech.capability$default(SystemSpeech.INSTANCE, context, false, 2, null);
        }
        boolean onDevice = systemCapability.getOnDevice();
        Function0<Unit> onNoResponse = hooks.getOnNoResponse();
        Function1<String, Unit> onAnswered = hooks.getOnAnswered();
        List<String> attempts = hooks.getAttempts();
        if (attempts == null) {
            attempts = SystemSpeech.INSTANCE.attempts(SystemSpeech.INSTANCE.services(context), hooks.getRememberedService(), hooks.getCompatibility());
        }
        return new SystemSpeechSession(context, onDevice, tag, onNoResponse, onAnswered, attempts, hooks.getCompatibility(), hooks.getServiceWithoutMic());
    }

    public static final String languageTag(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return str == null ? SystemSpeech.speechTag$default(SystemSpeech.INSTANCE, AppLanguage.INSTANCE.current(context), null, 2, null) : str;
    }

    private static final AsrLanguage asrLanguage(String str) {
        return AsrLanguage.INSTANCE.of(SystemSpeech.INSTANCE.isoCode(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BailianRegion bailianRegion(SttBinding sttBinding) throws VoiceModelError.IncompleteConfig {
        BailianRegion next;
        Iterator<BailianRegion> it = BailianRegion.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals(next.name(), sttBinding.getRegion(), true));
        BailianRegion bailianRegion = next;
        if (bailianRegion != null) {
            return bailianRegion;
        }
        if (StringsKt.isBlank(sttBinding.getRegion())) {
            return BailianRegion.Beijing;
        }
        throw new VoiceModelError.IncompleteConfig("Bailian region is invalid");
    }

    public static final SttBinding sttBinding(ResolvedVoiceModel resolvedVoiceModel, SttProtocol protocol) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(resolvedVoiceModel, "<this>");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        SttBinding stt = resolvedVoiceModel.getModel().getStt();
        if (stt == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.STT, null, 2, null);
        }
        if (stt.getProtocol() == protocol) {
            return stt;
        }
        throw new VoiceModelError.Unsupported(VoiceCapability.STT, stt.getProtocol().name());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final /* synthetic */ <T extends SpeechEngineSpec> T speechSpec(ResolvedVoiceModel resolvedVoiceModel) {
        AndroidSystemSttAdapter androidSystemSttAdapter;
        SttBinding stt = resolvedVoiceModel.getModel().getStt();
        Intrinsics.checkNotNull(stt);
        int i = 2;
        int i2 = 1;
        Function4 function4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        switch (WhenMappings.$EnumSwitchMapping$0[stt.getProtocol().ordinal()]) {
            case 1:
                androidSystemSttAdapter = new AndroidSystemSttAdapter(objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
                break;
            case 2:
            case 3:
            case 4:
                SttBinding stt2 = resolvedVoiceModel.getModel().getStt();
                Intrinsics.checkNotNull(stt2);
                androidSystemSttAdapter = new ProviderSttAdapter(stt2.getProtocol(), objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
                break;
            case 5:
                androidSystemSttAdapter = new DoubaoSttAdapter(objArr6 == true ? 1 : 0, i2, objArr5 == true ? 1 : 0);
                break;
            case 6:
                androidSystemSttAdapter = new FunAsrSttAdapter(objArr8 == true ? 1 : 0, i2, objArr7 == true ? 1 : 0);
                break;
            case 7:
                androidSystemSttAdapter = new BailianSttAdapter(objArr10 == true ? 1 : 0, i2, objArr9 == true ? 1 : 0);
                break;
            default:
                SttBinding stt3 = resolvedVoiceModel.getModel().getStt();
                Intrinsics.checkNotNull(stt3);
                androidSystemSttAdapter = new VendorSttAdapter(stt3.getProtocol(), function4, i, objArr11 == true ? 1 : 0);
                break;
        }
        T t = (T) androidSystemSttAdapter.spec(resolvedVoiceModel);
        Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DoubaoCredentials doubaoCredentials(ResolvedVoiceModel resolvedVoiceModel) throws VoiceModelError.MissingCredentials {
        VoiceCredentials credentials = resolvedVoiceModel.getAccount().getCredentials();
        DoubaoCredentials doubaoCredentials = new DoubaoCredentials(credentials.getApiKey(), credentials.getAppId(), credentials.getAccessKey());
        if (doubaoCredentials.getValid()) {
            return doubaoCredentials;
        }
        throw new VoiceModelError.MissingCredentials(null, 1, null);
    }

    public static /* synthetic */ Provider legacyProvider$default(ResolvedVoiceModel resolvedVoiceModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return legacyProvider(resolvedVoiceModel, str, z);
    }

    public static final Provider legacyProvider(ResolvedVoiceModel resolvedVoiceModel, String endpoint, boolean z) throws VoiceModelError.IncompleteConfig {
        ProviderConfig.Kind kind;
        Provider provider;
        Provider provider2;
        Provider providerCopy;
        Provider provider3;
        String baseUrl;
        Intrinsics.checkNotNullParameter(resolvedVoiceModel, "<this>");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        ResolvedAccount account = resolvedVoiceModel.getAccount();
        ResolvedAccount.ExistingProvider existingProvider = account instanceof ResolvedAccount.ExistingProvider ? (ResolvedAccount.ExistingProvider) account : null;
        String str = (existingProvider == null || (provider3 = existingProvider.getProvider()) == null || (baseUrl = provider3.getBaseUrl()) == null) ? endpoint : baseUrl;
        if (StringsKt.isBlank(str)) {
            throw new VoiceModelError.IncompleteConfig("Voice account endpoint is missing");
        }
        if (z) {
            kind = ProviderConfig.Kind.Gemini;
        } else if (existingProvider == null || (provider = existingProvider.getProvider()) == null || (kind = provider.getKind()) == null) {
            kind = ProviderConfig.Kind.OpenAiCompat;
        }
        ProviderConfig.Kind kind2 = kind;
        return (existingProvider == null || (provider2 = existingProvider.getProvider()) == null || (providerCopy = provider2.copy((32015 & 1) != 0 ? provider2.id : null, (32015 & 2) != 0 ? provider2.name : null, (32015 & 4) != 0 ? provider2.kind : kind2, (32015 & 8) != 0 ? provider2.baseUrl : null, (32015 & 16) != 0 ? provider2.models : null, (32015 & 32) != 0 ? provider2.sessionHeader : null, (32015 & 64) != 0 ? provider2.verifiedModels : null, (32015 & 128) != 0 ? provider2.typedModels : null, (32015 & 256) != 0 ? provider2.signIn : null, (32015 & 512) != 0 ? provider2.savedUntested : false, (32015 & 1024) != 0 ? provider2.contextSettings : null, (32015 & 2048) != 0 ? provider2.visionOverrides : null, (32015 & 4096) != 0 ? provider2.dailyTokenBudget : null, (32015 & 8192) != 0 ? provider2.serviceTiers : null, (32015 & 16384) != 0 ? provider2.ttsModels : null)) == null) ? new Provider(resolvedVoiceModel.getService().getId(), resolvedVoiceModel.getService().getName(), kind2, str, null, null, null, null, null, false, null, null, null, null, null, 32752, null) : providerCopy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ProviderSpeech defaultProviderSession$lambda$2(Context context, ResolvedVoiceModel model, String tag, SttHooks hooks) {
        AndroidSystemSttAdapter androidSystemSttAdapter;
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        SttBinding stt = model.getModel().getStt();
        Intrinsics.checkNotNull(stt);
        int i = 2;
        int i2 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        Object[] objArr12 = 0;
        switch (WhenMappings.$EnumSwitchMapping$0[stt.getProtocol().ordinal()]) {
            case 1:
                androidSystemSttAdapter = new AndroidSystemSttAdapter(objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
                break;
            case 2:
            case 3:
            case 4:
                SttBinding stt2 = model.getModel().getStt();
                Intrinsics.checkNotNull(stt2);
                androidSystemSttAdapter = new ProviderSttAdapter(stt2.getProtocol(), objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
                break;
            case 5:
                androidSystemSttAdapter = new DoubaoSttAdapter(objArr6 == true ? 1 : 0, i2, objArr5 == true ? 1 : 0);
                break;
            case 6:
                androidSystemSttAdapter = new FunAsrSttAdapter(objArr8 == true ? 1 : 0, i2, objArr7 == true ? 1 : 0);
                break;
            case 7:
                androidSystemSttAdapter = new BailianSttAdapter(objArr10 == true ? 1 : 0, i2, objArr9 == true ? 1 : 0);
                break;
            default:
                SttBinding stt3 = model.getModel().getStt();
                Intrinsics.checkNotNull(stt3);
                androidSystemSttAdapter = new VendorSttAdapter(stt3.getProtocol(), objArr12 == true ? 1 : 0, i, objArr11 == true ? 1 : 0);
                break;
        }
        SpeechEngineSpec speechEngineSpecSpec = androidSystemSttAdapter.spec(model);
        if (speechEngineSpecSpec != null) {
            SpeechEngineSpec.Provider provider = (SpeechEngineSpec.Provider) speechEngineSpecSpec;
            ResolvedAccount account = model.getAccount();
            ResolvedAccount.ExistingProvider existingProvider = account instanceof ResolvedAccount.ExistingProvider ? (ResolvedAccount.ExistingProvider) account : null;
            Map<String, String> headers = existingProvider != null ? existingProvider.getHeaders() : null;
            if (headers == null) {
                headers = MapsKt.emptyMap();
            }
            String apiKey = model.getAccount().getCredentials().getApiKey();
            String str = StringsKt.isBlank(apiKey) ? null : apiKey;
            Transcriber transcriber = new Transcriber(ProviderStore.INSTANCE.getModelHttp(), headers);
            PcmRecorder recorder = hooks.getRecorder();
            if (recorder == null) {
                recorder = new PcmRecorder(0, false, false, 0, 0, 31, null);
            }
            return new ProviderSpeech(recorder, new SttAdaptersKt$defaultProviderSession$1$1(transcriber, provider, str, model, tag, null), null, 0L, 12, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.wangzan101.mika.voice.SpeechEngineSpec.Provider");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final DoubaoSpeech defaultDoubaoSession$lambda$4(Context context, ResolvedVoiceModel model, String str, SttHooks hooks) throws VoiceModelError.MissingCredentials {
        AndroidSystemSttAdapter androidSystemSttAdapter;
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        SttBinding stt = model.getModel().getStt();
        Intrinsics.checkNotNull(stt);
        int i = 2;
        int i2 = 1;
        Function4 function4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        switch (WhenMappings.$EnumSwitchMapping$0[stt.getProtocol().ordinal()]) {
            case 1:
                androidSystemSttAdapter = new AndroidSystemSttAdapter(objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
                break;
            case 2:
            case 3:
            case 4:
                SttBinding stt2 = model.getModel().getStt();
                Intrinsics.checkNotNull(stt2);
                androidSystemSttAdapter = new ProviderSttAdapter(stt2.getProtocol(), objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
                break;
            case 5:
                androidSystemSttAdapter = new DoubaoSttAdapter(objArr6 == true ? 1 : 0, i2, objArr5 == true ? 1 : 0);
                break;
            case 6:
                androidSystemSttAdapter = new FunAsrSttAdapter(objArr8 == true ? 1 : 0, i2, objArr7 == true ? 1 : 0);
                break;
            case 7:
                androidSystemSttAdapter = new BailianSttAdapter(objArr10 == true ? 1 : 0, i2, objArr9 == true ? 1 : 0);
                break;
            default:
                SttBinding stt3 = model.getModel().getStt();
                Intrinsics.checkNotNull(stt3);
                androidSystemSttAdapter = new VendorSttAdapter(stt3.getProtocol(), function4, i, objArr11 == true ? 1 : 0);
                break;
        }
        SpeechEngineSpec speechEngineSpecSpec = androidSystemSttAdapter.spec(model);
        if (speechEngineSpecSpec != null) {
            SpeechEngineSpec.Doubao doubao = (SpeechEngineSpec.Doubao) speechEngineSpecSpec;
            DoubaoCredentials doubaoCredentials = doubaoCredentials(model);
            SttBinding stt4 = model.getModel().getStt();
            Intrinsics.checkNotNull(stt4);
            String endpoint = stt4.getEndpoint();
            if (StringsKt.isBlank(endpoint)) {
                endpoint = DoubaoProtocol.ENDPOINT;
            }
            String str2 = endpoint;
            PcmRecorder recorder = hooks.getRecorder();
            if (recorder == null) {
                recorder = new PcmRecorder(0, true, false, 0, 0, 29, null);
            }
            return new DoubaoSpeech(recorder, new SttAdaptersKt$defaultDoubaoSession$1$1(str2, doubaoCredentials, doubao, null), null, 0L, 0L, 28, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.wangzan101.mika.voice.SpeechEngineSpec.Doubao");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final LiveSpeech defaultFunAsrSession$lambda$5(Context context, ResolvedVoiceModel model, String tag, SttHooks hooks) {
        AndroidSystemSttAdapter androidSystemSttAdapter;
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        SttBinding stt = model.getModel().getStt();
        Intrinsics.checkNotNull(stt);
        int i = 2;
        int i2 = 1;
        Function4 function4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        switch (WhenMappings.$EnumSwitchMapping$0[stt.getProtocol().ordinal()]) {
            case 1:
                androidSystemSttAdapter = new AndroidSystemSttAdapter(objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
                break;
            case 2:
            case 3:
            case 4:
                SttBinding stt2 = model.getModel().getStt();
                Intrinsics.checkNotNull(stt2);
                androidSystemSttAdapter = new ProviderSttAdapter(stt2.getProtocol(), objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
                break;
            case 5:
                androidSystemSttAdapter = new DoubaoSttAdapter(objArr6 == true ? 1 : 0, i2, objArr5 == true ? 1 : 0);
                break;
            case 6:
                androidSystemSttAdapter = new FunAsrSttAdapter(objArr8 == true ? 1 : 0, i2, objArr7 == true ? 1 : 0);
                break;
            case 7:
                androidSystemSttAdapter = new BailianSttAdapter(objArr10 == true ? 1 : 0, i2, objArr9 == true ? 1 : 0);
                break;
            default:
                SttBinding stt3 = model.getModel().getStt();
                Intrinsics.checkNotNull(stt3);
                androidSystemSttAdapter = new VendorSttAdapter(stt3.getProtocol(), function4, i, objArr11 == true ? 1 : 0);
                break;
        }
        SpeechEngineSpec speechEngineSpecSpec = androidSystemSttAdapter.spec(model);
        if (speechEngineSpecSpec != null) {
            SpeechEngineSpec.FunAsr funAsr = (SpeechEngineSpec.FunAsr) speechEngineSpecSpec;
            PcmRecorder recorder = hooks.getRecorder();
            if (recorder == null) {
                recorder = new PcmRecorder(0, true, true, 0, 0, 25, null);
            }
            return new LiveSpeech(recorder, new FunAsrProtocol(asrLanguage(tag)), new SttAdaptersKt$defaultFunAsrSession$1$1(funAsr, null), null, 0L, 0L, 0, 120, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.wangzan101.mika.voice.SpeechEngineSpec.FunAsr");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final LiveSpeech defaultBailianSession$lambda$7(Context context, ResolvedVoiceModel model, String tag, SttHooks hooks) {
        AndroidSystemSttAdapter androidSystemSttAdapter;
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        SttBinding stt = model.getModel().getStt();
        Intrinsics.checkNotNull(stt);
        int i = 2;
        int i2 = 1;
        Function4 function4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        switch (WhenMappings.$EnumSwitchMapping$0[stt.getProtocol().ordinal()]) {
            case 1:
                androidSystemSttAdapter = new AndroidSystemSttAdapter(objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
                break;
            case 2:
            case 3:
            case 4:
                SttBinding stt2 = model.getModel().getStt();
                Intrinsics.checkNotNull(stt2);
                androidSystemSttAdapter = new ProviderSttAdapter(stt2.getProtocol(), objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
                break;
            case 5:
                androidSystemSttAdapter = new DoubaoSttAdapter(objArr6 == true ? 1 : 0, i2, objArr5 == true ? 1 : 0);
                break;
            case 6:
                androidSystemSttAdapter = new FunAsrSttAdapter(objArr8 == true ? 1 : 0, i2, objArr7 == true ? 1 : 0);
                break;
            case 7:
                androidSystemSttAdapter = new BailianSttAdapter(objArr10 == true ? 1 : 0, i2, objArr9 == true ? 1 : 0);
                break;
            default:
                SttBinding stt3 = model.getModel().getStt();
                Intrinsics.checkNotNull(stt3);
                androidSystemSttAdapter = new VendorSttAdapter(stt3.getProtocol(), function4, i, objArr11 == true ? 1 : 0);
                break;
        }
        SpeechEngineSpec speechEngineSpecSpec = androidSystemSttAdapter.spec(model);
        if (speechEngineSpecSpec != null) {
            SpeechEngineSpec.Bailian bailian = (SpeechEngineSpec.Bailian) speechEngineSpecSpec;
            String apiKey = model.getAccount().getCredentials().getApiKey();
            SttBinding stt4 = model.getModel().getStt();
            Intrinsics.checkNotNull(stt4);
            String endpoint = stt4.getEndpoint();
            if (StringsKt.isBlank(endpoint)) {
                endpoint = bailian.getRegion().endpoint(bailian.getWorkspace());
            }
            String str = endpoint;
            PcmRecorder recorder = hooks.getRecorder();
            if (recorder == null) {
                recorder = new PcmRecorder(0, true, true, 0, 0, 25, null);
            }
            return new LiveSpeech(recorder, new BailianProtocol(model.getModel().getId(), asrLanguage(tag)), new SttAdaptersKt$defaultBailianSession$1$1(str, apiKey, null), null, 0L, 0L, 0, 120, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.wangzan101.mika.voice.SpeechEngineSpec.Bailian");
    }
}
