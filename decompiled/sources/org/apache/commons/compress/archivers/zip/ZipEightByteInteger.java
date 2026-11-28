package org.apache.commons.compress.archivers.zip;

import java.io.Serializable;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public final class ZipEightByteInteger implements Serializable {
    static final int BYTES = 8;
    private static final long serialVersionUID = 1;
    private final long value;
    public static final ZipEightByteInteger ZERO = new ZipEightByteInteger(0);
    private static final BigInteger HIGHEST_BIT = BigInteger.ONE.shiftLeft(63);

    public static byte[] getBytes(BigInteger bigInteger) {
        return getBytes(bigInteger.longValue());
    }

    public static byte[] getBytes(long j) {
        return ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array();
    }

    public static long getLongValue(byte[] bArr) {
        return getLongValue(bArr, 0);
    }

    public static long getLongValue(byte[] bArr, int i) {
        return ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getLong(i);
    }

    public static BigInteger getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public static BigInteger getValue(byte[] bArr, int i) {
        return toUnsignedBigInteger(getLongValue(bArr, i));
    }

    static BigInteger toUnsignedBigInteger(long j) {
        if (j >= 0) {
            return BigInteger.valueOf(j);
        }
        return BigInteger.valueOf(j & Long.MAX_VALUE).add(HIGHEST_BIT);
    }

    public ZipEightByteInteger(BigInteger bigInteger) {
        this.value = bigInteger.longValue();
    }

    public ZipEightByteInteger(byte[] bArr) {
        this(bArr, 0);
    }

    public ZipEightByteInteger(byte[] bArr, int i) {
        this.value = getLongValue(bArr, i);
    }

    public ZipEightByteInteger(long j) {
        this.value = j;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ZipEightByteInteger) && this.value == ((ZipEightByteInteger) obj).value;
    }

    public byte[] getBytes() {
        return getBytes(this.value);
    }

    public long getLongValue() {
        return this.value;
    }

    public BigInteger getValue() {
        return toUnsignedBigInteger(this.value);
    }

    public int hashCode() {
        return Long.hashCode(this.value);
    }

    public String toString() {
        return Long.toUnsignedString(this.value);
    }
}
