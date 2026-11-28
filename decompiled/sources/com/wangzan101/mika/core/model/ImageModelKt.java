package com.wangzan101.mika.core.model;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Base64;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ImageModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002\u001a\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002\u001a\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002\u001a\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002\u001a\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002\u001a \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002\u001a\u001c\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0000\u001a\u001c\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0000\u001a\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\"\u000e\u0010\u0016\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"sniffImage", "Lcom/wangzan101/mika/core/model/ImageBytes;", "bytes", "", "jpeg", "b", "webp", "u8", "", MainScreenWatch.KEY_AT, "be16", "be32", "le16", "le32", "ascii", "", "n", "decodeImage", "Lcom/wangzan101/mika/core/model/GeneratedImage;", "revisedPrompt", "decodeBase64Image", "text", "MAX_IMAGE_BYTES", "extensionOf", "mime", "imageTracePayload", "Lkotlinx/serialization/json/JsonObject;", ProviderStore.USE_MODEL, "request", "Lcom/wangzan101/mika/core/model/ImageRequest;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ImageModelKt {
    public static final int MAX_IMAGE_BYTES = 20971520;

    public static final ImageBytes sniffImage(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length >= 24 && u8(bytes, 0) == 137 && u8(bytes, 1) == 80 && u8(bytes, 2) == 78 && u8(bytes, 3) == 71) {
            return new ImageBytes("image/png", be32(bytes, 16), be32(bytes, 20));
        }
        if (bytes.length >= 3 && u8(bytes, 0) == 255 && u8(bytes, 1) == 216 && u8(bytes, 2) == 255) {
            return jpeg(bytes);
        }
        if (bytes.length >= 12 && Intrinsics.areEqual(ascii(bytes, 0, 4), "RIFF") && Intrinsics.areEqual(ascii(bytes, 8, 4), "WEBP")) {
            return webp(bytes);
        }
        if (bytes.length < 10 || !Intrinsics.areEqual(ascii(bytes, 0, 3), "GIF")) {
            return null;
        }
        return new ImageBytes("image/gif", le16(bytes, 6), le16(bytes, 8));
    }

    private static final ImageBytes jpeg(byte[] bArr) {
        int i;
        int iBe16;
        int i2 = 2;
        while (true) {
            i = i2 + 9;
            if (i < bArr.length) {
                if (u8(bArr, i2) != 255) {
                    i2++;
                } else {
                    int iU8 = u8(bArr, i2 + 1);
                    if (iU8 == 216 || iU8 == 217 || ((208 <= iU8 && iU8 < 216) || iU8 == 1)) {
                        i2 += 2;
                    } else {
                        if (i2 + 4 > bArr.length || (iBe16 = be16(bArr, i2 + 2)) < 2) {
                            return null;
                        }
                        if ((192 <= iU8 && iU8 < 195) || ((197 <= iU8 && iU8 < 200) || ((201 <= iU8 && iU8 < 204) || (205 <= iU8 && iU8 < 208)))) {
                            break;
                        }
                        i2 += iBe16 + 2;
                    }
                }
            } else {
                return new ImageBytes("image/jpeg", 0, 0);
            }
        }
        if (i > bArr.length) {
            return null;
        }
        return new ImageBytes("image/jpeg", be16(bArr, i2 + 7), be16(bArr, i2 + 5));
    }

    private static final ImageBytes webp(byte[] bArr) {
        int i = 12;
        while (true) {
            int i2 = i + 8;
            if (i2 <= bArr.length) {
                String strAscii = ascii(bArr, i, 4);
                int iCoerceAtLeast = RangesKt.coerceAtLeast(le32(bArr, i + 4), 0);
                int iHashCode = strAscii.hashCode();
                if (iHashCode != 2640674) {
                    if (iHashCode == 2640718) {
                        if (strAscii.equals("VP8L") && i + 13 <= bArr.length) {
                            int iLe32 = le32(bArr, i + 9);
                            return new ImageBytes("image/webp", (iLe32 & 16383) + 1, ((iLe32 >>> 14) & 16383) + 1);
                        }
                    } else if (iHashCode == 2640730 && strAscii.equals("VP8X") && i + 18 <= bArr.length) {
                        return new ImageBytes("image/webp", (u8(bArr, i + 12) | (u8(bArr, i + 13) << 8) | (u8(bArr, i + 14) << 16)) + 1, ((u8(bArr, i + 17) << 16) | u8(bArr, i + 15) | (u8(bArr, i + 16) << 8)) + 1);
                    }
                } else if (strAscii.equals("VP8 ") && i + 18 <= bArr.length) {
                    return new ImageBytes("image/webp", le16(bArr, i + 14) & 16383, le16(bArr, i + 16) & 16383);
                }
                i = (iCoerceAtLeast & 1) + i2 + iCoerceAtLeast;
            } else {
                return new ImageBytes("image/webp", 0, 0);
            }
        }
    }

    private static final int u8(byte[] bArr, int i) {
        return bArr[i] & UByte.MAX_VALUE;
    }

    private static final int be16(byte[] bArr, int i) {
        return u8(bArr, i + 1) | (u8(bArr, i) << 8);
    }

    private static final int be32(byte[] bArr, int i) {
        return u8(bArr, i + 3) | (u8(bArr, i) << 24) | (u8(bArr, i + 1) << 16) | (u8(bArr, i + 2) << 8);
    }

    private static final int le16(byte[] bArr, int i) {
        return (u8(bArr, i + 1) << 8) | u8(bArr, i);
    }

    private static final int le32(byte[] bArr, int i) {
        return (u8(bArr, i + 3) << 24) | u8(bArr, i) | (u8(bArr, i + 1) << 8) | (u8(bArr, i + 2) << 16);
    }

    private static final String ascii(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, Charsets.ISO_8859_1);
    }

    public static /* synthetic */ GeneratedImage decodeImage$default(byte[] bArr, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return decodeImage(bArr, str);
    }

    public static final GeneratedImage decodeImage(byte[] bytes, String str) throws ImageError.BadImage, ImageError.TooLarge {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length > 20971520) {
            throw new ImageError.TooLarge(bytes.length);
        }
        ImageBytes imageBytesSniffImage = sniffImage(bytes);
        if (imageBytesSniffImage == null) {
            throw new ImageError.BadImage("response is not a PNG, JPEG, WebP or GIF image");
        }
        return new GeneratedImage(bytes, imageBytesSniffImage.getMime(), imageBytesSniffImage.getWidth(), imageBytesSniffImage.getHeight(), str);
    }

    public static /* synthetic */ GeneratedImage decodeBase64Image$default(String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return decodeBase64Image(str, str2);
    }

    public static final GeneratedImage decodeBase64Image(String text, String str) throws ImageError.BadImage {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(text);
            Intrinsics.checkNotNull(bArrDecode);
            return decodeImage(bArrDecode, str);
        } catch (IllegalArgumentException unused) {
            throw new ImageError.BadImage("response is not valid base64");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0043 A[ORIG_RETURN, RETURN] */
    public static final String extensionOf(String mime) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        String lowerCase = StringsKt.substringAfter(mime, IOUtils.DIR_SEPARATOR_UNIX, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "gif":
                return "gif";
            case "jpg":
                return "jpg";
            case "jpeg":
                return "jpg";
            case "webp":
                return "webp";
            default:
                return "png";
        }
    }

    public static final JsonObject imageTracePayload(String model, ImageRequest request) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(request, "request");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.put(ProviderStore.USE_MODEL, JsonElementKt.JsonPrimitive(model));
        jsonObjectBuilder.put(PageDialog.PROMPT, JsonElementKt.JsonPrimitive(StringsKt.take(request.getPrompt(), 200)));
        jsonObjectBuilder.put("aspect", JsonElementKt.JsonPrimitive(request.getAspect().getWire()));
        jsonObjectBuilder.put("count", JsonElementKt.JsonPrimitive(Integer.valueOf(request.getCount())));
        if (!request.getReferences().isEmpty()) {
            jsonObjectBuilder.put("references", JsonElementKt.JsonPrimitive(Integer.valueOf(request.getReferences().size())));
        }
        return jsonObjectBuilder.build();
    }
}
