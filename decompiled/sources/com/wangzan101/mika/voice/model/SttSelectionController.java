package com.wangzan101.mika.voice.model;

import android.content.Context;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.model.adapters.SttAdapter;
import com.wangzan101.mika.voice.model.adapters.SttHooks;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SttSelectionController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0015J\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u001bJ(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#J\b\u0010$\u001a\u0004\u0018\u00010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/voice/model/SttSelectionController;", "", "environment", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;)V", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "getCatalog$app_release", "()Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "migrated", "", "getMigrated", "()Z", "current", "Lcom/wangzan101/mika/voice/model/SttSelection;", "select", "", "choice", "Lcom/wangzan101/mika/voice/SpeechChoice;", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "requireModel", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "spec", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", ProviderStore.USE_MODEL, "spec$app_release", RootControl.KEY_START, "Lcom/wangzan101/mika/voice/SpeechSession;", "context", "Landroid/content/Context;", "language", "", "hooks", "Lcom/wangzan101/mika/voice/model/adapters/SttHooks;", "batchModel", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SttSelectionController {
    private final VoiceModelEnvironment environment;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final VoiceModelRef SYSTEM_STT_REF = new VoiceModelRef("android-system", "system-stt", VoiceCapability.STT);
    private static final VoiceService SYSTEM_STT_SERVICE = new VoiceService("android-system", "Android", VoiceAccount.None.INSTANCE);
    private static final VoiceModel SYSTEM_STT_MODEL = new VoiceModel("android-system", "system-stt", "Android system speech recognition", new SttBinding(SttProtocol.AndroidSystem, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null);
    private static final Set<SttProtocol> BATCH_PROTOCOLS = SetsKt.setOf((Object[]) new SttProtocol[]{SttProtocol.AudioTranscriptions, SttProtocol.ChatInputAudio, SttProtocol.GeminiInline});
    private static final Set<SttProtocol> EXPLICIT_ASR_LANGUAGE_PROTOCOLS = SetsKt.setOf((Object[]) new SttProtocol[]{SttProtocol.FunAsrStreaming, SttProtocol.BailianStreaming});

    public SttSelectionController(VoiceModelEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.environment = environment;
    }

    public final VoiceCatalogStore getCatalog$app_release() {
        return this.environment.getCatalog();
    }

    public final boolean getMigrated() {
        return this.environment.getCatalog().getState().getValue().getLegacyMigrationComplete();
    }

    public final SttSelection current() {
        return this.environment.getCatalog().getState().getValue().getSelections().getStt();
    }

    public final void select(SpeechChoice choice) {
        SttSelection.Model model;
        Intrinsics.checkNotNullParameter(choice, "choice");
        if (Intrinsics.areEqual(choice, SpeechChoice.Auto.INSTANCE)) {
            model = SttSelection.Auto.INSTANCE;
        } else if (Intrinsics.areEqual(choice, SpeechChoice.Off.INSTANCE)) {
            model = SttSelection.Off.INSTANCE;
        } else {
            if (!Intrinsics.areEqual(choice, SpeechChoice.System.INSTANCE)) {
                throw new IllegalArgumentException("Select a catalog model ref for this STT choice");
            }
            model = new SttSelection.Model(SYSTEM_STT_REF);
        }
        this.environment.getCatalog().setSttSelection(model);
    }

    public final void select(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        this.environment.getCatalog().setSttSelection(new SttSelection.Model(ref));
    }

    public final ResolvedVoiceModel requireModel(VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Object next;
        Intrinsics.checkNotNullParameter(ref, "ref");
        if (Intrinsics.areEqual(ref, SYSTEM_STT_REF)) {
            return this.environment.getAccountResolver().resolve(SYSTEM_STT_SERVICE, SYSTEM_STT_MODEL);
        }
        VoiceCatalogSnapshot value = this.environment.getCatalog().getState().getValue();
        if (value.getError() != null) {
            throw new VoiceModelError.IncompleteConfig("Voice catalog is not readable");
        }
        Object obj = null;
        if (ref.getCapability() != VoiceCapability.STT) {
            throw new VoiceModelError.Unsupported(VoiceCapability.STT, null, 2, null);
        }
        Iterator<T> it = value.getModels().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VoiceModel voiceModel = (VoiceModel) next;
            if (Intrinsics.areEqual(voiceModel.getServiceId(), ref.getServiceId()) && Intrinsics.areEqual(voiceModel.getId(), ref.getModelId())) {
                break;
            }
        }
        VoiceModel voiceModel2 = (VoiceModel) next;
        if (voiceModel2 == null) {
            throw new VoiceModelError.IncompleteConfig("Selected STT model is not registered");
        }
        if (voiceModel2.getStt() == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.STT, null, 2, null);
        }
        for (Object obj2 : value.getServices()) {
            if (Intrinsics.areEqual(((VoiceService) obj2).getId(), voiceModel2.getServiceId())) {
                obj = obj2;
                break;
            }
        }
        VoiceService voiceService = (VoiceService) obj;
        if (voiceService == null) {
            throw new VoiceModelError.IncompleteConfig("Selected STT service is not registered");
        }
        return this.environment.getAccountResolver().resolve(voiceService, voiceModel2);
    }

    public final SpeechEngineSpec spec(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        return spec$app_release(requireModel(ref));
    }

    public final SpeechEngineSpec spec$app_release(ResolvedVoiceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return this.environment.getRegistry().stt(model).spec(model);
    }

    public final SpeechSession start(Context context, VoiceModelRef ref, String language, SttHooks hooks) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(hooks, "hooks");
        ResolvedVoiceModel resolvedVoiceModelRequireModel = requireModel(ref);
        SttBinding stt = resolvedVoiceModelRequireModel.getModel().getStt();
        String str = null;
        if (stt == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.STT, null, 2, null);
        }
        String language2 = stt.getLanguage();
        if (!StringsKt.isBlank(language2) && EXPLICIT_ASR_LANGUAGE_PROTOCOLS.contains(stt.getProtocol())) {
            str = language2;
        }
        SttAdapter sttAdapterStt = this.environment.getRegistry().stt(resolvedVoiceModelRequireModel);
        if (str != null) {
            language = str;
        }
        return sttAdapterStt.start(context, resolvedVoiceModelRequireModel, language, hooks);
    }

    public final ResolvedVoiceModel batchModel() throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        VoiceModelRef ref;
        if (!getMigrated()) {
            return null;
        }
        SttSelection sttSelectionCurrent = current();
        SttSelection.Model model = sttSelectionCurrent instanceof SttSelection.Model ? (SttSelection.Model) sttSelectionCurrent : null;
        if (model == null || (ref = model.getRef()) == null) {
            return null;
        }
        ResolvedVoiceModel resolvedVoiceModelRequireModel = requireModel(ref);
        Set<SttProtocol> set = BATCH_PROTOCOLS;
        SttBinding stt = resolvedVoiceModelRequireModel.getModel().getStt();
        if (CollectionsKt.contains(set, stt != null ? stt.getProtocol() : null)) {
            return resolvedVoiceModelRequireModel;
        }
        return null;
    }

    /* JADX INFO: compiled from: SttSelectionController.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/model/SttSelectionController$Companion;", "", "<init>", "()V", "SYSTEM_STT_REF", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "getSYSTEM_STT_REF", "()Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "SYSTEM_STT_SERVICE", "Lcom/wangzan101/mika/voice/model/VoiceService;", "getSYSTEM_STT_SERVICE", "()Lcom/wangzan101/mika/voice/model/VoiceService;", "SYSTEM_STT_MODEL", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "getSYSTEM_STT_MODEL", "()Lcom/wangzan101/mika/voice/model/VoiceModel;", "BATCH_PROTOCOLS", "", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "EXPLICIT_ASR_LANGUAGE_PROTOCOLS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceModelRef getSYSTEM_STT_REF() {
            return SttSelectionController.SYSTEM_STT_REF;
        }

        public final VoiceService getSYSTEM_STT_SERVICE() {
            return SttSelectionController.SYSTEM_STT_SERVICE;
        }

        public final VoiceModel getSYSTEM_STT_MODEL() {
            return SttSelectionController.SYSTEM_STT_MODEL;
        }
    }
}
