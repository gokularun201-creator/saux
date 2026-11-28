package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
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
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ExportManifest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002FGBi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\u0004\b\u0015\u0010\u0016B\u0089\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0015\u0010\u001aJ\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\t\u00104\u001a\u00020\rHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011HÆ\u0003Jy\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0005HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001J%\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bER\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,¨\u0006H"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportManifest;", "", "format", "", "version", "", "appVersion", "exportedAt", TaskService.EXTRA_CONVERSATION, "Lcom/wangzan101/mika/core/export/ManifestConversation;", "selection", "Lcom/wangzan101/mika/core/export/ManifestSelection;", "content", "Lcom/wangzan101/mika/core/export/ManifestContent;", "counts", "Lcom/wangzan101/mika/core/export/ManifestCounts;", "entries", "", "Lcom/wangzan101/mika/core/export/ManifestEntry;", "warnings", "Lcom/wangzan101/mika/core/export/ManifestWarning;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/ManifestConversation;Lcom/wangzan101/mika/core/export/ManifestSelection;Lcom/wangzan101/mika/core/export/ManifestContent;Lcom/wangzan101/mika/core/export/ManifestCounts;Ljava/util/List;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/ManifestConversation;Lcom/wangzan101/mika/core/export/ManifestSelection;Lcom/wangzan101/mika/core/export/ManifestContent;Lcom/wangzan101/mika/core/export/ManifestCounts;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFormat$annotations", "()V", "getFormat", "()Ljava/lang/String;", "getVersion", "()I", "getAppVersion", "getExportedAt", "getConversation", "()Lcom/wangzan101/mika/core/export/ManifestConversation;", "getSelection", "()Lcom/wangzan101/mika/core/export/ManifestSelection;", "getContent", "()Lcom/wangzan101/mika/core/export/ManifestContent;", "getCounts", "()Lcom/wangzan101/mika/core/export/ManifestCounts;", "getEntries", "()Ljava/util/List;", "getWarnings", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ExportManifest {
    private final String appVersion;
    private final ManifestContent content;
    private final ManifestConversation conversation;
    private final ManifestCounts counts;
    private final List<ManifestEntry> entries;
    private final String exportedAt;
    private final String format;
    private final ManifestSelection selection;
    private final int version;
    private final List<ManifestWarning> warnings;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.export.ExportManifest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExportManifest._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.export.ExportManifest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExportManifest._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ManifestEntry$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(ManifestWarning$$serializer.INSTANCE);
    }

    @SerialName("format")
    public static /* synthetic */ void getFormat$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    public final List<ManifestWarning> component10() {
        return this.warnings;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExportedAt() {
        return this.exportedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ManifestConversation getConversation() {
        return this.conversation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ManifestSelection getSelection() {
        return this.selection;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ManifestContent getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ManifestCounts getCounts() {
        return this.counts;
    }

    public final List<ManifestEntry> component9() {
        return this.entries;
    }

    public final ExportManifest copy(String format, int version, String appVersion, String exportedAt, ManifestConversation conversation, ManifestSelection selection, ManifestContent content, ManifestCounts counts, List<ManifestEntry> entries, List<ManifestWarning> warnings) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(exportedAt, "exportedAt");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(counts, "counts");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(warnings, "warnings");
        return new ExportManifest(format, version, appVersion, exportedAt, conversation, selection, content, counts, entries, warnings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportManifest)) {
            return false;
        }
        ExportManifest exportManifest = (ExportManifest) other;
        return Intrinsics.areEqual(this.format, exportManifest.format) && this.version == exportManifest.version && Intrinsics.areEqual(this.appVersion, exportManifest.appVersion) && Intrinsics.areEqual(this.exportedAt, exportManifest.exportedAt) && Intrinsics.areEqual(this.conversation, exportManifest.conversation) && Intrinsics.areEqual(this.selection, exportManifest.selection) && Intrinsics.areEqual(this.content, exportManifest.content) && Intrinsics.areEqual(this.counts, exportManifest.counts) && Intrinsics.areEqual(this.entries, exportManifest.entries) && Intrinsics.areEqual(this.warnings, exportManifest.warnings);
    }

    public int hashCode() {
        return (((((((((((((((((this.format.hashCode() * 31) + Integer.hashCode(this.version)) * 31) + this.appVersion.hashCode()) * 31) + this.exportedAt.hashCode()) * 31) + this.conversation.hashCode()) * 31) + this.selection.hashCode()) * 31) + this.content.hashCode()) * 31) + this.counts.hashCode()) * 31) + this.entries.hashCode()) * 31) + this.warnings.hashCode();
    }

    public String toString() {
        return "ExportManifest(format=" + this.format + ", version=" + this.version + ", appVersion=" + this.appVersion + ", exportedAt=" + this.exportedAt + ", conversation=" + this.conversation + ", selection=" + this.selection + ", content=" + this.content + ", counts=" + this.counts + ", entries=" + this.entries + ", warnings=" + this.warnings + ")";
    }

    /* JADX INFO: compiled from: ExportManifest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportManifest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/export/ExportManifest;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ExportManifest> serializer() {
            return ExportManifest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ExportManifest(int i, String str, int i2, String str2, String str3, ManifestConversation manifestConversation, ManifestSelection manifestSelection, ManifestContent manifestContent, ManifestCounts manifestCounts, List list, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        if (508 != (i & TarConstants.XSTAR_MAGIC_OFFSET)) {
            PluginExceptionsKt.throwMissingFieldException(i, TarConstants.XSTAR_MAGIC_OFFSET, ExportManifest$$serializer.INSTANCE.getDescriptor());
        }
        this.format = (i & 1) == 0 ? "mika.conversation-export" : str;
        if ((i & 2) == 0) {
            this.version = 1;
        } else {
            this.version = i2;
        }
        this.appVersion = str2;
        this.exportedAt = str3;
        this.conversation = manifestConversation;
        this.selection = manifestSelection;
        this.content = manifestContent;
        this.counts = manifestCounts;
        this.entries = list;
        if ((i & 512) == 0) {
            this.warnings = CollectionsKt.emptyList();
        } else {
            this.warnings = list2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ExportManifest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.format, "mika.conversation-export")) {
            output.encodeStringElement(serialDesc, 0, self.format);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.version != 1) {
            output.encodeIntElement(serialDesc, 1, self.version);
        }
        output.encodeStringElement(serialDesc, 2, self.appVersion);
        output.encodeStringElement(serialDesc, 3, self.exportedAt);
        output.encodeSerializableElement(serialDesc, 4, ManifestConversation$$serializer.INSTANCE, self.conversation);
        output.encodeSerializableElement(serialDesc, 5, ManifestSelection$$serializer.INSTANCE, self.selection);
        output.encodeSerializableElement(serialDesc, 6, ManifestContent$$serializer.INSTANCE, self.content);
        output.encodeSerializableElement(serialDesc, 7, ManifestCounts$$serializer.INSTANCE, self.counts);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.entries);
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && Intrinsics.areEqual(self.warnings, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.warnings);
    }

    public ExportManifest(String format, int i, String appVersion, String exportedAt, ManifestConversation conversation, ManifestSelection selection, ManifestContent content, ManifestCounts counts, List<ManifestEntry> entries, List<ManifestWarning> warnings) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(exportedAt, "exportedAt");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(counts, "counts");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(warnings, "warnings");
        this.format = format;
        this.version = i;
        this.appVersion = appVersion;
        this.exportedAt = exportedAt;
        this.conversation = conversation;
        this.selection = selection;
        this.content = content;
        this.counts = counts;
        this.entries = entries;
        this.warnings = warnings;
    }

    public /* synthetic */ ExportManifest(String str, int i, String str2, String str3, ManifestConversation manifestConversation, ManifestSelection manifestSelection, ManifestContent manifestContent, ManifestCounts manifestCounts, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "mika.conversation-export" : str, (i2 & 2) != 0 ? 1 : i, str2, str3, manifestConversation, manifestSelection, manifestContent, manifestCounts, list, (i2 & 512) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final String getFormat() {
        return this.format;
    }

    public final int getVersion() {
        return this.version;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getExportedAt() {
        return this.exportedAt;
    }

    public final ManifestConversation getConversation() {
        return this.conversation;
    }

    public final ManifestSelection getSelection() {
        return this.selection;
    }

    public final ManifestContent getContent() {
        return this.content;
    }

    public final ManifestCounts getCounts() {
        return this.counts;
    }

    public final List<ManifestEntry> getEntries() {
        return this.entries;
    }

    public final List<ManifestWarning> getWarnings() {
        return this.warnings;
    }
}
