package com.wangzan101.mika.terminal;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u0006\u0010\u000f\u001a\u00020\u0007J\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/terminal/TerminalRingBuffer;", "", "cap", "", "<init>", "(I)V", "buf", "", RootControl.KEY_START, "size", "dropped", "", "append", "", "bytes", "snapshot", "droppedBytes", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalRingBuffer {
    public static final int $stable = 8;
    private final byte[] buf;
    private final int cap;
    private long dropped;
    private int size;
    private int start;

    public TerminalRingBuffer(int i) {
        this.cap = i;
        this.buf = new byte[i];
    }

    public final synchronized void append(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length == 0) {
            return;
        }
        int length = bytes.length;
        int i = this.cap;
        if (length >= i) {
            ArraysKt.copyInto$default(bytes, this.buf, 0, bytes.length - i, 0, 8, (Object) null);
            this.start = 0;
            int i2 = this.cap;
            this.size = i2;
            this.dropped += ((long) bytes.length) - ((long) i2);
            return;
        }
        int i3 = this.size;
        int length2 = (bytes.length + i3) - i;
        if (length2 > 0) {
            this.start = (this.start + length2) % i;
            this.size = i3 - length2;
            this.dropped += (long) length2;
        }
        int i4 = (this.start + this.size) % i;
        int iMin = Math.min(bytes.length, i - i4);
        ArraysKt.copyInto(bytes, this.buf, i4, 0, iMin);
        if (iMin < bytes.length) {
            ArraysKt.copyInto(bytes, this.buf, 0, iMin, bytes.length);
        }
        this.size += bytes.length;
    }

    public final synchronized byte[] snapshot() {
        byte[] bArr;
        int i = this.size;
        bArr = new byte[i];
        int iMin = Math.min(i, this.cap - this.start);
        byte[] bArr2 = this.buf;
        int i2 = this.start;
        ArraysKt.copyInto(bArr2, bArr, 0, i2, i2 + iMin);
        int i3 = this.size;
        if (iMin < i3) {
            ArraysKt.copyInto(this.buf, bArr, iMin, 0, i3 - iMin);
        }
        return bArr;
    }

    public final synchronized long droppedBytes() {
        return this.dropped;
    }
}
