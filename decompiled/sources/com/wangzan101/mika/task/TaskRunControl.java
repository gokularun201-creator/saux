package com.wangzan101.mika.task;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.GateReason;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.run.ChildAgentRunner;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.InputReceipt;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunInbox;
import com.wangzan101.mika.core.run.RunInput;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TaskRunControl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001Bß\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\r\u0012\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\r\u0012\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\r\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\r\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\r\u0012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b!\u0010\"J\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010$\u001a\u00020\u001bJ\u0015\u0010%\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010(J\u0015\u0010)\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010(J\u0015\u0010*\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010(J\u0015\u0010+\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010(J\u0015\u0010,\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010(J\u001c\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u00052\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001b0\rJ\u001e\u00100\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u00102J\u000e\u00103\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0005J\u001d\u00108\u001a\u00020\u001b2\u0006\u00109\u001a\u00020:2\b\u0010\u001f\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010;J\u000e\u0010<\u001a\u00020\u001b2\u0006\u0010<\u001a\u00020\u001eJ\u000e\u0010=\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020'J\u0006\u0010?\u001a\u00020\u001bJ\u0010\u0010@\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u00104\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/task/TaskRunControl;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/task/TaskService;", TerminalActivity.EXTRA_CONVERSATION, "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "state", "Lcom/wangzan101/mika/task/TaskRunState;", "inbox", "Lcom/wangzan101/mika/core/run/RunInbox;", "loop", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "gate", "Lcom/wangzan101/mika/task/TaskGate;", "takeover", "Lcom/wangzan101/mika/takeover/Takeover;", "children", "Lcom/wangzan101/mika/core/run/ChildAgentRunner;", "job", "Lkotlinx/coroutines/Job;", "cancelRequested", "", "setCancelRequested", "Lkotlin/Function1;", "", "shownRef", "publish", "Lcom/wangzan101/mika/core/agent/TaskState;", "key", "setStopPressed", "<init>", "(Lcom/wangzan101/mika/task/TaskService;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lcom/wangzan101/mika/task/TaskRunState;Lcom/wangzan101/mika/core/run/RunInbox;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "cancel", "resume", "takeOver", "waitKey", "", "(Ljava/lang/Integer;)V", "handBack", "finishedMyself", "skip", "putAside", TaskService.EXTRA_ANSWER, "text", "tooLate", "answerFromChannel", "askId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelAsk", "activeAsk", "Lcom/wangzan101/mika/core/run/Delivery$Ask;", "getActiveAsk", "()Lcom/wangzan101/mika/core/run/Delivery$Ask;", PageDialog.CONFIRM, "choice", "Lcom/wangzan101/mika/core/action/ConfirmChoice;", "(Lcom/wangzan101/mika/core/action/ConfirmChoice;Ljava/lang/Integer;)V", "end", "queue", "position", "dequeue", "takeoverMessage", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskRunControl {
    public static final int $stable = 8;
    private final Function0<Boolean> cancelRequested;
    private final Function0<ChildAgentRunner> children;
    private final String conversationId;
    private final Function0<TaskGate> gate;
    private final RunInbox inbox;
    private final Function0<Job> job;
    private final String key;
    private final Function0<AgentLoop> loop;
    private final Function1<TaskState, Unit> publish;
    private final CoroutineScope scope;
    private final TaskService service;
    private final Function1<Boolean, Unit> setCancelRequested;
    private final Function1<Boolean, Unit> setStopPressed;
    private final Function0<Boolean> shownRef;
    private final TaskRunState state;
    private final Function0<Takeover> takeover;

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRunControl$answerFromChannel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRunControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRunControl", f = "TaskRunControl.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "answerFromChannel", n = {}, s = {})
    static final class C17521 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C17521(Continuation<? super C17521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRunControl.this.answerFromChannel(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TaskRunControl(TaskService service, String conversationId, CoroutineScope scope, TaskRunState state, RunInbox inbox, Function0<AgentLoop> loop, Function0<TaskGate> gate, Function0<Takeover> takeover, Function0<ChildAgentRunner> children, Function0<? extends Job> job, Function0<Boolean> cancelRequested, Function1<? super Boolean, Unit> setCancelRequested, Function0<Boolean> shownRef, Function1<? super TaskState, Unit> publish, String key, Function1<? super Boolean, Unit> setStopPressed) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(inbox, "inbox");
        Intrinsics.checkNotNullParameter(loop, "loop");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(takeover, "takeover");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(cancelRequested, "cancelRequested");
        Intrinsics.checkNotNullParameter(setCancelRequested, "setCancelRequested");
        Intrinsics.checkNotNullParameter(shownRef, "shownRef");
        Intrinsics.checkNotNullParameter(publish, "publish");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(setStopPressed, "setStopPressed");
        this.service = service;
        this.conversationId = conversationId;
        this.scope = scope;
        this.state = state;
        this.inbox = inbox;
        this.loop = loop;
        this.gate = gate;
        this.takeover = takeover;
        this.children = children;
        this.job = job;
        this.cancelRequested = cancelRequested;
        this.setCancelRequested = setCancelRequested;
        this.shownRef = shownRef;
        this.publish = publish;
        this.key = key;
        this.setStopPressed = setStopPressed;
    }

    public final void cancel() {
        this.setStopPressed.invoke(true);
        ChildAgentRunner childAgentRunnerInvoke = this.children.invoke();
        if (childAgentRunnerInvoke != null) {
            childAgentRunnerInvoke.m7843cancelAllYFe6Kiw(RunId.m7854constructorimpl(this.key));
        }
        AgentLoop agentLoopInvoke = this.loop.invoke();
        Takeover takeoverInvoke = this.takeover.invoke();
        if (takeoverInvoke != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17531(takeoverInvoke, null), 3, null);
            return;
        }
        if (agentLoopInvoke != null) {
            this.inbox.cancel();
            return;
        }
        this.setCancelRequested.invoke(true);
        Job jobInvoke = this.job.invoke();
        if (jobInvoke != null) {
            Job.DefaultImpls.cancel$default(jobInvoke, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRunControl$cancel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRunControl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRunControl$cancel$1", f = "TaskRunControl.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class C17531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Takeover $t;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17531(Takeover takeover, Continuation<? super C17531> continuation) {
            super(2, continuation);
            this.$t = takeover;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17531(this.$t, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$t.cancel(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void resume() {
        AgentLoop agentLoopInvoke;
        StateFlow<TaskState> state;
        TaskState value;
        TaskGate taskGateInvoke = this.gate.invoke();
        if (taskGateInvoke == null) {
            return;
        }
        boolean userOnPagePending = taskGateInvoke.getUserOnPagePending();
        taskGateInvoke.resume();
        if (!userOnPagePending || (agentLoopInvoke = this.loop.invoke()) == null || (state = agentLoopInvoke.getState()) == null || (value = state.getValue()) == null) {
            return;
        }
        if (!(value instanceof TaskState.Running)) {
            value = null;
        }
        if (value != null) {
            this.publish.invoke(value);
        }
    }

    public final void takeOver(Integer waitKey) {
        Takeover takeoverInvoke = this.takeover.invoke();
        if (takeoverInvoke != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TaskRunControl$takeOver$1$1(takeoverInvoke, waitKey, null), 3, null);
        }
    }

    public final void handBack(Integer waitKey) {
        Takeover takeoverInvoke = this.takeover.invoke();
        if (takeoverInvoke != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TaskRunControl$handBack$1$1(takeoverInvoke, waitKey, null), 3, null);
        }
    }

    public final void finishedMyself(Integer waitKey) {
        Takeover takeoverInvoke = this.takeover.invoke();
        if (takeoverInvoke != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TaskRunControl$finishedMyself$1$1(takeoverInvoke, waitKey, null), 3, null);
        }
    }

    public final void skip(Integer waitKey) {
        Takeover takeoverInvoke = this.takeover.invoke();
        if (takeoverInvoke != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TaskRunControl$skip$1$1(takeoverInvoke, waitKey, null), 3, null);
        }
    }

    public final void putAside(Integer waitKey) {
        Takeover takeoverInvoke = this.takeover.invoke();
        if (takeoverInvoke != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TaskRunControl$putAside$1$1(takeoverInvoke, waitKey, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRunControl$answer$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRunControl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRunControl$answer$1", f = "TaskRunControl.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        final /* synthetic */ Function0<Unit> $tooLate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$text = str;
            this.$tooLate = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRunControl.this.new AnonymousClass1(this.$text, this.$tooLate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = TaskRunControl.this.inbox.send(new RunInput.Answer(this.$text, null, 2, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj != InputReceipt.Accepted) {
                this.$tooLate.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    public final void answer(String text, Function0<Unit> tooLate) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tooLate, "tooLate");
        if (this.loop.invoke() == null) {
            return;
        }
        if (this.state.get_state$app_release().getValue() instanceof TaskState.WaitingInput) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(text, tooLate, null), 3, null);
        } else {
            tooLate.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object answerFromChannel(String str, String str2, Continuation<? super Boolean> continuation) {
        C17521 c17521;
        if (continuation instanceof C17521) {
            c17521 = (C17521) continuation;
            if ((c17521.label & Integer.MIN_VALUE) != 0) {
                c17521.label -= Integer.MIN_VALUE;
            } else {
                c17521 = new C17521(continuation);
            }
        } else {
            c17521 = new C17521(continuation);
        }
        Object objSend = c17521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17521.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSend);
            RunInbox runInbox = this.inbox;
            RunInput.Answer answer = new RunInput.Answer(str, str2);
            c17521.label = 1;
            objSend = runInbox.send(answer, c17521);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSend);
        }
        return Boxing.boxBoolean(objSend == InputReceipt.Accepted);
    }

    public final boolean cancelAsk(String askId) {
        Intrinsics.checkNotNullParameter(askId, "askId");
        AgentLoop agentLoopInvoke = this.loop.invoke();
        return agentLoopInvoke != null && agentLoopInvoke.cancelInput(askId);
    }

    public final Delivery.Ask getActiveAsk() {
        AgentLoop agentLoopInvoke = this.loop.invoke();
        if (agentLoopInvoke != null) {
            return agentLoopInvoke.getActiveAsk();
        }
        return null;
    }

    public final void confirm(ConfirmChoice choice, Integer key) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        AgentLoop agentLoopInvoke = this.loop.invoke();
        TaskState value = this.state.get_state$app_release().getValue();
        TaskState.WaitingConfirmation waitingConfirmation = value instanceof TaskState.WaitingConfirmation ? (TaskState.WaitingConfirmation) value : null;
        if (agentLoopInvoke == null || waitingConfirmation == null) {
            return;
        }
        int iRequestKey = ConfirmationNotifier.INSTANCE.requestKey(waitingConfirmation);
        if (key != null && key.intValue() == iRequestKey) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17541(choice, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRunControl$confirm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRunControl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRunControl$confirm$1", f = "TaskRunControl.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class C17541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ConfirmChoice $choice;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17541(ConfirmChoice confirmChoice, Continuation<? super C17541> continuation) {
            super(2, continuation);
            this.$choice = confirmChoice;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRunControl.this.new C17541(this.$choice, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TaskRunControl.this.inbox.send(new RunInput.Confirm(this.$choice, null, 2, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void end(TaskState end) {
        Intrinsics.checkNotNullParameter(end, "end");
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            this.service.getTaskState$app_release().get_endedRunIds().setValue(MapsKt.plus(this.service.getTaskState$app_release().get_endedRunIds().getValue(), TuplesKt.to(this.conversationId, this.state.get_runId$app_release().getValue())));
            if (this.shownRef.invoke().booleanValue()) {
                this.service.getTaskState$app_release().get_endedRunId().setValue(this.state.get_runId$app_release().getValue());
            }
            this.state.setState$app_release(end);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void queue(int position) {
        this.state.setState$app_release(new TaskState.Held(GateReason.INSTANCE.queued(UiTextKt.trPlural(R.plurals.queue_ahead, position, new Object[0]))));
    }

    public final void dequeue() {
        this.state.setState$app_release(new TaskState.Running(0, TaskService.INSTANCE.getPREPARING$app_release(), null, null, null, null, null, null, 252, null));
    }

    public final String takeoverMessage(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TaskState.WaitingTakeover waitingTakeover = state instanceof TaskState.WaitingTakeover ? (TaskState.WaitingTakeover) state : null;
        if (waitingTakeover == null) {
            return null;
        }
        String[] strArr = new String[4];
        String message = waitingTakeover.getMessage();
        if (StringsKt.isBlank(message)) {
            message = null;
        }
        strArr[0] = message;
        String item = waitingTakeover.getItem();
        strArr[1] = item != null ? UiTextKt.tr(R.string.payment_item, item) : null;
        String amount = waitingTakeover.getAmount();
        strArr[2] = amount != null ? UiTextKt.tr(R.string.payment_amount, amount) : null;
        String address = waitingTakeover.getAddress();
        strArr[3] = address != null ? UiTextKt.tr(R.string.payment_address, address) : null;
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
        return strJoinToString$default.length() != 0 ? strJoinToString$default : null;
    }
}
