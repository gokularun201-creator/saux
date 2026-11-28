package com.wangzan101.mika.task;

import android.os.RemoteException;
import android.util.DisplayMetrics;
import com.wangzan101.mika.cap.phone.a11y.PhoneUnavailable;
import com.wangzan101.mika.core.cap.phone.AppPacePlan;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.settings.SkinSpec;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$assemblePhone$phoneScreen$4", f = "RunPhoneStage.kt", i = {}, l = {SkinSpec.DEFAULT_SCRIM}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$assemblePhone$phoneScreen$4 extends SuspendLambda implements Function1<Continuation<? super ScreenPort>, Object> {
    final /* synthetic */ RunAssembly $a;
    final /* synthetic */ AppAccessStore $appAccess;
    final /* synthetic */ DisplayMetrics $metrics;
    final /* synthetic */ AppPacePlan $pace;
    final /* synthetic */ MutableStateFlow<Boolean> $shellUp;
    final /* synthetic */ DeviceStateWatcher $states;
    final /* synthetic */ TaskRun $this_assemblePhone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$assemblePhone$phoneScreen$4(TaskRun taskRun, RunAssembly runAssembly, AppAccessStore appAccessStore, DisplayMetrics displayMetrics, AppPacePlan appPacePlan, MutableStateFlow<Boolean> mutableStateFlow, DeviceStateWatcher deviceStateWatcher, Continuation<? super RunPhoneStageKt$assemblePhone$phoneScreen$4> continuation) {
        super(1, continuation);
        this.$this_assemblePhone = taskRun;
        this.$a = runAssembly;
        this.$appAccess = appAccessStore;
        this.$metrics = displayMetrics;
        this.$pace = appPacePlan;
        this.$shellUp = mutableStateFlow;
        this.$states = deviceStateWatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPhoneStageKt$assemblePhone$phoneScreen$4(this.$this_assemblePhone, this.$a, this.$appAccess, this.$metrics, this.$pace, this.$shellUp, this.$states, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ScreenPort> continuation) {
        return ((RunPhoneStageKt$assemblePhone$phoneScreen$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws PhoneUnavailable, RemoteException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = RunPhoneStageKt.connectPhone(this.$this_assemblePhone, this.$a, this.$appAccess, this.$metrics, this.$pace, this.$shellUp, this.$states, this);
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
