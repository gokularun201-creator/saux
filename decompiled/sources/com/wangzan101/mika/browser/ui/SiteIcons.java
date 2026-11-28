package com.wangzan101.mika.browser.ui;

import android.util.LruCache;
import androidx.compose.ui.graphics.ImageBitmap;
import kotlin.Metadata;

/* JADX INFO: compiled from: BrowserPageParts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/browser/ui/SiteIcons;", "", "<init>", "()V", "cache", "Landroid/util/LruCache;", "", "Landroidx/compose/ui/graphics/ImageBitmap;", "getCache", "()Landroid/util/LruCache;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class SiteIcons {
    public static final SiteIcons INSTANCE = new SiteIcons();
    private static final LruCache<String, ImageBitmap> cache = new LruCache<>(64);

    private SiteIcons() {
    }

    public final LruCache<String, ImageBitmap> getCache() {
        return cache;
    }
}
