package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.calls.PhoneCallPort;
import com.wangzan101.mika.core.device.DeviceAccess;
import com.wangzan101.mika.core.mcp.McpRpc;
import com.wangzan101.mika.core.mcp.McpTaskTools;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RemoteEndpoints.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020&J\u001a\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0018j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteEndpoints;", "", "tasks", "Lcom/wangzan101/mika/core/remote/RemoteTasks;", "serverVersion", "", "clock", "Lkotlin/Function0;", "", "device", "Lcom/wangzan101/mika/core/device/DeviceAccess;", "history", "Lcom/wangzan101/mika/core/remote/RemoteHistory;", "records", "Lcom/wangzan101/mika/core/remote/RunExportSource;", "calls", "Lcom/wangzan101/mika/core/calls/PhoneCallPort;", "companion", "Lcom/wangzan101/mika/core/remote/RemoteCompanion;", "<init>", "(Lcom/wangzan101/mika/core/remote/RemoteTasks;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/device/DeviceAccess;Lcom/wangzan101/mika/core/remote/RemoteHistory;Lcom/wangzan101/mika/core/remote/RunExportSource;Lcom/wangzan101/mika/core/calls/PhoneCallPort;Lcom/wangzan101/mika/core/remote/RemoteCompanion;)V", "companionApi", "Lcom/wangzan101/mika/core/remote/CompanionApi;", "clients", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/remote/RemoteActivity;", MainScreenWatch.KEY_ACTIVITY, "Lkotlinx/coroutines/flow/StateFlow;", "getActivity", "()Lkotlinx/coroutines/flow/StateFlow;", "handle", "Lcom/wangzan101/mika/core/remote/HttpResponse;", "req", "Lcom/wangzan101/mika/core/remote/HttpRequest;", "deviceAccess", "", "historyAccess", "seen", "", "remote", "Ljava/net/InetAddress;", "name", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteEndpoints {
    private final StateFlow<RemoteActivity> activity;
    private final PhoneCallPort calls;
    private final LinkedHashMap<String, Long> clients;
    private final Function0<Long> clock;
    private final RemoteCompanion companion;
    private final CompanionApi companionApi;
    private final DeviceAccess device;
    private final RemoteHistory history;
    private final MutableStateFlow<RemoteActivity> mutable;
    private final RunExportSource records;
    private final String serverVersion;
    private final RemoteTasks tasks;

    public RemoteEndpoints(RemoteTasks tasks, String serverVersion, Function0<Long> clock, DeviceAccess deviceAccess, RemoteHistory remoteHistory, RunExportSource runExportSource, PhoneCallPort phoneCallPort, RemoteCompanion remoteCompanion) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(serverVersion, "serverVersion");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.tasks = tasks;
        this.serverVersion = serverVersion;
        this.clock = clock;
        this.device = deviceAccess;
        this.history = remoteHistory;
        this.records = runExportSource;
        this.calls = phoneCallPort;
        this.companion = remoteCompanion;
        this.companionApi = remoteCompanion != null ? new CompanionApi(remoteCompanion) : null;
        this.clients = new LinkedHashMap<>();
        MutableStateFlow<RemoteActivity> MutableStateFlow = StateFlowKt.MutableStateFlow(new RemoteActivity(0, null, 3, null));
        this.mutable = MutableStateFlow;
        this.activity = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.remote.RemoteEndpoints$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteEndpoints.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ RemoteEndpoints(RemoteTasks remoteTasks, String str, Function0 function0, DeviceAccess deviceAccess, RemoteHistory remoteHistory, RunExportSource runExportSource, PhoneCallPort phoneCallPort, RemoteCompanion remoteCompanion, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTasks, str, (i & 4) != 0 ? AnonymousClass1.INSTANCE : function0, (i & 8) != 0 ? null : deviceAccess, (i & 16) != 0 ? null : remoteHistory, (i & 32) != 0 ? null : runExportSource, (i & 64) != 0 ? null : phoneCallPort, (i & 128) != 0 ? null : remoteCompanion);
    }

    public final StateFlow<RemoteActivity> getActivity() {
        return this.activity;
    }

    public static /* synthetic */ HttpResponse handle$default(RemoteEndpoints remoteEndpoints, HttpRequest httpRequest, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return remoteEndpoints.handle(httpRequest, z, z2);
    }

    public final HttpResponse handle(HttpRequest req, boolean deviceAccess, boolean historyAccess) {
        Intrinsics.checkNotNullParameter(req, "req");
        String accessOwner = req.getAccessOwner();
        if (accessOwner == null) {
            accessOwner = "relay";
        }
        RemoteTasks remoteTasksScope = this.tasks.scope(accessOwner);
        RunExportSource runExportSource = this.records;
        RemoteTaskService remoteTaskService = new RemoteTaskService(remoteTasksScope, 0L, runExportSource != null ? runExportSource.scope(accessOwner) : null, 2, null);
        DeviceAccess deviceAccess2 = this.device;
        if (!deviceAccess) {
            deviceAccess2 = null;
        }
        PhoneCallPort phoneCallPort = this.calls;
        if (!deviceAccess) {
            phoneCallPort = null;
        }
        McpRpc mcpRpc = new McpRpc(new McpTaskTools(remoteTaskService, deviceAccess2, phoneCallPort), this.serverVersion, new Function2() { // from class: com.wangzan101.mika.core.remote.RemoteEndpoints$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RemoteEndpoints.handle$lambda$2(this.f$0, (InetAddress) obj, (String) obj2);
            }
        });
        if (Intrinsics.areEqual(req.getPath(), McpRpc.PATH)) {
            return mcpRpc.handle(req);
        }
        if (Intrinsics.areEqual(req.getPath(), RemoteTaskApi.ROOT) || StringsKt.startsWith$default(req.getPath(), "/api/v1/", false, 2, (Object) null)) {
            InetAddress remote = req.getRemote();
            String strHeader = req.header("x-mika-client");
            seen(remote, strHeader != null ? StringsKt.take(strHeader, 64) : null);
            if (this.companionApi == null || !CompanionApi.INSTANCE.owns(req.getPath())) {
                return new RemoteTaskApi(remoteTaskService, this.serverVersion, deviceAccess ? this.device : null, historyAccess ? this.history : null, this.companion != null).handle(req);
            }
            return this.companionApi.handle(req);
        }
        return RemoteTaskApi.Companion.error$default(RemoteTaskApi.INSTANCE, 404, "not_found", "No such endpoint", null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handle$lambda$2(RemoteEndpoints remoteEndpoints, InetAddress remote, String str) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        remoteEndpoints.seen(remote, str);
        return Unit.INSTANCE;
    }

    private final void seen(InetAddress remote, String name) {
        String string;
        StringBuilder sbAppend;
        final long jLongValue = this.clock.invoke().longValue();
        synchronized (this) {
            String hostAddress = remote.getHostAddress();
            if (hostAddress == null) {
                hostAddress = "?";
            }
            if (name != null) {
                sbAppend = new StringBuilder().append(hostAddress).append("|").append(name);
            } else {
                Set<String> setKeySet = this.clients.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                Object obj = null;
                for (Object obj2 : setKeySet) {
                    String str = (String) obj2;
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.startsWith$default(str, hostAddress + "|", false, 2, (Object) null)) {
                        obj = obj2;
                    }
                }
                String str2 = (String) obj;
                if (str2 == null) {
                    sbAppend = new StringBuilder().append(hostAddress).append("|");
                } else {
                    string = str2;
                }
                this.clients.remove(string);
                this.clients.put(string, Long.valueOf(jLongValue));
                Set<Map.Entry<String, Long>> setEntrySet = this.clients.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                CollectionsKt.removeAll(setEntrySet, new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteEndpoints$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return Boolean.valueOf(RemoteEndpoints.seen$lambda$7$lambda$6(jLongValue, (Map.Entry) obj3));
                    }
                });
                this.mutable.setValue(new RemoteActivity(this.clients.size(), Long.valueOf(jLongValue)));
                Unit unit = Unit.INSTANCE;
            }
            string = sbAppend.toString();
            this.clients.remove(string);
            this.clients.put(string, Long.valueOf(jLongValue));
            Set<Map.Entry<String, Long>> setEntrySet2 = this.clients.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            CollectionsKt.removeAll(setEntrySet2, new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteEndpoints$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return Boolean.valueOf(RemoteEndpoints.seen$lambda$7$lambda$6(jLongValue, (Map.Entry) obj3));
                }
            });
            this.mutable.setValue(new RemoteActivity(this.clients.size(), Long.valueOf(jLongValue)));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean seen$lambda$7$lambda$6(long j, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object value = it.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        return j - ((Number) value).longValue() > 600000;
    }
}
