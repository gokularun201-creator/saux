package com.wangzan101.mika.wechat;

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
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\"\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatService;", "Landroid/app/Service;", "<init>", "()V", "runtime", "Lcom/wangzan101/mika/wechat/WechatRuntime;", "getRuntime", "()Lcom/wangzan101/mika/wechat/WechatRuntime;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "onDestroy", "", "notification", "Landroid/app/Notification;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatService extends Service {
    public static final String ACTION_TURN_OFF = "com.wangzan101.mika.wechat.TURN_OFF";
    private static final int NOTIFICATION_ID = 30002;
    public static final int $stable = 8;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    private final WechatRuntime getRuntime() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) application).getWechat();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Object objM9749constructorimpl;
        WechatService wechatService = this;
        TaskService.INSTANCE.ensureChannels$app_release(wechatService);
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_TURN_OFF) && !FeatureFlags.INSTANCE.get(wechatService).quitRequested()) {
            getRuntime().setEnabled(false);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WechatService wechatService2 = this;
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(NOTIFICATION_ID, notification(), 1073741824);
            } else {
                startForeground(NOTIFICATION_ID, notification());
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaWechat", "WeChat service could not enter the foreground", thM9752exceptionOrNullimpl);
        }
        if (Result.m9756isSuccessimpl(objM9749constructorimpl) && !FeatureFlags.INSTANCE.get(wechatService).quitRequested() && getRuntime().sync()) {
            return 1;
        }
        getRuntime().stop();
        stopForeground(1);
        stopSelf();
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        getRuntime().stop();
        super.onDestroy();
    }

    private final Notification notification() {
        WechatService wechatService = this;
        Notification notificationBuild = new Notification.Builder(wechatService, TaskService.CHANNEL_PROGRESS).setSmallIcon(R.drawable.ic_notification).setContentTitle(UiTextKt.tr(R.string.wechat_notif_title, new Object[0])).setContentText(UiTextKt.tr(R.string.wechat_notif_body, new Object[0])).setOngoing(true).setOnlyAlertOnce(true).setContentIntent(TaskService.Companion.openApp$app_release$default(TaskService.INSTANCE, wechatService, null, 2, null)).addAction(new Notification.Action.Builder((Icon) null, UiTextKt.tr(R.string.wechat_turn_off, new Object[0]), PendingIntent.getService(wechatService, 1, new Intent(wechatService, (Class<?>) WechatService.class).setAction(ACTION_TURN_OFF), 201326592)).build()).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }
}
