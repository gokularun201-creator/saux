package com.wangzan101.mika.task;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfirmationNotifier.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011Jn\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/task/ConfirmationNotifier;", "", "<init>", "()V", "EXTRA_REQUEST", "", "appLabel", "context", "Landroid/content/Context;", "packageName", "requestKey", "", "state", "Lcom/wangzan101/mika/core/agent/TaskState$WaitingConfirmation;", "intentData", "key", "approve", "", "build", "Landroid/app/Notification;", "channel", NotificationCompat.CATEGORY_SERVICE, "Ljava/lang/Class;", "approveAction", "declineAction", "contentIntent", "Landroid/app/PendingIntent;", "codeOffset", "runExtra", "Lkotlin/Pair;", "quiet", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmationNotifier {
    public static final int $stable = 0;
    public static final String EXTRA_REQUEST = "confirmation_request";
    public static final ConfirmationNotifier INSTANCE = new ConfirmationNotifier();

    private ConfirmationNotifier() {
    }

    public final String appLabel(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Intrinsics.areEqual(packageName, "root")) {
            return UiTextKt.tr(R.string.confirm_root_where, new Object[0]);
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String string = packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
            if (StringsKt.isBlank(string)) {
                string = packageName;
            }
            packageName = string;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return packageName;
    }

    public final int requestKey(TaskState.WaitingConfirmation state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return System.identityHashCode(state);
    }

    public final String intentData(int key, boolean approve) {
        return "mika-confirm://request/" + key + "/" + (approve ? "approve" : "decline");
    }

    public final Notification build(Context context, String channel, TaskState.WaitingConfirmation state, Class<?> service, String approveAction, String declineAction, PendingIntent contentIntent, int codeOffset, Pair<String, String> runExtra, boolean quiet) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(approveAction, "approveAction");
        Intrinsics.checkNotNullParameter(declineAction, "declineAction");
        Intrinsics.checkNotNullParameter(contentIntent, "contentIntent");
        ConfirmationRequest request = state.getRequest();
        int iRequestKey = requestKey(state);
        String strAppLabel = appLabel(context, request.getApp());
        Notification notificationBuild = new Notification.Builder(context, channel).setSmallIcon(R.drawable.ic_notification).setContentTitle(ConfirmationCopy.INSTANCE.title(request)).setContentText(context.getString(R.string.confirmation_locked_hint)).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        Notification.Builder builderAddAction = new Notification.Builder(context, channel).setSmallIcon(R.drawable.ic_notification).setContentTitle(ConfirmationCopy.INSTANCE.title(request)).setContentText(ConfirmationCopy.INSTANCE.body(request, strAppLabel)).setStyle(new Notification.BigTextStyle().bigText(ConfirmationCopy.INSTANCE.detail(request, strAppLabel))).setCategory(NotificationCompat.CATEGORY_REMINDER).setVisibility(0).setPublicVersion(notificationBuild).setOnlyAlertOnce(true).setContentIntent(contentIntent).addAction(build$button(context, codeOffset, service, iRequestKey, runExtra, R.string.action_approve, approveAction, true, 20)).addAction(build$button(context, codeOffset, service, iRequestKey, runExtra, R.string.action_decline, declineAction, false, 21));
        if (quiet) {
            Intrinsics.checkNotNull(builderAddAction);
            TaskServiceKt.alertQuietly(builderAddAction);
        }
        Notification notificationBuild2 = builderAddAction.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild2, "build(...)");
        return notificationBuild2;
    }

    private static final Notification.Action build$button(Context context, int i, Class<?> cls, int i2, Pair<String, String> pair, int i3, String str, boolean z, int i4) {
        int i5 = i4 + i;
        Intent intentPutExtra = new Intent(context, cls).setAction(str).setData(Uri.parse(INSTANCE.intentData(i2, z))).putExtra(EXTRA_REQUEST, i2);
        if (pair != null) {
            intentPutExtra.putExtra(pair.component1(), pair.component2());
        }
        Unit unit = Unit.INSTANCE;
        Notification.Action.Builder builder = new Notification.Action.Builder((Icon) null, context.getString(i3), PendingIntent.getService(context, i5, intentPutExtra, 335544320));
        if (z && Build.VERSION.SDK_INT >= 31) {
            builder.setAuthenticationRequired(true);
        }
        Notification.Action actionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        return actionBuild;
    }
}
