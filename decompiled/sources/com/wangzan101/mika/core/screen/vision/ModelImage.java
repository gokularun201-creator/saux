package com.wangzan101.mika.core.screen.vision;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Base64;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: ModelImage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J$\u0010\u0013\u001a\u0004\u0018\u0001H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0016H\u0082\b¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nH\u0002J\u001e\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/screen/vision/ModelImage;", "", "<init>", "()V", "MAX_SIDE", "", "QUALITY", "part", "Lcom/wangzan101/mika/core/model/Part$Image;", "img", "", "ops", "Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "screenshotId", "([BLcom/wangzan101/mika/core/screen/vision/ImageOps;Ljava/lang/Integer;)Lcom/wangzan101/mika/core/model/Part$Image;", "scaled", "Lkotlin/Pair;", "width", "height", "attempt", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "mimeOf", "", "b", "pngSize", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelImage {
    public static final ModelImage INSTANCE = new ModelImage();
    public static final int MAX_SIDE = 1280;
    public static final int QUALITY = 80;

    private ModelImage() {
    }

    public static /* synthetic */ Part.Image part$default(ModelImage modelImage, byte[] bArr, ImageOps imageOps, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        return modelImage.part(bArr, imageOps, num);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0024  */
    public final Part.Image part(byte[] img, ImageOps ops, Integer screenshotId) {
        byte[] jpeg;
        Intrinsics.checkNotNullParameter(img, "img");
        Pair<Integer, Integer> size = null;
        if (ops != null) {
            try {
                jpeg = ops.toJpeg(img, 1280, 80);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                jpeg = null;
            }
        } else {
            jpeg = null;
        }
        byte[] bArr = jpeg == null ? img : jpeg;
        if (ops != null) {
            try {
                size = ops.size(bArr);
            } catch (CancellationException e2) {
                throw e2;
            } catch (Exception unused2) {
            }
            if (size == null) {
                size = pngSize(bArr);
            }
        } else {
            size = pngSize(bArr);
        }
        String strEncodeToString = Base64.getEncoder().encodeToString(bArr);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return new Part.Image(strEncodeToString, jpeg != null ? "image/jpeg" : mimeOf(img), size != null ? size.getFirst().intValue() : 0, size != null ? size.getSecond().intValue() : 0, screenshotId);
    }

    public final Pair<Integer, Integer> scaled(int width, int height) {
        double dMax = 1280.0d / ((double) Math.max(width, height));
        if (dMax >= 1.0d) {
            return TuplesKt.to(Integer.valueOf(width), Integer.valueOf(height));
        }
        return TuplesKt.to(Integer.valueOf(Math.max(1, MathKt.roundToInt(((double) width) * dMax))), Integer.valueOf(Math.max(1, MathKt.roundToInt(((double) height) * dMax))));
    }

    private final <T> T attempt(Function0<? extends T> block) {
        try {
            return block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String mimeOf(byte[] b) {
        if (b.length >= 3 && b[0] == -1 && b[1] == -40 && b[2] == -1) {
            return "image/jpeg";
        }
        if (b.length >= 12 && Intrinsics.areEqual(new String(b, 0, 4, Charsets.ISO_8859_1), "RIFF") && Intrinsics.areEqual(new String(b, 8, 4, Charsets.ISO_8859_1), "WEBP")) {
            return "image/webp";
        }
        return (b.length < 4 || !Intrinsics.areEqual(new String(b, 0, 4, Charsets.ISO_8859_1), "GIF8")) ? "image/png" : "image/gif";
    }

    private final Pair<Integer, Integer> pngSize(byte[] b) {
        if (b.length >= 24 && b[0] == -119 && b[1] == 80 && b[2] == 78 && b[3] == 71) {
            return TuplesKt.to(Integer.valueOf(pngSize$int(b, 16)), Integer.valueOf(pngSize$int(b, 20)));
        }
        return null;
    }

    private static final int pngSize$int(byte[] bArr, int i) {
        return (bArr[i + 3] & UByte.MAX_VALUE) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
    }
}
