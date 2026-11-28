package com.wangzan101.mika.task;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.run.StoredRun;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.trigger.ConditionCheckKt;
import com.wangzan101.mika.core.trigger.ConditionDecision;
import com.wangzan101.mika.core.trigger.ConditionOutcome;
import com.wangzan101.mika.core.trigger.EditedSchedule;
import com.wangzan101.mika.core.trigger.Scheduled;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.trigger.TriggerEngine;
import com.wangzan101.mika.core.trigger.TriggerSnapshot;
import com.wangzan101.mika.core.trigger.TriggerStore;
import com.wangzan101.mika.core.trigger.TriggerWindow;
import com.wangzan101.mika.core.trigger.TriggerWindowState;
import com.wangzan101.mika.core.trigger.TriggersKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.ui.MainActivity;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TriggerRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0005J4\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0010J\u001e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010J\u001e\u0010 \u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tJ.\u0010\"\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0'2\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010(\u001a\u00020)2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0010J\u000e\u0010*\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010+\u001a\u00020,2\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010-\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u0005J\u0016\u0010/\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010J\u001e\u00100\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00101\u001a\u000202J\u0016\u00103\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u00104\u001a\u0002052\u0006\u0010\b\u001a\u00020\tH\u0002J \u00106\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u00104\u001a\u0002052\u0006\u0010\u001f\u001a\u00020\u0010H\u0002J\u0018\u00107\u001a\u0002082\u0006\u0010\b\u001a\u00020\t2\u0006\u00104\u001a\u000205H\u0002J(\u00109\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u00104\u001a\u0002052\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002J@\u0010;\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u00104\u001a\u0002052\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00102\n\u0010<\u001a\u00060=j\u0002`>2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010@\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002J \u0010A\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002J0\u0010B\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u0010H\u0002J\u001f\u0010E\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0002\u0010GR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/wangzan101/mika/task/TriggerRuntime;", "", "<init>", "()V", "recovered", "", "schedule", "Lcom/wangzan101/mika/core/trigger/Scheduled;", "context", "Landroid/content/Context;", "definition", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "replaceExisting", "edit", "Lcom/wangzan101/mika/core/trigger/EditedSchedule;", "threadId", "", "id", "change", "Lkotlin/Function1;", "exactAlarmSettings", "Landroid/content/Intent;", "promptExactAlarm", "rearm", "", "suspendAlarms", "fire", "syncTimeZone", "delivered", "key", "actionFailed", HelperHandoff.KEY_REASON, "interrupted", "recoverAfterServiceStop", UiStates.CHECKED, TaskService.EXTRA_GOAL, "outcome", "Lcom/wangzan101/mika/core/trigger/ConditionOutcome;", "list", "", "failureStreakBefore", "", "canScheduleExactly", "snapshot", "Lcom/wangzan101/mika/core/trigger/TriggerSnapshot;", "setEnabled", PocketGuardManager.ENABLED, "remove", "reschedule", "nextAtMs", "", "runNow", "store", "Lcom/wangzan101/mika/task/FileTriggerStore;", "recoverActive", "engine", "Lcom/wangzan101/mika/core/trigger/TriggerEngine;", "deliverReminder", "trigger", "reportStartFailure", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "before", "hasSavedResult", "reportUncertain", "notifyLocal", TerminalActivity.EXTRA_TITLE, "text", "arm", "atMs", "(Landroid/content/Context;Ljava/lang/Long;)V", "ACTION", "PREFS", "PROMPTED", "KEY_DEVICE_ZONE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TriggerRuntime {
    private static final String ACTION = "com.wangzan101.mika.task.TRIGGER_ALARM";
    private static final String KEY_DEVICE_ZONE = "device_timezone";
    private static final String PREFS = "triggers";
    private static final String PROMPTED = "exact_alarm_prompted";
    private static boolean recovered;
    public static final TriggerRuntime INSTANCE = new TriggerRuntime();
    public static final int $stable = 8;

    private TriggerRuntime() {
    }

    public static /* synthetic */ Scheduled schedule$default(TriggerRuntime triggerRuntime, Context context, TriggerDefinition triggerDefinition, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return triggerRuntime.schedule(context, triggerDefinition, z);
    }

    public final synchronized Scheduled schedule(Context context, TriggerDefinition definition, boolean replaceExisting) {
        boolean z;
        boolean zCanScheduleExactly;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(definition, "definition");
        FileTriggerStore fileTriggerStoreStore = store(context);
        z = false;
        if (replaceExisting) {
            if (!fileTriggerStoreStore.edit(definition)) {
                throw new IllegalStateException(UiTextKt.tr(R.string.trigger_deleted, new Object[0]).toString());
            }
        } else {
            fileTriggerStoreStore.upsert(definition);
        }
        engine(context, fileTriggerStoreStore).rearm(System.currentTimeMillis());
        zCanScheduleExactly = canScheduleExactly(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        if (ExactAlarmGuide.INSTANCE.shouldPrompt(zCanScheduleExactly, sharedPreferences.getBoolean(PROMPTED, false)) && promptExactAlarm(context)) {
            z = true;
        }
        if (z) {
            sharedPreferences.edit().putBoolean(PROMPTED, true).apply();
        }
        return new Scheduled(zCanScheduleExactly, z);
    }

    public final synchronized EditedSchedule edit(Context context, String threadId, String id, Function1<? super TriggerDefinition, TriggerDefinition> change) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(change, "change");
        TriggerDefinition triggerDefinition = store(context).get(id);
        if (triggerDefinition != null) {
            if (!Intrinsics.areEqual(triggerDefinition.getThreadId(), threadId)) {
                triggerDefinition = null;
            }
            if (triggerDefinition != null) {
                TriggerDefinition triggerDefinitionInvoke = change.invoke(triggerDefinition);
                if (Intrinsics.areEqual(triggerDefinitionInvoke.getId(), id) && Intrinsics.areEqual(triggerDefinitionInvoke.getThreadId(), threadId)) {
                    return new EditedSchedule(triggerDefinitionInvoke, schedule(context, triggerDefinitionInvoke, true));
                }
                return null;
            }
        }
        return null;
    }

    public final Intent exactAlarmSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intentAddFlags = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:" + context.getPackageName())).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }

    private final boolean promptExactAlarm(Context context) {
        Object objM9749constructorimpl;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (!notificationManager.areNotificationsEnabled()) {
            return false;
        }
        TaskService.INSTANCE.ensureChannels$app_release(context);
        PendingIntent activity = PendingIntent.getActivity(context, PROMPTED.hashCode(), exactAlarmSettings(context), 201326592);
        try {
            Result.Companion companion = Result.INSTANCE;
            TriggerRuntime triggerRuntime = this;
            notificationManager.notify(PROMPTED.hashCode(), new Notification.Builder(context, TaskService.CHANNEL_RESULT).setSmallIcon(R.drawable.ic_notification).setContentTitle(ExactAlarmGuide.INSTANCE.getTITLE()).setContentText(ExactAlarmGuide.INSTANCE.getBODY()).setStyle(new Notification.BigTextStyle().bigText(ExactAlarmGuide.INSTANCE.getBODY())).setContentIntent(activity).setAutoCancel(true).build());
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaTrigger", "exact alarm prompt failed", thM9752exceptionOrNullimpl);
        }
        return Result.m9756isSuccessimpl(objM9749constructorimpl);
    }

    public final synchronized void rearm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
            arm(context, null);
        } else {
            engine(context, store(context)).rearm(System.currentTimeMillis());
        }
    }

    public final synchronized void suspendAlarms(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        arm(context, null);
    }

    public final synchronized void fire(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
            arm(context, null);
        } else {
            engine(context, store(context)).fire(System.currentTimeMillis());
        }
    }

    public final synchronized void syncTimeZone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        String id = ZoneId.systemDefault().getId();
        String string = sharedPreferences.getString(KEY_DEVICE_ZONE, null);
        sharedPreferences.edit().putString(KEY_DEVICE_ZONE, id).apply();
        if (string != null && !Intrinsics.areEqual(string, id)) {
            TriggerEngine triggerEngineEngine = engine(context, store(context));
            long jCurrentTimeMillis = System.currentTimeMillis();
            ZoneId zoneIdOf = ZoneId.of(id);
            Intrinsics.checkNotNullExpressionValue(zoneIdOf, "of(...)");
            triggerEngineEngine.rezone(jCurrentTimeMillis, string, zoneIdOf);
        }
    }

    public final synchronized void delivered(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        FileTriggerStore fileTriggerStoreStore = store(context);
        TriggerStore.DefaultImpls.mark$default(fileTriggerStoreStore, key, TriggerWindowState.Delivered, null, 4, null);
        fileTriggerStoreStore.retireDeliveredOneShots();
        engine(context, fileTriggerStoreStore).rearm(System.currentTimeMillis());
    }

    public final synchronized void actionFailed(Context context, String key, String reason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(reason, "reason");
        FileTriggerStore fileTriggerStoreStore = store(context);
        List<TriggerWindow> listWindows = fileTriggerStoreStore.windows();
        if (!(listWindows instanceof Collection) || !listWindows.isEmpty()) {
            Iterator<T> it = listWindows.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((TriggerWindow) it.next()).getKey(), key)) {
                    fileTriggerStoreStore.mark(key, TriggerWindowState.Failed, StringsKt.take(reason, 160));
                    engine(context, fileTriggerStoreStore).rearm(System.currentTimeMillis());
                    return;
                }
            }
        }
    }

    public final synchronized void interrupted(Context context, String key, String reason) {
        Object next;
        TriggerDefinition triggerDefinition;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(reason, "reason");
        FileTriggerStore fileTriggerStoreStore = store(context);
        if (fileTriggerStoreStore.mark(key, TriggerWindowState.Unknown, reason)) {
            Iterator<T> it = fileTriggerStoreStore.windows().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TriggerWindow) next).getKey(), key));
            TriggerWindow triggerWindow = (TriggerWindow) next;
            if (triggerWindow != null && (triggerDefinition = fileTriggerStoreStore.get(triggerWindow.getTriggerId())) != null) {
                TriggerRuntime triggerRuntime = INSTANCE;
                if (!triggerRuntime.hasSavedResult(context, key)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        triggerRuntime.reportUncertain(context, triggerDefinition, key);
                        objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                    if (thM9752exceptionOrNullimpl != null) {
                        Log.w("MikaTrigger", "could not report interrupted task", thM9752exceptionOrNullimpl);
                    }
                }
            }
            engine(context, fileTriggerStoreStore).rearm(System.currentTimeMillis());
        }
    }

    public final synchronized void recoverAfterServiceStop(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        recoverActive(context, store(context), "task service stopped before result confirmation");
        rearm(context);
    }

    public final synchronized void checked(Context context, String key, String goal, String threadId, ConditionOutcome outcome) {
        Object next;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            FileTriggerStore fileTriggerStoreStore = store(context);
            Iterator<T> it = fileTriggerStoreStore.windows().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                TriggerWindow triggerWindow = (TriggerWindow) next;
                if (Intrinsics.areEqual(triggerWindow.getKey(), key) && triggerWindow.getState() == TriggerWindowState.Dispatched) {
                    break;
                }
            }
            TriggerWindow triggerWindow2 = (TriggerWindow) next;
            if (triggerWindow2 == null) {
                return;
            }
            if (outcome instanceof ConditionOutcome.Error) {
                fileTriggerStoreStore.mark(triggerWindow2.getKey(), TriggerWindowState.Failed, ((ConditionOutcome.Error) outcome).getReason());
                return;
            }
            TriggerDefinition triggerDefinition = fileTriggerStoreStore.get(triggerWindow2.getTriggerId());
            if (triggerDefinition == null) {
                return;
            }
            ConditionDecision conditionDecisionAfterCheck = ConditionCheckKt.afterCheck(triggerDefinition, (ConditionOutcome.Checked) outcome, System.currentTimeMillis(), triggerWindow2.getDueAtMs());
            fileTriggerStoreStore.upsert(conditionDecisionAfterCheck.getNext());
            if (!conditionDecisionAfterCheck.getFire()) {
                fileTriggerStoreStore.mark(triggerWindow2.getKey(), TriggerWindowState.Skipped, conditionDecisionAfterCheck.getReason());
                return;
            }
            TriggerStore.DefaultImpls.mark$default(fileTriggerStoreStore, triggerWindow2.getKey(), TriggerWindowState.ActionDispatched, null, 4, null);
            try {
                TaskService.INSTANCE.startTrigger(context, goal, threadId, key, null, null);
            } catch (Exception e) {
                reportStartFailure(context, fileTriggerStoreStore, triggerDefinition, triggerWindow2.getKey(), e, triggerDefinition);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized List<TriggerDefinition> list(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return store(context).all();
    }

    public final synchronized int failureStreakBefore(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return TriggersKt.failureStreakBefore(store(context).windows(), key);
    }

    public final boolean canScheduleExactly(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Build.VERSION.SDK_INT < 31 || ((AlarmManager) context.getSystemService(AlarmManager.class)).canScheduleExactAlarms();
    }

    public final synchronized TriggerSnapshot snapshot(Context context) {
        FileTriggerStore fileTriggerStoreStore;
        Intrinsics.checkNotNullParameter(context, "context");
        fileTriggerStoreStore = store(context);
        return new TriggerSnapshot(fileTriggerStoreStore.all(), fileTriggerStoreStore.windows());
    }

    public final synchronized boolean setEnabled(Context context, String id, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        return INSTANCE.engine(context, store(context)).setEnabled(id, enabled, System.currentTimeMillis());
    }

    public final synchronized void remove(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        FileTriggerStore fileTriggerStoreStore = store(context);
        fileTriggerStoreStore.remove(id);
        engine(context, fileTriggerStoreStore).rearm(System.currentTimeMillis());
    }

    public final synchronized void reschedule(Context context, String id, long nextAtMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        FileTriggerStore fileTriggerStoreStore = store(context);
        TriggerDefinition triggerDefinition = fileTriggerStoreStore.get(id);
        if (triggerDefinition != null) {
            fileTriggerStoreStore.upsert(TriggersKt.rescheduledTo(triggerDefinition, nextAtMs));
        }
        engine(context, fileTriggerStoreStore).rearm(System.currentTimeMillis());
    }

    public final synchronized void runNow(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        FileTriggerStore fileTriggerStoreStore = store(context);
        TriggerDefinition triggerDefinition = fileTriggerStoreStore.get(id);
        if (triggerDefinition == null) {
            throw new IllegalStateException(UiTextKt.tr(R.string.trigger_deleted, new Object[0]).toString());
        }
        TriggerWindow triggerWindowClaimNow = fileTriggerStoreStore.claimNow(id, System.currentTimeMillis());
        if (triggerWindowClaimNow == null) {
            throw new IllegalStateException(UiTextKt.tr(R.string.trigger_busy, new Object[0]).toString());
        }
        try {
            try {
                if (triggerDefinition.getReminderText() != null) {
                    deliverReminder(context, fileTriggerStoreStore, triggerDefinition, triggerWindowClaimNow.getKey());
                } else {
                    TaskService.Companion companion = TaskService.INSTANCE;
                    String goal = triggerDefinition.getGoal();
                    String threadId = triggerDefinition.getThreadId();
                    String key = triggerWindowClaimNow.getKey();
                    ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                    Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
                    companion.startTrigger(context, goal, threadId, key, ConditionCheckKt.conditionCheckGoal(triggerDefinition, zoneIdSystemDefault), triggerDefinition.getConditionGoal());
                }
                TriggerStore.DefaultImpls.mark$default(fileTriggerStoreStore, triggerWindowClaimNow.getKey(), TriggerWindowState.Dispatched, null, 4, null);
                engine(context, fileTriggerStoreStore).rearm(System.currentTimeMillis());
            } catch (Exception e) {
                reportStartFailure$default(this, context, fileTriggerStoreStore, triggerDefinition, triggerWindowClaimNow.getKey(), e, null, 32, null);
                throw e;
            }
        } catch (Throwable th) {
            engine(context, fileTriggerStoreStore).rearm(System.currentTimeMillis());
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final FileTriggerStore store(Context context) {
        FileTriggerStore fileTriggerStore = new FileTriggerStore(new File(context.getFilesDir(), "triggers-v3.json"), null, 2, 0 == true ? 1 : 0);
        if (!recovered) {
            recoverActive(context, fileTriggerStore, "process restarted before result was confirmed");
            recovered = true;
        }
        return fileTriggerStore;
    }

    private final void recoverActive(Context context, FileTriggerStore store, String reason) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        List<TriggerWindow> listWindows = store.windows();
        ArrayList<TriggerWindow> arrayList = new ArrayList();
        for (Object obj : listWindows) {
            if (SetsKt.setOf((Object[]) new TriggerWindowState[]{TriggerWindowState.Claimed, TriggerWindowState.Dispatched, TriggerWindowState.ActionDispatched}).contains(((TriggerWindow) obj).getState())) {
                arrayList.add(obj);
            }
        }
        for (TriggerWindow triggerWindow : arrayList) {
            TriggerDefinition triggerDefinition = store.get(triggerWindow.getTriggerId());
            if ((triggerDefinition != null ? triggerDefinition.getReminderText() : null) != null) {
                TriggerRuntime triggerRuntime = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    triggerRuntime.deliverReminder(context, store, triggerDefinition, triggerWindow.getKey());
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    store.mark(triggerWindow.getKey(), TriggerWindowState.Unknown, Reflection.getOrCreateKotlinClass(thM9752exceptionOrNullimpl.getClass()).getSimpleName());
                }
                Result.m9748boximpl(objM9749constructorimpl);
            } else {
                store.mark(triggerWindow.getKey(), TriggerWindowState.Unknown, reason);
                if (triggerDefinition != null) {
                    TriggerRuntime triggerRuntime2 = INSTANCE;
                    if (!triggerRuntime2.hasSavedResult(context, triggerWindow.getKey())) {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            triggerRuntime2.reportUncertain(context, triggerDefinition, triggerWindow.getKey());
                            objM9749constructorimpl2 = Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                        if (thM9752exceptionOrNullimpl2 != null) {
                            Log.w("MikaTrigger", "could not report recovered task", thM9752exceptionOrNullimpl2);
                        }
                    }
                }
            }
        }
    }

    private final TriggerEngine engine(final Context context, final FileTriggerStore store) {
        return new TriggerEngine(store, new Function1() { // from class: com.wangzan101.mika.task.TriggerRuntime$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TriggerRuntime.engine$lambda$20(context, (Long) obj);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TriggerRuntime$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TriggerRuntime.engine$lambda$21(context));
            }
        }, 0L, new Function2() { // from class: com.wangzan101.mika.task.TriggerRuntime$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TriggerRuntime.engine$lambda$22(context, store, (TriggerDefinition) obj, (TriggerWindow) obj2);
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit engine$lambda$20(Context context, Long l) {
        INSTANCE.arm(context, l);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean engine$lambda$21(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return !((MikaApp) applicationContext).getTaskState().getBusy().getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit engine$lambda$22(Context context, FileTriggerStore fileTriggerStore, TriggerDefinition trigger, TriggerWindow window) throws Exception {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(window, "window");
        if (trigger.getReminderText() != null) {
            INSTANCE.deliverReminder(context, fileTriggerStore, trigger, window.getKey());
        } else {
            try {
                TaskService.Companion companion = TaskService.INSTANCE;
                String goal = trigger.getGoal();
                String threadId = trigger.getThreadId();
                String key = window.getKey();
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
                companion.startTrigger(context, goal, threadId, key, ConditionCheckKt.conditionCheckGoal(trigger, zoneIdSystemDefault), trigger.getConditionGoal());
            } catch (Exception e) {
                reportStartFailure$default(INSTANCE, context, fileTriggerStore, trigger, window.getKey(), e, null, 32, null);
                throw e;
            }
        }
        return Unit.INSTANCE;
    }

    private final void deliverReminder(Context context, FileTriggerStore store, TriggerDefinition trigger, String key) {
        String reminderText = trigger.getReminderText();
        if (reminderText == null) {
            return;
        }
        ConversationStore conversationStoreShared = ConversationStore.INSTANCE.shared(context);
        String str = "reminder:" + key;
        List<Turn> listTurns = conversationStoreShared.turns(trigger.getThreadId());
        if ((listTurns instanceof Collection) && listTurns.isEmpty()) {
            ConversationStore.append$default(conversationStoreShared, trigger.getThreadId(), new Turn(trigger.getGoal(), reminderText, "succeeded", null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
        } else {
            Iterator<T> it = listTurns.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Turn) it.next()).getRunId(), str)) {
                }
            }
            ConversationStore.append$default(conversationStoreShared, trigger.getThreadId(), new Turn(trigger.getGoal(), reminderText, "succeeded", null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
        }
        notifyLocal(context, trigger.getThreadId(), key, UiTextKt.tr(R.string.trigger_reminder, new Object[0]), reminderText);
        TriggerStore.DefaultImpls.mark$default(store, key, TriggerWindowState.Delivered, null, 4, null);
        store.retireDeliveredOneShots();
    }

    static /* synthetic */ void reportStartFailure$default(TriggerRuntime triggerRuntime, Context context, FileTriggerStore fileTriggerStore, TriggerDefinition triggerDefinition, String str, Exception exc, TriggerDefinition triggerDefinition2, int i, Object obj) {
        if ((i & 32) != 0) {
            triggerDefinition2 = null;
        }
        triggerRuntime.reportStartFailure(context, fileTriggerStore, triggerDefinition, str, exc, triggerDefinition2);
    }

    private final void reportStartFailure(Context context, FileTriggerStore store, TriggerDefinition trigger, String key, Exception error, TriggerDefinition before) {
        TriggerDefinition triggerDefinition;
        String strTr = UiTextKt.tr(R.string.trigger_not_started_body, new Object[0]);
        Log.w("MikaTrigger", "scheduled task could not start", error);
        store.mark(key, TriggerWindowState.Failed, UiTextKt.tr(R.string.trigger_start_failed, new Object[0]));
        if (before != null && (triggerDefinition = store.get(trigger.getId())) != null) {
            store.upsert(ConditionCheckKt.revertFire(triggerDefinition, before));
        }
        ConversationStore conversationStoreShared = ConversationStore.INSTANCE.shared(context);
        String str = "schedule-failed:" + key;
        List<Turn> listTurns = conversationStoreShared.turns(trigger.getThreadId());
        if ((listTurns instanceof Collection) && listTurns.isEmpty()) {
            ConversationStore.append$default(conversationStoreShared, trigger.getThreadId(), new Turn(trigger.getGoal(), strTr, "failed", null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
        } else {
            Iterator<T> it = listTurns.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Turn) it.next()).getRunId(), str)) {
                }
            }
            ConversationStore.append$default(conversationStoreShared, trigger.getThreadId(), new Turn(trigger.getGoal(), strTr, "failed", null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
        }
        notifyLocal(context, trigger.getThreadId(), key, UiTextKt.tr(R.string.trigger_not_started, new Object[0]), strTr);
    }

    private final boolean hasSavedResult(Context context, String key) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        List<StoredRun> listAll = ((MikaApp) applicationContext).getRunStore().all();
        if ((listAll instanceof Collection) && listAll.isEmpty()) {
            return false;
        }
        for (StoredRun storedRun : listAll) {
            if (Intrinsics.areEqual(storedRun.getTriggerWindowKey(), key) && storedRun.getReply() != null) {
                return true;
            }
        }
        return false;
    }

    private final void reportUncertain(Context context, TriggerDefinition trigger, String key) {
        String strTr = UiTextKt.tr(R.string.trigger_interrupted_body, new Object[0]);
        ConversationStore conversationStoreShared = ConversationStore.INSTANCE.shared(context);
        String str = "schedule-uncertain:" + key;
        List<Turn> listTurns = conversationStoreShared.turns(trigger.getThreadId());
        if ((listTurns instanceof Collection) && listTurns.isEmpty()) {
            ConversationStore.append$default(conversationStoreShared, trigger.getThreadId(), new Turn(trigger.getGoal(), strTr, "unverified", null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
        } else {
            Iterator<T> it = listTurns.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Turn) it.next()).getRunId(), str)) {
                }
            }
            ConversationStore.append$default(conversationStoreShared, trigger.getThreadId(), new Turn(trigger.getGoal(), strTr, "unverified", null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777192, null), null, 4, null);
        }
        notifyLocal(context, trigger.getThreadId(), key, UiTextKt.tr(R.string.trigger_unconfirmed, new Object[0]), strTr);
    }

    private final void notifyLocal(Context context, String threadId, String key, String title, String text) {
        Object objM9749constructorimpl;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        TaskService.INSTANCE.ensureChannels$app_release(context);
        PendingIntent activity = PendingIntent.getActivity(context, key.hashCode(), new Intent(context, (Class<?>) MainActivity.class).addFlags(872415232).putExtra(MainActivity.EXTRA_OPEN_CONVERSATION, threadId), 201326592);
        if (notificationManager.areNotificationsEnabled()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                TriggerRuntime triggerRuntime = this;
                int iHashCode = key.hashCode();
                Notification.Builder autoCancel = new Notification.Builder(context, TaskService.CHANNEL_RESULT).setSmallIcon(R.drawable.ic_notification).setContentTitle(title).setContentText(text).setStyle(new Notification.BigTextStyle().bigText(text)).setContentIntent(activity).setAutoCancel(true);
                Intrinsics.checkNotNullExpressionValue(autoCancel, "setAutoCancel(...)");
                notificationManager.notify(iHashCode, TaskServiceKt.applyScheduledQuietHours(autoCancel, context).build());
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaTrigger", "reminder notification failed", thM9752exceptionOrNullimpl);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x003a  */
    private final void arm(Context context, Long atMs) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        Intent action = new Intent(context, (Class<?>) TriggerAlarmReceiver.class).setAction(ACTION);
        Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, action, 201326592);
        alarmManager.cancel(broadcast);
        if (atMs != null) {
            atMs.longValue();
            if (FeatureFlags.INSTANCE.get(context).quitRequested()) {
                atMs = null;
            }
        } else {
            atMs = null;
        }
        if (atMs != null) {
            if (canScheduleExactly(context)) {
                alarmManager.setExactAndAllowWhileIdle(0, atMs.longValue(), broadcast);
            } else {
                alarmManager.setAndAllowWhileIdle(0, atMs.longValue(), broadcast);
            }
        }
    }
}
