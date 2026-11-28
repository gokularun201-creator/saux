package com.wangzan101.mika.personal;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalReplayStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/personal/PersonalReplayFrame;", "", "atMs", "", "file", "Ljava/io/File;", "<init>", "(JLjava/io/File;)V", "getAtMs", "()J", "getFile", "()Ljava/io/File;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PersonalReplayFrame {
    public static final int $stable = 8;
    private final long atMs;
    private final File file;

    public static /* synthetic */ PersonalReplayFrame copy$default(PersonalReplayFrame personalReplayFrame, long j, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            j = personalReplayFrame.atMs;
        }
        if ((i & 2) != 0) {
            file = personalReplayFrame.file;
        }
        return personalReplayFrame.copy(j, file);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    public final PersonalReplayFrame copy(long atMs, File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new PersonalReplayFrame(atMs, file);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalReplayFrame)) {
            return false;
        }
        PersonalReplayFrame personalReplayFrame = (PersonalReplayFrame) other;
        return this.atMs == personalReplayFrame.atMs && Intrinsics.areEqual(this.file, personalReplayFrame.file);
    }

    public int hashCode() {
        return (Long.hashCode(this.atMs) * 31) + this.file.hashCode();
    }

    public String toString() {
        return "PersonalReplayFrame(atMs=" + this.atMs + ", file=" + this.file + ")";
    }

    public PersonalReplayFrame(long j, File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.atMs = j;
        this.file = file;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final File getFile() {
        return this.file;
    }
}
