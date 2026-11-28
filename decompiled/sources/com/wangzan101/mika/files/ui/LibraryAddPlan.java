package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryAddPlan;", "", HelperHandoff.KEY_ACCEPTED, "", "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "duplicates", "", "overLimit", "<init>", "(Ljava/util/List;II)V", "getAccepted", "()Ljava/util/List;", "getDuplicates", "()I", "getOverLimit", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LibraryAddPlan {
    public static final int $stable = 8;
    private final List<LibraryFileHandle> accepted;
    private final int duplicates;
    private final int overLimit;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryAddPlan copy$default(LibraryAddPlan libraryAddPlan, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = libraryAddPlan.accepted;
        }
        if ((i3 & 2) != 0) {
            i = libraryAddPlan.duplicates;
        }
        if ((i3 & 4) != 0) {
            i2 = libraryAddPlan.overLimit;
        }
        return libraryAddPlan.copy(list, i, i2);
    }

    public final List<LibraryFileHandle> component1() {
        return this.accepted;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDuplicates() {
        return this.duplicates;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getOverLimit() {
        return this.overLimit;
    }

    public final LibraryAddPlan copy(List<? extends LibraryFileHandle> accepted, int duplicates, int overLimit) {
        Intrinsics.checkNotNullParameter(accepted, "accepted");
        return new LibraryAddPlan(accepted, duplicates, overLimit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryAddPlan)) {
            return false;
        }
        LibraryAddPlan libraryAddPlan = (LibraryAddPlan) other;
        return Intrinsics.areEqual(this.accepted, libraryAddPlan.accepted) && this.duplicates == libraryAddPlan.duplicates && this.overLimit == libraryAddPlan.overLimit;
    }

    public int hashCode() {
        return (((this.accepted.hashCode() * 31) + Integer.hashCode(this.duplicates)) * 31) + Integer.hashCode(this.overLimit);
    }

    public String toString() {
        return "LibraryAddPlan(accepted=" + this.accepted + ", duplicates=" + this.duplicates + ", overLimit=" + this.overLimit + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LibraryAddPlan(List<? extends LibraryFileHandle> accepted, int i, int i2) {
        Intrinsics.checkNotNullParameter(accepted, "accepted");
        this.accepted = accepted;
        this.duplicates = i;
        this.overLimit = i2;
    }

    public final List<LibraryFileHandle> getAccepted() {
        return this.accepted;
    }

    public final int getDuplicates() {
        return this.duplicates;
    }

    public final int getOverLimit() {
        return this.overLimit;
    }
}
