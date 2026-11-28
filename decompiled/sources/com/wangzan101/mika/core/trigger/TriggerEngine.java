package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006J\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006J\u001e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/trigger/TriggerEngine;", "", "store", "Lcom/wangzan101/mika/core/trigger/TriggerStore;", "scheduleAlarm", "Lkotlin/Function1;", "", "", "isIdle", "Lkotlin/Function0;", "", "idleRetryMs", "dispatch", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "Lcom/wangzan101/mika/core/trigger/TriggerWindow;", "<init>", "(Lcom/wangzan101/mika/core/trigger/TriggerStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;JLkotlin/jvm/functions/Function2;)V", "rearm", "nowMs", "setEnabled", "id", "", PocketGuardManager.ENABLED, "rezone", "fromZone", "toZone", "Ljava/time/ZoneId;", "fire", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TriggerEngine {
    private final Function2<TriggerDefinition, TriggerWindow, Unit> dispatch;
    private final long idleRetryMs;
    private final Function0<Boolean> isIdle;
    private final Function1<Long, Unit> scheduleAlarm;
    private final TriggerStore store;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TriggerEngine(TriggerStore store, Function1<? super Long, Unit> scheduleAlarm, Function0<Boolean> isIdle, long j, Function2<? super TriggerDefinition, ? super TriggerWindow, Unit> dispatch) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(scheduleAlarm, "scheduleAlarm");
        Intrinsics.checkNotNullParameter(isIdle, "isIdle");
        Intrinsics.checkNotNullParameter(dispatch, "dispatch");
        this.store = store;
        this.scheduleAlarm = scheduleAlarm;
        this.isIdle = isIdle;
        this.idleRetryMs = j;
        this.dispatch = dispatch;
    }

    public /* synthetic */ TriggerEngine(TriggerStore triggerStore, Function1 function1, Function0 function0, long j, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(triggerStore, function1, (i & 4) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.trigger.TriggerEngine$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TriggerEngine._init_$lambda$0());
            }
        } : function0, (i & 8) != 0 ? 60000L : j, function2);
    }

    public final void rearm(long nowMs) {
        Long l;
        List<TriggerWindow> listWindows = this.store.windows();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listWindows) {
            if (((TriggerWindow) obj).getState() == TriggerWindowState.Claimed) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.store.mark(((TriggerWindow) it.next()).getKey(), TriggerWindowState.Unknown, "process restarted before dispatch confirmation");
        }
        boolean zBooleanValue = this.isIdle.invoke().booleanValue();
        List<TriggerWindow> listWindows2 = this.store.windows();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listWindows2) {
            TriggerWindow triggerWindow = (TriggerWindow) obj2;
            if (triggerWindow.getState() == TriggerWindowState.Claimed || triggerWindow.getState() == TriggerWindowState.Dispatched || triggerWindow.getState() == TriggerWindowState.ActionDispatched) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((TriggerWindow) it2.next()).getTriggerId());
        }
        Set set = CollectionsKt.toSet(arrayList4);
        Function1<Long, Unit> function1 = this.scheduleAlarm;
        List<TriggerDefinition> listAll = this.store.all();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : listAll) {
            TriggerDefinition triggerDefinition = (TriggerDefinition) obj3;
            if (triggerDefinition.getEnabled() && (set.contains(triggerDefinition.getId()) || !TriggersKt.slotTaken(triggerDefinition, listWindows2))) {
                arrayList5.add(obj3);
            }
        }
        Iterator it3 = arrayList5.iterator();
        if (it3.hasNext()) {
            TriggerDefinition triggerDefinition2 = (TriggerDefinition) it3.next();
            Long lValueOf = Long.valueOf(set.contains(triggerDefinition2.getId()) ? this.idleRetryMs + nowMs : Math.max((!triggerDefinition2.getIdleOnly() || zBooleanValue) ? nowMs : this.idleRetryMs + nowMs, triggerDefinition2.getNextAtMs()));
            while (it3.hasNext()) {
                TriggerDefinition triggerDefinition3 = (TriggerDefinition) it3.next();
                Long lValueOf2 = Long.valueOf(set.contains(triggerDefinition3.getId()) ? this.idleRetryMs + nowMs : Math.max((!triggerDefinition3.getIdleOnly() || zBooleanValue) ? nowMs : this.idleRetryMs + nowMs, triggerDefinition3.getNextAtMs()));
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        function1.invoke(l);
    }

    public final boolean setEnabled(String id, boolean enabled, long nowMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        TriggerDefinition triggerDefinition = this.store.get(id);
        if (triggerDefinition == null) {
            return false;
        }
        if (enabled && TriggersKt.slotTaken(triggerDefinition, this.store.windows())) {
            return false;
        }
        this.store.upsert(triggerDefinition.copy((1900543 & 1) != 0 ? triggerDefinition.id : null, (1900543 & 2) != 0 ? triggerDefinition.threadId : null, (1900543 & 4) != 0 ? triggerDefinition.goal : null, (1900543 & 8) != 0 ? triggerDefinition.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinition.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition.enabled : enabled, (1900543 & 128) != 0 ? triggerDefinition.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinition.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinition.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinition.source : null));
        rearm(nowMs);
        return true;
    }

    public final void rezone(long nowMs, String fromZone, ZoneId toZone) {
        Intrinsics.checkNotNullParameter(fromZone, "fromZone");
        Intrinsics.checkNotNullParameter(toZone, "toZone");
        if (Intrinsics.areEqual(fromZone, toZone.getId())) {
            return;
        }
        List<TriggerDefinition> listAll = this.store.all();
        ArrayList<TriggerDefinition> arrayList = new ArrayList();
        for (Object obj : listAll) {
            TriggerDefinition triggerDefinition = (TriggerDefinition) obj;
            if (triggerDefinition.getEnabled() && triggerDefinition.getCalendarTime() != null && Intrinsics.areEqual(triggerDefinition.getCalendarZone(), fromZone)) {
                arrayList.add(obj);
            }
        }
        for (TriggerDefinition triggerDefinition2 : arrayList) {
            TriggerStore triggerStore = this.store;
            String id = toZone.getId();
            List<String> listCalendarClocks = triggerDefinition2.calendarClocks();
            String id2 = toZone.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            triggerStore.upsert(triggerDefinition2.copy((1900543 & 1) != 0 ? triggerDefinition2.id : null, (1900543 & 2) != 0 ? triggerDefinition2.threadId : null, (1900543 & 4) != 0 ? triggerDefinition2.goal : null, (1900543 & 8) != 0 ? triggerDefinition2.nextAtMs : TriggersKt.nextCalendarAt(listCalendarClocks, id2, triggerDefinition2.getCalendarDays(), nowMs), (1900543 & 16) != 0 ? triggerDefinition2.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition2.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition2.enabled : false, (1900543 & 128) != 0 ? triggerDefinition2.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition2.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition2.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition2.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition2.calendarZone : id, (1900543 & 4096) != 0 ? triggerDefinition2.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition2.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition2.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition2.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition2.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinition2.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinition2.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition2.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinition2.source : null));
        }
        rearm(nowMs);
    }

    public final void fire(long nowMs) {
        final boolean zBooleanValue = this.isIdle.invoke().booleanValue();
        for (TriggerWindow triggerWindow : this.store.claimDue(nowMs, new Function1() { // from class: com.wangzan101.mika.core.trigger.TriggerEngine$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TriggerEngine.fire$lambda$9(zBooleanValue, (TriggerDefinition) obj));
            }
        })) {
            TriggerDefinition triggerDefinition = this.store.get(triggerWindow.getTriggerId());
            if (triggerDefinition != null) {
                try {
                    this.dispatch.invoke(triggerDefinition, triggerWindow);
                    TriggerStore.DefaultImpls.mark$default(this.store, triggerWindow.getKey(), TriggerWindowState.Dispatched, null, 4, null);
                } catch (Exception e) {
                    this.store.mark(triggerWindow.getKey(), TriggerWindowState.Unknown, Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName());
                }
            }
        }
        rearm(nowMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fire$lambda$9(boolean z, TriggerDefinition it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.getIdleOnly() || z;
    }
}
