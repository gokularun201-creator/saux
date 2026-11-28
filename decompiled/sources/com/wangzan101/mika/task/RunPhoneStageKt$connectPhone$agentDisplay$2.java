package com.wangzan101.mika.task;

import android.os.RemoteException;
import android.util.DisplayMetrics;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.agent.GateReason;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.run.ResourceScope;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2", f = "RunPhoneStage.kt", i = {}, l = {133, DrawerStylesKt.MENU_OUT_MS, 141}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$connectPhone$agentDisplay$2 extends SuspendLambda implements Function1<Continuation<? super AgentDisplay>, Object> {
    final /* synthetic */ RunAssembly $a;
    final /* synthetic */ AppAccessStore $appAccess;
    final /* synthetic */ RunAssembly $dispatcher$delegate;
    final /* synthetic */ DisplayMetrics $metrics;
    final /* synthetic */ ResourceScope $resources;
    final /* synthetic */ IMikaShell $shell;
    final /* synthetic */ CoroutineScope $side;
    final /* synthetic */ TaskRun $this_connectPhone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$connectPhone$agentDisplay$2(TaskRun taskRun, ResourceScope resourceScope, IMikaShell iMikaShell, DisplayMetrics displayMetrics, CoroutineScope coroutineScope, RunAssembly runAssembly, RunAssembly runAssembly2, AppAccessStore appAccessStore, Continuation<? super RunPhoneStageKt$connectPhone$agentDisplay$2> continuation) {
        super(1, continuation);
        this.$this_connectPhone = taskRun;
        this.$resources = resourceScope;
        this.$shell = iMikaShell;
        this.$metrics = displayMetrics;
        this.$side = coroutineScope;
        this.$dispatcher$delegate = runAssembly;
        this.$a = runAssembly2;
        this.$appAccess = appAccessStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunPhoneStageKt$connectPhone$agentDisplay$2(this.$this_connectPhone, this.$resources, this.$shell, this.$metrics, this.$side, this.$dispatcher$delegate, this.$a, this.$appAccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AgentDisplay> continuation) {
        return ((RunPhoneStageKt$connectPhone$agentDisplay$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objInvokeSuspend$create;
        AgentDisplay agentDisplay;
        Object objInvokeSuspend$create2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objInvokeSuspend$create2 = invokeSuspend$create(this.$resources, this.$shell, this.$metrics, this.$this_connectPhone, this);
                if (objInvokeSuspend$create2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        while (this.$this_connectPhone.getService().otherRunHasDisplay$app_release(this.$this_connectPhone)) {
                            this.label = 2;
                            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        this.label = 3;
                        objInvokeSuspend$create = invokeSuspend$create(this.$resources, this.$shell, this.$metrics, this.$this_connectPhone, this);
                        if (objInvokeSuspend$create == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        objInvokeSuspend$create = obj;
                    }
                    agentDisplay = (AgentDisplay) objInvokeSuspend$create;
                    TaskRun taskRun = this.$this_connectPhone;
                    IMikaShell iMikaShell = this.$shell;
                    CoroutineScope coroutineScope = this.$side;
                    RunAssembly runAssembly = this.$dispatcher$delegate;
                    RunAssembly runAssembly2 = this.$a;
                    AppAccessStore appAccessStore = this.$appAccess;
                    taskRun.setActivePhoneDisplay$app_release(agentDisplay);
                    taskRun.getRunState().get_displayId$app_release().setValue(Boxing.boxInt(agentDisplay.getDisplayId()));
                    taskRun.getRunState().get_pipInput$app_release().setValue(new PipInputImpl(iMikaShell, agentDisplay));
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RunPhoneStageKt$connectPhone$agentDisplay$2$1$1(agentDisplay, taskRun, runAssembly, runAssembly2, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RunPhoneStageKt$connectPhone$agentDisplay$2$1$2(appAccessStore, runAssembly2, taskRun, runAssembly, null), 3, null);
                    return agentDisplay;
                }
                ResultKt.throwOnFailure(obj);
                objInvokeSuspend$create2 = obj;
            }
            agentDisplay = (AgentDisplay) objInvokeSuspend$create2;
        } catch (Exception e) {
            if ((e instanceof CancellationException) || ((!(e instanceof IllegalStateException) && !(e instanceof RemoteException)) || !this.$this_connectPhone.getParallel() || !this.$this_connectPhone.getService().otherRunHasDisplay$app_release(this.$this_connectPhone))) {
                throw e;
            }
            this.$this_connectPhone.getService().getTaskState$app_release().markSecondDisplayFailed();
            this.$this_connectPhone.publish$app_release(new TaskState.Held(GateReason.INSTANCE.queued(TaskRun.INSTANCE.getWAITING_DISPLAY())));
        }
        TaskRun taskRun2 = this.$this_connectPhone;
        IMikaShell iMikaShell2 = this.$shell;
        CoroutineScope coroutineScope2 = this.$side;
        RunAssembly runAssembly3 = this.$dispatcher$delegate;
        RunAssembly runAssembly4 = this.$a;
        AppAccessStore appAccessStore2 = this.$appAccess;
        taskRun2.setActivePhoneDisplay$app_release(agentDisplay);
        taskRun2.getRunState().get_displayId$app_release().setValue(Boxing.boxInt(agentDisplay.getDisplayId()));
        taskRun2.getRunState().get_pipInput$app_release().setValue(new PipInputImpl(iMikaShell2, agentDisplay));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new RunPhoneStageKt$connectPhone$agentDisplay$2$1$1(agentDisplay, taskRun2, runAssembly3, runAssembly4, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new RunPhoneStageKt$connectPhone$agentDisplay$2$1$2(appAccessStore2, runAssembly4, taskRun2, runAssembly3, null), 3, null);
        return agentDisplay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$create(ResourceScope resourceScope, IMikaShell iMikaShell, DisplayMetrics displayMetrics, TaskRun taskRun, Continuation<? super AgentDisplay> continuation) {
        return resourceScope.acquire(Dispatchers.getIO(), RunPhoneStageKt$connectPhone$agentDisplay$2$create$2.INSTANCE, new RunPhoneStageKt$connectPhone$agentDisplay$2$create$3(iMikaShell, displayMetrics, taskRun, null), continuation);
    }
}
