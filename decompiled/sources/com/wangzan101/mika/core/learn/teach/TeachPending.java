package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachPending.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachPending;", "", "<init>", "()V", "find", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "drafts", "", "traceId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachPending {
    public static final TeachPending INSTANCE = new TeachPending();

    private TeachPending() {
    }

    public final Pair<String, PersonalSkill> find(Map<String, PersonalSkill> drafts, String traceId) {
        Object next;
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        String str = TeachSkill.PREFIX + traceId;
        Iterator<T> it = drafts.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((PersonalSkill) ((Map.Entry) next).getValue()).getLearnedFrom(), str));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return new Pair<>(entry.getKey(), entry.getValue());
        }
        return null;
    }
}
