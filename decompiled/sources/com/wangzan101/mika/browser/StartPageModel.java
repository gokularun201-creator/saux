package com.wangzan101.mika.browser;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.i18n.UiTextKt;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StartPageModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bJ,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u0012J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001dR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/browser/StartPageModel;", "", "<init>", "()V", "RECENT_SOURCE", "", "getRECENT_SOURCE", "()Ljava/lang/String;", "MAX_RECENT_SUGGESTIONS", "", "recentRows", "", "Lcom/wangzan101/mika/browser/RecentItem;", "pages", "Lcom/wangzan101/mika/browser/RecentPage;", "nameOf", "Lkotlin/Function1;", "engines", "Lcom/wangzan101/mika/browser/SearchEngineSpec;", "suggestions", "Lcom/wangzan101/mika/browser/Suggestion;", "input", "recent", "engine", "relativeTime", "atMs", "", "nowMs", "zone", "Ljava/time/ZoneId;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StartPageModel {
    public static final int $stable = 0;
    public static final StartPageModel INSTANCE = new StartPageModel();
    public static final int MAX_RECENT_SUGGESTIONS = 5;

    private StartPageModel() {
    }

    public final String getRECENT_SOURCE() {
        return UiTextKt.tr(R.string.browser_recent_source, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List recentRows$default(StartPageModel startPageModel, List list, Function1 function1, List list2, int i, Object obj) {
        if ((i & 4) != 0) {
            list2 = SearchEngine.getEntries();
        }
        return startPageModel.recentRows(list, function1, list2);
    }

    public final List<RecentItem> recentRows(List<RecentPage> pages, Function1<? super String, String> nameOf, List<? extends SearchEngineSpec> engines) {
        String url;
        RecentItem recentItem;
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(nameOf, "nameOf");
        Intrinsics.checkNotNullParameter(engines, "engines");
        HashSet hashSet = new HashSet();
        List listSortedWith = CollectionsKt.sortedWith(pages, new Comparator() { // from class: com.wangzan101.mika.browser.StartPageModel$recentRows$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((RecentPage) t2).getOpenedAtMs()), Long.valueOf(((RecentPage) t).getOpenedAtMs()));
            }
        });
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            if (hashSet.add(StringsKt.substringBefore$default(StringsKt.trim((CharSequence) ((RecentPage) obj).getUrl()).toString(), '#', (String) null, 2, (Object) null))) {
                arrayList.add(obj);
            }
        }
        ArrayList<RecentPage> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (RecentPage recentPage : arrayList2) {
            Pair<SearchEngineSpec, String> pairMatch = SearchEngineSpec.INSTANCE.match(recentPage.getUrl(), engines);
            if (pairMatch != null) {
                recentItem = new RecentItem(recentPage.getUrl(), UiTextKt.tr(R.string.browser_search_colon, pairMatch.getSecond()), pairMatch.getFirst().getDisplayName(), null, true, recentPage.getOpenedAtMs());
            } else {
                String strHost = WebUrlPolicy.INSTANCE.host(recentPage.getUrl());
                if (strHost == null || (url = nameOf.invoke(strHost)) == null) {
                    url = recentPage.getUrl();
                }
                String str = url;
                String url2 = recentPage.getUrl();
                String title = recentPage.getTitle();
                if (StringsKt.isBlank(title)) {
                    title = str;
                }
                recentItem = new RecentItem(url2, title, str, strHost, false, recentPage.getOpenedAtMs());
            }
            arrayList3.add(recentItem);
        }
        return arrayList3;
    }

    public static /* synthetic */ List suggestions$default(StartPageModel startPageModel, String str, List list, SearchEngineSpec searchEngineSpec, int i, Object obj) {
        if ((i & 4) != 0) {
            searchEngineSpec = SearchEngine.Bing;
        }
        return startPageModel.suggestions(str, list, searchEngineSpec);
    }

    public final List<Suggestion> suggestions(String input, List<RecentItem> recent, SearchEngineSpec engine) {
        String strResolve;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(recent, "recent");
        Intrinsics.checkNotNullParameter(engine, "engine");
        String string = StringsKt.trim((CharSequence) input).toString();
        String str = string;
        if (str.length() != 0 && (strResolve = AddressInput.INSTANCE.resolve(string, engine)) != null) {
            Suggestion suggestion = engine.queryOf(strResolve) != null ? new Suggestion(UiTextKt.tr(R.string.browser_search_q, string), engine.getDisplayName(), strResolve, true, null) : new Suggestion(string, UiTextKt.tr(R.string.browser_open_url, new Object[0]), strResolve, false, WebUrlPolicy.INSTANCE.host(strResolve));
            ArrayList arrayList = new ArrayList();
            for (Object obj : recent) {
                RecentItem recentItem = (RecentItem) obj;
                if (StringsKt.contains((CharSequence) recentItem.getTitle(), (CharSequence) str, true) || StringsKt.contains((CharSequence) recentItem.getUrl(), (CharSequence) str, true)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (!Intrinsics.areEqual(((RecentItem) obj2).getUrl(), strResolve)) {
                    arrayList2.add(obj2);
                }
            }
            List<RecentItem> listTake = CollectionsKt.take(arrayList2, 5);
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
            for (RecentItem recentItem2 : listTake) {
                arrayList3.add(new Suggestion(recentItem2.getTitle(), INSTANCE.getRECENT_SOURCE(), recentItem2.getUrl(), false, recentItem2.getHost()));
            }
            return CollectionsKt.plus((Collection) CollectionsKt.listOf(suggestion), (Iterable) arrayList3);
        }
        return CollectionsKt.emptyList();
    }

    public static /* synthetic */ String relativeTime$default(StartPageModel startPageModel, long j, long j2, ZoneId zoneId, int i, Object obj) {
        if ((i & 4) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return startPageModel.relativeTime(j, j2, zoneId);
    }

    public final String relativeTime(long atMs, long nowMs, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        long j = nowMs - atMs;
        if (0 <= j && j < 60000) {
            return UiTextKt.tr(R.string.browser_just_now, new Object[0]);
        }
        if (60000 <= j && j < 3600000) {
            return UiTextKt.trPlural(R.plurals.browser_minutes_ago, (int) (j / ((long) 60000)), new Object[0]);
        }
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(atMs).atZone(zone);
        ZonedDateTime zonedDateTimeAtZone2 = Instant.ofEpochMilli(nowMs).atZone(zone);
        long jBetween = ChronoUnit.DAYS.between(zonedDateTimeAtZone.toLocalDate(), zonedDateTimeAtZone2.toLocalDate());
        if (jBetween != 0) {
            if (jBetween == 1) {
                return UiTextKt.tr(R.string.drawer_yesterday, new Object[0]);
            }
            return zonedDateTimeAtZone.getYear() == zonedDateTimeAtZone2.getYear() ? UiTextKt.tr(R.string.date_month_day, Integer.valueOf(zonedDateTimeAtZone.getMonthValue()), zonedDateTimeAtZone.getMonth().getDisplayName(TextStyle.SHORT, UiTextKt.uiLocale()), Integer.valueOf(zonedDateTimeAtZone.getDayOfMonth())) : UiTextKt.tr(R.string.date_year_month_day, Integer.valueOf(zonedDateTimeAtZone.getYear()), Integer.valueOf(zonedDateTimeAtZone.getMonthValue()), zonedDateTimeAtZone.getMonth().getDisplayName(TextStyle.SHORT, UiTextKt.uiLocale()), Integer.valueOf(zonedDateTimeAtZone.getDayOfMonth()));
        }
        int i = R.string.browser_today_at;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(zonedDateTimeAtZone.getHour()), Integer.valueOf(zonedDateTimeAtZone.getMinute())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return UiTextKt.tr(i, str);
    }
}
