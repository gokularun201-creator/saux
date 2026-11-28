package com.wangzan101.mika.mcp.ui;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RelayState;
import com.wangzan101.mika.core.remote.RemoteActivity;
import com.wangzan101.mika.mcp.McpServerState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0012HÆ\u0003Ju\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00101\u001a\u00020\u00052\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\bHÖ\u0001J\t\u00104\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00065"}, d2 = {"Lcom/wangzan101/mika/mcp/ui/ComputerAccessUi;", "", "server", "Lcom/wangzan101/mika/mcp/McpServerState;", "networkEnabled", "", "usbEnabled", "port", "", MainScreenWatch.KEY_ACTIVITY, "Lcom/wangzan101/mika/core/remote/RemoteActivity;", "addresses", "", "", HelperHandoff.KEY_TOKEN, "usbCommand", "relayEnabled", "relayState", "Lcom/wangzan101/mika/core/remote/RelayState;", "<init>", "(Lcom/wangzan101/mika/mcp/McpServerState;ZZILcom/wangzan101/mika/core/remote/RemoteActivity;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/core/remote/RelayState;)V", "getServer", "()Lcom/wangzan101/mika/mcp/McpServerState;", "getNetworkEnabled", "()Z", "getUsbEnabled", "getPort", "()I", "getActivity", "()Lcom/wangzan101/mika/core/remote/RemoteActivity;", "getAddresses", "()Ljava/util/List;", "getToken", "()Ljava/lang/String;", "getUsbCommand", "getRelayEnabled", "getRelayState", "()Lcom/wangzan101/mika/core/remote/RelayState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ComputerAccessUi {
    public static final int $stable = 8;
    private final RemoteActivity activity;
    private final List<String> addresses;
    private final boolean networkEnabled;
    private final int port;
    private final boolean relayEnabled;
    private final RelayState relayState;
    private final McpServerState server;
    private final String token;
    private final String usbCommand;
    private final boolean usbEnabled;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final McpServerState getServer() {
        return this.server;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final RelayState getRelayState() {
        return this.relayState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getNetworkEnabled() {
        return this.networkEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUsbEnabled() {
        return this.usbEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RemoteActivity getActivity() {
        return this.activity;
    }

    public final List<String> component6() {
        return this.addresses;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUsbCommand() {
        return this.usbCommand;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getRelayEnabled() {
        return this.relayEnabled;
    }

    public final ComputerAccessUi copy(McpServerState server, boolean networkEnabled, boolean usbEnabled, int port, RemoteActivity activity, List<String> addresses, String token, String usbCommand, boolean relayEnabled, RelayState relayState) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        Intrinsics.checkNotNullParameter(usbCommand, "usbCommand");
        Intrinsics.checkNotNullParameter(relayState, "relayState");
        return new ComputerAccessUi(server, networkEnabled, usbEnabled, port, activity, addresses, token, usbCommand, relayEnabled, relayState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComputerAccessUi)) {
            return false;
        }
        ComputerAccessUi computerAccessUi = (ComputerAccessUi) other;
        return Intrinsics.areEqual(this.server, computerAccessUi.server) && this.networkEnabled == computerAccessUi.networkEnabled && this.usbEnabled == computerAccessUi.usbEnabled && this.port == computerAccessUi.port && Intrinsics.areEqual(this.activity, computerAccessUi.activity) && Intrinsics.areEqual(this.addresses, computerAccessUi.addresses) && Intrinsics.areEqual(this.token, computerAccessUi.token) && Intrinsics.areEqual(this.usbCommand, computerAccessUi.usbCommand) && this.relayEnabled == computerAccessUi.relayEnabled && this.relayState == computerAccessUi.relayState;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.server.hashCode() * 31) + Boolean.hashCode(this.networkEnabled)) * 31) + Boolean.hashCode(this.usbEnabled)) * 31) + Integer.hashCode(this.port)) * 31) + this.activity.hashCode()) * 31) + this.addresses.hashCode()) * 31;
        String str = this.token;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.usbCommand.hashCode()) * 31) + Boolean.hashCode(this.relayEnabled)) * 31) + this.relayState.hashCode();
    }

    public String toString() {
        return "ComputerAccessUi(server=" + this.server + ", networkEnabled=" + this.networkEnabled + ", usbEnabled=" + this.usbEnabled + ", port=" + this.port + ", activity=" + this.activity + ", addresses=" + this.addresses + ", token=" + this.token + ", usbCommand=" + this.usbCommand + ", relayEnabled=" + this.relayEnabled + ", relayState=" + this.relayState + ")";
    }

    public ComputerAccessUi(McpServerState server, boolean z, boolean z2, int i, RemoteActivity activity, List<String> addresses, String str, String usbCommand, boolean z3, RelayState relayState) {
        Intrinsics.checkNotNullParameter(server, "server");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        Intrinsics.checkNotNullParameter(usbCommand, "usbCommand");
        Intrinsics.checkNotNullParameter(relayState, "relayState");
        this.server = server;
        this.networkEnabled = z;
        this.usbEnabled = z2;
        this.port = i;
        this.activity = activity;
        this.addresses = addresses;
        this.token = str;
        this.usbCommand = usbCommand;
        this.relayEnabled = z3;
        this.relayState = relayState;
    }

    public final McpServerState getServer() {
        return this.server;
    }

    public final boolean getNetworkEnabled() {
        return this.networkEnabled;
    }

    public final boolean getUsbEnabled() {
        return this.usbEnabled;
    }

    public final int getPort() {
        return this.port;
    }

    public final RemoteActivity getActivity() {
        return this.activity;
    }

    public final List<String> getAddresses() {
        return this.addresses;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUsbCommand() {
        return this.usbCommand;
    }

    public final boolean getRelayEnabled() {
        return this.relayEnabled;
    }

    public /* synthetic */ ComputerAccessUi(McpServerState mcpServerState, boolean z, boolean z2, int i, RemoteActivity remoteActivity, List list, String str, String str2, boolean z3, RelayState relayState, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mcpServerState, z, z2, i, remoteActivity, list, str, str2, (i2 & 256) != 0 ? false : z3, (i2 & 512) != 0 ? RelayState.Off : relayState);
    }

    public final RelayState getRelayState() {
        return this.relayState;
    }
}
