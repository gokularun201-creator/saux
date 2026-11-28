package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\nJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0013HÖ\u0001J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;", "", "triggers", "", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "windows", "Lcom/wangzan101/mika/core/trigger/TriggerWindow;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTriggers", "()Ljava/util/List;", "getWindows", "recentWindows", "triggerId", "", "limit", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class TriggerSnapshot {
    private final List<TriggerDefinition> triggers;
    private final List<TriggerWindow> windows;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.trigger.TriggerSnapshot$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TriggerSnapshot._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.trigger.TriggerSnapshot$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TriggerSnapshot._childSerializers$_anonymous_$3();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TriggerDefinition$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(TriggerWindow$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TriggerSnapshot copy$default(TriggerSnapshot triggerSnapshot, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = triggerSnapshot.triggers;
        }
        if ((i & 2) != 0) {
            list2 = triggerSnapshot.windows;
        }
        return triggerSnapshot.copy(list, list2);
    }

    public final List<TriggerDefinition> component1() {
        return this.triggers;
    }

    public final List<TriggerWindow> component2() {
        return this.windows;
    }

    public final TriggerSnapshot copy(List<TriggerDefinition> triggers, List<TriggerWindow> windows) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        Intrinsics.checkNotNullParameter(windows, "windows");
        return new TriggerSnapshot(triggers, windows);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerSnapshot)) {
            return false;
        }
        TriggerSnapshot triggerSnapshot = (TriggerSnapshot) other;
        return Intrinsics.areEqual(this.triggers, triggerSnapshot.triggers) && Intrinsics.areEqual(this.windows, triggerSnapshot.windows);
    }

    public int hashCode() {
        return (this.triggers.hashCode() * 31) + this.windows.hashCode();
    }

    public String toString() {
        return "TriggerSnapshot(triggers=" + this.triggers + ", windows=" + this.windows + ")";
    }

    /* JADX INFO: compiled from: Triggers.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/trigger/TriggerSnapshot$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TriggerSnapshot> serializer() {
            return TriggerSnapshot$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TriggerSnapshot(int i, List list, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, TriggerSnapshot$$serializer.INSTANCE.getDescriptor());
        }
        this.triggers = list;
        this.windows = list2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(TriggerSnapshot self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.triggers);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.windows);
    }

    public TriggerSnapshot(List<TriggerDefinition> triggers, List<TriggerWindow> windows) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        Intrinsics.checkNotNullParameter(windows, "windows");
        this.triggers = triggers;
        this.windows = windows;
    }

    public final List<TriggerDefinition> getTriggers() {
        return this.triggers;
    }

    public final List<TriggerWindow> getWindows() {
        return this.windows;
    }

    public final List<TriggerWindow> recentWindows(final String triggerId, int limit) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Sequence sequenceFilter = SequencesKt.filter(CollectionsKt.asSequence(this.windows), new Function1() { // from class: com.wangzan101.mika.core.trigger.TriggerSnapshot$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TriggerSnapshot.recentWindows$lambda$0(triggerId, (TriggerWindow) obj));
            }
        });
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.core.trigger.TriggerSnapshot$recentWindows$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((TriggerWindow) t2).getClaimedAtMs()), Long.valueOf(((TriggerWindow) t).getClaimedAtMs()));
            }
        };
        return SequencesKt.toList(SequencesKt.take(SequencesKt.sortedWith(sequenceFilter, new Comparator() { // from class: com.wangzan101.mika.core.trigger.TriggerSnapshot$recentWindows$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((TriggerWindow) t2).getDueAtMs()), Long.valueOf(((TriggerWindow) t).getDueAtMs()));
            }
        }), limit));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recentWindows$lambda$0(String str, TriggerWindow it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getTriggerId(), str);
    }
}
