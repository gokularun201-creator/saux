package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.model.Usage;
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
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: ConversationUsage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u0018\u0010\u001f\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u000eJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003JG\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010*\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000eHÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u00068"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ConversationUsage;", "", "input", "", "output", "cached", "cacheReportedInput", "partial", "", Pack200.Packer.LATEST, "Lcom/wangzan101/mika/core/model/usage/RequestComposition;", "<init>", "(JJJJZLcom/wangzan101/mika/core/model/usage/RequestComposition;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJJJJZLcom/wangzan101/mika/core/model/usage/RequestComposition;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInput", "()J", "getOutput", "getCached", "getCacheReportedInput", "getPartial", "()Z", "getLatest", "()Lcom/wangzan101/mika/core/model/usage/RequestComposition;", "cacheRate", "", "getCacheRate", "()Ljava/lang/Double;", "add", "usage", "Lcom/wangzan101/mika/core/model/Usage;", "attempts", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ConversationUsage {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long cacheReportedInput;
    private final long cached;
    private final long input;
    private final RequestComposition latest;
    private final long output;
    private final boolean partial;

    public ConversationUsage() {
        this(0L, 0L, 0L, 0L, false, (RequestComposition) null, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ConversationUsage copy$default(ConversationUsage conversationUsage, long j, long j2, long j3, long j4, boolean z, RequestComposition requestComposition, int i, Object obj) {
        return conversationUsage.copy((i & 1) != 0 ? conversationUsage.input : j, (i & 2) != 0 ? conversationUsage.output : j2, (i & 4) != 0 ? conversationUsage.cached : j3, (i & 8) != 0 ? conversationUsage.cacheReportedInput : j4, (i & 16) != 0 ? conversationUsage.partial : z, (i & 32) != 0 ? conversationUsage.latest : requestComposition);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCached() {
        return this.cached;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCacheReportedInput() {
        return this.cacheReportedInput;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPartial() {
        return this.partial;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RequestComposition getLatest() {
        return this.latest;
    }

    public final ConversationUsage copy(long input, long output, long cached, long cacheReportedInput, boolean partial, RequestComposition latest) {
        return new ConversationUsage(input, output, cached, cacheReportedInput, partial, latest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationUsage)) {
            return false;
        }
        ConversationUsage conversationUsage = (ConversationUsage) other;
        return this.input == conversationUsage.input && this.output == conversationUsage.output && this.cached == conversationUsage.cached && this.cacheReportedInput == conversationUsage.cacheReportedInput && this.partial == conversationUsage.partial && Intrinsics.areEqual(this.latest, conversationUsage.latest);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.input) * 31) + Long.hashCode(this.output)) * 31) + Long.hashCode(this.cached)) * 31) + Long.hashCode(this.cacheReportedInput)) * 31) + Boolean.hashCode(this.partial)) * 31;
        RequestComposition requestComposition = this.latest;
        return iHashCode + (requestComposition == null ? 0 : requestComposition.hashCode());
    }

    public String toString() {
        return "ConversationUsage(input=" + this.input + ", output=" + this.output + ", cached=" + this.cached + ", cacheReportedInput=" + this.cacheReportedInput + ", partial=" + this.partial + ", latest=" + this.latest + ")";
    }

    /* JADX INFO: compiled from: ConversationUsage.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ConversationUsage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/model/usage/ConversationUsage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ConversationUsage> serializer() {
            return ConversationUsage$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ConversationUsage(int i, long j, long j2, long j3, long j4, boolean z, RequestComposition requestComposition, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.input = 0L;
        } else {
            this.input = j;
        }
        if ((i & 2) == 0) {
            this.output = 0L;
        } else {
            this.output = j2;
        }
        if ((i & 4) == 0) {
            this.cached = 0L;
        } else {
            this.cached = j3;
        }
        if ((i & 8) == 0) {
            this.cacheReportedInput = 0L;
        } else {
            this.cacheReportedInput = j4;
        }
        if ((i & 16) == 0) {
            this.partial = false;
        } else {
            this.partial = z;
        }
        if ((i & 32) == 0) {
            this.latest = null;
        } else {
            this.latest = requestComposition;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ConversationUsage self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.input != 0) {
            output.encodeLongElement(serialDesc, 0, self.input);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.output != 0) {
            output.encodeLongElement(serialDesc, 1, self.output);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.cached != 0) {
            output.encodeLongElement(serialDesc, 2, self.cached);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.cacheReportedInput != 0) {
            output.encodeLongElement(serialDesc, 3, self.cacheReportedInput);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.partial) {
            output.encodeBooleanElement(serialDesc, 4, self.partial);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.latest == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, RequestComposition$$serializer.INSTANCE, self.latest);
    }

    public ConversationUsage(long j, long j2, long j3, long j4, boolean z, RequestComposition requestComposition) {
        this.input = j;
        this.output = j2;
        this.cached = j3;
        this.cacheReportedInput = j4;
        this.partial = z;
        this.latest = requestComposition;
    }

    public /* synthetic */ ConversationUsage(long j, long j2, long j3, long j4, boolean z, RequestComposition requestComposition, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) != 0 ? 0L : j4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : requestComposition);
    }

    public final long getCacheReportedInput() {
        return this.cacheReportedInput;
    }

    public final long getCached() {
        return this.cached;
    }

    public final long getInput() {
        return this.input;
    }

    public final long getOutput() {
        return this.output;
    }

    public final RequestComposition getLatest() {
        return this.latest;
    }

    public final boolean getPartial() {
        return this.partial;
    }

    public final Double getCacheRate() {
        long j = this.cacheReportedInput;
        if (j > 0) {
            return Double.valueOf(this.cached / j);
        }
        return null;
    }

    public final ConversationUsage add(Usage usage, int attempts) {
        if (usage == null) {
            return attempts > 0 ? copy$default(this, 0L, 0L, 0L, 0L, true, null, 47, null) : this;
        }
        return copy$default(this, this.input + ((long) usage.getInputTokens()), this.output + ((long) usage.getOutputTokens()), this.cached + ((long) (usage.getCacheReported() ? usage.getCachedInputTokens() : 0)), this.cacheReportedInput + ((long) (usage.getCacheReported() ? usage.getInputTokens() : 0)), this.partial || attempts > 1, null, 32, null);
    }
}
