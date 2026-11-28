package com.wangzan101.mika.teach;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.learn.teach.TeachPhase;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.MainActivity;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: TeachNotifier.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ(\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/teach/TeachNotifier;", "", "<init>", "()V", "PAUSE", "", "RESUME", "END", "DISCARD", "CHANNEL", "ID", "", "tryShow", "", "context", "Landroid/content/Context;", "phase", "Lcom/wangzan101/mika/core/learn/teach/TeachPhase;", "show", "cancel", "action", "Landroid/app/Notification$Action;", "name", TerminalActivity.EXTRA_TITLE, "request", AbstractCircuitBreaker.PROPERTY_NAME, "Landroid/app/PendingIntent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachNotifier {
    public static final int $stable = 0;
    private static final String CHANNEL = "teach";
    public static final String DISCARD = "com.wangzan101.mika.teach.DISCARD";
    public static final String END = "com.wangzan101.mika.teach.END";
    private static final int ID = 7;
    public static final TeachNotifier INSTANCE = new TeachNotifier();
    public static final String PAUSE = "com.wangzan101.mika.teach.PAUSE";
    public static final String RESUME = "com.wangzan101.mika.teach.RESUME";

    private TeachNotifier() {
    }

    public final void tryShow(Context context, TeachPhase phase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phase, "phase");
        try {
            Result.Companion companion = Result.INSTANCE;
            TeachNotifier teachNotifier = this;
            show(context, phase);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void show(Context context, TeachPhase phase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (phase != TeachPhase.Recording && phase != TeachPhase.Paused) {
            cancel(context);
            return;
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL, UiTextKt.tr(R.string.teach_channel, new Object[0]), 2));
        boolean z = phase == TeachPhase.Recording;
        Notification.Builder contentIntent = new Notification.Builder(context, CHANNEL).setSmallIcon(R.drawable.ic_notification).setContentTitle(UiTextKt.tr(z ? R.string.teach_learning : R.string.teach_paused, new Object[0])).setContentText(UiTextKt.tr(R.string.teach_notification, new Object[0])).setOngoing(z).setContentIntent(open(context));
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        if (z) {
            contentIntent.addAction(action(context, PAUSE, UiTextKt.tr(R.string.teach_pause, new Object[0]), 1));
        } else {
            contentIntent.addAction(action(context, RESUME, UiTextKt.tr(R.string.teach_resume, new Object[0]), 2));
        }
        contentIntent.addAction(action(context, END, UiTextKt.tr(R.string.teach_end, new Object[0]), 3));
        contentIntent.addAction(action(context, DISCARD, UiTextKt.tr(R.string.teach_discard, new Object[0]), 4));
        notificationManager.notify(7, contentIntent.build());
    }

    public final void cancel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((NotificationManager) context.getSystemService(NotificationManager.class)).cancel(7);
    }

    private final Notification.Action action(Context context, String name, String title, int request) {
        Intent action = new Intent(context, (Class<?>) TeachReceiver.class).setAction(name);
        Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, request, action, 201326592);
        Icon iconCreateWithResource = Icon.createWithResource(context, R.drawable.ic_notification);
        Intrinsics.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(...)");
        Notification.Action actionBuild = new Notification.Action.Builder(iconCreateWithResource, title, broadcast).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        return actionBuild;
    }

    private final PendingIntent open(Context context) {
        PendingIntent activity = PendingIntent.getActivity(context, 5, TaskService.Companion.openAppIntent$app_release$default(TaskService.INSTANCE, context, null, 2, null).putExtra(MainActivity.EXTRA_OPEN_TEACH, true), 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }
}
