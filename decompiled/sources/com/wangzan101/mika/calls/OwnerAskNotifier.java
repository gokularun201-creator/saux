package com.wangzan101.mika.calls;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.MainActivity;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OwnerAskNotifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/calls/OwnerAskNotifier;", "Lcom/wangzan101/mika/calls/OwnerAsk;", "context", "Landroid/content/Context;", "questions", "Lcom/wangzan101/mika/calls/OwnerQuestions;", TerminalActivity.EXTRA_CONVERSATION, "", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/calls/OwnerQuestions;Ljava/lang/String;)V", HelperHandoff.KEY_TOKEN, "ask", "Lcom/wangzan101/mika/calls/OwnerReach;", "question", "onReply", "Lkotlin/Function1;", "", "cancel", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OwnerAskNotifier implements OwnerAsk {
    public static final String ACTION_REPLY = "com.wangzan101.mika.calls.OWNER_REPLY";
    public static final String EXTRA_CONVERSATION = "owner_ask_conversation";
    public static final String EXTRA_TOKEN = "owner_ask_token";
    public static final String KEY_REPLY = "owner_reply";
    private static final int NOTIFICATION_ID = 90118;
    private final Context context;
    private final String conversationId;
    private final OwnerQuestions questions;
    private String token;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public OwnerAskNotifier(Context context, OwnerQuestions questions, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(questions, "questions");
        this.context = context;
        this.questions = questions;
        this.conversationId = str;
    }

    @Override // com.wangzan101.mika.calls.OwnerAsk
    public OwnerReach ask(String question, final Function1<? super String, Unit> onReply) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(onReply, "onReply");
        String str = this.token;
        if (str != null) {
            this.questions.cancel(str);
            INSTANCE.dismiss(this.context);
        }
        this.token = null;
        boolean zOwnerAskReady = new CallNotifications(this.context).ownerAskReady();
        OwnerQuestions.Handle handleOpen = this.questions.open(this.conversationId, question, zOwnerAskReady, new Function1() { // from class: com.wangzan101.mika.calls.OwnerAskNotifier$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OwnerAskNotifier.ask$lambda$1(this.f$0, onReply, (String) obj);
            }
        });
        this.token = handleOpen.getToken();
        if (zOwnerAskReady && INSTANCE.post(this.context, handleOpen.getToken(), question, this.conversationId)) {
            return OwnerReach.Notified;
        }
        if (this.conversationId != null) {
            return OwnerReach.InConversation;
        }
        cancel();
        return OwnerReach.Unreachable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ask$lambda$1(OwnerAskNotifier ownerAskNotifier, Function1 function1, String reply) {
        Intrinsics.checkNotNullParameter(reply, "reply");
        INSTANCE.dismiss(ownerAskNotifier.context);
        function1.invoke(reply);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.calls.OwnerAsk
    public void cancel() {
        String str = this.token;
        if (str == null) {
            return;
        }
        this.token = null;
        this.questions.withdraw(str);
        INSTANCE.dismiss(this.context);
    }

    /* JADX INFO: compiled from: OwnerAskNotifier.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J*\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/calls/OwnerAskNotifier$Companion;", "", "<init>", "()V", "KEY_REPLY", "", "EXTRA_TOKEN", "EXTRA_CONVERSATION", "ACTION_REPLY", "NOTIFICATION_ID", "", "deliver", "", "context", "Landroid/content/Context;", "questions", "Lcom/wangzan101/mika/calls/OwnerQuestions;", HelperHandoff.KEY_TOKEN, TaskService.KEY_REPLY, TerminalActivity.EXTRA_CONVERSATION, "dismiss", "post", "", "question", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void deliver(Context context, OwnerQuestions questions, String token, String reply, String conversationId) {
            String strQuestion;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(questions, "questions");
            if (token == null) {
                return;
            }
            if (reply == null) {
                reply = "";
            }
            if (questions.answer(token, reply) || (strQuestion = questions.question(token)) == null) {
                return;
            }
            OwnerAskNotifier.INSTANCE.post(context, token, strQuestion, conversationId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void dismiss(Context context) {
            Object objM9749constructorimpl;
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                Companion companion = OwnerAskNotifier.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    notificationManager.cancel(OwnerAskNotifier.NOTIFICATION_ID);
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Result.m9748boximpl(objM9749constructorimpl);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean post(Context context, String token, String question, String conversationId) {
            Object objM9749constructorimpl;
            PendingIntent activity;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                RemoteInput remoteInputBuild = new RemoteInput.Builder(OwnerAskNotifier.KEY_REPLY).setLabel(context.getString(R.string.calls_owner_ask_hint)).build();
                Intrinsics.checkNotNullExpressionValue(remoteInputBuild, "build(...)");
                Intent intentPutExtra = new Intent(context, (Class<?>) OwnerReplyReceiver.class).setAction(OwnerAskNotifier.ACTION_REPLY).putExtra(OwnerAskNotifier.EXTRA_TOKEN, token).putExtra(OwnerAskNotifier.EXTRA_CONVERSATION, conversationId);
                Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
                Notification.Action.Builder semanticAction = new Notification.Action.Builder((Icon) null, context.getString(R.string.calls_owner_ask_reply), PendingIntent.getBroadcast(context, OwnerAskNotifier.NOTIFICATION_ID, intentPutExtra, 167772160)).addRemoteInput(remoteInputBuild).setAllowGeneratedReplies(false).setSemanticAction(1);
                Intrinsics.checkNotNullExpressionValue(semanticAction, "setSemanticAction(...)");
                if (Build.VERSION.SDK_INT >= 31) {
                    semanticAction.setAuthenticationRequired(false);
                }
                if (conversationId != null) {
                    activity = TaskService.INSTANCE.openApp$app_release(context, conversationId);
                } else {
                    activity = PendingIntent.getActivity(context, OwnerAskNotifier.NOTIFICATION_ID, new Intent(context, (Class<?>) MainActivity.class).addFlags(268435456).putExtra(MainActivity.EXTRA_OPEN_CALLS, true), 201326592);
                }
                Notification notificationBuild = new Notification.Builder(context, CallNotifications.OWNER_ASK_CHANNEL).setSmallIcon(android.R.drawable.sym_action_call).setContentTitle(context.getString(R.string.calls_owner_ask_title)).setContentText(question).setStyle(new Notification.BigTextStyle().bigText(question)).setCategory(NotificationCompat.CATEGORY_MESSAGE).setVisibility(0).setOngoing(true).setOnlyAlertOnce(true).setContentIntent(activity).addAction(semanticAction.build()).build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (notificationManager == null) {
                    return false;
                }
                notificationManager.notify(OwnerAskNotifier.NOTIFICATION_ID, notificationBuild);
                objM9749constructorimpl = Result.m9749constructorimpl(true);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }
    }
}
