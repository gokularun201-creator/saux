package com.wangzan101.mika.core.export;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExportContracts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/export/AnswerOutcome;", "", "Succeeded", "Unverified", "Failed", "Cancelled", "Lcom/wangzan101/mika/core/export/AnswerOutcome$Cancelled;", "Lcom/wangzan101/mika/core/export/AnswerOutcome$Failed;", "Lcom/wangzan101/mika/core/export/AnswerOutcome$Succeeded;", "Lcom/wangzan101/mika/core/export/AnswerOutcome$Unverified;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AnswerOutcome {

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/export/AnswerOutcome$Succeeded;", "Lcom/wangzan101/mika/core/export/AnswerOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Succeeded implements AnswerOutcome {
        public static final Succeeded INSTANCE = new Succeeded();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Succeeded)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1220119091;
        }

        public String toString() {
            return "Succeeded";
        }

        private Succeeded() {
        }
    }

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/export/AnswerOutcome$Unverified;", "Lcom/wangzan101/mika/core/export/AnswerOutcome;", AppsAfterTask.KEY_NOTE, "", "unconfirmed", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getNote", "()Ljava/lang/String;", "getUnconfirmed", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unverified implements AnswerOutcome {
        private final String note;
        private final List<String> unconfirmed;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Unverified copy$default(Unverified unverified, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unverified.note;
            }
            if ((i & 2) != 0) {
                list = unverified.unconfirmed;
            }
            return unverified.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final List<String> component2() {
            return this.unconfirmed;
        }

        public final Unverified copy(String note, List<String> unconfirmed) {
            Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
            return new Unverified(note, unconfirmed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unverified)) {
                return false;
            }
            Unverified unverified = (Unverified) other;
            return Intrinsics.areEqual(this.note, unverified.note) && Intrinsics.areEqual(this.unconfirmed, unverified.unconfirmed);
        }

        public int hashCode() {
            String str = this.note;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.unconfirmed.hashCode();
        }

        public String toString() {
            return "Unverified(note=" + this.note + ", unconfirmed=" + this.unconfirmed + ")";
        }

        public Unverified(String str, List<String> unconfirmed) {
            Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
            this.note = str;
            this.unconfirmed = unconfirmed;
        }

        public final String getNote() {
            return this.note;
        }

        public final List<String> getUnconfirmed() {
            return this.unconfirmed;
        }
    }

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/export/AnswerOutcome$Failed;", "Lcom/wangzan101/mika/core/export/AnswerOutcome;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements AnswerOutcome {
        private final String reason;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.reason;
            }
            return failed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Failed copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.reason, ((Failed) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Failed(reason=" + this.reason + ")";
        }

        public Failed(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    /* JADX INFO: compiled from: ExportContracts.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/export/AnswerOutcome$Cancelled;", "Lcom/wangzan101/mika/core/export/AnswerOutcome;", ShellService.KEY_COPY_SUMMARY, "", "<init>", "(Ljava/lang/String;)V", "getSummary", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cancelled implements AnswerOutcome {
        private final String summary;

        public static /* synthetic */ Cancelled copy$default(Cancelled cancelled, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cancelled.summary;
            }
            return cancelled.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        public final Cancelled copy(String summary) {
            return new Cancelled(summary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cancelled) && Intrinsics.areEqual(this.summary, ((Cancelled) other).summary);
        }

        public int hashCode() {
            String str = this.summary;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Cancelled(summary=" + this.summary + ")";
        }

        public Cancelled(String str) {
            this.summary = str;
        }

        public final String getSummary() {
            return this.summary;
        }
    }
}
