package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunPhoneStageKt$connectPhone$agentDisplay$2$create$2 extends FunctionReferenceImpl implements Function1<AgentDisplay, Unit> {
    public static final RunPhoneStageKt$connectPhone$agentDisplay$2$create$2 INSTANCE = new RunPhoneStageKt$connectPhone$agentDisplay$2$create$2();

    RunPhoneStageKt$connectPhone$agentDisplay$2$create$2() {
        super(1, AgentDisplay.class, "release", "release()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AgentDisplay agentDisplay) {
        invoke2(agentDisplay);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AgentDisplay p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.release();
    }
}
