package com.wangzan101.mika.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.core.internal.view.SupportMenu;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.vision.ImageOps;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BitmapImageOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J0\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u000e0\u0010H\u0082\b¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\f*\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\f\u0010\u0016\u001a\u00020\f*\u00020\nH\u0002J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001c2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J(\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0016J\u0018\u0010&\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u0010'\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0007H\u0016J\u0010\u0010)\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/media/BitmapImageOps;", "Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "<init>", "()V", "BLACK_LUMA", "", "BLACK_SHARE", "", "SAMPLE_SIDE", "decode", "Landroid/graphics/Bitmap;", "img", "", "use", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "([BLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "encode", "format", "Landroid/graphics/Bitmap$CompressFormat;", "quality", "png", "toPx", "n", "size", "luma", "c", "Lkotlin/Pair;", "aHash", "", "toJpeg", "maxSide", "drawFrame", "box", "", "expandPx", "strokePx", "crop", "scale", "factor", "pixels", "isMostlyBlack", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BitmapImageOps implements ImageOps {
    public static final int $stable = 0;
    private static final int BLACK_LUMA = 16;
    private static final double BLACK_SHARE = 0.98d;
    public static final BitmapImageOps INSTANCE = new BitmapImageOps();
    private static final int SAMPLE_SIDE = 64;

    private BitmapImageOps() {
    }

    private final Bitmap decode(byte[] img) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(img, 0, img.length);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new IllegalArgumentException("not a decodable image");
    }

    private final <T> T use(byte[] img, Function1<? super Bitmap, ? extends T> block) {
        Bitmap bitmapDecode = decode(img);
        try {
            return block.invoke(bitmapDecode);
        } finally {
            InlineMarker.finallyStart(1);
            bitmapDecode.recycle();
            InlineMarker.finallyEnd(1);
        }
    }

    private final byte[] encode(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, i, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private final byte[] png(Bitmap bitmap) {
        try {
            return encode(bitmap, Bitmap.CompressFormat.PNG, 100);
        } finally {
            bitmap.recycle();
        }
    }

    private final int toPx(int n, int size) {
        int i = size - 1;
        return RangesKt.coerceIn(MathKt.roundToInt(((double) (n * i)) / 999.0d), 0, i);
    }

    private final int luma(int c) {
        return (((Color.red(c) * 299) + (Color.green(c) * 587)) + (Color.blue(c) * 114)) / 1000;
    }

    @Override // com.wangzan101.mika.core.screen.vision.ImageOps
    public Pair<Integer, Integer> size(byte[] img) {
        Intrinsics.checkNotNullParameter(img, "img");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(img, 0, img.length, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            throw new IllegalArgumentException("not a decodable image".toString());
        }
        return TuplesKt.to(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    @Override // com.wangzan101.mika.core.screen.vision.ImageOps
    public long aHash(byte[] img) {
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bitmapDecode = decode(img);
        try {
            int width = bitmapDecode.getWidth();
            int height = bitmapDecode.getHeight();
            long[] jArr = new long[64];
            int[] iArr = new int[64];
            int[] iArr2 = new int[width];
            int i = 0;
            int i2 = 0;
            while (i2 < height) {
                int i3 = i2;
                bitmapDecode.getPixels(iArr2, 0, width, 0, i2, width, 1);
                int i4 = ((i3 * 8) / height) * 8;
                for (int i5 = 0; i5 < width; i5++) {
                    int i6 = ((i5 * 8) / width) + i4;
                    jArr[i6] = jArr[i6] + ((long) INSTANCE.luma(iArr2[i5]));
                    iArr[i6] = iArr[i6] + 1;
                }
                i2 = i3 + 1;
            }
            double[] dArr = new double[64];
            for (int i7 = 0; i7 < 64; i7++) {
                int i8 = iArr[i7];
                dArr[i7] = i8 == 0 ? 0.0d : jArr[i7] / ((double) i8);
            }
            double dSum = ArraysKt.sum(dArr) / 64.0d;
            long j = 0;
            int i9 = 0;
            while (i < 64) {
                int i10 = i9 + 1;
                if (dArr[i] >= dSum) {
                    j |= 1 << i9;
                }
                i++;
                i9 = i10;
            }
            return j;
        } finally {
            bitmapDecode.recycle();
        }
    }

    @Override // com.wangzan101.mika.core.screen.vision.ImageOps
    public byte[] toJpeg(byte[] img, int maxSide, int quality) {
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bitmapDecode = decode(img);
        try {
            double dMax = ((double) maxSide) / ((double) Math.max(bitmapDecode.getWidth(), bitmapDecode.getHeight()));
            Bitmap bitmapCreateScaledBitmap = dMax < 1.0d ? Bitmap.createScaledBitmap(bitmapDecode, Math.max(1, MathKt.roundToInt(((double) bitmapDecode.getWidth()) * dMax)), Math.max(1, MathKt.roundToInt(((double) bitmapDecode.getHeight()) * dMax)), true) : bitmapDecode;
            Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
            try {
                byte[] bArrEncode = INSTANCE.encode(bitmapCreateScaledBitmap, Bitmap.CompressFormat.JPEG, quality);
                if (bitmapCreateScaledBitmap != bitmapDecode) {
                    bitmapCreateScaledBitmap.recycle();
                }
                bitmapDecode.recycle();
                return bArrEncode;
            } catch (Throwable th) {
                if (bitmapCreateScaledBitmap != bitmapDecode) {
                    bitmapCreateScaledBitmap.recycle();
                }
                throw th;
            }
        } catch (Throwable th2) {
            bitmapDecode.recycle();
            throw th2;
        }
    }

    @Override // com.wangzan101.mika.core.screen.vision.ImageOps
    public byte[] drawFrame(byte[] img, int[] box, int expandPx, int strokePx) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(box, "box");
        Bitmap bitmapDecode = decode(img);
        try {
            if (box.length != 4) {
                throw new IllegalArgumentException("box must be [l, t, r, b]".toString());
            }
            Bitmap bitmapCopy = bitmapDecode.copy(Bitmap.Config.ARGB_8888, true);
            float f = strokePx;
            float f2 = f / 2.0f;
            BitmapImageOps bitmapImageOps = INSTANCE;
            RectF rectF = new RectF((bitmapImageOps.toPx(box[0], bitmapCopy.getWidth()) - expandPx) + f2, (bitmapImageOps.toPx(box[1], bitmapCopy.getHeight()) - expandPx) + f2, ((bitmapImageOps.toPx(box[2], bitmapCopy.getWidth()) + 1) + expandPx) - f2, ((bitmapImageOps.toPx(box[3], bitmapCopy.getHeight()) + 1) + expandPx) - f2);
            Paint paint = new Paint();
            paint.setColor(SupportMenu.CATEGORY_MASK);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(f);
            new Canvas(bitmapCopy).drawRect(rectF, paint);
            Intrinsics.checkNotNull(bitmapCopy);
            byte[] bArrPng = bitmapImageOps.png(bitmapCopy);
            bitmapDecode.recycle();
            return bArrPng;
        } catch (Throwable th) {
            bitmapDecode.recycle();
            throw th;
        }
    }

    @Override // com.wangzan101.mika.core.screen.vision.ImageOps
    public byte[] crop(byte[] img, int[] box) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(box, "box");
        Bitmap bitmapDecode = decode(img);
        try {
            if (box.length != 4) {
                throw new IllegalArgumentException("box must be [l, t, r, b]".toString());
            }
            BitmapImageOps bitmapImageOps = INSTANCE;
            int px = bitmapImageOps.toPx(box[0], bitmapDecode.getWidth());
            int px2 = bitmapImageOps.toPx(box[1], bitmapDecode.getHeight());
            int px3 = bitmapImageOps.toPx(box[2], bitmapDecode.getWidth());
            int px4 = bitmapImageOps.toPx(box[3], bitmapDecode.getHeight());
            if (px3 < px || px4 < px2) {
                throw new IllegalArgumentException("empty box".toString());
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecode, px, px2, (px3 - px) + 1, (px4 - px2) + 1);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            byte[] bArrPng = bitmapImageOps.png(bitmapCreateBitmap);
            bitmapDecode.recycle();
            return bArrPng;
        } catch (Throwable th) {
            bitmapDecode.recycle();
            throw th;
        }
    }

    @Override // com.wangzan101.mika.core.screen.vision.ImageOps
    public byte[] scale(byte[] img, double factor) {
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bitmapDecode = decode(img);
        try {
            if (factor <= 0.0d) {
                throw new IllegalArgumentException("factor must be positive".toString());
            }
            BitmapImageOps bitmapImageOps = INSTANCE;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecode, Math.max(1, MathKt.roundToInt(((double) bitmapDecode.getWidth()) * factor)), Math.max(1, MathKt.roundToInt(((double) bitmapDecode.getHeight()) * factor)), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            byte[] bArrPng = bitmapImageOps.png(bitmapCreateScaledBitmap);
            bitmapDecode.recycle();
            return bArrPng;
        } catch (Throwable th) {
            bitmapDecode.recycle();
            throw th;
        }
    }

    @Override // com.wangzan101.mika.core.screen.vision.ImageOps
    public int[] pixels(byte[] img) {
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bitmapDecode = decode(img);
        try {
            int[] iArr = new int[bitmapDecode.getWidth() * bitmapDecode.getHeight()];
            bitmapDecode.getPixels(iArr, 0, bitmapDecode.getWidth(), 0, 0, bitmapDecode.getWidth(), bitmapDecode.getHeight());
            return iArr;
        } finally {
            bitmapDecode.recycle();
        }
    }

    @Override // com.wangzan101.mika.core.screen.vision.ImageOps
    public boolean isMostlyBlack(byte[] img) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(img, "img");
        Bitmap bitmapDecode = decode(img);
        try {
            int iMax = Math.max(1, bitmapDecode.getWidth() / 64);
            IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, bitmapDecode.getHeight()), Math.max(1, bitmapDecode.getHeight() / 64));
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                i = 0;
                i2 = 0;
                while (true) {
                    IntProgression intProgressionStep2 = RangesKt.step(RangesKt.until(0, bitmapDecode.getWidth()), iMax);
                    int first2 = intProgressionStep2.getFirst();
                    int last2 = intProgressionStep2.getLast();
                    int step2 = intProgressionStep2.getStep();
                    if ((step2 > 0 && first2 <= last2) || (step2 < 0 && last2 <= first2)) {
                        while (true) {
                            i++;
                            if (INSTANCE.luma(bitmapDecode.getPixel(first2, first)) < 16) {
                                i2++;
                            }
                            if (first2 == last2) {
                                break;
                            }
                            first2 += step2;
                        }
                    }
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            } else {
                i = 0;
                i2 = 0;
            }
            boolean z = ((double) i2) >= ((double) i) * BLACK_SHARE;
            bitmapDecode.recycle();
            return z;
        } catch (Throwable th) {
            bitmapDecode.recycle();
            throw th;
        }
    }
}
