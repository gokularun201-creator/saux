package com.wangzan101.mika.task;

import android.app.Application;
import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.record.RunHandle;
import com.wangzan101.mika.record.RunStore;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/record/RunHandle;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleRecord$sink$1", f = "RunPrepStages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunPrepStagesKt$assembleRecord$sink$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RunHandle>, Object> {
    final /* synthetic */ RunAssembly $record$delegate;
    final /* synthetic */ RunAssembly $runStore$delegate;
    final /* synthetic */ TaskRun $this_assembleRecord;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPrepStagesKt$assembleRecord$sink$1(TaskRun taskRun, RunAssembly runAssembly, RunAssembly runAssembly2, Continuation<? super RunPrepStagesKt$assembleRecord$sink$1> continuation) {
        super(2, continuation);
        this.$this_assembleRecord = taskRun;
        this.$runStore$delegate = runAssembly;
        this.$record$delegate = runAssembly2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunPrepStagesKt$assembleRecord$sink$1 runPrepStagesKt$assembleRecord$sink$1 = new RunPrepStagesKt$assembleRecord$sink$1(this.$this_assembleRecord, this.$runStore$delegate, this.$record$delegate, continuation);
        runPrepStagesKt$assembleRecord$sink$1.L$0 = obj;
        return runPrepStagesKt$assembleRecord$sink$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RunHandle> continuation) {
        return ((RunPrepStagesKt$assembleRecord$sink$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        RemoteTaskHub remoteTasks;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TaskRun taskRun = this.$this_assembleRecord;
        RunAssembly runAssembly = this.$runStore$delegate;
        RunAssembly runAssembly2 = this.$record$delegate;
        try {
            Result.Companion companion = Result.INSTANCE;
            RunStore runStore = new RunStore(taskRun.getService(), 0, 2, null);
            runAssembly.setRunStore(runStore);
            RunHandle runHandleOpen = runStore.open(taskRun.getGoal());
            runAssembly2.setRecord(runHandleOpen);
            taskRun.getRunState().get_runId$app_release().setValue(runHandleOpen.getRunId());
            taskRun.getService().rememberRecord$app_release(taskRun, runHandleOpen.getRunId());
            String mcpExternalId = taskRun.getMcpExternalId();
            if (mcpExternalId != null) {
                Application application = taskRun.getService().getApplication();
                MikaApp mikaApp = application instanceof MikaApp ? (MikaApp) application : null;
                if (mikaApp != null && (remoteTasks = mikaApp.getRemoteTasks()) != null) {
                    remoteTasks.rememberRun(mcpExternalId, runHandleOpen.getRunId());
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(runHandleOpen);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaTask", "run record unavailable, running without it", thM9752exceptionOrNullimpl);
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }
}
