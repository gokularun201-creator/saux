package com.wangzan101.mika.wechat;

import android.content.Context;
import android.net.Uri;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.cap.wechat.WechatApi;
import com.wangzan101.mika.core.cap.wechat.WechatDownloadedImage;
import com.wangzan101.mika.core.cap.wechat.WechatImage;
import com.wangzan101.mika.core.cap.wechat.WechatImages;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.media.AndroidImagePort;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: WechatImageFiles.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a,\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0080@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"androidWechatImages", "Lcom/wangzan101/mika/wechat/WechatImageFiles;", "context", "Landroid/content/Context;", "api", "Lcom/wangzan101/mika/core/cap/wechat/WechatApi;", "sha256", "", "bytes", "", "readWechatExport", "image", "Lcom/wangzan101/mika/core/run/Delivery$Image;", AbstractCircuitBreaker.PROPERTY_NAME, "Lkotlin/Function1;", "Ljava/io/InputStream;", "(Lcom/wangzan101/mika/core/run/Delivery$Image;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WechatImageFilesKt {
    public static final WechatImageFiles androidWechatImages(final Context context, WechatApi api) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(api, "api");
        final SandboxDirs sandboxDirs = new SandboxDirs(context);
        final AndroidSandbox androidSandbox = new AndroidSandbox(context, SandboxState.INSTANCE.get(context), null, 4, null);
        return new StoredWechatImages(new File(context.getCacheDir(), "wechat-images"), new AnonymousClass1(api), AnonymousClass2.INSTANCE, new Function1() { // from class: com.wangzan101.mika.wechat.WechatImageFilesKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatImageFilesKt.androidWechatImages$lambda$0(sandboxDirs, context, (String) obj);
            }
        }, sandboxDirs.getGate(), sandboxDirs.getTree(), new Function1() { // from class: com.wangzan101.mika.wechat.WechatImageFilesKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WechatImageFilesKt.androidWechatImages$lambda$1(androidSandbox, context, (String) obj));
            }
        }, new Function1() { // from class: com.wangzan101.mika.wechat.WechatImageFilesKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatImageFilesKt.androidWechatImages$lambda$2(context, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatImageFilesKt$androidWechatImages$1, reason: invalid class name */
    /* JADX INFO: compiled from: WechatImageFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<WechatImage, Continuation<? super WechatDownloadedImage>, Object>, SuspendFunction {
        AnonymousClass1(Object obj) {
            super(2, obj, WechatApi.class, "downloadImage", "downloadImage(Lcom/wangzan101/mika/core/cap/wechat/WechatImage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WechatImage wechatImage, Continuation<? super WechatDownloadedImage> continuation) {
            return ((WechatApi) this.receiver).downloadImage(wechatImage, continuation);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatImageFilesKt$androidWechatImages$2, reason: invalid class name */
    /* JADX INFO: compiled from: WechatImageFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<WechatDownloadedImage, PreparedWechatImage> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1, WechatImagePreparationKt.class, "prepareWechatImage", "prepareWechatImage(Lcom/wangzan101/mika/core/cap/wechat/WechatDownloadedImage;)Lcom/wangzan101/mika/wechat/PreparedWechatImage;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final PreparedWechatImage invoke(WechatDownloadedImage p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return WechatImagePreparationKt.prepareWechatImage(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File androidWechatImages$lambda$0(SandboxDirs sandboxDirs, Context context, String thread) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        return sandboxDirs.workspace(WorkspaceResolver.INSTANCE.resolveFor(context, thread));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean androidWechatImages$lambda$1(AndroidSandbox androidSandbox, Context context, String thread) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        return androidSandbox.freeBytes() >= 524288000 && androidSandbox.workspaceBytes(WorkspaceResolver.INSTANCE.resolveFor(context, thread)) <= 4294967296L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream androidWechatImages$lambda$2(Context context, String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return context.getContentResolver().openInputStream(Uri.parse(uri));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sha256(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.wechat.WechatImageFilesKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatImageFilesKt.sha256$lambda$3(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha256$lambda$3(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final Object readWechatExport(Delivery.Image image, Function1<? super String, ? extends InputStream> function1, Continuation<? super byte[]> continuation) throws IOException {
        try {
            URI uri = new URI(image.getUri());
            if (!Intrinsics.areEqual(uri.getScheme(), "content") || !Intrinsics.areEqual(uri.getAuthority(), "media") || uri.getQuery() != null || uri.getFragment() != null) {
                throw new IOException("Not a shared image export");
            }
            if (image.getSize() <= 0 || image.getSize() > AndroidImagePort.MAX_REFERENCE_BYTES) {
                throw new IOException("Image size limit exceeded");
            }
            InputStream inputStreamInvoke = function1.invoke(image.getUri());
            if (inputStreamInvoke == null) {
                throw new IOException("Image export is unavailable");
            }
            InputStream inputStream = inputStreamInvoke;
            try {
                InputStream inputStream2 = inputStream;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[65536];
                while (true) {
                    JobKt.ensureActive(continuation.get$context());
                    int i = inputStream2.read(bArr);
                    if (i < 0) {
                        if (byteArrayOutputStream.size() != image.getSize()) {
                            throw new IOException("Image export changed");
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(inputStream, null);
                        String sha256 = image.getSha256();
                        if (sha256 != null) {
                            Intrinsics.checkNotNull(byteArray);
                            if (!StringsKt.equals(sha256(byteArray), sha256, true)) {
                                throw new IOException("Image export changed");
                            }
                        }
                        WechatImages wechatImages = WechatImages.INSTANCE;
                        Intrinsics.checkNotNull(byteArray);
                        wechatImages.validate(byteArray);
                        return byteArray;
                    }
                    if (((long) byteArrayOutputStream.size()) + ((long) i) > image.getSize()) {
                        throw new IOException("Image export changed");
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            throw new IOException("Invalid image export");
        }
    }
}
