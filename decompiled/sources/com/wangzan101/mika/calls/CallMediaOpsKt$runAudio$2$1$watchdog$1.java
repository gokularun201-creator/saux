package com.wangzan101.mika.calls;

import android.os.Bundle;
import android.os.PowerManager;
import android.os.SystemClock;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CallMediaOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$watchdog$1", f = "CallMediaOps.kt", i = {0, 0, 1, 1}, l = {139, 142}, m = "invokeSuspend", n = {"lastBytes", "stalled", "lastBytes", "stalled"}, s = {"J$0", "I$0", "J$0", "I$0"})
final class CallMediaOpsKt$runAudio$2$1$watchdog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $greeting;
    final /* synthetic */ IMikaShell $helper;
    final /* synthetic */ String $notification;
    final /* synthetic */ CallRuntime $this_runAudio;
    final /* synthetic */ CallRuntime.Work $w;
    int I$0;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallMediaOpsKt$runAudio$2$1$watchdog$1(CallRuntime.Work work, CallRuntime callRuntime, String str, String str2, IMikaShell iMikaShell, Continuation<? super CallMediaOpsKt$runAudio$2$1$watchdog$1> continuation) {
        super(2, continuation);
        this.$w = work;
        this.$this_runAudio = callRuntime;
        this.$greeting = str;
        this.$notification = str2;
        this.$helper = iMikaShell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallMediaOpsKt$runAudio$2$1$watchdog$1(this.$w, this.$this_runAudio, this.$greeting, this.$notification, this.$helper, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallMediaOpsKt$runAudio$2$1$watchdog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0083 -> B:27:0x0086). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CallRuntime.CallProblem, CallMediaFailure {
        long j;
        int i;
        int i2;
        PowerManager.WakeLock wakeLock;
        long j2;
        String strShellAudioStopDiagnostic;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            j = -1;
            i = 0;
            if (this.$w.getAiActive()) {
                j2 = 1500;
            } else {
                j2 = 350;
            }
            this.J$0 = j;
            this.I$0 = i;
            this.label = 1;
            if (DelayKt.delay(j2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i;
            wakeLock = this.$w.getWakeLock();
            if (wakeLock != null) {
                CallWorkRunKt.acquireCallWakeLock$default(this.$this_runAudio, this.$w, 0L, 2, null);
            }
            this.J$0 = j;
            this.I$0 = i2;
            this.label = 2;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new CallMediaOpsKt$runAudio$2$1$watchdog$1$stats$1(this.$helper, this.$w, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i3 == 1) {
            i2 = this.I$0;
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
            wakeLock = this.$w.getWakeLock();
            if (wakeLock != null && !wakeLock.isHeld()) {
                CallWorkRunKt.acquireCallWakeLock$default(this.$this_runAudio, this.$w, 0L, 2, null);
            }
            this.J$0 = j;
            this.I$0 = i2;
            this.label = 2;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new CallMediaOpsKt$runAudio$2$1$watchdog$1$stats$1(this.$helper, this.$w, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.I$0;
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
        }
        Bundle bundle = (Bundle) obj;
        if (bundle != null || !bundle.getBoolean("active")) {
            strShellAudioStopDiagnostic = TelecomMuteLeaseKt.shellAudioStopDiagnostic(bundle != null ? bundle.getString(HelperHandoff.KEY_REASON) : null);
            if (strShellAudioStopDiagnostic == null) {
                strShellAudioStopDiagnostic = "设备已停止双向音频，电话由系统处理";
            }
            throw new CallMediaFailure(strShellAudioStopDiagnostic);
        }
        long j3 = bundle.getLong("downBytes");
        if (this.$w.getAiActive()) {
            i2 = j == j3 ? i2 + 1 : 0;
            if (i2 >= 2) {
                throw new CallMediaFailure("运营商音频输入无进展，电话由系统处理");
            }
        } else if (CallPcmBridgeKt.callAudioHasStarted(this.$greeting, j3, bundle.getLong("upBytes"))) {
            if (!this.$this_runAudio.getNotifications().show(this.$w.getId(), this.$notification, false)) {
                throw new CallRuntime.CallProblem("电话通知不可用，已交还系统");
            }
            this.$w.setAiActive(true);
            this.$this_runAudio.setDetail$app_release(this.$notification);
            if (this.$w.getDirection() == CallDirection.INCOMING) {
                this.$w.getResult().complete(this.$this_runAudio.ok$app_release(StringsKt.isBlank(this.$greeting) ? "Android 已接听，AI 正在等待对方说话" : "Android 已接听，双向音频桥已开始传输"));
            }
            CallStateOpsKt.publish(this.$this_runAudio);
        } else if (SystemClock.elapsedRealtime() - this.$w.getActiveElapsed() >= 7000) {
            throw new CallMediaFailure("双向音频未能及时建立，电话由系统处理");
        }
        i = i2;
        j = j3;
        if (this.$w.getAiActive()) {
            j2 = 1500;
        } else {
            j2 = 350;
        }
        this.J$0 = j;
        this.I$0 = i;
        this.label = 1;
        if (DelayKt.delay(j2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        i2 = i;
        wakeLock = this.$w.getWakeLock();
        if (wakeLock != null) {
            CallWorkRunKt.acquireCallWakeLock$default(this.$this_runAudio, this.$w, 0L, 2, null);
        }
        this.J$0 = j;
        this.I$0 = i2;
        this.label = 2;
        obj = BuildersKt.withContext(Dispatchers.getIO(), new CallMediaOpsKt$runAudio$2$1$watchdog$1$stats$1(this.$helper, this.$w, null), this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        Bundle bundle2 = (Bundle) obj;
        if (bundle2 != null) {
        }
        strShellAudioStopDiagnostic = TelecomMuteLeaseKt.shellAudioStopDiagnostic(bundle2 != null ? bundle2.getString(HelperHandoff.KEY_REASON) : null);
        if (strShellAudioStopDiagnostic == null) {
            strShellAudioStopDiagnostic = "设备已停止双向音频，电话由系统处理";
        }
        throw new CallMediaFailure(strShellAudioStopDiagnostic);
    }
}
