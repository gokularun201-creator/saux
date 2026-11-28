package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.run.RunInbox;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.gate.ConfirmationGate;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.selects.SelectImplementation;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AgentLoopFinish.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0080@¢\u0006\u0002\u0010\b\u001a\u0080\u0001\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\n*\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015H\u0080@¢\u0006\u0002\u0010\u001a\u001a2\u0010\u001b\u001a\u00020\u0017*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0080@¢\u0006\u0002\u0010\u001c\u001a\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u0019*\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019H\u0000\u001aD\u0010\u001f\u001a\u0004\u0018\u00010 *\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0080@¢\u0006\u0002\u0010%\u001a\u0088\u0001\u0010&\u001a\u00020 *\u00020\u00022\u0006\u0010!\u001a\u00020\u00192\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190(2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\u0006\u0010#\u001a\u00020$2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u000200H\u0080@¢\u0006\u0002\u00101¨\u00062"}, d2 = {"keepFinished", "", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "history", "", "Lcom/wangzan101/mika/core/model/Message;", "inbox", "Lcom/wangzan101/mika/core/run/RunInbox;", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/util/List;Lcom/wangzan101/mika/core/run/RunInbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "routedOrRedirect", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/ModelReply;", "Lcom/wangzan101/mika/core/model/ChatModel;", "", "specs", "Lcom/wangzan101/mika/core/model/ToolSpec;", "track", "Lcom/wangzan101/mika/core/agent/StepTrack;", "step", "", "restarted", "Lkotlin/Function1;", "", "", "onText", "", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Lcom/wangzan101/mika/core/run/RunInbox;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/agent/StepTrack;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keepInterrupted", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/util/List;Lcom/wangzan101/mika/core/run/RunInbox;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "owedFollowUp", "answered", "conclude", "Lcom/wangzan101/mika/core/agent/TaskState;", "task", TaskService.EXTRA_ANSWER, "facts", "Lcom/wangzan101/mika/core/agent/ReviewFacts;", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/lang/String;Ljava/lang/String;ILcom/wangzan101/mika/core/agent/ReviewFacts;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finalTurn", "labels", "", "place", "Lcom/wangzan101/mika/core/screen/observation/Place;", "recorder", "Lcom/wangzan101/mika/core/action/ActionRecorder;", NotificationCompat.CATEGORY_PROGRESS, "Lcom/wangzan101/mika/core/agent/TaskProgressTracker;", "closeout", "Lcom/wangzan101/mika/core/agent/Closeout;", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILjava/util/Map;Lcom/wangzan101/mika/core/screen/observation/Place;Lcom/wangzan101/mika/core/action/ActionRecorder;Lcom/wangzan101/mika/core/agent/ReviewFacts;Lcom/wangzan101/mika/core/run/RunInbox;Lcom/wangzan101/mika/core/agent/TaskProgressTracker;Lcom/wangzan101/mika/core/agent/Closeout;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentLoopFinishKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopFinishKt$conclude$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoopFinish.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopFinishKt", f = "AgentLoopFinish.kt", i = {0, 0, 1, 1, 1, 1}, l = {TaskService.REQUEST_CLOSE_KEPT, 103}, m = "conclude", n = {"$this$conclude", TaskService.EXTRA_ANSWER, "$this$conclude", TaskService.EXTRA_ANSWER, "history", "step"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return AgentLoopFinishKt.conclude(null, null, null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopFinishKt$finalTurn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoopFinish.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopFinishKt", f = "AgentLoopFinish.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 5, 5, 5, 5, 5}, l = {130, TarConstants.PREFIXLEN_XSTAR, 135, 166, 174, 178}, m = "finalTurn", n = {"$this$finalTurn", "task", "history", "specs", "labels", "place", "recorder", "facts", "inbox", NotificationCompat.CATEGORY_PROGRESS, "closeout", "step", "attempt", "$this$finalTurn", "task", "history", "specs", "labels", "place", "recorder", "facts", "inbox", NotificationCompat.CATEGORY_PROGRESS, "closeout", "step", "attempt", "$this$finalTurn", "task", "history", "specs", "labels", "place", "recorder", "facts", "inbox", NotificationCompat.CATEGORY_PROGRESS, "closeout", "step", "attempt", "asked", "$this$finalTurn", "task", "history", "specs", "labels", "place", "recorder", "facts", "inbox", NotificationCompat.CATEGORY_PROGRESS, "closeout", TaskService.KEY_REPLY, "text", "calls", NotificationCompat.CATEGORY_CALL, "step", "$this$finalTurn", "recorder", NotificationCompat.CATEGORY_CALL, "step", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "L$0", "L$1", "L$2", "I$0", "J$0"})
    static final class C12371 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C12371(Continuation<? super C12371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopFinishKt.finalTurn(null, null, null, null, 0, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopFinishKt$keepFinished$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoopFinish.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopFinishKt", f = "AgentLoopFinish.kt", i = {}, l = {40}, m = "keepFinished", n = {}, s = {})
    static final class C12381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12381(Continuation<? super C12381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopFinishKt.keepFinished(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object keepFinished(AgentLoop agentLoop, List<Message> list, RunInbox runInbox, Continuation<? super Boolean> continuation) {
        C12381 c12381;
        String preview;
        if (continuation instanceof C12381) {
            c12381 = (C12381) continuation;
            if ((c12381.label & Integer.MIN_VALUE) != 0) {
                c12381.label -= Integer.MIN_VALUE;
            } else {
                c12381 = new C12381(continuation);
            }
        } else {
            c12381 = new C12381(continuation);
        }
        Object obj = c12381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12381.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<RunInbox.UserSteer> listTakeSteers$core = runInbox != null ? runInbox.takeSteers$core() : null;
            if (listTakeSteers$core == null) {
                listTakeSteers$core = CollectionsKt.emptyList();
            }
            if (listTakeSteers$core.isEmpty()) {
                return Boxing.boxBoolean(false);
            }
            TaskState value = agentLoop.get_state$core().getValue();
            TaskState.Running running = value instanceof TaskState.Running ? (TaskState.Running) value : null;
            String string = (running == null || (preview = running.getPreview()) == null) ? null : StringsKt.trim((CharSequence) preview).toString();
            if ((running != null ? running.getPreview() : null) != null) {
                agentLoop.get_state$core().setValue(running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : null, (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null));
            }
            String str = string;
            if (str != null && str.length() != 0) {
                agentLoop.emit$core(new RunEvent.State(agentLoop.now$core(), "reply_finished_before_steer", Redactor.INSTANCE.text(string)));
            }
            c12381.label = 1;
            if (AgentLoopPrepKt.appendSteers(agentLoop, list, listTakeSteers$core, c12381) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopFinishKt$routedOrRedirect$2, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoopFinish.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/ModelReply;", "Lcom/wangzan101/mika/core/model/ChatModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopFinishKt$routedOrRedirect$2", f = "AgentLoopFinish.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>>, Object> {
        final /* synthetic */ List<Message> $history;
        final /* synthetic */ RunInbox $inbox;
        final /* synthetic */ Function1<String, Unit> $onText;
        final /* synthetic */ Function1<Long, Unit> $restarted;
        final /* synthetic */ List<ToolSpec> $specs;
        final /* synthetic */ int $step;
        final /* synthetic */ AgentLoop $this_routedOrRedirect;
        final /* synthetic */ StepTrack $track;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(AgentLoop agentLoop, List<Message> list, List<ToolSpec> list2, StepTrack stepTrack, int i, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, RunInbox runInbox, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_routedOrRedirect = agentLoop;
            this.$history = list;
            this.$specs = list2;
            this.$track = stepTrack;
            this.$step = i;
            this.$restarted = function1;
            this.$onText = function2;
            this.$inbox = runInbox;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_routedOrRedirect, this.$history, this.$specs, this.$track, this.$step, this.$restarted, this.$onText, this.$inbox, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends ModelReply, ? extends ChatModel>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<ModelReply, ? extends ChatModel>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AgentLoopFinishKt$routedOrRedirect$2$pending$1(this.$this_routedOrRedirect, this.$history, this.$specs, this.$track, this.$step, this.$restarted, this.$onText, null), 3, null);
                RunInbox runInbox = this.$inbox;
                SelectImplementation selectImplementation = new SelectImplementation(get$context());
                SelectImplementation selectImplementation2 = selectImplementation;
                selectImplementation2.invoke(deferredAsync$default.getOnAwait(), new AgentLoopFinishKt$routedOrRedirect$2$1$1(null));
                selectImplementation2.invoke(runInbox.getRedirects$core().getOnReceive(), new AgentLoopFinishKt$routedOrRedirect$2$1$2(deferredAsync$default, null));
                this.label = 1;
                obj = selectImplementation.doSelect(this);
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

    public static final Object routedOrRedirect(AgentLoop agentLoop, RunInbox runInbox, List<Message> list, List<ToolSpec> list2, StepTrack stepTrack, int i, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) {
        if (runInbox == null) {
            return agentLoop.getCaller().routed(list, list2, stepTrack, i, function1, function2, continuation);
        }
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(agentLoop, list, list2, stepTrack, i, function1, function2, runInbox, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    public static final Object keepInterrupted(AgentLoop agentLoop, List<Message> list, RunInbox runInbox, int i, Continuation<? super Unit> continuation) {
        String string;
        String preview;
        List<RunInbox.UserSteer> listTakeSteers$core = runInbox != null ? runInbox.takeSteers$core() : null;
        if (listTakeSteers$core == null) {
            listTakeSteers$core = CollectionsKt.emptyList();
        }
        agentLoop.setInterruptedStep$core(i);
        TaskState value = agentLoop.get_state$core().getValue();
        TaskState.Running running = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        if (running == null) {
            string = null;
        } else {
            TaskState.Running running2 = running.getStep() == i ? running : null;
            if (running2 == null || (preview = running2.getPreview()) == null) {
                string = null;
            } else {
                string = StringsKt.trim((CharSequence) preview).toString();
            }
        }
        if ((running != null ? running.getPreview() : null) != null) {
            agentLoop.get_state$core().setValue(running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : null, (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null));
        }
        String str = string;
        if (str != null && str.length() != 0 && !listTakeSteers$core.isEmpty()) {
            list.add(new Message(Role.Assistant, CollectionsKt.listOf(new Part.Text(string)), Author.Mika, false, 8, null));
            agentLoop.emit$core(new RunEvent.State(agentLoop.now$core(), "reply_interrupted", RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(string))));
        }
        Object objAppendSteers = AgentLoopPrepKt.appendSteers(agentLoop, list, listTakeSteers$core, (Continuation<? super Boolean>) continuation);
        return objAppendSteers == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAppendSteers : Unit.INSTANCE;
    }

    public static final String owedFollowUp(AgentLoop agentLoop, String str) {
        ConfirmationRequest granted;
        Intrinsics.checkNotNullParameter(agentLoop, "<this>");
        ConfirmationGate confirmations = agentLoop.getConfirmations();
        if (confirmations == null || (granted = confirmations.getGranted()) == null) {
            if (str != null) {
                return Feedback.INSTANCE.format("followup_answered", TuplesKt.to(PageDialog.PROMPT, StringsKt.take(str, 200)));
            }
            return null;
        }
        String[] strArr = new String[3];
        strArr[0] = granted.getAction().name();
        String target = granted.getTarget();
        if (StringsKt.isBlank(target)) {
            target = null;
        }
        strArr[1] = target;
        String content = granted.getContent();
        if (StringsKt.isBlank(content)) {
            content = null;
        }
        strArr[2] = content != null ? "「" + content + "」" : null;
        return Feedback.INSTANCE.format("followup_approved", TuplesKt.to("action", CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null)));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX WARN: Code duplicated, block: B:40:0x011f  */
    /* JADX WARN: Code duplicated, block: B:43:0x013d A[LOOP:0: B:41:0x0137->B:43:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0163  */
    /* JADX WARN: Code duplicated, block: B:50:0x017b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0198  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object conclude(AgentLoop agentLoop, String str, String str2, int i, ReviewFacts reviewFacts, List<Message> list, Continuation<? super TaskState> continuation) {
        AnonymousClass1 anonymousClass1;
        List<Message> list2;
        String str3;
        String str4;
        List list3;
        AnswerReview.Review review;
        List<String> unconfirmed;
        List<String> list4;
        ArrayList arrayList;
        Iterator<T> it;
        final AgentLoop agentLoop2 = agentLoop;
        final int i2 = i;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objReview = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        if (i3 != 0) {
            if (i3 == 1) {
                String str5 = (String) anonymousClass2.L$1;
                AgentLoop agentLoop3 = (AgentLoop) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objReview);
                str4 = str5;
                agentLoop2 = agentLoop3;
                list3 = (List) objReview;
                if (!list3.isEmpty()) {
                    agentLoop2.emit$core(new RunEvent.Sources(agentLoop2.now$core(), list3));
                }
                return new TaskState.Succeeded(str4, false, null, list3, null, false, 20, null);
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = anonymousClass2.I$0;
            List<Message> list5 = (List) anonymousClass2.L$2;
            String str6 = (String) anonymousClass2.L$1;
            AgentLoop agentLoop4 = (AgentLoop) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objReview);
            i2 = i4;
            list2 = list5;
            str3 = str6;
            agentLoop2 = agentLoop4;
            review = (AnswerReview.Review) objReview;
            unconfirmed = review.getUnconfirmed();
            list4 = unconfirmed;
            if (list4.isEmpty() && list2 != null && !agentLoop2.getGapsNudged()) {
                agentLoop2.setGapsNudged$core(true);
                Notice noticeUnconfirmed = TurnPolicy.INSTANCE.unconfirmed(review.getGaps(), review.getObjections());
                list2.add(agentLoop2.getCtx().notice(noticeUnconfirmed.getSource(), noticeUnconfirmed.getText()));
                return null;
            }
            if (!list4.isEmpty()) {
                long jNow$core = agentLoop2.now$core();
                List<String> list6 = unconfirmed;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                it = list6.iterator();
                while (it.hasNext()) {
                    arrayList.add(agentLoop2.detail$core((String) it.next()));
                }
                agentLoop2.emit$core(new RunEvent.Unconfirmed(jNow$core, i2, arrayList));
            }
            if (!review.getSources().isEmpty()) {
                agentLoop2.emit$core(new RunEvent.Sources(agentLoop2.now$core(), review.getSources()));
            }
            if (unconfirmed.isEmpty()) {
                return new TaskState.Succeeded(str3, review.getVerified(), review.getNote(), review.getSources(), null, review.getReviewed(), 16, null);
            }
            return new TaskState.Succeeded(str3, false, AgentLoop.UNCONFIRMED_NOTE + CollectionsKt.joinToString$default(unconfirmed, "、", null, null, 0, null, null, 62, null), review.getSources(), unconfirmed, false, 32, null);
        }
        ResultKt.throwOnFailure(objReview);
        if (!agentLoop.getReviewFinalAnswer()) {
            AnswerReview review2 = agentLoop.getReview();
            Map<Integer, List<Integer>> media$core = agentLoop.getMedia$core();
            anonymousClass2.L$0 = agentLoop2;
            anonymousClass2.L$1 = str2;
            anonymousClass2.label = 1;
            objReview = review2.sourcesOnly(str, str2, media$core, anonymousClass2);
            if (objReview == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str2;
            list3 = (List) objReview;
            if (!list3.isEmpty()) {
                agentLoop2.emit$core(new RunEvent.Sources(agentLoop2.now$core(), list3));
            }
            return new TaskState.Succeeded(str4, false, null, list3, null, false, 20, null);
        }
        AnswerReview review3 = agentLoop.getReview();
        List<String> earlierGoals$core = agentLoop.getEarlierGoals$core();
        Map<Integer, List<Integer>> media$core2 = agentLoop.getMedia$core();
        Function0<Unit> function0 = new Function0() { // from class: com.wangzan101.mika.core.agent.AgentLoopFinishKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AgentLoopFinishKt.conclude$lambda$5(agentLoop2, i2);
            }
        };
        anonymousClass2.L$0 = agentLoop2;
        anonymousClass2.L$1 = str2;
        list2 = list;
        anonymousClass2.L$2 = list2;
        anonymousClass2.I$0 = i2;
        anonymousClass2.label = 2;
        objReview = review3.review(str, str2, i, reviewFacts, earlierGoals$core, media$core2, function0, anonymousClass2);
        if (objReview == coroutine_suspended) {
            return coroutine_suspended;
        }
        str3 = str2;
        review = (AnswerReview.Review) objReview;
        unconfirmed = review.getUnconfirmed();
        list4 = unconfirmed;
        if (list4.isEmpty()) {
        }
        if (!list4.isEmpty()) {
            long jNow$core2 = agentLoop2.now$core();
            List<String> list7 = unconfirmed;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
            it = list7.iterator();
            while (it.hasNext()) {
                arrayList.add(agentLoop2.detail$core((String) it.next()));
            }
            agentLoop2.emit$core(new RunEvent.Unconfirmed(jNow$core2, i2, arrayList));
        }
        if (!review.getSources().isEmpty()) {
            agentLoop2.emit$core(new RunEvent.Sources(agentLoop2.now$core(), review.getSources()));
        }
        if (unconfirmed.isEmpty()) {
            return new TaskState.Succeeded(str3, review.getVerified(), review.getNote(), review.getSources(), null, review.getReviewed(), 16, null);
        }
        return new TaskState.Succeeded(str3, false, AgentLoop.UNCONFIRMED_NOTE + CollectionsKt.joinToString$default(unconfirmed, "、", null, null, 0, null, null, 62, null), review.getSources(), unconfirmed, false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit conclude$lambda$5(AgentLoop agentLoop, int i) {
        MutableStateFlow<TaskState> mutableStateFlow = agentLoop.get_state$core();
        TaskState value = agentLoop.get_state$core().getValue();
        TaskState.Running running = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        mutableStateFlow.setValue(new TaskState.Running(i, AgentLoop.VERIFYING_NOTE, null, null, AgentLoop.VERIFYING_NOTE, null, running != null ? running.getPreview() : null, null, 172, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0467 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x043d  */
    /* JADX WARN: Code duplicated, block: B:63:0x046a A[LOOP:1: B:58:0x0437->B:63:0x046a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x05d8 -> B:105:0x0600). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x059c -> B:100:0x05aa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object finalTurn(com.wangzan101.mika.core.agent.AgentLoop r46, java.lang.String r47, java.util.List<com.wangzan101.mika.core.model.Message> r48, java.util.List<com.wangzan101.mika.core.model.ToolSpec> r49, int r50, java.util.Map<java.lang.String, java.lang.String> r51, com.wangzan101.mika.core.screen.observation.Place r52, com.wangzan101.mika.core.action.ActionRecorder r53, com.wangzan101.mika.core.agent.ReviewFacts r54, com.wangzan101.mika.core.run.RunInbox r55, com.wangzan101.mika.core.agent.TaskProgressTracker r56, com.wangzan101.mika.core.agent.Closeout r57, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.agent.TaskState> r58) {
        /*
            Method dump skipped, instruction units count: 1916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.AgentLoopFinishKt.finalTurn(com.wangzan101.mika.core.agent.AgentLoop, java.lang.String, java.util.List, java.util.List, int, java.util.Map, com.wangzan101.mika.core.screen.observation.Place, com.wangzan101.mika.core.action.ActionRecorder, com.wangzan101.mika.core.agent.ReviewFacts, com.wangzan101.mika.core.run.RunInbox, com.wangzan101.mika.core.agent.TaskProgressTracker, com.wangzan101.mika.core.agent.Closeout, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean finalTurn$acceptProgress(TaskProgressTracker taskProgressTracker, int i, CompletionPlanBlock.Extracted extracted) {
        return taskProgressTracker.acceptParsed(extracted, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence finalTurn$lambda$14$lambda$9(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
