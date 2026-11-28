package com.wangzan101.mika.voice.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveSpeechSetup.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/ui/LiveProbeUi;", "", "testing", "", "error", "", "<init>", "(ZLjava/lang/String;)V", "getTesting", "()Z", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LiveProbeUi {
    public static final int $stable = 0;
    private final String error;
    private final boolean testing;

    /* JADX WARN: Multi-variable type inference failed */
    public LiveProbeUi() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ LiveProbeUi copy$default(LiveProbeUi liveProbeUi, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = liveProbeUi.testing;
        }
        if ((i & 2) != 0) {
            str = liveProbeUi.error;
        }
        return liveProbeUi.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getTesting() {
        return this.testing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final LiveProbeUi copy(boolean testing, String error) {
        return new LiveProbeUi(testing, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveProbeUi)) {
            return false;
        }
        LiveProbeUi liveProbeUi = (LiveProbeUi) other;
        return this.testing == liveProbeUi.testing && Intrinsics.areEqual(this.error, liveProbeUi.error);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.testing) * 31;
        String str = this.error;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LiveProbeUi(testing=" + this.testing + ", error=" + this.error + ")";
    }

    public LiveProbeUi(boolean z, String str) {
        this.testing = z;
        this.error = str;
    }

    public /* synthetic */ LiveProbeUi(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str);
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getTesting() {
        return this.testing;
    }
}
