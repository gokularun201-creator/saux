package com.wangzan101.mika.core.cap.mcp;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$Companion", f = "StdioMcpClient.kt", i = {}, l = {162}, m = "connect-LiYkppA", n = {}, s = {})
final class StdioMcpEndpoint$Companion$connect$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StdioMcpEndpoint.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StdioMcpEndpoint$Companion$connect$1(StdioMcpEndpoint.Companion companion, Continuation<? super StdioMcpEndpoint$Companion$connect$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7556connectLiYkppA = this.this$0.m7556connectLiYkppA(null, null, null, null, null, 0, null, null, null, this);
        return objM7556connectLiYkppA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7556connectLiYkppA : Result.m9748boximpl(objM7556connectLiYkppA);
    }
}
