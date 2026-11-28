package com.wangzan101.mika.mcp;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.calls.PhoneCallPort;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.mcp.McpRpc;
import com.wangzan101.mika.core.mcp.McpUsb;
import com.wangzan101.mika.core.remote.HttpRequest;
import com.wangzan101.mika.core.remote.HttpResponse;
import com.wangzan101.mika.core.remote.RelayClient;
import com.wangzan101.mika.core.remote.RelayGateway;
import com.wangzan101.mika.core.remote.RelayPairing;
import com.wangzan101.mika.core.remote.RelayState;
import com.wangzan101.mika.core.remote.RemoteAccess;
import com.wangzan101.mika.core.remote.RemoteActivity;
import com.wangzan101.mika.core.remote.RemoteCompanion;
import com.wangzan101.mika.core.remote.RemoteEndpoints;
import com.wangzan101.mika.core.remote.RemoteHistory;
import com.wangzan101.mika.core.remote.RemoteHost;
import com.wangzan101.mika.core.remote.RemoteOwnership;
import com.wangzan101.mika.core.remote.RemoteTasks;
import com.wangzan101.mika.core.remote.RunExportSource;
import com.wangzan101.mika.device.AndroidDeviceAccess;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.McpSettings;
import com.wangzan101.mika.settings.McpUsbSettings;
import com.wangzan101.mika.settings.RelaySettings;
import com.wangzan101.mika.task.RemoteRunExport;
import com.wangzan101.mika.task.RemoteTaskHub;
import java.io.File;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: McpRuntime.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u0000 [2\u00020\u0001:\u0001[B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020AH\u0086@¢\u0006\u0002\u0010CJ\u000e\u0010D\u001a\u00020?2\u0006\u0010E\u001a\u000207J\u000e\u0010F\u001a\u00020?2\u0006\u0010E\u001a\u000207J\u000e\u0010G\u001a\u00020?H\u0086@¢\u0006\u0002\u0010HJ\u0006\u0010I\u001a\u00020(J\u000e\u0010J\u001a\u00020?2\u0006\u0010E\u001a\u000207J\u000e\u0010K\u001a\u00020?2\u0006\u0010E\u001a\u000207J\u000e\u0010L\u001a\u00020?2\u0006\u0010M\u001a\u00020NJ\b\u0010O\u001a\u00020?H\u0002J\u0006\u0010P\u001a\u00020?J\r\u0010Q\u001a\u000207H\u0000¢\u0006\u0002\bRJ\u0010\u0010S\u001a\u0002072\u0006\u0010T\u001a\u00020(H\u0002J\r\u0010U\u001a\u00020?H\u0000¢\u0006\u0002\bVJ\b\u0010W\u001a\u00020?H\u0002J\u0006\u0010X\u001a\u00020?J\u0006\u0010Y\u001a\u00020AJ\u0006\u0010Z\u001a\u00020AR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002040\"8F¢\u0006\u0006\u001a\u0004\b5\u0010$R\u0014\u00106\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010:\u001a\u00020;8F¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006\\"}, d2 = {"Lcom/wangzan101/mika/mcp/McpRuntime;", "", "context", "Landroid/content/Context;", "settings", "Lcom/wangzan101/mika/settings/McpSettings;", RemoteOwnership.USB, "Lcom/wangzan101/mika/settings/McpUsbSettings;", "tasks", "Lcom/wangzan101/mika/core/remote/RemoteTasks;", "device", "Lcom/wangzan101/mika/device/AndroidDeviceAccess;", "relaySettings", "Lcom/wangzan101/mika/settings/RelaySettings;", "history", "Lcom/wangzan101/mika/core/remote/RemoteHistory;", "calls", "Lcom/wangzan101/mika/core/calls/PhoneCallPort;", "companion", "Lcom/wangzan101/mika/core/remote/RemoteCompanion;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/settings/McpSettings;Lcom/wangzan101/mika/settings/McpUsbSettings;Lcom/wangzan101/mika/core/remote/RemoteTasks;Lcom/wangzan101/mika/device/AndroidDeviceAccess;Lcom/wangzan101/mika/settings/RelaySettings;Lcom/wangzan101/mika/core/remote/RemoteHistory;Lcom/wangzan101/mika/core/calls/PhoneCallPort;Lcom/wangzan101/mika/core/remote/RemoteCompanion;)V", "getSettings", "()Lcom/wangzan101/mika/settings/McpSettings;", "getUsb", "()Lcom/wangzan101/mika/settings/McpUsbSettings;", "getDevice", "()Lcom/wangzan101/mika/device/AndroidDeviceAccess;", "getRelaySettings", "()Lcom/wangzan101/mika/settings/RelaySettings;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/mcp/McpServerState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "host", "Lcom/wangzan101/mika/core/remote/RemoteHost;", "hostListen", "Lcom/wangzan101/mika/mcp/McpModes$Listen;", "records", "Lcom/wangzan101/mika/core/remote/RunExportSource;", "endpoints", "Lcom/wangzan101/mika/core/remote/RemoteEndpoints;", "relayAccess", "Lcom/wangzan101/mika/core/remote/RemoteAccess;", "relay", "Lcom/wangzan101/mika/core/remote/RelayClient;", "relayNetwork", "Lcom/wangzan101/mika/mcp/RelayNetwork;", "relayState", "Lcom/wangzan101/mika/core/remote/RelayState;", "getRelayState", "active", "", "getActive", "()Z", MainScreenWatch.KEY_ACTIVITY, "Lcom/wangzan101/mika/core/remote/RemoteActivity;", "getActivity", "()Lcom/wangzan101/mika/core/remote/RemoteActivity;", "pairRelay", "", "gateway", "", "code", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setRelayDeviceAccess", "on", "setRelayEnabled", "unpairRelay", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listen", "setEnabled", "setUsbEnabled", "setPort", "port", "", "apply", "ensureRunning", "sync", "sync$app_release", "startServer", "want", "stopServer", "stopServer$app_release", "stopListener", "writeUsbScript", "usbCommand", "regenerateToken", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpRuntime {
    private static final String TAG = "MikaMcp";
    private final MutableStateFlow<McpServerState> _state;
    private final Context context;
    private final AndroidDeviceAccess device;
    private final RemoteEndpoints endpoints;
    private final RemoteHistory history;
    private volatile RemoteHost host;
    private McpModes.Listen hostListen;
    private final RunExportSource records;
    private final RelayClient relay;
    private final RemoteAccess relayAccess;
    private final RelayNetwork relayNetwork;
    private final RelaySettings relaySettings;
    private final McpSettings settings;
    private final StateFlow<McpServerState> state;
    private final RemoteTasks tasks;
    private final McpUsbSettings usb;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.McpRuntime$pairRelay$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.mcp.McpRuntime", f = "McpRuntime.kt", i = {0, 1}, l = {77, 80}, m = "pairRelay", n = {"remote", "e"}, s = {"L$0", "L$0"})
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
            return McpRuntime.this.pairRelay(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.McpRuntime$unpairRelay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.mcp.McpRuntime", f = "McpRuntime.kt", i = {}, l = {95}, m = "unpairRelay", n = {}, s = {})
    static final class C15351 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15351(Continuation<? super C15351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpRuntime.this.unpairRelay(this);
        }
    }

    public McpRuntime(Context context, McpSettings settings, McpUsbSettings usb, RemoteTasks tasks, AndroidDeviceAccess device, RelaySettings relaySettings, RemoteHistory remoteHistory, PhoneCallPort phoneCallPort, RemoteCompanion remoteCompanion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(usb, "usb");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(relaySettings, "relaySettings");
        this.context = context;
        this.settings = settings;
        this.usb = usb;
        this.tasks = tasks;
        this.device = device;
        this.relaySettings = relaySettings;
        this.history = remoteHistory;
        MutableStateFlow<McpServerState> MutableStateFlow = StateFlowKt.MutableStateFlow(McpServerState.Off.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.hostListen = McpModes.Listen.Off;
        RemoteTaskHub remoteTaskHub = tasks instanceof RemoteTaskHub ? (RemoteTaskHub) tasks : null;
        RemoteRunExport remoteRunExport = remoteTaskHub != null ? new RemoteRunExport(remoteTaskHub, new Function0() { // from class: com.wangzan101.mika.mcp.McpRuntime$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return McpRuntime.records$lambda$1$lambda$0(this.f$0);
            }
        }) : null;
        this.records = remoteRunExport;
        this.endpoints = new RemoteEndpoints(tasks, BuildConfig.VERSION_NAME, null, device.getAccess(), remoteHistory, remoteRunExport, phoneCallPort, remoteCompanion, 4, null);
        this.relayAccess = new RemoteAccess(new Function0() { // from class: com.wangzan101.mika.mcp.McpRuntime$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return McpRuntime.relayAccess$lambda$2(this.f$0);
            }
        }, null, 0, 0L, 0L, null, 62, null);
        RelayClient relayClient = new RelayClient(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())), new Function1() { // from class: com.wangzan101.mika.mcp.McpRuntime$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRuntime.relay$lambda$4(this.f$0, (HttpRequest) obj);
            }
        }, null, false, null, 28, null);
        this.relay = relayClient;
        this.relayNetwork = new RelayNetwork(context, new McpRuntime$relayNetwork$1(relayClient));
    }

    public /* synthetic */ McpRuntime(Context context, McpSettings mcpSettings, McpUsbSettings mcpUsbSettings, RemoteTasks remoteTasks, AndroidDeviceAccess androidDeviceAccess, RelaySettings relaySettings, RemoteHistory remoteHistory, PhoneCallPort phoneCallPort, RemoteCompanion remoteCompanion, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mcpSettings, mcpUsbSettings, remoteTasks, androidDeviceAccess, relaySettings, (i & 64) != 0 ? null : remoteHistory, (i & 128) != 0 ? null : phoneCallPort, (i & 256) != 0 ? null : remoteCompanion);
    }

    public final McpSettings getSettings() {
        return this.settings;
    }

    public final McpUsbSettings getUsb() {
        return this.usb;
    }

    public final AndroidDeviceAccess getDevice() {
        return this.device;
    }

    public final RelaySettings getRelaySettings() {
        return this.relaySettings;
    }

    public final StateFlow<McpServerState> getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RunStore records$lambda$1$lambda$0(McpRuntime mcpRuntime) {
        return new RunStore(mcpRuntime.context, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String relayAccess$lambda$2(McpRuntime mcpRuntime) {
        if (mcpRuntime.relaySettings.getConfig().getValue().getEnabled()) {
            return mcpRuntime.settings.token();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpResponse relay$lambda$4(final McpRuntime mcpRuntime, HttpRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return mcpRuntime.relayAccess.handle(req, new Function1() { // from class: com.wangzan101.mika.mcp.McpRuntime$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRuntime.relay$lambda$4$lambda$3(this.f$0, (HttpRequest) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpResponse relay$lambda$4$lambda$3(McpRuntime mcpRuntime, HttpRequest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return mcpRuntime.endpoints.handle(it, mcpRuntime.relaySettings.getConfig().getValue().getDeviceAccess(), false);
    }

    public final StateFlow<RelayState> getRelayState() {
        return this.relay.getState();
    }

    private final boolean getActive() {
        return listen() != McpModes.Listen.Off || this.relaySettings.getConfig().getValue().getEnabled();
    }

    public final RemoteActivity getActivity() {
        return getActive() ? this.endpoints.getActivity().getValue() : new RemoteActivity(0, null, 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object pairRelay(String str, String str2, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        RelayGateway relayGateway;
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
            if (this.relaySettings.getConfig().getValue().getPaired()) {
                throw new IllegalStateException("Unpair the previous gateway first".toString());
            }
            RelayGateway relayGateway2 = new RelayGateway(RelayGateway.Companion.parse$default(RelayGateway.INSTANCE, str, false, 2, null), RelayGateway.INSTANCE.http());
            anonymousClass1.L$0 = relayGateway2;
            anonymousClass1.label = 1;
            Object objPair = relayGateway2.pair(str2, anonymousClass1);
            if (objPair == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objPair;
            relayGateway = relayGateway2;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Exception exc = (Exception) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                throw exc;
            }
            relayGateway = (RelayGateway) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        RelayPairing relayPairing = (RelayPairing) obj;
        try {
            this.relaySettings.save(relayPairing);
            return Unit.INSTANCE;
        } catch (Exception e) {
            NonCancellable nonCancellable = NonCancellable.INSTANCE;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(relayGateway, relayPairing, null);
            anonymousClass1.L$0 = e;
            anonymousClass1.label = 2;
            if (BuildersKt.withContext(nonCancellable, anonymousClass3, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.mcp.McpRuntime$pairRelay$3, reason: invalid class name */
    /* JADX INFO: compiled from: McpRuntime.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.mcp.McpRuntime$pairRelay$3", f = "McpRuntime.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ RelayPairing $paired;
        final /* synthetic */ RelayGateway $remote;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(RelayGateway relayGateway, RelayPairing relayPairing, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$remote = relayGateway;
            this.$paired = relayPairing;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$remote, this.$paired, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RelayGateway relayGateway = this.$remote;
                    RelayPairing relayPairing = this.$paired;
                    Result.Companion companion = Result.INSTANCE;
                    String deviceToken = relayPairing.getDeviceToken();
                    this.label = 1;
                    if (relayGateway.unpair(deviceToken, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }
    }

    public final void setRelayDeviceAccess(boolean on) {
        this.relaySettings.setDeviceAccess(on);
    }

    public final void setRelayEnabled(boolean on) {
        if (!on) {
            this.relayNetwork.stop();
            this.relay.stop();
        }
        try {
            this.relaySettings.setEnabled(on);
            if (!on) {
                apply();
            }
            if (on) {
            }
        } finally {
            if (!on) {
                apply();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object unpairRelay(Continuation<? super Unit> continuation) {
        C15351 c15351;
        if (continuation instanceof C15351) {
            c15351 = (C15351) continuation;
            if ((c15351.label & Integer.MIN_VALUE) != 0) {
                c15351.label -= Integer.MIN_VALUE;
            } else {
                c15351 = new C15351(continuation);
            }
        } else {
            c15351 = new C15351(continuation);
        }
        Object obj = c15351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15351.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            setRelayEnabled(false);
            RelayPairing relayPairingPairing = this.relaySettings.pairing();
            if (relayPairingPairing != null) {
                RelayGateway relayGateway = new RelayGateway(RelayGateway.Companion.parse$default(RelayGateway.INSTANCE, relayPairingPairing.getGateway(), false, 2, null), RelayGateway.INSTANCE.http());
                String deviceToken = relayPairingPairing.getDeviceToken();
                c15351.label = 1;
                if (relayGateway.unpair(deviceToken, c15351) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.relaySettings.clear();
        return Unit.INSTANCE;
    }

    public final McpModes.Listen listen() {
        return McpModes.INSTANCE.listen(this.settings.getEnabled().getValue().booleanValue(), this.usb.getEnabled().getValue().booleanValue());
    }

    public final void setEnabled(boolean on) {
        this.settings.setEnabled(on);
        apply();
    }

    public final void setUsbEnabled(boolean on) {
        if (on) {
            this.usb.enable();
        } else {
            this.usb.disable();
        }
        apply();
    }

    public final void setPort(int port) {
        this.settings.setPort(port);
        writeUsbScript();
        apply();
    }

    private final void apply() {
        if (getActive()) {
            ensureRunning();
        } else {
            this.context.stopService(new Intent(this.context, (Class<?>) McpService.class));
            this._state.setValue(McpServerState.Off.INSTANCE);
        }
    }

    public final void ensureRunning() {
        Object objM9749constructorimpl;
        if (!getActive() || FeatureFlags.INSTANCE.get(this.context).quitRequested()) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            McpRuntime mcpRuntime = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.context.startForegroundService(new Intent(this.context, (Class<?>) McpService.class)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaMcp", "could not start computer access service", thM9752exceptionOrNullimpl);
            MutableStateFlow<McpServerState> mutableStateFlow = this._state;
            String message = thM9752exceptionOrNullimpl.getMessage();
            if (message == null && (message = Reflection.getOrCreateKotlinClass(thM9752exceptionOrNullimpl.getClass()).getSimpleName()) == null) {
                message = "";
            }
            mutableStateFlow.setValue(new McpServerState.Failed(message));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f A[Catch: all -> 0x00f6, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0012, B:10:0x001a, B:12:0x001e, B:14:0x002f, B:15:0x0032, B:17:0x0036, B:18:0x003d, B:20:0x0042, B:22:0x0046, B:27:0x0051, B:33:0x0088, B:35:0x008e, B:36:0x0095, B:38:0x009e, B:40:0x00b0, B:42:0x00b8, B:47:0x00e1, B:43:0x00c3, B:44:0x00d3, B:32:0x007e, B:37:0x0099, B:29:0x0063), top: B:55:0x0001, inners: #1 }] */
    public final synchronized boolean sync$app_release() {
        Object objM9749constructorimpl;
        boolean z = false;
        if (FeatureFlags.INSTANCE.get(this.context).quitRequested()) {
            return false;
        }
        McpModes.Listen listen = listen();
        if (this.host != null) {
            if (this.hostListen == listen) {
                RemoteHost remoteHost = this.host;
                Intrinsics.checkNotNull(remoteHost);
                if (remoteHost.getBoundPort() != this.settings.getPortValue()) {
                    stopListener();
                }
            } else {
                stopListener();
            }
        }
        if (listen == McpModes.Listen.Off) {
            this._state.setValue(McpServerState.Off.INSTANCE);
        }
        boolean z2 = listen != McpModes.Listen.Off && (this.host != null || startServer(listen));
        if (z2 && this.usb.getEnabled().getValue().booleanValue()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                McpRuntime mcpRuntime = this;
                McpUsbSettings mcpUsbSettings = this.usb;
                RemoteHost remoteHost2 = this.host;
                Intrinsics.checkNotNull(remoteHost2);
                mcpUsbSettings.publish(remoteHost2.getBoundPort());
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaMcp", "cannot write USB connection info", thM9752exceptionOrNullimpl);
            }
            Result.m9748boximpl(objM9749constructorimpl);
        } else {
            this.usb.unpublish();
        }
        boolean enabled = this.relaySettings.getConfig().getValue().getEnabled();
        if (enabled) {
            RelayPairing relayPairingPairing = this.relaySettings.pairing();
            if (relayPairingPairing != null) {
                this.relayNetwork.start();
                this.relay.start(relayPairingPairing);
            } else {
                this.relayNetwork.stop();
                this.relay.stop();
                this.relaySettings.setEnabled(false);
            }
        } else {
            this.relayNetwork.stop();
            this.relay.stop();
        }
        if (z2 || (enabled && this.relaySettings.getConfig().getValue().getEnabled())) {
            z = true;
        }
        return z;
    }

    private final boolean startServer(McpModes.Listen want) {
        RemoteHost remoteHost = new RemoteHost(this.tasks, new Function0() { // from class: com.wangzan101.mika.mcp.McpRuntime$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return McpRuntime.startServer$lambda$11(this.f$0);
            }
        }, this.settings.getPortValue(), want == McpModes.Listen.PrivateNetworks, BuildConfig.VERSION_NAME, null, new Function1() { // from class: com.wangzan101.mika.mcp.McpRuntime$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRuntime.startServer$lambda$12((Throwable) obj);
            }
        }, new McpRuntime$startServer$h$3(this.usb), this.device.getAccess(), null, null, this.endpoints, 1568, null);
        try {
            remoteHost.start();
            this.host = remoteHost;
            this.hostListen = want;
            this._state.setValue(new McpServerState.Listening(remoteHost.getBoundPort()));
            return true;
        } catch (Exception e) {
            Log.w("MikaMcp", "could not listen on port " + this.settings.getPortValue(), e);
            MutableStateFlow<McpServerState> mutableStateFlow = this._state;
            String message = e.getMessage();
            if (message == null && (message = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName()) == null) {
                message = "";
            }
            mutableStateFlow.setValue(new McpServerState.Failed(message));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String startServer$lambda$11(McpRuntime mcpRuntime) {
        if (mcpRuntime.settings.getEnabled().getValue().booleanValue()) {
            return mcpRuntime.settings.token();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startServer$lambda$12(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.w("MikaMcp", "computer access server error", it);
        return Unit.INSTANCE;
    }

    public final synchronized void stopServer$app_release() {
        this.relayNetwork.stop();
        this.relay.stop();
        stopListener();
    }

    private final void stopListener() {
        RemoteHost remoteHost = this.host;
        if (remoteHost != null) {
            remoteHost.stop();
        }
        this.host = null;
        this.hostListen = McpModes.Listen.Off;
        if (this._state.getValue() instanceof McpServerState.Listening) {
            this._state.setValue(McpServerState.Off.INSTANCE);
        }
    }

    public final void writeUsbScript() {
        Object objM9749constructorimpl;
        File externalFilesDir = this.context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return;
        }
        File file = new File(externalFilesDir, McpUsb.SCRIPT);
        McpUsb mcpUsb = McpUsb.INSTANCE;
        Companion companion = INSTANCE;
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String strShortPath = companion.shortPath(absolutePath);
        String absolutePath2 = new File(externalFilesDir, HelperHandoff.USB_SCRIPT).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        String absolutePath3 = new File(externalFilesDir, McpUsb.INFO_FILE).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
        String strScript = mcpUsb.script(strShortPath, absolutePath2, absolutePath3, this.context.getPackageName() + "/" + McpService.class.getName(), McpModes.ACTION_USB_ON, McpModes.ACTION_USB_OFF, this.settings.getPortValue());
        try {
            Result.Companion companion2 = Result.INSTANCE;
            McpRuntime mcpRuntime = this;
            objM9749constructorimpl = Result.m9749constructorimpl(FilesKt.readText$default(file, null, 1, null));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        if (Intrinsics.areEqual(objM9749constructorimpl, strScript)) {
            return;
        }
        File file2 = new File(externalFilesDir, file.getName() + ".tmp");
        FilesKt.writeText$default(file2, strScript, null, 2, null);
        if (file2.renameTo(file)) {
            return;
        }
        file.delete();
        if (!file2.renameTo(file)) {
            throw new IllegalStateException("rename failed".toString());
        }
    }

    public final String usbCommand() {
        String absolutePath;
        File externalFilesDir = this.context.getExternalFilesDir(null);
        if (externalFilesDir == null || (absolutePath = new File(externalFilesDir, McpUsb.SCRIPT).getAbsolutePath()) == null) {
            absolutePath = "/storage/emulated/0/Android/data/" + this.context.getPackageName() + "/files/connect-computer.sh";
        }
        return "adb shell sh " + INSTANCE.shortPath(absolutePath);
    }

    public final String regenerateToken() {
        return this.settings.regenerate();
    }

    /* JADX INFO: compiled from: McpRuntime.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/mcp/McpRuntime$Companion;", "", "<init>", "()V", "TAG", "", "shortPath", "path", "addresses", "", ImagesContract.URL, "address", "port", "", "clientConfig", HelperHandoff.KEY_TOKEN, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String shortPath(String path) {
            return StringsKt.removePrefix(HelperHandoff.INSTANCE.usbCommand(path), (CharSequence) "adb shell sh ");
        }

        public final List<String> addresses() {
            Object objM9749constructorimpl;
            ArrayList arrayListEmptyList;
            Object objM9749constructorimpl2;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                if (networkInterfaces != null) {
                    ArrayList list = Collections.list(networkInterfaces);
                    Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                    arrayListEmptyList = list;
                } else {
                    arrayListEmptyList = null;
                }
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : arrayListEmptyList) {
                    NetworkInterface networkInterface = (NetworkInterface) obj;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(Boolean.valueOf(networkInterface.isUp() && !networkInterface.isLoopback()));
                    } catch (Throwable th) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                        objM9749constructorimpl2 = false;
                    }
                    if (((Boolean) objM9749constructorimpl2).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Enumeration<InetAddress> inetAddresses = ((NetworkInterface) it.next()).getInetAddresses();
                    Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
                    ArrayList list2 = Collections.list(inetAddresses);
                    Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
                    CollectionsKt.addAll(arrayList2, list2);
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (obj2 instanceof Inet4Address) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : arrayList3) {
                    Inet4Address inet4Address = (Inet4Address) obj3;
                    if (!inet4Address.isLoopbackAddress() && !inet4Address.isLinkLocalAddress() && RemoteAccess.INSTANCE.privateAddress(inet4Address)) {
                        arrayList4.add(obj3);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    String hostAddress = ((Inet4Address) it2.next()).getHostAddress();
                    if (hostAddress != null) {
                        arrayList5.add(hostAddress);
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(CollectionsKt.distinct(arrayList5));
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = listEmptyList;
            }
            return (List) objM9749constructorimpl;
        }

        public final String url(String address, int port) {
            Intrinsics.checkNotNullParameter(address, "address");
            return "http://" + address + ":" + port + McpRpc.PATH;
        }

        public final String clientConfig(String url, String token) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(token, "token");
            return StringsKt.trimIndent("\n            {\n              \"mcpServers\": {\n                \"mika\": {\n                  \"type\": \"http\",\n                  \"url\": \"" + url + "\",\n                  \"headers\": { \"Authorization\": \"Bearer " + token + "\" }\n                }\n              }\n            }\n        ");
        }
    }
}
