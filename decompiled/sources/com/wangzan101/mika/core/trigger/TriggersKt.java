package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0018\u0010\u0007\u001a\u00020\b*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a\u0018\u0010\n\u001a\u00020\b*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a,\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0010\u001a\u00020\f\u001a2\u0010\u000b\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0010\u001a\u00020\f\u001a\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u001a\u0012\u0010\u0015\u001a\u00020\t*\u00020\t2\u0006\u0010\u0016\u001a\u00020\f\u001a$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0001\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"failureStreakBefore", "", "windows", "", "Lcom/wangzan101/mika/core/trigger/TriggerWindow;", "currentKey", "", "slotTaken", "", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "canToggle", "nextCalendarAt", "", "time", "zone", "days", "afterMs", "times", "CALENDAR_CLOCK", "Ljava/time/format/DateTimeFormatter;", "normalizedCalendarTimes", "rescheduledTo", "nextAtMs", "upcoming", "def", "count", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TriggersKt {
    private static final DateTimeFormatter CALENDAR_CLOCK;

    /* JADX INFO: compiled from: Triggers.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TriggerWindowState.values().length];
            try {
                iArr[TriggerWindowState.Failed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TriggerWindowState.Delivered.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TriggerWindowState.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int failureStreakBefore(List<TriggerWindow> windows, String currentKey) {
        Object next;
        Intrinsics.checkNotNullParameter(windows, "windows");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        List<TriggerWindow> list = windows;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TriggerWindow) next).getKey(), currentKey));
        TriggerWindow triggerWindow = (TriggerWindow) next;
        int i = 0;
        if (triggerWindow == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            TriggerWindow triggerWindow2 = (TriggerWindow) obj;
            if (Intrinsics.areEqual(triggerWindow2.getTriggerId(), triggerWindow.getTriggerId()) && triggerWindow2.getDueAtMs() < triggerWindow.getDueAtMs()) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.trigger.TriggersKt$failureStreakBefore$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((TriggerWindow) t2).getDueAtMs()), Long.valueOf(((TriggerWindow) t).getDueAtMs()));
            }
        }).iterator();
        while (it2.hasNext()) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[((TriggerWindow) it2.next()).getState().ordinal()];
            if (i2 == 1) {
                i++;
            } else if (i2 == 2 || i2 == 3) {
                return i;
            }
        }
        return i;
    }

    public static final boolean slotTaken(TriggerDefinition triggerDefinition, List<TriggerWindow> windows) {
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        Intrinsics.checkNotNullParameter(windows, "windows");
        List<TriggerWindow> list = windows;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (TriggerWindow triggerWindow : list) {
            if (Intrinsics.areEqual(triggerWindow.getTriggerId(), triggerDefinition.getId()) && triggerWindow.getDueAtMs() == triggerDefinition.getNextAtMs()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean canToggle(TriggerDefinition triggerDefinition, List<TriggerWindow> windows) {
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        Intrinsics.checkNotNullParameter(windows, "windows");
        return triggerDefinition.getEnabled() || !slotTaken(triggerDefinition, windows);
    }

    public static final long nextCalendarAt(String time, String zone, List<Integer> days, long j) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(days, "days");
        return nextCalendarAt((List<String>) CollectionsKt.listOf(time), zone, days, j);
    }

    /* JADX WARN: Type inference failed for: r5v7, types: [java.time.ZonedDateTime] */
    public static final long nextCalendarAt(List<String> times, String zone, List<Integer> days, long j) {
        Intrinsics.checkNotNullParameter(times, "times");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(days, "days");
        if (times.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<String> list = times;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LocalTime.parse((CharSequence) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        ZoneId zoneIdOf = ZoneId.of(zone);
        LocalDate localDate = Instant.ofEpochMilli(j).atZone(zoneIdOf).toLocalDate();
        for (int i = 0; i < 9; i++) {
            if (days.isEmpty() || days.contains(Integer.valueOf(localDate.getDayOfWeek().getValue()))) {
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Long.valueOf(localDate.atTime((LocalTime) it2.next()).atZone(zoneIdOf).toInstant().toEpochMilli()));
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : arrayList4) {
                    if (((Number) obj).longValue() > j) {
                        arrayList5.add(obj);
                    }
                }
                Long l = (Long) CollectionsKt.minOrNull((Iterable) arrayList5);
                if (l != null) {
                    return l.longValue();
                }
            }
            localDate = localDate.plusDays(1L);
        }
        throw new IllegalStateException("calendar schedule has no matching day".toString());
    }

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        CALENDAR_CLOCK = dateTimeFormatterOfPattern;
    }

    public static final List<String> normalizedCalendarTimes(List<String> times) {
        Intrinsics.checkNotNullParameter(times, "times");
        if (times.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<String> list = times;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            LocalTime localTime = LocalTime.parse(StringsKt.trim((CharSequence) it.next()).toString());
            if (localTime.getSecond() != 0 || localTime.getNano() != 0) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            arrayList.add(CALENDAR_CLOCK.format(localTime));
        }
        return CollectionsKt.sorted(CollectionsKt.distinct(arrayList));
    }

    public static final TriggerDefinition rescheduledTo(TriggerDefinition triggerDefinition, long j) {
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        String calendarZone = triggerDefinition.getCalendarZone();
        List<String> listEmptyList = triggerDefinition.getCalendarTime() == null ? CollectionsKt.emptyList() : normalizedCalendarTimes(CollectionsKt.plus((Collection) CollectionsKt.listOfNotNull(calendarZone != null ? CALENDAR_CLOCK.format(Instant.ofEpochMilli(j).atZone(ZoneId.of(calendarZone))) : null), (Iterable) CollectionsKt.drop(triggerDefinition.getCalendarTimes(), 1)));
        return triggerDefinition.copy((1900543 & 1) != 0 ? triggerDefinition.id : null, (1900543 & 2) != 0 ? triggerDefinition.threadId : null, (1900543 & 4) != 0 ? triggerDefinition.goal : null, (1900543 & 8) != 0 ? triggerDefinition.nextAtMs : j, (1900543 & 16) != 0 ? triggerDefinition.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition.enabled : true, (1900543 & 128) != 0 ? triggerDefinition.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition.calendarTime : (String) CollectionsKt.firstOrNull((List) listEmptyList), (1900543 & 2048) != 0 ? triggerDefinition.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinition.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinition.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition.calendarTimes : listEmptyList, (1900543 & 1048576) != 0 ? triggerDefinition.source : null);
    }

    public static final List<Long> upcoming(TriggerDefinition def, long j, int i) {
        long jNextCalendarAt;
        Intrinsics.checkNotNullParameter(def, "def");
        if (i <= 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        if (def.getCalendarTime() != null) {
            if (def.getNextAtMs() >= j) {
                jNextCalendarAt = def.getNextAtMs();
            } else {
                List<String> listCalendarClocks = def.calendarClocks();
                String calendarZone = def.getCalendarZone();
                Intrinsics.checkNotNull(calendarZone);
                jNextCalendarAt = nextCalendarAt(listCalendarClocks, calendarZone, def.getCalendarDays(), j);
            }
            while (i2 < i) {
                arrayList.add(Long.valueOf(jNextCalendarAt));
                List<String> listCalendarClocks2 = def.calendarClocks();
                String calendarZone2 = def.getCalendarZone();
                Intrinsics.checkNotNull(calendarZone2);
                jNextCalendarAt = nextCalendarAt(listCalendarClocks2, calendarZone2, def.getCalendarDays(), jNextCalendarAt);
                i2++;
            }
        } else if (def.getIntervalMs() != null && def.getIntervalMs().longValue() > 0) {
            long nextAtMs = def.getNextAtMs();
            if (nextAtMs < j) {
                nextAtMs += ((((j - nextAtMs) - 1) / def.getIntervalMs().longValue()) + 1) * def.getIntervalMs().longValue();
            }
            while (i2 < i) {
                arrayList.add(Long.valueOf(nextAtMs));
                nextAtMs += def.getIntervalMs().longValue();
                i2++;
            }
        } else {
            arrayList.add(Long.valueOf(def.getNextAtMs()));
        }
        return arrayList;
    }
}
