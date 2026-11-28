package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: PlanEditor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003\u001a\u000e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b\u001a\u0018\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003\u001a\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u0003\u001a\u000e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000e\u001a\u0014\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u001a\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0016\u001a\n\u0010\u0017\u001a\u00020\u0014*\u00020\u0018\u001a\u0012\u0010\u0019\u001a\u00020\u0014*\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0005\u001a\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0002\u001a:\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020!\u001a\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"EDIT_TIME", "Ljava/time/format/DateTimeFormatter;", "formatPlanEditorTime", "", "atMs", "", "zone", MainScreenWatch.KEY_AT, "Ljava/time/LocalDateTime;", "parsePlanEditorTime", "text", "PLAN_CLOCK", "planClockEntries", "", "Ljava/time/LocalTime;", "formatPlanClock", "time", "normalizedClockText", "times", "newPlanDraft", "Lcom/wangzan101/mika/core/trigger/PlanDraft;", "nowMs", "Ljava/time/ZoneId;", "toPlanDraft", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "toCopyPlanDraft", "copyFirstAt", "editedTrigger", "draft", "original", "newId", "newThreadId", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/trigger/TriggerSource;", "invalid", "", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/core/trigger/PlanValidation;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlanEditorKt {
    private static final DateTimeFormatter EDIT_TIME;
    private static final DateTimeFormatter PLAN_CLOCK;

    /* JADX INFO: compiled from: PlanEditor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanRepeat.values().length];
            try {
                iArr[PlanRepeat.Once.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlanRepeat.Interval.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlanRepeat.Daily.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlanRepeat.Weekly.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        DateTimeFormatter dateTimeFormatterWithResolverStyle = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm").withResolverStyle(ResolverStyle.STRICT);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterWithResolverStyle, "withResolverStyle(...)");
        EDIT_TIME = dateTimeFormatterWithResolverStyle;
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        PLAN_CLOCK = dateTimeFormatterOfPattern;
    }

    public static final String formatPlanEditorTime(long j, String zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        String str = EDIT_TIME.format(Instant.ofEpochMilli(j).atZone(ZoneId.of(zone)));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String formatPlanEditorTime(LocalDateTime at) {
        Intrinsics.checkNotNullParameter(at, "at");
        String str = EDIT_TIME.format(at);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Type inference failed for: r3v12, types: [java.time.LocalDateTime] */
    public static final LocalDateTime parsePlanEditorTime(String text, String zone) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(zone, "zone");
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ZoneId.of(StringsKt.trim((CharSequence) zone).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        ZoneId zoneId = (ZoneId) objM9749constructorimpl;
        if (zoneId == null) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(Instant.parse(string));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        Instant instant = (Instant) objM9749constructorimpl2;
        if (instant != null) {
            return instant.atZone(zoneId).toLocalDateTime();
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            objM9749constructorimpl3 = Result.m9749constructorimpl(LocalDateTime.parse(string, EDIT_TIME));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        return (LocalDateTime) (Result.m9755isFailureimpl(objM9749constructorimpl3) ? null : objM9749constructorimpl3);
    }

    public static final List<LocalTime> planClockEntries(String text) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = Result.INSTANCE;
            List<String> listNormalizedCalendarTimes = TriggersKt.normalizedCalendarTimes(StringsKt.split$default((CharSequence) text, new char[]{AbstractJsonLexerKt.COMMA, 65292, 12289, ';', 65307, 1548, '\n'}, false, 0, 6, (Object) null));
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listNormalizedCalendarTimes, 10));
            Iterator<T> it = listNormalizedCalendarTimes.iterator();
            while (it.hasNext()) {
                arrayList.add(LocalTime.parse((CharSequence) it.next()));
            }
            objM9749constructorimpl = Result.m9749constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (List) objM9749constructorimpl;
    }

    public static final String formatPlanClock(LocalTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        String str = PLAN_CLOCK.format(time);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String normalizedClockText(List<LocalTime> times) {
        Intrinsics.checkNotNullParameter(times, "times");
        List<LocalTime> list = times;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(formatPlanClock((LocalTime) it.next()));
        }
        return CollectionsKt.joinToString$default(CollectionsKt.sorted(CollectionsKt.distinct(arrayList)), ", ", null, null, 0, null, null, 62, null);
    }

    public static /* synthetic */ PlanDraft newPlanDraft$default(long j, ZoneId zoneId, int i, Object obj) {
        if ((i & 2) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return newPlanDraft(j, zoneId);
    }

    public static final PlanDraft newPlanDraft(long j, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        ZonedDateTime zonedDateTimeWithNano = Instant.ofEpochMilli(j).atZone(zone).plusHours(1L).withSecond(0).withNano(0);
        String str = EDIT_TIME.format(zonedDateTimeWithNano);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String id = zone.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return new PlanDraft("", false, null, null, str, null, null, id, SetsKt.setOf(Integer.valueOf(zonedDateTimeWithNano.getDayOfWeek().getValue())), false, false, null, null, 7790, null);
    }

    public static final PlanDraft toPlanDraft(TriggerDefinition triggerDefinition) {
        PlanRepeat planRepeat;
        String strValueOf;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        String calendarZone = triggerDefinition.getCalendarZone();
        if (calendarZone == null) {
            calendarZone = ZoneId.systemDefault().getId();
        }
        String str = calendarZone;
        String reminderText = triggerDefinition.getReminderText();
        if (reminderText == null) {
            reminderText = triggerDefinition.getGoal();
        }
        String str2 = reminderText;
        boolean z = triggerDefinition.getReminderText() != null;
        String conditionGoal = triggerDefinition.getConditionGoal();
        if (conditionGoal == null) {
            conditionGoal = "";
        }
        if (triggerDefinition.getCalendarTime() != null && triggerDefinition.getCalendarDays().isEmpty()) {
            planRepeat = PlanRepeat.Daily;
        } else if (triggerDefinition.getCalendarTime() != null) {
            planRepeat = PlanRepeat.Weekly;
        } else {
            planRepeat = triggerDefinition.getIntervalMs() != null ? PlanRepeat.Interval : PlanRepeat.Once;
        }
        long nextAtMs = triggerDefinition.getNextAtMs();
        Intrinsics.checkNotNull(str);
        String planEditorTime = formatPlanEditorTime(nextAtMs, str);
        Long intervalMs = triggerDefinition.getIntervalMs();
        if (intervalMs == null || (strValueOf = String.valueOf(intervalMs.longValue() / ((long) 60000))) == null) {
            strValueOf = "60";
        }
        List<String> listCalendarClocks = triggerDefinition.calendarClocks();
        String strValueOf2 = null;
        if (listCalendarClocks.isEmpty()) {
            listCalendarClocks = null;
        }
        if (listCalendarClocks == null || (strJoinToString$default = CollectionsKt.joinToString$default(listCalendarClocks, ", ", null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "09:00";
        }
        Set set = CollectionsKt.toSet(triggerDefinition.getCalendarDays());
        boolean idleOnly = triggerDefinition.getIdleOnly();
        boolean enabled = triggerDefinition.getEnabled();
        ConditionNotify notifyWhen = triggerDefinition.getNotifyWhen();
        Long cooldownMs = triggerDefinition.getCooldownMs();
        if (cooldownMs != null) {
            strValueOf2 = String.valueOf(cooldownMs.longValue() / ((long) 60000));
        }
        return new PlanDraft(str2, z, conditionGoal, planRepeat, planEditorTime, strValueOf, strJoinToString$default, str, set, idleOnly, enabled, notifyWhen, strValueOf2 == null ? "" : strValueOf2);
    }

    public static final PlanDraft toCopyPlanDraft(TriggerDefinition triggerDefinition, long j) {
        String firstAt;
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        PlanDraft planDraft = toPlanDraft(triggerDefinition);
        if (planDraft.getRepeat() == PlanRepeat.Daily || planDraft.getRepeat() == PlanRepeat.Weekly) {
            firstAt = planDraft.getFirstAt();
        } else if (triggerDefinition.getNextAtMs() > j) {
            firstAt = copyFirstAt(triggerDefinition.getNextAtMs(), planDraft.getZone());
        } else if (triggerDefinition.getIntervalMs() != null) {
            firstAt = copyFirstAt(((Number) CollectionsKt.single((List) TriggersKt.upcoming(triggerDefinition, j + 1, 1))).longValue(), planDraft.getZone());
        } else {
            ZoneId zoneIdOf = ZoneId.of(planDraft.getZone());
            Intrinsics.checkNotNullExpressionValue(zoneIdOf, "of(...)");
            firstAt = newPlanDraft(j, zoneIdOf).getFirstAt();
        }
        return planDraft.copy((7151 & 1) != 0 ? planDraft.content : null, (7151 & 2) != 0 ? planDraft.reminder : false, (7151 & 4) != 0 ? planDraft.condition : null, (7151 & 8) != 0 ? planDraft.repeat : null, (7151 & 16) != 0 ? planDraft.firstAt : firstAt, (7151 & 32) != 0 ? planDraft.intervalMinutes : null, (7151 & 64) != 0 ? planDraft.clock : null, (7151 & 128) != 0 ? planDraft.zone : null, (7151 & 256) != 0 ? planDraft.weekdays : null, (7151 & 512) != 0 ? planDraft.whenIdle : false, (7151 & 1024) != 0 ? planDraft.enabled : false, (7151 & 2048) != 0 ? planDraft.notifyWhen : null, (7151 & 4096) != 0 ? planDraft.cooldownMinutes : null);
    }

    private static final String copyFirstAt(long j, String str) {
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j).atZone(ZoneId.of(str));
        if (zonedDateTimeAtZone.getSecond() != 0 || zonedDateTimeAtZone.getNano() != 0) {
            j = zonedDateTimeAtZone.withSecond(0).withNano(0).plusMinutes(1L).toInstant().toEpochMilli();
        }
        return formatPlanEditorTime(j, str);
    }

    public static /* synthetic */ TriggerDefinition editedTrigger$default(PlanDraft planDraft, TriggerDefinition triggerDefinition, String str, String str2, long j, TriggerSource triggerSource, int i, Object obj) {
        if ((i & 32) != 0) {
            triggerSource = TriggerSource.User;
        }
        return editedTrigger(planDraft, triggerDefinition, str, str2, j, triggerSource);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:94:0x01de  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0118, code lost:
    
        if (r10 == false) goto L171;
     */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.time.ZonedDateTime] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.wangzan101.mika.core.trigger.TriggerDefinition editedTrigger(com.wangzan101.mika.core.trigger.PlanDraft r39, com.wangzan101.mika.core.trigger.TriggerDefinition r40, java.lang.String r41, java.lang.String r42, long r43, com.wangzan101.mika.core.trigger.TriggerSource r45) {
        /*
            Method dump skipped, instruction units count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.trigger.PlanEditorKt.editedTrigger(com.wangzan101.mika.core.trigger.PlanDraft, com.wangzan101.mika.core.trigger.TriggerDefinition, java.lang.String, java.lang.String, long, com.wangzan101.mika.core.trigger.TriggerSource):com.wangzan101.mika.core.trigger.TriggerDefinition");
    }

    private static final Void invalid(PlanValidation planValidation) {
        throw new PlanValidationException(planValidation);
    }
}
