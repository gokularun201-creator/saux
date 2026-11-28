package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvalPairing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/eval/EvalPairing;", "", "<init>", "()V", "groups", "", "Lcom/wangzan101/mika/core/eval/EvalTask;", "tasks", "n", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvalPairing {
    public static final EvalPairing INSTANCE = new EvalPairing();

    private EvalPairing() {
    }

    public final List<List<EvalTask>> groups(List<EvalTask> tasks, int n) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        List mutableList = CollectionsKt.toMutableList((Collection) tasks);
        ArrayList arrayList = new ArrayList();
        while (!mutableList.isEmpty()) {
            EvalTask evalTask = (EvalTask) mutableList.remove(0);
            List listMutableListOf = CollectionsKt.mutableListOf(evalTask);
            if (!evalTask.getApps().isEmpty()) {
                Set mutableSet = CollectionsKt.toMutableSet(evalTask.getApps());
                Iterator it = mutableList.iterator();
                while (listMutableListOf.size() < n && it.hasNext()) {
                    EvalTask evalTask2 = (EvalTask) it.next();
                    if (!evalTask2.getApps().isEmpty()) {
                        List<String> apps = evalTask2.getApps();
                        if (!(apps instanceof Collection) || !apps.isEmpty()) {
                            Iterator<T> it2 = apps.iterator();
                            do {
                                if (it2.hasNext()) {
                                }
                            } while (!mutableSet.contains((String) it2.next()));
                        }
                        listMutableListOf.add(evalTask2);
                        CollectionsKt.addAll(mutableSet, evalTask2.getApps());
                        it.remove();
                        break;
                    }
                }
            }
            arrayList.add(listMutableListOf);
        }
        return arrayList;
    }
}
