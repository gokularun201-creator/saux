package com.wangzan101.mika.mcp;

import android.app.Application;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.task.RemoteTaskHub;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/mcp/McpService;", "Landroid/app/Service;", "<init>", "()V", "runtime", "Lcom/wangzan101/mika/mcp/McpRuntime;", "getRuntime", "()Lcom/wangzan101/mika/mcp/McpRuntime;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "onDestroy", "", "notification", "Landroid/app/Notification;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpService extends Service {
    private static final int NOTIFICATION_ID = 30001;
    public static final int $stable = 8;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    private final McpRuntime getRuntime() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) application).getMcp();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Object objM9749constructorimpl;
        boolean z;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        McpService mcpService = this;
        TaskService.INSTANCE.ensureChannels$app_release(mcpService);
        if (FeatureFlags.INSTANCE.get(mcpService).quitRequested()) {
            z = false;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                McpService mcpService2 = this;
                McpModes.INSTANCE.apply(intent != null ? intent.getAction() : null, getRuntime().getSettings(), getRuntime().getUsb(), getRuntime().getRelaySettings());
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(RemoteTaskHub.TAG, "could not update computer access settings", thM9752exceptionOrNullimpl);
            }
            if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
                z = true;
            } else {
                z = false;
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            McpService mcpService3 = this;
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(NOTIFICATION_ID, notification(), 1073741824);
            } else {
                startForeground(NOTIFICATION_ID, notification());
            }
            objM9749constructorimpl2 = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
        if (thM9752exceptionOrNullimpl2 != null) {
            Log.w(RemoteTaskHub.TAG, "computer access service could not enter the foreground", thM9752exceptionOrNullimpl2);
        }
        if (Result.m9756isSuccessimpl(objM9749constructorimpl2) && !FeatureFlags.INSTANCE.get(mcpService).quitRequested() && z) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                McpService mcpService4 = this;
                objM9749constructorimpl3 = Result.m9749constructorimpl(Boolean.valueOf(getRuntime().sync$app_release()));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable thM9752exceptionOrNullimpl3 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
            if (thM9752exceptionOrNullimpl3 != null) {
                Log.w(RemoteTaskHub.TAG, "could not start computer access", thM9752exceptionOrNullimpl3);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                objM9749constructorimpl3 = false;
            }
            if (((Boolean) objM9749constructorimpl3).booleanValue()) {
                return 1;
            }
        }
        getRuntime().stopServer$app_release();
        getRuntime().getUsb().unpublish();
        stopForeground(1);
        stopSelf();
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        getRuntime().stopServer$app_release();
        super.onDestroy();
    }

    private final Notification notification() {
        int i;
        int portValue = getRuntime().getSettings().getPortValue();
        if (getRuntime().getRelaySettings().getConfig().getValue().getEnabled()) {
            i = R.string.relay_notif_body;
        } else if (getRuntime().getSettings().getEnabled().getValue().booleanValue() && getRuntime().getUsb().getEnabled().getValue().booleanValue()) {
            i = R.string.mcp_notif_body_both;
        } else {
            i = getRuntime().getUsb().getEnabled().getValue().booleanValue() ? R.string.mcp_notif_body_usb : R.string.mcp_notif_body;
        }
        McpService mcpService = this;
        Notification notificationBuild = new Notification.Builder(mcpService, TaskService.CHANNEL_PROGRESS).setSmallIcon(R.drawable.ic_notification).setContentTitle(UiTextKt.tr(R.string.mcp_notif_title, new Object[0])).setContentText(UiTextKt.tr(i, Integer.valueOf(portValue))).setOngoing(true).setOnlyAlertOnce(true).setContentIntent(TaskService.Companion.openApp$app_release$default(TaskService.INSTANCE, mcpService, null, 2, null)).addAction(new Notification.Action.Builder((Icon) null, UiTextKt.tr(R.string.mcp_turn_off, new Object[0]), PendingIntent.getService(mcpService, 1, new Intent(mcpService, (Class<?>) McpService.class).setAction(McpModes.ACTION_TURN_OFF), 201326592)).build()).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }
}
