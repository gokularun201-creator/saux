package com.wangzan101.mika.about;

import com.google.android.gms.common.internal.ImagesContract;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: ApkIntegrity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ$\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ'\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\tJ0\u0010\u0019\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001bJ\u000e\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\f\u0010!\u001a\u00020\t*\u00020 H\u0002J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/about/ApkIntegrity;", "", "<init>", "()V", "official", "Lokhttp3/HttpUrl;", "requireOfficialUrl", "", ImagesContract.URL, "", "requireTrustedDownloadUrl", "officialUrl", "mirrors", "", "Lcom/wangzan101/mika/about/UpdateMirror;", "verify", "file", "Ljava/io/File;", "size", "", "digest", "(Ljava/io/File;Ljava/lang/Long;Ljava/lang/String;)V", "requireReleaseVersion", "archiveVersion", "releaseVersion", "requireSameSigner", "installed", "", "archive", "archiveHistory", "sha256", "bytes", "", "hex", "corruptUnless", "ok", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApkIntegrity {
    public static final ApkIntegrity INSTANCE = new ApkIntegrity();
    private static final HttpUrl official = HttpUrl.INSTANCE.get("https://github.com/Arvindvincentz/mika-phone/releases/download/");
    public static final int $stable = 8;

    private ApkIntegrity() {
    }

    public final void requireOfficialUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.get(url);
        if (httpUrl.getIsHttps()) {
            String strHost = httpUrl.host();
            HttpUrl httpUrl2 = official;
            if (Intrinsics.areEqual(strHost, httpUrl2.host()) && httpUrl.port() == 443) {
                if (httpUrl.username().length() != 0 || httpUrl.password().length() != 0) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (!StringsKt.startsWith$default(httpUrl.encodedPath(), httpUrl2.encodedPath(), false, 2, (Object) null)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if (!StringsKt.endsWith(httpUrl.encodedPath(), ".apk", true)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final void requireTrustedDownloadUrl(String url, String officialUrl, List<UpdateMirror> mirrors) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(officialUrl, "officialUrl");
        Intrinsics.checkNotNullParameter(mirrors, "mirrors");
        if (Intrinsics.areEqual(url, officialUrl)) {
            requireOfficialUrl(url);
            return;
        }
        List<UpdateMirror> list = mirrors;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(url, ((UpdateMirror) it.next()).getPrefix() + officialUrl)) {
                    HttpUrl httpUrl = HttpUrl.INSTANCE.get(url);
                    if (!httpUrl.getIsHttps()) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (httpUrl.username().length() != 0 || httpUrl.password().length() != 0) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    if (!StringsKt.endsWith(httpUrl.encodedPath(), ".apk", true)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    return;
                }
            }
        }
        throw new IllegalArgumentException("not an official or configured mirror URL".toString());
    }

    public final void verify(File file, Long size, String digest) {
        Intrinsics.checkNotNullParameter(file, "file");
        corruptUnless(file.isFile() && file.length() > 0);
        if (size != null) {
            corruptUnless(file.length() == size.longValue());
        }
        if (digest != null) {
            corruptUnless(new Regex("sha256:[0-9a-fA-F]{64}").matches(digest));
            corruptUnless(StringsKt.equals(sha256(file), StringsKt.substringAfter$default(digest, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null), true));
        }
    }

    public final void requireReleaseVersion(String archiveVersion, String releaseVersion) {
        Intrinsics.checkNotNullParameter(releaseVersion, "releaseVersion");
        corruptUnless(archiveVersion != null && AppVersion.INSTANCE.compare(archiveVersion, releaseVersion) == 0);
    }

    public final void requireSameSigner(Set<String> installed, Set<String> archive, Set<String> archiveHistory) {
        Intrinsics.checkNotNullParameter(installed, "installed");
        Intrinsics.checkNotNullParameter(archive, "archive");
        Intrinsics.checkNotNullParameter(archiveHistory, "archiveHistory");
        if (installed.isEmpty() || archive.isEmpty()) {
            throw new ApkRejected(ApkRejected.Reason.Signer);
        }
        if (!Intrinsics.areEqual(archive, installed) && !archiveHistory.containsAll(installed)) {
            throw new ApkRejected(ApkRejected.Reason.Signer);
        }
    }

    public final String sha256(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return hex(bArrDigest);
    }

    private final String sha256(File file) throws NoSuchAlgorithmException, IOException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        InputStream fileInputStream = new FileInputStream(file);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream bufferedInputStream2 = bufferedInputStream;
            byte[] bArr = new byte[65536];
            while (true) {
                int i = bufferedInputStream2.read(bArr);
                if (i >= 0) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return hex(bArrDigest);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    private final String hex(byte[] bArr) {
        return ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.about.ApkIntegrity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ApkIntegrity.hex$lambda$3(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hex$lambda$3(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void corruptUnless(boolean ok) throws ApkRejected {
        if (!ok) {
            throw new ApkRejected(ApkRejected.Reason.Corrupt);
        }
    }
}
