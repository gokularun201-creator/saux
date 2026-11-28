package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.chat.ui.PendingAttachment;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/files/ui/LibraryStaged;", "", "attachment", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "release", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/chat/ui/PendingAttachment;Lcom/wangzan101/mika/files/ui/LibraryFileHandle;Lkotlin/jvm/functions/Function0;)V", "getAttachment", "()Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "getSource", "()Lcom/wangzan101/mika/files/ui/LibraryFileHandle;", "getRelease", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LibraryStaged {
    public static final int $stable = 8;
    private final PendingAttachment attachment;
    private final Function0<Unit> release;
    private final LibraryFileHandle source;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryStaged copy$default(LibraryStaged libraryStaged, PendingAttachment pendingAttachment, LibraryFileHandle libraryFileHandle, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            pendingAttachment = libraryStaged.attachment;
        }
        if ((i & 2) != 0) {
            libraryFileHandle = libraryStaged.source;
        }
        if ((i & 4) != 0) {
            function0 = libraryStaged.release;
        }
        return libraryStaged.copy(pendingAttachment, libraryFileHandle, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PendingAttachment getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LibraryFileHandle getSource() {
        return this.source;
    }

    public final Function0<Unit> component3() {
        return this.release;
    }

    public final LibraryStaged copy(PendingAttachment attachment, LibraryFileHandle source, Function0<Unit> release) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(release, "release");
        return new LibraryStaged(attachment, source, release);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LibraryStaged)) {
            return false;
        }
        LibraryStaged libraryStaged = (LibraryStaged) other;
        return Intrinsics.areEqual(this.attachment, libraryStaged.attachment) && Intrinsics.areEqual(this.source, libraryStaged.source) && Intrinsics.areEqual(this.release, libraryStaged.release);
    }

    public int hashCode() {
        return (((this.attachment.hashCode() * 31) + this.source.hashCode()) * 31) + this.release.hashCode();
    }

    public String toString() {
        return "LibraryStaged(attachment=" + this.attachment + ", source=" + this.source + ", release=" + this.release + ")";
    }

    public LibraryStaged(PendingAttachment attachment, LibraryFileHandle source, Function0<Unit> release) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(release, "release");
        this.attachment = attachment;
        this.source = source;
        this.release = release;
    }

    public final PendingAttachment getAttachment() {
        return this.attachment;
    }

    public final LibraryFileHandle getSource() {
        return this.source;
    }

    public final Function0<Unit> getRelease() {
        return this.release;
    }
}
