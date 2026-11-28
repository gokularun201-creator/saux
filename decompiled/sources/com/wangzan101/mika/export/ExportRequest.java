package com.wangzan101.mika.export;

import com.wangzan101.mika.core.export.ExportContent;
import com.wangzan101.mika.core.export.ExportSelection;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/export/ExportRequest;", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/export/ConversationExportSource;", "selection", "Lcom/wangzan101/mika/core/export/ExportSelection;", "content", "Lcom/wangzan101/mika/core/export/ExportContent;", "format", "", "bundle", "", "<init>", "(Lcom/wangzan101/mika/export/ConversationExportSource;Lcom/wangzan101/mika/core/export/ExportSelection;Lcom/wangzan101/mika/core/export/ExportContent;Ljava/lang/String;Z)V", "getSource", "()Lcom/wangzan101/mika/export/ConversationExportSource;", "getSelection", "()Lcom/wangzan101/mika/core/export/ExportSelection;", "getContent", "()Lcom/wangzan101/mika/core/export/ExportContent;", "getFormat", "()Ljava/lang/String;", "getBundle", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class ExportRequest {
    private final boolean bundle;
    private final ExportContent content;
    private final String format;
    private final ExportSelection selection;
    private final ConversationExportSource source;

    public static /* synthetic */ ExportRequest copy$default(ExportRequest exportRequest, ConversationExportSource conversationExportSource, ExportSelection exportSelection, ExportContent exportContent, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            conversationExportSource = exportRequest.source;
        }
        if ((i & 2) != 0) {
            exportSelection = exportRequest.selection;
        }
        ExportSelection exportSelection2 = exportSelection;
        if ((i & 4) != 0) {
            exportContent = exportRequest.content;
        }
        ExportContent exportContent2 = exportContent;
        if ((i & 8) != 0) {
            str = exportRequest.format;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            z = exportRequest.bundle;
        }
        return exportRequest.copy(conversationExportSource, exportSelection2, exportContent2, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConversationExportSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExportSelection getSelection() {
        return this.selection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExportContent getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getBundle() {
        return this.bundle;
    }

    public final ExportRequest copy(ConversationExportSource source, ExportSelection selection, ExportContent content, String format, boolean bundle) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(format, "format");
        return new ExportRequest(source, selection, content, format, bundle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportRequest)) {
            return false;
        }
        ExportRequest exportRequest = (ExportRequest) other;
        return Intrinsics.areEqual(this.source, exportRequest.source) && Intrinsics.areEqual(this.selection, exportRequest.selection) && Intrinsics.areEqual(this.content, exportRequest.content) && Intrinsics.areEqual(this.format, exportRequest.format) && this.bundle == exportRequest.bundle;
    }

    public int hashCode() {
        return (((((((this.source.hashCode() * 31) + this.selection.hashCode()) * 31) + this.content.hashCode()) * 31) + this.format.hashCode()) * 31) + Boolean.hashCode(this.bundle);
    }

    public String toString() {
        return "ExportRequest(source=" + this.source + ", selection=" + this.selection + ", content=" + this.content + ", format=" + this.format + ", bundle=" + this.bundle + ")";
    }

    public ExportRequest(ConversationExportSource source, ExportSelection selection, ExportContent content, String format, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(format, "format");
        this.source = source;
        this.selection = selection;
        this.content = content;
        this.format = format;
        this.bundle = z;
    }

    public final ConversationExportSource getSource() {
        return this.source;
    }

    public final ExportSelection getSelection() {
        return this.selection;
    }

    public final ExportContent getContent() {
        return this.content;
    }

    public final String getFormat() {
        return this.format;
    }

    public final boolean getBundle() {
        return this.bundle;
    }
}
