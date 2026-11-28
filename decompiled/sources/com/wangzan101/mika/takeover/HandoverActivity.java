package com.wangzan101.mika.takeover;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HandoverActivityCounter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/takeover/HandoverActivity;", "", "inputCount", "", "stoppedAt", "", ImagesContract.URL, "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getInputCount", "()I", "getStoppedAt", "()Ljava/lang/String;", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HandoverActivity {
    public static final int $stable = 0;
    private final int inputCount;
    private final String stoppedAt;
    private final String url;

    public static /* synthetic */ HandoverActivity copy$default(HandoverActivity handoverActivity, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = handoverActivity.inputCount;
        }
        if ((i2 & 2) != 0) {
            str = handoverActivity.stoppedAt;
        }
        if ((i2 & 4) != 0) {
            str2 = handoverActivity.url;
        }
        return handoverActivity.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getInputCount() {
        return this.inputCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStoppedAt() {
        return this.stoppedAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final HandoverActivity copy(int inputCount, String stoppedAt, String url) {
        return new HandoverActivity(inputCount, stoppedAt, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandoverActivity)) {
            return false;
        }
        HandoverActivity handoverActivity = (HandoverActivity) other;
        return this.inputCount == handoverActivity.inputCount && Intrinsics.areEqual(this.stoppedAt, handoverActivity.stoppedAt) && Intrinsics.areEqual(this.url, handoverActivity.url);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.inputCount) * 31;
        String str = this.stoppedAt;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "HandoverActivity(inputCount=" + this.inputCount + ", stoppedAt=" + this.stoppedAt + ", url=" + this.url + ")";
    }

    public HandoverActivity(int i, String str, String str2) {
        this.inputCount = i;
        this.stoppedAt = str;
        this.url = str2;
    }

    public /* synthetic */ HandoverActivity(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : str2);
    }

    public final int getInputCount() {
        return this.inputCount;
    }

    public final String getStoppedAt() {
        return this.stoppedAt;
    }

    public final String getUrl() {
        return this.url;
    }
}
