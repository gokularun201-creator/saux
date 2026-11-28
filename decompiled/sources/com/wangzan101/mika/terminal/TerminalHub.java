package com.wangzan101.mika.terminal;

import android.content.Context;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.chat.ProjectStore;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxShell;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: TerminalHub.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 92\u00020\u0001:\u000289B\u0099\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000e\u0012.\u0010\u000f\u001a*\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016B#\b\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0019B%\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u001cJ\u0010\u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010*\u001a\u00020\bJ\u0010\u0010+\u001a\u0004\u0018\u00010$2\u0006\u0010,\u001a\u00020\tJ4\u0010-\u001a\u00020$2\u0006\u0010*\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010/\u001a\u00020\u00112\b\b\u0002\u00100\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00101J4\u00102\u001a\u00020$2\u0006\u0010,\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010/\u001a\u00020\u00112\b\b\u0002\u00100\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00103J\u000e\u00104\u001a\u0002052\u0006\u0010*\u001a\u00020\bJ\u000e\u00106\u001a\u0002052\u0006\u0010,\u001a\u00020\tJ\u0006\u00107\u001a\u000205R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R8\u0010\u000f\u001a*\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020$0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020$0#0&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006:"}, d2 = {"Lcom/wangzan101/mika/terminal/TerminalHub;", "", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "projects", "Lcom/wangzan101/mika/chat/ProjectStore;", "resolveWorkspace", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "awaitReady", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "isolationIssue", "Lkotlin/Function0;", "openShell", "Lkotlin/Function4;", "", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxShell;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lcom/wangzan101/mika/chat/ProjectStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Lkotlinx/coroutines/CoroutineScope;)V", "runtime", "Lcom/wangzan101/mika/terminal/TerminalHub$AndroidRuntime;", "(Lcom/wangzan101/mika/terminal/TerminalHub$AndroidRuntime;Lcom/wangzan101/mika/chat/ConversationStore;Lcom/wangzan101/mika/chat/ProjectStore;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lcom/wangzan101/mika/chat/ConversationStore;Lcom/wangzan101/mika/chat/ProjectStore;)V", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function4;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "_sessions", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/terminal/TerminalSession;", "sessions", "Lkotlinx/coroutines/flow/StateFlow;", "getSessions", "()Lkotlinx/coroutines/flow/StateFlow;", "session", TerminalActivity.EXTRA_CONVERSATION, "sessionForWorkspace", "key", AbstractCircuitBreaker.PROPERTY_NAME, TerminalActivity.EXTRA_TITLE, "cols", "rows", "(Ljava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openWorkspace", "(Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "closeWorkspace", "closeAll", "AndroidRuntime", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalHub {
    public static final int MAX_SESSIONS = 2;
    private static final long PREPARE_WAIT_MS = 120000;
    private final MutableStateFlow<Map<String, TerminalSession>> _sessions;
    private final Function1<Continuation<? super SandboxStatus>, Object> awaitReady;
    private final ConversationStore conversations;
    private final Function0<String> isolationIssue;
    private final Mutex mutex;
    private final Function4<WorkspaceKey, Integer, Integer, Continuation<? super SandboxShell>, Object> openShell;
    private final ProjectStore projects;
    private final Function1<String, WorkspaceKey> resolveWorkspace;
    private final CoroutineScope scope;
    private final StateFlow<Map<String, TerminalSession>> sessions;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.terminal.TerminalHub$openWorkspace$1, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalHub.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.terminal.TerminalHub", f = "TerminalHub.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {160, 107, 121}, m = "openWorkspace", n = {"key", TerminalActivity.EXTRA_TITLE, "sessionKey", "$this$withLock_u24default$iv", "cols", "rows", "key", TerminalActivity.EXTRA_TITLE, "sessionKey", "$this$withLock_u24default$iv", "cols", "rows", TerminalActivity.EXTRA_TITLE, "sessionKey", "$this$withLock_u24default$iv", "readyNetwork"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TerminalHub.this.openWorkspace(null, null, 0, 0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TerminalHub(ConversationStore conversations, ProjectStore projectStore, Function1<? super String, ? extends WorkspaceKey> resolveWorkspace, Function1<? super Continuation<? super SandboxStatus>, ? extends Object> awaitReady, Function0<String> isolationIssue, Function4<? super WorkspaceKey, ? super Integer, ? super Integer, ? super Continuation<? super SandboxShell>, ? extends Object> openShell, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(resolveWorkspace, "resolveWorkspace");
        Intrinsics.checkNotNullParameter(awaitReady, "awaitReady");
        Intrinsics.checkNotNullParameter(isolationIssue, "isolationIssue");
        Intrinsics.checkNotNullParameter(openShell, "openShell");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.conversations = conversations;
        this.projects = projectStore;
        this.resolveWorkspace = resolveWorkspace;
        this.awaitReady = awaitReady;
        this.isolationIssue = isolationIssue;
        this.openShell = openShell;
        this.scope = scope;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        MutableStateFlow<Map<String, TerminalSession>> MutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._sessions = MutableStateFlow;
        this.sessions = FlowKt.asStateFlow(MutableStateFlow);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass5(null), 3, null);
        if (projectStore != null) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new TerminalHub$6$1(projectStore, this, null), 3, null);
        }
    }

    public /* synthetic */ TerminalHub(ConversationStore conversationStore, ProjectStore projectStore, Function1 function1, Function1 function2, Function0 function0, Function4 function4, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationStore, (i & 2) != 0 ? null : projectStore, function1, function2, function0, function4, (i & 64) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TerminalHub.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/terminal/TerminalHub$AndroidRuntime;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", KnowledgeIndex.APP, "getApp", "()Landroid/content/Context;", "state", "Lcom/wangzan101/mika/cap/sandbox/SandboxState;", "getState", "()Lcom/wangzan101/mika/cap/sandbox/SandboxState;", SandboxGroupKt.SANDBOX, "Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox;", "getSandbox", "()Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class AndroidRuntime {
        private final Context app;
        private final AndroidSandbox sandbox;
        private final SandboxState state;

        public AndroidRuntime(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.app = applicationContext;
            SandboxState sandboxState = SandboxState.INSTANCE.get(applicationContext);
            this.state = sandboxState;
            this.sandbox = new AndroidSandbox(applicationContext, sandboxState, null, 4, null);
        }

        public final Context getApp() {
            return this.app;
        }

        public final SandboxState getState() {
            return this.state;
        }

        public final AndroidSandbox getSandbox() {
            return this.sandbox;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.terminal.TerminalHub$2, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalHub.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.terminal.TerminalHub$2", f = "TerminalHub.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super SandboxStatus>, Object> {
        final /* synthetic */ AndroidRuntime $runtime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AndroidRuntime androidRuntime, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$runtime = androidRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$runtime, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super SandboxStatus> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$runtime.getSandbox().awaitReady(120000L, this);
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

    private TerminalHub(final AndroidRuntime androidRuntime, ConversationStore conversationStore, ProjectStore projectStore) {
        this(conversationStore, projectStore, new Function1() { // from class: com.wangzan101.mika.terminal.TerminalHub$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TerminalHub._init_$lambda$0(androidRuntime, (String) obj);
            }
        }, new AnonymousClass2(androidRuntime, null), new Function0() { // from class: com.wangzan101.mika.terminal.TerminalHub$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TerminalHub._init_$lambda$1(androidRuntime);
            }
        }, new AnonymousClass4(androidRuntime, null), null, 64, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceKey _init_$lambda$0(AndroidRuntime androidRuntime, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return WorkspaceResolver.INSTANCE.resolveFor(androidRuntime.getApp(), id);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.terminal.TerminalHub$4, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalHub.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxShell;", "key", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "cols", "", "rows"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.terminal.TerminalHub$4", f = "TerminalHub.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function4<WorkspaceKey, Integer, Integer, Continuation<? super SandboxShell>, Object> {
        final /* synthetic */ AndroidRuntime $runtime;
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(AndroidRuntime androidRuntime, Continuation<? super AnonymousClass4> continuation) {
            super(4, continuation);
            this.$runtime = androidRuntime;
        }

        public final Object invoke(WorkspaceKey workspaceKey, int i, int i2, Continuation<? super SandboxShell> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$runtime, continuation);
            anonymousClass4.L$0 = workspaceKey;
            anonymousClass4.I$0 = i;
            anonymousClass4.I$1 = i2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(WorkspaceKey workspaceKey, Integer num, Integer num2, Continuation<? super SandboxShell> continuation) {
            return invoke(workspaceKey, num.intValue(), num2.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WorkspaceKey workspaceKey = (WorkspaceKey) this.L$0;
                int i2 = this.I$0;
                int i3 = this.I$1;
                this.label = 1;
                obj = this.$runtime.getSandbox().openShell(workspaceKey, i2, i3, this);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$1(AndroidRuntime androidRuntime) {
        return androidRuntime.getState().getIsolationIssue();
    }

    public /* synthetic */ TerminalHub(Context context, ConversationStore conversationStore, ProjectStore projectStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, conversationStore, (i & 4) != 0 ? null : projectStore);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TerminalHub(Context context, ConversationStore conversations, ProjectStore projectStore) {
        this(new AndroidRuntime(context), conversations, projectStore);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
    }

    public final StateFlow<Map<String, TerminalSession>> getSessions() {
        return this.sessions;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.terminal.TerminalHub$5, reason: invalid class name */
    /* JADX INFO: compiled from: TerminalHub.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.terminal.TerminalHub$5", f = "TerminalHub.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TerminalHub.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<String> deletions = TerminalHub.this.conversations.getDeletions();
                final TerminalHub terminalHub = TerminalHub.this;
                this.label = 1;
                if (deletions.collect(new FlowCollector() { // from class: com.wangzan101.mika.terminal.TerminalHub.5.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((String) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(String str, Continuation<? super Unit> continuation) {
                        terminalHub.closeWorkspace(new WorkspaceKey.Conversation(str));
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final TerminalSession session(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return sessionForWorkspace(this.resolveWorkspace.invoke(conversationId));
    }

    public final TerminalSession sessionForWorkspace(WorkspaceKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this._sessions.getValue().get(key.getWire());
    }

    public static /* synthetic */ Object open$default(TerminalHub terminalHub, String str, String str2, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 80;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = 24;
        }
        return terminalHub.open(str, str2, i4, i2, continuation);
    }

    public final Object open(String str, String str2, int i, int i2, Continuation<? super TerminalSession> continuation) {
        ProjectStore projectStore;
        Project project;
        String name;
        WorkspaceKey workspaceKeyInvoke = this.resolveWorkspace.invoke(str);
        return openWorkspace(workspaceKeyInvoke, (!(workspaceKeyInvoke instanceof WorkspaceKey.Project) || (projectStore = this.projects) == null || (project = projectStore.get(((WorkspaceKey.Project) workspaceKeyInvoke).getId())) == null || (name = project.getName()) == null) ? str2 : name, i, i2, continuation);
    }

    public static /* synthetic */ Object openWorkspace$default(TerminalHub terminalHub, WorkspaceKey workspaceKey, String str, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 80;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = 24;
        }
        return terminalHub.openWorkspace(workspaceKey, str, i4, i2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0176 A[Catch: all -> 0x0204, TryCatch #1 {all -> 0x0204, blocks: (B:58:0x0170, B:60:0x0176, B:62:0x017a, B:63:0x0188, B:64:0x0189, B:65:0x0193, B:66:0x0194, B:68:0x01a1, B:71:0x01aa, B:72:0x01b4, B:73:0x01b5), top: B:96:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x017a A[Catch: all -> 0x0204, TryCatch #1 {all -> 0x0204, blocks: (B:58:0x0170, B:60:0x0176, B:62:0x017a, B:63:0x0188, B:64:0x0189, B:65:0x0193, B:66:0x0194, B:68:0x01a1, B:71:0x01aa, B:72:0x01b4, B:73:0x01b5), top: B:96:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0189 A[Catch: all -> 0x0204, TryCatch #1 {all -> 0x0204, blocks: (B:58:0x0170, B:60:0x0176, B:62:0x017a, B:63:0x0188, B:64:0x0189, B:65:0x0193, B:66:0x0194, B:68:0x01a1, B:71:0x01aa, B:72:0x01b4, B:73:0x01b5), top: B:96:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0194 A[Catch: all -> 0x0204, TryCatch #1 {all -> 0x0204, blocks: (B:58:0x0170, B:60:0x0176, B:62:0x017a, B:63:0x0188, B:64:0x0189, B:65:0x0193, B:66:0x0194, B:68:0x01a1, B:71:0x01aa, B:72:0x01b4, B:73:0x01b5), top: B:96:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    public final Object openWorkspace(WorkspaceKey workspaceKey, String str, int i, int i2, Continuation<? super TerminalSession> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        ?? r4;
        String wire;
        String str2;
        int i3;
        int i4;
        WorkspaceKey workspaceKey2;
        Mutex mutex;
        TerminalSession terminalSession;
        Map<String, TerminalSession> value;
        LinkedHashMap linkedHashMap;
        Mutex mutex2;
        int i5;
        String str3;
        int i6;
        WorkspaceKey workspaceKey3;
        Object obj2;
        SandboxStatus sandboxStatus;
        boolean network;
        Object objInvoke;
        Mutex mutex3;
        String str4;
        boolean z;
        Mutex mutex4;
        MutableStateFlow<Map<String, TerminalSession>> mutableStateFlow;
        Map<String, TerminalSession> value2;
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
        Object objInvoke2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = anonymousClass1.label;
        try {
            try {
                if (i7 == 0) {
                    ResultKt.throwOnFailure(objInvoke2);
                    wire = workspaceKey.getWire();
                    TerminalSession terminalSession2 = this._sessions.getValue().get(wire);
                    if (terminalSession2 != null) {
                        if (terminalSession2.getPhase().getValue() == TerminalSession.Phase.Running) {
                            return terminalSession2;
                        }
                        closeWorkspace(workspaceKey);
                    }
                    Mutex mutex5 = this.mutex;
                    anonymousClass1.L$0 = workspaceKey;
                    str2 = str;
                    anonymousClass1.L$1 = str2;
                    anonymousClass1.L$2 = wire;
                    anonymousClass1.L$3 = mutex5;
                    i3 = i;
                    anonymousClass1.I$0 = i3;
                    i4 = i2;
                    anonymousClass1.I$1 = i4;
                    anonymousClass1.label = 1;
                    if (mutex5.lock(null, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    workspaceKey2 = workspaceKey;
                    mutex = mutex5;
                } else {
                    if (i7 == 1) {
                        int i8 = anonymousClass1.I$1;
                        int i9 = anonymousClass1.I$0;
                        Mutex mutex6 = (Mutex) anonymousClass1.L$3;
                        wire = (String) anonymousClass1.L$2;
                        String str5 = (String) anonymousClass1.L$1;
                        workspaceKey2 = (WorkspaceKey) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objInvoke2);
                        i4 = i8;
                        mutex = mutex6;
                        i3 = i9;
                        str2 = str5;
                    } else if (i7 == 2) {
                        i6 = anonymousClass1.I$1;
                        i5 = anonymousClass1.I$0;
                        Mutex mutex7 = (Mutex) anonymousClass1.L$3;
                        str3 = (String) anonymousClass1.L$2;
                        String str6 = (String) anonymousClass1.L$1;
                        workspaceKey3 = (WorkspaceKey) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(objInvoke2);
                            mutex2 = mutex7;
                            str2 = str6;
                            try {
                                sandboxStatus = (SandboxStatus) objInvoke2;
                                if (!(sandboxStatus instanceof SandboxStatus.Ready)) {
                                    if (sandboxStatus instanceof SandboxStatus.Unsupported) {
                                        throw new SandboxError("sandbox_unsupported", ((SandboxStatus.Unsupported) sandboxStatus).getReason(), false);
                                    }
                                    throw new SandboxError("sandbox_unavailable", "The Linux environment is not ready yet.", true);
                                }
                                Intrinsics.checkNotNull(sandboxStatus, "null cannot be cast to non-null type com.wangzan101.mika.core.cap.sandbox.SandboxStatus.Ready");
                                network = ((SandboxStatus.Ready) sandboxStatus).getNetwork();
                                if (!network && this.isolationIssue.invoke() != null) {
                                    throw new SandboxError("sandbox_network_isolation_unavailable", "The sandbox cannot cut off the network on this device, so the terminal is refused while network access is off.", true);
                                }
                                Function4<WorkspaceKey, Integer, Integer, Continuation<? super SandboxShell>, Object> function4 = this.openShell;
                                Integer numBoxInt = Boxing.boxInt(i5);
                                Integer numBoxInt2 = Boxing.boxInt(i6);
                                anonymousClass1.L$0 = str2;
                                anonymousClass1.L$1 = str3;
                                anonymousClass1.L$2 = mutex2;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.Z$0 = network;
                                anonymousClass1.label = 3;
                                objInvoke = function4.invoke(workspaceKey3, numBoxInt, numBoxInt2, anonymousClass1);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex3 = mutex2;
                                str4 = str2;
                                z = network;
                                objInvoke2 = objInvoke;
                            } catch (Throwable th) {
                                th = th;
                                mutex = mutex2;
                                obj = null;
                                r4 = mutex;
                                r4.unlock(obj);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = null;
                            r4 = mutex7;
                            r4.unlock(obj);
                            throw th;
                        }
                    } else {
                        if (i7 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z2 = anonymousClass1.Z$0;
                        Mutex mutex8 = (Mutex) anonymousClass1.L$2;
                        String str7 = (String) anonymousClass1.L$1;
                        String str8 = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objInvoke2);
                        mutex3 = mutex8;
                        str3 = str7;
                        str4 = str8;
                        z = z2;
                    }
                    try {
                        terminalSession = new TerminalSession(str3, str4, z, (SandboxShell) objInvoke2, this.scope);
                        mutableStateFlow = this._sessions;
                        do {
                            value2 = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value2, MapsKt.plus(value2, TuplesKt.to(str3, terminalSession))));
                        mutex4 = mutex3;
                        obj2 = null;
                        mutex4.unlock(obj2);
                        return terminalSession;
                    } catch (Throwable th3) {
                        th = th3;
                        mutex = mutex3;
                        obj = null;
                        r4 = mutex;
                        r4.unlock(obj);
                        throw th;
                    }
                }
                terminalSession = this._sessions.getValue().get(wire);
                if (terminalSession != null) {
                    if (terminalSession.getPhase().getValue() == TerminalSession.Phase.Running) {
                        obj2 = null;
                        mutex4 = mutex;
                    } else {
                        closeWorkspace(workspaceKey2);
                    }
                    mutex4.unlock(obj2);
                    return terminalSession;
                }
                MutableStateFlow<Map<String, TerminalSession>> mutableStateFlow2 = this._sessions;
                do {
                    value = mutableStateFlow2.getValue();
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, TerminalSession> entry : value.entrySet()) {
                        if (entry.getValue().getPhase().getValue() == TerminalSession.Phase.Running) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                } while (!mutableStateFlow2.compareAndSet(value, linkedHashMap));
                if (this._sessions.getValue().size() >= 2) {
                    throw new SandboxError("terminal_limit", "Close another terminal first.", true);
                }
                Function1<Continuation<? super SandboxStatus>, Object> function1 = this.awaitReady;
                anonymousClass1.L$0 = workspaceKey2;
                anonymousClass1.L$1 = str2;
                anonymousClass1.L$2 = wire;
                anonymousClass1.L$3 = mutex;
                anonymousClass1.I$0 = i3;
                anonymousClass1.I$1 = i4;
                anonymousClass1.label = 2;
                objInvoke2 = function1.invoke(anonymousClass1);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                i5 = i3;
                str3 = wire;
                i6 = i4;
                workspaceKey3 = workspaceKey2;
                sandboxStatus = (SandboxStatus) objInvoke2;
                if (!(sandboxStatus instanceof SandboxStatus.Ready)) {
                    if (sandboxStatus instanceof SandboxStatus.Unsupported) {
                        throw new SandboxError("sandbox_unsupported", ((SandboxStatus.Unsupported) sandboxStatus).getReason(), false);
                    }
                    throw new SandboxError("sandbox_unavailable", "The Linux environment is not ready yet.", true);
                }
                Intrinsics.checkNotNull(sandboxStatus, "null cannot be cast to non-null type com.wangzan101.mika.core.cap.sandbox.SandboxStatus.Ready");
                network = ((SandboxStatus.Ready) sandboxStatus).getNetwork();
                if (!network) {
                    throw new SandboxError("sandbox_network_isolation_unavailable", "The sandbox cannot cut off the network on this device, so the terminal is refused while network access is off.", true);
                }
                Function4<WorkspaceKey, Integer, Integer, Continuation<? super SandboxShell>, Object> function5 = this.openShell;
                Integer numBoxInt3 = Boxing.boxInt(i5);
                Integer numBoxInt4 = Boxing.boxInt(i6);
                anonymousClass1.L$0 = str2;
                anonymousClass1.L$1 = str3;
                anonymousClass1.L$2 = mutex2;
                anonymousClass1.L$3 = null;
                anonymousClass1.Z$0 = network;
                anonymousClass1.label = 3;
                objInvoke = function5.invoke(workspaceKey3, numBoxInt3, numBoxInt4, anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex3 = mutex2;
                str4 = str2;
                z = network;
                objInvoke2 = objInvoke;
                terminalSession = new TerminalSession(str3, str4, z, (SandboxShell) objInvoke2, this.scope);
                mutableStateFlow = this._sessions;
                do {
                    value2 = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value2, MapsKt.plus(value2, TuplesKt.to(str3, terminalSession))));
                mutex4 = mutex3;
                obj2 = null;
                mutex4.unlock(obj2);
                return terminalSession;
            } catch (Throwable th4) {
                th = th4;
                obj = null;
                r4 = mutex;
                r4.unlock(obj);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            obj = null;
            r4 = i7;
        }
    }

    public final void close(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        closeWorkspace(this.resolveWorkspace.invoke(conversationId));
    }

    public final void closeWorkspace(WorkspaceKey key) {
        Map<String, TerminalSession> value;
        Map<String, TerminalSession> map;
        TerminalSession terminalSession;
        Intrinsics.checkNotNullParameter(key, "key");
        String wire = key.getWire();
        MutableStateFlow<Map<String, TerminalSession>> mutableStateFlow = this._sessions;
        do {
            value = mutableStateFlow.getValue();
            map = value;
            terminalSession = map.get(wire);
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.minus(map, wire)));
        TerminalSession terminalSession2 = terminalSession;
        if (terminalSession2 != null) {
            terminalSession2.close();
        }
    }

    public final void closeAll() {
        Map<String, TerminalSession> value;
        Collection<TerminalSession> collectionValues;
        CollectionsKt.emptyList();
        MutableStateFlow<Map<String, TerminalSession>> mutableStateFlow = this._sessions;
        do {
            value = mutableStateFlow.getValue();
            collectionValues = value.values();
        } while (!mutableStateFlow.compareAndSet(value, MapsKt.emptyMap()));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((TerminalSession) it.next()).close();
        }
    }
}
