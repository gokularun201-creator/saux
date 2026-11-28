package com.wangzan101.mika.browser;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SiteLooks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/browser/SiteTiles;", "", "<init>", "()V", "PALETTE", "", "", "getPALETTE", "()Ljava/util/List;", "color", "host", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteTiles {
    public static final SiteTiles INSTANCE = new SiteTiles();
    private static final List<Long> PALETTE = CollectionsKt.listOf((Object[]) new Long[]{4293219133L, 4293954084L, 4291404032L, 4281245275L, 4279672992L, 4281302497L, 4284177366L, 4288303056L, 4292232575L, 4285231744L});
    public static final int $stable = 8;

    private SiteTiles() {
    }

    public final List<Long> getPALETTE() {
        return PALETTE;
    }

    public final long color(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String lowerCase = StringsKt.trim((CharSequence) host).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
        int length = strRemovePrefix.length();
        int iCharAt = -2128831035;
        for (int i = 0; i < length; i++) {
            iCharAt = (iCharAt ^ strRemovePrefix.charAt(i)) * 16777619;
        }
        List<Long> list = PALETTE;
        return list.get(Math.floorMod(iCharAt, list.size())).longValue();
    }
}
