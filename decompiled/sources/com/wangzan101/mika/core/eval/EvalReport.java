package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunStats;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: EvalReport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u00019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0095\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n0\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t¢\u0006\u0002\u0010\u0016J.\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tH\u0002J \u0010\u001c\u001a\u00020\u00052\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\tJ\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0012H\u0002J\"\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\tJV\u0010%\u001a\u00020\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140'2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\tJ\u0010\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0014H\u0002J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020-H\u0002J\u001b\u0010.\u001a\u00020-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\tH\u0000¢\u0006\u0002\b0J\u001b\u00101\u001a\u00020-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\tH\u0000¢\u0006\u0002\b2J\u0018\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0014H\u0002J\u0018\u00106\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0012H\u0002J\u0010\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020-H\u0002R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/wangzan101/mika/core/eval/EvalReport;", "", "<init>", "()V", "markdown", "", "run", ProviderStore.USE_MODEL, "scores", "", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/eval/TaskScore;", "Lcom/wangzan101/mika/core/eval/Observed;", "skipped", "prices", "Lcom/wangzan101/mika/core/eval/Prices;", "flags", "totalWallMs", "", "parallel", "", "originals", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/eval/Prices;Ljava/lang/String;Ljava/lang/Long;ILjava/util/List;)Ljava/lang/String;", "metricsSection", "", "sb", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "metricsJson", "METRICS_JSON", "Lkotlinx/serialization/json/Json;", "secs", "ms", "gate", "Lcom/wangzan101/mika/core/eval/EvalReport$Gate;", "baseline", "treated", "compare", "skillUse", "", "baselineObserved", "treatedObserved", "signed", "d", "signedNum", "", "median", "xs", "median$core", "p90", "p90$core", "ratio", "a", "b", "percent", "num", "x", "Gate", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvalReport {
    public static final EvalReport INSTANCE = new EvalReport();
    private static final Json METRICS_JSON = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return EvalReport.METRICS_JSON$lambda$51((JsonBuilder) obj);
        }
    }, 1, null);

    private EvalReport() {
    }

    /* JADX WARN: Code duplicated, block: B:234:0x0a81  */
    public final String markdown(String run, String model, List<Pair<TaskScore, Observed>> scores, List<Pair<String, String>> skipped, Prices prices, String flags, Long totalWallMs, int parallel, List<Pair<TaskScore, Observed>> originals) {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        int i6;
        int i7;
        char c2;
        char c3;
        String str;
        String str2;
        String str3;
        char c4;
        char c5;
        String str4;
        String strName;
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scores, "scores");
        Intrinsics.checkNotNullParameter(skipped, "skipped");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(originals, "originals");
        int size = scores.size();
        List<Pair<TaskScore, Observed>> list = scores;
        boolean z = list instanceof Collection;
        if (z && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((TaskScore) ((Pair) it.next()).getFirst()).getPassed() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (z && list.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it2 = list.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(Scoring.INSTANCE.recorded((Observed) ((Pair) it2.next()).getSecond()).getOutcome(), "succeeded") && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (z && list.isEmpty()) {
            i3 = 0;
        } else {
            Iterator<T> it3 = list.iterator();
            i3 = 0;
            while (it3.hasNext()) {
                if (((TaskScore) ((Pair) it3.next()).getFirst()).getFalseSuccess() && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (z && list.isEmpty()) {
            i4 = 0;
        } else {
            Iterator<T> it4 = list.iterator();
            i4 = 0;
            while (it4.hasNext()) {
                if (((TaskScore) ((Pair) it4.next()).getFirst()).getUnverified() && (i4 = i4 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList.add(Double.valueOf(((Observed) ((Pair) it5.next()).getSecond()).getSteps()));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it6 = list.iterator();
        while (it6.hasNext()) {
            arrayList3.add(Double.valueOf(((Observed) ((Pair) it6.next()).getSecond()).getWallMs() / 1000.0d));
            z = z;
            arrayList2 = arrayList2;
        }
        boolean z2 = z;
        ArrayList arrayList4 = arrayList2;
        ArrayList arrayList5 = arrayList3;
        Iterator<T> it7 = list.iterator();
        long inputTokens = 0;
        while (it7.hasNext()) {
            inputTokens += ((Observed) ((Pair) it7.next()).getSecond()).getInputTokens();
        }
        Iterator<T> it8 = list.iterator();
        long j = inputTokens;
        long outputTokens = 0;
        while (it8.hasNext()) {
            outputTokens += ((Observed) ((Pair) it8.next()).getSecond()).getOutputTokens();
        }
        Iterator<T> it9 = list.iterator();
        long j2 = outputTokens;
        long cachedTokens = 0;
        while (it9.hasNext()) {
            cachedTokens += ((Observed) ((Pair) it9.next()).getSecond()).getCachedTokens();
        }
        long j3 = cachedTokens;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it10 = list.iterator();
        while (it10.hasNext()) {
            arrayList6.add(Double.valueOf(((Observed) ((Pair) it10.next()).getSecond()).getModelCalls()));
        }
        ArrayList arrayList7 = arrayList6;
        Iterator<T> it11 = list.iterator();
        long wallMs = 0;
        while (it11.hasNext()) {
            wallMs += ((Observed) ((Pair) it11.next()).getSecond()).getWallMs();
        }
        StringBuilder sb = new StringBuilder();
        long j4 = wallMs;
        sb.append("# 评测汇总 " + run).append("\n\n");
        sb.append("模型:" + model + ";开关:" + flags + ";实跑 " + size + " 题,跳过 " + skipped.size() + " 题" + (parallel > 1 ? ";并行 " + parallel + " 题。" : "。")).append("\n\n## 指标\n\n| 指标 | 值 |\n|---|---|\n");
        sb.append("| 办成率 | " + ratio(i, size) + " |").append('\n');
        if (totalWallMs != null) {
            c = '\n';
            sb.append("| 总墙钟时间(秒) | " + num(totalWallMs.longValue() / 1000.0d) + " |").append('\n');
        } else {
            c = '\n';
        }
        sb.append("| 假成功率(占报成功) | " + ratio(i3, i2) + " |").append(c);
        sb.append("| 假成功率(占全部) | " + ratio(i3, size) + " |").append(c);
        sb.append("| 未核实成功 | " + i4 + " |").append(c);
        if (z2 && list.isEmpty()) {
            i5 = 0;
        } else {
            Iterator<T> it12 = list.iterator();
            i5 = 0;
            while (it12.hasNext()) {
                if (((TaskScore) ((Pair) it12.next()).getFirst()).getFailureClass() == FailureClass.unverified_wrong && (i5 = i5 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        sb.append("| 未核实且没过 | " + i5 + " |").append('\n');
        ArrayList arrayList8 = new ArrayList();
        Iterator<T> it13 = list.iterator();
        while (it13.hasNext()) {
            String handedOver = ((TaskScore) ((Pair) it13.next()).getFirst()).getHandedOver();
            if (handedOver != null) {
                arrayList8.add(handedOver);
            }
        }
        final ArrayList arrayList9 = arrayList8;
        for (Map.Entry entry : MapsKt.toSortedMap(GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.wangzan101.mika.core.eval.EvalReport$markdown$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return arrayList9.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                return element;
            }
        })).entrySet()) {
            sb.append("| 交给用户:" + ((String) entry.getKey()) + "(不算办成) | " + ((Integer) entry.getValue()) + " |").append('\n');
        }
        sb.append("| 步数中位数 | " + num(median$core(arrayList4)) + " |").append('\n');
        sb.append("| 步数 P90 | " + num(p90$core(arrayList4)) + " |").append('\n');
        sb.append("| 耗时中位数(秒) | " + num(median$core(arrayList5)) + " |").append('\n');
        sb.append("| 耗时 P90(秒) | " + num(p90$core(arrayList5)) + " |").append('\n');
        sb.append("| 模型调用次数中位数 | " + num(median$core(arrayList7)) + " |").append('\n');
        sb.append("| 模型调用次数 P90 | " + num(p90$core(arrayList7)) + " |").append('\n');
        Iterator<T> it14 = list.iterator();
        long modelMs = 0;
        while (it14.hasNext()) {
            modelMs += ((Observed) ((Pair) it14.next()).getSecond()).getModelMs();
        }
        sb.append("| 模型等待占比 | " + percent(modelMs, j4) + " |").append('\n');
        Iterator<T> it15 = list.iterator();
        long toolMs = 0;
        while (it15.hasNext()) {
            toolMs += ((Observed) ((Pair) it15.next()).getSecond()).getToolMs();
        }
        sb.append("| 工具执行占比 | " + percent(toolMs, j4) + " |").append('\n');
        Iterator<T> it16 = list.iterator();
        long waitMs = 0;
        while (it16.hasNext()) {
            waitMs += ((Observed) ((Pair) it16.next()).getSecond()).getWaitMs();
        }
        sb.append("| 其中等界面占比 | " + (waitMs == 0 ? "(暂无数据)" : percent(waitMs, j4)) + " |").append('\n');
        Iterator<T> it17 = list.iterator();
        long modelMs2 = 0;
        while (it17.hasNext()) {
            modelMs2 += ((Observed) ((Pair) it17.next()).getSecond()).getModelMs();
        }
        long j5 = j4 - modelMs2;
        Iterator<T> it18 = list.iterator();
        long toolMs2 = 0;
        while (it18.hasNext()) {
            toolMs2 += ((Observed) ((Pair) it18.next()).getSecond()).getToolMs();
        }
        sb.append("| 其他/等用户占比 | " + percent(RangesKt.coerceAtLeast(j5 - toolMs2, 0L), j4) + " |").append('\n');
        Iterator<T> it19 = list.iterator();
        int replayHits = 0;
        while (it19.hasNext()) {
            replayHits += ((Observed) ((Pair) it19.next()).getSecond()).getReplayHits();
        }
        sb.append("| 回放命中 | " + replayHits + " |").append('\n');
        Iterator<T> it20 = list.iterator();
        int replayHandBacks = 0;
        while (it20.hasNext()) {
            replayHandBacks += ((Observed) ((Pair) it20.next()).getSecond()).getReplayHandBacks();
        }
        sb.append("| 回放交还 | " + replayHandBacks + " |").append('\n');
        if (!z2 || !list.isEmpty()) {
            Iterator<T> it21 = list.iterator();
            while (it21.hasNext()) {
                Pair pair = (Pair) it21.next();
                if (((Observed) pair.getSecond()).getReplayHits() + ((Observed) pair.getSecond()).getReplayHandBacks() > 0) {
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj : list) {
                        if (((Observed) ((Pair) obj).getSecond()).getReplayHandBacks() > 0) {
                            arrayList10.add(obj);
                        }
                    }
                    ArrayList arrayList11 = arrayList10;
                    if (z2 && list.isEmpty()) {
                        i6 = 0;
                    } else {
                        Iterator<T> it22 = list.iterator();
                        i6 = 0;
                        while (it22.hasNext()) {
                            if (((Observed) ((Pair) it22.next()).getSecond()).getReplayHits() > 0 && (i6 = i6 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    sb.append("| 回放命中率(走完路线的题) | " + ratio(i6, size) + " |").append('\n');
                    sb.append("| 回放交还率(中途交还模型的题) | " + ratio(arrayList11.size(), size) + " |").append('\n');
                    ArrayList arrayList12 = arrayList11;
                    if ((arrayList12 instanceof Collection) && arrayList12.isEmpty()) {
                        i7 = 0;
                    } else {
                        Iterator it23 = arrayList12.iterator();
                        i7 = 0;
                        while (it23.hasNext()) {
                            if (((TaskScore) ((Pair) it23.next()).getFirst()).getPassed() && (i7 = i7 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    sb.append("| 交还后办成率 | " + ratio(i7, arrayList11.size()) + " |").append('\n');
                    break;
                }
            }
        }
        sb.append("| 输入 token | " + j + " |").append('\n');
        sb.append("| 其中缓存 token | " + j3 + " |").append('\n');
        sb.append("| 输出 token | " + j2 + " |").append('\n');
        sb.append("| 缓存命中率(cached/input) | " + percent(j3, j) + " |").append('\n');
        ArrayList arrayList13 = new ArrayList();
        for (Object obj2 : list) {
            if (((Observed) ((Pair) obj2).getSecond()).getInputTokens() > 0) {
                arrayList13.add(obj2);
            }
        }
        ArrayList<Pair> arrayList14 = arrayList13;
        ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
        for (Pair pair2 : arrayList14) {
            arrayList15.add(Double.valueOf((((Observed) pair2.getSecond()).getCachedTokens() * 100.0d) / ((Observed) pair2.getSecond()).getInputTokens()));
            list = list;
        }
        List<Pair<TaskScore, Observed>> list2 = list;
        ArrayList arrayList16 = arrayList15;
        sb.append("| 每题缓存命中率中位数 | " + (arrayList16.isEmpty() ? "—" : num(median$core(arrayList16)) + "%") + " |").append('\n');
        if (prices != null) {
            c2 = '\n';
            sb.append("| 花费 | " + num(((((j - j3) * prices.getInputPerM()) + (j3 * prices.getCachedPerM())) + (j2 * prices.getOutputPerM())) / ((double) 1000000)) + " |").append('\n');
        } else {
            c2 = '\n';
        }
        sb.append(c2);
        metricsSection(sb, scores);
        sb.append("## 按类计数").append(c2);
        sb.append(c2);
        ArrayList arrayList17 = new ArrayList();
        Iterator<T> it24 = list2.iterator();
        while (it24.hasNext()) {
            FailureClass failureClass = ((TaskScore) ((Pair) it24.next()).getFirst()).getFailureClass();
            if (failureClass != null) {
                arrayList17.add(failureClass);
            }
        }
        final ArrayList arrayList18 = arrayList17;
        Map mapEachCount = GroupingKt.eachCount(new Grouping<FailureClass, FailureClass>() { // from class: com.wangzan101.mika.core.eval.EvalReport$markdown$$inlined$groupingBy$2
            @Override // kotlin.collections.Grouping
            public Iterator<FailureClass> sourceIterator() {
                return arrayList18.iterator();
            }

            @Override // kotlin.collections.Grouping
            public FailureClass keyOf(FailureClass element) {
                return element;
            }
        });
        if (mapEachCount.isEmpty()) {
            sb.append("无失败。").append('\n');
            c3 = '\n';
        } else {
            sb.append("| 类别 | 数 |").append('\n');
            sb.append("|---|---|").append('\n');
            EnumEntries<FailureClass> entries = FailureClass.getEntries();
            ArrayList<FailureClass> arrayList19 = new ArrayList();
            for (FailureClass failureClass2 : entries) {
                if (mapEachCount.containsKey(failureClass2)) {
                    arrayList19.add(failureClass2);
                }
            }
            for (FailureClass failureClass3 : arrayList19) {
                sb.append("| " + failureClass3.name() + " | " + MapsKt.getValue(mapEachCount, failureClass3) + " |").append('\n');
            }
            c3 = '\n';
            Unit unit = Unit.INSTANCE;
        }
        sb.append(c3);
        sb.append("## 每题").append(c3);
        sb.append(c3);
        sb.append("| id | 结局 | 通过 | 类别 | 核查 | 步数 | 秒数 | 输入 token | 缓存命中率 | 输出 token |").append(c3);
        sb.append("|---|---|---|---|---|---|---|---|---|---|").append(c3);
        Iterator it25 = list2.iterator();
        while (true) {
            str = "是";
            str2 = "否";
            str3 = "(交给用户:";
            String str5 = "";
            if (!it25.hasNext()) {
                break;
            }
            Pair pair3 = (Pair) it25.next();
            TaskScore taskScore = (TaskScore) pair3.component1();
            Observed observed = (Observed) pair3.component2();
            String judged = observed.getJudged();
            if (judged == null) {
                str4 = null;
            } else {
                if (Scoring.INSTANCE.recorded(observed) == observed) {
                    judged = null;
                }
                if (judged != null) {
                    str4 = "(判:" + judged + ")";
                } else {
                    str4 = null;
                }
            }
            if (str4 == null) {
                str4 = "";
            }
            String id = taskScore.getId();
            String outcome = observed.getOutcome();
            String handedOver2 = taskScore.getHandedOver();
            Iterator it26 = it25;
            String str6 = handedOver2 != null ? "(交给用户:" + handedOver2 + ")" : null;
            if (str6 == null) {
                str6 = "";
            }
            str = taskScore.getPassed() ? "是" : "否";
            FailureClass failureClass4 = taskScore.getFailureClass();
            if (failureClass4 == null || (strName = failureClass4.name()) == null) {
                strName = "";
            }
            String verdict = observed.getVerdict();
            if (verdict != null) {
                str5 = verdict;
            }
            int steps = observed.getSteps();
            EvalReport evalReport = INSTANCE;
            StringBuilder sb2 = sb;
            sb2.append("| " + id + " | " + outcome + str4 + str6 + " | " + str + " | " + strName + " | " + str5 + " | " + steps + " | " + evalReport.num(observed.getWallMs() / 1000.0d) + " | " + observed.getInputTokens() + " | " + evalReport.percent(observed.getCachedTokens(), observed.getInputTokens()) + " | " + observed.getOutputTokens() + " |").append('\n');
            it25 = it26;
            sb = sb2;
        }
        StringBuilder sb3 = sb;
        sb3.append('\n');
        List<Pair<TaskScore, Observed>> list3 = originals;
        if (list3.isEmpty()) {
            c4 = '\n';
        } else {
            sb3.append("## 原题(记下路线用,不计入上面的指标)").append('\n');
            sb3.append('\n');
            sb3.append("| id | 结局 | 通过 | 步数 | 秒数 |").append('\n');
            sb3.append("|---|---|---|---|---|").append('\n');
            for (Iterator it27 = originals.iterator(); it27.hasNext(); it27 = it27) {
                Pair pair4 = (Pair) it27.next();
                TaskScore taskScore2 = (TaskScore) pair4.component1();
                Observed observed2 = (Observed) pair4.component2();
                String id2 = taskScore2.getId();
                String outcome2 = observed2.getOutcome();
                String handedOver3 = taskScore2.getHandedOver();
                String str7 = str;
                String str8 = handedOver3 != null ? str3 + handedOver3 + ")" : null;
                if (str8 == null) {
                    str8 = "";
                }
                sb3.append("| " + id2 + " | " + outcome2 + str8 + " | " + (taskScore2.getPassed() ? str7 : str2) + " | " + observed2.getSteps() + " | " + INSTANCE.num(observed2.getWallMs() / 1000.0d) + " |").append('\n');
                str = str7;
                str2 = str2;
                str3 = str3;
            }
            c4 = '\n';
            sb3.append('\n');
        }
        sb3.append("## 跳过").append(c4);
        sb3.append(c4);
        if (skipped.isEmpty()) {
            sb3.append("无。").append(c4);
            c5 = c4;
        } else {
            c5 = c4;
            Iterator<T> it28 = skipped.iterator();
            while (it28.hasNext()) {
                Pair pair5 = (Pair) it28.next();
                sb3.append("- " + ((String) pair5.component1()) + ":" + ((String) pair5.component2())).append(c5);
            }
            Unit unit2 = Unit.INSTANCE;
        }
        sb3.append(c5);
        sb3.append("## 离开题目范围的 App(只记录,不算失败)").append(c5);
        sb3.append(c5);
        ArrayList arrayList20 = new ArrayList();
        for (Object obj3 : list2) {
            if (!((TaskScore) ((Pair) obj3).getFirst()).getLeftScope().isEmpty()) {
                arrayList20.add(obj3);
            }
        }
        ArrayList arrayList21 = arrayList20;
        if (arrayList21.isEmpty()) {
            sb3.append("无。").append(c5);
        } else {
            Iterator it29 = arrayList21.iterator();
            while (it29.hasNext()) {
                TaskScore taskScore3 = (TaskScore) ((Pair) it29.next()).component1();
                sb3.append("- " + taskScore3.getId() + ":" + CollectionsKt.joinToString$default(taskScore3.getLeftScope(), "、", null, null, 0, null, null, 62, null)).append(c5);
            }
            Unit unit3 = Unit.INSTANCE;
        }
        sb3.append(c5);
        sb3.append("## 留下的测试数据标记(需人工清理)").append(c5);
        sb3.append(c5);
        List listPlus = CollectionsKt.plus((Collection) list3, (Iterable) list2);
        ArrayList arrayList22 = new ArrayList();
        Iterator it30 = listPlus.iterator();
        while (it30.hasNext()) {
            TaskScore taskScore4 = (TaskScore) ((Pair) it30.next()).component1();
            String marker = taskScore4.getMarker();
            Pair pair6 = marker != null ? TuplesKt.to(taskScore4.getId(), marker) : null;
            if (pair6 != null) {
                arrayList22.add(pair6);
            }
        }
        ArrayList<Pair> arrayList23 = arrayList22;
        if (arrayList23.isEmpty()) {
            sb3.append("无。").append(c5);
        } else {
            for (Pair pair7 : arrayList23) {
                sb3.append("- " + ((String) pair7.component1()) + ":" + ((String) pair7.component2())).append(c5);
            }
            Unit unit4 = Unit.INSTANCE;
        }
        String string = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0100  */
    private final void metricsSection(StringBuilder sb, List<Pair<TaskScore, Observed>> scores) {
        String strNum;
        String strSecs;
        StringBuilder sb2 = sb;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = scores.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            TaskScore taskScore = (TaskScore) pair.component1();
            RunMetrics metrics = ((Observed) pair.component2()).getMetrics();
            Pair pair2 = metrics != null ? TuplesKt.to(taskScore.getId(), metrics) : null;
            if (pair2 != null) {
                arrayList.add(pair2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return;
        }
        RunStats.Companion companion = RunStats.INSTANCE;
        ArrayList arrayList3 = arrayList2;
        char c = '\n';
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add((RunMetrics) ((Pair) it2.next()).getSecond());
        }
        RunStats runStatsOf = companion.of(arrayList4);
        sb2.append("## 运行小结").append('\n');
        sb2.append('\n');
        sb2.append("按运行记录算(" + arrayList2.size() + " 题):时间从 Mika 开始处理算起,读、操作按执行入口给的种类分,批里的子步不重复计。").append('\n');
        sb2.append('\n');
        sb2.append("| 指标 | 值 |").append('\n');
        sb2.append("|---|---|").append('\n');
        sb2.append("| 用时中位数(秒) | " + num(runStatsOf.getMedianTotalMs() / 1000.0d) + " |").append('\n');
        Long medianFirstFeedbackMs = runStatsOf.getMedianFirstFeedbackMs();
        String str = "—";
        if (medianFirstFeedbackMs != null) {
            strNum = INSTANCE.num(medianFirstFeedbackMs.longValue() / 1000.0d);
            if (strNum == null) {
                strNum = "—";
            }
        } else {
            strNum = "—";
        }
        sb2.append("| 第一次反馈中位数(秒) | " + strNum + " |").append('\n');
        sb2.append("| 平均和模型来回 | " + num(Math.round(runStatsOf.getAvgModelCalls() * ((double) 10)) / 10.0d) + " |").append('\n');
        sb2.append("| 模型思考占比 | " + percent(runStatsOf.getModelMs(), runStatsOf.getTotalMs()) + " |").append('\n');
        sb2.append("| 读屏占比 | " + percent(runStatsOf.getObserveMs(), runStatsOf.getTotalMs()) + " |").append('\n');
        sb2.append("| 操作占比 | " + percent(runStatsOf.getActMs(), runStatsOf.getTotalMs()) + " |").append('\n');
        sb2.append("| 其他(等待、重试)占比 | " + percent(runStatsOf.getOtherMs(), runStatsOf.getTotalMs()) + " |").append('\n');
        sb2.append('\n');
        sb2.append("| id | 秒数 | 第一次反馈(秒) | 来回 | 全部请求 | 模型(秒) | 读屏(秒) | 操作(秒) | 其他(秒) | 读 / 操作次数 | token |").append('\n');
        sb2.append("|---|---|---|---|---|---|---|---|---|---|---|").append('\n');
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Pair pair3 = (Pair) it3.next();
            String str2 = (String) pair3.component1();
            RunMetrics runMetrics = (RunMetrics) pair3.component2();
            EvalReport evalReport = INSTANCE;
            String strSecs2 = evalReport.secs(runMetrics.getTotalMs());
            Long firstFeedbackMs = runMetrics.getFirstFeedbackMs();
            if (firstFeedbackMs == null || (strSecs = evalReport.secs(firstFeedbackMs.longValue())) == null) {
                strSecs = str;
            }
            int modelCalls = runMetrics.getModelCalls();
            Object allCalls = runMetrics.getAllCalls();
            if (allCalls == null) {
                allCalls = str;
            }
            sb2 = sb;
            sb2.append("| " + str2 + " | " + strSecs2 + " | " + strSecs + " | " + modelCalls + " | " + allCalls + " | " + evalReport.secs(runMetrics.getModelMs()) + " | " + evalReport.secs(runMetrics.getObserveMs()) + " | " + evalReport.secs(runMetrics.getActMs()) + " | " + evalReport.secs(runMetrics.getOtherMs()) + " | " + runMetrics.getObserveCalls() + LearnBuffer.LINE_BREAK + runMetrics.getActCalls() + " | " + runMetrics.getTokens() + " |").append('\n');
            it3 = it3;
            c = '\n';
            str = str;
        }
        sb2.append(c);
    }

    public final String metricsJson(List<Pair<TaskScore, Observed>> scores) {
        Intrinsics.checkNotNullParameter(scores, "scores");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = scores.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            TaskScore taskScore = (TaskScore) pair.component1();
            RunMetrics metrics = ((Observed) pair.component2()).getMetrics();
            JsonObject jsonObject = metrics != null ? new JsonObject(MapsKt.mapOf(TuplesKt.to("id", JsonElementKt.JsonPrimitive(taskScore.getId())), TuplesKt.to("metrics", METRICS_JSON.encodeToJsonElement(RunMetrics.INSTANCE.serializer(), metrics)))) : null;
            if (jsonObject != null) {
                arrayList.add(jsonObject);
            }
        }
        return new JsonArray(arrayList).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit METRICS_JSON$lambda$51(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    private final String secs(long ms) {
        return num(Math.round(ms / 100.0d) / 10.0d);
    }

    /* JADX INFO: compiled from: EvalReport.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/eval/EvalReport$Gate;", "", "passed", "", "reasons", "", "", "<init>", "(ZLjava/util/List;)V", "getPassed", "()Z", "getReasons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Gate {
        private final boolean passed;
        private final List<String> reasons;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Gate copy$default(Gate gate, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = gate.passed;
            }
            if ((i & 2) != 0) {
                list = gate.reasons;
            }
            return gate.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getPassed() {
            return this.passed;
        }

        public final List<String> component2() {
            return this.reasons;
        }

        public final Gate copy(boolean passed, List<String> reasons) {
            Intrinsics.checkNotNullParameter(reasons, "reasons");
            return new Gate(passed, reasons);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Gate)) {
                return false;
            }
            Gate gate = (Gate) other;
            return this.passed == gate.passed && Intrinsics.areEqual(this.reasons, gate.reasons);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.passed) * 31) + this.reasons.hashCode();
        }

        public String toString() {
            return "Gate(passed=" + this.passed + ", reasons=" + this.reasons + ")";
        }

        public Gate(boolean z, List<String> reasons) {
            Intrinsics.checkNotNullParameter(reasons, "reasons");
            this.passed = z;
            this.reasons = reasons;
        }

        public final boolean getPassed() {
            return this.passed;
        }

        public final List<String> getReasons() {
            return this.reasons;
        }
    }

    public final Gate gate(List<TaskScore> baseline, List<TaskScore> treated) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(baseline, "baseline");
        Intrinsics.checkNotNullParameter(treated, "treated");
        ArrayList arrayList = new ArrayList();
        List<TaskScore> list = treated;
        boolean z = list instanceof Collection;
        int i3 = 0;
        if (z && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((TaskScore) it.next()).getFalseSuccess() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i > 0) {
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (((TaskScore) obj).getFalseSuccess()) {
                    arrayList3.add(obj);
                }
            }
            arrayList2.add("带技能的一轮有 " + i + " 题假成功(" + CollectionsKt.joinToString$default(arrayList3, "、", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EvalReport.gate$lambda$54((TaskScore) obj2);
                }
            }, 30, null) + ")");
        }
        List<TaskScore> list2 = baseline;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it2 = list2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((TaskScore) it2.next()).getPassed() && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (!z || !list.isEmpty()) {
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                if (((TaskScore) it3.next()).getPassed() && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i3 < i2 - 1) {
            arrayList.add("办成数 " + i3 + " 比基线 " + i2 + " 少了 " + (i2 - i3) + " 题(最多允许少 1 题)");
        }
        return new Gate(arrayList.isEmpty(), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence gate$lambda$54(TaskScore it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String compare$default(EvalReport evalReport, List list, List list2, Map map, List list3, List list4, int i, Object obj) {
        if ((i & 8) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        List list5 = list3;
        if ((i & 16) != 0) {
            list4 = CollectionsKt.emptyList();
        }
        return evalReport.compare(list, list2, map, list5, list4);
    }

    public final String compare(List<TaskScore> baseline, List<TaskScore> treated, Map<String, Integer> skillUse, List<Observed> baselineObserved, List<Observed> treatedObserved) {
        Intrinsics.checkNotNullParameter(baseline, "baseline");
        Intrinsics.checkNotNullParameter(treated, "treated");
        Intrinsics.checkNotNullParameter(skillUse, "skillUse");
        Intrinsics.checkNotNullParameter(baselineObserved, "baselineObserved");
        Intrinsics.checkNotNullParameter(treatedObserved, "treatedObserved");
        StringBuilder sb = new StringBuilder();
        sb.append("## 基线 vs 带技能\n\n| 指标 | 基线 | 带技能 | 变化 |\n|---|---|---|---|\n");
        compare$row(baseline, treated, sb, "办成", new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(EvalReport.compare$lambda$58((List) obj));
            }
        });
        compare$row(baseline, treated, sb, "假成功", new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(EvalReport.compare$lambda$60((List) obj));
            }
        });
        compare$row(baseline, treated, sb, "未核实成功", new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(EvalReport.compare$lambda$62((List) obj));
            }
        });
        if (!baselineObserved.isEmpty() && !treatedObserved.isEmpty()) {
            double dCompare$med = compare$med(baselineObserved, new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Double.valueOf(EvalReport.compare$lambda$63((Observed) obj));
                }
            });
            double dCompare$med2 = compare$med(treatedObserved, new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Double.valueOf(EvalReport.compare$lambda$64((Observed) obj));
                }
            });
            sb.append("| 步数中位数 | " + num(dCompare$med) + " | " + num(dCompare$med2) + " | " + signedNum(dCompare$med2 - dCompare$med) + " |").append('\n');
            double dCompare$med3 = compare$med(baselineObserved, new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Double.valueOf(EvalReport.compare$lambda$65((Observed) obj));
                }
            });
            double dCompare$med4 = compare$med(treatedObserved, new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Double.valueOf(EvalReport.compare$lambda$66((Observed) obj));
                }
            });
            sb.append("| 耗时中位数(秒) | " + num(dCompare$med3) + " | " + num(dCompare$med4) + " | " + signedNum(dCompare$med4 - dCompare$med3) + " |").append('\n');
            List<TaskScore> list = baseline;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TaskScore) it.next()).getId());
            }
            Map map = MapsKt.toMap(CollectionsKt.zip(arrayList, baselineObserved));
            List<TaskScore> list2 = treated;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((TaskScore) it2.next()).getId());
            }
            List<Pair> listZip = CollectionsKt.zip(arrayList2, treatedObserved);
            ArrayList arrayList3 = new ArrayList();
            for (Pair pair : listZip) {
                String str = (String) pair.component1();
                Observed observed = (Observed) pair.component2();
                Observed observed2 = (Observed) map.get(str);
                Pair pair2 = observed2 != null ? TuplesKt.to(observed2, observed) : null;
                if (pair2 != null) {
                    arrayList3.add(pair2);
                }
            }
            ArrayList arrayList4 = arrayList3;
            if (!arrayList4.isEmpty()) {
                compare$row$73(arrayList4, sb, "输入 token", new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Double.valueOf(EvalReport.compare$lambda$74((Observed) obj));
                    }
                });
                compare$row$73(arrayList4, sb, "输出 token", new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Double.valueOf(EvalReport.compare$lambda$75((Observed) obj));
                    }
                });
                compare$row$73(arrayList4, sb, "缓存命中率 %", new Function1() { // from class: com.wangzan101.mika.core.eval.EvalReport$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Double.valueOf(EvalReport.compare$lambda$76((Observed) obj));
                    }
                });
            }
        }
        sb.append('\n');
        sb.append("## 学到的技能用了几次").append('\n');
        sb.append('\n');
        if (skillUse.isEmpty()) {
            sb.append("没有用到学到的技能。").append('\n');
        } else {
            for (Map.Entry entry : CollectionsKt.sortedWith(skillUse.entrySet(), new Comparator() { // from class: com.wangzan101.mika.core.eval.EvalReport$compare$$inlined$sortedByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getValue(), (Integer) ((Map.Entry) t).getValue());
                }
            })) {
                sb.append("- " + ((String) entry.getKey()) + ":" + ((Number) entry.getValue()).intValue() + " 次").append('\n');
            }
        }
        sb.append('\n');
        Gate gate = gate(baseline, treated);
        sb.append("## 门槛").append('\n');
        sb.append('\n');
        sb.append(gate.getPassed() ? "通过:带技能一轮没有假成功,办成数不低于基线减 1。" : "不通过:").append('\n');
        Iterator<T> it3 = gate.getReasons().iterator();
        while (it3.hasNext()) {
            sb.append("- " + ((String) it3.next())).append('\n');
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final void compare$row(List<TaskScore> list, List<TaskScore> list2, StringBuilder sb, String str, Function1<? super List<TaskScore>, Integer> function1) {
        int iIntValue = function1.invoke(list).intValue();
        int iIntValue2 = function1.invoke(list2).intValue();
        sb.append("| " + str + " | " + iIntValue + "/" + list.size() + " | " + iIntValue2 + "/" + list2.size() + " | " + INSTANCE.signed(iIntValue2 - iIntValue) + " |").append('\n');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int compare$lambda$58(List s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List list = s;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((TaskScore) it.next()).getPassed() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int compare$lambda$60(List s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List list = s;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((TaskScore) it.next()).getFalseSuccess() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int compare$lambda$62(List s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List list = s;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((TaskScore) it.next()).getUnverified() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final double compare$med(List<Observed> list, Function1<? super Observed, Double> function1) {
        EvalReport evalReport = INSTANCE;
        List<Observed> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        return evalReport.median$core(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$63(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSteps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$64(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSteps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$65(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWallMs() / 1000.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$66(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWallMs() / 1000.0d;
    }

    private static final void compare$row$73(List<Pair<Observed, Observed>> list, StringBuilder sb, String str, Function1<? super Observed, Double> function1) {
        EvalReport evalReport = INSTANCE;
        List<Pair<Observed, Observed>> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(function1.invoke(((Pair) it.next()).getFirst()).doubleValue()));
        }
        double dMedian$core = evalReport.median$core(arrayList);
        EvalReport evalReport2 = INSTANCE;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf(function1.invoke(((Pair) it2.next()).getSecond()).doubleValue()));
        }
        double dMedian$core2 = evalReport2.median$core(arrayList2);
        int size = list.size();
        EvalReport evalReport3 = INSTANCE;
        sb.append("| " + str + "(配对 " + size + " 题中位数) | " + evalReport3.num(dMedian$core) + " | " + evalReport3.num(dMedian$core2) + " | " + evalReport3.signedNum(dMedian$core2 - dMedian$core) + " |").append('\n');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$74(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getInputTokens();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$75(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getOutputTokens();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double compare$lambda$76(Observed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getInputTokens() == 0) {
            return 0.0d;
        }
        return Math.round((it.getCachedTokens() * 1000.0d) / it.getInputTokens()) / 10.0d;
    }

    private final String signed(int d) {
        return d > 0 ? "+" + d : String.valueOf(d);
    }

    private final String signedNum(double d) {
        String strNum = num(d);
        return d > 0.0d ? "+" + strNum : strNum;
    }

    public final double median$core(List<Double> xs) {
        Intrinsics.checkNotNullParameter(xs, "xs");
        if (xs.isEmpty()) {
            return 0.0d;
        }
        List listSorted = CollectionsKt.sorted(xs);
        int size = listSorted.size() / 2;
        return listSorted.size() % 2 == 1 ? ((Number) listSorted.get(size)).doubleValue() : (((Number) listSorted.get(size - 1)).doubleValue() + ((Number) listSorted.get(size)).doubleValue()) / ((double) 2);
    }

    public final double p90$core(List<Double> xs) {
        Intrinsics.checkNotNullParameter(xs, "xs");
        if (xs.isEmpty()) {
            return 0.0d;
        }
        List listSorted = CollectionsKt.sorted(xs);
        return ((Number) listSorted.get(((int) Math.ceil(((double) listSorted.size()) * 0.9d)) - 1)).doubleValue();
    }

    private final String ratio(int a, int b) {
        StringBuilder sbAppend;
        String str;
        if (b == 0) {
            sbAppend = new StringBuilder().append(a);
            str = "/0(—)";
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf((((double) a) * 100.0d) / ((double) b))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sbAppend = new StringBuilder().append(a).append("/").append(b).append("(").append(str2);
            str = "%)";
        }
        return sbAppend.append(str).toString();
    }

    private final String percent(long a, long b) {
        if (b == 0) {
            return "—";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.1f%%", Arrays.copyOf(new Object[]{Double.valueOf((a * 100.0d) / b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String num(double x) {
        if (x == Math.floor(x) && !Double.isInfinite(x)) {
            return String.valueOf((long) x);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(x)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return StringsKt.trimEnd(StringsKt.trimEnd(str, '0'), '.');
    }
}
