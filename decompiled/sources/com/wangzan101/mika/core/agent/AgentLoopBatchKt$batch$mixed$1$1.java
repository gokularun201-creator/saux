package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.tool.ToolDispatcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoopBatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoopBatchKt$batch$mixed$1$1 extends FunctionReferenceImpl implements Function1<String, String> {
    AgentLoopBatchKt$batch$mixed$1$1(Object obj) {
        super(1, obj, ToolDispatcher.class, "surfaceOf", "surfaceOf(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ToolDispatcher) this.receiver).surfaceOf(p0);
    }
}
