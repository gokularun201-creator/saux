package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$loop$executor$2$1 extends FunctionReferenceImpl implements Function3<Verb, JsonObject, ToolExecution, Unit> {
    AgentLoop$loop$executor$2$1(Object obj) {
        super(3, obj, TaskStages.class, "action", "action$core(Lcom/wangzan101/mika/core/tool/Verb;Lkotlinx/serialization/json/JsonObject;Lcom/wangzan101/mika/core/tool/ToolExecution;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Verb verb, JsonObject jsonObject, ToolExecution toolExecution) {
        invoke2(verb, jsonObject, toolExecution);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Verb verb, JsonObject p1, ToolExecution p2) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((TaskStages) this.receiver).action$core(verb, p1, p2);
    }
}
