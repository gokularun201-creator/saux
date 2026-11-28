package com.wangzan101.mika.mcp;

import com.wangzan101.mika.core.remote.RemoteOwnership;
import com.wangzan101.mika.settings.McpSettings;
import com.wangzan101.mika.settings.McpUsbSettings;
import com.wangzan101.mika.settings.RelaySettings;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpModes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ,\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/mcp/McpModes;", "", "<init>", "()V", "ACTION_USB_ON", "", "ACTION_USB_OFF", "ACTION_TURN_OFF", "listen", "Lcom/wangzan101/mika/mcp/McpModes$Listen;", "network", "", RemoteOwnership.USB, "apply", "", "action", "Lcom/wangzan101/mika/settings/McpSettings;", "Lcom/wangzan101/mika/settings/McpUsbSettings;", "relay", "Lcom/wangzan101/mika/settings/RelaySettings;", "Listen", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpModes {
    public static final int $stable = 0;
    public static final String ACTION_TURN_OFF = "com.wangzan101.mika.mcp.TURN_OFF";
    public static final String ACTION_USB_OFF = "com.wangzan101.mika.mcp.USB_OFF";
    public static final String ACTION_USB_ON = "com.wangzan101.mika.mcp.USB_ON";
    public static final McpModes INSTANCE = new McpModes();

    /* JADX INFO: compiled from: McpModes.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/mcp/McpModes$Listen;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "LoopbackOnly", "PrivateNetworks", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Listen {
        Off,
        LoopbackOnly,
        PrivateNetworks;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Listen> getEntries() {
            return $ENTRIES;
        }
    }

    private McpModes() {
    }

    public final Listen listen(boolean network, boolean usb) {
        if (network) {
            return Listen.PrivateNetworks;
        }
        if (usb) {
            return Listen.LoopbackOnly;
        }
        return Listen.Off;
    }

    public static /* synthetic */ void apply$default(McpModes mcpModes, String str, McpSettings mcpSettings, McpUsbSettings mcpUsbSettings, RelaySettings relaySettings, int i, Object obj) {
        if ((i & 8) != 0) {
            relaySettings = null;
        }
        mcpModes.apply(str, mcpSettings, mcpUsbSettings, relaySettings);
    }

    public final void apply(String action, McpSettings network, McpUsbSettings usb, RelaySettings relay) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(usb, "usb");
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -675034697) {
                if (action.equals(ACTION_USB_ON)) {
                    usb.enable();
                    return;
                }
                return;
            }
            if (iHashCode != 306761322) {
                if (iHashCode == 548760695 && action.equals(ACTION_USB_OFF)) {
                    usb.disable();
                    return;
                }
                return;
            }
            if (action.equals(ACTION_TURN_OFF)) {
                try {
                    network.setEnabled(false);
                    try {
                        usb.disable();
                    } finally {
                        if (relay != null) {
                            relay.setEnabled(false);
                        }
                    }
                } catch (Throwable th) {
                    try {
                        usb.disable();
                        throw th;
                    } finally {
                        if (relay != null) {
                            relay.setEnabled(false);
                        }
                    }
                }
            }
        }
    }
}
