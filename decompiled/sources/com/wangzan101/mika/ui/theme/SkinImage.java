package com.wangzan101.mika.ui.theme;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.util.DisplayMetrics;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.SkinBlur;
import com.wangzan101.mika.settings.SkinSpec;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SkinImage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0018J \u0010\u001d\u001a\u0004\u0018\u00010\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0018J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\bH\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R(\u0010\u0015\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/ui/theme/SkinImage;", "", "<init>", "()V", "DIR", "", "FILE", "LIGHT_BLUR_SIDE", "", "STRONG_BLUR_SIDE", "file", "Ljava/io/File;", "context", "Landroid/content/Context;", "import", "", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "", "cached", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/settings/SkinBlur;", "Landroidx/compose/ui/graphics/ImageBitmap;", "cachedFor", "version", "blur", "load", "shrink", "Landroid/graphics/Bitmap;", "src", "side", "pixels", "", "b", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkinImage {
    private static final String DIR = "skin";
    private static final String FILE = "background.webp";
    private static final int LIGHT_BLUR_SIDE = 120;
    private static final int STRONG_BLUR_SIDE = 48;
    private static volatile Pair<? extends Pair<Long, ? extends SkinBlur>, ? extends ImageBitmap> cached;
    public static final SkinImage INSTANCE = new SkinImage();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SkinImage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SkinBlur.values().length];
            try {
                iArr[SkinBlur.Off.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SkinBlur.Light.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SkinBlur.Strong.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SkinImage() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File file(Context context) {
        return new File(new File(context.getFilesDir(), DIR), FILE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.theme.SkinImage$import$2, reason: invalid class name */
    /* JADX INFO: compiled from: SkinImage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.theme.SkinImage$import$2", f = "SkinImage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Uri uri, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zCompress;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DisplayMetrics displayMetrics = this.$context.getResources().getDisplayMetrics();
            final int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
            try {
                Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(this.$context.getContentResolver(), this.$uri), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.wangzan101.mika.ui.theme.SkinImage$import$2$$ExternalSyntheticLambda0
                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                        SkinImage.AnonymousClass2.invokeSuspend$lambda$0(iMax, imageDecoder, imageInfo, source);
                    }
                });
                Intrinsics.checkNotNull(bitmapDecodeBitmap);
                Float fHue = SkinAccent.INSTANCE.hue(SkinImage.INSTANCE.pixels(SkinImage.INSTANCE.shrink(bitmapDecodeBitmap, 48)));
                File file = SkinImage.INSTANCE.file(this.$context);
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    Boxing.boxBoolean(parentFile.mkdirs());
                }
                File file2 = new File(file.getParentFile(), "background.webp.tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        zCompress = bitmapDecodeBitmap.compress(Bitmap.CompressFormat.WEBP_LOSSY, 85, fileOutputStream);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        bitmapDecodeBitmap.recycle();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException unused) {
                    bitmapDecodeBitmap.recycle();
                    zCompress = false;
                } catch (Throwable th3) {
                    bitmapDecodeBitmap.recycle();
                    throw th3;
                }
                if (!zCompress || !file2.renameTo(file)) {
                    file2.delete();
                    return Boxing.boxBoolean(false);
                }
                FeatureFlags featureFlags = FeatureFlags.INSTANCE.get(this.$context);
                SkinSpec skinSpecSkin = featureFlags.skin();
                featureFlags.setSkin(skinSpecSkin.copy((22 & 1) != 0 ? skinSpecSkin.version : System.currentTimeMillis(), (22 & 2) != 0 ? skinSpecSkin.scrim : 0, (22 & 4) != 0 ? skinSpecSkin.blur : null, (22 & 8) != 0 ? skinSpecSkin.focus : 0.0f, (22 & 16) != 0 ? skinSpecSkin.accentFromImage : false, (22 & 32) != 0 ? skinSpecSkin.hue : fHue));
                return Boxing.boxBoolean(true);
            } catch (IOException unused2) {
                return Boxing.boxBoolean(false);
            } catch (RuntimeException unused3) {
                return Boxing.boxBoolean(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(int i, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            int width = imageInfo.getSize().getWidth();
            int height = imageInfo.getSize().getHeight();
            float fMin = Math.min(1.0f, i / Math.max(width, height));
            imageDecoder.setTargetSize(RangesKt.coerceAtLeast((int) (width * fMin), 1), RangesKt.coerceAtLeast((int) (height * fMin), 1));
            imageDecoder.setAllocator(1);
        }
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final Object m9262import(Context context, Uri uri, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, uri, null), continuation);
    }

    public final void clear(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FeatureFlags featureFlags = FeatureFlags.INSTANCE.get(context);
        SkinSpec skinSpecSkin = featureFlags.skin();
        featureFlags.setSkin(skinSpecSkin.copy((22 & 1) != 0 ? skinSpecSkin.version : 0L, (22 & 2) != 0 ? skinSpecSkin.scrim : 0, (22 & 4) != 0 ? skinSpecSkin.blur : null, (22 & 8) != 0 ? skinSpecSkin.focus : 0.0f, (22 & 16) != 0 ? skinSpecSkin.accentFromImage : false, (22 & 32) != 0 ? skinSpecSkin.hue : null));
        file(context).delete();
        cached = null;
    }

    public final ImageBitmap cachedFor(long version, SkinBlur blur) {
        Intrinsics.checkNotNullParameter(blur, "blur");
        Pair<? extends Pair<Long, ? extends SkinBlur>, ? extends ImageBitmap> pair = cached;
        if (pair == null) {
            return null;
        }
        if (!Intrinsics.areEqual(pair.getFirst(), TuplesKt.to(Long.valueOf(version), blur))) {
            pair = null;
        }
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    public final ImageBitmap load(Context context, long version, SkinBlur blur) {
        Bitmap bitmapShrink;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blur, "blur");
        if (version == 0) {
            return null;
        }
        ImageBitmap imageBitmapCachedFor = cachedFor(version, blur);
        if (imageBitmapCachedFor != null) {
            return imageBitmapCachedFor;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file(context).getPath());
        if (bitmapDecodeFile == null) {
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[blur.ordinal()];
        if (i != 1) {
            if (i == 2) {
                bitmapShrink = shrink(bitmapDecodeFile, 120);
                bitmapDecodeFile.recycle();
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                bitmapShrink = shrink(bitmapDecodeFile, 48);
                bitmapDecodeFile.recycle();
            }
            bitmapDecodeFile = bitmapShrink;
        }
        ImageBitmap imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(bitmapDecodeFile);
        cached = TuplesKt.to(TuplesKt.to(Long.valueOf(version), blur), imageBitmapAsImageBitmap);
        return imageBitmapAsImageBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap shrink(Bitmap src, int side) {
        Bitmap bitmap = src;
        while (Math.max(bitmap.getWidth(), bitmap.getHeight()) > side) {
            float fMax = Math.max(0.5f, side / Math.max(bitmap.getWidth(), bitmap.getHeight()));
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, RangesKt.coerceAtLeast(MathKt.roundToInt(bitmap.getWidth() * fMax), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(bitmap.getHeight() * fMax), 1), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            if (bitmap != src) {
                bitmap.recycle();
            }
            bitmap = bitmapCreateScaledBitmap;
        }
        if (bitmap != src) {
            return bitmap;
        }
        Bitmap bitmapCopy = src.copy(Bitmap.Config.ARGB_8888, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
        return bitmapCopy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] pixels(Bitmap b) {
        int[] iArr = new int[b.getWidth() * b.getHeight()];
        b.getPixels(iArr, 0, b.getWidth(), 0, 0, b.getWidth(), b.getHeight());
        b.recycle();
        return iArr;
    }
}
