package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OpenAiCallProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/CallPcm16To24;", "", "<init>", "()V", "previous", "", "first", "Ljava/lang/Integer;", "convert", "", "bytes", "count", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallPcm16To24 {
    public static final int $stable = 8;
    private Integer first;
    private int previous;

    public final byte[] convert(byte[] bytes, int count) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        byte[] bArr = new byte[(((count / 2) + (this.first == null ? 0 : 1)) / 2) * 6];
        Ref.IntRef intRef = new Ref.IntRef();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, count), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i = (bytes[first] & UByte.MAX_VALUE) | (bytes[first + 1] << 8);
                Integer num = this.first;
                if (num == null) {
                    this.first = Integer.valueOf(i);
                } else {
                    convert$write(bArr, intRef, ((this.previous * 2) + num.intValue()) / 3);
                    convert$write(bArr, intRef, num.intValue());
                    convert$write(bArr, intRef, (num.intValue() + (i * 2)) / 3);
                    this.previous = i;
                    this.first = null;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return bArr;
    }

    private static final void convert$write(byte[] bArr, Ref.IntRef intRef, int i) {
        int i2 = intRef.element;
        intRef.element = i2 + 1;
        bArr[i2] = (byte) i;
        int i3 = intRef.element;
        intRef.element = i3 + 1;
        bArr[i3] = (byte) (i >> 8);
    }
}
