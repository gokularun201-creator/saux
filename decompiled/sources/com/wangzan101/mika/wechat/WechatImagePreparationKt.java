package com.wangzan101.mika.wechat;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.wangzan101.mika.core.cap.wechat.WechatDownloadedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WechatImagePreparation.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"prepareWechatImage", "Lcom/wangzan101/mika/wechat/PreparedWechatImage;", "image", "Lcom/wangzan101/mika/core/cap/wechat/WechatDownloadedImage;", "MODEL_IMAGE_BYTES", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WechatImagePreparationKt {
    private static final int MODEL_IMAGE_BYTES = 5242880;

    public static final PreparedWechatImage prepareWechatImage(WechatDownloadedImage image) throws IOException {
        int i;
        Intrinsics.checkNotNullParameter(image, "image");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(image.getBytes(), 0, image.getBytes().length, options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (i2 <= 0 || i3 <= 0 || ((long) i2) * ((long) i3) > 67108864) {
            throw new IOException("Invalid image dimensions");
        }
        int i4 = 1;
        while (true) {
            int i5 = ((i2 + i4) - 1) / i4;
            if (i5 <= 4096 && (i = ((i3 + i4) - 1) / i4) <= 4096 && ((long) i5) * ((long) i) <= 8388608) {
                break;
            }
            i4 *= 2;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i4;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(image.getBytes(), 0, image.getBytes().length, options2);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Cannot decode image");
        }
        if (i4 == 1) {
            try {
                if (image.getBytes().length <= MODEL_IMAGE_BYTES && SetsKt.setOf((Object[]) new String[]{"png", "jpg", "jpeg", "webp"}).contains(image.getExtension())) {
                    PreparedWechatImage preparedWechatImage = new PreparedWechatImage(image.getBytes(), image.getExtension());
                    bitmapDecodeByteArray.recycle();
                    return preparedWechatImage;
                }
            } catch (Throwable th) {
                bitmapDecodeByteArray.recycle();
                throw th;
            }
        }
        boolean zHasAlpha = bitmapDecodeByteArray.hasAlpha();
        while (true) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (!bitmapDecodeByteArray.compress(zHasAlpha ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream)) {
                throw new IOException("Cannot prepare image");
            }
            if (byteArrayOutputStream.size() <= MODEL_IMAGE_BYTES) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                PreparedWechatImage preparedWechatImage2 = new PreparedWechatImage(byteArray, zHasAlpha ? "png" : "jpg");
                bitmapDecodeByteArray.recycle();
                return preparedWechatImage2;
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, RangesKt.coerceAtLeast(bitmapDecodeByteArray.getWidth() / 2, 1), RangesKt.coerceAtLeast(bitmapDecodeByteArray.getHeight() / 2, 1), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            if (bitmapCreateScaledBitmap == bitmapDecodeByteArray) {
                throw new IOException("Cannot fit image into task input");
            }
            bitmapDecodeByteArray.recycle();
            bitmapDecodeByteArray = bitmapCreateScaledBitmap;
        }
    }
}
