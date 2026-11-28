package com.wangzan101.mika.wechat;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.wechat.WechatAccount;
import com.wangzan101.mika.core.cap.wechat.WechatApi;
import com.wangzan101.mika.core.cap.wechat.WechatHttpException;
import com.wangzan101.mika.core.cap.wechat.WechatQrStart;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.run.ChannelGateway;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.MemoryOwnerIdentity;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.task.TaskRun;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: WechatRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001OB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0082@¢\u0006\u0002\u0010#J\u0010\u00105\u001a\u0004\u0018\u00010\u001a2\u0006\u00106\u001a\u000207J\u000e\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u000207J\u0006\u0010:\u001a\u000203J\u0006\u0010;\u001a\u00020\u001eJ\u0006\u0010<\u001a\u00020\u001eJ\u000e\u0010=\u001a\u00020\u001e2\u0006\u0010>\u001a\u000203J\u000e\u0010?\u001a\u00020\u001e2\u0006\u0010@\u001a\u000203J\u000e\u0010A\u001a\u00020BH\u0086@¢\u0006\u0002\u0010CJ\u0018\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u000207H\u0086@¢\u0006\u0002\u0010GJ\u0006\u0010H\u001a\u00020\u001eJ\b\u0010I\u001a\u00020\u001eH\u0002J\u000e\u0010J\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010CJ\u0010\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010$\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020-0/¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002030/¢\u0006\b\n\u0000\u001a\u0004\b4\u00101¨\u0006P"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatRuntime;", "", "context", "Landroid/content/Context;", "store", "Lcom/wangzan101/mika/wechat/WechatStore;", "client", "Lokhttp3/OkHttpClient;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/wechat/WechatStore;Lokhttp3/OkHttpClient;)V", "getStore", "()Lcom/wangzan101/mika/wechat/WechatStore;", "scope", "Lkotlinx/coroutines/CoroutineScope;", ProxyConfig.MATCH_HTTP, "api", "Lcom/wangzan101/mika/core/cap/wechat/WechatApi;", "owners", "Lcom/wangzan101/mika/core/run/MemoryOwnerIdentity;", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "getApp", "()Lcom/wangzan101/mika/MikaApp;", "gateway", "Lcom/wangzan101/mika/core/run/ChannelGateway;", "channel", "Lcom/wangzan101/mika/wechat/WechatChannel;", "getChannel", "()Lcom/wangzan101/mika/wechat/WechatChannel;", "reportImageFailure", "", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", HistoryRead.NOTICE, "Lcom/wangzan101/mika/core/run/Delivery$Notice;", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery$Notice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registration", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "monitor", "Lkotlinx/coroutines/Job;", "network", "Lcom/wangzan101/mika/wechat/WechatNetwork;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/wechat/WechatConnectionState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "allowUnlock", "", "getAllowUnlock", "channelFor", "id", "", "acknowledge", "messageId", "sync", "stop", "ensureRunning", "setEnabled", PocketGuardManager.ENABLED, "setUnlockAllowed", "allowed", "startLogin", "Lcom/wangzan101/mika/core/cap/wechat/WechatQrStart;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitLogin", "Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;", "qrcode", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unbind", "restartMonitor", "monitorLoop", "backoff", "", "failures", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatRuntime {
    private static final String TAG = "MikaWechat";
    private final MutableStateFlow<WechatConnectionState> _state;
    private final StateFlow<Boolean> allowUnlock;
    private final WechatApi api;
    private final WechatChannel channel;
    private final Context context;
    private final ChannelGateway gateway;
    private final OkHttpClient http;
    private Job monitor;
    private final WechatNetwork network;
    private final MemoryOwnerIdentity owners;
    private AutoCloseable registration;
    private final CoroutineScope scope;
    private final StateFlow<WechatConnectionState> state;
    private final WechatStore store;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatRuntime$awaitLogin$1, reason: invalid class name */
    /* JADX INFO: compiled from: WechatRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatRuntime", f = "WechatRuntime.kt", i = {0, 1}, l = {152, 165}, m = "awaitLogin", n = {"qrcode", "qrcode"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WechatRuntime.this.awaitLogin(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatRuntime$monitorLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WechatRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatRuntime", f = "WechatRuntime.kt", i = {0, 1, 2}, l = {188, 202, 207}, m = "monitorLoop", n = {"failures", "failures", "failures"}, s = {"I$0", "I$0", "I$0"})
    static final class C18791 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C18791(Continuation<? super C18791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WechatRuntime.this.monitorLoop(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WechatRuntime(Context context, WechatStore store, OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        this.context = context;
        this.store = store;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        OkHttpClient okHttpClientClient = okHttpClient == null ? NetProxy.INSTANCE.getShared().client(new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).writeTimeout(20L, TimeUnit.SECONDS).readTimeout(45L, TimeUnit.SECONDS)) : okHttpClient;
        this.http = okHttpClientClient;
        WechatApi wechatApi = new WechatApi(okHttpClientClient, BuildConfig.VERSION_NAME, null, null, 12, null);
        this.api = wechatApi;
        MemoryOwnerIdentity memoryOwnerIdentity = new MemoryOwnerIdentity();
        this.owners = memoryOwnerIdentity;
        this.gateway = new ChannelGateway(memoryOwnerIdentity, new Function1() { // from class: com.wangzan101.mika.wechat.WechatRuntime$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatRuntime.gateway$lambda$0(this.f$0, (String) obj);
            }
        }, new WechatRuntime$gateway$2(this));
        this.channel = new WechatChannel(store, wechatApi, new Function1() { // from class: com.wangzan101.mika.wechat.WechatRuntime$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatRuntime.channel$lambda$1(this.f$0, (String) obj);
            }
        }, 0 == true ? 1 : 0, WechatImageFilesKt.androidWechatImages(context, wechatApi), new Function0() { // from class: com.wangzan101.mika.wechat.WechatRuntime$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WechatRuntime.channel$lambda$2();
            }
        }, new WechatRuntime$channel$3(this), 8, null);
        this.network = new WechatNetwork(context, new Function0() { // from class: com.wangzan101.mika.wechat.WechatRuntime$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WechatRuntime.network$lambda$3(this.f$0);
            }
        });
        MutableStateFlow<WechatConnectionState> MutableStateFlow = StateFlowKt.MutableStateFlow(store.account() == null ? WechatConnectionState.NeedsBinding.INSTANCE : WechatConnectionState.Off.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.allowUnlock = store.getAllowUnlock();
    }

    public /* synthetic */ WechatRuntime(Context context, WechatStore wechatStore, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, wechatStore, (i & 4) != 0 ? null : okHttpClient);
    }

    public final WechatStore getStore() {
        return this.store;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MikaApp getApp() {
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return (MikaApp) applicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Delivery.Ask gateway$lambda$0(WechatRuntime wechatRuntime, String threadId) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        TaskRun taskRunRun = wechatRuntime.getApp().getTaskState().run(threadId);
        if (taskRunRun != null) {
            return taskRunRun.getActiveAsk();
        }
        return null;
    }

    public final WechatChannel getChannel() {
        return this.channel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Delivery.Ask channel$lambda$1(WechatRuntime wechatRuntime, String threadId) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        TaskRun taskRunRun = wechatRuntime.getApp().getTaskState().run(threadId);
        if (taskRunRun != null) {
            return taskRunRun.getActiveAsk();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String channel$lambda$2() {
        return UiTextKt.tr(R.string.wechat_image_receive_failed, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object reportImageFailure(ChannelPeer channelPeer, Delivery.Notice notice, Continuation<? super Unit> continuation) {
        Object objDeliver = getApp().getOutbox().deliver(this.channel, channelPeer, notice, continuation);
        return objDeliver == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeliver : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit network$lambda$3(WechatRuntime wechatRuntime) {
        wechatRuntime.restartMonitor();
        return Unit.INSTANCE;
    }

    public final StateFlow<WechatConnectionState> getState() {
        return this.state;
    }

    public final StateFlow<Boolean> getAllowUnlock() {
        return this.allowUnlock;
    }

    public final WechatChannel channelFor(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        WechatChannel wechatChannel = this.channel;
        if (Intrinsics.areEqual(id, WechatChannel.ID)) {
            return wechatChannel;
        }
        return null;
    }

    public final void acknowledge(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        WechatStore.acknowledge$default(this.store, messageId, null, 2, null);
    }

    public final synchronized boolean sync() {
        if (FeatureFlags.INSTANCE.get(this.context).quitRequested()) {
            return false;
        }
        WechatAccount wechatAccountAccount = this.store.account();
        if (this.store.enabled() && wechatAccountAccount != null) {
            if (this.registration == null) {
                this.owners.bind(new ChannelPeer(WechatChannel.ID, wechatAccountAccount.getOwnerId(), ""));
                this.registration = this.gateway.start(this.channel);
            }
            this.network.start();
            Job job = this.monitor;
            if (job == null || !job.isActive()) {
                this._state.setValue(WechatConnectionState.Connecting.INSTANCE);
                this.monitor = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C18812(null), 3, null);
            }
            return true;
        }
        MutableStateFlow<WechatConnectionState> mutableStateFlow = this._state;
        WechatConnectionState.NeedsBinding needsBinding = wechatAccountAccount == null ? WechatConnectionState.NeedsBinding.INSTANCE : null;
        mutableStateFlow.setValue(needsBinding != null ? needsBinding : WechatConnectionState.Off.INSTANCE);
        return false;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatRuntime$sync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WechatRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatRuntime$sync$2", f = "WechatRuntime.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    static final class C18812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C18812(Continuation<? super C18812> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WechatRuntime.this.new C18812(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WechatRuntime.this.monitorLoop(this) == coroutine_suspended) {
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

    public final synchronized void stop() {
        Job job = this.monitor;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.monitor = null;
        AutoCloseable autoCloseable = this.registration;
        if (autoCloseable != null) {
            autoCloseable.close();
        }
        this.registration = null;
        this.network.stop();
        this._state.setValue(this.store.account() == null ? WechatConnectionState.NeedsBinding.INSTANCE : WechatConnectionState.Off.INSTANCE);
    }

    public final void ensureRunning() {
        Object objM9749constructorimpl;
        if (FeatureFlags.INSTANCE.get(this.context).quitRequested() || !this.store.enabled() || this.store.account() == null) {
            return;
        }
        this._state.setValue(WechatConnectionState.Connecting.INSTANCE);
        try {
            Result.Companion companion = Result.INSTANCE;
            WechatRuntime wechatRuntime = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.context.startForegroundService(new Intent(this.context, (Class<?>) WechatService.class)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            MutableStateFlow<WechatConnectionState> mutableStateFlow = this._state;
            String message = thM9752exceptionOrNullimpl.getMessage();
            if (message == null && (message = Reflection.getOrCreateKotlinClass(thM9752exceptionOrNullimpl.getClass()).getSimpleName()) == null) {
                message = "";
            }
            mutableStateFlow.setValue(new WechatConnectionState.Failed(message));
        }
    }

    public final void setEnabled(boolean enabled) {
        if (enabled && this.store.account() == null) {
            throw new IllegalStateException("Bind WeChat before enabling it".toString());
        }
        this.store.setEnabled(enabled);
        if (enabled) {
            ensureRunning();
        } else {
            this.context.stopService(new Intent(this.context, (Class<?>) WechatService.class));
            stop();
        }
    }

    public final void setUnlockAllowed(boolean allowed) {
        this.store.setUnlockAllowed(allowed);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatRuntime$startLogin$2, reason: invalid class name */
    /* JADX INFO: compiled from: WechatRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/wechat/WechatQrStart;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatRuntime$startLogin$2", f = "WechatRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WechatQrStart>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WechatRuntime.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WechatQrStart> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return WechatRuntime.this.api.startLogin();
        }
    }

    public final Object startLogin(Continuation<? super WechatQrStart> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d6 -> B:18:0x004e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e2 -> B:18:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitLogin(java.lang.String r9, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.cap.wechat.WechatAccount> r10) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.wechat.WechatRuntime.awaitLogin(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void unbind() {
        this.context.stopService(new Intent(this.context, (Class<?>) WechatService.class));
        WechatAccount wechatAccountAccount = this.store.account();
        if (wechatAccountAccount != null) {
            this.owners.unbind(new ChannelPeer(WechatChannel.ID, wechatAccountAccount.getOwnerId(), ""));
        }
        stop();
        this.store.clear();
        this._state.setValue(WechatConnectionState.NeedsBinding.INSTANCE);
    }

    private final synchronized void restartMonitor() {
        if (this.registration != null && this.store.enabled()) {
            Job job = this.monitor;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.monitor = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C18801(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatRuntime$restartMonitor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WechatRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatRuntime$restartMonitor$1", f = "WechatRuntime.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    static final class C18801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C18801(Continuation<? super C18801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WechatRuntime.this.new C18801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (WechatRuntime.this.monitorLoop(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00b2 -> B:27:0x004f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00e4 -> B:27:0x004f). Please report as a decompilation issue!!! */
    public final Object monitorLoop(Continuation<? super Unit> continuation) {
        C18791 c18791;
        int i;
        String message;
        long jBackoff;
        if (continuation instanceof C18791) {
            c18791 = (C18791) continuation;
            if ((c18791.label & Integer.MIN_VALUE) != 0) {
                c18791.label -= Integer.MIN_VALUE;
            } else {
                c18791 = new C18791(continuation);
            }
        } else {
            c18791 = new C18791(continuation);
        }
        Object obj = c18791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c18791.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 0;
        } else if (i2 == 1) {
            i = c18791.I$0;
            try {
                try {
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (CancellationException e) {
                        throw e;
                    }
                } catch (WechatHttpException e2) {
                    e = e2;
                    if (e.getHttpCode() != 401) {
                    }
                    this.store.setEnabled(false);
                    this._state.setValue(WechatConnectionState.NeedsBinding.INSTANCE);
                    this.context.stopService(new Intent(this.context, (Class<?>) WechatService.class));
                    return Unit.INSTANCE;
                } catch (Exception e3) {
                    e = e3;
                    i++;
                    Log.w(TAG, "WeChat polling failed", e);
                    MutableStateFlow<WechatConnectionState> mutableStateFlow = this._state;
                    message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    mutableStateFlow.setValue(new WechatConnectionState.Failed(message));
                    jBackoff = backoff(i);
                    c18791.I$0 = i;
                    c18791.label = 3;
                    if (DelayKt.delay(jBackoff, c18791) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!JobKt.isActive(c18791.getContext())) {
                    }
                    return Unit.INSTANCE;
                }
            } catch (WechatHttpException e4) {
                e = e4;
                i = 0;
                if (e.getHttpCode() != 401 || e.getHttpCode() == 403) {
                    this.store.setEnabled(false);
                    this._state.setValue(WechatConnectionState.NeedsBinding.INSTANCE);
                    this.context.stopService(new Intent(this.context, (Class<?>) WechatService.class));
                    return Unit.INSTANCE;
                }
                i++;
                MutableStateFlow<WechatConnectionState> mutableStateFlow2 = this._state;
                String message2 = e.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                mutableStateFlow2.setValue(new WechatConnectionState.Failed(message2));
                long jBackoff2 = backoff(i);
                c18791.I$0 = i;
                c18791.label = 2;
                if (DelayKt.delay(jBackoff2, c18791) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!JobKt.isActive(c18791.getContext())) {
                }
                return Unit.INSTANCE;
            } catch (Exception e5) {
                e = e5;
                i = 0;
                i++;
                Log.w(TAG, "WeChat polling failed", e);
                MutableStateFlow<WechatConnectionState> mutableStateFlow3 = this._state;
                message = e.getMessage();
                if (message == null && (message = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName()) == null) {
                    message = "";
                }
                mutableStateFlow3.setValue(new WechatConnectionState.Failed(message));
                jBackoff = backoff(i);
                c18791.I$0 = i;
                c18791.label = 3;
                if (DelayKt.delay(jBackoff, c18791) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!JobKt.isActive(c18791.getContext())) {
                }
                return Unit.INSTANCE;
            }
            this._state.setValue(WechatConnectionState.Connected.INSTANCE);
            i = 0;
        } else {
            if (i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c18791.I$0;
            ResultKt.throwOnFailure(obj);
        }
        if (!JobKt.isActive(c18791.getContext()) && this.store.enabled()) {
            WechatChannel wechatChannel = this.channel;
            c18791.I$0 = i;
            c18791.label = 1;
            if (wechatChannel.pollOnce(c18791) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this._state.setValue(WechatConnectionState.Connected.INSTANCE);
            i = 0;
            if (!JobKt.isActive(c18791.getContext())) {
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final long backoff(int failures) {
        return Math.min(30000L, (1 << RangesKt.coerceAtMost(failures - 1, 5)) * 1000);
    }
}
