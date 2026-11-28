package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002FGB\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015B\u0097\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u0019J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u0015\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\f0\bHÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010'J\t\u00106\u001a\u00020\u0011HÆ\u0003J\t\u00107\u001a\u00020\u0013HÆ\u0003J\u0096\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b2\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\u00112\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0006HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001J%\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0001¢\u0006\u0002\bER\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006H"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/Route;", "", "id", "", "template", "slots", "", "packages", "", "appVersions", "", "steps", "Lcom/wangzan101/mika/core/learn/replay/RouteStep;", "successes", "consecutiveMisses", "missStep", UiStates.DISABLED, "", "lastUsedMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/Map;Ljava/util/List;IILjava/lang/Integer;ZJ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/Map;Ljava/util/List;IILjava/lang/Integer;ZJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTemplate", "getSlots", "()I", "getPackages", "()Ljava/util/List;", "getAppVersions", "()Ljava/util/Map;", "getSteps", "getSuccesses", "getConsecutiveMisses", "getMissStep", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDisabled", "()Z", "getLastUsedMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/Map;Ljava/util/List;IILjava/lang/Integer;ZJ)Lcom/wangzan101/mika/core/learn/replay/Route;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Route {
    private final Map<String, String> appVersions;
    private final int consecutiveMisses;
    private final boolean disabled;
    private final String id;
    private final long lastUsedMs;
    private final Integer missStep;
    private final List<String> packages;
    private final int slots;
    private final List<RouteStep> steps;
    private final int successes;
    private final String template;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.learn.replay.Route$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Route._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.learn.replay.Route$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Route._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.learn.replay.Route$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Route._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(RouteStep$$serializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getLastUsedMs() {
        return this.lastUsedMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTemplate() {
        return this.template;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSlots() {
        return this.slots;
    }

    public final List<String> component4() {
        return this.packages;
    }

    public final Map<String, String> component5() {
        return this.appVersions;
    }

    public final List<RouteStep> component6() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSuccesses() {
        return this.successes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getConsecutiveMisses() {
        return this.consecutiveMisses;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getMissStep() {
        return this.missStep;
    }

    public final Route copy(String id, String template, int slots, List<String> packages, Map<String, String> appVersions, List<RouteStep> steps, int successes, int consecutiveMisses, Integer missStep, boolean disabled, long lastUsedMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(appVersions, "appVersions");
        Intrinsics.checkNotNullParameter(steps, "steps");
        return new Route(id, template, slots, packages, appVersions, steps, successes, consecutiveMisses, missStep, disabled, lastUsedMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Route)) {
            return false;
        }
        Route route = (Route) other;
        return Intrinsics.areEqual(this.id, route.id) && Intrinsics.areEqual(this.template, route.template) && this.slots == route.slots && Intrinsics.areEqual(this.packages, route.packages) && Intrinsics.areEqual(this.appVersions, route.appVersions) && Intrinsics.areEqual(this.steps, route.steps) && this.successes == route.successes && this.consecutiveMisses == route.consecutiveMisses && Intrinsics.areEqual(this.missStep, route.missStep) && this.disabled == route.disabled && this.lastUsedMs == route.lastUsedMs;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.id.hashCode() * 31) + this.template.hashCode()) * 31) + Integer.hashCode(this.slots)) * 31) + this.packages.hashCode()) * 31) + this.appVersions.hashCode()) * 31) + this.steps.hashCode()) * 31) + Integer.hashCode(this.successes)) * 31) + Integer.hashCode(this.consecutiveMisses)) * 31;
        Integer num = this.missStep;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.disabled)) * 31) + Long.hashCode(this.lastUsedMs);
    }

    public String toString() {
        return "Route(id=" + this.id + ", template=" + this.template + ", slots=" + this.slots + ", packages=" + this.packages + ", appVersions=" + this.appVersions + ", steps=" + this.steps + ", successes=" + this.successes + ", consecutiveMisses=" + this.consecutiveMisses + ", missStep=" + this.missStep + ", disabled=" + this.disabled + ", lastUsedMs=" + this.lastUsedMs + ")";
    }

    /* JADX INFO: compiled from: Route.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/Route$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/learn/replay/Route;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Route> serializer() {
            return Route$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Route(int i, String str, String str2, int i2, List list, Map map, List list2, int i3, int i4, Integer num, boolean z, long j, SerializationConstructorMarker serializationConstructorMarker) {
        if (1087 != (i & 1087)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1087, Route$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.template = str2;
        this.slots = i2;
        this.packages = list;
        this.appVersions = map;
        this.steps = list2;
        if ((i & 64) == 0) {
            this.successes = 0;
        } else {
            this.successes = i3;
        }
        if ((i & 128) == 0) {
            this.consecutiveMisses = 0;
        } else {
            this.consecutiveMisses = i4;
        }
        if ((i & 256) == 0) {
            this.missStep = null;
        } else {
            this.missStep = num;
        }
        if ((i & 512) == 0) {
            this.disabled = false;
        } else {
            this.disabled = z;
        }
        this.lastUsedMs = j;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(Route self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.template);
        output.encodeIntElement(serialDesc, 2, self.slots);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.packages);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.appVersions);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.steps);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.successes != 0) {
            output.encodeIntElement(serialDesc, 6, self.successes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.consecutiveMisses != 0) {
            output.encodeIntElement(serialDesc, 7, self.consecutiveMisses);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.missStep != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, IntSerializer.INSTANCE, self.missStep);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.disabled) {
            output.encodeBooleanElement(serialDesc, 9, self.disabled);
        }
        output.encodeLongElement(serialDesc, 10, self.lastUsedMs);
    }

    public Route(String id, String template, int i, List<String> packages, Map<String, String> appVersions, List<RouteStep> steps, int i2, int i3, Integer num, boolean z, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(appVersions, "appVersions");
        Intrinsics.checkNotNullParameter(steps, "steps");
        this.id = id;
        this.template = template;
        this.slots = i;
        this.packages = packages;
        this.appVersions = appVersions;
        this.steps = steps;
        this.successes = i2;
        this.consecutiveMisses = i3;
        this.missStep = num;
        this.disabled = z;
        this.lastUsedMs = j;
    }

    public /* synthetic */ Route(String str, String str2, int i, List list, Map map, List list2, int i2, int i3, Integer num, boolean z, long j, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, list, map, list2, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? null : num, (i4 & 512) != 0 ? false : z, j);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTemplate() {
        return this.template;
    }

    public final int getSlots() {
        return this.slots;
    }

    public final List<String> getPackages() {
        return this.packages;
    }

    public final Map<String, String> getAppVersions() {
        return this.appVersions;
    }

    public final List<RouteStep> getSteps() {
        return this.steps;
    }

    public final int getSuccesses() {
        return this.successes;
    }

    public final int getConsecutiveMisses() {
        return this.consecutiveMisses;
    }

    public final Integer getMissStep() {
        return this.missStep;
    }

    public final boolean getDisabled() {
        return this.disabled;
    }

    public final long getLastUsedMs() {
        return this.lastUsedMs;
    }
}
