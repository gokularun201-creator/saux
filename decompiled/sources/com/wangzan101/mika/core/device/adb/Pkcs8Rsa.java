package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdbIdentity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/Pkcs8Rsa;", "", "<init>", "()V", "publicExponent", "Ljava/math/BigInteger;", "pkcs8", "", "Der", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pkcs8Rsa {
    public static final Pkcs8Rsa INSTANCE = new Pkcs8Rsa();

    private Pkcs8Rsa() {
    }

    public final BigInteger publicExponent(byte[] pkcs8) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(pkcs8, "pkcs8");
        try {
            Result.Companion companion = Result.INSTANCE;
            Pkcs8Rsa pkcs8Rsa = this;
            Der der = new Der(new Der(pkcs8).read(48));
            der.read(2);
            der.read(48);
            Der der2 = new Der(new Der(der.read(4)).read(48));
            der2.read(2);
            der2.read(2);
            objM9749constructorimpl = Result.m9749constructorimpl(new BigInteger(der2.read(2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (BigInteger) objM9749constructorimpl;
    }

    /* JADX INFO: compiled from: AdbIdentity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/Pkcs8Rsa$Der;", "", "b", "", "<init>", "([B)V", "pos", "", "read", "tag", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Der {
        private final byte[] b;
        private int pos;

        public Der(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            this.b = b;
        }

        public final byte[] read(int tag) {
            byte[] bArr = this.b;
            int i = this.pos;
            int i2 = i + 1;
            this.pos = i2;
            if ((bArr[i] & UByte.MAX_VALUE) != tag) {
                throw new IllegalArgumentException("unexpected tag".toString());
            }
            this.pos = i + 2;
            byte b = bArr[i2];
            int i3 = b & UByte.MAX_VALUE;
            if (i3 >= 128) {
                int i4 = b & 127;
                if (1 > i4 || i4 >= 4) {
                    throw new IllegalArgumentException("unsupported length".toString());
                }
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    byte[] bArr2 = this.b;
                    int i7 = this.pos;
                    this.pos = i7 + 1;
                    i5 = (i5 << 8) | (bArr2[i7] & UByte.MAX_VALUE);
                }
                i3 = i5;
            }
            int i8 = this.pos;
            int i9 = i8 + i3;
            byte[] bArr3 = this.b;
            if (i9 > bArr3.length) {
                throw new IllegalArgumentException("truncated".toString());
            }
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArr3, i8, i8 + i3);
            this.pos += i3;
            return bArrCopyOfRange;
        }
    }
}
