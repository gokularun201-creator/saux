package com.wangzan101.mika.core.proactive;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.security.NoSuchAlgorithmException;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContactPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\"\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 @2\u00020\u0001:\u0002?@B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0002\u001a\u00020\u0003J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010J\u0013\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\bH\u0086\u0002J`\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001f0\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'J\u001e\u0010(\u001a\u00020%2\u0006\u0010 \u001a\u00020!2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001fJ\u0016\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bJ\u0014\u0010-\u001a\u00020%2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u001fJ\u001c\u0010/\u001a\u00020%2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020%01H\u0002J\u0018\u00102\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u000104J\u0018\u00105\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020'J\u0018\u00106\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020'J\u0010\u00107\u001a\u0002082\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u0010\u00109\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'J\u0006\u0010:\u001a\u00020%J\u0006\u0010;\u001a\u00020%J\u000e\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020\bJ\u0006\u0010>\u001a\u00020%R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u000b\u001a\"\u0012\f\u0012\n \r*\u0004\u0018\u00010\b0\b0\fj\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\b0\b`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ContactPool;", "", McpCategory.DATA, "Lcom/wangzan101/mika/core/proactive/ContactPoolData;", "<init>", "(Lcom/wangzan101/mika/core/proactive/ContactPoolData;)V", "contacts", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/core/proactive/ObservedContact;", "Lkotlin/collections/LinkedHashMap;", "blocked", "Ljava/util/LinkedHashSet;", "kotlin.jvm.PlatformType", "Lkotlin/collections/LinkedHashSet;", McpCategory.ALL, "", "get", "id", "blockedCount", "", "getBlockedCount", "()I", "apply", "Lcom/wangzan101/mika/core/proactive/ContactPool$Applied;", "events", "Lcom/wangzan101/mika/core/proactive/LearnEvent;", "signals", "Lcom/wangzan101/mika/core/proactive/ContactSignal;", "topicsByEvent", "", "", "nowMs", "", "zone", "Ljava/time/ZoneId;", "allowSensitive", "", "strategy", "Lcom/wangzan101/mika/core/proactive/ContactIdStrategy;", "maintain", "liveTopics", "remapTopic", MainScreenWatch.KEY_FROM, "into", "forgetTopics", "ids", "forgetTopicsWhere", "gone", "Lkotlin/Function1;", "setRelation", "relation", "Lcom/wangzan101/mika/core/proactive/ContactRelation;", "delete", "forget", "block", "", "adoptIdentities", "allowAgain", "clear", "clearApp", "packageName", "deleteSensitive", "Applied", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactPool {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LinkedHashSet<String> blocked;
    private final LinkedHashMap<String, ObservedContact> contacts;

    /* JADX WARN: Multi-variable type inference failed */
    public ContactPool() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ContactPool(ContactPoolData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LinkedHashMap<String, ObservedContact> linkedHashMap = new LinkedHashMap<>();
        for (ObservedContact observedContact : data.getContacts()) {
            linkedHashMap.put(observedContact.getId(), observedContact);
        }
        this.contacts = linkedHashMap;
        this.blocked = new LinkedHashSet<>(data.getBlocked());
    }

    public /* synthetic */ ContactPool(ContactPoolData contactPoolData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ContactPoolData(0, (List) null, (List) null, 7, (DefaultConstructorMarker) null) : contactPoolData);
    }

    public final ContactPoolData data() {
        Collection<ObservedContact> collectionValues = this.contacts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return new ContactPoolData(0, CollectionsKt.toList(collectionValues), CollectionsKt.toList(this.blocked), 1, (DefaultConstructorMarker) null);
    }

    public final List<ObservedContact> all() {
        Collection<ObservedContact> collectionValues = this.contacts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    public final ObservedContact get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.contacts.get(id);
    }

    public final int getBlockedCount() {
        return this.blocked.size();
    }

    /* JADX INFO: compiled from: ContactPool.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ContactPool$Applied;", "", HelperHandoff.KEY_ACCEPTED, "", "dropped", "", "Lcom/wangzan101/mika/core/proactive/ContactDrop;", "changed", "", "<init>", "(ILjava/util/Map;Z)V", "getAccepted", "()I", "getDropped", "()Ljava/util/Map;", "getChanged", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Applied {
        private final int accepted;
        private final boolean changed;
        private final Map<ContactDrop, Integer> dropped;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Applied copy$default(Applied applied, int i, Map map, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = applied.accepted;
            }
            if ((i2 & 2) != 0) {
                map = applied.dropped;
            }
            if ((i2 & 4) != 0) {
                z = applied.changed;
            }
            return applied.copy(i, map, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAccepted() {
            return this.accepted;
        }

        public final Map<ContactDrop, Integer> component2() {
            return this.dropped;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getChanged() {
            return this.changed;
        }

        public final Applied copy(int accepted, Map<ContactDrop, Integer> dropped, boolean changed) {
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            return new Applied(accepted, dropped, changed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Applied)) {
                return false;
            }
            Applied applied = (Applied) other;
            return this.accepted == applied.accepted && Intrinsics.areEqual(this.dropped, applied.dropped) && this.changed == applied.changed;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.accepted) * 31) + this.dropped.hashCode()) * 31) + Boolean.hashCode(this.changed);
        }

        public String toString() {
            return "Applied(accepted=" + this.accepted + ", dropped=" + this.dropped + ", changed=" + this.changed + ")";
        }

        public Applied(int i, Map<ContactDrop, Integer> dropped, boolean z) {
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            this.accepted = i;
            this.dropped = dropped;
            this.changed = z;
        }

        public final int getAccepted() {
            return this.accepted;
        }

        public final boolean getChanged() {
            return this.changed;
        }

        public final Map<ContactDrop, Integer> getDropped() {
            return this.dropped;
        }
    }

    public final Applied apply(List<LearnEvent> events, List<ContactSignal> signals, Map<Integer, ? extends Set<String>> topicsByEvent, long nowMs, ZoneId zone, boolean allowSensitive, ContactIdStrategy strategy) throws NoSuchAlgorithmException {
        boolean z;
        String id;
        ObservedContact observedContact;
        Iterator it;
        String id2;
        ContactPool contactPool = this;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(signals, "signals");
        Intrinsics.checkNotNullParameter(topicsByEvent, "topicsByEvent");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        List<LearnEvent> list = events;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LearnEvent learnEvent : list) {
            arrayList.add(learnEvent.getTitleIsSpeaker() ? null : ContactIdentity.INSTANCE.of(learnEvent.getPackageName(), learnEvent.getKey(), learnEvent.getTitle(), strategy));
        }
        ArrayList arrayList2 = arrayList;
        if (strategy != ContactIdStrategy.KeyAndTitle) {
            int i = 0;
            z = false;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LearnEvent learnEvent2 = (LearnEvent) obj;
                ContactIdentity.Identity identity = (ContactIdentity.Identity) arrayList2.get(i);
                if (identity != null && (id2 = identity.getId()) != null && !contactPool.blocked.contains(id2) && !contactPool.contacts.containsKey(id2)) {
                    ContactIdentity.Identity identityOf = ContactIdentity.INSTANCE.of(learnEvent2.getPackageName(), learnEvent2.getKey(), learnEvent2.getTitle(), ContactIdStrategy.KeyAndTitle);
                    String id3 = identityOf != null ? identityOf.getId() : null;
                    if (id3 != null && contactPool.blocked.contains(id3)) {
                        contactPool.blocked.remove(id3);
                        contactPool.block(id2);
                        z = true;
                    }
                }
                i = i2;
            }
        } else {
            z = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<ContactSignal> it2 = signals.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            ContactSignal next = it2.next();
            List listDistinct = CollectionsKt.distinct(next.getEvents());
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listDistinct) {
                Iterator<ContactSignal> it3 = it2;
                int iIntValue = ((Number) obj2).intValue();
                if (iIntValue >= 0 && iIntValue < events.size()) {
                    arrayList3.add(obj2);
                }
                it2 = it3;
            }
            Iterator<ContactSignal> it4 = it2;
            ArrayList arrayList4 = arrayList3;
            ContactRelation relation = (allowSensitive || next.getRelation() != ContactRelation.Partner) ? next.getRelation() : ContactRelation.Unknown;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Iterator it5 = arrayList4.iterator(); it5.hasNext(); it5 = it5) {
                Object next2 = it5.next();
                ContactIdentity.Identity identity2 = (ContactIdentity.Identity) arrayList2.get(((Number) next2).intValue());
                String id4 = identity2 != null ? identity2.getId() : null;
                Object obj3 = linkedHashMap3.get(id4);
                if (obj3 == null) {
                    ArrayList arrayList5 = new ArrayList();
                    linkedHashMap3.put(id4, arrayList5);
                    obj3 = arrayList5;
                }
                ((List) obj3).add(next2);
            }
            Iterator it6 = linkedHashMap3.entrySet().iterator();
            boolean z2 = false;
            while (it6.hasNext()) {
                Map.Entry entry = (Map.Entry) it6.next();
                String str = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                if (str == null) {
                    apply$drop(linkedHashMap, ContactDrop.NoIdentity);
                    it = it6;
                } else {
                    it = it6;
                    if (contactPool.blocked.contains(str)) {
                        apply$drop(linkedHashMap, ContactDrop.Blocked);
                    } else if (contactPool.contacts.containsKey(str) || apply$nameOf(events, arrayList2, str) != null) {
                        LinkedHashMap linkedHashMap4 = linkedHashMap2;
                        Object cite = linkedHashMap4.get(str);
                        if (cite == null) {
                            cite = new Cite();
                            linkedHashMap4.put(str, cite);
                        }
                        Cite cite2 = (Cite) cite;
                        List list3 = list2;
                        CollectionsKt.addAll(cite2.getCited(), list3);
                        LinkedHashSet<ContactType> types = cite2.getTypes();
                        Companion companion = INSTANCE;
                        boolean z3 = z;
                        LinkedHashMap linkedHashMap5 = linkedHashMap;
                        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        Iterator it7 = list3.iterator();
                        while (it7.hasNext()) {
                            arrayList6.add(events.get(((Number) it7.next()).intValue()).getGroup());
                        }
                        ContactType contactTypeKnownType = companion.knownType(arrayList6);
                        if (contactTypeKnownType == null) {
                            contactTypeKnownType = next.getType();
                        }
                        types.add(contactTypeKnownType);
                        cite2.getRelations().add(relation);
                        contactPool = this;
                        it6 = it;
                        z = z3;
                        linkedHashMap = linkedHashMap5;
                        z2 = true;
                    } else {
                        apply$drop(linkedHashMap, ContactDrop.NoIdentity);
                    }
                }
                it6 = it;
            }
            LinkedHashMap linkedHashMap6 = linkedHashMap;
            boolean z4 = z;
            if (z2) {
                i3++;
            }
            contactPool = this;
            it2 = it4;
            z = z4;
            linkedHashMap = linkedHashMap6;
        }
        LinkedHashMap linkedHashMap7 = linkedHashMap;
        boolean z5 = z;
        Iterator it8 = linkedHashMap2.entrySet().iterator();
        boolean z6 = false;
        while (it8.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it8.next();
            String str2 = (String) entry2.getKey();
            Cite cite3 = (Cite) entry2.getValue();
            String strApply$nameOf = apply$nameOf(events, arrayList2, str2);
            Iterator<T> it9 = cite3.getCited().iterator();
            if (!it9.hasNext()) {
                throw new NoSuchElementException();
            }
            long postedAtMs = events.get(((Number) it9.next()).intValue()).getPostedAtMs();
            while (it9.hasNext()) {
                long postedAtMs2 = events.get(((Number) it9.next()).intValue()).getPostedAtMs();
                if (postedAtMs > postedAtMs2) {
                    postedAtMs = postedAtMs2;
                }
            }
            long jCoerceAtMost = RangesKt.coerceAtMost(postedAtMs, nowMs);
            Iterator<T> it10 = cite3.getCited().iterator();
            if (!it10.hasNext()) {
                throw new NoSuchElementException();
            }
            long postedAtMs3 = events.get(((Number) it10.next()).intValue()).getPostedAtMs();
            while (it10.hasNext()) {
                long postedAtMs4 = events.get(((Number) it10.next()).intValue()).getPostedAtMs();
                if (postedAtMs3 < postedAtMs4) {
                    postedAtMs3 = postedAtMs4;
                }
            }
            long jCoerceAtMost2 = RangesKt.coerceAtMost(postedAtMs3, nowMs);
            List listListOf = CollectionsKt.listOf(Long.valueOf(TopicPool.INSTANCE.dayOf(jCoerceAtMost2, zone)));
            Iterator it11 = it8;
            ObservedContact observedContact2 = this.contacts.get(str2);
            if (observedContact2 == null) {
                String packageName = events.get(((Number) CollectionsKt.first(cite3.getCited())).intValue()).getPackageName();
                Intrinsics.checkNotNull(strApply$nameOf);
                observedContact2 = new ObservedContact(str2, packageName, strApply$nameOf, jCoerceAtMost, jCoerceAtMost2, (Map) null, (Map) null, (List) null, (List) null, (ContactRelation) null, 992, (DefaultConstructorMarker) null);
            }
            ObservedContact observedContact3 = observedContact2;
            LinkedHashMap<String, ObservedContact> linkedHashMap8 = this.contacts;
            if (strApply$nameOf == null) {
                strApply$nameOf = observedContact3.getName();
            }
            String str3 = strApply$nameOf;
            long jMin = Math.min(observedContact3.getFirstSeenMs(), jCoerceAtMost);
            long jMax = Math.max(observedContact3.getLastSeenMs(), jCoerceAtMost2);
            List listAddDays = INSTANCE.addDays(observedContact3.getDays(), listListOf);
            LinkedHashSet<ContactType> types2 = cite3.getTypes();
            Map<ContactType, List<Long>> typeVotes = observedContact3.getTypeVotes();
            Iterator<T> it12 = types2.iterator();
            while (it12.hasNext()) {
                typeVotes = INSTANCE.vote(typeVotes, (ContactType) it12.next(), listListOf);
            }
            LinkedHashSet<ContactRelation> relations = cite3.getRelations();
            Map<ContactRelation, List<Long>> relationVotes = observedContact3.getRelationVotes();
            Iterator<T> it13 = relations.iterator();
            while (it13.hasNext()) {
                relationVotes = INSTANCE.vote(relationVotes, (ContactRelation) it13.next(), listListOf);
            }
            linkedHashMap8.put(str2, observedContact3.copy((3 & 1) != 0 ? observedContact3.id : null, (3 & 2) != 0 ? observedContact3.packageName : null, (3 & 4) != 0 ? observedContact3.name : str3, (3 & 8) != 0 ? observedContact3.firstSeenMs : jMin, (3 & 16) != 0 ? observedContact3.lastSeenMs : jMax, (3 & 32) != 0 ? observedContact3.typeVotes : typeVotes, (3 & 64) != 0 ? observedContact3.relationVotes : relationVotes, (3 & 128) != 0 ? observedContact3.days : listAddDays, (3 & 256) != 0 ? observedContact3.topics : null, (3 & 512) != 0 ? observedContact3.userRelation : null));
            it8 = it11;
            z6 = true;
        }
        for (Map.Entry<Integer, ? extends Set<String>> entry3 : topicsByEvent.entrySet()) {
            int iIntValue2 = entry3.getKey().intValue();
            Set<String> value = entry3.getValue();
            ContactIdentity.Identity identity3 = (ContactIdentity.Identity) CollectionsKt.getOrNull(arrayList2, iIntValue2);
            if (identity3 != null && (id = identity3.getId()) != null && (observedContact = this.contacts.get(id)) != null) {
                Set<String> set = value;
                List listTakeLast = CollectionsKt.takeLast(CollectionsKt.plus((Collection) CollectionsKt.minus((Iterable) observedContact.getTopics(), (Iterable) set), (Iterable) set), 12);
                if (!Intrinsics.areEqual(listTakeLast, observedContact.getTopics())) {
                    this.contacts.put(id, observedContact.copy((3 & 1) != 0 ? observedContact.id : null, (3 & 2) != 0 ? observedContact.packageName : null, (3 & 4) != 0 ? observedContact.name : null, (3 & 8) != 0 ? observedContact.firstSeenMs : 0L, (3 & 16) != 0 ? observedContact.lastSeenMs : 0L, (3 & 32) != 0 ? observedContact.typeVotes : null, (3 & 64) != 0 ? observedContact.relationVotes : null, (3 & 128) != 0 ? observedContact.days : null, (3 & 256) != 0 ? observedContact.topics : listTakeLast, (3 & 512) != 0 ? observedContact.userRelation : null));
                    z6 = true;
                }
            }
        }
        return new Applied(i3, linkedHashMap7, z6 || z5);
    }

    private static final String apply$nameOf(final List<LearnEvent> list, List<ContactIdentity.Identity> list2, String str) {
        IntRange indices = CollectionsKt.getIndices(list);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = indices.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Integer next = it.next();
            ContactIdentity.Identity identity = list2.get(next.intValue());
            if (Intrinsics.areEqual(identity != null ? identity.getId() : null, str)) {
                arrayList.add(next);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.ContactPool$apply$nameOf$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((LearnEvent) list.get(((Number) t).intValue())).getPostedAtMs()), Long.valueOf(((LearnEvent) list.get(((Number) t2).intValue())).getPostedAtMs()));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            ContactIdentity.Identity identity2 = list2.get(((Number) it2.next()).intValue());
            String name = identity2 != null ? identity2.getName() : null;
            if (name != null) {
                arrayList2.add(name);
            }
        }
        return (String) CollectionsKt.lastOrNull((List) arrayList2);
    }

    private static final void apply$drop(LinkedHashMap<ContactDrop, Integer> linkedHashMap, ContactDrop contactDrop) {
        LinkedHashMap<ContactDrop, Integer> linkedHashMap2 = linkedHashMap;
        Integer num = linkedHashMap.get(contactDrop);
        linkedHashMap2.put(contactDrop, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    /* JADX INFO: compiled from: ContactPool.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0005j\b\u0012\u0004\u0012\u00020\u000b`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR!\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\u0005j\b\u0012\u0004\u0012\u00020\u000e`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"com/wangzan101/mika/core/proactive/ContactPool$apply$Cite", "", "<init>", "()V", "cited", "Ljava/util/LinkedHashSet;", "", "Lkotlin/collections/LinkedHashSet;", "getCited", "()Ljava/util/LinkedHashSet;", "types", "Lcom/wangzan101/mika/core/proactive/ContactType;", "getTypes", "relations", "Lcom/wangzan101/mika/core/proactive/ContactRelation;", "getRelations", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Cite {
        private final LinkedHashSet<Integer> cited = new LinkedHashSet<>();
        private final LinkedHashSet<ContactType> types = new LinkedHashSet<>();
        private final LinkedHashSet<ContactRelation> relations = new LinkedHashSet<>();

        public final LinkedHashSet<Integer> getCited() {
            return this.cited;
        }

        public final LinkedHashSet<ContactType> getTypes() {
            return this.types;
        }

        public final LinkedHashSet<ContactRelation> getRelations() {
            return this.relations;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean maintain$lambda$15(Set set, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !set.contains(it);
    }

    public final boolean maintain(final long nowMs, final Set<String> liveTopics) {
        boolean z = liveTopics != null && forgetTopicsWhere(new Function1() { // from class: com.wangzan101.mika.core.proactive.ContactPool$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ContactPool.maintain$lambda$15(liveTopics, (String) obj));
            }
        });
        Collection<ObservedContact> collectionValues = this.contacts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((ObservedContact) obj).getUserRelation() == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((ObservedContact) obj2).retention(nowMs) < 0.1d) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            this.contacts.remove(((ObservedContact) it.next()).getId());
            z = true;
        }
        if (this.contacts.size() > 300) {
            Collection<ObservedContact> collectionValues2 = this.contacts.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : collectionValues2) {
                if (((ObservedContact) obj3).getUserRelation() == null) {
                    arrayList3.add(obj3);
                }
            }
            Iterator it2 = CollectionsKt.take(CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.core.proactive.ContactPool$maintain$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((ObservedContact) t).score(nowMs)), Double.valueOf(((ObservedContact) t2).score(nowMs)));
                }
            }), this.contacts.size() - 300).iterator();
            while (it2.hasNext()) {
                this.contacts.remove(((ObservedContact) it2.next()).getId());
                z = true;
            }
        }
        return z;
    }

    public final boolean remapTopic(String from, String into) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(into, "into");
        Collection<ObservedContact> collectionValues = this.contacts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        boolean z = false;
        for (Object obj : CollectionsKt.toList(collectionValues)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            ObservedContact observedContact = (ObservedContact) obj;
            if (observedContact.getTopics().contains(from)) {
                LinkedHashMap<String, ObservedContact> linkedHashMap = this.contacts;
                String id = observedContact.getId();
                List<String> topics = observedContact.getTopics();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(topics, 10));
                for (String str : topics) {
                    if (Intrinsics.areEqual(str, from)) {
                        str = into;
                    }
                    arrayList.add(str);
                }
                linkedHashMap.put(id, observedContact.copy((3 & 1) != 0 ? observedContact.id : null, (3 & 2) != 0 ? observedContact.packageName : null, (3 & 4) != 0 ? observedContact.name : null, (3 & 8) != 0 ? observedContact.firstSeenMs : 0L, (3 & 16) != 0 ? observedContact.lastSeenMs : 0L, (3 & 32) != 0 ? observedContact.typeVotes : null, (3 & 64) != 0 ? observedContact.relationVotes : null, (3 & 128) != 0 ? observedContact.days : null, (3 & 256) != 0 ? observedContact.topics : CollectionsKt.distinct(arrayList), (3 & 512) != 0 ? observedContact.userRelation : null));
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean forgetTopics$lambda$23(Set set, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return set.contains(it);
    }

    public final boolean forgetTopics(final Set<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return !ids.isEmpty() && forgetTopicsWhere(new Function1() { // from class: com.wangzan101.mika.core.proactive.ContactPool$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ContactPool.forgetTopics$lambda$23(ids, (String) obj));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean forgetTopicsWhere(Function1<? super String, Boolean> gone) {
        Collection<ObservedContact> collectionValues = this.contacts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        boolean z = false;
        for (Object obj : CollectionsKt.toList(collectionValues)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            ObservedContact observedContact = (ObservedContact) obj;
            List<String> topics = observedContact.getTopics();
            if (!(topics instanceof Collection) || !topics.isEmpty()) {
                Iterator<T> it = topics.iterator();
                while (it.hasNext()) {
                    if (gone.invoke(it.next()).booleanValue()) {
                        LinkedHashMap<String, ObservedContact> linkedHashMap = this.contacts;
                        String id = observedContact.getId();
                        List<String> topics2 = observedContact.getTopics();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : topics2) {
                            if (!gone.invoke(obj2).booleanValue()) {
                                arrayList.add(obj2);
                            }
                        }
                        linkedHashMap.put(id, observedContact.copy((3 & 1) != 0 ? observedContact.id : null, (3 & 2) != 0 ? observedContact.packageName : null, (3 & 4) != 0 ? observedContact.name : null, (3 & 8) != 0 ? observedContact.firstSeenMs : 0L, (3 & 16) != 0 ? observedContact.lastSeenMs : 0L, (3 & 32) != 0 ? observedContact.typeVotes : null, (3 & 64) != 0 ? observedContact.relationVotes : null, (3 & 128) != 0 ? observedContact.days : null, (3 & 256) != 0 ? observedContact.topics : arrayList, (3 & 512) != 0 ? observedContact.userRelation : null));
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    public final boolean setRelation(String id, ContactRelation relation) {
        Intrinsics.checkNotNullParameter(id, "id");
        ObservedContact observedContact = this.contacts.get(id);
        if (observedContact == null || observedContact.getUserRelation() == relation) {
            return false;
        }
        this.contacts.put(id, observedContact.copy((3 & 1) != 0 ? observedContact.id : null, (3 & 2) != 0 ? observedContact.packageName : null, (3 & 4) != 0 ? observedContact.name : null, (3 & 8) != 0 ? observedContact.firstSeenMs : 0L, (3 & 16) != 0 ? observedContact.lastSeenMs : 0L, (3 & 32) != 0 ? observedContact.typeVotes : null, (3 & 64) != 0 ? observedContact.relationVotes : null, (3 & 128) != 0 ? observedContact.days : null, (3 & 256) != 0 ? observedContact.topics : null, (3 & 512) != 0 ? observedContact.userRelation : relation));
        return true;
    }

    public static /* synthetic */ boolean delete$default(ContactPool contactPool, String str, ContactIdStrategy contactIdStrategy, int i, Object obj) {
        if ((i & 2) != 0) {
            contactIdStrategy = LearnTuning.INSTANCE.getCONTACT_ID();
        }
        return contactPool.delete(str, contactIdStrategy);
    }

    public final boolean delete(String id, ContactIdStrategy strategy) {
        String strOfStored$core;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        ObservedContact observedContactRemove = this.contacts.remove(id);
        if (observedContactRemove == null) {
            return false;
        }
        block(id);
        if (!INSTANCE.fromAnOlderStrategy(id) || (strOfStored$core = ContactIdentity.INSTANCE.ofStored$core(observedContactRemove.getPackageName(), observedContactRemove.getName(), strategy)) == null) {
            return true;
        }
        block(strOfStored$core);
        return true;
    }

    public static /* synthetic */ boolean forget$default(ContactPool contactPool, String str, ContactIdStrategy contactIdStrategy, int i, Object obj) {
        if ((i & 2) != 0) {
            contactIdStrategy = LearnTuning.INSTANCE.getCONTACT_ID();
        }
        return contactPool.forget(str, contactIdStrategy);
    }

    public final boolean forget(String id, ContactIdStrategy strategy) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (delete(id, strategy)) {
            return true;
        }
        if (this.blocked.contains(id)) {
            return false;
        }
        block(id);
        return true;
    }

    private final void block(String id) {
        this.blocked.remove(id);
        this.blocked.add(id);
        while (this.blocked.size() > 500) {
            LinkedHashSet<String> linkedHashSet = this.blocked;
            linkedHashSet.remove(CollectionsKt.first(linkedHashSet));
        }
    }

    public static /* synthetic */ boolean adoptIdentities$default(ContactPool contactPool, ContactIdStrategy contactIdStrategy, int i, Object obj) {
        if ((i & 1) != 0) {
            contactIdStrategy = LearnTuning.INSTANCE.getCONTACT_ID();
        }
        return contactPool.adoptIdentities(contactIdStrategy);
    }

    public final boolean adoptIdentities(ContactIdStrategy strategy) {
        String id;
        ObservedContact observedContactMerge;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (strategy != ContactIdStrategy.Title) {
            return false;
        }
        Set<String> setKeySet = this.contacts.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set<String> set = setKeySet;
        Companion companion = INSTANCE;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            if (companion.fromAnOlderStrategy((String) it.next())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (ObservedContact observedContact : this.contacts.values()) {
                    Intrinsics.checkNotNullExpressionValue(observedContact, "next(...)");
                    ObservedContact observedContactCopy = observedContact;
                    Companion companion2 = INSTANCE;
                    if (!companion2.fromAnOlderStrategy(observedContactCopy.getId()) || (id = ContactIdentity.INSTANCE.ofStored$core(observedContactCopy.getPackageName(), observedContactCopy.getName(), strategy)) == null) {
                        id = observedContactCopy.getId();
                    }
                    if (!this.blocked.contains(id)) {
                        if (!Intrinsics.areEqual(id, observedContactCopy.getId())) {
                            observedContactCopy = observedContactCopy.copy((3 & 1) != 0 ? observedContactCopy.id : id, (3 & 2) != 0 ? observedContactCopy.packageName : null, (3 & 4) != 0 ? observedContactCopy.name : null, (3 & 8) != 0 ? observedContactCopy.firstSeenMs : 0L, (3 & 16) != 0 ? observedContactCopy.lastSeenMs : 0L, (3 & 32) != 0 ? observedContactCopy.typeVotes : null, (3 & 64) != 0 ? observedContactCopy.relationVotes : null, (3 & 128) != 0 ? observedContactCopy.days : null, (3 & 256) != 0 ? observedContactCopy.topics : null, (3 & 512) != 0 ? observedContactCopy.userRelation : null);
                        }
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        ObservedContact observedContact2 = (ObservedContact) linkedHashMap.get(id);
                        if (observedContact2 != null && (observedContactMerge = companion2.merge(observedContact2, observedContactCopy)) != null) {
                            observedContactCopy = observedContactMerge;
                        }
                        linkedHashMap2.put(id, observedContactCopy);
                    }
                }
                this.contacts.clear();
                this.contacts.putAll(linkedHashMap);
                return true;
            }
        }
        return false;
    }

    public final boolean allowAgain() {
        if (this.blocked.isEmpty()) {
            return false;
        }
        this.blocked.clear();
        return true;
    }

    public final boolean clear() {
        if (this.contacts.isEmpty()) {
            return false;
        }
        this.contacts.clear();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearApp$lambda$26(String str, ObservedContact it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getPackageName(), str);
    }

    public final boolean clearApp(final String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Collection<ObservedContact> collectionValues = this.contacts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.removeAll(collectionValues, new Function1() { // from class: com.wangzan101.mika.core.proactive.ContactPool$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ContactPool.clearApp$lambda$26(packageName, (ObservedContact) obj));
            }
        });
    }

    public final boolean deleteSensitive() {
        Collection<ObservedContact> collectionValues = this.contacts.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        boolean z = false;
        for (Object obj : CollectionsKt.toList(collectionValues)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            ObservedContact observedContact = (ObservedContact) obj;
            if (observedContact.getRelationVotes().containsKey(ContactRelation.Partner)) {
                this.contacts.put(observedContact.getId(), observedContact.copy((3 & 1) != 0 ? observedContact.id : null, (3 & 2) != 0 ? observedContact.packageName : null, (3 & 4) != 0 ? observedContact.name : null, (3 & 8) != 0 ? observedContact.firstSeenMs : 0L, (3 & 16) != 0 ? observedContact.lastSeenMs : 0L, (3 & 32) != 0 ? observedContact.typeVotes : null, (3 & 64) != 0 ? observedContact.relationVotes : MapsKt.minus(observedContact.getRelationVotes(), ContactRelation.Partner), (3 & 128) != 0 ? observedContact.days : null, (3 & 256) != 0 ? observedContact.topics : null, (3 & 512) != 0 ? observedContact.userRelation : null));
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: compiled from: ContactPool.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002J*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0002JU\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u0002H\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u0015\"\u0004\b\u0000\u0010\u00162\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u0002H\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u00152\u0006\u0010\u0018\u001a\u0002H\u00162\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0002¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/proactive/ContactPool$Companion;", "", "<init>", "()V", "knownType", "Lcom/wangzan101/mika/core/proactive/ContactType;", "groups", "", "", "fromAnOlderStrategy", "id", "", "merge", "Lcom/wangzan101/mika/core/proactive/ObservedContact;", "a", "b", "addDays", "", "old", "days", "vote", "", ExifInterface.GPS_DIRECTION_TRUE, "votes", "value", "(Ljava/util/Map;Ljava/lang/Object;Ljava/util/List;)Ljava/util/Map;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ContactType knownType(List<Boolean> groups) {
            if (groups.isEmpty()) {
                return null;
            }
            List<Boolean> list = groups;
            boolean z = list instanceof Collection;
            if (!z || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((Boolean) it.next()) == null) {
                        return null;
                    }
                }
            }
            if (!z || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (!Intrinsics.areEqual(it2.next(), (Object) true)) {
                        if (!z || !list.isEmpty()) {
                            Iterator<T> it3 = list.iterator();
                            while (it3.hasNext()) {
                                if (Intrinsics.areEqual(it3.next(), (Object) true)) {
                                    return null;
                                }
                            }
                        }
                        return ContactType.Person;
                    }
                }
            }
            return ContactType.Group;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean fromAnOlderStrategy(String id) {
            String prefix = ContactIdStrategy.KeyAndTitle.getPrefix();
            if (id.length() != prefix.length() + 16 || !StringsKt.startsWith$default(id, prefix, false, 2, (Object) null)) {
                return false;
            }
            String strDrop = StringsKt.drop(id, prefix.length());
            for (int i = 0; i < strDrop.length(); i++) {
                char cCharAt = strDrop.charAt(i);
                if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ObservedContact merge(ObservedContact a, ObservedContact b) {
            Pair pair = b.getLastSeenMs() >= a.getLastSeenMs() ? TuplesKt.to(a, b) : TuplesKt.to(b, a);
            ObservedContact observedContact = (ObservedContact) pair.component1();
            ObservedContact observedContact2 = (ObservedContact) pair.component2();
            String name = observedContact2.getName();
            long jMin = Math.min(a.getFirstSeenMs(), b.getFirstSeenMs());
            long jMax = Math.max(a.getLastSeenMs(), b.getLastSeenMs());
            Map mapMerge$votes = merge$votes(a.getTypeVotes(), b.getTypeVotes());
            Map mapMerge$votes2 = merge$votes(a.getRelationVotes(), b.getRelationVotes());
            List<Long> listAddDays = addDays(a.getDays(), b.getDays());
            List listTakeLast = CollectionsKt.takeLast(CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.minus((Iterable) observedContact.getTopics(), (Iterable) CollectionsKt.toSet(observedContact2.getTopics())), (Iterable) observedContact2.getTopics())), 12);
            ContactRelation userRelation = observedContact2.getUserRelation();
            if (userRelation == null) {
                userRelation = observedContact.getUserRelation();
            }
            return a.copy((3 & 1) != 0 ? a.id : null, (3 & 2) != 0 ? a.packageName : null, (3 & 4) != 0 ? a.name : name, (3 & 8) != 0 ? a.firstSeenMs : jMin, (3 & 16) != 0 ? a.lastSeenMs : jMax, (3 & 32) != 0 ? a.typeVotes : mapMerge$votes, (3 & 64) != 0 ? a.relationVotes : mapMerge$votes2, (3 & 128) != 0 ? a.days : listAddDays, (3 & 256) != 0 ? a.topics : listTakeLast, (3 & 512) != 0 ? a.userRelation : userRelation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static final <K> Map<K, List<Long>> merge$votes(Map<K, ? extends List<Long>> map, Map<K, ? extends List<Long>> map2) {
            Set setPlus = SetsKt.plus((Set) map.keySet(), (Iterable) map2.keySet());
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setPlus, 10)), 16));
            for (Object obj : setPlus) {
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                Companion companion = ContactPool.INSTANCE;
                List<Long> listEmptyList = map.get(obj);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List<Long> listEmptyList2 = map2.get(obj);
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                linkedHashMap2.put(obj, companion.addDays(listEmptyList, listEmptyList2));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<Long> addDays(List<Long> old, List<Long> days) {
            return CollectionsKt.takeLast(CollectionsKt.toList(CollectionsKt.toSortedSet(CollectionsKt.plus((Collection) old, (Iterable) days))), 60);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <T> Map<T, List<Long>> vote(Map<T, ? extends List<Long>> votes, T value, List<Long> days) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(votes);
            List<Long> listEmptyList = votes.get(value);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            linkedHashMap.put(value, addDays(listEmptyList, days));
            return linkedHashMap;
        }
    }
}
