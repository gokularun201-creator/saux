package com.wangzan101.mika.frontdesk;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.GateReason;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.frontdesk.DeskTaskPort;
import com.wangzan101.mika.core.frontdesk.DispatchOutcome;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AppDeskTaskPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001ABÂ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\t\u0012M\u0010\n\u001aI\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000b\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\t\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010!\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0016JK\u0010%\u001a\u00020\"2\u0006\u0010$\u001a\u00020\f23\u0010&\u001a/\b\u0001\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b((\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0)\u0012\u0006\u0012\u0004\u0018\u00010*0'H\u0096@¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0002J \u0010-\u001a\u00020\"2\u0006\u0010(\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0002J\u0010\u0010.\u001a\u00020\"2\u0006\u0010(\u001a\u00020\fH\u0002J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001002\u0006\u00102\u001a\u00020\fH\u0016J\u0012\u00103\u001a\u0004\u0018\u00010\f2\u0006\u00104\u001a\u00020\fH\u0016J\u0017\u00105\u001a\u0004\u0018\u00010\u00142\u0006\u00102\u001a\u00020\fH\u0016¢\u0006\u0002\u00106J\u0018\u00107\u001a\u0002082\u0006\u00102\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0018\u00109\u001a\u0002082\u0006\u00102\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010:\u001a\u0002082\u0006\u00102\u001a\u00020\fH\u0016J\u0012\u0010;\u001a\u0004\u0018\u00010\u00072\u0006\u00102\u001a\u00020\fH\u0002J\u0018\u0010<\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u001fH\u0002J\u0012\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010(\u001a\u00020\fH\u0002J\f\u0010@\u001a\u000208*\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000RU\u0010\n\u001aI\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001f0\u001ej\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001f` X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/wangzan101/mika/frontdesk/AppDeskTaskPort;", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPort;", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "runs", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/wangzan101/mika/frontdesk/DeskRun;", "current", "Lkotlin/Function0;", RootControl.KEY_START, "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "words", TerminalActivity.EXTRA_CONVERSATION, TaskService.EXTRA_BRIEF, "", "parallelLimit", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "notStarted", "interrupted", "startTimeoutMs", "", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;J)V", "followed", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/frontdesk/AppDeskTaskPort$Followed;", "Lkotlin/collections/HashMap;", "dispatch", "Lcom/wangzan101/mika/core/frontdesk/DispatchOutcome;", AppsAfterTask.KEY_NOTE, "parentConversation", "dispatchWithFiles", "prepare", "Lkotlin/Function2;", "child", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openChild", "startIn", "predict", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/core/agent/TaskState;", "taskId", "followedTaskOf", "runKey", "queuePosition", "(Ljava/lang/String;)Ljava/lang/Integer;", "steer", "", TaskService.EXTRA_ANSWER, "cancel", "live", "mirror", "entry", "ended", "Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", "queued", "Followed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppDeskTaskPort implements DeskTaskPort {
    public static final int $stable = 8;
    private final ConversationStore conversations;
    private final Function0<List<DeskRun>> current;
    private final HashMap<String, Followed> followed;
    private final Function0<String> interrupted;
    private final Function0<String> notStarted;
    private final Function0<Integer> parallelLimit;
    private final Flow<List<DeskRun>> runs;
    private final CoroutineScope scope;
    private final Function3<String, String, String, Unit> start;
    private final long startTimeoutMs;

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.AppDeskTaskPort$dispatchWithFiles$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppDeskTaskPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.frontdesk.AppDeskTaskPort", f = "AppDeskTaskPort.kt", i = {0}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "dispatchWithFiles", n = {"child"}, s = {"L$0"})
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
            return AppDeskTaskPort.this.dispatchWithFiles(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppDeskTaskPort(ConversationStore conversations, Flow<? extends List<? extends DeskRun>> runs, Function0<? extends List<? extends DeskRun>> current, Function3<? super String, ? super String, ? super String, Unit> start, Function0<Integer> parallelLimit, CoroutineScope scope, Function0<String> notStarted, Function0<String> interrupted, long j) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(runs, "runs");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(parallelLimit, "parallelLimit");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(notStarted, "notStarted");
        Intrinsics.checkNotNullParameter(interrupted, "interrupted");
        this.conversations = conversations;
        this.runs = runs;
        this.current = current;
        this.start = start;
        this.parallelLimit = parallelLimit;
        this.scope = scope;
        this.notStarted = notStarted;
        this.interrupted = interrupted;
        this.startTimeoutMs = j;
        this.followed = new HashMap<>();
    }

    public /* synthetic */ AppDeskTaskPort(ConversationStore conversationStore, Flow flow, Function0 function0, Function3 function3, Function0 function1, CoroutineScope coroutineScope, Function0 function2, Function0 function4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationStore, flow, function0, function3, function1, coroutineScope, function2, function4, (i & 256) != 0 ? 60000L : j);
    }

    /* JADX INFO: compiled from: AppDeskTaskPort.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/frontdesk/AppDeskTaskPort$Followed;", "", "state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/agent/TaskState;", "queuedAt", "", "adopted", "", "<init>", "(Lkotlinx/coroutines/flow/MutableStateFlow;Ljava/lang/Integer;Z)V", "getState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "getQueuedAt", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAdopted", "()Z", "seen", "getSeen", "setSeen", "(Z)V", "runKey", "", "getRunKey", "()Ljava/lang/String;", "setRunKey", "(Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Followed {
        private final boolean adopted;
        private final Integer queuedAt;
        private volatile String runKey;
        private volatile boolean seen;
        private final MutableStateFlow<TaskState> state;

        public Followed(MutableStateFlow<TaskState> state, Integer num, boolean z) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.queuedAt = num;
            this.adopted = z;
        }

        public /* synthetic */ Followed(MutableStateFlow mutableStateFlow, Integer num, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mutableStateFlow, num, (i & 4) != 0 ? false : z);
        }

        public final boolean getAdopted() {
            return this.adopted;
        }

        public final Integer getQueuedAt() {
            return this.queuedAt;
        }

        public final MutableStateFlow<TaskState> getState() {
            return this.state;
        }

        public final boolean getSeen() {
            return this.seen;
        }

        public final void setSeen(boolean z) {
            this.seen = z;
        }

        public final String getRunKey() {
            return this.runKey;
        }

        public final void setRunKey(String str) {
            this.runKey = str;
        }
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskTaskPort
    public DispatchOutcome dispatch(String words, String note, String parentConversation) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(parentConversation, "parentConversation");
        return startIn(openChild(parentConversation), words, note);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.frontdesk.DeskTaskPort
    public Object dispatchWithFiles(String str, Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super DispatchOutcome> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                str = openChild(str);
                anonymousClass1.L$0 = str;
                anonymousClass1.label = 1;
                objInvoke = function2.invoke(str, anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            String str2 = (String) objInvoke;
            String str3 = str2;
            if (str3 == null || StringsKt.isBlank(str3)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AppDeskTaskPort appDeskTaskPort = this;
                    this.conversations.delete(str);
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                return new DispatchOutcome.Failed("files_not_ready");
            }
            return startIn(str, str2, "");
        } catch (CancellationException e) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                this.conversations.delete(str);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            throw e;
        } catch (Exception e2) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                this.conversations.delete(str);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            String message = e2.getMessage();
            if (message == null && (message = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName()) == null) {
                message = "prepare_failed";
            }
            return new DispatchOutcome.Failed(message);
        }
    }

    private final String openChild(String parentConversation) {
        String strNewConversation = this.conversations.newConversation();
        this.conversations.setDeskParent(strNewConversation, parentConversation);
        return strNewConversation;
    }

    private final synchronized DispatchOutcome startIn(String child, String words, String note) {
        DispatchOutcome dispatchOutcomePredict;
        dispatchOutcomePredict = predict(child);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(TaskState.Idle.INSTANCE);
        String str = null;
        DispatchOutcome.Queued queued = dispatchOutcomePredict instanceof DispatchOutcome.Queued ? (DispatchOutcome.Queued) dispatchOutcomePredict : null;
        Followed followed = new Followed(MutableStateFlow, queued != null ? Integer.valueOf(queued.getPosition()) : null, false, 4, null);
        this.followed.put(child, followed);
        try {
            Function3<String, String, String, Unit> function3 = this.start;
            String strTakeWhole = AppDeskTaskPortKt.takeWhole(StringsKt.trim((CharSequence) note).toString(), 1000);
            if (!StringsKt.isBlank(strTakeWhole)) {
                str = strTakeWhole;
            }
            function3.invoke(words, child, str);
            mirror(child, followed);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.followed.remove(child);
            try {
                Result.Companion companion = Result.INSTANCE;
                this.conversations.delete(child);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            String message = e2.getMessage();
            if (message == null && (message = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName()) == null) {
                message = "start_failed";
            }
            return new DispatchOutcome.Failed(message);
        }
        return dispatchOutcomePredict;
    }

    private final DispatchOutcome predict(String child) {
        int i;
        int i2;
        int i3;
        List<DeskRun> listInvoke = this.current.invoke();
        Collection<Followed> collectionValues = this.followed.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            Followed followed = (Followed) obj;
            if (!followed.getAdopted() && !followed.getSeen() && !(followed.getState().getValue() instanceof TaskState.Terminal)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<DeskRun> list = listInvoke;
        boolean z = list instanceof Collection;
        int i4 = 0;
        if (z && list.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (DeskRun deskRun : list) {
                if (!queued(deskRun) && !(deskRun.getState().getValue() instanceof TaskState.Terminal) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        ArrayList arrayList3 = arrayList2;
        boolean z2 = arrayList3 instanceof Collection;
        if (z2 && arrayList3.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = arrayList3.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (((Followed) it.next()).getQueuedAt() == null && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i5 = i + i2;
        if (z && list.isEmpty()) {
            i3 = 0;
        } else {
            Iterator<T> it2 = list.iterator();
            i3 = 0;
            while (it2.hasNext()) {
                if (queued((DeskRun) it2.next()) && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (!z2 || !arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                if (((Followed) it3.next()).getQueuedAt() != null && (i4 = i4 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i5 < RangesKt.coerceAtLeast(this.parallelLimit.invoke().intValue(), 1) ? new DispatchOutcome.Started(child) : new DispatchOutcome.Queued(child, i3 + i4 + 1);
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskTaskPort
    public synchronized StateFlow<TaskState> state(String taskId) {
        Object next;
        TaskState.Terminal value;
        StateFlow<TaskState> state;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Followed followed = this.followed.get(taskId);
        if (followed != null) {
            return FlowKt.asStateFlow(followed.getState());
        }
        if (this.conversations.deskParent(taskId) == null) {
            return null;
        }
        Iterator<T> it = this.current.invoke().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DeskRun) next).getConversationId(), taskId));
        DeskRun deskRun = (DeskRun) next;
        if (deskRun == null || (state = deskRun.getState()) == null || (value = state.getValue()) == null) {
            TaskState.Terminal terminalEnded = ended(taskId);
            if (terminalEnded == null) {
                terminalEnded = new TaskState.Failed(this.interrupted.invoke(), FailKind.Interrupted, null, 4, null);
            }
            value = terminalEnded;
        }
        Followed followed2 = new Followed(StateFlowKt.MutableStateFlow(value), null, true);
        this.followed.put(taskId, followed2);
        if (!(value instanceof TaskState.Terminal)) {
            mirror(taskId, followed2);
        }
        return FlowKt.asStateFlow(followed2.getState());
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskTaskPort
    public synchronized String followedTaskOf(String runKey) {
        Object next;
        Map.Entry entry;
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        Set<Map.Entry<String, Followed>> setEntrySet = this.followed.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Followed) ((Map.Entry) next).getValue()).getRunKey(), runKey));
        entry = (Map.Entry) next;
        return entry != null ? (String) entry.getKey() : null;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskTaskPort
    public Integer queuePosition(String taskId) {
        Object next;
        Followed followed;
        Integer queuedAt;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        List<DeskRun> listInvoke = this.current.invoke();
        Iterator<T> it = listInvoke.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DeskRun) next).getConversationId(), taskId));
        DeskRun deskRun = (DeskRun) next;
        if (deskRun != null) {
            if (!queued(deskRun)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listInvoke) {
                if (queued((DeskRun) obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            int i = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((DeskRun) it2.next()).getConversationId(), taskId)) {
                    return Integer.valueOf(i + 1);
                }
                i++;
            }
            i = -1;
            return Integer.valueOf(i + 1);
        }
        synchronized (this) {
            followed = this.followed.get(taskId);
        }
        if (followed == null || (queuedAt = followed.getQueuedAt()) == null) {
            return null;
        }
        queuedAt.intValue();
        if (followed.getSeen() || (followed.getState().getValue() instanceof TaskState.Terminal)) {
            return null;
        }
        return queuedAt;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskTaskPort
    public boolean steer(String taskId, String words) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(words, "words");
        DeskRun deskRunLive = live(taskId);
        if (deskRunLive != null && (deskRunLive.getState().getValue() instanceof TaskState.Running)) {
            return deskRunLive.steer(words);
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskTaskPort
    public boolean answer(String taskId, String words) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(words, "words");
        DeskRun deskRunLive = live(taskId);
        if (deskRunLive == null || !(deskRunLive.getState().getValue() instanceof TaskState.WaitingInput)) {
            return false;
        }
        deskRunLive.answer(words);
        return true;
    }

    @Override // com.wangzan101.mika.core.frontdesk.DeskTaskPort
    public boolean cancel(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        DeskRun deskRunLive = live(taskId);
        if (deskRunLive == null || (deskRunLive.getState().getValue() instanceof TaskState.Terminal)) {
            return false;
        }
        deskRunLive.cancel();
        return true;
    }

    private final DeskRun live(String taskId) {
        Object next;
        Iterator<T> it = this.current.invoke().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((DeskRun) next).getConversationId(), taskId)) {
                return (DeskRun) next;
            }
        }
        next = null;
        return (DeskRun) next;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.AppDeskTaskPort$mirror$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppDeskTaskPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.frontdesk.AppDeskTaskPort$mirror$1", f = "AppDeskTaskPort.kt", i = {}, l = {185, 194}, m = "invokeSuspend", n = {}, s = {})
    static final class C15331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $child;
        final /* synthetic */ Followed $entry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15331(Followed followed, String str, Continuation<? super C15331> continuation) {
            super(2, continuation);
            this.$entry = followed;
            this.$child = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppDeskTaskPort.this.new C15331(this.$entry, this.$child, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(AppDeskTaskPort.this.startTimeoutMs, new AppDeskTaskPort$mirror$1$run$1(AppDeskTaskPort.this, this.$child, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            DeskRun deskRun = (DeskRun) obj;
            if (deskRun == null) {
                MutableStateFlow<TaskState> state = this.$entry.getState();
                TaskState taskStateEnded = AppDeskTaskPort.this.ended(this.$child);
                if (taskStateEnded == null) {
                    taskStateEnded = new TaskState.Failed((String) AppDeskTaskPort.this.notStarted.invoke(), FailKind.Environment, null, 4, null);
                }
                state.setValue(taskStateEnded);
                return Unit.INSTANCE;
            }
            this.$entry.setRunKey(deskRun.getKey());
            this.$entry.setSeen(true);
            Flow flowTransformWhile = FlowKt.transformWhile(deskRun.getState(), new C02081(null));
            final Followed followed = this.$entry;
            this.label = 2;
            if (flowTransformWhile.collect(new FlowCollector() { // from class: com.wangzan101.mika.frontdesk.AppDeskTaskPort.mirror.1.2
                public final Object emit(TaskState taskState, Continuation<? super Unit> continuation) {
                    followed.getState().setValue(taskState);
                    return Unit.INSTANCE;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((TaskState) obj2, (Continuation<? super Unit>) continuation);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.AppDeskTaskPort$mirror$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AppDeskTaskPort.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wangzan101/mika/core/agent/TaskState;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.frontdesk.AppDeskTaskPort$mirror$1$1", f = "AppDeskTaskPort.kt", i = {0}, l = {194}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
        static final class C02081 extends SuspendLambda implements Function3<FlowCollector<? super TaskState>, TaskState, Continuation<? super Boolean>, Object> {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            C02081(Continuation<? super C02081> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super TaskState> flowCollector, TaskState taskState, Continuation<? super Boolean> continuation) {
                C02081 c02081 = new C02081(continuation);
                c02081.L$0 = flowCollector;
                c02081.L$1 = taskState;
                return c02081.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                TaskState taskState;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowCollector flowCollector = (FlowCollector) this.L$0;
                    TaskState taskState2 = (TaskState) this.L$1;
                    this.L$0 = taskState2;
                    this.label = 1;
                    if (flowCollector.emit(taskState2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    taskState = taskState2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    taskState = (TaskState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(!(taskState instanceof TaskState.Terminal));
            }
        }
    }

    private final void mirror(String child, Followed entry) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15331(entry, child, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TaskState.Terminal ended(String child) {
        Turn turnPrevious;
        List<Turn> listTurns = this.conversations.turns(child);
        ListIterator<Turn> listIterator = listTurns.listIterator(listTurns.size());
        do {
            if (!listIterator.hasPrevious()) {
                turnPrevious = null;
                break;
            }
            turnPrevious = listIterator.previous();
        } while (StringsKt.isBlank(turnPrevious.getUserText()));
        Turn turn = turnPrevious;
        if (turn == null) {
            return null;
        }
        String status = turn.getStatus();
        int iHashCode = status.hashCode();
        if (iHashCode != -468155295) {
            if (iHashCode != 476588369) {
                if (iHashCode == 945734241 && status.equals("succeeded")) {
                    return new TaskState.Succeeded(turn.getOutcome(), false, null, null, null, false, 62, null);
                }
            } else if (status.equals(RemoteStatus.CANCELLED)) {
                return TaskState.Cancelled.INSTANCE;
            }
        } else if (status.equals("unverified")) {
            return new TaskState.Succeeded(turn.getOutcome(), false, turn.getNote(), null, null, false, 56, null);
        }
        return new TaskState.Failed(turn.getOutcome(), FailKind.Environment, null, 4, null);
    }

    private final boolean queued(DeskRun deskRun) {
        GateReason reason;
        TaskState value = deskRun.getState().getValue();
        TaskState.Held held = value instanceof TaskState.Held ? (TaskState.Held) value : null;
        return (held == null || (reason = held.getReason()) == null || !reason.getQueued()) ? false : true;
    }
}
