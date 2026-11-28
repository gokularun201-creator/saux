package com.wangzan101.mika.task;

import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskRelockOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u001e\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0080@¢\u0006\u0002\u0010\u0006\u001a\u0014\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\f\u0010\u000b\u001a\u00020\b*\u00020\u0002H\u0000\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u001c\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¨\u0006\u0012"}, d2 = {"noteTaskUnlock", "", "Lcom/wangzan101/mika/task/TaskService;", "finishTaskRelock", "ignore", "Lcom/wangzan101/mika/task/TaskRun;", "(Lcom/wangzan101/mika/task/TaskService;Lcom/wangzan101/mika/task/TaskRun;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemLockConfirmed", "", "keyguard", "Landroid/app/KeyguardManager;", "startUnlockGuard", "clearUnlockGuardIfSafe", "notifyRelockFailed", "notifyUnlockRecoveryNeeded", TerminalActivity.EXTRA_CONVERSATION, "", NotificationCompat.CATEGORY_STATUS, "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskRelockOpsKt {

    /* JADX INFO: compiled from: TaskRelockOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TaskRelock.Decision.values().length];
            try {
                iArr[TaskRelock.Decision.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaskRelock.Decision.WAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TaskRelock.Decision.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TaskRelock.Decision.WAIT_IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TaskRelock.Decision.LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRelockOpsKt$finishTaskRelock$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRelockOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRelockOpsKt", f = "TaskRelockOps.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {133, MotionEventCompat.AXIS_GENERIC_11, 67}, m = "finishTaskRelock", n = {"$this$finishTaskRelock", "ignore", "$this$withLock_u24default$iv", "$this$finishTaskRelock", "ignore", "$this$withLock_u24default$iv", "keyguard", "before", "$this$finishTaskRelock", "ignore", "$this$withLock_u24default$iv", "keyguard"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRelockOpsKt.finishTaskRelock(null, null, this);
        }
    }

    public static final void noteTaskUnlock(TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        taskService.getTaskRelock().unlocked(ScreenAccessibility.INSTANCE.mainInteractionCount());
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00fe A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:14:0x0048, B:62:0x0139, B:86:0x0196, B:47:0x00fe, B:54:0x0115, B:56:0x011b, B:77:0x0177, B:78:0x017c, B:79:0x017d, B:80:0x0181, B:81:0x0185, B:19:0x006a, B:34:0x00ce, B:36:0x00dc, B:37:0x00e1, B:38:0x00e7, B:82:0x0189, B:83:0x018e, B:84:0x018f, B:85:0x0193, B:28:0x009e, B:30:0x00af), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x0139 A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x006e, blocks: (B:14:0x0048, B:62:0x0139, B:86:0x0196, B:47:0x00fe, B:54:0x0115, B:56:0x011b, B:77:0x0177, B:78:0x017c, B:79:0x017d, B:80:0x0181, B:81:0x0185, B:19:0x006a, B:34:0x00ce, B:36:0x00dc, B:37:0x00e1, B:38:0x00e7, B:82:0x0189, B:83:0x018e, B:84:0x018f, B:85:0x0193, B:28:0x009e, B:30:0x00af), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0144 A[Catch: all -> 0x016a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x016a, blocks: (B:60:0x0130, B:64:0x0144), top: B:93:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181 A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:14:0x0048, B:62:0x0139, B:86:0x0196, B:47:0x00fe, B:54:0x0115, B:56:0x011b, B:77:0x0177, B:78:0x017c, B:79:0x017d, B:80:0x0181, B:81:0x0185, B:19:0x006a, B:34:0x00ce, B:36:0x00dc, B:37:0x00e1, B:38:0x00e7, B:82:0x0189, B:83:0x018e, B:84:0x018f, B:85:0x0193, B:28:0x009e, B:30:0x00af), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0185 A[Catch: all -> 0x006e, TryCatch #2 {all -> 0x006e, blocks: (B:14:0x0048, B:62:0x0139, B:86:0x0196, B:47:0x00fe, B:54:0x0115, B:56:0x011b, B:77:0x0177, B:78:0x017c, B:79:0x017d, B:80:0x0181, B:81:0x0185, B:19:0x006a, B:34:0x00ce, B:36:0x00dc, B:37:0x00e1, B:38:0x00e7, B:82:0x0189, B:83:0x018e, B:84:0x018f, B:85:0x0193, B:28:0x009e, B:30:0x00af), top: B:95:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0119 -> B:76:0x0174). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0121 -> B:76:0x0174). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0123 -> B:59:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0161 -> B:70:0x0163). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object finishTaskRelock(com.wangzan101.mika.task.TaskService r19, com.wangzan101.mika.task.TaskRun r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.TaskRelockOpsKt.finishTaskRelock(com.wangzan101.mika.task.TaskService, com.wangzan101.mika.task.TaskRun, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object finishTaskRelock$default(TaskService taskService, TaskRun taskRun, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            taskRun = null;
        }
        return finishTaskRelock(taskService, taskRun, continuation);
    }

    private static final long finishTaskRelock$lambda$3$count() {
        return ScreenAccessibility.INSTANCE.mainInteractionCount();
    }

    private static final boolean finishTaskRelock$lambda$3$runsRemain(TaskService taskService, TaskRun taskRun) {
        List<TaskRun> listRuns = taskService.getCenter$app_release().runs();
        if ((listRuns instanceof Collection) && listRuns.isEmpty()) {
            return false;
        }
        Iterator<T> it = listRuns.iterator();
        while (it.hasNext()) {
            if (((TaskRun) it.next()) != taskRun) {
                return true;
            }
        }
        return false;
    }

    private static final ScreenAccessibility finishTaskRelock$lambda$3$accessibility() {
        return ScreenAccessibility.INSTANCE.getInstance().getValue();
    }

    private static final TaskRelock.Decision finishTaskRelock$lambda$3$decision(TaskService taskService, KeyguardManager keyguardManager, TaskRun taskRun) {
        TaskRelock taskRelock = taskService.getTaskRelock();
        boolean zFinishTaskRelock$lambda$3$runsRemain = finishTaskRelock$lambda$3$runsRemain(taskService, taskRun);
        Intrinsics.checkNotNull(keyguardManager);
        return taskRelock.decide(zFinishTaskRelock$lambda$3$runsRemain, systemLockConfirmed(taskService, keyguardManager), finishTaskRelock$lambda$3$count(), finishTaskRelock$lambda$3$accessibility() != null && taskService.getKeeper$app_release().getPage().getValue() == null);
    }

    public static final boolean systemLockConfirmed(TaskService taskService, KeyguardManager keyguard) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(keyguard, "keyguard");
        return keyguard.isKeyguardLocked() && (!keyguard.isKeyguardSecure() || keyguard.isDeviceLocked());
    }

    public static final boolean startUnlockGuard(TaskService taskService) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        TaskService.INSTANCE.ensureChannels$app_release(taskService);
        NotificationManager notificationManager = (NotificationManager) taskService.getSystemService(NotificationManager.class);
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(TaskService.CHANNEL_ATTENTION);
        if (notificationChannel == null || !notificationManager.areNotificationsEnabled() || notificationChannel.getImportance() == 0) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            notificationManager.notify(5, new Notification.Builder(taskService, TaskService.CHANNEL_ATTENTION).setSmallIcon(R.drawable.ic_notification).setContentTitle(UiTextKt.tr(R.string.relock_guard_title, new Object[0])).setContentText(UiTextKt.tr(R.string.relock_guard_body, new Object[0])).setStyle(new Notification.BigTextStyle().bigText(UiTextKt.tr(R.string.relock_guard_body, new Object[0]))).setContentIntent(TaskNotificationsKt.openApp$default(taskService, null, 1, null)).setOngoing(true).build());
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

    public static final void clearUnlockGuardIfSafe(TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        if (taskService.getTaskRelock().hasPending()) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ((NotificationManager) taskService.getSystemService(NotificationManager.class)).cancel(5);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void notifyRelockFailed(TaskService taskService) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        TaskService.INSTANCE.ensureChannels$app_release(taskService);
        try {
            Result.Companion companion = Result.INSTANCE;
            ((NotificationManager) taskService.getSystemService(NotificationManager.class)).notify(5, new Notification.Builder(taskService, TaskService.CHANNEL_ATTENTION).setSmallIcon(R.drawable.ic_notification).setContentTitle(UiTextKt.tr(R.string.relock_failed_title, new Object[0])).setContentText(UiTextKt.tr(R.string.relock_failed_body, new Object[0])).setStyle(new Notification.BigTextStyle().bigText(UiTextKt.tr(R.string.relock_failed_body, new Object[0]))).setContentIntent(TaskNotificationsKt.openApp$default(taskService, null, 1, null)).setOngoing(true).build());
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void notifyUnlockRecoveryNeeded(TaskService taskService, String conversationId, String status) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(status, "status");
        TaskService.INSTANCE.ensureChannels$app_release(taskService);
        if (!new Regex("[a-z_]{1,50}").matches(status)) {
            status = null;
        }
        if (status == null) {
            status = "";
        }
        String str = UiTextKt.tr(R.string.unlock_recovery_body, new Object[0]) + (StringsKt.isBlank(status) ? "" : " (" + status + ")");
        try {
            Result.Companion companion = Result.INSTANCE;
            ((NotificationManager) taskService.getSystemService(NotificationManager.class)).notify(TaskService.INSTANCE.nextResultId$app_release(), new Notification.Builder(taskService, TaskService.CHANNEL_ATTENTION).setSmallIcon(R.drawable.ic_notification).setContentTitle(UiTextKt.tr(R.string.unlock_recovery_title, new Object[0])).setContentText(str).setStyle(new Notification.BigTextStyle().bigText(str)).setContentIntent(TaskNotificationsKt.openApp(taskService, conversationId)).setAutoCancel(true).build());
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }
}
