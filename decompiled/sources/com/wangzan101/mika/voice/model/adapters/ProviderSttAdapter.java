package com.wangzan101.mika.voice.model.adapters;

import android.content.Context;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.TranscribeMethod;
import com.wangzan101.mika.voice.model.ChatInputAudioData;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.SttBinding;
import com.wangzan101.mika.voice.model.SttProtocol;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012*\b\u0002\u0010\u0004\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0005j\u0002`\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J*\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\tH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR0\u0010\u0004\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0005j\u0002`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/ProviderSttAdapter;", "Lcom/wangzan101/mika/voice/model/adapters/SttAdapter;", "protocol", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "sessionFactory", "Lkotlin/Function4;", "Landroid/content/Context;", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "", "Lcom/wangzan101/mika/voice/model/adapters/SttHooks;", "Lcom/wangzan101/mika/voice/SpeechSession;", "Lcom/wangzan101/mika/voice/model/adapters/SttSessionFactory;", "<init>", "(Lcom/wangzan101/mika/voice/model/SttProtocol;Lkotlin/jvm/functions/Function4;)V", "getProtocol", "()Lcom/wangzan101/mika/voice/model/SttProtocol;", "spec", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", ProviderStore.USE_MODEL, RootControl.KEY_START, "context", "language", "hooks", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderSttAdapter implements SttAdapter {
    public static final int $stable = 0;
    private static final Set<SttProtocol> PROVIDER_PROTOCOLS = SetsKt.setOf((Object[]) new SttProtocol[]{SttProtocol.AudioTranscriptions, SttProtocol.ChatInputAudio, SttProtocol.GeminiInline});
    private final SttProtocol protocol;
    private final Function4<Context, ResolvedVoiceModel, String, SttHooks, SpeechSession> sessionFactory;

    /* JADX INFO: compiled from: SttAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SttProtocol.values().length];
            try {
                iArr[SttProtocol.AudioTranscriptions.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SttProtocol.GeminiInline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SttProtocol.ChatInputAudio.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProviderSttAdapter(SttProtocol protocol, Function4<? super Context, ? super ResolvedVoiceModel, ? super String, ? super SttHooks, ? extends SpeechSession> sessionFactory) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(sessionFactory, "sessionFactory");
        this.protocol = protocol;
        this.sessionFactory = sessionFactory;
        if (!PROVIDER_PROTOCOLS.contains(getProtocol())) {
            throw new IllegalArgumentException("Not a provider STT protocol".toString());
        }
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SttProtocol getProtocol() {
        return this.protocol;
    }

    public /* synthetic */ ProviderSttAdapter(SttProtocol sttProtocol, Function4 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sttProtocol, (i & 2) != 0 ? SttAdaptersKt.defaultProviderSession : function4);
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SpeechEngineSpec spec(ResolvedVoiceModel model) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        TranscribeMethod transcribeMethod;
        Intrinsics.checkNotNullParameter(model, "model");
        SttBinding sttBinding = SttAdaptersKt.sttBinding(model, getProtocol());
        int i = WhenMappings.$EnumSwitchMapping$0[getProtocol().ordinal()];
        if (i == 1) {
            transcribeMethod = TranscribeMethod.AudioTranscriptions;
        } else if (i == 2) {
            transcribeMethod = TranscribeMethod.GeminiInline;
        } else if (i == 3) {
            if (sttBinding.getChatInputData() == ChatInputAudioData.Base64 && sttBinding.getIncludeTranscriptionInstruction()) {
                transcribeMethod = TranscribeMethod.ChatInputAudio;
            } else if (sttBinding.getChatInputData() == ChatInputAudioData.DataUri && sttBinding.getIncludeTranscriptionInstruction()) {
                transcribeMethod = TranscribeMethod.ChatInputAudioUri;
            } else if (sttBinding.getChatInputData() == ChatInputAudioData.DataUri && !sttBinding.getIncludeTranscriptionInstruction()) {
                transcribeMethod = TranscribeMethod.ChatInputAudioOnly;
            } else {
                throw new VoiceModelError.IncompleteConfig("Base64 chat input audio requires the transcription instruction");
            }
        } else {
            throw new VoiceModelError.Unsupported(VoiceCapability.STT, getProtocol().name());
        }
        return new SpeechEngineSpec.Provider(SttAdaptersKt.legacyProvider(model, sttBinding.getEndpoint(), getProtocol() == SttProtocol.GeminiInline), model.getModel().getId(), transcribeMethod);
    }

    @Override // com.wangzan101.mika.voice.model.adapters.SttAdapter
    public SpeechSession start(final Context context, final ResolvedVoiceModel model, final String language, final SttHooks hooks) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        spec(model);
        return SttAdaptersKt.categorizedSession(new Function0() { // from class: com.wangzan101.mika.voice.model.adapters.ProviderSttAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProviderSttAdapter.start$lambda$1(this.f$0, context, model, language, hooks);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechSession start$lambda$1(ProviderSttAdapter providerSttAdapter, Context context, ResolvedVoiceModel resolvedVoiceModel, String str, SttHooks sttHooks) {
        return providerSttAdapter.sessionFactory.invoke(context, resolvedVoiceModel, SttAdaptersKt.languageTag(context, str), sttHooks);
    }
}
