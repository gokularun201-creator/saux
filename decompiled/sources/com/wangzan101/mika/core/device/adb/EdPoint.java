package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.math.BigInteger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* JADX INFO: compiled from: Ed25519.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\t\u0010\u000b\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/EdPoint;", "", "x", "Ljava/math/BigInteger;", "y", CompressorStreamFactory.Z, "t", "<init>", "(Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;)V", "plus", "o", "unaryMinus", "minus", "times", "k", "affine", "Lkotlin/Pair;", "encode", "", "equals", "", "other", "hashCode", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EdPoint {
    private static final EdPoint BASE;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final BigInteger D;
    private static final BigInteger D2;
    private static final EdPoint IDENTITY;
    private static final BigInteger L;
    private static final BigInteger P;
    private static final BigInteger SQRT_M1;
    private static final BigInteger TWO;
    private final BigInteger t;
    private final BigInteger x;
    private final BigInteger y;
    private final BigInteger z;

    public /* synthetic */ EdPoint(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, DefaultConstructorMarker defaultConstructorMarker) {
        this(bigInteger, bigInteger2, bigInteger3, bigInteger4);
    }

    private EdPoint(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.x = bigInteger;
        this.y = bigInteger2;
        this.z = bigInteger3;
        this.t = bigInteger4;
    }

    public final EdPoint plus(EdPoint o) {
        Intrinsics.checkNotNullParameter(o, "o");
        BigInteger bigIntegerSubtract = this.y.subtract(this.x);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        BigInteger bigIntegerSubtract2 = o.y.subtract(o.x);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
        BigInteger bigIntegerMultiply = bigIntegerSubtract.multiply(bigIntegerSubtract2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        BigInteger bigInteger = P;
        BigInteger bigIntegerRemainder = bigIntegerMultiply.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder, "remainder(...)");
        BigInteger bigIntegerAdd = this.y.add(this.x);
        Intrinsics.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
        BigInteger bigIntegerAdd2 = o.y.add(o.x);
        Intrinsics.checkNotNullExpressionValue(bigIntegerAdd2, "add(...)");
        BigInteger bigIntegerMultiply2 = bigIntegerAdd.multiply(bigIntegerAdd2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
        BigInteger bigIntegerRemainder2 = bigIntegerMultiply2.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder2, "remainder(...)");
        BigInteger bigIntegerMultiply3 = this.t.multiply(D2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply3, "multiply(...)");
        BigInteger bigIntegerRemainder3 = bigIntegerMultiply3.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder3, "remainder(...)");
        BigInteger bigIntegerMultiply4 = bigIntegerRemainder3.multiply(o.t);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply4, "multiply(...)");
        BigInteger bigIntegerRemainder4 = bigIntegerMultiply4.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder4, "remainder(...)");
        BigInteger bigInteger2 = this.z;
        BigInteger TWO2 = TWO;
        Intrinsics.checkNotNullExpressionValue(TWO2, "TWO");
        BigInteger bigIntegerMultiply5 = bigInteger2.multiply(TWO2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply5, "multiply(...)");
        BigInteger bigIntegerMultiply6 = bigIntegerMultiply5.multiply(o.z);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply6, "multiply(...)");
        BigInteger bigIntegerRemainder5 = bigIntegerMultiply6.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder5, "remainder(...)");
        BigInteger bigIntegerSubtract3 = bigIntegerRemainder2.subtract(bigIntegerRemainder);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract3, "subtract(...)");
        BigInteger bigIntegerSubtract4 = bigIntegerRemainder5.subtract(bigIntegerRemainder4);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract4, "subtract(...)");
        BigInteger bigIntegerAdd3 = bigIntegerRemainder5.add(bigIntegerRemainder4);
        Intrinsics.checkNotNullExpressionValue(bigIntegerAdd3, "add(...)");
        BigInteger bigIntegerAdd4 = bigIntegerRemainder2.add(bigIntegerRemainder);
        Intrinsics.checkNotNullExpressionValue(bigIntegerAdd4, "add(...)");
        BigInteger bigIntegerMultiply7 = bigIntegerSubtract3.multiply(bigIntegerSubtract4);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply7, "multiply(...)");
        BigInteger bigIntegerRemainder6 = bigIntegerMultiply7.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder6, "remainder(...)");
        BigInteger bigIntegerMultiply8 = bigIntegerAdd3.multiply(bigIntegerAdd4);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply8, "multiply(...)");
        BigInteger bigIntegerRemainder7 = bigIntegerMultiply8.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder7, "remainder(...)");
        BigInteger bigIntegerMultiply9 = bigIntegerSubtract4.multiply(bigIntegerAdd3);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply9, "multiply(...)");
        BigInteger bigIntegerRemainder8 = bigIntegerMultiply9.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder8, "remainder(...)");
        BigInteger bigIntegerMultiply10 = bigIntegerSubtract3.multiply(bigIntegerAdd4);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply10, "multiply(...)");
        BigInteger bigIntegerRemainder9 = bigIntegerMultiply10.remainder(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder9, "remainder(...)");
        return new EdPoint(bigIntegerRemainder6, bigIntegerRemainder7, bigIntegerRemainder8, bigIntegerRemainder9);
    }

    public final EdPoint unaryMinus() {
        BigInteger bigInteger = P;
        BigInteger bigIntegerMod = this.x.mod(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMod, "mod(...)");
        BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerMod);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        BigInteger bigInteger2 = this.y;
        BigInteger bigInteger3 = this.z;
        BigInteger bigIntegerMod2 = this.t.mod(bigInteger);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMod2, "mod(...)");
        BigInteger bigIntegerSubtract2 = bigInteger.subtract(bigIntegerMod2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
        return new EdPoint(bigIntegerSubtract, bigInteger2, bigInteger3, bigIntegerSubtract2);
    }

    public final EdPoint minus(EdPoint o) {
        Intrinsics.checkNotNullParameter(o, "o");
        return plus(o.unaryMinus());
    }

    public final EdPoint times(BigInteger k) {
        Intrinsics.checkNotNullParameter(k, "k");
        if (k.signum() < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        EdPoint edPointPlus = IDENTITY;
        int iBitLength = k.bitLength();
        while (true) {
            iBitLength--;
            if (-1 >= iBitLength) {
                return edPointPlus;
            }
            edPointPlus = edPointPlus.plus(edPointPlus);
            if (k.testBit(iBitLength)) {
                edPointPlus = edPointPlus.plus(this);
            }
        }
    }

    public final Pair<BigInteger, BigInteger> affine() {
        BigInteger bigInteger = this.z;
        BigInteger bigInteger2 = P;
        BigInteger bigIntegerModInverse = bigInteger.mod(bigInteger2).modInverse(bigInteger2);
        BigInteger bigInteger3 = this.x;
        Intrinsics.checkNotNull(bigIntegerModInverse);
        BigInteger bigIntegerMultiply = bigInteger3.multiply(bigIntegerModInverse);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger2);
        BigInteger bigIntegerMultiply2 = this.y.multiply(bigIntegerModInverse);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
        return TuplesKt.to(bigIntegerMod, bigIntegerMultiply2.mod(bigInteger2));
    }

    public final byte[] encode() {
        BigInteger bigInteger = this.z;
        BigInteger bigInteger2 = P;
        BigInteger bigIntegerModInverse = bigInteger.mod(bigInteger2).modInverse(bigInteger2);
        BigInteger bigInteger3 = this.x;
        Intrinsics.checkNotNull(bigIntegerModInverse);
        BigInteger bigIntegerMultiply = bigInteger3.multiply(bigIntegerModInverse);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        BigInteger bigIntegerRemainder = bigIntegerMultiply.remainder(bigInteger2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder, "remainder(...)");
        BigInteger bigIntegerMultiply2 = this.y.multiply(bigIntegerModInverse);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
        BigInteger bigIntegerMod = bigIntegerMultiply2.mod(bigInteger2);
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(bigIntegerMod);
        byte[] le = companion.toLe(bigIntegerMod, 32);
        if (bigIntegerRemainder.mod(bigInteger2).testBit(0)) {
            le[31] = (byte) (le[31] | ByteCompanionObject.MIN_VALUE);
        }
        return le;
    }

    public boolean equals(Object other) {
        if (other instanceof EdPoint) {
            EdPoint edPoint = (EdPoint) other;
            BigInteger bigIntegerMultiply = this.x.multiply(edPoint.z);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
            BigInteger bigIntegerMultiply2 = edPoint.x.multiply(this.z);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
            BigInteger bigIntegerSubtract = bigIntegerMultiply.subtract(bigIntegerMultiply2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
            BigInteger bigInteger = P;
            if (bigIntegerSubtract.mod(bigInteger).signum() == 0) {
                BigInteger bigIntegerMultiply3 = this.y.multiply(edPoint.z);
                Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply3, "multiply(...)");
                BigInteger bigIntegerMultiply4 = edPoint.y.multiply(this.z);
                Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply4, "multiply(...)");
                BigInteger bigIntegerSubtract2 = bigIntegerMultiply3.subtract(bigIntegerMultiply4);
                Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
                if (bigIntegerSubtract2.mod(bigInteger).signum() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(encode());
    }

    /* JADX INFO: compiled from: Ed25519.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0017J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/EdPoint$Companion;", "", "<init>", "()V", "TWO", "Ljava/math/BigInteger;", "kotlin.jvm.PlatformType", "P", "getP", "()Ljava/math/BigInteger;", "L", "getL", "D", "D2", "SQRT_M1", "IDENTITY", "Lcom/wangzan101/mika/core/device/adb/EdPoint;", "getIDENTITY", "()Lcom/wangzan101/mika/core/device/adb/EdPoint;", "BASE", "getBASE", "decode", "bytes", "", "fromLe", "b", "toLe", "n", "len", "", "hex", "s", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BigInteger getP() {
            return EdPoint.P;
        }

        public final BigInteger getL() {
            return EdPoint.L;
        }

        public final EdPoint getIDENTITY() {
            return EdPoint.IDENTITY;
        }

        public final EdPoint getBASE() {
            return EdPoint.BASE;
        }

        public final EdPoint decode(byte[] bytes) {
            BigInteger bigIntegerSubtract;
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            if (bytes.length != 32) {
                return null;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bytes, bytes.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            byte b = bArrCopyOf[31];
            int i = (b >>> 7) & 1;
            bArrCopyOf[31] = (byte) (b & 127);
            BigInteger bigIntegerFromLe = fromLe(bArrCopyOf);
            if (bigIntegerFromLe.compareTo(getP()) >= 0) {
                return null;
            }
            BigInteger bigIntegerMultiply = bigIntegerFromLe.multiply(bigIntegerFromLe);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
            BigInteger bigIntegerRemainder = bigIntegerMultiply.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder, "remainder(...)");
            BigInteger ONE = BigInteger.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
            BigInteger bigIntegerSubtract2 = bigIntegerRemainder.subtract(ONE);
            Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
            BigInteger bigIntegerMod = bigIntegerSubtract2.mod(getP());
            BigInteger bigIntegerMultiply2 = EdPoint.D.multiply(bigIntegerRemainder);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
            BigInteger ONE2 = BigInteger.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE2, "ONE");
            BigInteger bigIntegerAdd = bigIntegerMultiply2.add(ONE2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
            BigInteger bigIntegerRemainder2 = bigIntegerAdd.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder2, "remainder(...)");
            BigInteger bigIntegerMultiply3 = bigIntegerRemainder2.multiply(bigIntegerRemainder2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply3, "multiply(...)");
            BigInteger bigIntegerRemainder3 = bigIntegerMultiply3.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder3, "remainder(...)");
            BigInteger bigIntegerMultiply4 = bigIntegerRemainder3.multiply(bigIntegerRemainder2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply4, "multiply(...)");
            BigInteger bigIntegerRemainder4 = bigIntegerMultiply4.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder4, "remainder(...)");
            BigInteger bigIntegerMultiply5 = bigIntegerRemainder4.multiply(bigIntegerRemainder4);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply5, "multiply(...)");
            BigInteger bigIntegerRemainder5 = bigIntegerMultiply5.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder5, "remainder(...)");
            BigInteger bigIntegerMultiply6 = bigIntegerRemainder5.multiply(bigIntegerRemainder2);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply6, "multiply(...)");
            BigInteger bigIntegerRemainder6 = bigIntegerMultiply6.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder6, "remainder(...)");
            Intrinsics.checkNotNull(bigIntegerMod);
            BigInteger bigIntegerMultiply7 = bigIntegerMod.multiply(bigIntegerRemainder4);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply7, "multiply(...)");
            BigInteger bigIntegerRemainder7 = bigIntegerMultiply7.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder7, "remainder(...)");
            BigInteger bigIntegerMultiply8 = bigIntegerMod.multiply(bigIntegerRemainder6);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply8, "multiply(...)");
            BigInteger bigIntegerRemainder8 = bigIntegerMultiply8.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder8, "remainder(...)");
            BigInteger p = getP();
            BigInteger bigIntegerValueOf = BigInteger.valueOf(5L);
            Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
            BigInteger bigIntegerSubtract3 = p.subtract(bigIntegerValueOf);
            Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract3, "subtract(...)");
            BigInteger bigIntegerModPow = bigIntegerRemainder8.modPow(bigIntegerSubtract3.shiftRight(3), getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerModPow, "modPow(...)");
            BigInteger bigIntegerMultiply9 = bigIntegerRemainder7.multiply(bigIntegerModPow);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply9, "multiply(...)");
            BigInteger bigIntegerRemainder9 = bigIntegerMultiply9.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder9, "remainder(...)");
            BigInteger bigIntegerMultiply10 = bigIntegerRemainder2.multiply(bigIntegerRemainder9);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply10, "multiply(...)");
            BigInteger bigIntegerRemainder10 = bigIntegerMultiply10.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder10, "remainder(...)");
            BigInteger bigIntegerMultiply11 = bigIntegerRemainder10.multiply(bigIntegerRemainder9);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply11, "multiply(...)");
            BigInteger bigIntegerRemainder11 = bigIntegerMultiply11.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder11, "remainder(...)");
            if (!Intrinsics.areEqual(bigIntegerRemainder11, bigIntegerMod)) {
                BigInteger bigIntegerSubtract4 = getP().subtract(bigIntegerMod);
                Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract4, "subtract(...)");
                if (!Intrinsics.areEqual(bigIntegerRemainder11, bigIntegerSubtract4.mod(getP()))) {
                    return null;
                }
                BigInteger bigIntegerMultiply12 = bigIntegerRemainder9.multiply(EdPoint.SQRT_M1);
                Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply12, "multiply(...)");
                bigIntegerRemainder9 = bigIntegerMultiply12.remainder(getP());
                Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder9, "remainder(...)");
            }
            if (bigIntegerRemainder9.signum() == 0 && i == 1) {
                return null;
            }
            if (bigIntegerRemainder9.testBit(0) != (i == 1)) {
                bigIntegerSubtract = getP().subtract(bigIntegerRemainder9);
                Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
            } else {
                bigIntegerSubtract = bigIntegerRemainder9;
            }
            BigInteger ONE3 = BigInteger.ONE;
            Intrinsics.checkNotNullExpressionValue(ONE3, "ONE");
            BigInteger bigIntegerMultiply13 = bigIntegerSubtract.multiply(bigIntegerFromLe);
            Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply13, "multiply(...)");
            BigInteger bigIntegerRemainder12 = bigIntegerMultiply13.remainder(getP());
            Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder12, "remainder(...)");
            return new EdPoint(bigIntegerSubtract, bigIntegerFromLe, ONE3, bigIntegerRemainder12, null);
        }

        public final BigInteger fromLe(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            return new BigInteger(1, ArraysKt.reversedArray(b));
        }

        public final byte[] toLe(BigInteger n, int len) {
            Intrinsics.checkNotNullParameter(n, "n");
            byte[] byteArray = n.toByteArray();
            byte[] bArr = new byte[len];
            int iMin = Math.min(len, byteArray.length);
            for (int i = 0; i < iMin; i++) {
                bArr[i] = byteArray[(byteArray.length - 1) - i];
            }
            if (byteArray.length > len) {
                Intrinsics.checkNotNull(byteArray);
                for (byte b : ArraysKt.copyOfRange(byteArray, 0, byteArray.length - len)) {
                    if (b != 0) {
                        throw new IllegalArgumentException("value too large".toString());
                    }
                }
            }
            return bArr;
        }

        public final byte[] hex(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            int length = s.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                String strSubstring = s.substring(i2, i2 + 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                bArr[i] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            }
            return bArr;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        BigInteger TWO2 = BigInteger.valueOf(2L);
        TWO = TWO2;
        BigInteger bigIntegerPow = TWO2.pow(255);
        Intrinsics.checkNotNullExpressionValue(bigIntegerPow, "pow(...)");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(19L);
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        BigInteger bigIntegerSubtract = bigIntegerPow.subtract(bigIntegerValueOf);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        P = bigIntegerSubtract;
        BigInteger bigIntegerPow2 = TWO2.pow(252);
        Intrinsics.checkNotNullExpressionValue(bigIntegerPow2, "pow(...)");
        BigInteger bigIntegerAdd = bigIntegerPow2.add(new BigInteger("27742317777372353535851937790883648493"));
        Intrinsics.checkNotNullExpressionValue(bigIntegerAdd, "add(...)");
        L = bigIntegerAdd;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(-121665L);
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf2, "valueOf(...)");
        BigInteger bigIntegerModInverse = BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract);
        Intrinsics.checkNotNullExpressionValue(bigIntegerModInverse, "modInverse(...)");
        BigInteger bigIntegerMultiply = bigIntegerValueOf2.multiply(bigIntegerModInverse);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply, "multiply(...)");
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigIntegerSubtract);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMod, "mod(...)");
        D = bigIntegerMod;
        Intrinsics.checkNotNullExpressionValue(TWO2, "TWO");
        BigInteger bigIntegerMultiply2 = bigIntegerMod.multiply(TWO2);
        Intrinsics.checkNotNullExpressionValue(bigIntegerMultiply2, "multiply(...)");
        BigInteger bigIntegerRemainder = bigIntegerMultiply2.remainder(bigIntegerSubtract);
        Intrinsics.checkNotNullExpressionValue(bigIntegerRemainder, "remainder(...)");
        D2 = bigIntegerRemainder;
        BigInteger ONE = BigInteger.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
        BigInteger bigIntegerSubtract2 = bigIntegerSubtract.subtract(ONE);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract2, "subtract(...)");
        BigInteger bigIntegerModPow = TWO2.modPow(bigIntegerSubtract2.shiftRight(2), bigIntegerSubtract);
        Intrinsics.checkNotNullExpressionValue(bigIntegerModPow, "modPow(...)");
        SQRT_M1 = bigIntegerModPow;
        BigInteger ZERO = BigInteger.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        BigInteger ONE2 = BigInteger.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE2, "ONE");
        BigInteger ONE3 = BigInteger.ONE;
        Intrinsics.checkNotNullExpressionValue(ONE3, "ONE");
        BigInteger ZERO2 = BigInteger.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
        IDENTITY = new EdPoint(ZERO, ONE2, ONE3, ZERO2);
        EdPoint edPointDecode = companion.decode(companion.hex("5866666666666666666666666666666666666666666666666666666666666666"));
        if (edPointDecode != null) {
            BASE = edPointDecode;
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
