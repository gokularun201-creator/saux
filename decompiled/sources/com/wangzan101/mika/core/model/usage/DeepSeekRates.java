package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepSeekPricing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekRates;", "", "hit", "Ljava/math/BigDecimal;", "miss", "output", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getHit", "()Ljava/math/BigDecimal;", "getMiss", "getOutput", "cost", "hitTokens", "", "missTokens", "outputTokens", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeepSeekRates {
    private final BigDecimal hit;
    private final BigDecimal miss;
    private final BigDecimal output;

    public static /* synthetic */ DeepSeekRates copy$default(DeepSeekRates deepSeekRates, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, Object obj) {
        if ((i & 1) != 0) {
            bigDecimal = deepSeekRates.hit;
        }
        if ((i & 2) != 0) {
            bigDecimal2 = deepSeekRates.miss;
        }
        if ((i & 4) != 0) {
            bigDecimal3 = deepSeekRates.output;
        }
        return deepSeekRates.copy(bigDecimal, bigDecimal2, bigDecimal3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BigDecimal getHit() {
        return this.hit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BigDecimal getMiss() {
        return this.miss;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BigDecimal getOutput() {
        return this.output;
    }

    public final DeepSeekRates copy(BigDecimal hit, BigDecimal miss, BigDecimal output) {
        Intrinsics.checkNotNullParameter(hit, "hit");
        Intrinsics.checkNotNullParameter(miss, "miss");
        Intrinsics.checkNotNullParameter(output, "output");
        return new DeepSeekRates(hit, miss, output);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeepSeekRates)) {
            return false;
        }
        DeepSeekRates deepSeekRates = (DeepSeekRates) other;
        return Intrinsics.areEqual(this.hit, deepSeekRates.hit) && Intrinsics.areEqual(this.miss, deepSeekRates.miss) && Intrinsics.areEqual(this.output, deepSeekRates.output);
    }

    public int hashCode() {
        return (((this.hit.hashCode() * 31) + this.miss.hashCode()) * 31) + this.output.hashCode();
    }

    public String toString() {
        return "DeepSeekRates(hit=" + this.hit + ", miss=" + this.miss + ", output=" + this.output + ")";
    }

    public DeepSeekRates(BigDecimal hit, BigDecimal miss, BigDecimal output) {
        Intrinsics.checkNotNullParameter(hit, "hit");
        Intrinsics.checkNotNullParameter(miss, "miss");
        Intrinsics.checkNotNullParameter(output, "output");
        this.hit = hit;
        this.miss = miss;
        this.output = output;
    }

    public final BigDecimal getHit() {
        return this.hit;
    }

    public final BigDecimal getMiss() {
        return this.miss;
    }

    public final BigDecimal getOutput() {
        return this.output;
    }

    public final BigDecimal cost(long hitTokens, long missTokens, long outputTokens) {
        BigDecimal bigDecimal = this.hit;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(hitTokens);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        BigDecimal bigDecimalMultiply = bigDecimal.multiply(bigDecimalValueOf);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "multiply(...)");
        BigDecimal bigDecimal2 = this.miss;
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(missTokens);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "valueOf(...)");
        BigDecimal bigDecimalMultiply2 = bigDecimal2.multiply(bigDecimalValueOf2);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply2, "multiply(...)");
        BigDecimal bigDecimalAdd = bigDecimalMultiply.add(bigDecimalMultiply2);
        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "add(...)");
        BigDecimal bigDecimal3 = this.output;
        BigDecimal bigDecimalValueOf3 = BigDecimal.valueOf(outputTokens);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf3, "valueOf(...)");
        BigDecimal bigDecimalMultiply3 = bigDecimal3.multiply(bigDecimalValueOf3);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply3, "multiply(...)");
        BigDecimal bigDecimalAdd2 = bigDecimalAdd.add(bigDecimalMultiply3);
        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd2, "add(...)");
        BigDecimal bigDecimalMovePointLeft = bigDecimalAdd2.movePointLeft(6);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMovePointLeft, "movePointLeft(...)");
        return bigDecimalMovePointLeft;
    }
}
