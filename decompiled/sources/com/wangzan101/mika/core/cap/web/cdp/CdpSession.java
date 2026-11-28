package com.wangzan101.mika.core.cap.web.cdp;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CdpSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 <2\u00020\u0001:\u0002;<B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u00020.2\n\b\u0002\u00102\u001a\u0004\u0018\u0001002\b\b\u0002\u00103\u001a\u000204H\u0086@¢\u0006\u0002\u00105J\b\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u000207H\u0002J\u0010\u00109\u001a\u0002072\u0006\u0010:\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020&0(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "Ljava/io/Closeable;", "ws", "Lcom/wangzan101/mika/core/cap/web/cdp/WebSocketConnection;", "eventBuffer", "", "<init>", "(Lcom/wangzan101/mika/core/cap/web/cdp/WebSocketConnection;I)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession$Pending;", "nextId", "Ljava/util/concurrent/atomic/AtomicInteger;", "closeError", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpConnectionClosedException;", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpEvent;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "inputScale", "", "getInputScale", "()D", "setInputScale", "(D)V", "pointer", "Lkotlin/Pair;", "getPointer", "()Lkotlin/Pair;", "setPointer", "(Lkotlin/Pair;)V", "_closed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", AppsAfterTask.KEY_CLOSED, "Lkotlinx/coroutines/flow/StateFlow;", "getClosed", "()Lkotlinx/coroutines/flow/StateFlow;", "reader", "Lkotlinx/coroutines/Job;", "send", "Lkotlinx/serialization/json/JsonObject;", "method", "", "params", "sessionId", "timeoutMs", "", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "readLoop", "shutdown", "error", "Pending", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdpSession implements Closeable {
    private static final long CLOSE_GRACE_MS = 1000;
    public static final int DEFAULT_EVENT_BUFFER = 1024;
    public static final long DEFAULT_TIMEOUT_MS = 30000;
    private final MutableStateFlow<Boolean> _closed;
    private final MutableSharedFlow<CdpEvent> _events;
    private volatile CdpConnectionClosedException closeError;
    private final StateFlow<Boolean> closed;
    private final SharedFlow<CdpEvent> events;
    private volatile double inputScale;
    private final AtomicInteger nextId;
    private final ConcurrentHashMap<Integer, Pending> pending;
    private volatile Pair<Double, Double> pointer;
    private final Job reader;
    private final CoroutineScope scope;
    private final WebSocketConnection ws;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final JsonObject EMPTY = new JsonObject(MapsKt.emptyMap());
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpSession$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CdpSession.json$lambda$12((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpSession$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpSession", f = "CdpSession.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {102, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "send", n = {"method", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "timeoutMs", "id", "method", "timeoutMs", "id"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "J$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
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
            return CdpSession.this.send(null, null, null, 0L, this);
        }
    }

    public CdpSession(WebSocketConnection ws, int i) {
        Intrinsics.checkNotNullParameter(ws, "ws");
        this.ws = ws;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.scope = CoroutineScope;
        this.pending = new ConcurrentHashMap<>();
        this.nextId = new AtomicInteger(1);
        MutableSharedFlow<CdpEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, i, BufferOverflow.DROP_OLDEST, 1, null);
        this._events = mutableSharedFlowMutableSharedFlow$default;
        this.events = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.inputScale = 1.0d;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._closed = MutableStateFlow;
        this.closed = FlowKt.asStateFlow(MutableStateFlow);
        this.reader = BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new CdpSession$reader$1(this, null), 3, null);
    }

    public /* synthetic */ CdpSession(WebSocketConnection webSocketConnection, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(webSocketConnection, (i2 & 2) != 0 ? 1024 : i);
    }

    /* JADX INFO: compiled from: CdpSession.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession$Pending;", "", "method", "", "result", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;Lkotlinx/coroutines/CompletableDeferred;)V", "getMethod", "()Ljava/lang/String;", "getResult", "()Lkotlinx/coroutines/CompletableDeferred;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Pending {
        private final String method;
        private final CompletableDeferred<JsonObject> result;

        public Pending(String method, CompletableDeferred<JsonObject> result) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(result, "result");
            this.method = method;
            this.result = result;
        }

        public final String getMethod() {
            return this.method;
        }

        public final CompletableDeferred<JsonObject> getResult() {
            return this.result;
        }
    }

    public final SharedFlow<CdpEvent> getEvents() {
        return this.events;
    }

    public final double getInputScale() {
        return this.inputScale;
    }

    public final void setInputScale(double d) {
        this.inputScale = d;
    }

    public final Pair<Double, Double> getPointer() {
        return this.pointer;
    }

    public final void setPointer(Pair<Double, Double> pair) {
        this.pointer = pair;
    }

    public final StateFlow<Boolean> getClosed() {
        return this.closed;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0130  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object send(String str, JsonObject jsonObject, String str2, long j, Continuation<? super JsonObject> continuation) {
        AnonymousClass1 anonymousClass1;
        long j2;
        Pending pending;
        String str3;
        String str4 = str;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithTimeoutOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                CdpConnectionClosedException cdpConnectionClosedException = this.closeError;
                String str5 = AppsAfterTask.KEY_CLOSED;
                if (cdpConnectionClosedException != null) {
                    String message = cdpConnectionClosedException.getMessage();
                    if (message != null) {
                        str5 = message;
                    }
                    throw new CdpConnectionClosedException(str5, cdpConnectionClosedException.getCause());
                }
                int andIncrement = this.nextId.getAndIncrement();
                Pending pending2 = new Pending(str4, CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
                this.pending.put(Boxing.boxInt(andIncrement), pending2);
                CdpConnectionClosedException cdpConnectionClosedException2 = this.closeError;
                if (cdpConnectionClosedException2 != null) {
                    this.pending.remove(Boxing.boxInt(andIncrement));
                    String message2 = cdpConnectionClosedException2.getMessage();
                    if (message2 != null) {
                        str5 = message2;
                    }
                    throw new CdpConnectionClosedException(str5, cdpConnectionClosedException2.getCause());
                }
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                jsonObjectBuilder.put("id", JsonElementKt.JsonPrimitive(Boxing.boxInt(andIncrement)));
                jsonObjectBuilder.put("method", JsonElementKt.JsonPrimitive(str));
                jsonObjectBuilder.put("params", jsonObject);
                if (str2 != null) {
                    jsonObjectBuilder.put("sessionId", JsonElementKt.JsonPrimitive(str2));
                }
                final String string = jsonObjectBuilder.build().toString();
                try {
                    Function0 function0 = new Function0() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpSession$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CdpSession.send$lambda$4(this.f$0);
                        }
                    };
                    Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpSession$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CdpSession.send$lambda$5(this.f$0, string, (Closeable) obj);
                        }
                    };
                    anonymousClass2.L$0 = str4;
                    anonymousClass2.L$1 = pending2;
                    anonymousClass2.J$0 = j;
                    anonymousClass2.I$0 = andIncrement;
                    anonymousClass2.label = 1;
                    if (CdpTransportKt.withStreamDeadline(j, str, function0, false, function1, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j2 = j;
                    i = andIncrement;
                    pending = pending2;
                    AnonymousClass6 anonymousClass6 = new AnonymousClass6(pending, null);
                    anonymousClass2.L$0 = str4;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.J$0 = j2;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, anonymousClass6, anonymousClass2);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str3 = str4;
                } catch (IOException e) {
                    e = e;
                    i = andIncrement;
                    this.pending.remove(Boxing.boxInt(i));
                    this.ws.abort();
                    throw new CdpConnectionClosedException("CDP connection lost while sending " + str4, e);
                }
            } else if (i == 1) {
                i = anonymousClass2.I$0;
                j2 = anonymousClass2.J$0;
                pending = (Pending) anonymousClass2.L$1;
                String str6 = (String) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    str4 = str6;
                    AnonymousClass6 anonymousClass7 = new AnonymousClass6(pending, null);
                    anonymousClass2.L$0 = str4;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.J$0 = j2;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, anonymousClass7, anonymousClass2);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str3 = str4;
                } catch (IOException e2) {
                    e = e2;
                    str4 = str6;
                    this.pending.remove(Boxing.boxInt(i));
                    this.ws.abort();
                    throw new CdpConnectionClosedException("CDP connection lost while sending " + str4, e);
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = anonymousClass2.I$0;
                j2 = anonymousClass2.J$0;
                str3 = (String) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
            JsonObject jsonObject2 = (JsonObject) objWithTimeoutOrNull;
            if (jsonObject2 == null) {
                throw new CdpTimeoutException(str3, j2);
            }
            this.pending.remove(Boxing.boxInt(i));
            return jsonObject2;
        } catch (Throwable th) {
            this.pending.remove(Boxing.boxInt(i));
            throw th;
        }
    }

    public static /* synthetic */ Object send$default(CdpSession cdpSession, String str, JsonObject jsonObject, String str2, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonObject = EMPTY;
        }
        JsonObject jsonObject2 = jsonObject;
        if ((i & 4) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            j = 30000;
        }
        return cdpSession.send(str, jsonObject2, str3, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Closeable send$lambda$4(final CdpSession cdpSession) {
        return new Closeable() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpSession$$ExternalSyntheticLambda2
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                CdpSession.send$lambda$4$lambda$3(this.f$0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void send$lambda$4$lambda$3(CdpSession cdpSession) {
        cdpSession.ws.abort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit send$lambda$5(CdpSession cdpSession, String str, Closeable it) throws WebSocketException {
        Intrinsics.checkNotNullParameter(it, "it");
        cdpSession.ws.sendText(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpSession$send$6, reason: invalid class name */
    /* JADX INFO: compiled from: CdpSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpSession$send$6", f = "CdpSession.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonObject>, Object> {
        final /* synthetic */ Pending $p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(Pending pending, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$p = pending;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonObject> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$p.getResult().await(this);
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closeError != null) {
            return;
        }
        shutdown(new CdpConnectionClosedException("CDP session closed", null, 2, null));
        try {
            Result.Companion companion = Result.INSTANCE;
            CdpSession cdpSession = this;
            WebSocketConnection.sendClose$default(this.ws, 0, null, 3, null);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpSession$close$2, reason: invalid class name */
    /* JADX INFO: compiled from: CdpSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpSession$close$2", f = "CdpSession.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CdpSession.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpSession$close$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CdpSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpSession$close$2$1", f = "CdpSession.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CdpSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CdpSession cdpSession, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = cdpSession;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.reader.join(this) == coroutine_suspended) {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TimeoutKt.withTimeoutOrNull(1000L, new AnonymousClass1(CdpSession.this, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CdpSession.this.ws.abort();
            CoroutineScopeKt.cancel$default(CdpSession.this.scope, null, 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readLoop() {
        String str;
        String message;
        String str2;
        Object objM9749constructorimpl;
        String contentOrNull;
        String string;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        Integer intOrNull;
        String contentOrNull2;
        String str3 = "";
        while (true) {
            str = null;
            try {
                String strReceive = this.ws.receive();
                if (strReceive == null) {
                    break;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    CdpSession cdpSession = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(JsonElementKt.getJsonObject(json.parseToJsonElement(strReceive)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject != null) {
                    Object obj = jsonObject.get((Object) "id");
                    JsonPrimitive jsonPrimitive3 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    Integer intOrNull2 = jsonPrimitive3 != null ? JsonElementKt.getIntOrNull(jsonPrimitive3) : null;
                    if (intOrNull2 != null) {
                        Pending pending = this.pending.get(intOrNull2);
                        if (pending != null) {
                            Object obj2 = jsonObject.get((Object) "error");
                            JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                            if (jsonObject2 != null) {
                                CompletableDeferred<JsonObject> result = pending.getResult();
                                JsonElement jsonElement = (JsonElement) jsonObject2.get((Object) "code");
                                int iIntValue = (jsonElement == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) ? 0 : intOrNull.intValue();
                                JsonElement jsonElement2 = (JsonElement) jsonObject2.get((Object) "message");
                                if (jsonElement2 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                                    contentOrNull = "";
                                }
                                String method = pending.getMethod();
                                JsonElement jsonElement3 = (JsonElement) jsonObject2.get((Object) McpCategory.DATA);
                                if (jsonElement3 != null) {
                                    JsonPrimitive jsonPrimitive4 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                                    if (jsonPrimitive4 == null || (string = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null) {
                                        string = jsonElement3.toString();
                                    }
                                } else {
                                    string = null;
                                }
                                result.completeExceptionally(new CdpException(iIntValue, contentOrNull, method, string));
                            } else {
                                CompletableDeferred<JsonObject> result2 = pending.getResult();
                                Object obj3 = jsonObject.get((Object) "result");
                                JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                                if (jsonObject3 == null) {
                                    jsonObject3 = EMPTY;
                                }
                                result2.complete(jsonObject3);
                            }
                        }
                    } else {
                        Object obj4 = jsonObject.get((Object) "method");
                        JsonPrimitive jsonPrimitive5 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                        if (jsonPrimitive5 != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive5)) != null) {
                            MutableSharedFlow<CdpEvent> mutableSharedFlow = this._events;
                            Object obj5 = jsonObject.get((Object) "params");
                            JsonObject jsonObject4 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
                            if (jsonObject4 == null) {
                                jsonObject4 = EMPTY;
                            }
                            Object obj6 = jsonObject.get((Object) "sessionId");
                            JsonPrimitive jsonPrimitive6 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                            mutableSharedFlow.tryEmit(new CdpEvent(contentOrNull2, jsonObject4, jsonPrimitive6 != null ? JsonElementKt.getContentOrNull(jsonPrimitive6) : null));
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        th = null;
        if (this.closeError == null) {
            if (this.ws.getCloseCode() != null) {
                Integer closeCode = this.ws.getCloseCode();
                String closeReason = this.ws.getCloseReason();
                str = closeReason.length() > 0 ? closeReason : null;
                if (str != null && (str2 = StringUtils.SPACE + str) != null) {
                    str3 = str2;
                }
                str = "CDP connection closed by peer (" + closeCode + str3 + ")";
            } else {
                if (th == null || (message = th.getMessage()) == null) {
                    message = "end of stream";
                }
                str = "CDP connection lost: " + message;
            }
        }
        if (str != null) {
            shutdown(new CdpConnectionClosedException(str, th));
        }
        this.ws.abort();
    }

    private final void shutdown(CdpConnectionClosedException error) {
        CompletableDeferred<JsonObject> result;
        synchronized (this) {
            if (this.closeError != null) {
                return;
            }
            this.closeError = error;
            this._closed.setValue(true);
            Unit unit = Unit.INSTANCE;
            Set<Integer> setKeySet = this.pending.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator it = CollectionsKt.toList(setKeySet).iterator();
            while (it.hasNext()) {
                Pending pendingRemove = this.pending.remove((Integer) it.next());
                if (pendingRemove != null && (result = pendingRemove.getResult()) != null) {
                    String message = error.getMessage();
                    if (message == null) {
                        message = AppsAfterTask.KEY_CLOSED;
                    }
                    result.completeExceptionally(new CdpConnectionClosedException(message, error.getCause()));
                }
            }
            this._closed.setValue(true);
        }
    }

    /* JADX INFO: compiled from: CdpSession.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT_MS", "", "DEFAULT_EVENT_BUFFER", "", "CLOSE_GRACE_MS", "EMPTY", "Lkotlinx/serialization/json/JsonObject;", "json", "Lkotlinx/serialization/json/Json;", "connect", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;", "endpoint", "", "path", "host", "maxMessageBytes", "eventBuffer", "handshakeTimeoutMs", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpTransport;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        public final Object connect(final CdpTransport cdpTransport, final String str, final String str2, final String str3, final int i, int i2, long j, Continuation<? super CdpSession> continuation) {
            CdpSession$Companion$connect$1 cdpSession$Companion$connect$1;
            int i3;
            if (continuation instanceof CdpSession$Companion$connect$1) {
                cdpSession$Companion$connect$1 = (CdpSession$Companion$connect$1) continuation;
                if ((cdpSession$Companion$connect$1.label & Integer.MIN_VALUE) != 0) {
                    cdpSession$Companion$connect$1.label -= Integer.MIN_VALUE;
                } else {
                    cdpSession$Companion$connect$1 = new CdpSession$Companion$connect$1(this, continuation);
                }
            } else {
                cdpSession$Companion$connect$1 = new CdpSession$Companion$connect$1(this, continuation);
            }
            CdpSession$Companion$connect$1 cdpSession$Companion$connect$2 = cdpSession$Companion$connect$1;
            Object objWithStreamDeadline$default = cdpSession$Companion$connect$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = cdpSession$Companion$connect$2.label;
            if (i4 == 0) {
                ResultKt.throwOnFailure(objWithStreamDeadline$default);
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpSession$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return cdpTransport.open(str);
                    }
                };
                Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.cap.web.cdp.CdpSession$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CdpSession.Companion.connect$lambda$1(str2, str3, i, (CdpStream) obj);
                    }
                };
                i3 = i2;
                cdpSession$Companion$connect$2.I$0 = i3;
                cdpSession$Companion$connect$2.label = 1;
                objWithStreamDeadline$default = CdpTransportKt.withStreamDeadline$default(j, "WebSocket handshake " + str2, function0, false, function1, cdpSession$Companion$connect$2, 8, null);
                if (objWithStreamDeadline$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = cdpSession$Companion$connect$2.I$0;
                ResultKt.throwOnFailure(objWithStreamDeadline$default);
            }
            return new CdpSession((WebSocketConnection) objWithStreamDeadline$default, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WebSocketConnection connect$lambda$1(String str, String str2, int i, CdpStream s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return WebSocketConnection.INSTANCE.connect(s, str, str2, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$12(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
