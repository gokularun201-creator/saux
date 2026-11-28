package com.wangzan101.mika.core.run;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RunHandle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {RootControl.KEY_START, "Lcom/wangzan101/mika/core/run/RunHandle;", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "spec", "Lcom/wangzan101/mika/core/run/RunSpec;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunHandleKt {
    public static final RunHandle start(AgentLoop agentLoop, CoroutineScope scope, RunSpec spec) {
        Intrinsics.checkNotNullParameter(agentLoop, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(spec, "spec");
        RunInbox runInbox = new RunInbox();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(RunPhase.Queued.INSTANCE);
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        RunHandle runHandle = new RunHandle(spec, runInbox, agentLoop.getEvents(), MutableStateFlow, completableDeferredCompletableDeferred$default);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(MutableStateFlow, completableDeferredCompletableDeferred$default, agentLoop, spec, runInbox, null), 3, null);
        return runHandle;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.RunHandleKt$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunHandle.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.RunHandleKt$start$1", f = "RunHandle.kt", i = {0}, l = {51}, m = "invokeSuspend", n = {"watch"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<TaskState> $done;
        final /* synthetic */ RunInbox $inbox;
        final /* synthetic */ MutableStateFlow<RunPhase> $phase;
        final /* synthetic */ RunSpec $spec;
        final /* synthetic */ AgentLoop $this_start;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableStateFlow<RunPhase> mutableStateFlow, CompletableDeferred<TaskState> completableDeferred, AgentLoop agentLoop, RunSpec runSpec, RunInbox runInbox, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$phase = mutableStateFlow;
            this.$done = completableDeferred;
            this.$this_start = agentLoop;
            this.$spec = runSpec;
            this.$inbox = runInbox;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$phase, this.$done, this.$this_start, this.$spec, this.$inbox, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r1v3, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.Job] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CompletableDeferred completableDeferred;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                try {
                    try {
                        if (r1 == 0) {
                            ResultKt.throwOnFailure(obj);
                            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                            this.$phase.setValue(RunPhase.Preparing.INSTANCE);
                            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RunHandleKt$start$1$watch$1(this.$this_start, this.$phase, null), 3, null);
                            this.$phase.setValue(RunPhase.Running.INSTANCE);
                            CompletableDeferred<TaskState> completableDeferred2 = this.$done;
                            this.L$0 = jobLaunch$default;
                            this.L$1 = completableDeferred2;
                            this.label = 1;
                            Object objRun = this.$this_start.run(this.$spec, this.$inbox, this);
                            if (objRun == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            completableDeferred = completableDeferred2;
                            obj = objRun;
                            r1 = jobLaunch$default;
                        } else {
                            if (r1 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            completableDeferred = (CompletableDeferred) this.L$1;
                            Job job = (Job) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            r1 = job;
                        }
                        completableDeferred.complete(obj);
                        this.$phase.setValue(RunPhase.Finishing.INSTANCE);
                        Job.DefaultImpls.cancel$default((Job) r1, (CancellationException) null, 1, (Object) null);
                        if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                            this.$phase.setValue(RunPhase.Ended.INSTANCE);
                        }
                    } catch (Throwable th) {
                        this.$done.completeExceptionally(th);
                        this.$phase.setValue(RunPhase.Interrupted.INSTANCE);
                        Job.DefaultImpls.cancel$default((Job) r1, (CancellationException) null, 1, (Object) null);
                        if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                        }
                    }
                } catch (CancellationException e) {
                    if (this.$inbox.getStopRequested()) {
                        this.$done.complete(TaskState.Cancelled.INSTANCE);
                        this.$phase.setValue(RunPhase.Finishing.INSTANCE);
                    } else {
                        this.$done.completeExceptionally(e);
                        this.$phase.setValue(RunPhase.Interrupted.INSTANCE);
                    }
                    Job.DefaultImpls.cancel$default((Job) r1, (CancellationException) null, 1, (Object) null);
                    if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                    }
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                Job.DefaultImpls.cancel$default((Job) r1, (CancellationException) null, 1, (Object) null);
                if (!Intrinsics.areEqual(this.$phase.getValue(), RunPhase.Interrupted.INSTANCE)) {
                    this.$phase.setValue(RunPhase.Ended.INSTANCE);
                }
                throw th2;
            }
        }
    }
}
