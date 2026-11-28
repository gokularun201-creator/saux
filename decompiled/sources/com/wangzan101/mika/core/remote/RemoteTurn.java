package com.wangzan101.mika.core.remote;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteCompanion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteTurn;", "", "index", "", "userText", "", "outcome", NotificationCompat.CATEGORY_STATUS, AppsAfterTask.KEY_NOTE, "runId", "steers", "", "truncated", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getIndex", "()I", "getUserText", "()Ljava/lang/String;", "getOutcome", "getStatus", "getNote", "getRunId", "getSteers", "()Ljava/util/List;", "getTruncated", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteTurn {
    private final int index;
    private final String note;
    private final String outcome;
    private final String runId;
    private final String status;
    private final List<String> steers;
    private final boolean truncated;
    private final String userText;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserText() {
        return this.userText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    public final List<String> component7() {
        return this.steers;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    public final RemoteTurn copy(int index, String userText, String outcome, String status, String note, String runId, List<String> steers, boolean truncated) {
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(steers, "steers");
        return new RemoteTurn(index, userText, outcome, status, note, runId, steers, truncated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteTurn)) {
            return false;
        }
        RemoteTurn remoteTurn = (RemoteTurn) other;
        return this.index == remoteTurn.index && Intrinsics.areEqual(this.userText, remoteTurn.userText) && Intrinsics.areEqual(this.outcome, remoteTurn.outcome) && Intrinsics.areEqual(this.status, remoteTurn.status) && Intrinsics.areEqual(this.note, remoteTurn.note) && Intrinsics.areEqual(this.runId, remoteTurn.runId) && Intrinsics.areEqual(this.steers, remoteTurn.steers) && this.truncated == remoteTurn.truncated;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.index) * 31) + this.userText.hashCode()) * 31) + this.outcome.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.note;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.runId;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.steers.hashCode()) * 31) + Boolean.hashCode(this.truncated);
    }

    public String toString() {
        return "RemoteTurn(index=" + this.index + ", userText=" + this.userText + ", outcome=" + this.outcome + ", status=" + this.status + ", note=" + this.note + ", runId=" + this.runId + ", steers=" + this.steers + ", truncated=" + this.truncated + ")";
    }

    public RemoteTurn(int i, String userText, String outcome, String status, String str, String str2, List<String> steers, boolean z) {
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(steers, "steers");
        this.index = i;
        this.userText = userText;
        this.outcome = outcome;
        this.status = status;
        this.note = str;
        this.runId = str2;
        this.steers = steers;
        this.truncated = z;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getUserText() {
        return this.userText;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getRunId() {
        return this.runId;
    }

    public /* synthetic */ RemoteTurn(int i, String str, String str2, String str3, String str4, String str5, List list, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list, (i2 & 128) != 0 ? false : z);
    }

    public final List<String> getSteers() {
        return this.steers;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }
}
