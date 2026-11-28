package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeEntry;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskStages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\r2\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000f0\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H\u0002\u001a*\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\u0006\u0010\u0014\u001a\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\rH\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"actionLabels", "", "", "commonApps", "", "Lcom/wangzan101/mika/core/agent/App;", "ambiguousOrder", "Lkotlin/text/Regex;", "appPrefix", "listSeparator", "clauseBoundary", "choiceQuestion", "stageAppNames", "", "installed", "Lkotlin/Pair;", "known", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "orderedApps", "Lcom/wangzan101/mika/core/agent/Stage;", "words", "names", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskStagesKt {
    private static final Set<String> actionLabels = SetsKt.setOf((Object[]) new String[]{"查票", "订票", "退票", "改签", "查址", "选店", "攻略", "比价", "搜索", "筛选", "核对", "整理", "汇总", "预订", "记录", "规划", "查询", "对比", "Tickets", "Book", "Refund", "Find", "Check", "Compare", "Save", "Plan", "Summarize"});
    private static final List<App> commonApps = CollectionsKt.listOf((Object[]) new App[]{new App("com.autonavi.minimap", "高德地图", "高德", CollectionsKt.listOf("高德")), new App("com.dianping.v1", "大众点评", "点评", CollectionsKt.listOf("点评")), new App("com.xingin.xhs", "小红书", "小红书", null, 8, null), new App("ctrip.android.view", "携程旅行", "携程", CollectionsKt.listOf("携程")), new App("com.MobileTicket", "铁路12306", "12306", CollectionsKt.listOf("12306"))});
    private static final Regex ambiguousOrder = new Regex("或者|或是|还是|如果|任选其一|任选|任意顺序|不用|不要|别去|之前|以前|\\bor\\b|\\bbefore\\b|或(?=用|去|在|打开)", RegexOption.IGNORE_CASE);
    private static final Regex appPrefix = new Regex("(?:按|依次|顺序[是为：:]?|在|用|打开|到|上|切到|切换到|进入|回到|去|先|然后|接着|最后|再|\\b(?:in|on|open|then|use)\\s+)\\s*$", RegexOption.IGNORE_CASE);
    private static final Regex listSeparator = new Regex("\\s*(?:→|->|、|，|,|再|然后|接着)\\s*");
    private static final Regex clauseBoundary = new Regex("[,，;；。!！:：→]\\s*$");
    private static final Regex choiceQuestion = new Regex("^\\s*(?:里|中|里面)?\\s*(?:哪个|哪一个|选一个|二选一|三选一)");

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, App> stageAppNames(List<Pair<String, String>> list, List<KnowledgeEntry> list2) {
        List<Pair<String, String>> list3 = list;
        Map map = MapsKt.toMap(list3);
        List<App> list4 = commonApps;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.component1();
            String str2 = (String) pair.component2();
            arrayList.add(new App(str, str2, str2, null, 8, null));
        }
        List listPlus = CollectionsKt.plus((Collection) list4, (Iterable) arrayList);
        List<KnowledgeEntry> list5 = list2;
        ArrayList arrayList2 = new ArrayList();
        for (KnowledgeEntry knowledgeEntry : list5) {
            List<String> packages = knowledgeEntry.getPackages();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
            Iterator<T> it2 = packages.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new App((String) it2.next(), knowledgeEntry.getDisplay(), knowledgeEntry.getDisplay(), null, 8, null));
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        List listPlus2 = CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashSet hashSet = new HashSet();
        ArrayList<App> arrayList4 = new ArrayList();
        for (Object obj : listPlus2) {
            if (hashSet.add(((App) obj).getPkg())) {
                arrayList4.add(obj);
            }
        }
        for (App app : arrayList4) {
            ArrayList<KnowledgeEntry> arrayList5 = new ArrayList();
            for (Object obj2 : list5) {
                if (((KnowledgeEntry) obj2).getPackages().contains(app.getPkg())) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            for (KnowledgeEntry knowledgeEntry2 : arrayList5) {
                List listPlus3 = CollectionsKt.plus((Collection<? extends String>) knowledgeEntry2.getAliases(), knowledgeEntry2.getDisplay());
                ArrayList arrayList7 = new ArrayList();
                for (Object obj3 : listPlus3) {
                    String str3 = knowledgeEntry2.getPackageAliases().get((String) obj3);
                    if (str3 == null) {
                        str3 = (String) CollectionsKt.first((List) knowledgeEntry2.getPackages());
                    }
                    if (Intrinsics.areEqual(str3, app.getPkg())) {
                        arrayList7.add(obj3);
                    }
                }
                CollectionsKt.addAll(arrayList6, arrayList7);
            }
            ArrayList arrayList8 = arrayList6;
            List listPlus4 = CollectionsKt.plus((Collection<? extends String>) app.getAliases(), app.getName());
            String str4 = (String) map.get(app.getPkg());
            if (str4 == null) {
                str4 = "";
            }
            for (String str5 : CollectionsKt.plus((Collection) CollectionsKt.plus((Collection<? extends String>) listPlus4, str4), (Iterable) arrayList8)) {
                if (str5.length() >= 2) {
                    String lowerCase = str5.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    linkedHashMap.putIfAbsent(lowerCase, app);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:83:0x0230 A[PHI: r12
  0x0230: PHI (r12v22 java.lang.String) = (r12v17 java.lang.String), (r12v18 java.lang.String) binds: [B:82:0x022e, B:85:0x023b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x026c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0288  */
    public static final List<Stage> orderedApps(String str, Map<String, App> map) {
        boolean z;
        String label;
        String name;
        IntRange range;
        String str2 = str;
        if (StringsKt.isBlank(str2) || ambiguousOrder.containsMatchIn(str2)) {
            return CollectionsKt.emptyList();
        }
        Set<String> setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (StringsKt.contains((CharSequence) str2, (CharSequence) obj, true)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        int i = 0;
        List<MatchResult> list = SequencesKt.toList(Regex.findAll$default(new Regex(CollectionsKt.joinToString$default(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.wangzan101.mika.core.agent.TaskStagesKt$orderedApps$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((String) t2).length()), Integer.valueOf(((String) t).length()));
            }
        }), "|", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.TaskStagesKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TaskStagesKt.orderedApps$lambda$9((String) obj2);
            }
        }, 30, null), RegexOption.IGNORE_CASE), str2, 0, 2, null));
        if (list.size() >= 2) {
            Regex regex = choiceQuestion;
            String strSubstring = str.substring(((MatchResult) CollectionsKt.last(list)).getRange().getLast() + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!regex.containsMatchIn(strSubstring)) {
                List<String> listSplit = new Regex("\\s+").split(StringsKt.trim((CharSequence) str2).toString(), 0);
                if (!(listSplit instanceof Collection) || !listSplit.isEmpty()) {
                    Iterator<T> it = listSplit.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (!map.containsKey(lowerCase)) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = true;
                    break;
                }
                ArrayList<MatchResult> arrayList3 = new ArrayList();
                int i2 = 0;
                for (MatchResult matchResult : list) {
                    int i3 = i2 + 1;
                    String strSubstring2 = str.substring(i2 == 0 ? i : ((MatchResult) list.get(i2 - 1)).getRange().getLast() + 1, matchResult.getRange().getFirst());
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    if (i2 > 0 && Intrinsics.areEqual(StringsKt.trim((CharSequence) strSubstring2).toString(), "或")) {
                        return CollectionsKt.emptyList();
                    }
                    String str3 = strSubstring2;
                    boolean zAreEqual = listSeparator.matches(str3) ? Intrinsics.areEqual(CollectionsKt.lastOrNull((List) arrayList3), CollectionsKt.getOrNull(list, i2 - 1)) : clauseBoundary.containsMatchIn(str3);
                    if (z || ((i2 == 0 && StringsKt.isBlank(str3)) || appPrefix.containsMatchIn(str3) || zAreEqual)) {
                        arrayList3.add(matchResult);
                    }
                    i2 = i3;
                    i = 0;
                }
                ArrayList arrayList4 = new ArrayList();
                int i4 = 0;
                for (MatchResult matchResult2 : arrayList3) {
                    i4++;
                    String lowerCase2 = matchResult2.getValue().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    App app = (App) MapsKt.getValue(map, lowerCase2);
                    Stage stage = (Stage) CollectionsKt.lastOrNull((List) arrayList4);
                    if (!Intrinsics.areEqual(stage != null ? stage.getPkg() : null, app.getPkg())) {
                        int last = matchResult2.getRange().getLast() + 1;
                        MatchResult matchResult3 = (MatchResult) CollectionsKt.getOrNull(arrayList3, i4);
                        String strSubstring3 = str.substring(last, (matchResult3 == null || (range = matchResult3.getRange()) == null) ? str.length() : range.getFirst());
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        if (Intrinsics.areEqual(app.getPkg(), "com.MobileTicket")) {
                            String str4 = strSubstring3;
                            if (new Regex("(退票|改签)(规则|政策|手续费)").containsMatchIn(str4)) {
                                label = "查询";
                            } else {
                                String str5 = "退票";
                                if (StringsKt.contains$default((CharSequence) str4, (CharSequence) "退票", false, 2, (Object) null)) {
                                    label = str5;
                                } else {
                                    str5 = "改签";
                                    if (StringsKt.contains$default((CharSequence) str4, (CharSequence) "改签", false, 2, (Object) null)) {
                                        label = str5;
                                    } else if (new Regex("买票|订票|购票").containsMatchIn(str4)) {
                                        label = "订票";
                                    } else {
                                        label = new Regex("余票|查票|查车票|查火车票|查[^，,。；;]{0,16}(?:票|车次)").containsMatchIn(str4) ? "查票" : app.getLabel();
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(label, app.getLabel())) {
                                name = app.getName();
                            } else {
                                name = app.getName() + " · " + label;
                            }
                            arrayList4.add(new Stage(label, name, app.getPkg()));
                        } else {
                            label = app.getLabel();
                        }
                        if (Intrinsics.areEqual(label, app.getLabel())) {
                            name = app.getName() + " · " + label;
                        } else {
                            name = app.getName();
                        }
                        arrayList4.add(new Stage(label, name, app.getPkg()));
                    }
                }
                ArrayList arrayList5 = arrayList4.size() >= 2 ? arrayList4 : null;
                return arrayList5 == null ? CollectionsKt.emptyList() : arrayList5;
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence orderedApps$lambda$9(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = name;
        String str2 = "";
        String str3 = (StringsKt.first(str) >= 128 || !Character.isLetterOrDigit(StringsKt.first(str))) ? "" : "(?<![A-Za-z0-9])";
        if (StringsKt.last(str) < 128 && Character.isLetterOrDigit(StringsKt.last(str))) {
            str2 = "(?![A-Za-z0-9])";
        }
        return str3 + Regex.INSTANCE.escape(name) + str2;
    }
}
