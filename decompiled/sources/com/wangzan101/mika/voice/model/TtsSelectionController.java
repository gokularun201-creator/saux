package com.wangzan101.mika.voice.model;

import android.content.Context;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TtsSelectionController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fJ\r\u0010\u0013\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000fJ\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/voice/model/TtsSelectionController;", "", "environment", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;)V", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "getCatalog$app_release", "()Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "migrated", "", "getMigrated", "()Z", "current", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "select", "", "ref", "ensureDefault", "ensureDefault$app_release", "requireModel", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "createTts", "Lcom/wangzan101/mika/core/model/TtsModel;", "context", "Landroid/content/Context;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TtsSelectionController {
    private final VoiceModelEnvironment environment;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final VoiceModelRef SYSTEM_TTS_REF = new VoiceModelRef("android-system", "system-tts", VoiceCapability.TTS);
    private static final VoiceService SYSTEM_TTS_SERVICE = SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE();
    private static final VoiceModel SYSTEM_TTS_MODEL = new VoiceModel("android-system", "system-tts", "Android system speech synthesis", (SttBinding) null, new TtsBinding(TtsProtocol.AndroidSystem, (String) null, (String) null, (String) null, (List) null, (Map) null, 62, (DefaultConstructorMarker) null), (RealtimeBinding) null, (VoiceModelOrigin) null, false, 232, (DefaultConstructorMarker) null);

    public TtsSelectionController(VoiceModelEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.environment = environment;
    }

    public final VoiceCatalogStore getCatalog$app_release() {
        return this.environment.getCatalog();
    }

    public final boolean getMigrated() {
        return this.environment.getCatalog().getState().getValue().getLegacyMigrationComplete();
    }

    public final VoiceModelRef current() {
        return this.environment.getCatalog().getState().getValue().getSelections().getTts();
    }

    public final void select(VoiceModelRef ref) {
        this.environment.getCatalog().setTtsSelection(ref);
    }

    public final void ensureDefault$app_release() {
        VoiceCatalogSnapshot value = this.environment.getCatalog().getState().getValue();
        if (value.getLegacyMigrationComplete() || value.getSelections().getTts() != null) {
            return;
        }
        this.environment.getCatalog().setTtsSelection(SYSTEM_TTS_REF);
    }

    public final ResolvedVoiceModel requireModel(VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Object next;
        Intrinsics.checkNotNullParameter(ref, "ref");
        VoiceCatalogSnapshot value = this.environment.getCatalog().getState().getValue();
        if (value.getError() != null) {
            throw new VoiceModelError.IncompleteConfig("Voice catalog is not readable");
        }
        Object obj = null;
        if (ref.getCapability() != VoiceCapability.TTS) {
            throw new VoiceModelError.Unsupported(VoiceCapability.TTS, null, 2, null);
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
            throw new VoiceModelError.IncompleteConfig("Selected TTS model is not registered");
        }
        if (voiceModel2.getTts() == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.TTS, null, 2, null);
        }
        for (Object obj2 : value.getServices()) {
            if (Intrinsics.areEqual(((VoiceService) obj2).getId(), voiceModel2.getServiceId())) {
                obj = obj2;
                break;
            }
        }
        VoiceService voiceService = (VoiceService) obj;
        if (voiceService == null) {
            throw new VoiceModelError.IncompleteConfig("Selected TTS service is not registered");
        }
        return this.environment.getAccountResolver().resolve(voiceService, voiceModel2);
    }

    public final TtsModel createTts(Context context, VoiceModelRef ref, TtsCapabilities capabilities) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        ResolvedVoiceModel resolvedVoiceModelRequireModel = requireModel(ref);
        return this.environment.getRegistry().tts(resolvedVoiceModelRequireModel).create(context, resolvedVoiceModelRequireModel, capabilities);
    }

    /* JADX INFO: compiled from: TtsSelectionController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/voice/model/TtsSelectionController$Companion;", "", "<init>", "()V", "SYSTEM_TTS_REF", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "getSYSTEM_TTS_REF", "()Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "SYSTEM_TTS_SERVICE", "Lcom/wangzan101/mika/voice/model/VoiceService;", "getSYSTEM_TTS_SERVICE", "()Lcom/wangzan101/mika/voice/model/VoiceService;", "SYSTEM_TTS_MODEL", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "getSYSTEM_TTS_MODEL", "()Lcom/wangzan101/mika/voice/model/VoiceModel;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceModelRef getSYSTEM_TTS_REF() {
            return TtsSelectionController.SYSTEM_TTS_REF;
        }

        public final VoiceService getSYSTEM_TTS_SERVICE() {
            return TtsSelectionController.SYSTEM_TTS_SERVICE;
        }

        public final VoiceModel getSYSTEM_TTS_MODEL() {
            return TtsSelectionController.SYSTEM_TTS_MODEL;
        }
    }
}
