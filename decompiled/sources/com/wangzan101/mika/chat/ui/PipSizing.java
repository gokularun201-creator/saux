package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PipSizing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PipSizing;", "", "<init>", "()V", "MIN_SCALE", "", "MAX_SCALE", "scale", "value", "fit", "Lcom/wangzan101/mika/chat/ui/PipSizing$Size;", "baseWidth", "aspect", "availableWidth", "availableHeight", "inset", "Size", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PipSizing {
    public static final int $stable = 0;
    public static final PipSizing INSTANCE = new PipSizing();
    public static final float MAX_SCALE = 1.8f;
    public static final float MIN_SCALE = 0.65f;

    private PipSizing() {
    }

    public final float scale(float value) {
        if (Math.abs(value) <= Float.MAX_VALUE) {
            return RangesKt.coerceIn(value, 0.65f, 1.8f);
        }
        return 1.0f;
    }

    /* JADX INFO: compiled from: PipSizing.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PipSizing$Size;", "", "width", "", "height", "<init>", "(FF)V", "getWidth", "()F", "getHeight", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Size {
        public static final int $stable = 0;
        private final float height;
        private final float width;

        public static /* synthetic */ Size copy$default(Size size, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = size.width;
            }
            if ((i & 2) != 0) {
                f2 = size.height;
            }
            return size.copy(f, f2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getHeight() {
            return this.height;
        }

        public final Size copy(float width, float height) {
            return new Size(width, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Size)) {
                return false;
            }
            Size size = (Size) other;
            return Float.compare(this.width, size.width) == 0 && Float.compare(this.height, size.height) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.width) * 31) + Float.hashCode(this.height);
        }

        public String toString() {
            return "Size(width=" + this.width + ", height=" + this.height + ")";
        }

        public Size(float f, float f2) {
            this.width = f;
            this.height = f2;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getWidth() {
            return this.width;
        }
    }

    public final Size fit(float baseWidth, float aspect, float availableWidth, float availableHeight, float inset) {
        Float fValueOf = Float.valueOf(aspect);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
            fValueOf = null;
        }
        float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 2.2f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(availableWidth, 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(availableHeight, 1.0f);
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast(inset, 0.0f);
        float f = 2;
        float fMin = Math.min(fCoerceAtLeast3, Math.min(fCoerceAtLeast / f, fCoerceAtLeast2 / f));
        float fMin2 = Math.min(RangesKt.coerceAtLeast(baseWidth - fMin, 0.1f), Math.min(fCoerceAtLeast - fMin, (fCoerceAtLeast2 - fMin) / fFloatValue2));
        return new Size(fMin2 + fMin, (fMin2 * fFloatValue2) + fMin);
    }
}
