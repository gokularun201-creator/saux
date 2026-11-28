package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: loaded from: classes5.dex */
public class CPInt extends CPConstant<CPInt> {
    private final int value;

    public CPInt(int i) {
        this.value = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPInt cPInt) {
        return Integer.compare(this.value, cPInt.value);
    }

    public int getInt() {
        return this.value;
    }
}
