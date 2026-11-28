package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PipUi;", "", "visible", "", "mode", "Lcom/wangzan101/mika/chat/ui/PipMode;", UiStates.EXPANDED, AppsAfterTask.KEY_CLOSED, "<init>", "(ZLcom/wangzan101/mika/chat/ui/PipMode;ZZ)V", "getVisible", "()Z", "getMode", "()Lcom/wangzan101/mika/chat/ui/PipMode;", "getExpanded", "getClosed", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PipUi {
    public static final int $stable = 0;
    private final boolean closed;
    private final boolean expanded;
    private final PipMode mode;
    private final boolean visible;

    public PipUi() {
        this(false, null, false, false, 15, null);
    }

    public static /* synthetic */ PipUi copy$default(PipUi pipUi, boolean z, PipMode pipMode, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pipUi.visible;
        }
        if ((i & 2) != 0) {
            pipMode = pipUi.mode;
        }
        if ((i & 4) != 0) {
            z2 = pipUi.expanded;
        }
        if ((i & 8) != 0) {
            z3 = pipUi.closed;
        }
        return pipUi.copy(z, pipMode, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PipMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getExpanded() {
        return this.expanded;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    public final PipUi copy(boolean visible, PipMode mode, boolean expanded, boolean closed) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new PipUi(visible, mode, expanded, closed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipUi)) {
            return false;
        }
        PipUi pipUi = (PipUi) other;
        return this.visible == pipUi.visible && this.mode == pipUi.mode && this.expanded == pipUi.expanded && this.closed == pipUi.closed;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.visible) * 31) + this.mode.hashCode()) * 31) + Boolean.hashCode(this.expanded)) * 31) + Boolean.hashCode(this.closed);
    }

    public String toString() {
        return "PipUi(visible=" + this.visible + ", mode=" + this.mode + ", expanded=" + this.expanded + ", closed=" + this.closed + ")";
    }

    public PipUi(boolean z, PipMode mode, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.visible = z;
        this.mode = mode;
        this.expanded = z2;
        this.closed = z3;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public /* synthetic */ PipUi(boolean z, PipMode pipMode, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? PipMode.Running : pipMode, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
    }

    public final PipMode getMode() {
        return this.mode;
    }

    public final boolean getExpanded() {
        return this.expanded;
    }

    public final boolean getClosed() {
        return this.closed;
    }
}
