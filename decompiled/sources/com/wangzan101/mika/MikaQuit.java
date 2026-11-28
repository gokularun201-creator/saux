package com.wangzan101.mika;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.wangzan101.mika.cap.sandbox.RuntimePreparer;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.mcp.McpService;
import com.wangzan101.mika.sandbox.SandboxService;
import com.wangzan101.mika.settings.ChatGptSignInService;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.task.TriggerRuntime;
import com.wangzan101.mika.wechat.WechatService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaQuit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/MikaQuit;", "", "<init>", "()V", "handler", "Landroid/os/Handler;", "exit", "Ljava/lang/Runnable;", "quit", "", "context", "Landroid/content/Context;", "resume", "scheduleExit", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "EXIT_DELAY_MS", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaQuit {
    private static final long EXIT_DELAY_MS = 800;
    private static Runnable exit;
    public static final MikaQuit INSTANCE = new MikaQuit();
    private static final Handler handler = new Handler(Looper.getMainLooper());
    public static final int $stable = 8;

    private MikaQuit() {
    }

    public final void quit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        MikaApp mikaApp = (MikaApp) applicationContext;
        FeatureFlags.INSTANCE.get(mikaApp).setQuitRequested(true);
        try {
            Result.Companion companion = Result.INSTANCE;
            MikaQuit mikaQuit = this;
            mikaApp.getCapsule().stopNow();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            MikaQuit mikaQuit2 = this;
            TriggerRuntime.INSTANCE.suspendAlarms(mikaApp);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            MikaQuit mikaQuit3 = this;
            RuntimePreparer.INSTANCE.stop(mikaApp);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        try {
            Result.Companion companion7 = Result.INSTANCE;
            MikaQuit mikaQuit4 = this;
            mikaApp.getWechat().stop();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th4));
        }
        try {
            Result.Companion companion9 = Result.INSTANCE;
            MikaQuit mikaQuit5 = this;
            if (FeatureFlags.INSTANCE.get(mikaApp).proactive()) {
                mikaApp.getProactive().pause();
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th5));
        }
        try {
            Result.Companion companion11 = Result.INSTANCE;
            MikaQuit mikaQuit6 = this;
            mikaApp.getMcp().stopServer$app_release();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th6));
        }
        try {
            Result.Companion companion13 = Result.INSTANCE;
            MikaQuit mikaQuit7 = this;
            mikaApp.getChatGptSignIn().cancel();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th7));
        }
        try {
            Result.Companion companion15 = Result.INSTANCE;
            MikaQuit mikaQuit8 = this;
            Result.m9749constructorimpl(Boolean.valueOf(mikaApp.stopService(new Intent(mikaApp, (Class<?>) TaskService.class))));
        } catch (Throwable th8) {
            Result.Companion companion16 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th8));
        }
        try {
            Result.Companion companion17 = Result.INSTANCE;
            MikaQuit mikaQuit9 = this;
            Result.m9749constructorimpl(Boolean.valueOf(mikaApp.stopService(new Intent(mikaApp, (Class<?>) McpService.class))));
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th9));
        }
        try {
            Result.Companion companion19 = Result.INSTANCE;
            MikaQuit mikaQuit10 = this;
            Result.m9749constructorimpl(Boolean.valueOf(mikaApp.stopService(new Intent(mikaApp, (Class<?>) WechatService.class))));
        } catch (Throwable th10) {
            Result.Companion companion20 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th10));
        }
        try {
            Result.Companion companion21 = Result.INSTANCE;
            MikaQuit mikaQuit11 = this;
            Result.m9749constructorimpl(Boolean.valueOf(mikaApp.stopService(new Intent(mikaApp, (Class<?>) SandboxService.class))));
        } catch (Throwable th11) {
            Result.Companion companion22 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th11));
        }
        try {
            Result.Companion companion23 = Result.INSTANCE;
            MikaQuit mikaQuit12 = this;
            Result.m9749constructorimpl(Boolean.valueOf(mikaApp.stopService(new Intent(mikaApp, (Class<?>) ChatGptSignInService.class))));
        } catch (Throwable th12) {
            Result.Companion companion24 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th12));
        }
        Unit unit = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finishAndRemoveTask();
        }
        try {
            Result.Companion companion25 = Result.INSTANCE;
            MikaQuit mikaQuit13 = this;
            NotificationManager notificationManager = (NotificationManager) mikaApp.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancelAll();
                unit = Unit.INSTANCE;
            }
            Result.m9749constructorimpl(unit);
        } catch (Throwable th13) {
            Result.Companion companion26 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th13));
        }
        scheduleExit(mikaApp);
    }

    public final void resume(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Runnable runnable = exit;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        exit = null;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        MikaApp mikaApp = (MikaApp) applicationContext;
        FeatureFlags featureFlags = FeatureFlags.INSTANCE.get(mikaApp);
        if (featureFlags.quitRequested()) {
            featureFlags.setQuitRequested(false);
            mikaApp.getCapsule().resume();
            mikaApp.resumeAfterQuit();
        }
    }

    private final void scheduleExit(final MikaApp app) {
        Runnable runnable = exit;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: com.wangzan101.mika.MikaQuit$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MikaQuit.scheduleExit$lambda$14(app);
            }
        };
        exit = runnable2;
        handler.postDelayed(runnable2, 800L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleExit$lambda$14(MikaApp mikaApp) {
        exit = null;
        NotificationManager notificationManager = (NotificationManager) mikaApp.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
        Process.killProcess(Process.myPid());
    }
}
