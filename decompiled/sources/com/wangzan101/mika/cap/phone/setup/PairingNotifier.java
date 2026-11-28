package com.wangzan101.mika.cap.phone.setup;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.settings.ui.PhoneSetupCopy;
import com.wangzan101.mika.setup.PairingCodeReceiver;
import com.wangzan101.mika.ui.MainActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingNotifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/phone/setup/PairingNotifier;", "", "<init>", "()V", "KEY_CODE", "", "EXTRA_PORT", "ID", "", "DONE_TIMEOUT_MS", "", "INPUT_TIMEOUT_MS", "TAG", "QUIET_GROUP", "ensureChannel", "Lcom/wangzan101/mika/cap/phone/setup/ChannelPlan;", "context", "Landroid/content/Context;", "show", "", HistoryRead.NOTICE, "Lcom/wangzan101/mika/cap/phone/setup/PairingNotice;", "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingNotifier {
    public static final int $stable = 0;
    private static final long DONE_TIMEOUT_MS = 8000;
    public static final String EXTRA_PORT = "pairing_port";
    private static final int ID = 4401;
    private static final long INPUT_TIMEOUT_MS = 600000;
    public static final PairingNotifier INSTANCE = new PairingNotifier();
    public static final String KEY_CODE = "pairing_code";
    private static final String QUIET_GROUP = "pairing_quiet";
    private static final String TAG = "MikaPairing";

    private PairingNotifier() {
    }

    public final ChannelPlan ensureChannel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        List<String> ids = PairingChannel.INSTANCE.getIDS();
        ArrayList arrayList = new ArrayList();
        for (String str : ids) {
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
            ChannelSnapshot channelSnapshot = notificationChannel != null ? new ChannelSnapshot(str, notificationChannel.getImportance(), notificationChannel.hasUserSetImportance()) : null;
            if (channelSnapshot != null) {
                arrayList.add(channelSnapshot);
            }
        }
        ChannelPlan channelPlanPlan = PairingChannel.INSTANCE.plan(arrayList);
        if (channelPlanPlan instanceof ChannelPlan.Create) {
            NotificationChannel notificationChannel2 = new NotificationChannel(((ChannelPlan.Create) channelPlanPlan).getId(), PhoneSetupCopy.INSTANCE.getCHANNEL_NAME(), 4);
            notificationChannel2.enableVibration(true);
            notificationChannel2.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel2);
        }
        List listPlus = CollectionsKt.plus((Collection<? extends String>) PairingChannel.INSTANCE.getIDS(), PairingChannel.LEGACY);
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : listPlus) {
            if (!Intrinsics.areEqual((String) obj, channelPlanPlan.getId())) {
                arrayList2.add(obj);
            }
        }
        for (String str2 : arrayList2) {
            if (notificationManager.getNotificationChannel(str2) != null) {
                notificationManager.deleteNotificationChannel(str2);
            }
        }
        return channelPlanPlan;
    }

    public final void show(Context context, PairingNotice notice) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notice, "notice");
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        String id = ensureChannel(context).getId();
        Notification.Builder contentIntent = new Notification.Builder(context, id).setSmallIcon(R.drawable.ic_notification).setCategory(NotificationCompat.CATEGORY_STATUS).setContentIntent(PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class).addFlags(536870912), 201326592));
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        boolean z = notice instanceof PairingNotice.EnterCode;
        if (z) {
            RemoteInput remoteInputBuild = new RemoteInput.Builder(KEY_CODE).setLabel(PhoneSetupCopy.INSTANCE.getNOTIFY_INPUT_LABEL()).setAllowFreeFormInput(true).build();
            Intrinsics.checkNotNullExpressionValue(remoteInputBuild, "build(...)");
            Intent intent = new Intent(context, (Class<?>) PairingCodeReceiver.class);
            PairingNotice.EnterCode enterCode = (PairingNotice.EnterCode) notice;
            Integer port = enterCode.getPort();
            if (port != null) {
                intent.putExtra(EXTRA_PORT, port.intValue());
            }
            Unit unit = Unit.INSTANCE;
            Notification.Action.Builder semanticAction = new Notification.Action.Builder((Icon) null, PhoneSetupCopy.INSTANCE.getNOTIFY_ACTION(), PendingIntent.getBroadcast(context, 1, intent, 167772160)).addRemoteInput(remoteInputBuild).setAllowGeneratedReplies(false).setSemanticAction(1);
            Intrinsics.checkNotNullExpressionValue(semanticAction, "setSemanticAction(...)");
            if (Build.VERSION.SDK_INT >= 31) {
                semanticAction.setAuthenticationRequired(false);
            }
            String error = enterCode.getError();
            if (error == null) {
                error = PhoneSetupCopy.INSTANCE.getNOTIFY_ENTER_TEXT();
            }
            String str = error;
            contentIntent.setContentTitle(PhoneSetupCopy.INSTANCE.getNOTIFY_ENTER_TITLE()).setContentText(str).setStyle(new Notification.BigTextStyle().bigText(str)).setOngoing(true).setOnlyAlertOnce(false).setTimeoutAfter(600000L).addAction(semanticAction.build());
            if (enterCode.getPort() != null) {
                contentIntent.setSubText(PhoneSetupCopy.INSTANCE.getNOTIFY_WINDOW_FOUND());
            }
            Unit unit2 = Unit.INSTANCE;
        } else if (Intrinsics.areEqual(notice, PairingNotice.Working.INSTANCE)) {
            Intrinsics.checkNotNullExpressionValue(contentIntent.setContentTitle(PhoneSetupCopy.INSTANCE.getNOTIFY_WORKING()).setOngoing(true).setOnlyAlertOnce(true).setProgress(0, 0, true), "setProgress(...)");
        } else if (Intrinsics.areEqual(notice, PairingNotice.Done.INSTANCE)) {
            Intrinsics.checkNotNullExpressionValue(contentIntent.setContentTitle(PhoneSetupCopy.INSTANCE.getNOTIFY_DONE_TITLE()).setContentText(PhoneSetupCopy.INSTANCE.getNOTIFY_DONE_TEXT()).setAutoCancel(true).setOnlyAlertOnce(true).setTimeoutAfter(8000L), "setTimeoutAfter(...)");
        } else {
            if (!(notice instanceof PairingNotice.Problem)) {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkNotNullExpressionValue(contentIntent.setContentTitle(((PairingNotice.Problem) notice).getTitle()).setContentText(PhoneSetupCopy.INSTANCE.getNOTIFY_PROBLEM_TEXT()).setAutoCancel(true), "setAutoCancel(...)");
        }
        if (z && ((PairingNotice.EnterCode) notice).getQuiet()) {
            contentIntent.setOnlyAlertOnce(true).setGroup(QUIET_GROUP).setGroupAlertBehavior(1);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PairingNotifier pairingNotifier = this;
            notificationManager.notify(ID, contentIntent.build());
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaPairing", "pairing notification not posted", thM9752exceptionOrNullimpl);
        }
        if (!notificationManager.areNotificationsEnabled()) {
            Log.w("MikaPairing", "notifications are off for Mika; the pairing notice is dropped");
            return;
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(id);
        if (notificationChannel == null || notificationChannel.getImportance() >= 4) {
            return;
        }
        Log.i("MikaPairing", "pairing channel importance " + notificationChannel.getImportance() + "; it won't pop up");
    }

    public final void cancel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((NotificationManager) context.getSystemService(NotificationManager.class)).cancel(ID);
    }
}
