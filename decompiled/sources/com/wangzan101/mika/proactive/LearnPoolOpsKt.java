package com.wangzan101.mika.proactive;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.usage.ProactiveBudget;
import com.wangzan101.mika.core.proactive.ContactPool;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.core.proactive.NoticeJournal;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import com.wangzan101.mika.core.proactive.TopicPool;
import java.time.Instant;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: LearnPoolOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\b\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\n\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\u0014\u0010\r\u001a\u00020\f*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\fH\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0002H\u0000\u001a\u0014\u0010\u0011\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a(\u0010\u0014\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0000\u001a\u0014\u0010\u001a\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¨\u0006\u001b"}, d2 = {"loadedPool", "Lcom/wangzan101/mika/core/proactive/TopicPool;", "Lcom/wangzan101/mika/proactive/LearnRunner;", "loadedContacts", "Lcom/wangzan101/mika/core/proactive/ContactPool;", "saveContacts", "", "c", "save", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "budgetLeft", MainScreenWatch.KEY_NOW, "", "dayOf", "ms", "stopRequest", "", "stopAndPublish", "s", "Lcom/wangzan101/mika/proactive/LearnStatus;", "bump", "pkg", "", "f", "Lkotlin/Function1;", "Lcom/wangzan101/mika/proactive/LearnFeed;", "publish", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LearnPoolOpsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final TopicPool loadedPool(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        TopicPool pool = learnRunner.getPool();
        if (pool != null) {
            return pool;
        }
        try {
            TopicPool topicPool = new TopicPool(learnRunner.getStore().load(), null, 2, 0 == true ? 1 : 0);
            learnRunner.setPool$app_release(topicPool);
            List<ObservedTopic> listAll = topicPool.all();
            HashSet hashSet = new HashSet();
            Iterator<T> it = listAll.iterator();
            while (it.hasNext()) {
                hashSet.add(((ObservedTopic) it.next()).getId());
            }
            learnRunner.setSavedTopics$app_release(hashSet);
            learnRunner.getTopicsFlow$app_release().setValue(topicPool.all());
            learnRunner.getTopicsBlockedFlow$app_release().setValue(Integer.valueOf(topicPool.getBlockedCount()));
            LearnTopicOpsKt.purgeTopics(learnRunner, topicPool, learnRunner.getPurges().getTopicPurges());
            return topicPool;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn pool unavailable: " + e2.getClass().getSimpleName());
            return null;
        }
    }

    public static final ContactPool loadedContacts(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        ContactPool contactPool = learnRunner.getContactPool();
        if (contactPool != null) {
            return contactPool;
        }
        try {
            ContactPool contactPool2 = new ContactPool(learnRunner.getContactStore().load());
            learnRunner.setContactPool$app_release(contactPool2);
            learnRunner.getContactsFlow$app_release().setValue(new ContactsView(contactPool2.all(), contactPool2.getBlockedCount()));
            LearnTopicOpsKt.purgeContacts(learnRunner, contactPool2, learnRunner.getPurges().getContactPurges());
            if (ContactPool.adoptIdentities$default(contactPool2, null, 1, null)) {
                saveContacts(learnRunner, contactPool2);
            }
            return contactPool2;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn contacts unavailable: " + e2.getClass().getSimpleName());
            return null;
        }
    }

    public static final boolean saveContacts(LearnRunner learnRunner, ContactPool c) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(c, "c");
        learnRunner.getContactsFlow$app_release().setValue(new ContactsView(c.all(), c.getBlockedCount()));
        try {
            learnRunner.getContactStore().save(c.data());
            if (!learnRunner.getContactPurgesApplied$app_release().isEmpty()) {
                learnRunner.getPurges().setContactPurges(SetsKt.minus((Set) learnRunner.getPurges().getContactPurges(), (Iterable) learnRunner.getContactPurgesApplied$app_release()));
                learnRunner.setContactPurgesApplied$app_release(SetsKt.emptySet());
            }
            return true;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn contacts save failed: " + e2.getClass().getSimpleName());
            return false;
        }
    }

    public static final boolean save(LearnRunner learnRunner, TopicPool p) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        learnRunner.getTopicsFlow$app_release().setValue(p.all());
        learnRunner.getTopicsBlockedFlow$app_release().setValue(Integer.valueOf(p.getBlockedCount()));
        try {
            learnRunner.getStore().save(p.data());
            List<ObservedTopic> listAll = p.all();
            HashSet hashSet = new HashSet();
            Iterator<T> it = listAll.iterator();
            while (it.hasNext()) {
                hashSet.add(((ObservedTopic) it.next()).getId());
            }
            learnRunner.setSavedTopics$app_release(hashSet);
            if (!learnRunner.getTopicPurgesApplied$app_release().isEmpty()) {
                learnRunner.getPurges().setTopicPurges(SetsKt.minus((Set) learnRunner.getPurges().getTopicPurges(), (Iterable) learnRunner.getTopicPurgesApplied$app_release()));
                learnRunner.setTopicPurgesApplied$app_release(SetsKt.emptySet());
            }
            return true;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn pool save failed: " + e2.getClass().getSimpleName());
            return false;
        }
    }

    public static final boolean budgetLeft(LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Long budgetOutDay = learnRunner.getBudgetOutDay();
        return (budgetOutDay == null || budgetOutDay.longValue() != dayOf(learnRunner, j)) && ProactiveBudget.INSTANCE.exhausted(learnRunner.getHooks().getTokensToday().invoke().longValue(), learnRunner.getHooks().getCallsToday().invoke().longValue(), learnRunner.getBudgetLimit$app_release().invoke().longValue()) == null;
    }

    public static final long dayOf(LearnRunner learnRunner, long j) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        return Instant.ofEpochMilli(j).atZone(learnRunner.getZone$app_release().invoke()).toLocalDate().toEpochDay();
    }

    public static final void stopRequest(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Job inFlight = learnRunner.getInFlight();
        if (inFlight == null) {
            return;
        }
        learnRunner.setInFlight$app_release(null);
        learnRunner.setNotesApp$app_release(null);
        learnRunner.setDayInFlight$app_release(null);
        learnRunner.setSpanInFlight$app_release(null);
        Job.DefaultImpls.cancel$default(inFlight, (CancellationException) null, 1, (Object) null);
        learnRunner.getBuffer().abort();
        learnRunner.getLog$app_release().invoke("learn request cancelled");
        learnRunner.getSlot().release(learnRunner);
        learnRunner.getSlot().wakeOthers(learnRunner);
    }

    public static final void stopAndPublish(LearnRunner learnRunner, LearnStatus s) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        stopRequest(learnRunner);
        publish(learnRunner, s);
    }

    public static final void bump(LearnRunner learnRunner, String pkg, Function1<? super LearnFeed, LearnFeed> f) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(f, "f");
        HashMap<String, LearnFeed> feed$app_release = learnRunner.getFeed$app_release();
        LearnFeed learnFeed = learnRunner.getFeed$app_release().get(pkg);
        if (learnFeed == null) {
            learnFeed = new LearnFeed(0, 0, 0, 0, 0, null, 0, null, 255, null);
        }
        feed$app_release.put(pkg, f.invoke(learnFeed));
        publish(learnRunner, learnRunner.getStatus());
    }

    public static final void publish(LearnRunner learnRunner, LearnStatus s) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        learnRunner.setStatus$app_release(s);
        LearnBuffer.Summary value = learnRunner.getBuffer().getState().getValue();
        MutableStateFlow<LearnState> mutable$app_release = learnRunner.getMutable$app_release();
        int total = value.getTotal();
        int pending = value.getPending();
        Long lastDistilledAtMs = learnRunner.getLastDistilledAtMs();
        HashMap map = new HashMap(learnRunner.getFeed$app_release());
        NoticeJournal journal = learnRunner.getJournal();
        int size = journal != null ? journal.getSize() : 0;
        NoticeJournal journal2 = learnRunner.getJournal();
        Set<String> setPackages = journal2 != null ? journal2.packages() : null;
        if (setPackages == null) {
            setPackages = SetsKt.emptySet();
        }
        mutable$app_release.setValue(new LearnState(s, total, pending, lastDistilledAtMs, map, size, setPackages));
    }
}
