package com.wangzan101.mika.calls.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallDeviceReadiness.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003Jg\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/calls/ui/CallDeviceControls;", "", "readiness", "Lcom/wangzan101/mika/calls/ui/CallDeviceReadiness;", "phoneActionLabel", "", "notificationActionLabel", "phoneAction", "Lkotlin/Function0;", "", "notificationAction", "callChannelAction", "batteryAction", "<init>", "(Lcom/wangzan101/mika/calls/ui/CallDeviceReadiness;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getReadiness", "()Lcom/wangzan101/mika/calls/ui/CallDeviceReadiness;", "getPhoneActionLabel", "()I", "getNotificationActionLabel", "getPhoneAction", "()Lkotlin/jvm/functions/Function0;", "getNotificationAction", "getCallChannelAction", "getBatteryAction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallDeviceControls {
    public static final int $stable = 8;
    private final Function0<Unit> batteryAction;
    private final Function0<Unit> callChannelAction;
    private final Function0<Unit> notificationAction;
    private final int notificationActionLabel;
    private final Function0<Unit> phoneAction;
    private final int phoneActionLabel;
    private final CallDeviceReadiness readiness;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CallDeviceControls copy$default(CallDeviceControls callDeviceControls, CallDeviceReadiness callDeviceReadiness, int i, int i2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            callDeviceReadiness = callDeviceControls.readiness;
        }
        if ((i3 & 2) != 0) {
            i = callDeviceControls.phoneActionLabel;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = callDeviceControls.notificationActionLabel;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            function0 = callDeviceControls.phoneAction;
        }
        Function0 function4 = function0;
        if ((i3 & 16) != 0) {
            function1 = callDeviceControls.notificationAction;
        }
        Function0 function5 = function1;
        if ((i3 & 32) != 0) {
            function2 = callDeviceControls.callChannelAction;
        }
        Function0 function6 = function2;
        if ((i3 & 64) != 0) {
            function3 = callDeviceControls.batteryAction;
        }
        return callDeviceControls.copy(callDeviceReadiness, i4, i5, function4, function5, function6, function3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CallDeviceReadiness getReadiness() {
        return this.readiness;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPhoneActionLabel() {
        return this.phoneActionLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNotificationActionLabel() {
        return this.notificationActionLabel;
    }

    public final Function0<Unit> component4() {
        return this.phoneAction;
    }

    public final Function0<Unit> component5() {
        return this.notificationAction;
    }

    public final Function0<Unit> component6() {
        return this.callChannelAction;
    }

    public final Function0<Unit> component7() {
        return this.batteryAction;
    }

    public final CallDeviceControls copy(CallDeviceReadiness readiness, int phoneActionLabel, int notificationActionLabel, Function0<Unit> phoneAction, Function0<Unit> notificationAction, Function0<Unit> callChannelAction, Function0<Unit> batteryAction) {
        Intrinsics.checkNotNullParameter(readiness, "readiness");
        Intrinsics.checkNotNullParameter(phoneAction, "phoneAction");
        Intrinsics.checkNotNullParameter(notificationAction, "notificationAction");
        Intrinsics.checkNotNullParameter(callChannelAction, "callChannelAction");
        Intrinsics.checkNotNullParameter(batteryAction, "batteryAction");
        return new CallDeviceControls(readiness, phoneActionLabel, notificationActionLabel, phoneAction, notificationAction, callChannelAction, batteryAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallDeviceControls)) {
            return false;
        }
        CallDeviceControls callDeviceControls = (CallDeviceControls) other;
        return Intrinsics.areEqual(this.readiness, callDeviceControls.readiness) && this.phoneActionLabel == callDeviceControls.phoneActionLabel && this.notificationActionLabel == callDeviceControls.notificationActionLabel && Intrinsics.areEqual(this.phoneAction, callDeviceControls.phoneAction) && Intrinsics.areEqual(this.notificationAction, callDeviceControls.notificationAction) && Intrinsics.areEqual(this.callChannelAction, callDeviceControls.callChannelAction) && Intrinsics.areEqual(this.batteryAction, callDeviceControls.batteryAction);
    }

    public int hashCode() {
        return (((((((((((this.readiness.hashCode() * 31) + Integer.hashCode(this.phoneActionLabel)) * 31) + Integer.hashCode(this.notificationActionLabel)) * 31) + this.phoneAction.hashCode()) * 31) + this.notificationAction.hashCode()) * 31) + this.callChannelAction.hashCode()) * 31) + this.batteryAction.hashCode();
    }

    public String toString() {
        return "CallDeviceControls(readiness=" + this.readiness + ", phoneActionLabel=" + this.phoneActionLabel + ", notificationActionLabel=" + this.notificationActionLabel + ", phoneAction=" + this.phoneAction + ", notificationAction=" + this.notificationAction + ", callChannelAction=" + this.callChannelAction + ", batteryAction=" + this.batteryAction + ")";
    }

    public CallDeviceControls(CallDeviceReadiness readiness, int i, int i2, Function0<Unit> phoneAction, Function0<Unit> notificationAction, Function0<Unit> callChannelAction, Function0<Unit> batteryAction) {
        Intrinsics.checkNotNullParameter(readiness, "readiness");
        Intrinsics.checkNotNullParameter(phoneAction, "phoneAction");
        Intrinsics.checkNotNullParameter(notificationAction, "notificationAction");
        Intrinsics.checkNotNullParameter(callChannelAction, "callChannelAction");
        Intrinsics.checkNotNullParameter(batteryAction, "batteryAction");
        this.readiness = readiness;
        this.phoneActionLabel = i;
        this.notificationActionLabel = i2;
        this.phoneAction = phoneAction;
        this.notificationAction = notificationAction;
        this.callChannelAction = callChannelAction;
        this.batteryAction = batteryAction;
    }

    public final CallDeviceReadiness getReadiness() {
        return this.readiness;
    }

    public final int getPhoneActionLabel() {
        return this.phoneActionLabel;
    }

    public final int getNotificationActionLabel() {
        return this.notificationActionLabel;
    }

    public final Function0<Unit> getPhoneAction() {
        return this.phoneAction;
    }

    public final Function0<Unit> getNotificationAction() {
        return this.notificationAction;
    }

    public final Function0<Unit> getCallChannelAction() {
        return this.callChannelAction;
    }

    public final Function0<Unit> getBatteryAction() {
        return this.batteryAction;
    }
}
