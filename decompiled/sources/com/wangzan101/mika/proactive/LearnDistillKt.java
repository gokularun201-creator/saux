package com.wangzan101.mika.proactive;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.proactive.ContactDrop;
import com.wangzan101.mika.core.proactive.ContactPool;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.ExistingTopic;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.core.proactive.LearnDrop;
import com.wangzan101.mika.core.proactive.LearnEvent;
import com.wangzan101.mika.core.proactive.LearnResult;
import com.wangzan101.mika.core.proactive.LearnTuning;
import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import com.wangzan101.mika.core.proactive.ProactiveCall;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.core.proactive.TargetedModel;
import com.wangzan101.mika.core.proactive.TopicPool;
import com.wangzan101.mika.core.proactive.TriageConsent;
import com.wangzan101.mika.core.proactive.TriageGate;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: LearnDistill.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u001c\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a$\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0014\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0014\u0010\u0015\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¨\u0006\u0016"}, d2 = {"evaluate", "", "Lcom/wangzan101/mika/proactive/LearnRunner;", "unlockedForSure", "", "evaluateOrThrow", "send", "scope", "Lkotlinx/coroutines/CoroutineScope;", "packageName", "", "applyResult", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/proactive/TopicPool;", "result", "Lcom/wangzan101/mika/core/proactive/LearnResult$Learned;", "dropBatch", MainScreenWatch.KEY_NOW, "", "keepBatch", "failed", "held", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LearnDistillKt {

    /* JADX INFO: compiled from: LearnDistill.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TriageGate.values().length];
            try {
                iArr[TriageGate.NoModel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TriageGate.NeedsConsent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void evaluate(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        try {
            evaluateOrThrow(learnRunner);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn evaluate failed: " + e2.getClass().getSimpleName());
            if (learnRunner.getInFlight() == null && !learnRunner.getBuffer().sending().isEmpty()) {
                keepBatch(learnRunner, learnRunner.getClock$app_release().invoke().longValue());
            }
            if (learnRunner.getInFlight() == null || !unlockedForSure(learnRunner)) {
                LearnPoolOpsKt.stopAndPublish(learnRunner, LearnStatus.Idle);
            } else {
                LearnPoolOpsKt.publish(learnRunner, LearnStatus.Sending);
            }
        }
    }

    public static final boolean unlockedForSure(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        try {
            return !learnRunner.getReadLocked$app_release().invoke().booleanValue();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    public static final void evaluateOrThrow(LearnRunner learnRunner) {
        boolean z;
        NoticeJournal journal;
        String strDue;
        DigestPool digestPool;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        CoroutineScope host = learnRunner.getHost();
        if (host == null) {
            return;
        }
        if (!learnRunner.getOn$app_release().invoke().booleanValue()) {
            LearnPoolOpsKt.stopAndPublish(learnRunner, LearnStatus.Off);
            return;
        }
        if (learnRunner.getSuspended$app_release().invoke().booleanValue()) {
            LearnPoolOpsKt.stopAndPublish(learnRunner, LearnStatus.Suspended);
            return;
        }
        if (learnRunner.getReadLocked$app_release().invoke().booleanValue()) {
            LearnPoolOpsKt.stopAndPublish(learnRunner, LearnStatus.Locked);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[TriageGate.INSTANCE.of(true, learnRunner.getConsent$app_release().invoke(), learnRunner.getHooks().getTarget().invoke()).ordinal()];
        if (i == 1) {
            LearnPoolOpsKt.stopAndPublish(learnRunner, LearnStatus.NoModel);
            return;
        }
        if (i == 2) {
            LearnPoolOpsKt.stopAndPublish(learnRunner, LearnStatus.NeedsConsent);
            return;
        }
        if (learnRunner.getInFlight() != null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Sending);
            return;
        }
        if (learnRunner.getDigestUnsaved() && (digestPool = learnRunner.getDigestPool()) != null) {
            LearnDigestOpsKt.saveDigest(learnRunner, digestPool);
        }
        if (learnRunner.getDigest$app_release().invoke().booleanValue()) {
            NoticeJournal noticeJournalLoadedJournal = LearnJournalOpsKt.loadedJournal(learnRunner);
            z = (noticeJournalLoadedJournal != null ? noticeJournalLoadedJournal.getPendingCount() : 0) > 0;
        }
        long jLongValue = learnRunner.getClock$app_release().invoke().longValue();
        Pair<Long, Boolean> pairDayToDigest = LearnDigestOpsKt.dayToDigest(learnRunner, jLongValue);
        Triple<SpanKind, Long, Boolean> tripleSpanToDigest = pairDayToDigest == null ? LearnDigestOpsKt.spanToDigest(learnRunner, jLongValue) : null;
        if (learnRunner.getBuffer().getPendingCount() == 0 && !z && pairDayToDigest == null && tripleSpanToDigest == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Idle);
            return;
        }
        if (learnRunner.getHooks().getBusy().getValue().booleanValue()) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Busy);
            return;
        }
        if (!LearnPoolOpsKt.budgetLeft(learnRunner, jLongValue)) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.BudgetUsedUp);
            return;
        }
        if (held(learnRunner, jLongValue)) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Waiting);
            return;
        }
        if (learnRunner.getSlot().heldByOther(learnRunner)) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Waiting);
            return;
        }
        String strDue2 = learnRunner.getBuffer().due(jLongValue, learnRunner.getEligible$app_release());
        if (strDue2 != null) {
            send(learnRunner, host, strDue2);
            return;
        }
        if (learnRunner.getDigestUnsaved() && (z || pairDayToDigest != null || tripleSpanToDigest != null)) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.StoreUnavailable);
            return;
        }
        if (z && (journal = learnRunner.getJournal()) != null && (strDue = journal.due(jLongValue, learnRunner.getEligible$app_release(), 20, 7200000L)) != null) {
            LearnDigestSendKt.sendNotes(learnRunner, host, strDue);
            return;
        }
        if (pairDayToDigest != null) {
            LearnDigestOpsKt.sendDay(learnRunner, host, pairDayToDigest.component1().longValue(), pairDayToDigest.component2().booleanValue());
        } else if (tripleSpanToDigest != null) {
            LearnDigestOpsKt.sendSpan(learnRunner, host, tripleSpanToDigest.component1(), tripleSpanToDigest.component2().longValue(), tripleSpanToDigest.component3().booleanValue());
        } else {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Waiting);
        }
    }

    public static final void send(LearnRunner learnRunner, CoroutineScope scope, String packageName) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        TopicPool topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(learnRunner);
        if (topicPoolLoadedPool == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.StoreUnavailable);
            return;
        }
        TriageConsent triageConsentInvoke = learnRunner.getConsent$app_release().invoke();
        if (triageConsentInvoke == null) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.NeedsConsent);
            return;
        }
        List<LearnEvent> listBegin = learnRunner.getBuffer().begin(packageName);
        if (listBegin.isEmpty()) {
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Idle);
            return;
        }
        try {
            TargetedModel targetedModelInvoke = learnRunner.getHooks().getModel().invoke(ProactiveCall.Learn);
            if (targetedModelInvoke == null) {
                learnRunner.getBuffer().abort();
                LearnPoolOpsKt.publish(learnRunner, LearnStatus.NoModel);
                return;
            }
            if (!triageConsentInvoke.covers(targetedModelInvoke.getTarget())) {
                learnRunner.getBuffer().abort();
                learnRunner.getLog$app_release().invoke("learn not sent: target is not the consented one");
                LearnPoolOpsKt.publish(learnRunner, LearnStatus.NeedsConsent);
                return;
            }
            ChatModel model = targetedModelInvoke.getModel();
            long jLongValue = learnRunner.getClock$app_release().invoke().longValue();
            boolean zBooleanValue = learnRunner.getSensitive$app_release().invoke().booleanValue();
            List<ObservedTopic> listStrongest$default = TopicPool.strongest$default(topicPoolLoadedPool, jLongValue, 0, zBooleanValue, packageName, 2, null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listStrongest$default, 10));
            for (ObservedTopic observedTopic : listStrongest$default) {
                arrayList.add(new ExistingTopic(observedTopic.getId(), observedTopic.getKind(), observedTopic.getLabel()));
            }
            ArrayList arrayList2 = arrayList;
            boolean z = LearnPoolOpsKt.loadedContacts(learnRunner) != null;
            String strInvoke = learnRunner.getLanguage$app_release().invoke();
            LearnPoolOpsKt.bump(learnRunner, packageName, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDistillKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LearnDistillKt.send$lambda$5((LearnFeed) obj);
                }
            });
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Sending);
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(scope, null, CoroutineStart.LAZY, new LearnDistillKt$send$job$1(model, strInvoke, zBooleanValue, z, packageName, listBegin, arrayList2, learnRunner, topicPoolLoadedPool, triageConsentInvoke, null), 1, null);
            learnRunner.getSlot().take(learnRunner);
            learnRunner.setInFlight$app_release(jobLaunch$default);
            jobLaunch$default.start();
        } catch (Exception e) {
            learnRunner.getLog$app_release().invoke("learn model unavailable: " + e.getClass().getSimpleName());
            keepBatch(learnRunner, learnRunner.getClock$app_release().invoke().longValue());
            LearnPoolOpsKt.publish(learnRunner, LearnStatus.Waiting);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnFeed send$lambda$5(LearnFeed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((254 & 1) != 0 ? it.captured : 0, (254 & 2) != 0 ? it.distilled : 0, (254 & 4) != 0 ? it.batches : it.getBatches() + 1, (254 & 8) != 0 ? it.failed : 0, (254 & 16) != 0 ? it.accepted : 0, (254 & 32) != 0 ? it.dropped : null, (254 & 64) != 0 ? it.contactsAccepted : 0, (254 & 128) != 0 ? it.contactDropped : null);
    }

    public static final void applyResult(LearnRunner learnRunner, TopicPool p, String packageName, final LearnResult.Learned result) throws NoSuchAlgorithmException {
        List<LearnEvent> list;
        long j;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(result, "result");
        List<LearnEvent> listSending = learnRunner.getBuffer().sending();
        long jLongValue = learnRunner.getClock$app_release().invoke().longValue();
        final TopicPool.Applied appliedApply = p.apply(packageName, listSending, result.getSignals(), jLongValue, learnRunner.getZone$app_release().invoke(), learnRunner.getSensitive$app_release().invoke().booleanValue());
        LearnPoolOpsKt.save(learnRunner, p);
        final HashMap map = new HashMap(result.getContactDropped());
        final Ref.IntRef intRef = new Ref.IntRef();
        ContactPool contactPoolLoadedContacts = LearnPoolOpsKt.loadedContacts(learnRunner);
        if (contactPoolLoadedContacts != null) {
            list = listSending;
            ContactPool.Applied appliedApply2 = contactPoolLoadedContacts.apply(listSending, result.getContacts(), appliedApply.getByEvent(), jLongValue, learnRunner.getZone$app_release().invoke(), (64 & 32) != 0 ? false : learnRunner.getSensitive$app_release().invoke().booleanValue(), (64 & 64) != 0 ? LearnTuning.INSTANCE.getCONTACT_ID() : null);
            for (Map.Entry<ContactDrop, Integer> entry : appliedApply2.getDropped().entrySet()) {
                ContactDrop key = entry.getKey();
                int iIntValue = entry.getValue().intValue();
                HashMap map2 = map;
                Integer num = (Integer) map.get(key);
                map2.put(key, Integer.valueOf((num != null ? num.intValue() : 0) + iIntValue));
            }
            intRef.element = appliedApply2.getAccepted();
            List<ObservedTopic> listAll = p.all();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAll, 10));
            Iterator<T> it = listAll.iterator();
            while (it.hasNext()) {
                arrayList.add(((ObservedTopic) it.next()).getId());
            }
            j = jLongValue;
            if (contactPoolLoadedContacts.maintain(j, CollectionsKt.toSet(arrayList)) || appliedApply2.getChanged()) {
                LearnPoolOpsKt.saveContacts(learnRunner, contactPoolLoadedContacts);
            }
        } else {
            if (!result.getContacts().isEmpty()) {
                HashMap map3 = map;
                ContactDrop contactDrop = ContactDrop.Off;
                Integer num2 = (Integer) map.get(ContactDrop.Off);
                map3.put(contactDrop, Integer.valueOf((num2 != null ? num2.intValue() : 0) + result.getContacts().size()));
            }
            j = jLongValue;
            list = listSending;
        }
        LearnBuffer buffer = learnRunner.getBuffer();
        Map<Integer, Set<String>> byEvent = appliedApply.getByEvent();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(byEvent.size()));
        Iterator<T> it2 = byEvent.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            linkedHashMap.put(Long.valueOf(list.get(((Number) entry2.getKey()).intValue()).getSeq()), entry2.getValue());
        }
        buffer.finish(linkedHashMap);
        learnRunner.setLastDistilledAtMs$app_release(Long.valueOf(j));
        final List<LearnEvent> list2 = list;
        LearnPoolOpsKt.bump(learnRunner, packageName, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDistillKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LearnDistillKt.applyResult$lambda$11(result, appliedApply, map, list2, intRef, (LearnFeed) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnFeed applyResult$lambda$11(LearnResult.Learned learned, TopicPool.Applied applied, HashMap map, List list, Ref.IntRef intRef, LearnFeed f) {
        Intrinsics.checkNotNullParameter(f, "f");
        HashMap map2 = new HashMap(f.getDropped());
        Iterator<Map.Entry<LearnDrop, Integer>> it = learned.getDropped().entrySet().iterator();
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<LearnDrop, Integer> next = it.next();
            LearnDrop key = next.getKey();
            int iIntValue2 = next.getValue().intValue();
            HashMap map3 = map2;
            Integer num = (Integer) map2.get(key);
            if (num != null) {
                iIntValue = num.intValue();
            }
            map3.put(key, Integer.valueOf(iIntValue + iIntValue2));
        }
        if (applied.getMissing() > 0) {
            HashMap map4 = map2;
            LearnDrop learnDrop = LearnDrop.NotApplied;
            Integer num2 = (Integer) map2.get(LearnDrop.NotApplied);
            map4.put(learnDrop, Integer.valueOf((num2 != null ? num2.intValue() : 0) + applied.getMissing()));
        }
        if (applied.getBlocked() > 0) {
            HashMap map5 = map2;
            LearnDrop learnDrop2 = LearnDrop.Blocked;
            Integer num3 = (Integer) map2.get(LearnDrop.Blocked);
            map5.put(learnDrop2, Integer.valueOf((num3 != null ? num3.intValue() : 0) + applied.getBlocked()));
        }
        HashMap map6 = new HashMap(f.getContactDropped());
        for (Map.Entry entry : map.entrySet()) {
            ContactDrop contactDrop = (ContactDrop) entry.getKey();
            Integer num4 = (Integer) entry.getValue();
            HashMap map7 = map6;
            Integer num5 = (Integer) map6.get(contactDrop);
            int iIntValue3 = num5 != null ? num5.intValue() : 0;
            Intrinsics.checkNotNull(num4);
            map7.put(contactDrop, Integer.valueOf(iIntValue3 + num4.intValue()));
        }
        return f.copy((254 & 1) != 0 ? f.captured : 0, (254 & 2) != 0 ? f.distilled : f.getDistilled() + list.size(), (254 & 4) != 0 ? f.batches : 0, (254 & 8) != 0 ? f.failed : 0, (254 & 16) != 0 ? f.accepted : f.getAccepted() + applied.getApplied(), (254 & 32) != 0 ? f.dropped : map2, (254 & 64) != 0 ? f.contactsAccepted : f.getContactsAccepted() + intRef.element, (254 & 128) != 0 ? f.contactDropped : map6);
    }

    public static final void dropBatch(LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        LearnEvent learnEvent = (LearnEvent) CollectionsKt.firstOrNull((List) learnRunner.getBuffer().sending());
        String packageName = learnEvent != null ? learnEvent.getPackageName() : null;
        failed(learnRunner, j);
        learnRunner.getBuffer().fail();
        if (packageName != null) {
            LearnPoolOpsKt.bump(learnRunner, packageName, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDistillKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LearnDistillKt.dropBatch$lambda$12((LearnFeed) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnFeed dropBatch$lambda$12(LearnFeed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((254 & 1) != 0 ? it.captured : 0, (254 & 2) != 0 ? it.distilled : 0, (254 & 4) != 0 ? it.batches : 0, (254 & 8) != 0 ? it.failed : it.getFailed() + 1, (254 & 16) != 0 ? it.accepted : 0, (254 & 32) != 0 ? it.dropped : null, (254 & 64) != 0 ? it.contactsAccepted : 0, (254 & 128) != 0 ? it.contactDropped : null);
    }

    public static final void keepBatch(LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        LearnEvent learnEvent = (LearnEvent) CollectionsKt.firstOrNull((List) learnRunner.getBuffer().sending());
        String packageName = learnEvent != null ? learnEvent.getPackageName() : null;
        failed(learnRunner, j);
        learnRunner.getBuffer().abort();
        if (packageName != null) {
            LearnPoolOpsKt.bump(learnRunner, packageName, new Function1() { // from class: com.wangzan101.mika.proactive.LearnDistillKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LearnDistillKt.keepBatch$lambda$13((LearnFeed) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LearnFeed keepBatch$lambda$13(LearnFeed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((254 & 1) != 0 ? it.captured : 0, (254 & 2) != 0 ? it.distilled : 0, (254 & 4) != 0 ? it.batches : 0, (254 & 8) != 0 ? it.failed : it.getFailed() + 1, (254 & 16) != 0 ? it.accepted : 0, (254 & 32) != 0 ? it.dropped : null, (254 & 64) != 0 ? it.contactsAccepted : 0, (254 & 128) != 0 ? it.contactDropped : null);
    }

    public static final void failed(LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        learnRunner.setFailures$app_release(learnRunner.getFailures() + 1);
        learnRunner.setHoldUntilMs$app_release(j + LearnTuning.INSTANCE.failureHoldMs(learnRunner.getFailures()));
    }

    public static final boolean held(LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        return learnRunner.getFailures() > 0 && j < learnRunner.getHoldUntilMs() && learnRunner.getHoldUntilMs() - j <= ((Number) CollectionsKt.last((List) LearnTuning.INSTANCE.getFAILURE_HOLD_MS())).longValue();
    }
}
