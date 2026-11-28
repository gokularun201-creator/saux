package com.wangzan101.mika.voice;

import com.wangzan101.mika.mcp.ui.McpCategory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Wav.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/voice/Wav;", "", "<init>", "()V", "RATE", "", "HEADER", "encode", "", "pcm16", "", "rate", "silence", "ms", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Wav {
    public static final int $stable = 0;
    private static final int HEADER = 44;
    public static final Wav INSTANCE = new Wav();
    public static final int RATE = 16000;

    private Wav() {
    }

    public static /* synthetic */ byte[] encode$default(Wav wav, short[] sArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 16000;
        }
        return wav.encode(sArr, i);
    }

    public final byte[] encode(short[] pcm16, int rate) {
        Intrinsics.checkNotNullParameter(pcm16, "pcm16");
        int length = pcm16.length * 2;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length + 44).order(ByteOrder.LITTLE_ENDIAN);
        byte[] bytes = "RIFF".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byteBufferOrder.put(bytes);
        byteBufferOrder.putInt(length + 36);
        byte[] bytes2 = "WAVE".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        byteBufferOrder.put(bytes2);
        byte[] bytes3 = "fmt ".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        byteBufferOrder.put(bytes3);
        byteBufferOrder.putInt(16);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putShort((short) 1);
        byteBufferOrder.putInt(rate);
        byteBufferOrder.putInt(rate * 2);
        byteBufferOrder.putShort((short) 2);
        byteBufferOrder.putShort((short) 16);
        byte[] bytes4 = McpCategory.DATA.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
        byteBufferOrder.put(bytes4);
        byteBufferOrder.putInt(length);
        for (short s : pcm16) {
            byteBufferOrder.putShort(s);
        }
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    public static /* synthetic */ byte[] silence$default(Wav wav, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 16000;
        }
        return wav.silence(i, i2);
    }

    public final byte[] silence(int ms, int rate) {
        return encode(new short[(ms * rate) / 1000], rate);
    }
}
