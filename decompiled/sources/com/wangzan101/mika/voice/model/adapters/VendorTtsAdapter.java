package com.wangzan101.mika.voice.model.adapters;

import android.content.Context;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCredentials;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.vendors.PieceSynthesizer;
import com.wangzan101.mika.voice.vendors.VendorTts;
import com.wangzan101.mika.voice.vendors.VendorTtsModel;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VendorAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/VendorTtsAdapter;", "Lcom/wangzan101/mika/voice/model/adapters/TtsAdapter;", "protocol", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "<init>", "(Lcom/wangzan101/mika/voice/model/TtsProtocol;)V", "getProtocol", "()Lcom/wangzan101/mika/voice/model/TtsProtocol;", "create", "Lcom/wangzan101/mika/core/model/TtsModel;", "context", "Landroid/content/Context;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VendorTtsAdapter implements TtsAdapter {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<TtsProtocol> PROTOCOLS = SetsKt.setOf((Object[]) new TtsProtocol[]{TtsProtocol.VolcSpeech, TtsProtocol.BailianQwenTts, TtsProtocol.MiniMaxT2a, TtsProtocol.ElevenLabsSpeech, TtsProtocol.DeepgramSpeak, TtsProtocol.AzureSpeech, TtsProtocol.TencentVoice, TtsProtocol.XfyunSynthesis});
    private final TtsProtocol protocol;

    /* JADX INFO: compiled from: VendorAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TtsProtocol.values().length];
            try {
                iArr[TtsProtocol.VolcSpeech.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TtsProtocol.BailianQwenTts.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TtsProtocol.MiniMaxT2a.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TtsProtocol.ElevenLabsSpeech.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TtsProtocol.DeepgramSpeak.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TtsProtocol.AzureSpeech.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TtsProtocol.TencentVoice.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TtsProtocol.XfyunSynthesis.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VendorTtsAdapter(TtsProtocol protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.protocol = protocol;
        if (!PROTOCOLS.contains(getProtocol())) {
            throw new IllegalArgumentException("Not a vendor TTS protocol".toString());
        }
    }

    @Override // com.wangzan101.mika.voice.model.adapters.TtsAdapter
    public TtsProtocol getProtocol() {
        return this.protocol;
    }

    @Override // com.wangzan101.mika.voice.model.adapters.TtsAdapter
    public TtsModel create(Context context, ResolvedVoiceModel model, TtsCapabilities capabilities) throws VoiceModelError.MissingCredentials, VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        TtsBinding ttsBinding = TtsAdaptersKt.ttsBinding(model, getProtocol());
        VoiceCredentials credentials = model.getAccount().getCredentials();
        String id = model.getModel().getId();
        switch (WhenMappings.$EnumSwitchMapping$0[getProtocol().ordinal()]) {
            case 1:
                if (!credentials.getConfigured()) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                VendorTts vendorTts = VendorTts.INSTANCE;
                String endpoint = ttsBinding.getEndpoint();
                String region = ttsBinding.getRegion();
                if (StringsKt.isBlank(region)) {
                    region = id;
                }
                pair = TuplesKt.to(300, vendorTts.volc(endpoint, region, credentials.getApiKey(), credentials.getAppId(), credentials.getAccessKey()));
                break;
                break;
            case 2:
                VendorTts vendorTts2 = VendorTts.INSTANCE;
                String endpoint2 = ttsBinding.getEndpoint();
                String apiKey = credentials.getApiKey();
                if (StringsKt.isBlank(apiKey)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                pair = TuplesKt.to(500, vendorTts2.qwen(endpoint2, id, apiKey));
                break;
            case 3:
                VendorTts vendorTts3 = VendorTts.INSTANCE;
                String endpoint3 = ttsBinding.getEndpoint();
                String apiKey2 = credentials.getApiKey();
                if (StringsKt.isBlank(apiKey2)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                pair = TuplesKt.to(1000, vendorTts3.miniMax(endpoint3, id, apiKey2));
                break;
            case 4:
                VendorTts vendorTts4 = VendorTts.INSTANCE;
                String apiKey3 = credentials.getApiKey();
                if (StringsKt.isBlank(apiKey3)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                pair = TuplesKt.to(1500, vendorTts4.elevenLabs(id, apiKey3));
                break;
            case 5:
                VendorTts vendorTts5 = VendorTts.INSTANCE;
                String apiKey4 = credentials.getApiKey();
                if (StringsKt.isBlank(apiKey4)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                pair = TuplesKt.to(1500, vendorTts5.deepgram(apiKey4));
                break;
            case 6:
                VendorTts vendorTts6 = VendorTts.INSTANCE;
                String strNeedRegion = VendorAdaptersKt.needRegion(ttsBinding.getRegion());
                String apiKey5 = credentials.getApiKey();
                if (StringsKt.isBlank(apiKey5)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                pair = TuplesKt.to(1000, vendorTts6.azure(strNeedRegion, apiKey5));
                break;
            case 7:
                Integer numValueOf = Integer.valueOf(DrawerStylesKt.MENU_OUT_MS);
                VendorTts vendorTts7 = VendorTts.INSTANCE;
                String appId = credentials.getAppId();
                if (StringsKt.isBlank(appId)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                String str = appId;
                String apiKey6 = credentials.getApiKey();
                if (StringsKt.isBlank(apiKey6)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                pair = TuplesKt.to(numValueOf, vendorTts7.tencent(str, apiKey6));
                break;
                break;
            case 8:
                VendorTts vendorTts8 = VendorTts.INSTANCE;
                String appId2 = credentials.getAppId();
                if (StringsKt.isBlank(appId2)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                String str2 = appId2;
                String apiKey7 = credentials.getApiKey();
                if (StringsKt.isBlank(apiKey7)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                String str3 = apiKey7;
                String accessKey = credentials.getAccessKey();
                if (StringsKt.isBlank(accessKey)) {
                    throw new VoiceModelError.MissingCredentials(null, 1, null);
                }
                pair = TuplesKt.to(600, vendorTts8.xfyun(str2, str3, accessKey));
                break;
                break;
            default:
                throw new VoiceModelError.Unsupported(VoiceCapability.TTS, getProtocol().name());
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        PieceSynthesizer pieceSynthesizer = (PieceSynthesizer) pair.component2();
        Set set = CollectionsKt.toSet(ttsBinding.getVoices());
        TtsCapabilities ttsCapabilitiesCopy$default = TtsCapabilities.copy$default(capabilities, set.isEmpty() ? null : set, 0, SetsKt.setOf("wav"), 2, null);
        String voice = ttsBinding.getVoice();
        Intrinsics.checkNotNull(pieceSynthesizer, "null cannot be cast to non-null type com.wangzan101.mika.voice.vendors.PieceSynthesizer");
        return TtsAdaptersKt.categorized(new VendorTtsModel(id, ttsCapabilitiesCopy$default, voice, iIntValue, pieceSynthesizer));
    }

    /* JADX INFO: compiled from: VendorAdapters.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/VendorTtsAdapter$Companion;", "", "<init>", "()V", "PROTOCOLS", "", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "getPROTOCOLS", "()Ljava/util/Set;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<TtsProtocol> getPROTOCOLS() {
            return VendorTtsAdapter.PROTOCOLS;
        }
    }
}
