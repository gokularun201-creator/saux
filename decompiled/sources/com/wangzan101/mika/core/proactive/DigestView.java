package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/proactive/DigestView;", "", RootControl.KEY_START, "", "end", "madeAtMs", "partial", "", "lines", "", "Lcom/wangzan101/mika/core/proactive/DigestViewLine;", "leftOut", "", "<init>", "(JJJZLjava/util/List;I)V", "getStart", "()J", "getEnd", "getMadeAtMs", "getPartial", "()Z", "getLines", "()Ljava/util/List;", "getLeftOut", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DigestView {
    private final long end;
    private final int leftOut;
    private final List<DigestViewLine> lines;
    private final long madeAtMs;
    private final boolean partial;
    private final long start;

    public DigestView(long j, long j2, long j3, boolean z, List<DigestViewLine> lines, int i) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        this.start = j;
        this.end = j2;
        this.madeAtMs = j3;
        this.partial = z;
        this.lines = lines;
        this.leftOut = i;
    }

    public /* synthetic */ DigestView(long j, long j2, long j3, boolean z, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, z, list, (i2 & 32) != 0 ? 0 : i);
    }

    public final long getEnd() {
        return this.end;
    }

    public final int getLeftOut() {
        return this.leftOut;
    }

    public final List<DigestViewLine> getLines() {
        return this.lines;
    }

    public final long getMadeAtMs() {
        return this.madeAtMs;
    }

    public final boolean getPartial() {
        return this.partial;
    }

    public final long getStart() {
        return this.start;
    }
}
