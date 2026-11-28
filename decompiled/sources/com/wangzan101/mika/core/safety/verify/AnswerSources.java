package com.wangzan101.mika.core.safety.verify;

import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnswerSources.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/AnswerSources;", "", "<init>", "()V", "MAX", "", "of", "", "Lcom/wangzan101/mika/core/safety/verify/AnswerSource;", "ledger", "Lcom/wangzan101/mika/core/safety/verify/EvidenceLedger;", TaskService.EXTRA_GOAL, "", TaskService.EXTRA_ANSWER, "media", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerSources {
    public static final AnswerSources INSTANCE = new AnswerSources();
    public static final int MAX = 6;

    private AnswerSources() {
    }

    public final List<AnswerSource> of(EvidenceLedger ledger, String goal, String answer, Map<Integer, ? extends List<Integer>> media) {
        Intrinsics.checkNotNullParameter(ledger, "ledger");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(media, "media");
        List<Observation> listSupporting = ledger.supporting(goal, answer);
        if (listSupporting.isEmpty()) {
            listSupporting = CollectionsKt.listOfNotNull(CollectionsKt.lastOrNull((List) ledger.getAll()));
        }
        List<Observation> list = listSupporting;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Observation observation : list) {
            int id = observation.getId();
            String wire = observation.getKind().getWire();
            String where = observation.getWhere();
            String title = observation.getTitle();
            int step = observation.getStep();
            List<Integer> listEmptyList = media.get(Integer.valueOf(observation.getStep()));
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList.add(new AnswerSource(id, wire, where, title, step, listEmptyList, observation.getSource()));
        }
        return CollectionsKt.takeLast(arrayList, 6);
    }
}
