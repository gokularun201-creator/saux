package com.wangzan101.mika.voice.model;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: VoiceCatalog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002?@Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014Be\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0018J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jo\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00103\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0003HÖ\u0001J\t\u00106\u001a\u00020\u0012HÖ\u0001J%\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0002\b>R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010$\u001a\u0004\b(\u0010)¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "", "schemaVersion", "", "services", "", "Lcom/wangzan101/mika/voice/model/VoiceService;", "models", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "selections", "Lcom/wangzan101/mika/voice/model/VoiceSelections;", "verifications", "Lcom/wangzan101/mika/voice/model/VoiceVerificationRecord;", "legacyMigrationComplete", "", "error", "Lcom/wangzan101/mika/voice/model/VoiceCatalogError;", "rawSnapshot", "", "<init>", "(ILjava/util/List;Ljava/util/List;Lcom/wangzan101/mika/voice/model/VoiceSelections;Ljava/util/List;ZLcom/wangzan101/mika/voice/model/VoiceCatalogError;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Ljava/util/List;Lcom/wangzan101/mika/voice/model/VoiceSelections;Ljava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSchemaVersion", "()I", "getServices", "()Ljava/util/List;", "getModels", "getSelections", "()Lcom/wangzan101/mika/voice/model/VoiceSelections;", "getVerifications", "getLegacyMigrationComplete", "()Z", "getError$annotations", "()V", "getError", "()Lcom/wangzan101/mika/voice/model/VoiceCatalogError;", "getRawSnapshot$annotations", "getRawSnapshot", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class VoiceCatalogSnapshot {
    private final VoiceCatalogError error;
    private final boolean legacyMigrationComplete;
    private final List<VoiceModel> models;
    private final String rawSnapshot;
    private final int schemaVersion;
    private final VoiceSelections selections;
    private final List<VoiceService> services;
    private final List<VoiceVerificationRecord> verifications;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogSnapshot$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceCatalogSnapshot._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogSnapshot$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceCatalogSnapshot._childSerializers$_anonymous_$0();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceCatalogSnapshot$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceCatalogSnapshot._childSerializers$_anonymous_$1();
        }
    }), null};

    public VoiceCatalogSnapshot() {
        this(0, null, null, null, null, false, null, null, 255, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(VoiceService$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(VoiceModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(VoiceVerificationRecord$$serializer.INSTANCE);
    }

    @Transient
    public static /* synthetic */ void getError$annotations() {
    }

    @Transient
    public static /* synthetic */ void getRawSnapshot$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    public final List<VoiceService> component2() {
        return this.services;
    }

    public final List<VoiceModel> component3() {
        return this.models;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VoiceSelections getSelections() {
        return this.selections;
    }

    public final List<VoiceVerificationRecord> component5() {
        return this.verifications;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getLegacyMigrationComplete() {
        return this.legacyMigrationComplete;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VoiceCatalogError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRawSnapshot() {
        return this.rawSnapshot;
    }

    public final VoiceCatalogSnapshot copy(int schemaVersion, List<VoiceService> services, List<VoiceModel> models, VoiceSelections selections, List<VoiceVerificationRecord> verifications, boolean legacyMigrationComplete, VoiceCatalogError error, String rawSnapshot) {
        Intrinsics.checkNotNullParameter(services, "services");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(verifications, "verifications");
        return new VoiceCatalogSnapshot(schemaVersion, services, models, selections, verifications, legacyMigrationComplete, error, rawSnapshot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceCatalogSnapshot)) {
            return false;
        }
        VoiceCatalogSnapshot voiceCatalogSnapshot = (VoiceCatalogSnapshot) other;
        return this.schemaVersion == voiceCatalogSnapshot.schemaVersion && Intrinsics.areEqual(this.services, voiceCatalogSnapshot.services) && Intrinsics.areEqual(this.models, voiceCatalogSnapshot.models) && Intrinsics.areEqual(this.selections, voiceCatalogSnapshot.selections) && Intrinsics.areEqual(this.verifications, voiceCatalogSnapshot.verifications) && this.legacyMigrationComplete == voiceCatalogSnapshot.legacyMigrationComplete && Intrinsics.areEqual(this.error, voiceCatalogSnapshot.error) && Intrinsics.areEqual(this.rawSnapshot, voiceCatalogSnapshot.rawSnapshot);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.schemaVersion) * 31) + this.services.hashCode()) * 31) + this.models.hashCode()) * 31) + this.selections.hashCode()) * 31) + this.verifications.hashCode()) * 31) + Boolean.hashCode(this.legacyMigrationComplete)) * 31;
        VoiceCatalogError voiceCatalogError = this.error;
        int iHashCode2 = (iHashCode + (voiceCatalogError == null ? 0 : voiceCatalogError.hashCode())) * 31;
        String str = this.rawSnapshot;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "VoiceCatalogSnapshot(schemaVersion=" + this.schemaVersion + ", services=" + this.services + ", models=" + this.models + ", selections=" + this.selections + ", verifications=" + this.verifications + ", legacyMigrationComplete=" + this.legacyMigrationComplete + ", error=" + this.error + ", rawSnapshot=" + this.rawSnapshot + ")";
    }

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<VoiceCatalogSnapshot> serializer() {
            return VoiceCatalogSnapshot$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VoiceCatalogSnapshot(int i, int i2, List list, List list2, VoiceSelections voiceSelections, List list3, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        this.schemaVersion = (i & 1) == 0 ? 1 : i2;
        this.services = (i & 2) == 0 ? CollectionsKt.emptyList() : list;
        this.models = (i & 4) == 0 ? CollectionsKt.emptyList() : list2;
        this.selections = (i & 8) == 0 ? new VoiceSelections((SttSelection) null, (VoiceModelRef) null, (VoiceModelRef) null, (VoiceModelRef) null, (String) null, (CallEngine) null, (ThinkModel) null, 0, false, 0, (CallEngine) null, (VoiceModelRef) null, (VoiceModelRef) null, (String) null, 16383, (DefaultConstructorMarker) null) : voiceSelections;
        this.verifications = (i & 16) == 0 ? CollectionsKt.emptyList() : list3;
        this.legacyMigrationComplete = (i & 32) == 0 ? false : z;
        this.error = null;
        this.rawSnapshot = null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(VoiceCatalogSnapshot self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.schemaVersion != 1) {
            output.encodeIntElement(serialDesc, 0, self.schemaVersion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.services, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.services);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.models, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.models);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3)) {
            output.encodeSerializableElement(serialDesc, 3, VoiceSelections$$serializer.INSTANCE, self.selections);
        } else {
            CallEngine callEngine = null;
            VoiceModelRef voiceModelRef = null;
            VoiceModelRef voiceModelRef2 = null;
            String str = null;
            if (!Intrinsics.areEqual(self.selections, new VoiceSelections((SttSelection) null, (VoiceModelRef) null, (VoiceModelRef) null, (VoiceModelRef) null, (String) null, (CallEngine) null, (ThinkModel) null, 0, false, (int) (0 == true ? 1 : 0), callEngine, voiceModelRef, voiceModelRef2, str, 16383, (DefaultConstructorMarker) null))) {
                output.encodeSerializableElement(serialDesc, 3, VoiceSelections$$serializer.INSTANCE, self.selections);
            }
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.verifications, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.verifications);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.legacyMigrationComplete) {
            output.encodeBooleanElement(serialDesc, 5, self.legacyMigrationComplete);
        }
    }

    public VoiceCatalogSnapshot(int i, List<VoiceService> services, List<VoiceModel> models, VoiceSelections selections, List<VoiceVerificationRecord> verifications, boolean z, VoiceCatalogError voiceCatalogError, String str) {
        Intrinsics.checkNotNullParameter(services, "services");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(verifications, "verifications");
        this.schemaVersion = i;
        this.services = services;
        this.models = models;
        this.selections = selections;
        this.verifications = verifications;
        this.legacyMigrationComplete = z;
        this.error = voiceCatalogError;
        this.rawSnapshot = str;
    }

    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    public /* synthetic */ VoiceCatalogSnapshot(int i, List list, List list2, VoiceSelections voiceSelections, List list3, boolean z, VoiceCatalogError voiceCatalogError, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        VoiceSelections voiceSelections2;
        int i3 = (i2 & 1) != 0 ? 1 : i;
        List listEmptyList = (i2 & 2) != 0 ? CollectionsKt.emptyList() : list;
        List listEmptyList2 = (i2 & 4) != 0 ? CollectionsKt.emptyList() : list2;
        if ((i2 & 8) != 0) {
            voiceSelections2 = new VoiceSelections((SttSelection) null, (VoiceModelRef) null, (VoiceModelRef) null, (VoiceModelRef) null, (String) null, (CallEngine) null, (ThinkModel) null, 0, false, 0, (CallEngine) null, (VoiceModelRef) null, (VoiceModelRef) null, (String) null, 16383, (DefaultConstructorMarker) null);
        } else {
            voiceSelections2 = voiceSelections;
        }
        this(i3, (List<VoiceService>) listEmptyList, (List<VoiceModel>) listEmptyList2, voiceSelections2, (List<VoiceVerificationRecord>) ((i2 & 16) != 0 ? CollectionsKt.emptyList() : list3), (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : voiceCatalogError, (i2 & 128) == 0 ? str : null);
    }

    public final List<VoiceService> getServices() {
        return this.services;
    }

    public final List<VoiceModel> getModels() {
        return this.models;
    }

    public final VoiceSelections getSelections() {
        return this.selections;
    }

    public final List<VoiceVerificationRecord> getVerifications() {
        return this.verifications;
    }

    public final boolean getLegacyMigrationComplete() {
        return this.legacyMigrationComplete;
    }

    public final VoiceCatalogError getError() {
        return this.error;
    }

    public final String getRawSnapshot() {
        return this.rawSnapshot;
    }
}
