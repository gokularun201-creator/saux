package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\tJ\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0013\u0010\u0016\u001a\r\u0012\t\u0012\u00070\t¢\u0006\u0002\b\u00180\u0017H\u0016J\u0013\u0010\u0019\u001a\r\u0012\t\u0012\u00070\f¢\u0006\u0002\b\u00180\u0017H\u0016J*\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u001eH\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\"\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010&\u001a\u00020\u000fH\u0016R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/trigger/MemoryTriggerStore;", "Lcom/wangzan101/mika/core/trigger/TriggerStore;", "initial", "Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;", "<init>", "(Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;)V", "triggers", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "Lkotlin/collections/LinkedHashMap;", "ledger", "Lcom/wangzan101/mika/core/trigger/TriggerWindow;", "snapshot", "upsert", "", "trigger", "edit", "", "remove", "id", "get", McpCategory.ALL, "", "Lkotlin/jvm/internal/EnhancedNullability;", "windows", "claimDue", "nowMs", "", "eligible", "Lkotlin/Function1;", "claimNow", "mark", "key", "state", "Lcom/wangzan101/mika/core/trigger/TriggerWindowState;", HelperHandoff.KEY_REASON, "pruneCompleted", "retireDeliveredOneShots", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryTriggerStore implements TriggerStore {
    private final LinkedHashMap<String, TriggerWindow> ledger;
    private final LinkedHashMap<String, TriggerDefinition> triggers;

    /* JADX WARN: Multi-variable type inference failed */
    public MemoryTriggerStore() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MemoryTriggerStore(TriggerSnapshot initial) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.triggers = new LinkedHashMap<>();
        this.ledger = new LinkedHashMap<>();
        for (TriggerDefinition triggerDefinition : initial.getTriggers()) {
            this.triggers.put(triggerDefinition.getId(), triggerDefinition);
        }
        for (TriggerWindow triggerWindow : initial.getWindows()) {
            this.ledger.put(triggerWindow.getKey(), triggerWindow);
        }
    }

    public /* synthetic */ MemoryTriggerStore(TriggerSnapshot triggerSnapshot, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TriggerSnapshot(CollectionsKt.emptyList(), CollectionsKt.emptyList()) : triggerSnapshot);
    }

    public final synchronized TriggerSnapshot snapshot() {
        List list;
        Collection<TriggerWindow> collectionValues;
        Collection<TriggerDefinition> collectionValues2 = this.triggers.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        list = CollectionsKt.toList(collectionValues2);
        collectionValues = this.ledger.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return new TriggerSnapshot(list, CollectionsKt.toList(collectionValues));
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized void upsert(TriggerDefinition trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.triggers.put(trigger.getId(), trigger);
    }

    public final synchronized boolean edit(TriggerDefinition trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        TriggerDefinition triggerDefinition = this.triggers.get(trigger.getId());
        if (triggerDefinition == null) {
            return false;
        }
        if (triggerDefinition.getConditionGoal() != null) {
            Collection<TriggerWindow> collectionValues = this.ledger.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                TriggerWindow triggerWindow = (TriggerWindow) obj;
                if (Intrinsics.areEqual(triggerWindow.getTriggerId(), trigger.getId()) && (triggerWindow.getState() == TriggerWindowState.Claimed || triggerWindow.getState() == TriggerWindowState.Dispatched)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                mark(((TriggerWindow) it.next()).getKey(), TriggerWindowState.Skipped, ConditionCheckKt.CONDITION_PLAN_EDITED);
            }
        }
        this.triggers.put(trigger.getId(), ConditionCheckKt.withConditionHistoryFrom(trigger, triggerDefinition));
        return true;
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized void remove(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.triggers.remove(id);
        Set<Map.Entry<String, TriggerWindow>> setEntrySet = this.ledger.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.wangzan101.mika.core.trigger.MemoryTriggerStore$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MemoryTriggerStore.remove$lambda$4(id, (Map.Entry) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean remove$lambda$4(String str, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(((TriggerWindow) it.getValue()).getTriggerId(), str);
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized TriggerDefinition get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.triggers.get(id);
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized List<TriggerDefinition> all() {
        Collection<TriggerDefinition> collectionValues;
        collectionValues = this.triggers.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized List<TriggerWindow> windows() {
        Collection<TriggerWindow> collectionValues;
        collectionValues = this.ledger.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized List<TriggerWindow> claimDue(long nowMs, Function1<? super TriggerDefinition, Boolean> eligible) {
        ArrayList arrayList;
        TriggerDefinition triggerDefinitionCopy;
        Intrinsics.checkNotNullParameter(eligible, "eligible");
        Collection<TriggerWindow> collectionValues = this.ledger.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionValues) {
            TriggerWindow triggerWindow = (TriggerWindow) obj;
            if (triggerWindow.getState() == TriggerWindowState.Claimed || triggerWindow.getState() == TriggerWindowState.Dispatched || triggerWindow.getState() == TriggerWindowState.ActionDispatched) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((TriggerWindow) it.next()).getTriggerId());
        }
        Set set = CollectionsKt.toSet(arrayList4);
        Collection<TriggerDefinition> collectionValues2 = this.triggers.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : collectionValues2) {
            TriggerDefinition triggerDefinition = (TriggerDefinition) obj2;
            if (triggerDefinition.getEnabled() && !set.contains(triggerDefinition.getId()) && triggerDefinition.getNextAtMs() <= nowMs) {
                if (this.ledger.get(triggerDefinition.getId() + ":" + triggerDefinition.getNextAtMs()) == null) {
                    Intrinsics.checkNotNull(triggerDefinition);
                    if (eligible.invoke(triggerDefinition).booleanValue()) {
                        arrayList5.add(obj2);
                    }
                }
            }
        }
        ArrayList<TriggerDefinition> arrayList6 = arrayList5;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
        for (TriggerDefinition triggerDefinition2 : arrayList6) {
            Long intervalMs = triggerDefinition2.getIntervalMs();
            long nextAtMs = intervalMs == null ? 0L : (nowMs - triggerDefinition2.getNextAtMs()) / intervalMs.longValue();
            TriggerWindow triggerWindow2 = new TriggerWindow(triggerDefinition2.getId(), triggerDefinition2.getNextAtMs(), nowMs, nextAtMs, (TriggerWindowState) null, (String) null, 48, (DefaultConstructorMarker) null);
            this.ledger.put(triggerWindow2.getKey(), triggerWindow2);
            LinkedHashMap<String, TriggerDefinition> linkedHashMap = this.triggers;
            String id = triggerDefinition2.getId();
            if (triggerDefinition2.getCalendarTime() != null) {
                List<String> listCalendarClocks = triggerDefinition2.calendarClocks();
                String calendarZone = triggerDefinition2.getCalendarZone();
                Intrinsics.checkNotNull(calendarZone);
                triggerDefinitionCopy = triggerDefinition2.copy((1900543 & 1) != 0 ? triggerDefinition2.id : null, (1900543 & 2) != 0 ? triggerDefinition2.threadId : null, (1900543 & 4) != 0 ? triggerDefinition2.goal : null, (1900543 & 8) != 0 ? triggerDefinition2.nextAtMs : TriggersKt.nextCalendarAt(listCalendarClocks, calendarZone, triggerDefinition2.getCalendarDays(), nowMs), (1900543 & 16) != 0 ? triggerDefinition2.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition2.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition2.enabled : false, (1900543 & 128) != 0 ? triggerDefinition2.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition2.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition2.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition2.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition2.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition2.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition2.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition2.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition2.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition2.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinition2.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinition2.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition2.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinition2.source : null);
            } else if (intervalMs != null) {
                triggerDefinitionCopy = triggerDefinition2.copy((1900543 & 1) != 0 ? triggerDefinition2.id : null, (1900543 & 2) != 0 ? triggerDefinition2.threadId : null, (1900543 & 4) != 0 ? triggerDefinition2.goal : null, (1900543 & 8) != 0 ? triggerDefinition2.nextAtMs : triggerDefinition2.getNextAtMs() + ((nextAtMs + 1) * intervalMs.longValue()), (1900543 & 16) != 0 ? triggerDefinition2.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition2.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition2.enabled : false, (1900543 & 128) != 0 ? triggerDefinition2.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition2.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition2.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition2.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition2.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition2.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition2.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition2.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition2.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition2.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinition2.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinition2.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition2.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinition2.source : null);
            } else {
                triggerDefinitionCopy = triggerDefinition2.copy((1900543 & 1) != 0 ? triggerDefinition2.id : null, (1900543 & 2) != 0 ? triggerDefinition2.threadId : null, (1900543 & 4) != 0 ? triggerDefinition2.goal : null, (1900543 & 8) != 0 ? triggerDefinition2.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinition2.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition2.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition2.enabled : false, (1900543 & 128) != 0 ? triggerDefinition2.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition2.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition2.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition2.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition2.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition2.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition2.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition2.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition2.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition2.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinition2.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinition2.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition2.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinition2.source : null);
            }
            linkedHashMap.put(id, triggerDefinitionCopy);
            arrayList.add(triggerWindow2);
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized TriggerWindow claimNow(String id, long nowMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.triggers.get(id) != null) {
            Collection<TriggerWindow> collectionValues = this.ledger.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Collection<TriggerWindow> collection = collectionValues;
            if (!collection.isEmpty()) {
                for (TriggerWindow triggerWindow : collection) {
                    if (!Intrinsics.areEqual(triggerWindow.getTriggerId(), id) || !SetsKt.setOf((Object[]) new TriggerWindowState[]{TriggerWindowState.Claimed, TriggerWindowState.Dispatched, TriggerWindowState.ActionDispatched}).contains(triggerWindow.getState())) {
                    }
                }
            }
            for (Object obj : SequencesKt.generateSequence(Long.valueOf(nowMs), (Function1<? super Long, ? extends Long>) new Function1() { // from class: com.wangzan101.mika.core.trigger.MemoryTriggerStore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MemoryTriggerStore.claimNow$lambda$10(((Long) obj2).longValue());
                }
            })) {
                if (!this.ledger.containsKey(id + ":" + ((Number) obj).longValue())) {
                    TriggerWindow triggerWindow2 = new TriggerWindow(id, ((Number) obj).longValue(), nowMs, 0L, (TriggerWindowState) null, (String) null, 56, (DefaultConstructorMarker) null);
                    this.ledger.put(triggerWindow2.getKey(), triggerWindow2);
                    return triggerWindow2;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long claimNow$lambda$10(long j) {
        return Long.valueOf(j + 1);
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized boolean mark(String key, TriggerWindowState state, String reason) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(state, "state");
        TriggerWindow triggerWindow = this.ledger.get(key);
        if (triggerWindow == null) {
            return false;
        }
        if (triggerWindow.getState() != TriggerWindowState.Delivered && triggerWindow.getState() != TriggerWindowState.Skipped && triggerWindow.getState() != TriggerWindowState.Failed) {
            this.ledger.put(key, triggerWindow.copy((15 & 1) != 0 ? triggerWindow.triggerId : null, (15 & 2) != 0 ? triggerWindow.dueAtMs : 0L, (15 & 4) != 0 ? triggerWindow.claimedAtMs : 0L, (15 & 8) != 0 ? triggerWindow.missedIntervals : 0L, (15 & 16) != 0 ? triggerWindow.state : state, (15 & 32) != 0 ? triggerWindow.reason : reason));
            if (state == TriggerWindowState.Delivered || state == TriggerWindowState.Skipped || state == TriggerWindowState.Failed || state == TriggerWindowState.Unknown) {
                pruneCompleted(triggerWindow.getTriggerId());
            }
            return true;
        }
        return false;
    }

    private final void pruneCompleted(String id) {
        Collection<TriggerWindow> collectionValues = this.ledger.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            TriggerWindow triggerWindow = (TriggerWindow) obj;
            if (Intrinsics.areEqual(triggerWindow.getTriggerId(), id) && SetsKt.setOf((Object[]) new TriggerWindowState[]{TriggerWindowState.Delivered, TriggerWindowState.Skipped, TriggerWindowState.Failed, TriggerWindowState.Unknown}).contains(triggerWindow.getState())) {
                arrayList.add(obj);
            }
        }
        Iterator it = CollectionsKt.drop(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.trigger.MemoryTriggerStore$pruneCompleted$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((TriggerWindow) t2).getDueAtMs()), Long.valueOf(((TriggerWindow) t).getDueAtMs()));
            }
        }), 100).iterator();
        while (it.hasNext()) {
            this.ledger.remove(((TriggerWindow) it.next()).getKey());
        }
    }

    @Override // com.wangzan101.mika.core.trigger.TriggerStore
    public synchronized void retireDeliveredOneShots() {
        Collection<TriggerDefinition> collectionValues = this.triggers.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            TriggerDefinition triggerDefinition = (TriggerDefinition) obj;
            if (triggerDefinition.getIntervalMs() == null && triggerDefinition.getCalendarTime() == null) {
                Collection<TriggerWindow> collectionValues2 = this.ledger.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                Collection<TriggerWindow> collection = collectionValues2;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    for (TriggerWindow triggerWindow : collection) {
                        if (Intrinsics.areEqual(triggerWindow.getTriggerId(), triggerDefinition.getId()) && triggerWindow.getDueAtMs() == triggerDefinition.getNextAtMs() && triggerWindow.getState() == TriggerWindowState.Delivered) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList<String> arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((TriggerDefinition) it.next()).getId());
        }
        for (final String str : arrayList3) {
            this.triggers.remove(str);
            Set<Map.Entry<String, TriggerWindow>> setEntrySet = this.ledger.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.wangzan101.mika.core.trigger.MemoryTriggerStore$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(MemoryTriggerStore.retireDeliveredOneShots$lambda$20$lambda$19(str, (Map.Entry) obj2));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean retireDeliveredOneShots$lambda$20$lambda$19(String str, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(((TriggerWindow) it.getValue()).getTriggerId(), str);
    }
}
