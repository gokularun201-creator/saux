package com.wangzan101.mika.core.cap.wechat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: WechatImages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0080@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\bH\u0002J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d*\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J\f\u0010\u001f\u001a\u00020\b*\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatImages;", "", "<init>", "()V", "MAX_BYTES", "", "MAX_IMAGES", "CDN_BASE_URL", "", "random", "Ljava/security/SecureRandom;", "validate", "Lcom/wangzan101/mika/core/cap/wechat/WechatDownloadedImage;", "bytes", "", "prepare", "Lcom/wangzan101/mika/core/cap/wechat/PreparedWechatImage;", "prepare$core", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "image", "Lcom/wangzan101/mika/core/cap/wechat/WechatImage;", "key$core", "decodeHexKey", "value", "crypt", "mode", "crypt$core", "startsWith", "", "prefix", "hex", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatImages {
    public static final String CDN_BASE_URL = "https://novac2c.cdn.weixin.qq.com/c2c";
    public static final int MAX_BYTES = 10485760;
    public static final int MAX_IMAGES = 8;
    public static final WechatImages INSTANCE = new WechatImages();
    private static final SecureRandom random = new SecureRandom();

    private WechatImages() {
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    public final WechatDownloadedImage validate(byte[] bytes) {
        Pair pair;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length == 0 || bytes.length > 10485760) {
            throw new IOException("WeChat image exceeds the 10 MiB limit or is empty");
        }
        if (startsWith(bytes, new byte[]{-119, 80, 78, 71, 13, 10, 26, 10})) {
            pair = TuplesKt.to("image/png", "png");
        } else if (bytes.length >= 3 && bytes[0] == -1 && bytes[1] == -40 && bytes[2] == -1) {
            pair = TuplesKt.to("image/jpeg", "jpg");
        } else {
            byte[] bytes2 = "GIF87a".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            if (startsWith(bytes, bytes2)) {
                pair = TuplesKt.to("image/gif", "gif");
            } else {
                byte[] bytes3 = "GIF89a".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                if (startsWith(bytes, bytes3)) {
                    pair = TuplesKt.to("image/gif", "gif");
                } else {
                    if (bytes.length >= 12) {
                        byte[] bytes4 = "RIFF".getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                        if (startsWith(bytes, bytes4)) {
                            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bytes, 8, 12);
                            byte[] bytes5 = "WEBP".getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                            if (Arrays.equals(bArrCopyOfRange, bytes5)) {
                                pair = TuplesKt.to("image/webp", "webp");
                            }
                        }
                    }
                    throw new IOException("Unsupported WeChat image format (use PNG, JPEG, GIF or WebP)");
                }
            }
        }
        return new WechatDownloadedImage(bytes, (String) pair.getFirst(), (String) pair.getSecond());
    }

    public final byte[] key$core(WechatImage image) {
        String aesKey;
        Intrinsics.checkNotNullParameter(image, "image");
        String aesKey2 = image.getAesKey();
        if (aesKey2 != null) {
            if (StringsKt.isBlank(aesKey2)) {
                aesKey2 = null;
            }
            if (aesKey2 != null) {
                return INSTANCE.decodeHexKey(aesKey2);
            }
        }
        WechatCdnMedia media = image.getMedia();
        if (media != null && (aesKey = media.getAesKey()) != null) {
            if (StringsKt.isBlank(aesKey)) {
                aesKey = null;
            }
            if (aesKey != null) {
                try {
                    byte[] bArrDecode = Base64.getDecoder().decode(aesKey);
                    int length = bArrDecode.length;
                    if (length == 16) {
                        return bArrDecode;
                    }
                    if (length == 32) {
                        Intrinsics.checkNotNull(bArrDecode);
                        return decodeHexKey(new String(bArrDecode, Charsets.US_ASCII));
                    }
                    throw new IOException("Invalid WeChat image key");
                } catch (IllegalArgumentException unused) {
                    throw new IOException("Invalid WeChat image key");
                }
            }
        }
        return null;
    }

    private final byte[] decodeHexKey(String value) throws IOException {
        if (!new Regex("[0-9a-fA-F]{32}").matches(value)) {
            throw new IOException("Invalid WeChat image key");
        }
        byte[] bArr = new byte[16];
        for (int i = 0; i < 16; i++) {
            int i2 = i * 2;
            String strSubstring = value.substring(i2, i2 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
        }
        return bArr;
    }

    public final byte[] crypt$core(int mode, byte[] key, byte[] bytes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(mode, new SecretKeySpec(key, "AES"));
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            Intrinsics.checkNotNull(bArrDoFinal);
            return bArrDoFinal;
        } catch (GeneralSecurityException unused) {
            throw new IOException("Cannot process encrypted WeChat image");
        }
    }

    private final boolean startsWith(byte[] bArr, byte[] bArr2) {
        if (bArr.length >= bArr2.length) {
            Iterable indices = ArraysKt.getIndices(bArr2);
            if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
                Iterator it = indices.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    if (bArr[iNextInt] == bArr2[iNextInt]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    private final String hex(byte[] bArr) {
        return ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.core.cap.wechat.WechatImages$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatImages.hex$lambda$6(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hex$lambda$6(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Object prepare$core(byte[] bArr, Continuation<? super PreparedWechatImage> continuation) {
        JobKt.ensureActive(continuation.get$context());
        byte[] bytes = validate(bArr).getBytes();
        byte[] bArr2 = new byte[16];
        SecureRandom secureRandom = random;
        secureRandom.nextBytes(bArr2);
        byte[] bArrCrypt$core = crypt$core(1, bArr2, bytes);
        JobKt.ensureActive(continuation.get$context());
        byte[] bArr3 = new byte[16];
        secureRandom.nextBytes(bArr3);
        String strHex = hex(bArr3);
        String strHex2 = hex(bArr2);
        int length = bytes.length;
        byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return new PreparedWechatImage(strHex, strHex2, length, hex(bArrDigest), bArrCrypt$core);
    }
}
