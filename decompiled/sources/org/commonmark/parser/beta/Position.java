package org.commonmark.parser.beta;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Position implements Comparable<Position> {
    final int index;
    final int lineIndex;

    Position(int i, int i2) {
        this.lineIndex = i;
        this.index = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Position)) {
            return false;
        }
        Position position = (Position) obj;
        return this.lineIndex == position.lineIndex && this.index == position.index;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.lineIndex), Integer.valueOf(this.index));
    }

    @Override // java.lang.Comparable
    public int compareTo(Position position) {
        int iCompare = Integer.compare(this.lineIndex, position.lineIndex);
        return iCompare != 0 ? iCompare : Integer.compare(this.index, position.index);
    }
}
