package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportDocument;", "", "meta", "Lcom/wangzan101/mika/core/export/ExportMeta;", "blocks", "", "Lcom/wangzan101/mika/core/export/ExportBlock;", "assets", "Lcom/wangzan101/mika/core/export/ExportAsset;", "warnings", "Lcom/wangzan101/mika/core/export/ExportWarning;", "<init>", "(Lcom/wangzan101/mika/core/export/ExportMeta;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getMeta", "()Lcom/wangzan101/mika/core/export/ExportMeta;", "getBlocks", "()Ljava/util/List;", "getAssets", "getWarnings", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportDocument {
    private final List<ExportAsset> assets;
    private final List<ExportBlock> blocks;
    private final ExportMeta meta;
    private final List<ExportWarning> warnings;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExportDocument copy$default(ExportDocument exportDocument, ExportMeta exportMeta, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            exportMeta = exportDocument.meta;
        }
        if ((i & 2) != 0) {
            list = exportDocument.blocks;
        }
        if ((i & 4) != 0) {
            list2 = exportDocument.assets;
        }
        if ((i & 8) != 0) {
            list3 = exportDocument.warnings;
        }
        return exportDocument.copy(exportMeta, list, list2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExportMeta getMeta() {
        return this.meta;
    }

    public final List<ExportBlock> component2() {
        return this.blocks;
    }

    public final List<ExportAsset> component3() {
        return this.assets;
    }

    public final List<ExportWarning> component4() {
        return this.warnings;
    }

    public final ExportDocument copy(ExportMeta meta, List<? extends ExportBlock> blocks, List<ExportAsset> assets, List<ExportWarning> warnings) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(warnings, "warnings");
        return new ExportDocument(meta, blocks, assets, warnings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportDocument)) {
            return false;
        }
        ExportDocument exportDocument = (ExportDocument) other;
        return Intrinsics.areEqual(this.meta, exportDocument.meta) && Intrinsics.areEqual(this.blocks, exportDocument.blocks) && Intrinsics.areEqual(this.assets, exportDocument.assets) && Intrinsics.areEqual(this.warnings, exportDocument.warnings);
    }

    public int hashCode() {
        return (((((this.meta.hashCode() * 31) + this.blocks.hashCode()) * 31) + this.assets.hashCode()) * 31) + this.warnings.hashCode();
    }

    public String toString() {
        return "ExportDocument(meta=" + this.meta + ", blocks=" + this.blocks + ", assets=" + this.assets + ", warnings=" + this.warnings + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExportDocument(ExportMeta meta, List<? extends ExportBlock> blocks, List<ExportAsset> assets, List<ExportWarning> warnings) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(warnings, "warnings");
        this.meta = meta;
        this.blocks = blocks;
        this.assets = assets;
        this.warnings = warnings;
    }

    public final ExportMeta getMeta() {
        return this.meta;
    }

    public final List<ExportBlock> getBlocks() {
        return this.blocks;
    }

    public final List<ExportAsset> getAssets() {
        return this.assets;
    }

    public /* synthetic */ ExportDocument(ExportMeta exportMeta, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(exportMeta, list, list2, (i & 8) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final List<ExportWarning> getWarnings() {
        return this.warnings;
    }
}
