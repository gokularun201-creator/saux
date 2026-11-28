package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: loaded from: classes5.dex */
public class CPLong extends CPConstant<CPLong> {
    private final long value;

    public CPLong(long j) {
        this.value = j;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPLong cPLong) {
        return Long.compare(this.value, cPLong.value);
    }

    public long getLong() {
        return this.value;
    }

    public String toString() {
        return "" + this.value;
    }
}
