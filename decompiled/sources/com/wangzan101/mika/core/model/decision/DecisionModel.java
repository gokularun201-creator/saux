package com.wangzan101.mika.core.model.decision;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: DecisionModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "", "choose", "Lcom/wangzan101/mika/core/model/decision/DecisionChoice;", "state", "Lkotlinx/serialization/json/JsonElement;", "instructions", "", "options", "", "applicability", "(Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DecisionModel {
    Object choose(JsonElement jsonElement, String str, Map<String, String> map, String str2, Continuation<? super DecisionChoice> continuation);
}
