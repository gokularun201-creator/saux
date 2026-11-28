package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: DigestPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002;<Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012Bu\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u000b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003Jo\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\b\b\u0002\u0010\u0010\u001a\u00020\tHÆ\u0001J\u0013\u0010/\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u000bHÖ\u0001J\t\u00102\u001a\u00020\u000eHÖ\u0001J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001d¨\u0006="}, d2 = {"Lcom/wangzan101/mika/core/proactive/SpanDigest;", "", RootControl.KEY_START, "", "madeAtMs", "lines", "", "Lcom/wangzan101/mika/core/proactive/DigestLine;", "partial", "", "inputCount", "", "leftOut", TaskService.EXTRA_BRIEF, "", "briefApps", "removed", "<init>", "(JJLjava/util/List;ZIILjava/lang/String;Ljava/util/List;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJJLjava/util/List;ZIILjava/lang/String;Ljava/util/List;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStart", "()J", "getMadeAtMs", "getLines", "()Ljava/util/List;", "getPartial", "()Z", "getInputCount", "()I", "getLeftOut", "getBrief", "()Ljava/lang/String;", "getBriefApps", "getRemoved", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class SpanDigest {
    private final String brief;
    private final List<String> briefApps;
    private final int inputCount;
    private final int leftOut;
    private final List<DigestLine> lines;
    private final long madeAtMs;
    private final boolean partial;
    private final boolean removed;
    private final long start;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.SpanDigest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SpanDigest._childSerializers$_anonymous_();
        }
    }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.proactive.SpanDigest$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SpanDigest._childSerializers$_anonymous_$0();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(DigestLine$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getMadeAtMs() {
        return this.madeAtMs;
    }

    public final List<DigestLine> component3() {
        return this.lines;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPartial() {
        return this.partial;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getInputCount() {
        return this.inputCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLeftOut() {
        return this.leftOut;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBrief() {
        return this.brief;
    }

    public final List<String> component8() {
        return this.briefApps;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getRemoved() {
        return this.removed;
    }

    public final SpanDigest copy(long start, long madeAtMs, List<DigestLine> lines, boolean partial, int inputCount, int leftOut, String brief, List<String> briefApps, boolean removed) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(brief, "brief");
        Intrinsics.checkNotNullParameter(briefApps, "briefApps");
        return new SpanDigest(start, madeAtMs, lines, partial, inputCount, leftOut, brief, briefApps, removed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpanDigest)) {
            return false;
        }
        SpanDigest spanDigest = (SpanDigest) other;
        return this.start == spanDigest.start && this.madeAtMs == spanDigest.madeAtMs && Intrinsics.areEqual(this.lines, spanDigest.lines) && this.partial == spanDigest.partial && this.inputCount == spanDigest.inputCount && this.leftOut == spanDigest.leftOut && Intrinsics.areEqual(this.brief, spanDigest.brief) && Intrinsics.areEqual(this.briefApps, spanDigest.briefApps) && this.removed == spanDigest.removed;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.start) * 31) + Long.hashCode(this.madeAtMs)) * 31) + this.lines.hashCode()) * 31) + Boolean.hashCode(this.partial)) * 31) + Integer.hashCode(this.inputCount)) * 31) + Integer.hashCode(this.leftOut)) * 31) + this.brief.hashCode()) * 31) + this.briefApps.hashCode()) * 31) + Boolean.hashCode(this.removed);
    }

    public String toString() {
        return "SpanDigest(start=" + this.start + ", madeAtMs=" + this.madeAtMs + ", lines=" + this.lines + ", partial=" + this.partial + ", inputCount=" + this.inputCount + ", leftOut=" + this.leftOut + ", brief=" + this.brief + ", briefApps=" + this.briefApps + ", removed=" + this.removed + ")";
    }

    /* JADX INFO: compiled from: DigestPool.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/proactive/SpanDigest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/proactive/SpanDigest;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SpanDigest> serializer() {
            return SpanDigest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SpanDigest(int i, long j, long j2, List list, boolean z, int i2, int i3, String str, List list2, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, SpanDigest$$serializer.INSTANCE.getDescriptor());
        }
        this.start = j;
        this.madeAtMs = j2;
        this.lines = list;
        if ((i & 8) == 0) {
            this.partial = false;
        } else {
            this.partial = z;
        }
        if ((i & 16) == 0) {
            this.inputCount = 0;
        } else {
            this.inputCount = i2;
        }
        if ((i & 32) == 0) {
            this.leftOut = 0;
        } else {
            this.leftOut = i3;
        }
        if ((i & 64) == 0) {
            this.brief = "";
        } else {
            this.brief = str;
        }
        if ((i & 128) == 0) {
            this.briefApps = CollectionsKt.emptyList();
        } else {
            this.briefApps = list2;
        }
        if ((i & 256) == 0) {
            this.removed = false;
        } else {
            this.removed = z2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(SpanDigest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.start);
        output.encodeLongElement(serialDesc, 1, self.madeAtMs);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.lines);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.partial) {
            output.encodeBooleanElement(serialDesc, 3, self.partial);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.inputCount != 0) {
            output.encodeIntElement(serialDesc, 4, self.inputCount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.leftOut != 0) {
            output.encodeIntElement(serialDesc, 5, self.leftOut);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.brief, "")) {
            output.encodeStringElement(serialDesc, 6, self.brief);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.briefApps, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.briefApps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.removed) {
            output.encodeBooleanElement(serialDesc, 8, self.removed);
        }
    }

    public SpanDigest(long j, long j2, List<DigestLine> lines, boolean z, int i, int i2, String brief, List<String> briefApps, boolean z2) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(brief, "brief");
        Intrinsics.checkNotNullParameter(briefApps, "briefApps");
        this.start = j;
        this.madeAtMs = j2;
        this.lines = lines;
        this.partial = z;
        this.inputCount = i;
        this.leftOut = i2;
        this.brief = brief;
        this.briefApps = briefApps;
        this.removed = z2;
    }

    public final int getInputCount() {
        return this.inputCount;
    }

    public final List<DigestLine> getLines() {
        return this.lines;
    }

    public final long getMadeAtMs() {
        return this.madeAtMs;
    }

    public final boolean getPartial() {
        return this.partial;
    }

    public final long getStart() {
        return this.start;
    }

    public final int getLeftOut() {
        return this.leftOut;
    }

    public /* synthetic */ SpanDigest(long j, long j2, List list, boolean z, int i, int i2, String str, List list2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, list, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? "" : str, (i3 & 128) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 256) != 0 ? false : z2);
    }

    public final String getBrief() {
        return this.brief;
    }

    public final List<String> getBriefApps() {
        return this.briefApps;
    }

    public final boolean getRemoved() {
        return this.removed;
    }
}
