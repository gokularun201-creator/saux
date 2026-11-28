package com.wangzan101.mika.core.learn.knowledge;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppKnowledgeLearning.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeTrial;", "", "<init>", "()V", "LESSON_BAD_STREAK", "", HelperHandoff.KEY_NEXT, "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraft;", "d", "good", "", "inUse", "rows", "", "appName", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppKnowledgeTrial {
    public static final AppKnowledgeTrial INSTANCE = new AppKnowledgeTrial();
    public static final int LESSON_BAD_STREAK = 2;

    private AppKnowledgeTrial() {
    }

    public final AppKnowledgeDraft next(AppKnowledgeDraft d, boolean good) {
        AppKnowledgeStage appKnowledgeStage;
        Intrinsics.checkNotNullParameter(d, "d");
        List listPlus = CollectionsKt.plus((Collection<? extends Boolean>) d.getTrialOutcomes(), Boolean.valueOf(good));
        if (good) {
            appKnowledgeStage = AppKnowledgeStage.Verified;
        } else if (!d.getLesson()) {
            appKnowledgeStage = AppKnowledgeStage.Archived;
        } else if (listPlus.size() < 2) {
            appKnowledgeStage = AppKnowledgeStage.Trial;
        } else {
            List listTakeLast = CollectionsKt.takeLast(listPlus, 2);
            if (!(listTakeLast instanceof Collection) || !listTakeLast.isEmpty()) {
                Iterator it = listTakeLast.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Boolean) it.next()).booleanValue()) {
                            appKnowledgeStage = AppKnowledgeStage.Trial;
                        }
                    }
                }
            }
            appKnowledgeStage = AppKnowledgeStage.Archived;
        }
        return d.copy((1887 & 1) != 0 ? d.id : null, (1887 & 2) != 0 ? d.appName : null, (1887 & 4) != 0 ? d.packageName : null, (1887 & 8) != 0 ? d.markdown : null, (1887 & 16) != 0 ? d.sourceRun : null, (1887 & 32) != 0 ? d.stage : appKnowledgeStage, (1887 & 64) != 0 ? d.createdAt : 0L, (1887 & 128) != 0 ? d.trialOutcomes : listPlus, (1887 & 256) != 0 ? d.lesson : false, (1887 & 512) != 0 ? d.revises : null, (1887 & 1024) != 0 ? d.display : null);
    }

    public final AppKnowledgeDraft inUse(List<AppKnowledgeDraft> rows, String appName) {
        Object next;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(appName, "appName");
        ArrayList arrayList = new ArrayList();
        for (Object obj : rows) {
            if (Intrinsics.areEqual(((AppKnowledgeDraft) obj).getAppName(), appName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((AppKnowledgeDraft) obj2).getStage() == AppKnowledgeStage.Trial) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            String revises = ((AppKnowledgeDraft) it.next()).getRevises();
            if (revises != null) {
                arrayList4.add(revises);
            }
        }
        Set set = CollectionsKt.toSet(arrayList4);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            AppKnowledgeDraft appKnowledgeDraft = (AppKnowledgeDraft) next;
            if (appKnowledgeDraft.getStage() == AppKnowledgeStage.Trial || appKnowledgeDraft.getStage() == AppKnowledgeStage.Verified) {
                if (!set.contains(appKnowledgeDraft.getId())) {
                    return (AppKnowledgeDraft) next;
                }
            }
        }
        next = null;
        return (AppKnowledgeDraft) next;
    }
}
