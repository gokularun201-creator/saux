package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenDiagnosis.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "", "state", "Lcom/wangzan101/mika/core/screen/uistate/ScreenState;", ScreenFamily.APP_PLACE, "", "needsHuman", "", "takeoverReason", "cause", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenState;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getState", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenState;", "getCurrentApp", "()Ljava/lang/String;", "getNeedsHuman", "()Z", "getTakeoverReason", "getCause", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenCheck {
    private final String cause;
    private final String currentApp;
    private final boolean needsHuman;
    private final ScreenState state;
    private final String takeoverReason;

    public static /* synthetic */ ScreenCheck copy$default(ScreenCheck screenCheck, ScreenState screenState, String str, boolean z, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            screenState = screenCheck.state;
        }
        if ((i & 2) != 0) {
            str = screenCheck.currentApp;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            z = screenCheck.needsHuman;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            str2 = screenCheck.takeoverReason;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            str3 = screenCheck.cause;
        }
        return screenCheck.copy(screenState, str4, z2, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScreenState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentApp() {
        return this.currentApp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getNeedsHuman() {
        return this.needsHuman;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTakeoverReason() {
        return this.takeoverReason;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCause() {
        return this.cause;
    }

    public final ScreenCheck copy(ScreenState state, String currentApp, boolean needsHuman, String takeoverReason, String cause) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new ScreenCheck(state, currentApp, needsHuman, takeoverReason, cause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenCheck)) {
            return false;
        }
        ScreenCheck screenCheck = (ScreenCheck) other;
        return this.state == screenCheck.state && Intrinsics.areEqual(this.currentApp, screenCheck.currentApp) && this.needsHuman == screenCheck.needsHuman && Intrinsics.areEqual(this.takeoverReason, screenCheck.takeoverReason) && Intrinsics.areEqual(this.cause, screenCheck.cause);
    }

    public int hashCode() {
        int iHashCode = this.state.hashCode() * 31;
        String str = this.currentApp;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.needsHuman)) * 31;
        String str2 = this.takeoverReason;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cause;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ScreenCheck(state=" + this.state + ", currentApp=" + this.currentApp + ", needsHuman=" + this.needsHuman + ", takeoverReason=" + this.takeoverReason + ", cause=" + this.cause + ")";
    }

    public ScreenCheck(ScreenState state, String str, boolean z, String str2, String str3) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.currentApp = str;
        this.needsHuman = z;
        this.takeoverReason = str2;
        this.cause = str3;
    }

    public /* synthetic */ ScreenCheck(ScreenState screenState, String str, boolean z, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenState, str, z, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3);
    }

    public final ScreenState getState() {
        return this.state;
    }

    public final String getCurrentApp() {
        return this.currentApp;
    }

    public final boolean getNeedsHuman() {
        return this.needsHuman;
    }

    public final String getTakeoverReason() {
        return this.takeoverReason;
    }

    public final String getCause() {
        return this.cause;
    }
}
