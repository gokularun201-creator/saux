package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.chat.FileLibrarySnapshot;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J[\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryLoadResult;", "", "snapshot", "Lcom/wangzan101/mika/chat/FileLibrarySnapshot;", "titles", "", "", "archived", "", "partial", "", "projectIds", "<init>", "(Lcom/wangzan101/mika/chat/FileLibrarySnapshot;Ljava/util/Map;Ljava/util/Set;ZLjava/util/Map;)V", "getSnapshot", "()Lcom/wangzan101/mika/chat/FileLibrarySnapshot;", "getTitles", "()Ljava/util/Map;", "getArchived", "()Ljava/util/Set;", "getPartial", "()Z", "getProjectIds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LibraryLoadResult {
    public static final int $stable = 8;
    private final Set<String> archived;
    private final boolean partial;
    private final Map<String, String> projectIds;
    private final FileLibrarySnapshot snapshot;
    private final Map<String, String> titles;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryLoadResult copy$default(LibraryLoadResult libraryLoadResult, FileLibrarySnapshot fileLibrarySnapshot, Map map, Set set, boolean z, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            fileLibrarySnapshot = libraryLoadResult.snapshot;
        }
        if ((i & 2) != 0) {
            map = libraryLoadResult.titles;
        }
        Map map3 = map;
        if ((i & 4) != 0) {
            set = libraryLoadResult.archived;
        }
        Set set2 = set;
        if ((i & 8) != 0) {
            z = libraryLoadResult.partial;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            map2 = libraryLoadResult.projectIds;
        }
        return libraryLoadResult.copy(fileLibrarySnapshot, map3, set2, z2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FileLibrarySnapshot getSnapshot() {
        return this.snapshot;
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

    public final Map<String, String> component5() {
        return this.projectIds;
    }

    public final LibraryLoadResult copy(FileLibrarySnapshot snapshot, Map<String, String> titles, Set<String> archived, boolean partial, Map<String, String> projectIds) {
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(archived, "archived");
        Intrinsics.checkNotNullParameter(projectIds, "projectIds");
        return new LibraryLoadResult(snapshot, titles, archived, partial, projectIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryLoadResult)) {
            return false;
        }
        LibraryLoadResult libraryLoadResult = (LibraryLoadResult) other;
        return Intrinsics.areEqual(this.snapshot, libraryLoadResult.snapshot) && Intrinsics.areEqual(this.titles, libraryLoadResult.titles) && Intrinsics.areEqual(this.archived, libraryLoadResult.archived) && this.partial == libraryLoadResult.partial && Intrinsics.areEqual(this.projectIds, libraryLoadResult.projectIds);
    }

    public int hashCode() {
        FileLibrarySnapshot fileLibrarySnapshot = this.snapshot;
        return ((((((((fileLibrarySnapshot == null ? 0 : fileLibrarySnapshot.hashCode()) * 31) + this.titles.hashCode()) * 31) + this.archived.hashCode()) * 31) + Boolean.hashCode(this.partial)) * 31) + this.projectIds.hashCode();
    }

    public String toString() {
        return "LibraryLoadResult(snapshot=" + this.snapshot + ", titles=" + this.titles + ", archived=" + this.archived + ", partial=" + this.partial + ", projectIds=" + this.projectIds + ")";
    }

    public LibraryLoadResult(FileLibrarySnapshot fileLibrarySnapshot, Map<String, String> titles, Set<String> archived, boolean z, Map<String, String> projectIds) {
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(archived, "archived");
        Intrinsics.checkNotNullParameter(projectIds, "projectIds");
        this.snapshot = fileLibrarySnapshot;
        this.titles = titles;
        this.archived = archived;
        this.partial = z;
        this.projectIds = projectIds;
    }

    public final FileLibrarySnapshot getSnapshot() {
        return this.snapshot;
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

    public /* synthetic */ LibraryLoadResult(FileLibrarySnapshot fileLibrarySnapshot, Map map, Set set, boolean z, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fileLibrarySnapshot, map, set, z, (i & 16) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final Map<String, String> getProjectIds() {
        return this.projectIds;
    }
}
