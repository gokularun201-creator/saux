package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.CallVoiceProtocol;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.settings.VoiceSettingsState;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.BailianProtocol;
import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.FunAsrProtocol;
import com.wangzan101.mika.voice.SpeechChoice;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyVoiceMigration.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0003\u0010\u0011\u0012B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/model/LegacyVoiceMigration;", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/voice/model/LegacyVoiceSnapshotSource;", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;", "<init>", "(Lcom/wangzan101/mika/voice/model/LegacyVoiceSnapshotSource;Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;)V", "migrateIfNeeded", "Lcom/wangzan101/mika/voice/model/MigrationResult;", "writeOwnedCredentials", "", "legacy", "Lcom/wangzan101/mika/voice/model/LegacyVoiceSnapshot;", "CatalogBuilder", "ModelKey", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacyVoiceMigration {
    private static final String DOUBAO_MODEL = "doubao";
    private static final String DOUBAO_SERVICE = "stt-doubao";
    private static final String FUNASR_MODEL = "funasr";
    private final VoiceCatalogStore catalog;
    private final VoiceCredentialStore credentials;
    private final LegacyVoiceSnapshotSource source;
    public static final int $stable = 8;

    public LegacyVoiceMigration(LegacyVoiceSnapshotSource source, VoiceCatalogStore catalog, VoiceCredentialStore credentials) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        this.source = source;
        this.catalog = catalog;
        this.credentials = credentials;
    }

    public final synchronized MigrationResult migrateIfNeeded() {
        MigrationResult.Failed failed;
        if (this.catalog.getState().getValue().getLegacyMigrationComplete()) {
            return MigrationResult.AlreadyMigrated.INSTANCE;
        }
        try {
            LegacyVoiceSnapshot snapshot = this.source.readSnapshot();
            VoiceCatalogSnapshot voiceCatalogSnapshotBuild = new CatalogBuilder(snapshot).build();
            writeOwnedCredentials(snapshot);
            this.catalog.replaceAfterMigration(voiceCatalogSnapshotBuild);
            failed = MigrationResult.Migrated.INSTANCE;
        } catch (Exception e) {
            failed = new MigrationResult.Failed(VoiceModelError.INSTANCE.from(e));
        }
        return failed;
    }

    private final void writeOwnedCredentials(LegacyVoiceSnapshot legacy) {
        VoiceCredentials doubaoCredentials = legacy.getSpeech().getDoubaoCredentials();
        if (doubaoCredentials != null) {
            this.credentials.save(LegacyVoiceMigrationKt.migrationSecretId(DOUBAO_SERVICE), doubaoCredentials);
        }
        for (Map.Entry<BailianRegion, VoiceCredentials> entry : legacy.getSpeech().getBailianCredentials().entrySet()) {
            BailianRegion key = entry.getKey();
            this.credentials.save(LegacyVoiceMigrationKt.migrationSecretId(LegacyVoiceMigrationKt.bailianServiceId(key)), entry.getValue());
        }
        for (LegacyRealtimeProfileSnapshot legacyRealtimeProfileSnapshot : legacy.getRealtime().getProfiles()) {
            VoiceCredentials credentials = legacyRealtimeProfileSnapshot.getCredentials();
            if (credentials != null) {
                this.credentials.save(LegacyVoiceMigrationKt.migrationSecretId(LegacyVoiceMigrationKt.realtimeServiceId(legacyRealtimeProfileSnapshot.getProfile().getId())), credentials);
            }
        }
    }

    /* JADX INFO: compiled from: LegacyVoiceMigration.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u000fH\u0002J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0013H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\rj\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/voice/model/LegacyVoiceMigration$CatalogBuilder;", "", "legacy", "Lcom/wangzan101/mika/voice/model/LegacyVoiceSnapshot;", "<init>", "(Lcom/wangzan101/mika/voice/model/LegacyVoiceSnapshot;)V", "legacySpeech", "Lcom/wangzan101/mika/voice/model/LegacySpeechSnapshot;", "legacyTts", "Lcom/wangzan101/mika/settings/VoiceSettingsState;", "legacyRealtime", "Lcom/wangzan101/mika/voice/model/LegacyRealtimeSnapshot;", "services", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/voice/model/VoiceService;", "Lkotlin/collections/LinkedHashMap;", "models", "Lcom/wangzan101/mika/voice/model/LegacyVoiceMigration$ModelKey;", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "verifications", "", "Lcom/wangzan101/mika/voice/model/VoiceVerificationRecord;", "build", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "addChoice", "", "choice", "Lcom/wangzan101/mika/voice/SpeechChoice;", "addTts", "Lcom/wangzan101/mika/settings/VoiceChoice;", "addRealtime", "snapshot", "Lcom/wangzan101/mika/voice/model/LegacyRealtimeProfileSnapshot;", "addService", NotificationCompat.CATEGORY_SERVICE, "addModel", ProviderStore.USE_MODEL, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class CatalogBuilder {
        private final LegacyRealtimeSnapshot legacyRealtime;
        private final LegacySpeechSnapshot legacySpeech;
        private final VoiceSettingsState legacyTts;
        private final LinkedHashMap<ModelKey, VoiceModel> models;
        private final LinkedHashMap<String, VoiceService> services;
        private final List<VoiceVerificationRecord> verifications;

        /* JADX INFO: compiled from: LegacyVoiceMigration.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[com.wangzan101.mika.settings.TtsProtocol.values().length];
                try {
                    iArr[com.wangzan101.mika.settings.TtsProtocol.OpenAiSpeech.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.wangzan101.mika.settings.TtsProtocol.GeminiTts.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.wangzan101.mika.settings.TtsProtocol.AndroidSystem.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[CallVoiceProtocol.values().length];
                try {
                    iArr2[CallVoiceProtocol.VOLC_DUPLEX.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[CallVoiceProtocol.OPENAI_REALTIME.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public CatalogBuilder(LegacyVoiceSnapshot legacy) {
            Intrinsics.checkNotNullParameter(legacy, "legacy");
            this.legacySpeech = legacy.getSpeech();
            this.legacyTts = legacy.getTts();
            this.legacyRealtime = legacy.getRealtime();
            this.services = new LinkedHashMap<>();
            this.models = new LinkedHashMap<>();
            this.verifications = new ArrayList();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final VoiceCatalogSnapshot build() throws NoSuchAlgorithmException, VoiceModelError.IncompleteConfig {
            VoiceModelRef system_tts_ref;
            Object next;
            addService(SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE());
            addModel(SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL());
            addModel(TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL());
            addChoice(this.legacySpeech.getSelection());
            Iterator<T> it = this.legacySpeech.getSavedChoices().iterator();
            while (it.hasNext()) {
                addChoice((SpeechChoice) it.next());
            }
            if (this.legacySpeech.getDoubaoCredentials() != null) {
                addService(LegacyVoiceMigrationKt.doubaoService());
            }
            addTts(this.legacyTts.getChoice());
            Iterator<T> it2 = this.legacyRealtime.getProfiles().iterator();
            while (it2.hasNext()) {
                addRealtime((LegacyRealtimeProfileSnapshot) it2.next());
            }
            Collection<VoiceService> collectionValues = this.services.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            List list = CollectionsKt.toList(collectionValues);
            Collection<VoiceModel> collectionValues2 = this.models.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            List list2 = CollectionsKt.toList(collectionValues2);
            SttSelection sttSelection = LegacyVoiceMigrationKt.toSttSelection(this.legacySpeech.getSelection());
            VoiceChoice choice = this.legacyTts.getChoice();
            if (choice == null || (system_tts_ref = LegacyVoiceMigrationKt.ref(choice)) == null) {
                system_tts_ref = TtsSelectionController.INSTANCE.getSYSTEM_TTS_REF();
            }
            VoiceModelRef voiceModelRef = system_tts_ref;
            Iterator<T> it3 = this.legacyRealtime.getProfiles().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.areEqual(((LegacyRealtimeProfileSnapshot) next).getProfile().getId(), this.legacyRealtime.getActiveProfileId()));
            LegacyRealtimeProfileSnapshot legacyRealtimeProfileSnapshot = (LegacyRealtimeProfileSnapshot) next;
            return new VoiceCatalogSnapshot(0, list, list2, new VoiceSelections(sttSelection, voiceModelRef, legacyRealtimeProfileSnapshot != null ? LegacyVoiceMigrationKt.realtimeRef(legacyRealtimeProfileSnapshot.getProfile()) : null, (VoiceModelRef) null, (String) null, (CallEngine) null, (ThinkModel) null, 0, false, 0, (CallEngine) null, (VoiceModelRef) null, (VoiceModelRef) null, (String) null, 16376, (DefaultConstructorMarker) null), this.verifications, true, null, 0 == true ? 1 : 0, 193, 0 == true ? 1 : 0);
        }

        private final void addChoice(SpeechChoice choice) throws NoSuchAlgorithmException, VoiceModelError.IncompleteConfig {
            if (Intrinsics.areEqual(choice, SpeechChoice.Auto.INSTANCE) || Intrinsics.areEqual(choice, SpeechChoice.System.INSTANCE) || Intrinsics.areEqual(choice, SpeechChoice.Off.INSTANCE)) {
                return;
            }
            if (choice instanceof SpeechChoice.Provider) {
                SpeechChoice.Provider provider = (SpeechChoice.Provider) choice;
                addService(LegacyVoiceMigrationKt.providerService(provider.getProviderId()));
                addModel(new VoiceModel(LegacyVoiceMigrationKt.providerServiceId(provider.getProviderId()), provider.getModel(), provider.getModel(), LegacyVoiceMigrationKt.binding(provider.getMethod()), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null));
                return;
            }
            if (choice instanceof SpeechChoice.Doubao) {
                addService(LegacyVoiceMigrationKt.doubaoService());
                addModel(new VoiceModel(LegacyVoiceMigration.DOUBAO_SERVICE, LegacyVoiceMigration.DOUBAO_MODEL, "Doubao Streaming", new SttBinding(SttProtocol.DoubaoStreaming, (String) null, (String) null, ((SpeechChoice.Doubao) choice).getResourceId(), (String) null, (ChatInputAudioData) null, false, (String) null, 246, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null));
                return;
            }
            if (choice instanceof SpeechChoice.FunAsr) {
                SpeechChoice.FunAsr funAsr = (SpeechChoice.FunAsr) choice;
                String strNormalize = FunAsrProtocol.INSTANCE.normalize(funAsr.getUrl());
                if (strNormalize != null) {
                    String strFunAsrServiceId = LegacyVoiceMigrationKt.funAsrServiceId(strNormalize);
                    addService(new VoiceService(strFunAsrServiceId, "Fun-ASR", VoiceAccount.None.INSTANCE));
                    addModel(new VoiceModel(strFunAsrServiceId, LegacyVoiceMigration.FUNASR_MODEL, "Fun-ASR Streaming", new SttBinding(SttProtocol.FunAsrStreaming, strNormalize, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, funAsr.getLanguage().getCode(), 124, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null));
                    return;
                }
                throw new VoiceModelError.IncompleteConfig("Legacy Fun-ASR endpoint is invalid");
            }
            if (!(choice instanceof SpeechChoice.Bailian)) {
                throw new NoWhenBranchMatchedException();
            }
            SpeechChoice.Bailian bailian = (SpeechChoice.Bailian) choice;
            String strWorkspace = BailianProtocol.INSTANCE.workspace(bailian.getWorkspace());
            if (strWorkspace != null) {
                String strBailianServiceId = LegacyVoiceMigrationKt.bailianServiceId(bailian.getRegion());
                addService(new VoiceService(strBailianServiceId, "Bailian " + bailian.getRegion().name(), new VoiceAccount.VoiceOwned(LegacyVoiceMigrationKt.migrationSecretId(strBailianServiceId))));
                addModel(new VoiceModel(strBailianServiceId, bailian.getModel(), bailian.getModel(), new SttBinding(SttProtocol.BailianStreaming, bailian.getRegion().endpoint(strWorkspace), bailian.getRegion().name(), (String) null, strWorkspace, (ChatInputAudioData) null, false, bailian.getLanguage().getCode(), LocationRequestCompat.QUALITY_LOW_POWER, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null));
                return;
            }
            throw new VoiceModelError.IncompleteConfig("Legacy Bailian business space is invalid");
        }

        private final void addTts(VoiceChoice choice) throws VoiceModelError.IncompleteConfig {
            TtsProtocol ttsProtocol;
            if (choice == null) {
                return;
            }
            addService(LegacyVoiceMigrationKt.providerService(choice.getProviderId()));
            String strProviderServiceId = LegacyVoiceMigrationKt.providerServiceId(choice.getProviderId());
            String model = choice.getModel();
            String model2 = choice.getModel();
            int i = WhenMappings.$EnumSwitchMapping$0[choice.getProtocol().ordinal()];
            if (i == 1) {
                ttsProtocol = TtsProtocol.OpenAiSpeech;
            } else {
                if (i != 2) {
                    if (i == 3) {
                        throw new VoiceModelError.IncompleteConfig("Legacy TTS choice cannot be the built-in system engine");
                    }
                    throw new NoWhenBranchMatchedException();
                }
                ttsProtocol = TtsProtocol.GeminiTts;
            }
            addModel(new VoiceModel(strProviderServiceId, model, model2, (SttBinding) null, new TtsBinding(ttsProtocol, (String) null, (String) null, (String) null, (List) null, (Map) null, 62, (DefaultConstructorMarker) null), (RealtimeBinding) null, (VoiceModelOrigin) null, false, 232, (DefaultConstructorMarker) null));
        }

        private final void addRealtime(LegacyRealtimeProfileSnapshot snapshot) throws VoiceModelError.IncompleteConfig {
            RealtimeProtocol realtimeProtocol;
            CallVoiceProfile profile = snapshot.getProfile();
            String strRealtimeServiceId = LegacyVoiceMigrationKt.realtimeServiceId(profile.getId());
            addService(new VoiceService(strRealtimeServiceId, profile.getName(), new VoiceAccount.VoiceOwned(LegacyVoiceMigrationKt.migrationSecretId(strRealtimeServiceId))));
            String model = profile.getModel();
            String name = profile.getName();
            int i = WhenMappings.$EnumSwitchMapping$1[profile.getProtocol().ordinal()];
            if (i == 1) {
                realtimeProtocol = RealtimeProtocol.VolcDuplex;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                realtimeProtocol = RealtimeProtocol.OpenAiRealtime;
            }
            addModel(new VoiceModel(strRealtimeServiceId, model, name, (SttBinding) null, (TtsBinding) null, new RealtimeBinding(realtimeProtocol, profile.getEndpoint(), profile.getSpeaker()), (VoiceModelOrigin) null, false, 216, (DefaultConstructorMarker) null));
            VoiceModelRef voiceModelRefRealtimeRef = LegacyVoiceMigrationKt.realtimeRef(profile);
            if (profile.getConnectionTested()) {
                this.verifications.add(new VoiceVerificationRecord(voiceModelRefRealtimeRef, VoiceVerification.Verified, (String) null, 4, (DefaultConstructorMarker) null));
            }
            Iterator it = CollectionsKt.sorted(profile.getAudioVerifications()).iterator();
            while (it.hasNext()) {
                this.verifications.add(new VoiceVerificationRecord(voiceModelRefRealtimeRef, VoiceVerification.Verified, (String) it.next()));
            }
        }

        private final void addService(VoiceService service) throws VoiceModelError.IncompleteConfig {
            VoiceService voiceService = this.services.get(service.getId());
            if (voiceService == null) {
                this.services.put(service.getId(), service);
            } else if (!Intrinsics.areEqual(voiceService.getAccount(), service.getAccount())) {
                throw new VoiceModelError.IncompleteConfig("Conflicting legacy voice accounts");
            }
        }

        private final void addModel(VoiceModel model) throws VoiceModelError.IncompleteConfig {
            ModelKey modelKey = new ModelKey(model.getServiceId(), model.getId());
            VoiceModel voiceModel = this.models.get(modelKey);
            if (voiceModel == null) {
                this.models.put(modelKey, model);
                return;
            }
            if ((voiceModel.getStt() != null && model.getStt() != null && !Intrinsics.areEqual(voiceModel.getStt(), model.getStt())) || ((voiceModel.getTts() != null && model.getTts() != null && !Intrinsics.areEqual(voiceModel.getTts(), model.getTts())) || (voiceModel.getRealtime() != null && model.getRealtime() != null && !Intrinsics.areEqual(voiceModel.getRealtime(), model.getRealtime())))) {
                throw new VoiceModelError.IncompleteConfig("Conflicting legacy voice model bindings");
            }
            LinkedHashMap<ModelKey, VoiceModel> linkedHashMap = this.models;
            SttBinding stt = voiceModel.getStt();
            if (stt == null) {
                stt = model.getStt();
            }
            SttBinding sttBinding = stt;
            TtsBinding tts = voiceModel.getTts();
            if (tts == null) {
                tts = model.getTts();
            }
            TtsBinding ttsBinding = tts;
            RealtimeBinding realtime = voiceModel.getRealtime();
            linkedHashMap.put(modelKey, voiceModel.copy((254 & 1) != 0 ? voiceModel.serviceId : null, (254 & 2) != 0 ? voiceModel.id : null, (254 & 4) != 0 ? voiceModel.displayName : null, (254 & 8) != 0 ? voiceModel.stt : sttBinding, (254 & 16) != 0 ? voiceModel.tts : ttsBinding, (254 & 32) != 0 ? voiceModel.realtime : realtime == null ? model.getRealtime() : realtime, (254 & 64) != 0 ? voiceModel.origin : null, (254 & 128) != 0 ? voiceModel.guessed : false));
        }
    }

    /* JADX INFO: compiled from: LegacyVoiceMigration.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/model/LegacyVoiceMigration$ModelKey;", "", "serviceId", "", "modelId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getServiceId", "()Ljava/lang/String;", "getModelId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class ModelKey {
        private final String modelId;
        private final String serviceId;

        public static /* synthetic */ ModelKey copy$default(ModelKey modelKey, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = modelKey.serviceId;
            }
            if ((i & 2) != 0) {
                str2 = modelKey.modelId;
            }
            return modelKey.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getServiceId() {
            return this.serviceId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModelId() {
            return this.modelId;
        }

        public final ModelKey copy(String serviceId, String modelId) {
            Intrinsics.checkNotNullParameter(serviceId, "serviceId");
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            return new ModelKey(serviceId, modelId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelKey)) {
                return false;
            }
            ModelKey modelKey = (ModelKey) other;
            return Intrinsics.areEqual(this.serviceId, modelKey.serviceId) && Intrinsics.areEqual(this.modelId, modelKey.modelId);
        }

        public int hashCode() {
            return (this.serviceId.hashCode() * 31) + this.modelId.hashCode();
        }

        public String toString() {
            return "ModelKey(serviceId=" + this.serviceId + ", modelId=" + this.modelId + ")";
        }

        public ModelKey(String serviceId, String modelId) {
            Intrinsics.checkNotNullParameter(serviceId, "serviceId");
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            this.serviceId = serviceId;
            this.modelId = modelId;
        }

        public final String getModelId() {
            return this.modelId;
        }

        public final String getServiceId() {
            return this.serviceId;
        }
    }
}
