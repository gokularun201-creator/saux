package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderAllowance.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ProviderAllowance;", "", "Balance", "KeyLimit", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance$Balance;", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance$KeyLimit;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ProviderAllowance {

    /* JADX INFO: compiled from: ProviderAllowance.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ProviderAllowance$Balance;", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance;", "amounts", "", "Lcom/wangzan101/mika/core/model/usage/AllowanceMoney;", "<init>", "(Ljava/util/List;)V", "getAmounts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Balance implements ProviderAllowance {
        private final List<AllowanceMoney> amounts;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Balance copy$default(Balance balance, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = balance.amounts;
            }
            return balance.copy(list);
        }

        public final List<AllowanceMoney> component1() {
            return this.amounts;
        }

        public final Balance copy(List<AllowanceMoney> amounts) {
            Intrinsics.checkNotNullParameter(amounts, "amounts");
            return new Balance(amounts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Balance) && Intrinsics.areEqual(this.amounts, ((Balance) other).amounts);
        }

        public int hashCode() {
            return this.amounts.hashCode();
        }

        public String toString() {
            return "Balance(amounts=" + this.amounts + ")";
        }

        public Balance(List<AllowanceMoney> amounts) {
            Intrinsics.checkNotNullParameter(amounts, "amounts");
            this.amounts = amounts;
        }

        public final List<AllowanceMoney> getAmounts() {
            return this.amounts;
        }
    }

    /* JADX INFO: compiled from: ProviderAllowance.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ProviderAllowance$KeyLimit;", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance;", "remaining", "Lcom/wangzan101/mika/core/model/usage/AllowanceMoney;", "reset", "Lcom/wangzan101/mika/core/model/usage/ResetPeriod;", "<init>", "(Lcom/wangzan101/mika/core/model/usage/AllowanceMoney;Lcom/wangzan101/mika/core/model/usage/ResetPeriod;)V", "getRemaining", "()Lcom/wangzan101/mika/core/model/usage/AllowanceMoney;", "getReset", "()Lcom/wangzan101/mika/core/model/usage/ResetPeriod;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class KeyLimit implements ProviderAllowance {
        private final AllowanceMoney remaining;
        private final ResetPeriod reset;

        public static /* synthetic */ KeyLimit copy$default(KeyLimit keyLimit, AllowanceMoney allowanceMoney, ResetPeriod resetPeriod, int i, Object obj) {
            if ((i & 1) != 0) {
                allowanceMoney = keyLimit.remaining;
            }
            if ((i & 2) != 0) {
                resetPeriod = keyLimit.reset;
            }
            return keyLimit.copy(allowanceMoney, resetPeriod);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AllowanceMoney getRemaining() {
            return this.remaining;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ResetPeriod getReset() {
            return this.reset;
        }

        public final KeyLimit copy(AllowanceMoney remaining, ResetPeriod reset) {
            return new KeyLimit(remaining, reset);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeyLimit)) {
                return false;
            }
            KeyLimit keyLimit = (KeyLimit) other;
            return Intrinsics.areEqual(this.remaining, keyLimit.remaining) && this.reset == keyLimit.reset;
        }

        public int hashCode() {
            AllowanceMoney allowanceMoney = this.remaining;
            int iHashCode = (allowanceMoney == null ? 0 : allowanceMoney.hashCode()) * 31;
            ResetPeriod resetPeriod = this.reset;
            return iHashCode + (resetPeriod != null ? resetPeriod.hashCode() : 0);
        }

        public String toString() {
            return "KeyLimit(remaining=" + this.remaining + ", reset=" + this.reset + ")";
        }

        public KeyLimit(AllowanceMoney allowanceMoney, ResetPeriod resetPeriod) {
            this.remaining = allowanceMoney;
            this.reset = resetPeriod;
        }

        public /* synthetic */ KeyLimit(AllowanceMoney allowanceMoney, ResetPeriod resetPeriod, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(allowanceMoney, (i & 2) != 0 ? null : resetPeriod);
        }

        public final AllowanceMoney getRemaining() {
            return this.remaining;
        }

        public final ResetPeriod getReset() {
            return this.reset;
        }
    }
}
