package org.tukaani.xz.check;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: loaded from: classes5.dex */
public class SHA256 extends Check {
    private final MessageDigest sha256;

    public SHA256() throws NoSuchAlgorithmException {
        this.size = 32;
        this.name = MessageDigestAlgorithms.SHA_256;
        this.sha256 = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
    }

    @Override // org.tukaani.xz.check.Check
    public void update(byte[] bArr, int i, int i2) {
        this.sha256.update(bArr, i, i2);
    }

    @Override // org.tukaani.xz.check.Check
    public byte[] finish() {
        byte[] bArrDigest = this.sha256.digest();
        this.sha256.reset();
        return bArrDigest;
    }
}
