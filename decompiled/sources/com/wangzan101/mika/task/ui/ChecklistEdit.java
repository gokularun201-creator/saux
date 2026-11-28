package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.chat.ChecklistSource;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedChecklistsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/task/ui/ChecklistEdit;", "", "id", "", "version", "", TerminalActivity.EXTRA_TITLE, "body", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/chat/ChecklistSource;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/chat/ChecklistSource;)V", "getId", "()Ljava/lang/String;", "getVersion", "()I", "getTitle", "getBody", "getSource", "()Lcom/wangzan101/mika/chat/ChecklistSource;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class ChecklistEdit {
    private final String body;
    private final String id;
    private final ChecklistSource source;
    private final String title;
    private final int version;

    public static /* synthetic */ ChecklistEdit copy$default(ChecklistEdit checklistEdit, String str, int i, String str2, String str3, ChecklistSource checklistSource, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = checklistEdit.id;
        }
        if ((i2 & 2) != 0) {
            i = checklistEdit.version;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = checklistEdit.title;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            str3 = checklistEdit.body;
        }
        String str5 = str3;
        if ((i2 & 16) != 0) {
            checklistSource = checklistEdit.source;
        }
        return checklistEdit.copy(str, i3, str4, str5, checklistSource);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ChecklistSource getSource() {
        return this.source;
    }

    public final ChecklistEdit copy(String id, int version, String title, String body, ChecklistSource source) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        return new ChecklistEdit(id, version, title, body, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChecklistEdit)) {
            return false;
        }
        ChecklistEdit checklistEdit = (ChecklistEdit) other;
        return Intrinsics.areEqual(this.id, checklistEdit.id) && this.version == checklistEdit.version && Intrinsics.areEqual(this.title, checklistEdit.title) && Intrinsics.areEqual(this.body, checklistEdit.body) && Intrinsics.areEqual(this.source, checklistEdit.source);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + Integer.hashCode(this.version)) * 31) + this.title.hashCode()) * 31) + this.body.hashCode()) * 31;
        ChecklistSource checklistSource = this.source;
        return iHashCode + (checklistSource == null ? 0 : checklistSource.hashCode());
    }

    public String toString() {
        return "ChecklistEdit(id=" + this.id + ", version=" + this.version + ", title=" + this.title + ", body=" + this.body + ", source=" + this.source + ")";
    }

    public ChecklistEdit(String id, int i, String title, String body, ChecklistSource checklistSource) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        this.id = id;
        this.version = i;
        this.title = title;
        this.body = body;
        this.source = checklistSource;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getId() {
        return this.id;
    }

    public final ChecklistSource getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVersion() {
        return this.version;
    }
}
