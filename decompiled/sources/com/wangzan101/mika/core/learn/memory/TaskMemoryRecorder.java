package com.wangzan101.mika.core.learn.memory;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.Conversation;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TaskMemoryRecorder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000fJ\u0014\u0010\u0011\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ \u0010\u0012\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0002J*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\tH\u0002J*\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\tH\u0002J(\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000fH\u0002J\u0014\u0010$\u001a\u00020\u0007*\u00020\u00072\u0006\u0010%\u001a\u00020\u001dH\u0002R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/TaskMemoryRecorder;", "", "<init>", "()V", "record", "Lcom/wangzan101/mika/core/learn/memory/TaskMemory;", TaskService.EXTRA_GOAL, "", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", MainScreenWatch.KEY_NOW, "", "id", "label", "Lkotlin/Function1;", "appLabel", "outcome", "conclusion", "text", "", "apps", "acts", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "sites", "where", "target", "SITE_PREFIX", "GOAL_MAX", "", "CONCLUSION_MAX", "LABEL_MAX", "DETAIL_MAX", "STEP_MAX", "APP_MAX", "SITE_MAX", "clip", "max", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskMemoryRecorder {
    private static final int APP_MAX = 8;
    private static final int CONCLUSION_MAX = 200;
    private static final int DETAIL_MAX = 800;
    private static final int GOAL_MAX = 120;
    public static final TaskMemoryRecorder INSTANCE = new TaskMemoryRecorder();
    private static final int LABEL_MAX = 200;
    private static final int SITE_MAX = 8;
    private static final String SITE_PREFIX = "网站 ";
    private static final int STEP_MAX = 60;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String record$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String record$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    private TaskMemoryRecorder() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007d A[RETURN] */
    public final TaskMemory record(String goal, List<? extends RunEvent> events, long now, String id, Function1<? super String, String> label, Function1<? super String, String> appLabel) {
        Function1<? super String, String> label2 = label;
        Function1<? super String, String> appLabel2 = appLabel;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label2, "label");
        Intrinsics.checkNotNullParameter(appLabel2, "appLabel");
        List<? extends RunEvent> list = events;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof RunEvent.Activity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!Intrinsics.areEqual(((RunEvent.Activity) it.next()).getKind(), "observe")) {
                    }
                } else if (arrayList2.size() < 2) {
                    return null;
                }
            }
        } else if (arrayList2.size() < 2) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof RunEvent.Observed) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList4) {
            RunEvent.Observed observed = (RunEvent.Observed) obj3;
            if (Intrinsics.areEqual(observed.getKind(), ObsKind.Read.getWire()) && !StringsKt.isBlank(observed.getText())) {
                arrayList5.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj4 : arrayList5) {
            Integer numValueOf = Integer.valueOf(((RunEvent.Observed) obj4).getStep());
            Object obj5 = linkedHashMap.get(numValueOf);
            if (obj5 == null) {
                obj5 = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj5);
            }
            ((List) obj5).add(obj4);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), CollectionsKt.joinToString$default((List) entry.getValue(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.memory.TaskMemoryRecorder$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj6) {
                    return TaskMemoryRecorder.record$lambda$6$lambda$5((RunEvent.Observed) obj6);
                }
            }, 30, null));
        }
        ArrayList arrayList6 = new ArrayList();
        String str = null;
        for (RunEvent.Activity activity : CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.core.learn.memory.TaskMemoryRecorder$record$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((RunEvent.Activity) t).getStep()), Integer.valueOf(((RunEvent.Activity) t2).getStep()));
            }
        })) {
            String[] strArr = new String[3];
            strArr[0] = label2.invoke(activity.getLabel());
            strArr[1] = where(activity.getTarget(), appLabel2);
            String title = activity.getTitle();
            if (title == null || StringsKt.isBlank(title)) {
                title = null;
            }
            strArr[2] = title;
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
            String[] strArr2 = new String[2];
            strArr2[0] = (!activity.getOutward() || activity.getFailed()) ? null : "对外发出";
            strArr2[1] = activity.getFailed() ? "没成功" : null;
            List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr2);
            String str2 = "第 " + activity.getStep() + " 步 " + strJoinToString$default + (listListOfNotNull.isEmpty() ? "" : "(" + CollectionsKt.joinToString$default(listListOfNotNull, "、", null, null, 0, null, null, 62, null) + ")");
            if (!Intrinsics.areEqual(activity.getKind(), "observe") || !Intrinsics.areEqual(str2, str)) {
                str = Intrinsics.areEqual(activity.getKind(), "observe") ? str2 : null;
                ArrayList arrayList7 = arrayList6;
                long atMs = activity.getAtMs();
                String strClip = clip(str2, 200);
                String str3 = (String) linkedHashMap2.get(Integer.valueOf(activity.getStep()));
                if (str3 == null) {
                    str3 = "";
                }
                arrayList7.add(new TaskMemoryStep(atMs, strClip, clip(str3, 800)));
            }
            label2 = label;
            appLabel2 = appLabel;
        }
        if (arrayList6.isEmpty()) {
            return null;
        }
        return new TaskMemory(id, clip(goal, 120), clip(conclusion$default(this, events, false, 2, null), 200), apps(events, arrayList2), sites(events, arrayList2), now, CollectionsKt.take(arrayList6, 60));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence record$lambda$6$lambda$5(RunEvent.Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final String outcome(List<? extends RunEvent> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        return conclusion(events, false);
    }

    static /* synthetic */ String conclusion$default(TaskMemoryRecorder taskMemoryRecorder, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return taskMemoryRecorder.conclusion(list, z);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    private final String conclusion(List<? extends RunEvent> events, boolean text) {
        String str;
        String answerOrReason;
        String str2;
        List<? extends RunEvent> list = events;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof RunEvent.OutcomeJudged) {
                arrayList.add(obj);
            }
        }
        RunEvent.OutcomeJudged outcomeJudged = (RunEvent.OutcomeJudged) CollectionsKt.lastOrNull((List) arrayList);
        if (outcomeJudged != null) {
            String outcome = outcomeJudged.getOutcome();
            int iHashCode = outcome.hashCode();
            if (iHashCode != -1052414627) {
                if (iHashCode != -792934015) {
                    if (iHashCode == 3089282 && outcome.equals("done")) {
                        str2 = "办成";
                    } else {
                        str2 = "";
                    }
                } else if (outcome.equals("partial")) {
                    str2 = "只办成一部分";
                } else {
                    str2 = "";
                }
            } else if (outcome.equals("not_possible")) {
                str2 = "没办成";
            } else {
                str2 = "";
            }
            String[] strArr = new String[2];
            strArr[0] = str2;
            answerOrReason = text ? outcomeJudged.getReason() : null;
            strArr[1] = answerOrReason != null ? answerOrReason : "";
            List listListOf = CollectionsKt.listOf((Object[]) strArr);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listListOf) {
                if (!StringsKt.isBlank((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            return CollectionsKt.joinToString$default(arrayList2, "：", null, null, 0, null, null, 62, null);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof RunEvent.TaskEnded) {
                arrayList3.add(obj3);
            }
        }
        RunEvent.TaskEnded taskEnded = (RunEvent.TaskEnded) CollectionsKt.lastOrNull((List) arrayList3);
        if (taskEnded == null) {
            return "";
        }
        switch (taskEnded.getOutcome()) {
            case "failed":
                str = "失败";
                break;
            case "unverified":
                str = "完成(未核实)";
                break;
            case "error":
                str = "出错";
                break;
            case "cancelled":
                str = Conversation.CANCELLED_OUTCOME;
                break;
            case "succeeded":
                str = "完成";
                break;
            default:
                str = "";
                break;
        }
        String[] strArr2 = new String[2];
        strArr2[0] = str;
        answerOrReason = text ? taskEnded.getAnswerOrReason() : null;
        strArr2[1] = answerOrReason != null ? answerOrReason : "";
        List listListOf2 = CollectionsKt.listOf((Object[]) strArr2);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : listListOf2) {
            if (!StringsKt.isBlank((String) obj4)) {
                arrayList4.add(obj4);
            }
        }
        return CollectionsKt.joinToString$default(arrayList4, "：", null, null, 0, null, null, 62, null);
    }

    private final List<String> apps(List<? extends RunEvent> events, List<RunEvent.Activity> acts) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = acts.iterator();
        while (it.hasNext()) {
            String target = ((RunEvent.Activity) it.next()).getTarget();
            if (target != null) {
                arrayList.add(target);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (ToolsKt.getPACKAGE_NAME_RE().matches((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : events) {
            if (obj2 instanceof RunEvent.Observed) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            Place place = ((RunEvent.Observed) it2.next()).getPlace();
            String name = null;
            if (place != null) {
                if (place.getKind() != PlaceKind.App) {
                    place = null;
                }
                if (place != null) {
                    name = place.getName();
                }
            }
            if (name != null) {
                arrayList5.add(name);
            }
        }
        return CollectionsKt.take(CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList5)), 8);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
    private final List<String> sites(List<? extends RunEvent> events, List<RunEvent.Activity> acts) {
        String name;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = acts.iterator();
        while (it.hasNext()) {
            String target = ((RunEvent.Activity) it.next()).getTarget();
            if (target != null) {
                arrayList.add(target);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (StringsKt.startsWith$default((String) obj, "网站 ", false, 2, (Object) null)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(StringsKt.trim((CharSequence) StringsKt.removePrefix((String) it2.next(), (CharSequence) "网站 ")).toString());
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : events) {
            if (obj2 instanceof RunEvent.Observed) {
                arrayList6.add(obj2);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it3 = arrayList6.iterator();
        while (it3.hasNext()) {
            Place place = ((RunEvent.Observed) it3.next()).getPlace();
            if (place == null) {
                name = null;
            } else {
                if (place.getKind() != PlaceKind.Site) {
                    place = null;
                }
                if (place != null) {
                    name = place.getName();
                } else {
                    name = null;
                }
            }
            if (name != null) {
                arrayList7.add(name);
            }
        }
        return CollectionsKt.take(CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList5, (Iterable) arrayList7)), 8);
    }

    private final String where(String target, Function1<? super String, String> appLabel) {
        if (target == null) {
            return null;
        }
        String str = target;
        if (StringsKt.isBlank(str)) {
            target = null;
        } else if (StringsKt.startsWith$default(target, "网站 ", false, 2, (Object) null)) {
            target = StringsKt.trim((CharSequence) StringsKt.removePrefix(target, (CharSequence) "网站 ")).toString();
        } else if (ToolsKt.getPACKAGE_NAME_RE().matches(str)) {
            target = appLabel.invoke(target);
        }
        return target;
    }

    private final String clip(String str, int i) {
        if (str.length() <= i) {
            return str;
        }
        return StringsKt.take(str, i) + "…";
    }
}
