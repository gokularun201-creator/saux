package com.wangzan101.mika.chat.ui;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskPhase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\rJ8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\r¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/chat/ui/DeskPhaseStyle;", "", "label", "", "fg", "Landroidx/compose/ui/graphics/Color;", "bg", "dot", "<init>", "(Ljava/lang/String;JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel", "()Ljava/lang/String;", "getFg-0d7_KjU", "()J", "J", "getBg-0d7_KjU", "getDot-0d7_KjU", "component1", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-zSO0fhY", "(Ljava/lang/String;JJJ)Lcom/wangzan101/mika/chat/ui/DeskPhaseStyle;", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeskPhaseStyle {
    public static final int $stable = 0;
    private final long bg;
    private final long dot;
    private final long fg;
    private final String label;

    public /* synthetic */ DeskPhaseStyle(String str, long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, j3);
    }

    /* JADX INFO: renamed from: copy-zSO0fhY$default, reason: not valid java name */
    public static /* synthetic */ DeskPhaseStyle m7432copyzSO0fhY$default(DeskPhaseStyle deskPhaseStyle, String str, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deskPhaseStyle.label;
        }
        if ((i & 2) != 0) {
            j = deskPhaseStyle.fg;
        }
        long j4 = j;
        if ((i & 4) != 0) {
            j2 = deskPhaseStyle.bg;
        }
        long j5 = j2;
        if ((i & 8) != 0) {
            j3 = deskPhaseStyle.dot;
        }
        return deskPhaseStyle.m7436copyzSO0fhY(str, j4, j5, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getFg() {
        return this.fg;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getBg() {
        return this.bg;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getDot() {
        return this.dot;
    }

    /* JADX INFO: renamed from: copy-zSO0fhY, reason: not valid java name */
    public final DeskPhaseStyle m7436copyzSO0fhY(String label, long fg, long bg, long dot) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new DeskPhaseStyle(label, fg, bg, dot, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeskPhaseStyle)) {
            return false;
        }
        DeskPhaseStyle deskPhaseStyle = (DeskPhaseStyle) other;
        return Intrinsics.areEqual(this.label, deskPhaseStyle.label) && Color.m3843equalsimpl0(this.fg, deskPhaseStyle.fg) && Color.m3843equalsimpl0(this.bg, deskPhaseStyle.bg) && Color.m3843equalsimpl0(this.dot, deskPhaseStyle.dot);
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + Color.m3849hashCodeimpl(this.fg)) * 31) + Color.m3849hashCodeimpl(this.bg)) * 31) + Color.m3849hashCodeimpl(this.dot);
    }

    public String toString() {
        return "DeskPhaseStyle(label=" + this.label + ", fg=" + Color.m3850toStringimpl(this.fg) + ", bg=" + Color.m3850toStringimpl(this.bg) + ", dot=" + Color.m3850toStringimpl(this.dot) + ")";
    }

    private DeskPhaseStyle(String label, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.fg = j;
        this.bg = j2;
        this.dot = j3;
    }

    /* JADX INFO: renamed from: getBg-0d7_KjU, reason: not valid java name */
    public final long m7437getBg0d7_KjU() {
        return this.bg;
    }

    /* JADX INFO: renamed from: getDot-0d7_KjU, reason: not valid java name */
    public final long m7438getDot0d7_KjU() {
        return this.dot;
    }

    /* JADX INFO: renamed from: getFg-0d7_KjU, reason: not valid java name */
    public final long m7439getFg0d7_KjU() {
        return this.fg;
    }

    public final String getLabel() {
        return this.label;
    }
}
