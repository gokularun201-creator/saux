package com.wangzan101.mika.calls;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.ui.MainActivity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CallStandbyService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\"\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0019\u0010\u001e\u001a\u00020\u00142\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u0014H\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/calls/CallStandbyService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "statusJob", "Lkotlinx/coroutines/Job;", "promoted", "", "stopping", "leaseAvailable", "getLeaseAvailable$app_release", "()Z", "value", "stickyAutoAnswer", "getStickyAutoAnswer$app_release", "revokeIncomingAuthorization", "", "revokeIncomingAuthorization$app_release", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "requestStop", "(Ljava/lang/Integer;)V", "onDestroy", "notification", "Landroid/app/Notification;", HistoryRead.NOTICE, "Lcom/wangzan101/mika/calls/CallStandbyService$Notice;", "Notice", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallStandbyService extends Service {
    private static final String ACTION_START = "com.wangzan101.mika.calls.START_STANDBY";
    public static final String CHANNEL = "mika_call_standby";
    private static final String EXTRA_REQUEST_ID = "standby_start_id";
    private static final int NOTIFICATION_ID = 90118;
    private boolean promoted;
    private CallRuntime runtime;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
    private Job statusJob;
    private boolean stickyAutoAnswer;
    private boolean stopping;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public final boolean getLeaseAvailable$app_release() {
        return this.promoted && !this.stopping;
    }

    /* JADX INFO: renamed from: getStickyAutoAnswer$app_release, reason: from getter */
    public final boolean getStickyAutoAnswer() {
        return this.stickyAutoAnswer;
    }

    public final void revokeIncomingAuthorization$app_release() {
        this.stickyAutoAnswer = false;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Object objM9749constructorimpl;
        Application application = getApplication();
        MikaApp mikaApp = application instanceof MikaApp ? (MikaApp) application : null;
        CallRuntime calls = mikaApp != null ? mikaApp.getCalls() : null;
        this.runtime = calls;
        boolean z = false;
        boolean z2 = Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_START) && calls != null && CallStandbyOpsKt.isStandbyStartRequested(calls, intent.getStringExtra(EXTRA_REQUEST_ID));
        boolean zNotificationsAvailable$app_release = INSTANCE.notificationsAvailable$app_release(this, true);
        if (!this.promoted) {
            try {
                Result.Companion companion = Result.INSTANCE;
                CallStandbyService callStandbyService = this;
                String string = getString(R.string.calls_standby_checking);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Notification notification = notification(new Notice(string, null));
                if (Build.VERSION.SDK_INT >= 34) {
                    startForeground(NOTIFICATION_ID, notification, 1073741824);
                } else {
                    startForeground(NOTIFICATION_ID, notification);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            this.promoted = Result.m9756isSuccessimpl(objM9749constructorimpl);
        }
        if (!this.promoted) {
            if ((z2 || intent == null) && calls != null) {
                String string2 = getString(R.string.calls_standby_start_blocked);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                CallStandbyOpsKt.onStandbyStartFailed(calls, string2);
            }
            requestStop(Integer.valueOf(startId));
            return 2;
        }
        if (calls == null || (intent != null && !z2)) {
            if (calls != null && this.stickyAutoAnswer && CallStandbyOpsKt.hasAuthorizedIncomingStandby(calls)) {
                return 1;
            }
            if (calls == null || !CallStandbyOpsKt.hasOutgoingForegroundWork(calls) || this.statusJob == null) {
                requestStop(Integer.valueOf(startId));
            }
            return 2;
        }
        if (CallStandbyOpsKt.hasAuthorizedIncomingStandby(calls) && (intent == null || CallStandbyOpsKt.isIncomingStandbyStartRequested(calls) || this.stickyAutoAnswer)) {
            z = true;
        }
        if (!zNotificationsAvailable$app_release || !CallStandbyPolicy.INSTANCE.acceptsStart(z, z2, CallStandbyOpsKt.hasOutgoingForegroundWork(calls))) {
            String string3 = getString(zNotificationsAvailable$app_release ? R.string.calls_standby_not_ready : R.string.calls_standby_notifications_required);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            CallStandbyOpsKt.onStandbyStartFailed(calls, string3);
            requestStop(Integer.valueOf(startId));
            return 2;
        }
        this.stickyAutoAnswer = z;
        CallStandbyOpsKt.onStandbyStarted(calls, this);
        if (this.statusJob == null) {
            this.statusJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(calls, this, null), 3, null);
        }
        return z ? 1 : 2;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyService$onStartCommand$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallStandbyService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyService$onStartCommand$2", f = "CallStandbyService.kt", i = {}, l = {TarConstants.SPARSELEN_GNU}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CallRuntime $calls;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CallStandbyService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallRuntime callRuntime, CallStandbyService callStandbyService, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$calls = callRuntime;
            this.this$0 = callStandbyService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$calls, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final StateFlow<CallRuntimeState> state = this.$calls.getState();
                final CallRuntime callRuntime = this.$calls;
                final CallStandbyService callStandbyService = this.this$0;
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Notice>() { // from class: com.wangzan101.mika.calls.CallStandbyService$onStartCommand$2$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyService$onStartCommand$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ CallRuntime $calls$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;
                        final /* synthetic */ CallStandbyService this$0;

                        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyService$onStartCommand$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyService$onStartCommand$2$invokeSuspend$$inlined$map$1$2", f = "CallStandbyService.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, CallRuntime callRuntime, CallStandbyService callStandbyService) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$calls$inlined = callRuntime;
                            this.this$0 = callStandbyService;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            String string;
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
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = anonymousClass1.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                CallRuntimeState callRuntimeState = (CallRuntimeState) obj;
                                boolean zHasOutgoingForegroundWork = CallStandbyOpsKt.hasOutgoingForegroundWork(this.$calls$inlined);
                                CallStandbyService.Notice notice = null;
                                if ((this.this$0.getStickyAutoAnswer() && CallStandbyOpsKt.hasAuthorizedIncomingStandby(this.$calls$inlined)) || zHasOutgoingForegroundWork) {
                                    if (CallStandbyService.Companion.notificationsAvailable$app_release$default(CallStandbyService.INSTANCE, this.this$0, false, 2, null)) {
                                        if (callRuntimeState.getLockedDialPreparing()) {
                                            CallStandbyService callStandbyService = this.this$0;
                                            int i2 = R.string.calls_standby_locked_dial_preparing;
                                            Integer lockedDialRemainingSeconds = callRuntimeState.getLockedDialRemainingSeconds();
                                            string = callStandbyService.getString(i2, new Object[]{Boxing.boxInt(lockedDialRemainingSeconds != null ? lockedDialRemainingSeconds.intValue() : 0)});
                                        } else if (callRuntimeState.getLockedDialRequestId() != null) {
                                            CallStandbyService callStandbyService2 = this.this$0;
                                            int i3 = R.string.calls_device_locked_dial_remaining;
                                            Integer lockedDialRemainingSeconds2 = callRuntimeState.getLockedDialRemainingSeconds();
                                            string = callStandbyService2.getString(i3, new Object[]{Boxing.boxInt(lockedDialRemainingSeconds2 != null ? lockedDialRemainingSeconds2.intValue() : 0)});
                                        } else if (zHasOutgoingForegroundWork && callRuntimeState.getAiActive()) {
                                            string = this.this$0.getString(R.string.calls_standby_ai_active);
                                        } else if (zHasOutgoingForegroundWork) {
                                            string = this.this$0.getString(R.string.calls_notification_preparing);
                                        } else if (callRuntimeState.getAutoAnswerStage() == CallAutoAnswerStage.PAUSED) {
                                            string = this.this$0.getString(R.string.calls_auto_paused);
                                        } else if (callRuntimeState.getBackgroundStandbyBlockedReason() != null) {
                                            string = this.this$0.getString(R.string.calls_standby_unavailable);
                                        } else {
                                            string = callRuntimeState.getAiActive() ? this.this$0.getString(R.string.calls_standby_ai_active) : this.this$0.getString(R.string.calls_standby_running);
                                        }
                                        Intrinsics.checkNotNull(string);
                                        notice = new CallStandbyService.Notice(string, callRuntimeState.getLockedDialRequestId());
                                    }
                                }
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(notice, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super CallStandbyService.Notice> flowCollector, Continuation continuation) {
                        Object objCollect = state.collect(new AnonymousClass2(flowCollector, callRuntime, callStandbyService), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                });
                final CallStandbyService callStandbyService2 = this.this$0;
                this.label = 1;
                if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.wangzan101.mika.calls.CallStandbyService.onStartCommand.2.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Notice) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Notice notice, Continuation<? super Unit> continuation) {
                        Object objM9749constructorimpl;
                        if (notice == null) {
                            CallStandbyService.requestStop$default(callStandbyService2, null, 1, null);
                        } else {
                            CallStandbyService callStandbyService3 = callStandbyService2;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                Object systemService = callStandbyService3.getSystemService(NotificationManager.class);
                                if (systemService != null) {
                                    ((NotificationManager) systemService).notify(CallStandbyService.NOTIFICATION_ID, callStandbyService3.notification(notice));
                                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                        CallStandbyService.requestStop$default(callStandbyService2, null, 1, null);
                                    }
                                } else {
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ void requestStop$default(CallStandbyService callStandbyService, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        callStandbyService.requestStop(num);
    }

    private final void requestStop(Integer startId) {
        this.stopping = true;
        if (startId == null) {
            stopSelf();
        } else {
            stopSelf(startId.intValue());
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.stopping = true;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        CallRuntime callRuntime = this.runtime;
        if (callRuntime != null) {
            CallStandbyOpsKt.onStandbyStopped(callRuntime, this);
        }
        this.runtime = null;
        stopForeground(1);
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CallStandbyService.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/calls/CallStandbyService$Notice;", "", ShellService.KEY_COPY_SUMMARY, "", "requestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSummary", "()Ljava/lang/String;", "getRequestId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Notice {
        private final String requestId;
        private final String summary;

        public static /* synthetic */ Notice copy$default(Notice notice, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notice.summary;
            }
            if ((i & 2) != 0) {
                str2 = notice.requestId;
            }
            return notice.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        public final Notice copy(String summary, String requestId) {
            Intrinsics.checkNotNullParameter(summary, "summary");
            return new Notice(summary, requestId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Notice)) {
                return false;
            }
            Notice notice = (Notice) other;
            return Intrinsics.areEqual(this.summary, notice.summary) && Intrinsics.areEqual(this.requestId, notice.requestId);
        }

        public int hashCode() {
            int iHashCode = this.summary.hashCode() * 31;
            String str = this.requestId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Notice(summary=" + this.summary + ", requestId=" + this.requestId + ")";
        }

        public Notice(String summary, String str) {
            Intrinsics.checkNotNullParameter(summary, "summary");
            this.summary = summary;
            this.requestId = str;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final String getSummary() {
            return this.summary;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Notification notification(Notice notice) {
        CallStandbyService callStandbyService = this;
        Notification.Builder ongoing = new Notification.Builder(callStandbyService, CHANNEL).setSmallIcon(android.R.drawable.sym_action_call).setContentTitle(getString(R.string.app_name)).setContentText(notice.getSummary()).setContentIntent(PendingIntent.getActivity(callStandbyService, NOTIFICATION_ID, new Intent(callStandbyService, (Class<?>) MainActivity.class).addFlags(268435456).putExtra(MainActivity.EXTRA_OPEN_CALLS, true), 201326592)).setCategory(NotificationCompat.CATEGORY_SERVICE).setVisibility(notice.getRequestId() == null ? 0 : 1).setOnlyAlertOnce(true).setOngoing(true);
        if (Build.VERSION.SDK_INT >= 31) {
            ongoing.setForegroundServiceBehavior(1);
        }
        String requestId = notice.getRequestId();
        if (requestId != null) {
            ongoing.addAction(new Notification.Action.Builder((Icon) null, getString(R.string.calls_device_locked_dial_cancel), PendingIntent.getBroadcast(callStandbyService, 0, new Intent(callStandbyService, (Class<?>) CallNotificationAction.class).setAction(CallNotifications.ACTION_CANCEL_LOCKED_DIAL).setData(Uri.fromParts(CallNotifications.LOCKED_DIAL_SCHEME, requestId, null)), 67108864)).build());
        }
        Notification notificationBuild = ongoing.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    /* JADX INFO: compiled from: CallStandbyService.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u000fJ\u001f\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/calls/CallStandbyService$Companion;", "", "<init>", "()V", "CHANNEL", "", "ACTION_START", "EXTRA_REQUEST_ID", "NOTIFICATION_ID", "", "startIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "requestId", "startIntent$app_release", "notificationsAvailable", "", "create", "notificationsAvailable$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ Intent startIntent$app_release$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.startIntent$app_release(context, str);
        }

        public final Intent startIntent$app_release(Context context, String requestId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentPutExtra = new Intent(context, (Class<?>) CallStandbyService.class).setAction(CallStandbyService.ACTION_START).putExtra(CallStandbyService.EXTRA_REQUEST_ID, requestId);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        public static /* synthetic */ boolean notificationsAvailable$app_release$default(Companion companion, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.notificationsAvailable$app_release(context, z);
        }

        public final boolean notificationsAvailable$app_release(Context context, boolean create) {
            Object objM9749constructorimpl;
            NotificationChannel notificationChannel;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                if (notificationManager == null) {
                    return false;
                }
                if (create) {
                    NotificationChannel notificationChannel2 = new NotificationChannel(CallStandbyService.CHANNEL, context.getString(R.string.calls_background_service), 2);
                    notificationChannel2.setSound(null, null);
                    notificationChannel2.enableVibration(false);
                    notificationChannel2.setShowBadge(false);
                    notificationChannel2.setLockscreenVisibility(0);
                    notificationManager.createNotificationChannel(notificationChannel2);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf((!notificationManager.areNotificationsEnabled() || (notificationChannel = notificationManager.getNotificationChannel(CallStandbyService.CHANNEL)) == null || notificationChannel.getImportance() == 0) ? false : true));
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
