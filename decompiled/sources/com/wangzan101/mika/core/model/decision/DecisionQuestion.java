package com.wangzan101.mika.core.model.decision;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GoogleDecisionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionQuestion;", "", "instructions", "", "getInstructions", "()Ljava/lang/String;", "Noul", "Choice", "Score", "Lcom/wangzan101/mika/core/model/decision/DecisionQuestion$Choice;", "Lcom/wangzan101/mika/core/model/decision/DecisionQuestion$Noul;", "Lcom/wangzan101/mika/core/model/decision/DecisionQuestion$Score;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DecisionQuestion {
    String getInstructions();

    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionQuestion$Noul;", "Lcom/wangzan101/mika/core/model/decision/DecisionQuestion;", "instructions", "", "<init>", "(Ljava/lang/String;)V", "getInstructions", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Noul implements DecisionQuestion {
        private final String instructions;

        public static /* synthetic */ Noul copy$default(Noul noul, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = noul.instructions;
            }
            return noul.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstructions() {
            return this.instructions;
        }

        public final Noul copy(String instructions) {
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            return new Noul(instructions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Noul) && Intrinsics.areEqual(this.instructions, ((Noul) other).instructions);
        }

        public int hashCode() {
            return this.instructions.hashCode();
        }

        public String toString() {
            return "Noul(instructions=" + this.instructions + ")";
        }

        public Noul(String instructions) {
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            this.instructions = instructions;
        }

        @Override // com.wangzan101.mika.core.model.decision.DecisionQuestion
        public String getInstructions() {
            return this.instructions;
        }
    }

    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionQuestion$Choice;", "Lcom/wangzan101/mika/core/model/decision/DecisionQuestion;", "instructions", "", "criteria", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getInstructions", "()Ljava/lang/String;", "getCriteria", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Choice implements DecisionQuestion {
        private final Map<String, String> criteria;
        private final String instructions;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Choice copy$default(Choice choice, String str, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = choice.instructions;
            }
            if ((i & 2) != 0) {
                map = choice.criteria;
            }
            return choice.copy(str, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstructions() {
            return this.instructions;
        }

        public final Map<String, String> component2() {
            return this.criteria;
        }

        public final Choice copy(String instructions, Map<String, String> criteria) {
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            return new Choice(instructions, criteria);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Choice)) {
                return false;
            }
            Choice choice = (Choice) other;
            return Intrinsics.areEqual(this.instructions, choice.instructions) && Intrinsics.areEqual(this.criteria, choice.criteria);
        }

        public int hashCode() {
            return (this.instructions.hashCode() * 31) + this.criteria.hashCode();
        }

        public String toString() {
            return "Choice(instructions=" + this.instructions + ", criteria=" + this.criteria + ")";
        }

        public Choice(String instructions, Map<String, String> criteria) {
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            Intrinsics.checkNotNullParameter(criteria, "criteria");
            this.instructions = instructions;
            this.criteria = criteria;
        }

        @Override // com.wangzan101.mika.core.model.decision.DecisionQuestion
        public String getInstructions() {
            return this.instructions;
        }

        public final Map<String, String> getCriteria() {
            return this.criteria;
        }
    }

    /* JADX INFO: compiled from: GoogleDecisionModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionQuestion$Score;", "Lcom/wangzan101/mika/core/model/decision/DecisionQuestion;", "instructions", "", "levels", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getInstructions", "()Ljava/lang/String;", "getLevels", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Score implements DecisionQuestion {
        private final String instructions;
        private final List<String> levels;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Score copy$default(Score score, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = score.instructions;
            }
            if ((i & 2) != 0) {
                list = score.levels;
            }
            return score.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstructions() {
            return this.instructions;
        }

        public final List<String> component2() {
            return this.levels;
        }

        public final Score copy(String instructions, List<String> levels) {
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            Intrinsics.checkNotNullParameter(levels, "levels");
            return new Score(instructions, levels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Score)) {
                return false;
            }
            Score score = (Score) other;
            return Intrinsics.areEqual(this.instructions, score.instructions) && Intrinsics.areEqual(this.levels, score.levels);
        }

        public int hashCode() {
            return (this.instructions.hashCode() * 31) + this.levels.hashCode();
        }

        public String toString() {
            return "Score(instructions=" + this.instructions + ", levels=" + this.levels + ")";
        }

        public Score(String instructions, List<String> levels) {
            Intrinsics.checkNotNullParameter(instructions, "instructions");
            Intrinsics.checkNotNullParameter(levels, "levels");
            this.instructions = instructions;
            this.levels = levels;
        }

        @Override // com.wangzan101.mika.core.model.decision.DecisionQuestion
        public String getInstructions() {
            return this.instructions;
        }

        public final List<String> getLevels() {
            return this.levels;
        }
    }
}
