package com.wangzan101.mika.core.cap.mcp;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "method", "", "params"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$Companion$connectUnsafe$handshake$1", f = "StdioMcpClient.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
final class StdioMcpEndpoint$Companion$connectUnsafe$handshake$1 extends SuspendLambda implements Function3<String, JsonObject, Continuation<? super JsonObject>, Object> {
    final /* synthetic */ AtomicLong $ids;
    final /* synthetic */ ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> $pending;
    final /* synthetic */ McpStdioProcess $process;
    final /* synthetic */ int $timeoutSec;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StdioMcpEndpoint$Companion$connectUnsafe$handshake$1(AtomicLong atomicLong, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, int i, McpStdioProcess mcpStdioProcess, Continuation<? super StdioMcpEndpoint$Companion$connectUnsafe$handshake$1> continuation) {
        super(3, continuation);
        this.$ids = atomicLong;
        this.$pending = concurrentHashMap;
        this.$timeoutSec = i;
        this.$process = mcpStdioProcess;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        StdioMcpEndpoint$Companion$connectUnsafe$handshake$1 stdioMcpEndpoint$Companion$connectUnsafe$handshake$1 = new StdioMcpEndpoint$Companion$connectUnsafe$handshake$1(this.$ids, this.$pending, this.$timeoutSec, this.$process, continuation);
        stdioMcpEndpoint$Companion$connectUnsafe$handshake$1.L$0 = str;
        stdioMcpEndpoint$Companion$connectUnsafe$handshake$1.L$1 = jsonObject;
        return stdioMcpEndpoint$Companion$connectUnsafe$handshake$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            JsonObject jsonObject = (JsonObject) this.L$1;
            this.L$0 = null;
            this.label = 1;
            obj = StdioMcpEndpoint.Companion.connectUnsafe$request(this.$ids, this.$pending, this.$timeoutSec, this.$process, str, jsonObject, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
