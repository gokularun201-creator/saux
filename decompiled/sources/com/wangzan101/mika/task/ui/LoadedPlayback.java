package com.wangzan101.mika.task.ui;

import androidx.compose.ui.graphics.ImageBitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskPlaybackScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/task/ui/LoadedPlayback;", "", "frame", "Lcom/wangzan101/mika/task/ui/ReplayFrame;", "bitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "<init>", "(Lcom/wangzan101/mika/task/ui/ReplayFrame;Landroidx/compose/ui/graphics/ImageBitmap;)V", "getFrame", "()Lcom/wangzan101/mika/task/ui/ReplayFrame;", "getBitmap", "()Landroidx/compose/ui/graphics/ImageBitmap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class LoadedPlayback {
    private final ImageBitmap bitmap;
    private final ReplayFrame frame;

    public static /* synthetic */ LoadedPlayback copy$default(LoadedPlayback loadedPlayback, ReplayFrame replayFrame, ImageBitmap imageBitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            replayFrame = loadedPlayback.frame;
        }
        if ((i & 2) != 0) {
            imageBitmap = loadedPlayback.bitmap;
        }
        return loadedPlayback.copy(replayFrame, imageBitmap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReplayFrame getFrame() {
        return this.frame;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageBitmap getBitmap() {
        return this.bitmap;
    }

    public final LoadedPlayback copy(ReplayFrame frame, ImageBitmap bitmap) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return new LoadedPlayback(frame, bitmap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadedPlayback)) {
            return false;
        }
        LoadedPlayback loadedPlayback = (LoadedPlayback) other;
        return Intrinsics.areEqual(this.frame, loadedPlayback.frame) && Intrinsics.areEqual(this.bitmap, loadedPlayback.bitmap);
    }

    public int hashCode() {
        int iHashCode = this.frame.hashCode() * 31;
        ImageBitmap imageBitmap = this.bitmap;
        return iHashCode + (imageBitmap == null ? 0 : imageBitmap.hashCode());
    }

    public String toString() {
        return "LoadedPlayback(frame=" + this.frame + ", bitmap=" + this.bitmap + ")";
    }

    public LoadedPlayback(ReplayFrame frame, ImageBitmap imageBitmap) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.frame = frame;
        this.bitmap = imageBitmap;
    }

    public final ImageBitmap getBitmap() {
        return this.bitmap;
    }

    public final ReplayFrame getFrame() {
        return this.frame;
    }
}
