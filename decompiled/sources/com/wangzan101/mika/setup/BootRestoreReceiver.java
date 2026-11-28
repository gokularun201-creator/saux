package com.wangzan101.mika.setup;

import android.content.Context;
import android.content.Intent;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.calls.CallTelecomAccess;
import com.wangzan101.mika.cap.phone.setup.BootRestoreHandler;
import com.wangzan101.mika.task.TriggerRuntime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BootRestoreReceiver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/setup/BootRestoreReceiver;", "Lcom/wangzan101/mika/cap/phone/setup/BootRestoreHandler;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BootRestoreReceiver extends BootRestoreHandler {
    public static final int $stable = 8;

    @Override // com.wangzan101.mika.cap.phone.setup.BootRestoreHandler, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onReceive(context, intent);
        if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED") || Intrinsics.areEqual(intent.getAction(), "android.intent.action.TIME_SET") || Intrinsics.areEqual(intent.getAction(), "android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED") || Intrinsics.areEqual(intent.getAction(), "android.intent.action.TIMEZONE_CHANGED")) {
            TriggerRuntime.INSTANCE.rearm(context);
        }
        if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.TIMEZONE_CHANGED")) {
            TriggerRuntime.INSTANCE.syncTimeZone(context);
        }
        if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            ((MikaApp) applicationContext).getMcp().ensureRunning();
        }
        if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            if (new CallTelecomAccess(applicationContext2).preparedOnEarlierBoot()) {
                Context applicationContext3 = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext3, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                ((MikaApp) applicationContext3).getCalls();
            }
        }
    }
}
