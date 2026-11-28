package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.model.ModelError;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: DoubaoSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/voice/DoubaoTransport;", "", "client", "Lokhttp3/OkHttpClient;", "endpoint", "", "<init>", "(Lokhttp3/OkHttpClient;Ljava/lang/String;)V", "connect", "Lcom/wangzan101/mika/voice/DoubaoSocket;", "credentials", "Lcom/wangzan101/mika/voice/DoubaoCredentials;", "resource", "(Lcom/wangzan101/mika/voice/DoubaoCredentials;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubaoTransport {
    private final OkHttpClient client;
    private final String endpoint;
    public static final int $stable = 8;
    private static final OkHttpClient http = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS).readTimeout(0, TimeUnit.MILLISECONDS).followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).build();

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.DoubaoTransport$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: DoubaoSpeech.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoTransport", f = "DoubaoSpeech.kt", i = {0, 0}, l = {72}, m = "connect", n = {"messages", "socket"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoubaoTransport.this.connect(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DoubaoTransport() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public DoubaoTransport(OkHttpClient client, String endpoint) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.client = client;
        this.endpoint = endpoint;
    }

    public /* synthetic */ DoubaoTransport(OkHttpClient okHttpClient, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? http : okHttpClient, (i & 2) != 0 ? DoubaoProtocol.ENDPOINT : str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object connect(DoubaoCredentials doubaoCredentials, String str, Continuation<? super DoubaoSocket> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        WebSocket webSocketNewWebSocket;
        Channel channel;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            webSocketNewWebSocket = (WebSocket) anonymousClass1.L$1;
            channel = (Channel) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return new DoubaoSocket(channel, webSocketNewWebSocket) { // from class: com.wangzan101.mika.voice.DoubaoTransport.connect.2
                    final /* synthetic */ Channel<byte[]> $messages;
                    final /* synthetic */ WebSocket $socket;
                    private final Channel<byte[]> incoming;

                    {
                        this.$messages = channel;
                        this.$socket = webSocketNewWebSocket;
                        this.incoming = channel;
                    }

                    @Override // com.wangzan101.mika.voice.DoubaoSocket
                    public Channel<byte[]> getIncoming() {
                        return this.incoming;
                    }

                    @Override // com.wangzan101.mika.voice.DoubaoSocket
                    public void send(byte[] packet) throws IOException {
                        Intrinsics.checkNotNullParameter(packet, "packet");
                        if (this.$socket.queueSize() > 262144 || !this.$socket.send(ByteString.Companion.of$default(ByteString.INSTANCE, packet, 0, 0, 3, null))) {
                            throw new IOException("ASR send failed");
                        }
                    }

                    @Override // com.wangzan101.mika.voice.DoubaoSocket
                    public void close() {
                        this.$socket.cancel();
                        ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) this.$messages, (CancellationException) null, 1, (Object) null);
                    }
                };
            } catch (Throwable th) {
                th = th;
                webSocketNewWebSocket.cancel();
                ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) channel, (CancellationException) null, 1, (Object) null);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        if (!doubaoCredentials.getValid() || !DoubaoProtocol.INSTANCE.getResources().contains(str)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        final Channel channelChannel$default = ChannelKt.Channel$default(32, null, null, 6, null);
        Request.Builder builderHeader = new Request.Builder().url(this.endpoint).header("X-Api-Resource-Id", str);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builderHeader2 = builderHeader.header("X-Api-Request-Id", string);
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Request.Builder builderHeader3 = builderHeader2.header("X-Api-Connect-Id", string2);
        if (StringsKt.isBlank(doubaoCredentials.getApiKey())) {
            builderHeader3.header("X-Api-App-Key", doubaoCredentials.getAppId());
            builderHeader3.header("X-Api-Access-Key", doubaoCredentials.getAccessKey());
        } else {
            builderHeader3.header("X-Api-Key", doubaoCredentials.getApiKey());
        }
        webSocketNewWebSocket = this.client.newWebSocket(builderHeader3.build(), new WebSocketListener() { // from class: com.wangzan101.mika.voice.DoubaoTransport$connect$socket$1
            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                completableDeferredCompletableDeferred$default.complete(Unit.INSTANCE);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                if (bytes.size() > 1048576 || ChannelResult.m11276isFailureimpl(channelChannel$default.mo11252trySendJP2dKIU(bytes.toByteArray()))) {
                    channelChannel$default.close(new IOException("ASR response buffer exceeded"));
                    webSocket.cancel();
                }
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                channelChannel$default.close(new IOException("Expected binary ASR response"));
                webSocket.cancel();
            }

            @Override // okhttp3.WebSocketListener
            public void onClosing(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
                webSocket.close(code, null);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                ModelError.Network rateLimited;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t, "t");
                Integer numValueOf = response != null ? Integer.valueOf(response.code()) : null;
                if ((numValueOf != null && numValueOf.intValue() == 401) || (numValueOf != null && numValueOf.intValue() == 403)) {
                    rateLimited = new ModelError.Auth();
                } else {
                    rateLimited = (numValueOf != null && numValueOf.intValue() == 429) ? new ModelError.RateLimited(null) : new ModelError.Network(null, 1, null);
                }
                if (response != null) {
                    response.close();
                }
                Throwable th2 = rateLimited;
                completableDeferredCompletableDeferred$default.completeExceptionally(th2);
                channelChannel$default.close(th2);
            }
        });
        try {
            anonymousClass1.L$0 = channelChannel$default;
            anonymousClass1.L$1 = webSocketNewWebSocket;
            anonymousClass1.label = 1;
            if (completableDeferredCompletableDeferred$default.await(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            channel = channelChannel$default;
            return new DoubaoSocket(channel, webSocketNewWebSocket) { // from class: com.wangzan101.mika.voice.DoubaoTransport.connect.2
                final /* synthetic */ Channel<byte[]> $messages;
                final /* synthetic */ WebSocket $socket;
                private final Channel<byte[]> incoming;

                {
                    this.$messages = channel;
                    this.$socket = webSocketNewWebSocket;
                    this.incoming = channel;
                }

                @Override // com.wangzan101.mika.voice.DoubaoSocket
                public Channel<byte[]> getIncoming() {
                    return this.incoming;
                }

                @Override // com.wangzan101.mika.voice.DoubaoSocket
                public void send(byte[] packet) throws IOException {
                    Intrinsics.checkNotNullParameter(packet, "packet");
                    if (this.$socket.queueSize() > 262144 || !this.$socket.send(ByteString.Companion.of$default(ByteString.INSTANCE, packet, 0, 0, 3, null))) {
                        throw new IOException("ASR send failed");
                    }
                }

                @Override // com.wangzan101.mika.voice.DoubaoSocket
                public void close() {
                    this.$socket.cancel();
                    ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) this.$messages, (CancellationException) null, 1, (Object) null);
                }
            };
        } catch (Throwable th2) {
            th = th2;
            channel = channelChannel$default;
            webSocketNewWebSocket.cancel();
            ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) channel, (CancellationException) null, 1, (Object) null);
            throw th;
        }
    }
}
