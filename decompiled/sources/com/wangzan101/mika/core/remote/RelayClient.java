package com.wangzan101.mika.core.remote;

import androidx.core.view.PointerIconCompat;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.cap.phone.setup.PairingChannel;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.mcp.McpRpc;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Base64;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RelayClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0002()B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012$\b\u0002\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010#\u001a\u00020\u0010J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0018\u00010\u001eR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/remote/RelayClient;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "handle", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/remote/HttpRequest;", "Lcom/wangzan101/mika/core/remote/HttpResponse;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "allowLoopbackHttp", "", "reconnectDelay", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lokhttp3/OkHttpClient;ZLkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/remote/RelayState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "running", "Lkotlinx/coroutines/Job;", "current", "Lcom/wangzan101/mika/core/remote/RelayClient$Session;", "identity", "", "networkChanges", "Lkotlinx/coroutines/channels/Channel;", "networkChanged", RootControl.KEY_START, PairingChannel.LEGACY, "Lcom/wangzan101/mika/core/remote/RelayPairing;", "stop", "Session", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelayClient {
    public static final int MAX_BODY = 1048576;
    private static final int MAX_FRAME = 2097152;
    public static final String PROTOCOL = "mika-relay.v2";
    private final boolean allowLoopbackHttp;
    private Session current;
    private final Function1<HttpRequest, HttpResponse> handle;
    private final OkHttpClient http;
    private String identity;
    private final MutableStateFlow<RelayState> mutable;
    private final Channel<Unit> networkChanges;
    private final Function2<Long, Continuation<? super Unit>, Object> reconnectDelay;
    private Job running;
    private final CoroutineScope scope;
    private final StateFlow<RelayState> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.remote.RelayClient$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RelayClient.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Set<String> REQUEST_HEADERS = SetsKt.setOf((Object[]) new String[]{"authorization", "origin", "x-mika-client", "content-type", "accept", "mcp-protocol-version", "mcp-method", "mcp-name", "mcp-session-id", "last-event-id"});
    private static final Set<String> RESPONSE_HEADERS = SetsKt.setOf((Object[]) new String[]{"content-type", "allow", "retry-after", "www-authenticate", "mcp-protocol-version"});
    private static final Regex CLIENT = new Regex("[0-9A-Fa-f.:/]{0,64}");

    /* JADX WARN: Multi-variable type inference failed */
    public RelayClient(CoroutineScope scope, Function1<? super HttpRequest, HttpResponse> handle, OkHttpClient http, boolean z, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> reconnectDelay) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(handle, "handle");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(reconnectDelay, "reconnectDelay");
        this.scope = scope;
        this.handle = handle;
        this.http = http;
        this.allowLoopbackHttp = z;
        this.reconnectDelay = reconnectDelay;
        MutableStateFlow<RelayState> MutableStateFlow = StateFlowKt.MutableStateFlow(RelayState.Off);
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.networkChanges = ChannelKt.Channel$default(-1, null, null, 6, null);
    }

    public /* synthetic */ RelayClient(CoroutineScope coroutineScope, Function1 function1, OkHttpClient okHttpClient, boolean z, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, function1, (i & 4) != 0 ? RelayGateway.INSTANCE.http().newBuilder().callTimeout(0L, TimeUnit.SECONDS).pingInterval(25L, TimeUnit.SECONDS).build() : okHttpClient, (i & 8) != 0 ? false : z, (i & 16) != 0 ? new AnonymousClass1(null) : anonymousClass1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.remote.RelayClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: RelayClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.remote.RelayClient$1", f = "RelayClient.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.J$0 = ((Number) obj).longValue();
            return anonymousClass1;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.J$0, this) == coroutine_suspended) {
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

    public final StateFlow<RelayState> getState() {
        return this.state;
    }

    public final synchronized void networkChanged() {
        if (this.identity == null) {
            return;
        }
        Session session = this.current;
        if (session != null) {
            session.dispose();
        }
        this.networkChanges.mo11252trySendJP2dKIU(Unit.INSTANCE);
    }

    public final synchronized void start(RelayPairing pairing) {
        Intrinsics.checkNotNullParameter(pairing, "pairing");
        String str = pairing.getGateway() + StringUtils.LF + pairing.getDeviceToken();
        Job job = this.running;
        if (job != null && job.isActive() && Intrinsics.areEqual(this.identity, str)) {
            return;
        }
        stop();
        HttpUrl httpUrlBuild = RelayGateway.INSTANCE.parse(pairing.getGateway(), this.allowLoopbackHttp).newBuilder().encodedPath("/device").build();
        this.identity = str;
        this.running = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C14181(new Request.Builder().url(httpUrlBuild).header("Authorization", "Bearer " + pairing.getDeviceToken()).header("Sec-WebSocket-Protocol", PROTOCOL).build(), str, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.remote.RelayClient$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RelayClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.remote.RelayClient$start$1", f = "RelayClient.kt", i = {0, 0, 0, 1, 1}, l = {71, 79}, m = "invokeSuspend", n = {"$this$launch", "attempts", "session", "$this$launch", "attempts"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C14181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        final /* synthetic */ Request $request;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14181(Request request, String str, Continuation<? super C14181> continuation) {
            super(2, continuation);
            this.$request = request;
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14181 c14181 = RelayClient.this.new C14181(this.$request, this.$key, continuation);
            c14181.L$0 = obj;
            return c14181;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0058 A[Catch: all -> 0x0112, TRY_LEAVE, TryCatch #0 {, blocks: (B:17:0x004e, B:19:0x0058, B:22:0x005c), top: B:67:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:22:0x005c A[Catch: all -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:17:0x004e, B:19:0x0058, B:22:0x005c), top: B:67:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:27:0x0092 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x0093  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b1 A[Catch: all -> 0x0109, TRY_LEAVE, TryCatch #2 {, blocks: (B:32:0x00a7, B:34:0x00b1, B:38:0x00b6, B:40:0x00c3, B:44:0x00cd, B:42:0x00c8, B:43:0x00cb), top: B:71:0x00a7 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[Catch: all -> 0x0109, TryCatch #2 {, blocks: (B:32:0x00a7, B:34:0x00b1, B:38:0x00b6, B:40:0x00c3, B:44:0x00cd, B:42:0x00c8, B:43:0x00cb), top: B:71:0x00a7 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00c6 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x00c8 A[Catch: all -> 0x0109, TryCatch #2 {, blocks: (B:32:0x00a7, B:34:0x00b1, B:38:0x00b6, B:40:0x00c3, B:44:0x00cd, B:42:0x00c8, B:43:0x00cb), top: B:71:0x00a7 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00cb A[Catch: all -> 0x0109, TryCatch #2 {, blocks: (B:32:0x00a7, B:34:0x00b1, B:38:0x00b6, B:40:0x00c3, B:44:0x00cd, B:42:0x00c8, B:43:0x00cb), top: B:71:0x00a7 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:51:0x00de  */
        /* JADX WARN: Code duplicated, block: B:52:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:55:0x0104 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:0x0105  */
        /* JADX WARN: Code duplicated, block: B:67:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:71:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0105 -> B:15:0x0042). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 277
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.remote.RelayClient.C14181.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.remote.RelayClient$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: RelayClient.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.remote.RelayClient$start$1$3", f = "RelayClient.kt", i = {0}, l = {191}, m = "invokeSuspend", n = {"waiting"}, s = {"L$0"})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $attempts;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RelayClient this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(RelayClient relayClient, Ref.IntRef intRef, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = relayClient;
                this.$attempts = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$attempts, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th;
                Deferred deferred;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    deferred = (Deferred) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new RelayClient$start$1$3$waiting$1(this.this$0, this.$attempts, null), 3, null);
                try {
                    RelayClient relayClient = this.this$0;
                    SelectImplementation selectImplementation = new SelectImplementation(getContext());
                    SelectImplementation selectImplementation2 = selectImplementation;
                    selectImplementation2.invoke(deferredAsync$default.getOnAwait(), new RelayClient$start$1$3$1$1(null));
                    selectImplementation2.invoke((SelectClause1) relayClient.networkChanges.getOnReceive(), (Function2) new RelayClient$start$1$3$1$2(null));
                    this.L$0 = deferredAsync$default;
                    this.label = 1;
                    if (selectImplementation.doSelect(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deferred = deferredAsync$default;
                    Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    deferred = deferredAsync$default;
                    Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
                    throw th;
                }
            }
        }
    }

    public final synchronized void stop() {
        this.identity = null;
        Job job = this.running;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.running = null;
        Session session = this.current;
        if (session != null) {
            session.dispose();
        }
        this.current = null;
        this.mutable.setValue(RelayState.Off);
        do {
        } while (ChannelResult.m11277isSuccessimpl(this.networkChanges.mo11260tryReceivePtdJZtk()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RelayClient.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020(H\u0016J\u0018\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u001eH\u0016J\u0018\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020,H\u0016J \u0010-\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001eH\u0016J \u00101\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001eH\u0016J\"\u00102\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000f2\u0006\u00103\u001a\u0002042\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0010\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u000fH\u0002J \u00107\u001a\u00020%2\u0006\u00106\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u001e2\u0006\u0010'\u001a\u000209H\u0002J\u0006\u0010:\u001a\u00020%R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dj\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f` X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\"j\b\u0012\u0004\u0012\u00020\u001e`#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/wangzan101/mika/core/remote/RelayClient$Session;", "Lokhttp3/WebSocketListener;", "parent", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/wangzan101/mika/core/remote/RelayClient;Lkotlinx/coroutines/CoroutineScope;)V", "finished", "Lkotlinx/coroutines/CompletableDeferred;", "", "getFinished", "()Lkotlinx/coroutines/CompletableDeferred;", "workers", "getWorkers", "()Lkotlinx/coroutines/CoroutineScope;", "socket", "Lokhttp3/WebSocket;", "getSocket", "()Lokhttp3/WebSocket;", "setSocket", "(Lokhttp3/WebSocket;)V", "opened", "getOpened", "()Z", "setOpened", "(Z)V", "incompatible", "getIncompatible", "setIncompatible", "jobs", "Ljava/util/LinkedHashMap;", "", "Lkotlinx/coroutines/Job;", "Lkotlin/collections/LinkedHashMap;", "seen", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "onOpen", "", "webSocket", "response", "Lokhttp3/Response;", "onMessage", "text", "bytes", "Lokio/ByteString;", "onClosing", "code", "", HelperHandoff.KEY_REASON, "onClosed", "onFailure", "t", "", "reject", "ws", TaskService.KEY_REPLY, "id", "Lcom/wangzan101/mika/core/remote/HttpResponse;", "dispose", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    final class Session extends WebSocketListener {
        private final CompletableDeferred<Boolean> finished;
        private volatile boolean incompatible;
        private final LinkedHashMap<String, Job> jobs;
        private volatile boolean opened;
        private final HashSet<String> seen;
        private WebSocket socket;
        final /* synthetic */ RelayClient this$0;
        private final CoroutineScope workers;

        public Session(RelayClient relayClient, CoroutineScope parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = relayClient;
            this.finished = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            this.workers = CoroutineScopeKt.CoroutineScope(parent.getCoroutineContext().plus(SupervisorKt.SupervisorJob((Job) parent.getCoroutineContext().get(Job.INSTANCE))));
            this.jobs = new LinkedHashMap<>();
            this.seen = new HashSet<>();
        }

        public final CompletableDeferred<Boolean> getFinished() {
            return this.finished;
        }

        public final CoroutineScope getWorkers() {
            return this.workers;
        }

        public final WebSocket getSocket() {
            return this.socket;
        }

        public final void setSocket(WebSocket webSocket) {
            this.socket = webSocket;
        }

        public final boolean getOpened() {
            return this.opened;
        }

        public final void setOpened(boolean z) {
            this.opened = z;
        }

        public final boolean getIncompatible() {
            return this.incompatible;
        }

        public final void setIncompatible(boolean z) {
            this.incompatible = z;
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(response, "response");
            if (!Intrinsics.areEqual(Response.header$default(response, "Sec-WebSocket-Protocol", null, 2, null), RelayClient.PROTOCOL)) {
                this.incompatible = true;
                webSocket.cancel();
                this.finished.complete(true);
                return;
            }
            RelayClient relayClient = this.this$0;
            synchronized (relayClient) {
                if (relayClient.current != this) {
                    webSocket.cancel();
                    return;
                }
                this.opened = true;
                relayClient.mutable.setValue(RelayState.Online);
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String text) {
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(text, "text");
            if (text.length() <= 2097152) {
                byte[] bytes = text.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (bytes.length <= 2097152) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Session session = this;
                        Json json = RelayClient.json;
                        json.getSerializersModule();
                        objM9749constructorimpl = Result.m9749constructorimpl((RelayFrame) json.decodeFromString(RelayFrame.INSTANCE.serializer(), text));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = null;
                    }
                    RelayFrame relayFrame = (RelayFrame) objM9749constructorimpl;
                    if (relayFrame == null || !new Regex("[A-Za-z0-9_-]{16,64}").matches(relayFrame.getId())) {
                        reject(webSocket);
                        return;
                    }
                    if (Intrinsics.areEqual(relayFrame.getType(), "cancel")) {
                        synchronized (this.jobs) {
                            Job job = this.jobs.get(relayFrame.getId());
                            if (job != null) {
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                        return;
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Session session2 = this;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(Base64.getDecoder().decode(relayFrame.getBody()));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    byte[] bArr = (byte[]) (Result.m9755isFailureimpl(objM9749constructorimpl2) ? null : objM9749constructorimpl2);
                    if (Intrinsics.areEqual(relayFrame.getType(), "request") && SetsKt.setOf((Object[]) new String[]{"GET", "POST", "DELETE"}).contains(relayFrame.getMethod()) && RelayClient.INSTANCE.relayPath(relayFrame.getPath()) && relayFrame.getStatus() == 0 && relayFrame.getQuery().length() <= 8192) {
                        String query = relayFrame.getQuery();
                        for (int i = 0; i < query.length(); i++) {
                            char cCharAt = query.charAt(i);
                            if (cCharAt != '#' && cCharAt != '\r' && cCharAt != '\n') {
                            }
                        }
                        if (RelayClient.CLIENT.matches(relayFrame.getClient()) && bArr != null && bArr.length <= 1048576 && RelayClient.INSTANCE.validHeaders(relayFrame.getHeaders())) {
                            LinkedHashMap<String, Job> linkedHashMap = this.jobs;
                            RelayClient relayClient = this.this$0;
                            synchronized (linkedHashMap) {
                                if (!this.seen.add(relayFrame.getId())) {
                                    reject(webSocket);
                                    return;
                                }
                                if (this.seen.size() > 4096) {
                                    webSocket.close(1001, "Reconnect");
                                    this.finished.complete(false);
                                    return;
                                } else {
                                    if (this.jobs.size() >= 8) {
                                        reply(webSocket, relayFrame.getId(), HttpResponse.Companion.json$default(HttpResponse.INSTANCE, 429, "{\"error\":\"device_busy\"}", null, 4, null));
                                        return;
                                    }
                                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.workers, null, CoroutineStart.LAZY, new RelayClient$Session$onMessage$3$job$1(relayFrame, bArr, this, webSocket, relayClient, null), 1, null);
                                    this.jobs.put(relayFrame.getId(), jobLaunch$default);
                                    jobLaunch$default.start();
                                    return;
                                }
                            }
                        }
                    }
                    reject(webSocket);
                    return;
                }
            }
            reject(webSocket);
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString bytes) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            reject(webSocket);
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int code, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            webSocket.close(code, null);
            this.finished.complete(Boolean.valueOf(code == 1008));
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int code, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.finished.complete(Boolean.valueOf(code == 1008));
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable t, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(t, "t");
            boolean z = true;
            this.incompatible = response != null && response.code() == 426;
            CompletableDeferred<Boolean> completableDeferred = this.finished;
            if (!this.incompatible) {
                if (!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Integer[]{401, 403}), response != null ? Integer.valueOf(response.code()) : null)) {
                    z = false;
                }
            }
            completableDeferred.complete(Boolean.valueOf(z));
        }

        private final void reject(WebSocket ws) {
            ws.close(PointerIconCompat.TYPE_TEXT, "Invalid relay message");
            this.finished.complete(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void reply(WebSocket ws, String id, HttpResponse response) {
            if (response.getBody().length > 1048576) {
                reply(ws, id, RemoteTaskApi.Companion.error$default(RemoteTaskApi.INSTANCE, 502, "response_too_large", "Response exceeds relay limit", null, 8, null));
                return;
            }
            Map<String, String> headers = response.getHeaders();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
            Iterator<T> it = headers.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String lowerCase = ((String) entry.getKey()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                linkedHashMap.put(lowerCase, entry.getValue());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (RelayClient.RESPONSE_HEADERS.contains((String) entry2.getKey())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            Json json = RelayClient.json;
            String strEncodeToString = Base64.getEncoder().encodeToString(response.getBody());
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            RelayFrame relayFrame = new RelayFrame("response", id, (String) null, (String) null, linkedHashMap3, strEncodeToString, response.getStatus(), (String) null, (String) null, 396, (DefaultConstructorMarker) null);
            json.getSerializersModule();
            if (ws.send(json.encodeToString(RelayFrame.INSTANCE.serializer(), relayFrame))) {
                return;
            }
            ws.cancel();
            this.finished.complete(false);
        }

        public final void dispose() {
            CoroutineScopeKt.cancel$default(this.workers, null, 1, null);
            WebSocket webSocket = this.socket;
            if (webSocket != null) {
                webSocket.cancel();
            }
            this.finished.complete(false);
        }
    }

    /* JADX INFO: compiled from: RelayClient.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u001c\u0010\u0013\u001a\u00020\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/remote/RelayClient$Companion;", "", "<init>", "()V", "PROTOCOL", "", "MAX_BODY", "", "MAX_FRAME", "json", "Lkotlinx/serialization/json/Json;", "REQUEST_HEADERS", "", "RESPONSE_HEADERS", "CLIENT", "Lkotlin/text/Regex;", "relayPath", "", "path", "validHeaders", "headers", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean relayPath(String path) {
            return Intrinsics.areEqual(path, McpRpc.PATH) || Intrinsics.areEqual(path, RemoteTaskApi.ROOT) || StringsKt.startsWith$default(path, "/api/v1/", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean validHeaders(Map<String, String> headers) {
            if (headers.size() > 16) {
                return false;
            }
            Iterator<T> it = headers.entrySet().iterator();
            int length = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                length += ((String) entry.getKey()).length() + ((String) entry.getValue()).length();
            }
            if (length > 8192) {
                return false;
            }
            if (!headers.isEmpty()) {
                for (Map.Entry<String, String> entry2 : headers.entrySet()) {
                    String key = entry2.getKey();
                    String value = entry2.getValue();
                    if (!RelayClient.REQUEST_HEADERS.contains(key)) {
                        return false;
                    }
                    String str = value;
                    if (StringsKt.contains$default((CharSequence) str, CharUtils.CR, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, '\n', false, 2, (Object) null)) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(false);
        return Unit.INSTANCE;
    }
}
