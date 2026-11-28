package com.wangzan101.mika.core.cap.mcp;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$Companion", f = "LegacySseMcpClient.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {153, 164, 207}, m = "connect-tZkwj4A", n = {"serverId", "headers", "clientName", "clientVersion", "protocolVersion", "$this$connect_tZkwj4A_u24lambda_u2411", "client", "parsed", "sseCall", "timeoutSec", "serverId", "headers", "clientName", "clientVersion", "protocolVersion", "client", "sseCall", "body", "scope", "pending", "reader", "timeoutSec", "serverId", "headers", "client", "sseCall", "body", "scope", "pending", "reader", "postUrl", "ids", "timeoutSec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0"})
final class LegacySseMcpEndpoint$Companion$connect$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LegacySseMcpEndpoint.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LegacySseMcpEndpoint$Companion$connect$1(LegacySseMcpEndpoint.Companion companion, Continuation<? super LegacySseMcpEndpoint$Companion$connect$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM7550connecttZkwj4A = this.this$0.m7550connecttZkwj4A(null, null, null, null, 0, null, null, null, this);
        return objM7550connecttZkwj4A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7550connecttZkwj4A : Result.m9748boximpl(objM7550connecttZkwj4A);
    }
}
