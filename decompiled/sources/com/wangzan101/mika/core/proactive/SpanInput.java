package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigestPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/SpanInput;", "", MainScreenWatch.KEY_FROM, "", "line", "Lcom/wangzan101/mika/core/proactive/DigestLine;", "<init>", "(JLcom/wangzan101/mika/core/proactive/DigestLine;)V", "getFrom", "()J", "getLine", "()Lcom/wangzan101/mika/core/proactive/DigestLine;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpanInput {
    private final long from;
    private final DigestLine line;

    public SpanInput(long j, DigestLine line) {
        Intrinsics.checkNotNullParameter(line, "line");
        this.from = j;
        this.line = line;
    }

    public final long getFrom() {
        return this.from;
    }

    public final DigestLine getLine() {
        return this.line;
    }
}
