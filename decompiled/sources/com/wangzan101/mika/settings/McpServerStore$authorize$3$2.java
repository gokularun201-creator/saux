package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.cap.mcp.McpOAuthAttempt;
import com.wangzan101.mika.core.cap.mcp.McpOAuthRegistration;
import com.wangzan101.mika.core.cap.mcp.McpOAuthServer;
import com.wangzan101.mika.core.cap.mcp.McpOAuthTokens;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "params", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore$authorize$3$2", f = "McpServerStore.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
final class McpServerStore$authorize$3$2 extends SuspendLambda implements Function2<Map<String, ? extends String>, Continuation<? super String>, Object> {
    final /* synthetic */ McpOAuthAttempt $attempt;
    final /* synthetic */ McpServerConfig $config;
    final /* synthetic */ Ref.ObjectRef<Exception> $failure;
    final /* synthetic */ McpOAuthRegistration $registration;
    final /* synthetic */ McpOAuthServer $server;
    final /* synthetic */ Ref.ObjectRef<McpOAuthTokens> $tokens;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ McpServerStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    McpServerStore$authorize$3$2(McpServerStore mcpServerStore, McpOAuthAttempt mcpOAuthAttempt, Ref.ObjectRef<Exception> objectRef, Ref.ObjectRef<McpOAuthTokens> objectRef2, McpOAuthServer mcpOAuthServer, McpOAuthRegistration mcpOAuthRegistration, McpServerConfig mcpServerConfig, Continuation<? super McpServerStore$authorize$3$2> continuation) {
        super(2, continuation);
        this.this$0 = mcpServerStore;
        this.$attempt = mcpOAuthAttempt;
        this.$failure = objectRef;
        this.$tokens = objectRef2;
        this.$server = mcpOAuthServer;
        this.$registration = mcpOAuthRegistration;
        this.$config = mcpServerConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        McpServerStore$authorize$3$2 mcpServerStore$authorize$3$2 = new McpServerStore$authorize$3$2(this.this$0, this.$attempt, this.$failure, this.$tokens, this.$server, this.$registration, this.$config, continuation);
        mcpServerStore$authorize$3$2.L$0 = obj;
        return mcpServerStore$authorize$3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends String> map, Continuation<? super String> continuation) {
        return invoke2((Map<String, String>) map, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Map<String, String> map, Continuation<? super String> continuation) {
        return ((McpServerStore$authorize$3$2) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.wangzan101.mika.core.cap.mcp.McpOAuthException] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<McpOAuthTokens> objectRef;
        T t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Map<String, String> map = (Map) this.L$0;
                ?? callbackError = this.this$0.oauth.readCallbackError(map, this.$attempt);
                if (callbackError != 0) {
                    this.$failure.element = callbackError;
                    return this.this$0.oauthPage(false);
                }
                Ref.ObjectRef<McpOAuthTokens> objectRef2 = this.$tokens;
                this.L$0 = objectRef2;
                this.label = 1;
                Object objExchange = this.this$0.oauth.exchange(this.$server, this.$registration, this.this$0.oauth.readCode(map, this.$attempt), this.$attempt, this.$server.getResource(), this);
                if (objExchange == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
                t = objExchange;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t = obj;
            }
            objectRef.element = t;
            McpOAuthTokens mcpOAuthTokens = this.$tokens.element;
            if (mcpOAuthTokens != null) {
                this.this$0.setOAuthTokens(this.$config.getId(), mcpOAuthTokens);
            }
            return this.this$0.oauthPage(true);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.$failure.element = e2;
            return this.this$0.oauthPage(false);
        }
    }
}
