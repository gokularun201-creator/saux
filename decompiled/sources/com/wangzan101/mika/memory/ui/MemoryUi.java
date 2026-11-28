package com.wangzan101.mika.memory.ui;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeStage;
import com.wangzan101.mika.settings.MemorySwitches;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u0011HÆ\u0003Js\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u000fHÖ\u0001J\t\u00103\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b$\u0010 ¨\u00064"}, d2 = {"Lcom/wangzan101/mika/memory/ui/MemoryUi;", "", "segment", "Lcom/wangzan101/mika/memory/ui/Segment;", SearchIntents.EXTRA_QUERY, "", "pending", "", "Lcom/wangzan101/mika/memory/ui/Row;", "rows", "brokenNotice", "switches", "Lcom/wangzan101/mika/settings/MemorySwitches;", "message", "clearStage", "", "skills", "Lcom/wangzan101/mika/memory/ui/SkillsUi;", "<init>", "(Lcom/wangzan101/mika/memory/ui/Segment;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/wangzan101/mika/settings/MemorySwitches;Ljava/lang/String;ILcom/wangzan101/mika/memory/ui/SkillsUi;)V", "getSegment", "()Lcom/wangzan101/mika/memory/ui/Segment;", "getQuery", "()Ljava/lang/String;", "getPending", "()Ljava/util/List;", "getRows", "getBrokenNotice", "getSwitches", "()Lcom/wangzan101/mika/settings/MemorySwitches;", "getMessage", "getClearStage", "()I", "getSkills", "()Lcom/wangzan101/mika/memory/ui/SkillsUi;", "pendingCount", "getPendingCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemoryUi {
    public static final int $stable = 8;
    private final String brokenNotice;
    private final int clearStage;
    private final String message;
    private final List<Row> pending;
    private final String query;
    private final List<Row> rows;
    private final Segment segment;
    private final SkillsUi skills;
    private final MemorySwitches switches;

    public MemoryUi() {
        this(null, null, null, null, null, null, null, 0, null, 511, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Segment getSegment() {
        return this.segment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    public final List<Row> component3() {
        return this.pending;
    }

    public final List<Row> component4() {
        return this.rows;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBrokenNotice() {
        return this.brokenNotice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MemorySwitches getSwitches() {
        return this.switches;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getClearStage() {
        return this.clearStage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SkillsUi getSkills() {
        return this.skills;
    }

    public final MemoryUi copy(Segment segment, String query, List<Row> pending, List<Row> rows, String brokenNotice, MemorySwitches switches, String message, int clearStage, SkillsUi skills) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(pending, "pending");
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(switches, "switches");
        Intrinsics.checkNotNullParameter(skills, "skills");
        return new MemoryUi(segment, query, pending, rows, brokenNotice, switches, message, clearStage, skills);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryUi)) {
            return false;
        }
        MemoryUi memoryUi = (MemoryUi) other;
        return this.segment == memoryUi.segment && Intrinsics.areEqual(this.query, memoryUi.query) && Intrinsics.areEqual(this.pending, memoryUi.pending) && Intrinsics.areEqual(this.rows, memoryUi.rows) && Intrinsics.areEqual(this.brokenNotice, memoryUi.brokenNotice) && Intrinsics.areEqual(this.switches, memoryUi.switches) && Intrinsics.areEqual(this.message, memoryUi.message) && this.clearStage == memoryUi.clearStage && Intrinsics.areEqual(this.skills, memoryUi.skills);
    }

    public int hashCode() {
        int iHashCode = ((((((this.segment.hashCode() * 31) + this.query.hashCode()) * 31) + this.pending.hashCode()) * 31) + this.rows.hashCode()) * 31;
        String str = this.brokenNotice;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.switches.hashCode()) * 31;
        String str2 = this.message;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.clearStage)) * 31) + this.skills.hashCode();
    }

    public String toString() {
        return "MemoryUi(segment=" + this.segment + ", query=" + this.query + ", pending=" + this.pending + ", rows=" + this.rows + ", brokenNotice=" + this.brokenNotice + ", switches=" + this.switches + ", message=" + this.message + ", clearStage=" + this.clearStage + ", skills=" + this.skills + ")";
    }

    public MemoryUi(Segment segment, String query, List<Row> pending, List<Row> rows, String str, MemorySwitches switches, String str2, int i, SkillsUi skills) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(pending, "pending");
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(switches, "switches");
        Intrinsics.checkNotNullParameter(skills, "skills");
        this.segment = segment;
        this.query = query;
        this.pending = pending;
        this.rows = rows;
        this.brokenNotice = str;
        this.switches = switches;
        this.message = str2;
        this.clearStage = i;
        this.skills = skills;
    }

    public /* synthetic */ MemoryUi(Segment segment, String str, List list, List list2, String str2, MemorySwitches memorySwitches, String str3, int i, SkillsUi skillsUi, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Segment.Memories : segment, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? new MemorySwitches(false, false, false, false, false, 31, null) : memorySwitches, (i2 & 64) == 0 ? str3 : null, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? new SkillsUi(null, null, null, 7, null) : skillsUi);
    }

    public final Segment getSegment() {
        return this.segment;
    }

    public final String getQuery() {
        return this.query;
    }

    public final List<Row> getPending() {
        return this.pending;
    }

    public final List<Row> getRows() {
        return this.rows;
    }

    public final String getBrokenNotice() {
        return this.brokenNotice;
    }

    public final MemorySwitches getSwitches() {
        return this.switches;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getClearStage() {
        return this.clearStage;
    }

    public final SkillsUi getSkills() {
        return this.skills;
    }

    public final int getPendingCount() {
        int size = this.pending.size() + this.skills.getDrafts().size();
        List<AppKnowledgeRow> appKnowledge = this.skills.getAppKnowledge();
        int i = 0;
        if (!(appKnowledge instanceof Collection) || !appKnowledge.isEmpty()) {
            Iterator<T> it = appKnowledge.iterator();
            while (it.hasNext()) {
                if (((AppKnowledgeRow) it.next()).getStage() == AppKnowledgeStage.Draft && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return size + i;
    }
}
