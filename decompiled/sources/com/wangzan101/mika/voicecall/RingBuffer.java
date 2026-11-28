package com.wangzan101.mika.voicecall;

import androidx.exifinterface.media.ExifInterface;
import java.lang.CharSequence;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCallRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voicecall/RingBuffer;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "capacityChars", "", "<init>", "(I)V", "entries", "Lkotlin/collections/ArrayDeque;", "totalChars", "append", "", "item", "(Ljava/lang/CharSequence;)V", "snapshot", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RingBuffer<T extends CharSequence> {
    public static final int $stable = 8;
    private final int capacityChars;
    private final ArrayDeque<T> entries;
    private int totalChars;

    public RingBuffer(int i) {
        this.capacityChars = i;
        if (i <= 0) {
            throw new IllegalArgumentException("capacityChars must be positive".toString());
        }
        this.entries = new ArrayDeque<>();
    }

    public final synchronized void append(T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.length() == 0) {
            return;
        }
        if (item.length() >= this.capacityChars) {
            CharSequence charSequenceSubSequence = item.subSequence(item.length() - this.capacityChars, item.length());
            Intrinsics.checkNotNull(charSequenceSubSequence, "null cannot be cast to non-null type T of com.wangzan101.mika.voicecall.RingBuffer");
            this.entries.clear();
            this.entries.addLast((T) charSequenceSubSequence);
            this.totalChars = charSequenceSubSequence.length();
            return;
        }
        this.entries.addLast(item);
        this.totalChars += item.length();
        while (true) {
            int i = this.totalChars;
            if (i <= this.capacityChars) {
                return;
            } else {
                this.totalChars = i - this.entries.removeFirst().length();
            }
        }
    }

    public final synchronized List<T> snapshot() {
        return CollectionsKt.toList(this.entries);
    }
}
