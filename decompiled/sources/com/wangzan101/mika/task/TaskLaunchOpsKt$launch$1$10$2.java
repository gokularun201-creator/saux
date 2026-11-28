package com.wangzan101.mika.task;

import android.content.Context;
import android.util.Log;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.agent.JudgedOutcome;
import com.wangzan101.mika.core.agent.RunOutcome;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.run.RunOrigin;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskLaunchOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.TaskLaunchOpsKt$launch$1$10$2", f = "TaskLaunchOps.kt", i = {}, l = {321, 331}, m = "invokeSuspend", n = {}, s = {})
final class TaskLaunchOpsKt$launch$1$10$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $app;
    final /* synthetic */ Ref.BooleanRef $delivered;
    final /* synthetic */ TaskState $end;
    final /* synthetic */ TaskRun $run;
    final /* synthetic */ ConversationStore $store;
    final /* synthetic */ CoroutineScope $this_runCatching;
    final /* synthetic */ JudgedOutcome $workflowJudged;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskLaunchOpsKt$launch$1$10$2(TaskRun taskRun, JudgedOutcome judgedOutcome, CoroutineScope coroutineScope, Ref.BooleanRef booleanRef, TaskState taskState, ConversationStore conversationStore, Context context, Continuation<? super TaskLaunchOpsKt$launch$1$10$2> continuation) {
        super(1, continuation);
        this.$run = taskRun;
        this.$workflowJudged = judgedOutcome;
        this.$this_runCatching = coroutineScope;
        this.$delivered = booleanRef;
        this.$end = taskState;
        this.$store = conversationStore;
        this.$app = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TaskLaunchOpsKt$launch$1$10$2(this.$run, this.$workflowJudged, this.$this_runCatching, this.$delivered, this.$end, this.$store, this.$app, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((TaskLaunchOpsKt$launch$1$10$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0170  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:53:0x009f, B:55:0x00a8, B:57:0x00ae, B:60:0x00b7, B:63:0x00c8, B:62:0x00bb), top: B:105:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x0124  */
    /* JADX WARN: Code duplicated, block: B:93:0x014c A[Catch: all -> 0x0016, TryCatch #3 {all -> 0x0016, blocks: (B:6:0x0011, B:97:0x0159, B:91:0x0148, B:93:0x014c, B:94:0x0150), top: B:109:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0158 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        JudgedOutcome judgedOutcome;
        RunOutcome outcome;
        String triggerWindowKey;
        Object objM9749constructorimpl3;
        Throwable thM9752exceptionOrNullimpl;
        TaskRun taskRun;
        TaskState taskState;
        ConversationStore conversationStore;
        RunOutcome outcome2;
        Object objM9749constructorimpl4;
        String str;
        String reason;
        RunOutcome outcome3;
        Throwable thM9752exceptionOrNullimpl2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$run.getWorkflowAttemptId() != null) {
                        judgedOutcome = this.$workflowJudged;
                    } else {
                        TaskRun taskRun2 = this.$run;
                        TaskState taskState2 = this.$end;
                        ConversationStore conversationStore2 = this.$store;
                        Result.Companion companion = Result.INSTANCE;
                        this.label = 1;
                        obj = taskRun2.settleOutcome(taskState2, conversationStore2, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (judgedOutcome != null) {
                        outcome = judgedOutcome.getOutcome();
                    } else {
                        outcome = null;
                    }
                    if (outcome != RunOutcome.Partial) {
                        if (judgedOutcome != null) {
                            outcome3 = judgedOutcome.getOutcome();
                        } else {
                            outcome3 = null;
                        }
                        if (outcome3 != RunOutcome.NotPossible) {
                            z = false;
                        }
                    }
                    if (!this.$delivered.element && z && (this.$end instanceof TaskState.Succeeded)) {
                        String triggerWindowKey2 = this.$run.getTriggerWindowKey();
                        if (triggerWindowKey2 != null) {
                            Context context = this.$app;
                            TaskState taskState3 = this.$end;
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                TriggerRuntime triggerRuntime = TriggerRuntime.INSTANCE;
                                Intrinsics.checkNotNull(context);
                                if (judgedOutcome == null || (reason = judgedOutcome.getReason()) == null) {
                                    str = (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState3, null, 2, null).getSecond();
                                } else {
                                    String str2 = reason;
                                    if (StringsKt.isBlank(str2)) {
                                        str2 = null;
                                    }
                                    str = str2;
                                    if (str == null) {
                                        str = (String) TaskService.Companion.describe$app_release$default(TaskService.INSTANCE, taskState3, null, 2, null).getSecond();
                                    }
                                }
                                triggerRuntime.actionFailed(context, triggerWindowKey2, str);
                                objM9749constructorimpl4 = Result.m9749constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            Throwable thM9752exceptionOrNullimpl3 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl4);
                            if (thM9752exceptionOrNullimpl3 != null) {
                                Log.w("MikaTask", "could not downgrade trigger result", thM9752exceptionOrNullimpl3);
                            }
                            Result.m9748boximpl(objM9749constructorimpl4);
                        }
                    } else if (this.$delivered.element && (this.$end instanceof TaskState.Succeeded) && (triggerWindowKey = this.$run.getTriggerWindowKey()) != null) {
                        Context context2 = this.$app;
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            TriggerRuntime triggerRuntime2 = TriggerRuntime.INSTANCE;
                            Intrinsics.checkNotNull(context2);
                            triggerRuntime2.delivered(context2, triggerWindowKey);
                            objM9749constructorimpl3 = Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion5 = Result.INSTANCE;
                            objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                        }
                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                        if (thM9752exceptionOrNullimpl != null) {
                            Log.w("MikaTask", "could not record trigger result", thM9752exceptionOrNullimpl);
                        }
                        Result.m9748boximpl(objM9749constructorimpl3);
                    }
                    if (this.$run.getProvenance().getOrigin() == RunOrigin.Ui && this.$run.getWorkflowAttemptId() == null) {
                        taskRun = this.$run;
                        taskState = this.$end;
                        conversationStore = this.$store;
                        Result.Companion companion6 = Result.INSTANCE;
                        outcome2 = judgedOutcome != null ? judgedOutcome.getOutcome() : null;
                        this.label = 2;
                        if (taskRun.learnAfter(taskState, outcome2, conversationStore, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                        thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                        if (thM9752exceptionOrNullimpl2 != null) {
                            Log.w("MikaTask", "learning after run failed", thM9752exceptionOrNullimpl2);
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl2 != null) {
                    Log.w("MikaTask", "learning after run failed", thM9752exceptionOrNullimpl2);
                }
                return Unit.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl((JudgedOutcome) obj);
            } catch (Throwable th3) {
                Result.Companion companion7 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable thM9752exceptionOrNullimpl4 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
            if (thM9752exceptionOrNullimpl4 != null) {
                Log.w("MikaTask", "outcome judging failed", thM9752exceptionOrNullimpl4);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
            judgedOutcome = (JudgedOutcome) objM9749constructorimpl2;
            if (judgedOutcome != null) {
                outcome = judgedOutcome.getOutcome();
            } else {
                outcome = null;
            }
            if (outcome != RunOutcome.Partial) {
                if (judgedOutcome != null) {
                    outcome3 = judgedOutcome.getOutcome();
                } else {
                    outcome3 = null;
                }
                if (outcome3 != RunOutcome.NotPossible) {
                    z = false;
                }
            }
            if (!this.$delivered.element) {
                if (this.$delivered.element) {
                    Context context3 = this.$app;
                    Result.Companion companion8 = Result.INSTANCE;
                    TriggerRuntime triggerRuntime3 = TriggerRuntime.INSTANCE;
                    Intrinsics.checkNotNull(context3);
                    triggerRuntime3.delivered(context3, triggerWindowKey);
                    objM9749constructorimpl3 = Result.m9749constructorimpl(Unit.INSTANCE);
                    thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                    if (thM9752exceptionOrNullimpl != null) {
                        Log.w("MikaTask", "could not record trigger result", thM9752exceptionOrNullimpl);
                    }
                    Result.m9748boximpl(objM9749constructorimpl3);
                }
            } else if (this.$delivered.element) {
                Context context4 = this.$app;
                Result.Companion companion9 = Result.INSTANCE;
                TriggerRuntime triggerRuntime4 = TriggerRuntime.INSTANCE;
                Intrinsics.checkNotNull(context4);
                triggerRuntime4.delivered(context4, triggerWindowKey);
                objM9749constructorimpl3 = Result.m9749constructorimpl(Unit.INSTANCE);
                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                if (thM9752exceptionOrNullimpl != null) {
                    Log.w("MikaTask", "could not record trigger result", thM9752exceptionOrNullimpl);
                }
                Result.m9748boximpl(objM9749constructorimpl3);
            }
            if (this.$run.getProvenance().getOrigin() == RunOrigin.Ui) {
                taskRun = this.$run;
                taskState = this.$end;
                conversationStore = this.$store;
                Result.Companion companion10 = Result.INSTANCE;
                if (judgedOutcome != null) {
                }
                this.label = 2;
                if (taskRun.learnAfter(taskState, outcome2, conversationStore, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl2 != null) {
                    Log.w("MikaTask", "learning after run failed", thM9752exceptionOrNullimpl2);
                }
            }
        } catch (Throwable th4) {
            Result.Companion companion11 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th4));
        }
        return Unit.INSTANCE;
    }
}
