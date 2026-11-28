package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000e¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryBatchOutcome;", "", "added", "", "duplicates", "overLimit", "failed", "", "", "unavailable", "", "<init>", "(IIILjava/util/List;Z)V", "getAdded", "()I", "getDuplicates", "getOverLimit", "getFailed", "()Ljava/util/List;", "getUnavailable", "()Z", HelperHandoff.KEY_ACCEPTED, "getAccepted", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LibraryBatchOutcome {
    public static final int $stable = 8;
    private final int added;
    private final int duplicates;
    private final List<String> failed;
    private final int overLimit;
    private final boolean unavailable;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryBatchOutcome copy$default(LibraryBatchOutcome libraryBatchOutcome, int i, int i2, int i3, List list, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = libraryBatchOutcome.added;
        }
        if ((i4 & 2) != 0) {
            i2 = libraryBatchOutcome.duplicates;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = libraryBatchOutcome.overLimit;
        }
        int i6 = i3;
        if ((i4 & 8) != 0) {
            list = libraryBatchOutcome.failed;
        }
        List list2 = list;
        if ((i4 & 16) != 0) {
            z = libraryBatchOutcome.unavailable;
        }
        return libraryBatchOutcome.copy(i, i5, i6, list2, z);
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
    public final int getOverLimit() {
        return this.overLimit;
    }

    public final List<String> component4() {
        return this.failed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUnavailable() {
        return this.unavailable;
    }

    public final LibraryBatchOutcome copy(int added, int duplicates, int overLimit, List<String> failed, boolean unavailable) {
        Intrinsics.checkNotNullParameter(failed, "failed");
        return new LibraryBatchOutcome(added, duplicates, overLimit, failed, unavailable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryBatchOutcome)) {
            return false;
        }
        LibraryBatchOutcome libraryBatchOutcome = (LibraryBatchOutcome) other;
        return this.added == libraryBatchOutcome.added && this.duplicates == libraryBatchOutcome.duplicates && this.overLimit == libraryBatchOutcome.overLimit && Intrinsics.areEqual(this.failed, libraryBatchOutcome.failed) && this.unavailable == libraryBatchOutcome.unavailable;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.added) * 31) + Integer.hashCode(this.duplicates)) * 31) + Integer.hashCode(this.overLimit)) * 31) + this.failed.hashCode()) * 31) + Boolean.hashCode(this.unavailable);
    }

    public String toString() {
        return "LibraryBatchOutcome(added=" + this.added + ", duplicates=" + this.duplicates + ", overLimit=" + this.overLimit + ", failed=" + this.failed + ", unavailable=" + this.unavailable + ")";
    }

    public LibraryBatchOutcome(int i, int i2, int i3, List<String> failed, boolean z) {
        Intrinsics.checkNotNullParameter(failed, "failed");
        this.added = i;
        this.duplicates = i2;
        this.overLimit = i3;
        this.failed = failed;
        this.unavailable = z;
    }

    public /* synthetic */ LibraryBatchOutcome(int i, int i2, int i3, List list, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, list, (i4 & 16) != 0 ? false : z);
    }

    public final int getAdded() {
        return this.added;
    }

    public final int getDuplicates() {
        return this.duplicates;
    }

    public final int getOverLimit() {
        return this.overLimit;
    }

    public final List<String> getFailed() {
        return this.failed;
    }

    public final boolean getUnavailable() {
        return this.unavailable;
    }

    public final int getAccepted() {
        return this.added + this.duplicates;
    }
}
