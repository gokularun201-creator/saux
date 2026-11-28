package com.wangzan101.mika.about;

import com.wangzan101.mika.core.device.shell.PairingDiscovery;
import com.wangzan101.mika.core.device.shell.SetupInputs;
import com.wangzan101.mika.core.device.shell.SetupStep;
import com.wangzan101.mika.settings.AccessibilityState;
import com.wangzan101.mika.settings.SystemStatus;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsCollector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001aT\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0006¨\u0006\u000f"}, d2 = {"setupInputs", "Lcom/wangzan101/mika/core/device/shell/SetupInputs;", "Lcom/wangzan101/mika/settings/SystemStatus;", "discovery", "Lcom/wangzan101/mika/core/device/shell/PairingDiscovery;", "repair", "", "accessibilitySkipped", "confirmed", "", "Lcom/wangzan101/mika/core/device/shell/SetupStep;", "revisit", "stalledMs", "", "usbAsked", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DiagnosticsCollectorKt {
    public static final SetupInputs setupInputs(SystemStatus systemStatus, PairingDiscovery discovery, boolean z, boolean z2, Set<? extends SetupStep> confirmed, SetupStep setupStep, long j, boolean z3) {
        Intrinsics.checkNotNullParameter(systemStatus, "<this>");
        Intrinsics.checkNotNullParameter(discovery, "discovery");
        Intrinsics.checkNotNullParameter(confirmed, "confirmed");
        return new SetupInputs(systemStatus.getDeveloperOptions(), Boolean.valueOf(systemStatus.getWirelessDebugging()), systemStatus.getBuiltinShell(), discovery, systemStatus.getNotificationsAllowed(), systemStatus.getPairingChannel(), z, systemStatus.getUsbDebugging(), systemStatus.getAccessibility() == AccessibilityState.On, z2, systemStatus.getRestrictedSettings(), confirmed, setupStep, systemStatus.getWirelessDebuggingMissing(), j, z3, systemStatus.getHelperRestart(), systemStatus.getDeveloperSettingsMissing());
    }
}
