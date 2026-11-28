package com.wangzan101.mika.core.export;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010 J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120\nHÆ\u0003Jª\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\nHÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0003HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001d¨\u00069"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportTurnRecord;", "", "index", "", "userText", "", "outcome", NotificationCompat.CATEGORY_STATUS, AppsAfterTask.KEY_NOTE, "unconfirmed", "", "runId", "atMs", "", "steers", "interruptedReplies", "finishedReplies", "files", "Lcom/wangzan101/mika/core/export/ExportFileRef;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getIndex", "()I", "getUserText", "()Ljava/lang/String;", "getOutcome", "getStatus", "getNote", "getUnconfirmed", "()Ljava/util/List;", "getRunId", "getAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSteers", "getInterruptedReplies", "getFinishedReplies", "getFiles", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/wangzan101/mika/core/export/ExportTurnRecord;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExportTurnRecord {
    private final Long atMs;
    private final List<ExportFileRef> files;
    private final List<String> finishedReplies;
    private final int index;
    private final List<String> interruptedReplies;
    private final String note;
    private final String outcome;
    private final String runId;
    private final String status;
    private final List<String> steers;
    private final List<String> unconfirmed;
    private final String userText;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public final List<String> component10() {
        return this.interruptedReplies;
    }

    public final List<String> component11() {
        return this.finishedReplies;
    }

    public final List<ExportFileRef> component12() {
        return this.files;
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

    public final List<String> component6() {
        return this.unconfirmed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getAtMs() {
        return this.atMs;
    }

    public final List<String> component9() {
        return this.steers;
    }

    public final ExportTurnRecord copy(int index, String userText, String outcome, String status, String note, List<String> unconfirmed, String runId, Long atMs, List<String> steers, List<String> interruptedReplies, List<String> finishedReplies, List<ExportFileRef> files) {
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(interruptedReplies, "interruptedReplies");
        Intrinsics.checkNotNullParameter(finishedReplies, "finishedReplies");
        Intrinsics.checkNotNullParameter(files, "files");
        return new ExportTurnRecord(index, userText, outcome, status, note, unconfirmed, runId, atMs, steers, interruptedReplies, finishedReplies, files);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportTurnRecord)) {
            return false;
        }
        ExportTurnRecord exportTurnRecord = (ExportTurnRecord) other;
        return this.index == exportTurnRecord.index && Intrinsics.areEqual(this.userText, exportTurnRecord.userText) && Intrinsics.areEqual(this.outcome, exportTurnRecord.outcome) && Intrinsics.areEqual(this.status, exportTurnRecord.status) && Intrinsics.areEqual(this.note, exportTurnRecord.note) && Intrinsics.areEqual(this.unconfirmed, exportTurnRecord.unconfirmed) && Intrinsics.areEqual(this.runId, exportTurnRecord.runId) && Intrinsics.areEqual(this.atMs, exportTurnRecord.atMs) && Intrinsics.areEqual(this.steers, exportTurnRecord.steers) && Intrinsics.areEqual(this.interruptedReplies, exportTurnRecord.interruptedReplies) && Intrinsics.areEqual(this.finishedReplies, exportTurnRecord.finishedReplies) && Intrinsics.areEqual(this.files, exportTurnRecord.files);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.index) * 31) + this.userText.hashCode()) * 31) + this.outcome.hashCode()) * 31) + this.status.hashCode()) * 31;
        String str = this.note;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.unconfirmed.hashCode()) * 31;
        String str2 = this.runId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.atMs;
        return ((((((((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31) + this.steers.hashCode()) * 31) + this.interruptedReplies.hashCode()) * 31) + this.finishedReplies.hashCode()) * 31) + this.files.hashCode();
    }

    public String toString() {
        return "ExportTurnRecord(index=" + this.index + ", userText=" + this.userText + ", outcome=" + this.outcome + ", status=" + this.status + ", note=" + this.note + ", unconfirmed=" + this.unconfirmed + ", runId=" + this.runId + ", atMs=" + this.atMs + ", steers=" + this.steers + ", interruptedReplies=" + this.interruptedReplies + ", finishedReplies=" + this.finishedReplies + ", files=" + this.files + ")";
    }

    public ExportTurnRecord(int i, String userText, String outcome, String status, String str, List<String> unconfirmed, String str2, Long l, List<String> steers, List<String> interruptedReplies, List<String> finishedReplies, List<ExportFileRef> files) {
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(interruptedReplies, "interruptedReplies");
        Intrinsics.checkNotNullParameter(finishedReplies, "finishedReplies");
        Intrinsics.checkNotNullParameter(files, "files");
        this.index = i;
        this.userText = userText;
        this.outcome = outcome;
        this.status = status;
        this.note = str;
        this.unconfirmed = unconfirmed;
        this.runId = str2;
        this.atMs = l;
        this.steers = steers;
        this.interruptedReplies = interruptedReplies;
        this.finishedReplies = finishedReplies;
        this.files = files;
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

    public /* synthetic */ ExportTurnRecord(int i, String str, String str2, String str3, String str4, List list, String str5, Long l, List list2, List list3, List list4, List list5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : l, (i2 & 256) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 512) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 1024) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list5);
    }

    public final List<String> getUnconfirmed() {
        return this.unconfirmed;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final Long getAtMs() {
        return this.atMs;
    }

    public final List<String> getSteers() {
        return this.steers;
    }

    public final List<String> getInterruptedReplies() {
        return this.interruptedReplies;
    }

    public final List<String> getFinishedReplies() {
        return this.finishedReplies;
    }

    public final List<ExportFileRef> getFiles() {
        return this.files;
    }
}
