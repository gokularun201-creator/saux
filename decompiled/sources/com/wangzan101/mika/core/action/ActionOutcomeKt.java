package com.wangzan101.mika.core.action;

import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ActionOutcome.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"execution", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "Lcom/wangzan101/mika/core/action/ActionOutcome;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActionOutcomeKt {
    public static final ToolExecution execution(ActionOutcome actionOutcome) {
        Intrinsics.checkNotNullParameter(actionOutcome, "<this>");
        if (actionOutcome instanceof ActionOutcome.Ran) {
            return ((ActionOutcome.Ran) actionOutcome).getExec();
        }
        if (actionOutcome instanceof ActionOutcome.Refused) {
            return new ToolExecution(((ActionOutcome.Refused) actionOutcome).getContent(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        if (!(actionOutcome instanceof ActionOutcome.Cancelled)) {
            throw new NoWhenBranchMatchedException();
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", RemoteStatus.CANCELLED);
        JsonElementBuildersKt.put(jsonObjectBuilder, "executed", (Boolean) false);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
