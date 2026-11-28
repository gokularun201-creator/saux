package com.wangzan101.mika.proactive;

import android.app.Application;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeListenerService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u001c\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J$\u0010\u0010\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/proactive/NoticeListenerService;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "runtime", "Lcom/wangzan101/mika/proactive/ProactiveRuntime;", "getRuntime", "()Lcom/wangzan101/mika/proactive/ProactiveRuntime;", "onListenerConnected", "", "onListenerDisconnected", "onNotificationPosted", "sbn", "Landroid/service/notification/StatusBarNotification;", "rankingMap", "Landroid/service/notification/NotificationListenerService$RankingMap;", "onNotificationRemoved", HelperHandoff.KEY_REASON, "", "unbindQuietly", "", "activeOrNull", "", "()[Landroid/service/notification/StatusBarNotification;", "importanceOf", "key", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeListenerService extends NotificationListenerService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<Integer> SEEN_REASONS = SetsKt.setOf((Object[]) new Integer[]{1, 2, 3});

    private final ProactiveRuntime getRuntime() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) application).getProactive();
    }

    @Override // android.service.notification.NotificationListenerService
    public void onListenerConnected() {
        getRuntime().onConnected$app_release(this);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onListenerDisconnected() {
        getRuntime().onDisconnected$app_release(this);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification sbn, NotificationListenerService.RankingMap rankingMap) {
        if (sbn != null) {
            getRuntime().onPosted$app_release(sbn);
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(StatusBarNotification sbn, NotificationListenerService.RankingMap rankingMap, int reason) {
        if (sbn == null || !SEEN_REASONS.contains(Integer.valueOf(reason))) {
            return;
        }
        ProactiveRuntime runtime = getRuntime();
        String key = sbn.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        runtime.onSeen$app_release(key, reason);
    }

    public final boolean unbindQuietly() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            NoticeListenerService noticeListenerService = this;
            requestUnbind();
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9756isSuccessimpl(objM9749constructorimpl);
    }

    public final StatusBarNotification[] activeOrNull() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            NoticeListenerService noticeListenerService = this;
            objM9749constructorimpl = Result.m9749constructorimpl(getActiveNotifications());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (StatusBarNotification[]) objM9749constructorimpl;
    }

    public final Integer importanceOf(String key) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            NoticeListenerService noticeListenerService = this;
            NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
            objM9749constructorimpl = Result.m9749constructorimpl(getCurrentRanking().getRanking(key, ranking) ? Integer.valueOf(ranking.getImportance()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: compiled from: NoticeListenerService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/proactive/NoticeListenerService$Companion;", "", "<init>", "()V", "SEEN_REASONS", "", "", "getSEEN_REASONS", "()Ljava/util/Set;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<Integer> getSEEN_REASONS() {
            return NoticeListenerService.SEEN_REASONS;
        }
    }
}
