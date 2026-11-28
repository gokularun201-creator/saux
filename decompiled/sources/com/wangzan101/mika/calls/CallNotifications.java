package com.wangzan101.mika.calls;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.agent.StopSummary;
import com.wangzan101.mika.ui.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CallService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u001e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014JB\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\fJ4\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001f\u001a\u00020\fJD\u0010 \u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/calls/CallNotifications;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/app/NotificationManager;", "kotlin.jvm.PlatformType", "getManager", "()Landroid/app/NotificationManager;", "ready", "", "ownerAskReady", "show", "callId", "", "message", "ringing", "handoff", "", "clear", "completed", "number", "direction", "Lcom/wangzan101/mika/calls/CallDirection;", ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/calls/CallSummary;", "summaryPending", "summaryFailed", "updateCompletedSummary", "failed", "postCompleted", "onlyIfActive", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallNotifications {
    public static final String ACTION = "com.wangzan101.mika.calls.TAKEOVER";
    public static final String ACTION_CANCEL_LOCKED_DIAL = "com.wangzan101.mika.calls.CANCEL_LOCKED_DIAL";
    public static final String CHANNEL = "mika_ai_calls";
    public static final String COMPLETED_CHANNEL = "mika_ai_call_completed";
    private static final int ID = 90117;
    public static final String LOCKED_DIAL_SCHEME = "mika-locked-dial";
    public static final String OWNER_ASK_CHANNEL = "mika_ai_call_owner_ask";
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public CallNotifications(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final NotificationManager getManager() {
        return (NotificationManager) this.context.getSystemService(NotificationManager.class);
    }

    public final boolean ready() {
        Object objM9749constructorimpl;
        NotificationChannel notificationChannel;
        try {
            Result.Companion companion = Result.INSTANCE;
            CallNotifications callNotifications = this;
            NotificationManager manager = getManager();
            if (manager == null) {
                return false;
            }
            NotificationChannel notificationChannel2 = new NotificationChannel(CHANNEL, this.context.getString(R.string.calls_title), 3);
            notificationChannel2.setSound(null, null);
            notificationChannel2.enableVibration(false);
            notificationChannel2.setShowBadge(false);
            manager.createNotificationChannel(notificationChannel2);
            NotificationChannel notificationChannel3 = new NotificationChannel(COMPLETED_CHANNEL, this.context.getString(R.string.calls_completed_notification_channel), 3);
            boolean z = true;
            notificationChannel3.setShowBadge(true);
            notificationChannel3.setLockscreenVisibility(0);
            manager.createNotificationChannel(notificationChannel3);
            if (!manager.areNotificationsEnabled() || ((notificationChannel = manager.getNotificationChannel(CHANNEL)) != null && notificationChannel.getImportance() == 0)) {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public final boolean ownerAskReady() {
        Object objM9749constructorimpl;
        NotificationChannel notificationChannel;
        try {
            Result.Companion companion = Result.INSTANCE;
            CallNotifications callNotifications = this;
            NotificationManager manager = getManager();
            if (manager == null) {
                return false;
            }
            NotificationChannel notificationChannel2 = new NotificationChannel(OWNER_ASK_CHANNEL, this.context.getString(R.string.calls_owner_ask_channel), 4);
            boolean z = true;
            notificationChannel2.setShowBadge(true);
            notificationChannel2.setLockscreenVisibility(0);
            manager.createNotificationChannel(notificationChannel2);
            if (!manager.areNotificationsEnabled() || ((notificationChannel = manager.getNotificationChannel(OWNER_ASK_CHANNEL)) != null && notificationChannel.getImportance() == 0)) {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public final boolean show(String callId, String message, boolean ringing) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            Result.Companion companion = Result.INSTANCE;
            CallNotifications callNotifications = this;
            if (!ready()) {
                return false;
            }
            Intent data = new Intent(this.context, (Class<?>) CallNotificationAction.class).setAction(ACTION).setData(Uri.fromParts("mika-call", callId, null));
            Intrinsics.checkNotNullExpressionValue(data, "setData(...)");
            Notification.Builder builderAddAction = new Notification.Builder(this.context, CHANNEL).setContentTitle(this.context.getString(R.string.app_name)).setContentText(message).setSmallIcon(android.R.drawable.sym_action_call).setOnlyAlertOnce(true).setOngoing(true).setVisibility(0).setContentIntent(PendingIntent.getActivity(this.context, ID, new Intent(this.context, (Class<?>) MainActivity.class).addFlags(268435456).putExtra(MainActivity.EXTRA_OPEN_CALLS, true), 201326592)).addAction(new Notification.Action.Builder((Icon) null, this.context.getString(ringing ? R.string.calls_cancel_ai_answer : R.string.calls_takeover), PendingIntent.getBroadcast(this.context, 0, data, 67108864)).build());
            Intrinsics.checkNotNullExpressionValue(builderAddAction, "addAction(...)");
            NotificationManager manager = getManager();
            if (manager == null) {
                return false;
            }
            manager.notify(ID, builderAddAction.build());
            objM9749constructorimpl = Result.m9749constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public final void handoff() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            CallNotifications callNotifications = this;
            if (ready()) {
                NotificationManager manager = getManager();
                if (manager != null) {
                    manager.notify(ID, new Notification.Builder(this.context, CHANNEL).setContentTitle(this.context.getString(R.string.app_name)).setContentText(this.context.getString(R.string.calls_notification_handoff)).setSmallIcon(android.R.drawable.sym_action_call).setAutoCancel(true).setVisibility(0).setTimeoutAfter(StopSummary.DEFAULT_TIMEOUT_MS).build());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m9749constructorimpl(unit);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void clear() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            CallNotifications callNotifications = this;
            NotificationManager manager = getManager();
            if (manager != null) {
                manager.cancel(ID);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m9749constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static /* synthetic */ void completed$default(CallNotifications callNotifications, String str, String str2, CallDirection callDirection, CallSummary callSummary, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            callDirection = CallDirection.INCOMING;
        }
        CallDirection callDirection2 = callDirection;
        if ((i & 8) != 0) {
            callSummary = null;
        }
        callNotifications.completed(str, str2, callDirection2, callSummary, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2);
    }

    public final void completed(String callId, String number, CallDirection direction, CallSummary summary, boolean summaryPending, boolean summaryFailed) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(direction, "direction");
        postCompleted(callId, number, direction, summary, summaryPending, summaryFailed, false);
    }

    public static /* synthetic */ void updateCompletedSummary$default(CallNotifications callNotifications, String str, String str2, CallDirection callDirection, CallSummary callSummary, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            callDirection = CallDirection.INCOMING;
        }
        callNotifications.updateCompletedSummary(str, str2, callDirection, callSummary, z);
    }

    public final void updateCompletedSummary(String callId, String number, CallDirection direction, CallSummary summary, boolean failed) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(direction, "direction");
        postCompleted(callId, number, direction, summary, false, failed, true);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0080 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c7 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0119 A[Catch: all -> 0x0272, LOOP:1: B:44:0x0111->B:47:0x0119, LOOP_END, TRY_ENTER, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x014b A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0173 A[Catch: all -> 0x0272, LOOP:3: B:55:0x016d->B:57:0x0173, LOOP_END, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c2 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01cd A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01d6 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:3:0x0006, B:74:0x026c, B:6:0x0013, B:8:0x001c, B:10:0x0022, B:13:0x002a, B:15:0x0033, B:17:0x0042, B:20:0x004d, B:21:0x0050, B:23:0x0080, B:29:0x009d, B:31:0x00a3, B:33:0x00a8, B:35:0x00c7, B:37:0x00d1, B:42:0x00de, B:43:0x0100, B:44:0x0111, B:47:0x0119, B:48:0x0134, B:49:0x0145, B:51:0x014b, B:53:0x015a, B:54:0x015e, B:55:0x016d, B:57:0x0173, B:58:0x0192, B:62:0x01bc, B:65:0x01c2, B:69:0x01de, B:67:0x01cd, B:68:0x01d6, B:70:0x01e1, B:73:0x0232, B:32:0x00a6, B:28:0x0090), top: B:79:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0230  */
    /* JADX WARN: Code duplicated, block: B:85:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0145 A[SYNTHETIC] */
    private final void postCompleted(String callId, String number, CallDirection direction, CallSummary summary, boolean summaryPending, boolean summaryFailed, boolean onlyIfActive) {
        NotificationChannel notificationChannel;
        String string;
        String string2;
        int i;
        String str;
        List listCreateListBuilder;
        String purpose;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        String strTake;
        try {
            Result.Companion companion = Result.INSTANCE;
            CallNotifications callNotifications = this;
            NotificationManager manager = getManager();
            if (manager != null) {
                ready();
                if (manager.areNotificationsEnabled() && ((notificationChannel = manager.getNotificationChannel(COMPLETED_CHANNEL)) == null || notificationChannel.getImportance() != 0)) {
                    int iCompletedId = INSTANCE.completedId(callId);
                    if (onlyIfActive) {
                        StatusBarNotification[] activeNotifications = manager.getActiveNotifications();
                        Intrinsics.checkNotNullExpressionValue(activeNotifications, "getActiveNotifications(...)");
                        StatusBarNotification[] statusBarNotificationArr = activeNotifications;
                        int length = statusBarNotificationArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                if (statusBarNotificationArr[i2].getId() == iCompletedId) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        Intent intentPutExtra = new Intent(this.context, (Class<?>) MainActivity.class).addFlags(335544320).putExtra(MainActivity.EXTRA_OPEN_CALLS, true).putExtra(MainActivity.EXTRA_CALL_HISTORY_ID, callId);
                        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
                        PendingIntent activity = PendingIntent.getActivity(this.context, callId.hashCode(), intentPutExtra, 201326592);
                        string = null;
                        if (number == null) {
                            string2 = this.context.getString(R.string.calls_completed_notification_text);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        } else {
                            if (StringsKt.isBlank(number)) {
                                string2 = null;
                            } else {
                                string2 = number;
                            }
                            if (string2 == null) {
                                string2 = this.context.getString(R.string.calls_completed_notification_text);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            }
                        }
                        if (direction == CallDirection.OUTGOING) {
                            i = R.string.calls_completed_notification_title_outgoing;
                        } else {
                            i = R.string.calls_completed_notification_title;
                        }
                        String str2 = this.context.getString(i) + " · " + string2;
                        if (summary != null) {
                            listCreateListBuilder = CollectionsKt.createListBuilder();
                            purpose = summary.getPurpose();
                            if (purpose != null) {
                                if (!StringsKt.isBlank(purpose)) {
                                    purpose = null;
                                }
                                if (purpose != null) {
                                    listCreateListBuilder.add(this.context.getString(R.string.calls_summary_purpose) + ": " + purpose);
                                }
                            }
                            it = CollectionsKt.take(summary.getHighlights(), 3).iterator();
                            while (it.hasNext()) {
                                listCreateListBuilder.add("• " + ((String) it.next()));
                            }
                            List<CallFollowUp> actions = summary.getActions();
                            arrayList = new ArrayList();
                            for (Object obj : actions) {
                                if (((CallFollowUp) obj).getStatus() == CallFollowUp.Status.PENDING) {
                                    arrayList.add(obj);
                                }
                            }
                            it2 = CollectionsKt.take(arrayList, 2).iterator();
                            while (it2.hasNext()) {
                                listCreateListBuilder.add("• " + ((CallFollowUp) it2.next()).getText());
                            }
                            strTake = StringsKt.take(CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), StringUtils.LF, null, null, 0, null, null, 62, null), 700);
                            if (StringsKt.isBlank(strTake)) {
                                string = strTake;
                            }
                            string = string;
                        }
                        if (string == null) {
                            if (summaryPending) {
                                string = this.context.getString(R.string.calls_summary_generating);
                            } else if (summaryFailed) {
                                string = this.context.getString(R.string.calls_summary_failed);
                            } else {
                                string = this.context.getString(R.string.calls_completed_notification_text);
                            }
                            Intrinsics.checkNotNull(string);
                        }
                        Notification notificationBuild = new Notification.Builder(this.context, COMPLETED_CHANNEL).setContentTitle(this.context.getString(R.string.calls_completed_notification_title)).setContentText(this.context.getString(R.string.calls_completed_notification_text)).setSmallIcon(android.R.drawable.sym_action_call).build();
                        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                        Notification.Builder contentTitle = new Notification.Builder(this.context, COMPLETED_CHANNEL).setContentTitle(str2);
                        str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(string));
                        if (str == null) {
                            str = "";
                        }
                        manager.notify(iCompletedId, contentTitle.setContentText(str).setStyle(new Notification.BigTextStyle().bigText(string)).setSmallIcon(android.R.drawable.sym_action_call).setOnlyAlertOnce(true).setAutoCancel(false).setOngoing(false).setVisibility(0).setPublicVersion(notificationBuild).setContentIntent(activity).build());
                    } else {
                        Intent intentPutExtra2 = new Intent(this.context, (Class<?>) MainActivity.class).addFlags(335544320).putExtra(MainActivity.EXTRA_OPEN_CALLS, true).putExtra(MainActivity.EXTRA_CALL_HISTORY_ID, callId);
                        Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
                        PendingIntent activity2 = PendingIntent.getActivity(this.context, callId.hashCode(), intentPutExtra2, 201326592);
                        string = null;
                        if (number == null) {
                            string2 = this.context.getString(R.string.calls_completed_notification_text);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        } else {
                            if (StringsKt.isBlank(number)) {
                                string2 = number;
                            } else {
                                string2 = null;
                            }
                            if (string2 == null) {
                                string2 = this.context.getString(R.string.calls_completed_notification_text);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            }
                        }
                        if (direction == CallDirection.OUTGOING) {
                            i = R.string.calls_completed_notification_title_outgoing;
                        } else {
                            i = R.string.calls_completed_notification_title;
                        }
                        String str3 = this.context.getString(i) + " · " + string2;
                        if (summary != null) {
                            listCreateListBuilder = CollectionsKt.createListBuilder();
                            purpose = summary.getPurpose();
                            if (purpose != null) {
                                if (!StringsKt.isBlank(purpose)) {
                                    purpose = null;
                                }
                                if (purpose != null) {
                                    listCreateListBuilder.add(this.context.getString(R.string.calls_summary_purpose) + ": " + purpose);
                                }
                            }
                            it = CollectionsKt.take(summary.getHighlights(), 3).iterator();
                            while (it.hasNext()) {
                                listCreateListBuilder.add("• " + ((String) it.next()));
                            }
                            List<CallFollowUp> actions2 = summary.getActions();
                            arrayList = new ArrayList();
                            while (r10.hasNext()) {
                                if (((CallFollowUp) obj).getStatus() == CallFollowUp.Status.PENDING) {
                                    arrayList.add(obj);
                                }
                            }
                            it2 = CollectionsKt.take(arrayList, 2).iterator();
                            while (it2.hasNext()) {
                                listCreateListBuilder.add("• " + ((CallFollowUp) it2.next()).getText());
                            }
                            strTake = StringsKt.take(CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), StringUtils.LF, null, null, 0, null, null, 62, null), 700);
                            if (StringsKt.isBlank(strTake)) {
                                string = strTake;
                            }
                            string = string;
                        }
                        if (string == null) {
                            if (summaryPending) {
                                string = this.context.getString(R.string.calls_summary_generating);
                            } else if (summaryFailed) {
                                string = this.context.getString(R.string.calls_summary_failed);
                            } else {
                                string = this.context.getString(R.string.calls_completed_notification_text);
                            }
                            Intrinsics.checkNotNull(string);
                        }
                        Notification notificationBuild2 = new Notification.Builder(this.context, COMPLETED_CHANNEL).setContentTitle(this.context.getString(R.string.calls_completed_notification_title)).setContentText(this.context.getString(R.string.calls_completed_notification_text)).setSmallIcon(android.R.drawable.sym_action_call).build();
                        Intrinsics.checkNotNullExpressionValue(notificationBuild2, "build(...)");
                        Notification.Builder contentTitle2 = new Notification.Builder(this.context, COMPLETED_CHANNEL).setContentTitle(str3);
                        str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(string));
                        if (str == null) {
                            str = "";
                        }
                        manager.notify(iCompletedId, contentTitle2.setContentText(str).setStyle(new Notification.BigTextStyle().bigText(string)).setSmallIcon(android.R.drawable.sym_action_call).setOnlyAlertOnce(true).setAutoCancel(false).setOngoing(false).setVisibility(0).setPublicVersion(notificationBuild2).setContentIntent(activity2).build());
                    }
                }
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: CallService.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/calls/CallNotifications$Companion;", "", "<init>", "()V", "ACTION", "", "ACTION_CANCEL_LOCKED_DIAL", "LOCKED_DIAL_SCHEME", "CHANNEL", "COMPLETED_CHANNEL", "OWNER_ASK_CHANNEL", "ID", "", "completedId", "callId", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int completedId(String callId) {
            return ((callId.hashCode() & Integer.MAX_VALUE) % 8000) + 91000;
        }
    }
}
