package com.wangzan101.mika.chat;

import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLibrary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/SharedFileSource;", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/chat/FileSource;", "file", "Lcom/wangzan101/mika/chat/SharedFile;", "<init>", "(Lcom/wangzan101/mika/chat/FileSource;Lcom/wangzan101/mika/chat/SharedFile;)V", "getSource", "()Lcom/wangzan101/mika/chat/FileSource;", "getFile", "()Lcom/wangzan101/mika/chat/SharedFile;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SharedFileSource {
    public static final int $stable = 0;
    private final SharedFile file;
    private final FileSource source;

    public static /* synthetic */ SharedFileSource copy$default(SharedFileSource sharedFileSource, FileSource fileSource, SharedFile sharedFile, int i, Object obj) {
        if ((i & 1) != 0) {
            fileSource = sharedFileSource.source;
        }
        if ((i & 2) != 0) {
            sharedFile = sharedFileSource.file;
        }
        return sharedFileSource.copy(fileSource, sharedFile);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FileSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SharedFile getFile() {
        return this.file;
    }

    public final SharedFileSource copy(FileSource source, SharedFile file) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(file, "file");
        return new SharedFileSource(source, file);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedFileSource)) {
            return false;
        }
        SharedFileSource sharedFileSource = (SharedFileSource) other;
        return Intrinsics.areEqual(this.source, sharedFileSource.source) && Intrinsics.areEqual(this.file, sharedFileSource.file);
    }

    public int hashCode() {
        return (this.source.hashCode() * 31) + this.file.hashCode();
    }

    public String toString() {
        return "SharedFileSource(source=" + this.source + ", file=" + this.file + ")";
    }

    public SharedFileSource(FileSource source, SharedFile file) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(file, "file");
        this.source = source;
        this.file = file;
    }

    public final SharedFile getFile() {
        return this.file;
    }

    public final FileSource getSource() {
        return this.source;
    }
}
