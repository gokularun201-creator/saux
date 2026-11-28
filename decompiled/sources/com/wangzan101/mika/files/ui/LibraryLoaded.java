package com.wangzan101.mika.files.ui;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B_\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003Ji\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryLoaded;", "", "rows", "", "Lcom/wangzan101/mika/files/ui/LibraryRow;", "titles", "", "", "archived", "", "partial", "", "failed", "projectIds", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Set;ZZLjava/util/Map;)V", "getRows", "()Ljava/util/List;", "getTitles", "()Ljava/util/Map;", "getArchived", "()Ljava/util/Set;", "getPartial", "()Z", "getFailed", "getProjectIds", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class LibraryLoaded {
    private final Set<String> archived;
    private final boolean failed;
    private final boolean partial;
    private final Map<String, String> projectIds;
    private final List<LibraryRow> rows;
    private final Map<String, String> titles;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryLoaded copy$default(LibraryLoaded libraryLoaded, List list, Map map, Set set, boolean z, boolean z2, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = libraryLoaded.rows;
        }
        if ((i & 2) != 0) {
            map = libraryLoaded.titles;
        }
        Map map3 = map;
        if ((i & 4) != 0) {
            set = libraryLoaded.archived;
        }
        Set set2 = set;
        if ((i & 8) != 0) {
            z = libraryLoaded.partial;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = libraryLoaded.failed;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            map2 = libraryLoaded.projectIds;
        }
        return libraryLoaded.copy(list, map3, set2, z3, z4, map2);
    }

    public final List<LibraryRow> component1() {
        return this.rows;
    }

    public final Map<String, String> component2() {
        return this.titles;
    }

    public final Set<String> component3() {
        return this.archived;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPartial() {
        return this.partial;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getFailed() {
        return this.failed;
    }

    public final Map<String, String> component6() {
        return this.projectIds;
    }

    public final LibraryLoaded copy(List<LibraryRow> rows, Map<String, String> titles, Set<String> archived, boolean partial, boolean failed, Map<String, String> projectIds) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(archived, "archived");
        Intrinsics.checkNotNullParameter(projectIds, "projectIds");
        return new LibraryLoaded(rows, titles, archived, partial, failed, projectIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryLoaded)) {
            return false;
        }
        LibraryLoaded libraryLoaded = (LibraryLoaded) other;
        return Intrinsics.areEqual(this.rows, libraryLoaded.rows) && Intrinsics.areEqual(this.titles, libraryLoaded.titles) && Intrinsics.areEqual(this.archived, libraryLoaded.archived) && this.partial == libraryLoaded.partial && this.failed == libraryLoaded.failed && Intrinsics.areEqual(this.projectIds, libraryLoaded.projectIds);
    }

    public int hashCode() {
        return (((((((((this.rows.hashCode() * 31) + this.titles.hashCode()) * 31) + this.archived.hashCode()) * 31) + Boolean.hashCode(this.partial)) * 31) + Boolean.hashCode(this.failed)) * 31) + this.projectIds.hashCode();
    }

    public String toString() {
        return "LibraryLoaded(rows=" + this.rows + ", titles=" + this.titles + ", archived=" + this.archived + ", partial=" + this.partial + ", failed=" + this.failed + ", projectIds=" + this.projectIds + ")";
    }

    public LibraryLoaded(List<LibraryRow> rows, Map<String, String> titles, Set<String> archived, boolean z, boolean z2, Map<String, String> projectIds) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(archived, "archived");
        Intrinsics.checkNotNullParameter(projectIds, "projectIds");
        this.rows = rows;
        this.titles = titles;
        this.archived = archived;
        this.partial = z;
        this.failed = z2;
        this.projectIds = projectIds;
    }

    public final List<LibraryRow> getRows() {
        return this.rows;
    }

    public final Map<String, String> getTitles() {
        return this.titles;
    }

    public final Set<String> getArchived() {
        return this.archived;
    }

    public final boolean getPartial() {
        return this.partial;
    }

    public final boolean getFailed() {
        return this.failed;
    }

    public /* synthetic */ LibraryLoaded(List list, Map map, Set set, boolean z, boolean z2, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, map, set, z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final Map<String, String> getProjectIds() {
        return this.projectIds;
    }
}
