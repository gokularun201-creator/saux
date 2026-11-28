package org.apache.commons.compress.harmony.unpack200;

import java.util.Iterator;
import java.util.List;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;
import org.apache.commons.compress.harmony.unpack200.bytecode.ClassFileEntry;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes5.dex */
public class SegmentConstantPool {
    public static final int ALL = 0;
    public static final int CP_CLASS = 7;
    public static final int CP_DESCR = 9;
    public static final int CP_DOUBLE = 5;
    public static final int CP_FIELD = 10;
    public static final int CP_FLOAT = 3;
    public static final int CP_IMETHOD = 12;
    public static final int CP_INT = 2;
    public static final int CP_LONG = 4;
    public static final int CP_METHOD = 11;
    public static final int CP_STRING = 6;
    protected static final String INITSTRING = "<init>";
    protected static final String REGEX_MATCH_ALL = ".*";
    protected static final String REGEX_MATCH_INIT = "^<init>.*";
    public static final int SIGNATURE = 8;
    public static final int UTF_8 = 1;
    private final SegmentConstantPoolArrayCache arrayCache = new SegmentConstantPoolArrayCache();
    private final CpBands bands;

    protected static boolean regexMatches(String str, String str2) {
        if (REGEX_MATCH_ALL.equals(str)) {
            return true;
        }
        if (REGEX_MATCH_INIT.equals(str)) {
            if (str2.length() < INITSTRING.length()) {
                return false;
            }
            return INITSTRING.equals(str2.substring(0, INITSTRING.length()));
        }
        throw new Error("regex trying to match a pattern I don't know: " + str);
    }

    static int toIndex(long j) throws Pack200Exception {
        if (j < 0) {
            throw new Pack200Exception("Cannot have a negative index.");
        }
        return toIntExact(j);
    }

    static int toIntExact(long j) throws Pack200Exception {
        try {
            return Math.toIntExact(j);
        } catch (ArithmeticException e) {
            throw new Pack200Exception("index", e);
        }
    }

    public SegmentConstantPool(CpBands cpBands) {
        this.bands = cpBands;
    }

    public ConstantPoolEntry getClassPoolEntry(String str) throws Pack200Exception {
        int iMatchSpecificPoolEntryIndex = matchSpecificPoolEntryIndex(this.bands.getCpClass(), str, 0);
        if (iMatchSpecificPoolEntryIndex == -1) {
            return null;
        }
        return getConstantPoolEntry(7, iMatchSpecificPoolEntryIndex);
    }

    public ConstantPoolEntry getClassSpecificPoolEntry(int i, long j, String str) throws Pack200Exception {
        String[] cpFieldClass;
        switch (i) {
            case 10:
                cpFieldClass = this.bands.getCpFieldClass();
                break;
            case 11:
                cpFieldClass = this.bands.getCpMethodClass();
                break;
            case 12:
                cpFieldClass = this.bands.getCpIMethodClass();
                break;
            default:
                throw new Pack200Exception("Type is not supported yet: " + i);
        }
        return getConstantPoolEntry(i, matchSpecificPoolEntryIndex(cpFieldClass, str, toIndex(j)));
    }

    public ConstantPoolEntry getConstantPoolEntry(int i, long j) throws Pack200Exception {
        if (j == -1) {
            return null;
        }
        int index = toIndex(j);
        switch (i) {
            case 1:
                return this.bands.cpUTF8Value(index);
            case 2:
                return this.bands.cpIntegerValue(index);
            case 3:
                return this.bands.cpFloatValue(index);
            case 4:
                return this.bands.cpLongValue(index);
            case 5:
                return this.bands.cpDoubleValue(index);
            case 6:
                return this.bands.cpStringValue(index);
            case 7:
                return this.bands.cpClassValue(index);
            case 8:
                throw new Pack200Exception("Type SIGNATURE is not supported yet: 8");
            case 9:
                throw new Pack200Exception("Type CP_DESCR is not supported yet: 9");
            case 10:
                return this.bands.cpFieldValue(index);
            case 11:
                return this.bands.cpMethodValue(index);
            case 12:
                return this.bands.cpIMethodValue(index);
            default:
                throw new Pack200Exception("Type is not supported yet: " + i);
        }
    }

    public ConstantPoolEntry getInitMethodPoolEntry(int i, long j, String str) throws Pack200Exception {
        if (i != 11) {
            throw new Pack200Exception("Nothing but CP_METHOD can be an <init>");
        }
        return getConstantPoolEntry(i, matchSpecificPoolEntryIndex(this.bands.getCpMethodClass(), this.bands.getCpMethodDescriptor(), str, REGEX_MATCH_INIT, toIndex(j)));
    }

    public ClassFileEntry getValue(int i, long j) throws Pack200Exception {
        int i2 = (int) j;
        if (i2 == -1) {
            return null;
        }
        if (i2 < 0) {
            throw new Pack200Exception("Cannot have a negative range");
        }
        switch (i) {
            case 1:
                return this.bands.cpUTF8Value(i2);
            case 2:
                return this.bands.cpIntegerValue(i2);
            case 3:
                return this.bands.cpFloatValue(i2);
            case 4:
                return this.bands.cpLongValue(i2);
            case 5:
                return this.bands.cpDoubleValue(i2);
            case 6:
                return this.bands.cpStringValue(i2);
            case 7:
                return this.bands.cpClassValue(i2);
            case 8:
                return this.bands.cpSignatureValue(i2);
            case 9:
                return this.bands.cpNameAndTypeValue(i2);
            default:
                throw new Error("Tried to get a value I don't know about: " + i);
        }
    }

    protected int matchSpecificPoolEntryIndex(String[] strArr, String str, int i) {
        return matchSpecificPoolEntryIndex(strArr, strArr, str, REGEX_MATCH_ALL, i);
    }

    protected int matchSpecificPoolEntryIndex(String[] strArr, String[] strArr2, String str, String str2, int i) {
        List<Integer> listIndexesForArrayKey = this.arrayCache.indexesForArrayKey(strArr, str);
        if (listIndexesForArrayKey.isEmpty()) {
            return -1;
        }
        Iterator<Integer> it = listIndexesForArrayKey.iterator();
        int i2 = -1;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (regexMatches(str2, strArr2[iIntValue]) && (i2 = i2 + 1) == i) {
                return iIntValue;
            }
        }
        return -1;
    }
}
