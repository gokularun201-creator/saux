package com.wangzan101.mika.core.model.decision;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DecisionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionChoice;", "", "choice", "", "probability", "", "applicable", "<init>", "(Ljava/lang/String;DLjava/lang/Double;)V", "getChoice", "()Ljava/lang/String;", "getProbability", "()D", "getApplicable", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;DLjava/lang/Double;)Lcom/wangzan101/mika/core/model/decision/DecisionChoice;", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DecisionChoice {
    private final Double applicable;
    private final String choice;
    private final double probability;

    public static /* synthetic */ DecisionChoice copy$default(DecisionChoice decisionChoice, String str, double d, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = decisionChoice.choice;
        }
        if ((i & 2) != 0) {
            d = decisionChoice.probability;
        }
        if ((i & 4) != 0) {
            d2 = decisionChoice.applicable;
        }
        return decisionChoice.copy(str, d, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChoice() {
        return this.choice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getProbability() {
        return this.probability;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getApplicable() {
        return this.applicable;
    }

    public final DecisionChoice copy(String choice, double probability, Double applicable) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        return new DecisionChoice(choice, probability, applicable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecisionChoice)) {
            return false;
        }
        DecisionChoice decisionChoice = (DecisionChoice) other;
        return Intrinsics.areEqual(this.choice, decisionChoice.choice) && Double.compare(this.probability, decisionChoice.probability) == 0 && Intrinsics.areEqual((Object) this.applicable, (Object) decisionChoice.applicable);
    }

    public int hashCode() {
        int iHashCode = ((this.choice.hashCode() * 31) + Double.hashCode(this.probability)) * 31;
        Double d = this.applicable;
        return iHashCode + (d == null ? 0 : d.hashCode());
    }

    public String toString() {
        return "DecisionChoice(choice=" + this.choice + ", probability=" + this.probability + ", applicable=" + this.applicable + ")";
    }

    public DecisionChoice(String choice, double d, Double d2) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        this.choice = choice;
        this.probability = d;
        this.applicable = d2;
    }

    public /* synthetic */ DecisionChoice(String str, double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d, (i & 4) != 0 ? null : d2);
    }

    public final Double getApplicable() {
        return this.applicable;
    }

    public final String getChoice() {
        return this.choice;
    }

    public final double getProbability() {
        return this.probability;
    }
}
