package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.Verb;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AgentLoopFinish.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoopFinishKt$finalTurn$3$1 extends FunctionReferenceImpl implements Function1<String, Verb> {
    AgentLoopFinishKt$finalTurn$3$1(Object obj) {
        super(1, obj, ToolDispatcher.class, "verb", "verb(Ljava/lang/String;)Lcom/wangzan101/mika/core/tool/Verb;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Verb invoke(String str) {
        return ((ToolDispatcher) this.receiver).verb(str);
    }
}
