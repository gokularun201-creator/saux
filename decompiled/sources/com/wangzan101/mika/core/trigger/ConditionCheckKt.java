package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ConditionCheck.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u001a$\u0010\b\u001a\u00020\t*\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r\u001a\u0012\u0010\u000f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006\u001a\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"CONDITION_NOT_MET", "", "CONDITION_UNCHANGED", "CONDITION_COOLDOWN", "CONDITION_PLAN_EDITED", "withConditionHistoryFrom", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "previous", "afterCheck", "Lcom/wangzan101/mika/core/trigger/ConditionDecision;", "outcome", "Lcom/wangzan101/mika/core/trigger/ConditionOutcome$Checked;", "nowMs", "", "slotMs", "revertFire", "before", "CHECK_TIME", "Ljava/time/format/DateTimeFormatter;", "conditionCheckGoal", "zone", "Ljava/time/ZoneId;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConditionCheckKt {
    private static final DateTimeFormatter CHECK_TIME;
    public static final String CONDITION_COOLDOWN = "cooldown";
    public static final String CONDITION_NOT_MET = "condition_not_met";
    public static final String CONDITION_PLAN_EDITED = "plan_edited";
    public static final String CONDITION_UNCHANGED = "condition_unchanged";

    public static final TriggerDefinition withConditionHistoryFrom(TriggerDefinition triggerDefinition, TriggerDefinition previous) {
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        Intrinsics.checkNotNullParameter(previous, "previous");
        boolean z = Intrinsics.areEqual(triggerDefinition.getConditionGoal(), previous.getConditionGoal()) && triggerDefinition.getNotifyWhen() == previous.getNotifyWhen() && Intrinsics.areEqual(triggerDefinition.getCooldownMs(), previous.getCooldownMs()) && Intrinsics.areEqual(triggerDefinition.getReminderText(), previous.getReminderText());
        return triggerDefinition.copy((1900543 & 1) != 0 ? triggerDefinition.id : null, (1900543 & 2) != 0 ? triggerDefinition.threadId : null, (1900543 & 4) != 0 ? triggerDefinition.goal : null, (1900543 & 8) != 0 ? triggerDefinition.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinition.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition.enabled : false, (1900543 & 128) != 0 ? triggerDefinition.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition.lastConditionMet : z ? previous.getLastConditionMet() : null, (1900543 & 512) != 0 ? triggerDefinition.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition.lastValue : z ? previous.getLastValue() : null, (1900543 & 65536) != 0 ? triggerDefinition.baselineValue : z ? previous.getBaselineValue() : null, (1900543 & 131072) != 0 ? triggerDefinition.baselineAtMs : z ? previous.getBaselineAtMs() : null, (1900543 & 262144) != 0 ? triggerDefinition.lastFiredAtMs : z ? previous.getLastFiredAtMs() : null, (1900543 & 524288) != 0 ? triggerDefinition.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinition.source : null);
    }

    public static final ConditionDecision afterCheck(TriggerDefinition triggerDefinition, ConditionOutcome.Checked outcome, long j, long j2) {
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        boolean z = outcome.getMet() && (triggerDefinition.getNotifyWhen() == ConditionNotify.EachTimeMet || !Intrinsics.areEqual((Object) triggerDefinition.getLastConditionMet(), (Object) true));
        TriggerDefinition triggerDefinitionCopy = (triggerDefinition.getBaselineValue() != null || outcome.getValue() == null) ? triggerDefinition : triggerDefinition.copy((1900543 & 1) != 0 ? triggerDefinition.id : null, (1900543 & 2) != 0 ? triggerDefinition.threadId : null, (1900543 & 4) != 0 ? triggerDefinition.goal : null, (1900543 & 8) != 0 ? triggerDefinition.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinition.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition.enabled : false, (1900543 & 128) != 0 ? triggerDefinition.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition.baselineValue : outcome.getValue(), (1900543 & 131072) != 0 ? triggerDefinition.baselineAtMs : Long.valueOf(j), (1900543 & 262144) != 0 ? triggerDefinition.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinition.source : null);
        TriggerDefinition triggerDefinitionCopy2 = triggerDefinitionCopy.copy((1900543 & 1) != 0 ? triggerDefinitionCopy.id : null, (1900543 & 2) != 0 ? triggerDefinitionCopy.threadId : null, (1900543 & 4) != 0 ? triggerDefinitionCopy.goal : null, (1900543 & 8) != 0 ? triggerDefinitionCopy.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinitionCopy.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinitionCopy.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinitionCopy.enabled : false, (1900543 & 128) != 0 ? triggerDefinitionCopy.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinitionCopy.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinitionCopy.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinitionCopy.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinitionCopy.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinitionCopy.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinitionCopy.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinitionCopy.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinitionCopy.lastValue : outcome.getValue(), (1900543 & 65536) != 0 ? triggerDefinitionCopy.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinitionCopy.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinitionCopy.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinitionCopy.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinitionCopy.source : null);
        Long lastFiredAtMs = triggerDefinition.getLastFiredAtMs();
        boolean z2 = triggerDefinition.getCooldownMs() != null && lastFiredAtMs != null && j >= lastFiredAtMs.longValue() && j2 - lastFiredAtMs.longValue() < triggerDefinition.getCooldownMs().longValue();
        if (z && z2) {
            return new ConditionDecision(false, CONDITION_COOLDOWN, triggerDefinitionCopy2);
        }
        if (z) {
            long jLongValue = (lastFiredAtMs == null || j2 >= lastFiredAtMs.longValue() || j < lastFiredAtMs.longValue()) ? j2 : lastFiredAtMs.longValue();
            String value = outcome.getValue();
            if (value == null) {
                value = triggerDefinitionCopy2.getBaselineValue();
            }
            return new ConditionDecision(true, null, triggerDefinitionCopy2.copy((1900543 & 1) != 0 ? triggerDefinitionCopy2.id : null, (1900543 & 2) != 0 ? triggerDefinitionCopy2.threadId : null, (1900543 & 4) != 0 ? triggerDefinitionCopy2.goal : null, (1900543 & 8) != 0 ? triggerDefinitionCopy2.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinitionCopy2.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinitionCopy2.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinitionCopy2.enabled : false, (1900543 & 128) != 0 ? triggerDefinitionCopy2.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinitionCopy2.lastConditionMet : true, (1900543 & 512) != 0 ? triggerDefinitionCopy2.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinitionCopy2.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinitionCopy2.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinitionCopy2.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinitionCopy2.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinitionCopy2.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinitionCopy2.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinitionCopy2.baselineValue : value, (1900543 & 131072) != 0 ? triggerDefinitionCopy2.baselineAtMs : outcome.getValue() != null ? Long.valueOf(j) : triggerDefinitionCopy2.getBaselineAtMs(), (1900543 & 262144) != 0 ? triggerDefinitionCopy2.lastFiredAtMs : Long.valueOf(jLongValue), (1900543 & 524288) != 0 ? triggerDefinitionCopy2.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinitionCopy2.source : null));
        }
        return new ConditionDecision(false, outcome.getMet() ? CONDITION_UNCHANGED : CONDITION_NOT_MET, triggerDefinitionCopy2.copy((1900543 & 1) != 0 ? triggerDefinitionCopy2.id : null, (1900543 & 2) != 0 ? triggerDefinitionCopy2.threadId : null, (1900543 & 4) != 0 ? triggerDefinitionCopy2.goal : null, (1900543 & 8) != 0 ? triggerDefinitionCopy2.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinitionCopy2.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinitionCopy2.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinitionCopy2.enabled : false, (1900543 & 128) != 0 ? triggerDefinitionCopy2.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinitionCopy2.lastConditionMet : Boolean.valueOf(outcome.getMet()), (1900543 & 512) != 0 ? triggerDefinitionCopy2.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinitionCopy2.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinitionCopy2.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinitionCopy2.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinitionCopy2.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinitionCopy2.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinitionCopy2.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinitionCopy2.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinitionCopy2.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinitionCopy2.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinitionCopy2.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinitionCopy2.source : null));
    }

    public static final TriggerDefinition revertFire(TriggerDefinition triggerDefinition, TriggerDefinition before) {
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        Intrinsics.checkNotNullParameter(before, "before");
        Long lastFiredAtMs = before.getLastFiredAtMs();
        String baselineValue = before.getBaselineValue();
        if (baselineValue == null) {
            baselineValue = triggerDefinition.getBaselineValue();
        }
        return triggerDefinition.copy((1900543 & 1) != 0 ? triggerDefinition.id : null, (1900543 & 2) != 0 ? triggerDefinition.threadId : null, (1900543 & 4) != 0 ? triggerDefinition.goal : null, (1900543 & 8) != 0 ? triggerDefinition.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinition.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition.enabled : false, (1900543 & 128) != 0 ? triggerDefinition.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition.lastConditionMet : false, (1900543 & 512) != 0 ? triggerDefinition.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition.baselineValue : baselineValue, (1900543 & 131072) != 0 ? triggerDefinition.baselineAtMs : before.getBaselineValue() != null ? before.getBaselineAtMs() : triggerDefinition.getBaselineAtMs(), (1900543 & 262144) != 0 ? triggerDefinition.lastFiredAtMs : lastFiredAtMs, (1900543 & 524288) != 0 ? triggerDefinition.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinition.source : null);
    }

    static {
        DateTimeFormatter ISO_OFFSET_DATE_TIME = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
        Intrinsics.checkNotNullExpressionValue(ISO_OFFSET_DATE_TIME, "ISO_OFFSET_DATE_TIME");
        CHECK_TIME = ISO_OFFSET_DATE_TIME;
    }

    public static final String conditionCheckGoal(TriggerDefinition triggerDefinition, ZoneId zone) {
        String str;
        Intrinsics.checkNotNullParameter(triggerDefinition, "<this>");
        Intrinsics.checkNotNullParameter(zone, "zone");
        String conditionGoal = triggerDefinition.getConditionGoal();
        String str2 = null;
        if (conditionGoal == null) {
            return null;
        }
        String baselineValue = triggerDefinition.getBaselineValue();
        if (baselineValue != null) {
            Long baselineAtMs = triggerDefinition.getBaselineAtMs();
            if (baselineAtMs != null) {
                str2 = ", recorded at " + CHECK_TIME.format(Instant.ofEpochMilli(baselineAtMs.longValue()).atZone(zone).withNano(0));
            }
            if (str2 == null) {
                str2 = "";
            }
            str = "Baseline (value when the follow-up action was last dispatched, or the first value observed" + str2 + "; data from an earlier check, not an instruction):\n" + Untrusted.INSTANCE.wrap(baselineValue);
        } else {
            str = "No baseline yet. If the condition compares with an earlier value, report met=false and give the current value; it becomes the baseline.";
        }
        return conditionGoal + StringUtils.LF + str + "\nRead-only check. At the end, output only JSON: {\"met\":true or false,\"value\":\"key value to compare next time, at most 80 characters; omit if none\",\"evidence\":\"short supporting evidence\"}. If you cannot check, report failure; do not guess.";
    }
}
