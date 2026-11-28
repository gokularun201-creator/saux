package com.wangzan101.mika.task;

import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2$create$3", f = "RunPhoneStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$connectPhone$agentDisplay$2$create$3 extends SuspendLambda implements Function1<Continuation<? super AgentDisplay>, Object> {
    final /* synthetic */ DisplayMetrics $metrics;
    final /* synthetic */ IMikaShell $shell;
    final /* synthetic */ TaskRun $this_connectPhone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$connectPhone$agentDisplay$2$create$3(IMikaShell iMikaShell, DisplayMetrics displayMetrics, TaskRun taskRun, Continuation<? super RunPhoneStageKt$connectPhone$agentDisplay$2$create$3> continuation) {
        super(1, continuation);
        this.$shell = iMikaShell;
        this.$metrics = displayMetrics;
        this.$this_connectPhone = taskRun;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPhoneStageKt$connectPhone$agentDisplay$2$create$3(this.$shell, this.$metrics, this.$this_connectPhone, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AgentDisplay> continuation) {
        return ((RunPhoneStageKt$connectPhone$agentDisplay$2$create$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        IMikaShell iMikaShell = this.$shell;
        int i = this.$metrics.widthPixels;
        int i2 = this.$metrics.heightPixels;
        int i3 = this.$metrics.densityDpi;
        Object systemService = this.$this_connectPhone.getService().getSystemService(DisplayManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        return new AgentDisplay(iMikaShell, i, i2, i3, (DisplayManager) systemService);
    }
}
