package com.wangzan101.mika.export;

import com.wangzan101.mika.core.export.ExportBlockId;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\nJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/export/ExportCandidate;", "", "id", "Lcom/wangzan101/mika/core/export/ExportBlockId;", TerminalActivity.EXTRA_TITLE, "", "preview", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-Eqi0ijg", "()Ljava/lang/String;", "Ljava/lang/String;", "getTitle", "getPreview", "component1", "component1-Eqi0ijg", "component2", "component3", "copy", "copy-gg5FjN8", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/wangzan101/mika/export/ExportCandidate;", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class ExportCandidate {
    private final String id;
    private final String preview;
    private final String title;

    public /* synthetic */ ExportCandidate(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3);
    }

    /* JADX INFO: renamed from: copy-gg5FjN8$default, reason: not valid java name */
    public static /* synthetic */ ExportCandidate m7957copygg5FjN8$default(ExportCandidate exportCandidate, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = exportCandidate.id;
        }
        if ((i & 2) != 0) {
            str2 = exportCandidate.title;
        }
        if ((i & 4) != 0) {
            str3 = exportCandidate.preview;
        }
        return exportCandidate.m7959copygg5FjN8(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1-Eqi0ijg, reason: not valid java name and from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: copy-gg5FjN8, reason: not valid java name */
    public final ExportCandidate m7959copygg5FjN8(String id, String title, String preview) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new ExportCandidate(id, title, preview, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportCandidate)) {
            return false;
        }
        ExportCandidate exportCandidate = (ExportCandidate) other;
        return ExportBlockId.m7628equalsimpl0(this.id, exportCandidate.id) && Intrinsics.areEqual(this.title, exportCandidate.title) && Intrinsics.areEqual(this.preview, exportCandidate.preview);
    }

    public int hashCode() {
        return (((ExportBlockId.m7629hashCodeimpl(this.id) * 31) + this.title.hashCode()) * 31) + this.preview.hashCode();
    }

    public String toString() {
        return "ExportCandidate(id=" + ExportBlockId.m7630toStringimpl(this.id) + ", title=" + this.title + ", preview=" + this.preview + ")";
    }

    private ExportCandidate(String id, String title, String preview) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(preview, "preview");
        this.id = id;
        this.title = title;
        this.preview = preview;
    }

    /* JADX INFO: renamed from: getId-Eqi0ijg, reason: not valid java name */
    public final String m7960getIdEqi0ijg() {
        return this.id;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getTitle() {
        return this.title;
    }
}
