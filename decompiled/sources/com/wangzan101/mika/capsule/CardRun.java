package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleCardModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003JL\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u000bHÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006("}, d2 = {"Lcom/wangzan101/mika/capsule/CardRun;", "", "run", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "line", "", "startedAt", "", "ahead", "", "behind", "<init>", "(Lcom/wangzan101/mika/capsule/CapsuleRun;Lcom/wangzan101/mika/capsule/CapsuleKind;Ljava/lang/String;Ljava/lang/Long;II)V", "getRun", "()Lcom/wangzan101/mika/capsule/CapsuleRun;", "getKind", "()Lcom/wangzan101/mika/capsule/CapsuleKind;", "getLine", "()Ljava/lang/String;", "getStartedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAhead", "()I", "getBehind", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/wangzan101/mika/capsule/CapsuleRun;Lcom/wangzan101/mika/capsule/CapsuleKind;Ljava/lang/String;Ljava/lang/Long;II)Lcom/wangzan101/mika/capsule/CardRun;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CardRun {
    public static final int $stable = 8;
    private final int ahead;
    private final int behind;
    private final CapsuleKind kind;
    private final String line;
    private final CapsuleRun run;
    private final Long startedAt;

    public static /* synthetic */ CardRun copy$default(CardRun cardRun, CapsuleRun capsuleRun, CapsuleKind capsuleKind, String str, Long l, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            capsuleRun = cardRun.run;
        }
        if ((i3 & 2) != 0) {
            capsuleKind = cardRun.kind;
        }
        CapsuleKind capsuleKind2 = capsuleKind;
        if ((i3 & 4) != 0) {
            str = cardRun.line;
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            l = cardRun.startedAt;
        }
        Long l2 = l;
        if ((i3 & 16) != 0) {
            i = cardRun.ahead;
        }
        int i4 = i;
        if ((i3 & 32) != 0) {
            i2 = cardRun.behind;
        }
        return cardRun.copy(capsuleRun, capsuleKind2, str2, l2, i4, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CapsuleRun getRun() {
        return this.run;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CapsuleKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLine() {
        return this.line;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getStartedAt() {
        return this.startedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAhead() {
        return this.ahead;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBehind() {
        return this.behind;
    }

    public final CardRun copy(CapsuleRun run, CapsuleKind kind, String line, Long startedAt, int ahead, int behind) {
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(line, "line");
        return new CardRun(run, kind, line, startedAt, ahead, behind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardRun)) {
            return false;
        }
        CardRun cardRun = (CardRun) other;
        return Intrinsics.areEqual(this.run, cardRun.run) && this.kind == cardRun.kind && Intrinsics.areEqual(this.line, cardRun.line) && Intrinsics.areEqual(this.startedAt, cardRun.startedAt) && this.ahead == cardRun.ahead && this.behind == cardRun.behind;
    }

    public int hashCode() {
        int iHashCode = ((((this.run.hashCode() * 31) + this.kind.hashCode()) * 31) + this.line.hashCode()) * 31;
        Long l = this.startedAt;
        return ((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Integer.hashCode(this.ahead)) * 31) + Integer.hashCode(this.behind);
    }

    public String toString() {
        return "CardRun(run=" + this.run + ", kind=" + this.kind + ", line=" + this.line + ", startedAt=" + this.startedAt + ", ahead=" + this.ahead + ", behind=" + this.behind + ")";
    }

    public CardRun(CapsuleRun run, CapsuleKind kind, String line, Long l, int i, int i2) {
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(line, "line");
        this.run = run;
        this.kind = kind;
        this.line = line;
        this.startedAt = l;
        this.ahead = i;
        this.behind = i2;
    }

    public /* synthetic */ CardRun(CapsuleRun capsuleRun, CapsuleKind capsuleKind, String str, Long l, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(capsuleRun, capsuleKind, str, (i3 & 8) != 0 ? null : l, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2);
    }

    public final CapsuleRun getRun() {
        return this.run;
    }

    public final CapsuleKind getKind() {
        return this.kind;
    }

    public final String getLine() {
        return this.line;
    }

    public final Long getStartedAt() {
        return this.startedAt;
    }

    public final int getAhead() {
        return this.ahead;
    }

    public final int getBehind() {
        return this.behind;
    }
}
