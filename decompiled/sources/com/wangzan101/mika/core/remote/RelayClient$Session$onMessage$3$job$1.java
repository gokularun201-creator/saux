package com.wangzan101.mika.core.remote;

import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.InterruptibleKt;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: RelayClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.remote.RelayClient$Session$onMessage$3$job$1", f = "RelayClient.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
final class RelayClient$Session$onMessage$3$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ byte[] $body;
    final /* synthetic */ RelayFrame $f;
    final /* synthetic */ WebSocket $webSocket;
    int label;
    final /* synthetic */ RelayClient.Session this$0;
    final /* synthetic */ RelayClient this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RelayClient$Session$onMessage$3$job$1(RelayFrame relayFrame, byte[] bArr, RelayClient.Session session, WebSocket webSocket, RelayClient relayClient, Continuation<? super RelayClient$Session$onMessage$3$job$1> continuation) {
        super(2, continuation);
        this.$f = relayFrame;
        this.$body = bArr;
        this.this$0 = session;
        this.$webSocket = webSocket;
        this.this$1 = relayClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RelayClient$Session$onMessage$3$job$1(this.$f, this.$body, this.this$0, this.$webSocket, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RelayClient$Session$onMessage$3$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashMap linkedHashMap;
        Object objRunInterruptible$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String method = this.$f.getMethod();
                    String path = this.$f.getPath();
                    Map<String, String> headers = this.$f.getHeaders();
                    byte[] bArr = this.$body;
                    InetAddress byAddress = InetAddress.getByAddress(new byte[]{0, 0, 0, 0});
                    Intrinsics.checkNotNullExpressionValue(byAddress, "getByAddress(...)");
                    final HttpRequest httpRequest = new HttpRequest(method, path, headers, bArr, byAddress, this.$f.getQuery(), "relay|" + this.$f.getClient(), null, 128, null);
                    final RelayClient relayClient = this.this$1;
                    this.label = 1;
                    objRunInterruptible$default = InterruptibleKt.runInterruptible$default(null, new Function0() { // from class: com.wangzan101.mika.core.remote.RelayClient$Session$onMessage$3$job$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RelayClient$Session$onMessage$3$job$1.invokeSuspend$lambda$0(relayClient, httpRequest);
                        }
                    }, this, 1, null);
                    if (objRunInterruptible$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objRunInterruptible$default = obj;
                }
                this.this$0.reply(this.$webSocket, this.$f.getId(), (HttpResponse) objRunInterruptible$default);
                linkedHashMap = this.this$0.jobs;
                RelayClient.Session session = this.this$0;
                RelayFrame relayFrame = this.$f;
                synchronized (linkedHashMap) {
                    return Unit.INSTANCE;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                this.this$0.reply(this.$webSocket, this.$f.getId(), HttpResponse.Companion.json$default(HttpResponse.INSTANCE, 500, "{\"error\":\"request_failed\"}", null, 4, null));
                linkedHashMap = this.this$0.jobs;
                RelayClient.Session session2 = this.this$0;
                RelayFrame relayFrame2 = this.$f;
                synchronized (linkedHashMap) {
                }
            }
        } catch (Throwable th) {
            LinkedHashMap linkedHashMap2 = this.this$0.jobs;
            RelayClient.Session session3 = this.this$0;
            RelayFrame relayFrame3 = this.$f;
            synchronized (linkedHashMap2) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpResponse invokeSuspend$lambda$0(RelayClient relayClient, HttpRequest httpRequest) {
        return (HttpResponse) relayClient.handle.invoke(httpRequest);
    }
}
