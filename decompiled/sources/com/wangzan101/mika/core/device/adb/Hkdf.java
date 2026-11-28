package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/Hkdf;", "", "<init>", "()V", "sha256", "", "ikm", "salt", "info", "length", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Hkdf {
    public static final Hkdf INSTANCE = new Hkdf();

    private Hkdf() {
    }

    public final byte[] sha256(byte[] ikm, byte[] salt, byte[] info, int length) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(ikm, "ikm");
        Intrinsics.checkNotNullParameter(info, "info");
        if (1 > length || length >= 8161) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        if (salt == null || salt.length == 0) {
            salt = new byte[32];
        }
        mac.init(new SecretKeySpec(salt, "HmacSHA256"));
        mac.init(new SecretKeySpec(mac.doFinal(ikm), "HmacSHA256"));
        byte[] bArr = new byte[length];
        byte[] bArrDoFinal = new byte[0];
        int i = 1;
        int i2 = 0;
        while (i2 < length) {
            mac.update(bArrDoFinal);
            mac.update(info);
            mac.update((byte) i);
            bArrDoFinal = mac.doFinal();
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            int iMin = Math.min(bArrDoFinal.length, length - i2);
            System.arraycopy(bArrDoFinal, 0, bArr, i2, iMin);
            i2 += iMin;
            i++;
        }
        return bArr;
    }
}
