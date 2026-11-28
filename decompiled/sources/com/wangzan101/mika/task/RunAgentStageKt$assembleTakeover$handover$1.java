package com.wangzan101.mika.task;

import android.content.pm.PackageManager;
import android.util.Log;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.web.WebHandover;
import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.run.RunInput;
import com.wangzan101.mika.core.tool.HandBack;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.takeover.HandoverActivity;
import com.wangzan101.mika.takeover.HandoverActivityCounter;
import com.wangzan101.mika.takeover.HandoverActivityCounterKt;
import com.wangzan101.mika.takeover.TakeoverPort;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RunAgentStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0004J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u0016\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0010H\u0016J \u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\rH\u0016J\u0018\u0010#\u001a\u0004\u0018\u00010\u00172\u0006\u0010$\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010%¨\u0006&"}, d2 = {"com/wangzan101/mika/task/RunAgentStageKt$assembleTakeover$handover$1", "Lcom/wangzan101/mika/takeover/TakeoverPort;", "agentTopTask", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetTask", "targetPackage", "", "packageOf", "taskId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayOf", "moveToMain", "", "moveBack", "setSound", "", "packageName", "on", "unmute", "muteAgain", "watchInput", "handoverActivity", "Lcom/wangzan101/mika/takeover/HandoverActivity;", "stopWatching", "resume", "result", "Lcom/wangzan101/mika/core/tool/HandBack;", "(Lcom/wangzan101/mika/core/tool/HandBack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "showWeb", HelperHandoff.KEY_REASON, "key", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webBusy", "returnWeb", "loggedIn", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunAgentStageKt$assembleTakeover$handover$1 implements TakeoverPort {
    final /* synthetic */ Ref.ObjectRef<HandoverActivityCounter> $counter;
    final /* synthetic */ Ref.ObjectRef<Job> $counting;
    final /* synthetic */ CoroutineScope $side;
    final /* synthetic */ TaskRun $this_assembleTakeover;
    final /* synthetic */ ToolDispatcher $tools;
    final /* synthetic */ RunAssembly $webStack$delegate;

    RunAgentStageKt$assembleTakeover$handover$1(TaskRun taskRun, Ref.ObjectRef<Job> objectRef, CoroutineScope coroutineScope, Ref.ObjectRef<HandoverActivityCounter> objectRef2, ToolDispatcher toolDispatcher, RunAssembly runAssembly) {
        this.$this_assembleTakeover = taskRun;
        this.$counting = objectRef;
        this.$side = coroutineScope;
        this.$counter = objectRef2;
        this.$tools = toolDispatcher;
        this.$webStack$delegate = runAssembly;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int agentTopTask$lambda$2$lambda$1$lambda$0(PhoneSide phoneSide, AgentDisplay agentDisplay) {
        return phoneSide.getShell().topTaskId(agentDisplay.getDisplayId());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object agentTopTask(Continuation<? super Integer> continuation) {
        RunAgentStageKt$assembleTakeover$handover$1$agentTopTask$1 runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1;
        Integer numBoxInt;
        if (continuation instanceof RunAgentStageKt$assembleTakeover$handover$1$agentTopTask$1) {
            runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1 = (RunAgentStageKt$assembleTakeover$handover$1$agentTopTask$1) continuation;
            if ((runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1.label & Integer.MIN_VALUE) != 0) {
                runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1.label -= Integer.MIN_VALUE;
            } else {
                runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1 = new RunAgentStageKt$assembleTakeover$handover$1$agentTopTask$1(this, continuation);
            }
        } else {
            runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1 = new RunAgentStageKt$assembleTakeover$handover$1$agentTopTask$1(this, continuation);
        }
        Object objAssembleTakeover$io = runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1.label;
        int iIntValue = -1;
        if (i == 0) {
            ResultKt.throwOnFailure(objAssembleTakeover$io);
            final PhoneSide phone = this.$this_assembleTakeover.getPhone();
            if (phone != null) {
                final AgentDisplay current = phone.getDisplay().getCurrent();
                if (current != null) {
                    Integer numBoxInt2 = Boxing.boxInt(-1);
                    Function0 function0 = new Function0() { // from class: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$handover$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(RunAgentStageKt$assembleTakeover$handover$1.agentTopTask$lambda$2$lambda$1$lambda$0(phone, current));
                        }
                    };
                    runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1.label = 1;
                    objAssembleTakeover$io = RunAgentStageKt.assembleTakeover$io(numBoxInt2, function0, runAgentStageKt$assembleTakeover$handover$1$agentTopTask$1);
                    if (objAssembleTakeover$io == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    numBoxInt = null;
                }
                if (numBoxInt != null) {
                    iIntValue = numBoxInt.intValue();
                }
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objAssembleTakeover$io);
        numBoxInt = Boxing.boxInt(((Number) objAssembleTakeover$io).intValue());
        if (numBoxInt != null) {
            iIntValue = numBoxInt.intValue();
        }
        return Boxing.boxInt(iIntValue);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object targetTask(Continuation<? super Integer> continuation) {
        AndroidScreen screen;
        StateFlow<AndroidScreen.TargetApp> target;
        AndroidScreen.TargetApp value;
        PhoneSide phone = this.$this_assembleTakeover.getPhone();
        return Boxing.boxInt((phone == null || (screen = phone.getScreen()) == null || (target = screen.getTarget()) == null || (value = target.getValue()) == null) ? -1 : value.getTaskId());
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public String targetPackage() {
        AndroidScreen screen;
        StateFlow<AndroidScreen.TargetApp> target;
        AndroidScreen.TargetApp value;
        PhoneSide phone = this.$this_assembleTakeover.getPhone();
        if (phone == null || (screen = phone.getScreen()) == null || (target = screen.getTarget()) == null || (value = target.getValue()) == null) {
            return null;
        }
        return value.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String packageOf$lambda$4$lambda$3(PhoneSide phoneSide, int i) {
        return phoneSide.getShell().packageOfTask(i);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object packageOf(final int i, Continuation<? super String> continuation) {
        final PhoneSide phone = this.$this_assembleTakeover.getPhone();
        if (phone == null) {
            return null;
        }
        Object objAssembleTakeover$io = RunAgentStageKt.assembleTakeover$io(null, new Function0() { // from class: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$handover$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunAgentStageKt$assembleTakeover$handover$1.packageOf$lambda$4$lambda$3(phone, i);
            }
        }, continuation);
        return objAssembleTakeover$io == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAssembleTakeover$io : (String) objAssembleTakeover$io;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int displayOf$lambda$6$lambda$5(PhoneSide phoneSide, int i) {
        return phoneSide.getShell().displayOfTask(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object displayOf(final int i, Continuation<? super Integer> continuation) {
        RunAgentStageKt$assembleTakeover$handover$1$displayOf$1 runAgentStageKt$assembleTakeover$handover$1$displayOf$1;
        int iIntValue;
        if (continuation instanceof RunAgentStageKt$assembleTakeover$handover$1$displayOf$1) {
            runAgentStageKt$assembleTakeover$handover$1$displayOf$1 = (RunAgentStageKt$assembleTakeover$handover$1$displayOf$1) continuation;
            if ((runAgentStageKt$assembleTakeover$handover$1$displayOf$1.label & Integer.MIN_VALUE) != 0) {
                runAgentStageKt$assembleTakeover$handover$1$displayOf$1.label -= Integer.MIN_VALUE;
            } else {
                runAgentStageKt$assembleTakeover$handover$1$displayOf$1 = new RunAgentStageKt$assembleTakeover$handover$1$displayOf$1(this, continuation);
            }
        } else {
            runAgentStageKt$assembleTakeover$handover$1$displayOf$1 = new RunAgentStageKt$assembleTakeover$handover$1$displayOf$1(this, continuation);
        }
        Object objAssembleTakeover$io = runAgentStageKt$assembleTakeover$handover$1$displayOf$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = runAgentStageKt$assembleTakeover$handover$1$displayOf$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAssembleTakeover$io);
            final PhoneSide phone = this.$this_assembleTakeover.getPhone();
            iIntValue = -1;
            if (phone != null) {
                Integer numBoxInt = Boxing.boxInt(-1);
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$handover$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(RunAgentStageKt$assembleTakeover$handover$1.displayOf$lambda$6$lambda$5(phone, i));
                    }
                };
                runAgentStageKt$assembleTakeover$handover$1$displayOf$1.label = 1;
                objAssembleTakeover$io = RunAgentStageKt.assembleTakeover$io(numBoxInt, function0, runAgentStageKt$assembleTakeover$handover$1$displayOf$1);
                if (objAssembleTakeover$io == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objAssembleTakeover$io);
        iIntValue = ((Number) objAssembleTakeover$io).intValue();
        return Boxing.boxInt(iIntValue);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object moveToMain(int i, Continuation<? super Boolean> continuation) {
        return RunPhoneStageKt.moveTask(this.$this_assembleTakeover, i, 0, continuation);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object moveBack(int i, Continuation<? super Boolean> continuation) {
        return RunPhoneStageKt.moveBackToAgent(this.$this_assembleTakeover, i, continuation);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public void setSound(String packageName, boolean on) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        PhoneSide phone = this.$this_assembleTakeover.getPhone();
        if (phone == null) {
            return;
        }
        AndroidScreen.TargetApp value = phone.getScreen().getTarget().getValue();
        Integer numCopyUser = null;
        if (value != null) {
            if (!Intrinsics.areEqual(value.getPackageName(), packageName)) {
                value = null;
            }
            if (value != null) {
                numCopyUser = this.$this_assembleTakeover.getPhoneRuntime().copyUser(value.getUserId());
            }
        }
        if (on) {
            if (phone.getAudio().release(packageName, numCopyUser)) {
                return;
            }
            Log.w("MikaTask", "could not restore sound of " + packageName + " for takeover");
            return;
        }
        phone.getAudio().opened(packageName, numCopyUser);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public void unmute(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        PhoneSide phone = this.$this_assembleTakeover.getPhone();
        if (phone == null) {
            return;
        }
        AndroidScreen.TargetApp value = phone.getScreen().getTarget().getValue();
        Integer numCopyUser = null;
        if (value != null) {
            if (!Intrinsics.areEqual(value.getPackageName(), packageName)) {
                value = null;
            }
            if (value != null) {
                numCopyUser = this.$this_assembleTakeover.getPhoneRuntime().copyUser(value.getUserId());
            }
        }
        if (phone.getAudio().unmute(packageName, numCopyUser)) {
            return;
        }
        Log.w("MikaTask", "could not restore sound of " + packageName + " from pip takeover");
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public void muteAgain(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        PhoneSide phone = this.$this_assembleTakeover.getPhone();
        if (phone == null) {
            return;
        }
        AndroidScreen.TargetApp value = phone.getScreen().getTarget().getValue();
        Integer numCopyUser = null;
        if (value != null) {
            if (!Intrinsics.areEqual(value.getPackageName(), packageName)) {
                value = null;
            }
            if (value != null) {
                numCopyUser = this.$this_assembleTakeover.getPhoneRuntime().copyUser(value.getUserId());
            }
        }
        if (phone.getAudio().muteAgain(packageName, numCopyUser)) {
            return;
        }
        Log.w("MikaTask", "could not mute again " + packageName + " from pip takeover");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.wangzan101.mika.takeover.HandoverActivityCounter] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, kotlinx.coroutines.Job] */
    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public void watchInput(String packageName) {
        ScreenAccessibility a11y;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Job job = this.$counting.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ?? handoverActivityCounter = new HandoverActivityCounter(packageName);
        this.$counter.element = handoverActivityCounter;
        PhoneSide phone = this.$this_assembleTakeover.getPhone();
        if (phone == null || (a11y = phone.getA11y()) == null) {
            return;
        }
        this.$counting.element = BuildersKt__Builders_commonKt.launch$default(this.$side, null, CoroutineStart.UNDISPATCHED, new RunAgentStageKt$assembleTakeover$handover$1$watchInput$1(a11y, handoverActivityCounter, null), 1, null);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object handoverActivity(Continuation<? super HandoverActivity> continuation) {
        Object objM9749constructorimpl;
        ScreenAccessibility a11y;
        HandoverActivityCounter handoverActivityCounter = this.$counter.element;
        String strMainWindowTitle = null;
        if (handoverActivityCounter == null) {
            return null;
        }
        PackageManager packageManager = this.$this_assembleTakeover.getService().getPackageManager();
        try {
            Result.Companion companion = Result.INSTANCE;
            RunAgentStageKt$assembleTakeover$handover$1 runAgentStageKt$assembleTakeover$handover$1 = this;
            objM9749constructorimpl = Result.m9749constructorimpl(packageManager.getApplicationLabel(packageManager.getApplicationInfo(handoverActivityCounter.getPackageName(), 0)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        int inputCount = handoverActivityCounter.getInputCount();
        PhoneSide phone = this.$this_assembleTakeover.getPhone();
        if (phone != null && (a11y = phone.getA11y()) != null) {
            strMainWindowTitle = this.$this_assembleTakeover.getPhoneRuntime().mainWindowTitle(a11y, handoverActivityCounter.getPackageName());
        }
        return new HandoverActivity(inputCount, HandoverActivityCounterKt.stoppedAt(strMainWindowTitle, str, handoverActivityCounter.getLastActivity()), null, 4, null);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public void stopWatching() {
        Job job = this.$counting.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.$counting.element = null;
        this.$counter.element = null;
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object resume(HandBack handBack, Continuation<? super Unit> continuation) {
        Object objSend = this.$this_assembleTakeover.getInbox().send(new RunInput.HandBack(handBack, null, 2, null), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public void cancel() {
        this.$this_assembleTakeover.getInbox().cancel();
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object showWeb(String str, int i, Continuation<? super Boolean> continuation) {
        WebStack webStackAssembleTakeover$lambda$12 = RunAgentStageKt.assembleTakeover$lambda$12(this.$webStack$delegate);
        if (webStackAssembleTakeover$lambda$12 == null || !Intrinsics.areEqual(this.$tools.getSurface(), "web")) {
            return null;
        }
        TaskRun taskRun = this.$this_assembleTakeover;
        return BuildersKt.withContext(Dispatchers.getMain(), new RunAgentStageKt$assembleTakeover$handover$1$showWeb$2(webStackAssembleTakeover$lambda$12, str, taskRun.takeoverMessage$app_release(taskRun.getRunState().get_state$app_release().getValue()), i, this.$this_assembleTakeover, null), continuation);
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public boolean webBusy() {
        return WebHandover.INSTANCE.getLoginOpen();
    }

    @Override // com.wangzan101.mika.takeover.TakeoverPort
    public Object returnWeb(boolean z, Continuation<? super HandoverActivity> continuation) {
        WebStack webStackAssembleTakeover$lambda$12 = RunAgentStageKt.assembleTakeover$lambda$12(this.$webStack$delegate);
        if (webStackAssembleTakeover$lambda$12 == null) {
            return null;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new RunAgentStageKt$assembleTakeover$handover$1$returnWeb$2$1(webStackAssembleTakeover$lambda$12, z, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : (HandoverActivity) objWithContext;
    }
}
