package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: compiled from: AdbIdentity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ!\u0010\u000b\u001a\u00020\u00052\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\r\"\u00020\u0005H\u0002¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/SelfSignedCertificate;", "", "<init>", "()V", "SHA256_WITH_RSA", "", "COMMON_NAME", "create", "Ljava/security/cert/X509Certificate;", "keyPair", "Ljava/security/KeyPair;", "seq", "parts", "", "([[B)[B", "tlv", "tag", "", "content", "tlv$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfSignedCertificate {
    public static final SelfSignedCertificate INSTANCE = new SelfSignedCertificate();
    private static final byte[] SHA256_WITH_RSA = {42, -122, 72, -122, -9, 13, 1, 1, ConstantPoolEntry.CP_InterfaceMethodref};
    private static final byte[] COMMON_NAME = {85, 4, 3};

    private SelfSignedCertificate() {
    }

    public final X509Certificate create(KeyPair keyPair) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        Intrinsics.checkNotNullParameter(keyPair, "keyPair");
        byte[] bArrSeq = seq(tlv$core(6, SHA256_WITH_RSA), tlv$core(5, new byte[0]));
        byte[] bArrTlv$core = tlv$core(6, COMMON_NAME);
        byte[] bytes = "Saux".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrSeq2 = seq(tlv$core(49, seq(bArrTlv$core, tlv$core(12, bytes))));
        byte[] bytes2 = "700101000000Z".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byte[] bArrTlv$core2 = tlv$core(23, bytes2);
        byte[] bytes3 = "20991231235959Z".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        byte[] bArrSeq3 = seq(tlv$core(160, tlv$core(2, new byte[]{2})), tlv$core(2, new byte[]{1}), bArrSeq, bArrSeq2, seq(bArrTlv$core2, tlv$core(24, bytes3)), bArrSeq2, keyPair.getPublic().getEncoded());
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(keyPair.getPrivate());
        signature.update(bArrSeq3);
        byte[] bArrSign = signature.sign();
        Intrinsics.checkNotNull(bArrSign);
        Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(seq(bArrSeq3, bArrSeq, tlv$core(3, ArraysKt.plus(new byte[]{0}, bArrSign)))));
        Intrinsics.checkNotNull(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
        return (X509Certificate) certificateGenerateCertificate;
    }

    private final byte[] seq(byte[]... parts) {
        byte[] bArrPlus = new byte[0];
        for (byte[] bArr : parts) {
            bArrPlus = ArraysKt.plus(bArrPlus, bArr);
        }
        return tlv$core(48, bArrPlus);
    }

    public final byte[] tlv$core(int tag, byte[] content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(tag);
        int length = content.length;
        if (length < 128) {
            byteArrayOutputStream.write(length);
        } else if (length < 256) {
            byteArrayOutputStream.write(129);
            byteArrayOutputStream.write(length);
        } else if (length < 65536) {
            byteArrayOutputStream.write(130);
            byteArrayOutputStream.write(length >>> 8);
            byteArrayOutputStream.write(length & 255);
        } else {
            byteArrayOutputStream.write(TarConstants.PREFIXLEN_XSTAR);
            byteArrayOutputStream.write(length >>> 16);
            byteArrayOutputStream.write((length >>> 8) & 255);
            byteArrayOutputStream.write(length & 255);
        }
        byteArrayOutputStream.write(content);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
