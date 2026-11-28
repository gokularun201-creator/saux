package com.wangzan101.mika.cap.web.cdp;

import android.util.Log;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.web.CapturedResponse;
import com.wangzan101.mika.core.cap.web.NetworkLedger;
import com.wangzan101.mika.core.cap.web.cdp.CdpEvent;
import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: NetworkTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0014\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0010J\u0006\u0010\u001b\u001a\u00020\u0010J\u0016\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u001eJ(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u0010J\u0018\u0010&\u001a\u0004\u0018\u00010!2\u0006\u0010'\u001a\u00020#H\u0086@¢\u0006\u0002\u0010(J\u0006\u0010)\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/NetworkTracker;", "", "session", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "clock", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;Lkotlin/jvm/functions/Function0;)V", "ledger", "Lcom/wangzan101/mika/core/cap/web/NetworkLedger;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "bodyLock", "Lkotlinx/coroutines/sync/Mutex;", "value", "", PocketGuardManager.ENABLED, "getEnabled", "()Z", RootControl.KEY_START, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "alive", "getAlive", "markAction", "", ConversationCall.END_IDLE, "actionBusy", "awaitIdle", "capMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "", "Lcom/wangzan101/mika/core/cap/web/CapturedResponse;", "urlContains", "", "method", "sinceLastAction", "get", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkTracker {
    private static final long CALL_TIMEOUT_MS = 3000;
    private static final String NETWORK = "Network.";
    private static final long POLL_MS = 100;
    private static final String TAG = "MikaNetTrack";
    private final Mutex bodyLock;
    private final Function0<Long> clock;
    private volatile boolean enabled;
    private final NetworkLedger ledger;
    private final CoroutineScope scope;
    private final CdpSession session;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final WeakHashMap<WebTab, NetworkTracker> trackers = new WeakHashMap<>();
    private static final Mutex creating = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.NetworkTracker$awaitIdle$1, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.NetworkTracker", f = "NetworkTracker.kt", i = {0}, l = {87}, m = "awaitIdle", n = {"deadline"}, s = {"J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkTracker.this.awaitIdle(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.NetworkTracker$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.NetworkTracker", f = "NetworkTracker.kt", i = {0, 0, 1, 1}, l = {169, TaskService.REQUEST_CLOSE_KEPT}, m = "get", n = {"id", "$this$withLock_u24default$iv", "id", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C11461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11461(Continuation<? super C11461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkTracker.this.get(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.NetworkTracker$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.NetworkTracker", f = "NetworkTracker.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = RootControl.KEY_START, n = {}, s = {})
    static final class C11471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11471(Continuation<? super C11471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NetworkTracker.this.start(this);
        }
    }

    public /* synthetic */ NetworkTracker(CdpSession cdpSession, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, function0);
    }

    private NetworkTracker(CdpSession cdpSession, Function0<Long> function0) {
        this.session = cdpSession;
        this.clock = function0;
        this.ledger = new NetworkLedger(0L, 0L, 0, 0, 0, 31, null);
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.bodyLock = MutexKt.Mutex$default(false, 1, null);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.NetworkTracker$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.NetworkTracker$start$2", f = "NetworkTracker.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkTracker.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<CdpEvent> events = NetworkTracker.this.session.getEvents();
                final NetworkTracker networkTracker = NetworkTracker.this;
                this.label = 1;
                if (events.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.web.cdp.NetworkTracker.start.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((CdpEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(CdpEvent cdpEvent, Continuation<? super Unit> continuation) {
                        if (StringsKt.startsWith$default(cdpEvent.getMethod(), NetworkTracker.NETWORK, false, 2, (Object) null)) {
                            NetworkLedger networkLedger = networkTracker.ledger;
                            NetworkTracker networkTracker2 = networkTracker;
                            synchronized (networkLedger) {
                                networkTracker2.ledger.onEvent(cdpEvent.getMethod(), cdpEvent.getParams(), ((Number) networkTracker2.clock.invoke()).longValue(), cdpEvent.getSessionId());
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object start(Continuation<? super Boolean> continuation) {
        C11471 c11471;
        NetworkTracker networkTracker;
        NetworkTracker networkTracker2;
        boolean z;
        if (continuation instanceof C11471) {
            c11471 = (C11471) continuation;
            if ((c11471.label & Integer.MIN_VALUE) != 0) {
                c11471.label -= Integer.MIN_VALUE;
            } else {
                c11471 = new C11471(continuation);
            }
        } else {
            c11471 = new C11471(continuation);
        }
        C11471 c11472 = c11471;
        Object obj = c11472.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11472.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(null), 1, null);
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(null), 3, null);
                try {
                    CdpSession cdpSession = this.session;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "maxResourceBufferSize", Boxing.boxInt(this.ledger.getMaxBodyBytes()));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "maxTotalBufferSize", Boxing.boxInt(this.ledger.getMaxTotalBodyBytes() * 2));
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                    c11472.L$0 = this;
                    c11472.L$1 = this;
                    c11472.label = 1;
                    if (CdpSession.send$default(cdpSession, "Network.enable", jsonObjectBuild, null, 3000L, c11472, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    networkTracker2 = this;
                    z = true;
                } catch (Exception e) {
                    e = e;
                    networkTracker = this;
                    Log.w(TAG, "Network.enable failed: " + e.getMessage());
                    z = false;
                    networkTracker2 = networkTracker;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                networkTracker2 = (NetworkTracker) c11472.L$1;
                networkTracker = (NetworkTracker) c11472.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    z = true;
                } catch (Exception e2) {
                    e = e2;
                    Log.w(TAG, "Network.enable failed: " + e.getMessage());
                    z = false;
                    networkTracker2 = networkTracker;
                }
            }
            networkTracker2.enabled = z;
            if (!this.enabled) {
                CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
            }
            return Boxing.boxBoolean(this.enabled);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.NetworkTracker$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.NetworkTracker$start$3", f = "NetworkTracker.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkTracker.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.NetworkTracker$start$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: NetworkTracker.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.NetworkTracker$start$3$1", f = "NetworkTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.first(NetworkTracker.this.session.getClosed(), new AnonymousClass1(null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            NetworkTracker.this.close();
            return Unit.INSTANCE;
        }
    }

    public final boolean getAlive() {
        return this.enabled && !this.session.getClosed().getValue().booleanValue();
    }

    public final void markAction() {
        synchronized (this.ledger) {
            this.ledger.markAction();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean idle() {
        boolean zIsIdle;
        synchronized (this.ledger) {
            zIsIdle = this.ledger.isIdle(this.clock.invoke().longValue());
        }
        return zIsIdle;
    }

    public final boolean actionBusy() {
        boolean zActionBusy;
        if (getAlive()) {
            synchronized (this.ledger) {
                zActionBusy = this.ledger.actionBusy(this.clock.invoke().longValue());
            }
            if (zActionBusy) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitIdle(long j, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        long jLongValue;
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
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            jLongValue = this.clock.invoke().longValue() + j;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jLongValue = anonymousClass1.J$0;
            ResultKt.throwOnFailure(obj);
        }
        while (getAlive() && !idle()) {
            if (this.clock.invoke().longValue() >= jLongValue) {
                return Boxing.boxBoolean(false);
            }
            anonymousClass1.J$0 = jLongValue;
            anonymousClass1.label = 1;
            if (DelayKt.delay(100L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(true);
    }

    public final List<CapturedResponse> list(String urlContains, String method, boolean sinceLastAction) {
        List<CapturedResponse> list;
        synchronized (this.ledger) {
            list = this.ledger.list(urlContains, method, sinceLastAction);
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[Catch: all -> 0x003d, Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #8 {all -> 0x003d, blocks: (B:13:0x0038, B:39:0x00b4, B:41:0x00c0, B:44:0x00c6, B:46:0x00cc, B:48:0x00d6, B:52:0x00dd, B:57:0x00e7, B:58:0x00e9, B:60:0x00f1, B:63:0x00f4, B:64:0x00f5, B:73:0x0123, B:74:0x0125, B:76:0x012c, B:80:0x0132, B:81:0x0133, B:67:0x00f9, B:71:0x0121, B:75:0x0126), top: B:96:0x002a, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6 A[Catch: all -> 0x003d, Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #8 {all -> 0x003d, blocks: (B:13:0x0038, B:39:0x00b4, B:41:0x00c0, B:44:0x00c6, B:46:0x00cc, B:48:0x00d6, B:52:0x00dd, B:57:0x00e7, B:58:0x00e9, B:60:0x00f1, B:63:0x00f4, B:64:0x00f5, B:73:0x0123, B:74:0x0125, B:76:0x012c, B:80:0x0132, B:81:0x0133, B:67:0x00f9, B:71:0x0121, B:75:0x0126), top: B:96:0x002a, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6 A[Catch: all -> 0x003d, Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #8 {all -> 0x003d, blocks: (B:13:0x0038, B:39:0x00b4, B:41:0x00c0, B:44:0x00c6, B:46:0x00cc, B:48:0x00d6, B:52:0x00dd, B:57:0x00e7, B:58:0x00e9, B:60:0x00f1, B:63:0x00f4, B:64:0x00f5, B:73:0x0123, B:74:0x0125, B:76:0x012c, B:80:0x0132, B:81:0x0133, B:67:0x00f9, B:71:0x0121, B:75:0x0126), top: B:96:0x002a, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7 A[Catch: all -> 0x003d, Exception -> 0x0040, CancellationException -> 0x0043, TryCatch #8 {all -> 0x003d, blocks: (B:13:0x0038, B:39:0x00b4, B:41:0x00c0, B:44:0x00c6, B:46:0x00cc, B:48:0x00d6, B:52:0x00dd, B:57:0x00e7, B:58:0x00e9, B:60:0x00f1, B:63:0x00f4, B:64:0x00f5, B:73:0x0123, B:74:0x0125, B:76:0x012c, B:80:0x0132, B:81:0x0133, B:67:0x00f9, B:71:0x0121, B:75:0x0126), top: B:96:0x002a, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:89:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final Object get(String str, Continuation<? super CapturedResponse> continuation) throws Throwable {
        C11461 c11461;
        Mutex mutex;
        String str2;
        NetworkLedger.BodyFetch bodyFetchBodyToFetch;
        String str3;
        Mutex mutex2;
        Object obj;
        JsonPrimitive jsonPrimitive;
        String content;
        Object obj2;
        JsonPrimitive jsonPrimitive2;
        if (continuation instanceof C11461) {
            c11461 = (C11461) continuation;
            if ((c11461.label & Integer.MIN_VALUE) != 0) {
                c11461.label -= Integer.MIN_VALUE;
            } else {
                c11461 = new C11461(continuation);
            }
        } else {
            c11461 = new C11461(continuation);
        }
        C11461 c11462 = c11461;
        Object objSend = c11462.result;
        ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11462.label;
        boolean z = true;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objSend);
                    Mutex mutex3 = this.bodyLock;
                    c11462.L$0 = str;
                    c11462.L$1 = mutex3;
                    c11462.label = 1;
                    if (mutex3.lock(null, c11462) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex = mutex3;
                    str2 = str;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) c11462.L$1;
                        str3 = (String) c11462.L$0;
                        try {
                            ResultKt.throwOnFailure(objSend);
                            mutex2 = mutex2;
                            JsonObject jsonObject = (JsonObject) objSend;
                            obj = jsonObject.get((Object) "body");
                            if (obj instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) obj;
                            } else {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                content = jsonPrimitive.getContent();
                            } else {
                                content = null;
                            }
                            obj2 = jsonObject.get((Object) "base64Encoded");
                            if (obj2 instanceof JsonPrimitive) {
                                jsonPrimitive2 = (JsonPrimitive) obj2;
                            } else {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 != null || !JsonElementKt.getBoolean(jsonPrimitive2)) {
                                z = false;
                            }
                            if (content != null) {
                                synchronized (this.ledger) {
                                    this.ledger.putBody(str3, content, z);
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                        } catch (CancellationException e) {
                            throw e;
                        } catch (Exception e2) {
                            e = e2;
                            Boxing.boxInt(Log.i(TAG, "getResponseBody " + str3 + " failed: " + e.getMessage()));
                        }
                        str2 = str3;
                        coroutine_suspended = mutex2;
                        synchronized (this.ledger) {
                            CapturedResponse capturedResponse = this.ledger.get(str2);
                        }
                        coroutine_suspended.unlock(null);
                        return capturedResponse;
                    }
                    Mutex mutex4 = (Mutex) c11462.L$1;
                    String str4 = (String) c11462.L$0;
                    ResultKt.throwOnFailure(objSend);
                    mutex = mutex4;
                    str2 = str4;
                }
                synchronized (this.ledger) {
                    bodyFetchBodyToFetch = this.ledger.bodyToFetch(str2);
                }
                if (bodyFetchBodyToFetch == null || !getAlive()) {
                    coroutine_suspended = mutex;
                } else {
                    try {
                        CdpSession cdpSession = this.session;
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, "requestId", bodyFetchBodyToFetch.getRequestId());
                        Unit unit2 = Unit.INSTANCE;
                        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                        String sessionId = bodyFetchBodyToFetch.getSessionId();
                        c11462.L$0 = str2;
                        c11462.L$1 = mutex;
                        c11462.label = 2;
                        objSend = cdpSession.send("Network.getResponseBody", jsonObjectBuild, sessionId, 3000L, c11462);
                        if (objSend == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str2;
                        mutex2 = mutex;
                        JsonObject jsonObject2 = (JsonObject) objSend;
                        obj = jsonObject2.get((Object) "body");
                        if (obj instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            content = jsonPrimitive.getContent();
                        } else {
                            content = null;
                        }
                        obj2 = jsonObject2.get((Object) "base64Encoded");
                        if (obj2 instanceof JsonPrimitive) {
                            jsonPrimitive2 = (JsonPrimitive) obj2;
                        } else {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 != null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (content != null) {
                            synchronized (this.ledger) {
                                this.ledger.putBody(str3, content, z);
                                Unit unit3 = Unit.INSTANCE;
                            }
                        }
                        str2 = str3;
                        coroutine_suspended = mutex2;
                    } catch (CancellationException e3) {
                        throw e3;
                    } catch (Exception e4) {
                        e = e4;
                        str3 = str2;
                        mutex2 = mutex;
                        Boxing.boxInt(Log.i(TAG, "getResponseBody " + str3 + " failed: " + e.getMessage()));
                    }
                }
                synchronized (this.ledger) {
                    CapturedResponse capturedResponse2 = this.ledger.get(str2);
                    coroutine_suspended.unlock(null);
                    return capturedResponse2;
                }
            } catch (Throwable th) {
                th = th;
                coroutine_suspended = mutex;
                coroutine_suspended.unlock(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            coroutine_suspended.unlock(null);
            throw th;
        }
    }

    public final void close() {
        if (CoroutineScopeKt.isActive(this.scope)) {
            CdpSession cdpSession = this.session;
            if (this.enabled && !cdpSession.getClosed().getValue().booleanValue()) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C11451(cdpSession, null), 3, null);
            }
            this.enabled = false;
            CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.cdp.NetworkTracker$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.cdp.NetworkTracker$close$1", f = "NetworkTracker.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C11451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CdpSession $s;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11451(CdpSession cdpSession, Continuation<? super C11451> continuation) {
            super(2, continuation);
            this.$s = cdpSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11451 c11451 = new C11451(this.$s, continuation);
            c11451.L$0 = obj;
            return c11451;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CdpSession cdpSession = this.$s;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    obj = CdpSession.send$default(cdpSession, "Network.disable", null, null, 3000L, this, 6, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.m9749constructorimpl((JsonObject) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: NetworkTracker.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/web/cdp/NetworkTracker$Companion;", "", "<init>", "()V", "TAG", "", "NETWORK", "POLL_MS", "", "CALL_TIMEOUT_MS", "trackers", "Ljava/util/WeakHashMap;", "Lcom/wangzan101/mika/cap/web/WebTab;", "Lcom/wangzan101/mika/cap/web/cdp/NetworkTracker;", "creating", "Lkotlinx/coroutines/sync/Mutex;", "of", "tab", "clock", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/cap/web/WebTab;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:57:0x00eb A[Catch: all -> 0x003b, TryCatch #4 {all -> 0x003b, blocks: (B:13:0x0036, B:54:0x00e0, B:57:0x00eb, B:58:0x00ef, B:60:0x00fb, B:65:0x0103, B:66:0x0104, B:59:0x00f0), top: B:86:0x0036, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object of(WebTab webTab, Function0<Long> function0, Continuation<? super NetworkTracker> continuation) throws Throwable {
            NetworkTracker$Companion$of$1 networkTracker$Companion$of$1;
            CdpSession cdpSessionSession;
            Mutex mutex;
            Mutex mutex2;
            NetworkTracker networkTracker;
            NetworkTracker networkTracker2;
            WebTab webTab2;
            NetworkTracker networkTracker3;
            if (continuation instanceof NetworkTracker$Companion$of$1) {
                networkTracker$Companion$of$1 = (NetworkTracker$Companion$of$1) continuation;
                if ((networkTracker$Companion$of$1.label & Integer.MIN_VALUE) != 0) {
                    networkTracker$Companion$of$1.label -= Integer.MIN_VALUE;
                } else {
                    networkTracker$Companion$of$1 = new NetworkTracker$Companion$of$1(this, continuation);
                }
            } else {
                networkTracker$Companion$of$1 = new NetworkTracker$Companion$of$1(this, continuation);
            }
            Object obj = networkTracker$Companion$of$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = networkTracker$Companion$of$1.label;
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (webTab.getDestroyed() || webTab.getCrashed()) {
                        release(webTab);
                        return null;
                    }
                    cdpSessionSession = webTab.getDevtools().session(webTab);
                    if (cdpSessionSession == null) {
                        return null;
                    }
                    mutex = NetworkTracker.creating;
                    networkTracker$Companion$of$1.L$0 = webTab;
                    networkTracker$Companion$of$1.L$1 = function0;
                    networkTracker$Companion$of$1.L$2 = cdpSessionSession;
                    networkTracker$Companion$of$1.L$3 = mutex;
                    networkTracker$Companion$of$1.label = 1;
                    if (mutex.lock(null, networkTracker$Companion$of$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        networkTracker3 = (NetworkTracker) networkTracker$Companion$of$1.L$2;
                        mutex2 = (Mutex) networkTracker$Companion$of$1.L$1;
                        webTab2 = (WebTab) networkTracker$Companion$of$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (((Boolean) obj).booleanValue()) {
                                synchronized (NetworkTracker.trackers) {
                                    NetworkTracker.trackers.put(webTab2, networkTracker3);
                                    Unit unit = Unit.INSTANCE;
                                }
                                networkTracker = networkTracker3;
                                mutex = mutex2;
                            } else {
                                mutex = mutex2;
                                networkTracker = null;
                            }
                            mutex.unlock(null);
                            return networkTracker;
                        } catch (Throwable th) {
                            th = th;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    Mutex mutex3 = (Mutex) networkTracker$Companion$of$1.L$3;
                    CdpSession cdpSession = (CdpSession) networkTracker$Companion$of$1.L$2;
                    function0 = (Function0) networkTracker$Companion$of$1.L$1;
                    WebTab webTab3 = (WebTab) networkTracker$Companion$of$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                    cdpSessionSession = cdpSession;
                    webTab = webTab3;
                }
                synchronized (NetworkTracker.trackers) {
                    networkTracker = (NetworkTracker) NetworkTracker.trackers.get(webTab);
                }
                if (networkTracker != null) {
                    if (networkTracker.session != cdpSessionSession || !networkTracker.getAlive()) {
                        networkTracker = null;
                    }
                    if (networkTracker != null) {
                    }
                    mutex.unlock(null);
                    return networkTracker;
                }
                synchronized (NetworkTracker.trackers) {
                    networkTracker2 = (NetworkTracker) NetworkTracker.trackers.remove(webTab);
                }
                if (networkTracker2 != null) {
                    networkTracker2.close();
                }
                NetworkTracker networkTracker4 = new NetworkTracker(cdpSessionSession, function0, defaultConstructorMarker);
                networkTracker$Companion$of$1.L$0 = webTab;
                networkTracker$Companion$of$1.L$1 = mutex;
                networkTracker$Companion$of$1.L$2 = networkTracker4;
                networkTracker$Companion$of$1.L$3 = null;
                networkTracker$Companion$of$1.label = 2;
                Object objStart = networkTracker4.start(networkTracker$Companion$of$1);
                if (objStart == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webTab2 = webTab;
                mutex2 = mutex;
                obj = objStart;
                networkTracker3 = networkTracker4;
                if (((Boolean) obj).booleanValue()) {
                    mutex = mutex2;
                    networkTracker = null;
                } else {
                    synchronized (NetworkTracker.trackers) {
                        NetworkTracker.trackers.put(webTab2, networkTracker3);
                        Unit unit2 = Unit.INSTANCE;
                        networkTracker = networkTracker3;
                        mutex = mutex2;
                    }
                }
                mutex.unlock(null);
                return networkTracker;
            } catch (Throwable th2) {
                th = th2;
                mutex2 = mutex;
                mutex2.unlock(null);
                throw th;
            }
        }

        public final void release(WebTab tab) {
            NetworkTracker networkTracker;
            Intrinsics.checkNotNullParameter(tab, "tab");
            synchronized (NetworkTracker.trackers) {
                networkTracker = (NetworkTracker) NetworkTracker.trackers.remove(tab);
            }
            if (networkTracker != null) {
                networkTracker.close();
            }
        }
    }
}
