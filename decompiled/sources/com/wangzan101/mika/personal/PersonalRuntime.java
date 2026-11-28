package com.wangzan101.mika.personal;

import android.graphics.Bitmap;
import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.capsule.CapsulePreviewKt;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.personal.PersonalAgent;
import com.wangzan101.mika.core.personal.PersonalState;
import com.wangzan101.mika.core.personal.PersonalSystemException;
import com.wangzan101.mika.core.personal.PersonalTask;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.RunPhase;
import com.wangzan101.mika.core.run.StoredRun;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: PersonalRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0013\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010 \u001a\u00020!J#\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0000¢\u0006\u0002\b+J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020-0)2\u0006\u0010.\u001a\u00020*H\u0080@¢\u0006\u0004\b/\u00100J\u0016\u00101\u001a\u00020!2\u0006\u00102\u001a\u000203H\u0082@¢\u0006\u0002\u00104J\u0016\u00107\u001a\u00020!2\u0006\u00108\u001a\u00020*H\u0086@¢\u0006\u0002\u00100J\u000e\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020*J\b\u0010;\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001d8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/personal/PersonalRuntime;", "", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "<init>", "(Lcom/wangzan101/mika/MikaApp;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "store", "Lcom/wangzan101/mika/personal/FilePersonalStore;", "getStore", "()Lcom/wangzan101/mika/personal/FilePersonalStore;", "replays", "Lcom/wangzan101/mika/personal/PersonalReplayStore;", "getReplays", "()Lcom/wangzan101/mika/personal/PersonalReplayStore;", "replays$delegate", "Lkotlin/Lazy;", "actions", "com/wangzan101/mika/personal/PersonalRuntime$actions$1", "Lcom/wangzan101/mika/personal/PersonalRuntime$actions$1;", "agent", "Lcom/wangzan101/mika/core/personal/PersonalAgent;", "getAgent", "()Lcom/wangzan101/mika/core/personal/PersonalAgent;", "_error", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "error", "Lkotlinx/coroutines/flow/StateFlow;", "getError", "()Lkotlinx/coroutines/flow/StateFlow;", "clearError", "", "state", "Lcom/wangzan101/mika/core/personal/PersonalState;", "getState", "phonePreview", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/personal/PersonalPhonePreview;", "conversationIds", "", "", "phonePreview$app_release", "replayFrames", "Lcom/wangzan101/mika/personal/PersonalReplayFrame;", TerminalActivity.EXTRA_CONVERSATION, "replayFrames$app_release", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "record", "run", "Lcom/wangzan101/mika/task/TaskRun;", "(Lcom/wangzan101/mika/task/TaskRun;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submit", "Lkotlinx/coroutines/sync/Mutex;", "send", "text", "stop", "id", "refresh", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonalRuntime {
    public static final int $stable = 8;
    private final MutableStateFlow<Throwable> _error;
    private final PersonalRuntime$actions$1 actions;
    private final PersonalAgent agent;
    private final MikaApp app;
    private final StateFlow<Throwable> error;

    /* JADX INFO: renamed from: replays$delegate, reason: from kotlin metadata */
    private final Lazy replays;
    private final CoroutineScope scope;
    private final FilePersonalStore store;
    private final Mutex submit;

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$record$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PersonalRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime", f = "PersonalRuntime.kt", i = {0}, l = {145}, m = "record", n = {"id"}, s = {"L$0"})
    static final class C15581 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15581(Continuation<? super C15581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PersonalRuntime.this.record(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$send$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PersonalRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime", f = "PersonalRuntime.kt", i = {0, 0, 1}, l = {232, TarConstants.LF_OFFSET}, m = "send", n = {"text", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C15601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15601(Continuation<? super C15601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PersonalRuntime.this.send(null, this);
        }
    }

    public PersonalRuntime(MikaApp app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.app = app;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.scope = CoroutineScope;
        FilePersonalStore filePersonalStore = new FilePersonalStore(new File(app.getFilesDir(), "personal/main-v1.json"));
        this.store = filePersonalStore;
        this.replays = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.personal.PersonalRuntime$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PersonalRuntime.replays_delegate$lambda$0(this.f$0);
            }
        });
        PersonalRuntime$actions$1 personalRuntime$actions$1 = new PersonalRuntime$actions$1(this);
        this.actions = personalRuntime$actions$1;
        this.agent = new PersonalAgent(filePersonalStore, CoroutineScope, new Function0() { // from class: com.wangzan101.mika.personal.PersonalRuntime$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PersonalRuntime.agent$lambda$1(this.f$0);
            }
        }, personalRuntime$actions$1, null, null, 48, null);
        MutableStateFlow<Throwable> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._error = MutableStateFlow;
        this.error = FlowKt.asStateFlow(MutableStateFlow);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass2(null), 3, null);
        this.submit = MutexKt.Mutex$default(false, 1, null);
    }

    public final FilePersonalStore getStore() {
        return this.store;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PersonalReplayStore getReplays() {
        return (PersonalReplayStore) this.replays.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalReplayStore replays_delegate$lambda$0(PersonalRuntime personalRuntime) {
        return new PersonalReplayStore(new File(personalRuntime.app.getFilesDir(), "personal/replays"), 0L, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatModel agent$lambda$1(PersonalRuntime personalRuntime) {
        return personalRuntime.app.getTasks().getModelFactory().invoke(personalRuntime.app, ModelSession.m7749boximpl(ModelSession.INSTANCE.m7757ofL69QZhE("personal-main")));
    }

    public final PersonalAgent getAgent() {
        return this.agent;
    }

    public final StateFlow<Throwable> getError() {
        return this.error;
    }

    public final void clearError() {
        this._error.setValue(null);
    }

    public final StateFlow<PersonalState> getState() {
        return this.agent.getState();
    }

    public final Flow<PersonalPhonePreview> phonePreview$app_release(List<String> conversationIds) {
        Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
        return FlowKt.transformLatest(this.app.getTaskState().getRuns(), new PersonalRuntime$phonePreview$$inlined$flatMapLatest$1(null, conversationIds));
    }

    public final Object replayFrames$app_release(String str, Continuation<? super List<PersonalReplayFrame>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new PersonalRuntime$replayFrames$2(this, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$1, reason: invalid class name */
    /* JADX INFO: compiled from: PersonalRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$1", f = "PersonalRuntime.kt", i = {0}, l = {123}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PersonalRuntime.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            long j;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (CoroutineScopeKt.isActive(coroutineScope)) {
                try {
                    PersonalRuntime.this.refresh();
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    Log.w("PersonalAgent", "task refresh failed", e2);
                }
                List<PersonalTask> tasks = PersonalRuntime.this.getState().getValue().getTasks();
                if (!(tasks instanceof Collection) || !tasks.isEmpty()) {
                    Iterator<T> it = tasks.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            j = 5000;
                            break;
                        }
                        if (!((PersonalTask) it.next()).getTerminal()) {
                            j = 900;
                            break;
                        }
                    }
                } else {
                    j = 5000;
                    break;
                }
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$2, reason: invalid class name */
    /* JADX INFO: compiled from: PersonalRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$2", f = "PersonalRuntime.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PersonalRuntime.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                final StateFlow<PersonalState> state = PersonalRuntime.this.getState();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<Set<String>>() { // from class: com.wangzan101.mika.personal.PersonalRuntime$2$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Set<String>> flowCollector, Continuation continuation) {
                        Object objCollect = state.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$2$invokeSuspend$$inlined$map$1$2", f = "PersonalRuntime.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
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
                                List<PersonalTask> tasks = ((PersonalState) obj).getTasks();
                                ArrayList arrayList = new ArrayList();
                                for (T t : tasks) {
                                    if (!((PersonalTask) t).getTerminal()) {
                                        arrayList.add(t);
                                    }
                                }
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                Iterator<T> it = arrayList.iterator();
                                while (it.hasNext()) {
                                    linkedHashSet.add(((PersonalTask) it.next()).getConversationId());
                                }
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(linkedHashSet, anonymousClass1) == coroutine_suspended) {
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
                });
                this.label = 1;
                if (FlowKt.distinctUntilChanged(FlowKt.combine(PersonalRuntime.this.app.getTaskState().getRuns(), flowDistinctUntilChanged, new AnonymousClass1(null))).collect(new C02112(linkedHashMap, PersonalRuntime.this), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PersonalRuntime.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/task/TaskRun;", "runs", "ids", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$2$1", f = "PersonalRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<List<? extends TaskRun>, Set<String>, Continuation<? super List<? extends TaskRun>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(List<? extends TaskRun> list, Set<String> set, Continuation<? super List<? extends TaskRun>> continuation) {
                return invoke2((List<TaskRun>) list, set, (Continuation<? super List<TaskRun>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<TaskRun> list, Set<String> set, Continuation<? super List<TaskRun>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = set;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List list = (List) this.L$0;
                Set set = (Set) this.L$1;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (set.contains(((TaskRun) obj2).getConversationId())) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PersonalRuntime.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02112<T> implements FlowCollector {
            final /* synthetic */ Map<String, Job> $recordingJobs;
            final /* synthetic */ PersonalRuntime this$0;

            C02112(Map<String, Job> map, PersonalRuntime personalRuntime) {
                this.$recordingJobs = map;
                this.this$0 = personalRuntime;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((List<TaskRun>) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
            /* JADX WARN: Code duplicated, block: B:31:0x00c2 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
            /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
            /* JADX WARN: Code duplicated, block: B:42:0x00c6 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:47:0x00e6 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:49:0x00d0 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c3 -> B:33:0x00c4). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:32:0x00c3
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object emit(java.util.List<com.wangzan101.mika.task.TaskRun> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
                /*
                    Method dump skipped, instruction units count: 257
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.personal.PersonalRuntime.AnonymousClass2.C02112.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object record(final TaskRun taskRun, Continuation<? super Unit> continuation) throws Throwable {
        C15581 c15581;
        Throwable th;
        String str;
        if (continuation instanceof C15581) {
            c15581 = (C15581) continuation;
            if ((c15581.label & Integer.MIN_VALUE) != 0) {
                c15581.label -= Integer.MIN_VALUE;
            } else {
                c15581 = new C15581(continuation);
            }
        } else {
            c15581 = new C15581(continuation);
        }
        Object obj = c15581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15581.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c15581.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                getReplays().end(str);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                getReplays().end(str);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        final String conversationId = taskRun.getConversationId();
        getReplays().begin(conversationId);
        try {
            Flow flowPreviewFrames = CapsulePreviewKt.previewFrames(FlowKt.filterNotNull(taskRun.getPhoneFrames()), 500L, C15592.INSTANCE);
            FlowCollector flowCollector = new FlowCollector() { // from class: com.wangzan101.mika.personal.PersonalRuntime.record.3
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                    return emit((Bitmap) obj2, (Continuation<? super Unit>) continuation2);
                }

                public final Object emit(Bitmap bitmap, Continuation<? super Unit> continuation2) {
                    if (taskRun.getTakeoverStage().getValue() != Takeover.Stage.HandedOver && taskRun.getPhoneFrames().getValue() != null && !bitmap.isRecycled()) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        if (bitmap.compress(Bitmap.CompressFormat.JPEG, 55, byteArrayOutputStream)) {
                            PersonalReplayStore replays = this.getReplays();
                            String str2 = conversationId;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                            replays.append(str2, byteArray);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            c15581.L$0 = conversationId;
            c15581.label = 1;
            if (flowPreviewFrames.collect(flowCollector, c15581) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = conversationId;
            getReplays().end(str);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            str = conversationId;
            getReplays().end(str);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$record$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PersonalRuntime.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C15592 extends FunctionReferenceImpl implements Function2<Bitmap, Bitmap, Boolean> {
        public static final C15592 INSTANCE = new C15592();

        C15592() {
            super(2, CapsulePreviewKt.class, "sameFrame", "sameFrame(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Boolean invoke(Bitmap p0, Bitmap p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return Boolean.valueOf(CapsulePreviewKt.sameFrame(p0, p1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object send(String str, Continuation<? super Unit> continuation) throws Throwable {
        C15601 c15601;
        String str2;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof C15601) {
            c15601 = (C15601) continuation;
            if ((c15601.label & Integer.MIN_VALUE) != 0) {
                c15601.label -= Integer.MIN_VALUE;
            } else {
                c15601 = new C15601(continuation);
            }
        } else {
            c15601 = new C15601(continuation);
        }
        Object obj = c15601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c15601.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex3 = this.submit;
                c15601.L$0 = str;
                c15601.L$1 = mutex3;
                c15601.label = 1;
                if (mutex3.lock(null, c15601) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                mutex = mutex3;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c15601.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return unit;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                mutex = (Mutex) c15601.L$1;
                str2 = (String) c15601.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            PersonalRuntime$send$2$1 personalRuntime$send$2$1 = new PersonalRuntime$send$2$1(this, str2, null);
            c15601.L$0 = mutex;
            c15601.L$1 = null;
            c15601.label = 2;
            if (BuildersKt.withContext(io2, personalRuntime$send$2$1, c15601) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex2 = mutex;
            Unit unit2 = Unit.INSTANCE;
            mutex2.unlock(null);
            return unit2;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$stop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PersonalRuntime.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$stop$1", f = "PersonalRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15611(String str, Continuation<? super C15611> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15611 c15611 = PersonalRuntime.this.new C15611(this.$id, continuation);
            c15611.L$0 = obj;
            return c15611;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PersonalRuntime personalRuntime = PersonalRuntime.this;
            String str = this.$id;
            try {
                Result.Companion companion = Result.INSTANCE;
                Iterator<T> it = personalRuntime.getState().getValue().getTasks().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((PersonalTask) next).getId(), str));
                PersonalTask personalTask = (PersonalTask) next;
                if (personalTask != null) {
                    objM9749constructorimpl = Result.m9749constructorimpl(personalRuntime.actions.cancel(personalTask.getConversationId()));
                    PersonalRuntime personalRuntime2 = PersonalRuntime.this;
                    Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                    if (thM9752exceptionOrNullimpl != null) {
                        personalRuntime2._error.setValue(thM9752exceptionOrNullimpl);
                    }
                    return Unit.INSTANCE;
                }
                throw new PersonalSystemException("stop_not_ready", "任务还未就绪或已经结束，请查看任务详情。");
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void stop(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C15611(id, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x006e A[PHI: r7
  0x006e: PHI (r7v4 java.lang.String) = (r7v0 java.lang.String), (r7v1 java.lang.String) binds: [B:14:0x006c, B:20:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0076  */
    public final void refresh() {
        String str;
        Pair pair;
        StoredRun storedRunPrevious;
        StateFlow<TaskState> state;
        List<PersonalTask> tasks = getState().getValue().getTasks();
        ArrayList<PersonalTask> arrayList = new ArrayList();
        for (Object obj : tasks) {
            if (((PersonalTask) obj).getNeedsRefresh()) {
                arrayList.add(obj);
            }
        }
        for (PersonalTask personalTask : arrayList) {
            Turn turn = (Turn) CollectionsKt.lastOrNull((List) this.app.getConversations().turns(personalTask.getConversationId()));
            if (turn != null) {
                String status = turn.getStatus();
                String str2 = RemoteStatus.CANCELLED;
                if (Intrinsics.areEqual(status, RemoteStatus.CANCELLED)) {
                    str = str2;
                } else if (Intrinsics.areEqual(status, "failed")) {
                    str = "failed";
                } else {
                    str2 = "partial";
                    if (Intrinsics.areEqual(turn.getResult(), "partial")) {
                        str = str2;
                    } else if (Intrinsics.areEqual(turn.getResult(), "not_possible")) {
                        str = "failed";
                    } else {
                        str = "completed";
                    }
                }
                PersonalAgent.updateTask$default(this.agent, personalTask.getId(), str, null, turn.getOutcome(), null, turn.getOutcomeSystemType(), 20, null);
            } else {
                TaskRun taskRunRun = this.app.getTaskState().run(personalTask.getConversationId());
                String str3 = null;
                TaskState value = (taskRunRun == null || (state = taskRunRun.getState()) == null) ? null : state.getValue();
                if (value instanceof TaskState.Running) {
                    TaskState.Running running = (TaskState.Running) value;
                    String narration = running.getNarration();
                    if (narration == null && (narration = running.getReason()) == null) {
                        narration = running.getNote();
                    }
                    pair = TuplesKt.to("running", narration);
                } else if (value instanceof TaskState.WaitingInput) {
                    pair = TuplesKt.to("needs_you", ((TaskState.WaitingInput) value).getPrompt());
                } else if (value instanceof TaskState.WaitingConfirmation) {
                    pair = TuplesKt.to("needs_you", "需要你确认，点开任务处理");
                } else if (value instanceof TaskState.WaitingTakeover) {
                    pair = TuplesKt.to("needs_you", ((TaskState.WaitingTakeover) value).getMessage());
                } else if (value instanceof TaskState.Held) {
                    TaskState.Held held = (TaskState.Held) value;
                    pair = TuplesKt.to(held.getReason().getQueued() ? "queued" : RemoteStatus.PAUSED, held.getReason().getWhy());
                } else {
                    pair = value instanceof TaskState.Terminal ? TuplesKt.to("finishing", "正在保存结果") : TuplesKt.to("queued", "等待开始");
                }
                List<StoredRun> listAll = this.app.getRunStore().all();
                ListIterator<StoredRun> listIterator = listAll.listIterator(listAll.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        storedRunPrevious = null;
                        break;
                    }
                    storedRunPrevious = listIterator.previous();
                } while (!Intrinsics.areEqual(storedRunPrevious.getThreadId(), personalTask.getConversationId()));
                StoredRun storedRun = storedRunPrevious;
                if (taskRunRun == null) {
                    if (Intrinsics.areEqual(storedRun != null ? storedRun.getPhase() : null, RunPhase.Interrupted.INSTANCE)) {
                        PersonalAgent.updateTask$default(this.agent, personalTask.getId(), "failed", null, "上次运行中断了。已保留聊天与任务记录，你可以重新交代这件事。", null, "task_interrupted", 20, null);
                    }
                }
                if (taskRunRun == null) {
                    if (Intrinsics.areEqual(storedRun != null ? storedRun.getPhase() : null, RunPhase.Ended.INSTANCE) && storedRun.getReply() != null) {
                        PersonalAgent.updateTask$default(this.agent, personalTask.getId(), Intrinsics.areEqual((Object) storedRun.getRunSucceeded(), (Object) true) ? "completed" : "failed", null, storedRun.getReply(), null, null, 52, null);
                    }
                }
                PersonalAgent personalAgent = this.agent;
                String id = personalTask.getId();
                String str4 = (String) pair.getFirst();
                String str5 = (String) pair.getSecond();
                if (value instanceof TaskState.WaitingConfirmation) {
                    str3 = "wait_confirmation";
                } else if (value instanceof TaskState.Terminal) {
                    str3 = "saving";
                } else if (value == null || Intrinsics.areEqual(value, TaskState.Idle.INSTANCE)) {
                    str3 = "waiting";
                }
                PersonalAgent.updateTask$default(personalAgent, id, str4, str5, null, str3, null, 40, null);
            }
        }
    }
}
