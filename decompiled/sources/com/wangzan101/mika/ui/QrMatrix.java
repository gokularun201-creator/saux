package com.wangzan101.mika.ui;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QrCodeImage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0086\u0002J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/ui/QrMatrix;", "", "size", "", "cells", "", "<init>", "(I[Z)V", "getSize", "()I", "get", "", "x", "y", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QrMatrix {
    public static final int $stable = 8;
    private final boolean[] cells;
    private final int size;

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final boolean[] getCells() {
        return this.cells;
    }

    public static /* synthetic */ QrMatrix copy$default(QrMatrix qrMatrix, int i, boolean[] zArr, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qrMatrix.size;
        }
        if ((i2 & 2) != 0) {
            zArr = qrMatrix.cells;
        }
        return qrMatrix.copy(i, zArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    public final QrMatrix copy(int size, boolean[] cells) {
        Intrinsics.checkNotNullParameter(cells, "cells");
        return new QrMatrix(size, cells);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QrMatrix)) {
            return false;
        }
        QrMatrix qrMatrix = (QrMatrix) other;
        return this.size == qrMatrix.size && Intrinsics.areEqual(this.cells, qrMatrix.cells);
    }

    public int hashCode() {
        return (Integer.hashCode(this.size) * 31) + Arrays.hashCode(this.cells);
    }

    public String toString() {
        return "QrMatrix(size=" + this.size + ", cells=" + Arrays.toString(this.cells) + ")";
    }

    public QrMatrix(int i, boolean[] cells) {
        Intrinsics.checkNotNullParameter(cells, "cells");
        this.size = i;
        this.cells = cells;
    }

    public final int getSize() {
        return this.size;
    }

    public final boolean get(int x, int y) {
        return this.cells[(y * this.size) + x];
    }
}
