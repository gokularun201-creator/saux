package com.wangzan101.mika.core.cap.mcp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$Companion", f = "StdioMcpClient.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {181, 226}, m = "connectUnsafe", n = {"serverId", "clientName", "clientVersion", "protocolVersion", "timeoutSec", "serverId", "process", "scope", "pending", "ids", "timeoutSec"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
final class StdioMcpEndpoint$Companion$connectUnsafe$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StdioMcpEndpoint.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StdioMcpEndpoint$Companion$connectUnsafe$1(StdioMcpEndpoint.Companion companion, Continuation<? super StdioMcpEndpoint$Companion$connectUnsafe$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.connectUnsafe(null, null, null, null, null, 0, null, null, null, this);
    }
}
