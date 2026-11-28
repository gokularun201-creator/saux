package com.wangzan101.mika.voice;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.model.ModelError;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000bH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrTransport;", "", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "connect", "Lcom/wangzan101/mika/voice/LiveAsrSocket;", ImagesContract.URL, "", "headers", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveAsrTransport {
    private static final int MAX_MESSAGE = 1048576;
    private static final long MAX_QUEUE = 262144;
    private final OkHttpClient client;
    public static final int $stable = 8;
    private static final OkHttpClient http = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS).readTimeout(0, TimeUnit.MILLISECONDS).followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false).build();

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.LiveAsrTransport$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.LiveAsrTransport", f = "LiveAsr.kt", i = {0, 0}, l = {105}, m = "connect", n = {"messages", "socket"}, s = {"L$0", "L$1"})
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
            return LiveAsrTransport.this.connect(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveAsrTransport() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LiveAsrTransport(OkHttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    public /* synthetic */ LiveAsrTransport(OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? http : okHttpClient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object connect$default(LiveAsrTransport liveAsrTransport, String str, Map map, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return liveAsrTransport.connect(str, map, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object connect(String str, Map<String, String> map, Continuation<? super LiveAsrSocket> continuation) throws Throwable {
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
                return new LiveAsrSocket(channel, webSocketNewWebSocket) { // from class: com.wangzan101.mika.voice.LiveAsrTransport.connect.2
                    final /* synthetic */ Channel<String> $messages;
                    final /* synthetic */ WebSocket $socket;
                    private final Channel<String> incoming;

                    {
                        this.$messages = channel;
                        this.$socket = webSocketNewWebSocket;
                        this.incoming = channel;
                    }

                    @Override // com.wangzan101.mika.voice.LiveAsrSocket
                    public Channel<String> getIncoming() {
                        return this.incoming;
                    }

                    @Override // com.wangzan101.mika.voice.LiveAsrSocket
                    public void sendText(String text) throws IOException {
                        Intrinsics.checkNotNullParameter(text, "text");
                        if (!this.$socket.send(text)) {
                            throw new IOException("ASR send failed");
                        }
                    }

                    @Override // com.wangzan101.mika.voice.LiveAsrSocket
                    public void sendAudio(byte[] pcm) throws IOException {
                        Intrinsics.checkNotNullParameter(pcm, "pcm");
                        if (this.$socket.queueSize() > LiveAsrTransport.MAX_QUEUE || !this.$socket.send(ByteString.Companion.of$default(ByteString.INSTANCE, pcm, 0, 0, 3, null))) {
                            throw new IOException("ASR send failed");
                        }
                    }

                    @Override // com.wangzan101.mika.voice.LiveAsrSocket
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
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        final Channel channelChannel$default = ChannelKt.Channel$default(64, null, null, 6, null);
        Request.Builder builderUrl = new Request.Builder().url(str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderUrl.header(entry.getKey(), entry.getValue());
        }
        webSocketNewWebSocket = this.client.newWebSocket(builderUrl.build(), new WebSocketListener() { // from class: com.wangzan101.mika.voice.LiveAsrTransport$connect$socket$1
            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                completableDeferredCompletableDeferred$default.complete(Unit.INSTANCE);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                offer(webSocket, text);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                offer(webSocket, bytes.utf8());
            }

            private final void offer(WebSocket webSocket, String text) {
                if (text.length() > 1048576 || ChannelResult.m11276isFailureimpl(channelChannel$default.mo11252trySendJP2dKIU(text))) {
                    channelChannel$default.close(new IOException("ASR response buffer exceeded"));
                    webSocket.cancel();
                }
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
            return new LiveAsrSocket(channel, webSocketNewWebSocket) { // from class: com.wangzan101.mika.voice.LiveAsrTransport.connect.2
                final /* synthetic */ Channel<String> $messages;
                final /* synthetic */ WebSocket $socket;
                private final Channel<String> incoming;

                {
                    this.$messages = channel;
                    this.$socket = webSocketNewWebSocket;
                    this.incoming = channel;
                }

                @Override // com.wangzan101.mika.voice.LiveAsrSocket
                public Channel<String> getIncoming() {
                    return this.incoming;
                }

                @Override // com.wangzan101.mika.voice.LiveAsrSocket
                public void sendText(String text) throws IOException {
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (!this.$socket.send(text)) {
                        throw new IOException("ASR send failed");
                    }
                }

                @Override // com.wangzan101.mika.voice.LiveAsrSocket
                public void sendAudio(byte[] pcm) throws IOException {
                    Intrinsics.checkNotNullParameter(pcm, "pcm");
                    if (this.$socket.queueSize() > LiveAsrTransport.MAX_QUEUE || !this.$socket.send(ByteString.Companion.of$default(ByteString.INSTANCE, pcm, 0, 0, 3, null))) {
                        throw new IOException("ASR send failed");
                    }
                }

                @Override // com.wangzan101.mika.voice.LiveAsrSocket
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
