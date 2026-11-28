package com.wangzan101.mika.chat.ui;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PipPhysics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J.\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PipPhysics;", "", "<init>", "()V", "DECELERATION", "", "restingInsets", "Lkotlin/Pair;", "collapsedTop", "collapsedBottom", "safeTop", "safeBottom", "collapsedShare", "project", "velocity", "snapCorner", "Lcom/wangzan101/mika/chat/ui/PipPhysics$Corner;", "x", "y", "vx", "vy", "bounds", "Lcom/wangzan101/mika/chat/ui/PipPhysics$Bounds;", "MAX_DT", "REST_DISTANCE", "REST_VELOCITY", "Corner", "Bounds", "Motion", "Spring", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PipPhysics {
    public static final int $stable = 0;
    private static final float DECELERATION = 0.998f;
    public static final PipPhysics INSTANCE = new PipPhysics();
    private static final float MAX_DT = 0.032f;
    private static final float REST_DISTANCE = 0.5f;
    private static final float REST_VELOCITY = 5.0f;

    /* JADX INFO: compiled from: PipPhysics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PipPhysics$Corner;", "", "<init>", "(Ljava/lang/String;I)V", "TopStart", "TopEnd", "BottomStart", "BottomEnd", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Corner {
        TopStart,
        TopEnd,
        BottomStart,
        BottomEnd;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Corner> getEntries() {
            return $ENTRIES;
        }
    }

    private static final float restingInsets$at(float f, float f2, float f3) {
        return f2 + ((f3 - f2) * f);
    }

    public final float project(float velocity) {
        return ((velocity / 1000.0f) * DECELERATION) / 0.0019999743f;
    }

    private PipPhysics() {
    }

    /* JADX INFO: compiled from: PipPhysics.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PipPhysics$Bounds;", "", "width", "", "height", "pipWidth", "pipHeight", "margin", "top", "bottom", "<init>", "(FFFFFFF)V", "getWidth", "()F", "getHeight", "getPipWidth", "getPipHeight", "getMargin", "getTop", "getBottom", "position", "Lkotlin/Pair;", "c", "Lcom/wangzan101/mika/chat/ui/PipPhysics$Corner;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bounds {
        public static final int $stable = 0;
        private final float bottom;
        private final float height;
        private final float margin;
        private final float pipHeight;
        private final float pipWidth;
        private final float top;
        private final float width;

        /* JADX INFO: compiled from: PipPhysics.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Corner.values().length];
                try {
                    iArr[Corner.TopStart.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Corner.TopEnd.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Corner.BottomStart.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Corner.BottomEnd.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static /* synthetic */ Bounds copy$default(Bounds bounds, float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, Object obj) {
            if ((i & 1) != 0) {
                f = bounds.width;
            }
            if ((i & 2) != 0) {
                f2 = bounds.height;
            }
            float f8 = f2;
            if ((i & 4) != 0) {
                f3 = bounds.pipWidth;
            }
            float f9 = f3;
            if ((i & 8) != 0) {
                f4 = bounds.pipHeight;
            }
            float f10 = f4;
            if ((i & 16) != 0) {
                f5 = bounds.margin;
            }
            float f11 = f5;
            if ((i & 32) != 0) {
                f6 = bounds.top;
            }
            float f12 = f6;
            if ((i & 64) != 0) {
                f7 = bounds.bottom;
            }
            return bounds.copy(f, f8, f9, f10, f11, f12, f7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getPipWidth() {
            return this.pipWidth;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getPipHeight() {
            return this.pipHeight;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final float getMargin() {
            return this.margin;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final float getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final float getBottom() {
            return this.bottom;
        }

        public final Bounds copy(float width, float height, float pipWidth, float pipHeight, float margin, float top, float bottom) {
            return new Bounds(width, height, pipWidth, pipHeight, margin, top, bottom);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bounds)) {
                return false;
            }
            Bounds bounds = (Bounds) other;
            return Float.compare(this.width, bounds.width) == 0 && Float.compare(this.height, bounds.height) == 0 && Float.compare(this.pipWidth, bounds.pipWidth) == 0 && Float.compare(this.pipHeight, bounds.pipHeight) == 0 && Float.compare(this.margin, bounds.margin) == 0 && Float.compare(this.top, bounds.top) == 0 && Float.compare(this.bottom, bounds.bottom) == 0;
        }

        public int hashCode() {
            return (((((((((((Float.hashCode(this.width) * 31) + Float.hashCode(this.height)) * 31) + Float.hashCode(this.pipWidth)) * 31) + Float.hashCode(this.pipHeight)) * 31) + Float.hashCode(this.margin)) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.bottom);
        }

        public String toString() {
            return "Bounds(width=" + this.width + ", height=" + this.height + ", pipWidth=" + this.pipWidth + ", pipHeight=" + this.pipHeight + ", margin=" + this.margin + ", top=" + this.top + ", bottom=" + this.bottom + ")";
        }

        public Bounds(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.width = f;
            this.height = f2;
            this.pipWidth = f3;
            this.pipHeight = f4;
            this.margin = f5;
            this.top = f6;
            this.bottom = f7;
        }

        public final float getWidth() {
            return this.width;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getPipWidth() {
            return this.pipWidth;
        }

        public final float getPipHeight() {
            return this.pipHeight;
        }

        public final float getMargin() {
            return this.margin;
        }

        public final float getTop() {
            return this.top;
        }

        public final float getBottom() {
            return this.bottom;
        }

        public final Pair<Float, Float> position(Corner c) {
            Intrinsics.checkNotNullParameter(c, "c");
            float f = this.margin;
            float fMax = Math.max(f, (this.width - this.pipWidth) - f);
            float f2 = this.top;
            float f3 = this.margin;
            float f4 = f2 + f3;
            float fMax2 = Math.max(f4, ((this.height - this.pipHeight) - this.bottom) - f3);
            int i = WhenMappings.$EnumSwitchMapping$0[c.ordinal()];
            if (i == 1) {
                return TuplesKt.to(Float.valueOf(f), Float.valueOf(f4));
            }
            if (i == 2) {
                return TuplesKt.to(Float.valueOf(fMax), Float.valueOf(f4));
            }
            if (i == 3) {
                return TuplesKt.to(Float.valueOf(f), Float.valueOf(fMax2));
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return TuplesKt.to(Float.valueOf(fMax), Float.valueOf(fMax2));
        }
    }

    public final Pair<Float, Float> restingInsets(float collapsedTop, float collapsedBottom, float safeTop, float safeBottom, float collapsedShare) {
        float fCoerceIn = RangesKt.coerceIn(collapsedShare, 0.0f, 1.0f);
        return TuplesKt.to(Float.valueOf(restingInsets$at(fCoerceIn, safeTop, collapsedTop)), Float.valueOf(restingInsets$at(fCoerceIn, safeBottom, collapsedBottom)));
    }

    public final Corner snapCorner(float x, float y, float vx, float vy, Bounds bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        float fProject = x + project(vx);
        float fProject2 = y + project(vy);
        Iterator<Corner> it = Corner.getEntries().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Corner next = it.next();
        if (it.hasNext()) {
            Pair<Float, Float> pairPosition = bounds.position(next);
            float fHypot = (float) Math.hypot(pairPosition.component1().floatValue() - fProject, pairPosition.component2().floatValue() - fProject2);
            do {
                Corner next2 = it.next();
                Pair<Float, Float> pairPosition2 = bounds.position(next2);
                float fHypot2 = (float) Math.hypot(pairPosition2.component1().floatValue() - fProject, pairPosition2.component2().floatValue() - fProject2);
                if (Float.compare(fHypot, fHypot2) > 0) {
                    next = next2;
                    fHypot = fHypot2;
                }
            } while (it.hasNext());
        }
        return next;
    }

    /* JADX INFO: compiled from: PipPhysics.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PipPhysics$Motion;", "", "position", "", "velocity", "<init>", "(FF)V", "getPosition", "()F", "getVelocity", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Motion {
        public static final int $stable = 0;
        private final float position;
        private final float velocity;

        public static /* synthetic */ Motion copy$default(Motion motion, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = motion.position;
            }
            if ((i & 2) != 0) {
                f2 = motion.velocity;
            }
            return motion.copy(f, f2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getVelocity() {
            return this.velocity;
        }

        public final Motion copy(float position, float velocity) {
            return new Motion(position, velocity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Motion)) {
                return false;
            }
            Motion motion = (Motion) other;
            return Float.compare(this.position, motion.position) == 0 && Float.compare(this.velocity, motion.velocity) == 0;
        }

        public int hashCode() {
            return (Float.hashCode(this.position) * 31) + Float.hashCode(this.velocity);
        }

        public String toString() {
            return "Motion(position=" + this.position + ", velocity=" + this.velocity + ")";
        }

        public Motion(float f, float f2) {
            this.position = f;
            this.velocity = f2;
        }

        public final float getPosition() {
            return this.position;
        }

        public final float getVelocity() {
            return this.velocity;
        }
    }

    /* JADX INFO: compiled from: PipPhysics.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/chat/ui/PipPhysics$Spring;", "", "response", "", "dampingRatio", "<init>", "(FF)V", "stiffness", "damping", "step", "Lcom/wangzan101/mika/chat/ui/PipPhysics$Motion;", "m", "target", "dt", "settled", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Spring {
        public static final int $stable = 0;
        private final float damping;
        private final float stiffness;

        /* JADX WARN: Illegal instructions before constructor call */
        public Spring() {
            float f = 0.0f;
            this(f, f, 3, null);
        }

        public Spring(float f, float f2) {
            double d = f;
            this.stiffness = (float) Math.pow(6.283185307179586d / d, 2);
            this.damping = (float) ((((double) f2) * 12.566370614359172d) / d);
        }

        public /* synthetic */ Spring(float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.4f : f, (i & 2) != 0 ? 1.0f : f2);
        }

        public final Motion step(Motion m, float target, float dt) {
            Intrinsics.checkNotNullParameter(m, "m");
            float fCoerceIn = RangesKt.coerceIn(dt, 0.0f, PipPhysics.MAX_DT);
            float velocity = m.getVelocity() + ((((-this.stiffness) * (m.getPosition() - target)) - (this.damping * m.getVelocity())) * fCoerceIn);
            return new Motion(m.getPosition() + (fCoerceIn * velocity), velocity);
        }

        public final boolean settled(Motion m, float target) {
            Intrinsics.checkNotNullParameter(m, "m");
            return Math.abs(m.getPosition() - target) < 0.5f && Math.abs(m.getVelocity()) < PipPhysics.REST_VELOCITY;
        }
    }
}
