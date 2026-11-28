package com.wangzan101.mika.proactive;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.proactive.ContactPool;
import com.wangzan101.mika.core.proactive.ContactType;
import com.wangzan101.mika.core.proactive.DayDigest;
import com.wangzan101.mika.core.proactive.DigestLine;
import com.wangzan101.mika.core.proactive.DigestNote;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.LearnLevel;
import com.wangzan101.mika.core.proactive.NoticeEntry;
import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.NoticeView;
import com.wangzan101.mika.core.proactive.ObservedContact;
import com.wangzan101.mika.core.proactive.ObservedContext;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import com.wangzan101.mika.core.proactive.SourceTier;
import com.wangzan101.mika.core.proactive.SpanDigest;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.core.proactive.TopicPool;
import java.time.Instant;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* JADX INFO: compiled from: LearnJournalOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\u001a\u0010\u0007\u001a\u00020\u0004*\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000\u001a*\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000fH\u0000\u001a:\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000fH\u0000\u001a\u0014\u0010\u0016\u001a\u00020\u0017*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¨\u0006\u001a"}, d2 = {"loadedJournal", "Lcom/wangzan101/mika/core/proactive/NoticeJournal;", "Lcom/wangzan101/mika/proactive/LearnRunner;", "tendJournal", "", "saveJournal", "dropJournal", "journalRemove", "packages", "", "", "observed", "level", "Lcom/wangzan101/mika/core/proactive/LearnLevel;", "tier", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/proactive/SourceTier;", "notices", "Lcom/wangzan101/mika/core/proactive/NoticeView;", "fromMs", "", "toMs", "rawFor", "Lcom/wangzan101/mika/proactive/RawNotices;", AppsAfterTask.KEY_NOTE, "Lcom/wangzan101/mika/core/proactive/DigestNote;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LearnJournalOpsKt {
    public static final NoticeJournal loadedJournal(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        NoticeJournal journal$app_release = learnRunner.getJournal();
        if (journal$app_release != null) {
            return journal$app_release;
        }
        try {
            NoticeJournal noticeJournal = new NoticeJournal(learnRunner.getJournalStore().load(), 0, 0L, learnRunner.getClock$app_release(), 6, null);
            learnRunner.setJournal$app_release(noticeJournal);
            final Set<String> journalPurges = learnRunner.getPurges().getJournalPurges();
            if (!journalPurges.isEmpty()) {
                noticeJournal.removePackages(new Function1() { // from class: com.wangzan101.mika.proactive.LearnJournalOpsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(LearnJournalOpsKt.loadedJournal$lambda$3$lambda$1(journalPurges, (String) obj));
                    }
                });
                Iterator<String> it = journalPurges.iterator();
                while (it.hasNext()) {
                    Pair<String, Long> pairKeyIn$app_release = learnRunner.keyIn$app_release(it.next());
                    if (pairKeyIn$app_release != null) {
                        String strComponent1 = pairKeyIn$app_release.component1();
                        long jLongValue = pairKeyIn$app_release.component2().longValue();
                        noticeJournal.removeKey(strComponent1, jLongValue, 60000 + jLongValue);
                    }
                }
                learnRunner.setJournalPurgesApplied$app_release(SetsKt.plus((Set) learnRunner.getJournalPurgesApplied$app_release(), (Iterable) journalPurges));
            }
            if (!noticeJournal.getExpiredOnLoad() && journalPurges.isEmpty()) {
                LearnPoolOpsKt.publish(learnRunner, learnRunner.getStatus());
                return noticeJournal;
            }
            saveJournal(learnRunner);
            return noticeJournal;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn journal unavailable: " + e2.getClass().getSimpleName());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean loadedJournal$lambda$3$lambda$1(Set set, String p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return (set.contains(LearnRunner.MARK_ALL) || set.contains(p)) ? false : true;
    }

    public static final void tendJournal(LearnRunner learnRunner) {
        NoticeJournal noticeJournalLoadedJournal;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (learnRunner.getOn$app_release().invoke().booleanValue() && learnRunner.getDigest$app_release().invoke().booleanValue() && (noticeJournalLoadedJournal = loadedJournal(learnRunner)) != null) {
            if (noticeJournalLoadedJournal.expire() || learnRunner.getJournalUnsaved() > 0) {
                saveJournal(learnRunner);
            }
        }
    }

    public static final void saveJournal(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        NoticeJournal journal$app_release = learnRunner.getJournal();
        if (journal$app_release == null) {
            return;
        }
        journal$app_release.expire();
        try {
            learnRunner.getJournalStore().save(journal$app_release.data());
            learnRunner.setJournalUnsaved$app_release(0);
            if (!learnRunner.getJournalPurgesApplied$app_release().isEmpty()) {
                learnRunner.getPurges().setJournalPurges(SetsKt.minus((Set) learnRunner.getPurges().getJournalPurges(), (Iterable) learnRunner.getJournalPurgesApplied$app_release()));
                learnRunner.setJournalPurgesApplied$app_release(SetsKt.emptySet());
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn journal save failed: " + e2.getClass().getSimpleName());
            if (learnRunner.getJournalUnsaved() == 0) {
                learnRunner.setJournalUnsaved$app_release(1);
            }
        }
        LearnPoolOpsKt.publish(learnRunner, learnRunner.getStatus());
    }

    public static final void dropJournal(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (learnRunner.getNotesApp() != null) {
            LearnPoolOpsKt.stopRequest(learnRunner);
        }
        NoticeJournal journal$app_release = learnRunner.getJournal();
        int size = journal$app_release != null ? journal$app_release.getSize() : 0;
        learnRunner.setJournal$app_release(null);
        learnRunner.setJournalUnsaved$app_release(0);
        learnRunner.setJournalPurgesApplied$app_release(SetsKt.emptySet());
        try {
            learnRunner.getJournalStore().wipe();
            if (!learnRunner.getPurges().getJournalPurges().isEmpty()) {
                learnRunner.getPurges().setJournalPurges(SetsKt.emptySet());
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn could not delete journal: " + e2.getClass().getSimpleName());
            if (!Intrinsics.areEqual(learnRunner.getPurges().getJournalPurges(), SetsKt.setOf(LearnRunner.MARK_ALL))) {
                learnRunner.getPurges().setJournalPurges(SetsKt.setOf(LearnRunner.MARK_ALL));
            }
        }
        if (size > 0) {
            LearnPoolOpsKt.publish(learnRunner, learnRunner.getStatus());
        }
    }

    public static final void journalRemove(LearnRunner learnRunner, final Set<String> packages) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(packages, "packages");
        if (packages.isEmpty()) {
            return;
        }
        NoticeJournal noticeJournalLoadedJournal = loadedJournal(learnRunner);
        if (noticeJournalLoadedJournal == null) {
            if (learnRunner.getPurges().getJournalPurges().containsAll(packages)) {
                return;
            }
            learnRunner.getPurges().setJournalPurges(SetsKt.plus((Set) learnRunner.getPurges().getJournalPurges(), (Iterable) packages));
            return;
        }
        if (noticeJournalLoadedJournal.removePackages(new Function1() { // from class: com.wangzan101.mika.proactive.LearnJournalOpsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnJournalOpsKt.journalRemove$lambda$5(packages, (String) obj));
            }
        })) {
            if (!learnRunner.getPurges().getJournalPurges().containsAll(packages)) {
                learnRunner.getPurges().setJournalPurges(SetsKt.plus((Set) learnRunner.getPurges().getJournalPurges(), (Iterable) packages));
            }
            learnRunner.setJournalPurgesApplied$app_release(SetsKt.plus((Set) learnRunner.getJournalPurgesApplied$app_release(), (Iterable) packages));
            saveJournal(learnRunner);
            return;
        }
        Set<String> set = packages;
        if ((set instanceof Collection) && set.isEmpty()) {
            return;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (learnRunner.getPurges().getJournalPurges().contains((String) it.next())) {
                saveJournal(learnRunner);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean journalRemove$lambda$5(Set set, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !set.contains(it);
    }

    public static final String observed(final LearnRunner learnRunner, final LearnLevel level, final Function1<? super String, ? extends SourceTier> tier) {
        DayDigest dayDigestDay;
        DayDigest dayDigestDay2;
        DayDigest dayDigestDay3;
        LocalTime localTime;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tier, "tier");
        String str = null;
        if (!learnRunner.getOn$app_release().invoke().booleanValue() || learnRunner.getSuspended$app_release().invoke().booleanValue() || level.getIntoTasks().isEmpty()) {
            return null;
        }
        Function1<? super String, Boolean> function1 = new Function1() { // from class: com.wangzan101.mika.proactive.LearnJournalOpsKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnJournalOpsKt.observed$lambda$7(learnRunner, level, tier, (String) obj));
            }
        };
        final long jLongValue = learnRunner.getClock$app_release().invoke().longValue();
        long jDayOf = LearnPoolOpsKt.dayOf(learnRunner, jLongValue);
        DigestPool digestPoolFreshDigest = learnRunner.getDigest$app_release().invoke().booleanValue() ? LearnDigestOpsKt.freshDigest(learnRunner) : null;
        boolean zBooleanValue = learnRunner.getSensitive$app_release().invoke().booleanValue();
        TopicPool topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(learnRunner);
        List<ObservedTopic> listAll = topicPoolLoadedPool != null ? topicPoolLoadedPool.all() : null;
        if (listAll == null) {
            listAll = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listAll) {
            ObservedTopic observedTopic = (ObservedTopic) obj;
            if (zBooleanValue || !observedTopic.getSensitive()) {
                if (observedTopic.retention(jLongValue) >= 0.1d && ObservedContext.INSTANCE.qualifiedTopic(observedTopic, level, function1)) {
                    arrayList.add(obj);
                }
            }
        }
        List<ObservedTopic> listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.proactive.LearnJournalOpsKt$observed$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((ObservedTopic) t2).score(jLongValue)), Double.valueOf(((ObservedTopic) t).score(jLongValue)));
            }
        }), 40);
        ContactPool contactPoolLoadedContacts = LearnPoolOpsKt.loadedContacts(learnRunner);
        List<ObservedContact> listAll2 = contactPoolLoadedContacts != null ? contactPoolLoadedContacts.all() : null;
        if (listAll2 == null) {
            listAll2 = CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listAll2) {
            ObservedContact observedContact = (ObservedContact) obj2;
            if (function1.invoke(observedContact.getPackageName()).booleanValue() && observedContact.getEstablished() && (zBooleanValue || !observedContact.getSensitive())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            ObservedContact observedContact2 = (ObservedContact) obj3;
            if (observedContact2.getUserSet() || observedContact2.retention(jLongValue) >= 0.1d) {
                arrayList3.add(obj3);
            }
        }
        List<ObservedContact> listTake2 = CollectionsKt.take(CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.proactive.LearnJournalOpsKt$observed$$inlined$sortedByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Double.valueOf(((ObservedContact) t2).score(jLongValue)), Double.valueOf(((ObservedContact) t).score(jLongValue)));
            }
        }), 20);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake2, 10));
        for (ObservedContact observedContact3 : listTake2) {
            arrayList4.add(new ObservedContext.Person(observedContact3.getName(), observedContact3.getType() == ContactType.Group, observedContact3.getRelation(), observedContact3.getUserSet()));
        }
        ArrayList arrayList5 = arrayList4;
        if (digestPoolFreshDigest != null && (dayDigestDay3 = digestPoolFreshDigest.day(jDayOf)) != null && (localTime = Instant.ofEpochMilli(dayDigestDay3.getMadeAtMs()).atZone(learnRunner.getZone$app_release().invoke()).toLocalTime()) != null) {
            str = String.format(Locale.ENGLISH, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(localTime.getHour()), Integer.valueOf(localTime.getMinute())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        String str2 = str;
        long jWeekOf = DigestPool.INSTANCE.weekOf(jDayOf) - ((long) 7);
        long jMonthOf = DigestPool.INSTANCE.monthOf(DigestPool.INSTANCE.monthOf(jDayOf) - 1);
        long j = jDayOf - 1;
        DigestPool digestPool = digestPoolFreshDigest;
        return ObservedContext.INSTANCE.render(observed$linesOf(digestPoolFreshDigest, function1, jDayOf), observed$linesOf(digestPoolFreshDigest, function1, j), listTake, arrayList5, str2, observed$earlier(digestPool, function1, SpanKind.Week, jWeekOf, new LongRange(jWeekOf, ((long) 6) + jWeekOf)), observed$earlier(digestPool, function1, SpanKind.Month, jMonthOf, DigestPool.INSTANCE.monthCover(jMonthOf)), (digestPoolFreshDigest == null || (dayDigestDay2 = digestPoolFreshDigest.day(jDayOf)) == null) ? 0 : dayDigestDay2.getLeftOut(), (digestPoolFreshDigest == null || (dayDigestDay = digestPoolFreshDigest.day(j)) == null) ? 0 : dayDigestDay.getLeftOut());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean observed$lambda$7(LearnRunner learnRunner, LearnLevel learnLevel, Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return learnRunner.getEligible$app_release().invoke(it).booleanValue() && learnLevel.getIntoTasks().contains(function1.invoke(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final List<String> observed$linesOf(DigestPool digestPool, Function1<? super String, Boolean> function1, long j) {
        DayDigest dayDigestDay;
        List<DigestLine> lines = (digestPool == null || (dayDigestDay = digestPool.day(j)) == null) ? null : dayDigestDay.getLines();
        if (lines == null) {
            lines = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : lines) {
            DigestLine digestLine = (DigestLine) obj;
            if (!digestLine.getApps().isEmpty()) {
                List<String> apps = digestLine.getApps();
                if (!(apps instanceof Collection) || !apps.isEmpty()) {
                    Iterator<T> it = apps.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (function1.invoke(it.next()).booleanValue());
                }
                arrayList.add(obj);
                break;
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((DigestLine) it2.next()).getText());
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    private static final ObservedContext.Earlier observed$earlier(DigestPool digestPool, Function1<? super String, Boolean> function1, SpanKind spanKind, long j, LongRange longRange) {
        List<DigestLine> listEmptyList;
        SpanDigest spanDigestSpan;
        SpanDigest spanDigestSpan2;
        if (digestPool == null || (spanDigestSpan2 = digestPool.span(spanKind, j)) == null) {
            listEmptyList = null;
        } else {
            if (spanDigestSpan2.getPartial()) {
                spanDigestSpan2 = null;
            }
            if (spanDigestSpan2 != null) {
                listEmptyList = spanDigestSpan2.getLines();
            } else {
                listEmptyList = null;
            }
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            DigestLine digestLine = (DigestLine) obj;
            if (!digestLine.getApps().isEmpty()) {
                List<String> apps = digestLine.getApps();
                if (!(apps instanceof Collection) || !apps.isEmpty()) {
                    Iterator<T> it = apps.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (function1.invoke(it.next()).booleanValue());
                }
                arrayList.add(obj);
                break;
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((DigestLine) it2.next()).getText());
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = !arrayList4.isEmpty() ? arrayList4 : null;
        return arrayList5 != null ? new ObservedContext.Earlier(longRange.getFirst(), longRange.getLast(), arrayList5, (digestPool == null || (spanDigestSpan = digestPool.span(spanKind, j)) == null) ? 0 : spanDigestSpan.getLeftOut()) : null;
    }

    public static final NoticeView notices(final LearnRunner learnRunner, long j, long j2, final LearnLevel level, final Function1<? super String, ? extends SourceTier> tier) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tier, "tier");
        if (!learnRunner.getOn$app_release().invoke().booleanValue() || learnRunner.getSuspended$app_release().invoke().booleanValue() || !learnRunner.getDigest$app_release().invoke().booleanValue() || level.getIntoTasks().isEmpty()) {
            return null;
        }
        Function1 function1 = new Function1() { // from class: com.wangzan101.mika.proactive.LearnJournalOpsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnJournalOpsKt.notices$lambda$23(learnRunner, level, tier, (String) obj));
            }
        };
        NoticeJournal noticeJournalLoadedJournal = loadedJournal(learnRunner);
        if (noticeJournalLoadedJournal == null) {
            return null;
        }
        if (noticeJournalLoadedJournal.expire()) {
            saveJournal(learnRunner);
        }
        DigestPool digestPoolFreshDigest = LearnDigestOpsKt.freshDigest(learnRunner);
        List<DigestNote> listAll = digestPoolFreshDigest != null ? digestPoolFreshDigest.all() : null;
        if (listAll == null) {
            listAll = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listAll) {
            DigestNote digestNote = (DigestNote) obj;
            if (((Boolean) function1.invoke(digestNote.getPackageName())).booleanValue()) {
                long toMs = digestNote.getToMs();
                if (j <= toMs && toMs < j2) {
                    arrayList.add(obj);
                }
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.proactive.LearnJournalOpsKt$notices$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((DigestNote) t).getFromMs()), Long.valueOf(((DigestNote) t2).getFromMs()));
            }
        });
        List<NoticeEntry> listBetween = noticeJournalLoadedJournal.between(j, j2);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listBetween) {
            if (((Boolean) function1.invoke(((NoticeEntry) obj2).getPackageName())).booleanValue()) {
                arrayList2.add(obj2);
            } else {
                arrayList3.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list2) {
            if (learnRunner.getEligible$app_release().invoke(((NoticeEntry) obj3).getPackageName()).booleanValue()) {
                arrayList4.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            hashSet.add(((NoticeEntry) it.next()).getPackageName());
        }
        return new NoticeView(noticeJournalLoadedJournal.getCompleteSinceMs(), list, listSortedWith, hashSet.size(), digestPoolFreshDigest == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean notices$lambda$23(LearnRunner learnRunner, LearnLevel learnLevel, Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return learnRunner.getEligible$app_release().invoke(it).booleanValue() && learnLevel.getIntoTasks().contains(function1.invoke(it));
    }

    public static final RawNotices rawFor(LearnRunner learnRunner, DigestNote note) {
        NoticeJournal noticeJournalLoadedJournal;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(note, "note");
        if (!learnRunner.getOn$app_release().invoke().booleanValue() || !learnRunner.getDigest$app_release().invoke().booleanValue()) {
            return RawNotices.Off.INSTANCE;
        }
        if (!learnRunner.getSuspended$app_release().invoke().booleanValue() && (noticeJournalLoadedJournal = loadedJournal(learnRunner)) != null) {
            if (noticeJournalLoadedJournal.expire()) {
                saveJournal(learnRunner);
            }
            return new RawNotices.Found(noticeJournalLoadedJournal.around(note.getPackageName(), note.getTitle(), note.getFromMs(), note.getToMs()));
        }
        return RawNotices.Unavailable.INSTANCE;
    }
}
