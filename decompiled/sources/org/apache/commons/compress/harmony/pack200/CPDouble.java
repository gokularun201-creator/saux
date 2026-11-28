package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: loaded from: classes5.dex */
public class CPDouble extends CPConstant<CPDouble> {
    private final double value;

    public CPDouble(double d) {
        this.value = d;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPDouble cPDouble) {
        return Double.compare(this.value, cPDouble.value);
    }

    public double getDouble() {
        return this.value;
    }
}
