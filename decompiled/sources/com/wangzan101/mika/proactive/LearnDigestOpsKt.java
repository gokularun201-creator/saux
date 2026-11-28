package com.wangzan101.mika.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.proactive.ContactPool;
import com.wangzan101.mika.core.proactive.DayDigest;
import com.wangzan101.mika.core.proactive.DayResult;
import com.wangzan101.mika.core.proactive.DigestData;
import com.wangzan101.mika.core.proactive.DigestLevel;
import com.wangzan101.mika.core.proactive.DigestLine;
import com.wangzan101.mika.core.proactive.DigestNote;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.DigestView;
import com.wangzan101.mika.core.proactive.DigestViewLine;
import com.wangzan101.mika.core.proactive.DigestsView;
import com.wangzan101.mika.core.proactive.LearnLevel;
import com.wangzan101.mika.core.proactive.NoticeDay;
import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.NoticeSpan;
import com.wangzan101.mika.core.proactive.ProactiveCall;
import com.wangzan101.mika.core.proactive.SourceTier;
import com.wangzan101.mika.core.proactive.SpanDigest;
import com.wangzan101.mika.core.proactive.SpanInput;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* JADX INFO: compiled from: LearnDigestOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a2\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0000\u001a\u000e\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\u0002H\u0000\u001a\u000e\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u0002H\u0000\u001a\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0000\u001a\u0014\u0010\u0011\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0016*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0000\u001a\u0014\u0010\u001a\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\tH\u0000\u001a\f\u0010\u001c\u001a\u00020\u0012*\u00020\u0002H\u0000\u001a\u001a\u0010\u001d\u001a\u00020\u0012*\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H\u0000\u001a\"\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0017*\u00020\u00022\u0006\u0010 \u001a\u00020\u0019H\u0000\u001a\u0014\u0010!\u001a\u00020\u0019*\u00020\u00022\u0006\u0010\"\u001a\u00020\u0019H\u0000\u001a\f\u0010#\u001a\u00020\u0012*\u00020\u0002H\u0000\u001a\u0014\u0010$\u001a\u00020\u0012*\u00020\u00022\u0006\u0010\"\u001a\u00020\u0019H\u0000\u001a$\u0010%\u001a\u00020\u0012*\u00020\u00022\u0006\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u000fH\u0000\u001a(\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010**\u00020\u00022\u0006\u0010 \u001a\u00020\u0019H\u0000\u001a\f\u0010+\u001a\u00020\u0012*\u00020\u0002H\u0000\u001a\f\u0010,\u001a\u00020\u0012*\u00020\u0002H\u0000\u001a\u001c\u0010-\u001a\u00020\u0012*\u00020\u00022\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u0019H\u0000\u001a,\u00100\u001a\u00020\u0012*\u00020\u00022\u0006\u0010&\u001a\u00020'2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u000fH\u0000¨\u00061"}, d2 = {"digests", "Lcom/wangzan101/mika/core/proactive/DigestsView;", "Lcom/wangzan101/mika/proactive/LearnRunner;", "which", "Lcom/wangzan101/mika/core/proactive/DigestLevel;", "level", "Lcom/wangzan101/mika/core/proactive/LearnLevel;", "tier", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/proactive/SourceTier;", "freshDigest", "Lcom/wangzan101/mika/core/proactive/DigestPool;", "loadedDigest", "saveDigest", "", "pool", "restoreDigest", "", McpCategory.DATA, "Lcom/wangzan101/mika/core/proactive/DigestData;", "removedOf", "", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/proactive/SpanKind;", "", "deleteNote", "id", "dropDigest", "topicsGone", "ids", "dayToDigest", MainScreenWatch.KEY_NOW, "startOf", "day", "digestToday", "deleteDay", "sendDay", "scope", "Lkotlinx/coroutines/CoroutineScope;", "partial", "spanToDigest", "Lkotlin/Triple;", "digestWeek", "digestMonth", "deleteSpan", "kind", RootControl.KEY_START, "sendSpan", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LearnDigestOpsKt {

    /* JADX INFO: compiled from: LearnDigestOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DigestLevel.values().length];
            try {
                iArr[DigestLevel.Day.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DigestLevel.Week.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DigestLevel.Month.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final DigestsView digests(final LearnRunner learnRunner, DigestLevel which, final LearnLevel level, final Function1<? super String, ? extends SourceTier> tier) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(which, "which");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(tier, "tier");
        if (!learnRunner.getOn$app_release().invoke().booleanValue() || learnRunner.getSuspended$app_release().invoke().booleanValue() || !learnRunner.getDigest$app_release().invoke().booleanValue() || level.getIntoTasks().isEmpty()) {
            return null;
        }
        Function1 function1 = new Function1() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnDigestOpsKt.digests$lambda$0(learnRunner, level, tier, (String) obj));
            }
        };
        DigestPool digestPoolFreshDigest = freshDigest(learnRunner);
        if (digestPoolFreshDigest == null) {
            return null;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        int i = WhenMappings.$EnumSwitchMapping$0[which.ordinal()];
        if (i == 1) {
            List<DayDigest> listDays = digestPoolFreshDigest.days();
            ArrayList arrayList2 = new ArrayList();
            for (DayDigest dayDigest : listDays) {
                DigestView digestViewDigests$view = digests$view(intRef, function1, dayDigest.getDay(), dayDigest.getDay(), dayDigest.getMadeAtMs(), dayDigest.getPartial(), dayDigest.getLines(), dayDigest.getLeftOut());
                if (digestViewDigests$view != null) {
                    arrayList2.add(digestViewDigests$view);
                }
            }
            arrayList = arrayList2;
        } else if (i == 2) {
            List<SpanDigest> listSpans = digestPoolFreshDigest.spans(SpanKind.Week);
            ArrayList arrayList3 = new ArrayList();
            for (SpanDigest spanDigest : listSpans) {
                DigestView digestViewDigests$view2 = digests$view(intRef, function1, spanDigest.getStart(), ((long) 6) + spanDigest.getStart(), spanDigest.getMadeAtMs(), spanDigest.getPartial(), spanDigest.getLines(), spanDigest.getLeftOut());
                if (digestViewDigests$view2 != null) {
                    arrayList3.add(digestViewDigests$view2);
                }
            }
            arrayList = arrayList3;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            List<SpanDigest> listSpans2 = digestPoolFreshDigest.spans(SpanKind.Month);
            ArrayList arrayList4 = new ArrayList();
            for (SpanDigest spanDigest2 : listSpans2) {
                LongRange longRangeMonthCover = DigestPool.INSTANCE.monthCover(spanDigest2.getStart());
                DigestView digestViewDigests$view3 = digests$view(intRef, function1, longRangeMonthCover.getFirst(), longRangeMonthCover.getLast(), spanDigest2.getMadeAtMs(), spanDigest2.getPartial(), spanDigest2.getLines(), spanDigest2.getLeftOut());
                if (digestViewDigests$view3 != null) {
                    arrayList4.add(digestViewDigests$view3);
                }
            }
            arrayList = arrayList4;
        }
        return new DigestsView(arrayList, intRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean digests$lambda$0(LearnRunner learnRunner, LearnLevel learnLevel, Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return learnRunner.getEligible$app_release().invoke(it).booleanValue() && learnLevel.getIntoTasks().contains(function1.invoke(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final DigestView digests$view(Ref.IntRef intRef, Function1<? super String, Boolean> function1, long j, long j2, long j3, boolean z, List<DigestLine> list, int i) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((DigestLine) obj).getApps().isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            List<String> apps = ((DigestLine) obj2).getApps();
            if (!(apps instanceof Collection) || !apps.isEmpty()) {
                Iterator<T> it = apps.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!function1.invoke(it.next()).booleanValue()) {
                            arrayList3.add(obj2);
                        }
                    }
                }
            }
            arrayList2.add(obj2);
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        List list2 = (List) pair.component1();
        intRef.element += ((List) pair.component2()).size();
        if (list2.isEmpty()) {
            return null;
        }
        List<DigestLine> list3 = list2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (DigestLine digestLine : list3) {
            arrayList4.add(new DigestViewLine(digestLine.getText(), digestLine.getApps()));
        }
        return new DigestView(j, j2, j3, z, arrayList4, i);
    }

    public static final DigestPool freshDigest(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        DigestPool digestPoolLoadedDigest = loadedDigest(learnRunner);
        if (digestPoolLoadedDigest == null) {
            return null;
        }
        if (!digestPoolLoadedDigest.expire(LearnPoolOpsKt.dayOf(learnRunner, learnRunner.getClock$app_release().invoke().longValue()))) {
            return digestPoolLoadedDigest;
        }
        saveDigest(learnRunner, digestPoolLoadedDigest);
        return digestPoolLoadedDigest;
    }

    public static final DigestPool loadedDigest(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        DigestPool digestPool = learnRunner.getDigestPool();
        if (digestPool != null) {
            return digestPool;
        }
        try {
            DigestPool digestPool2 = new DigestPool(learnRunner.getDigestStore().load(), null, 2, null);
            learnRunner.setDigestPool$app_release(digestPool2);
            learnRunner.getNotesFlow$app_release().setValue(digestPool2.all());
            learnRunner.getDaysFlow$app_release().setValue(digestPool2.days());
            learnRunner.getWeeksFlow$app_release().setValue(digestPool2.spans(SpanKind.Week));
            learnRunner.getMonthsFlow$app_release().setValue(digestPool2.spans(SpanKind.Month));
            learnRunner.getRemovedFlow$app_release().setValue(removedOf(learnRunner, digestPool2));
            learnRunner.getRemovedDaysFlow$app_release().setValue(digestPool2.removedDays());
            Set<String> digestPurges = learnRunner.getPurges().getDigestPurges();
            if (!digestPurges.isEmpty()) {
                LearnTopicOpsKt.applyDigestPurges(learnRunner, digestPool2, digestPurges);
                learnRunner.setDigestPurgesApplied$app_release(SetsKt.plus((Set) learnRunner.getDigestPurgesApplied$app_release(), (Iterable) digestPurges));
                saveDigest(learnRunner, digestPool2);
            }
            return digestPool2;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn digest unavailable: " + e2.getClass().getSimpleName());
            return null;
        }
    }

    public static final boolean saveDigest(LearnRunner learnRunner, DigestPool pool) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(pool, "pool");
        learnRunner.getNotesFlow$app_release().setValue(pool.all());
        learnRunner.getDaysFlow$app_release().setValue(pool.days());
        learnRunner.getWeeksFlow$app_release().setValue(pool.spans(SpanKind.Week));
        learnRunner.getMonthsFlow$app_release().setValue(pool.spans(SpanKind.Month));
        learnRunner.getRemovedFlow$app_release().setValue(removedOf(learnRunner, pool));
        learnRunner.getRemovedDaysFlow$app_release().setValue(pool.removedDays());
        try {
            learnRunner.getDigestStore().save(pool.data());
            learnRunner.setDigestUnsaved$app_release(false);
            if (!learnRunner.getDigestPurgesApplied$app_release().isEmpty()) {
                learnRunner.getPurges().setDigestPurges(SetsKt.minus((Set) learnRunner.getPurges().getDigestPurges(), (Iterable) learnRunner.getDigestPurgesApplied$app_release()));
                learnRunner.setDigestPurgesApplied$app_release(SetsKt.emptySet());
            }
            return true;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn digest save failed: " + e2.getClass().getSimpleName());
            learnRunner.setDigestUnsaved$app_release(true);
            return false;
        }
    }

    public static final void restoreDigest(LearnRunner learnRunner, DigestData data) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        DigestPool digestPool = new DigestPool(data, null, 2, null);
        learnRunner.setDigestPool$app_release(digestPool);
        learnRunner.getNotesFlow$app_release().setValue(digestPool.all());
        learnRunner.getDaysFlow$app_release().setValue(digestPool.days());
        learnRunner.getWeeksFlow$app_release().setValue(digestPool.spans(SpanKind.Week));
        learnRunner.getMonthsFlow$app_release().setValue(digestPool.spans(SpanKind.Month));
        learnRunner.getRemovedFlow$app_release().setValue(removedOf(learnRunner, digestPool));
        learnRunner.getRemovedDaysFlow$app_release().setValue(digestPool.removedDays());
    }

    public static final Set<Pair<SpanKind, Long>> removedOf(LearnRunner learnRunner, DigestPool pool) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(pool, "pool");
        EnumEntries<SpanKind> entries = SpanKind.getEntries();
        HashSet hashSet = new HashSet();
        for (SpanKind spanKind : entries) {
            Set<Long> setRemovedSpans = pool.removedSpans(spanKind);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setRemovedSpans, 10));
            Iterator<T> it = setRemovedSpans.iterator();
            while (it.hasNext()) {
                arrayList.add(TuplesKt.to(spanKind, Long.valueOf(((Number) it.next()).longValue())));
            }
            CollectionsKt.addAll(hashSet, arrayList);
        }
        return hashSet;
    }

    public static final void deleteNote(LearnRunner learnRunner, String id) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        LearnTopicOpsKt.digestRemove$default(learnRunner, SetsKt.setOf(LearnRunner.MARK_NOTE + id), false, 2, null);
    }

    public static final void dropDigest(LearnRunner learnRunner) {
        Set<String> of;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (learnRunner.getNotesApp() != null || learnRunner.getDayInFlight() != null || learnRunner.getSpanInFlight$app_release() != null) {
            LearnPoolOpsKt.stopRequest(learnRunner);
        }
        learnRunner.setDigestPool$app_release(null);
        learnRunner.setDigestUnsaved$app_release(false);
        learnRunner.setTodayWanted$app_release(false);
        learnRunner.setWeekWanted$app_release(false);
        learnRunner.setMonthWanted$app_release(false);
        learnRunner.getDayTries$app_release().clear();
        learnRunner.getPartialTries$app_release().clear();
        learnRunner.getSpanTries$app_release().clear();
        if (!learnRunner.getNotesFlow$app_release().getValue().isEmpty()) {
            learnRunner.getNotesFlow$app_release().setValue(CollectionsKt.emptyList());
        }
        if (!learnRunner.getDaysFlow$app_release().getValue().isEmpty()) {
            learnRunner.getDaysFlow$app_release().setValue(CollectionsKt.emptyList());
        }
        if (!learnRunner.getWeeksFlow$app_release().getValue().isEmpty()) {
            learnRunner.getWeeksFlow$app_release().setValue(CollectionsKt.emptyList());
        }
        if (!learnRunner.getMonthsFlow$app_release().getValue().isEmpty()) {
            learnRunner.getMonthsFlow$app_release().setValue(CollectionsKt.emptyList());
        }
        if (!learnRunner.getRemovedFlow$app_release().getValue().isEmpty()) {
            learnRunner.getRemovedFlow$app_release().setValue(SetsKt.emptySet());
        }
        if (!learnRunner.getRemovedDaysFlow$app_release().getValue().isEmpty()) {
            learnRunner.getRemovedDaysFlow$app_release().setValue(SetsKt.emptySet());
        }
        learnRunner.setDigestPurgesApplied$app_release(SetsKt.emptySet());
        LearnPurges purges = learnRunner.getPurges();
        try {
            learnRunner.getDigestStore().wipe();
            of = SetsKt.emptySet();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn could not delete digest: " + e2.getClass().getSimpleName());
            of = SetsKt.setOf(LearnRunner.MARK_ALL);
        }
        purges.setDigestPurges(of);
    }

    public static final void topicsGone(LearnRunner learnRunner, Set<String> ids) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (ids.isEmpty()) {
            return;
        }
        learnRunner.getBuffer().forgetTopics(ids);
        ContactPool contactPool = learnRunner.getContactPool();
        if (!(contactPool == null && (contactPool = LearnPoolOpsKt.loadedContacts(learnRunner)) == null) && contactPool.forgetTopics(ids)) {
            LearnPoolOpsKt.saveContacts(learnRunner, contactPool);
        }
    }

    public static final Pair<Long, Boolean> dayToDigest(final LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (!learnRunner.getDigest$app_release().invoke().booleanValue()) {
            DigestPool digestPool = learnRunner.getDigestPool();
            if (digestPool != null && digestPool.expire(LearnPoolOpsKt.dayOf(learnRunner, j))) {
                saveDigest(learnRunner, digestPool);
            }
            return null;
        }
        DigestPool digestPoolFreshDigest = freshDigest(learnRunner);
        if (digestPoolFreshDigest == null) {
            return null;
        }
        long jDayOf = LearnPoolOpsKt.dayOf(learnRunner, j);
        if (learnRunner.getTodayWanted()) {
            if (!digestPoolFreshDigest.dayInput(jDayOf).isEmpty()) {
                return TuplesKt.to(Long.valueOf(jDayOf), true);
            }
            learnRunner.setTodayWanted$app_release(false);
        }
        final NoticeJournal journal = learnRunner.getJournal();
        Long lDueDay = digestPoolFreshDigest.dueDay(jDayOf, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnDigestOpsKt.dayToDigest$lambda$14(learnRunner, journal, ((Long) obj).longValue()));
            }
        });
        if (lDueDay != null) {
            return TuplesKt.to(Long.valueOf(lDueDay.longValue()), false);
        }
        Integer num = learnRunner.getPartialTries$app_release().get(Long.valueOf(jDayOf));
        if ((num != null ? num.intValue() : 0) >= 3 || !digestPoolFreshDigest.todayAutoDue(jDayOf, j)) {
            return null;
        }
        return TuplesKt.to(Long.valueOf(jDayOf), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dayToDigest$lambda$14(LearnRunner learnRunner, NoticeJournal noticeJournal, long j) {
        Integer num = learnRunner.getDayTries$app_release().get(Long.valueOf(j));
        if ((num != null ? num.intValue() : 0) < 3) {
            return noticeJournal == null || !noticeJournal.hasPending(startOf(learnRunner, j), startOf(learnRunner, j + 1), learnRunner.getEligible$app_release());
        }
        return false;
    }

    public static final long startOf(LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        return LocalDate.ofEpochDay(j).atStartOfDay(learnRunner.getZone$app_release().invoke()).toInstant().toEpochMilli();
    }

    public static final void digestToday(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (learnRunner.getOn$app_release().invoke().booleanValue() && !learnRunner.getSuspended$app_release().invoke().booleanValue() && learnRunner.getDigest$app_release().invoke().booleanValue()) {
            learnRunner.setTodayWanted$app_release(true);
            learnRunner.setHoldUntilMs$app_release(0L);
            if (learnRunner.getHost() != null) {
                LearnDistillKt.evaluate(learnRunner);
            }
        }
    }

    public static final void deleteDay(LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (loadedDigest(learnRunner) == null) {
            return;
        }
        Long dayInFlight = learnRunner.getDayInFlight();
        if (dayInFlight != null && dayInFlight.longValue() == j) {
            LearnPoolOpsKt.stopRequest(learnRunner);
        }
        if (j == LearnPoolOpsKt.dayOf(learnRunner, learnRunner.getClock$app_release().invoke().longValue())) {
            learnRunner.setTodayWanted$app_release(false);
        }
        LearnTopicOpsKt.digestRemove$default(learnRunner, SetsKt.setOf(LearnRunner.MARK_DAY + j), false, 2, null);
    }

    public static final void sendDay(final LearnRunner learnRunner, CoroutineScope scope, final long j, final boolean z) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        final DigestPool digestPoolLoadedDigest = loadedDigest(learnRunner);
        if (digestPoolLoadedDigest == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.StoreUnavailable);
            return;
        }
        if (learnRunner.getConsent$app_release().invoke() == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.NeedsConsent);
            return;
        }
        final List<DigestNote> listDayInput = digestPoolLoadedDigest.dayInput(j);
        if (listDayInput.isEmpty()) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Idle);
        } else {
            LearnDigestSendKt.sendRollup(learnRunner, scope, "day digest", ProactiveCall.Day, digestPoolLoadedDigest, new Function0() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LearnDigestOpsKt.sendDay$lambda$16(learnRunner, j, z);
                }
            }, new AnonymousClass2(listDayInput, learnRunner, null), new Function1() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LearnDigestOpsKt.sendDay$lambda$17(digestPoolLoadedDigest, j, listDayInput, learnRunner, z, (DayResult.Done) obj);
                }
            }, new Function0() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LearnDigestOpsKt.sendDay$lambda$19(z, learnRunner, j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendDay$lambda$16(LearnRunner learnRunner, long j, boolean z) {
        learnRunner.setDayInFlight$app_release(Long.valueOf(j));
        if (z) {
            learnRunner.setTodayWanted$app_release(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnDigestOpsKt$sendDay$2, reason: invalid class name */
    /* JADX INFO: compiled from: LearnDigestOps.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/proactive/DayResult;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "lang", "", CompressorStreamFactory.Z, "Ljava/time/ZoneId;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.LearnDigestOpsKt$sendDay$2", f = "LearnDigestOps.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function4<ChatModel, String, ZoneId, Continuation<? super DayResult>, Object> {
        final /* synthetic */ List<DigestNote> $input;
        final /* synthetic */ LearnRunner $this_sendDay;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<DigestNote> list, LearnRunner learnRunner, Continuation<? super AnonymousClass2> continuation) {
            super(4, continuation);
            this.$input = list;
            this.$this_sendDay = learnRunner;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(ChatModel chatModel, String str, ZoneId zoneId, Continuation<? super DayResult> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$input, this.$this_sendDay, continuation);
            anonymousClass2.L$0 = chatModel;
            anonymousClass2.L$1 = str;
            anonymousClass2.L$2 = zoneId;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChatModel chatModel = (ChatModel) this.L$0;
                String str = (String) this.L$1;
                ZoneId zoneId = (ZoneId) this.L$2;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                obj = new NoticeDay(chatModel, str, 0L, 4, null).digest(this.$input, zoneId, this.$this_sendDay.getAppLabel$app_release(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sendDay$lambda$17(DigestPool digestPool, long j, List list, LearnRunner learnRunner, boolean z, DayResult.Done it) {
        String brief;
        List<DigestLine> lines;
        Intrinsics.checkNotNullParameter(it, "it");
        digestPool.setDay(j, list, it.getLines(), learnRunner.getClock$app_release().invoke().longValue(), z, it.getBrief());
        int size = list.size();
        DayDigest dayDigestDay = digestPool.day(j);
        boolean z2 = false;
        int size2 = (dayDigestDay == null || (lines = dayDigestDay.getLines()) == null) ? 0 : lines.size();
        DayDigest dayDigestDay2 = digestPool.day(j);
        if (dayDigestDay2 != null && (brief = dayDigestDay2.getBrief()) != null && brief.length() > 0) {
            z2 = true;
        }
        return size + " notes, " + size2 + " lines, partial=" + z + ", brief=" + z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendDay$lambda$19(boolean z, LearnRunner learnRunner, long j) {
        HashMap<Long, Integer> partialTries$app_release = z ? learnRunner.getPartialTries$app_release() : learnRunner.getDayTries$app_release();
        HashMap<Long, Integer> map = partialTries$app_release;
        Long lValueOf = Long.valueOf(j);
        Integer num = partialTries$app_release.get(Long.valueOf(j));
        map.put(lValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        return Unit.INSTANCE;
    }

    public static final Triple<SpanKind, Long, Boolean> spanToDigest(final LearnRunner learnRunner, long j) {
        final DigestPool digestPoolLoadedDigest;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (!learnRunner.getDigest$app_release().invoke().booleanValue() || (digestPoolLoadedDigest = loadedDigest(learnRunner)) == null) {
            return null;
        }
        final long jDayOf = LearnPoolOpsKt.dayOf(learnRunner, j);
        final NoticeJournal journal = learnRunner.getJournal();
        if (learnRunner.getWeekWanted()) {
            long jWeekOf = DigestPool.INSTANCE.weekOf(jDayOf);
            if (!digestPoolLoadedDigest.spanInput(SpanKind.Week, jWeekOf, true).isEmpty()) {
                return new Triple<>(SpanKind.Week, Long.valueOf(jWeekOf), true);
            }
            learnRunner.setWeekWanted$app_release(false);
        }
        Long lSpanToDigest$auto = spanToDigest$auto(digestPoolLoadedDigest, j, learnRunner, SpanKind.Week, new Function0() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LearnDigestOpsKt.spanToDigest$lambda$23(digestPoolLoadedDigest, jDayOf, learnRunner, journal);
            }
        });
        if (lSpanToDigest$auto != null) {
            return new Triple<>(SpanKind.Week, Long.valueOf(lSpanToDigest$auto.longValue()), false);
        }
        if (learnRunner.getMonthWanted()) {
            long jMonthOf = DigestPool.INSTANCE.monthOf(jDayOf);
            if (!digestPoolLoadedDigest.spanInput(SpanKind.Month, jMonthOf, true).isEmpty()) {
                return new Triple<>(SpanKind.Month, Long.valueOf(jMonthOf), true);
            }
            learnRunner.setMonthWanted$app_release(false);
        }
        Long lSpanToDigest$auto2 = spanToDigest$auto(digestPoolLoadedDigest, j, learnRunner, SpanKind.Month, new Function0() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LearnDigestOpsKt.spanToDigest$lambda$27(digestPoolLoadedDigest, jDayOf, learnRunner);
            }
        });
        if (lSpanToDigest$auto2 != null) {
            return new Triple<>(SpanKind.Month, Long.valueOf(lSpanToDigest$auto2.longValue()), false);
        }
        return null;
    }

    private static final boolean spanToDigest$given(LearnRunner learnRunner, SpanKind spanKind, long j) {
        Integer num = learnRunner.getSpanTries$app_release().get(TuplesKt.to(spanKind, Long.valueOf(j)));
        return (num != null ? num.intValue() : 0) >= 3;
    }

    private static final Long spanToDigest$auto(DigestPool digestPool, long j, LearnRunner learnRunner, SpanKind spanKind, Function0<Long> function0) {
        Long lInvoke;
        for (int i = 0; i < 64 && (lInvoke = function0.invoke()) != null; i++) {
            long jLongValue = lInvoke.longValue();
            if (!digestPool.spanInput(spanKind, jLongValue, false).isEmpty()) {
                return Long.valueOf(jLongValue);
            }
            digestPool.setSpan(spanKind, jLongValue, CollectionsKt.emptyList(), CollectionsKt.emptyList(), j, false, (64 & 64) != 0 ? null : null);
            saveDigest(learnRunner, digestPool);
            Function1<String, Unit> log$app_release = learnRunner.getLog$app_release();
            String lowerCase = spanKind.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            log$app_release.invoke(lowerCase + " digest: nothing to merge, recorded empty");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long spanToDigest$lambda$23(DigestPool digestPool, long j, final LearnRunner learnRunner, final NoticeJournal noticeJournal) {
        return digestPool.dueWeek(j, new Function2() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(LearnDigestOpsKt.spanToDigest$lambda$23$lambda$21(learnRunner, noticeJournal, ((Long) obj).longValue(), ((Boolean) obj2).booleanValue()));
            }
        }, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnDigestOpsKt.spanToDigest$lambda$23$lambda$22(learnRunner, ((Long) obj).longValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    public static final boolean spanToDigest$lambda$23$lambda$21(LearnRunner learnRunner, NoticeJournal noticeJournal, long j, boolean z) {
        if (z) {
            Integer num = learnRunner.getDayTries$app_release().get(Long.valueOf(j));
            if ((num != null ? num.intValue() : 0) >= 3) {
                return noticeJournal != null ? false : false;
            }
        } else if (noticeJournal != null || !noticeJournal.hasPending(startOf(learnRunner, j), startOf(learnRunner, j + 1), learnRunner.getEligible$app_release())) {
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean spanToDigest$lambda$23$lambda$22(LearnRunner learnRunner, long j) {
        return spanToDigest$given(learnRunner, SpanKind.Week, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long spanToDigest$lambda$27(DigestPool digestPool, long j, final LearnRunner learnRunner) {
        return digestPool.dueMonth(j, new Function2() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(LearnDigestOpsKt.spanToDigest$lambda$27$lambda$25(learnRunner, ((Long) obj).longValue(), ((Boolean) obj2).booleanValue()));
            }
        }, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(LearnDigestOpsKt.spanToDigest$lambda$27$lambda$26(learnRunner, ((Long) obj).longValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean spanToDigest$lambda$27$lambda$25(LearnRunner learnRunner, long j, boolean z) {
        return z && !spanToDigest$given(learnRunner, SpanKind.Week, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean spanToDigest$lambda$27$lambda$26(LearnRunner learnRunner, long j) {
        return spanToDigest$given(learnRunner, SpanKind.Month, j);
    }

    public static final void digestWeek(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (learnRunner.getOn$app_release().invoke().booleanValue() && !learnRunner.getSuspended$app_release().invoke().booleanValue() && learnRunner.getDigest$app_release().invoke().booleanValue()) {
            DigestPool digestPoolLoadedDigest = loadedDigest(learnRunner);
            if (digestPoolLoadedDigest != null && digestPoolLoadedDigest.todayStale(LearnPoolOpsKt.dayOf(learnRunner, learnRunner.getClock$app_release().invoke().longValue()))) {
                learnRunner.setTodayWanted$app_release(true);
            }
            learnRunner.setWeekWanted$app_release(true);
            learnRunner.setHoldUntilMs$app_release(0L);
            if (learnRunner.getHost() != null) {
                LearnDistillKt.evaluate(learnRunner);
            }
        }
    }

    public static final void digestMonth(LearnRunner learnRunner) {
        Set<Long> setRemovedSpans;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        if (learnRunner.getOn$app_release().invoke().booleanValue() && !learnRunner.getSuspended$app_release().invoke().booleanValue() && learnRunner.getDigest$app_release().invoke().booleanValue()) {
            long jDayOf = LearnPoolOpsKt.dayOf(learnRunner, learnRunner.getClock$app_release().invoke().longValue());
            DigestPool digestPoolLoadedDigest = loadedDigest(learnRunner);
            if (digestPoolLoadedDigest != null && digestPoolLoadedDigest.todayStale(jDayOf)) {
                learnRunner.setTodayWanted$app_release(true);
            }
            long jWeekOf = DigestPool.INSTANCE.weekOf(jDayOf);
            if (DigestPool.INSTANCE.monthOfWeek(jWeekOf) == DigestPool.INSTANCE.monthOf(jDayOf) && (digestPoolLoadedDigest == null || (setRemovedSpans = digestPoolLoadedDigest.removedSpans(SpanKind.Week)) == null || !setRemovedSpans.contains(Long.valueOf(jWeekOf)))) {
                learnRunner.setWeekWanted$app_release(true);
            }
            learnRunner.setMonthWanted$app_release(true);
            learnRunner.setHoldUntilMs$app_release(0L);
            if (learnRunner.getHost() != null) {
                LearnDistillKt.evaluate(learnRunner);
            }
        }
    }

    public static final void deleteSpan(LearnRunner learnRunner, SpanKind kind, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (loadedDigest(learnRunner) == null) {
            return;
        }
        if (Intrinsics.areEqual(learnRunner.getSpanInFlight$app_release(), TuplesKt.to(kind, Long.valueOf(j)))) {
            LearnPoolOpsKt.stopRequest(learnRunner);
        }
        long jDayOf = LearnPoolOpsKt.dayOf(learnRunner, learnRunner.getClock$app_release().invoke().longValue());
        if (kind == SpanKind.Week && j == DigestPool.INSTANCE.weekOf(jDayOf)) {
            learnRunner.setWeekWanted$app_release(false);
        }
        if (kind == SpanKind.Month && j == DigestPool.INSTANCE.monthOf(jDayOf)) {
            learnRunner.setMonthWanted$app_release(false);
        }
        LearnTopicOpsKt.digestRemove$default(learnRunner, SetsKt.setOf((kind == SpanKind.Week ? LearnRunner.MARK_WEEK : LearnRunner.MARK_MONTH) + j), false, 2, null);
    }

    public static final void sendSpan(final LearnRunner learnRunner, CoroutineScope scope, final SpanKind kind, final long j, final boolean z) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(kind, "kind");
        final DigestPool digestPoolLoadedDigest = loadedDigest(learnRunner);
        if (digestPoolLoadedDigest == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.StoreUnavailable);
            return;
        }
        if (learnRunner.getConsent$app_release().invoke() == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.NeedsConsent);
            return;
        }
        final List<SpanInput> listSpanInput = digestPoolLoadedDigest.spanInput(kind, j, z);
        if (listSpanInput.isEmpty()) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Idle);
            return;
        }
        String lowerCase = kind.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        LearnDigestSendKt.sendRollup(learnRunner, scope, lowerCase + " digest", ProactiveCall.Span, digestPoolLoadedDigest, new Function0() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LearnDigestOpsKt.sendSpan$lambda$29(learnRunner, kind, j, z);
            }
        }, new C15682(kind, j, listSpanInput, learnRunner, null), new Function1() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LearnDigestOpsKt.sendSpan$lambda$30(digestPoolLoadedDigest, kind, j, listSpanInput, learnRunner, z, (DayResult.Done) obj);
            }
        }, new Function0() { // from class: com.wangzan101.mika.proactive.LearnDigestOpsKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LearnDigestOpsKt.sendSpan$lambda$31(learnRunner, kind, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendSpan$lambda$29(LearnRunner learnRunner, SpanKind spanKind, long j, boolean z) {
        learnRunner.setSpanInFlight$app_release(TuplesKt.to(spanKind, Long.valueOf(j)));
        if (z) {
            if (spanKind == SpanKind.Week) {
                learnRunner.setWeekWanted$app_release(false);
            } else {
                learnRunner.setMonthWanted$app_release(false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.LearnDigestOpsKt$sendSpan$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LearnDigestOps.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/proactive/DayResult;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "lang", "", "<unused var>", "Ljava/time/ZoneId;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.proactive.LearnDigestOpsKt$sendSpan$2", f = "LearnDigestOps.kt", i = {}, l = {335}, m = "invokeSuspend", n = {}, s = {})
    static final class C15682 extends SuspendLambda implements Function4<ChatModel, String, ZoneId, Continuation<? super DayResult>, Object> {
        final /* synthetic */ List<SpanInput> $input;
        final /* synthetic */ SpanKind $kind;
        final /* synthetic */ long $start;
        final /* synthetic */ LearnRunner $this_sendSpan;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15682(SpanKind spanKind, long j, List<SpanInput> list, LearnRunner learnRunner, Continuation<? super C15682> continuation) {
            super(4, continuation);
            this.$kind = spanKind;
            this.$start = j;
            this.$input = list;
            this.$this_sendSpan = learnRunner;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(ChatModel chatModel, String str, ZoneId zoneId, Continuation<? super DayResult> continuation) {
            C15682 c15682 = new C15682(this.$kind, this.$start, this.$input, this.$this_sendSpan, continuation);
            c15682.L$0 = chatModel;
            c15682.L$1 = str;
            return c15682.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 1;
                obj = new NoticeSpan((ChatModel) this.L$0, (String) this.L$1, 0L, 4, null).digest(this.$kind, this.$start, this.$input, this.$this_sendSpan.getAppLabel$app_release(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sendSpan$lambda$30(DigestPool digestPool, SpanKind spanKind, long j, List list, LearnRunner learnRunner, boolean z, DayResult.Done it) {
        String brief;
        List<DigestLine> lines;
        Intrinsics.checkNotNullParameter(it, "it");
        digestPool.setSpan(spanKind, j, list, it.getLines(), learnRunner.getClock$app_release().invoke().longValue(), z, it.getBrief());
        int size = list.size();
        SpanDigest spanDigestSpan = digestPool.span(spanKind, j);
        boolean z2 = false;
        int size2 = (spanDigestSpan == null || (lines = spanDigestSpan.getLines()) == null) ? 0 : lines.size();
        SpanDigest spanDigestSpan2 = digestPool.span(spanKind, j);
        if (spanDigestSpan2 != null && (brief = spanDigestSpan2.getBrief()) != null && brief.length() > 0) {
            z2 = true;
        }
        return size + " lines in, " + size2 + " lines, partial=" + z + ", brief=" + z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendSpan$lambda$31(LearnRunner learnRunner, SpanKind spanKind, long j) {
        HashMap<Pair<SpanKind, Long>, Integer> spanTries$app_release = learnRunner.getSpanTries$app_release();
        Pair<SpanKind, Long> pair = TuplesKt.to(spanKind, Long.valueOf(j));
        Integer num = learnRunner.getSpanTries$app_release().get(TuplesKt.to(spanKind, Long.valueOf(j)));
        spanTries$app_release.put(pair, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        return Unit.INSTANCE;
    }
}
