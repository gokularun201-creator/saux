package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NoticeHints.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/proactive/HintFeedback;", "", "seen", "", "dismissedUnseen", "<init>", "(II)V", "getSeen", "()I", "getDismissedUnseen", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HintFeedback {
    private final int dismissedUnseen;
    private final int seen;

    /* JADX WARN: Illegal instructions before constructor call */
    public HintFeedback() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ HintFeedback copy$default(HintFeedback hintFeedback, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = hintFeedback.seen;
        }
        if ((i3 & 2) != 0) {
            i2 = hintFeedback.dismissedUnseen;
        }
        return hintFeedback.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSeen() {
        return this.seen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDismissedUnseen() {
        return this.dismissedUnseen;
    }

    public final HintFeedback copy(int seen, int dismissedUnseen) {
        return new HintFeedback(seen, dismissedUnseen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HintFeedback)) {
            return false;
        }
        HintFeedback hintFeedback = (HintFeedback) other;
        return this.seen == hintFeedback.seen && this.dismissedUnseen == hintFeedback.dismissedUnseen;
    }

    public int hashCode() {
        return (Integer.hashCode(this.seen) * 31) + Integer.hashCode(this.dismissedUnseen);
    }

    public String toString() {
        return "HintFeedback(seen=" + this.seen + ", dismissedUnseen=" + this.dismissedUnseen + ")";
    }

    public HintFeedback(int i, int i2) {
        this.seen = i;
        this.dismissedUnseen = i2;
    }

    public /* synthetic */ HintFeedback(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public final int getSeen() {
        return this.seen;
    }

    public final int getDismissedUnseen() {
        return this.dismissedUnseen;
    }
}
