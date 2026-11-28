package com.wangzan101.mika.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.proactive.DayDigest;
import com.wangzan101.mika.core.proactive.DigestLine;
import com.wangzan101.mika.core.proactive.DigestNote;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.SpanDigest;
import com.wangzan101.mika.core.proactive.SpanKind;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u0003J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0003J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0007J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowData;", "", "today", "", "canMake", "", "notes", "", "Lcom/wangzan101/mika/core/proactive/DigestNote;", "days", "Lcom/wangzan101/mika/core/proactive/DayDigest;", "weeks", "Lcom/wangzan101/mika/core/proactive/SpanDigest;", "months", "<init>", "(JZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getToday", "()J", "getCanMake", "()Z", "getNotes", "()Ljava/util/List;", "getDays", "getWeeks", "getMonths", "spans", "kind", "Lcom/wangzan101/mika/core/proactive/SpanKind;", "current", "day", "span", RootControl.KEY_START, "dayKeys", "spanKeys", "valid", "page", "Lcom/wangzan101/mika/proactive/KnowPage;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KnowData {
    public static final int $stable = 8;
    private final boolean canMake;
    private final List<DayDigest> days;
    private final List<SpanDigest> months;
    private final List<DigestNote> notes;
    private final long today;
    private final List<SpanDigest> weeks;

    public KnowData(long j, boolean z, List<DigestNote> notes, List<DayDigest> days, List<SpanDigest> weeks, List<SpanDigest> months) {
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(days, "days");
        Intrinsics.checkNotNullParameter(weeks, "weeks");
        Intrinsics.checkNotNullParameter(months, "months");
        this.today = j;
        this.canMake = z;
        this.notes = notes;
        this.days = days;
        this.weeks = weeks;
        this.months = months;
    }

    public final long getToday() {
        return this.today;
    }

    public final boolean getCanMake() {
        return this.canMake;
    }

    public final List<DigestNote> getNotes() {
        return this.notes;
    }

    public final List<DayDigest> getDays() {
        return this.days;
    }

    public final List<SpanDigest> getWeeks() {
        return this.weeks;
    }

    public final List<SpanDigest> getMonths() {
        return this.months;
    }

    public final List<SpanDigest> spans(SpanKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return kind == SpanKind.Week ? this.weeks : this.months;
    }

    public final long current(SpanKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return kind == SpanKind.Week ? DigestPool.INSTANCE.weekOf(this.today) : DigestPool.INSTANCE.monthOf(this.today);
    }

    public final DayDigest day(long day) {
        Object next;
        Iterator<T> it = this.days.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((DayDigest) next).getDay() == day) {
                return (DayDigest) next;
            }
        }
        next = null;
        return (DayDigest) next;
    }

    public final SpanDigest span(SpanKind kind, long start) {
        Object next;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Iterator<T> it = spans(kind).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((SpanDigest) next).getStart() == start) {
                return (SpanDigest) next;
            }
        }
        next = null;
        return (SpanDigest) next;
    }

    public final List<Long> dayKeys() {
        List<DayDigest> list = this.days;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((DayDigest) it.next()).getDay()));
        }
        ArrayList arrayList2 = arrayList;
        List<DigestNote> list2 = this.notes;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Long.valueOf(((DigestNote) it2.next()).getDay()));
        }
        return CollectionsKt.sortedDescending(CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3), (Iterable) (this.canMake ? CollectionsKt.listOf(Long.valueOf(this.today)) : CollectionsKt.emptyList()))));
    }

    public final List<Long> spanKeys(SpanKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        List<SpanDigest> listSpans = spans(kind);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSpans, 10));
        Iterator<T> it = listSpans.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((SpanDigest) it.next()).getStart()));
        }
        return CollectionsKt.sortedDescending(CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList, (Iterable) (this.canMake ? CollectionsKt.listOf(Long.valueOf(current(kind))) : CollectionsKt.emptyList()))));
    }

    public final boolean valid(KnowPage page) {
        List<DigestLine> lines;
        List<DigestLine> lines2;
        Intrinsics.checkNotNullParameter(page, "page");
        if (Intrinsics.areEqual(page, KnowPage.Topics.INSTANCE) || Intrinsics.areEqual(page, KnowPage.Contacts.INSTANCE) || Intrinsics.areEqual(page, KnowPage.Clear.INSTANCE)) {
            return true;
        }
        if (page instanceof KnowPage.Day) {
            return dayKeys().contains(Long.valueOf(((KnowPage.Day) page).getDay()));
        }
        if (page instanceof KnowPage.Span) {
            KnowPage.Span span = (KnowPage.Span) page;
            return spanKeys(span.getKind()).contains(Long.valueOf(span.getStart()));
        }
        if (page instanceof KnowPage.DayLine) {
            KnowPage.DayLine dayLine = (KnowPage.DayLine) page;
            DayDigest dayDigestDay = day(dayLine.getDay());
            if (dayDigestDay != null && (lines2 = dayDigestDay.getLines()) != null && lines2.contains(dayLine.getLine())) {
                return true;
            }
        } else if (page instanceof KnowPage.SpanLine) {
            KnowPage.SpanLine spanLine = (KnowPage.SpanLine) page;
            SpanDigest spanDigestSpan = span(spanLine.getKind(), spanLine.getStart());
            if (spanDigestSpan != null && (lines = spanDigestSpan.getLines()) != null && lines.contains(spanLine.getLine())) {
                return true;
            }
        } else {
            if (!(page instanceof KnowPage.Note)) {
                throw new NoWhenBranchMatchedException();
            }
            List<DigestNote> list = this.notes;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((DigestNote) it.next()).getId(), ((KnowPage.Note) page).getId())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
