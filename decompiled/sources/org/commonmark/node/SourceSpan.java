package org.commonmark.node;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class SourceSpan {
    private final int columnIndex;
    private final int inputIndex;
    private final int length;
    private final int lineIndex;

    public static SourceSpan of(int i, int i2, int i3, int i4) {
        return new SourceSpan(i, i2, i3, i4);
    }

    @Deprecated
    public static SourceSpan of(int i, int i2, int i3) {
        return of(i, i2, 0, i3);
    }

    private SourceSpan(int i, int i2, int i3, int i4) {
        if (i < 0) {
            throw new IllegalArgumentException("lineIndex " + i + " must be >= 0");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("columnIndex " + i2 + " must be >= 0");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("inputIndex " + i3 + " must be >= 0");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("length " + i4 + " must be >= 0");
        }
        this.lineIndex = i;
        this.columnIndex = i2;
        this.inputIndex = i3;
        this.length = i4;
    }

    public int getLineIndex() {
        return this.lineIndex;
    }

    public int getColumnIndex() {
        return this.columnIndex;
    }

    public int getInputIndex() {
        return this.inputIndex;
    }

    public int getLength() {
        return this.length;
    }

    public SourceSpan subSpan(int i) {
        return subSpan(i, this.length);
    }

    public SourceSpan subSpan(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("beginIndex " + i + " + must be >= 0");
        }
        int i3 = this.length;
        if (i > i3) {
            throw new IndexOutOfBoundsException("beginIndex " + i + " must be <= length " + this.length);
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("endIndex " + i2 + " + must be >= 0");
        }
        if (i2 > i3) {
            throw new IndexOutOfBoundsException("endIndex " + i2 + " must be <= length " + this.length);
        }
        if (i <= i2) {
            return (i == 0 && i2 == i3) ? this : new SourceSpan(this.lineIndex, this.columnIndex + i, this.inputIndex + i, i2 - i);
        }
        throw new IndexOutOfBoundsException("beginIndex " + i + " must be <= endIndex " + i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SourceSpan sourceSpan = (SourceSpan) obj;
        return this.lineIndex == sourceSpan.lineIndex && this.columnIndex == sourceSpan.columnIndex && this.inputIndex == sourceSpan.inputIndex && this.length == sourceSpan.length;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.lineIndex), Integer.valueOf(this.columnIndex), Integer.valueOf(this.inputIndex), Integer.valueOf(this.length));
    }

    public String toString() {
        return "SourceSpan{line=" + this.lineIndex + ", column=" + this.columnIndex + ", input=" + this.inputIndex + ", length=" + this.length + "}";
    }
}
