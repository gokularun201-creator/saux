package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunStats;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ui.UsageCopy;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RunMetricsUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#2\u0006\u0010(\u001a\u00020#J \u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050*0\u001b2\u0006\u0010%\u001a\u00020&J \u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050*0\u001b2\u0006\u0010,\u001a\u00020-J \u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050*0\u001b2\u0006\u0010,\u001a\u00020-J\u000e\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u001cJ\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020#H\u0002R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8F¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0011\u00101\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b2\u0010\u0007¨\u00067"}, d2 = {"Lcom/wangzan101/mika/task/ui/RunMetricsCopy;", "", "<init>", "()V", "MODEL", "", "getMODEL", "()Ljava/lang/String;", "OBSERVE", "getOBSERVE", "ACT", "getACT", "OTHER", "getOTHER", "STATS_TITLE", "getSTATS_TITLE", "STATS_SUBTITLE", "getSTATS_SUBTITLE", "STATS_EMPTY", "getSTATS_EMPTY", "STATS_NOTE", "getSTATS_NOTE", "COPY", "getCOPY", "SHARE", "getSHARE", "RANGES", "", "", "getRANGES", "()Ljava/util/List;", "RANGE_LABELS", "getRANGE_LABELS", "duration", "ms", "", "summaryLine", "m", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "share", "totalMs", "breakdown", "Lkotlin/Pair;", "statsRows", "s", "Lcom/wangzan101/mika/core/run/record/RunStats;", "splitRows", "copied", "n", "EXPORT_FAILED", "getEXPORT_FAILED", "ratio", "", "a", "b", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunMetricsCopy {
    public static final RunMetricsCopy INSTANCE = new RunMetricsCopy();
    private static final List<Integer> RANGES = CollectionsKt.listOf((Object[]) new Integer[]{10, 30, 100, null});
    public static final int $stable = 8;

    private final double ratio(long a, long b) {
        if (b <= 0) {
            return 0.0d;
        }
        return a / b;
    }

    private RunMetricsCopy() {
    }

    public final String getMODEL() {
        return UiTextKt.tr(R.string.metrics_model, new Object[0]);
    }

    public final String getOBSERVE() {
        return UiTextKt.tr(R.string.metrics_observe, new Object[0]);
    }

    public final String getACT() {
        return UiTextKt.tr(R.string.metrics_act, new Object[0]);
    }

    public final String getOTHER() {
        return UiTextKt.tr(R.string.metrics_other, new Object[0]);
    }

    public final String getSTATS_TITLE() {
        return UiTextKt.tr(R.string.metrics_title, new Object[0]);
    }

    public final String getSTATS_SUBTITLE() {
        return UiTextKt.tr(R.string.metrics_sub, new Object[0]);
    }

    public final String getSTATS_EMPTY() {
        return UiTextKt.tr(R.string.metrics_empty, new Object[0]);
    }

    public final String getSTATS_NOTE() {
        return UiTextKt.tr(R.string.metrics_note, 500);
    }

    public final String getCOPY() {
        return UiTextKt.tr(R.string.metrics_copy, new Object[0]);
    }

    public final String getSHARE() {
        return UiTextKt.tr(R.string.metrics_share, new Object[0]);
    }

    public final List<Integer> getRANGES() {
        return RANGES;
    }

    public final List<String> getRANGE_LABELS() {
        return CollectionsKt.listOf((Object[]) new String[]{UiTextKt.tr(R.string.metrics_last_10, new Object[0]), UiTextKt.trPlural(R.plurals.metrics_runs, 30, new Object[0]), UiTextKt.trPlural(R.plurals.metrics_runs, 100, new Object[0]), UiTextKt.tr(R.string.usage_all, new Object[0])});
    }

    public final String duration(long ms) {
        String strValueOf;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(ms, 0L);
        if (jCoerceAtLeast < 59950) {
            long jRound = Math.round(jCoerceAtLeast / 100.0d);
            int i = R.string.duration_seconds_decimal;
            long j = 10;
            if (jRound % j == 0) {
                strValueOf = String.valueOf(jRound / j);
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                strValueOf = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(jRound / 10.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
            }
            return UiTextKt.tr(i, strValueOf);
        }
        long jRound2 = Math.round(jCoerceAtLeast / 1000.0d);
        if (jRound2 < 3600) {
            long j2 = 60;
            return UiTextKt.tr(R.string.duration_m_s, Long.valueOf(jRound2 / j2), Long.valueOf(jRound2 % j2));
        }
        long j3 = 3600;
        return UiTextKt.tr(R.string.duration_h_m, Long.valueOf(jRound2 / j3), Long.valueOf((jRound2 % j3) / ((long) 60)));
    }

    public final String summaryLine(RunMetrics m) {
        String strTr;
        Intrinsics.checkNotNullParameter(m, "m");
        String[] strArr = new String[4];
        strArr[0] = UiTextKt.tr(R.string.metrics_total, duration(m.getTotalMs()));
        strArr[1] = UiTextKt.trPlural(R.plurals.metrics_round_trips, m.getModelCalls(), new Object[0]);
        strArr[2] = UsageCopy.INSTANCE.tokens(m.getTokens()) + " Token";
        Long firstFeedbackMs = m.getFirstFeedbackMs();
        if (firstFeedbackMs != null) {
            strTr = UiTextKt.tr(R.string.metrics_first_feedback_at, INSTANCE.duration(firstFeedbackMs.longValue()));
        } else {
            strTr = null;
        }
        strArr[3] = strTr;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
    }

    public final String share(long ms, long totalMs) {
        String strDuration = duration(ms);
        if (totalMs <= 0) {
            return strDuration;
        }
        return strDuration + " · " + UsageCopy.INSTANCE.percent(ms / totalMs);
    }

    public final List<Pair<String, String>> breakdown(RunMetrics m) {
        Intrinsics.checkNotNullParameter(m, "m");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        RunMetricsCopy runMetricsCopy = INSTANCE;
        listCreateListBuilder.add(TuplesKt.to(runMetricsCopy.getMODEL(), runMetricsCopy.share(m.getModelMs(), m.getTotalMs())));
        listCreateListBuilder.add(TuplesKt.to(runMetricsCopy.getOBSERVE(), runMetricsCopy.share(m.getObserveMs(), m.getTotalMs())));
        listCreateListBuilder.add(TuplesKt.to(runMetricsCopy.getACT(), runMetricsCopy.share(m.getActMs(), m.getTotalMs())));
        listCreateListBuilder.add(TuplesKt.to(runMetricsCopy.getOTHER(), runMetricsCopy.share(m.getOtherMs(), m.getTotalMs())));
        if (m.getRetryWaitMs() > 0) {
            listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.metrics_retry_wait, new Object[0]), runMetricsCopy.duration(m.getRetryWaitMs())));
        }
        listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.metrics_input_tokens, new Object[0]), UsageCopy.INSTANCE.tokens(m.getInputTokens())));
        listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.metrics_output_tokens, new Object[0]), UsageCopy.INSTANCE.tokens(m.getOutputTokens())));
        listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.usage_cached, new Object[0]), UsageCopy.INSTANCE.tokens(m.getCachedTokens())));
        if (m.getCallsWithoutUsage() > 0) {
            listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.metrics_no_usage, new Object[0]), UiTextKt.trPlural(R.plurals.times, m.getCallsWithoutUsage(), new Object[0])));
        }
        Integer allCalls = m.getAllCalls();
        if (allCalls != null) {
            listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.metrics_all_calls, new Object[0]), UiTextKt.trPlural(R.plurals.metrics_all_calls_value, allCalls.intValue(), new Object[0])));
        }
        Integer allHttpCalls = m.getAllHttpCalls();
        if (allHttpCalls != null) {
            listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.metrics_all_http_calls, new Object[0]), UiTextKt.trPlural(R.plurals.times, allHttpCalls.intValue(), new Object[0])));
        }
        listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.metrics_steps, new Object[0]), UiTextKt.trPlural(R.plurals.chat_steps_n, m.getSteps(), new Object[0])));
        listCreateListBuilder.add(TuplesKt.to(UiTextKt.tr(R.string.metrics_observe_act, new Object[0]), UiTextKt.tr(R.string.metrics_observe_act_value, Integer.valueOf(m.getObserveCalls()), Integer.valueOf(m.getActCalls()))));
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final List<Pair<String, String>> statsRows(RunStats s) {
        String strDuration;
        Intrinsics.checkNotNullParameter(s, "s");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to(UiTextKt.tr(R.string.metrics_counted, new Object[0]), UiTextKt.trPlural(R.plurals.metrics_n_runs, s.getRuns(), new Object[0]));
        pairArr[1] = TuplesKt.to(UiTextKt.tr(R.string.metrics_success_rate, new Object[0]), UiTextKt.tr(R.string.metrics_success_value, UsageCopy.INSTANCE.percent(s.getSuccessRate()), Integer.valueOf(s.getSucceeded()), Integer.valueOf(s.getRuns())));
        pairArr[2] = TuplesKt.to(UiTextKt.tr(R.string.metrics_median_time, new Object[0]), duration(s.getMedianTotalMs()));
        String strTr = UiTextKt.tr(R.string.metrics_median_feedback, new Object[0]);
        Long medianFirstFeedbackMs = s.getMedianFirstFeedbackMs();
        if (medianFirstFeedbackMs == null || (strDuration = duration(medianFirstFeedbackMs.longValue())) == null) {
            strDuration = "—";
        }
        pairArr[3] = TuplesKt.to(strTr, strDuration);
        String strTr2 = UiTextKt.tr(R.string.metrics_avg_round_trips, new Object[0]);
        int i = R.string.metrics_avg_round_trips_value;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(s.getAvgModelCalls())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        pairArr[4] = TuplesKt.to(strTr2, UiTextKt.tr(i, str));
        pairArr[5] = TuplesKt.to(UiTextKt.tr(R.string.metrics_avg_tokens, new Object[0]), UsageCopy.INSTANCE.tokens(MathKt.roundToLong(s.getAvgTokens())));
        return CollectionsKt.listOf((Object[]) pairArr);
    }

    public final List<Pair<String, String>> splitRows(RunStats s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(getMODEL(), UsageCopy.INSTANCE.percent(ratio(s.getModelMs(), s.getTotalMs()))), TuplesKt.to(getOBSERVE(), UsageCopy.INSTANCE.percent(ratio(s.getObserveMs(), s.getTotalMs()))), TuplesKt.to(getACT(), UsageCopy.INSTANCE.percent(ratio(s.getActMs(), s.getTotalMs()))), TuplesKt.to(getOTHER(), UsageCopy.INSTANCE.percent(ratio(s.getOtherMs(), s.getTotalMs())))});
    }

    public final String copied(int n) {
        return UiTextKt.trPlural(R.plurals.metrics_copied, n, new Object[0]);
    }

    public final String getEXPORT_FAILED() {
        return UiTextKt.tr(R.string.metrics_export_failed, new Object[0]);
    }
}
