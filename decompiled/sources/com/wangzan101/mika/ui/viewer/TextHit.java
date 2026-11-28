package com.wangzan101.mika.ui.viewer;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: ViewerFind.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/TextHit;", "", "chunk", "", "range", "Lkotlin/ranges/IntRange;", "<init>", "(ILkotlin/ranges/IntRange;)V", "getChunk", "()I", "getRange", "()Lkotlin/ranges/IntRange;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextHit {
    public static final int $stable = 8;
    private final int chunk;
    private final IntRange range;

    public static /* synthetic */ TextHit copy$default(TextHit textHit, int i, IntRange intRange, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = textHit.chunk;
        }
        if ((i2 & 2) != 0) {
            intRange = textHit.range;
        }
        return textHit.copy(i, intRange);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getChunk() {
        return this.chunk;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IntRange getRange() {
        return this.range;
    }

    public final TextHit copy(int chunk, IntRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        return new TextHit(chunk, range);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextHit)) {
            return false;
        }
        TextHit textHit = (TextHit) other;
        return this.chunk == textHit.chunk && Intrinsics.areEqual(this.range, textHit.range);
    }

    public int hashCode() {
        return (Integer.hashCode(this.chunk) * 31) + this.range.hashCode();
    }

    public String toString() {
        return "TextHit(chunk=" + this.chunk + ", range=" + this.range + ")";
    }

    public TextHit(int i, IntRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        this.chunk = i;
        this.range = range;
    }

    public final int getChunk() {
        return this.chunk;
    }

    public final IntRange getRange() {
        return this.range;
    }
}
