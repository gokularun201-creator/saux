package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachRecovery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachRecovery;", "", "<init>", "()V", "afterLoad", "Lcom/wangzan101/mika/core/learn/teach/TeachSession;", "session", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachRecovery {
    public static final TeachRecovery INSTANCE = new TeachRecovery();

    private TeachRecovery() {
    }

    public final TeachSession afterLoad(TeachSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.getPhase() == TeachPhase.Recording || session.getPhase() == TeachPhase.Paused) {
            return session.copy((507 & 1) != 0 ? session.id : null, (507 & 2) != 0 ? session.goal : null, (507 & 4) != 0 ? session.phase : TeachPhase.Interrupted, (507 & 8) != 0 ? session.steps : null, (507 & 16) != 0 ? session.truncated : false, (507 & 32) != 0 ? session.draftId : null, (507 & 64) != 0 ? session.updatedAt : 0L, (507 & 128) != 0 ? session.acceptedName : null, (507 & 256) != 0 ? session.byModel : null);
        }
        return (session.getPhase() == TeachPhase.Reviewing && session.getDraftId() == null) ? session.copy((507 & 1) != 0 ? session.id : null, (507 & 2) != 0 ? session.goal : null, (507 & 4) != 0 ? session.phase : TeachPhase.Drafting, (507 & 8) != 0 ? session.steps : null, (507 & 16) != 0 ? session.truncated : false, (507 & 32) != 0 ? session.draftId : null, (507 & 64) != 0 ? session.updatedAt : 0L, (507 & 128) != 0 ? session.acceptedName : null, (507 & 256) != 0 ? session.byModel : null) : session;
    }
}
