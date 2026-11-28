package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.HelperRestart;
import com.wangzan101.mika.core.device.shell.PairingChannelHealth;
import com.wangzan101.mika.core.device.shell.ShellTransport;
import com.wangzan101.mika.core.device.shell.ShizukuPlatformState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Prerequisites.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\"J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0007HÆ\u0003J\t\u0010I\u001a\u00020\tHÆ\u0003J\t\u0010J\u001a\u00020\tHÆ\u0003J\t\u0010K\u001a\u00020\tHÆ\u0003J\t\u0010L\u001a\u00020\rHÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00100J\t\u0010P\u001a\u00020\tHÆ\u0003J\t\u0010Q\u001a\u00020\tHÆ\u0003J\t\u0010R\u001a\u00020\tHÆ\u0003J\t\u0010S\u001a\u00020\tHÆ\u0003J\t\u0010T\u001a\u00020\tHÆ\u0003J\t\u0010U\u001a\u00020\tHÆ\u0003J\t\u0010V\u001a\u00020\tHÆ\u0003J\t\u0010W\u001a\u00020\u0019HÆ\u0003J\t\u0010X\u001a\u00020\tHÆ\u0003J\t\u0010Y\u001a\u00020\u001cHÆ\u0003J\t\u0010Z\u001a\u00020\u001eHÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010CJ\t\u0010\\\u001a\u00020\tHÆ\u0003Jü\u0001\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010 \u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010^J\u0013\u0010_\u001a\u00020\t2\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010a\u001a\u00020\u0003HÖ\u0001J\t\u0010b\u001a\u00020cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00101\u001a\u0004\b2\u00100R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00101\u001a\u0004\b3\u00100R\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010*R\u0011\u0010\u0015\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b9\u0010*R\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b:\u0010*R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u001a\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b=\u0010*R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0015\u0010\u001f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010D\u001a\u0004\bB\u0010CR\u0011\u0010 \u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bE\u0010*¨\u0006d"}, d2 = {"Lcom/wangzan101/mika/settings/SystemStatus;", "", "sdkInt", "", "builtinShell", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "accessibility", "Lcom/wangzan101/mika/settings/AccessibilityState;", "notificationsAllowed", "", "attentionLowered", "resultLowered", "pairingChannel", "Lcom/wangzan101/mika/core/device/shell/PairingChannelHealth;", "attentionImportance", "resultImportance", "progressImportance", "developerOptions", "wirelessDebugging", "wirelessDebuggingMissing", "developerSettingsMissing", "usbDebugging", "rootStart", "restrictedSettings", "helperRestart", "Lcom/wangzan101/mika/core/device/shell/HelperRestart;", "userLocked", "shellTransport", "Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "shizuku", "Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;", "wirelessPaired", "shizukuStart", "<init>", "(ILcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;Lcom/wangzan101/mika/settings/AccessibilityState;ZZZLcom/wangzan101/mika/core/device/shell/PairingChannelHealth;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZZZZZZZLcom/wangzan101/mika/core/device/shell/HelperRestart;ZLcom/wangzan101/mika/core/device/shell/ShellTransport;Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;Ljava/lang/Boolean;Z)V", "getSdkInt", "()I", "getBuiltinShell", "()Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "getAccessibility", "()Lcom/wangzan101/mika/settings/AccessibilityState;", "getNotificationsAllowed", "()Z", "getAttentionLowered", "getResultLowered", "getPairingChannel", "()Lcom/wangzan101/mika/core/device/shell/PairingChannelHealth;", "getAttentionImportance", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getResultImportance", "getProgressImportance", "getDeveloperOptions", "getWirelessDebugging", "getWirelessDebuggingMissing", "getDeveloperSettingsMissing", "getUsbDebugging", "getRootStart", "getRestrictedSettings", "getHelperRestart", "()Lcom/wangzan101/mika/core/device/shell/HelperRestart;", "getUserLocked", "getShellTransport", "()Lcom/wangzan101/mika/core/device/shell/ShellTransport;", "getShizuku", "()Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;", "getWirelessPaired", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShizukuStart", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(ILcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;Lcom/wangzan101/mika/settings/AccessibilityState;ZZZLcom/wangzan101/mika/core/device/shell/PairingChannelHealth;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZZZZZZZLcom/wangzan101/mika/core/device/shell/HelperRestart;ZLcom/wangzan101/mika/core/device/shell/ShellTransport;Lcom/wangzan101/mika/core/device/shell/ShizukuPlatformState;Ljava/lang/Boolean;Z)Lcom/wangzan101/mika/settings/SystemStatus;", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SystemStatus {
    public static final int $stable = 8;
    private final AccessibilityState accessibility;
    private final Integer attentionImportance;
    private final boolean attentionLowered;
    private final BuiltinShellStatus builtinShell;
    private final boolean developerOptions;
    private final boolean developerSettingsMissing;
    private final HelperRestart helperRestart;
    private final boolean notificationsAllowed;
    private final PairingChannelHealth pairingChannel;
    private final Integer progressImportance;
    private final boolean restrictedSettings;
    private final Integer resultImportance;
    private final boolean resultLowered;
    private final boolean rootStart;
    private final int sdkInt;
    private final ShellTransport shellTransport;
    private final ShizukuPlatformState shizuku;
    private final boolean shizukuStart;
    private final boolean usbDebugging;
    private final boolean userLocked;
    private final boolean wirelessDebugging;
    private final boolean wirelessDebuggingMissing;
    private final Boolean wirelessPaired;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSdkInt() {
        return this.sdkInt;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getProgressImportance() {
        return this.progressImportance;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getDeveloperOptions() {
        return this.developerOptions;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getWirelessDebuggingMissing() {
        return this.wirelessDebuggingMissing;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getDeveloperSettingsMissing() {
        return this.developerSettingsMissing;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getUsbDebugging() {
        return this.usbDebugging;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getRootStart() {
        return this.rootStart;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getRestrictedSettings() {
        return this.restrictedSettings;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final HelperRestart getHelperRestart() {
        return this.helperRestart;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getUserLocked() {
        return this.userLocked;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BuiltinShellStatus getBuiltinShell() {
        return this.builtinShell;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final ShellTransport getShellTransport() {
        return this.shellTransport;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final ShizukuPlatformState getShizuku() {
        return this.shizuku;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Boolean getWirelessPaired() {
        return this.wirelessPaired;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getShizukuStart() {
        return this.shizukuStart;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AccessibilityState getAccessibility() {
        return this.accessibility;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getNotificationsAllowed() {
        return this.notificationsAllowed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAttentionLowered() {
        return this.attentionLowered;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getResultLowered() {
        return this.resultLowered;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PairingChannelHealth getPairingChannel() {
        return this.pairingChannel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getAttentionImportance() {
        return this.attentionImportance;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getResultImportance() {
        return this.resultImportance;
    }

    public final SystemStatus copy(int sdkInt, BuiltinShellStatus builtinShell, AccessibilityState accessibility, boolean notificationsAllowed, boolean attentionLowered, boolean resultLowered, PairingChannelHealth pairingChannel, Integer attentionImportance, Integer resultImportance, Integer progressImportance, boolean developerOptions, boolean wirelessDebugging, boolean wirelessDebuggingMissing, boolean developerSettingsMissing, boolean usbDebugging, boolean rootStart, boolean restrictedSettings, HelperRestart helperRestart, boolean userLocked, ShellTransport shellTransport, ShizukuPlatformState shizuku, Boolean wirelessPaired, boolean shizukuStart) {
        Intrinsics.checkNotNullParameter(builtinShell, "builtinShell");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(pairingChannel, "pairingChannel");
        Intrinsics.checkNotNullParameter(helperRestart, "helperRestart");
        Intrinsics.checkNotNullParameter(shellTransport, "shellTransport");
        Intrinsics.checkNotNullParameter(shizuku, "shizuku");
        return new SystemStatus(sdkInt, builtinShell, accessibility, notificationsAllowed, attentionLowered, resultLowered, pairingChannel, attentionImportance, resultImportance, progressImportance, developerOptions, wirelessDebugging, wirelessDebuggingMissing, developerSettingsMissing, usbDebugging, rootStart, restrictedSettings, helperRestart, userLocked, shellTransport, shizuku, wirelessPaired, shizukuStart);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemStatus)) {
            return false;
        }
        SystemStatus systemStatus = (SystemStatus) other;
        return this.sdkInt == systemStatus.sdkInt && Intrinsics.areEqual(this.builtinShell, systemStatus.builtinShell) && this.accessibility == systemStatus.accessibility && this.notificationsAllowed == systemStatus.notificationsAllowed && this.attentionLowered == systemStatus.attentionLowered && this.resultLowered == systemStatus.resultLowered && this.pairingChannel == systemStatus.pairingChannel && Intrinsics.areEqual(this.attentionImportance, systemStatus.attentionImportance) && Intrinsics.areEqual(this.resultImportance, systemStatus.resultImportance) && Intrinsics.areEqual(this.progressImportance, systemStatus.progressImportance) && this.developerOptions == systemStatus.developerOptions && this.wirelessDebugging == systemStatus.wirelessDebugging && this.wirelessDebuggingMissing == systemStatus.wirelessDebuggingMissing && this.developerSettingsMissing == systemStatus.developerSettingsMissing && this.usbDebugging == systemStatus.usbDebugging && this.rootStart == systemStatus.rootStart && this.restrictedSettings == systemStatus.restrictedSettings && this.helperRestart == systemStatus.helperRestart && this.userLocked == systemStatus.userLocked && this.shellTransport == systemStatus.shellTransport && Intrinsics.areEqual(this.shizuku, systemStatus.shizuku) && Intrinsics.areEqual(this.wirelessPaired, systemStatus.wirelessPaired) && this.shizukuStart == systemStatus.shizukuStart;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Integer.hashCode(this.sdkInt) * 31) + this.builtinShell.hashCode()) * 31) + this.accessibility.hashCode()) * 31) + Boolean.hashCode(this.notificationsAllowed)) * 31) + Boolean.hashCode(this.attentionLowered)) * 31) + Boolean.hashCode(this.resultLowered)) * 31) + this.pairingChannel.hashCode()) * 31;
        Integer num = this.attentionImportance;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.resultImportance;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.progressImportance;
        int iHashCode4 = (((((((((((((((((((((((iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31) + Boolean.hashCode(this.developerOptions)) * 31) + Boolean.hashCode(this.wirelessDebugging)) * 31) + Boolean.hashCode(this.wirelessDebuggingMissing)) * 31) + Boolean.hashCode(this.developerSettingsMissing)) * 31) + Boolean.hashCode(this.usbDebugging)) * 31) + Boolean.hashCode(this.rootStart)) * 31) + Boolean.hashCode(this.restrictedSettings)) * 31) + this.helperRestart.hashCode()) * 31) + Boolean.hashCode(this.userLocked)) * 31) + this.shellTransport.hashCode()) * 31) + this.shizuku.hashCode()) * 31;
        Boolean bool = this.wirelessPaired;
        return ((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31) + Boolean.hashCode(this.shizukuStart);
    }

    public String toString() {
        return "SystemStatus(sdkInt=" + this.sdkInt + ", builtinShell=" + this.builtinShell + ", accessibility=" + this.accessibility + ", notificationsAllowed=" + this.notificationsAllowed + ", attentionLowered=" + this.attentionLowered + ", resultLowered=" + this.resultLowered + ", pairingChannel=" + this.pairingChannel + ", attentionImportance=" + this.attentionImportance + ", resultImportance=" + this.resultImportance + ", progressImportance=" + this.progressImportance + ", developerOptions=" + this.developerOptions + ", wirelessDebugging=" + this.wirelessDebugging + ", wirelessDebuggingMissing=" + this.wirelessDebuggingMissing + ", developerSettingsMissing=" + this.developerSettingsMissing + ", usbDebugging=" + this.usbDebugging + ", rootStart=" + this.rootStart + ", restrictedSettings=" + this.restrictedSettings + ", helperRestart=" + this.helperRestart + ", userLocked=" + this.userLocked + ", shellTransport=" + this.shellTransport + ", shizuku=" + this.shizuku + ", wirelessPaired=" + this.wirelessPaired + ", shizukuStart=" + this.shizukuStart + ")";
    }

    public SystemStatus(int i, BuiltinShellStatus builtinShell, AccessibilityState accessibility, boolean z, boolean z2, boolean z3, PairingChannelHealth pairingChannel, Integer num, Integer num2, Integer num3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, HelperRestart helperRestart, boolean z11, ShellTransport shellTransport, ShizukuPlatformState shizuku, Boolean bool, boolean z12) {
        Intrinsics.checkNotNullParameter(builtinShell, "builtinShell");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(pairingChannel, "pairingChannel");
        Intrinsics.checkNotNullParameter(helperRestart, "helperRestart");
        Intrinsics.checkNotNullParameter(shellTransport, "shellTransport");
        Intrinsics.checkNotNullParameter(shizuku, "shizuku");
        this.sdkInt = i;
        this.builtinShell = builtinShell;
        this.accessibility = accessibility;
        this.notificationsAllowed = z;
        this.attentionLowered = z2;
        this.resultLowered = z3;
        this.pairingChannel = pairingChannel;
        this.attentionImportance = num;
        this.resultImportance = num2;
        this.progressImportance = num3;
        this.developerOptions = z4;
        this.wirelessDebugging = z5;
        this.wirelessDebuggingMissing = z6;
        this.developerSettingsMissing = z7;
        this.usbDebugging = z8;
        this.rootStart = z9;
        this.restrictedSettings = z10;
        this.helperRestart = helperRestart;
        this.userLocked = z11;
        this.shellTransport = shellTransport;
        this.shizuku = shizuku;
        this.wirelessPaired = bool;
        this.shizukuStart = z12;
    }

    public final int getSdkInt() {
        return this.sdkInt;
    }

    public final BuiltinShellStatus getBuiltinShell() {
        return this.builtinShell;
    }

    public final AccessibilityState getAccessibility() {
        return this.accessibility;
    }

    public final boolean getNotificationsAllowed() {
        return this.notificationsAllowed;
    }

    public final boolean getAttentionLowered() {
        return this.attentionLowered;
    }

    public final boolean getResultLowered() {
        return this.resultLowered;
    }

    public /* synthetic */ SystemStatus(int i, BuiltinShellStatus builtinShellStatus, AccessibilityState accessibilityState, boolean z, boolean z2, boolean z3, PairingChannelHealth pairingChannelHealth, Integer num, Integer num2, Integer num3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, HelperRestart helperRestart, boolean z11, ShellTransport shellTransport, ShizukuPlatformState shizukuPlatformState, Boolean bool, boolean z12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, builtinShellStatus, accessibilityState, z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3, (i2 & 64) != 0 ? PairingChannelHealth.Ready : pairingChannelHealth, (i2 & 128) != 0 ? null : num, (i2 & 256) != 0 ? null : num2, (i2 & 512) != 0 ? null : num3, (i2 & 1024) != 0 ? false : z4, (i2 & 2048) != 0 ? false : z5, (i2 & 4096) != 0 ? false : z6, (i2 & 8192) != 0 ? false : z7, (i2 & 16384) != 0 ? true : z8, (32768 & i2) != 0 ? false : z9, (65536 & i2) != 0 ? false : z10, (131072 & i2) != 0 ? HelperRestart.None : helperRestart, (262144 & i2) != 0 ? false : z11, (524288 & i2) != 0 ? ShellTransport.Auto : shellTransport, (1048576 & i2) != 0 ? ShizukuPlatformState.INSTANCE.getUnavailable() : shizukuPlatformState, (2097152 & i2) != 0 ? null : bool, (i2 & 4194304) != 0 ? false : z12);
    }

    public final PairingChannelHealth getPairingChannel() {
        return this.pairingChannel;
    }

    public final Integer getAttentionImportance() {
        return this.attentionImportance;
    }

    public final Integer getResultImportance() {
        return this.resultImportance;
    }

    public final Integer getProgressImportance() {
        return this.progressImportance;
    }

    public final boolean getDeveloperOptions() {
        return this.developerOptions;
    }

    public final boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }

    public final boolean getWirelessDebuggingMissing() {
        return this.wirelessDebuggingMissing;
    }

    public final boolean getDeveloperSettingsMissing() {
        return this.developerSettingsMissing;
    }

    public final boolean getUsbDebugging() {
        return this.usbDebugging;
    }

    public final boolean getRootStart() {
        return this.rootStart;
    }

    public final boolean getRestrictedSettings() {
        return this.restrictedSettings;
    }

    public final HelperRestart getHelperRestart() {
        return this.helperRestart;
    }

    public final boolean getUserLocked() {
        return this.userLocked;
    }

    public final ShellTransport getShellTransport() {
        return this.shellTransport;
    }

    public final ShizukuPlatformState getShizuku() {
        return this.shizuku;
    }

    public final Boolean getWirelessPaired() {
        return this.wirelessPaired;
    }

    public final boolean getShizukuStart() {
        return this.shizukuStart;
    }
}
