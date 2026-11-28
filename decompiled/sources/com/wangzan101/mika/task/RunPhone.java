package com.wangzan101.mika.task;

import android.util.DisplayMetrics;
import com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen;
import com.wangzan101.mika.core.cap.phone.AppPacePlan;
import com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen;
import com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort;
import com.wangzan101.mika.settings.AppAccessStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: RunAssembly.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/task/RunPhone;", "", "appAccess", "Lcom/wangzan101/mika/settings/AppAccessStore;", "metrics", "Landroid/util/DisplayMetrics;", "pace", "Lcom/wangzan101/mika/core/cap/phone/AppPacePlan;", "shellUp", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "states", "Lcom/wangzan101/mika/task/DeviceStateWatcher;", "phoneScreen", "Lcom/wangzan101/mika/cap/phone/a11y/LazyPhoneScreen;", "accessedPhone", "Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort;", "privatePhone", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;", "<init>", "(Lcom/wangzan101/mika/settings/AppAccessStore;Landroid/util/DisplayMetrics;Lcom/wangzan101/mika/core/cap/phone/AppPacePlan;Lkotlinx/coroutines/flow/MutableStateFlow;Lcom/wangzan101/mika/task/DeviceStateWatcher;Lcom/wangzan101/mika/cap/phone/a11y/LazyPhoneScreen;Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort;Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;)V", "getAppAccess", "()Lcom/wangzan101/mika/settings/AppAccessStore;", "getMetrics", "()Landroid/util/DisplayMetrics;", "getPace", "()Lcom/wangzan101/mika/core/cap/phone/AppPacePlan;", "getShellUp", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "getStates", "()Lcom/wangzan101/mika/task/DeviceStateWatcher;", "getPhoneScreen", "()Lcom/wangzan101/mika/cap/phone/a11y/LazyPhoneScreen;", "getAccessedPhone", "()Lcom/wangzan101/mika/core/screen/uistate/AppAccessScreenPort;", "getPrivatePhone", "()Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunPhone {
    public static final int $stable = 8;
    private final AppAccessScreenPort accessedPhone;
    private final AppAccessStore appAccess;
    private final DisplayMetrics metrics;
    private final AppPacePlan pace;
    private final LazyPhoneScreen phoneScreen;
    private final SmsPrivateScreen privatePhone;
    private final MutableStateFlow<Boolean> shellUp;
    private final DeviceStateWatcher states;

    public RunPhone(AppAccessStore appAccess, DisplayMetrics metrics, AppPacePlan pace, MutableStateFlow<Boolean> shellUp, DeviceStateWatcher states, LazyPhoneScreen phoneScreen, AppAccessScreenPort accessedPhone, SmsPrivateScreen privatePhone) {
        Intrinsics.checkNotNullParameter(appAccess, "appAccess");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(pace, "pace");
        Intrinsics.checkNotNullParameter(shellUp, "shellUp");
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(phoneScreen, "phoneScreen");
        Intrinsics.checkNotNullParameter(accessedPhone, "accessedPhone");
        Intrinsics.checkNotNullParameter(privatePhone, "privatePhone");
        this.appAccess = appAccess;
        this.metrics = metrics;
        this.pace = pace;
        this.shellUp = shellUp;
        this.states = states;
        this.phoneScreen = phoneScreen;
        this.accessedPhone = accessedPhone;
        this.privatePhone = privatePhone;
    }

    public final AppAccessStore getAppAccess() {
        return this.appAccess;
    }

    public final DisplayMetrics getMetrics() {
        return this.metrics;
    }

    public final AppPacePlan getPace() {
        return this.pace;
    }

    public final MutableStateFlow<Boolean> getShellUp() {
        return this.shellUp;
    }

    public final DeviceStateWatcher getStates() {
        return this.states;
    }

    public final LazyPhoneScreen getPhoneScreen() {
        return this.phoneScreen;
    }

    public final AppAccessScreenPort getAccessedPhone() {
        return this.accessedPhone;
    }

    public final SmsPrivateScreen getPrivatePhone() {
        return this.privatePhone;
    }
}
