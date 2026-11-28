package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeTriage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TriageVerdict;", "", "decision", "Lcom/wangzan101/mika/core/proactive/TriageDecision;", HelperHandoff.KEY_REASON, "", AppsAfterTask.KEY_NOTE, "Lcom/wangzan101/mika/core/proactive/TriageNote;", "<init>", "(Lcom/wangzan101/mika/core/proactive/TriageDecision;Ljava/lang/String;Lcom/wangzan101/mika/core/proactive/TriageNote;)V", "getDecision", "()Lcom/wangzan101/mika/core/proactive/TriageDecision;", "getReason", "()Ljava/lang/String;", "getNote", "()Lcom/wangzan101/mika/core/proactive/TriageNote;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TriageVerdict {
    private final TriageDecision decision;
    private final TriageNote note;
    private final String reason;

    public static /* synthetic */ TriageVerdict copy$default(TriageVerdict triageVerdict, TriageDecision triageDecision, String str, TriageNote triageNote, int i, Object obj) {
        if ((i & 1) != 0) {
            triageDecision = triageVerdict.decision;
        }
        if ((i & 2) != 0) {
            str = triageVerdict.reason;
        }
        if ((i & 4) != 0) {
            triageNote = triageVerdict.note;
        }
        return triageVerdict.copy(triageDecision, str, triageNote);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TriageDecision getDecision() {
        return this.decision;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TriageNote getNote() {
        return this.note;
    }

    public final TriageVerdict copy(TriageDecision decision, String reason, TriageNote note) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new TriageVerdict(decision, reason, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriageVerdict)) {
            return false;
        }
        TriageVerdict triageVerdict = (TriageVerdict) other;
        return this.decision == triageVerdict.decision && Intrinsics.areEqual(this.reason, triageVerdict.reason) && this.note == triageVerdict.note;
    }

    public int hashCode() {
        int iHashCode = ((this.decision.hashCode() * 31) + this.reason.hashCode()) * 31;
        TriageNote triageNote = this.note;
        return iHashCode + (triageNote == null ? 0 : triageNote.hashCode());
    }

    public String toString() {
        return "TriageVerdict(decision=" + this.decision + ", reason=" + this.reason + ", note=" + this.note + ")";
    }

    public TriageVerdict(TriageDecision decision, String reason, TriageNote triageNote) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.decision = decision;
        this.reason = reason;
        this.note = triageNote;
    }

    public /* synthetic */ TriageVerdict(TriageDecision triageDecision, String str, TriageNote triageNote, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(triageDecision, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : triageNote);
    }

    public final TriageDecision getDecision() {
        return this.decision;
    }

    public final TriageNote getNote() {
        return this.note;
    }

    public final String getReason() {
        return this.reason;
    }
}
