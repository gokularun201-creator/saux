package com.wangzan101.mika.task;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.JudgedOutcome;
import com.wangzan101.mika.core.agent.LearnGate;
import com.wangzan101.mika.core.agent.OutcomeJudge;
import com.wangzan101.mika.core.agent.RunOutcome;
import com.wangzan101.mika.core.agent.StopSummary;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.learn.memory.Change;
import com.wangzan101.mika.core.learn.memory.MemoryExtractor;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.TaskMemory;
import com.wangzan101.mika.core.learn.memory.TaskMemoryRecorder;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.learn.skills.SkillDrafter;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.proactive.NoticeRuns;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.knowledge.FileRouteStore;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.memory.RunNotes;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.settings.MemorySettings;
import com.wangzan101.mika.settings.MemorySwitches;
import com.wangzan101.mika.skills.PersonalSkillFiles;
import com.wangzan101.mika.ui.ToolLabels;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: RunTeardown.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 72\u00020\u0001:\u00017B\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\n\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u001dJ\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010 J \u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0086@¢\u0006\u0002\u0010'J(\u0010(\u001a\u00020)2\u0006\u0010#\u001a\u00020$2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010%\u001a\u00020&H\u0086@¢\u0006\u0002\u0010,J\u000e\u0010-\u001a\u00020)H\u0082@¢\u0006\u0002\u0010\u001dJ4\u0010.\u001a\b\u0012\u0004\u0012\u00020)0/2\u0006\u0010\u0006\u001a\u00020\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00103\u001a\u000204H\u0082@¢\u0006\u0004\b5\u00106R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/wangzan101/mika/task/RunTeardown;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/task/TaskService;", TerminalActivity.EXTRA_CONVERSATION, "", TaskService.EXTRA_GOAL, "state", "Lcom/wangzan101/mika/task/TaskRunState;", "kit", "Lkotlin/Function0;", "Lcom/wangzan101/mika/task/LearnKit;", "env", "Lcom/wangzan101/mika/task/TaskEnvironment;", "session", "Lcom/wangzan101/mika/core/model/ModelSession;", "memoryRuntime", "Lcom/wangzan101/mika/memory/MemoryRuntime;", "routeStore", "Lcom/wangzan101/mika/knowledge/FileRouteStore;", "workflowAttemptId", "noticeTainted", "", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "<init>", "(Lcom/wangzan101/mika/task/TaskService;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/task/TaskRunState;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/task/TaskEnvironment;Ljava/lang/String;Lcom/wangzan101/mika/memory/MemoryRuntime;Lcom/wangzan101/mika/knowledge/FileRouteStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ljava/lang/String;", "checkpointSummary", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopSummary", "draft", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settleOutcome", "Lcom/wangzan101/mika/core/agent/JudgedOutcome;", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "(Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/chat/ConversationStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "learnAfter", "", "outcome", "Lcom/wangzan101/mika/core/agent/RunOutcome;", "(Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/core/agent/RunOutcome;Lcom/wangzan101/mika/chat/ConversationStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rememberTask", "saveRoute", "Lkotlin/Result;", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "saveRoute-BWLJW6A", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/tool/ToolIndex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunTeardown {

    @Deprecated
    public static final String TAG = "MikaTask";
    private final String conversationId;
    private final TaskEnvironment env;
    private final String goal;
    private final Function0<LearnKit> kit;
    private final MemoryRuntime memoryRuntime;
    private final Function0<Boolean> noticeTainted;
    private final Function0<RunProvenance> provenance;
    private final FileRouteStore routeStore;
    private final TaskService service;
    private final String session;
    private final TaskRunState state;
    private final Function0<String> workflowAttemptId;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$checkpointSummary$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown", f = "RunTeardown.kt", i = {0}, l = {73}, m = "checkpointSummary", n = {"k"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunTeardown.this.checkpointSummary(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$learnAfter$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown", f = "RunTeardown.kt", i = {0, 0, 0, 1, 1}, l = {141, TarConstants.PREFIXLEN, 166}, m = "learnAfter", n = {"end", "outcome", "conversations", "conversations", "runId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C17191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C17191(Continuation<? super C17191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunTeardown.this.learnAfter(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$rememberTask$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown", f = "RunTeardown.kt", i = {0}, l = {180, 186}, m = "rememberTask", n = {"settings"}, s = {"L$0"})
    static final class C17211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C17211(Continuation<? super C17211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunTeardown.this.rememberTask(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$settleOutcome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown", f = "RunTeardown.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 4}, l = {120, 122, 128, TarConstants.PREFIXLEN_XSTAR, TarConstants.PREFIXLEN_XSTAR}, m = "settleOutcome", n = {"end", "conversations", "k", "end", "k", "judged", "runId", "end", "k", "judged", "runId", "k", "judged", "judged"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0"})
    static final class C17231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C17231(Continuation<? super C17231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunTeardown.this.settleOutcome(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$stopSummary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown", f = "RunTeardown.kt", i = {0, 0, 1, 1, 1}, l = {98, 102, 107}, m = "stopSummary", n = {"draft", "k", "draft", "k", "events"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C17251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C17251(Continuation<? super C17251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunTeardown.this.stopSummary(null, this);
        }
    }

    public /* synthetic */ RunTeardown(TaskService taskService, String str, String str2, TaskRunState taskRunState, Function0 function0, TaskEnvironment taskEnvironment, String str3, MemoryRuntime memoryRuntime, FileRouteStore fileRouteStore, Function0 function1, Function0 function2, Function0 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(taskService, str, str2, taskRunState, function0, taskEnvironment, str3, memoryRuntime, fileRouteStore, function1, function2, function3);
    }

    private RunTeardown(TaskService service, String conversationId, String goal, TaskRunState state, Function0<LearnKit> kit, TaskEnvironment env, String session, MemoryRuntime memoryRuntime, FileRouteStore routeStore, Function0<String> workflowAttemptId, Function0<Boolean> noticeTainted, Function0<RunProvenance> provenance) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(kit, "kit");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(memoryRuntime, "memoryRuntime");
        Intrinsics.checkNotNullParameter(routeStore, "routeStore");
        Intrinsics.checkNotNullParameter(workflowAttemptId, "workflowAttemptId");
        Intrinsics.checkNotNullParameter(noticeTainted, "noticeTainted");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        this.service = service;
        this.conversationId = conversationId;
        this.goal = goal;
        this.state = state;
        this.kit = kit;
        this.env = env;
        this.session = session;
        this.memoryRuntime = memoryRuntime;
        this.routeStore = routeStore;
        this.workflowAttemptId = workflowAttemptId;
        this.noticeTainted = noticeTainted;
        this.provenance = provenance;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object checkpointSummary(Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        LearnKit learnKit;
        List<? extends RunEvent> list;
        String taskText;
        AgentLoop agent;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LearnKit learnKitInvoke = this.kit.invoke();
            String value = this.state.get_runId$app_release().getValue();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RunTeardown$checkpointSummary$recorded$1 runTeardown$checkpointSummary$recorded$1 = new RunTeardown$checkpointSummary$recorded$1(value, learnKitInvoke, null);
            anonymousClass1.L$0 = learnKitInvoke;
            anonymousClass1.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, runTeardown$checkpointSummary$recorded$1, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            learnKit = learnKitInvoke;
            obj = objWithContext;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            learnKit = (LearnKit) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        List<? extends RunEvent> list2 = (List) obj;
        if (list2 == null) {
            synchronized (this.state.getActivityLog$app_release()) {
                List<? extends RunEvent> list3 = CollectionsKt.toList(this.state.getActivityLog$app_release());
            }
            list = list3;
        } else {
            if (!StopSummary.INSTANCE.worthSaying(list2, null)) {
                list2 = null;
            }
            if (list2 == null) {
                synchronized (this.state.getActivityLog$app_release()) {
                    List<? extends RunEvent> list4 = CollectionsKt.toList(this.state.getActivityLog$app_release());
                    list = list4;
                }
            } else {
                list = list2;
            }
        }
        if (!StopSummary.INSTANCE.worthSaying(list, null)) {
            return null;
        }
        String tag = AppLanguage.INSTANCE.resolved(this.service).getTag();
        ToolLabels toolLabels = new ToolLabels(TaskToolsKt.knownTools(), null, 2, null);
        StopSummary.Companion companion = StopSummary.INSTANCE;
        if (learnKit == null || (agent = learnKit.getAgent()) == null || (taskText = agent.getTaskText()) == null) {
            taskText = this.goal;
        }
        return companion.plain(taskText, list, null, new AnonymousClass2(toolLabels), new Function1() { // from class: com.wangzan101.mika.task.RunTeardown$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RunTeardown.checkpointSummary$lambda$2(this.f$0, (String) obj2);
            }
        }, tag);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$checkpointSummary$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass2(Object obj) {
            super(1, obj, ToolLabels.class, "label", "label(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ToolLabels) this.receiver).label(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String checkpointSummary$lambda$2(RunTeardown runTeardown, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfirmationNotifier.INSTANCE.appLabel(runTeardown.service, it);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x0149  */
    /* JADX WARN: Code duplicated, block: B:55:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object stopSummary(String str, Continuation<? super String> continuation) {
        C17251 c17251;
        String str2;
        LearnKit learnKit;
        List<? extends RunEvent> list;
        List<? extends RunEvent> list2;
        String str3;
        Pair pair;
        ChatModel chatModel;
        ChatModel chatModel2;
        ChatModel chatModel3;
        String taskText;
        AgentLoop agent;
        if (continuation instanceof C17251) {
            c17251 = (C17251) continuation;
            if ((c17251.label & Integer.MIN_VALUE) != 0) {
                c17251.label -= Integer.MIN_VALUE;
            } else {
                c17251 = new C17251(continuation);
            }
        } else {
            c17251 = new C17251(continuation);
        }
        C17251 c17252 = c17251;
        Object objSummarize = c17252.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17252.label;
        if (i != 0) {
            if (i == 1) {
                LearnKit learnKit2 = (LearnKit) c17252.L$1;
                String str4 = (String) c17252.L$0;
                ResultKt.throwOnFailure(objSummarize);
                learnKit = learnKit2;
                str2 = str4;
            } else if (i == 2) {
                list2 = (List) c17252.L$2;
                learnKit = (LearnKit) c17252.L$1;
                str3 = (String) c17252.L$0;
                ResultKt.throwOnFailure(objSummarize);
                List<? extends RunEvent> list3 = list2;
                pair = (Pair) objSummarize;
                list = list3;
                chatModel = (ChatModel) pair.component1();
                chatModel2 = (ChatModel) pair.component2();
                String tag = AppLanguage.INSTANCE.resolved(this.service).getTag();
                ToolLabels toolLabels = new ToolLabels(TaskToolsKt.knownTools(), null, 2, null);
                if (chatModel2 == null) {
                    chatModel3 = chatModel;
                } else {
                    chatModel3 = chatModel2;
                }
                StopSummary stopSummary = new StopSummary(chatModel3, chatModel, 0L, tag, 4, null);
                if (learnKit != null || (agent = learnKit.getAgent()) == null || (taskText = agent.getTaskText()) == null) {
                    taskText = this.goal;
                }
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(toolLabels);
                Function1<? super String, String> function1 = new Function1() { // from class: com.wangzan101.mika.task.RunTeardown$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunTeardown.stopSummary$lambda$6(this.f$0, (String) obj);
                    }
                };
                c17252.L$0 = null;
                c17252.L$1 = null;
                c17252.L$2 = null;
                c17252.label = 3;
                objSummarize = stopSummary.summarize(taskText, list, str3, anonymousClass3, function1, c17252);
                if (objSummarize == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSummarize);
            }
            return objSummarize;
        }
        ResultKt.throwOnFailure(objSummarize);
        LearnKit learnKitInvoke = this.kit.invoke();
        String value = this.state.get_runId$app_release().getValue();
        CoroutineDispatcher io2 = Dispatchers.getIO();
        RunTeardown$stopSummary$recorded$1 runTeardown$stopSummary$recorded$1 = new RunTeardown$stopSummary$recorded$1(value, learnKitInvoke, null);
        str2 = str;
        c17252.L$0 = str2;
        c17252.L$1 = learnKitInvoke;
        c17252.label = 1;
        Object objWithContext = BuildersKt.withContext(io2, runTeardown$stopSummary$recorded$1, c17252);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        learnKit = learnKitInvoke;
        objSummarize = objWithContext;
        list = (List) objSummarize;
        if (list != null) {
            List<? extends RunEvent> list4 = list;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator<T> it = list4.iterator();
                do {
                    if (!it.hasNext()) {
                        list = null;
                        break;
                    }
                } while (!(((RunEvent) it.next()) instanceof RunEvent.Activity));
            } else {
                list = null;
                break;
            }
            if (list == null) {
                synchronized (this.state.getActivityLog$app_release()) {
                    List<? extends RunEvent> list5 = CollectionsKt.toList(this.state.getActivityLog$app_release());
                }
                list = list5;
            }
        } else {
            synchronized (this.state.getActivityLog$app_release()) {
                List<? extends RunEvent> list6 = CollectionsKt.toList(this.state.getActivityLog$app_release());
                list = list6;
            }
        }
        if (!StopSummary.INSTANCE.worthSaying(list, str2)) {
            return null;
        }
        if (learnKit != null) {
            str3 = str2;
            pair = TuplesKt.to(learnKit.getModel(), learnKit.getLight());
        } else {
            CoroutineDispatcher io3 = Dispatchers.getIO();
            C17262 c17262 = new C17262(null);
            c17252.L$0 = str2;
            c17252.L$1 = learnKit;
            c17252.L$2 = list;
            c17252.label = 2;
            Object objWithContext2 = BuildersKt.withContext(io3, c17262, c17252);
            if (objWithContext2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            String str5 = str2;
            list2 = list;
            objSummarize = objWithContext2;
            str3 = str5;
            List<? extends RunEvent> list7 = list2;
            pair = (Pair) objSummarize;
            list = list7;
        }
        chatModel = (ChatModel) pair.component1();
        chatModel2 = (ChatModel) pair.component2();
        String tag2 = AppLanguage.INSTANCE.resolved(this.service).getTag();
        ToolLabels toolLabels2 = new ToolLabels(TaskToolsKt.knownTools(), null, 2, null);
        if (chatModel2 == null) {
            chatModel3 = chatModel;
        } else {
            chatModel3 = chatModel2;
        }
        StopSummary stopSummary2 = new StopSummary(chatModel3, chatModel, 0L, tag2, 4, null);
        if (learnKit != null) {
            taskText = this.goal;
        } else {
            taskText = this.goal;
        }
        AnonymousClass3 anonymousClass4 = new AnonymousClass3(toolLabels2);
        Function1<? super String, String> function2 = new Function1() { // from class: com.wangzan101.mika.task.RunTeardown$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunTeardown.stopSummary$lambda$6(this.f$0, (String) obj);
            }
        };
        c17252.L$0 = null;
        c17252.L$1 = null;
        c17252.L$2 = null;
        c17252.label = 3;
        objSummarize = stopSummary2.summarize(taskText, list, str3, anonymousClass4, function2, c17252);
        if (objSummarize == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objSummarize;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$stopSummary$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/ChatModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown$stopSummary$2", f = "RunTeardown.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17262 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends ChatModel, ? extends ChatModel>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C17262(Continuation<? super C17262> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17262 c17262 = RunTeardown.this.new C17262(continuation);
            c17262.L$0 = obj;
            return c17262;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends ChatModel, ? extends ChatModel>> continuation) {
            return ((C17262) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RunTeardown runTeardown = RunTeardown.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(runTeardown.env.getModelFactory().invoke(runTeardown.service, ModelSession.m7749boximpl(runTeardown.session)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            RunTeardown runTeardown2 = RunTeardown.this;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(runTeardown2.env.getLightModelFactory().invoke(runTeardown2.service, ModelSession.m7749boximpl(runTeardown2.session)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            return TuplesKt.to(objM9749constructorimpl, Result.m9755isFailureimpl(objM9749constructorimpl2) ? null : objM9749constructorimpl2);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$stopSummary$3, reason: invalid class name */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass3(Object obj) {
            super(1, obj, ToolLabels.class, "label", "label(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ToolLabels) this.receiver).label(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String stopSummary$lambda$6(RunTeardown runTeardown, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfirmationNotifier.INSTANCE.appLabel(runTeardown.service, it);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x016c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x016d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0177 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:67:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object settleOutcome(TaskState taskState, ConversationStore conversationStore, Continuation<? super JudgedOutcome> continuation) {
        C17231 c17231;
        LearnKit learnKit;
        ConversationStore conversationStore2;
        TaskState taskState2;
        String str;
        JudgedOutcome judgedOutcome;
        TaskState taskState3;
        LearnKit learnKit2;
        AgentLoop agent;
        RunOutcome outcome;
        TaskState taskState4;
        LearnKit learnKit3;
        RunStore runStore;
        String str2;
        RunTeardown runTeardown;
        Object objM8871saveRouteBWLJW6A;
        JudgedOutcome judgedOutcome2;
        if (continuation instanceof C17231) {
            c17231 = (C17231) continuation;
            if ((c17231.label & Integer.MIN_VALUE) != 0) {
                c17231.label -= Integer.MIN_VALUE;
            } else {
                c17231 = new C17231(continuation);
            }
        } else {
            c17231 = new C17231(continuation);
        }
        C17231 c17232 = c17231;
        Object objWithContext = c17232.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17232.label;
        if (i != 0) {
            if (i == 1) {
                LearnKit learnKit4 = (LearnKit) c17232.L$2;
                ConversationStore conversationStore3 = (ConversationStore) c17232.L$1;
                TaskState taskState5 = (TaskState) c17232.L$0;
                ResultKt.throwOnFailure(objWithContext);
                learnKit = learnKit4;
                conversationStore2 = conversationStore3;
                taskState2 = taskState5;
            } else {
                if (i == 2) {
                    str = (String) c17232.L$3;
                    judgedOutcome = (JudgedOutcome) c17232.L$2;
                    learnKit2 = (LearnKit) c17232.L$1;
                    taskState3 = (TaskState) c17232.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    learnKit = learnKit2;
                    agent = learnKit.getAgent();
                    outcome = judgedOutcome.getOutcome();
                    c17232.L$0 = taskState3;
                    c17232.L$1 = learnKit;
                    c17232.L$2 = judgedOutcome;
                    c17232.L$3 = str;
                    c17232.label = 3;
                    if (agent.noteOutcome(outcome, c17232) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    taskState4 = taskState3;
                    learnKit3 = learnKit;
                    if (this.workflowAttemptId.invoke() == null) {
                        return judgedOutcome;
                    }
                    return judgedOutcome;
                }
                if (i == 3) {
                    str = (String) c17232.L$3;
                    judgedOutcome = (JudgedOutcome) c17232.L$2;
                    LearnKit learnKit5 = (LearnKit) c17232.L$1;
                    TaskState taskState6 = (TaskState) c17232.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    taskState4 = taskState6;
                    learnKit3 = learnKit5;
                    if (this.workflowAttemptId.invoke() == null || str == null) {
                        return judgedOutcome;
                    }
                    if (!LearnGate.INSTANCE.shouldSaveRoute(learnKit3.getRoutesOn(), taskState4, judgedOutcome.getOutcome(), str, this.goal) || (runStore = learnKit3.getRunStore()) == null) {
                        return judgedOutcome;
                    }
                    str2 = this.goal;
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    RunTeardown$settleOutcome$3$1 runTeardown$settleOutcome$3$1 = new RunTeardown$settleOutcome$3$1(runStore, str, null);
                    c17232.L$0 = learnKit3;
                    c17232.L$1 = judgedOutcome;
                    c17232.L$2 = str2;
                    c17232.L$3 = this;
                    c17232.label = 4;
                    objWithContext = BuildersKt.withContext(io2, runTeardown$settleOutcome$3$1, c17232);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    runTeardown = this;
                    ToolIndex index = learnKit3.getDispatcher().getIndex();
                    c17232.L$0 = judgedOutcome;
                    c17232.L$1 = null;
                    c17232.L$2 = null;
                    c17232.L$3 = null;
                    c17232.label = 5;
                    objM8871saveRouteBWLJW6A = runTeardown.m8871saveRouteBWLJW6A(str2, (List) objWithContext, index, c17232);
                    if (objM8871saveRouteBWLJW6A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    judgedOutcome2 = judgedOutcome;
                } else if (i == 4) {
                    runTeardown = (RunTeardown) c17232.L$3;
                    String str3 = (String) c17232.L$2;
                    JudgedOutcome judgedOutcome3 = (JudgedOutcome) c17232.L$1;
                    learnKit3 = (LearnKit) c17232.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    str2 = str3;
                    judgedOutcome = judgedOutcome3;
                    ToolIndex index2 = learnKit3.getDispatcher().getIndex();
                    c17232.L$0 = judgedOutcome;
                    c17232.L$1 = null;
                    c17232.L$2 = null;
                    c17232.L$3 = null;
                    c17232.label = 5;
                    objM8871saveRouteBWLJW6A = runTeardown.m8871saveRouteBWLJW6A(str2, (List) objWithContext, index2, c17232);
                    if (objM8871saveRouteBWLJW6A == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    judgedOutcome2 = judgedOutcome;
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    judgedOutcome2 = (JudgedOutcome) c17232.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    objM8871saveRouteBWLJW6A = ((Result) objWithContext).getValue();
                }
            }
            Result.m9748boximpl(objM8871saveRouteBWLJW6A);
            return judgedOutcome2;
        }
        ResultKt.throwOnFailure(objWithContext);
        LearnKit learnKitInvoke = this.kit.invoke();
        if (learnKitInvoke == null || !(taskState instanceof TaskState.Succeeded)) {
            return null;
        }
        ChatModel light = learnKitInvoke.getLight();
        if (light == null) {
            light = learnKitInvoke.getModel();
        }
        OutcomeJudge outcomeJudge = new OutcomeJudge(light, learnKitInvoke.getModel(), 0L, 4, null);
        String taskText = learnKitInvoke.getAgent().getTaskText();
        if (taskText == null) {
            taskText = this.goal;
        }
        String answer = ((TaskState.Succeeded) taskState).getAnswer();
        List<Turn> priorTurns = learnKitInvoke.getPriorTurns();
        c17232.L$0 = taskState;
        c17232.L$1 = conversationStore;
        c17232.L$2 = learnKitInvoke;
        c17232.label = 1;
        Object objJudge = outcomeJudge.judge(taskText, answer, priorTurns, c17232);
        if (objJudge == coroutine_suspended) {
            return coroutine_suspended;
        }
        learnKit = learnKitInvoke;
        objWithContext = objJudge;
        conversationStore2 = conversationStore;
        taskState2 = taskState;
        JudgedOutcome judgedOutcome4 = (JudgedOutcome) objWithContext;
        String value = this.state.get_runId$app_release().getValue();
        if (value != null) {
            CoroutineDispatcher io3 = Dispatchers.getIO();
            LearnKit learnKit6 = learnKit;
            C17242 c17242 = new C17242(learnKit, value, judgedOutcome4, conversationStore2, this, null);
            c17232.L$0 = taskState2;
            c17232.L$1 = learnKit6;
            c17232.L$2 = judgedOutcome4;
            c17232.L$3 = value;
            c17232.label = 2;
            if (BuildersKt.withContext(io3, c17242, c17232) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = value;
            learnKit2 = learnKit6;
            judgedOutcome = judgedOutcome4;
            taskState3 = taskState2;
            learnKit = learnKit2;
        } else {
            str = value;
            judgedOutcome = judgedOutcome4;
            taskState3 = taskState2;
        }
        agent = learnKit.getAgent();
        outcome = judgedOutcome.getOutcome();
        c17232.L$0 = taskState3;
        c17232.L$1 = learnKit;
        c17232.L$2 = judgedOutcome;
        c17232.L$3 = str;
        c17232.label = 3;
        if (agent.noteOutcome(outcome, c17232) == coroutine_suspended) {
            return coroutine_suspended;
        }
        taskState4 = taskState3;
        learnKit3 = learnKit;
        if (this.workflowAttemptId.invoke() == null) {
            return judgedOutcome;
        }
        return judgedOutcome;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$settleOutcome$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown$settleOutcome$2", f = "RunTeardown.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17242 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ ConversationStore $conversations;
        final /* synthetic */ JudgedOutcome $judged;
        final /* synthetic */ LearnKit $k;
        final /* synthetic */ String $runId;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RunTeardown this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17242(LearnKit learnKit, String str, JudgedOutcome judgedOutcome, ConversationStore conversationStore, RunTeardown runTeardown, Continuation<? super C17242> continuation) {
            super(2, continuation);
            this.$k = learnKit;
            this.$runId = str;
            this.$judged = judgedOutcome;
            this.$conversations = conversationStore;
            this.this$0 = runTeardown;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17242 c17242 = new C17242(this.$k, this.$runId, this.$judged, this.$conversations, this.this$0, continuation);
            c17242.L$0 = obj;
            return c17242;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((C17242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RunStore runStore = this.$k.getRunStore();
            if (runStore != null) {
                runStore.append(this.$runId, this.$judged.event(System.currentTimeMillis()));
            }
            ConversationStore conversationStore = this.$conversations;
            RunTeardown runTeardown = this.this$0;
            String str = this.$runId;
            final JudgedOutcome judgedOutcome = this.$judged;
            try {
                Result.Companion companion = Result.INSTANCE;
                conversationStore.updateTurn(runTeardown.conversationId, str, new Function1() { // from class: com.wangzan101.mika.task.RunTeardown$settleOutcome$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunTeardown.C17242.invokeSuspend$lambda$1$lambda$0(judgedOutcome, (Turn) obj2);
                    }
                });
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaTask", "could not save run outcome", thM9752exceptionOrNullimpl);
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Turn invokeSuspend$lambda$1$lambda$0(JudgedOutcome judgedOutcome, Turn turn) {
            return turn.copy((16777213 & 1) != 0 ? turn.userText : null, (16777213 & 2) != 0 ? turn.outcome : null, (16777213 & 4) != 0 ? turn.status : null, (16777213 & 8) != 0 ? turn.note : null, (16777213 & 16) != 0 ? turn.runId : null, (16777213 & 32) != 0 ? turn.memoryNotes : null, (16777213 & 64) != 0 ? turn.usedMemory : null, (16777213 & 128) != 0 ? turn.skillNotes : null, (16777213 & 256) != 0 ? turn.unconfirmed : null, (16777213 & 512) != 0 ? turn.result : judgedOutcome.getOutcome().getWire(), (16777213 & 1024) != 0 ? turn.steers : null, (16777213 & 2048) != 0 ? turn.interruptedReplies : null, (16777213 & 4096) != 0 ? turn.finishedReplies : null, (16777213 & 8192) != 0 ? turn.groups : null, (16777213 & 16384) != 0 ? turn.keptPage : null, (16777213 & 32768) != 0 ? turn.keptPageClosed : null, (16777213 & 65536) != 0 ? turn.audios : null, (16777213 & 131072) != 0 ? turn.photos : null, (16777213 & 262144) != 0 ? turn.atMs : null, (16777213 & 524288) != 0 ? turn.verified : null, (16777213 & 1048576) != 0 ? turn.remoteTaskId : null, (16777213 & 2097152) != 0 ? turn.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn.deskTasks : null, (16777213 & 8388608) != 0 ? turn.callId : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object learnAfter(TaskState taskState, RunOutcome runOutcome, ConversationStore conversationStore, Continuation<? super Unit> continuation) {
        C17191 c17191;
        RunOutcome runOutcome2;
        ConversationStore conversationStore2;
        TaskState taskState2;
        MemoryExtractor memoryExtractor;
        ConversationStore conversationStore3;
        String str;
        if (continuation instanceof C17191) {
            c17191 = (C17191) continuation;
            if ((c17191.label & Integer.MIN_VALUE) != 0) {
                c17191.label -= Integer.MIN_VALUE;
            } else {
                c17191 = new C17191(continuation);
            }
        } else {
            c17191 = new C17191(continuation);
        }
        C17191 c17192 = c17191;
        Object objLearn = c17192.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17192.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLearn);
            c17192.L$0 = taskState;
            runOutcome2 = runOutcome;
            c17192.L$1 = runOutcome2;
            conversationStore2 = conversationStore;
            c17192.L$2 = conversationStore2;
            c17192.label = 1;
            if (rememberTask(c17192) == coroutine_suspended) {
                return coroutine_suspended;
            }
            taskState2 = taskState;
        } else {
            if (i == 1) {
                ConversationStore conversationStore4 = (ConversationStore) c17192.L$2;
                RunOutcome runOutcome3 = (RunOutcome) c17192.L$1;
                TaskState taskState3 = (TaskState) c17192.L$0;
                ResultKt.throwOnFailure(objLearn);
                taskState2 = taskState3;
                conversationStore2 = conversationStore4;
                runOutcome2 = runOutcome3;
            } else if (i == 2) {
                String str2 = (String) c17192.L$1;
                ConversationStore conversationStore5 = (ConversationStore) c17192.L$0;
                ResultKt.throwOnFailure(objLearn);
                str = str2;
                conversationStore3 = conversationStore5;
                RunNotes runNotes = (RunNotes) objLearn;
                if (str != null || (runNotes.getMemoryNotes().isEmpty() && runNotes.getUsedMemory().isEmpty() && runNotes.getSkillNotes().isEmpty())) {
                    return Unit.INSTANCE;
                }
                this.memoryRuntime.publish(runNotes);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C17202 c17202 = new C17202(conversationStore3, this, str, runNotes, null);
                c17192.L$0 = null;
                c17192.L$1 = null;
                c17192.label = 3;
                if (BuildersKt.withContext(io2, c17202, c17192) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLearn);
            }
            return Unit.INSTANCE;
        }
        LearnKit learnKitInvoke = this.kit.invoke();
        if (learnKitInvoke == null) {
            return Unit.INSTANCE;
        }
        String value = this.state.get_runId$app_release().getValue();
        MemorySwitches switches = learnKitInvoke.getSwitches();
        MemoryStore memory = learnKitInvoke.getMemory();
        PersonalSkillFiles personalSkillFilesSkills = this.memoryRuntime.skills();
        GuideCatalog catalog = learnKitInvoke.getCatalog();
        if (learnKitInvoke.getMemory() != null) {
            ChatModel light = learnKitInvoke.getLight();
            if (light == null) {
                light = learnKitInvoke.getModel();
            }
            memoryExtractor = new MemoryExtractor(light);
        } else {
            memoryExtractor = null;
        }
        SkillDrafter skillDrafter = new SkillDrafter(learnKitInvoke.getModel());
        ChatModel light2 = learnKitInvoke.getLight();
        if (light2 == null) {
            light2 = learnKitInvoke.getModel();
        }
        RunLearning runLearning = new RunLearning(switches, memory, personalSkillFilesSkills, catalog, memoryExtractor, skillDrafter, new Function0() { // from class: com.wangzan101.mika.task.RunTeardown$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunTeardown.learnAfter$lambda$9();
            }
        }, this.env.getEvalHooks().getAutoApproveSkillDrafts(), new RunTeardown$learnAfter$learning$3(this, null), new AppKnowledgeDrafter(light2), this.memoryRuntime.appKnowledge(), this.memoryRuntime.screenMaps());
        String str3 = this.conversationId;
        String taskText = learnKitInvoke.getAgent().getTaskText();
        if (taskText == null) {
            taskText = this.goal;
        }
        String str4 = taskText;
        UserUtterances utterances = learnKitInvoke.getUtterances();
        if (learnKitInvoke.getMemory() == null) {
            utterances = null;
        }
        List<String> all = utterances != null ? utterances.getAll() : null;
        if (all == null) {
            all = CollectionsKt.emptyList();
        }
        List<String> list = all;
        List<Change> savedChanges = learnKitInvoke.getDispatcher().getSavedChanges();
        List<String> usedMemoryIds = learnKitInvoke.getAgent().getUsedMemoryIds();
        List<ToolSpec> listDefinitions = learnKitInvoke.getDispatcher().definitions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDefinitions, 10));
        Iterator<T> it = listDefinitions.iterator();
        while (it.hasNext()) {
            arrayList.add(((ToolSpec) it.next()).getName());
        }
        Set set = CollectionsKt.toSet(arrayList);
        ToolIndex index = learnKitInvoke.getDispatcher().getIndex();
        RunTeardown$learnAfter$notes$3 runTeardown$learnAfter$notes$3 = new RunTeardown$learnAfter$notes$3(value, learnKitInvoke, null);
        RunOrigin origin = this.provenance.invoke().getOrigin();
        KnowledgeStore knowledge = learnKitInvoke.getKnowledge();
        if (runOutcome2 == null) {
            runOutcome2 = RunOutcome.Unknown;
        }
        RunAftermath runAftermath = new RunAftermath(str3, value, str4, taskState2, list, savedChanges, usedMemoryIds, set, index, runTeardown$learnAfter$notes$3, origin, knowledge, runOutcome2, this.noticeTainted.invoke().booleanValue() || learnKitInvoke.getAgent().getCarriedObserved());
        c17192.L$0 = conversationStore2;
        c17192.L$1 = value;
        c17192.L$2 = null;
        c17192.label = 2;
        objLearn = runLearning.learn(runAftermath, c17192);
        if (objLearn == coroutine_suspended) {
            return coroutine_suspended;
        }
        conversationStore3 = conversationStore2;
        str = value;
        RunNotes runNotes2 = (RunNotes) objLearn;
        if (str != null) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String learnAfter$lambda$9() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$learnAfter$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown$learnAfter$2", f = "RunTeardown.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17202 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ ConversationStore $conversations;
        final /* synthetic */ RunNotes $notes;
        final /* synthetic */ String $runId;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RunTeardown this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17202(ConversationStore conversationStore, RunTeardown runTeardown, String str, RunNotes runNotes, Continuation<? super C17202> continuation) {
            super(2, continuation);
            this.$conversations = conversationStore;
            this.this$0 = runTeardown;
            this.$runId = str;
            this.$notes = runNotes;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17202 c17202 = new C17202(this.$conversations, this.this$0, this.$runId, this.$notes, continuation);
            c17202.L$0 = obj;
            return c17202;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((C17202) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ConversationStore conversationStore = this.$conversations;
            RunTeardown runTeardown = this.this$0;
            String str = this.$runId;
            final RunNotes runNotes = this.$notes;
            try {
                Result.Companion companion = Result.INSTANCE;
                conversationStore.updateTurn(runTeardown.conversationId, str, new Function1() { // from class: com.wangzan101.mika.task.RunTeardown$learnAfter$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunTeardown.C17202.invokeSuspend$lambda$1$lambda$0(runNotes, (Turn) obj2);
                    }
                });
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaTask", "could not save memory notes", thM9752exceptionOrNullimpl);
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Turn invokeSuspend$lambda$1$lambda$0(RunNotes runNotes, Turn turn) {
            return turn.copy((16777213 & 1) != 0 ? turn.userText : null, (16777213 & 2) != 0 ? turn.outcome : null, (16777213 & 4) != 0 ? turn.status : null, (16777213 & 8) != 0 ? turn.note : null, (16777213 & 16) != 0 ? turn.runId : null, (16777213 & 32) != 0 ? turn.memoryNotes : runNotes.getMemoryNotes(), (16777213 & 64) != 0 ? turn.usedMemory : runNotes.getUsedMemory(), (16777213 & 128) != 0 ? turn.skillNotes : runNotes.getSkillNotes(), (16777213 & 256) != 0 ? turn.unconfirmed : null, (16777213 & 512) != 0 ? turn.result : null, (16777213 & 1024) != 0 ? turn.steers : null, (16777213 & 2048) != 0 ? turn.interruptedReplies : null, (16777213 & 4096) != 0 ? turn.finishedReplies : null, (16777213 & 8192) != 0 ? turn.groups : null, (16777213 & 16384) != 0 ? turn.keptPage : null, (16777213 & 32768) != 0 ? turn.keptPageClosed : null, (16777213 & 65536) != 0 ? turn.audios : null, (16777213 & 131072) != 0 ? turn.photos : null, (16777213 & 262144) != 0 ? turn.atMs : null, (16777213 & 524288) != 0 ? turn.verified : null, (16777213 & 1048576) != 0 ? turn.remoteTaskId : null, (16777213 & 2097152) != 0 ? turn.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn.deskTasks : null, (16777213 & 8388608) != 0 ? turn.callId : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object rememberTask(Continuation<? super Unit> continuation) {
        C17211 c17211;
        MemorySettings memorySettings;
        if (continuation instanceof C17211) {
            c17211 = (C17211) continuation;
            if ((c17211.label & Integer.MIN_VALUE) != 0) {
                c17211.label -= Integer.MIN_VALUE;
            } else {
                c17211 = new C17211(continuation);
            }
        } else {
            c17211 = new C17211(continuation);
        }
        Object objWithContext = c17211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17211.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            String value = this.state.get_runId$app_release().getValue();
            if (value == null) {
                return Unit.INSTANCE;
            }
            memorySettings = this.memoryRuntime.settings();
            if (!memorySettings.getSwitches().getValue().getTaskMemoryEnabled()) {
                return Unit.INSTANCE;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RunTeardown$rememberTask$events$1 runTeardown$rememberTask$events$1 = new RunTeardown$rememberTask$events$1(this, value, null);
            c17211.L$0 = memorySettings;
            c17211.label = 1;
            objWithContext = BuildersKt.withContext(io2, runTeardown$rememberTask$events$1, c17211);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                memorySettings = (MemorySettings) c17211.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            return Unit.INSTANCE;
        }
        List<? extends RunEvent> list = (List) objWithContext;
        if (list == null) {
            return Unit.INSTANCE;
        }
        ToolLabels toolLabels = new ToolLabels(TaskToolsKt.knownTools(), null, 2, null);
        TaskMemoryRecorder taskMemoryRecorder = TaskMemoryRecorder.INSTANCE;
        String str = this.goal;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TaskMemory taskMemoryRecord = taskMemoryRecorder.record(str, list, jCurrentTimeMillis, string, new RunTeardown$rememberTask$recorded$1(toolLabels), new Function1() { // from class: com.wangzan101.mika.task.RunTeardown$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunTeardown.rememberTask$lambda$12(this.f$0, (String) obj);
            }
        });
        if (taskMemoryRecord == null) {
            return Unit.INSTANCE;
        }
        TaskMemory taskMemorySummary = NoticeRuns.INSTANCE.summary(taskMemoryRecord, list, this.noticeTainted.invoke().booleanValue());
        CoroutineDispatcher io3 = Dispatchers.getIO();
        C17222 c17222 = new C17222(memorySettings, this, taskMemorySummary, null);
        c17211.L$0 = null;
        c17211.label = 2;
        if (BuildersKt.withContext(io3, c17222, c17211) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rememberTask$lambda$12(RunTeardown runTeardown, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfirmationNotifier.INSTANCE.appLabel(runTeardown.service, it);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunTeardown$rememberTask$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown$rememberTask$2", f = "RunTeardown.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MemorySettings $settings;
        final /* synthetic */ TaskMemory $task;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RunTeardown this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17222(MemorySettings memorySettings, RunTeardown runTeardown, TaskMemory taskMemory, Continuation<? super C17222> continuation) {
            super(2, continuation);
            this.$settings = memorySettings;
            this.this$0 = runTeardown;
            this.$task = taskMemory;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17222 c17222 = new C17222(this.$settings, this.this$0, this.$task, continuation);
            c17222.L$0 = obj;
            return c17222;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$settings.getSwitches().getValue().getTaskMemoryEnabled()) {
                return Unit.INSTANCE;
            }
            RunTeardown runTeardown = this.this$0;
            TaskMemory taskMemory = this.$task;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(runTeardown.memoryRuntime.taskMemory().add(taskMemory)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaTask", "task memory not saved", thM9752exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: saveRoute-BWLJW6A, reason: not valid java name */
    public final Object m8871saveRouteBWLJW6A(String str, List<? extends RunEvent> list, ToolIndex toolIndex, Continuation<? super Result<Unit>> continuation) {
        RunTeardown$saveRoute$1 runTeardown$saveRoute$1;
        if (continuation instanceof RunTeardown$saveRoute$1) {
            runTeardown$saveRoute$1 = (RunTeardown$saveRoute$1) continuation;
            if ((runTeardown$saveRoute$1.label & Integer.MIN_VALUE) != 0) {
                runTeardown$saveRoute$1.label -= Integer.MIN_VALUE;
            } else {
                runTeardown$saveRoute$1 = new RunTeardown$saveRoute$1(this, continuation);
            }
        } else {
            runTeardown$saveRoute$1 = new RunTeardown$saveRoute$1(this, continuation);
        }
        Object objWithContext = runTeardown$saveRoute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = runTeardown$saveRoute$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RunTeardown$saveRoute$2 runTeardown$saveRoute$2 = new RunTeardown$saveRoute$2(str, list, toolIndex, this, null);
            runTeardown$saveRoute$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, runTeardown$saveRoute$2, runTeardown$saveRoute$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    /* JADX INFO: compiled from: RunTeardown.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/task/RunTeardown$Companion;", "", "<init>", "()V", "TAG", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
