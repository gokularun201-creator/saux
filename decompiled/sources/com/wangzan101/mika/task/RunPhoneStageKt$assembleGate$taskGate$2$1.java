package com.wangzan101.mika.task;

import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.core.device.DeviceAccessResult;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$assembleGate$taskGate$2$1", f = "RunPhoneStage.kt", i = {}, l = {242, 243}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$assembleGate$taskGate$2$1 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ Function0<Boolean> $authorized;
    final /* synthetic */ DeviceStateWatcher $states;
    final /* synthetic */ TaskRun $this_assembleGate;
    final /* synthetic */ Ref.BooleanRef $unlockWasLocal;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$assembleGate$taskGate$2$1(DeviceStateWatcher deviceStateWatcher, TaskRun taskRun, Ref.BooleanRef booleanRef, MikaApp mikaApp, Function0<Boolean> function0, Continuation<? super RunPhoneStageKt$assembleGate$taskGate$2$1> continuation) {
        super(1, continuation);
        this.$states = deviceStateWatcher;
        this.$this_assembleGate = taskRun;
        this.$unlockWasLocal = booleanRef;
        this.$app = mikaApp;
        this.$authorized = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPhoneStageKt$assembleGate$taskGate$2$1(this.$states, this.$this_assembleGate, this.$unlockWasLocal, this.$app, this.$authorized, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((RunPhoneStageKt$assembleGate$taskGate$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        DeviceAccessResult deviceAccessResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (ScreenAccessibility.INSTANCE.getInstance().getValue() == null) {
                    this.$states.refresh();
                    return "accessibility_unavailable";
                }
                if (!TaskRelockOpsKt.startUnlockGuard(this.$this_assembleGate.getService())) {
                    this.$states.refresh();
                    return "notification_unavailable";
                }
                this.$unlockWasLocal.element = RunPhoneStageKt.assembleGate$useLocalUnlock(this.$this_assembleGate, this.$app);
                if (this.$unlockWasLocal.element) {
                    this.label = 1;
                    obj = this.$app.getDeviceAccess().getAccess().unlockLocal(this.$authorized, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deviceAccessResult = (DeviceAccessResult) obj;
                } else {
                    this.label = 2;
                    obj = this.$app.getDeviceAccess().getAccess().unlock(this.$authorized, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deviceAccessResult = (DeviceAccessResult) obj;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                deviceAccessResult = (DeviceAccessResult) obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                deviceAccessResult = (DeviceAccessResult) obj;
            }
            if (deviceAccessResult.getPerformedUnlock()) {
                TaskRelockOpsKt.noteTaskUnlock(this.$this_assembleGate.getService());
            } else {
                TaskRelockOpsKt.clearUnlockGuardIfSafe(this.$this_assembleGate.getService());
            }
            this.$states.refresh();
            Log.i("MikaTask", this.$this_assembleGate.getProvenance().getOrigin() + " unlock finished: " + deviceAccessResult.getStatus());
            return deviceAccessResult.getStatus();
        } catch (CancellationException e) {
            TaskRelockOpsKt.notifyRelockFailed(this.$this_assembleGate.getService());
            throw e;
        } catch (Exception e2) {
            TaskRelockOpsKt.notifyRelockFailed(this.$this_assembleGate.getService());
            throw e2;
        }
    }
}
