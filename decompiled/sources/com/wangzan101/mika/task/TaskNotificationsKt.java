package com.wangzan101.mika.task;

import android.app.Application;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.chat.ui.ScreenCopy;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.TaskStage;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.run.Channel;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.DeliveryState;
import com.wangzan101.mika.core.run.Outbox;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.takeover.TakeoverActivity;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TaskNotifications.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001e\u0010\b\u001a\u00020\t*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\u001c\u0010\f\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\f\u0010\r\u001a\u00020\u000b*\u00020\u0002H\u0000\u001a\f\u0010\u000e\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0014\u0010\u0010\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0000\u001a\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a,\u0010\u0016\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0000\u001a$\u0010\u001b\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0000\u001a$\u0010\u001d\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001aH\u0000\u001a*\u0010 \u001a\u00020!*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0011H\u0080@¢\u0006\u0002\u0010$\u001a\"\u0010%\u001a\u00020&*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010'\u001a\u00020!H\u0080@¢\u0006\u0002\u0010(\u001a#\u0010)\u001a\u0004\u0018\u00010\u001a*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0006H\u0000¢\u0006\u0002\u0010*\u001a,\u0010\u0018\u001a\u00020\u0015*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0000\u001a\u0018\u0010+\u001a\u00020,*\u00020\u00022\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0011H\u0000¨\u0006."}, d2 = {"awaitingUser", "", "Lcom/wangzan101/mika/task/TaskService;", "run", "Lcom/wangzan101/mika/task/TaskRun;", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "takeoverFirst", "startInForeground", "", "n", "Landroid/app/Notification;", "progressNotification", "preparingNotification", "answerTooLate", "attentionNotification", "takeoverTitle", "", HelperHandoff.KEY_REASON, "takeoverActions", "", "Landroid/app/Notification$Action;", "takeoverAction", TerminalActivity.EXTRA_TITLE, "action", "code", "", "replyAction", "options", "answerAction", "option", "index", "prepareResult", "Lcom/wangzan101/mika/core/run/Delivery$Result;", "end", "deliveryId", "(Lcom/wangzan101/mika/task/TaskService;Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/core/agent/TaskState;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyResult", "Lcom/wangzan101/mika/core/run/DeliveryState;", "result", "(Lcom/wangzan101/mika/task/TaskService;Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/core/run/Delivery$Result;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failureStreak", "(Lcom/wangzan101/mika/task/TaskService;Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/core/agent/TaskState;)Ljava/lang/Integer;", "openApp", "Landroid/app/PendingIntent;", "threadId", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskNotificationsKt {

    /* JADX INFO: compiled from: TaskNotifications.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Takeover.Problem.values().length];
            try {
                iArr[Takeover.Problem.MoveToMainFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Takeover.Problem.WebBusy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Takeover.Problem.MoveBackFailed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskNotificationsKt$notifyResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskNotifications.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskNotificationsKt", f = "TaskNotifications.kt", i = {0, 0}, l = {246}, m = "notifyResult", n = {"run", "started"}, s = {"L$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskNotificationsKt.notifyResult(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskNotificationsKt$prepareResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskNotifications.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskNotificationsKt", f = "TaskNotifications.kt", i = {0}, l = {239}, m = "prepareResult", n = {"result"}, s = {"L$0"})
    static final class C17291 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C17291(Continuation<? super C17291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskNotificationsKt.prepareResult(null, null, null, null, this);
        }
    }

    public static final boolean awaitingUser(TaskService taskService, TaskRun run, TaskState state) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(state, "state");
        return ((state instanceof TaskState.WaitingTakeover) && run.getTakeoverStage().getValue() == Takeover.Stage.None) ? false : true;
    }

    public static final boolean takeoverFirst(TaskService taskService, TaskRun run) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Takeover takeover = run.getTakeover();
        if (takeover != null) {
            return taskService.getTakeoverQueue$app_release().isFirst(takeover);
        }
        return true;
    }

    public static final void startInForeground(TaskService taskService, TaskRun taskRun, Notification n) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(n, "n");
        int iId$app_release = taskRun != null ? taskService.id$app_release(1, taskRun) : 1;
        if (Build.VERSION.SDK_INT >= 34) {
            taskService.startForeground(iId$app_release, n, 1073741824);
        } else {
            taskService.startForeground(iId$app_release, n);
        }
    }

    public static final Notification progressNotification(final TaskService taskService, TaskRun run, TaskState state) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(state, "state");
        TaskStage current = run.getChipStages().getCurrent();
        String str = null;
        String strTaskChip = Build.VERSION.SDK_INT >= 36 ? TaskChipKt.taskChip(run.getProvenance().getOrigin(), state, current) : null;
        String second = (strTaskChip == null || !(state instanceof TaskState.Running)) ? TaskService.INSTANCE.describe$app_release(state, new Function1() { // from class: com.wangzan101.mika.task.TaskNotificationsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskNotificationsKt.progressNotification$lambda$1(taskService, (String) obj);
            }
        }).getSecond() : TaskChipKt.chipDetail((TaskState.Running) state, current);
        if (run.getMuteFailedFor() != null) {
            str = StringUtils.LF + UiTextKt.tr(R.string.task_may_make_sound, new Object[0]);
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        boolean z = state instanceof TaskState.WaitingTakeover;
        if (z && !takeoverFirst(taskService, run)) {
            str2 = StringUtils.LF + TaskService.INSTANCE.getTAKEOVER_QUEUED$app_release();
        }
        String str3 = str + str2;
        Notification.Builder smallIcon = new Notification.Builder(taskService, TaskService.CHANNEL_PROGRESS).setSmallIcon(R.drawable.ic_notification);
        int i = R.string.task_notif_title;
        ScreenCopy screenCopy = ScreenCopy.INSTANCE;
        String triggerCondition = run.getTriggerCondition();
        if (triggerCondition == null) {
            triggerCondition = run.getGoal();
        }
        Notification.Builder contentIntent = smallIcon.setContentTitle(UiTextKt.tr(i, screenCopy.plain(triggerCondition))).setContentText(second + str3).setStyle(new Notification.BigTextStyle().bigText(second + str3)).setOngoing(true).setOnlyAlertOnce(true).setContentIntent(openApp(taskService, run.getConversationId()));
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        if (Build.VERSION.SDK_INT >= 36 && strTaskChip != null) {
            contentIntent.setForegroundServiceBehavior(1);
            contentIntent.setShortCriticalText(strTaskChip);
            contentIntent.getExtras().putBoolean("android.requestPromotedOngoing", true);
        }
        int size = taskService.getCenter$app_release().running().size();
        if (size >= 2) {
            contentIntent.setSubText(UiTextKt.trPlural(R.plurals.task_active, size, new Object[0]));
        }
        if (z) {
            if (!awaitingUser(taskService, run, state) || !takeoverFirst(taskService, run)) {
                Intrinsics.checkNotNullExpressionValue(contentIntent.addAction(action(taskService, run, UiTextKt.tr(R.string.chat_stop, new Object[0]), TaskService.ACTION_CANCEL, 2)), "addAction(...)");
            } else {
                Iterator<T> it = takeoverActions(taskService, run).iterator();
                while (it.hasNext()) {
                    contentIntent.addAction((Notification.Action) it.next());
                }
                Unit unit = Unit.INSTANCE;
            }
        } else if (state instanceof TaskState.WaitingInput) {
            contentIntent.addAction(replyAction(taskService, run, ((TaskState.WaitingInput) state).getOptions()));
            Intrinsics.checkNotNull(contentIntent.addAction(action(taskService, run, UiTextKt.tr(R.string.chat_stop, new Object[0]), TaskService.ACTION_CANCEL, 2)));
        } else {
            if ((state instanceof TaskState.Held) && ((TaskState.Held) state).getReason().getResumable()) {
                contentIntent.addAction(action(taskService, run, UiTextKt.tr(R.string.chat_continue, new Object[0]), TaskService.ACTION_RESUME, 1));
            }
            Intrinsics.checkNotNull(contentIntent.addAction(action(taskService, run, UiTextKt.tr(R.string.chat_stop, new Object[0]), TaskService.ACTION_CANCEL, 2)));
        }
        Notification notificationBuild = contentIntent.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String progressNotification$lambda$1(TaskService taskService, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfirmationNotifier.INSTANCE.appLabel(taskService, it);
    }

    public static final Notification preparingNotification(TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Notification notificationBuild = new Notification.Builder(taskService, TaskService.CHANNEL_PROGRESS).setSmallIcon(R.drawable.ic_notification).setContentTitle("Mika").setContentText(TaskService.INSTANCE.getPREPARING$app_release()).setOngoing(true).setOnlyAlertOnce(true).setContentIntent(openApp$default(taskService, null, 1, null)).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public static final boolean answerTooLate(final TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        return new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.wangzan101.mika.task.TaskNotificationsKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TaskNotificationsKt.answerTooLate$lambda$3(taskService);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void answerTooLate$lambda$3(TaskService taskService) {
        Toast.makeText(taskService, taskService.getString(R.string.input_too_late, new Object[]{15L}), 1).show();
    }

    public static final Notification attentionNotification(TaskService taskService, TaskRun run, TaskState state) {
        Pair pair;
        String string;
        StateFlow<Takeover.Problem> problem;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!awaitingUser(taskService, run, state)) {
            return null;
        }
        Application application = taskService.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        boolean zBooleanValue = ((MikaApp) application).getCapsule().getShowing().getValue().booleanValue();
        if (state instanceof TaskState.WaitingConfirmation) {
            return ConfirmationNotifier.INSTANCE.build(taskService, TaskService.CHANNEL_ATTENTION, (TaskState.WaitingConfirmation) state, TaskService.class, TaskService.ACTION_APPROVE, TaskService.ACTION_DECLINE, openApp(taskService, run.getConversationId()), run.getSlot() * 100, TuplesKt.to(TaskService.EXTRA_RUN, run.getKey()), zBooleanValue);
        }
        boolean z = state instanceof TaskState.WaitingTakeover;
        if (z && !takeoverFirst(taskService, run)) {
            return null;
        }
        int i = 0;
        if (z) {
            Takeover takeover = run.getTakeover();
            Takeover.Problem value = (takeover == null || (problem = takeover.getProblem()) == null) ? null : problem.getValue();
            int i2 = value == null ? -1 : WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
            if (i2 == -1) {
                string = run.getTakeoverStage().getValue() == Takeover.Stage.HandedOver ? taskService.getString(R.string.takeover_handed_over_hint) : null;
            } else if (i2 == 1) {
                string = taskService.getString(R.string.takeover_move_to_main_failed);
            } else if (i2 == 2) {
                string = taskService.getString(R.string.takeover_web_busy);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                string = taskService.getString(R.string.takeover_move_back_failed);
            }
            TaskState.WaitingTakeover waitingTakeover = (TaskState.WaitingTakeover) state;
            String strPaymentLines = StatusCopy.INSTANCE.paymentLines(waitingTakeover.getItem(), waitingTakeover.getAmount(), waitingTakeover.getAddress());
            Takeover takeover2 = run.getTakeover();
            int iBehind = takeover2 != null ? taskService.getTakeoverQueue$app_release().behind(takeover2) : 0;
            pair = TuplesKt.to(takeoverTitle(taskService, waitingTakeover.getReason()), CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{waitingTakeover.getMessage(), strPaymentLines, string, iBehind > 0 ? UiTextKt.trPlural(R.plurals.task_behind, iBehind, new Object[0]) : null}), StringUtils.LF, null, null, 0, null, null, 62, null));
        } else {
            if (!(state instanceof TaskState.WaitingInput)) {
                return null;
            }
            pair = TuplesKt.to(taskService.getString(R.string.input_title), ((TaskState.WaitingInput) state).getPrompt() + StringUtils.LF + taskService.getString(R.string.no_answer_note, new Object[]{15L}));
        }
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        Notification.Builder contentIntent = new Notification.Builder(taskService, TaskService.CHANNEL_ATTENTION).setSmallIcon(R.drawable.ic_notification).setContentTitle(str).setContentText(str2).setStyle(new Notification.BigTextStyle().bigText(str2)).setCategory(NotificationCompat.CATEGORY_REMINDER).setOnlyAlertOnce(true).setContentIntent(openApp(taskService, run.getConversationId()));
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        if (zBooleanValue) {
            TaskServiceKt.alertQuietly(contentIntent);
        }
        if (!z) {
            if (state instanceof TaskState.WaitingInput) {
                TaskState.WaitingInput waitingInput = (TaskState.WaitingInput) state;
                contentIntent.addAction(replyAction(taskService, run, waitingInput.getOptions()));
                List<String> options = waitingInput.getOptions();
                if (options == null) {
                    options = CollectionsKt.emptyList();
                }
                for (Object obj : CollectionsKt.take(options, 2)) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    contentIntent.addAction(answerAction(taskService, run, (String) obj, i));
                    i = i3;
                }
            }
        } else {
            Iterator<T> it = takeoverActions(taskService, run).iterator();
            while (it.hasNext()) {
                contentIntent.addAction((Notification.Action) it.next());
            }
        }
        return contentIntent.build();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String takeoverTitle(TaskService taskService, String reason) {
        int i;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        switch (reason.hashCode()) {
            case -786681338:
                if (reason.equals(AgentLoop.PAYMENT)) {
                    i = R.string.takeover_reason_payment;
                    String string = taskService.getString(R.string.takeover_title_reason, new Object[]{taskService.getString(i)});
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                break;
            case 103149417:
                if (reason.equals("login")) {
                    i = R.string.takeover_reason_login;
                    String string2 = taskService.getString(R.string.takeover_title_reason, new Object[]{taskService.getString(i)});
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
                break;
            case 552567418:
                if (reason.equals("captcha")) {
                    i = R.string.takeover_reason_captcha;
                    String string3 = taskService.getString(R.string.takeover_title_reason, new Object[]{taskService.getString(i)});
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    return string3;
                }
                break;
            case 565719004:
                if (reason.equals("decision")) {
                    i = R.string.takeover_reason_decision;
                    String string4 = taskService.getString(R.string.takeover_title_reason, new Object[]{taskService.getString(i)});
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    return string4;
                }
                break;
            case 1822857745:
                if (reason.equals("access_blocked")) {
                    i = R.string.takeover_reason_access_blocked;
                    String string5 = taskService.getString(R.string.takeover_title_reason, new Object[]{taskService.getString(i)});
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    return string5;
                }
                break;
        }
        String string6 = taskService.getString(R.string.takeover_title);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        return string6;
    }

    public static final List<Notification.Action> takeoverActions(TaskService taskService, TaskRun run) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        String string = taskService.getString(R.string.action_cancel_task);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Notification.Action action = action(taskService, run, string, TaskService.ACTION_CANCEL, 2);
        if (run.getTakeoverStage().getValue() == Takeover.Stage.HandedOver) {
            String string2 = taskService.getString(R.string.action_hand_back);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = taskService.getString(R.string.action_finished_myself);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return CollectionsKt.listOf((Object[]) new Notification.Action[]{takeoverAction(taskService, run, string2, TaskService.ACTION_HAND_BACK, 4), takeoverAction(taskService, run, string3, TaskService.ACTION_FINISHED_MYSELF, 5), action});
        }
        String string4 = taskService.getString(R.string.action_take_over);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = taskService.getString(R.string.action_skip);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return CollectionsKt.listOf((Object[]) new Notification.Action[]{takeoverAction(taskService, run, string4, TaskService.ACTION_TAKE_OVER, 3), takeoverAction(taskService, run, string5, TaskService.ACTION_SKIP, 7), action});
    }

    public static final Notification.Action takeoverAction(TaskService taskService, TaskRun run, String title, String action, int i) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(action, "action");
        TaskService taskService2 = taskService;
        int slot = i + (run.getSlot() * 100);
        Intent intentPutExtra = new Intent(taskService2, (Class<?>) TakeoverActivity.class).setAction(action).addFlags(268435456).putExtra(TaskService.EXTRA_RUN, run.getKey());
        Takeover takeover = run.getTakeover();
        if (takeover != null) {
            intentPutExtra.putExtra(TaskService.EXTRA_WAIT_KEY, takeover.getWaitKey());
        }
        Unit unit = Unit.INSTANCE;
        Notification.Action actionBuild = new Notification.Action.Builder((Icon) null, title, PendingIntent.getActivity(taskService2, slot, intentPutExtra, 201326592)).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        return actionBuild;
    }

    public static final Notification.Action replyAction(TaskService taskService, TaskRun run, List<String> list) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        RemoteInput.Builder label = new RemoteInput.Builder(TaskService.KEY_REPLY).setLabel(taskService.getString(R.string.reply_hint));
        List<String> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            label.setChoices((CharSequence[]) list2.toArray(new String[0]));
        }
        RemoteInput remoteInputBuild = label.build();
        Intrinsics.checkNotNullExpressionValue(remoteInputBuild, "build(...)");
        TaskService taskService2 = taskService;
        Notification.Action actionBuild = new Notification.Action.Builder((Icon) null, taskService.getString(R.string.action_reply), PendingIntent.getService(taskService2, (run.getSlot() * 100) + 6, new Intent(taskService2, (Class<?>) TaskService.class).setAction(TaskService.ACTION_ANSWER).putExtra(TaskService.EXTRA_RUN, run.getKey()), 167772160)).addRemoteInput(remoteInputBuild).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        return actionBuild;
    }

    public static final Notification.Action answerAction(TaskService taskService, TaskRun run, String option, int i) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(option, "option");
        TaskService taskService2 = taskService;
        Notification.Action actionBuild = new Notification.Action.Builder((Icon) null, option, PendingIntent.getService(taskService2, i + 10 + (run.getSlot() * 100), new Intent(taskService2, (Class<?>) TaskService.class).setAction(TaskService.ACTION_ANSWER).putExtra(TaskService.EXTRA_ANSWER, option).putExtra(TaskService.EXTRA_RUN, run.getKey()), 201326592)).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        return actionBuild;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object prepareResult(TaskService taskService, TaskRun taskRun, TaskState taskState, String str, Continuation<? super Delivery.Result> continuation) {
        C17291 c17291;
        if (continuation instanceof C17291) {
            c17291 = (C17291) continuation;
            if ((c17291.label & Integer.MIN_VALUE) != 0) {
                c17291.label -= Integer.MIN_VALUE;
            } else {
                c17291 = new C17291(continuation);
            }
        } else {
            c17291 = new C17291(continuation);
        }
        C17291 c17292 = c17291;
        Object obj = c17292.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17292.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Delivery.Result result = (Delivery.Result) c17292.L$0;
            ResultKt.throwOnFailure(obj);
            return result;
        }
        ResultKt.throwOnFailure(obj);
        Delivery.Result resultResultDelivery$app_release = TaskService.INSTANCE.resultDelivery$app_release(str, taskRun.getConversationId(), taskState, failureStreak(taskService, taskRun, taskState));
        ChannelPeer channelPeer = taskRun.getChannelPeer();
        if (channelPeer == null) {
            channelPeer = new ChannelPeer("local", "phone-owner", taskRun.getConversationId());
        }
        ChannelPeer channelPeer2 = channelPeer;
        ResultDelivery resultDelivery = ResultDelivery.INSTANCE;
        Outbox outbox$app_release = taskService.getOutbox$app_release();
        Channel channelChannelFor = TaskQueueOpsKt.channelFor(taskService, channelPeer2, taskRun.getTriggerWindowKey() != null);
        List<SharedFile> value = taskRun.getSharedFiles().getValue();
        c17292.L$0 = resultResultDelivery$app_release;
        c17292.label = 1;
        return resultDelivery.prepare(outbox$app_release, channelChannelFor, channelPeer2, resultResultDelivery$app_release, value, c17292) == coroutine_suspended ? coroutine_suspended : resultResultDelivery$app_release;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object notifyResult(TaskService taskService, TaskRun taskRun, Delivery.Result result, Continuation<? super DeliveryState> continuation) {
        AnonymousClass1 anonymousClass1;
        TaskRun taskRun2;
        long j;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objSend = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSend);
            ChannelPeer channelPeer = taskRun.getChannelPeer();
            if (channelPeer == null) {
                channelPeer = new ChannelPeer("local", "phone-owner", taskRun.getConversationId());
            }
            ChannelPeer channelPeer2 = channelPeer;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ResultDelivery resultDelivery = ResultDelivery.INSTANCE;
            Outbox outbox$app_release = taskService.getOutbox$app_release();
            Channel channelChannelFor = TaskQueueOpsKt.channelFor(taskService, channelPeer2, taskRun.getTriggerWindowKey() != null);
            anonymousClass2.L$0 = taskRun;
            anonymousClass2.J$0 = jElapsedRealtime;
            anonymousClass2.label = 1;
            objSend = resultDelivery.send(outbox$app_release, channelChannelFor, channelPeer2, result, anonymousClass2);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
            taskRun2 = taskRun;
            j = jElapsedRealtime;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass2.J$0;
            taskRun2 = (TaskRun) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objSend);
        }
        DeliveryState deliveryState = (DeliveryState) objSend;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Log.i("MikaTask", "result " + deliveryState + ": delivery " + (jElapsedRealtime2 - j) + " ms, since ready " + (taskRun2.getResultReadyAtMs() > 0 ? jElapsedRealtime2 - taskRun2.getResultReadyAtMs() : -1L) + " ms");
        return deliveryState;
    }

    public static final Integer failureStreak(TaskService taskService, TaskRun run, TaskState end) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(end, "end");
        String triggerWindowKey = run.getTriggerWindowKey();
        if (triggerWindowKey == null || (end instanceof TaskState.Succeeded) || Intrinsics.areEqual(end, TaskState.Cancelled.INSTANCE)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(TriggerRuntime.INSTANCE.failureStreakBefore(taskService, triggerWindowKey)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = 0;
        }
        Integer numValueOf = Integer.valueOf(((Number) objM9749constructorimpl).intValue() + 1);
        if (numValueOf.intValue() >= 3) {
            return numValueOf;
        }
        return null;
    }

    public static final Notification.Action action(TaskService taskService, TaskRun run, String title, String action, int i) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(action, "action");
        TaskService taskService2 = taskService;
        Notification.Action actionBuild = new Notification.Action.Builder((Icon) null, title, PendingIntent.getService(taskService2, i + (run.getSlot() * 100), new Intent(taskService2, (Class<?>) TaskService.class).setAction(action).putExtra(TaskService.EXTRA_RUN, run.getKey()), 201326592)).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
        return actionBuild;
    }

    public static final PendingIntent openApp(TaskService taskService, String str) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        return TaskService.INSTANCE.openApp$app_release(taskService, str);
    }

    public static /* synthetic */ PendingIntent openApp$default(TaskService taskService, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return openApp(taskService, str);
    }
}
