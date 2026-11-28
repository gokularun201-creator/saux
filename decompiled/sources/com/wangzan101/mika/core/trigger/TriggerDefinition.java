package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 h2\u00020\u0001:\u0002ghBó\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fBó\u0001\b\u0010\u0012\u0006\u0010 \u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u001e\u0010#J\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0007HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\t\u0010K\u001a\u00020\u000bHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u00102J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\t\u0010Q\u001a\u00020\u0015HÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010V\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010+J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012HÆ\u0003J\t\u0010X\u001a\u00020\u001dHÆ\u0003J\u0082\u0002\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u001dHÆ\u0001¢\u0006\u0002\u0010ZJ\u0013\u0010[\u001a\u00020\u000b2\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020\u0013HÖ\u0001J\t\u0010^\u001a\u00020\u0003HÖ\u0001J%\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020\u00002\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020eH\u0001¢\u0006\u0002\bfR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010,\u001a\u0004\b;\u0010+R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010%R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010,\u001a\u0004\b>\u0010+R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010,\u001a\u0004\b?\u0010+R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\b\n\u0000\u001a\u0004\b@\u00108R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bA\u0010B¨\u0006i"}, d2 = {"Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "", "id", "", "threadId", TaskService.EXTRA_GOAL, "nextAtMs", "", "intervalMs", "conditionGoal", PocketGuardManager.ENABLED, "", "idleOnly", "lastConditionMet", "reminderText", "calendarTime", "calendarZone", "calendarDays", "", "", "notifyWhen", "Lcom/wangzan101/mika/core/trigger/ConditionNotify;", "cooldownMs", "lastValue", "baselineValue", "baselineAtMs", "lastFiredAtMs", "calendarTimes", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/trigger/TriggerSource;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/TriggerSource;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/TriggerSource;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getThreadId", "getGoal", "getNextAtMs", "()J", "getIntervalMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getConditionGoal", "getEnabled", "()Z", "getIdleOnly", "getLastConditionMet", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReminderText", "getCalendarTime", "getCalendarZone", "getCalendarDays", "()Ljava/util/List;", "getNotifyWhen", "()Lcom/wangzan101/mika/core/trigger/ConditionNotify;", "getCooldownMs", "getLastValue", "getBaselineValue", "getBaselineAtMs", "getLastFiredAtMs", "getCalendarTimes", "getSource", "()Lcom/wangzan101/mika/core/trigger/TriggerSource;", "calendarClocks", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/TriggerSource;)Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class TriggerDefinition {
    private final Long baselineAtMs;
    private final String baselineValue;
    private final List<Integer> calendarDays;
    private final String calendarTime;
    private final List<String> calendarTimes;
    private final String calendarZone;
    private final String conditionGoal;
    private final Long cooldownMs;
    private final boolean enabled;
    private final String goal;
    private final String id;
    private final boolean idleOnly;
    private final Long intervalMs;
    private final Boolean lastConditionMet;
    private final Long lastFiredAtMs;
    private final String lastValue;
    private final long nextAtMs;
    private final ConditionNotify notifyWhen;
    private final String reminderText;
    private final TriggerSource source;
    private final String threadId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.trigger.TriggerDefinition$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TriggerDefinition._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.trigger.TriggerDefinition$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TriggerDefinition._childSerializers$_anonymous_$3();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.trigger.TriggerDefinition$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TriggerDefinition._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.trigger.TriggerDefinition$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TriggerDefinition._childSerializers$_anonymous_$5();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return ConditionNotify.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return TriggerSource.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReminderText() {
        return this.reminderText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCalendarTime() {
        return this.calendarTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCalendarZone() {
        return this.calendarZone;
    }

    public final List<Integer> component13() {
        return this.calendarDays;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ConditionNotify getNotifyWhen() {
        return this.notifyWhen;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getCooldownMs() {
        return this.cooldownMs;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLastValue() {
        return this.lastValue;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBaselineValue() {
        return this.baselineValue;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Long getBaselineAtMs() {
        return this.baselineAtMs;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Long getLastFiredAtMs() {
        return this.lastFiredAtMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThreadId() {
        return this.threadId;
    }

    public final List<String> component20() {
        return this.calendarTimes;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final TriggerSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getNextAtMs() {
        return this.nextAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getIntervalMs() {
        return this.intervalMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConditionGoal() {
        return this.conditionGoal;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIdleOnly() {
        return this.idleOnly;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getLastConditionMet() {
        return this.lastConditionMet;
    }

    public final TriggerDefinition copy(String id, String threadId, String goal, long nextAtMs, Long intervalMs, String conditionGoal, boolean enabled, boolean idleOnly, Boolean lastConditionMet, String reminderText, String calendarTime, String calendarZone, List<Integer> calendarDays, ConditionNotify notifyWhen, Long cooldownMs, String lastValue, String baselineValue, Long baselineAtMs, Long lastFiredAtMs, List<String> calendarTimes, TriggerSource source) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(calendarDays, "calendarDays");
        Intrinsics.checkNotNullParameter(notifyWhen, "notifyWhen");
        Intrinsics.checkNotNullParameter(calendarTimes, "calendarTimes");
        Intrinsics.checkNotNullParameter(source, "source");
        return new TriggerDefinition(id, threadId, goal, nextAtMs, intervalMs, conditionGoal, enabled, idleOnly, lastConditionMet, reminderText, calendarTime, calendarZone, calendarDays, notifyWhen, cooldownMs, lastValue, baselineValue, baselineAtMs, lastFiredAtMs, calendarTimes, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerDefinition)) {
            return false;
        }
        TriggerDefinition triggerDefinition = (TriggerDefinition) other;
        return Intrinsics.areEqual(this.id, triggerDefinition.id) && Intrinsics.areEqual(this.threadId, triggerDefinition.threadId) && Intrinsics.areEqual(this.goal, triggerDefinition.goal) && this.nextAtMs == triggerDefinition.nextAtMs && Intrinsics.areEqual(this.intervalMs, triggerDefinition.intervalMs) && Intrinsics.areEqual(this.conditionGoal, triggerDefinition.conditionGoal) && this.enabled == triggerDefinition.enabled && this.idleOnly == triggerDefinition.idleOnly && Intrinsics.areEqual(this.lastConditionMet, triggerDefinition.lastConditionMet) && Intrinsics.areEqual(this.reminderText, triggerDefinition.reminderText) && Intrinsics.areEqual(this.calendarTime, triggerDefinition.calendarTime) && Intrinsics.areEqual(this.calendarZone, triggerDefinition.calendarZone) && Intrinsics.areEqual(this.calendarDays, triggerDefinition.calendarDays) && this.notifyWhen == triggerDefinition.notifyWhen && Intrinsics.areEqual(this.cooldownMs, triggerDefinition.cooldownMs) && Intrinsics.areEqual(this.lastValue, triggerDefinition.lastValue) && Intrinsics.areEqual(this.baselineValue, triggerDefinition.baselineValue) && Intrinsics.areEqual(this.baselineAtMs, triggerDefinition.baselineAtMs) && Intrinsics.areEqual(this.lastFiredAtMs, triggerDefinition.lastFiredAtMs) && Intrinsics.areEqual(this.calendarTimes, triggerDefinition.calendarTimes) && this.source == triggerDefinition.source;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.threadId.hashCode()) * 31) + this.goal.hashCode()) * 31) + Long.hashCode(this.nextAtMs)) * 31;
        Long l = this.intervalMs;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.conditionGoal;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.idleOnly)) * 31;
        Boolean bool = this.lastConditionMet;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.reminderText;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.calendarTime;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.calendarZone;
        int iHashCode7 = (((((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.calendarDays.hashCode()) * 31) + this.notifyWhen.hashCode()) * 31;
        Long l2 = this.cooldownMs;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.lastValue;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.baselineValue;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l3 = this.baselineAtMs;
        int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.lastFiredAtMs;
        return ((((iHashCode11 + (l4 != null ? l4.hashCode() : 0)) * 31) + this.calendarTimes.hashCode()) * 31) + this.source.hashCode();
    }

    public String toString() {
        return "TriggerDefinition(id=" + this.id + ", threadId=" + this.threadId + ", goal=" + this.goal + ", nextAtMs=" + this.nextAtMs + ", intervalMs=" + this.intervalMs + ", conditionGoal=" + this.conditionGoal + ", enabled=" + this.enabled + ", idleOnly=" + this.idleOnly + ", lastConditionMet=" + this.lastConditionMet + ", reminderText=" + this.reminderText + ", calendarTime=" + this.calendarTime + ", calendarZone=" + this.calendarZone + ", calendarDays=" + this.calendarDays + ", notifyWhen=" + this.notifyWhen + ", cooldownMs=" + this.cooldownMs + ", lastValue=" + this.lastValue + ", baselineValue=" + this.baselineValue + ", baselineAtMs=" + this.baselineAtMs + ", lastFiredAtMs=" + this.lastFiredAtMs + ", calendarTimes=" + this.calendarTimes + ", source=" + this.source + ")";
    }

    /* JADX INFO: compiled from: Triggers.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/trigger/TriggerDefinition$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TriggerDefinition> serializer() {
            return TriggerDefinition$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TriggerDefinition(int i, String str, String str2, String str3, long j, Long l, String str4, boolean z, boolean z2, Boolean bool, String str5, String str6, String str7, List list, ConditionNotify conditionNotify, Long l2, String str8, String str9, Long l3, Long l4, List list2, TriggerSource triggerSource, SerializationConstructorMarker serializationConstructorMarker) {
        Long l5;
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, TriggerDefinition$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.threadId = str2;
        this.goal = str3;
        this.nextAtMs = j;
        if ((i & 16) == 0) {
            this.intervalMs = null;
        } else {
            this.intervalMs = l;
        }
        if ((i & 32) == 0) {
            this.conditionGoal = null;
        } else {
            this.conditionGoal = str4;
        }
        if ((i & 64) == 0) {
            this.enabled = true;
        } else {
            this.enabled = z;
        }
        this.idleOnly = (i & 128) == 0 ? false : z2;
        if ((i & 256) == 0) {
            this.lastConditionMet = null;
        } else {
            this.lastConditionMet = bool;
        }
        if ((i & 512) == 0) {
            this.reminderText = null;
        } else {
            this.reminderText = str5;
        }
        if ((i & 1024) == 0) {
            this.calendarTime = null;
        } else {
            this.calendarTime = str6;
        }
        if ((i & 2048) == 0) {
            this.calendarZone = null;
        } else {
            this.calendarZone = str7;
        }
        this.calendarDays = (i & 4096) == 0 ? CollectionsKt.emptyList() : list;
        this.notifyWhen = (i & 8192) == 0 ? ConditionNotify.BecomesMet : conditionNotify;
        if ((i & 16384) == 0) {
            this.cooldownMs = null;
        } else {
            this.cooldownMs = l2;
        }
        if ((32768 & i) == 0) {
            this.lastValue = null;
        } else {
            this.lastValue = str8;
        }
        if ((65536 & i) == 0) {
            this.baselineValue = null;
        } else {
            this.baselineValue = str9;
        }
        if ((131072 & i) == 0) {
            this.baselineAtMs = null;
        } else {
            this.baselineAtMs = l3;
        }
        if ((262144 & i) == 0) {
            this.lastFiredAtMs = null;
        } else {
            this.lastFiredAtMs = l4;
        }
        this.calendarTimes = (524288 & i) == 0 ? CollectionsKt.emptyList() : list2;
        this.source = (i & 1048576) == 0 ? TriggerSource.Model : triggerSource;
        if (StringsKt.isBlank(str) || StringsKt.isBlank(str2) || StringsKt.isBlank(str3)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (j < 0 || ((l5 = this.intervalMs) != null && l5.longValue() <= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.calendarTime != null) {
            if (this.intervalMs == null && this.calendarZone != null) {
                List<Integer> list3 = this.calendarDays;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (1 > iIntValue || iIntValue >= 8) {
                        }
                    }
                }
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Long l6 = this.cooldownMs;
        if (l6 != null && l6.longValue() <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.calendarTimes.isEmpty()) {
            return;
        }
        if (Intrinsics.areEqual(this.calendarTime, CollectionsKt.first((List) this.calendarTimes))) {
            List<String> list4 = this.calendarTimes;
            if (Intrinsics.areEqual(list4, TriggersKt.normalizedCalendarTimes(list4))) {
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(TriggerDefinition self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.threadId);
        output.encodeStringElement(serialDesc, 2, self.goal);
        output.encodeLongElement(serialDesc, 3, self.nextAtMs);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.intervalMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.intervalMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.conditionGoal != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.conditionGoal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !self.enabled) {
            output.encodeBooleanElement(serialDesc, 6, self.enabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.idleOnly) {
            output.encodeBooleanElement(serialDesc, 7, self.idleOnly);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.lastConditionMet != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, BooleanSerializer.INSTANCE, self.lastConditionMet);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.reminderText != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.reminderText);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.calendarTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.calendarTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.calendarZone != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.calendarZone);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.calendarDays, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.calendarDays);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.notifyWhen != ConditionNotify.BecomesMet) {
            output.encodeSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.notifyWhen);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.cooldownMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, LongSerializer.INSTANCE, self.cooldownMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.lastValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.lastValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.baselineValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.baselineValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.baselineAtMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, LongSerializer.INSTANCE, self.baselineAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.lastFiredAtMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, LongSerializer.INSTANCE, self.lastFiredAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || !Intrinsics.areEqual(self.calendarTimes, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 19, lazyArr[19].getValue(), self.calendarTimes);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 20) && self.source == TriggerSource.Model) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 20, lazyArr[20].getValue(), self.source);
    }

    public TriggerDefinition(String id, String threadId, String goal, long j, Long l, String str, boolean z, boolean z2, Boolean bool, String str2, String str3, String str4, List<Integer> calendarDays, ConditionNotify notifyWhen, Long l2, String str5, String str6, Long l3, Long l4, List<String> calendarTimes, TriggerSource source) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(calendarDays, "calendarDays");
        Intrinsics.checkNotNullParameter(notifyWhen, "notifyWhen");
        Intrinsics.checkNotNullParameter(calendarTimes, "calendarTimes");
        Intrinsics.checkNotNullParameter(source, "source");
        this.id = id;
        this.threadId = threadId;
        this.goal = goal;
        this.nextAtMs = j;
        this.intervalMs = l;
        this.conditionGoal = str;
        this.enabled = z;
        this.idleOnly = z2;
        this.lastConditionMet = bool;
        this.reminderText = str2;
        this.calendarTime = str3;
        this.calendarZone = str4;
        this.calendarDays = calendarDays;
        this.notifyWhen = notifyWhen;
        this.cooldownMs = l2;
        this.lastValue = str5;
        this.baselineValue = str6;
        this.baselineAtMs = l3;
        this.lastFiredAtMs = l4;
        this.calendarTimes = calendarTimes;
        this.source = source;
        if (StringsKt.isBlank(id) || StringsKt.isBlank(threadId) || StringsKt.isBlank(goal)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (j < 0 || (l != null && l.longValue() <= 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (str3 != null) {
            if (l == null && str4 != null) {
                List<Integer> list = calendarDays;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (1 > iIntValue || iIntValue >= 8) {
                        }
                    }
                }
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Long l5 = this.cooldownMs;
        if (l5 != null && l5.longValue() <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.calendarTimes.isEmpty()) {
            return;
        }
        if (Intrinsics.areEqual(this.calendarTime, CollectionsKt.first((List) this.calendarTimes))) {
            List<String> list2 = this.calendarTimes;
            if (Intrinsics.areEqual(list2, TriggersKt.normalizedCalendarTimes(list2))) {
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final String getId() {
        return this.id;
    }

    public final String getThreadId() {
        return this.threadId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final long getNextAtMs() {
        return this.nextAtMs;
    }

    public final Long getIntervalMs() {
        return this.intervalMs;
    }

    public final String getConditionGoal() {
        return this.conditionGoal;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getIdleOnly() {
        return this.idleOnly;
    }

    public final Boolean getLastConditionMet() {
        return this.lastConditionMet;
    }

    public final String getReminderText() {
        return this.reminderText;
    }

    public final String getCalendarTime() {
        return this.calendarTime;
    }

    public final String getCalendarZone() {
        return this.calendarZone;
    }

    public /* synthetic */ TriggerDefinition(String str, String str2, String str3, long j, Long l, String str4, boolean z, boolean z2, Boolean bool, String str5, String str6, String str7, List list, ConditionNotify conditionNotify, Long l2, String str8, String str9, Long l3, Long l4, List list2, TriggerSource triggerSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? true : z, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? CollectionsKt.emptyList() : list, (i & 8192) != 0 ? ConditionNotify.BecomesMet : conditionNotify, (i & 16384) != 0 ? null : l2, (32768 & i) != 0 ? null : str8, (65536 & i) != 0 ? null : str9, (131072 & i) != 0 ? null : l3, (262144 & i) != 0 ? null : l4, (524288 & i) != 0 ? CollectionsKt.emptyList() : list2, (i & 1048576) != 0 ? TriggerSource.Model : triggerSource);
    }

    public final List<Integer> getCalendarDays() {
        return this.calendarDays;
    }

    public final ConditionNotify getNotifyWhen() {
        return this.notifyWhen;
    }

    public final Long getCooldownMs() {
        return this.cooldownMs;
    }

    public final String getLastValue() {
        return this.lastValue;
    }

    public final String getBaselineValue() {
        return this.baselineValue;
    }

    public final Long getBaselineAtMs() {
        return this.baselineAtMs;
    }

    public final Long getLastFiredAtMs() {
        return this.lastFiredAtMs;
    }

    public final List<String> getCalendarTimes() {
        return this.calendarTimes;
    }

    public final TriggerSource getSource() {
        return this.source;
    }

    public final List<String> calendarClocks() {
        List<String> listListOfNotNull = this.calendarTimes;
        if (listListOfNotNull.isEmpty()) {
            listListOfNotNull = CollectionsKt.listOfNotNull(this.calendarTime);
        }
        return listListOfNotNull;
    }
}
