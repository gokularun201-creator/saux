package com.wangzan101.mika.export;

import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/export/ExportPreview;", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/export/ConversationExportSource;", "candidates", "", "Lcom/wangzan101/mika/export/ExportCandidate;", "fileAssets", "", "screenAssets", "<init>", "(Lcom/wangzan101/mika/export/ConversationExportSource;Ljava/util/List;ZZ)V", "getSource", "()Lcom/wangzan101/mika/export/ConversationExportSource;", "getCandidates", "()Ljava/util/List;", "getFileAssets", "()Z", "getScreenAssets", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class ExportPreview {
    private final List<ExportCandidate> candidates;
    private final boolean fileAssets;
    private final boolean screenAssets;
    private final ConversationExportSource source;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExportPreview copy$default(ExportPreview exportPreview, ConversationExportSource conversationExportSource, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            conversationExportSource = exportPreview.source;
        }
        if ((i & 2) != 0) {
            list = exportPreview.candidates;
        }
        if ((i & 4) != 0) {
            z = exportPreview.fileAssets;
        }
        if ((i & 8) != 0) {
            z2 = exportPreview.screenAssets;
        }
        return exportPreview.copy(conversationExportSource, list, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConversationExportSource getSource() {
        return this.source;
    }

    public final List<ExportCandidate> component2() {
        return this.candidates;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getFileAssets() {
        return this.fileAssets;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getScreenAssets() {
        return this.screenAssets;
    }

    public final ExportPreview copy(ConversationExportSource source, List<ExportCandidate> candidates, boolean fileAssets, boolean screenAssets) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        return new ExportPreview(source, candidates, fileAssets, screenAssets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportPreview)) {
            return false;
        }
        ExportPreview exportPreview = (ExportPreview) other;
        return Intrinsics.areEqual(this.source, exportPreview.source) && Intrinsics.areEqual(this.candidates, exportPreview.candidates) && this.fileAssets == exportPreview.fileAssets && this.screenAssets == exportPreview.screenAssets;
    }

    public int hashCode() {
        return (((((this.source.hashCode() * 31) + this.candidates.hashCode()) * 31) + Boolean.hashCode(this.fileAssets)) * 31) + Boolean.hashCode(this.screenAssets);
    }

    public String toString() {
        return "ExportPreview(source=" + this.source + ", candidates=" + this.candidates + ", fileAssets=" + this.fileAssets + ", screenAssets=" + this.screenAssets + ")";
    }

    public ExportPreview(ConversationExportSource source, List<ExportCandidate> candidates, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        this.source = source;
        this.candidates = candidates;
        this.fileAssets = z;
        this.screenAssets = z2;
    }

    public final ConversationExportSource getSource() {
        return this.source;
    }

    public final List<ExportCandidate> getCandidates() {
        return this.candidates;
    }

    public final boolean getFileAssets() {
        return this.fileAssets;
    }

    public final boolean getScreenAssets() {
        return this.screenAssets;
    }
}
