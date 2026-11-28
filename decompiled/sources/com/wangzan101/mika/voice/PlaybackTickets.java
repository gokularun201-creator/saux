package com.wangzan101.mika.voice;

import kotlin.Metadata;

/* JADX INFO: compiled from: PlaybackTickets.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/PlaybackTickets;", "", "<init>", "()V", "generation", "", "begin", "invalidate", "", "owns", "", "ticket", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackTickets {
    public static final int $stable = 8;
    private long generation;

    public final long begin() {
        long j = this.generation + 1;
        this.generation = j;
        return j;
    }

    public final void invalidate() {
        this.generation++;
    }

    public final boolean owns(long ticket) {
        return ticket == this.generation;
    }
}
