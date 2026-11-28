package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001cJl\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u000eHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportDescriptor;", "", "id", "", "formatId", "extension", "mime", "kind", "Lcom/wangzan101/mika/core/export/ExportKind;", "capabilities", "", "Lcom/wangzan101/mika/core/export/ExportCapability;", "presentationKeys", "maxBlocksPerVolume", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/ExportKind;Ljava/util/Set;Ljava/util/Set;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getFormatId", "getExtension", "getMime", "getKind", "()Lcom/wangzan101/mika/core/export/ExportKind;", "getCapabilities", "()Ljava/util/Set;", "getPresentationKeys", "getMaxBlocksPerVolume", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/export/ExportKind;Ljava/util/Set;Ljava/util/Set;Ljava/lang/Integer;)Lcom/wangzan101/mika/core/export/ExportDescriptor;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportDescriptor {
    private final Set<ExportCapability> capabilities;
    private final String extension;
    private final String formatId;
    private final String id;
    private final ExportKind kind;
    private final Integer maxBlocksPerVolume;
    private final String mime;
    private final Set<String> presentationKeys;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFormatId() {
        return this.formatId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ExportKind getKind() {
        return this.kind;
    }

    public final Set<ExportCapability> component6() {
        return this.capabilities;
    }

    public final Set<String> component7() {
        return this.presentationKeys;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getMaxBlocksPerVolume() {
        return this.maxBlocksPerVolume;
    }

    public final ExportDescriptor copy(String id, String formatId, String extension, String mime, ExportKind kind, Set<? extends ExportCapability> capabilities, Set<String> presentationKeys, Integer maxBlocksPerVolume) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(formatId, "formatId");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(presentationKeys, "presentationKeys");
        return new ExportDescriptor(id, formatId, extension, mime, kind, capabilities, presentationKeys, maxBlocksPerVolume);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportDescriptor)) {
            return false;
        }
        ExportDescriptor exportDescriptor = (ExportDescriptor) other;
        return Intrinsics.areEqual(this.id, exportDescriptor.id) && Intrinsics.areEqual(this.formatId, exportDescriptor.formatId) && Intrinsics.areEqual(this.extension, exportDescriptor.extension) && Intrinsics.areEqual(this.mime, exportDescriptor.mime) && this.kind == exportDescriptor.kind && Intrinsics.areEqual(this.capabilities, exportDescriptor.capabilities) && Intrinsics.areEqual(this.presentationKeys, exportDescriptor.presentationKeys) && Intrinsics.areEqual(this.maxBlocksPerVolume, exportDescriptor.maxBlocksPerVolume);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.formatId.hashCode()) * 31) + this.extension.hashCode()) * 31) + this.mime.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.capabilities.hashCode()) * 31) + this.presentationKeys.hashCode()) * 31;
        Integer num = this.maxBlocksPerVolume;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ExportDescriptor(id=" + this.id + ", formatId=" + this.formatId + ", extension=" + this.extension + ", mime=" + this.mime + ", kind=" + this.kind + ", capabilities=" + this.capabilities + ", presentationKeys=" + this.presentationKeys + ", maxBlocksPerVolume=" + this.maxBlocksPerVolume + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExportDescriptor(String id, String formatId, String extension, String mime, ExportKind kind, Set<? extends ExportCapability> capabilities, Set<String> presentationKeys, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(formatId, "formatId");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(presentationKeys, "presentationKeys");
        this.id = id;
        this.formatId = formatId;
        this.extension = extension;
        this.mime = mime;
        this.kind = kind;
        this.capabilities = capabilities;
        this.presentationKeys = presentationKeys;
        this.maxBlocksPerVolume = num;
    }

    public final String getId() {
        return this.id;
    }

    public final String getFormatId() {
        return this.formatId;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getMime() {
        return this.mime;
    }

    public final ExportKind getKind() {
        return this.kind;
    }

    public /* synthetic */ ExportDescriptor(String str, String str2, String str3, String str4, ExportKind exportKind, Set set, Set set2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, exportKind, (i & 32) != 0 ? SetsKt.emptySet() : set, (i & 64) != 0 ? SetsKt.emptySet() : set2, (i & 128) != 0 ? null : num);
    }

    public final Set<ExportCapability> getCapabilities() {
        return this.capabilities;
    }

    public final Set<String> getPresentationKeys() {
        return this.presentationKeys;
    }

    public final Integer getMaxBlocksPerVolume() {
        return this.maxBlocksPerVolume;
    }
}
