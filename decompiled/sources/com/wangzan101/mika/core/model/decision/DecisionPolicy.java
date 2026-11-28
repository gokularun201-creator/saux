package com.wangzan101.mika.core.model.decision;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: DecisionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionPolicy;", "", "<init>", "()V", "MIN_PROBABILITY", "", "MIN_APPLICABLE", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DecisionPolicy {
    public static final DecisionPolicy INSTANCE = new DecisionPolicy();
    public static final double MIN_APPLICABLE = 0.85d;
    public static final double MIN_PROBABILITY = 0.85d;

    private DecisionPolicy() {
    }
}
