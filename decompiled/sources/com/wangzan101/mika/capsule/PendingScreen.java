package com.wangzan101.mika.capsule;

import androidx.compose.ui.graphics.ImageBitmap;
import com.wangzan101.mika.core.screen.user.CapturedScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleCardContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/capsule/PendingScreen;", "", "shot", "Lcom/wangzan101/mika/core/screen/user/CapturedScreen;", "thumb", "Landroidx/compose/ui/graphics/ImageBitmap;", "<init>", "(Lcom/wangzan101/mika/core/screen/user/CapturedScreen;Landroidx/compose/ui/graphics/ImageBitmap;)V", "getShot", "()Lcom/wangzan101/mika/core/screen/user/CapturedScreen;", "getThumb", "()Landroidx/compose/ui/graphics/ImageBitmap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingScreen {
    public static final int $stable = 8;
    private final CapturedScreen shot;
    private final ImageBitmap thumb;

    public static /* synthetic */ PendingScreen copy$default(PendingScreen pendingScreen, CapturedScreen capturedScreen, ImageBitmap imageBitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            capturedScreen = pendingScreen.shot;
        }
        if ((i & 2) != 0) {
            imageBitmap = pendingScreen.thumb;
        }
        return pendingScreen.copy(capturedScreen, imageBitmap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CapturedScreen getShot() {
        return this.shot;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImageBitmap getThumb() {
        return this.thumb;
    }

    public final PendingScreen copy(CapturedScreen shot, ImageBitmap thumb) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        return new PendingScreen(shot, thumb);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingScreen)) {
            return false;
        }
        PendingScreen pendingScreen = (PendingScreen) other;
        return Intrinsics.areEqual(this.shot, pendingScreen.shot) && Intrinsics.areEqual(this.thumb, pendingScreen.thumb);
    }

    public int hashCode() {
        int iHashCode = this.shot.hashCode() * 31;
        ImageBitmap imageBitmap = this.thumb;
        return iHashCode + (imageBitmap == null ? 0 : imageBitmap.hashCode());
    }

    public String toString() {
        return "PendingScreen(shot=" + this.shot + ", thumb=" + this.thumb + ")";
    }

    public PendingScreen(CapturedScreen shot, ImageBitmap imageBitmap) {
        Intrinsics.checkNotNullParameter(shot, "shot");
        this.shot = shot;
        this.thumb = imageBitmap;
    }

    public final CapturedScreen getShot() {
        return this.shot;
    }

    public final ImageBitmap getThumb() {
        return this.thumb;
    }
}
