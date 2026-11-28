package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.core.model.usage.ModelUsage;
import com.wangzan101.mika.core.model.usage.ProviderUsage;
import com.wangzan101.mika.core.model.usage.UsageBucket;
import com.wangzan101.mika.core.model.usage.UsageQuery;
import com.wangzan101.mika.core.model.usage.UsageRange;
import com.wangzan101.mika.core.model.usage.UsageReport;
import com.wangzan101.mika.core.model.usage.UsageStep;
import com.wangzan101.mika.i18n.UiTextKt;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.commons.codec.language.bm.Rule;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: UsageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)J$\u0010+\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0-H\u0002J\u0010\u00103\u001a\u00020.2\u0006\u00104\u001a\u00020.H\u0002J\u000e\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020)J\u000e\u00107\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)J\u000e\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)J\u000e\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020>J\u000e\u0010?\u001a\u00020\u00052\u0006\u0010@\u001a\u00020AJ\u0016\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020DJ\u0016\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020H2\u0006\u0010E\u001a\u00020DJ(\u0010I\u001a\u00020\u00052\u0006\u0010J\u001a\u00020K2\u0006\u0010@\u001a\u00020A2\u0006\u0010E\u001a\u00020D2\b\b\u0002\u0010L\u001a\u00020MJ\u001e\u0010N\u001a\u00020\u00052\u0006\u0010J\u001a\u00020K2\u0006\u0010@\u001a\u00020A2\u0006\u0010E\u001a\u00020DJ\u0015\u0010O\u001a\u0004\u0018\u00010&2\u0006\u0010=\u001a\u00020>¢\u0006\u0002\u0010PJ\u000e\u0010Q\u001a\u00020)2\u0006\u0010R\u001a\u00020)J\u001e\u0010S\u001a\b\u0012\u0004\u0012\u00020T002\u0006\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010\u0005R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000R(\u0010/\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n 2*\u0004\u0018\u00010.0.0100X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/wangzan101/mika/settings/ui/UsageCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", AppKnowledgeDrafter.NOTHING, "getNONE", "EMPTY_TITLE", "getEMPTY_TITLE", "EMPTY_BODY", "getEMPTY_BODY", "NOTE", "getNOTE", "TOTAL", "getTOTAL", "TREND", "getTREND", "BY_PROVIDER", "getBY_PROVIDER", "BY_PROVIDER_HINT", "getBY_PROVIDER_HINT", "BY_MODEL", "getBY_MODEL", Rule.ALL, "getALL", "ALL_PROVIDERS", "getALL_PROVIDERS", "OTHERS", "getOTHERS", "DELETED", "getDELETED", "CHANGE_DATES", "getCHANGE_DATES", "UNIT", "COLORED", "", "tokens", "n", "", "compactTokens", "formatMetricTokens", "round", "Lkotlin/Function1;", "Ljava/math/BigDecimal;", "TOKEN_UNITS", "", "Lkotlin/Pair;", "kotlin.jvm.PlatformType", "round3", "v", "settingsValue", "weekTokens", "calls", "percent", "share", "", "missing", "providerName", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/model/usage/ProviderUsage;", "stepLabel", "step", "Lcom/wangzan101/mika/core/model/usage/UsageStep;", "date", "d", "Ljava/time/LocalDate;", "today", "rangeText", "range", "Lcom/wangzan101/mika/core/model/usage/UsageRange;", "axis", "b", "Lcom/wangzan101/mika/core/model/usage/UsageBucket;", "last", "", "period", "colorSlot", "(Lcom/wangzan101/mika/core/model/usage/ProviderUsage;)Ljava/lang/Integer;", "niceMax", "max", "modelRanking", "Lcom/wangzan101/mika/settings/ui/ModelRank;", "report", "Lcom/wangzan101/mika/core/model/usage/UsageReport;", "providerId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageCopy {
    public static final int COLORED = 3;
    public static final String UNIT = "Token";
    public static final UsageCopy INSTANCE = new UsageCopy();
    private static final List<Pair<String, BigDecimal>> TOKEN_UNITS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("K", BigDecimal.valueOf(1000L)), TuplesKt.to("M", BigDecimal.valueOf(1000000L)), TuplesKt.to("B", BigDecimal.valueOf(1000000000L))});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: UsageScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UsageStep.values().length];
            try {
                iArr[UsageStep.Hour.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UsageStep.Day.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UsageStep.Week.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private UsageCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.usage_title, new Object[0]);
    }

    public final String getNONE() {
        return UiTextKt.tr(R.string.usage_none, new Object[0]);
    }

    public final String getEMPTY_TITLE() {
        return UiTextKt.tr(R.string.usage_empty_title, new Object[0]);
    }

    public final String getEMPTY_BODY() {
        return UiTextKt.tr(R.string.usage_empty_body, new Object[0]);
    }

    public final String getNOTE() {
        return UiTextKt.tr(R.string.usage_note, new Object[0]);
    }

    public final String getTOTAL() {
        return UiTextKt.tr(R.string.usage_total, new Object[0]);
    }

    public final String getTREND() {
        return UiTextKt.tr(R.string.usage_trend, new Object[0]);
    }

    public final String getBY_PROVIDER() {
        return UiTextKt.tr(R.string.usage_by_provider, new Object[0]);
    }

    public final String getBY_PROVIDER_HINT() {
        return UiTextKt.tr(R.string.usage_by_provider_hint, new Object[0]);
    }

    public final String getBY_MODEL() {
        return UiTextKt.tr(R.string.usage_by_model, new Object[0]);
    }

    public final String getALL() {
        return UiTextKt.tr(R.string.usage_all, new Object[0]);
    }

    public final String getALL_PROVIDERS() {
        return UiTextKt.tr(R.string.usage_all_providers, new Object[0]);
    }

    public final String getOTHERS() {
        return UiTextKt.tr(R.string.usage_others, new Object[0]);
    }

    public final String getDELETED() {
        return UiTextKt.tr(R.string.usage_deleted, new Object[0]);
    }

    public final String getCHANGE_DATES() {
        return UiTextKt.tr(R.string.usage_change_dates, new Object[0]);
    }

    public final String tokens(long n) {
        if (n < 10000) {
            return String.valueOf(n);
        }
        BigDecimal bigDecimalDivide = new BigDecimal(n).divide(new BigDecimal(10000));
        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
        BigDecimal bigDecimalRound3 = round3(bigDecimalDivide);
        Locale localeUiLocale = UiTextKt.uiLocale();
        if (Intrinsics.areEqual(localeUiLocale.getLanguage(), "zh")) {
            boolean zAreEqual = Intrinsics.areEqual(localeUiLocale.getScript(), "Hant");
            if (bigDecimalRound3.compareTo(new BigDecimal(10000)) < 0) {
                return bigDecimalRound3.stripTrailingZeros().toPlainString() + StringUtils.SPACE + (zAreEqual ? "萬" : "万");
            }
            BigDecimal bigDecimalDivide2 = new BigDecimal(n).divide(new BigDecimal(100000000));
            Intrinsics.checkNotNullExpressionValue(bigDecimalDivide2, "divide(...)");
            return round3(bigDecimalDivide2).stripTrailingZeros().toPlainString() + StringUtils.SPACE + (zAreEqual ? "億" : "亿");
        }
        return formatMetricTokens(n, new AnonymousClass1(this));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.UsageCopy$tokens$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsageScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<BigDecimal, BigDecimal> {
        AnonymousClass1(Object obj) {
            super(1, obj, UsageCopy.class, "round3", "round3(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final BigDecimal invoke(BigDecimal p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((UsageCopy) this.receiver).round3(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BigDecimal compactTokens$lambda$0(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BigDecimal scale = it.setScale(1, RoundingMode.HALF_UP);
        Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
        return scale;
    }

    public final String compactTokens(long n) {
        return n < 1000 ? String.valueOf(n) : formatMetricTokens(n, new Function1() { // from class: com.wangzan101.mika.settings.ui.UsageCopy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UsageCopy.compactTokens$lambda$0((BigDecimal) obj);
            }
        });
    }

    private final String formatMetricTokens(long n, Function1<? super BigDecimal, ? extends BigDecimal> round) {
        for (Pair<String, BigDecimal> pair : TOKEN_UNITS) {
            String strComponent1 = pair.component1();
            BigDecimal bigDecimalDivide = BigDecimal.valueOf(n).divide(pair.component2());
            Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
            BigDecimal bigDecimalInvoke = round.invoke(bigDecimalDivide);
            if (bigDecimalInvoke.compareTo(BigDecimal.valueOf(1000L)) < 0 || Intrinsics.areEqual(strComponent1, "B")) {
                return bigDecimalInvoke.stripTrailingZeros().toPlainString() + strComponent1;
            }
        }
        return String.valueOf(n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigDecimal round3(BigDecimal v) {
        int i;
        if (v.compareTo(BigDecimal.TEN) < 0) {
            i = 2;
        } else {
            i = v.compareTo(new BigDecimal(100)) < 0 ? 1 : 0;
        }
        BigDecimal scale = v.setScale(i, RoundingMode.HALF_UP);
        Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
        return scale;
    }

    public final String settingsValue(long weekTokens) {
        return weekTokens <= 0 ? getNONE() : UiTextKt.tr(R.string.usage_last_7d, tokens(weekTokens));
    }

    public final String calls(long n) {
        return UiTextKt.trPlural(R.plurals.times, (int) n, new Object[0]);
    }

    public final String percent(double share) {
        if (share > 0.0d && share < 0.01d) {
            return "<1%";
        }
        return MathKt.roundToInt(share * ((double) 100)) + "%";
    }

    public final String missing(long n) {
        return UiTextKt.trPlural(R.plurals.usage_missing, (int) n, new Object[0]);
    }

    public final String providerName(ProviderUsage p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (!p.getDeleted()) {
            return p.getName();
        }
        return p.getName() + getDELETED();
    }

    public final String stepLabel(UsageStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.usage_hourly, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.usage_daily, new Object[0]);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.usage_weekly, new Object[0]);
    }

    public final String date(LocalDate d, LocalDate today) {
        Intrinsics.checkNotNullParameter(d, "d");
        Intrinsics.checkNotNullParameter(today, "today");
        return d.getYear() == today.getYear() ? UiTextKt.tr(R.string.date_month_day, Integer.valueOf(d.getMonthValue()), d.getMonth().getDisplayName(TextStyle.SHORT, UiTextKt.uiLocale()), Integer.valueOf(d.getDayOfMonth())) : UiTextKt.tr(R.string.date_year_month_day, Integer.valueOf(d.getYear()), Integer.valueOf(d.getMonthValue()), d.getMonth().getDisplayName(TextStyle.SHORT, UiTextKt.uiLocale()), Integer.valueOf(d.getDayOfMonth()));
    }

    public final String rangeText(UsageRange range, LocalDate today) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(today, "today");
        if (Intrinsics.areEqual(range, UsageRange.Last24Hours.INSTANCE)) {
            return UiTextKt.tr(R.string.usage_past_24h, new Object[0]);
        }
        if (range instanceof UsageRange.LastDays) {
            return UiTextKt.tr(R.string.usage_until_today, date(UsageQuery.INSTANCE.days(range, today).getFirst(), today));
        }
        if (!(range instanceof UsageRange.Custom)) {
            throw new NoWhenBranchMatchedException();
        }
        Pair<LocalDate, LocalDate> pairDays = UsageQuery.INSTANCE.days(range, today);
        LocalDate localDateComponent1 = pairDays.component1();
        LocalDate localDateComponent2 = pairDays.component2();
        if (Intrinsics.areEqual(localDateComponent1, localDateComponent2)) {
            return INSTANCE.date(localDateComponent1, today);
        }
        UsageCopy usageCopy = INSTANCE;
        return usageCopy.date(localDateComponent1, today) + " – " + usageCopy.date(localDateComponent2, today);
    }

    public static /* synthetic */ String axis$default(UsageCopy usageCopy, UsageBucket usageBucket, UsageStep usageStep, LocalDate localDate, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return usageCopy.axis(usageBucket, usageStep, localDate, z);
    }

    public final String axis(UsageBucket b, UsageStep step, LocalDate today, boolean last) {
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(today, "today");
        if (step == UsageStep.Hour && last) {
            return UiTextKt.tr(R.string.usage_now, new Object[0]);
        }
        if (step == UsageStep.Hour) {
            String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(b.getStart().getHour()), Integer.valueOf(b.getStart().getMinute())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (Intrinsics.areEqual(b.getStart().toLocalDate(), today)) {
            return UiTextKt.tr(R.string.usage_today, new Object[0]);
        }
        return b.getStart().getMonthValue() + "/" + b.getStart().getDayOfMonth();
    }

    public final String period(UsageBucket b, UsageStep step, LocalDate today) {
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(today, "today");
        int i = WhenMappings.$EnumSwitchMapping$0[step.ordinal()];
        if (i == 1) {
            String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(b.getStart().getHour()), Integer.valueOf(b.getStart().getMinute())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i == 2) {
            LocalDate localDate = b.getStart().toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            return date(localDate, today);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        LocalDate localDate2 = b.getStart().toLocalDate();
        LocalDate lastDay = b.getLastDay();
        if (lastDay == null) {
            lastDay = localDate2;
        }
        boolean zAreEqual = Intrinsics.areEqual(localDate2, lastDay);
        Intrinsics.checkNotNull(localDate2);
        if (zAreEqual) {
            return date(localDate2, today);
        }
        String strDate = date(localDate2, today);
        Intrinsics.checkNotNull(lastDay);
        return strDate + " – " + date(lastDay, today);
    }

    public final Integer colorSlot(ProviderUsage p) {
        Intrinsics.checkNotNullParameter(p, "p");
        Integer numValueOf = Integer.valueOf(p.getOrder());
        if (numValueOf.intValue() < 3) {
            return numValueOf;
        }
        return null;
    }

    public final long niceMax(long max) {
        if (max <= 0) {
            return 1L;
        }
        long j = 1;
        while (true) {
            long j2 = ((long) 10) * j;
            if (j2 >= max) {
                break;
            }
            j = j2;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new Long[]{1L, 2L, 4L, 6L, 8L, 10L});
        ArrayList<Number> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Number) it.next()).longValue() * j));
        }
        for (Number number : arrayList) {
            if (number.longValue() >= max) {
                return number.longValue();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final List<ModelRank> modelRanking(UsageReport report, String providerId) {
        List<ProviderUsage> providers;
        Intrinsics.checkNotNullParameter(report, "report");
        if (providerId == null || (providers = CollectionsKt.listOfNotNull(report.provider(providerId))) == null) {
            providers = report.getProviders();
        }
        ArrayList arrayList = new ArrayList();
        for (ProviderUsage providerUsage : providers) {
            List<ModelUsage> models = providerUsage.getModels();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(models, 10));
            Iterator<T> it = models.iterator();
            while (it.hasNext()) {
                arrayList2.add(TuplesKt.to(providerUsage, (ModelUsage) it.next()));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.settings.ui.UsageCopy$modelRanking$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((ModelUsage) ((Pair) t2).getSecond()).getTotals().getTokens()), Long.valueOf(((ModelUsage) ((Pair) t).getSecond()).getTotals().getTokens()));
            }
        };
        List<Pair> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.settings.ui.UsageCopy$modelRanking$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((ModelUsage) ((Pair) t2).getSecond()).getTotals().getCalls()), Long.valueOf(((ModelUsage) ((Pair) t).getSecond()).getTotals().getCalls()));
            }
        });
        Iterator it2 = listSortedWith.iterator();
        long tokens = 0;
        while (it2.hasNext()) {
            tokens += ((ModelUsage) ((Pair) it2.next()).getSecond()).getTotals().getTokens();
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Pair pair : listSortedWith) {
            ProviderUsage providerUsage2 = (ProviderUsage) pair.component1();
            ModelUsage modelUsage = (ModelUsage) pair.component2();
            arrayList3.add(new ModelRank(providerUsage2, modelUsage, tokens <= 0 ? 0.0d : modelUsage.getTotals().getTokens() / tokens));
        }
        return arrayList3;
    }
}
