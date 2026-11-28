package com.wangzan101.mika.voice.cascade;

import android.content.Context;
import android.util.Log;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.frontdesk.DeskBackground;
import com.wangzan101.mika.core.frontdesk.LlmBrain;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.frontdesk.DeskModelKt;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.voice.Pcm16;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.model.CallEngine;
import com.wangzan101.mika.voice.model.SttSelection;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceErrorCategory;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceSelections;
import com.wangzan101.mika.voice.model.VoiceService;
import com.wangzan101.mika.voice.model.adapters.SttHooks;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: CascadeEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0011H\u0002JJ\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010\"\u001a\u0004\u0018\u00010\u00142\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020$0 2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006("}, d2 = {"Lcom/wangzan101/mika/voice/cascade/CascadeEngine;", "", "context", "Landroid/content/Context;", "environment", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;)V", "selections", "Lcom/wangzan101/mika/voice/model/VoiceSelections;", "getSelections", "()Lcom/wangzan101/mika/voice/model/VoiceSelections;", "engine", "Lcom/wangzan101/mika/voice/model/CallEngine;", "use", "Lcom/wangzan101/mika/voice/cascade/CallUse;", "listenRef", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "speakRef", "voice", "", "thinkModel", "Lcom/wangzan101/mika/core/model/ChatModel;", "blocker", "Lcom/wangzan101/mika/voice/cascade/StandardBlocker;", "configured", "", "ref", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/wangzan101/mika/voice/cascade/CascadeVoiceSession;", "instructions", "tools", "", "Lcom/wangzan101/mika/core/model/ToolSpec;", "language", "prior", "Lcom/wangzan101/mika/core/agent/Turn;", "background", "Lcom/wangzan101/mika/core/frontdesk/DeskBackground;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CascadeEngine {

    @Deprecated
    public static final String TAG = "MikaCascade";
    private final Context context;
    private final VoiceModelEnvironment environment;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CascadeEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CallUse.values().length];
            try {
                iArr[CallUse.InApp.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallUse.Phone.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CascadeEngine(Context context, VoiceModelEnvironment environment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.context = context;
        this.environment = environment;
    }

    public /* synthetic */ CascadeEngine(Context context, VoiceModelEnvironment voiceModelEnvironment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? VoiceModelEnvironment.INSTANCE.get(context) : voiceModelEnvironment);
    }

    private final VoiceSelections getSelections() {
        return this.environment.getCatalog().getState().getValue().getSelections();
    }

    public final CallEngine engine(CallUse use) {
        Intrinsics.checkNotNullParameter(use, "use");
        int i = WhenMappings.$EnumSwitchMapping$0[use.ordinal()];
        if (i == 1) {
            return getSelections().getResolvedEngine();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return getSelections().getResolvedCallEngine();
    }

    public final VoiceModelRef listenRef(CallUse use) {
        VoiceModelRef ref;
        Intrinsics.checkNotNullParameter(use, "use");
        SttSelection stt = getSelections().getStt();
        VoiceModelRef voiceModelRef = null;
        SttSelection.Model model = stt instanceof SttSelection.Model ? (SttSelection.Model) stt : null;
        if (model != null && (ref = model.getRef()) != null && !Intrinsics.areEqual(ref, SttSelectionController.INSTANCE.getSYSTEM_STT_REF())) {
            voiceModelRef = ref;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[use.ordinal()];
        if (i == 1) {
            return voiceModelRef;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        VoiceModelRef callStt = getSelections().getCallStt();
        return callStt == null ? voiceModelRef : callStt;
    }

    public final VoiceModelRef speakRef(CallUse use) {
        Intrinsics.checkNotNullParameter(use, "use");
        int i = WhenMappings.$EnumSwitchMapping$0[use.ordinal()];
        if (i == 1) {
            return getSelections().getTts();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        VoiceModelRef callTts = getSelections().getCallTts();
        return callTts == null ? getSelections().getTts() : callTts;
    }

    private final String voice(CallUse use) {
        String callTtsVoice = getSelections().getCallTtsVoice();
        if (use != CallUse.Phone || getSelections().getCallTts() == null || StringsKt.isBlank(callTtsVoice)) {
            callTtsVoice = null;
        }
        if (callTtsVoice == null) {
            callTtsVoice = VoiceSettings.INSTANCE.get(this.context).getState().getValue().getVoice();
            if (StringsKt.isBlank(callTtsVoice)) {
                return null;
            }
            if (use == CallUse.Phone && getSelections().getCallTts() != null) {
                return null;
            }
        }
        return callTtsVoice;
    }

    private final ChatModel thinkModel() {
        return DeskModelKt.deskModel(this.context);
    }

    public final StandardBlocker blocker(CallUse use) {
        Intrinsics.checkNotNullParameter(use, "use");
        VoiceModelRef voiceModelRefListenRef = listenRef(use);
        if (voiceModelRefListenRef == null) {
            return StandardBlocker.NoListenModel;
        }
        if (!configured(voiceModelRefListenRef)) {
            return StandardBlocker.ListenNotConfigured;
        }
        VoiceModelRef voiceModelRefSpeakRef = speakRef(use);
        if (voiceModelRefSpeakRef == null) {
            return StandardBlocker.NoSpeakModel;
        }
        if (!configured(voiceModelRefSpeakRef)) {
            return StandardBlocker.SpeakNotConfigured;
        }
        if (thinkModel() == null) {
            return StandardBlocker.NoThinkModel;
        }
        return null;
    }

    private final boolean configured(VoiceModelRef ref) {
        Object objM9749constructorimpl;
        Object next;
        boolean z;
        try {
            Result.Companion companion = Result.INSTANCE;
            CascadeEngine cascadeEngine = this;
            VoiceCatalogSnapshot value = this.environment.getCatalog().getState().getValue();
            Iterator<T> it = value.getServices().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((VoiceService) next).getId(), ref.getServiceId()));
            VoiceService voiceService = (VoiceService) next;
            if (voiceService == null) {
                return false;
            }
            List<VoiceModel> models = value.getModels();
            if (!(models instanceof Collection) || !models.isEmpty()) {
                Iterator<T> it2 = models.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        VoiceModel voiceModel = (VoiceModel) it2.next();
                        if (Intrinsics.areEqual(voiceModel.getServiceId(), ref.getServiceId()) && Intrinsics.areEqual(voiceModel.getId(), ref.getModelId())) {
                            if (this.environment.getAccountResolver().credentialsConfigured(voiceService)) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
            }
            z = false;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CascadeVoiceSession open$default(CascadeEngine cascadeEngine, CallUse callUse, String str, List list, String str2, List list2, DeskBackground deskBackground, int i, Object obj) {
        if ((i & 16) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        List list3 = list2;
        if ((i & 32) != 0) {
            deskBackground = null;
        }
        return cascadeEngine.open(callUse, str, list, str2, list3, deskBackground);
    }

    public final CascadeVoiceSession open(CallUse use, String instructions, List<ToolSpec> tools, final String language, List<Turn> prior, DeskBackground background) {
        String instructions2 = instructions;
        Intrinsics.checkNotNullParameter(use, "use");
        Intrinsics.checkNotNullParameter(instructions2, "instructions");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(prior, "prior");
        StandardBlocker standardBlockerBlocker = blocker(use);
        if (standardBlockerBlocker != null) {
            throw new VoiceModelError.IncompleteConfig("Standard call is not ready: " + standardBlockerBlocker);
        }
        final VoiceModelRef voiceModelRefListenRef = listenRef(use);
        Intrinsics.checkNotNull(voiceModelRefListenRef);
        VoiceModelRef voiceModelRefSpeakRef = speakRef(use);
        Intrinsics.checkNotNull(voiceModelRefSpeakRef);
        ChatModel chatModelThinkModel = thinkModel();
        if (chatModelThinkModel == null) {
            throw new VoiceModelError.IncompleteConfig("No chat model");
        }
        TtsModel ttsModelCreateTts = this.environment.getTts().createTts(this.context, voiceModelRefSpeakRef, new TtsCapabilities(null, 0, null, 7, null));
        String strVoice = voice(use);
        Float fValueOf = Float.valueOf(VoiceSettings.INSTANCE.get(this.context).getState().getValue().getSpeed());
        float fFloatValue = fValueOf.floatValue();
        Float f = (fFloatValue <= 0.0f || fFloatValue == 1.0f) ? null : fValueOf;
        if (!StringsKt.startsWith$default(instructions2, LlmBrain.SPOKEN_STYLE, false, 2, (Object) null)) {
            instructions2 = "You are talking by voice: every word you write is read aloud by speech synthesis. Reply in short, natural spoken sentences in the language the other person speaks, usually a sentence or two a turn; say more only when asked for detail. No markdown, lists, emoji, links or code.\n\n" + instructions2;
        }
        LlmBrain llmBrain = new LlmBrain(chatModelThinkModel, instructions2, tools, 0, 0, background, new Function1() { // from class: com.wangzan101.mika.voice.cascade.CascadeEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CascadeEngine.open$lambda$8((String) obj);
            }
        }, 24, null);
        llmBrain.seed(prior);
        VoiceSelections selections = getSelections();
        return new CascadeVoiceSession(llmBrain, new Function1() { // from class: com.wangzan101.mika.voice.cascade.CascadeEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CascadeEngine.open$lambda$9(this.f$0, voiceModelRefListenRef, language, (FeedRecorder) obj);
            }
        }, new AnonymousClass3(ttsModelCreateTts, strVoice, f, null), RangesKt.coerceIn(selections.getSilenceMs(), 500, 4000), selections.getBargeIn(), null, null, 0L, 0, 0, 992, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit open$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.w(TAG, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeEngine$open$3, reason: invalid class name */
    /* JADX INFO: compiled from: CascadeEngine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/cascade/CascadeVoiceSession$PcmAudioOut;", "text", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeEngine$open$3", f = "CascadeEngine.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<String, Continuation<? super CascadeVoiceSession.PcmAudioOut>, Object> {
        final /* synthetic */ Float $speed;
        final /* synthetic */ TtsModel $tts;
        final /* synthetic */ String $voice;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(TtsModel ttsModel, String str, Float f, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$tts = ttsModel;
            this.$voice = str;
            this.$speed = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$tts, this.$voice, this.$speed, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super CascadeVoiceSession.PcmAudioOut> continuation) {
            return ((AnonymousClass3) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws VoiceModelError.Protocol {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = (String) this.L$0;
                this.label = 1;
                obj = this.$tts.synthesize(new TtsRequest(str, this.$voice, this.$speed, "wav"), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pcm16.Decoded wav = Pcm16.INSTANCE.parseWav(((TtsResponse) obj).getBytes());
            if (wav == null) {
                throw new VoiceModelError.Protocol(VoiceErrorCategory.UNSUPPORTED, "Speech is not WAV audio", null, 4, null);
            }
            return new CascadeVoiceSession.PcmAudioOut(Pcm16.toBytes$default(Pcm16.INSTANCE, wav.getSamples(), 0, 2, null), wav.getSampleRate());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechSession open$lambda$9(CascadeEngine cascadeEngine, VoiceModelRef voiceModelRef, String str, FeedRecorder feed) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        return cascadeEngine.environment.getStt().start(cascadeEngine.context, voiceModelRef, str, new SttHooks(null, null, null, null, null, false, null, feed, 127, null));
    }

    /* JADX INFO: compiled from: CascadeEngine.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/CascadeEngine$Companion;", "", "<init>", "()V", "TAG", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
