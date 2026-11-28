package com.wangzan101.mika.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLibrary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/FileLibrarySnapshot;", "", "files", "", "Lcom/wangzan101/mika/chat/LibraryFile;", "hasReadFailures", "", "<init>", "(Ljava/util/List;Z)V", "getFiles", "()Ljava/util/List;", "getHasReadFailures", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileLibrarySnapshot {
    public static final int $stable = 8;
    private final List<LibraryFile> files;
    private final boolean hasReadFailures;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FileLibrarySnapshot copy$default(FileLibrarySnapshot fileLibrarySnapshot, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fileLibrarySnapshot.files;
        }
        if ((i & 2) != 0) {
            z = fileLibrarySnapshot.hasReadFailures;
        }
        return fileLibrarySnapshot.copy(list, z);
    }

    public final List<LibraryFile> component1() {
        return this.files;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasReadFailures() {
        return this.hasReadFailures;
    }

    public final FileLibrarySnapshot copy(List<? extends LibraryFile> files, boolean hasReadFailures) {
        Intrinsics.checkNotNullParameter(files, "files");
        return new FileLibrarySnapshot(files, hasReadFailures);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileLibrarySnapshot)) {
            return false;
        }
        FileLibrarySnapshot fileLibrarySnapshot = (FileLibrarySnapshot) other;
        return Intrinsics.areEqual(this.files, fileLibrarySnapshot.files) && this.hasReadFailures == fileLibrarySnapshot.hasReadFailures;
    }

    public int hashCode() {
        return (this.files.hashCode() * 31) + Boolean.hashCode(this.hasReadFailures);
    }

    public String toString() {
        return "FileLibrarySnapshot(files=" + this.files + ", hasReadFailures=" + this.hasReadFailures + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FileLibrarySnapshot(List<? extends LibraryFile> files, boolean z) {
        Intrinsics.checkNotNullParameter(files, "files");
        this.files = files;
        this.hasReadFailures = z;
    }

    public final List<LibraryFile> getFiles() {
        return this.files;
    }

    public final boolean getHasReadFailures() {
        return this.hasReadFailures;
    }
}
