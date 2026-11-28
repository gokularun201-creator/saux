package com.wangzan101.mika.chat.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003JI\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/chat/ui/DrawerSections;", "", "running", "", "Lcom/wangzan101/mika/chat/ui/DrawerConversation;", "recent", "pinned", "projects", "Lcom/wangzan101/mika/chat/ui/DrawerProjectGroup;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getRunning", "()Ljava/util/List;", "getRecent", "getPinned", "getProjects", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerSections {
    public static final int $stable = 8;
    private final List<DrawerConversation> pinned;
    private final List<DrawerProjectGroup> projects;
    private final List<DrawerConversation> recent;
    private final List<DrawerConversation> running;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DrawerSections copy$default(DrawerSections drawerSections, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = drawerSections.running;
        }
        if ((i & 2) != 0) {
            list2 = drawerSections.recent;
        }
        if ((i & 4) != 0) {
            list3 = drawerSections.pinned;
        }
        if ((i & 8) != 0) {
            list4 = drawerSections.projects;
        }
        return drawerSections.copy(list, list2, list3, list4);
    }

    public final List<DrawerConversation> component1() {
        return this.running;
    }

    public final List<DrawerConversation> component2() {
        return this.recent;
    }

    public final List<DrawerConversation> component3() {
        return this.pinned;
    }

    public final List<DrawerProjectGroup> component4() {
        return this.projects;
    }

    public final DrawerSections copy(List<DrawerConversation> running, List<DrawerConversation> recent, List<DrawerConversation> pinned, List<DrawerProjectGroup> projects) {
        Intrinsics.checkNotNullParameter(running, "running");
        Intrinsics.checkNotNullParameter(recent, "recent");
        Intrinsics.checkNotNullParameter(pinned, "pinned");
        Intrinsics.checkNotNullParameter(projects, "projects");
        return new DrawerSections(running, recent, pinned, projects);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerSections)) {
            return false;
        }
        DrawerSections drawerSections = (DrawerSections) other;
        return Intrinsics.areEqual(this.running, drawerSections.running) && Intrinsics.areEqual(this.recent, drawerSections.recent) && Intrinsics.areEqual(this.pinned, drawerSections.pinned) && Intrinsics.areEqual(this.projects, drawerSections.projects);
    }

    public int hashCode() {
        return (((((this.running.hashCode() * 31) + this.recent.hashCode()) * 31) + this.pinned.hashCode()) * 31) + this.projects.hashCode();
    }

    public String toString() {
        return "DrawerSections(running=" + this.running + ", recent=" + this.recent + ", pinned=" + this.pinned + ", projects=" + this.projects + ")";
    }

    public DrawerSections(List<DrawerConversation> running, List<DrawerConversation> recent, List<DrawerConversation> pinned, List<DrawerProjectGroup> projects) {
        Intrinsics.checkNotNullParameter(running, "running");
        Intrinsics.checkNotNullParameter(recent, "recent");
        Intrinsics.checkNotNullParameter(pinned, "pinned");
        Intrinsics.checkNotNullParameter(projects, "projects");
        this.running = running;
        this.recent = recent;
        this.pinned = pinned;
        this.projects = projects;
    }

    public final List<DrawerConversation> getRunning() {
        return this.running;
    }

    public final List<DrawerConversation> getRecent() {
        return this.recent;
    }

    public /* synthetic */ DrawerSections(List list, List list2, List list3, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? CollectionsKt.emptyList() : list4);
    }

    public final List<DrawerConversation> getPinned() {
        return this.pinned;
    }

    public final List<DrawerProjectGroup> getProjects() {
        return this.projects;
    }
}
