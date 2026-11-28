package com.wangzan101.mika.files.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryMergeResult;", "", "added", "", "duplicates", "full", "unavailable", "", "<init>", "(IIIZ)V", "getAdded", "()I", "getDuplicates", "getFull", "getUnavailable", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LibraryMergeResult {
    public static final int $stable = 0;
    private final int added;
    private final int duplicates;
    private final int full;
    private final boolean unavailable;

    public static /* synthetic */ LibraryMergeResult copy$default(LibraryMergeResult libraryMergeResult, int i, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = libraryMergeResult.added;
        }
        if ((i4 & 2) != 0) {
            i2 = libraryMergeResult.duplicates;
        }
        if ((i4 & 4) != 0) {
            i3 = libraryMergeResult.full;
        }
        if ((i4 & 8) != 0) {
            z = libraryMergeResult.unavailable;
        }
        return libraryMergeResult.copy(i, i2, i3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdded() {
        return this.added;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDuplicates() {
        return this.duplicates;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFull() {
        return this.full;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUnavailable() {
        return this.unavailable;
    }

    public final LibraryMergeResult copy(int added, int duplicates, int full, boolean unavailable) {
        return new LibraryMergeResult(added, duplicates, full, unavailable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryMergeResult)) {
            return false;
        }
        LibraryMergeResult libraryMergeResult = (LibraryMergeResult) other;
        return this.added == libraryMergeResult.added && this.duplicates == libraryMergeResult.duplicates && this.full == libraryMergeResult.full && this.unavailable == libraryMergeResult.unavailable;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.added) * 31) + Integer.hashCode(this.duplicates)) * 31) + Integer.hashCode(this.full)) * 31) + Boolean.hashCode(this.unavailable);
    }

    public String toString() {
        return "LibraryMergeResult(added=" + this.added + ", duplicates=" + this.duplicates + ", full=" + this.full + ", unavailable=" + this.unavailable + ")";
    }

    public LibraryMergeResult(int i, int i2, int i3, boolean z) {
        this.added = i;
        this.duplicates = i2;
        this.full = i3;
        this.unavailable = z;
    }

    public /* synthetic */ LibraryMergeResult(int i, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, (i4 & 8) != 0 ? false : z);
    }

    public final int getAdded() {
        return this.added;
    }

    public final int getDuplicates() {
        return this.duplicates;
    }

    public final int getFull() {
        return this.full;
    }

    public final boolean getUnavailable() {
        return this.unavailable;
    }
}
