package com.wangzan101.mika.voice.model.adapters;

import android.content.Context;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.PcmRecorder;
import com.wangzan101.mika.voice.ProviderSpeech;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.SttBinding;
import com.wangzan101.mika.voice.model.SttProtocol;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.vendors.UtteranceRecognizer;
import com.wangzan101.mika.voice.vendors.VendorStt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VendorAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012.\b\u0002\u0010\u0004\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J*\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0019R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR4\u0010\u0004\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/VendorSttAdapter;", "Lcom/wangzan101/mika/voice/model/adapters/SttAdapter;", "protocol", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "sessionFactory", "Lkotlin/Function4;", "Landroid/content/Context;", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "", "Lcom/wangzan101/mika/voice/model/adapters/SttHooks;", "Lcom/wangzan101/mika/voice/SpeechSession;", "Lcom/wangzan101/mika/voice/model/adapters/SttSessionFactory;", "<init>", "(Lcom/wangzan101/mika/voice/model/SttProtocol;Lkotlin/jvm/functions/Function4;)V", "getProtocol", "()Lcom/wangzan101/mika/voice/model/SttProtocol;", "spec", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", ProviderStore.USE_MODEL, RootControl.KEY_START, "context", "language", "hooks", "recognizer", "Lcom/wangzan101/mika/voice/vendors/UtteranceRecognizer;", "recognizer$app_release", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VendorSttAdapter implements SttAdapter {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<SttProtocol> PROTOCOLS = SetsKt.setOf((Object[]) new SttProtocol[]{SttProtocol.ElevenLabsUpload, SttProtocol.DeepgramUpload, SttProtocol.AzureShortAudio, SttProtocol.TencentSentence, SttProtocol.XfyunDictation});
    private final SttProtocol protocol;
    private final Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> sessionFactory;

    /* JADX INFO: compiled from: VendorAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SttProtocol.values().length];
            try {
                iArr[SttProtocol.ElevenLabsUpload.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SttProtocol.DeepgramUpload.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SttProtocol.AzureShortAudio.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SttProtocol.TencentSentence.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SttProtocol.XfyunDictation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VendorSttAdapter(SttProtocol protocol, Function4<? super Context, ? super ResolvedVoiceModel, ? super String, ? super SttHooks, ? extends SpeechSession> function4) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.protocol = protocol;
        this.sessionFactory = function4;
        if (!PROTOCOLS.contains(getProtocol())) {
            throw new IllegalArgumentException("Not a vendor STT protocol".toString());
        }
    }

    public /* synthetic */ VendorSttAdapter(SttProtocol sttProtocol, Function4 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sttProtocol, (i & 2) != 0 ? null : function4);
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SttProtocol getProtocol() {
        return this.protocol;
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SpeechEngineSpec spec(ResolvedVoiceModel model) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(model, "model");
        SttAdaptersKt.sttBinding(model, getProtocol());
        return new SpeechEngineSpec.Vendor(model.getModel().getId());
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SpeechSession start(final Context context, final ResolvedVoiceModel model, String language, final SttHooks hooks) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        spec(model);
        final String strLanguageTag = SttAdaptersKt.languageTag(context, language);
        return SttAdaptersKt.categorizedSession(new Function0() { // from class: com.wangzan101.mika.voice.model.adapters.VendorSttAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VendorSttAdapter.start$lambda$2(this.f$0, context, model, strLanguageTag, hooks);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechSession start$lambda$2(VendorSttAdapter vendorSttAdapter, Context context, ResolvedVoiceModel resolvedVoiceModel, String str, SttHooks sttHooks) throws VoiceModelError.MissingCredentials, VoiceModelError.Unsupported {
        SpeechSession speechSessionInvoke;
        Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> function4 = vendorSttAdapter.sessionFactory;
        if (function4 != null && (speechSessionInvoke = function4.invoke(context, resolvedVoiceModel, str, sttHooks)) != null) {
            return speechSessionInvoke;
        }
        UtteranceRecognizer utteranceRecognizerRecognizer$app_release = vendorSttAdapter.recognizer$app_release(resolvedVoiceModel);
        PcmRecorder recorder = sttHooks.getRecorder();
        if (recorder == null) {
            recorder = new PcmRecorder(0, false, false, 0, 0, 31, null);
        }
        return new ProviderSpeech(recorder, new VendorSttAdapter$start$1$1$1(utteranceRecognizerRecognizer$app_release, str, null), null, 0L, 12, null);
    }

    public final UtteranceRecognizer recognizer$app_release(ResolvedVoiceModel model) throws VoiceModelError.MissingCredentials, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(model, "model");
        SttBinding sttBinding = SttAdaptersKt.sttBinding(model, getProtocol());
        VoiceCredentials credentials = model.getAccount().getCredentials();
        int i = WhenMappings.$EnumSwitchMapping$0[getProtocol().ordinal()];
        if (i == 1) {
            VendorStt vendorStt = VendorStt.INSTANCE;
            String apiKey = credentials.getApiKey();
            if (StringsKt.isBlank(apiKey)) {
                throw new VoiceModelError.MissingCredentials(null, 1, null);
            }
            return vendorStt.elevenLabs(apiKey, model.getModel().getId());
        }
        if (i == 2) {
            VendorStt vendorStt2 = VendorStt.INSTANCE;
            String apiKey2 = credentials.getApiKey();
            if (StringsKt.isBlank(apiKey2)) {
                throw new VoiceModelError.MissingCredentials(null, 1, null);
            }
            return vendorStt2.deepgram(apiKey2, model.getModel().getId());
        }
        if (i == 3) {
            VendorStt vendorStt3 = VendorStt.INSTANCE;
            String apiKey3 = credentials.getApiKey();
            if (StringsKt.isBlank(apiKey3)) {
                throw new VoiceModelError.MissingCredentials(null, 1, null);
            }
            return vendorStt3.azure(apiKey3, VendorAdaptersKt.needRegion(sttBinding.getRegion()));
        }
        if (i == 4) {
            VendorStt vendorStt4 = VendorStt.INSTANCE;
            String appId = credentials.getAppId();
            if (StringsKt.isBlank(appId)) {
                throw new VoiceModelError.MissingCredentials(null, 1, null);
            }
            String str = appId;
            String apiKey4 = credentials.getApiKey();
            if (StringsKt.isBlank(apiKey4)) {
                throw new VoiceModelError.MissingCredentials(null, 1, null);
            }
            return vendorStt4.tencent(str, apiKey4, model.getModel().getId());
        }
        if (i != 5) {
            throw new VoiceModelError.Unsupported(VoiceCapability.STT, getProtocol().name());
        }
        VendorStt vendorStt5 = VendorStt.INSTANCE;
        String appId2 = credentials.getAppId();
        if (StringsKt.isBlank(appId2)) {
            throw new VoiceModelError.MissingCredentials(null, 1, null);
        }
        String str2 = appId2;
        String apiKey5 = credentials.getApiKey();
        if (StringsKt.isBlank(apiKey5)) {
            throw new VoiceModelError.MissingCredentials(null, 1, null);
        }
        String str3 = apiKey5;
        String accessKey = credentials.getAccessKey();
        if (StringsKt.isBlank(accessKey)) {
            throw new VoiceModelError.MissingCredentials(null, 1, null);
        }
        return vendorStt5.xfyun(str2, str3, accessKey);
    }

    /* JADX INFO: compiled from: VendorAdapters.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/VendorSttAdapter$Companion;", "", "<init>", "()V", "PROTOCOLS", "", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "getPROTOCOLS", "()Ljava/util/Set;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<SttProtocol> getPROTOCOLS() {
            return VendorSttAdapter.PROTOCOLS;
        }
    }
}
