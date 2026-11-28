package com.wangzan101.mika.ui.viewer;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ViewerFind.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/TextFinds;", "", "hits", "", "Lcom/wangzan101/mika/ui/viewer/TextHit;", "more", "", "<init>", "(Ljava/util/List;Z)V", "getHits", "()Ljava/util/List;", "getMore", "()Z", "byChunk", "", "", "Lkotlin/ranges/IntRange;", "getByChunk", "()Ljava/util/Map;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextFinds {
    public static final int $stable = 8;
    private final Map<Integer, List<IntRange>> byChunk;
    private final List<TextHit> hits;
    private final boolean more;

    public TextFinds(List<TextHit> hits, boolean z) {
        Intrinsics.checkNotNullParameter(hits, "hits");
        this.hits = hits;
        this.more = z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (TextHit textHit : hits) {
            Integer numValueOf = Integer.valueOf(textHit.getChunk());
            Object obj = linkedHashMap.get(numValueOf);
            if (obj == null) {
                obj = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj);
            }
            ((List) obj).add(textHit.getRange());
        }
        this.byChunk = linkedHashMap;
    }

    public final List<TextHit> getHits() {
        return this.hits;
    }

    public final boolean getMore() {
        return this.more;
    }

    public final Map<Integer, List<IntRange>> getByChunk() {
        return this.byChunk;
    }
}
