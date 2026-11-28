package com.wangzan101.mika.core.cap.mcp;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "method", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$Companion$connectUnsafe$handshake$2", f = "StdioMcpClient.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
final class StdioMcpEndpoint$Companion$connectUnsafe$handshake$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    final /* synthetic */ McpStdioProcess $process;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StdioMcpEndpoint$Companion$connectUnsafe$handshake$2(McpStdioProcess mcpStdioProcess, Continuation<? super StdioMcpEndpoint$Companion$connectUnsafe$handshake$2> continuation) {
        super(2, continuation);
        this.$process = mcpStdioProcess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StdioMcpEndpoint$Companion$connectUnsafe$handshake$2 stdioMcpEndpoint$Companion$connectUnsafe$handshake$2 = new StdioMcpEndpoint$Companion$connectUnsafe$handshake$2(this.$process, continuation);
        stdioMcpEndpoint$Companion$connectUnsafe$handshake$2.L$0 = obj;
        return stdioMcpEndpoint$Companion$connectUnsafe$handshake$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((StdioMcpEndpoint$Companion$connectUnsafe$handshake$2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            if (StdioMcpEndpoint.Companion.connectUnsafe$notify(this.$process, str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
