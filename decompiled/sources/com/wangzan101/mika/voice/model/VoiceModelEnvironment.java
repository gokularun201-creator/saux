package com.wangzan101.mika.voice.model;

import android.content.Context;
import android.content.SharedPreferences;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModelEnvironment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020 J\u0006\u0010$\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)R\u001b\u0010,\u001a\u00020-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u0002028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "accountResolver", "Lcom/wangzan101/mika/voice/model/VoiceAccountResolver;", "registry", "Lcom/wangzan101/mika/voice/model/VoiceAdapterRegistry;", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceOwnedAccountSource;", "credentialStore", "Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;", "migrationMarker", "Lcom/wangzan101/mika/voice/model/MigrationMarker;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;Lcom/wangzan101/mika/voice/model/VoiceAccountResolver;Lcom/wangzan101/mika/voice/model/VoiceAdapterRegistry;Lcom/wangzan101/mika/voice/model/VoiceOwnedAccountSource;Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;Lcom/wangzan101/mika/voice/model/MigrationMarker;)V", "getCatalog", "()Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "getAccountResolver", "()Lcom/wangzan101/mika/voice/model/VoiceAccountResolver;", "getRegistry", "()Lcom/wangzan101/mika/voice/model/VoiceAdapterRegistry;", "getCredentials", "()Lcom/wangzan101/mika/voice/model/VoiceOwnedAccountSource;", "getCredentialStore", "()Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;", "value", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "migrationError", "getMigrationError", "()Lcom/wangzan101/mika/voice/model/VoiceModelError;", "legacySource", "Lcom/wangzan101/mika/voice/model/LegacyVoiceSnapshotSource;", "migrateLegacy", "", TaskService.EXTRA_SOURCE, "repairCorruptCatalog", "Lcom/wangzan101/mika/voice/model/MigrationResult;", "stt", "Lcom/wangzan101/mika/voice/model/SttSelectionController;", "getStt", "()Lcom/wangzan101/mika/voice/model/SttSelectionController;", "stt$delegate", "Lkotlin/Lazy;", "tts", "Lcom/wangzan101/mika/voice/model/TtsSelectionController;", "getTts", "()Lcom/wangzan101/mika/voice/model/TtsSelectionController;", "tts$delegate", "realtime", "Lcom/wangzan101/mika/voice/model/RealtimeSelectionController;", "getRealtime", "()Lcom/wangzan101/mika/voice/model/RealtimeSelectionController;", "realtime$delegate", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceModelEnvironment {
    private static volatile VoiceModelEnvironment shared;
    private final VoiceAccountResolver accountResolver;
    private final VoiceCatalogStore catalog;
    private final VoiceCredentialStore credentialStore;
    private final VoiceOwnedAccountSource credentials;
    private volatile LegacyVoiceSnapshotSource legacySource;
    private volatile VoiceModelError migrationError;
    private final MigrationMarker migrationMarker;

    /* JADX INFO: renamed from: realtime$delegate, reason: from kotlin metadata */
    private final Lazy realtime;
    private final VoiceAdapterRegistry registry;

    /* JADX INFO: renamed from: stt$delegate, reason: from kotlin metadata */
    private final Lazy stt;

    /* JADX INFO: renamed from: tts$delegate, reason: from kotlin metadata */
    private final Lazy tts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public VoiceModelEnvironment(VoiceCatalogStore catalog, VoiceAccountResolver accountResolver, VoiceAdapterRegistry registry, VoiceOwnedAccountSource credentials, VoiceCredentialStore voiceCredentialStore, MigrationMarker migrationMarker) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(accountResolver, "accountResolver");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        Intrinsics.checkNotNullParameter(migrationMarker, "migrationMarker");
        this.catalog = catalog;
        this.accountResolver = accountResolver;
        this.registry = registry;
        this.credentials = credentials;
        this.credentialStore = voiceCredentialStore;
        this.migrationMarker = migrationMarker;
        VoiceCatalogSnapshot value = catalog.getState().getValue();
        if (value.getError() == null) {
            List<VoiceService> services = value.getServices();
            if ((services instanceof Collection) && services.isEmpty()) {
                this.catalog.upsertService(SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE());
                break;
            }
            Iterator<T> it = services.iterator();
            do {
                if (!it.hasNext()) {
                    this.catalog.upsertService(SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE());
                    break;
                }
            } while (!Intrinsics.areEqual(((VoiceService) it.next()).getId(), SttSelectionController.INSTANCE.getSYSTEM_STT_SERVICE().getId()));
            Iterator<T> it2 = this.catalog.getState().getValue().getModels().iterator();
            while (true) {
                obj = null;
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                VoiceModel voiceModel = (VoiceModel) next;
                if (Intrinsics.areEqual(voiceModel.getServiceId(), SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL().getServiceId()) && Intrinsics.areEqual(voiceModel.getId(), SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL().getId())) {
                    break;
                }
            }
            VoiceModel voiceModel2 = (VoiceModel) next;
            if (voiceModel2 == null) {
                this.catalog.upsertModel(SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL());
            } else if (!Intrinsics.areEqual(voiceModel2.getStt(), SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL().getStt())) {
                this.catalog.upsertModel(voiceModel2.copy((254 & 1) != 0 ? voiceModel2.serviceId : null, (254 & 2) != 0 ? voiceModel2.id : null, (254 & 4) != 0 ? voiceModel2.displayName : null, (254 & 8) != 0 ? voiceModel2.stt : SttSelectionController.INSTANCE.getSYSTEM_STT_MODEL().getStt(), (254 & 16) != 0 ? voiceModel2.tts : null, (254 & 32) != 0 ? voiceModel2.realtime : null, (254 & 64) != 0 ? voiceModel2.origin : null, (254 & 128) != 0 ? voiceModel2.guessed : false));
            }
            for (Object obj2 : this.catalog.getState().getValue().getModels()) {
                VoiceModel voiceModel3 = (VoiceModel) obj2;
                if (Intrinsics.areEqual(voiceModel3.getServiceId(), TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL().getServiceId()) && Intrinsics.areEqual(voiceModel3.getId(), TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL().getId())) {
                    obj = obj2;
                    break;
                }
            }
            VoiceModel voiceModel4 = (VoiceModel) obj;
            if (voiceModel4 == null) {
                this.catalog.upsertModel(TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL());
            } else if (!Intrinsics.areEqual(voiceModel4.getTts(), TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL().getTts())) {
                this.catalog.upsertModel(voiceModel4.copy((254 & 1) != 0 ? voiceModel4.serviceId : null, (254 & 2) != 0 ? voiceModel4.id : null, (254 & 4) != 0 ? voiceModel4.displayName : null, (254 & 8) != 0 ? voiceModel4.stt : null, (254 & 16) != 0 ? voiceModel4.tts : TtsSelectionController.INSTANCE.getSYSTEM_TTS_MODEL().getTts(), (254 & 32) != 0 ? voiceModel4.realtime : null, (254 & 64) != 0 ? voiceModel4.origin : null, (254 & 128) != 0 ? voiceModel4.guessed : false));
            }
            new TtsSelectionController(this).ensureDefault$app_release();
        }
        this.stt = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceModelEnvironment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceModelEnvironment.stt_delegate$lambda$3(this.f$0);
            }
        });
        this.tts = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceModelEnvironment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceModelEnvironment.tts_delegate$lambda$4(this.f$0);
            }
        });
        this.realtime = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceModelEnvironment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoiceModelEnvironment.realtime_delegate$lambda$5(this.f$0);
            }
        });
    }

    public final VoiceCatalogStore getCatalog() {
        return this.catalog;
    }

    public final VoiceAccountResolver getAccountResolver() {
        return this.accountResolver;
    }

    public final VoiceAdapterRegistry getRegistry() {
        return this.registry;
    }

    public final VoiceOwnedAccountSource getCredentials() {
        return this.credentials;
    }

    public final VoiceCredentialStore getCredentialStore() {
        return this.credentialStore;
    }

    public /* synthetic */ VoiceModelEnvironment(VoiceCatalogStore voiceCatalogStore, VoiceAccountResolver voiceAccountResolver, VoiceAdapterRegistry voiceAdapterRegistry, VoiceOwnedAccountSource voiceOwnedAccountSource, VoiceCredentialStore voiceCredentialStore, MigrationMarker.None none, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceCatalogStore, voiceAccountResolver, voiceAdapterRegistry, voiceOwnedAccountSource, (i & 16) != 0 ? null : voiceCredentialStore, (i & 32) != 0 ? MigrationMarker.None.INSTANCE : none);
    }

    public final VoiceModelError getMigrationError() {
        return this.migrationError;
    }

    public final void migrateLegacy(LegacyVoiceSnapshotSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.legacySource = source;
        VoiceCredentialStore voiceCredentialStore = this.credentialStore;
        if (voiceCredentialStore == null) {
            return;
        }
        MigrationResult migrationResultMigrateIfNeeded = new LegacyVoiceMigration(source, this.catalog, voiceCredentialStore).migrateIfNeeded();
        if (migrationResultMigrateIfNeeded instanceof MigrationResult.Migrated) {
            this.migrationMarker.markComplete();
        } else if (migrationResultMigrateIfNeeded instanceof MigrationResult.Failed) {
            this.migrationError = ((MigrationResult.Failed) migrationResultMigrateIfNeeded).getError();
        }
    }

    public final MigrationResult repairCorruptCatalog() {
        LegacyVoiceSnapshotSource legacyVoiceSnapshotSource = this.legacySource;
        if (legacyVoiceSnapshotSource == null) {
            return new MigrationResult.Failed(new VoiceModelError.IncompleteConfig("Legacy voice data is not available for repair"));
        }
        VoiceCredentialStore voiceCredentialStore = this.credentialStore;
        if (voiceCredentialStore == null) {
            return new MigrationResult.Failed(new VoiceModelError.IncompleteConfig("Voice credential store is unavailable"));
        }
        try {
            this.catalog.resetForRepair();
            this.migrationMarker.clear();
            MigrationResult migrationResultMigrateIfNeeded = new LegacyVoiceMigration(legacyVoiceSnapshotSource, this.catalog, voiceCredentialStore).migrateIfNeeded();
            if (migrationResultMigrateIfNeeded instanceof MigrationResult.Migrated) {
                this.migrationError = null;
                this.migrationMarker.markComplete();
            } else if (migrationResultMigrateIfNeeded instanceof MigrationResult.Failed) {
                this.migrationError = ((MigrationResult.Failed) migrationResultMigrateIfNeeded).getError();
            }
            return migrationResultMigrateIfNeeded;
        } catch (Exception e) {
            return new MigrationResult.Failed(VoiceModelError.INSTANCE.from(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SttSelectionController stt_delegate$lambda$3(VoiceModelEnvironment voiceModelEnvironment) {
        return new SttSelectionController(voiceModelEnvironment);
    }

    public final SttSelectionController getStt() {
        return (SttSelectionController) this.stt.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TtsSelectionController tts_delegate$lambda$4(VoiceModelEnvironment voiceModelEnvironment) {
        return new TtsSelectionController(voiceModelEnvironment);
    }

    public final TtsSelectionController getTts() {
        return (TtsSelectionController) this.tts.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RealtimeSelectionController realtime_delegate$lambda$5(VoiceModelEnvironment voiceModelEnvironment) {
        return new RealtimeSelectionController(voiceModelEnvironment);
    }

    public final RealtimeSelectionController getRealtime() {
        return (RealtimeSelectionController) this.realtime.getValue();
    }

    /* JADX INFO: compiled from: VoiceModelEnvironment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment$Companion;", "", "<init>", "()V", "shared", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "get", "context", "Landroid/content/Context;", "create", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceModelEnvironment get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            VoiceModelEnvironment voiceModelEnvironment = VoiceModelEnvironment.shared;
            if (voiceModelEnvironment == null) {
                synchronized (this) {
                    voiceModelEnvironment = VoiceModelEnvironment.shared;
                    if (voiceModelEnvironment == null) {
                        Companion companion = VoiceModelEnvironment.INSTANCE;
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        VoiceModelEnvironment voiceModelEnvironmentCreate = companion.create(applicationContext);
                        Companion companion2 = VoiceModelEnvironment.INSTANCE;
                        VoiceModelEnvironment.shared = voiceModelEnvironmentCreate;
                        voiceModelEnvironment = voiceModelEnvironmentCreate;
                    }
                }
            }
            return voiceModelEnvironment;
        }

        private final VoiceModelEnvironment create(Context context) {
            final SharedPreferences sharedPreferences = context.getSharedPreferences("mika_voice_model_catalog", 0);
            VoiceCatalogBackend voiceCatalogBackend = new VoiceCatalogBackend() { // from class: com.wangzan101.mika.voice.model.VoiceModelEnvironment$Companion$create$backend$1
                @Override // com.wangzan101.mika.voice.model.VoiceCatalogBackend
                public String read() {
                    return sharedPreferences.getString("snapshot", null);
                }

                @Override // com.wangzan101.mika.voice.model.VoiceCatalogBackend
                public boolean write(String value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    return sharedPreferences.edit().putString("snapshot", value).commit();
                }

                @Override // com.wangzan101.mika.voice.model.VoiceCatalogBackend
                public void clear() {
                    sharedPreferences.edit().remove("snapshot").apply();
                }
            };
            VoiceCredentialStore voiceCredentialStoreCreate = VoiceCredentialStore.INSTANCE.create(context);
            VoiceCredentialStore voiceCredentialStore = voiceCredentialStoreCreate;
            return new VoiceModelEnvironment(new VoiceCatalogStore(voiceCatalogBackend, sharedPreferences.getBoolean("migration_complete", false)), new VoiceAccountResolver(ProviderStore.INSTANCE.get(context), voiceCredentialStore), new VoiceAdapterRegistry(null, null, null, 7, null), voiceCredentialStore, voiceCredentialStoreCreate, new MigrationMarker() { // from class: com.wangzan101.mika.voice.model.VoiceModelEnvironment$Companion$create$marker$1
                @Override // com.wangzan101.mika.voice.model.MigrationMarker
                public void markComplete() {
                    sharedPreferences.edit().putBoolean("migration_complete", true).commit();
                }

                @Override // com.wangzan101.mika.voice.model.MigrationMarker
                public void clear() {
                    sharedPreferences.edit().remove("migration_complete").apply();
                }
            });
        }
    }
}
