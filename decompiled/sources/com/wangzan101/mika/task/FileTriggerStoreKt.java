package com.wangzan101.mika.task;

import com.wangzan101.mika.core.trigger.ConditionNotify;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.trigger.TriggerSnapshot;
import com.wangzan101.mika.core.trigger.TriggerSource;
import com.wangzan101.mika.core.trigger.TriggersKt;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: FileTriggerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0002\u001a\u0018\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\t*\u00020\nH\u0002\u001a\f\u0010\u000b\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a\u0016\u0010\f\u001a\u00020\u0007*\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"CONDITION_JSON", "Lkotlinx/serialization/json/Json;", "sha256", "", "", "conditionState", "Lcom/wangzan101/mika/task/ConditionPlanState;", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "conditionStates", "", "Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;", "legacy", "withConditionState", "state", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileTriggerStoreKt {
    private static final Json CONDITION_JSON = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.task.FileTriggerStoreKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FileTriggerStoreKt.CONDITION_JSON$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CONDITION_JSON$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sha256(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.task.FileTriggerStoreKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FileTriggerStoreKt.sha256$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha256$lambda$1(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final ConditionPlanState conditionState(TriggerDefinition triggerDefinition) {
        return new ConditionPlanState(triggerDefinition.getNotifyWhen(), triggerDefinition.getCooldownMs(), triggerDefinition.getLastValue(), triggerDefinition.getBaselineValue(), triggerDefinition.getBaselineAtMs(), triggerDefinition.getLastFiredAtMs(), triggerDefinition.getCalendarTimes(), triggerDefinition.getSource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, ConditionPlanState> conditionStates(TriggerSnapshot triggerSnapshot) {
        List<TriggerDefinition> triggers = triggerSnapshot.getTriggers();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(triggers, 10)), 16));
        for (TriggerDefinition triggerDefinition : triggers) {
            Pair pair = TuplesKt.to(triggerDefinition.getId(), conditionState(triggerDefinition));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriggerDefinition legacy(TriggerDefinition triggerDefinition) {
        return triggerDefinition.copy((1900543 & 1) != 0 ? triggerDefinition.id : null, (1900543 & 2) != 0 ? triggerDefinition.threadId : null, (1900543 & 4) != 0 ? triggerDefinition.goal : null, (1900543 & 8) != 0 ? triggerDefinition.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinition.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition.enabled : false, (1900543 & 128) != 0 ? triggerDefinition.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition.notifyWhen : ConditionNotify.BecomesMet, (1900543 & 16384) != 0 ? triggerDefinition.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinition.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinition.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition.calendarTimes : CollectionsKt.emptyList(), (1900543 & 1048576) != 0 ? triggerDefinition.source : TriggerSource.Model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    public static final TriggerDefinition withConditionState(TriggerDefinition triggerDefinition, ConditionPlanState conditionPlanState) {
        Object objM9749constructorimpl;
        if (conditionPlanState == null) {
            return triggerDefinition;
        }
        List<String> calendarTimes = conditionPlanState.getCalendarTimes();
        if (Intrinsics.areEqual(CollectionsKt.firstOrNull((List) calendarTimes), triggerDefinition.getCalendarTime())) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(Intrinsics.areEqual(TriggersKt.normalizedCalendarTimes(calendarTimes), calendarTimes)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            if (!((Boolean) objM9749constructorimpl).booleanValue()) {
                calendarTimes = null;
            }
        } else {
            calendarTimes = null;
        }
        TriggerDefinition triggerDefinitionCopy = triggerDefinition.copy((1900543 & 1) != 0 ? triggerDefinition.id : null, (1900543 & 2) != 0 ? triggerDefinition.threadId : null, (1900543 & 4) != 0 ? triggerDefinition.goal : null, (1900543 & 8) != 0 ? triggerDefinition.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinition.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinition.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinition.enabled : false, (1900543 & 128) != 0 ? triggerDefinition.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinition.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinition.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinition.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinition.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinition.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinition.notifyWhen : null, (1900543 & 16384) != 0 ? triggerDefinition.cooldownMs : null, (1900543 & 32768) != 0 ? triggerDefinition.lastValue : null, (1900543 & 65536) != 0 ? triggerDefinition.baselineValue : null, (1900543 & 131072) != 0 ? triggerDefinition.baselineAtMs : null, (1900543 & 262144) != 0 ? triggerDefinition.lastFiredAtMs : null, (1900543 & 524288) != 0 ? triggerDefinition.calendarTimes : calendarTimes == null ? CollectionsKt.emptyList() : calendarTimes, (1900543 & 1048576) != 0 ? triggerDefinition.source : conditionPlanState.getSource());
        if (triggerDefinition.getConditionGoal() == null) {
            return triggerDefinitionCopy;
        }
        ConditionNotify notifyWhen = conditionPlanState.getNotifyWhen();
        Long cooldownMs = conditionPlanState.getCooldownMs();
        return triggerDefinitionCopy.copy((1900543 & 1) != 0 ? triggerDefinitionCopy.id : null, (1900543 & 2) != 0 ? triggerDefinitionCopy.threadId : null, (1900543 & 4) != 0 ? triggerDefinitionCopy.goal : null, (1900543 & 8) != 0 ? triggerDefinitionCopy.nextAtMs : 0L, (1900543 & 16) != 0 ? triggerDefinitionCopy.intervalMs : null, (1900543 & 32) != 0 ? triggerDefinitionCopy.conditionGoal : null, (1900543 & 64) != 0 ? triggerDefinitionCopy.enabled : false, (1900543 & 128) != 0 ? triggerDefinitionCopy.idleOnly : false, (1900543 & 256) != 0 ? triggerDefinitionCopy.lastConditionMet : null, (1900543 & 512) != 0 ? triggerDefinitionCopy.reminderText : null, (1900543 & 1024) != 0 ? triggerDefinitionCopy.calendarTime : null, (1900543 & 2048) != 0 ? triggerDefinitionCopy.calendarZone : null, (1900543 & 4096) != 0 ? triggerDefinitionCopy.calendarDays : null, (1900543 & 8192) != 0 ? triggerDefinitionCopy.notifyWhen : notifyWhen, (1900543 & 16384) != 0 ? triggerDefinitionCopy.cooldownMs : (cooldownMs == null || cooldownMs.longValue() <= 0) ? null : cooldownMs, (1900543 & 32768) != 0 ? triggerDefinitionCopy.lastValue : conditionPlanState.getLastValue(), (1900543 & 65536) != 0 ? triggerDefinitionCopy.baselineValue : conditionPlanState.getBaselineValue(), (1900543 & 131072) != 0 ? triggerDefinitionCopy.baselineAtMs : conditionPlanState.getBaselineAtMs(), (1900543 & 262144) != 0 ? triggerDefinitionCopy.lastFiredAtMs : conditionPlanState.getLastFiredAtMs(), (1900543 & 524288) != 0 ? triggerDefinitionCopy.calendarTimes : null, (1900543 & 1048576) != 0 ? triggerDefinitionCopy.source : null);
    }
}
