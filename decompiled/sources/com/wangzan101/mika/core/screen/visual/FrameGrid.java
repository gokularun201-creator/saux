package com.wangzan101.mika.core.screen.visual;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameGrid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "", "cols", "", "rows", "luma", "", "<init>", "(II[I)V", "getCols", "()I", "getRows", "getLuma", "()[I", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameGrid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int SAMPLES = 2;
    private final int cols;
    private final int[] luma;
    private final int rows;

    public FrameGrid(int i, int i2, int[] luma) {
        Intrinsics.checkNotNullParameter(luma, "luma");
        this.cols = i;
        this.rows = i2;
        this.luma = luma;
        if (luma.length != i * i2) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final int getCols() {
        return this.cols;
    }

    public final int[] getLuma() {
        return this.luma;
    }

    public final int getRows() {
        return this.rows;
    }

    /* JADX INFO: compiled from: FrameGrid.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bJ\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/screen/visual/FrameGrid$Companion;", "", "<init>", "()V", "SAMPLES", "", "sample", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "width", "height", "pixel", "Lkotlin/Function2;", "luma", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FrameGrid sample(int width, int height, Function2<? super Integer, ? super Integer, Integer> pixel) {
            Intrinsics.checkNotNullParameter(pixel, "pixel");
            int i = width / 24;
            int i2 = height / 48;
            if (i == 0 || i2 == 0) {
                return null;
            }
            int[] iArr = new int[1152];
            for (int i3 = 0; i3 < 48; i3++) {
                for (int i4 = 0; i4 < 24; i4++) {
                    int iLuma = 0;
                    for (int i5 = 0; i5 < 2; i5++) {
                        for (int i6 = 0; i6 < 2; i6++) {
                            iLuma += luma(pixel.invoke(Integer.valueOf((i4 * i) + ((((i6 * 2) + 1) * i) / 4)), Integer.valueOf((i3 * i2) + ((((i5 * 2) + 1) * i2) / 4))).intValue());
                        }
                    }
                    iArr[(i3 * 24) + i4] = iLuma / 4;
                }
            }
            return new FrameGrid(24, 48, iArr);
        }

        private final int luma(int p) {
            return (((((p >> 16) & 255) * 3) + (((p >> 8) & 255) * 6)) + (p & 255)) / 10;
        }
    }
}
