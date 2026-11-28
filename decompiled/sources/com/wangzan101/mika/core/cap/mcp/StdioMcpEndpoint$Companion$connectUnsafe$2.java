package com.wangzan101.mika.core.cap.mcp;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$Companion$connectUnsafe$2", f = "StdioMcpClient.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
final class StdioMcpEndpoint$Companion$connectUnsafe$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> $pending;
    final /* synthetic */ McpStdioProcess $process;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StdioMcpEndpoint$Companion$connectUnsafe$2(McpStdioProcess mcpStdioProcess, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, Continuation<? super StdioMcpEndpoint$Companion$connectUnsafe$2> continuation) {
        super(2, continuation);
        this.$process = mcpStdioProcess;
        this.$pending = concurrentHashMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StdioMcpEndpoint$Companion$connectUnsafe$2(this.$process, this.$pending, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StdioMcpEndpoint$Companion$connectUnsafe$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (StdioMcpEndpoint.INSTANCE.readMessages(this.$process.getStdout(), this.$pending, this) == coroutine_suspended) {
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
