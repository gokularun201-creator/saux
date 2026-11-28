package com.wangzan101.mika.core.agent;

import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.WebDownloads;
import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.action.Refusals;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.general.RequestConfirmation;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.run.Attendance;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.DeliveryState;
import com.wangzan101.mika.core.run.Interaction;
import com.wangzan101.mika.core.run.LocalInteraction;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.gate.ConfirmationGate;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.safety.gate.DeclareResult;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.core.tool.HandBack;
import com.wangzan101.mika.core.tool.HandBackOutcome;
import com.wangzan101.mika.core.tool.Outcome;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.theme.MikaMotion;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: UserExchange.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 [2\u00020\u0001:\u0001[Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f0\r\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u0013\u0010\u0014J \u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00192\b\b\u0002\u00102\u001a\u00020\u001bJ\u0018\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0017H\u0002J\u0016\u00107\u001a\u0002082\u0006\u00103\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u00109J\u0010\u0010:\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u001dH\u0002J\u0012\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0017H\u0002J\u001a\u0010>\u001a\u00020<2\u0006\u0010?\u001a\u00020#2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0017J\u001a\u0010A\u001a\u00020<2\u0006\u00106\u001a\u00020\u00172\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0017J\u000e\u0010B\u001a\u00020<2\u0006\u0010@\u001a\u00020\u0017J\u001a\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020&2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0017J\u0006\u0010E\u001a\u00020\u000fJ(\u0010F\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u00020\u00172\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010IH\u0086@¢\u0006\u0002\u0010JJ\u001e\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010PJ \u0010Q\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020R2\u0006\u0010O\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010SJ&\u0010T\u001a\u00020L2\u0006\u0010M\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010O\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010XJ\u0010\u0010Y\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R8\u0010'\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(X\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006\\"}, d2 = {"Lcom/wangzan101/mika/core/agent/UserExchange;", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "confirmations", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;", "confirmTimeoutMs", "", "inputTimeoutMs", "utterances", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "setState", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/agent/TaskState;", "", "emit", "Lcom/wangzan101/mika/core/run/record/RunEvent;", MainScreenWatch.KEY_NOW, "<init>", "(Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;Ljava/lang/Long;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Ljava/lang/Long;", "threadId", "", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "interaction", "Lcom/wangzan101/mika/core/run/Interaction;", "value", "Lcom/wangzan101/mika/core/run/Delivery$Ask;", "activeAsk", "getActiveAsk", "()Lcom/wangzan101/mika/core/run/Delivery$Ask;", "takeoverReply", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/wangzan101/mika/core/tool/HandBack;", "inputReply", "confirmationReply", "Lcom/wangzan101/mika/core/action/ConfirmChoice;", "answerText", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "getAnswerText", "()Lkotlin/jvm/functions/Function2;", "setAnswerText", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "begin", "thread", "run", "channel", "ask", "kind", "Lcom/wangzan101/mika/core/run/Delivery$Ask$Kind;", "text", "announce", "Lcom/wangzan101/mika/core/run/DeliveryState;", "(Lcom/wangzan101/mika/core/run/Delivery$Ask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolve", "matches", "", "id", "resumeAfterTakeover", "result", "askId", "answerInput", "cancelInput", "answerConfirmation", "choice", "clear", "awaitAnswer", PageDialog.PROMPT, "options", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "input", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "o", "Lcom/wangzan101/mika/core/tool/Outcome$Input;", "running", "(Lcom/wangzan101/mika/core/tool/Outcome$Input;Lcom/wangzan101/mika/core/agent/TaskState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "takeover", "Lcom/wangzan101/mika/core/tool/Outcome$Takeover;", "(Lcom/wangzan101/mika/core/tool/Outcome$Takeover;Lcom/wangzan101/mika/core/agent/TaskState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PageDialog.CONFIRM, "Lcom/wangzan101/mika/core/tool/Outcome$Confirm;", "step", "", "(Lcom/wangzan101/mika/core/tool/Outcome$Confirm;ILcom/wangzan101/mika/core/agent/TaskState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detail", "s", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserExchange {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private volatile Delivery.Ask activeAsk;
    private Function2<? super String, ? super Continuation<? super String>, ? extends Object> answerText;
    private final Long confirmTimeoutMs;
    private volatile CompletableDeferred<ConfirmChoice> confirmationReply;
    private final ConfirmationGate confirmations;
    private final Function1<RunEvent, Unit> emit;
    private volatile CompletableDeferred<String> inputReply;
    private final long inputTimeoutMs;
    private Interaction interaction;
    private final Function0<Long> now;
    private RunProvenance provenance;
    private final Function1<TaskState, Unit> setState;
    private volatile CompletableDeferred<HandBack> takeoverReply;
    private String threadId;
    private final ToolDispatcher tools;
    private final Function0<UserUtterances> utterances;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserExchange$awaitAnswer$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserExchange", f = "UserExchange.kt", i = {0, 0, 0, 1, 1}, l = {115, 116, 120}, m = "awaitAnswer", n = {PageDialog.PROMPT, "pending", "ask", PageDialog.PROMPT, "ask"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserExchange.this.awaitAnswer(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserExchange$confirm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserExchange", f = "UserExchange.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {MikaMotion.PAGE_MS, 221, 221}, m = PageDialog.CONFIRM, n = {"running", "g", "r", "pending", "ask", "timeout", "step", "running", "g", "r", "ask", "step", "running", "g", "r", "ask", "step"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class C12521 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C12521(Continuation<? super C12521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserExchange.this.confirm(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserExchange$input$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserExchange", f = "UserExchange.kt", i = {0, 0}, l = {124}, m = "input", n = {"o", "running"}, s = {"L$0", "L$1"})
    static final class C12531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12531(Continuation<? super C12531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserExchange.this.input(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserExchange$takeover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserExchange", f = "UserExchange.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {144, 145}, m = "takeover", n = {"o", "running", "pending", "ask", "since", "o", "running", "ask", "since"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class C12541 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12541(Continuation<? super C12541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserExchange.this.takeover(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserExchange(ToolDispatcher tools, ConfirmationGate confirmationGate, Long l, long j, Function0<UserUtterances> utterances, Function1<? super TaskState, Unit> setState, Function1<? super RunEvent, Unit> emit, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        Intrinsics.checkNotNullParameter(setState, "setState");
        Intrinsics.checkNotNullParameter(emit, "emit");
        Intrinsics.checkNotNullParameter(now, "now");
        this.tools = tools;
        this.confirmations = confirmationGate;
        this.confirmTimeoutMs = l;
        this.inputTimeoutMs = j;
        this.utterances = utterances;
        this.setState = setState;
        this.emit = emit;
        this.now = now;
        this.threadId = "local";
        this.provenance = new RunProvenance(null, null, 3, null);
        this.interaction = LocalInteraction.INSTANCE;
        this.answerText = new UserExchange$answerText$1(null);
    }

    public final Delivery.Ask getActiveAsk() {
        return this.activeAsk;
    }

    public final Function2<String, Continuation<? super String>, Object> getAnswerText() {
        return this.answerText;
    }

    public final void setAnswerText(Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.answerText = function2;
    }

    public static /* synthetic */ void begin$default(UserExchange userExchange, String str, RunProvenance runProvenance, Interaction interaction, int i, Object obj) {
        if ((i & 4) != 0) {
            interaction = LocalInteraction.INSTANCE;
        }
        userExchange.begin(str, runProvenance, interaction);
    }

    public final void begin(String thread, RunProvenance run, Interaction channel) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.threadId = thread;
        this.provenance = run;
        this.interaction = channel;
        this.activeAsk = null;
    }

    private final Delivery.Ask ask(Delivery.Ask.Kind kind, String text) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = this.threadId;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new Delivery.Ask(string, str, string2, kind, text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object announce(Delivery.Ask ask, Continuation<? super DeliveryState> continuation) {
        this.activeAsk = ask;
        return this.interaction.publish(ask, continuation);
    }

    private final void resolve(Delivery.Ask ask) {
        Delivery.Ask ask2 = this.activeAsk;
        if (Intrinsics.areEqual(ask2 != null ? ask2.getAskId() : null, ask.getAskId())) {
            this.activeAsk = null;
        }
        this.interaction.resolved(ask.getAskId());
    }

    private final boolean matches(String id) {
        if (id != null) {
            Delivery.Ask ask = this.activeAsk;
            if (!Intrinsics.areEqual(ask != null ? ask.getAskId() : null, id)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean resumeAfterTakeover$default(UserExchange userExchange, HandBack handBack, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return userExchange.resumeAfterTakeover(handBack, str);
    }

    public final boolean resumeAfterTakeover(HandBack result, String askId) {
        CompletableDeferred<HandBack> completableDeferred;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!matches(askId) || (completableDeferred = this.takeoverReply) == null) {
            return false;
        }
        return completableDeferred.complete(result);
    }

    public static /* synthetic */ boolean answerInput$default(UserExchange userExchange, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return userExchange.answerInput(str, str2);
    }

    public final boolean answerInput(String text, String askId) {
        CompletableDeferred<String> completableDeferred;
        Intrinsics.checkNotNullParameter(text, "text");
        if (!matches(askId) || (completableDeferred = this.inputReply) == null) {
            return false;
        }
        return completableDeferred.complete(text);
    }

    public final boolean cancelInput(String askId) {
        CompletableDeferred<String> completableDeferred;
        Intrinsics.checkNotNullParameter(askId, "askId");
        Delivery.Ask ask = this.activeAsk;
        if (!Intrinsics.areEqual(ask != null ? ask.getAskId() : null, askId) || ask.getKind() != Delivery.Ask.Kind.Input || (completableDeferred = this.inputReply) == null) {
            return false;
        }
        Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
        return true;
    }

    public static /* synthetic */ boolean answerConfirmation$default(UserExchange userExchange, ConfirmChoice confirmChoice, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return userExchange.answerConfirmation(confirmChoice, str);
    }

    public final boolean answerConfirmation(ConfirmChoice choice, String askId) {
        CompletableDeferred<ConfirmChoice> completableDeferred;
        Intrinsics.checkNotNullParameter(choice, "choice");
        if (!matches(askId) || (completableDeferred = this.confirmationReply) == null) {
            return false;
        }
        return completableDeferred.complete(choice);
    }

    public final void clear() {
        this.takeoverReply = null;
        this.inputReply = null;
        this.confirmationReply = null;
        this.activeAsk = null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x0120  */
    /* JADX WARN: Code duplicated, block: B:47:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    public final Object awaitAnswer(String str, List<String> list, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        CompletableDeferred<String> completableDeferredCompletableDeferred$default;
        Object objAnnounce;
        Delivery.Ask ask;
        String str2;
        Delivery.Ask ask2;
        UserUtterances userUtterancesInvoke;
        String str3 = str;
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
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Delivery.Ask ask3 = anonymousClass1.label;
        try {
            if (ask3 != 0) {
                if (ask3 == 1) {
                    Delivery.Ask ask4 = (Delivery.Ask) anonymousClass1.L$2;
                    CompletableDeferred<String> completableDeferred = (CompletableDeferred) anonymousClass1.L$1;
                    String str4 = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    completableDeferredCompletableDeferred$default = completableDeferred;
                    str3 = str4;
                    objAnnounce = objWithTimeoutOrNull;
                    ask = ask4;
                } else if (ask3 == 2) {
                    Delivery.Ask ask5 = (Delivery.Ask) anonymousClass1.L$1;
                    str3 = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    ask3 = ask5;
                    str2 = (String) objWithTimeoutOrNull;
                    ask2 = ask3;
                    this.inputReply = null;
                    resolve(ask2);
                    if (str2 == null) {
                        this.emit.invoke(new RunEvent.State(this.now.invoke().longValue(), "no_answer", detail(str3)));
                    } else {
                        userUtterancesInvoke = this.utterances.invoke();
                        if (userUtterancesInvoke != null) {
                            userUtterancesInvoke.add(UserWords.INSTANCE.said(UserScreenMessage.INSTANCE.parse(str2).getWords(), this.tools));
                        }
                    }
                    if (str2 != null) {
                        return null;
                    }
                    Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2 = this.answerText;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 3;
                    objWithTimeoutOrNull = function2.invoke(str2, anonymousClass1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (ask3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                }
                return (String) objWithTimeoutOrNull;
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            if (this.provenance.getAttendance() == Attendance.Unattended) {
                return null;
            }
            completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            this.inputReply = completableDeferredCompletableDeferred$default;
            Delivery.Ask ask6 = ask(Delivery.Ask.Kind.Input, str3);
            this.activeAsk = ask6;
            this.setState.invoke(new TaskState.WaitingInput(str3, list));
            this.emit.invoke(new RunEvent.State(this.now.invoke().longValue(), "waiting_input", detail(str)));
            anonymousClass1.L$0 = str3;
            anonymousClass1.L$1 = completableDeferredCompletableDeferred$default;
            anonymousClass1.L$2 = ask6;
            anonymousClass1.label = 1;
            objAnnounce = announce(ask6, anonymousClass1);
            ask = ask6;
            if (objAnnounce == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (objAnnounce == DeliveryState.Failed) {
                str2 = null;
                ask2 = ask;
            } else {
                long j = this.inputTimeoutMs;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(completableDeferredCompletableDeferred$default, null);
                anonymousClass1.L$0 = str3;
                anonymousClass1.L$1 = ask;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass2, anonymousClass1);
                ask3 = ask;
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objWithTimeoutOrNull;
                ask2 = ask3;
            }
            this.inputReply = null;
            resolve(ask2);
            if (str2 == null) {
                this.emit.invoke(new RunEvent.State(this.now.invoke().longValue(), "no_answer", detail(str3)));
            } else {
                userUtterancesInvoke = this.utterances.invoke();
                if (userUtterancesInvoke != null) {
                    userUtterancesInvoke.add(UserWords.INSTANCE.said(UserScreenMessage.INSTANCE.parse(str2).getWords(), this.tools));
                }
            }
            if (str2 != null) {
                return null;
            }
            Function2<? super String, ? super Continuation<? super String>, ? extends Object> function3 = this.answerText;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 3;
            objWithTimeoutOrNull = function3.invoke(str2, anonymousClass1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (String) objWithTimeoutOrNull;
        } catch (Throwable th) {
            this.inputReply = null;
            resolve(ask3);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.UserExchange$awaitAnswer$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.UserExchange$awaitAnswer$2", f = "UserExchange.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ CompletableDeferred<String> $pending;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CompletableDeferred<String> completableDeferred, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$pending = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$pending, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$pending.await(this);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object input(Outcome.Input input, TaskState taskState, Continuation<? super ToolExecution> continuation) {
        C12531 c12531;
        Outcome.Input input2;
        TaskState taskState2;
        if (continuation instanceof C12531) {
            c12531 = (C12531) continuation;
            if ((c12531.label & Integer.MIN_VALUE) != 0) {
                c12531.label -= Integer.MIN_VALUE;
            } else {
                c12531 = new C12531(continuation);
            }
        } else {
            c12531 = new C12531(continuation);
        }
        Object objAwaitAnswer = c12531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12531.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitAnswer);
            String prompt = input.getPrompt();
            List<String> options = input.getOptions();
            c12531.L$0 = input;
            c12531.L$1 = taskState;
            c12531.label = 1;
            objAwaitAnswer = awaitAnswer(prompt, options, c12531);
            if (objAwaitAnswer == coroutine_suspended) {
                return coroutine_suspended;
            }
            input2 = input;
            taskState2 = taskState;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            taskState2 = (TaskState) c12531.L$1;
            input2 = (Outcome.Input) c12531.L$0;
            ResultKt.throwOnFailure(objAwaitAnswer);
        }
        String str = (String) objAwaitAnswer;
        if (str != null) {
            this.tools.noteUserAnswer(input2.getPrompt(), str);
        }
        this.setState.invoke(taskState2);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (str != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_ANSWER, str);
        } else {
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", "no_answer");
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", INSTANCE.getINPUT_TIMEOUT_MESSAGE());
            JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(jsonObjectBuilder, "counts_as_failure", Boxing.boxBoolean(false));
        }
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0123 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:0x0151  */
    /* JADX WARN: Code duplicated, block: B:59:0x0174  */
    /* JADX WARN: Code duplicated, block: B:60:0x0179  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x020d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0218  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x022c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0245  */
    /* JADX WARN: Code duplicated, block: B:86:0x024e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0251  */
    /* JADX WARN: Code duplicated, block: B:89:0x0257  */
    /* JADX WARN: Code duplicated, block: B:91:0x0267  */
    /* JADX WARN: Code duplicated, block: B:92:0x026a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.wangzan101.mika.core.agent.UserExchange] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.wangzan101.mika.core.run.Delivery$Ask, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.wangzan101.mika.core.run.Delivery$Ask] */
    /* JADX WARN: Type inference failed for: r5v23, types: [com.wangzan101.mika.core.run.Delivery$Ask] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.wangzan101.mika.core.run.Delivery$Ask] */
    public final Object takeover(Outcome.Takeover takeover, TaskState taskState, Continuation<? super ToolExecution> continuation) throws Throwable {
        C12541 c12541;
        ?? r5;
        CompletableDeferred<HandBack> completableDeferredCompletableDeferred$default;
        long jLongValue;
        TaskState taskState2;
        Outcome.Takeover takeover2;
        long j;
        TaskState taskState3;
        Outcome.Takeover takeover3;
        HandBack handBack;
        String note;
        String strName;
        Long durationMs;
        long jLongValue2;
        JsonObjectBuilder jsonObjectBuilder;
        String str;
        Long durationMs2;
        long jLongValue3;
        Integer inputCount;
        String stoppedAt;
        String url;
        Companion companion;
        String note2;
        String str2;
        UserUtterances userUtterancesInvoke;
        if (continuation instanceof C12541) {
            c12541 = (C12541) continuation;
            if ((c12541.label & Integer.MIN_VALUE) != 0) {
                c12541.label -= Integer.MIN_VALUE;
            } else {
                c12541 = new C12541(continuation);
            }
        } else {
            c12541 = new C12541(continuation);
        }
        Object objAwait = c12541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = c12541.label;
        try {
            if (r4 == 0) {
                ResultKt.throwOnFailure(objAwait);
                if (this.provenance.getAttendance() == Attendance.Unattended || this.provenance.getOrigin() == RunOrigin.Child) {
                    return null;
                }
                completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                this.takeoverReply = completableDeferredCompletableDeferred$default;
                Delivery.Ask ask = ask(Delivery.Ask.Kind.Takeover, takeover.getMessage());
                this.activeAsk = ask;
                this.setState.invoke(new TaskState.WaitingTakeover(takeover.getReason(), takeover.getMessage(), takeover.getItem(), takeover.getAmount(), takeover.getAddress()));
                this.emit.invoke(new RunEvent.State(this.now.invoke().longValue(), "waiting_takeover", detail(takeover.getMessage())));
                jLongValue = this.now.invoke().longValue();
                c12541.L$0 = takeover;
                taskState2 = taskState;
                c12541.L$1 = taskState2;
                c12541.L$2 = completableDeferredCompletableDeferred$default;
                c12541.L$3 = ask;
                c12541.J$0 = jLongValue;
                c12541.label = 1;
                Object objAnnounce = announce(ask, c12541);
                if (objAnnounce == coroutine_suspended) {
                    return coroutine_suspended;
                }
                takeover2 = takeover;
                objAwait = objAnnounce;
                r4 = ask;
            } else if (r4 == 1) {
                jLongValue = c12541.J$0;
                Delivery.Ask ask2 = (Delivery.Ask) c12541.L$3;
                completableDeferredCompletableDeferred$default = (CompletableDeferred) c12541.L$2;
                taskState2 = (TaskState) c12541.L$1;
                takeover2 = (Outcome.Takeover) c12541.L$0;
                ResultKt.throwOnFailure(objAwait);
                r4 = ask2;
            } else {
                if (r4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = c12541.J$0;
                r5 = (Delivery.Ask) c12541.L$2;
                taskState3 = (TaskState) c12541.L$1;
                takeover3 = (Outcome.Takeover) c12541.L$0;
                try {
                    ResultKt.throwOnFailure(objAwait);
                    r5 = r5;
                    handBack = (HandBack) objAwait;
                    this.takeoverReply = null;
                    resolve(r5);
                    if (handBack == null) {
                        return null;
                    }
                    note = handBack.getNote();
                    if (note != null && (userUtterancesInvoke = this.utterances.invoke()) != null) {
                        userUtterancesInvoke.add(note);
                    }
                    this.tools.noteTakeover(takeover3.getReason(), handBack);
                    if (handBack.getUserFinished() || handBack.getOutcome() != HandBackOutcome.complete) {
                        strName = handBack.getOutcome().name();
                    } else {
                        strName = "user_finished";
                    }
                    String str3 = strName;
                    Function1<RunEvent, Unit> function1 = this.emit;
                    long jLongValue4 = this.now.invoke().longValue();
                    String reason = takeover3.getReason();
                    durationMs = handBack.getDurationMs();
                    if (durationMs != null) {
                        jLongValue2 = durationMs.longValue();
                    } else {
                        jLongValue2 = this.now.invoke().longValue() - j;
                    }
                    function1.invoke(new RunEvent.Takeover(jLongValue4, reason, str3, Boxing.boxLong(jLongValue2), handBack.getInputCount()));
                    if (handBack.getOutcome() == HandBackOutcome.aborted) {
                        return null;
                    }
                    this.setState.invoke(taskState3);
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "outcome", handBack.getOutcome().name());
                    if (handBack.getOutcome() == HandBackOutcome.complete) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(true));
                        durationMs2 = handBack.getDurationMs();
                        if (durationMs2 != null) {
                            jLongValue3 = durationMs2.longValue();
                        } else {
                            jLongValue3 = this.now.invoke().longValue() - j;
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, "durationMs", Boxing.boxLong(jLongValue3));
                        inputCount = handBack.getInputCount();
                        if (inputCount != null) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "inputCount", Boxing.boxInt(inputCount.intValue()));
                        }
                        stoppedAt = handBack.getStoppedAt();
                        if (stoppedAt != null) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedAt", stoppedAt);
                        }
                        url = handBack.getUrl();
                        if (url != null) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, url);
                        }
                        companion = INSTANCE;
                        JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, companion.getHANDBACK_NOTE());
                        if (handBack.getUserFinished()) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "userFinished", Boxing.boxBoolean(true));
                            JsonElementBuildersKt.put(jsonObjectBuilder, "instruction", companion.getUSER_FINISHED_PROMPT());
                        }
                        note2 = handBack.getNote();
                        if (note2 != null) {
                            str2 = StringsKt.isBlank(note2) ? null : note2;
                            if (str2 != null) {
                                JsonElementBuildersKt.put(jsonObjectBuilder, "userNote", str2);
                            }
                        }
                    } else {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                        if (handBack.getOutcome() == HandBackOutcome.skipped) {
                            str = "takeover_skipped";
                        } else {
                            str = "takeover_timeout";
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, str);
                        JsonElementBuildersKt.put(jsonObjectBuilder, "counts_as_failure", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, INSTANCE.getNO_HANDBACK_NOTE());
                    }
                    return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                } catch (Throwable th) {
                    th = th;
                }
            }
            if (objAwait != DeliveryState.Failed) {
                c12541.L$0 = takeover2;
                c12541.L$1 = taskState2;
                c12541.L$2 = r4;
                c12541.L$3 = null;
                c12541.J$0 = jLongValue;
                c12541.label = 2;
                objAwait = completableDeferredCompletableDeferred$default.await(c12541);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r5 = r4;
                j = jLongValue;
                taskState3 = taskState2;
                takeover3 = takeover2;
                handBack = (HandBack) objAwait;
                this.takeoverReply = null;
                resolve(r5);
                if (handBack == null) {
                    return null;
                }
                note = handBack.getNote();
                if (note != null) {
                    userUtterancesInvoke.add(note);
                }
                this.tools.noteTakeover(takeover3.getReason(), handBack);
                if (handBack.getUserFinished()) {
                    strName = handBack.getOutcome().name();
                } else {
                    strName = handBack.getOutcome().name();
                }
                String str4 = strName;
                Function1<RunEvent, Unit> function2 = this.emit;
                long jLongValue5 = this.now.invoke().longValue();
                String reason2 = takeover3.getReason();
                durationMs = handBack.getDurationMs();
                if (durationMs != null) {
                    jLongValue2 = durationMs.longValue();
                } else {
                    jLongValue2 = this.now.invoke().longValue() - j;
                }
                function2.invoke(new RunEvent.Takeover(jLongValue5, reason2, str4, Boxing.boxLong(jLongValue2), handBack.getInputCount()));
                if (handBack.getOutcome() == HandBackOutcome.aborted) {
                    return null;
                }
                this.setState.invoke(taskState3);
                jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "outcome", handBack.getOutcome().name());
                if (handBack.getOutcome() == HandBackOutcome.complete) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(true));
                    durationMs2 = handBack.getDurationMs();
                    if (durationMs2 != null) {
                        jLongValue3 = durationMs2.longValue();
                    } else {
                        jLongValue3 = this.now.invoke().longValue() - j;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, "durationMs", Boxing.boxLong(jLongValue3));
                    inputCount = handBack.getInputCount();
                    if (inputCount != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "inputCount", Boxing.boxInt(inputCount.intValue()));
                    }
                    stoppedAt = handBack.getStoppedAt();
                    if (stoppedAt != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedAt", stoppedAt);
                    }
                    url = handBack.getUrl();
                    if (url != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, url);
                    }
                    companion = INSTANCE;
                    JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, companion.getHANDBACK_NOTE());
                    if (handBack.getUserFinished()) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "userFinished", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "instruction", companion.getUSER_FINISHED_PROMPT());
                    }
                    note2 = handBack.getNote();
                    if (note2 != null) {
                        if (StringsKt.isBlank(note2)) {
                        }
                        if (str2 != null) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, "userNote", str2);
                        }
                    }
                } else {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                    if (handBack.getOutcome() == HandBackOutcome.skipped) {
                        str = "takeover_skipped";
                    } else {
                        str = "takeover_timeout";
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, str);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "counts_as_failure", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, INSTANCE.getNO_HANDBACK_NOTE());
                }
                return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            this.takeoverReply = null;
            resolve(r4);
            return null;
        } catch (Throwable th2) {
            th = th2;
            r5 = r4;
        }
        this.takeoverReply = null;
        resolve(r5);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0308  */
    /* JADX WARN: Code duplicated, block: B:103:0x0348  */
    /* JADX WARN: Code duplicated, block: B:74:0x027a  */
    /* JADX WARN: Code duplicated, block: B:75:0x027e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0280 A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:24:0x008b, B:72:0x0276, B:76:0x0280, B:83:0x02a1), top: B:113:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0298 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0299  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:85:0x02c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:91:0x02db  */
    /* JADX WARN: Code duplicated, block: B:92:0x02de  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:96:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:98:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    public final Object confirm(Outcome.Confirm confirm, int i, TaskState taskState, Continuation<? super ToolExecution> continuation) throws Throwable {
        C12521 c12521;
        CompletableDeferred<ConfirmChoice> completableDeferredCompletableDeferred$default;
        Long lBoxLong;
        TaskState taskState2;
        Delivery.Ask ask;
        Long l;
        ConfirmationRequest confirmationRequest;
        ConfirmationGate confirmationGate;
        ConfirmationGate confirmationGate2;
        Object objWithTimeoutOrNull;
        ConfirmationRequest confirmationRequest2;
        Delivery.Ask ask2;
        ConfirmationGate confirmationGate3;
        TaskState taskState3;
        CompletableDeferred<ConfirmChoice> completableDeferred;
        ConfirmChoice confirmChoice;
        ConfirmChoice confirmChoice2;
        ConfirmChoice confirmChoice3;
        String str;
        int i2 = i;
        if (continuation instanceof C12521) {
            c12521 = (C12521) continuation;
            if ((c12521.label & Integer.MIN_VALUE) != 0) {
                c12521.label -= Integer.MIN_VALUE;
            } else {
                c12521 = new C12521(continuation);
            }
        } else {
            c12521 = new C12521(continuation);
        }
        Object objAwait = c12521.result;
        Delivery.Ask coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c12521.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objAwait);
                ConfirmationGate confirmationGate4 = this.confirmations;
                if (confirmationGate4 != null) {
                    ConfirmationRequest request = confirm.getRequest();
                    DeclareResult declareResultDeclare = confirmationGate4.declare(request, confirm.getForegroundApp());
                    if (Intrinsics.areEqual(declareResultDeclare, DeclareResult.Mismatch.INSTANCE)) {
                        this.emit.invoke(confirm$event(this, request, "mismatch"));
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "error", "confirmation_mismatch");
                        Feedback feedback = Feedback.INSTANCE;
                        Pair<String, ? extends Object>[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to(KnowledgeIndex.APP, request.getApp());
                        String foregroundApp = confirm.getForegroundApp();
                        if (foregroundApp == null) {
                            foregroundApp = EnvironmentCompat.MEDIA_UNKNOWN;
                        }
                        pairArr[1] = TuplesKt.to("foreground", foregroundApp);
                        JsonElementBuildersKt.put(jsonObjectBuilder, "message", feedback.format("confirm_app_mismatch", pairArr));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    if (Intrinsics.areEqual(declareResultDeclare, DeclareResult.Declined.INSTANCE)) {
                        this.emit.invoke(confirm$event(this, request, "declined_before"));
                        return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                    }
                    if (Intrinsics.areEqual(declareResultDeclare, DeclareResult.Unsupported.INSTANCE)) {
                        return confirm$error("payment_requires_takeover", Refusals.PAYMENT_TAKEOVER, true);
                    }
                    if (!Intrinsics.areEqual(declareResultDeclare, DeclareResult.Pending.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (this.provenance.getAttendance() == Attendance.Unattended || this.provenance.getOrigin() == RunOrigin.Child) {
                        confirmationGate4.decide(ConfirmChoice.Deny, i2);
                        this.emit.invoke(confirm$event(this, request, "declined_unattended"));
                        return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                    }
                    if (this.provenance.getOrigin() != RunOrigin.Ui) {
                        confirmationGate4.decide(ConfirmChoice.Deny, i2);
                        this.emit.invoke(confirm$event(this, request, "declined_remote"));
                        return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                    }
                    completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    this.confirmationReply = completableDeferredCompletableDeferred$default;
                    Delivery.Ask ask3 = ask(Delivery.Ask.Kind.Confirm, request.getAction().name() + ": " + request.getTarget() + StringUtils.SPACE + request.getContent());
                    this.activeAsk = ask3;
                    this.setState.invoke(new TaskState.WaitingConfirmation(request));
                    this.emit.invoke(confirm$event(this, request, null));
                    if (this.provenance.getAttendance() == Attendance.Reachable) {
                        Long l2 = this.confirmTimeoutMs;
                        lBoxLong = Boxing.boxLong(l2 != null ? l2.longValue() : 900000L);
                    } else {
                        lBoxLong = this.confirmTimeoutMs;
                    }
                    taskState2 = taskState;
                    try {
                        c12521.L$0 = taskState2;
                        c12521.L$1 = confirmationGate4;
                        c12521.L$2 = request;
                        c12521.L$3 = completableDeferredCompletableDeferred$default;
                        c12521.L$4 = ask3;
                        c12521.L$5 = lBoxLong;
                        c12521.I$0 = i2;
                        c12521.label = 1;
                        Object objAnnounce = announce(ask3, c12521);
                        if (objAnnounce == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ask = ask3;
                        l = lBoxLong;
                        confirmationRequest = request;
                        confirmationGate = confirmationGate4;
                        objAwait = objAnnounce;
                        if (objAwait == DeliveryState.Failed) {
                            completableDeferred = null;
                            confirmChoice = null;
                        } else if (l == null) {
                            c12521.L$0 = taskState2;
                            c12521.L$1 = confirmationGate;
                            c12521.L$2 = confirmationRequest;
                            c12521.L$3 = ask;
                            c12521.L$4 = null;
                            c12521.L$5 = null;
                            c12521.I$0 = i2;
                            c12521.label = 2;
                            objAwait = completableDeferredCompletableDeferred$default.await(c12521);
                            if (objAwait == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            confirmationRequest2 = confirmationRequest;
                            taskState3 = taskState2;
                            confirmationGate3 = confirmationGate;
                            ask2 = ask;
                            confirmChoice2 = (ConfirmChoice) objAwait;
                        } else {
                            confirmationGate2 = confirmationGate;
                            long jLongValue = l.longValue();
                            UserExchange$confirm$answer$1 userExchange$confirm$answer$1 = new UserExchange$confirm$answer$1(completableDeferredCompletableDeferred$default, null);
                            c12521.L$0 = taskState2;
                            c12521.L$1 = confirmationGate2;
                            c12521.L$2 = confirmationRequest;
                            c12521.L$3 = ask;
                            c12521.L$4 = null;
                            c12521.L$5 = null;
                            c12521.I$0 = i2;
                            c12521.label = 3;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jLongValue, userExchange$confirm$answer$1, c12521);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            confirmationRequest2 = confirmationRequest;
                            ask2 = ask;
                            confirmationGate3 = confirmationGate2;
                            objAwait = objWithTimeoutOrNull;
                            taskState3 = taskState2;
                            confirmChoice2 = (ConfirmChoice) objAwait;
                        }
                        this.confirmationReply = completableDeferred;
                        resolve(ask);
                        if (confirmChoice == null) {
                            confirmChoice3 = ConfirmChoice.Deny;
                        } else {
                            confirmChoice3 = confirmChoice;
                        }
                        confirmationGate.decide(confirmChoice3, i2);
                        this.setState.invoke(taskState2);
                        Function1<RunEvent, Unit> function1 = this.emit;
                        if (confirmChoice == null) {
                            str = WebDownloads.TIMED_OUT;
                        } else if (confirmChoice3.getApproved()) {
                            str = "approved";
                        } else {
                            str = "declined";
                        }
                        function1.invoke(confirm$event(this, confirmationRequest, str));
                        if (!confirmChoice3.getApproved()) {
                            return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                        }
                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "ok", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "approved", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "message", INSTANCE.getCONFIRMATION_APPROVED());
                        return new ToolExecution(jsonObjectBuilder2.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    } catch (Throwable th) {
                        th = th;
                        coroutine_suspended = ask3;
                        this.confirmationReply = null;
                        resolve(coroutine_suspended);
                        throw th;
                    }
                }
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "ok", Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "error", "unknown_tool");
                JsonElementBuildersKt.put(jsonObjectBuilder3, "tool", RequestConfirmation.INSTANCE.getName());
                JsonElementBuildersKt.put(jsonObjectBuilder3, "message", Feedback.INSTANCE.get("confirmation_unavailable"));
                JsonElementBuildersKt.put(jsonObjectBuilder3, "recoverable", Boxing.boxBoolean(true));
                return new ToolExecution(jsonObjectBuilder3.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            if (i3 == 1) {
                i2 = c12521.I$0;
                l = (Long) c12521.L$5;
                ask = (Delivery.Ask) c12521.L$4;
                completableDeferredCompletableDeferred$default = (CompletableDeferred) c12521.L$3;
                confirmationRequest = (ConfirmationRequest) c12521.L$2;
                confirmationGate = (ConfirmationGate) c12521.L$1;
                TaskState taskState4 = (TaskState) c12521.L$0;
                try {
                    ResultKt.throwOnFailure(objAwait);
                    taskState2 = taskState4;
                    if (objAwait == DeliveryState.Failed) {
                        completableDeferred = null;
                        confirmChoice = null;
                    } else if (l == null) {
                        c12521.L$0 = taskState2;
                        c12521.L$1 = confirmationGate;
                        c12521.L$2 = confirmationRequest;
                        c12521.L$3 = ask;
                        c12521.L$4 = null;
                        c12521.L$5 = null;
                        c12521.I$0 = i2;
                        c12521.label = 2;
                        objAwait = completableDeferredCompletableDeferred$default.await(c12521);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        confirmationRequest2 = confirmationRequest;
                        taskState3 = taskState2;
                        confirmationGate3 = confirmationGate;
                        ask2 = ask;
                        confirmChoice2 = (ConfirmChoice) objAwait;
                    } else {
                        confirmationGate2 = confirmationGate;
                        long jLongValue2 = l.longValue();
                        UserExchange$confirm$answer$1 userExchange$confirm$answer$2 = new UserExchange$confirm$answer$1(completableDeferredCompletableDeferred$default, null);
                        c12521.L$0 = taskState2;
                        c12521.L$1 = confirmationGate2;
                        c12521.L$2 = confirmationRequest;
                        c12521.L$3 = ask;
                        c12521.L$4 = null;
                        c12521.L$5 = null;
                        c12521.I$0 = i2;
                        c12521.label = 3;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jLongValue2, userExchange$confirm$answer$2, c12521);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        confirmationRequest2 = confirmationRequest;
                        ask2 = ask;
                        confirmationGate3 = confirmationGate2;
                        objAwait = objWithTimeoutOrNull;
                        taskState3 = taskState2;
                        confirmChoice2 = (ConfirmChoice) objAwait;
                    }
                    this.confirmationReply = completableDeferred;
                    resolve(ask);
                    if (confirmChoice == null) {
                        confirmChoice3 = ConfirmChoice.Deny;
                    } else {
                        confirmChoice3 = confirmChoice;
                    }
                    confirmationGate.decide(confirmChoice3, i2);
                    this.setState.invoke(taskState2);
                    Function1<RunEvent, Unit> function2 = this.emit;
                    if (confirmChoice == null) {
                        str = WebDownloads.TIMED_OUT;
                    } else if (confirmChoice3.getApproved()) {
                        str = "approved";
                    } else {
                        str = "declined";
                    }
                    function2.invoke(confirm$event(this, confirmationRequest, str));
                    if (!confirmChoice3.getApproved()) {
                        return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                    }
                    JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder4, "ok", Boxing.boxBoolean(true));
                    JsonElementBuildersKt.put(jsonObjectBuilder4, "approved", Boxing.boxBoolean(true));
                    JsonElementBuildersKt.put(jsonObjectBuilder4, "message", INSTANCE.getCONFIRMATION_APPROVED());
                    return new ToolExecution(jsonObjectBuilder4.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                } catch (Throwable th2) {
                    th = th2;
                    coroutine_suspended = ask;
                    this.confirmationReply = null;
                    resolve(coroutine_suspended);
                    throw th;
                }
            }
            if (i3 == 2) {
                i2 = c12521.I$0;
                ask2 = (Delivery.Ask) c12521.L$3;
                confirmationRequest2 = (ConfirmationRequest) c12521.L$2;
                confirmationGate3 = (ConfirmationGate) c12521.L$1;
                taskState3 = (TaskState) c12521.L$0;
                ResultKt.throwOnFailure(objAwait);
                confirmChoice2 = (ConfirmChoice) objAwait;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = c12521.I$0;
                ask2 = (Delivery.Ask) c12521.L$3;
                confirmationRequest2 = (ConfirmationRequest) c12521.L$2;
                confirmationGate3 = (ConfirmationGate) c12521.L$1;
                taskState3 = (TaskState) c12521.L$0;
                ResultKt.throwOnFailure(objAwait);
                confirmChoice2 = (ConfirmChoice) objAwait;
            }
            confirmChoice = confirmChoice2;
            taskState2 = taskState3;
            ask = ask2;
            confirmationGate = confirmationGate3;
            completableDeferred = null;
            confirmationRequest = confirmationRequest2;
            this.confirmationReply = completableDeferred;
            resolve(ask);
            if (confirmChoice == null) {
                confirmChoice3 = ConfirmChoice.Deny;
            } else {
                confirmChoice3 = confirmChoice;
            }
            confirmationGate.decide(confirmChoice3, i2);
            this.setState.invoke(taskState2);
            Function1<RunEvent, Unit> function3 = this.emit;
            if (confirmChoice == null) {
                str = WebDownloads.TIMED_OUT;
            } else if (confirmChoice3.getApproved()) {
                str = "approved";
            } else {
                str = "declined";
            }
            function3.invoke(confirm$event(this, confirmationRequest, str));
            if (!confirmChoice3.getApproved()) {
                return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
            }
            JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder5, "ok", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(jsonObjectBuilder5, "approved", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(jsonObjectBuilder5, "message", INSTANCE.getCONFIRMATION_APPROVED());
            return new ToolExecution(jsonObjectBuilder5.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static final RunEvent.Confirmation confirm$event(UserExchange userExchange, ConfirmationRequest confirmationRequest, String str) {
        long jLongValue = userExchange.now.invoke().longValue();
        String strName = confirmationRequest.getAction().name();
        String strDetail = userExchange.detail(confirmationRequest.getTarget());
        String strDetail2 = userExchange.detail(confirmationRequest.getContent());
        String amount = confirmationRequest.getAmount();
        return new RunEvent.Confirmation(jLongValue, strName, strDetail, strDetail2, amount != null ? userExchange.detail(amount) : null, str);
    }

    private final String detail(String s) {
        return RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(s));
    }

    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/agent/UserExchange$Companion;", "", "<init>", "()V", "INPUT_TIMEOUT_MESSAGE", "", "getINPUT_TIMEOUT_MESSAGE", "()Ljava/lang/String;", "HANDBACK_NOTE", "getHANDBACK_NOTE", "NO_HANDBACK_NOTE", "getNO_HANDBACK_NOTE", "USER_FINISHED_PROMPT", "getUSER_FINISHED_PROMPT", "CONFIRMATION_DECLINED", "getCONFIRMATION_DECLINED", "CONFIRMATION_APPROVED", "getCONFIRMATION_APPROVED", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getINPUT_TIMEOUT_MESSAGE() {
            return Feedback.INSTANCE.get("no_answer_message");
        }

        public final String getHANDBACK_NOTE() {
            return Feedback.INSTANCE.get("handback_note");
        }

        public final String getNO_HANDBACK_NOTE() {
            return Feedback.INSTANCE.get("no_handback_note");
        }

        public final String getUSER_FINISHED_PROMPT() {
            return Feedback.INSTANCE.get("user_finished_prompt");
        }

        public final String getCONFIRMATION_DECLINED() {
            return Feedback.INSTANCE.get("confirmation_declined");
        }

        public final String getCONFIRMATION_APPROVED() {
            return Feedback.INSTANCE.get("confirmation_approved");
        }
    }

    private static final ToolExecution confirm$error(String str, String str2, boolean z) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", str2);
        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boolean.valueOf(z));
        JsonElementBuildersKt.put(jsonObjectBuilder, "counts_as_failure", (Boolean) false);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
