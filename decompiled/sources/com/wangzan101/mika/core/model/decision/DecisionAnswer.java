package com.wangzan101.mika.core.model.decision;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GoogleDecisionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionAnswer;", "", "confidence", "", "getConfidence", "()Ljava/lang/Double;", "Noul", "Choice", "Score", "Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Choice;", "Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Noul;", "Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Score;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DecisionAnswer {
    Double getConfidence();

    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Noul;", "Lcom/wangzan101/mika/core/model/decision/DecisionAnswer;", "noul", "", "confidence", "<init>", "(DLjava/lang/Double;)V", "getNoul", "()D", "getConfidence", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "copy", "(DLjava/lang/Double;)Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Noul;", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Noul implements DecisionAnswer {
        private final Double confidence;
        private final double noul;

        public static /* synthetic */ Noul copy$default(Noul noul, double d, Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = noul.noul;
            }
            if ((i & 2) != 0) {
                d2 = noul.confidence;
            }
            return noul.copy(d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getNoul() {
            return this.noul;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getConfidence() {
            return this.confidence;
        }

        public final Noul copy(double noul, Double confidence) {
            return new Noul(noul, confidence);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Noul)) {
                return false;
            }
            Noul noul = (Noul) other;
            return Double.compare(this.noul, noul.noul) == 0 && Intrinsics.areEqual((Object) this.confidence, (Object) noul.confidence);
        }

        public int hashCode() {
            int iHashCode = Double.hashCode(this.noul) * 31;
            Double d = this.confidence;
            return iHashCode + (d == null ? 0 : d.hashCode());
        }

        public String toString() {
            return "Noul(noul=" + this.noul + ", confidence=" + this.confidence + ")";
        }

        public Noul(double d, Double d2) {
            this.noul = d;
            this.confidence = d2;
        }

        public /* synthetic */ Noul(double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(d, (i & 2) != 0 ? null : d2);
        }

        public final double getNoul() {
            return this.noul;
        }

        @Override // com.wangzan101.mika.core.model.decision.DecisionAnswer
        public Double getConfidence() {
            return this.confidence;
        }
    }

    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ:\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Choice;", "Lcom/wangzan101/mika/core/model/decision/DecisionAnswer;", "choice", "", "probabilities", "", "", "confidence", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;)V", "getChoice", "()Ljava/lang/String;", "getProbabilities", "()Ljava/util/Map;", "getConfidence", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;)Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Choice;", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Choice implements DecisionAnswer {
        private final String choice;
        private final Double confidence;
        private final Map<String, Double> probabilities;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Choice copy$default(Choice choice, String str, Map map, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = choice.choice;
            }
            if ((i & 2) != 0) {
                map = choice.probabilities;
            }
            if ((i & 4) != 0) {
                d = choice.confidence;
            }
            return choice.copy(str, map, d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getChoice() {
            return this.choice;
        }

        public final Map<String, Double> component2() {
            return this.probabilities;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getConfidence() {
            return this.confidence;
        }

        public final Choice copy(String choice, Map<String, Double> probabilities, Double confidence) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            Intrinsics.checkNotNullParameter(probabilities, "probabilities");
            return new Choice(choice, probabilities, confidence);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Choice)) {
                return false;
            }
            Choice choice = (Choice) other;
            return Intrinsics.areEqual(this.choice, choice.choice) && Intrinsics.areEqual(this.probabilities, choice.probabilities) && Intrinsics.areEqual((Object) this.confidence, (Object) choice.confidence);
        }

        public int hashCode() {
            int iHashCode = ((this.choice.hashCode() * 31) + this.probabilities.hashCode()) * 31;
            Double d = this.confidence;
            return iHashCode + (d == null ? 0 : d.hashCode());
        }

        public String toString() {
            return "Choice(choice=" + this.choice + ", probabilities=" + this.probabilities + ", confidence=" + this.confidence + ")";
        }

        public Choice(String choice, Map<String, Double> probabilities, Double d) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            Intrinsics.checkNotNullParameter(probabilities, "probabilities");
            this.choice = choice;
            this.probabilities = probabilities;
            this.confidence = d;
        }

        public /* synthetic */ Choice(String str, Map map, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map, (i & 4) != 0 ? null : d);
        }

        public final String getChoice() {
            return this.choice;
        }

        public final Map<String, Double> getProbabilities() {
            return this.probabilities;
        }

        @Override // com.wangzan101.mika.core.model.decision.DecisionAnswer
        public Double getConfidence() {
            return this.confidence;
        }
    }

    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ:\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Score;", "Lcom/wangzan101/mika/core/model/decision/DecisionAnswer;", "score", "", "probabilities", "", "", "confidence", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;)V", "getScore", "()Ljava/lang/String;", "getProbabilities", "()Ljava/util/Map;", "getConfidence", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;)Lcom/wangzan101/mika/core/model/decision/DecisionAnswer$Score;", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Score implements DecisionAnswer {
        private final Double confidence;
        private final Map<String, Double> probabilities;
        private final String score;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Score copy$default(Score score, String str, Map map, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = score.score;
            }
            if ((i & 2) != 0) {
                map = score.probabilities;
            }
            if ((i & 4) != 0) {
                d = score.confidence;
            }
            return score.copy(str, map, d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScore() {
            return this.score;
        }

        public final Map<String, Double> component2() {
            return this.probabilities;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getConfidence() {
            return this.confidence;
        }

        public final Score copy(String score, Map<String, Double> probabilities, Double confidence) {
            Intrinsics.checkNotNullParameter(score, "score");
            Intrinsics.checkNotNullParameter(probabilities, "probabilities");
            return new Score(score, probabilities, confidence);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Score)) {
                return false;
            }
            Score score = (Score) other;
            return Intrinsics.areEqual(this.score, score.score) && Intrinsics.areEqual(this.probabilities, score.probabilities) && Intrinsics.areEqual((Object) this.confidence, (Object) score.confidence);
        }

        public int hashCode() {
            int iHashCode = ((this.score.hashCode() * 31) + this.probabilities.hashCode()) * 31;
            Double d = this.confidence;
            return iHashCode + (d == null ? 0 : d.hashCode());
        }

        public String toString() {
            return "Score(score=" + this.score + ", probabilities=" + this.probabilities + ", confidence=" + this.confidence + ")";
        }

        public Score(String score, Map<String, Double> probabilities, Double d) {
            Intrinsics.checkNotNullParameter(score, "score");
            Intrinsics.checkNotNullParameter(probabilities, "probabilities");
            this.score = score;
            this.probabilities = probabilities;
            this.confidence = d;
        }

        public /* synthetic */ Score(String str, Map map, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, map, (i & 4) != 0 ? null : d);
        }

        public final String getScore() {
            return this.score;
        }

        public final Map<String, Double> getProbabilities() {
            return this.probabilities;
        }

        @Override // com.wangzan101.mika.core.model.decision.DecisionAnswer
        public Double getConfidence() {
            return this.confidence;
        }
    }
}
