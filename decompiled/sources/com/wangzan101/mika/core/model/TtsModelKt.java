package com.wangzan101.mika.core.model;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TtsModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\u001a\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\"\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0000\u001a\u0012\u0010\u000e\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u001a\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0001H\u0002\u001a \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"MAX_TTS_BYTES", "", "sniffAudioMime", "", "bytes", "", "audioMimeOrBad", "declared", "finalizeStreamingWavHeader", "", "wrapPcm16Wav", "pcm", "sampleRate", "channels", "pcmRateOf", "mime", "decodeBase64Audio", McpCategory.DATA, "checkTtsSize", "u8", "b", MainScreenWatch.KEY_AT, "ascii", "n", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TtsModelKt {
    public static final int MAX_TTS_BYTES = 20971520;

    public static final String sniffAudioMime(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length >= 12 && Intrinsics.areEqual(ascii(bytes, 0, 4), "RIFF") && Intrinsics.areEqual(ascii(bytes, 8, 4), "WAVE")) {
            return "audio/wav";
        }
        if (bytes.length < 3 || !Intrinsics.areEqual(ascii(bytes, 0, 3), "ID3")) {
            if (bytes.length >= 2 && u8(bytes, 0) == 255 && (u8(bytes, 1) & 246) == 240) {
                return "audio/aac";
            }
            if (bytes.length < 2 || u8(bytes, 0) != 255 || (u8(bytes, 1) & 224) != 224) {
                if (bytes.length >= 4 && Intrinsics.areEqual(ascii(bytes, 0, 4), "OggS")) {
                    return "audio/ogg";
                }
                if (bytes.length < 4 || !Intrinsics.areEqual(ascii(bytes, 0, 4), "fLaC")) {
                    return null;
                }
                return "audio/flac";
            }
        }
        return "audio/mpeg";
    }

    public static final String audioMimeOrBad(byte[] bytes, String str) throws TtsError.BadAudio {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        String strSniffAudioMime = sniffAudioMime(bytes);
        if (strSniffAudioMime != null) {
            return strSniffAudioMime;
        }
        if (bytes.length >= 4 && Intrinsics.areEqual(ascii(bytes, 0, 4), "RIFF")) {
            throw new TtsError.BadAudio("response is not a complete audio file");
        }
        if (str != null) {
            String strSubstringBefore$default = StringsKt.substringBefore$default(str, ';', (String) null, 2, (Object) null);
            if (strSubstringBefore$default != null) {
                String str2 = StringsKt.startsWith$default(strSubstringBefore$default, "audio/", false, 2, (Object) null) ? strSubstringBefore$default : null;
                if (str2 != null) {
                    return str2;
                }
            }
        }
        throw new TtsError.BadAudio("response is not a known audio format");
    }

    public static final void finalizeStreamingWavHeader(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i = 12;
        if (bytes.length >= 12 && Intrinsics.areEqual(ascii(bytes, 0, 4), "RIFF") && Intrinsics.areEqual(ascii(bytes, 8, 4), "WAVE")) {
            while (i <= bytes.length - 8) {
                int i2 = i + 4;
                long jFinalizeStreamingWavHeader$sizeAt = finalizeStreamingWavHeader$sizeAt(bytes, i2);
                int i3 = i + 8;
                if (Intrinsics.areEqual(ascii(bytes, i, 4), McpCategory.DATA)) {
                    if (jFinalizeStreamingWavHeader$sizeAt == 4294967295L) {
                        finalizeStreamingWavHeader$putSize(bytes, i2, bytes.length - i3);
                    }
                    if (finalizeStreamingWavHeader$sizeAt(bytes, 4) == 4294967295L) {
                        finalizeStreamingWavHeader$putSize(bytes, 4, bytes.length - 8);
                        return;
                    }
                    return;
                }
                long j = ((long) i3) + jFinalizeStreamingWavHeader$sizeAt + (jFinalizeStreamingWavHeader$sizeAt & 1);
                if (j > bytes.length) {
                    return;
                } else {
                    i = (int) j;
                }
            }
        }
    }

    private static final long finalizeStreamingWavHeader$sizeAt(byte[] bArr, int i) {
        Iterator<Integer> it = new IntRange(0, 3).iterator();
        long j = 0;
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            j |= (((long) bArr[i + iNextInt]) & 255) << (iNextInt * 8);
        }
        return j;
    }

    private static final void finalizeStreamingWavHeader$putSize(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 < 4; i3++) {
            bArr[i + i3] = (byte) (i2 >>> (i3 * 8));
        }
    }

    public static /* synthetic */ byte[] wrapPcm16Wav$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        return wrapPcm16Wav(bArr, i, i2);
    }

    public static final byte[] wrapPcm16Wav(byte[] pcm, int i, int i2) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        int i3 = (i2 * 16) / 8;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(pcm.length + 44);
        byte[] bytes = "RIFF".getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byteArrayOutputStream.write(bytes);
        wrapPcm16Wav$le32(byteArrayOutputStream, pcm.length + 36);
        byte[] bytes2 = "WAVE".getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byteArrayOutputStream.write(bytes2);
        byte[] bytes3 = "fmt ".getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        byteArrayOutputStream.write(bytes3);
        wrapPcm16Wav$le32(byteArrayOutputStream, 16);
        wrapPcm16Wav$le16(byteArrayOutputStream, 1);
        wrapPcm16Wav$le16(byteArrayOutputStream, i2);
        wrapPcm16Wav$le32(byteArrayOutputStream, i);
        wrapPcm16Wav$le32(byteArrayOutputStream, i * i3);
        wrapPcm16Wav$le16(byteArrayOutputStream, i3);
        wrapPcm16Wav$le16(byteArrayOutputStream, 16);
        byte[] bytes4 = McpCategory.DATA.getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
        byteArrayOutputStream.write(bytes4);
        wrapPcm16Wav$le32(byteArrayOutputStream, pcm.length);
        byteArrayOutputStream.write(pcm);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private static final void wrapPcm16Wav$le32(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write(i & 255);
        byteArrayOutputStream.write((i >>> 8) & 255);
        byteArrayOutputStream.write((i >>> 16) & 255);
        byteArrayOutputStream.write((i >>> 24) & 255);
    }

    private static final void wrapPcm16Wav$le16(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write(i & 255);
        byteArrayOutputStream.write((i >>> 8) & 255);
    }

    public static final int pcmRateOf(String str) {
        List<String> groupValues;
        String str2;
        if (str != null) {
            Integer num = null;
            MatchResult matchResultFind$default = Regex.find$default(new Regex("rate=(\\d+)"), str, 0, 2, null);
            Integer intOrNull = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str2 = groupValues.get(1)) == null) ? null : StringsKt.toIntOrNull(str2);
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                if (8000 <= iIntValue && iIntValue < 192001) {
                    num = intOrNull;
                }
                if (num != null) {
                    return num.intValue();
                }
            }
        }
        return 24000;
    }

    public static final byte[] decodeBase64Audio(String data, String str) throws TtsError.BadAudio {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(data);
            Intrinsics.checkNotNull(bArrDecode);
            return bArrDecode;
        } catch (IllegalArgumentException unused) {
            throw new TtsError.BadAudio("response is not valid base64");
        }
    }

    public static final void checkTtsSize(byte[] bytes) throws TtsError.TooLarge {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length > 20971520) {
            throw new TtsError.TooLarge(bytes.length);
        }
    }

    private static final int u8(byte[] bArr, int i) {
        return bArr[i] & UByte.MAX_VALUE;
    }

    private static final String ascii(byte[] bArr, int i, int i2) {
        return new String(bArr, i, i2, Charsets.ISO_8859_1);
    }
}
