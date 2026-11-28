package com.wangzan101.mika.backup;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: BackupEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002<=B\u0095\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r0\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0004\b\u0011\u0010\u0012B«\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012 \u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0018\u00010\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J!\u0010*\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r0\rHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u001b\u0010,\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\rHÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u009f\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r0\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u0003HÖ\u0001J\t\u00103\u001a\u00020\u0005HÖ\u0001J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR)\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR#\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001f¨\u0006>"}, d2 = {"Lcom/wangzan101/mika/backup/BackupManifest;", "", "formatVersion", "", "appVersionName", "", "appVersionCode", "", "exportedAtEpochMs", "entries", "", "Lcom/wangzan101/mika/backup/BackupEntryInfo;", "decryptedPrefs", "", "skippedProviderKeys", "skippedPrefs", "excluded", "<init>", "(ILjava/lang/String;JJLjava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;JJLjava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFormatVersion", "()I", "getAppVersionName", "()Ljava/lang/String;", "getAppVersionCode", "()J", "getExportedAtEpochMs", "getEntries", "()Ljava/util/List;", "getDecryptedPrefs", "()Ljava/util/Map;", "getSkippedProviderKeys", "getSkippedPrefs", "getExcluded", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "Companion", "$serializer", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupManifest {
    public static final int CURRENT_FORMAT_VERSION = 1;
    private final long appVersionCode;
    private final String appVersionName;
    private final Map<String, Map<String, String>> decryptedPrefs;
    private final List<BackupEntryInfo> entries;
    private final List<String> excluded;
    private final long exportedAtEpochMs;
    private final int formatVersion;
    private final Map<String, List<String>> skippedPrefs;
    private final List<String> skippedProviderKeys;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.backup.BackupManifest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BackupManifest._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.backup.BackupManifest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BackupManifest._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.backup.BackupManifest$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BackupManifest._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.backup.BackupManifest$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BackupManifest._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.backup.BackupManifest$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BackupManifest._childSerializers$_anonymous_$3();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(BackupEntryInfo$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, new ArrayListSerializer(StringSerializer.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFormatVersion() {
        return this.formatVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppVersionName() {
        return this.appVersionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getAppVersionCode() {
        return this.appVersionCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getExportedAtEpochMs() {
        return this.exportedAtEpochMs;
    }

    public final List<BackupEntryInfo> component5() {
        return this.entries;
    }

    public final Map<String, Map<String, String>> component6() {
        return this.decryptedPrefs;
    }

    public final List<String> component7() {
        return this.skippedProviderKeys;
    }

    public final Map<String, List<String>> component8() {
        return this.skippedPrefs;
    }

    public final List<String> component9() {
        return this.excluded;
    }

    public final BackupManifest copy(int formatVersion, String appVersionName, long appVersionCode, long exportedAtEpochMs, List<BackupEntryInfo> entries, Map<String, ? extends Map<String, String>> decryptedPrefs, List<String> skippedProviderKeys, Map<String, ? extends List<String>> skippedPrefs, List<String> excluded) {
        Intrinsics.checkNotNullParameter(appVersionName, "appVersionName");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(decryptedPrefs, "decryptedPrefs");
        Intrinsics.checkNotNullParameter(skippedProviderKeys, "skippedProviderKeys");
        Intrinsics.checkNotNullParameter(skippedPrefs, "skippedPrefs");
        Intrinsics.checkNotNullParameter(excluded, "excluded");
        return new BackupManifest(formatVersion, appVersionName, appVersionCode, exportedAtEpochMs, entries, decryptedPrefs, skippedProviderKeys, skippedPrefs, excluded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupManifest)) {
            return false;
        }
        BackupManifest backupManifest = (BackupManifest) other;
        return this.formatVersion == backupManifest.formatVersion && Intrinsics.areEqual(this.appVersionName, backupManifest.appVersionName) && this.appVersionCode == backupManifest.appVersionCode && this.exportedAtEpochMs == backupManifest.exportedAtEpochMs && Intrinsics.areEqual(this.entries, backupManifest.entries) && Intrinsics.areEqual(this.decryptedPrefs, backupManifest.decryptedPrefs) && Intrinsics.areEqual(this.skippedProviderKeys, backupManifest.skippedProviderKeys) && Intrinsics.areEqual(this.skippedPrefs, backupManifest.skippedPrefs) && Intrinsics.areEqual(this.excluded, backupManifest.excluded);
    }

    public int hashCode() {
        return (((((((((((((((Integer.hashCode(this.formatVersion) * 31) + this.appVersionName.hashCode()) * 31) + Long.hashCode(this.appVersionCode)) * 31) + Long.hashCode(this.exportedAtEpochMs)) * 31) + this.entries.hashCode()) * 31) + this.decryptedPrefs.hashCode()) * 31) + this.skippedProviderKeys.hashCode()) * 31) + this.skippedPrefs.hashCode()) * 31) + this.excluded.hashCode();
    }

    public String toString() {
        return "BackupManifest(formatVersion=" + this.formatVersion + ", appVersionName=" + this.appVersionName + ", appVersionCode=" + this.appVersionCode + ", exportedAtEpochMs=" + this.exportedAtEpochMs + ", entries=" + this.entries + ", decryptedPrefs=" + this.decryptedPrefs + ", skippedProviderKeys=" + this.skippedProviderKeys + ", skippedPrefs=" + this.skippedPrefs + ", excluded=" + this.excluded + ")";
    }

    public /* synthetic */ BackupManifest(int i, int i2, String str, long j, long j2, List list, Map map, List list2, Map map2, List list3, SerializationConstructorMarker serializationConstructorMarker) {
        if (30 != (i & 30)) {
            PluginExceptionsKt.throwMissingFieldException(i, 30, BackupManifest$$serializer.INSTANCE.getDescriptor());
        }
        this.formatVersion = (i & 1) == 0 ? 1 : i2;
        this.appVersionName = str;
        this.appVersionCode = j;
        this.exportedAtEpochMs = j2;
        this.entries = list;
        if ((i & 32) == 0) {
            this.decryptedPrefs = MapsKt.emptyMap();
        } else {
            this.decryptedPrefs = map;
        }
        if ((i & 64) == 0) {
            this.skippedProviderKeys = CollectionsKt.emptyList();
        } else {
            this.skippedProviderKeys = list2;
        }
        if ((i & 128) == 0) {
            this.skippedPrefs = MapsKt.emptyMap();
        } else {
            this.skippedPrefs = map2;
        }
        if ((i & 256) == 0) {
            this.excluded = CollectionsKt.emptyList();
        } else {
            this.excluded = list3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(BackupManifest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.formatVersion != 1) {
            output.encodeIntElement(serialDesc, 0, self.formatVersion);
        }
        output.encodeStringElement(serialDesc, 1, self.appVersionName);
        output.encodeLongElement(serialDesc, 2, self.appVersionCode);
        output.encodeLongElement(serialDesc, 3, self.exportedAtEpochMs);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.entries);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.decryptedPrefs, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.decryptedPrefs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.skippedProviderKeys, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.skippedProviderKeys);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.skippedPrefs, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.skippedPrefs);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && Intrinsics.areEqual(self.excluded, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.excluded);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BackupManifest(int i, String appVersionName, long j, long j2, List<BackupEntryInfo> entries, Map<String, ? extends Map<String, String>> decryptedPrefs, List<String> skippedProviderKeys, Map<String, ? extends List<String>> skippedPrefs, List<String> excluded) {
        Intrinsics.checkNotNullParameter(appVersionName, "appVersionName");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(decryptedPrefs, "decryptedPrefs");
        Intrinsics.checkNotNullParameter(skippedProviderKeys, "skippedProviderKeys");
        Intrinsics.checkNotNullParameter(skippedPrefs, "skippedPrefs");
        Intrinsics.checkNotNullParameter(excluded, "excluded");
        this.formatVersion = i;
        this.appVersionName = appVersionName;
        this.appVersionCode = j;
        this.exportedAtEpochMs = j2;
        this.entries = entries;
        this.decryptedPrefs = decryptedPrefs;
        this.skippedProviderKeys = skippedProviderKeys;
        this.skippedPrefs = skippedPrefs;
        this.excluded = excluded;
    }

    public final int getFormatVersion() {
        return this.formatVersion;
    }

    public final String getAppVersionName() {
        return this.appVersionName;
    }

    public final long getAppVersionCode() {
        return this.appVersionCode;
    }

    public final long getExportedAtEpochMs() {
        return this.exportedAtEpochMs;
    }

    public final List<BackupEntryInfo> getEntries() {
        return this.entries;
    }

    public /* synthetic */ BackupManifest(int i, String str, long j, long j2, List list, Map map, List list2, Map map2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, str, j, j2, list, (i2 & 32) != 0 ? MapsKt.emptyMap() : map, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 128) != 0 ? MapsKt.emptyMap() : map2, (i2 & 256) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final Map<String, Map<String, String>> getDecryptedPrefs() {
        return this.decryptedPrefs;
    }

    public final List<String> getSkippedProviderKeys() {
        return this.skippedProviderKeys;
    }

    public final Map<String, List<String>> getSkippedPrefs() {
        return this.skippedPrefs;
    }

    public final List<String> getExcluded() {
        return this.excluded;
    }

    /* JADX INFO: compiled from: BackupEngine.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/backup/BackupManifest$Companion;", "", "<init>", "()V", "CURRENT_FORMAT_VERSION", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/backup/BackupManifest;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<BackupManifest> serializer() {
            return BackupManifest$$serializer.INSTANCE;
        }
    }
}
