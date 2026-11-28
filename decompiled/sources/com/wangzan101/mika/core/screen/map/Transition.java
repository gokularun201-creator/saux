package com.wangzan101.mika.core.screen.map;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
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
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ScreenNode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\u0006\u0010\u001a\u001a\u00020\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003JI\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/Transition;", "", "action", "", "target", "effect", "Lcom/wangzan101/mika/core/screen/map/TransitionEffect;", "to", "count", "", "offTrack", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/map/TransitionEffect;Ljava/lang/String;II)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/map/TransitionEffect;Ljava/lang/String;IILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAction", "()Ljava/lang/String;", "getTarget", "getEffect", "()Lcom/wangzan101/mika/core/screen/map/TransitionEffect;", "getTo", "getCount", "()I", "getOffTrack", "key", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class Transition {
    private final String action;
    private final int count;
    private final TransitionEffect effect;
    private final int offTrack;
    private final String target;
    private final String to;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.screen.map.Transition$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Transition._childSerializers$_anonymous_();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.wangzan101.mika.core.screen.map.TransitionEffect", TransitionEffect.values());
    }

    public static /* synthetic */ Transition copy$default(Transition transition, String str, String str2, TransitionEffect transitionEffect, String str3, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = transition.action;
        }
        if ((i3 & 2) != 0) {
            str2 = transition.target;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            transitionEffect = transition.effect;
        }
        TransitionEffect transitionEffect2 = transitionEffect;
        if ((i3 & 8) != 0) {
            str3 = transition.to;
        }
        String str5 = str3;
        if ((i3 & 16) != 0) {
            i = transition.count;
        }
        int i4 = i;
        if ((i3 & 32) != 0) {
            i2 = transition.offTrack;
        }
        return transition.copy(str, str4, transitionEffect2, str5, i4, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TransitionEffect getEffect() {
        return this.effect;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getOffTrack() {
        return this.offTrack;
    }

    public final Transition copy(String action, String target, TransitionEffect effect, String to, int count, int offTrack) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(effect, "effect");
        return new Transition(action, target, effect, to, count, offTrack);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Transition)) {
            return false;
        }
        Transition transition = (Transition) other;
        return Intrinsics.areEqual(this.action, transition.action) && Intrinsics.areEqual(this.target, transition.target) && this.effect == transition.effect && Intrinsics.areEqual(this.to, transition.to) && this.count == transition.count && this.offTrack == transition.offTrack;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        String str = this.target;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.effect.hashCode()) * 31;
        String str2 = this.to;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.offTrack);
    }

    public String toString() {
        return "Transition(action=" + this.action + ", target=" + this.target + ", effect=" + this.effect + ", to=" + this.to + ", count=" + this.count + ", offTrack=" + this.offTrack + ")";
    }

    /* JADX INFO: compiled from: ScreenNode.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/screen/map/Transition$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/screen/map/Transition;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<Transition> serializer() {
            return Transition$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Transition(int i, String str, String str2, TransitionEffect transitionEffect, String str3, int i2, int i3, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, Transition$$serializer.INSTANCE.getDescriptor());
        }
        this.action = str;
        this.target = str2;
        this.effect = transitionEffect;
        this.to = str3;
        if ((i & 16) == 0) {
            this.count = 0;
        } else {
            this.count = i2;
        }
        if ((i & 32) == 0) {
            this.offTrack = 0;
        } else {
            this.offTrack = i3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(Transition self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.action);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.target);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.effect);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.to);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.count != 0) {
            output.encodeIntElement(serialDesc, 4, self.count);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.offTrack == 0) {
            return;
        }
        output.encodeIntElement(serialDesc, 5, self.offTrack);
    }

    public Transition(String action, String str, TransitionEffect effect, String str2, int i, int i2) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.action = action;
        this.target = str;
        this.effect = effect;
        this.to = str2;
        this.count = i;
        this.offTrack = i2;
    }

    public /* synthetic */ Transition(String str, String str2, TransitionEffect transitionEffect, String str3, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, transitionEffect, str3, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getTarget() {
        return this.target;
    }

    public final TransitionEffect getEffect() {
        return this.effect;
    }

    public final String getTo() {
        return this.to;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getOffTrack() {
        return this.offTrack;
    }

    public final String key() {
        String str = this.action;
        String str2 = this.target;
        if (str2 == null) {
            str2 = "";
        }
        String strName = this.effect.name();
        String str3 = this.to;
        return str + "\u0000" + str2 + "\u0000" + strName + "\u0000" + (str3 != null ? str3 : "");
    }
}
