package com.wangzan101.mika.calls.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallDeviceReadiness.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J-\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/calls/ui/CallDeviceReadiness;", "", "missingPhonePermissions", "", "", "notificationBlock", "Lcom/wangzan101/mika/calls/ui/CallNotificationBlock;", "batteryPolicy", "Lcom/wangzan101/mika/calls/ui/CallBatteryPolicy;", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/calls/ui/CallNotificationBlock;Lcom/wangzan101/mika/calls/ui/CallBatteryPolicy;)V", "getMissingPhonePermissions", "()Ljava/util/List;", "getNotificationBlock", "()Lcom/wangzan101/mika/calls/ui/CallNotificationBlock;", "getBatteryPolicy", "()Lcom/wangzan101/mika/calls/ui/CallBatteryPolicy;", "phoneAllowed", "", "getPhoneAllowed", "()Z", "callNotificationsAllowed", "getCallNotificationsAllowed", "standbyNotificationsAllowed", "getStandbyNotificationsAllowed", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallDeviceReadiness {
    public static final int $stable = 8;
    private final CallBatteryPolicy batteryPolicy;
    private final List<String> missingPhonePermissions;
    private final CallNotificationBlock notificationBlock;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CallDeviceReadiness copy$default(CallDeviceReadiness callDeviceReadiness, List list, CallNotificationBlock callNotificationBlock, CallBatteryPolicy callBatteryPolicy, int i, Object obj) {
        if ((i & 1) != 0) {
            list = callDeviceReadiness.missingPhonePermissions;
        }
        if ((i & 2) != 0) {
            callNotificationBlock = callDeviceReadiness.notificationBlock;
        }
        if ((i & 4) != 0) {
            callBatteryPolicy = callDeviceReadiness.batteryPolicy;
        }
        return callDeviceReadiness.copy(list, callNotificationBlock, callBatteryPolicy);
    }

    public final List<String> component1() {
        return this.missingPhonePermissions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CallNotificationBlock getNotificationBlock() {
        return this.notificationBlock;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CallBatteryPolicy getBatteryPolicy() {
        return this.batteryPolicy;
    }

    public final CallDeviceReadiness copy(List<String> missingPhonePermissions, CallNotificationBlock notificationBlock, CallBatteryPolicy batteryPolicy) {
        Intrinsics.checkNotNullParameter(missingPhonePermissions, "missingPhonePermissions");
        Intrinsics.checkNotNullParameter(notificationBlock, "notificationBlock");
        Intrinsics.checkNotNullParameter(batteryPolicy, "batteryPolicy");
        return new CallDeviceReadiness(missingPhonePermissions, notificationBlock, batteryPolicy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallDeviceReadiness)) {
            return false;
        }
        CallDeviceReadiness callDeviceReadiness = (CallDeviceReadiness) other;
        return Intrinsics.areEqual(this.missingPhonePermissions, callDeviceReadiness.missingPhonePermissions) && this.notificationBlock == callDeviceReadiness.notificationBlock && this.batteryPolicy == callDeviceReadiness.batteryPolicy;
    }

    public int hashCode() {
        return (((this.missingPhonePermissions.hashCode() * 31) + this.notificationBlock.hashCode()) * 31) + this.batteryPolicy.hashCode();
    }

    public String toString() {
        return "CallDeviceReadiness(missingPhonePermissions=" + this.missingPhonePermissions + ", notificationBlock=" + this.notificationBlock + ", batteryPolicy=" + this.batteryPolicy + ")";
    }

    public CallDeviceReadiness(List<String> missingPhonePermissions, CallNotificationBlock notificationBlock, CallBatteryPolicy batteryPolicy) {
        Intrinsics.checkNotNullParameter(missingPhonePermissions, "missingPhonePermissions");
        Intrinsics.checkNotNullParameter(notificationBlock, "notificationBlock");
        Intrinsics.checkNotNullParameter(batteryPolicy, "batteryPolicy");
        this.missingPhonePermissions = missingPhonePermissions;
        this.notificationBlock = notificationBlock;
        this.batteryPolicy = batteryPolicy;
    }

    public final List<String> getMissingPhonePermissions() {
        return this.missingPhonePermissions;
    }

    public final CallNotificationBlock getNotificationBlock() {
        return this.notificationBlock;
    }

    public final CallBatteryPolicy getBatteryPolicy() {
        return this.batteryPolicy;
    }

    public final boolean getPhoneAllowed() {
        return this.missingPhonePermissions.isEmpty();
    }

    public final boolean getCallNotificationsAllowed() {
        return this.notificationBlock == CallNotificationBlock.None || this.notificationBlock == CallNotificationBlock.StandbyChannel;
    }

    public final boolean getStandbyNotificationsAllowed() {
        return this.notificationBlock == CallNotificationBlock.None;
    }
}
