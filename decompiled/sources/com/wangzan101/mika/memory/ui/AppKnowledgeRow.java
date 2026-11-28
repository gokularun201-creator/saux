package com.wangzan101.mika.memory.ui;

import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeStage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003JU\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/memory/ui/AppKnowledgeRow;", "", "id", "", "name", "markdown", "stage", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeStage;", "revision", "", "changedLines", "", "replaced", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeStage;ZLjava/util/List;Z)V", "getId", "()Ljava/lang/String;", "getName", "getMarkdown", "getStage", "()Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeStage;", "getRevision", "()Z", "getChangedLines", "()Ljava/util/List;", "getReplaced", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppKnowledgeRow {
    public static final int $stable = 8;
    private final List<String> changedLines;
    private final String id;
    private final String markdown;
    private final String name;
    private final boolean replaced;
    private final boolean revision;
    private final AppKnowledgeStage stage;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppKnowledgeRow copy$default(AppKnowledgeRow appKnowledgeRow, String str, String str2, String str3, AppKnowledgeStage appKnowledgeStage, boolean z, List list, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appKnowledgeRow.id;
        }
        if ((i & 2) != 0) {
            str2 = appKnowledgeRow.name;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = appKnowledgeRow.markdown;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            appKnowledgeStage = appKnowledgeRow.stage;
        }
        AppKnowledgeStage appKnowledgeStage2 = appKnowledgeStage;
        if ((i & 16) != 0) {
            z = appKnowledgeRow.revision;
        }
        boolean z3 = z;
        if ((i & 32) != 0) {
            list = appKnowledgeRow.changedLines;
        }
        List list2 = list;
        if ((i & 64) != 0) {
            z2 = appKnowledgeRow.replaced;
        }
        return appKnowledgeRow.copy(str, str4, str5, appKnowledgeStage2, z3, list2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMarkdown() {
        return this.markdown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AppKnowledgeStage getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getRevision() {
        return this.revision;
    }

    public final List<String> component6() {
        return this.changedLines;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getReplaced() {
        return this.replaced;
    }

    public final AppKnowledgeRow copy(String id, String name, String markdown, AppKnowledgeStage stage, boolean revision, List<String> changedLines, boolean replaced) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(changedLines, "changedLines");
        return new AppKnowledgeRow(id, name, markdown, stage, revision, changedLines, replaced);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppKnowledgeRow)) {
            return false;
        }
        AppKnowledgeRow appKnowledgeRow = (AppKnowledgeRow) other;
        return Intrinsics.areEqual(this.id, appKnowledgeRow.id) && Intrinsics.areEqual(this.name, appKnowledgeRow.name) && Intrinsics.areEqual(this.markdown, appKnowledgeRow.markdown) && this.stage == appKnowledgeRow.stage && this.revision == appKnowledgeRow.revision && Intrinsics.areEqual(this.changedLines, appKnowledgeRow.changedLines) && this.replaced == appKnowledgeRow.replaced;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.markdown.hashCode()) * 31) + this.stage.hashCode()) * 31) + Boolean.hashCode(this.revision)) * 31) + this.changedLines.hashCode()) * 31) + Boolean.hashCode(this.replaced);
    }

    public String toString() {
        return "AppKnowledgeRow(id=" + this.id + ", name=" + this.name + ", markdown=" + this.markdown + ", stage=" + this.stage + ", revision=" + this.revision + ", changedLines=" + this.changedLines + ", replaced=" + this.replaced + ")";
    }

    public AppKnowledgeRow(String id, String name, String markdown, AppKnowledgeStage stage, boolean z, List<String> changedLines, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(changedLines, "changedLines");
        this.id = id;
        this.name = name;
        this.markdown = markdown;
        this.stage = stage;
        this.revision = z;
        this.changedLines = changedLines;
        this.replaced = z2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMarkdown() {
        return this.markdown;
    }

    public final String getName() {
        return this.name;
    }

    public final AppKnowledgeStage getStage() {
        return this.stage;
    }

    public /* synthetic */ AppKnowledgeRow(String str, String str2, String str3, AppKnowledgeStage appKnowledgeStage, boolean z, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, appKnowledgeStage, (i & 16) != 0 ? false : z, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? false : z2);
    }

    public final List<String> getChangedLines() {
        return this.changedLines;
    }

    public final boolean getReplaced() {
        return this.replaced;
    }

    public final boolean getRevision() {
        return this.revision;
    }
}
