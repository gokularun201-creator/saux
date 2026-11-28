package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Prerequisites.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"notificationOverview", "Lcom/wangzan101/mika/settings/NotificationOverview;", "Lcom/wangzan101/mika/settings/SystemStatus;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrerequisitesKt {
    public static final NotificationOverview notificationOverview(SystemStatus systemStatus) {
        Intrinsics.checkNotNullParameter(systemStatus, "<this>");
        return NotificationOverview.INSTANCE.of(systemStatus.getNotificationsAllowed(), systemStatus.getAttentionImportance(), systemStatus.getResultImportance(), systemStatus.getProgressImportance());
    }
}
