package com.wangzan101.mika.task;

import com.wangzan101.mika.core.trigger.ConditionNotify;
import com.wangzan101.mika.core.trigger.TriggerSource;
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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FileTriggerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 <2\u00020\u0001:\u0002;<Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bq\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\fHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003Jn\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0012HÖ\u0001J\t\u00102\u001a\u00020\u0007HÖ\u0001J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001e\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006="}, d2 = {"Lcom/wangzan101/mika/task/ConditionPlanState;", "", "notifyWhen", "Lcom/wangzan101/mika/core/trigger/ConditionNotify;", "cooldownMs", "", "lastValue", "", "baselineValue", "baselineAtMs", "lastFiredAtMs", "calendarTimes", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/trigger/TriggerSource;", "<init>", "(Lcom/wangzan101/mika/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/TriggerSource;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/TriggerSource;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNotifyWhen", "()Lcom/wangzan101/mika/core/trigger/ConditionNotify;", "getCooldownMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastValue", "()Ljava/lang/String;", "getBaselineValue", "getBaselineAtMs", "getLastFiredAtMs", "getCalendarTimes", "()Ljava/util/List;", "getSource", "()Lcom/wangzan101/mika/core/trigger/TriggerSource;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/wangzan101/mika/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/wangzan101/mika/core/trigger/TriggerSource;)Lcom/wangzan101/mika/task/ConditionPlanState;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
final /* data */ class ConditionPlanState {
    private final Long baselineAtMs;
    private final String baselineValue;
    private final List<String> calendarTimes;
    private final Long cooldownMs;
    private final Long lastFiredAtMs;
    private final String lastValue;
    private final ConditionNotify notifyWhen;
    private final TriggerSource source;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.task.ConditionPlanState$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConditionPlanState._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.task.ConditionPlanState$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConditionPlanState._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.task.ConditionPlanState$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ConditionPlanState._childSerializers$_anonymous_$1();
        }
    })};

    public ConditionPlanState() {
        this((ConditionNotify) null, (Long) null, (String) null, (String) null, (Long) null, (Long) null, (List) null, (TriggerSource) null, 255, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ConditionNotify.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return TriggerSource.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConditionNotify getNotifyWhen() {
        return this.notifyWhen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getCooldownMs() {
        return this.cooldownMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastValue() {
        return this.lastValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBaselineValue() {
        return this.baselineValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getBaselineAtMs() {
        return this.baselineAtMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getLastFiredAtMs() {
        return this.lastFiredAtMs;
    }

    public final List<String> component7() {
        return this.calendarTimes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TriggerSource getSource() {
        return this.source;
    }

    public final ConditionPlanState copy(ConditionNotify notifyWhen, Long cooldownMs, String lastValue, String baselineValue, Long baselineAtMs, Long lastFiredAtMs, List<String> calendarTimes, TriggerSource source) {
        Intrinsics.checkNotNullParameter(notifyWhen, "notifyWhen");
        Intrinsics.checkNotNullParameter(calendarTimes, "calendarTimes");
        Intrinsics.checkNotNullParameter(source, "source");
        return new ConditionPlanState(notifyWhen, cooldownMs, lastValue, baselineValue, baselineAtMs, lastFiredAtMs, calendarTimes, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConditionPlanState)) {
            return false;
        }
        ConditionPlanState conditionPlanState = (ConditionPlanState) other;
        return this.notifyWhen == conditionPlanState.notifyWhen && Intrinsics.areEqual(this.cooldownMs, conditionPlanState.cooldownMs) && Intrinsics.areEqual(this.lastValue, conditionPlanState.lastValue) && Intrinsics.areEqual(this.baselineValue, conditionPlanState.baselineValue) && Intrinsics.areEqual(this.baselineAtMs, conditionPlanState.baselineAtMs) && Intrinsics.areEqual(this.lastFiredAtMs, conditionPlanState.lastFiredAtMs) && Intrinsics.areEqual(this.calendarTimes, conditionPlanState.calendarTimes) && this.source == conditionPlanState.source;
    }

    public int hashCode() {
        int iHashCode = this.notifyWhen.hashCode() * 31;
        Long l = this.cooldownMs;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.lastValue;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.baselineValue;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.baselineAtMs;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.lastFiredAtMs;
        return ((((iHashCode5 + (l3 != null ? l3.hashCode() : 0)) * 31) + this.calendarTimes.hashCode()) * 31) + this.source.hashCode();
    }

    public String toString() {
        return "ConditionPlanState(notifyWhen=" + this.notifyWhen + ", cooldownMs=" + this.cooldownMs + ", lastValue=" + this.lastValue + ", baselineValue=" + this.baselineValue + ", baselineAtMs=" + this.baselineAtMs + ", lastFiredAtMs=" + this.lastFiredAtMs + ", calendarTimes=" + this.calendarTimes + ", source=" + this.source + ")";
    }

    /* JADX INFO: compiled from: FileTriggerStore.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/task/ConditionPlanState$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/task/ConditionPlanState;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ConditionPlanState> serializer() {
            return ConditionPlanState$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ConditionPlanState(int i, ConditionNotify conditionNotify, Long l, String str, String str2, Long l2, Long l3, List list, TriggerSource triggerSource, SerializationConstructorMarker serializationConstructorMarker) {
        this.notifyWhen = (i & 1) == 0 ? ConditionNotify.BecomesMet : conditionNotify;
        if ((i & 2) == 0) {
            this.cooldownMs = null;
        } else {
            this.cooldownMs = l;
        }
        if ((i & 4) == 0) {
            this.lastValue = null;
        } else {
            this.lastValue = str;
        }
        if ((i & 8) == 0) {
            this.baselineValue = null;
        } else {
            this.baselineValue = str2;
        }
        if ((i & 16) == 0) {
            this.baselineAtMs = null;
        } else {
            this.baselineAtMs = l2;
        }
        if ((i & 32) == 0) {
            this.lastFiredAtMs = null;
        } else {
            this.lastFiredAtMs = l3;
        }
        if ((i & 64) == 0) {
            this.calendarTimes = CollectionsKt.emptyList();
        } else {
            this.calendarTimes = list;
        }
        if ((i & 128) == 0) {
            this.source = TriggerSource.Model;
        } else {
            this.source = triggerSource;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(ConditionPlanState self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.notifyWhen != ConditionNotify.BecomesMet) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.notifyWhen);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.cooldownMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.cooldownMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.lastValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.lastValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.baselineValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.baselineValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.baselineAtMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.baselineAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.lastFiredAtMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.lastFiredAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.calendarTimes, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.calendarTimes);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.source == TriggerSource.Model) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.source);
    }

    public ConditionPlanState(ConditionNotify notifyWhen, Long l, String str, String str2, Long l2, Long l3, List<String> calendarTimes, TriggerSource source) {
        Intrinsics.checkNotNullParameter(notifyWhen, "notifyWhen");
        Intrinsics.checkNotNullParameter(calendarTimes, "calendarTimes");
        Intrinsics.checkNotNullParameter(source, "source");
        this.notifyWhen = notifyWhen;
        this.cooldownMs = l;
        this.lastValue = str;
        this.baselineValue = str2;
        this.baselineAtMs = l2;
        this.lastFiredAtMs = l3;
        this.calendarTimes = calendarTimes;
        this.source = source;
    }

    public /* synthetic */ ConditionPlanState(ConditionNotify conditionNotify, Long l, String str, String str2, Long l2, Long l3, List list, TriggerSource triggerSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ConditionNotify.BecomesMet : conditionNotify, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : l2, (i & 32) == 0 ? l3 : null, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? TriggerSource.Model : triggerSource);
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
}
