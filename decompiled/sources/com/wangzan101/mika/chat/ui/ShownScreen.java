package com.wangzan101.mika.chat.ui;

import androidx.compose.ui.graphics.ImageBitmap;
import com.wangzan101.mika.core.screen.user.UserScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ShownScreen;", "", "screen", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", "thumb", "Landroidx/compose/ui/graphics/ImageBitmap;", "<init>", "(Lcom/wangzan101/mika/core/screen/user/UserScreen;Landroidx/compose/ui/graphics/ImageBitmap;)V", "getScreen", "()Lcom/wangzan101/mika/core/screen/user/UserScreen;", "getThumb", "()Landroidx/compose/ui/graphics/ImageBitmap;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShownScreen {
    public static final int $stable = 8;
    private final UserScreen screen;
    private final ImageBitmap thumb;

    public ShownScreen(UserScreen screen, ImageBitmap imageBitmap) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
        this.thumb = imageBitmap;
    }

    public final UserScreen getScreen() {
        return this.screen;
    }

    public final ImageBitmap getThumb() {
        return this.thumb;
    }
}
