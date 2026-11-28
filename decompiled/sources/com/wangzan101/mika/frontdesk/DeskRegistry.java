package com.wangzan101.mika.frontdesk;

import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.frontdesk.DeskBackground;
import com.wangzan101.mika.core.frontdesk.DeskBackgroundKt;
import com.wangzan101.mika.core.frontdesk.DeskLedger;
import com.wangzan101.mika.core.frontdesk.DeskSink;
import com.wangzan101.mika.core.frontdesk.DeskTaskEntry;
import com.wangzan101.mika.core.frontdesk.DeskTaskPort;
import com.wangzan101.mika.core.frontdesk.DeskToolExecutor;
import com.wangzan101.mika.core.frontdesk.DeskWords;
import com.wangzan101.mika.core.frontdesk.FrontDesk;
import com.wangzan101.mika.core.frontdesk.ReportPolicy;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DeskRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00014B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012$\u0010\b\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0011\u0010\u0015B\u0019\b\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0011\u0010\u0018J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\nJ\u0016\u0010#\u001a\u00020$2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020(2\u0006\u0010\"\u001a\u00020\nJ\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020/2\u0006\u0010\"\u001a\u00020\nJ\u0010\u00100\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\nH\u0002J\u0016\u00101\u001a\b\u0012\u0004\u0012\u000203022\u0006\u0010\"\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\b\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001e0\u001dj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001e`\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/wangzan101/mika/frontdesk/DeskRegistry;", "", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "tasks", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPort;", "sink", "Lcom/wangzan101/mika/core/frontdesk/DeskSink;", "memory", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "clock", "Lkotlin/Function0;", "", "context", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lcom/wangzan101/mika/core/frontdesk/DeskTaskPort;Lcom/wangzan101/mika/core/frontdesk/DeskSink;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/CoroutineContext;)V", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "(Lcom/wangzan101/mika/MikaApp;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lcom/wangzan101/mika/MikaApp;Lkotlinx/coroutines/CoroutineScope;)V", "Lkotlin/jvm/functions/Function2;", "root", "Lkotlinx/coroutines/CompletableJob;", "desks", "Ljava/util/HashMap;", "Lcom/wangzan101/mika/frontdesk/DeskRegistry$Desk;", "Lkotlin/collections/HashMap;", DeskTurn.STATUS, "Lcom/wangzan101/mika/core/frontdesk/FrontDesk;", TerminalActivity.EXTRA_CONVERSATION, "executor", "Lcom/wangzan101/mika/core/frontdesk/DeskToolExecutor;", "words", "Lcom/wangzan101/mika/core/frontdesk/DeskWords;", "background", "Lcom/wangzan101/mika/core/frontdesk/DeskBackground;", "reportsEnding", "", "runKey", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "forget", "", "entry", "restoredEntries", "", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskEntry;", "Desk", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskRegistry {
    public static final int $stable = 8;
    private final Function0<Long> clock;
    private final ConversationStore conversations;
    private final HashMap<String, Desk> desks;
    private final Function2<String, Continuation<? super String>, Object> memory;
    private final CompletableJob root;
    private final CoroutineScope scope;
    private final DeskSink sink;
    private final DeskTaskPort tasks;

    /* JADX WARN: Multi-variable type inference failed */
    public DeskRegistry(ConversationStore conversations, DeskTaskPort tasks, DeskSink sink, Function2<? super String, ? super Continuation<? super String>, ? extends Object> memory, Function0<Long> clock, CoroutineContext context) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(memory, "memory");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(context, "context");
        this.conversations = conversations;
        this.tasks = tasks;
        this.sink = sink;
        this.memory = memory;
        this.clock = clock;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.root = completableJobSupervisorJob$default;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(completableJobSupervisorJob$default.plus(context));
        this.scope = CoroutineScope;
        this.desks = new HashMap<>();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass12(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.DeskRegistry$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ DeskRegistry(ConversationStore conversationStore, DeskTaskPort deskTaskPort, DeskSink deskSink, Function2 function2, AnonymousClass1 anonymousClass1, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationStore, deskTaskPort, deskSink, function2, (i & 16) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 32) != 0 ? Dispatchers.getDefault() : coroutineDispatcher);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DeskRegistry(MikaApp app) {
        this(app, CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())));
        Intrinsics.checkNotNullParameter(app, "app");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private DeskRegistry(final MikaApp mikaApp, CoroutineScope coroutineScope) {
        ConversationStore conversations = mikaApp.getConversations();
        ConversationStore conversations2 = mikaApp.getConversations();
        final StateFlow<List<TaskRun>> runs = mikaApp.getTaskState().getRuns();
        Function0 function0 = null;
        CoroutineContext coroutineContext = null;
        this(conversations, new AppDeskTaskPort(conversations2, new Flow<List<? extends TaskRunDesk>>() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$special$$inlined$map$1

            /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.DeskRegistry$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ MikaApp $app$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.DeskRegistry$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.frontdesk.DeskRegistry$special$$inlined$map$1$2", f = "DeskRegistry.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, MikaApp mikaApp) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$app$inlined = mikaApp;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new TaskRunDesk(this.$app$inlined, (TaskRun) it.next()));
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends TaskRunDesk>> flowCollector, Continuation continuation) {
                Object objCollect = runs.collect(new AnonymousClass2(flowCollector, mikaApp), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeskRegistry._init_$lambda$3(mikaApp);
            }
        }, new Function3() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return DeskRegistry._init_$lambda$4(mikaApp, (String) obj, (String) obj2, (String) obj3);
            }
        }, new Function0() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(DeskRegistry._init_$lambda$5(mikaApp));
            }
        }, coroutineScope, new Function0() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeskRegistry._init_$lambda$6();
            }
        }, new Function0() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeskRegistry._init_$lambda$7();
            }
        }, 0L, 256, null), new DeskNotifier(mikaApp.getConversations(), new Function1() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskRegistry._init_$lambda$8(mikaApp, (DeskNotice) obj);
            }
        }), new AnonymousClass9(new AppDeskMemory(new Function0() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(DeskRegistry._init_$lambda$9(mikaApp));
            }
        }, new Function0() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeskRegistry._init_$lambda$11(mikaApp);
            }
        }, 0L, 4, null)), function0, coroutineContext, 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$3(MikaApp mikaApp) {
        List<TaskRun> value = mikaApp.getTaskState().getRuns().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(new TaskRunDesk(mikaApp, (TaskRun) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(MikaApp mikaApp, String words, String child, String str) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(child, "child");
        TaskService.INSTANCE.start(mikaApp, words, (16 & 4) != 0 ? null : child, (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _init_$lambda$5(MikaApp mikaApp) {
        return mikaApp.getTaskState().getParallelLimit().getValue().getMax();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$6() {
        return UiTextKt.tr(R.string.desk_task_not_started, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$7() {
        return UiTextKt.tr(R.string.task_interrupted, new Object[0]);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.DeskRegistry$9, reason: invalid class name */
    /* JADX INFO: compiled from: DeskRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements Function2<String, Continuation<? super String>, Object>, SuspendFunction {
        AnonymousClass9(Object obj) {
            super(2, obj, AppDeskMemory.class, "recall", "recall(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super String> continuation) {
            return ((AppDeskMemory) this.receiver).recall(str, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$8(MikaApp mikaApp, DeskNotice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DeskNotifier.INSTANCE.post(mikaApp, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$9(MikaApp mikaApp) {
        return mikaApp.getMemory().settings().getSwitches().getValue().getUseMemory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$11(MikaApp mikaApp) {
        MemoryStore memoryStoreStore = mikaApp.getMemory().store();
        memoryStoreStore.reloadIfNeeded();
        return memoryStoreStore.getItems().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeskRegistry.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/frontdesk/DeskRegistry$Desk;", "", DeskTurn.STATUS, "Lcom/wangzan101/mika/core/frontdesk/FrontDesk;", "ledger", "Lcom/wangzan101/mika/core/frontdesk/DeskLedger;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/wangzan101/mika/core/frontdesk/FrontDesk;Lcom/wangzan101/mika/core/frontdesk/DeskLedger;Lkotlinx/coroutines/CoroutineScope;)V", "getDesk", "()Lcom/wangzan101/mika/core/frontdesk/FrontDesk;", "getLedger", "()Lcom/wangzan101/mika/core/frontdesk/DeskLedger;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Desk {
        private final FrontDesk desk;
        private final DeskLedger ledger;
        private final CoroutineScope scope;

        public Desk(FrontDesk desk, DeskLedger ledger, CoroutineScope scope) {
            Intrinsics.checkNotNullParameter(desk, "desk");
            Intrinsics.checkNotNullParameter(ledger, "ledger");
            Intrinsics.checkNotNullParameter(scope, "scope");
            this.desk = desk;
            this.ledger = ledger;
            this.scope = scope;
        }

        public final FrontDesk getDesk() {
            return this.desk;
        }

        public final DeskLedger getLedger() {
            return this.ledger;
        }

        public final CoroutineScope getScope() {
            return this.scope;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.DeskRegistry$12, reason: invalid class name */
    /* JADX INFO: compiled from: DeskRegistry.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.frontdesk.DeskRegistry$12", f = "DeskRegistry.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass12 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass12(Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskRegistry.this.new AnonymousClass12(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass12) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.frontdesk.DeskRegistry$12$1, reason: invalid class name */
        /* JADX INFO: compiled from: DeskRegistry.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 implements FlowCollector, FunctionAdapter {
            final /* synthetic */ DeskRegistry $tmp0;

            AnonymousClass1(DeskRegistry deskRegistry) {
                this.$tmp0 = deskRegistry;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.$tmp0, DeskRegistry.class, "forget", "forget(Ljava/lang/String;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((String) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(String str, Continuation<? super Unit> continuation) {
                Object objInvokeSuspend$forget = AnonymousClass12.invokeSuspend$forget(this.$tmp0, str, continuation);
                return objInvokeSuspend$forget == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$forget : Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$forget(DeskRegistry deskRegistry, String str, Continuation continuation) {
            deskRegistry.forget(str);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DeskRegistry.this.conversations.getDeletions().collect(new AnonymousClass1(DeskRegistry.this), this) == coroutine_suspended) {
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

    public final FrontDesk desk(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return entry(conversationId).getDesk();
    }

    public final DeskToolExecutor executor(String conversationId, DeskWords words) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(words, "words");
        final Desk deskEntry = entry(conversationId);
        return new DeskToolExecutor(this.tasks, deskEntry.getLedger(), words, this.clock, conversationId, new Function1() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskRegistry.executor$lambda$12(deskEntry, (DeskTaskEntry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executor$lambda$12(Desk desk, DeskTaskEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        desk.getDesk().track(it.getTaskId(), it.getTitle());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List background$lambda$13(DeskRegistry deskRegistry, String str) {
        return deskRegistry.desk(str).getActive().getValue();
    }

    public final DeskBackground background(final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return DeskBackgroundKt.deskBackground(new Function0() { // from class: com.wangzan101.mika.frontdesk.DeskRegistry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeskRegistry.background$lambda$13(this.f$0, conversationId);
            }
        }, this.memory);
    }

    public final boolean reportsEnding(String runKey, TaskState end) {
        String strFollowedTaskOf;
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        Intrinsics.checkNotNullParameter(end, "end");
        boolean z = false;
        if (!(end instanceof TaskState.Terminal) || !ReportPolicy.INSTANCE.saysEnding((TaskState.Terminal) end) || (strFollowedTaskOf = this.tasks.followedTaskOf(runKey)) == null) {
            return false;
        }
        synchronized (this.desks) {
            Collection<Desk> collectionValues = this.desks.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Collection<Desk> collection = collectionValues;
            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    if (((Desk) it.next()).getDesk().tracks(strFollowedTaskOf)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    public final void forget(String conversationId) {
        Desk deskRemove;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        synchronized (this.desks) {
            deskRemove = this.desks.remove(conversationId);
        }
        if (deskRemove == null) {
            return;
        }
        CoroutineScopeKt.cancel$default(deskRemove.getScope(), null, 1, null);
    }

    private final Desk entry(String conversationId) {
        Desk desk;
        synchronized (this.desks) {
            desk = this.desks.get(conversationId);
        }
        if (desk != null) {
            return desk;
        }
        List<DeskTaskEntry> listRestoredEntries = restoredEntries(conversationId);
        synchronized (this.desks) {
            Desk desk2 = this.desks.get(conversationId);
            if (desk2 != null) {
                return desk2;
            }
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(this.scope.getCoroutineContext().plus(SupervisorKt.SupervisorJob((Job) this.root)));
            DeskLedger deskLedger = new DeskLedger();
            Desk desk3 = new Desk(new FrontDesk(conversationId, CoroutineScope, this.tasks, deskLedger, new ReportPolicy(this.clock, 0L, 2, null), this.sink, this.clock), deskLedger, CoroutineScope);
            this.desks.put(conversationId, desk3);
            desk3.getDesk().restore(listRestoredEntries);
            return desk3;
        }
    }

    private final List<DeskTaskEntry> restoredEntries(String conversationId) {
        long jLongValue;
        Long atMs;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Turn turn : this.conversations.turns(conversationId)) {
            Iterator<String> it = turn.getDeskTasks().iterator();
            while (it.hasNext()) {
                linkedHashMap.putIfAbsent(it.next(), turn);
            }
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            Turn turn2 = (Turn) entry.getValue();
            Turn turn3 = (Turn) CollectionsKt.firstOrNull((List) this.conversations.turns(str));
            String userText = turn3 != null ? turn3.getUserText() : null;
            if (userText == null) {
                userText = "";
            }
            String str2 = userText;
            String strTitle = this.conversations.title(str);
            if (strTitle == null) {
                String userText2 = str2;
                if (StringsKt.isBlank(userText2)) {
                    userText2 = turn2.getUserText();
                }
                strTitle = userText2;
            }
            String strTakeWhole = AppDeskTaskPortKt.takeWhole(strTitle, 40);
            if (turn3 == null || (atMs = turn3.getAtMs()) == null) {
                Long atMs2 = turn2.getAtMs();
                jLongValue = atMs2 != null ? atMs2.longValue() : 0L;
            } else {
                jLongValue = atMs.longValue();
            }
            arrayList.add(new DeskTaskEntry(str, strTakeWhole, str2, jLongValue));
        }
        return arrayList;
    }
}
