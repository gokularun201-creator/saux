package com.wangzan101.mika.memory.ui;

import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\u008d\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\tHÆ\u0001J\u0013\u0010/\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001a¨\u00064"}, d2 = {"Lcom/wangzan101/mika/memory/ui/SkillRow;", "", "id", "", "name", "display", "description", "markdown", "suspended", "", "trial", "canRestore", "recent", "", "changedLines", "userCreated", PersonalSkill.SOURCE_IMPORTED, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/List;Ljava/util/List;ZZ)V", "getId", "()Ljava/lang/String;", "getName", "getDisplay", "getDescription", "getMarkdown", "getSuspended", "()Z", "getTrial", "getCanRestore", "getRecent", "()Ljava/util/List;", "getChangedLines", "getUserCreated", "getImported", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SkillRow {
    public static final int $stable = 8;
    private final boolean canRestore;
    private final List<String> changedLines;
    private final String description;
    private final String display;
    private final String id;
    private final boolean imported;
    private final String markdown;
    private final String name;
    private final List<String> recent;
    private final boolean suspended;
    private final boolean trial;
    private final boolean userCreated;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<String> component10() {
        return this.changedLines;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getUserCreated() {
        return this.userCreated;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getImported() {
        return this.imported;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMarkdown() {
        return this.markdown;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSuspended() {
        return this.suspended;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getTrial() {
        return this.trial;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getCanRestore() {
        return this.canRestore;
    }

    public final List<String> component9() {
        return this.recent;
    }

    public final SkillRow copy(String id, String name, String display, String description, String markdown, boolean suspended, boolean trial, boolean canRestore, List<String> recent, List<String> changedLines, boolean userCreated, boolean imported) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(recent, "recent");
        Intrinsics.checkNotNullParameter(changedLines, "changedLines");
        return new SkillRow(id, name, display, description, markdown, suspended, trial, canRestore, recent, changedLines, userCreated, imported);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkillRow)) {
            return false;
        }
        SkillRow skillRow = (SkillRow) other;
        return Intrinsics.areEqual(this.id, skillRow.id) && Intrinsics.areEqual(this.name, skillRow.name) && Intrinsics.areEqual(this.display, skillRow.display) && Intrinsics.areEqual(this.description, skillRow.description) && Intrinsics.areEqual(this.markdown, skillRow.markdown) && this.suspended == skillRow.suspended && this.trial == skillRow.trial && this.canRestore == skillRow.canRestore && Intrinsics.areEqual(this.recent, skillRow.recent) && Intrinsics.areEqual(this.changedLines, skillRow.changedLines) && this.userCreated == skillRow.userCreated && this.imported == skillRow.imported;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.display.hashCode()) * 31) + this.description.hashCode()) * 31) + this.markdown.hashCode()) * 31) + Boolean.hashCode(this.suspended)) * 31) + Boolean.hashCode(this.trial)) * 31) + Boolean.hashCode(this.canRestore)) * 31) + this.recent.hashCode()) * 31) + this.changedLines.hashCode()) * 31) + Boolean.hashCode(this.userCreated)) * 31) + Boolean.hashCode(this.imported);
    }

    public String toString() {
        return "SkillRow(id=" + this.id + ", name=" + this.name + ", display=" + this.display + ", description=" + this.description + ", markdown=" + this.markdown + ", suspended=" + this.suspended + ", trial=" + this.trial + ", canRestore=" + this.canRestore + ", recent=" + this.recent + ", changedLines=" + this.changedLines + ", userCreated=" + this.userCreated + ", imported=" + this.imported + ")";
    }

    public SkillRow(String id, String name, String display, String description, String markdown, boolean z, boolean z2, boolean z3, List<String> recent, List<String> changedLines, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(recent, "recent");
        Intrinsics.checkNotNullParameter(changedLines, "changedLines");
        this.id = id;
        this.name = name;
        this.display = display;
        this.description = description;
        this.markdown = markdown;
        this.suspended = z;
        this.trial = z2;
        this.canRestore = z3;
        this.recent = recent;
        this.changedLines = changedLines;
        this.userCreated = z4;
        this.imported = z5;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDisplay() {
        return this.display;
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

    public final boolean getCanRestore() {
        return this.canRestore;
    }

    public final boolean getSuspended() {
        return this.suspended;
    }

    public final boolean getTrial() {
        return this.trial;
    }

    public /* synthetic */ SkillRow(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, List list, List list2, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? CollectionsKt.emptyList() : list, (i & 512) != 0 ? CollectionsKt.emptyList() : list2, (i & 1024) != 0 ? false : z4, (i & 2048) != 0 ? false : z5);
    }

    public final List<String> getChangedLines() {
        return this.changedLines;
    }

    public final List<String> getRecent() {
        return this.recent;
    }

    public final boolean getUserCreated() {
        return this.userCreated;
    }

    public final boolean getImported() {
        return this.imported;
    }
}
