package com.wangzan101.mika.device;

import android.content.Context;
import com.wangzan101.mika.core.device.DeviceAccess;
import com.wangzan101.mika.settings.DeviceAccessSettings;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.shell.IMikaShell;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidDeviceAccess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/device/AndroidDeviceAccess;", "", "context", "Landroid/content/Context;", "helper", "Lkotlin/Function0;", "Lcom/wangzan101/mika/shell/IMikaShell;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "settings", "Lcom/wangzan101/mika/settings/DeviceAccessSettings;", "getSettings", "()Lcom/wangzan101/mika/settings/DeviceAccessSettings;", "access", "Lcom/wangzan101/mika/core/device/DeviceAccess;", "getAccess", "()Lcom/wangzan101/mika/core/device/DeviceAccess;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidDeviceAccess {
    public static final int $stable = 8;
    private final DeviceAccess access;
    private final DeviceAccessSettings settings;

    public AndroidDeviceAccess(Context context, Function0<? extends IMikaShell> helper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        DeviceAccessSettings deviceAccessSettings = new DeviceAccessSettings(new File(context.getFilesDir(), "settings"), KeyCipherKt.KeystoreKeyCipher("mika-device-access"));
        this.settings = deviceAccessSettings;
        this.access = new DeviceAccess(new AndroidDeviceAccessPort(context, helper), deviceAccessSettings, 0L, 0L, 12, null);
    }

    public final DeviceAccessSettings getSettings() {
        return this.settings;
    }

    public final DeviceAccess getAccess() {
        return this.access;
    }
}
