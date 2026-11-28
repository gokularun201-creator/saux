package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.run.record.RunEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$LoopSession$progress$2 extends FunctionReferenceImpl implements Function1<RunEvent, Unit> {
    AgentLoop$LoopSession$progress$2(Object obj) {
        super(1, obj, AgentLoop.class, "emit", "emit$core(Lcom/wangzan101/mika/core/run/record/RunEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RunEvent runEvent) {
        invoke2(runEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(RunEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AgentLoop) this.receiver).emit$core(p0);
    }
}
