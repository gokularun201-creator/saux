package com.wangzan101.mika.core.cap.phone;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.Pace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: GesturePacing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0004,-./B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0002J2\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019J\"\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019J\u0018\u0010!\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0019H\u0002J\u000e\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000fJJ\u0010%\u001a\u00020&2\u0018\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0\u00180(2\u0006\u0010$\u001a\u00020\u000f2\b\b\u0002\u0010*\u001a\u00020\u000b2\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u00060"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/GesturePacing;", "", "random", "Lkotlin/random/Random;", "limits", "Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Limits;", "<init>", "(Lkotlin/random/Random;Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Limits;)V", "getLimits", "()Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Limits;", "paced", "", "getPaced", "()Z", "approach", "", "press", "doublePress", "doubleGap", "pick", "r", "Lkotlin/ranges/LongRange;", "instant", "within", "Lkotlin/Pair;", "", "left", "top", "right", "bottom", "near", "x", "y", "offset", "reach", "duration", "durationMs", "stroke", "Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Stroke;", "path", "", "", "bow", "bounds", "Limits", "Point", "Stroke", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GesturePacing {
    private static final int CURVE_SEGMENTS = 32;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final GesturePacing Instant = new GesturePacing(0 == true ? 1 : 0, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    public static final long TAP_MS = 50;
    private final Limits limits;
    private final Random random;

    public GesturePacing(Random random, Limits limits) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.random = random;
        this.limits = limits;
    }

    public /* synthetic */ GesturePacing(Random random, Limits limits, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Limits limits2;
        if ((i & 2) != 0) {
            limits2 = new Limits(null, null, null, null, 0.0d, 0, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, 0, 0L, null, 131071, null);
        } else {
            limits2 = limits;
        }
        this(random, limits2);
    }

    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: compiled from: GesturePacing.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\nHÆ\u0003J\t\u0010?\u001a\u00020\u0015HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\b0\u0017HÆ\u0003J¹\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\nHÖ\u0001J\t\u0010F\u001a\u00020GHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006H"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Limits;", "", "approachMs", "Lkotlin/ranges/LongRange;", "pressMs", "doublePressMs", "doubleGapMs", "jitterFraction", "", "maxJitterPx", "", "minJitterSpanPx", "pointJitterPx", "durationJitter", "holdStretch", "stillPx", "bowFraction", "maxBowPx", "sampleMs", "maxPoints", "dragMs", "", "flingEndSpeed", "Lkotlin/ranges/ClosedFloatingPointRange;", "<init>", "(Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;Lkotlin/ranges/LongRange;DIIIDDDDDLkotlin/ranges/LongRange;IJLkotlin/ranges/ClosedFloatingPointRange;)V", "getApproachMs", "()Lkotlin/ranges/LongRange;", "getPressMs", "getDoublePressMs", "getDoubleGapMs", "getJitterFraction", "()D", "getMaxJitterPx", "()I", "getMinJitterSpanPx", "getPointJitterPx", "getDurationJitter", "getHoldStretch", "getStillPx", "getBowFraction", "getMaxBowPx", "getSampleMs", "getMaxPoints", "getDragMs", "()J", "getFlingEndSpeed", "()Lkotlin/ranges/ClosedFloatingPointRange;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Limits {
        private final LongRange approachMs;
        private final double bowFraction;
        private final LongRange doubleGapMs;
        private final LongRange doublePressMs;
        private final long dragMs;
        private final double durationJitter;
        private final ClosedFloatingPointRange<Double> flingEndSpeed;
        private final double holdStretch;
        private final double jitterFraction;
        private final double maxBowPx;
        private final int maxJitterPx;
        private final int maxPoints;
        private final int minJitterSpanPx;
        private final int pointJitterPx;
        private final LongRange pressMs;
        private final LongRange sampleMs;
        private final double stillPx;

        public Limits() {
            this(null, null, null, null, 0.0d, 0, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, 0, 0L, null, 131071, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LongRange getApproachMs() {
            return this.approachMs;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final double getHoldStretch() {
            return this.holdStretch;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final double getStillPx() {
            return this.stillPx;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final double getBowFraction() {
            return this.bowFraction;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final double getMaxBowPx() {
            return this.maxBowPx;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final LongRange getSampleMs() {
            return this.sampleMs;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final int getMaxPoints() {
            return this.maxPoints;
        }

        /* JADX INFO: renamed from: component16, reason: from getter */
        public final long getDragMs() {
            return this.dragMs;
        }

        public final ClosedFloatingPointRange<Double> component17() {
            return this.flingEndSpeed;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LongRange getPressMs() {
            return this.pressMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LongRange getDoublePressMs() {
            return this.doublePressMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LongRange getDoubleGapMs() {
            return this.doubleGapMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getJitterFraction() {
            return this.jitterFraction;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMaxJitterPx() {
            return this.maxJitterPx;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getMinJitterSpanPx() {
            return this.minJitterSpanPx;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getPointJitterPx() {
            return this.pointJitterPx;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final double getDurationJitter() {
            return this.durationJitter;
        }

        public final Limits copy(LongRange approachMs, LongRange pressMs, LongRange doublePressMs, LongRange doubleGapMs, double jitterFraction, int maxJitterPx, int minJitterSpanPx, int pointJitterPx, double durationJitter, double holdStretch, double stillPx, double bowFraction, double maxBowPx, LongRange sampleMs, int maxPoints, long dragMs, ClosedFloatingPointRange<Double> flingEndSpeed) {
            Intrinsics.checkNotNullParameter(approachMs, "approachMs");
            Intrinsics.checkNotNullParameter(pressMs, "pressMs");
            Intrinsics.checkNotNullParameter(doublePressMs, "doublePressMs");
            Intrinsics.checkNotNullParameter(doubleGapMs, "doubleGapMs");
            Intrinsics.checkNotNullParameter(sampleMs, "sampleMs");
            Intrinsics.checkNotNullParameter(flingEndSpeed, "flingEndSpeed");
            return new Limits(approachMs, pressMs, doublePressMs, doubleGapMs, jitterFraction, maxJitterPx, minJitterSpanPx, pointJitterPx, durationJitter, holdStretch, stillPx, bowFraction, maxBowPx, sampleMs, maxPoints, dragMs, flingEndSpeed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Limits)) {
                return false;
            }
            Limits limits = (Limits) other;
            return Intrinsics.areEqual(this.approachMs, limits.approachMs) && Intrinsics.areEqual(this.pressMs, limits.pressMs) && Intrinsics.areEqual(this.doublePressMs, limits.doublePressMs) && Intrinsics.areEqual(this.doubleGapMs, limits.doubleGapMs) && Double.compare(this.jitterFraction, limits.jitterFraction) == 0 && this.maxJitterPx == limits.maxJitterPx && this.minJitterSpanPx == limits.minJitterSpanPx && this.pointJitterPx == limits.pointJitterPx && Double.compare(this.durationJitter, limits.durationJitter) == 0 && Double.compare(this.holdStretch, limits.holdStretch) == 0 && Double.compare(this.stillPx, limits.stillPx) == 0 && Double.compare(this.bowFraction, limits.bowFraction) == 0 && Double.compare(this.maxBowPx, limits.maxBowPx) == 0 && Intrinsics.areEqual(this.sampleMs, limits.sampleMs) && this.maxPoints == limits.maxPoints && this.dragMs == limits.dragMs && Intrinsics.areEqual(this.flingEndSpeed, limits.flingEndSpeed);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.approachMs.hashCode() * 31) + this.pressMs.hashCode()) * 31) + this.doublePressMs.hashCode()) * 31) + this.doubleGapMs.hashCode()) * 31) + Double.hashCode(this.jitterFraction)) * 31) + Integer.hashCode(this.maxJitterPx)) * 31) + Integer.hashCode(this.minJitterSpanPx)) * 31) + Integer.hashCode(this.pointJitterPx)) * 31) + Double.hashCode(this.durationJitter)) * 31) + Double.hashCode(this.holdStretch)) * 31) + Double.hashCode(this.stillPx)) * 31) + Double.hashCode(this.bowFraction)) * 31) + Double.hashCode(this.maxBowPx)) * 31) + this.sampleMs.hashCode()) * 31) + Integer.hashCode(this.maxPoints)) * 31) + Long.hashCode(this.dragMs)) * 31) + this.flingEndSpeed.hashCode();
        }

        public String toString() {
            return "Limits(approachMs=" + this.approachMs + ", pressMs=" + this.pressMs + ", doublePressMs=" + this.doublePressMs + ", doubleGapMs=" + this.doubleGapMs + ", jitterFraction=" + this.jitterFraction + ", maxJitterPx=" + this.maxJitterPx + ", minJitterSpanPx=" + this.minJitterSpanPx + ", pointJitterPx=" + this.pointJitterPx + ", durationJitter=" + this.durationJitter + ", holdStretch=" + this.holdStretch + ", stillPx=" + this.stillPx + ", bowFraction=" + this.bowFraction + ", maxBowPx=" + this.maxBowPx + ", sampleMs=" + this.sampleMs + ", maxPoints=" + this.maxPoints + ", dragMs=" + this.dragMs + ", flingEndSpeed=" + this.flingEndSpeed + ")";
        }

        public Limits(LongRange approachMs, LongRange pressMs, LongRange doublePressMs, LongRange doubleGapMs, double d, int i, int i2, int i3, double d2, double d3, double d4, double d5, double d6, LongRange sampleMs, int i4, long j, ClosedFloatingPointRange<Double> flingEndSpeed) {
            Intrinsics.checkNotNullParameter(approachMs, "approachMs");
            Intrinsics.checkNotNullParameter(pressMs, "pressMs");
            Intrinsics.checkNotNullParameter(doublePressMs, "doublePressMs");
            Intrinsics.checkNotNullParameter(doubleGapMs, "doubleGapMs");
            Intrinsics.checkNotNullParameter(sampleMs, "sampleMs");
            Intrinsics.checkNotNullParameter(flingEndSpeed, "flingEndSpeed");
            this.approachMs = approachMs;
            this.pressMs = pressMs;
            this.doublePressMs = doublePressMs;
            this.doubleGapMs = doubleGapMs;
            this.jitterFraction = d;
            this.maxJitterPx = i;
            this.minJitterSpanPx = i2;
            this.pointJitterPx = i3;
            this.durationJitter = d2;
            this.holdStretch = d3;
            this.stillPx = d4;
            this.bowFraction = d5;
            this.maxBowPx = d6;
            this.sampleMs = sampleMs;
            this.maxPoints = i4;
            this.dragMs = j;
            this.flingEndSpeed = flingEndSpeed;
        }

        public /* synthetic */ Limits(LongRange longRange, LongRange longRange2, LongRange longRange3, LongRange longRange4, double d, int i, int i2, int i3, double d2, double d3, double d4, double d5, double d6, LongRange longRange5, int i4, long j, ClosedFloatingPointRange closedFloatingPointRange, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? new LongRange(30L, 120L) : longRange, (i5 & 2) != 0 ? new LongRange(50L, 120L) : longRange2, (i5 & 4) != 0 ? new LongRange(40L, 90L) : longRange3, (i5 & 8) != 0 ? new LongRange(80L, 140L) : longRange4, (i5 & 16) != 0 ? 0.2d : d, (i5 & 32) != 0 ? 12 : i, (i5 & 64) != 0 ? 24 : i2, (i5 & 128) != 0 ? 3 : i3, (i5 & 256) != 0 ? 0.08d : d2, (i5 & 512) != 0 ? 0.12d : d3, (i5 & 1024) != 0 ? 3.0d : d4, (i5 & 2048) != 0 ? 0.06d : d5, (i5 & 4096) != 0 ? 30.0d : d6, (i5 & 8192) != 0 ? new LongRange(8L, 16L) : longRange5, (i5 & 16384) != 0 ? 600 : i4, (32768 & i5) != 0 ? 800L : j, (i5 & 65536) != 0 ? RangesKt.rangeTo(0.9d, 1.0d) : closedFloatingPointRange);
        }

        public final LongRange getApproachMs() {
            return this.approachMs;
        }

        public final LongRange getPressMs() {
            return this.pressMs;
        }

        public final LongRange getDoublePressMs() {
            return this.doublePressMs;
        }

        public final LongRange getDoubleGapMs() {
            return this.doubleGapMs;
        }

        public final double getJitterFraction() {
            return this.jitterFraction;
        }

        public final int getMaxJitterPx() {
            return this.maxJitterPx;
        }

        public final int getMinJitterSpanPx() {
            return this.minJitterSpanPx;
        }

        public final int getPointJitterPx() {
            return this.pointJitterPx;
        }

        public final double getDurationJitter() {
            return this.durationJitter;
        }

        public final double getHoldStretch() {
            return this.holdStretch;
        }

        public final double getStillPx() {
            return this.stillPx;
        }

        public final double getBowFraction() {
            return this.bowFraction;
        }

        public final double getMaxBowPx() {
            return this.maxBowPx;
        }

        public final LongRange getSampleMs() {
            return this.sampleMs;
        }

        public final int getMaxPoints() {
            return this.maxPoints;
        }

        public final long getDragMs() {
            return this.dragMs;
        }

        public final ClosedFloatingPointRange<Double> getFlingEndSpeed() {
            return this.flingEndSpeed;
        }
    }

    /* JADX INFO: compiled from: GesturePacing.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Point;", "", "x", "", "y", "t", "", "<init>", "(DDJ)V", "getX", "()D", "getY", "getT", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Point {
        private final long t;
        private final double x;
        private final double y;

        public static /* synthetic */ Point copy$default(Point point, double d, double d2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                d = point.x;
            }
            double d3 = d;
            if ((i & 2) != 0) {
                d2 = point.y;
            }
            double d4 = d2;
            if ((i & 4) != 0) {
                j = point.t;
            }
            return point.copy(d3, d4, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getT() {
            return this.t;
        }

        public final Point copy(double x, double y, long t) {
            return new Point(x, y, t);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return Double.compare(this.x, point.x) == 0 && Double.compare(this.y, point.y) == 0 && this.t == point.t;
        }

        public int hashCode() {
            return (((Double.hashCode(this.x) * 31) + Double.hashCode(this.y)) * 31) + Long.hashCode(this.t);
        }

        public String toString() {
            return "Point(x=" + this.x + ", y=" + this.y + ", t=" + this.t + ")";
        }

        public Point(double d, double d2, long j) {
            this.x = d;
            this.y = d2;
            this.t = j;
        }

        public final long getT() {
            return this.t;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }
    }

    /* JADX INFO: compiled from: GesturePacing.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Stroke;", "", "points", "", "Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Point;", "<init>", "(Ljava/util/List;)V", "getPoints", "()Ljava/util/List;", "durationMs", "", "getDurationMs", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Stroke {
        private final List<Point> points;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Stroke copy$default(Stroke stroke, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = stroke.points;
            }
            return stroke.copy(list);
        }

        public final List<Point> component1() {
            return this.points;
        }

        public final Stroke copy(List<Point> points) {
            Intrinsics.checkNotNullParameter(points, "points");
            return new Stroke(points);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Stroke) && Intrinsics.areEqual(this.points, ((Stroke) other).points);
        }

        public int hashCode() {
            return this.points.hashCode();
        }

        public String toString() {
            return "Stroke(points=" + this.points + ")";
        }

        public Stroke(List<Point> points) {
            Intrinsics.checkNotNullParameter(points, "points");
            this.points = points;
        }

        public final List<Point> getPoints() {
            return this.points;
        }

        public final long getDurationMs() {
            return ((Point) CollectionsKt.last((List) this.points)).getT();
        }
    }

    public final boolean getPaced() {
        return this.random != null;
    }

    public final long approach() {
        return pick(this.limits.getApproachMs(), 0L);
    }

    public final long press() {
        return pick(this.limits.getPressMs(), 50L);
    }

    public final long doublePress() {
        return pick(this.limits.getDoublePressMs(), 50L);
    }

    public final long doubleGap() {
        return pick(this.limits.getDoubleGapMs(), 120L);
    }

    private final long pick(LongRange r, long instant) {
        Random random = this.random;
        return random != null ? Pace.INSTANCE.pick(random, r) : instant;
    }

    public final Pair<Integer, Integer> within(int left, int top, int right, int bottom) {
        int i = (left + right) >> 1;
        int i2 = (top + bottom) >> 1;
        Random random = this.random;
        return random == null ? TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)) : TuplesKt.to(Integer.valueOf(RangesKt.coerceIn(i + offset(random, within$reach(this, right - left)), left, Math.max(left, right - 1))), Integer.valueOf(RangesKt.coerceIn(i2 + offset(random, within$reach(this, bottom - top)), top, Math.max(top, bottom - 1))));
    }

    private static final int within$reach(GesturePacing gesturePacing, int i) {
        if (i < gesturePacing.limits.getMinJitterSpanPx()) {
            return 0;
        }
        return Math.min((int) (((double) i) * gesturePacing.limits.getJitterFraction()), gesturePacing.limits.getMaxJitterPx());
    }

    public final Pair<Integer, Integer> near(int x, int y) {
        Random random = this.random;
        return random == null ? TuplesKt.to(Integer.valueOf(x), Integer.valueOf(y)) : TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(x + offset(random, this.limits.getPointJitterPx()), 0)), Integer.valueOf(RangesKt.coerceAtLeast(y + offset(random, this.limits.getPointJitterPx()), 0)));
    }

    private final int offset(Random r, int reach) {
        if (reach <= 0) {
            return 0;
        }
        return RangesKt.coerceIn(MathKt.roundToInt(((r.nextDouble() + r.nextDouble()) - 1.0d) * ((double) reach)), -reach, reach);
    }

    public final long duration(long durationMs) {
        Random random = this.random;
        return random == null ? durationMs : RangesKt.coerceAtLeast(MathKt.roundToLong(durationMs * (((double) 1) + random.nextDouble(-this.limits.getDurationJitter(), this.limits.getDurationJitter()))), 1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Stroke stroke$default(GesturePacing gesturePacing, List list, long j, boolean z, Pair pair, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            pair = null;
        }
        return gesturePacing.stroke(list, j, z2, pair);
    }

    public final Stroke stroke(List<Pair<Double, Double>> path, long durationMs, boolean bow, Pair<Integer, Integer> bounds) {
        Pair<Double, Double> pair;
        Pair<Double, Double> pair2;
        double d;
        Random random;
        double dNextDouble;
        long j;
        long jRoundToLong;
        Pair<Double, Double> pair3;
        Pair<Double, Double> pairAt;
        ArrayList path2 = path;
        Intrinsics.checkNotNullParameter(path2, "path");
        if (path.size() < 2) {
            throw new IllegalArgumentException("a stroke needs at least two points".toString());
        }
        long jCoerceAtLeast = RangesKt.coerceAtLeast(durationMs, 1L);
        Random random2 = this.random;
        if (random2 != null) {
            Pair<Double, Double> pair4 = (Pair) CollectionsKt.first((List) path);
            Pair<Double, Double> pair5 = (Pair) CollectionsKt.last((List) path);
            double dLengthOf = INSTANCE.lengthOf(path2);
            if (dLengthOf < this.limits.getStillPx()) {
                return new Stroke(CollectionsKt.listOf((Object[]) new Point[]{new Point(pair4.getFirst().doubleValue(), pair4.getSecond().doubleValue(), 0L), new Point(pair5.getFirst().doubleValue(), pair5.getSecond().doubleValue(), MathKt.roundToLong(jCoerceAtLeast * (((double) 1) + random2.nextDouble(0.0d, this.limits.getHoldStretch()))))}));
            }
            long jCoerceAtLeast2 = RangesKt.coerceAtLeast(MathKt.roundToLong(jCoerceAtLeast * (((double) 1) + random2.nextDouble(-this.limits.getDurationJitter(), this.limits.getDurationJitter()))), 1L);
            if (bow && path.size() == 2) {
                d = 0.0d;
                pair = pair4;
                pair2 = pair5;
                Pair<Double, Double> pairControl = Pace.INSTANCE.control(pair, pair2, Pace.INSTANCE.bow(random2, dLengthOf, this.limits.getBowFraction(), this.limits.getMaxBowPx()));
                IntRange intRange = new IntRange(0, 32);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
                Iterator<Integer> it = intRange.iterator();
                while (it.hasNext()) {
                    arrayList.add(Pace.INSTANCE.bezier(pair, pairControl, pair2, ((double) ((IntIterator) it).nextInt()) / ((double) 32)));
                }
                path2 = arrayList;
            } else {
                pair = pair4;
                pair2 = pair5;
                d = 0.0d;
            }
            if (jCoerceAtLeast2 >= this.limits.getDragMs()) {
                dNextDouble = d;
                random = random2;
            } else {
                random = random2;
                dNextDouble = random.nextDouble(this.limits.getFlingEndSpeed().getStart().doubleValue(), this.limits.getFlingEndSpeed().getEndInclusive().doubleValue());
            }
            double d2 = jCoerceAtLeast2;
            int iCoerceIn = RangesKt.coerceIn((int) Math.ceil(d2 / RangesKt.coerceAtLeast(Pace.INSTANCE.pick(random, this.limits.getSampleMs()), 1L)), 1, this.limits.getMaxPoints() - 1);
            double[] dArrCumulative = INSTANCE.cumulative(path2);
            IntRange intRange2 = new IntRange(0, iCoerceIn);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange2, 10));
            Iterator<Integer> it2 = intRange2.iterator();
            while (it2.hasNext()) {
                int iNextInt = ((IntIterator) it2).nextInt();
                if (iNextInt == iCoerceIn) {
                    j = jCoerceAtLeast2;
                    jRoundToLong = j;
                } else {
                    j = jCoerceAtLeast2;
                    jRoundToLong = MathKt.roundToLong((((double) iNextInt) * d2) / ((double) iCoerceIn));
                }
                if (iNextInt == 0) {
                    pair3 = pair2;
                    pairAt = pair;
                } else {
                    if (iNextInt == iCoerceIn) {
                        pair3 = pair2;
                        pairAt = pair3;
                    } else {
                        Companion companion = INSTANCE;
                        pair3 = pair2;
                        pairAt = companion.at(path2, dArrCumulative, ArraysKt.last(dArrCumulative) * companion.progress$core(((double) iNextInt) / ((double) iCoerceIn), dNextDouble));
                    }
                    arrayList2.add(new Point(pairAt.component1().doubleValue(), pairAt.component2().doubleValue(), jRoundToLong));
                    pair2 = pair3;
                    it2 = it2;
                    jCoerceAtLeast2 = j;
                    d2 = d2;
                }
                arrayList2.add(new Point(pairAt.component1().doubleValue(), pairAt.component2().doubleValue(), jRoundToLong));
                pair2 = pair3;
                it2 = it2;
                jCoerceAtLeast2 = j;
                d2 = d2;
            }
            ArrayList arrayList3 = arrayList2;
            if (bounds != null) {
                ArrayList<Point> arrayList4 = arrayList3;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                for (Point point : arrayList4) {
                    arrayList5.add(Point.copy$default(point, RangesKt.coerceIn(point.getX(), 0.0d, bounds.getFirst().doubleValue() - 1.0d), RangesKt.coerceIn(point.getY(), 0.0d, bounds.getSecond().doubleValue() - 1.0d), 0L, 4, null));
                }
                arrayList3 = arrayList5;
            }
            return new Stroke(arrayList3);
        }
        return new Stroke(INSTANCE.uniform(path2, jCoerceAtLeast));
    }

    /* JADX INFO: compiled from: GesturePacing.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0015J\"\u0010\u0016\u001a\u00020\u00122\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00190\u0018H\u0002J\"\u0010\u001a\u001a\u00020\u001b2\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00190\u0018H\u0002J>\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00192\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00190\u00182\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002J0\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00182\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00190\u00182\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Companion;", "", "<init>", "()V", "TAP_MS", "", "CURVE_SEGMENTS", "", "Instant", "Lcom/wangzan101/mika/core/cap/phone/GesturePacing;", "getInstant", "()Lcom/wangzan101/mika/core/cap/phone/GesturePacing;", "human", "random", "Lkotlin/random/Random;", "limits", "Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Limits;", NotificationCompat.CATEGORY_PROGRESS, "", "u", "endSpeed", "progress$core", "lengthOf", "path", "", "Lkotlin/Pair;", "cumulative", "", MainScreenWatch.KEY_AT, "cum", "s", "uniform", "Lcom/wangzan101/mika/core/cap/phone/GesturePacing$Point;", "total", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final double progress$core(double u, double endSpeed) {
            double d = u * u;
            double d2 = u * d;
            return (((double) (-2)) * d2) + (((double) 3) * d) + (endSpeed * (d2 - d));
        }

        private Companion() {
        }

        public final GesturePacing getInstant() {
            return GesturePacing.Instant;
        }

        public static /* synthetic */ GesturePacing human$default(Companion companion, Random random, Limits limits, int i, Object obj) {
            Limits limits2;
            Random.Companion companion2 = (i & 1) != 0 ? Random.INSTANCE : random;
            if ((i & 2) != 0) {
                limits2 = new Limits(null, null, null, null, 0.0d, 0, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, 0, 0L, null, 131071, null);
            } else {
                limits2 = limits;
            }
            return companion.human(companion2, limits2);
        }

        public final GesturePacing human(Random random, Limits limits) {
            Intrinsics.checkNotNullParameter(random, "random");
            Intrinsics.checkNotNullParameter(limits, "limits");
            return new GesturePacing(random, limits);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double lengthOf(List<Pair<Double, Double>> path) {
            return ArraysKt.last(cumulative(path));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double[] cumulative(List<Pair<Double, Double>> path) {
            double[] dArr = new double[path.size()];
            int size = path.size();
            for (int i = 1; i < size; i++) {
                int i2 = i - 1;
                dArr[i] = dArr[i2] + Math.hypot(path.get(i).getFirst().doubleValue() - path.get(i2).getFirst().doubleValue(), path.get(i).getSecond().doubleValue() - path.get(i2).getSecond().doubleValue());
            }
            return dArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Pair<Double, Double> at(List<Pair<Double, Double>> path, double[] cum, double s) {
            int i = 1;
            while (i < path.size() - 1 && cum[i] < s) {
                i++;
            }
            double d = cum[i];
            int i2 = i - 1;
            double d2 = cum[i2];
            double d3 = d - d2;
            double dCoerceIn = d3 <= 0.0d ? 1.0d : RangesKt.coerceIn((s - d2) / d3, 0.0d, 1.0d);
            Pair<Double, Double> pair = path.get(i2);
            double dDoubleValue = pair.component1().doubleValue();
            double dDoubleValue2 = pair.component2().doubleValue();
            Pair<Double, Double> pair2 = path.get(i);
            return TuplesKt.to(Double.valueOf(dDoubleValue + ((pair2.component1().doubleValue() - dDoubleValue) * dCoerceIn)), Double.valueOf(dDoubleValue2 + ((pair2.component2().doubleValue() - dDoubleValue2) * dCoerceIn)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<Point> uniform(List<Pair<Double, Double>> path, long total) {
            long jRoundToLong;
            double[] dArrCumulative = cumulative(path);
            double dLast = ArraysKt.last(dArrCumulative);
            List<Pair<Double, Double>> list = path;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                double dDoubleValue = ((Number) pair.component1()).doubleValue();
                double dDoubleValue2 = ((Number) pair.component2()).doubleValue();
                if (i == CollectionsKt.getLastIndex(path)) {
                    jRoundToLong = total;
                } else {
                    jRoundToLong = dLast <= 0.0d ? 0L : MathKt.roundToLong((total * dArrCumulative[i]) / dLast);
                }
                arrayList.add(new Point(dDoubleValue, dDoubleValue2, jRoundToLong));
                i = i2;
            }
            return arrayList;
        }
    }
}
