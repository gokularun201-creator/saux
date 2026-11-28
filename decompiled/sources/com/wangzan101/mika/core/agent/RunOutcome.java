package com.wangzan101.mika.core.agent;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutcomeJudge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/agent/RunOutcome;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "Done", "Partial", "NotPossible", "Unknown", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RunOutcome {
    Done("done"),
    Partial("partial"),
    NotPossible("not_possible"),
    Unknown(EnvironmentCompat.MEDIA_UNKNOWN);

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<RunOutcome> getEntries() {
        return $ENTRIES;
    }

    RunOutcome(String str) {
        this.wire = str;
    }

    public final String getWire() {
        return this.wire;
    }

    /* JADX INFO: compiled from: OutcomeJudge.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/agent/RunOutcome$Companion;", "", "<init>", "()V", "ofWire", "Lcom/wangzan101/mika/core/agent/RunOutcome;", "s", "", "recorded", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RunOutcome ofWire(String s) {
            RunOutcome next;
            Iterator<RunOutcome> it = RunOutcome.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getWire(), s)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final RunOutcome recorded(List<? extends RunEvent> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            ArrayList arrayList = new ArrayList();
            for (Object obj : events) {
                if (obj instanceof RunEvent.OutcomeJudged) {
                    arrayList.add(obj);
                }
            }
            RunEvent.OutcomeJudged outcomeJudged = (RunEvent.OutcomeJudged) CollectionsKt.lastOrNull((List) arrayList);
            if (outcomeJudged == null) {
                return null;
            }
            RunOutcome runOutcomeOfWire = RunOutcome.INSTANCE.ofWire(outcomeJudged.getOutcome());
            return runOutcomeOfWire == null ? RunOutcome.Unknown : runOutcomeOfWire;
        }
    }
}
