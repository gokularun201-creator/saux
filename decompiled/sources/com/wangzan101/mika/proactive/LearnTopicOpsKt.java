package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.proactive.ContactPool;
import com.wangzan101.mika.core.proactive.ContactPoolData;
import com.wangzan101.mika.core.proactive.ContactRelation;
import com.wangzan101.mika.core.proactive.DigestPool;
import com.wangzan101.mika.core.proactive.LearnEvent;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.core.proactive.TopicPool;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LearnTopicOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001c\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000\u001a\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004H\u0000\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001e\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0000\u001a\f\u0010\u0013\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0004H\u0000\u001a\"\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0000\u001a\"\u0010\u001b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0000\u001a(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a*\u00020\u00022\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0000\u001a$\u0010\"\u001a\u00020\u0001*\u00020\u00022\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\b\b\u0002\u0010#\u001a\u00020$H\u0000\u001a\f\u0010%\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a&\u0010&\u001a\u00020$*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(H\u0080\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"deleteTopic", "", "Lcom/wangzan101/mika/proactive/LearnRunner;", "id", "", "mergeTopic", "fromId", "intoId", "mergeIn", "Lkotlin/Pair;", "mark", "clearAll", "deleteSensitive", "clearApp", "packageName", "deleteContact", "setContactRelation", "relation", "Lcom/wangzan101/mika/core/proactive/ContactRelation;", "allowDeletedTopics", "allowDeletedContacts", "purge", "what", "purgeTopics", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/proactive/TopicPool;", "", "purgeContacts", "c", "Lcom/wangzan101/mika/core/proactive/ContactPool;", "applyDigestPurges", "d", "Lcom/wangzan101/mika/core/proactive/DigestPool;", "marks", "digestRemove", "stopRequests", "", "dropBroken", "wipe", "block", "Lkotlin/Function0;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LearnTopicOpsKt {
    public static final void deleteTopic(LearnRunner learnRunner, String id) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        TopicPool topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(learnRunner);
        if (topicPoolLoadedPool != null && topicPoolLoadedPool.delete(id)) {
            String str = LearnRunner.MARK_TOPIC + id;
            learnRunner.getPurges().setTopicPurges(SetsKt.plus((Set<? extends String>) SetsKt.minus(learnRunner.getPurges().getTopicPurges(), str), str));
            learnRunner.setTopicPurgesApplied$app_release(SetsKt.plus(learnRunner.getTopicPurgesApplied$app_release(), str));
            LearnDigestOpsKt.topicsGone(learnRunner, SetsKt.setOf(id));
            LearnPoolOpsKt.save(learnRunner, topicPoolLoadedPool);
            dropBroken(learnRunner);
        }
    }

    public static final void mergeTopic(LearnRunner learnRunner, String fromId, String intoId) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(fromId, "fromId");
        Intrinsics.checkNotNullParameter(intoId, "intoId");
        TopicPool topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(learnRunner);
        if (topicPoolLoadedPool == null || topicPoolLoadedPool.get(fromId) == null || topicPoolLoadedPool.get(intoId) == null || Intrinsics.areEqual(fromId, intoId)) {
            return;
        }
        if ((!learnRunner.getSavedTopics$app_release().contains(fromId) || !learnRunner.getSavedTopics$app_release().contains(intoId)) && !LearnPoolOpsKt.save(learnRunner, topicPoolLoadedPool)) {
            learnRunner.getLog$app_release().invoke("learn merge not done: topic not saved");
            return;
        }
        if (topicPoolLoadedPool.merge(fromId, intoId)) {
            String str = LearnRunner.MARK_MERGE + fromId + LearnRunner.MERGE_INTO + intoId;
            learnRunner.getPurges().addToTopicsAndContacts(str);
            learnRunner.setTopicPurgesApplied$app_release(SetsKt.plus(learnRunner.getTopicPurgesApplied$app_release(), str));
            learnRunner.getBuffer().remapTopic(fromId, intoId);
            ContactPool contactPool = learnRunner.getContactPool();
            if (contactPool == null) {
                LearnPoolOpsKt.loadedContacts(learnRunner);
            } else {
                contactPool.remapTopic(fromId, intoId);
                learnRunner.setContactPurgesApplied$app_release(SetsKt.plus(learnRunner.getContactPurgesApplied$app_release(), str));
                Boolean.valueOf(LearnPoolOpsKt.saveContacts(learnRunner, contactPool));
            }
            LearnPoolOpsKt.save(learnRunner, topicPoolLoadedPool);
        }
    }

    public static final Pair<String, String> mergeIn(LearnRunner learnRunner, String mark) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(mark, "mark");
        if (!StringsKt.startsWith$default(mark, LearnRunner.MARK_MERGE, false, 2, (Object) null)) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(mark, (CharSequence) LearnRunner.MARK_MERGE), new String[]{LearnRunner.MERGE_INTO}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2 || ((CharSequence) listSplit$default.get(0)).length() <= 0 || ((CharSequence) listSplit$default.get(1)).length() <= 0) {
            return null;
        }
        return TuplesKt.to(listSplit$default.get(0), listSplit$default.get(1));
    }

    public static final void clearAll(LearnRunner learnRunner) {
        boolean z;
        boolean z2;
        int i;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        LearnPoolOpsKt.stopRequest(learnRunner);
        learnRunner.getBuffer().clear();
        TopicPool topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(learnRunner);
        int i2 = 3;
        int i3 = 1;
        ContactPoolData contactPoolData = null;
        if (topicPoolLoadedPool != null) {
            List<ObservedTopic> listAll = topicPoolLoadedPool.all();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAll, 10));
            Iterator<T> it = listAll.iterator();
            while (it.hasNext()) {
                arrayList.add(((ObservedTopic) it.next()).getId());
            }
            LearnDigestOpsKt.topicsGone(learnRunner, CollectionsKt.toSet(arrayList));
            topicPoolLoadedPool.clear();
            if (!LearnPoolOpsKt.save(learnRunner, topicPoolLoadedPool)) {
                try {
                    learnRunner.getStore().wipe();
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    learnRunner.getLog$app_release().invoke("learn could not delete topics: " + e2.getClass().getSimpleName());
                    z2 = false;
                }
            }
            z2 = true;
        } else {
            try {
                learnRunner.getStore().wipe();
                z = true;
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e4) {
                learnRunner.getLog$app_release().invoke("learn could not delete topics: " + e4.getClass().getSimpleName());
                z = false;
            }
            learnRunner.setPool$app_release(new TopicPool(false ? 1 : 0, false ? 1 : 0, i2, false ? 1 : 0));
            learnRunner.getTopicsFlow$app_release().setValue(CollectionsKt.emptyList());
            learnRunner.getTopicsBlockedFlow$app_release().setValue(0);
            z2 = z;
        }
        ContactPool contactPoolLoadedContacts = LearnPoolOpsKt.loadedContacts(learnRunner);
        if (contactPoolLoadedContacts != null) {
            contactPoolLoadedContacts.clear();
            if (!LearnPoolOpsKt.saveContacts(learnRunner, contactPoolLoadedContacts)) {
                try {
                    learnRunner.getContactStore().wipe();
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception e6) {
                    learnRunner.getLog$app_release().invoke("learn could not delete contacts: " + e6.getClass().getSimpleName());
                    i3 = 0;
                }
            }
        } else {
            try {
                learnRunner.getContactStore().wipe();
                i = 1;
            } catch (CancellationException e7) {
                throw e7;
            } catch (Exception e8) {
                learnRunner.getLog$app_release().invoke("learn could not delete contacts: " + e8.getClass().getSimpleName());
                i = 0;
            }
            learnRunner.setContactPool$app_release(new ContactPool(contactPoolData, i3, false ? 1 : 0));
            learnRunner.getContactsFlow$app_release().setValue(new ContactsView(null, 0, 3, null));
            i3 = i;
        }
        dropBroken(learnRunner);
        learnRunner.getPurges().setTopicPurges(z2 ? SetsKt.emptySet() : SetsKt.setOf(LearnRunner.MARK_ALL));
        learnRunner.setTopicPurgesApplied$app_release(learnRunner.getPurges().getTopicPurges());
        learnRunner.getPurges().setContactPurges(i3 != 0 ? SetsKt.emptySet() : SetsKt.setOf(LearnRunner.MARK_ALL));
        learnRunner.setContactPurgesApplied$app_release(learnRunner.getPurges().getContactPurges());
        LearnJournalOpsKt.dropJournal(learnRunner);
        LearnDigestOpsKt.dropDigest(learnRunner);
        if (learnRunner.getHost() != null) {
            LearnDistillKt.evaluate(learnRunner);
        }
    }

    public static final void deleteSensitive(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        purge(learnRunner, LearnRunner.PURGE_SENSITIVE);
    }

    public static final void clearApp(LearnRunner learnRunner, String packageName) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        purge(learnRunner, packageName);
    }

    public static final void deleteContact(LearnRunner learnRunner, String id) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        ContactPool contactPoolLoadedContacts = LearnPoolOpsKt.loadedContacts(learnRunner);
        if (contactPoolLoadedContacts == null || !ContactPool.delete$default(contactPoolLoadedContacts, id, null, 2, null)) {
            return;
        }
        String str = LearnRunner.MARK_CONTACT + id;
        learnRunner.getPurges().setContactPurges(SetsKt.plus(learnRunner.getPurges().getContactPurges(), str));
        learnRunner.setContactPurgesApplied$app_release(SetsKt.plus(learnRunner.getContactPurgesApplied$app_release(), str));
        LearnPoolOpsKt.saveContacts(learnRunner, contactPoolLoadedContacts);
        dropBroken(learnRunner);
    }

    public static final void setContactRelation(LearnRunner learnRunner, String id, ContactRelation contactRelation) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        ContactPool contactPoolLoadedContacts = LearnPoolOpsKt.loadedContacts(learnRunner);
        if (contactPoolLoadedContacts == null || !contactPoolLoadedContacts.setRelation(id, contactRelation)) {
            return;
        }
        LearnPoolOpsKt.saveContacts(learnRunner, contactPoolLoadedContacts);
    }

    public static final void allowDeletedTopics(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        TopicPool topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(learnRunner);
        if (topicPoolLoadedPool == null || !topicPoolLoadedPool.allowAgain()) {
            return;
        }
        LearnPoolOpsKt.save(learnRunner, topicPoolLoadedPool);
    }

    public static final void allowDeletedContacts(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        ContactPool contactPoolLoadedContacts = LearnPoolOpsKt.loadedContacts(learnRunner);
        if (contactPoolLoadedContacts == null || !contactPoolLoadedContacts.allowAgain()) {
            return;
        }
        LearnPoolOpsKt.saveContacts(learnRunner, contactPoolLoadedContacts);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    public static final void purge(LearnRunner learnRunner, final String what) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(what, "what");
        if (!Intrinsics.areEqual(what, LearnRunner.PURGE_SENSITIVE)) {
            if (Intrinsics.areEqual(learnRunner.getNotesApp(), what)) {
                LearnPoolOpsKt.stopRequest(learnRunner);
            } else {
                LearnEvent learnEvent = (LearnEvent) CollectionsKt.firstOrNull((List) learnRunner.getBuffer().sending());
                if (Intrinsics.areEqual(learnEvent != null ? learnEvent.getPackageName() : null, what)) {
                    LearnPoolOpsKt.stopRequest(learnRunner);
                }
            }
            learnRunner.getBuffer().purge(new Function1() { // from class: com.wangzan101.mika.proactive.LearnTopicOpsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(LearnTopicOpsKt.purge$lambda$9(what, (String) obj));
                }
            });
            if (learnRunner.getOn$app_release().invoke().booleanValue() && learnRunner.getDigest$app_release().invoke().booleanValue()) {
                if (LearnJournalOpsKt.loadedJournal(learnRunner) == null) {
                    LearnJournalOpsKt.dropJournal(learnRunner);
                } else {
                    LearnJournalOpsKt.journalRemove(learnRunner, SetsKt.setOf(what));
                }
            }
            digestRemove(learnRunner, SetsKt.setOf(what), true);
        }
        learnRunner.getPurges().addToTopicsAndContacts(what);
        boolean z = learnRunner.getPool() != null;
        TopicPool topicPoolLoadedPool = LearnPoolOpsKt.loadedPool(learnRunner);
        if (topicPoolLoadedPool != null && z) {
            purgeTopics(learnRunner, topicPoolLoadedPool, SetsKt.setOf(what));
        }
        boolean z2 = learnRunner.getContactPool() != null;
        ContactPool contactPoolLoadedContacts = LearnPoolOpsKt.loadedContacts(learnRunner);
        if (contactPoolLoadedContacts != null && z2) {
            purgeContacts(learnRunner, contactPoolLoadedContacts, SetsKt.setOf(what));
        }
        dropBroken(learnRunner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean purge$lambda$9(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !Intrinsics.areEqual(it, str);
    }

    public static final void purgeTopics(LearnRunner learnRunner, TopicPool p, Set<String> what) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(what, "what");
        if (what.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (String str : what) {
            if (!Intrinsics.areEqual(str, LearnRunner.MARK_ALL)) {
                if (Intrinsics.areEqual(str, LearnRunner.PURGE_SENSITIVE)) {
                    CollectionsKt.addAll(hashSet, p.deleteSensitive());
                } else if (StringsKt.startsWith$default(str, LearnRunner.MARK_MERGE, false, 2, (Object) null)) {
                    Pair<String, String> pairMergeIn = mergeIn(learnRunner, str);
                    if (pairMergeIn != null) {
                        p.merge(pairMergeIn.component1(), pairMergeIn.component2());
                    }
                } else if (StringsKt.startsWith$default(str, LearnRunner.MARK_TOPIC, false, 2, (Object) null)) {
                    String strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) LearnRunner.MARK_TOPIC);
                    if (p.delete(strRemovePrefix)) {
                        hashSet.add(strRemovePrefix);
                    }
                } else if (!StringsKt.startsWith$default(str, ":", false, 2, (Object) null)) {
                    CollectionsKt.addAll(hashSet, p.clearApp(str));
                }
            } else {
                HashSet hashSet2 = hashSet;
                List<ObservedTopic> listAll = p.all();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAll, 10));
                Iterator<T> it = listAll.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ObservedTopic) it.next()).getId());
                }
                CollectionsKt.addAll(hashSet2, arrayList);
                p.clear();
            }
        }
        learnRunner.setTopicPurgesApplied$app_release(SetsKt.plus((Set) learnRunner.getTopicPurgesApplied$app_release(), (Iterable) what));
        LearnDigestOpsKt.topicsGone(learnRunner, hashSet);
        LearnPoolOpsKt.save(learnRunner, p);
    }

    public static final void purgeContacts(LearnRunner learnRunner, ContactPool c, Set<String> what) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(what, "what");
        if (what.isEmpty()) {
            return;
        }
        for (String str : what) {
            if (Intrinsics.areEqual(str, LearnRunner.MARK_ALL)) {
                c.clear();
            } else if (Intrinsics.areEqual(str, LearnRunner.PURGE_SENSITIVE)) {
                c.deleteSensitive();
            } else if (StringsKt.startsWith$default(str, LearnRunner.MARK_MERGE, false, 2, (Object) null)) {
                Pair<String, String> pairMergeIn = mergeIn(learnRunner, str);
                if (pairMergeIn != null) {
                    c.remapTopic(pairMergeIn.component1(), pairMergeIn.component2());
                }
            } else if (StringsKt.startsWith$default(str, LearnRunner.MARK_CONTACT, false, 2, (Object) null)) {
                ContactPool.forget$default(c, StringsKt.removePrefix(str, (CharSequence) LearnRunner.MARK_CONTACT), null, 2, null);
            } else if (!StringsKt.startsWith$default(str, ":", false, 2, (Object) null)) {
                c.clearApp(str);
            }
        }
        learnRunner.setContactPurgesApplied$app_release(SetsKt.plus((Set) learnRunner.getContactPurgesApplied$app_release(), (Iterable) what));
        LearnPoolOpsKt.saveContacts(learnRunner, c);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    public static final Set<String> applyDigestPurges(LearnRunner learnRunner, DigestPool d, Set<String> marks) {
        boolean zRemovePackages;
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(d, "d");
        Intrinsics.checkNotNullParameter(marks, "marks");
        HashSet hashSet = new HashSet();
        for (Object obj : marks) {
            final String str = (String) obj;
            if (Intrinsics.areEqual(str, LearnRunner.MARK_ALL)) {
                zRemovePackages = d.clear();
            } else if (StringsKt.startsWith$default(str, LearnRunner.MARK_NOTE, false, 2, (Object) null)) {
                zRemovePackages = d.delete(StringsKt.removePrefix(str, (CharSequence) LearnRunner.MARK_NOTE));
            } else if (StringsKt.startsWith$default(str, LearnRunner.MARK_DAY, false, 2, (Object) null)) {
                Long longOrNull = StringsKt.toLongOrNull(StringsKt.removePrefix(str, (CharSequence) LearnRunner.MARK_DAY));
                if (longOrNull != null) {
                    zRemovePackages = d.deleteDay(longOrNull.longValue());
                } else {
                    zRemovePackages = false;
                }
            } else if (StringsKt.startsWith$default(str, LearnRunner.MARK_WEEK, false, 2, (Object) null)) {
                Long longOrNull2 = StringsKt.toLongOrNull(StringsKt.removePrefix(str, (CharSequence) LearnRunner.MARK_WEEK));
                if (longOrNull2 != null) {
                    zRemovePackages = d.deleteSpan(SpanKind.Week, longOrNull2.longValue());
                } else {
                    zRemovePackages = false;
                }
            } else if (StringsKt.startsWith$default(str, LearnRunner.MARK_MONTH, false, 2, (Object) null)) {
                Long longOrNull3 = StringsKt.toLongOrNull(StringsKt.removePrefix(str, (CharSequence) LearnRunner.MARK_MONTH));
                if (longOrNull3 != null) {
                    zRemovePackages = d.deleteSpan(SpanKind.Month, longOrNull3.longValue());
                } else {
                    zRemovePackages = false;
                }
            } else if (StringsKt.startsWith$default(str, ":", false, 2, (Object) null)) {
                zRemovePackages = false;
            } else {
                zRemovePackages = d.removePackages(new Function1() { // from class: com.wangzan101.mika.proactive.LearnTopicOpsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(LearnTopicOpsKt.applyDigestPurges$lambda$17$lambda$16(str, (String) obj2));
                    }
                });
            }
            if (zRemovePackages) {
                hashSet.add(obj);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean applyDigestPurges$lambda$17$lambda$16(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !Intrinsics.areEqual(it, str);
    }

    public static /* synthetic */ void digestRemove$default(LearnRunner learnRunner, Set set, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        digestRemove(learnRunner, set, z);
    }

    public static final void digestRemove(LearnRunner learnRunner, Set<String> marks, boolean z) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(marks, "marks");
        if (marks.isEmpty()) {
            return;
        }
        Set<String> digestPurges = learnRunner.getPurges().getDigestPurges();
        DigestPool digestPoolLoadedDigest = LearnDigestOpsKt.loadedDigest(learnRunner);
        if (digestPoolLoadedDigest == null) {
            if (digestPurges.containsAll(marks)) {
                return;
            }
            learnRunner.getPurges().setDigestPurges(SetsKt.plus((Set) digestPurges, (Iterable) marks));
            return;
        }
        Set<String> setApplyDigestPurges = applyDigestPurges(learnRunner, digestPoolLoadedDigest, marks);
        Set<String> set = setApplyDigestPurges;
        if (!set.isEmpty()) {
            if (z && (learnRunner.getDayInFlight() != null || learnRunner.getSpanInFlight$app_release() != null)) {
                LearnPoolOpsKt.stopRequest(learnRunner);
            }
            if (!learnRunner.getPurges().getDigestPurges().containsAll(set)) {
                learnRunner.getPurges().setDigestPurges(SetsKt.plus((Set) learnRunner.getPurges().getDigestPurges(), (Iterable) setApplyDigestPurges));
            }
            learnRunner.setDigestPurgesApplied$app_release(SetsKt.plus((Set) learnRunner.getDigestPurgesApplied$app_release(), (Iterable) setApplyDigestPurges));
            LearnDigestOpsKt.saveDigest(learnRunner, digestPoolLoadedDigest);
            return;
        }
        Set<String> set2 = marks;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return;
        }
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            if (learnRunner.getPurges().getDigestPurges().contains((String) it.next())) {
                LearnDigestOpsKt.saveDigest(learnRunner, digestPoolLoadedDigest);
                return;
            }
        }
    }

    public static final void dropBroken(LearnRunner learnRunner) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        try {
            learnRunner.getStore().dropBroken();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn could not delete topics copies: " + e2.getClass().getSimpleName());
        }
        try {
            learnRunner.getContactStore().dropBroken();
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            learnRunner.getLog$app_release().invoke("learn could not delete contacts copies: " + e4.getClass().getSimpleName());
        }
    }

    public static final boolean wipe(LearnRunner learnRunner, String what, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(learnRunner, "<this>");
        Intrinsics.checkNotNullParameter(what, "what");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke();
            return true;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            learnRunner.getLog$app_release().invoke("learn could not delete " + what + ": " + e2.getClass().getSimpleName());
            return false;
        }
    }
}
