package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Playback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/run/record/PlaybackCapture;", "", "before", "", "after", "mark", "Lcom/wangzan101/mika/core/run/record/PlaybackMark;", "<init>", "([B[BLcom/wangzan101/mika/core/run/record/PlaybackMark;)V", "getBefore", "()[B", "getAfter", "getMark", "()Lcom/wangzan101/mika/core/run/record/PlaybackMark;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackCapture {
    private final byte[] after;
    private final byte[] before;
    private final PlaybackMark mark;

    public PlaybackCapture(byte[] bArr, byte[] bArr2, PlaybackMark playbackMark) {
        this.before = bArr;
        this.after = bArr2;
        this.mark = playbackMark;
    }

    public final byte[] getAfter() {
        return this.after;
    }

    public final byte[] getBefore() {
        return this.before;
    }

    public final PlaybackMark getMark() {
        return this.mark;
    }
}
