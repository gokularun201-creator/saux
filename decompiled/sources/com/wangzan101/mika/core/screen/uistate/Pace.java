package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* JADX INFO: compiled from: Pace.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bJ&\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rJB\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\f\u001a\u00020\rJV\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\u0016\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/Pace;", "", "<init>", "()V", "pick", "", "random", "Lkotlin/random/Random;", "r", "Lkotlin/ranges/LongRange;", "", "Lkotlin/ranges/IntRange;", "bow", "", "dist", "fraction", "maxPx", "control", "Lkotlin/Pair;", MainScreenWatch.KEY_FROM, "to", "bezier", "t", "ease", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pace {
    public static final Pace INSTANCE = new Pace();

    public final double ease(double t) {
        return t * t * (((double) 3) - (((double) 2) * t));
    }

    private Pace() {
    }

    public final long pick(Random random, LongRange r) {
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(r, "r");
        return r.getFirst() >= r.getLast() ? r.getFirst() : random.nextLong(r.getFirst(), r.getLast() + 1);
    }

    public final int pick(Random random, IntRange r) {
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(r, "r");
        return r.getFirst() >= r.getLast() ? r.getFirst() : random.nextInt(r.getFirst(), r.getLast() + 1);
    }

    public final double bow(Random random, double dist, double fraction, double maxPx) {
        Intrinsics.checkNotNullParameter(random, "random");
        return Math.min(dist * fraction, maxPx) * random.nextDouble(-1.0d, 1.0d);
    }

    public final Pair<Double, Double> control(Pair<Double, Double> from, Pair<Double, Double> to, double bow) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        double dDoubleValue = from.component1().doubleValue();
        double dDoubleValue2 = from.component2().doubleValue();
        double dDoubleValue3 = to.component1().doubleValue();
        double dDoubleValue4 = to.component2().doubleValue();
        double d = dDoubleValue3 - dDoubleValue;
        double d2 = dDoubleValue4 - dDoubleValue2;
        double dHypot = Math.hypot(d, d2);
        if (dHypot == 0.0d) {
            double d3 = dDoubleValue + dDoubleValue3;
            double d4 = 2;
            return TuplesKt.to(Double.valueOf(d3 / d4), Double.valueOf((dDoubleValue2 + dDoubleValue4) / d4));
        }
        double d5 = dDoubleValue + dDoubleValue3;
        double d6 = 2;
        return TuplesKt.to(Double.valueOf((d5 / d6) - ((d2 / dHypot) * bow)), Double.valueOf(((dDoubleValue2 + dDoubleValue4) / d6) + ((d / dHypot) * bow)));
    }

    public final Pair<Double, Double> bezier(Pair<Double, Double> from, Pair<Double, Double> control, Pair<Double, Double> to, double t) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(control, "control");
        Intrinsics.checkNotNullParameter(to, "to");
        double d = ((double) 1) - t;
        double d2 = d * d;
        double d3 = ((double) 2) * d * t;
        double d4 = t * t;
        return TuplesKt.to(Double.valueOf((from.getFirst().doubleValue() * d2) + (control.getFirst().doubleValue() * d3) + (to.getFirst().doubleValue() * d4)), Double.valueOf((d2 * from.getSecond().doubleValue()) + (d3 * control.getSecond().doubleValue()) + (d4 * to.getSecond().doubleValue())));
    }
}
