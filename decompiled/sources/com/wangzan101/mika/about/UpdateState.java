package com.wangzan101.mika.about;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J5\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/about/UpdateState;", "", Pack200.Packer.LATEST, "Lcom/wangzan101/mika/about/ReleaseInfo;", "update", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/about/CheckStatus;", "manualRounds", "", "<init>", "(Lcom/wangzan101/mika/about/ReleaseInfo;Lcom/wangzan101/mika/about/ReleaseInfo;Lcom/wangzan101/mika/about/CheckStatus;I)V", "getLatest", "()Lcom/wangzan101/mika/about/ReleaseInfo;", "getUpdate", "getStatus", "()Lcom/wangzan101/mika/about/CheckStatus;", "getManualRounds", "()I", "hasUpdate", "", "getHasUpdate", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpdateState {
    public static final int $stable = 0;
    private final ReleaseInfo latest;
    private final int manualRounds;
    private final CheckStatus status;
    private final ReleaseInfo update;

    public UpdateState() {
        this(null, null, null, 0, 15, null);
    }

    public static /* synthetic */ UpdateState copy$default(UpdateState updateState, ReleaseInfo releaseInfo, ReleaseInfo releaseInfo2, CheckStatus checkStatus, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            releaseInfo = updateState.latest;
        }
        if ((i2 & 2) != 0) {
            releaseInfo2 = updateState.update;
        }
        if ((i2 & 4) != 0) {
            checkStatus = updateState.status;
        }
        if ((i2 & 8) != 0) {
            i = updateState.manualRounds;
        }
        return updateState.copy(releaseInfo, releaseInfo2, checkStatus, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReleaseInfo getLatest() {
        return this.latest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReleaseInfo getUpdate() {
        return this.update;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CheckStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getManualRounds() {
        return this.manualRounds;
    }

    public final UpdateState copy(ReleaseInfo latest, ReleaseInfo update, CheckStatus status, int manualRounds) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new UpdateState(latest, update, status, manualRounds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateState)) {
            return false;
        }
        UpdateState updateState = (UpdateState) other;
        return Intrinsics.areEqual(this.latest, updateState.latest) && Intrinsics.areEqual(this.update, updateState.update) && this.status == updateState.status && this.manualRounds == updateState.manualRounds;
    }

    public int hashCode() {
        ReleaseInfo releaseInfo = this.latest;
        int iHashCode = (releaseInfo == null ? 0 : releaseInfo.hashCode()) * 31;
        ReleaseInfo releaseInfo2 = this.update;
        return ((((iHashCode + (releaseInfo2 != null ? releaseInfo2.hashCode() : 0)) * 31) + this.status.hashCode()) * 31) + Integer.hashCode(this.manualRounds);
    }

    public String toString() {
        return "UpdateState(latest=" + this.latest + ", update=" + this.update + ", status=" + this.status + ", manualRounds=" + this.manualRounds + ")";
    }

    public UpdateState(ReleaseInfo releaseInfo, ReleaseInfo releaseInfo2, CheckStatus status, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.latest = releaseInfo;
        this.update = releaseInfo2;
        this.status = status;
        this.manualRounds = i;
    }

    public final ReleaseInfo getLatest() {
        return this.latest;
    }

    public final ReleaseInfo getUpdate() {
        return this.update;
    }

    public /* synthetic */ UpdateState(ReleaseInfo releaseInfo, ReleaseInfo releaseInfo2, CheckStatus checkStatus, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : releaseInfo, (i2 & 2) != 0 ? null : releaseInfo2, (i2 & 4) != 0 ? CheckStatus.Idle : checkStatus, (i2 & 8) != 0 ? 0 : i);
    }

    public final CheckStatus getStatus() {
        return this.status;
    }

    public final int getManualRounds() {
        return this.manualRounds;
    }

    public final boolean getHasUpdate() {
        return this.update != null;
    }
}
