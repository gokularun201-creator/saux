package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: VoiceCatalogStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\u001c\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cJ\u000e\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aJ\u0014\u0010!\u001a\u00020\u00122\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0#J\u000e\u0010$\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010)\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u001a\u0010*\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010+\u001a\u00020\u001aJG\u0010,\u001a\u00020\u00122\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00104\u001a\u0004\u0018\u000102¢\u0006\u0002\u00105J,\u00106\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.2\b\u00107\u001a\u0004\u0018\u00010\u001f2\b\u00108\u001a\u0004\u0018\u00010\u001f2\u0006\u00109\u001a\u00020\u001aJ \u0010:\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020<2\b\b\u0002\u0010=\u001a\u00020\u001aJ\u0018\u0010>\u001a\u00020<2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010=\u001a\u00020\u001aJ\u000e\u0010?\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010@\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\fJ\u0006\u0010B\u001a\u00020\u0012J&\u0010C\u001a\u00020\u00122\b\b\u0002\u0010D\u001a\u00020\u00052\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0FH\u0002J\u0010\u0010G\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010H\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\fH\u0002J\u001e\u0010I\u001a\u00020\u00122\u0006\u0010&\u001a\u00020'2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cH\u0002J(\u0010J\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010K\u001a\u00020L2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cH\u0002J&\u0010M\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020L2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cH\u0002J\u001e\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020O2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cH\u0002J\u001a\u0010Q\u001a\u00020\u0005*\u00020\u001f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001cH\u0002J\u001c\u0010R\u001a\u00020\u0005*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010S\u001a\u00020\u001aH\u0002J\u0016\u0010T\u001a\u0004\u0018\u00010\u0001*\u00020\u00172\u0006\u0010K\u001a\u00020LH\u0002J\u0014\u0010U\u001a\u0004\u0018\u00010\u00012\b\u0010T\u001a\u0004\u0018\u00010\u0001H\u0002J\u0010\u0010V\u001a\u00020\u00052\u0006\u0010W\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u00020X2\u0006\u0010W\u001a\u00020XH\u0002J&\u0010Z\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020X2\u0006\u0010[\u001a\u00020\u001a2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006^"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "", "backend", "Lcom/wangzan101/mika/voice/model/VoiceCatalogBackend;", "migrated", "", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogBackend;Z)V", "json", "Lkotlinx/serialization/json/Json;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "upsertService", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/model/VoiceService;", "upsertModel", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", "replaceModels", "serviceId", "", "models", "", "deleteModel", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "deleteService", "deleteServices", "serviceIds", "", "invalidateVerification", "setSttSelection", "selection", "Lcom/wangzan101/mika/voice/model/SttSelection;", "setTtsSelection", "setRealtimeSelection", "setCallRealtimeSelection", "speaker", "setCallStyle", "engine", "Lcom/wangzan101/mika/voice/model/CallEngine;", "think", "Lcom/wangzan101/mika/voice/model/ThinkModel;", "silenceMs", "", "bargeIn", "idleMinutes", "(Lcom/wangzan101/mika/voice/model/CallEngine;Lcom/wangzan101/mika/voice/model/ThinkModel;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "setPhoneVoice", "stt", "tts", "ttsVoice", "markVerification", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/voice/model/VoiceVerification;", "scope", "verification", "requireModel", "replaceAfterMigration", "snapshot", "resetForRepair", "commit", "allowPreMigrationReplacement", "transform", "Lkotlin/Function1;", "readSnapshot", "validate", "validateSelection", "validateOptionalSelection", PluginManifest.KIND_CAPABILITY, "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "validateRef", "pruneSelections", "Lcom/wangzan101/mika/voice/model/VoiceSelections;", "selections", "selectable", "sameIdentity", "id", "binding", "verificationIdentity", "hasUnsupportedSchema", "root", "Lkotlinx/serialization/json/JsonObject;", "withoutUnknownProtocols", "unknownProtocol", "field", "protocols", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCatalogStore {
    private final VoiceCatalogBackend backend;
    private final Json json;
    private final MutableStateFlow<VoiceCatalogSnapshot> mutable;
    private final StateFlow<VoiceCatalogSnapshot> state;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final VoiceModelRef SYSTEM_STT_REF = new VoiceModelRef("android-system", "system-stt", VoiceCapability.STT);
    private static final VoiceModelRef SYSTEM_TTS_REF = new VoiceModelRef("android-system", "system-tts", VoiceCapability.TTS);

    /* JADX INFO: compiled from: VoiceCatalogStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VoiceCapability.values().length];
            try {
                iArr[VoiceCapability.STT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VoiceCapability.TTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VoiceCapability.REALTIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot replaceAfterMigration$lambda$38(VoiceCatalogSnapshot voiceCatalogSnapshot, VoiceCatalogSnapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return voiceCatalogSnapshot;
    }

    public VoiceCatalogStore(VoiceCatalogBackend backend, boolean z) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.backend = backend;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        MutableStateFlow<VoiceCatalogSnapshot> MutableStateFlow = StateFlowKt.MutableStateFlow(readSnapshot(z));
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ VoiceCatalogStore(VoiceCatalogBackend voiceCatalogBackend, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voiceCatalogBackend, (i & 2) != 0 ? false : z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<VoiceCatalogSnapshot> getState() {
        return this.state;
    }

    public final synchronized void upsertService(final VoiceService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.upsertService$lambda$4(service, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot upsertService$lambda$4(VoiceService voiceService, VoiceCatalogSnapshot current) {
        Object next;
        ArrayList arrayListPlus;
        List<VoiceVerificationRecord> verifications;
        Intrinsics.checkNotNullParameter(current, "current");
        Iterator<T> it = current.getServices().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((VoiceService) next).getId(), voiceService.getId()));
        VoiceService voiceService2 = (VoiceService) next;
        if (voiceService2 == null) {
            arrayListPlus = CollectionsKt.plus((Collection<? extends VoiceService>) current.getServices(), voiceService);
        } else {
            List<VoiceService> services = current.getServices();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(services, 10));
            for (VoiceService voiceService3 : services) {
                if (Intrinsics.areEqual(voiceService3.getId(), voiceService.getId())) {
                    voiceService3 = voiceService;
                }
                arrayList.add(voiceService3);
            }
            arrayListPlus = arrayList;
        }
        List list = arrayListPlus;
        if (Intrinsics.areEqual(voiceService2, voiceService)) {
            verifications = current.getVerifications();
        } else {
            List<VoiceVerificationRecord> verifications2 = current.getVerifications();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : verifications2) {
                if (!Intrinsics.areEqual(((VoiceVerificationRecord) obj).getRef().getServiceId(), voiceService.getId())) {
                    arrayList2.add(obj);
                }
            }
            verifications = arrayList2;
        }
        return current.copy((63 & 1) != 0 ? current.schemaVersion : 0, (63 & 2) != 0 ? current.services : list, (63 & 4) != 0 ? current.models : null, (63 & 8) != 0 ? current.selections : null, (63 & 16) != 0 ? current.verifications : verifications, (63 & 32) != 0 ? current.legacyMigrationComplete : false, (63 & 64) != 0 ? current.error : null, (63 & 128) != 0 ? current.rawSnapshot : null);
    }

    public final synchronized void upsertModel(final VoiceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.upsertModel$lambda$8(model, this, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot upsertModel$lambda$8(VoiceModel voiceModel, VoiceCatalogStore voiceCatalogStore, VoiceCatalogSnapshot current) {
        Object next;
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(current, "current");
        Iterator<T> it = current.getModels().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!voiceCatalogStore.sameIdentity((VoiceModel) next, voiceModel.getServiceId(), voiceModel.getId()));
        VoiceModel voiceModel2 = (VoiceModel) next;
        if (voiceModel2 == null) {
            arrayListPlus = CollectionsKt.plus((Collection<? extends VoiceModel>) current.getModels(), voiceModel);
        } else {
            List<VoiceModel> models = current.getModels();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(models, 10));
            for (VoiceModel voiceModel3 : models) {
                if (voiceCatalogStore.sameIdentity(voiceModel3, voiceModel.getServiceId(), voiceModel.getId())) {
                    voiceModel3 = voiceModel;
                }
                arrayList.add(voiceModel3);
            }
            arrayListPlus = arrayList;
        }
        VoiceSelections voiceSelectionsPruneSelections = voiceCatalogStore.pruneSelections(current.getSelections(), arrayListPlus);
        List<VoiceVerificationRecord> verifications = current.getVerifications();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : verifications) {
            VoiceVerificationRecord voiceVerificationRecord = (VoiceVerificationRecord) obj;
            if ((Intrinsics.areEqual(voiceVerificationRecord.getRef().getServiceId(), voiceModel.getServiceId()) && Intrinsics.areEqual(voiceVerificationRecord.getRef().getModelId(), voiceModel.getId())) ? Intrinsics.areEqual(voiceCatalogStore.verificationIdentity(voiceModel2 != null ? voiceCatalogStore.binding(voiceModel2, voiceVerificationRecord.getRef().getCapability()) : null), voiceCatalogStore.verificationIdentity(voiceCatalogStore.binding(voiceModel, voiceVerificationRecord.getRef().getCapability()))) : true) {
                arrayList2.add(obj);
            }
        }
        return current.copy((63 & 1) != 0 ? current.schemaVersion : 0, (63 & 2) != 0 ? current.services : null, (63 & 4) != 0 ? current.models : arrayListPlus, (63 & 8) != 0 ? current.selections : voiceSelectionsPruneSelections, (63 & 16) != 0 ? current.verifications : arrayList2, (63 & 32) != 0 ? current.legacyMigrationComplete : false, (63 & 64) != 0 ? current.error : null, (63 & 128) != 0 ? current.rawSnapshot : null);
    }

    public final synchronized void replaceModels(final String serviceId, final List<VoiceModel> models) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(models, "models");
        List<VoiceModel> list = models;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(((VoiceModel) it.next()).getServiceId(), serviceId)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        }
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.replaceModels$lambda$15(models, this, serviceId, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot replaceModels$lambda$15(List list, VoiceCatalogStore voiceCatalogStore, String str, VoiceCatalogSnapshot current) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(current, "current");
        List<VoiceModel> models = current.getModels();
        ArrayList arrayList = new ArrayList();
        for (Object obj : models) {
            if (Intrinsics.areEqual(((VoiceModel) obj).getServiceId(), str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj2 : arrayList2) {
            linkedHashMap.put(((VoiceModel) obj2).getId(), obj2);
        }
        List<VoiceModel> models2 = current.getModels();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : models2) {
            if (!Intrinsics.areEqual(((VoiceModel) obj3).getServiceId(), str)) {
                arrayList3.add(obj3);
            }
        }
        List list2 = list;
        List<VoiceModel> listPlus = CollectionsKt.plus((Collection) arrayList3, (Iterable) list2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj4 : list2) {
            linkedHashMap2.put(((VoiceModel) obj4).getId(), obj4);
        }
        VoiceSelections voiceSelectionsPruneSelections = voiceCatalogStore.pruneSelections(current.getSelections(), listPlus);
        List<VoiceVerificationRecord> verifications = current.getVerifications();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj5 : verifications) {
            VoiceVerificationRecord voiceVerificationRecord = (VoiceVerificationRecord) obj5;
            if (Intrinsics.areEqual(voiceVerificationRecord.getRef().getServiceId(), str)) {
                VoiceModel voiceModel = (VoiceModel) linkedHashMap2.get(voiceVerificationRecord.getRef().getModelId());
                if (voiceModel == null) {
                    zAreEqual = false;
                } else {
                    VoiceModel voiceModel2 = (VoiceModel) linkedHashMap.get(voiceVerificationRecord.getRef().getModelId());
                    zAreEqual = Intrinsics.areEqual(voiceCatalogStore.verificationIdentity(voiceModel2 != null ? voiceCatalogStore.binding(voiceModel2, voiceVerificationRecord.getRef().getCapability()) : null), voiceCatalogStore.verificationIdentity(voiceCatalogStore.binding(voiceModel, voiceVerificationRecord.getRef().getCapability())));
                }
            } else {
                zAreEqual = true;
            }
            if (zAreEqual) {
                arrayList4.add(obj5);
            }
        }
        return current.copy((63 & 1) != 0 ? current.schemaVersion : 0, (63 & 2) != 0 ? current.services : null, (63 & 4) != 0 ? current.models : listPlus, (63 & 8) != 0 ? current.selections : voiceSelectionsPruneSelections, (63 & 16) != 0 ? current.verifications : arrayList4, (63 & 32) != 0 ? current.legacyMigrationComplete : false, (63 & 64) != 0 ? current.error : null, (63 & 128) != 0 ? current.rawSnapshot : null);
    }

    public final synchronized void deleteModel(final VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.deleteModel$lambda$18(this.f$0, ref, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot deleteModel$lambda$18(VoiceCatalogStore voiceCatalogStore, VoiceModelRef voiceModelRef, VoiceCatalogSnapshot current) {
        Intrinsics.checkNotNullParameter(current, "current");
        List<VoiceModel> models = current.getModels();
        ArrayList arrayList = new ArrayList();
        for (Object obj : models) {
            if (!voiceCatalogStore.sameIdentity((VoiceModel) obj, voiceModelRef.getServiceId(), voiceModelRef.getModelId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        VoiceSelections voiceSelectionsPruneSelections = voiceCatalogStore.pruneSelections(current.getSelections(), arrayList2);
        List<VoiceVerificationRecord> verifications = current.getVerifications();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : verifications) {
            VoiceVerificationRecord voiceVerificationRecord = (VoiceVerificationRecord) obj2;
            if (!Intrinsics.areEqual(voiceVerificationRecord.getRef().getServiceId(), voiceModelRef.getServiceId()) || !Intrinsics.areEqual(voiceVerificationRecord.getRef().getModelId(), voiceModelRef.getModelId())) {
                arrayList3.add(obj2);
            }
        }
        return current.copy((63 & 1) != 0 ? current.schemaVersion : 0, (63 & 2) != 0 ? current.services : null, (63 & 4) != 0 ? current.models : arrayList2, (63 & 8) != 0 ? current.selections : voiceSelectionsPruneSelections, (63 & 16) != 0 ? current.verifications : arrayList3, (63 & 32) != 0 ? current.legacyMigrationComplete : false, (63 & 64) != 0 ? current.error : null, (63 & 128) != 0 ? current.rawSnapshot : null);
    }

    public final synchronized void deleteService(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        deleteServices(SetsKt.setOf(serviceId));
    }

    public final synchronized void deleteServices(final Set<String> serviceIds) {
        Intrinsics.checkNotNullParameter(serviceIds, "serviceIds");
        if (serviceIds.isEmpty()) {
            return;
        }
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.deleteServices$lambda$22(this.f$0, serviceIds, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot deleteServices$lambda$22(VoiceCatalogStore voiceCatalogStore, Set set, VoiceCatalogSnapshot current) {
        Intrinsics.checkNotNullParameter(current, "current");
        List<VoiceService> services = current.getServices();
        ArrayList arrayList = new ArrayList();
        for (Object obj : services) {
            if (!set.contains(((VoiceService) obj).getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<VoiceModel> models = current.getModels();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : models) {
            if (!set.contains(((VoiceModel) obj2).getServiceId())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        VoiceSelections voiceSelectionsPruneSelections = voiceCatalogStore.pruneSelections(current.getSelections(), arrayList4);
        List<VoiceVerificationRecord> verifications = current.getVerifications();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : verifications) {
            if (!set.contains(((VoiceVerificationRecord) obj3).getRef().getServiceId())) {
                arrayList5.add(obj3);
            }
        }
        return current.copy((63 & 1) != 0 ? current.schemaVersion : 0, (63 & 2) != 0 ? current.services : arrayList2, (63 & 4) != 0 ? current.models : arrayList4, (63 & 8) != 0 ? current.selections : voiceSelectionsPruneSelections, (63 & 16) != 0 ? current.verifications : arrayList5, (63 & 32) != 0 ? current.legacyMigrationComplete : false, (63 & 64) != 0 ? current.error : null, (63 & 128) != 0 ? current.rawSnapshot : null);
    }

    public final synchronized void invalidateVerification(final String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.invalidateVerification$lambda$24(serviceId, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot invalidateVerification$lambda$24(String str, VoiceCatalogSnapshot current) {
        Intrinsics.checkNotNullParameter(current, "current");
        List<VoiceVerificationRecord> verifications = current.getVerifications();
        ArrayList arrayList = new ArrayList();
        for (Object obj : verifications) {
            if (!Intrinsics.areEqual(((VoiceVerificationRecord) obj).getRef().getServiceId(), str)) {
                arrayList.add(obj);
            }
        }
        return current.copy((63 & 1) != 0 ? current.schemaVersion : 0, (63 & 2) != 0 ? current.services : null, (63 & 4) != 0 ? current.models : null, (63 & 8) != 0 ? current.selections : null, (63 & 16) != 0 ? current.verifications : arrayList, (63 & 32) != 0 ? current.legacyMigrationComplete : false, (63 & 64) != 0 ? current.error : null, (63 & 128) != 0 ? current.rawSnapshot : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot setSttSelection$lambda$25(SttSelection sttSelection, VoiceCatalogSnapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceSelections selections = it.getSelections();
        return it.copy((63 & 1) != 0 ? it.schemaVersion : 0, (63 & 2) != 0 ? it.services : null, (63 & 4) != 0 ? it.models : null, (63 & 8) != 0 ? it.selections : selections.copy((2016 & 1) != 0 ? selections.stt : sttSelection, (2016 & 2) != 0 ? selections.tts : null, (2016 & 4) != 0 ? selections.realtime : null, (2016 & 8) != 0 ? selections.callRealtime : null, (2016 & 16) != 0 ? selections.callSpeaker : null, (2016 & 32) != 0 ? selections.engine : null, (2016 & 64) != 0 ? selections.think : null, (2016 & 128) != 0 ? selections.silenceMs : 0, (2016 & 256) != 0 ? selections.bargeIn : false, (2016 & 512) != 0 ? selections.idleMinutes : 0, (2016 & 1024) != 0 ? selections.callEngine : null, (2016 & 2048) != 0 ? selections.callStt : null, (2016 & 4096) != 0 ? selections.callTts : null, (2016 & 8192) != 0 ? selections.callTtsVoice : null), (63 & 16) != 0 ? it.verifications : null, (63 & 32) != 0 ? it.legacyMigrationComplete : false, (63 & 64) != 0 ? it.error : null, (63 & 128) != 0 ? it.rawSnapshot : null);
    }

    public final synchronized void setSttSelection(final SttSelection selection) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.setSttSelection$lambda$25(selection, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot setTtsSelection$lambda$26(VoiceModelRef voiceModelRef, VoiceCatalogSnapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceSelections selections = it.getSelections();
        return it.copy((63 & 1) != 0 ? it.schemaVersion : 0, (63 & 2) != 0 ? it.services : null, (63 & 4) != 0 ? it.models : null, (63 & 8) != 0 ? it.selections : selections.copy((2016 & 1) != 0 ? selections.stt : null, (2016 & 2) != 0 ? selections.tts : voiceModelRef, (2016 & 4) != 0 ? selections.realtime : null, (2016 & 8) != 0 ? selections.callRealtime : null, (2016 & 16) != 0 ? selections.callSpeaker : null, (2016 & 32) != 0 ? selections.engine : null, (2016 & 64) != 0 ? selections.think : null, (2016 & 128) != 0 ? selections.silenceMs : 0, (2016 & 256) != 0 ? selections.bargeIn : false, (2016 & 512) != 0 ? selections.idleMinutes : 0, (2016 & 1024) != 0 ? selections.callEngine : null, (2016 & 2048) != 0 ? selections.callStt : null, (2016 & 4096) != 0 ? selections.callTts : null, (2016 & 8192) != 0 ? selections.callTtsVoice : null), (63 & 16) != 0 ? it.verifications : null, (63 & 32) != 0 ? it.legacyMigrationComplete : false, (63 & 64) != 0 ? it.error : null, (63 & 128) != 0 ? it.rawSnapshot : null);
    }

    public final synchronized void setTtsSelection(final VoiceModelRef ref) {
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.setTtsSelection$lambda$26(ref, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot setRealtimeSelection$lambda$27(VoiceModelRef voiceModelRef, VoiceCatalogSnapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceSelections selections = it.getSelections();
        return it.copy((63 & 1) != 0 ? it.schemaVersion : 0, (63 & 2) != 0 ? it.services : null, (63 & 4) != 0 ? it.models : null, (63 & 8) != 0 ? it.selections : selections.copy((2016 & 1) != 0 ? selections.stt : null, (2016 & 2) != 0 ? selections.tts : null, (2016 & 4) != 0 ? selections.realtime : voiceModelRef, (2016 & 8) != 0 ? selections.callRealtime : null, (2016 & 16) != 0 ? selections.callSpeaker : null, (2016 & 32) != 0 ? selections.engine : null, (2016 & 64) != 0 ? selections.think : null, (2016 & 128) != 0 ? selections.silenceMs : 0, (2016 & 256) != 0 ? selections.bargeIn : false, (2016 & 512) != 0 ? selections.idleMinutes : 0, (2016 & 1024) != 0 ? selections.callEngine : null, (2016 & 2048) != 0 ? selections.callStt : null, (2016 & 4096) != 0 ? selections.callTts : null, (2016 & 8192) != 0 ? selections.callTtsVoice : null), (63 & 16) != 0 ? it.verifications : null, (63 & 32) != 0 ? it.legacyMigrationComplete : false, (63 & 64) != 0 ? it.error : null, (63 & 128) != 0 ? it.rawSnapshot : null);
    }

    public final synchronized void setRealtimeSelection(final VoiceModelRef ref) {
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.setRealtimeSelection$lambda$27(ref, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    public static /* synthetic */ void setCallRealtimeSelection$default(VoiceCatalogStore voiceCatalogStore, VoiceModelRef voiceModelRef, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        voiceCatalogStore.setCallRealtimeSelection(voiceModelRef, str);
    }

    public final synchronized void setCallRealtimeSelection(final VoiceModelRef ref, final String speaker) {
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.setCallRealtimeSelection$lambda$28(ref, speaker, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot setCallRealtimeSelection$lambda$28(VoiceModelRef voiceModelRef, String str, VoiceCatalogSnapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceSelections selections = it.getSelections();
        return it.copy((63 & 1) != 0 ? it.schemaVersion : 0, (63 & 2) != 0 ? it.services : null, (63 & 4) != 0 ? it.models : null, (63 & 8) != 0 ? it.selections : selections.copy((2016 & 1) != 0 ? selections.stt : null, (2016 & 2) != 0 ? selections.tts : null, (2016 & 4) != 0 ? selections.realtime : null, (2016 & 8) != 0 ? selections.callRealtime : voiceModelRef, (2016 & 16) != 0 ? selections.callSpeaker : voiceModelRef == null ? "" : StringsKt.trim((CharSequence) str).toString(), (2016 & 32) != 0 ? selections.engine : null, (2016 & 64) != 0 ? selections.think : null, (2016 & 128) != 0 ? selections.silenceMs : 0, (2016 & 256) != 0 ? selections.bargeIn : false, (2016 & 512) != 0 ? selections.idleMinutes : 0, (2016 & 1024) != 0 ? selections.callEngine : null, (2016 & 2048) != 0 ? selections.callStt : null, (2016 & 4096) != 0 ? selections.callTts : null, (2016 & 8192) != 0 ? selections.callTtsVoice : null), (63 & 16) != 0 ? it.verifications : null, (63 & 32) != 0 ? it.legacyMigrationComplete : false, (63 & 64) != 0 ? it.error : null, (63 & 128) != 0 ? it.rawSnapshot : null);
    }

    public static /* synthetic */ void setCallStyle$default(VoiceCatalogStore voiceCatalogStore, CallEngine callEngine, ThinkModel thinkModel, Integer num, Boolean bool, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            callEngine = null;
        }
        if ((i & 2) != 0) {
            thinkModel = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        voiceCatalogStore.setCallStyle(callEngine, thinkModel, num, bool, num2);
    }

    public final synchronized void setCallStyle(final CallEngine engine, final ThinkModel think, final Integer silenceMs, final Boolean bargeIn, final Integer idleMinutes) {
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.setCallStyle$lambda$30(engine, think, silenceMs, bargeIn, idleMinutes, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot setCallStyle$lambda$30(CallEngine callEngine, ThinkModel thinkModel, Integer num, Boolean bool, Integer num2, VoiceCatalogSnapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceSelections selections = it.getSelections();
        CallEngine engine = callEngine == null ? selections.getEngine() : callEngine;
        ThinkModel think = thinkModel == null ? selections.getThink() : thinkModel;
        int iCoerceIn = RangesKt.coerceIn(num != null ? num.intValue() : selections.getSilenceMs(), 500, 4000);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : selections.getBargeIn();
        int iIntValue = num2 != null ? num2.intValue() : selections.getIdleMinutes();
        return it.copy((63 & 1) != 0 ? it.schemaVersion : 0, (63 & 2) != 0 ? it.services : null, (63 & 4) != 0 ? it.models : null, (63 & 8) != 0 ? it.selections : selections.copy((2016 & 1) != 0 ? selections.stt : null, (2016 & 2) != 0 ? selections.tts : null, (2016 & 4) != 0 ? selections.realtime : null, (2016 & 8) != 0 ? selections.callRealtime : null, (2016 & 16) != 0 ? selections.callSpeaker : null, (2016 & 32) != 0 ? selections.engine : engine, (2016 & 64) != 0 ? selections.think : think, (2016 & 128) != 0 ? selections.silenceMs : iCoerceIn, (2016 & 256) != 0 ? selections.bargeIn : zBooleanValue, (2016 & 512) != 0 ? selections.idleMinutes : iIntValue <= 0 ? 0 : RangesKt.coerceIn(iIntValue, 1, 120), (2016 & 1024) != 0 ? selections.callEngine : null, (2016 & 2048) != 0 ? selections.callStt : null, (2016 & 4096) != 0 ? selections.callTts : null, (2016 & 8192) != 0 ? selections.callTtsVoice : null), (63 & 16) != 0 ? it.verifications : null, (63 & 32) != 0 ? it.legacyMigrationComplete : false, (63 & 64) != 0 ? it.error : null, (63 & 128) != 0 ? it.rawSnapshot : null);
    }

    public final synchronized void setPhoneVoice(final CallEngine engine, final VoiceModelRef stt, final VoiceModelRef tts, final String ttsVoice) {
        Intrinsics.checkNotNullParameter(ttsVoice, "ttsVoice");
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.setPhoneVoice$lambda$31(engine, stt, tts, ttsVoice, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot setPhoneVoice$lambda$31(CallEngine callEngine, VoiceModelRef voiceModelRef, VoiceModelRef voiceModelRef2, String str, VoiceCatalogSnapshot it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceSelections selections = it.getSelections();
        return it.copy((63 & 1) != 0 ? it.schemaVersion : 0, (63 & 2) != 0 ? it.services : null, (63 & 4) != 0 ? it.models : null, (63 & 8) != 0 ? it.selections : selections.copy((2016 & 1) != 0 ? selections.stt : null, (2016 & 2) != 0 ? selections.tts : null, (2016 & 4) != 0 ? selections.realtime : null, (2016 & 8) != 0 ? selections.callRealtime : null, (2016 & 16) != 0 ? selections.callSpeaker : null, (2016 & 32) != 0 ? selections.engine : null, (2016 & 64) != 0 ? selections.think : null, (2016 & 128) != 0 ? selections.silenceMs : 0, (2016 & 256) != 0 ? selections.bargeIn : false, (2016 & 512) != 0 ? selections.idleMinutes : 0, (2016 & 1024) != 0 ? selections.callEngine : callEngine, (2016 & 2048) != 0 ? selections.callStt : voiceModelRef, (2016 & 4096) != 0 ? selections.callTts : voiceModelRef2, (2016 & 8192) != 0 ? selections.callTtsVoice : voiceModelRef2 == null ? "" : StringsKt.trim((CharSequence) str).toString()), (63 & 16) != 0 ? it.verifications : null, (63 & 32) != 0 ? it.legacyMigrationComplete : false, (63 & 64) != 0 ? it.error : null, (63 & 128) != 0 ? it.rawSnapshot : null);
    }

    public static /* synthetic */ void markVerification$default(VoiceCatalogStore voiceCatalogStore, VoiceModelRef voiceModelRef, VoiceVerification voiceVerification, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        voiceCatalogStore.markVerification(voiceModelRef, voiceVerification, str);
    }

    public final synchronized void markVerification(final VoiceModelRef ref, final VoiceVerification status, final String scope) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(scope, "scope");
        commit$default(this, false, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.markVerification$lambda$33(status, ref, scope, (VoiceCatalogSnapshot) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCatalogSnapshot markVerification$lambda$33(VoiceVerification voiceVerification, VoiceModelRef voiceModelRef, String str, VoiceCatalogSnapshot current) {
        Intrinsics.checkNotNullParameter(current, "current");
        List<VoiceVerificationRecord> verifications = current.getVerifications();
        ArrayList arrayList = new ArrayList();
        for (Object obj : verifications) {
            VoiceVerificationRecord voiceVerificationRecord = (VoiceVerificationRecord) obj;
            if (!Intrinsics.areEqual(voiceVerificationRecord.getRef(), voiceModelRef) || !Intrinsics.areEqual(voiceVerificationRecord.getScope(), str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        return current.copy((63 & 1) != 0 ? current.schemaVersion : 0, (63 & 2) != 0 ? current.services : null, (63 & 4) != 0 ? current.models : null, (63 & 8) != 0 ? current.selections : null, (63 & 16) != 0 ? current.verifications : voiceVerification == VoiceVerification.Unverified ? arrayList2 : CollectionsKt.plus((Collection<? extends VoiceVerificationRecord>) arrayList2, new VoiceVerificationRecord(voiceModelRef, voiceVerification, str)), (63 & 32) != 0 ? current.legacyMigrationComplete : false, (63 & 64) != 0 ? current.error : null, (63 & 128) != 0 ? current.rawSnapshot : null);
    }

    public static /* synthetic */ VoiceVerification verification$default(VoiceCatalogStore voiceCatalogStore, VoiceModelRef voiceModelRef, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return voiceCatalogStore.verification(voiceModelRef, str);
    }

    public final VoiceVerification verification(VoiceModelRef ref, String scope) {
        Object next;
        VoiceVerification status;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Iterator<T> it = this.state.getValue().getVerifications().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VoiceVerificationRecord voiceVerificationRecord = (VoiceVerificationRecord) next;
            if (Intrinsics.areEqual(voiceVerificationRecord.getRef(), ref) && Intrinsics.areEqual(voiceVerificationRecord.getScope(), scope)) {
                break;
            }
        }
        VoiceVerificationRecord voiceVerificationRecord2 = (VoiceVerificationRecord) next;
        return (voiceVerificationRecord2 == null || (status = voiceVerificationRecord2.getStatus()) == null) ? VoiceVerification.Unverified : status;
    }

    public final VoiceModel requireModel(VoiceModelRef ref) {
        Object next;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Iterator<T> it = this.state.getValue().getModels().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!sameIdentity((VoiceModel) next, ref.getServiceId(), ref.getModelId()));
        VoiceModel voiceModel = (VoiceModel) next;
        if (voiceModel == null) {
            throw new IllegalArgumentException("Voice model is not registered".toString());
        }
        if (binding(voiceModel, ref.getCapability()) != null) {
            return voiceModel;
        }
        throw new IllegalArgumentException(("Voice model does not support " + ref.getCapability()).toString());
    }

    public final synchronized void replaceAfterMigration(final VoiceCatalogSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        commit(true, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogStore$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCatalogStore.replaceAfterMigration$lambda$38(snapshot, (VoiceCatalogSnapshot) obj);
            }
        });
    }

    public final synchronized void resetForRepair() {
        if (this.mutable.getValue().getError() == null) {
            throw new IllegalStateException("Voice catalog is readable; refusing to reset".toString());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCatalogStore voiceCatalogStore = this;
            this.backend.clear();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        this.mutable.setValue(new VoiceCatalogSnapshot(0, null, null, null, null, false, null, null, 223, null));
    }

    static /* synthetic */ void commit$default(VoiceCatalogStore voiceCatalogStore, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        voiceCatalogStore.commit(z, function1);
    }

    private final void commit(boolean allowPreMigrationReplacement, Function1<? super VoiceCatalogSnapshot, VoiceCatalogSnapshot> transform) {
        Object objM9749constructorimpl;
        VoiceCatalogSnapshot value = this.mutable.getValue();
        if (value.getError() != null && (!allowPreMigrationReplacement || value.getLegacyMigrationComplete())) {
            throw new IllegalStateException("Voice catalog is not readable".toString());
        }
        VoiceCatalogSnapshot voiceCatalogSnapshotInvoke = transform.invoke(value);
        VoiceCatalogSnapshot voiceCatalogSnapshotCopy = voiceCatalogSnapshotInvoke.copy((63 & 1) != 0 ? voiceCatalogSnapshotInvoke.schemaVersion : 0, (63 & 2) != 0 ? voiceCatalogSnapshotInvoke.services : null, (63 & 4) != 0 ? voiceCatalogSnapshotInvoke.models : null, (63 & 8) != 0 ? voiceCatalogSnapshotInvoke.selections : null, (63 & 16) != 0 ? voiceCatalogSnapshotInvoke.verifications : null, (63 & 32) != 0 ? voiceCatalogSnapshotInvoke.legacyMigrationComplete : false, (63 & 64) != 0 ? voiceCatalogSnapshotInvoke.error : null, (63 & 128) != 0 ? voiceCatalogSnapshotInvoke.rawSnapshot : null);
        validate(voiceCatalogSnapshotCopy);
        Json json = this.json;
        json.getSerializersModule();
        String strEncodeToString = json.encodeToString(VoiceCatalogSnapshot.INSTANCE.serializer(), voiceCatalogSnapshotCopy);
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCatalogStore voiceCatalogStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.backend.write(strEncodeToString)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        if (!((Boolean) objM9749constructorimpl).booleanValue()) {
            throw new IllegalStateException("Voice catalog write failed".toString());
        }
        this.mutable.setValue(voiceCatalogSnapshotCopy);
    }

    private final VoiceCatalogSnapshot readSnapshot(boolean migrated) {
        String str;
        try {
            String str2 = this.backend.read();
            try {
                if (str2 == null) {
                    return new VoiceCatalogSnapshot(0, null, null, null, null, migrated, null, null, 223, null);
                }
                JsonObject jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(str2));
                boolean zHasUnsupportedSchema = hasUnsupportedSchema(jsonObject);
                Json json = this.json;
                if (zHasUnsupportedSchema) {
                    jsonObject = withoutUnknownProtocols(jsonObject);
                }
                json.getSerializersModule();
                VoiceCatalogSnapshot voiceCatalogSnapshot = (VoiceCatalogSnapshot) json.decodeFromJsonElement(VoiceCatalogSnapshot.INSTANCE.serializer(), jsonObject);
                if (!zHasUnsupportedSchema) {
                    validate(voiceCatalogSnapshot);
                }
                return voiceCatalogSnapshot.copy((63 & 1) != 0 ? voiceCatalogSnapshot.schemaVersion : 0, (63 & 2) != 0 ? voiceCatalogSnapshot.services : null, (63 & 4) != 0 ? voiceCatalogSnapshot.models : null, (63 & 8) != 0 ? voiceCatalogSnapshot.selections : null, (63 & 16) != 0 ? voiceCatalogSnapshot.verifications : null, (63 & 32) != 0 ? voiceCatalogSnapshot.legacyMigrationComplete : false, (63 & 64) != 0 ? voiceCatalogSnapshot.error : zHasUnsupportedSchema ? VoiceCatalogError.UnsupportedSchema.INSTANCE : null, (63 & 128) != 0 ? voiceCatalogSnapshot.rawSnapshot : zHasUnsupportedSchema ? str2 : null);
            } catch (Exception unused) {
                str = str2;
                return new VoiceCatalogSnapshot(0, null, null, null, null, migrated, VoiceCatalogError.ReadFailed.INSTANCE, str, 31, null);
            }
        } catch (Exception unused2) {
            str = null;
        }
    }

    private final void validate(VoiceCatalogSnapshot snapshot) {
        if (snapshot.getSchemaVersion() != 1) {
            throw new IllegalArgumentException("Unsupported voice catalog schema".toString());
        }
        List<VoiceService> services = snapshot.getServices();
        if (!(services instanceof Collection) || !services.isEmpty()) {
            for (VoiceService voiceService : services) {
                if (StringsKt.isBlank(voiceService.getId()) || StringsKt.isBlank(voiceService.getName())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        }
        List<VoiceService> services2 = snapshot.getServices();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(services2, 10));
        Iterator<T> it = services2.iterator();
        while (it.hasNext()) {
            arrayList.add(((VoiceService) it.next()).getId());
        }
        if (CollectionsKt.distinct(arrayList).size() != snapshot.getServices().size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Iterator<T> it2 = snapshot.getServices().iterator();
        while (it2.hasNext()) {
            VoiceAccount account = ((VoiceService) it2.next()).getAccount();
            if (account instanceof VoiceAccount.ExistingProvider) {
                if (StringsKt.isBlank(((VoiceAccount.ExistingProvider) account).getProviderId())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            } else if (account instanceof VoiceAccount.VoiceOwned) {
                if (StringsKt.isBlank(((VoiceAccount.VoiceOwned) account).getSecretId())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            } else if (!Intrinsics.areEqual(account, VoiceAccount.None.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        List<VoiceService> services3 = snapshot.getServices();
        HashSet hashSet = new HashSet();
        Iterator<T> it3 = services3.iterator();
        while (it3.hasNext()) {
            hashSet.add(((VoiceService) it3.next()).getId());
        }
        HashSet hashSet2 = hashSet;
        List<VoiceModel> models = snapshot.getModels();
        if (!(models instanceof Collection) || !models.isEmpty()) {
            for (VoiceModel voiceModel : models) {
                if (StringsKt.isBlank(voiceModel.getServiceId()) || StringsKt.isBlank(voiceModel.getId()) || StringsKt.isBlank(voiceModel.getDisplayName()) || !hashSet2.contains(voiceModel.getServiceId())) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
        }
        List<VoiceModel> models2 = snapshot.getModels();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(models2, 10));
        for (VoiceModel voiceModel2 : models2) {
            arrayList2.add(TuplesKt.to(voiceModel2.getServiceId(), voiceModel2.getId()));
        }
        if (CollectionsKt.distinct(arrayList2).size() != snapshot.getModels().size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        validateSelection(snapshot.getSelections().getStt(), snapshot.getModels());
        validateOptionalSelection(snapshot.getSelections().getTts(), VoiceCapability.TTS, snapshot.getModels());
        validateOptionalSelection(snapshot.getSelections().getRealtime(), VoiceCapability.REALTIME, snapshot.getModels());
        validateOptionalSelection(snapshot.getSelections().getCallRealtime(), VoiceCapability.REALTIME, snapshot.getModels());
        validateOptionalSelection(snapshot.getSelections().getCallStt(), VoiceCapability.STT, snapshot.getModels());
        validateOptionalSelection(snapshot.getSelections().getCallTts(), VoiceCapability.TTS, snapshot.getModels());
        List<VoiceVerificationRecord> verifications = snapshot.getVerifications();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(verifications, 10));
        for (VoiceVerificationRecord voiceVerificationRecord : verifications) {
            arrayList3.add(TuplesKt.to(voiceVerificationRecord.getRef(), voiceVerificationRecord.getScope()));
        }
        if (CollectionsKt.distinct(arrayList3).size() != snapshot.getVerifications().size()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        for (VoiceVerificationRecord voiceVerificationRecord2 : snapshot.getVerifications()) {
            validateRef(voiceVerificationRecord2.getRef(), voiceVerificationRecord2.getRef().getCapability(), snapshot.getModels());
        }
    }

    private final void validateSelection(SttSelection selection, List<VoiceModel> models) {
        if (selection instanceof SttSelection.Model) {
            validateRef(((SttSelection.Model) selection).getRef(), VoiceCapability.STT, models);
        }
    }

    private final void validateOptionalSelection(VoiceModelRef ref, VoiceCapability capability, List<VoiceModel> models) {
        if (ref != null) {
            validateRef(ref, capability, models);
        }
    }

    private final void validateRef(VoiceModelRef ref, VoiceCapability capability, List<VoiceModel> models) {
        if (ref.getCapability() != capability || StringsKt.isBlank(ref.getServiceId()) || StringsKt.isBlank(ref.getModelId())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (Intrinsics.areEqual(ref, SYSTEM_STT_REF) || Intrinsics.areEqual(ref, SYSTEM_TTS_REF)) {
            return;
        }
        List<VoiceModel> list = models;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (VoiceModel voiceModel : list) {
                if (sameIdentity(voiceModel, ref.getServiceId(), ref.getModelId()) && binding(voiceModel, capability) != null) {
                    return;
                }
            }
        }
        throw new IllegalArgumentException("Voice selection does not resolve to a configured capability".toString());
    }

    private final VoiceSelections pruneSelections(VoiceSelections selections, List<VoiceModel> models) {
        SttSelection stt = selections.getStt();
        SttSelection.Model model = stt instanceof SttSelection.Model ? (SttSelection.Model) stt : null;
        VoiceModelRef ref = model != null ? model.getRef() : null;
        SttSelection stt2 = (ref == null || Intrinsics.areEqual(ref, SYSTEM_STT_REF) || selectable(ref, models)) ? selections.getStt() : SttSelection.Off.INSTANCE;
        VoiceModelRef tts = selections.getTts();
        VoiceModelRef voiceModelRef = (tts == null || !(Intrinsics.areEqual(tts, SYSTEM_TTS_REF) || selectable(tts, models))) ? null : tts;
        VoiceModelRef realtime = selections.getRealtime();
        VoiceModelRef voiceModelRef2 = (realtime == null || !selectable(realtime, models)) ? null : realtime;
        VoiceModelRef callRealtime = selections.getCallRealtime();
        VoiceModelRef voiceModelRef3 = (callRealtime == null || !selectable(callRealtime, models)) ? null : callRealtime;
        VoiceModelRef callRealtime2 = selections.getCallRealtime();
        String callSpeaker = (callRealtime2 == null || !selectable(callRealtime2, models)) ? "" : selections.getCallSpeaker();
        VoiceModelRef callStt = selections.getCallStt();
        VoiceModelRef voiceModelRef4 = (callStt == null || !selectable(callStt, models)) ? null : callStt;
        VoiceModelRef callTts = selections.getCallTts();
        VoiceModelRef voiceModelRef5 = (callTts == null || !(Intrinsics.areEqual(callTts, SYSTEM_TTS_REF) || selectable(callTts, models))) ? null : callTts;
        VoiceModelRef callTts2 = selections.getCallTts();
        return selections.copy((2016 & 1) != 0 ? selections.stt : stt2, (2016 & 2) != 0 ? selections.tts : voiceModelRef, (2016 & 4) != 0 ? selections.realtime : voiceModelRef2, (2016 & 8) != 0 ? selections.callRealtime : voiceModelRef3, (2016 & 16) != 0 ? selections.callSpeaker : callSpeaker, (2016 & 32) != 0 ? selections.engine : null, (2016 & 64) != 0 ? selections.think : null, (2016 & 128) != 0 ? selections.silenceMs : 0, (2016 & 256) != 0 ? selections.bargeIn : false, (2016 & 512) != 0 ? selections.idleMinutes : 0, (2016 & 1024) != 0 ? selections.callEngine : null, (2016 & 2048) != 0 ? selections.callStt : voiceModelRef4, (2016 & 4096) != 0 ? selections.callTts : voiceModelRef5, (2016 & 8192) != 0 ? selections.callTtsVoice : (callTts2 == null || !(Intrinsics.areEqual(callTts2, SYSTEM_TTS_REF) || selectable(callTts2, models))) ? "" : selections.getCallTtsVoice());
    }

    private final boolean selectable(VoiceModelRef voiceModelRef, List<VoiceModel> list) {
        List<VoiceModel> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (VoiceModel voiceModel : list2) {
            if (sameIdentity(voiceModel, voiceModelRef.getServiceId(), voiceModelRef.getModelId()) && binding(voiceModel, voiceModelRef.getCapability()) != null) {
                return true;
            }
        }
        return false;
    }

    private final boolean sameIdentity(VoiceModel voiceModel, String str, String str2) {
        return Intrinsics.areEqual(voiceModel.getServiceId(), str) && Intrinsics.areEqual(voiceModel.getId(), str2);
    }

    private final Object binding(VoiceModel voiceModel, VoiceCapability voiceCapability) {
        int i = WhenMappings.$EnumSwitchMapping$0[voiceCapability.ordinal()];
        if (i == 1) {
            return voiceModel.getStt();
        }
        if (i == 2) {
            return voiceModel.getTts();
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return voiceModel.getRealtime();
    }

    private final Object verificationIdentity(Object binding) {
        if (!(binding instanceof RealtimeBinding)) {
            return binding instanceof TtsBinding ? TtsBinding.copy$default((TtsBinding) binding, null, null, null, "", CollectionsKt.emptyList(), MapsKt.emptyMap(), 7, null) : binding;
        }
        RealtimeBinding realtimeBinding = (RealtimeBinding) binding;
        return new RealtimeBinding(realtimeBinding.getProtocol(), realtimeBinding.getEndpoint(), "");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    private final boolean hasUnsupportedSchema(JsonObject root) {
        boolean z;
        Integer intOrNull;
        Object obj = root.get("schemaVersion");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (((jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) ? 1 : intOrNull.intValue()) != 1) {
            return true;
        }
        Object obj2 = root.get("models");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : jsonArray) {
            if (jsonElement instanceof JsonObject) {
                arrayList.add(jsonElement);
            }
        }
        ArrayList<JsonObject> arrayList2 = arrayList;
        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
            for (JsonObject jsonObject : arrayList2) {
                EnumEntries<SttProtocol> entries = SttProtocol.getEntries();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                Iterator<SttProtocol> it = entries.iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().name());
                }
                if (unknownProtocol(jsonObject, "stt", arrayList3)) {
                    z = true;
                } else {
                    EnumEntries<TtsProtocol> entries2 = TtsProtocol.getEntries();
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
                    Iterator<TtsProtocol> it2 = entries2.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(it2.next().name());
                    }
                    if (unknownProtocol(jsonObject, "tts", arrayList4)) {
                        z = true;
                    } else {
                        EnumEntries<RealtimeProtocol> entries3 = RealtimeProtocol.getEntries();
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries3, 10));
                        Iterator<RealtimeProtocol> it3 = entries3.iterator();
                        while (it3.hasNext()) {
                            arrayList5.add(it3.next().name());
                        }
                        if (unknownProtocol(jsonObject, "realtime", arrayList5)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    private final JsonObject withoutUnknownProtocols(JsonObject root) {
        JsonNull jsonNull;
        Object obj = root.get("models");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return root;
        }
        JsonArray jsonArray2 = jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
        for (JsonObject jsonObject : jsonArray2) {
            JsonObject jsonObject2 = jsonObject instanceof JsonObject ? (JsonObject) jsonObject : null;
            if (jsonObject2 != null) {
                Pair[] pairArr = new Pair[3];
                EnumEntries<SttProtocol> entries = SttProtocol.getEntries();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                Iterator<SttProtocol> it = entries.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next().name());
                }
                pairArr[0] = TuplesKt.to("stt", arrayList2);
                EnumEntries<TtsProtocol> entries2 = TtsProtocol.getEntries();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
                Iterator<TtsProtocol> it2 = entries2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(it2.next().name());
                }
                pairArr[1] = TuplesKt.to("tts", arrayList3);
                EnumEntries<RealtimeProtocol> entries3 = RealtimeProtocol.getEntries();
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries3, 10));
                Iterator<RealtimeProtocol> it3 = entries3.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(it3.next().name());
                }
                pairArr[2] = TuplesKt.to("realtime", arrayList4);
                JsonObject jsonObject3 = jsonObject2;
                List<Pair> listListOf = CollectionsKt.listOf((Object[]) pairArr);
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
                for (Pair pair : listListOf) {
                    String str = (String) pair.component1();
                    if (unknownProtocol(jsonObject2, str, (List) pair.component2()) || (jsonNull = (JsonElement) jsonObject2.get((Object) str)) == null) {
                        jsonNull = JsonNull.INSTANCE;
                    }
                    arrayList5.add(TuplesKt.to(str, jsonNull));
                }
                jsonObject = new JsonObject(MapsKt.plus(jsonObject3, arrayList5));
            }
            arrayList.add(jsonObject);
        }
        return new JsonObject(MapsKt.plus(root, TuplesKt.to("models", new JsonArray(arrayList))));
    }

    private final boolean unknownProtocol(JsonObject model, String field, List<String> protocols) {
        String contentOrNull;
        Object obj = model.get((Object) field);
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            return false;
        }
        Object obj2 = jsonObject.get((Object) "protocol");
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return false;
        }
        return !protocols.contains(contentOrNull);
    }

    /* JADX INFO: compiled from: VoiceCatalogStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCatalogStore$Companion;", "", "<init>", "()V", "SYSTEM_STT_REF", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "getSYSTEM_STT_REF", "()Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "SYSTEM_TTS_REF", "getSYSTEM_TTS_REF", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceModelRef getSYSTEM_STT_REF() {
            return VoiceCatalogStore.SYSTEM_STT_REF;
        }

        public final VoiceModelRef getSYSTEM_TTS_REF() {
            return VoiceCatalogStore.SYSTEM_TTS_REF;
        }
    }
}
