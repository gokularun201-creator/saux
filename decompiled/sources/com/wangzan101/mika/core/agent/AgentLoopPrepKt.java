package com.wangzan101.mika.core.agent;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.core.general.HistoryReadKt;
import com.wangzan101.mika.core.general.ViewUserScreenKt;
import com.wangzan101.mika.core.learn.knowledge.ChannelAdvisor;
import com.wangzan101.mika.core.learn.knowledge.ChannelFacts;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeEntry;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.learn.memory.MemoryBlock;
import com.wangzan101.mika.core.learn.memory.MemoryContext;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.ProfileContext;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.learn.replay.RouteAnchors;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.proactive.ObservedContext;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.run.RunInbox;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.map.ScreenGraph;
import com.wangzan101.mika.core.screen.map.ScreenMapRender;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.core.screen.uistate.Interfaces;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AgentLoopPrep.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0080@¢\u0006\u0002\u0010\b\u001a\u001a\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010\f\u001a4\u0010\r\u001a\u00020\u000e*\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0080@¢\u0006\u0002\u0010\u0015\u001aP\u0010\u0016\u001a\u00020\u000e*\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0080@¢\u0006\u0002\u0010\u001e\u001a\u001e\u0010\u001f\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010!H\u0000\u001a\"\u0010\"\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006H\u0080@¢\u0006\u0002\u0010$\u001a*\u0010%\u001a\u00020&*\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010'\u001a\u0004\u0018\u00010(H\u0080@¢\u0006\u0002\u0010)\u001a.\u0010%\u001a\u00020&*\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0006H\u0080@¢\u0006\u0002\u0010,¨\u0006-"}, d2 = {"prepareOpening", "Lcom/wangzan101/mika/core/agent/AgentLoop$LoopOpening;", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "raw", "", "rawPrior", "", "Lcom/wangzan101/mika/core/agent/Turn;", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareHistory", "Lcom/wangzan101/mika/core/agent/AgentLoop$LoopHistory;", "opening", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Lcom/wangzan101/mika/core/agent/AgentLoop$LoopOpening;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "injectKnowledge", "", "history", "", "Lcom/wangzan101/mika/core/model/Message;", "e", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "pkg", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/util/List;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appendRuntimeState", "place", "Lcom/wangzan101/mika/core/screen/observation/Place;", "labels", "", "step", "", "pending", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/util/List;Lcom/wangzan101/mika/core/screen/observation/Place;Ljava/util/Map;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ownWords", "shown", "Lcom/wangzan101/mika/core/agent/UserScreenTurns$Rendered;", "channelLine", "matched", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appendSteers", "", "inbox", "Lcom/wangzan101/mika/core/run/RunInbox;", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/util/List;Lcom/wangzan101/mika/core/run/RunInbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updates", "Lcom/wangzan101/mika/core/run/RunInbox$UserSteer;", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentLoopPrepKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopPrepKt$appendRuntimeState$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoopPrep.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopPrepKt", f = "AgentLoopPrep.kt", i = {0, 0, 0, 0, 0, 0}, l = {121}, m = "appendRuntimeState", n = {"$this$appendRuntimeState", "history", "place", "labels", "pending", "step"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopPrepKt.appendRuntimeState(null, null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopPrepKt$appendSteers$2, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoopPrep.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopPrepKt", f = "AgentLoopPrep.kt", i = {0, 0, 0, 0}, l = {151}, m = "appendSteers", n = {"$this$appendSteers", "history", "updates", "update"}, s = {"L$0", "L$1", "L$2", "L$4"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopPrepKt.appendSteers((AgentLoop) null, (List<Message>) null, (List<RunInbox.UserSteer>) null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopPrepKt$channelLine$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoopPrep.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopPrepKt", f = "AgentLoopPrep.kt", i = {0, 0}, l = {138}, m = "channelLine", n = {"$this$channelLine", "matched"}, s = {"L$0", "L$1"})
    static final class C12391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12391(Continuation<? super C12391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopPrepKt.channelLine(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopPrepKt$injectKnowledge$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoopPrep.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopPrepKt", f = "AgentLoopPrep.kt", i = {0, 0, 0, 0}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "injectKnowledge", n = {"$this$injectKnowledge", "history", "pkg", "graph"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C12401 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12401(Continuation<? super C12401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopPrepKt.injectKnowledge(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopPrepKt$prepareHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoopPrep.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopPrepKt", f = "AgentLoopPrep.kt", i = {0, 0, 1, 1, 1, 1, 1}, l = {71, 84}, m = "prepareHistory", n = {"$this$prepareHistory", "opening", "$this$prepareHistory", "opening", "labels", "matched", "index"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C12411 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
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

        C12411(Continuation<? super C12411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopPrepKt.prepareHistory(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopPrepKt$prepareOpening$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoopPrep.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopPrepKt", f = "AgentLoopPrep.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {35, 39}, m = "prepareOpening", n = {"$this$prepareOpening", "raw", "rawPrior", "shots", "$this$prepareOpening", "raw", "rawPrior", "opening", "task"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C12421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C12421(Continuation<? super C12421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopPrepKt.prepareOpening(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cd A[EDGE_INSN: B:31:0x00cd->B:32:0x00cf BREAK  A[LOOP:2: B:26:0x00b3->B:108:?]] */
    /* JADX WARN: Code duplicated, block: B:47:0x014f  */
    /* JADX WARN: Code duplicated, block: B:53:0x017b A[LOOP:1: B:51:0x0175->B:53:0x017b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x0205  */
    /* JADX WARN: Code duplicated, block: B:78:0x020c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x020f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0224  */
    /* JADX WARN: Code duplicated, block: B:83:0x022a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0243  */
    /* JADX WARN: Code duplicated, block: B:87:0x0246  */
    /* JADX WARN: Code duplicated, block: B:88:0x024b  */
    /* JADX WARN: Code duplicated, block: B:90:0x024e  */
    /* JADX WARN: Code duplicated, block: B:92:0x025b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0278  */
    /* JADX WARN: Code duplicated, block: B:97:0x027e  */
    public static final Object prepareOpening(AgentLoop agentLoop, String str, List<Turn> list, Continuation<? super AgentLoop.LoopOpening> continuation) {
        C12421 c12421;
        boolean z;
        UserScreenTurns userScreenTurns;
        List<Turn> list2;
        Object objRender;
        String said;
        AgentLoop agentLoop2;
        List<Turn> list3;
        String str2;
        String str3;
        UserScreenTurns.Rendered rendered;
        List list4;
        NoticeTurn noticeTurn;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        Turn turn;
        Turn turn2;
        UserUtterances utterances$core;
        MemoryStore memory;
        MemoryBlock memoryBlockBuild;
        String message;
        String message2;
        MemoryStore memory2;
        Turn turn3;
        String userText;
        String words;
        UserUtterances utterances$core2;
        final AgentLoop agentLoop3 = agentLoop;
        String str4 = str;
        if (continuation instanceof C12421) {
            c12421 = (C12421) continuation;
            if ((c12421.label & Integer.MIN_VALUE) != 0) {
                c12421.label -= Integer.MIN_VALUE;
            } else {
                c12421 = new C12421(continuation);
            }
        } else {
            c12421 = new C12421(continuation);
        }
        Object objCollapse = c12421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12421.label;
        if (i != 0) {
            if (i == 1) {
                UserScreenTurns userScreenTurns2 = (UserScreenTurns) c12421.L$3;
                List<Turn> list5 = (List) c12421.L$2;
                String str5 = (String) c12421.L$1;
                AgentLoop agentLoop4 = (AgentLoop) c12421.L$0;
                ResultKt.throwOnFailure(objCollapse);
                userScreenTurns = userScreenTurns2;
                agentLoop3 = agentLoop4;
                objRender = objCollapse;
                list2 = list5;
                str4 = str5;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c12421.L$4;
                rendered = (UserScreenTurns.Rendered) c12421.L$3;
                list3 = (List) c12421.L$2;
                str3 = (String) c12421.L$1;
                agentLoop2 = (AgentLoop) c12421.L$0;
                ResultKt.throwOnFailure(objCollapse);
            }
            list4 = (List) objCollapse;
            noticeTurn = NoticeTurn.INSTANCE;
            arrayList = new ArrayList();
            for (Object obj : list4) {
                if (!noticeTurn.isNotice((Turn) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Turn) it.next()).getUserText());
            }
            agentLoop2.setEarlierGoals$core(arrayList2);
            Message messageContext$default = Conversation.context$default(Conversation.INSTANCE, list4, 0, 0, 6, null);
            turn = (Turn) CollectionsKt.lastOrNull((List) list3);
            turn2 = (Turn) CollectionsKt.lastOrNull(CollectionsKt.dropLast(list3, 1));
            if (turn != null && turn2 != null && !NoticeTurn.INSTANCE.tainted(list3) && agentLoop2.getObserved() == null && (utterances$core2 = agentLoop2.getUtterances$core()) != null) {
                utterances$core2.addPreviousConfirmation(UserWords.INSTANCE.said(turn.getUserText(), agentLoop2.getTools()), turn2.getOutcome(), turn2.getStatus());
            }
            utterances$core = agentLoop2.getUtterances$core();
            if (utterances$core != null) {
                UserWords userWords = UserWords.INSTANCE;
                if (rendered != null && (words = rendered.getWords()) != null) {
                    str3 = words;
                }
                utterances$core.add(userWords.said(str3, agentLoop2.getTools()));
            }
            agentLoop2.setUsedMemory$core(CollectionsKt.emptyList());
            memory = agentLoop2.getMemory();
            if (memory == null) {
                memoryBlockBuild = null;
            } else {
                if (!memory.reloadIfNeeded()) {
                    memory = null;
                }
                if (memory != null) {
                    MemoryContext memoryContext = MemoryContext.INSTANCE;
                    List<MemoryItem> value = memory.getItems().getValue();
                    turn3 = (Turn) CollectionsKt.lastOrNull(list4);
                    if (turn3 != null) {
                        userText = turn3.getUserText();
                    } else {
                        userText = null;
                    }
                    memoryBlockBuild = memoryContext.build(value, str2, userText, new AgentLoopPrepKt$prepareOpening$block$2$1(agentLoop2.getTools().getLegacy()), MemoryContext.Mode.Auto);
                } else {
                    memoryBlockBuild = null;
                }
            }
            if (memoryBlockBuild != null) {
                message = memoryBlockBuild.getMessage();
            } else {
                message = null;
            }
            if (message != null) {
                agentLoop2.setUsedMemory$core(memoryBlockBuild.getUsedIds());
                memory2 = agentLoop2.getMemory();
                if (memory2 != null) {
                    memory2.markUsed(memoryBlockBuild.getUsedIds());
                }
                agentLoop2.emit$core(new RunEvent.MemoryUsed(agentLoop2.now$core(), memoryBlockBuild.getUsedIds()));
            }
            if (memoryBlockBuild != null) {
                message2 = memoryBlockBuild.getMessage();
            } else {
                message2 = null;
            }
            return new AgentLoop.LoopOpening(str2, list4, rendered, messageContext$default, message2);
        }
        ResultKt.throwOnFailure(objCollapse);
        UserScreenSource userScreens = agentLoop.getUserScreens();
        ZoneId zone = agentLoop.getZone();
        boolean seesImages = agentLoop.getTools().getSeesImages();
        if (!agentLoop.getTools().getSeesImages() && agentLoop.getTools().getVision() != null) {
            List<ToolSpec> listDefinitions = agentLoop.getTools().definitions();
            if (!(listDefinitions instanceof Collection) || !listDefinitions.isEmpty()) {
                Iterator<T> it2 = listDefinitions.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    if (Intrinsics.areEqual(((ToolSpec) it2.next()).getName(), ViewUserScreenKt.VIEW_USER_SCREEN)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        userScreenTurns = new UserScreenTurns(userScreens, zone, seesImages, z, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoopPrepKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return AgentLoopPrepKt.prepareOpening$lambda$1(agentLoop3, (byte[]) obj2);
            }
        }, new AgentLoopPrepKt$prepareOpening$shots$3(agentLoop.getTools()));
        agentLoop3.setScreens$core(userScreenTurns);
        agentLoop.getUser().setAnswerText(new C12432(userScreenTurns));
        c12421.L$0 = agentLoop3;
        c12421.L$1 = str4;
        list2 = list;
        c12421.L$2 = list2;
        c12421.L$3 = userScreenTurns;
        c12421.label = 1;
        objRender = userScreenTurns.render(str4, c12421);
        if (objRender == coroutine_suspended) {
            return coroutine_suspended;
        }
        UserScreenTurns.Rendered rendered2 = (UserScreenTurns.Rendered) objRender;
        if (rendered2 == null || (said = rendered2.getSaid()) == null) {
            said = str4;
        }
        agentLoop3.setTaskText$core(said);
        agentLoop3.setLatestWords$core(ownWords(agentLoop3, str4, rendered2));
        c12421.L$0 = agentLoop3;
        c12421.L$1 = str4;
        c12421.L$2 = list2;
        c12421.L$3 = rendered2;
        c12421.L$4 = said;
        c12421.label = 2;
        objCollapse = userScreenTurns.collapse(list2, c12421);
        if (objCollapse == coroutine_suspended) {
            return coroutine_suspended;
        }
        agentLoop2 = agentLoop3;
        list3 = list2;
        str2 = said;
        str3 = str4;
        rendered = rendered2;
        list4 = (List) objCollapse;
        noticeTurn = NoticeTurn.INSTANCE;
        arrayList = new ArrayList();
        while (r6.hasNext()) {
            if (!noticeTurn.isNotice((Turn) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList4 = arrayList;
        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        it = arrayList4.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Turn) it.next()).getUserText());
        }
        agentLoop2.setEarlierGoals$core(arrayList2);
        Message messageContext$default2 = Conversation.context$default(Conversation.INSTANCE, list4, 0, 0, 6, null);
        turn = (Turn) CollectionsKt.lastOrNull((List) list3);
        turn2 = (Turn) CollectionsKt.lastOrNull(CollectionsKt.dropLast(list3, 1));
        if (turn != null) {
            utterances$core2.addPreviousConfirmation(UserWords.INSTANCE.said(turn.getUserText(), agentLoop2.getTools()), turn2.getOutcome(), turn2.getStatus());
        }
        utterances$core = agentLoop2.getUtterances$core();
        if (utterances$core != null) {
            UserWords userWords2 = UserWords.INSTANCE;
            if (rendered != null) {
                str3 = words;
            }
            utterances$core.add(userWords2.said(str3, agentLoop2.getTools()));
        }
        agentLoop2.setUsedMemory$core(CollectionsKt.emptyList());
        memory = agentLoop2.getMemory();
        if (memory == null) {
            memoryBlockBuild = null;
        } else {
            if (!memory.reloadIfNeeded()) {
                memory = null;
            }
            if (memory != null) {
                MemoryContext memoryContext2 = MemoryContext.INSTANCE;
                List<MemoryItem> value2 = memory.getItems().getValue();
                turn3 = (Turn) CollectionsKt.lastOrNull(list4);
                if (turn3 != null) {
                    userText = turn3.getUserText();
                } else {
                    userText = null;
                }
                memoryBlockBuild = memoryContext2.build(value2, str2, userText, new AgentLoopPrepKt$prepareOpening$block$2$1(agentLoop2.getTools().getLegacy()), MemoryContext.Mode.Auto);
            } else {
                memoryBlockBuild = null;
            }
        }
        if (memoryBlockBuild != null) {
            message = memoryBlockBuild.getMessage();
        } else {
            message = null;
        }
        if (message != null) {
            agentLoop2.setUsedMemory$core(memoryBlockBuild.getUsedIds());
            memory2 = agentLoop2.getMemory();
            if (memory2 != null) {
                memory2.markUsed(memoryBlockBuild.getUsedIds());
            }
            agentLoop2.emit$core(new RunEvent.MemoryUsed(agentLoop2.now$core(), memoryBlockBuild.getUsedIds()));
        }
        if (memoryBlockBuild != null) {
            message2 = memoryBlockBuild.getMessage();
        } else {
            message2 = null;
        }
        return new AgentLoop.LoopOpening(str2, list4, rendered, messageContext$default2, message2);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopPrepKt$prepareOpening$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoopPrep.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C12432 extends FunctionReferenceImpl implements Function2<String, Continuation<? super String>, Object>, SuspendFunction {
        C12432(Object obj) {
            super(2, obj, UserScreenTurns.class, "asText", "asText(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super String> continuation) {
            return ((UserScreenTurns) this.receiver).asText(str, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Part.Image prepareOpening$lambda$1(AgentLoop agentLoop, byte[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return agentLoop.getTools().modelImage(it, null);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x028c A[LOOP:1: B:101:0x0286->B:103:0x028c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:128:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[LOOP:3: B:57:0x012a->B:140:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:62:0x0155  */
    /* JADX WARN: Code duplicated, block: B:66:0x0178  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0195  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:80:0x0205  */
    /* JADX WARN: Code duplicated, block: B:81:0x020a  */
    /* JADX WARN: Code duplicated, block: B:83:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0219  */
    /* JADX WARN: Code duplicated, block: B:87:0x021e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0221  */
    /* JADX WARN: Code duplicated, block: B:90:0x0228  */
    /* JADX WARN: Code duplicated, block: B:93:0x023e  */
    /* JADX WARN: Code duplicated, block: B:97:0x026d  */
    public static final Object prepareHistory(AgentLoop agentLoop, AgentLoop.LoopOpening loopOpening, Continuation<? super AgentLoop.LoopHistory> continuation) {
        C12411 c12411;
        AgentLoop agentLoop2;
        AgentLoop.LoopOpening loopOpening2;
        List<Pair<String, String>> listEmptyList;
        AgentLoop.LoopOpening loopOpening3;
        Map map;
        KnowledgeStore knowledge;
        List<KnowledgeEntry> listEmptyList2;
        List<KnowledgeEntry> list;
        TaskStages stages;
        String strIndex;
        ContextBuilder ctx;
        String task;
        Message context;
        String text;
        List listListOfNotNull;
        String strJoinToString$default;
        String observed;
        String deskNote;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        List<KnowledgeEntry> list2;
        String str6;
        String str7;
        ContextBuilder contextBuilder;
        Object objChannelLine;
        String str8;
        String str9;
        String str10;
        AgentLoop agentLoop3;
        String str11;
        List<ToolSpec> listDefinitions;
        Iterator<T> it;
        UserScreenTurns.Rendered screen;
        List<Part> listEmptyList3;
        UserScreenTurns.Rendered screen2;
        List<Pair<String, String>> details;
        List<Pair<String, String>> listEmptyList4;
        ContextBuilder.Start start;
        String observed2;
        ArrayList arrayList;
        Iterator it2;
        if (continuation instanceof C12411) {
            c12411 = (C12411) continuation;
            if ((c12411.label & Integer.MIN_VALUE) != 0) {
                c12411.label -= Integer.MIN_VALUE;
            } else {
                c12411 = new C12411(continuation);
            }
        } else {
            c12411 = new C12411(continuation);
        }
        Object objInvoke = c12411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12411.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                try {
                    Function1<Continuation<? super List<Pair<String, String>>>, Object> installedApps$core = agentLoop.getInstalledApps$core();
                    agentLoop2 = agentLoop;
                    try {
                        c12411.L$0 = agentLoop2;
                        loopOpening2 = loopOpening;
                        try {
                            c12411.L$1 = loopOpening2;
                            c12411.label = 1;
                            objInvoke = installedApps$core.invoke(c12411);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            listEmptyList = (List) objInvoke;
                        } catch (Exception unused) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                    } catch (Exception unused2) {
                        loopOpening2 = loopOpening;
                        listEmptyList = CollectionsKt.emptyList();
                    }
                } catch (Exception unused3) {
                    agentLoop2 = agentLoop;
                }
                loopOpening3 = loopOpening2;
                map = MapsKt.toMap(listEmptyList);
                knowledge = agentLoop2.getKnowledge();
                if (knowledge != null) {
                    listEmptyList2 = knowledge.matchTask(loopOpening3.getTask(), Integer.MAX_VALUE, listEmptyList);
                } else {
                    listEmptyList2 = null;
                }
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                list = listEmptyList2;
                stages = agentLoop2.getStages();
                if (stages != null) {
                    stages.prepare$core(agentLoop2.getLatestWords(), listEmptyList, list);
                }
                if (agentLoop2.getSkills() == null) {
                    strIndex = null;
                } else {
                    strIndex = null;
                }
                ctx = agentLoop2.getCtx();
                task = loopOpening3.getTask();
                context = loopOpening3.getContext();
                if (context != null) {
                    Object objSingle = CollectionsKt.single((List<? extends Object>) context.getParts());
                    Intrinsics.checkNotNull(objSingle, "null cannot be cast to non-null type com.wangzan101.mika.core.model.Part.Text");
                    text = ((Part.Text) objSingle).getText();
                    if (text != null) {
                        listDefinitions = agentLoop2.getTools().definitions();
                        if (listDefinitions instanceof Collection) {
                            it = listDefinitions.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((ToolSpec) it.next()).getName(), HistoryReadKt.HISTORY_READ)) {
                                    text = Feedback.INSTANCE.format("history_hint", TuplesKt.to("turns", text));
                                    break;
                                }
                            }
                        } else {
                            it = listDefinitions.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((ToolSpec) it.next()).getName(), HistoryReadKt.HISTORY_READ)) {
                                    text = Feedback.INSTANCE.format("history_hint", TuplesKt.to("turns", text));
                                    break;
                                }
                            }
                        }
                    } else {
                        text = null;
                    }
                } else {
                    text = null;
                }
                listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{ProfileContext.INSTANCE.render(agentLoop2.getProfileSnapshot$core()), loopOpening3.getMemoryMessage()});
                if (listListOfNotNull.isEmpty()) {
                    listListOfNotNull = null;
                }
                if (listListOfNotNull != null) {
                    strJoinToString$default = CollectionsKt.joinToString$default(listListOfNotNull, "\n\n", null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                observed = agentLoop2.getObserved();
                deskNote = agentLoop2.getDeskNote();
                if (agentLoop2.getKnowledge() != null) {
                    c12411.L$0 = agentLoop2;
                    c12411.L$1 = loopOpening3;
                    c12411.L$2 = map;
                    c12411.L$3 = list;
                    c12411.L$4 = strIndex;
                    c12411.L$5 = ctx;
                    c12411.L$6 = task;
                    c12411.L$7 = text;
                    c12411.L$8 = strJoinToString$default;
                    c12411.L$9 = observed;
                    c12411.L$10 = deskNote;
                    c12411.label = 2;
                    objChannelLine = channelLine(agentLoop2, list, c12411);
                    if (objChannelLine == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str8 = strJoinToString$default;
                    str9 = deskNote;
                    str10 = text;
                    objInvoke = objChannelLine;
                    agentLoop3 = agentLoop2;
                    str11 = observed;
                } else {
                    str = text;
                    str2 = strJoinToString$default;
                    str3 = observed;
                    str4 = task;
                    str5 = strIndex;
                    list2 = list;
                    str6 = deskNote;
                    str7 = null;
                    contextBuilder = ctx;
                }
                String str12 = GuideCatalogKt.toolsNote(agentLoop2.getTools().scriptsOffered());
                boolean deepLinks = agentLoop2.getFlags().getDeepLinks();
                screen = loopOpening3.getScreen();
                if (screen != null) {
                    listEmptyList3 = screen.getImages();
                } else {
                    listEmptyList3 = null;
                }
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt.emptyList();
                }
                List<Part> list3 = listEmptyList3;
                screen2 = loopOpening3.getScreen();
                if (screen2 != null) {
                    details = screen2.getDetails();
                } else {
                    details = null;
                }
                if (details == null) {
                    listEmptyList4 = CollectionsKt.emptyList();
                } else {
                    listEmptyList4 = details;
                }
                start = contextBuilder.start(str4, str, str2, str3, str6, str7, list2, str12, deepLinks, str5, list3, listEmptyList4);
                List mutableList = CollectionsKt.toMutableList((Collection) start.getMessages());
                observed2 = agentLoop2.getObserved();
                if (observed2 != null) {
                    agentLoop2.emit$core(new RunEvent.State(agentLoop2.now$core(), ObservedContext.RUN_STATE, String.valueOf(observed2.length())));
                }
                List<KnowledgeEntry> knowledge2 = start.getKnowledge();
                arrayList = new ArrayList();
                for (Object obj : knowledge2) {
                    if (((KnowledgeEntry) obj).getTrial()) {
                        arrayList.add(obj);
                    }
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    agentLoop2.emit$core(new RunEvent.State(agentLoop2.now$core(), "knowledge_trial_used", ((KnowledgeEntry) it2.next()).getName()));
                }
                if (agentLoop2.getFlags().getDeepLinks()) {
                    for (KnowledgeEntry knowledgeEntry : start.getKnowledge()) {
                        if (!knowledgeEntry.getLinks().isEmpty()) {
                            agentLoop2.getTools().allowLinks(knowledgeEntry.getLinks());
                        }
                    }
                }
                return new AgentLoop.LoopHistory(mutableList, map);
            }
            if (i == 1) {
                AgentLoop.LoopOpening loopOpening4 = (AgentLoop.LoopOpening) c12411.L$1;
                AgentLoop agentLoop4 = (AgentLoop) c12411.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    loopOpening2 = loopOpening4;
                    agentLoop2 = agentLoop4;
                    listEmptyList = (List) objInvoke;
                } catch (Exception unused4) {
                    loopOpening2 = loopOpening4;
                    agentLoop2 = agentLoop4;
                    listEmptyList = CollectionsKt.emptyList();
                }
                loopOpening3 = loopOpening2;
                map = MapsKt.toMap(listEmptyList);
                knowledge = agentLoop2.getKnowledge();
                if (knowledge != null) {
                    listEmptyList2 = knowledge.matchTask(loopOpening3.getTask(), Integer.MAX_VALUE, listEmptyList);
                } else {
                    listEmptyList2 = null;
                }
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                list = listEmptyList2;
                stages = agentLoop2.getStages();
                if (stages != null) {
                    stages.prepare$core(agentLoop2.getLatestWords(), listEmptyList, list);
                }
                if (agentLoop2.getSkills() == null && agentLoop2.getRecommendSkills()) {
                    strIndex = GuideRecommender.INSTANCE.index(agentLoop2.getSkills(), loopOpening3.getTask());
                } else {
                    strIndex = null;
                }
                ctx = agentLoop2.getCtx();
                task = loopOpening3.getTask();
                context = loopOpening3.getContext();
                if (context != null) {
                    Object objSingle2 = CollectionsKt.single((List<? extends Object>) context.getParts());
                    Intrinsics.checkNotNull(objSingle2, "null cannot be cast to non-null type com.wangzan101.mika.core.model.Part.Text");
                    text = ((Part.Text) objSingle2).getText();
                    if (text != null) {
                        listDefinitions = agentLoop2.getTools().definitions();
                        if ((listDefinitions instanceof Collection) || !listDefinitions.isEmpty()) {
                            it = listDefinitions.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((ToolSpec) it.next()).getName(), HistoryReadKt.HISTORY_READ)) {
                                    text = Feedback.INSTANCE.format("history_hint", TuplesKt.to("turns", text));
                                    break;
                                }
                            }
                        }
                    } else {
                        text = null;
                    }
                } else {
                    text = null;
                }
                listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{ProfileContext.INSTANCE.render(agentLoop2.getProfileSnapshot$core()), loopOpening3.getMemoryMessage()});
                if (listListOfNotNull.isEmpty()) {
                    listListOfNotNull = null;
                }
                if (listListOfNotNull != null) {
                    strJoinToString$default = CollectionsKt.joinToString$default(listListOfNotNull, "\n\n", null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                observed = agentLoop2.getObserved();
                deskNote = agentLoop2.getDeskNote();
                if (agentLoop2.getKnowledge() != null) {
                    c12411.L$0 = agentLoop2;
                    c12411.L$1 = loopOpening3;
                    c12411.L$2 = map;
                    c12411.L$3 = list;
                    c12411.L$4 = strIndex;
                    c12411.L$5 = ctx;
                    c12411.L$6 = task;
                    c12411.L$7 = text;
                    c12411.L$8 = strJoinToString$default;
                    c12411.L$9 = observed;
                    c12411.L$10 = deskNote;
                    c12411.label = 2;
                    objChannelLine = channelLine(agentLoop2, list, c12411);
                    if (objChannelLine == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str8 = strJoinToString$default;
                    str9 = deskNote;
                    str10 = text;
                    objInvoke = objChannelLine;
                    agentLoop3 = agentLoop2;
                    str11 = observed;
                } else {
                    str = text;
                    str2 = strJoinToString$default;
                    str3 = observed;
                    str4 = task;
                    str5 = strIndex;
                    list2 = list;
                    str6 = deskNote;
                    str7 = null;
                    contextBuilder = ctx;
                }
                String str13 = GuideCatalogKt.toolsNote(agentLoop2.getTools().scriptsOffered());
                boolean deepLinks2 = agentLoop2.getFlags().getDeepLinks();
                screen = loopOpening3.getScreen();
                if (screen != null) {
                    listEmptyList3 = screen.getImages();
                } else {
                    listEmptyList3 = null;
                }
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt.emptyList();
                }
                List<Part> list4 = listEmptyList3;
                screen2 = loopOpening3.getScreen();
                if (screen2 != null) {
                    details = screen2.getDetails();
                } else {
                    details = null;
                }
                if (details == null) {
                    listEmptyList4 = CollectionsKt.emptyList();
                } else {
                    listEmptyList4 = details;
                }
                start = contextBuilder.start(str4, str, str2, str3, str6, str7, list2, str13, deepLinks2, str5, list4, listEmptyList4);
                List mutableList2 = CollectionsKt.toMutableList((Collection) start.getMessages());
                observed2 = agentLoop2.getObserved();
                if (observed2 != null) {
                    agentLoop2.emit$core(new RunEvent.State(agentLoop2.now$core(), ObservedContext.RUN_STATE, String.valueOf(observed2.length())));
                }
                List<KnowledgeEntry> knowledge3 = start.getKnowledge();
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (((KnowledgeEntry) obj).getTrial()) {
                        arrayList.add(obj);
                    }
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    agentLoop2.emit$core(new RunEvent.State(agentLoop2.now$core(), "knowledge_trial_used", ((KnowledgeEntry) it2.next()).getName()));
                }
                if (agentLoop2.getFlags().getDeepLinks()) {
                    while (r0.hasNext()) {
                        if (!knowledgeEntry.getLinks().isEmpty()) {
                            agentLoop2.getTools().allowLinks(knowledgeEntry.getLinks());
                        }
                    }
                }
                return new AgentLoop.LoopHistory(mutableList2, map);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str9 = (String) c12411.L$10;
            str11 = (String) c12411.L$9;
            str8 = (String) c12411.L$8;
            str10 = (String) c12411.L$7;
            task = (String) c12411.L$6;
            ctx = (ContextBuilder) c12411.L$5;
            strIndex = (String) c12411.L$4;
            list = (List) c12411.L$3;
            map = (Map) c12411.L$2;
            loopOpening3 = (AgentLoop.LoopOpening) c12411.L$1;
            agentLoop3 = (AgentLoop) c12411.L$0;
            ResultKt.throwOnFailure(objInvoke);
            str7 = (String) objInvoke;
            str6 = str9;
            str3 = str11;
            str2 = str8;
            str = str10;
            str4 = task;
            contextBuilder = ctx;
            str5 = strIndex;
            list2 = list;
            agentLoop2 = agentLoop3;
            String str14 = GuideCatalogKt.toolsNote(agentLoop2.getTools().scriptsOffered());
            boolean deepLinks3 = agentLoop2.getFlags().getDeepLinks();
            screen = loopOpening3.getScreen();
            if (screen != null) {
                listEmptyList3 = screen.getImages();
            } else {
                listEmptyList3 = null;
            }
            if (listEmptyList3 == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            List<Part> list5 = listEmptyList3;
            screen2 = loopOpening3.getScreen();
            if (screen2 != null) {
                details = screen2.getDetails();
            } else {
                details = null;
            }
            if (details == null) {
                listEmptyList4 = CollectionsKt.emptyList();
            } else {
                listEmptyList4 = details;
            }
            start = contextBuilder.start(str4, str, str2, str3, str6, str7, list2, str14, deepLinks3, str5, list5, listEmptyList4);
            List mutableList3 = CollectionsKt.toMutableList((Collection) start.getMessages());
            observed2 = agentLoop2.getObserved();
            if (observed2 != null) {
                agentLoop2.emit$core(new RunEvent.State(agentLoop2.now$core(), ObservedContext.RUN_STATE, String.valueOf(observed2.length())));
            }
            List<KnowledgeEntry> knowledge4 = start.getKnowledge();
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                if (((KnowledgeEntry) obj).getTrial()) {
                    arrayList.add(obj);
                }
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                agentLoop2.emit$core(new RunEvent.State(agentLoop2.now$core(), "knowledge_trial_used", ((KnowledgeEntry) it2.next()).getName()));
            }
            if (agentLoop2.getFlags().getDeepLinks()) {
                while (r0.hasNext()) {
                    if (!knowledgeEntry.getLinks().isEmpty()) {
                        agentLoop2.getTools().allowLinks(knowledgeEntry.getLinks());
                    }
                }
            }
            return new AgentLoop.LoopHistory(mutableList3, map);
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object injectKnowledge(AgentLoop agentLoop, List<Message> list, KnowledgeEntry knowledgeEntry, String str, Continuation<? super Unit> continuation) {
        C12401 c12401;
        AgentLoop agentLoop2;
        ScreenGraph screenGraph;
        if (continuation instanceof C12401) {
            c12401 = (C12401) continuation;
            if ((c12401.label & Integer.MIN_VALUE) != 0) {
                c12401.label -= Integer.MIN_VALUE;
            } else {
                c12401 = new C12401(continuation);
            }
        } else {
            c12401 = new C12401(continuation);
        }
        Object objPeek = c12401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12401.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            Message messageKnowledge = agentLoop.getCtx().knowledge(knowledgeEntry, GuideCatalogKt.toolsNote(agentLoop.getTools().scriptsOffered()), agentLoop.getFlags().getDeepLinks());
            if (messageKnowledge != null) {
                if (agentLoop.getFlags().getDeepLinks()) {
                    Intrinsics.checkNotNull(knowledgeEntry);
                    if (!knowledgeEntry.getLinks().isEmpty()) {
                        agentLoop.getTools().allowLinks(knowledgeEntry.getLinks());
                    }
                }
                list.add(messageKnowledge);
                if (knowledgeEntry != null && knowledgeEntry.getTrial()) {
                    agentLoop.emit$core(new RunEvent.State(agentLoop.now$core(), "knowledge_trial_used", knowledgeEntry.getName()));
                }
            }
            if (str == null || agentLoop.getScreenMaps() == null || !agentLoop.getCtx().firstScreenMapAttempt(str)) {
                return Unit.INSTANCE;
            }
            ScreenGraph screenGraphLoad = agentLoop.getScreenMaps().load(str);
            if (screenGraphLoad == null || screenGraphLoad.getNodes().isEmpty()) {
                return Unit.INSTANCE;
            }
            Interfaces interfaces = ScreenContextKt.getInterfaces(agentLoop.getTools());
            c12401.L$0 = agentLoop;
            c12401.L$1 = list;
            c12401.L$2 = str;
            c12401.L$3 = screenGraphLoad;
            c12401.label = 1;
            objPeek = interfaces.peek(c12401);
            if (objPeek == coroutine_suspended) {
                return coroutine_suspended;
            }
            agentLoop2 = agentLoop;
            screenGraph = screenGraphLoad;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            screenGraph = (ScreenGraph) c12401.L$3;
            str = (String) c12401.L$2;
            list = (List) c12401.L$1;
            agentLoop2 = (AgentLoop) c12401.L$0;
            ResultKt.throwOnFailure(objPeek);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        String strRenderMapFor = ScreenMapRender.INSTANCE.renderMapFor(screenGraph, screenSnapshot != null ? CollectionsKt.toSet(RouteAnchors.INSTANCE.texts(screenSnapshot)) : null);
        if (strRenderMapFor != null) {
            list.add(agentLoop2.getCtx().screenMap(str, strRenderMapFor));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object appendRuntimeState(AgentLoop agentLoop, List<Message> list, Place place, Map<String, String> map, int i, String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        List<Message> list2;
        int i2;
        String str2;
        AgentLoop agentLoop2;
        String str3;
        Map<String, String> map2;
        Place place2;
        String str4;
        TaskStages stages;
        String strHint$core;
        List listListOfNotNull;
        Part.Text textRuntimeState;
        Message message;
        String name;
        Place place3 = place;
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
        Object objPlaceMode = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objPlaceMode);
            if ((place3 != null ? place.getKind() : null) == PlaceKind.Site) {
                ToolDispatcher tools = agentLoop.getTools();
                anonymousClass1.L$0 = agentLoop;
                list2 = list;
                anonymousClass1.L$1 = list2;
                anonymousClass1.L$2 = place3;
                anonymousClass1.L$3 = map;
                str2 = str;
                anonymousClass1.L$4 = str2;
                i2 = i;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 1;
                objPlaceMode = tools.placeMode(anonymousClass1);
                if (objPlaceMode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentLoop2 = agentLoop;
                map2 = map;
            } else {
                list2 = list;
                i2 = i;
                str2 = str;
                agentLoop2 = agentLoop;
                str3 = null;
                map2 = map;
            }
            int i4 = i2;
            String str5 = str2;
            place2 = place3;
            ContextBuilder ctx = agentLoop2.getCtx();
            if (place2 != null || (name = place2.getName()) == null) {
                str4 = null;
            } else {
                str4 = map2.get(name);
            }
            int maxSteps = agentLoop2.getMaxSteps();
            long jNow$core = agentLoop2.now$core();
            String latestWords = agentLoop2.getLatestWords();
            String[] strArr = new String[2];
            strArr[0] = str5;
            stages = agentLoop2.getStages();
            if (stages != null) {
                strHint$core = stages.hint$core();
            } else {
                strHint$core = null;
            }
            strArr[1] = strHint$core;
            listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
            if (listListOfNotNull.isEmpty()) {
                listListOfNotNull = null;
            }
            textRuntimeState = ctx.runtimeState(place2, str4, str3, i4, maxSteps, jNow$core, latestWords, listListOfNotNull != null ? CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.LF, null, null, 0, null, null, 62, null) : null);
            message = (Message) CollectionsKt.lastOrNull((List) list2);
            if (message != null || message.getRole() == Role.Assistant) {
                list2.add(new Message(Role.User, CollectionsKt.listOf(textRuntimeState), Author.Mika, false, 8, null));
            } else {
                list2.set(CollectionsKt.getLastIndex(list2), Message.copy$default(message, null, CollectionsKt.plus((Collection<? extends Part.Text>) message.getParts(), textRuntimeState), null, false, 13, null));
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i5 = anonymousClass1.I$0;
        String str6 = (String) anonymousClass1.L$4;
        map2 = (Map) anonymousClass1.L$3;
        Place place4 = (Place) anonymousClass1.L$2;
        List<Message> list3 = (List) anonymousClass1.L$1;
        agentLoop2 = (AgentLoop) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objPlaceMode);
        i2 = i5;
        str2 = str6;
        place3 = place4;
        list2 = list3;
        str3 = (String) objPlaceMode;
        int i6 = i2;
        String str7 = str2;
        place2 = place3;
        ContextBuilder ctx2 = agentLoop2.getCtx();
        if (place2 != null) {
            str4 = null;
        } else {
            str4 = null;
        }
        int maxSteps2 = agentLoop2.getMaxSteps();
        long jNow$core2 = agentLoop2.now$core();
        String latestWords2 = agentLoop2.getLatestWords();
        String[] strArr2 = new String[2];
        strArr2[0] = str7;
        stages = agentLoop2.getStages();
        if (stages != null) {
            strHint$core = stages.hint$core();
        } else {
            strHint$core = null;
        }
        strArr2[1] = strHint$core;
        listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr2);
        if (listListOfNotNull.isEmpty()) {
            listListOfNotNull = null;
        }
        textRuntimeState = ctx2.runtimeState(place2, str4, str3, i6, maxSteps2, jNow$core2, latestWords2, listListOfNotNull != null ? CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.LF, null, null, 0, null, null, 62, null) : null);
        message = (Message) CollectionsKt.lastOrNull((List) list2);
        if (message != null) {
            list2.add(new Message(Role.User, CollectionsKt.listOf(textRuntimeState), Author.Mika, false, 8, null));
        } else {
            list2.add(new Message(Role.User, CollectionsKt.listOf(textRuntimeState), Author.Mika, false, 8, null));
        }
        return Unit.INSTANCE;
    }

    public static final String ownWords(AgentLoop agentLoop, String raw, UserScreenTurns.Rendered rendered) {
        String words;
        Intrinsics.checkNotNullParameter(agentLoop, "<this>");
        Intrinsics.checkNotNullParameter(raw, "raw");
        UserWords userWords = UserWords.INSTANCE;
        if (rendered != null && (words = rendered.getWords()) != null) {
            raw = words;
        }
        return userWords.typed(raw, agentLoop.getTools());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object channelLine(AgentLoop agentLoop, List<KnowledgeEntry> list, Continuation<? super String> continuation) {
        C12391 c12391;
        if (continuation instanceof C12391) {
            c12391 = (C12391) continuation;
            if ((c12391.label & Integer.MIN_VALUE) != 0) {
                c12391.label -= Integer.MIN_VALUE;
            } else {
                c12391 = new C12391(continuation);
            }
        } else {
            c12391 = new C12391(continuation);
        }
        Object objInvoke = c12391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12391.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Function1<Continuation<? super ChannelFacts>, Object> channelFacts$core = agentLoop.getChannelFacts$core();
                if (channelFacts$core == null) {
                    return null;
                }
                c12391.L$0 = agentLoop;
                c12391.L$1 = list;
                c12391.label = 1;
                objInvoke = channelFacts$core.invoke(c12391);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c12391.L$1;
                agentLoop = (AgentLoop) c12391.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            return ChannelAdvisor.INSTANCE.line(list, agentLoop.getTools().getSkillCatalog$core(), (ChannelFacts) objInvoke);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Object appendSteers(AgentLoop agentLoop, List<Message> list, RunInbox runInbox, Continuation<? super Boolean> continuation) {
        List<RunInbox.UserSteer> listTakeSteers$core = runInbox != null ? runInbox.takeSteers$core() : null;
        if (listTakeSteers$core == null) {
            listTakeSteers$core = CollectionsKt.emptyList();
        }
        return appendSteers(agentLoop, list, listTakeSteers$core, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:41:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x0117 A[LOOP:0: B:44:0x0111->B:46:0x0117, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x013b  */
    /* JADX WARN: Code duplicated, block: B:51:0x013f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0084 -> B:23:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009c -> B:25:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x0061
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object appendSteers(com.wangzan101.mika.core.agent.AgentLoop r20, java.util.List<com.wangzan101.mika.core.model.Message> r21, java.util.List<com.wangzan101.mika.core.run.RunInbox.UserSteer> r22, kotlin.coroutines.Continuation<? super java.lang.Boolean> r23) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.AgentLoopPrepKt.appendSteers(com.wangzan101.mika.core.agent.AgentLoop, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
