package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: DeepSeekPricing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\nHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;", "", "minCny", "", "maxCny", "partial", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMinCny", "()Ljava/lang/String;", "getMaxCny", "getPartial", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class DeepSeekCost {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String maxCny;
    private final String minCny;
    private final boolean partial;

    public DeepSeekCost() {
        this((String) null, (String) null, false, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ DeepSeekCost copy$default(DeepSeekCost deepSeekCost, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deepSeekCost.minCny;
        }
        if ((i & 2) != 0) {
            str2 = deepSeekCost.maxCny;
        }
        if ((i & 4) != 0) {
            z = deepSeekCost.partial;
        }
        return deepSeekCost.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMinCny() {
        return this.minCny;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMaxCny() {
        return this.maxCny;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPartial() {
        return this.partial;
    }

    public final DeepSeekCost copy(String minCny, String maxCny, boolean partial) {
        return new DeepSeekCost(minCny, maxCny, partial);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeepSeekCost)) {
            return false;
        }
        DeepSeekCost deepSeekCost = (DeepSeekCost) other;
        return Intrinsics.areEqual(this.minCny, deepSeekCost.minCny) && Intrinsics.areEqual(this.maxCny, deepSeekCost.maxCny) && this.partial == deepSeekCost.partial;
    }

    public int hashCode() {
        String str = this.minCny;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.maxCny;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.partial);
    }

    public String toString() {
        return "DeepSeekCost(minCny=" + this.minCny + ", maxCny=" + this.maxCny + ", partial=" + this.partial + ")";
    }

    /* JADX INFO: compiled from: DeepSeekPricing.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekCost$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<DeepSeekCost> serializer() {
            return DeepSeekCost$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DeepSeekCost(int i, String str, String str2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.minCny = null;
        } else {
            this.minCny = str;
        }
        if ((i & 2) == 0) {
            this.maxCny = null;
        } else {
            this.maxCny = str2;
        }
        if ((i & 4) == 0) {
            this.partial = false;
        } else {
            this.partial = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(DeepSeekCost self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.minCny != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.minCny);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.maxCny != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.maxCny);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.partial) {
            output.encodeBooleanElement(serialDesc, 2, self.partial);
        }
    }

    public DeepSeekCost(String str, String str2, boolean z) {
        this.minCny = str;
        this.maxCny = str2;
        this.partial = z;
    }

    public /* synthetic */ DeepSeekCost(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? false : z);
    }

    public final String getMaxCny() {
        return this.maxCny;
    }

    public final String getMinCny() {
        return this.minCny;
    }

    public final boolean getPartial() {
        return this.partial;
    }
}
