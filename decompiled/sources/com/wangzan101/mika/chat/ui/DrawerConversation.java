package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010:\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jº\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020BHÖ\u0001J\t\u0010C\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019¨\u0006D"}, d2 = {"Lcom/wangzan101/mika/chat/ui/DrawerConversation;", "", "id", "", TerminalActivity.EXTRA_TITLE, "subtitle", "running", "", "current", PocketGuardManager.ENABLED, "time", "pinned", KnowledgeIndex.SITE, "branch", "archived", "saved", "archivedAt", "", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "projectId", "projectName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZLjava/lang/String;ZZZLjava/lang/Long;Lcom/wangzan101/mika/chat/ui/ChatTarget;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getRunning", "()Z", "getCurrent", "getEnabled", "getTime", "getPinned", "getSite", "getBranch", "getArchived", "getSaved", "getArchivedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTarget", "()Lcom/wangzan101/mika/chat/ui/ChatTarget;", "getProjectId", "getProjectName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZLjava/lang/String;ZZZLjava/lang/Long;Lcom/wangzan101/mika/chat/ui/ChatTarget;Ljava/lang/String;Ljava/lang/String;)Lcom/wangzan101/mika/chat/ui/DrawerConversation;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerConversation {
    public static final int $stable = 8;
    private final boolean archived;
    private final Long archivedAt;
    private final boolean branch;
    private final boolean current;
    private final boolean enabled;
    private final String id;
    private final boolean pinned;
    private final String projectId;
    private final String projectName;
    private final boolean running;
    private final boolean saved;
    private final String site;
    private final String subtitle;
    private final ChatTarget target;
    private final String time;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getBranch() {
        return this.branch;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getArchived() {
        return this.archived;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getSaved() {
        return this.saved;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getArchivedAt() {
        return this.archivedAt;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ChatTarget getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProjectId() {
        return this.projectId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getProjectName() {
        return this.projectName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCurrent() {
        return this.current;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getPinned() {
        return this.pinned;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSite() {
        return this.site;
    }

    public final DrawerConversation copy(String id, String title, String subtitle, boolean running, boolean current, boolean enabled, String time, boolean pinned, String site, boolean branch, boolean archived, boolean saved, Long archivedAt, ChatTarget target, String projectId, String projectName) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(time, "time");
        return new DrawerConversation(id, title, subtitle, running, current, enabled, time, pinned, site, branch, archived, saved, archivedAt, target, projectId, projectName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerConversation)) {
            return false;
        }
        DrawerConversation drawerConversation = (DrawerConversation) other;
        return Intrinsics.areEqual(this.id, drawerConversation.id) && Intrinsics.areEqual(this.title, drawerConversation.title) && Intrinsics.areEqual(this.subtitle, drawerConversation.subtitle) && this.running == drawerConversation.running && this.current == drawerConversation.current && this.enabled == drawerConversation.enabled && Intrinsics.areEqual(this.time, drawerConversation.time) && this.pinned == drawerConversation.pinned && Intrinsics.areEqual(this.site, drawerConversation.site) && this.branch == drawerConversation.branch && this.archived == drawerConversation.archived && this.saved == drawerConversation.saved && Intrinsics.areEqual(this.archivedAt, drawerConversation.archivedAt) && Intrinsics.areEqual(this.target, drawerConversation.target) && Intrinsics.areEqual(this.projectId, drawerConversation.projectId) && Intrinsics.areEqual(this.projectName, drawerConversation.projectName);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.running)) * 31) + Boolean.hashCode(this.current)) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.time.hashCode()) * 31) + Boolean.hashCode(this.pinned)) * 31;
        String str2 = this.site;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.branch)) * 31) + Boolean.hashCode(this.archived)) * 31) + Boolean.hashCode(this.saved)) * 31;
        Long l = this.archivedAt;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        ChatTarget chatTarget = this.target;
        int iHashCode4 = (iHashCode3 + (chatTarget == null ? 0 : chatTarget.hashCode())) * 31;
        String str3 = this.projectId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.projectName;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "DrawerConversation(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", running=" + this.running + ", current=" + this.current + ", enabled=" + this.enabled + ", time=" + this.time + ", pinned=" + this.pinned + ", site=" + this.site + ", branch=" + this.branch + ", archived=" + this.archived + ", saved=" + this.saved + ", archivedAt=" + this.archivedAt + ", target=" + this.target + ", projectId=" + this.projectId + ", projectName=" + this.projectName + ")";
    }

    public DrawerConversation(String str, String title, String subtitle, boolean z, boolean z2, boolean z3, String time, boolean z4, String str2, boolean z5, boolean z6, boolean z7, Long l, ChatTarget chatTarget, String str3, String str4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(time, "time");
        this.id = str;
        this.title = title;
        this.subtitle = subtitle;
        this.running = z;
        this.current = z2;
        this.enabled = z3;
        this.time = time;
        this.pinned = z4;
        this.site = str2;
        this.branch = z5;
        this.archived = z6;
        this.saved = z7;
        this.archivedAt = l;
        this.target = chatTarget;
        this.projectId = str3;
        this.projectName = str4;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final boolean getRunning() {
        return this.running;
    }

    public final boolean getCurrent() {
        return this.current;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public /* synthetic */ DrawerConversation(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4, boolean z4, String str5, boolean z5, boolean z6, boolean z7, Long l, ChatTarget chatTarget, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, z2, z3, (i & 64) != 0 ? "" : str4, (i & 128) != 0 ? false : z4, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? false : z5, (i & 1024) != 0 ? false : z6, (i & 2048) != 0 ? true : z7, (i & 4096) != 0 ? null : l, (i & 8192) != 0 ? null : chatTarget, (i & 16384) != 0 ? null : str6, (i & 32768) != 0 ? null : str7);
    }

    public final String getTime() {
        return this.time;
    }

    public final boolean getPinned() {
        return this.pinned;
    }

    public final String getSite() {
        return this.site;
    }

    public final boolean getBranch() {
        return this.branch;
    }

    public final boolean getArchived() {
        return this.archived;
    }

    public final boolean getSaved() {
        return this.saved;
    }

    public final Long getArchivedAt() {
        return this.archivedAt;
    }

    public final ChatTarget getTarget() {
        return this.target;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getProjectName() {
        return this.projectName;
    }
}
