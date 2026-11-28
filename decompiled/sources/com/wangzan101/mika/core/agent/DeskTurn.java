package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskTurn.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/agent/DeskTurn;", "", "<init>", "()V", "STATUS", "", "REPORT_STATUS", "RUN_PREFIX", "isDesk", "", "t", "Lcom/wangzan101/mika/core/agent/Turn;", "failure", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskTurn {
    public static final DeskTurn INSTANCE = new DeskTurn();
    public static final String REPORT_STATUS = "desk_report";
    public static final String RUN_PREFIX = "desk:";
    public static final String STATUS = "desk";

    private DeskTurn() {
    }

    public final boolean isDesk(Turn t) {
        Intrinsics.checkNotNullParameter(t, "t");
        return Intrinsics.areEqual(t.getStatus(), STATUS) || Intrinsics.areEqual(t.getStatus(), "desk_report");
    }

    public final String failure(Turn t) {
        Intrinsics.checkNotNullParameter(t, "t");
        String note = t.getNote();
        if (note == null || !Intrinsics.areEqual(t.getStatus(), STATUS)) {
            return null;
        }
        return note;
    }
}
