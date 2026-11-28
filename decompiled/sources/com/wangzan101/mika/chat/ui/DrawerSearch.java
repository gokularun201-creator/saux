package com.wangzan101.mika.chat.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/chat/ui/DrawerSearch;", "", "hits", "", "Lcom/wangzan101/mika/chat/ui/DrawerConversation;", "searching", "", "truncated", "<init>", "(Ljava/util/List;ZZ)V", "getHits", "()Ljava/util/List;", "getSearching", "()Z", "getTruncated", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerSearch {
    public static final int $stable = 8;
    private final List<DrawerConversation> hits;
    private final boolean searching;
    private final boolean truncated;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DrawerSearch copy$default(DrawerSearch drawerSearch, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = drawerSearch.hits;
        }
        if ((i & 2) != 0) {
            z = drawerSearch.searching;
        }
        if ((i & 4) != 0) {
            z2 = drawerSearch.truncated;
        }
        return drawerSearch.copy(list, z, z2);
    }

    public final List<DrawerConversation> component1() {
        return this.hits;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSearching() {
        return this.searching;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    public final DrawerSearch copy(List<DrawerConversation> hits, boolean searching, boolean truncated) {
        Intrinsics.checkNotNullParameter(hits, "hits");
        return new DrawerSearch(hits, searching, truncated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerSearch)) {
            return false;
        }
        DrawerSearch drawerSearch = (DrawerSearch) other;
        return Intrinsics.areEqual(this.hits, drawerSearch.hits) && this.searching == drawerSearch.searching && this.truncated == drawerSearch.truncated;
    }

    public int hashCode() {
        return (((this.hits.hashCode() * 31) + Boolean.hashCode(this.searching)) * 31) + Boolean.hashCode(this.truncated);
    }

    public String toString() {
        return "DrawerSearch(hits=" + this.hits + ", searching=" + this.searching + ", truncated=" + this.truncated + ")";
    }

    public DrawerSearch(List<DrawerConversation> hits, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(hits, "hits");
        this.hits = hits;
        this.searching = z;
        this.truncated = z2;
    }

    public /* synthetic */ DrawerSearch(List list, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, z, (i & 4) != 0 ? false : z2);
    }

    public final List<DrawerConversation> getHits() {
        return this.hits;
    }

    public final boolean getSearching() {
        return this.searching;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }
}
