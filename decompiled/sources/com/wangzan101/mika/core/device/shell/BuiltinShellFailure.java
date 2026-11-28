package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: BuiltinShell.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/BuiltinShellFailure;", "", "defaultFix", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellFix;", "duringPairing", "", "<init>", "(Ljava/lang/String;ILcom/wangzan101/mika/core/device/shell/BuiltinShellFix;Z)V", "getDefaultFix", "()Lcom/wangzan101/mika/core/device/shell/BuiltinShellFix;", "getDuringPairing", "()Z", "WrongCode", "PairingWindowClosed", "NoWifi", "WifiNotAllowed", "ConnectFailed", "NotLocal", "AuthorizationRevoked", "KeyUnreadable", "HelperStartFailed", "UsbHelperStopped", "RootDenied", "RootNoAnswer", "RootUnavailable", "RootNoShellUid", "ShizukuNotInstalled", "ShizukuNotRunning", "ShizukuPermissionNeeded", "ShizukuBindFailed", "Unknown", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BuiltinShellFailure {
    WrongCode(BuiltinShellFix.RePair, true),
    PairingWindowClosed(BuiltinShellFix.RePair, true),
    NoWifi(BuiltinShellFix.OpenWifi, false),
    WifiNotAllowed(BuiltinShellFix.OpenWirelessDebugging, false),
    ConnectFailed(BuiltinShellFix.Retry, false),
    NotLocal(BuiltinShellFix.Retry, false),
    AuthorizationRevoked(BuiltinShellFix.RePair, false),
    KeyUnreadable(BuiltinShellFix.RePair, false),
    HelperStartFailed(BuiltinShellFix.Retry, false),
    UsbHelperStopped(BuiltinShellFix.RunUsbCommand, false),
    RootDenied(BuiltinShellFix.Retry, false),
    RootNoAnswer(BuiltinShellFix.Retry, false),
    RootUnavailable(BuiltinShellFix.RePair, false),
    RootNoShellUid(BuiltinShellFix.RePair, false),
    ShizukuNotInstalled(BuiltinShellFix.Retry, false),
    ShizukuNotRunning(BuiltinShellFix.Retry, false),
    ShizukuPermissionNeeded(BuiltinShellFix.Retry, false),
    ShizukuBindFailed(BuiltinShellFix.Retry, false),
    Unknown(BuiltinShellFix.Retry, false);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final BuiltinShellFix defaultFix;
    private final boolean duringPairing;

    public static EnumEntries<BuiltinShellFailure> getEntries() {
        return $ENTRIES;
    }

    BuiltinShellFailure(BuiltinShellFix builtinShellFix, boolean z) {
        this.defaultFix = builtinShellFix;
        this.duringPairing = z;
    }

    public final BuiltinShellFix getDefaultFix() {
        return this.defaultFix;
    }

    public final boolean getDuringPairing() {
        return this.duringPairing;
    }
}
