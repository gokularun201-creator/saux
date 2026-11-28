package org.apache.commons.compress.harmony.pack200;

/* JADX INFO: loaded from: classes5.dex */
public class CPClass extends CPConstant<CPClass> {
    private final String className;
    private final boolean isInnerClass;
    private final CPUTF8 value;

    public CPClass(CPUTF8 cputf8) {
        this.value = cputf8;
        String underlyingString = cputf8.getUnderlyingString();
        this.className = underlyingString;
        for (char c : underlyingString.toCharArray()) {
            if (c <= '-') {
                this.isInnerClass = true;
                return;
            }
        }
        this.isInnerClass = false;
    }

    @Override // java.lang.Comparable
    public int compareTo(CPClass cPClass) {
        return this.className.compareTo(cPClass.className);
    }

    public int getIndexInCpUtf8() {
        return this.value.getIndex();
    }

    public boolean isInnerClass() {
        return this.isInnerClass;
    }

    public String toString() {
        return this.className;
    }
}
