package com.wangzan101.mika.record;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"TAG", "", "MAX_WIDTH", "", "JPEG_QUALITY", "toJpeg", "", "png", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunStoreKt {
    private static final int JPEG_QUALITY = 70;
    private static final int MAX_WIDTH = 720;
    private static final String TAG = "RunStore";

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] toJpeg(byte[] bArr) {
        Bitmap bitmapCreateScaledBitmap;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        int i = 1;
        while (true) {
            int i2 = i * 2;
            if (options.outWidth / i2 < 720) {
                break;
            }
            i = i2;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i;
        Unit unit = Unit.INSTANCE;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        if (bitmapDecodeByteArray.getWidth() <= 720) {
            bitmapCreateScaledBitmap = bitmapDecodeByteArray;
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, 720, RangesKt.coerceAtLeast((int) ((((long) bitmapDecodeByteArray.getHeight()) * ((long) 720)) / ((long) bitmapDecodeByteArray.getWidth())), 1), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, JPEG_QUALITY, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapCreateScaledBitmap.recycle();
                }
                bitmapDecodeByteArray.recycle();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                bitmapCreateScaledBitmap.recycle();
            }
            bitmapDecodeByteArray.recycle();
            throw th3;
        }
    }
}
