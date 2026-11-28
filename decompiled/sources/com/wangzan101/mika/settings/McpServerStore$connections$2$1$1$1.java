package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.cap.mcp.McpConnection;
import com.wangzan101.mika.core.cap.mcp.McpResultStore;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore$connections$2$1$1$1", f = "McpServerStore.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {})
final class McpServerStore$connections$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ McpServerConfig $config;
    final /* synthetic */ ConcurrentHashMap<String, Result<McpConnection>> $done;
    final /* synthetic */ McpResultStore $resultStore;
    final /* synthetic */ String $workspace;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ McpServerStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    McpServerStore$connections$2$1$1$1(ConcurrentHashMap<String, Result<McpConnection>> concurrentHashMap, McpServerConfig mcpServerConfig, McpServerStore mcpServerStore, McpResultStore mcpResultStore, String str, Continuation<? super McpServerStore$connections$2$1$1$1> continuation) {
        super(2, continuation);
        this.$done = concurrentHashMap;
        this.$config = mcpServerConfig;
        this.this$0 = mcpServerStore;
        this.$resultStore = mcpResultStore;
        this.$workspace = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new McpServerStore$connections$2$1$1$1(this.$done, this.$config, this.this$0, this.$resultStore, this.$workspace, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((McpServerStore$connections$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object value;
        Map map;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConcurrentHashMap<String, Result<McpConnection>> concurrentHashMap = this.$done;
            String id = this.$config.getId();
            this.L$0 = concurrentHashMap;
            this.L$1 = id;
            this.label = 1;
            Object objM8332attemptBWLJW6A = this.this$0.m8332attemptBWLJW6A(this.$config, this.$resultStore, this.$workspace, this);
            if (objM8332attemptBWLJW6A == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = id;
            value = objM8332attemptBWLJW6A;
            map = concurrentHashMap;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$1;
            map = (Map) this.L$0;
            ResultKt.throwOnFailure(obj);
            value = ((Result) obj).getValue();
        }
        map.put(str, Result.m9748boximpl(value));
        return Unit.INSTANCE;
    }
}
