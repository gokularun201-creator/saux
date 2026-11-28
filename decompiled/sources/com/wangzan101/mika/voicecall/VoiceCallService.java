package com.wangzan101.mika.voicecall;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.ui.MainActivity;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: VoiceCallService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\fH\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "hangupRequests", "Lkotlinx/coroutines/channels/Channel;", "", "raceJob", "Lkotlinx/coroutines/Job;", "session", "Lcom/wangzan101/mika/voicecall/VoiceCallSession;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "raceSessionEnd", NotificationCompat.CATEGORY_CALL, "detach", "onDestroy", "notification", "Landroid/app/Notification;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallService extends Service {
    private static final String ACTION_HANGUP = "com.wangzan101.mika.voicecall.HANGUP";
    private static final String ACTION_START = "com.wangzan101.mika.voicecall.START";
    public static final String CHANNEL = "mika_voice_call";
    private static final int NOTIFICATION_ID = 90119;
    private static final String TAG = "MikaVoiceCall";
    private static volatile VoiceCallSession activeSession;
    private static volatile VoiceCallSession pendingSession;
    private Job raceJob;
    private VoiceCallSession session;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Object companionLock = new Object();
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    private final Channel<Unit> hangupRequests = ChannelKt.Channel$default(-1, null, null, 6, null);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        VoiceCallSession voiceCallSession;
        Object objM9749constructorimpl;
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_HANGUP)) {
            this.hangupRequests.mo11252trySendJP2dKIU(Unit.INSTANCE);
            if (this.session == null) {
                stopSelf(startId);
            }
            return 2;
        }
        synchronized (companionLock) {
            voiceCallSession = pendingSession;
            pendingSession = null;
        }
        if (voiceCallSession == null || this.session != null) {
            if (this.session == null) {
                stopSelf(startId);
            }
            return 2;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCallService voiceCallService = this;
            if (Build.VERSION.SDK_INT >= 30) {
                startForeground(NOTIFICATION_ID, notification(), 128);
            } else {
                startForeground(NOTIFICATION_ID, notification());
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(TAG, "voice call service could not enter the foreground", thM9752exceptionOrNullimpl);
            synchronized (companionLock) {
                if (activeSession == voiceCallSession) {
                    activeSession = null;
                }
                Unit unit = Unit.INSTANCE;
            }
            voiceCallSession.end(EndReason.Background);
            stopSelf(startId);
            return 2;
        }
        this.session = voiceCallSession;
        while (ChannelResult.m11277isSuccessimpl(this.hangupRequests.mo11260tryReceivePtdJZtk())) {
        }
        raceSessionEnd(voiceCallSession);
        return 2;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallService$raceSessionEnd$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallService$raceSessionEnd$1", f = "VoiceCallService.kt", i = {0, 0}, l = {194}, m = "invokeSuspend", n = {"endedNaturally", "notified"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoiceCallSession $call;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VoiceCallService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VoiceCallSession voiceCallSession, VoiceCallService voiceCallService, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$call = voiceCallSession;
            this.this$0 = voiceCallService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$call, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Deferred deferredAsync$default;
            Deferred deferred;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new VoiceCallService$raceSessionEnd$1$endedNaturally$1(this.$call, null), 3, null);
                Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new VoiceCallService$raceSessionEnd$1$notified$1(this.this$0, null), 3, null);
                SelectImplementation selectImplementation = new SelectImplementation(getContext());
                SelectImplementation selectImplementation2 = selectImplementation;
                selectImplementation2.invoke(deferredAsync$default.getOnAwait(), new VoiceCallService$raceSessionEnd$1$fromNotification$1$1(null));
                selectImplementation2.invoke(deferredAsync$default2.getOnAwait(), new VoiceCallService$raceSessionEnd$1$fromNotification$1$2(null));
                this.L$0 = deferredAsync$default;
                this.L$1 = deferredAsync$default2;
                this.label = 1;
                Object objDoSelect = selectImplementation.doSelect(this);
                if (objDoSelect == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred = deferredAsync$default2;
                obj = objDoSelect;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                deferred = (Deferred) this.L$1;
                deferredAsync$default = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Job.DefaultImpls.cancel$default((Job) deferredAsync$default, (CancellationException) null, 1, (Object) null);
            Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
            if (zBooleanValue) {
                this.$call.end(EndReason.Notification);
            }
            this.this$0.detach(this.$call);
            return Unit.INSTANCE;
        }
    }

    private final void raceSessionEnd(VoiceCallSession call) {
        this.raceJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(call, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void detach(VoiceCallSession call) {
        synchronized (companionLock) {
            if (activeSession == call) {
                activeSession = null;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (this.session != call) {
            return;
        }
        this.session = null;
        stopForeground(1);
        stopSelf();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Job job = this.raceJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        VoiceCallSession voiceCallSession = this.session;
        this.session = null;
        synchronized (companionLock) {
            if (activeSession == voiceCallSession) {
                activeSession = null;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (voiceCallSession != null && !(voiceCallSession.getState().getValue() instanceof VoiceCallState.Ended)) {
            voiceCallSession.end(EndReason.Hangup);
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        super.onDestroy();
    }

    private final Notification notification() {
        Object systemService = getSystemService(NotificationManager.class);
        if (systemService == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL, getString(R.string.voicecall_notification_channel), 2);
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationChannel.setShowBadge(false);
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        VoiceCallService voiceCallService = this;
        PendingIntent activity = PendingIntent.getActivity(voiceCallService, NOTIFICATION_ID, new Intent(voiceCallService, (Class<?>) MainActivity.class).addFlags(268435456), 201326592);
        PendingIntent service = PendingIntent.getService(voiceCallService, NOTIFICATION_ID, new Intent(voiceCallService, (Class<?>) VoiceCallService.class).setAction(ACTION_HANGUP), 201326592);
        Notification.Builder ongoing = new Notification.Builder(voiceCallService, CHANNEL).setSmallIcon(android.R.drawable.sym_action_call).setContentTitle(getString(R.string.app_name)).setContentText(getString(R.string.voicecall_notification_ongoing)).setContentIntent(activity).setCategory(NotificationCompat.CATEGORY_CALL).setVisibility(1).setOnlyAlertOnce(true).setOngoing(true);
        if (Build.VERSION.SDK_INT >= 31) {
            ongoing.setForegroundServiceBehavior(1);
        }
        ongoing.addAction(new Notification.Action.Builder((Icon) null, getString(R.string.voicecall_hangup), service).build());
        Notification notificationBuild = ongoing.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    /* JADX INFO: compiled from: VoiceCallService.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallService$Companion;", "", "<init>", "()V", "CHANNEL", "", "ACTION_START", "ACTION_HANGUP", "NOTIFICATION_ID", "", "companionLock", "activeSession", "Lcom/wangzan101/mika/voicecall/VoiceCallSession;", "pendingSession", HelperHandoff.METHOD_ATTACH, "", "context", "Landroid/content/Context;", "session", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean attach(Context context, VoiceCallSession session) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, "session");
            if (context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                Log.w(VoiceCallService.TAG, "cannot start voice call service without RECORD_AUDIO permission");
                return false;
            }
            synchronized (VoiceCallService.companionLock) {
                VoiceCallSession voiceCallSession = VoiceCallService.activeSession;
                if (voiceCallSession != null && !(voiceCallSession.getState().getValue() instanceof VoiceCallState.Ended)) {
                    return false;
                }
                Companion companion = VoiceCallService.INSTANCE;
                VoiceCallService.activeSession = session;
                Companion companion2 = VoiceCallService.INSTANCE;
                VoiceCallService.pendingSession = session;
                Unit unit = Unit.INSTANCE;
                try {
                    context.startForegroundService(new Intent(context, (Class<?>) VoiceCallService.class).setAction(VoiceCallService.ACTION_START));
                    return true;
                } catch (RuntimeException e) {
                    Log.w(VoiceCallService.TAG, "voice call service could not be started", e);
                    synchronized (VoiceCallService.companionLock) {
                        if (VoiceCallService.activeSession == session) {
                            Companion companion3 = VoiceCallService.INSTANCE;
                            VoiceCallService.activeSession = null;
                        }
                        if (VoiceCallService.pendingSession == session) {
                            Companion companion4 = VoiceCallService.INSTANCE;
                            VoiceCallService.pendingSession = null;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        throw e;
                    }
                }
            }
        }
    }
}
