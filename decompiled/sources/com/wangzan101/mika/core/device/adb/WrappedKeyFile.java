package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.AesGcmKeyCipher;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdbIdentity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/WrappedKeyFile;", "Lcom/wangzan101/mika/core/device/adb/AdbKeyStore;", "file", "Ljava/io/File;", "wrappingKey", "Lkotlin/Function0;", "Ljavax/crypto/SecretKey;", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "read", "", "write", "", "pkcs8", "clear", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WrappedKeyFile implements AdbKeyStore {
    private final File file;
    private final Function0<SecretKey> wrappingKey;

    /* JADX WARN: Multi-variable type inference failed */
    public WrappedKeyFile(File file, Function0<? extends SecretKey> wrappingKey) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(wrappingKey, "wrappingKey");
        this.file = file;
        this.wrappingKey = wrappingKey;
    }

    @Override // com.wangzan101.mika.core.device.adb.AdbKeyStore
    public byte[] read() throws AdbKeyUnreadableException {
        if (!this.file.isFile()) {
            return null;
        }
        try {
            byte[] bytes = FilesKt.readBytes(this.file);
            if (bytes.length == 0) {
                throw new IllegalArgumentException("key file is empty".toString());
            }
            int i = bytes[0] & UByte.MAX_VALUE;
            int i2 = i + 1;
            if (bytes.length <= i2) {
                throw new IllegalArgumentException("key file is truncated".toString());
            }
            Cipher cipher = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
            cipher.init(2, this.wrappingKey.invoke(), new GCMParameterSpec(128, ArraysKt.copyOfRange(bytes, 1, i2)));
            return cipher.doFinal(bytes, i2, (bytes.length - 1) - i);
        } catch (Exception e) {
            throw new AdbKeyUnreadableException("cannot unwrap " + this.file.getName(), e);
        }
    }

    @Override // com.wangzan101.mika.core.device.adb.AdbKeyStore
    public void write(byte[] pkcs8) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(pkcs8, "pkcs8");
        Cipher cipher = Cipher.getInstance(AesGcmKeyCipher.TRANSFORMATION);
        cipher.init(1, this.wrappingKey.invoke());
        byte[] iv = cipher.getIV();
        byte[] bArr = {(byte) iv.length};
        Intrinsics.checkNotNull(iv);
        byte[] bArrPlus = ArraysKt.plus(bArr, iv);
        byte[] bArrDoFinal = cipher.doFinal(pkcs8);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        byte[] bArrPlus2 = ArraysKt.plus(bArrPlus, bArrDoFinal);
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(this.file.getPath() + ".tmp");
        FilesKt.writeBytes(file, bArrPlus2);
        if (!file.renameTo(this.file)) {
            throw new IllegalStateException(("cannot write " + this.file.getName()).toString());
        }
    }

    @Override // com.wangzan101.mika.core.device.adb.AdbKeyStore
    public void clear() {
        this.file.delete();
    }
}
