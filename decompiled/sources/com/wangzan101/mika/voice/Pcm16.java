package com.wangzan101.mika.voice;

import androidx.compose.ui.layout.LayoutKt;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Pcm16.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tJ\u001e\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tJ\u0016\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ \u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\tJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u0005¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/voice/Pcm16;", "", "<init>", "()V", "toBytes", "", "samples", "", "count", "", "toSamples", "bytes", "resample", MainScreenWatch.KEY_FROM, "to", "downmix", "channels", "level", "", "wav", "pcm", "sampleRate", "parseWav", "Lcom/wangzan101/mika/voice/Pcm16$Decoded;", "Decoded", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pcm16 {
    public static final int $stable = 0;
    public static final Pcm16 INSTANCE = new Pcm16();

    private Pcm16() {
    }

    public static /* synthetic */ byte[] toBytes$default(Pcm16 pcm16, short[] sArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = sArr.length;
        }
        return pcm16.toBytes(sArr, i);
    }

    public final byte[] toBytes(short[] samples, int count) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        byte[] bArr = new byte[count * 2];
        for (int i = 0; i < count; i++) {
            short s = samples[i];
            int i2 = i * 2;
            bArr[i2] = (byte) (s & 255);
            bArr[i2 + 1] = (byte) ((s >> 8) & 255);
        }
        return bArr;
    }

    public static /* synthetic */ short[] toSamples$default(Pcm16 pcm16, byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = bArr.length;
        }
        return pcm16.toSamples(bArr, i);
    }

    public final short[] toSamples(byte[] bytes, int count) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i = count / 2;
        short[] sArr = new short[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            sArr[i2] = (short) ((bytes[i3 + 1] << 8) | (bytes[i3] & UByte.MAX_VALUE));
        }
        return sArr;
    }

    public final short[] resample(short[] samples, int from, int to) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        if (from == to || samples.length == 0) {
            return samples;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) ((((long) samples.length) * ((long) to)) / ((long) from)), 1);
        double d = ((double) from) / ((double) to);
        short[] sArr = new short[iCoerceAtLeast];
        for (int i = 0; i < iCoerceAtLeast; i++) {
            double d2 = ((double) i) * d;
            int iCoerceAtMost = RangesKt.coerceAtMost((int) d2, samples.length - 1);
            double d3 = d2 - ((double) iCoerceAtMost);
            sArr[i] = (short) RangesKt.coerceIn((int) ((((double) samples[iCoerceAtMost]) * (((double) 1) - d3)) + (((double) samples[RangesKt.coerceAtMost(iCoerceAtMost + 1, samples.length - 1)]) * d3)), -32768, LayoutKt.LargeDimension);
        }
        return sArr;
    }

    public final short[] downmix(short[] samples, int channels) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        if (channels <= 1) {
            return samples;
        }
        int length = samples.length / channels;
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            int i2 = 0;
            for (int i3 = 0; i3 < channels; i3++) {
                i2 += samples[(i * channels) + i3];
            }
            sArr[i] = (short) (i2 / channels);
        }
        return sArr;
    }

    public static /* synthetic */ float level$default(Pcm16 pcm16, short[] sArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = sArr.length;
        }
        return pcm16.level(sArr, i);
    }

    public final float level(short[] samples, int count) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        if (count == 0) {
            return 0.0f;
        }
        double d = 0.0d;
        for (int i = 0; i < count; i++) {
            short s = samples[i];
            d += ((double) s) * ((double) s);
        }
        return (float) (Math.sqrt(d / ((double) count)) / 32768.0d);
    }

    public static /* synthetic */ byte[] wav$default(Pcm16 pcm16, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 1;
        }
        return pcm16.wav(bArr, i, i2);
    }

    public final byte[] wav(byte[] pcm, int sampleRate, int channels) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(pcm.length + 44);
        int i = channels * 2;
        byte[] bytes = "RIFF".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byteArrayOutputStream.write(bytes);
        wav$le32(byteArrayOutputStream, pcm.length + 36);
        byte[] bytes2 = "WAVE".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byteArrayOutputStream.write(bytes2);
        byte[] bytes3 = "fmt ".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        byteArrayOutputStream.write(bytes3);
        wav$le32(byteArrayOutputStream, 16);
        wav$le16(byteArrayOutputStream, 1);
        wav$le16(byteArrayOutputStream, channels);
        wav$le32(byteArrayOutputStream, sampleRate);
        wav$le32(byteArrayOutputStream, sampleRate * i);
        wav$le16(byteArrayOutputStream, i);
        wav$le16(byteArrayOutputStream, 16);
        byte[] bytes4 = McpCategory.DATA.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
        byteArrayOutputStream.write(bytes4);
        wav$le32(byteArrayOutputStream, pcm.length);
        byteArrayOutputStream.write(pcm);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private static final void wav$le32(ByteArrayOutputStream byteArrayOutputStream, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            byteArrayOutputStream.write((i >>> (i2 * 8)) & 255);
        }
    }

    private static final void wav$le16(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write(i & 255);
        byteArrayOutputStream.write((i >>> 8) & 255);
    }

    /* JADX INFO: compiled from: Pcm16.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/Pcm16$Decoded;", "", "samples", "", "sampleRate", "", "<init>", "([SI)V", "getSamples", "()[S", "getSampleRate", "()I", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Decoded {
        public static final int $stable = 8;
        private final int sampleRate;
        private final short[] samples;

        public Decoded(short[] samples, int i) {
            Intrinsics.checkNotNullParameter(samples, "samples");
            this.samples = samples;
            this.sampleRate = i;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }

        public final short[] getSamples() {
            return this.samples;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    public final Decoded parseWav(byte[] bytes) {
        int length;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int iCoerceAtMost = 12;
        if (bytes.length < 12) {
            return null;
        }
        int i = 4;
        if (!Intrinsics.areEqual(new String(bytes, 0, 4, Charsets.ISO_8859_1), "RIFF") || !Intrinsics.areEqual(new String(bytes, 8, 4, Charsets.ISO_8859_1), "WAVE")) {
            return null;
        }
        int wav$u16 = 16;
        int wav$u17 = 1;
        int iCoerceAtLeast = 1;
        int wav$u32 = 0;
        while (true) {
            int i2 = iCoerceAtMost + 8;
            if (i2 > bytes.length) {
                return null;
            }
            String str = new String(bytes, iCoerceAtMost, i, Charsets.ISO_8859_1);
            long wav$u33 = parseWav$u32(bytes, iCoerceAtMost + 4);
            if (Intrinsics.areEqual(str, "fmt ") && iCoerceAtMost + 24 <= bytes.length) {
                wav$u17 = parseWav$u16(bytes, i2);
                iCoerceAtLeast = RangesKt.coerceAtLeast(parseWav$u16(bytes, iCoerceAtMost + 10), 1);
                wav$u32 = (int) parseWav$u32(bytes, iCoerceAtMost + 12);
                wav$u16 = parseWav$u16(bytes, iCoerceAtMost + 22);
            } else if (Intrinsics.areEqual(str, McpCategory.DATA)) {
                if (wav$u32 <= 0 || wav$u16 != 16) {
                    return null;
                }
                if (wav$u17 != 1 && wav$u17 != 65534) {
                    return null;
                }
                if (wav$u33 == 4294967295L || wav$u33 == 0) {
                    length = bytes.length;
                } else {
                    long j = ((long) i2) + wav$u33;
                    if (j > bytes.length) {
                        length = bytes.length;
                    } else {
                        length = (int) j;
                    }
                }
                return new Decoded(downmix(toSamples$default(this, ArraysKt.copyOfRange(bytes, i2, length), 0, 2, null), iCoerceAtLeast), wav$u32);
            }
            iCoerceAtMost = (int) RangesKt.coerceAtMost(((long) i2) + wav$u33 + (wav$u33 & 1), 2147483647L);
            i = 4;
        }
    }

    private static final long parseWav$u32(byte[] bArr, int i) {
        Iterator<Integer> it = new IntRange(0, 3).iterator();
        long j = 0;
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            j |= (((long) bArr[i + iNextInt]) & 255) << (iNextInt * 8);
        }
        return j;
    }

    private static final int parseWav$u16(byte[] bArr, int i) {
        return ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | (bArr[i] & UByte.MAX_VALUE);
    }
}
