package com.wangzan101.mika.proactive;

import androidx.compose.foundation.lazy.LazyListState;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.proactive.DigestLine;
import com.wangzan101.mika.core.proactive.DigestNote;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.text.DateFormat;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BË\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\r\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00190\r\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\bJ\u0016\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\bJ\u0016\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\bJ\u000e\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020<J\u000e\u0010=\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020?R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R#\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00190\r¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006@"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowUi;", "", "runtime", "Lcom/wangzan101/mika/proactive/ProactiveRuntime;", McpCategory.DATA, "Lcom/wangzan101/mika/proactive/KnowData;", "removedDays", "", "", "removedSpans", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/proactive/SpanKind;", "label", "Lkotlin/Function1;", "", "dayText", "monthText", "dateFormat", "Ljava/text/DateFormat;", "timeFormat", "blockedNote", "listState", "Lcom/wangzan101/mika/proactive/KnowPage;", "Landroidx/compose/foundation/lazy/LazyListState;", AbstractCircuitBreaker.PROPERTY_NAME, "", "up", "Lkotlin/Function0;", "<init>", "(Lcom/wangzan101/mika/proactive/ProactiveRuntime;Lcom/wangzan101/mika/proactive/KnowData;Ljava/util/Set;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/text/DateFormat;Ljava/text/DateFormat;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getRuntime", "()Lcom/wangzan101/mika/proactive/ProactiveRuntime;", "getData", "()Lcom/wangzan101/mika/proactive/KnowData;", "getRemovedDays", "()Ljava/util/Set;", "getRemovedSpans", "getLabel", "()Lkotlin/jvm/functions/Function1;", "getDayText", "getMonthText", "getDateFormat", "()Ljava/text/DateFormat;", "getTimeFormat", "getBlockedNote", "()Ljava/lang/String;", "getListState", "getOpen", "getUp", "()Lkotlin/jvm/functions/Function0;", "cover", "month", "spanName", "kind", RootControl.KEY_START, "time", "fromMs", "toMs", "noteSub", "n", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "apps", "line", "Lcom/wangzan101/mika/core/proactive/DigestLine;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class KnowUi {
    private final String blockedNote;
    private final KnowData data;
    private final DateFormat dateFormat;
    private final Function1<Long, String> dayText;
    private final Function1<String, String> label;
    private final Function1<KnowPage, LazyListState> listState;
    private final Function1<Long, String> monthText;
    private final Function1<KnowPage, Unit> open;
    private final Set<Long> removedDays;
    private final Set<Pair<SpanKind, Long>> removedSpans;
    private final ProactiveRuntime runtime;
    private final DateFormat timeFormat;
    private final Function0<Unit> up;

    /* JADX WARN: Multi-variable type inference failed */
    public KnowUi(ProactiveRuntime runtime, KnowData data, Set<Long> removedDays, Set<? extends Pair<? extends SpanKind, Long>> removedSpans, Function1<? super String, String> label, Function1<? super Long, String> dayText, Function1<? super Long, String> monthText, DateFormat dateFormat, DateFormat timeFormat, String str, Function1<? super KnowPage, LazyListState> listState, Function1<? super KnowPage, Unit> open, Function0<Unit> up) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(removedDays, "removedDays");
        Intrinsics.checkNotNullParameter(removedSpans, "removedSpans");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(dayText, "dayText");
        Intrinsics.checkNotNullParameter(monthText, "monthText");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        Intrinsics.checkNotNullParameter(timeFormat, "timeFormat");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(open, "open");
        Intrinsics.checkNotNullParameter(up, "up");
        this.runtime = runtime;
        this.data = data;
        this.removedDays = removedDays;
        this.removedSpans = removedSpans;
        this.label = label;
        this.dayText = dayText;
        this.monthText = monthText;
        this.dateFormat = dateFormat;
        this.timeFormat = timeFormat;
        this.blockedNote = str;
        this.listState = listState;
        this.open = open;
        this.up = up;
    }

    public final ProactiveRuntime getRuntime() {
        return this.runtime;
    }

    public final KnowData getData() {
        return this.data;
    }

    public final Set<Long> getRemovedDays() {
        return this.removedDays;
    }

    public final Set<Pair<SpanKind, Long>> getRemovedSpans() {
        return this.removedSpans;
    }

    public final Function1<String, String> getLabel() {
        return this.label;
    }

    public final Function1<Long, String> getDayText() {
        return this.dayText;
    }

    public final Function1<Long, String> getMonthText() {
        return this.monthText;
    }

    public final DateFormat getDateFormat() {
        return this.dateFormat;
    }

    public final DateFormat getTimeFormat() {
        return this.timeFormat;
    }

    public final String getBlockedNote() {
        return this.blockedNote;
    }

    public final Function1<KnowPage, LazyListState> getListState() {
        return this.listState;
    }

    public final Function1<KnowPage, Unit> getOpen() {
        return this.open;
    }

    public final Function0<Unit> getUp() {
        return this.up;
    }

    public final String cover(long month) {
        LongRange longRangeMonthCover = DigestPool.INSTANCE.monthCover(month);
        return ((Object) this.dayText.invoke(Long.valueOf(longRangeMonthCover.getFirst()))) + " – " + ((Object) this.dayText.invoke(Long.valueOf(longRangeMonthCover.getLast())));
    }

    public final String spanName(SpanKind kind, long start) {
        StringBuilder sbAppend;
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind == SpanKind.Week) {
            String strInvoke = this.dayText.invoke(Long.valueOf(start));
            sbAppend = new StringBuilder().append((Object) strInvoke).append(" – ").append((Object) this.dayText.invoke(Long.valueOf(start + ((long) 6))));
        } else {
            String strInvoke2 = this.monthText.invoke(Long.valueOf(start));
            sbAppend = new StringBuilder().append((Object) strInvoke2).append(" (").append(cover(start)).append(")");
        }
        return sbAppend.toString();
    }

    public final String time(long fromMs, long toMs) {
        String str = this.timeFormat.format(new Date(fromMs));
        String str2 = this.timeFormat.format(new Date(toMs));
        if (!Intrinsics.areEqual(str2, str)) {
            return str + "–" + str2;
        }
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String noteSub(DigestNote n) {
        Intrinsics.checkNotNullParameter(n, "n");
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{this.label.invoke(n.getPackageName()), n.getTitle(), time(n.getFromMs(), n.getToMs())}), " · ", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence apps$lambda$1(KnowUi knowUi, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return knowUi.label.invoke(it);
    }

    public final String apps(DigestLine line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return CollectionsKt.joinToString$default(line.getApps(), " · ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.proactive.KnowUi$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowUi.apps$lambda$1(this.f$0, (String) obj);
            }
        }, 30, null);
    }
}
