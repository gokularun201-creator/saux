package com.wangzan101.mika.chat;

import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileLibrary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/InputFileSource;", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/chat/FileSource;", "sizeLabel", "", "<init>", "(Lcom/wangzan101/mika/chat/FileSource;Ljava/lang/String;)V", "getSource", "()Lcom/wangzan101/mika/chat/FileSource;", "getSizeLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InputFileSource {
    public static final int $stable = 0;
    private final String sizeLabel;
    private final FileSource source;

    public static /* synthetic */ InputFileSource copy$default(InputFileSource inputFileSource, FileSource fileSource, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            fileSource = inputFileSource.source;
        }
        if ((i & 2) != 0) {
            str = inputFileSource.sizeLabel;
        }
        return inputFileSource.copy(fileSource, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FileSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSizeLabel() {
        return this.sizeLabel;
    }

    public final InputFileSource copy(FileSource source, String sizeLabel) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sizeLabel, "sizeLabel");
        return new InputFileSource(source, sizeLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputFileSource)) {
            return false;
        }
        InputFileSource inputFileSource = (InputFileSource) other;
        return Intrinsics.areEqual(this.source, inputFileSource.source) && Intrinsics.areEqual(this.sizeLabel, inputFileSource.sizeLabel);
    }

    public int hashCode() {
        return (this.source.hashCode() * 31) + this.sizeLabel.hashCode();
    }

    public String toString() {
        return "InputFileSource(source=" + this.source + ", sizeLabel=" + this.sizeLabel + ")";
    }

    public InputFileSource(FileSource source, String sizeLabel) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sizeLabel, "sizeLabel");
        this.source = source;
        this.sizeLabel = sizeLabel;
    }

    public final String getSizeLabel() {
        return this.sizeLabel;
    }

    public final FileSource getSource() {
        return this.source;
    }
}
