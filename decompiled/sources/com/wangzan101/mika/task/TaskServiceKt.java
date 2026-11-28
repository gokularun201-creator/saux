package com.wangzan101.mika.task;

import android.app.Notification;
import android.content.Context;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.ScheduledQuietHours;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"alertQuietly", "Landroid/app/Notification$Builder;", "applyScheduledQuietHours", "context", "Landroid/content/Context;", "QUIET_GROUP", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskServiceKt {
    private static final String QUIET_GROUP = "com.wangzan101.mika.quiet";

    public static final Notification.Builder alertQuietly(Notification.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Notification.Builder groupAlertBehavior = builder.setGroup(QUIET_GROUP).setGroupAlertBehavior(1);
        Intrinsics.checkNotNullExpressionValue(groupAlertBehavior, "setGroupAlertBehavior(...)");
        return groupAlertBehavior;
    }

    public static final Notification.Builder applyScheduledQuietHours(Notification.Builder builder, Context context) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        ScheduledQuietHours scheduledQuietHours = FeatureFlags.INSTANCE.get(context).scheduledQuietHours();
        LocalTime localTimeNow = LocalTime.now();
        Intrinsics.checkNotNullExpressionValue(localTimeNow, "now(...)");
        return scheduledQuietHours.isQuietAt(localTimeNow) ? alertQuietly(builder) : builder;
    }
}
