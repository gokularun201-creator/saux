package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.interfaces.RSAPublicKey;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdbIdentity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbPublicKey;", "", "<init>", "()V", "WORDS", "", "SIZE", "encode", "", "key", "Ljava/security/interfaces/RSAPublicKey;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbPublicKey {
    public static final AdbPublicKey INSTANCE = new AdbPublicKey();
    public static final int SIZE = 524;
    private static final int WORDS = 64;

    private AdbPublicKey() {
    }

    public final byte[] encode(RSAPublicKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        BigInteger modulus = key.getModulus();
        if (modulus.bitLength() != 2048) {
            throw new IllegalArgumentException("adb keys are RSA-2048".toString());
        }
        BigInteger bigIntegerShiftLeft = BigInteger.ONE.shiftLeft(32);
        Intrinsics.checkNotNull(bigIntegerShiftLeft);
        BigInteger bigIntegerModInverse = modulus.mod(bigIntegerShiftLeft).modInverse(bigIntegerShiftLeft);
        Intrinsics.checkNotNullExpressionValue(bigIntegerModInverse, "modInverse(...)");
        BigInteger bigIntegerSubtract = bigIntegerShiftLeft.subtract(bigIntegerModInverse);
        Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
        BigInteger bigIntegerMod = BigInteger.ONE.shiftLeft(4096).mod(modulus);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(SIZE).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(64);
        byteBufferOrder.putInt(bigIntegerSubtract.intValue());
        EdPoint.Companion companion = EdPoint.INSTANCE;
        Intrinsics.checkNotNull(modulus);
        byteBufferOrder.put(companion.toLe(modulus, 256));
        EdPoint.Companion companion2 = EdPoint.INSTANCE;
        Intrinsics.checkNotNull(bigIntegerMod);
        byteBufferOrder.put(companion2.toLe(bigIntegerMod, 256));
        byteBufferOrder.putInt(key.getPublicExponent().intValue());
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }
}
