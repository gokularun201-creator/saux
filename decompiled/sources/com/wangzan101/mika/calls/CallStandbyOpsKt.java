package com.wangzan101.mika.calls;

import android.app.KeyguardManager;
import android.content.Intent;
import android.os.PowerManager;
import android.os.UserManager;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CallStandbyOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086@¢\u0006\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\f\u0010\b\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\f\u0010\t\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\f\u0010\n\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\u0016\u0010\u000b\u001a\u00020\u0005*\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0000\u001a\f\u0010\u000e\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\u0014\u0010\u000f\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\rH\u0000\u001a\u0014\u0010\u0015\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\f\u0010\u0016\u001a\u00020\u0010*\u00020\u0002H\u0000\u001a\f\u0010\u0017\u001a\u00020\u0010*\u00020\u0002H\u0000\u001a\f\u0010\u0018\u001a\u00020\u0010*\u00020\u0002H\u0000\u001a\f\u0010\u0019\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\f\u0010\u001a\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\f\u0010\u001b\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\f\u0010\u001c\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\u001a\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 \u001a\u0012\u0010!\u001a\u00020\u0001*\u00020\u0002H\u0086@¢\u0006\u0002\u0010\u0003\u001a\u001c\u0010\"\u001a\u00020\u0001*\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010$H\u0080@¢\u0006\u0002\u0010%¨\u0006&"}, d2 = {"startBackgroundStandby", "Lcom/wangzan101/mika/calls/CallActionResult;", "Lcom/wangzan101/mika/calls/CallRuntime;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestCallForegroundService", "", "incoming", "isStandbyOptedIn", "hasAuthorizedIncomingStandby", "isIncomingStandbyRunning", "hasOutgoingForegroundWork", "isStandbyStartRequested", "requestId", "", "isIncomingStandbyStartRequested", "onStandbyStarted", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/calls/CallStandbyService;", "onStandbyStartFailed", HelperHandoff.KEY_REASON, "onStandbyStopped", "stopBackgroundStandby", "stopBackgroundStandbyIfUnneeded", "cancelPendingIfStandbyLost", "userUnlocked", "interactiveForeground", "keyguardLocked", "canAutomaticallyAnswerHere", "pauseAutoAnswer", "minutes", "", "(Lcom/wangzan101/mika/calls/CallRuntime;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeAutoAnswer", "saveAutoPause", "until", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallStandbyOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyOpsKt$saveAutoPause$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallStandbyOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyOpsKt", f = "CallStandbyOps.kt", i = {0, 0}, l = {176}, m = "saveAutoPause", n = {"$this$saveAutoPause", "until"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallStandbyOpsKt.saveAutoPause(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyOpsKt$startBackgroundStandby$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallStandbyOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyOpsKt$startBackgroundStandby$2", f = "CallStandbyOps.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
    static final class C08542 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ CallRuntime $this_startBackgroundStandby;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08542(CallRuntime callRuntime, Continuation<? super C08542> continuation) {
            super(1, continuation);
            this.$this_startBackgroundStandby = callRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08542(this.$this_startBackgroundStandby, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08542) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CallConfig value = this.$this_startBackgroundStandby.getSettings().getState().getValue();
                if (!CallStandbyOpsKt.interactiveForeground(this.$this_startBackgroundStandby) || !CallStandbyOpsKt.userUnlocked(this.$this_startBackgroundStandby)) {
                    return this.$this_startBackgroundStandby.fail$app_release("请解锁手机并在电话页面启动后台待命");
                }
                if (!CallStandbyPolicy.INSTANCE.optedIn(value, CallStandbyOpsKt.userUnlocked(this.$this_startBackgroundStandby))) {
                    return this.$this_startBackgroundStandby.fail$app_release("请先开启自动接听并完成通话配置");
                }
                String strAutoAnswerBlocker$default = CallStateOpsKt.autoAnswerBlocker$default(this.$this_startBackgroundStandby, value, null, 2, null);
                if (strAutoAnswerBlocker$default != null) {
                    return this.$this_startBackgroundStandby.fail$app_release(strAutoAnswerBlocker$default);
                }
                if (!CallStandbyService.INSTANCE.notificationsAvailable$app_release(this.$this_startBackgroundStandby.getApp(), true)) {
                    return this.$this_startBackgroundStandby.fail$app_release("请允许后台待命通知");
                }
                if (CallStandbyOpsKt.isIncomingStandbyRunning(this.$this_startBackgroundStandby)) {
                    return this.$this_startBackgroundStandby.ok$app_release("后台待命已启动");
                }
                if (this.$this_startBackgroundStandby.getStandbyStarting()) {
                    return this.$this_startBackgroundStandby.fail$app_release("Android 正在启动后台待命");
                }
                if (!this.$this_startBackgroundStandby.getSettings().authorizeBackgroundStandby$app_release()) {
                    return this.$this_startBackgroundStandby.fail$app_release("无法保存后台接听授权，请重试");
                }
                if (!CallStandbyOpsKt.requestCallForegroundService(this.$this_startBackgroundStandby, true)) {
                    CallRuntime callRuntime = this.$this_startBackgroundStandby;
                    String standbyStartError = callRuntime.getStandbyStartError();
                    return callRuntime.fail$app_release(standbyStartError != null ? standbyStartError : "后台待命未启动");
                }
                this.label = 1;
                if (FlowKt.first(this.$this_startBackgroundStandby.getState(), new C01402(null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean zIsIncomingStandbyRunning = CallStandbyOpsKt.isIncomingStandbyRunning(this.$this_startBackgroundStandby);
            CallRuntime callRuntime2 = this.$this_startBackgroundStandby;
            if (zIsIncomingStandbyRunning) {
                return callRuntime2.ok$app_release("后台待命已启动");
            }
            String standbyStartError2 = callRuntime2.getStandbyStartError();
            return callRuntime2.fail$app_release(standbyStartError2 != null ? standbyStartError2 : "后台待命未启动");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyOpsKt$startBackgroundStandby$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CallStandbyOps.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/calls/CallRuntimeState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyOpsKt$startBackgroundStandby$2$2", f = "CallStandbyOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01402 extends SuspendLambda implements Function2<CallRuntimeState, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C01402(Continuation<? super C01402> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01402 c01402 = new C01402(continuation);
                c01402.L$0 = obj;
                return c01402;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CallRuntimeState callRuntimeState, Continuation<? super Boolean> continuation) {
                return ((C01402) create(callRuntimeState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!((CallRuntimeState) this.L$0).getBackgroundStandbyStarting());
            }
        }
    }

    public static final Object startBackgroundStandby(CallRuntime callRuntime, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08542(callRuntime, null), continuation);
    }

    public static final boolean requestCallForegroundService(CallRuntime callRuntime, boolean z) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        if (callRuntime.getStandbyStarting()) {
            return !z || callRuntime.getStandbyIncomingRequested();
        }
        callRuntime.setStandbyIncomingRequested$app_release(z);
        callRuntime.setStandbyStarting$app_release(true);
        callRuntime.setStandbyStartError$app_release(null);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        callRuntime.setStandbyStartId$app_release(string);
        CallStateOpsKt.publish(callRuntime);
        try {
            Result.Companion companion = Result.INSTANCE;
            Intent intentStartIntent$app_release = CallStandbyService.INSTANCE.startIntent$app_release(callRuntime.getApp(), string);
            objM9749constructorimpl = Result.m9749constructorimpl(callRuntime.getStandbyService() != null ? callRuntime.getApp().startService(intentStartIntent$app_release) : callRuntime.getApp().startForegroundService(intentStartIntent$app_release));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        if (objM9749constructorimpl != null) {
            callRuntime.setStandbyStartTimeout$app_release(BuildersKt__Builders_commonKt.launch$default(callRuntime.getScope(), null, null, new C08522(callRuntime, null), 3, null));
            return true;
        }
        onStandbyStartFailed(callRuntime, "Android 未允许启动后台待命，请在应用中重试");
        return false;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyOpsKt$requestCallForegroundService$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallStandbyOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyOpsKt$requestCallForegroundService$2", f = "CallStandbyOps.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    static final class C08522 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CallRuntime $this_requestCallForegroundService;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08522(CallRuntime callRuntime, Continuation<? super C08522> continuation) {
            super(2, continuation);
            this.$this_requestCallForegroundService = callRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08522(this.$this_requestCallForegroundService, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08522) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$this_requestCallForegroundService.getStandbyStarting()) {
                this.$this_requestCallForegroundService.setStandbyStartTimeout$app_release(null);
                CallStandbyOpsKt.onStandbyStartFailed(this.$this_requestCallForegroundService, "Android 尚未确认后台待命启动，请重试");
            }
            return Unit.INSTANCE;
        }
    }

    public static final boolean isStandbyOptedIn(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        return CallStandbyPolicy.INSTANCE.optedIn(callRuntime.getSettings().getState().getValue(), userUnlocked(callRuntime));
    }

    public static final boolean hasAuthorizedIncomingStandby(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        return isStandbyOptedIn(callRuntime) && callRuntime.getSettings().getState().getValue().getBackgroundStandbyAuthorized$app_release();
    }

    public static final boolean isIncomingStandbyRunning(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        CallStandbyService standbyService = callRuntime.getStandbyService();
        return standbyService != null && standbyService.getStickyAutoAnswer() && hasAuthorizedIncomingStandby(callRuntime);
    }

    public static final boolean hasOutgoingForegroundWork(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        CallStandbyPolicy callStandbyPolicy = CallStandbyPolicy.INSTANCE;
        boolean zUserUnlocked = userUnlocked(callRuntime);
        boolean enabled = callRuntime.getSettings().getState().getValue().getEnabled();
        boolean z = callRuntime.getLockedDial() != null;
        CallRuntime.Work work = callRuntime.getWork();
        return callStandbyPolicy.foregroundOutgoing(zUserUnlocked, enabled, z, work != null ? work.getDirection() : null);
    }

    public static final boolean isStandbyStartRequested(CallRuntime callRuntime, String str) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        return callRuntime.getStandbyStarting() && str != null && Intrinsics.areEqual(str, callRuntime.getStandbyStartId());
    }

    public static final boolean isIncomingStandbyStartRequested(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        return callRuntime.getStandbyIncomingRequested();
    }

    public static final void onStandbyStarted(CallRuntime callRuntime, CallStandbyService service) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        Job standbyStartTimeout = callRuntime.getStandbyStartTimeout();
        if (standbyStartTimeout != null) {
            Job.DefaultImpls.cancel$default(standbyStartTimeout, (CancellationException) null, 1, (Object) null);
        }
        callRuntime.setStandbyStartTimeout$app_release(null);
        callRuntime.setStandbyService$app_release(service);
        callRuntime.setStandbyStarting$app_release(false);
        callRuntime.setStandbyIncomingRequested$app_release(false);
        callRuntime.setStandbyStartId$app_release(null);
        callRuntime.setStandbyStartError$app_release(null);
        callRuntime.getStandbyRunning$app_release().setValue(true);
        CallStateOpsKt.publish(callRuntime);
    }

    public static final void onStandbyStartFailed(CallRuntime callRuntime, String reason) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Job standbyStartTimeout = callRuntime.getStandbyStartTimeout();
        if (standbyStartTimeout != null) {
            Job.DefaultImpls.cancel$default(standbyStartTimeout, (CancellationException) null, 1, (Object) null);
        }
        callRuntime.setStandbyStartTimeout$app_release(null);
        callRuntime.setStandbyStarting$app_release(false);
        callRuntime.setStandbyIncomingRequested$app_release(false);
        callRuntime.setStandbyStartId$app_release(null);
        callRuntime.setStandbyStartError$app_release(reason);
        CallRuntime.PendingLockedDial lockedDial = callRuntime.getLockedDial();
        if (lockedDial != null) {
            CallLockedDialKt.finishLockedDial$default(callRuntime, lockedDial, "后台电话服务未启动，未执行锁屏拨出", false, 4, null);
        }
        CallStateOpsKt.publish(callRuntime);
    }

    public static final void onStandbyStopped(CallRuntime callRuntime, CallStandbyService service) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        if (callRuntime.getStandbyService() != service) {
            return;
        }
        callRuntime.setStandbyService$app_release(null);
        callRuntime.getStandbyRunning$app_release().setValue(false);
        CallRuntime.PendingLockedDial lockedDial = callRuntime.getLockedDial();
        if (lockedDial != null) {
            CallLockedDialKt.finishLockedDial$default(callRuntime, lockedDial, "后台电话服务停止，未执行锁屏拨出", false, 4, null);
        }
        CallRuntime.Work work = callRuntime.getWork();
        if (work != null && (work.getDirection() == CallDirection.OUTGOING || (work.getAutomatic() && work.getAnswerSent() && !interactiveForeground(callRuntime)))) {
            CallWorkRunKt.cancelWork(callRuntime, "后台电话服务已停止，通话由系统处理");
        }
        cancelPendingIfStandbyLost(callRuntime);
        CallStateOpsKt.publish(callRuntime);
    }

    public static final void stopBackgroundStandby(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        boolean z = callRuntime.getStandbyService() != null;
        Job standbyStartTimeout = callRuntime.getStandbyStartTimeout();
        if (standbyStartTimeout != null) {
            Job.DefaultImpls.cancel$default(standbyStartTimeout, (CancellationException) null, 1, (Object) null);
        }
        callRuntime.setStandbyStartTimeout$app_release(null);
        callRuntime.setStandbyStarting$app_release(false);
        callRuntime.setStandbyIncomingRequested$app_release(false);
        callRuntime.setStandbyStartId$app_release(null);
        callRuntime.setStandbyService$app_release(null);
        callRuntime.getStandbyRunning$app_release().setValue(false);
        if (z) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Boolean.valueOf(callRuntime.getApp().stopService(CallStandbyService.Companion.startIntent$app_release$default(CallStandbyService.INSTANCE, callRuntime.getApp(), null, 2, null))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        cancelPendingIfStandbyLost(callRuntime);
    }

    public static final void stopBackgroundStandbyIfUnneeded(CallRuntime callRuntime) {
        CallStandbyService standbyService;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        if (hasOutgoingForegroundWork(callRuntime)) {
            return;
        }
        if (callRuntime.getStandbyService() != null || callRuntime.getStandbyStarting()) {
            if (!hasAuthorizedIncomingStandby(callRuntime) || (((standbyService = callRuntime.getStandbyService()) == null || !standbyService.getStickyAutoAnswer()) && !callRuntime.getStandbyIncomingRequested())) {
                stopBackgroundStandby(callRuntime);
            }
        }
    }

    public static final void cancelPendingIfStandbyLost(CallRuntime callRuntime) {
        CallRuntime.Work work;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        if (canAutomaticallyAnswerHere(callRuntime) || (work = callRuntime.getWork()) == null || !work.getAutomatic() || work.getAnswerSent() || work.getStopReason().getValue() != null) {
            return;
        }
        CallWorkRunKt.cancelWork(callRuntime, "后台待命不可用，本次来电由系统电话处理");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static final boolean userUnlocked(CallRuntime callRuntime) {
        Object objM9749constructorimpl;
        boolean z;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            UserManager userManager = (UserManager) callRuntime.getApp().getSystemService(UserManager.class);
            if (userManager != null) {
                z = true;
                if (!userManager.isUserUnlocked()) {
                    z = false;
                }
            } else {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public static final boolean interactiveForeground(CallRuntime callRuntime) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            CallStandbyPolicy callStandbyPolicy = CallStandbyPolicy.INSTANCE;
            boolean zBooleanValue = callRuntime.getApp().getForeground().getVisible().getValue().booleanValue();
            PowerManager powerManager = (PowerManager) callRuntime.getApp().getSystemService(PowerManager.class);
            boolean z = true;
            boolean z2 = powerManager != null && powerManager.isInteractive();
            KeyguardManager keyguardManager = (KeyguardManager) callRuntime.getApp().getSystemService(KeyguardManager.class);
            if (keyguardManager != null && !keyguardManager.isKeyguardLocked()) {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(callStandbyPolicy.interactiveForeground(zBooleanValue, z2, z)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public static final boolean keyguardLocked(CallRuntime callRuntime) {
        Object objM9749constructorimpl;
        boolean z;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyguardManager keyguardManager = (KeyguardManager) callRuntime.getApp().getSystemService(KeyguardManager.class);
            if (keyguardManager != null) {
                z = true;
                if (!keyguardManager.isDeviceLocked()) {
                    z = false;
                }
            } else {
                z = false;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public static final boolean canAutomaticallyAnswerHere(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        CallStandbyPolicy callStandbyPolicy = CallStandbyPolicy.INSTANCE;
        boolean zUserUnlocked = userUnlocked(callRuntime);
        boolean zInteractiveForeground = interactiveForeground(callRuntime);
        boolean zIsIncomingStandbyRunning = isIncomingStandbyRunning(callRuntime);
        boolean z = false;
        if (callRuntime.getStandbyService() != null && CallStandbyService.Companion.notificationsAvailable$app_release$default(CallStandbyService.INSTANCE, callRuntime.getApp(), false, 2, null)) {
            z = true;
        }
        return callStandbyPolicy.allowsAutomaticAnswer(zUserUnlocked, zInteractiveForeground, zIsIncomingStandbyRunning, z);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyOpsKt$pauseAutoAnswer$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallStandbyOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyOpsKt$pauseAutoAnswer$2", f = "CallStandbyOps.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ int $minutes;
        final /* synthetic */ CallRuntime $this_pauseAutoAnswer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, CallRuntime callRuntime, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$minutes = i;
            this.$this_pauseAutoAnswer = callRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$minutes, this.$this_pauseAutoAnswer, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int i2 = this.$minutes;
                if (1 > i2 || i2 >= 1441) {
                    return this.$this_pauseAutoAnswer.fail$app_release("暂停时间须在 1 分钟到 24 小时之间");
                }
                if (!this.$this_pauseAutoAnswer.getSettings().getState().getValue().getEnabled() || !this.$this_pauseAutoAnswer.getSettings().getState().getValue().getAutoAnswer()) {
                    return this.$this_pauseAutoAnswer.fail$app_release("自动接听尚未开启");
                }
                this.label = 1;
                obj = CallStandbyOpsKt.saveAutoPause(this.$this_pauseAutoAnswer, Boxing.boxLong(System.currentTimeMillis() + (((long) this.$minutes) * 60000)), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public static final Object pauseAutoAnswer(CallRuntime callRuntime, int i, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new AnonymousClass2(i, callRuntime, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStandbyOpsKt$resumeAutoAnswer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallStandbyOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStandbyOpsKt$resumeAutoAnswer$2", f = "CallStandbyOps.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
    static final class C08532 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ CallRuntime $this_resumeAutoAnswer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08532(CallRuntime callRuntime, Continuation<? super C08532> continuation) {
            super(1, continuation);
            this.$this_resumeAutoAnswer = callRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08532(this.$this_resumeAutoAnswer, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08532) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CallStandbyOpsKt.saveAutoPause(this.$this_resumeAutoAnswer, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public static final Object resumeAutoAnswer(CallRuntime callRuntime, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08532(callRuntime, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object saveAutoPause(CallRuntime callRuntime, Long l, Continuation<? super CallActionResult> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                if (callRuntime.getAutoPauseWriting()) {
                    return callRuntime.fail$app_release("自动接听设置正在保存");
                }
                callRuntime.setAutoPauseWriting$app_release(true);
                if (l != null) {
                    CallRuntime.Work work = callRuntime.getWork();
                    if (work != null && work.getAutomatic() && !work.getAnswerSent()) {
                        CallWorkRunKt.cancelWork(callRuntime, "自动接听已暂停，本次来电由系统电话处理");
                    }
                    List<CallRuntime.Tracked> listLiveCalls = CallStateOpsKt.liveCalls(callRuntime);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLiveCalls) {
                        if (((CallRuntime.Tracked) obj).getPhase() == CallPhase.RINGING) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((CallRuntime.Tracked) it.next()).setAutoTried(true);
                    }
                }
                CoroutineContext coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getIO());
                CallStandbyOpsKt$saveAutoPause$saved$1 callStandbyOpsKt$saveAutoPause$saved$1 = new CallStandbyOpsKt$saveAutoPause$saved$1(callRuntime, l, null);
                anonymousClass1.L$0 = callRuntime;
                anonymousClass1.L$1 = l;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(coroutineContextPlus, callStandbyOpsKt$saveAutoPause$saved$1, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l = (Long) anonymousClass1.L$1;
                callRuntime = (CallRuntime) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            boolean zBooleanValue = ((Boolean) objWithContext).booleanValue();
            callRuntime.setAutoPauseWriting$app_release(false);
            CallStateOpsKt.publish(callRuntime);
            if (zBooleanValue) {
                return callRuntime.ok$app_release(l == null ? "已恢复自动接听设置" : "已暂停自动接听");
            }
            return callRuntime.fail$app_release("无法保存自动接听暂停设置");
        } catch (Throwable th) {
            callRuntime.setAutoPauseWriting$app_release(false);
            CallStateOpsKt.publish(callRuntime);
            throw th;
        }
    }
}
