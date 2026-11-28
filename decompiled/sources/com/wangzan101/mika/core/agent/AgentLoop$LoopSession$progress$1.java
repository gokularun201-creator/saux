package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$LoopSession$progress$1 extends FunctionReferenceImpl implements Function0<Long> {
    AgentLoop$LoopSession$progress$1(Object obj) {
        super(0, obj, AgentLoop.class, MainScreenWatch.KEY_NOW, "now$core()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(((AgentLoop) this.receiver).now$core());
    }
}
