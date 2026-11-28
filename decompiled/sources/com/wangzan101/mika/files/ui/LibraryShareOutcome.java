package com.wangzan101.mika.files.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryShareOutcome;", "", "shared", "", "failed", "", "", "<init>", "(ILjava/util/List;)V", "getShared", "()I", "getFailed", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LibraryShareOutcome {
    public static final int $stable = 8;
    private final List<String> failed;
    private final int shared;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryShareOutcome copy$default(LibraryShareOutcome libraryShareOutcome, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = libraryShareOutcome.shared;
        }
        if ((i2 & 2) != 0) {
            list = libraryShareOutcome.failed;
        }
        return libraryShareOutcome.copy(i, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getShared() {
        return this.shared;
    }

    public final List<String> component2() {
        return this.failed;
    }

    public final LibraryShareOutcome copy(int shared, List<String> failed) {
        Intrinsics.checkNotNullParameter(failed, "failed");
        return new LibraryShareOutcome(shared, failed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryShareOutcome)) {
            return false;
        }
        LibraryShareOutcome libraryShareOutcome = (LibraryShareOutcome) other;
        return this.shared == libraryShareOutcome.shared && Intrinsics.areEqual(this.failed, libraryShareOutcome.failed);
    }

    public int hashCode() {
        return (Integer.hashCode(this.shared) * 31) + this.failed.hashCode();
    }

    public String toString() {
        return "LibraryShareOutcome(shared=" + this.shared + ", failed=" + this.failed + ")";
    }

    public LibraryShareOutcome(int i, List<String> failed) {
        Intrinsics.checkNotNullParameter(failed, "failed");
        this.shared = i;
        this.failed = failed;
    }

    public final List<String> getFailed() {
        return this.failed;
    }

    public final int getShared() {
        return this.shared;
    }
}
