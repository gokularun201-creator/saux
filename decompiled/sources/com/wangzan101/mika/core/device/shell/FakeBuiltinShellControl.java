package com.wangzan101.mika.core.device.shell;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: FakeBuiltinShellControl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010&\u001a\u00020'2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020'H\u0016J \u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020\u00172\b\u0010,\u001a\u0004\u0018\u00010-H\u0096@¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020'H\u0096@¢\u0006\u0002\u00100J\u000e\u00101\u001a\u00020'H\u0096@¢\u0006\u0002\u00100R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00062"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/FakeBuiltinShellControl;", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellControl;", "initial", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "pairingResult", "retryResult", "<init>", "(Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;)V", "getPairingResult", "()Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "setPairingResult", "(Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;)V", "getRetryResult", "setRetryResult", NotificationCompat.CATEGORY_STATUS, "Lkotlinx/coroutines/flow/MutableStateFlow;", "getStatus", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "pairingDiscovery", "Lcom/wangzan101/mika/core/device/shell/PairingDiscovery;", "getPairingDiscovery", "calls", "", "", "getCalls", "()Ljava/util/List;", "shizukuStart", "", "getShizukuStart", "()Z", "setShizukuStart", "(Z)V", NotificationCompat.CATEGORY_TRANSPORT, "Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "getTransport", "()Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "setTransport", "(Lcom/wangzan101/mika/core/device/shell/ShellTransport;)V", "selectTransport", "", "startDiscovery", "stopDiscovery", "startPairing", "code", "port", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retry", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unpair", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FakeBuiltinShellControl implements BuiltinShellControl {
    private final List<String> calls;
    private final MutableStateFlow<PairingDiscovery> pairingDiscovery;
    private BuiltinShellStatus pairingResult;
    private BuiltinShellStatus retryResult;
    private boolean shizukuStart;
    private final MutableStateFlow<BuiltinShellStatus> status;
    private ShellTransport transport;

    public FakeBuiltinShellControl() {
        this(null, null, null, 7, null);
    }

    public FakeBuiltinShellControl(BuiltinShellStatus initial, BuiltinShellStatus pairingResult, BuiltinShellStatus retryResult) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(pairingResult, "pairingResult");
        Intrinsics.checkNotNullParameter(retryResult, "retryResult");
        this.pairingResult = pairingResult;
        this.retryResult = retryResult;
        this.status = StateFlowKt.MutableStateFlow(initial);
        this.pairingDiscovery = StateFlowKt.MutableStateFlow(PairingDiscovery.Idle.INSTANCE);
        this.calls = new ArrayList();
        this.transport = ShellTransport.Auto;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public boolean getPaired() {
        return BuiltinShellControl.DefaultImpls.getPaired(this);
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public HelperRestart getRestart() {
        return BuiltinShellControl.DefaultImpls.getRestart(this);
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public boolean getRootStart() {
        return BuiltinShellControl.DefaultImpls.getRootStart(this);
    }

    public /* synthetic */ FakeBuiltinShellControl(BuiltinShellStatus.NotPaired notPaired, BuiltinShellStatus.Running running, BuiltinShellStatus.Running running2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BuiltinShellStatus.NotPaired.INSTANCE : notPaired, (i & 2) != 0 ? BuiltinShellStatus.Running.INSTANCE : running, (i & 4) != 0 ? BuiltinShellStatus.Running.INSTANCE : running2);
    }

    public final BuiltinShellStatus getPairingResult() {
        return this.pairingResult;
    }

    public final void setPairingResult(BuiltinShellStatus builtinShellStatus) {
        Intrinsics.checkNotNullParameter(builtinShellStatus, "<set-?>");
        this.pairingResult = builtinShellStatus;
    }

    public final BuiltinShellStatus getRetryResult() {
        return this.retryResult;
    }

    public final void setRetryResult(BuiltinShellStatus builtinShellStatus) {
        Intrinsics.checkNotNullParameter(builtinShellStatus, "<set-?>");
        this.retryResult = builtinShellStatus;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public MutableStateFlow<BuiltinShellStatus> getStatus() {
        return this.status;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public MutableStateFlow<PairingDiscovery> getPairingDiscovery() {
        return this.pairingDiscovery;
    }

    public final List<String> getCalls() {
        return this.calls;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public boolean getShizukuStart() {
        return this.shizukuStart;
    }

    public void setShizukuStart(boolean z) {
        this.shizukuStart = z;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public ShellTransport getTransport() {
        return this.transport;
    }

    public void setTransport(ShellTransport shellTransport) {
        Intrinsics.checkNotNullParameter(shellTransport, "<set-?>");
        this.transport = shellTransport;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public void selectTransport(ShellTransport transport) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        this.calls.add("transport=" + transport);
        setTransport(transport);
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public void startDiscovery() {
        this.calls.add("discover");
        if (Intrinsics.areEqual(getPairingDiscovery().getValue(), PairingDiscovery.Idle.INSTANCE)) {
            getPairingDiscovery().setValue(PairingDiscovery.Searching.INSTANCE);
        }
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public void stopDiscovery() {
        this.calls.add("stopDiscovery");
        getPairingDiscovery().setValue(PairingDiscovery.Idle.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public Object startPairing(String str, Integer num, Continuation<? super Unit> continuation) {
        String str2;
        List<String> list = this.calls;
        if (num != null) {
            str2 = StringUtils.SPACE + num.intValue();
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        list.add("pair " + str + str2);
        getStatus().setValue(BuiltinShellStatus.Connecting.INSTANCE);
        getStatus().setValue(this.pairingResult);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public Object retry(Continuation<? super Unit> continuation) {
        this.calls.add("retry");
        getStatus().setValue(BuiltinShellStatus.Connecting.INSTANCE);
        getStatus().setValue(this.retryResult);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.device.shell.BuiltinShellControl
    public Object unpair(Continuation<? super Unit> continuation) {
        this.calls.add("unpair");
        getStatus().setValue(BuiltinShellStatus.NotPaired.INSTANCE);
        return Unit.INSTANCE;
    }
}
