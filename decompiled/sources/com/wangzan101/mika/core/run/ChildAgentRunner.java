package com.wangzan101.mika.core.run;

import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: ChildRuns.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%BO\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011BK\b\u0016\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0012J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001fJ\u0015\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b#\u0010$R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0013\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u0014j\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/run/ChildAgentRunner;", "Lcom/wangzan101/mika/core/run/ChildRunHost;", "create", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/run/RunSpec;", "Lcom/wangzan101/mika/core/run/ResourceScope;", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "store", "Lcom/wangzan101/mika/core/run/ChildRunStore;", "ownerAlive", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/run/RunId;", "", "clock", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function2;Lcom/wangzan101/mika/core/run/ChildRunStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "(Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/run/ChildRunStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "active", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "spawn", "Lcom/wangzan101/mika/core/run/ChildResult;", "spec", "format", "", "(Lcom/wangzan101/mika/core/run/RunSpec;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runChild", "resources", "(Lcom/wangzan101/mika/core/run/RunSpec;Ljava/lang/String;Lcom/wangzan101/mika/core/run/ResourceScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelAll", "", "parent", "cancelAll-YFe6Kiw", "(Ljava/lang/String;)V", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAgentRunner implements ChildRunHost {
    private static final String INTERRUPTED = "interrupted";
    public static final int MAX_RESULT_CHARS = 4000;
    private final HashMap<RunId, Set<AgentLoop>> active;
    private final Function0<Long> clock;
    private final Function2<RunSpec, ResourceScope, AgentLoop> create;
    private final Function1<RunId, Boolean> ownerAlive;
    private final ChildRunStore store;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ChildAgentRunner$runChild$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ChildAgentRunner", f = "ChildRuns.kt", i = {0, 0, 0, 0, 0, 1, 1, 1}, l = {72, 97}, m = "runChild", n = {"spec", "format", "parent", "agent", TaskService.EXTRA_GOAL, "parent", "agent", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    static final class C14201 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C14201(Continuation<? super C14201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChildAgentRunner.this.runChild(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ChildAgentRunner$spawn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ChildAgentRunner", f = "ChildRuns.kt", i = {0}, l = {58, 60, 60}, m = "spawn", n = {"resources"}, s = {"L$0"})
    static final class C14221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14221(Continuation<? super C14221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChildAgentRunner.this.spawn(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChildAgentRunner(Function2<? super RunSpec, ? super ResourceScope, AgentLoop> create, ChildRunStore store, Function1<? super RunId, Boolean> ownerAlive, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(create, "create");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(ownerAlive, "ownerAlive");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.create = create;
        this.store = store;
        this.ownerAlive = ownerAlive;
        this.clock = clock;
        this.active = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ChildAgentRunner$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ ChildAgentRunner(Function2 function2, ChildRunStore childRunStore, AnonymousClass1 anonymousClass1, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((Function2<? super RunSpec, ? super ResourceScope, AgentLoop>) function2, childRunStore, (Function1<? super RunId, Boolean>) ((i & 4) != 0 ? new Function1<RunId, Boolean>() { // from class: com.wangzan101.mika.core.run.ChildAgentRunner.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(RunId runId) {
                return m7844invokeYFe6Kiw(runId.m7859unboximpl());
            }

            /* JADX INFO: renamed from: invoke-YFe6Kiw, reason: not valid java name */
            public final Boolean m7844invokeYFe6Kiw(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return true;
            }
        } : anonymousClass1), (Function0<Long>) ((i & 8) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ChildAgentRunner$4, reason: invalid class name */
    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ ChildAgentRunner(Function1 function1, ChildRunStore childRunStore, AnonymousClass3 anonymousClass3, AnonymousClass4 anonymousClass4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((Function1<? super RunSpec, AgentLoop>) function1, childRunStore, (Function1<? super RunId, Boolean>) ((i & 4) != 0 ? new Function1<RunId, Boolean>() { // from class: com.wangzan101.mika.core.run.ChildAgentRunner.3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(RunId runId) {
                return m7845invokeYFe6Kiw(runId.m7859unboximpl());
            }

            /* JADX INFO: renamed from: invoke-YFe6Kiw, reason: not valid java name */
            public final Boolean m7845invokeYFe6Kiw(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return true;
            }
        } : anonymousClass3), (Function0<Long>) ((i & 8) != 0 ? AnonymousClass4.INSTANCE : anonymousClass4));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChildAgentRunner(final Function1<? super RunSpec, AgentLoop> create, ChildRunStore store, Function1<? super RunId, Boolean> ownerAlive, Function0<Long> clock) {
        this((Function2<? super RunSpec, ? super ResourceScope, AgentLoop>) new Function2() { // from class: com.wangzan101.mika.core.run.ChildAgentRunner$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChildAgentRunner._init_$lambda$0(create, (RunSpec) obj, (ResourceScope) obj2);
            }
        }, store, ownerAlive, clock);
        Intrinsics.checkNotNullParameter(create, "create");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(ownerAlive, "ownerAlive");
        Intrinsics.checkNotNullParameter(clock, "clock");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentLoop _init_$lambda$0(Function1 function1, RunSpec spec, ResourceScope resourceScope) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(resourceScope, "<unused var>");
        return (AgentLoop) function1.invoke(spec);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.run.ChildRunHost
    public Object spawn(RunSpec runSpec, String str, Continuation<? super ChildResult> continuation) throws Throwable {
        C14221 c14221;
        ResourceScope resourceScope;
        ResourceScope resourceScope2;
        if (continuation instanceof C14221) {
            c14221 = (C14221) continuation;
            if ((c14221.label & Integer.MIN_VALUE) != 0) {
                c14221.label -= Integer.MIN_VALUE;
            } else {
                c14221 = new C14221(continuation);
            }
        } else {
            c14221 = new C14221(continuation);
        }
        Object obj = c14221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14221.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            resourceScope = new ResourceScope();
            try {
                c14221.L$0 = resourceScope;
                c14221.label = 1;
                Object objRunChild = runChild(runSpec, str, resourceScope, c14221);
                if (objRunChild == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRunChild;
                resourceScope2 = resourceScope;
                c14221.L$0 = obj;
                c14221.label = 2;
                if (resourceScope2.close(c14221) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return obj;
            } catch (Throwable th) {
                th = th;
                c14221.L$0 = th;
                c14221.label = 3;
                if (resourceScope.close(c14221) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th;
            }
        }
        if (i != 1) {
            if (i == 2) {
                Object obj2 = c14221.L$0;
                ResultKt.throwOnFailure(obj);
                return obj2;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Throwable th2 = (Throwable) c14221.L$0;
            ResultKt.throwOnFailure(obj);
            throw th2;
        }
        resourceScope2 = (ResourceScope) c14221.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            c14221.L$0 = obj;
            c14221.label = 2;
            if (resourceScope2.close(c14221) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return obj;
        } catch (Throwable th3) {
            resourceScope = resourceScope2;
            th = th3;
            c14221.L$0 = th;
            c14221.label = 3;
            if (resourceScope.close(c14221) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x023f A[Catch: all -> 0x0290, CancellationException -> 0x0294, TRY_ENTER, TRY_LEAVE, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0251 A[Catch: all -> 0x028d, TryCatch #8 {, blocks: (B:107:0x024d, B:109:0x0251, B:111:0x0257, B:113:0x025f, B:114:0x0266, B:116:0x026a, B:118:0x0270, B:120:0x0278, B:122:0x027e, B:124:0x0282, B:125:0x0286, B:126:0x0289), top: B:191:0x024d }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0256  */
    /* JADX WARN: Code duplicated, block: B:113:0x025f A[Catch: all -> 0x028d, TryCatch #8 {, blocks: (B:107:0x024d, B:109:0x0251, B:111:0x0257, B:113:0x025f, B:114:0x0266, B:116:0x026a, B:118:0x0270, B:120:0x0278, B:122:0x027e, B:124:0x0282, B:125:0x0286, B:126:0x0289), top: B:191:0x024d }] */
    /* JADX WARN: Code duplicated, block: B:116:0x026a A[Catch: all -> 0x028d, TryCatch #8 {, blocks: (B:107:0x024d, B:109:0x0251, B:111:0x0257, B:113:0x025f, B:114:0x0266, B:116:0x026a, B:118:0x0270, B:120:0x0278, B:122:0x027e, B:124:0x0282, B:125:0x0286, B:126:0x0289), top: B:191:0x024d }] */
    /* JADX WARN: Code duplicated, block: B:117:0x026f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0282 A[Catch: all -> 0x028d, TryCatch #8 {, blocks: (B:107:0x024d, B:109:0x0251, B:111:0x0257, B:113:0x025f, B:114:0x0266, B:116:0x026a, B:118:0x0270, B:120:0x0278, B:122:0x027e, B:124:0x0282, B:125:0x0286, B:126:0x0289), top: B:191:0x024d }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:141:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d2 A[Catch: all -> 0x030e, TryCatch #10 {, blocks: (B:147:0x02ce, B:149:0x02d2, B:151:0x02d8, B:153:0x02e0, B:154:0x02e7, B:156:0x02eb, B:158:0x02f1, B:160:0x02f9, B:162:0x02ff, B:164:0x0303, B:165:0x0307, B:166:0x030a), top: B:193:0x02ce }] */
    /* JADX WARN: Code duplicated, block: B:150:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e0 A[Catch: all -> 0x030e, TryCatch #10 {, blocks: (B:147:0x02ce, B:149:0x02d2, B:151:0x02d8, B:153:0x02e0, B:154:0x02e7, B:156:0x02eb, B:158:0x02f1, B:160:0x02f9, B:162:0x02ff, B:164:0x0303, B:165:0x0307, B:166:0x030a), top: B:193:0x02ce }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02eb A[Catch: all -> 0x030e, TryCatch #10 {, blocks: (B:147:0x02ce, B:149:0x02d2, B:151:0x02d8, B:153:0x02e0, B:154:0x02e7, B:156:0x02eb, B:158:0x02f1, B:160:0x02f9, B:162:0x02ff, B:164:0x0303, B:165:0x0307, B:166:0x030a), top: B:193:0x02ce }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:160:0x02f9 A[Catch: all -> 0x030e, TryCatch #10 {, blocks: (B:147:0x02ce, B:149:0x02d2, B:151:0x02d8, B:153:0x02e0, B:154:0x02e7, B:156:0x02eb, B:158:0x02f1, B:160:0x02f9, B:162:0x02ff, B:164:0x0303, B:165:0x0307, B:166:0x030a), top: B:193:0x02ce }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0303 A[Catch: all -> 0x030e, TryCatch #10 {, blocks: (B:147:0x02ce, B:149:0x02d2, B:151:0x02d8, B:153:0x02e0, B:154:0x02e7, B:156:0x02eb, B:158:0x02f1, B:160:0x02f9, B:162:0x02ff, B:164:0x0303, B:165:0x0307, B:166:0x030a), top: B:193:0x02ce }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x024d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x02ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0116 A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x011e A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0122 A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x012a A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:55:0x013b A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x013f A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0147 A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x014a A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0176 A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ba A[Catch: all -> 0x0290, CancellationException -> 0x0294, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cc A[Catch: all -> 0x0290, CancellationException -> 0x0294, TRY_LEAVE, TryCatch #11 {CancellationException -> 0x0294, all -> 0x0290, blocks: (B:43:0x0110, B:45:0x0116, B:53:0x0137, B:55:0x013b, B:61:0x014d, B:67:0x0170, B:69:0x0176, B:70:0x0189, B:72:0x01ba, B:74:0x01c0, B:76:0x01cc, B:104:0x023f, B:66:0x0166, B:57:0x013f, B:59:0x0147, B:60:0x014a, B:46:0x011e, B:48:0x0122, B:49:0x012a, B:63:0x0155), top: B:195:0x0110, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0200 A[Catch: all -> 0x023c, TryCatch #7 {, blocks: (B:79:0x01fc, B:81:0x0200, B:83:0x0206, B:85:0x020e, B:86:0x0215, B:88:0x0219, B:90:0x021f, B:92:0x0227, B:94:0x022d, B:96:0x0231, B:97:0x0235, B:98:0x0238), top: B:189:0x01fc }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0205  */
    /* JADX WARN: Code duplicated, block: B:85:0x020e A[Catch: all -> 0x023c, TryCatch #7 {, blocks: (B:79:0x01fc, B:81:0x0200, B:83:0x0206, B:85:0x020e, B:86:0x0215, B:88:0x0219, B:90:0x021f, B:92:0x0227, B:94:0x022d, B:96:0x0231, B:97:0x0235, B:98:0x0238), top: B:189:0x01fc }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0219 A[Catch: all -> 0x023c, TryCatch #7 {, blocks: (B:79:0x01fc, B:81:0x0200, B:83:0x0206, B:85:0x020e, B:86:0x0215, B:88:0x0219, B:90:0x021f, B:92:0x0227, B:94:0x022d, B:96:0x0231, B:97:0x0235, B:98:0x0238), top: B:189:0x01fc }] */
    /* JADX WARN: Code duplicated, block: B:89:0x021e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0231 A[Catch: all -> 0x023c, TryCatch #7 {, blocks: (B:79:0x01fc, B:81:0x0200, B:83:0x0206, B:85:0x020e, B:86:0x0215, B:88:0x0219, B:90:0x021f, B:92:0x0227, B:94:0x022d, B:96:0x0231, B:97:0x0235, B:98:0x0238), top: B:189:0x01fc }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final Object runChild(RunSpec runSpec, String str, ResourceScope resourceScope, Continuation<? super ChildResult> continuation) throws Throwable {
        C14201 c14201;
        ?? r3;
        RunId runIdM7853boximpl;
        Set<AgentLoop> set;
        RunId runIdM7853boximpl2;
        Set<AgentLoop> set2;
        AgentLoop agentLoop;
        String str2;
        String str3;
        RunSpec runSpec2;
        AgentLoop agentLoop2;
        String str4;
        String str5;
        String str6;
        NonCancellable nonCancellable;
        C14213 c14213;
        TaskState taskState;
        String reason;
        ChildPhase childPhase;
        ChildPhase childPhase2;
        Object objM9749constructorimpl;
        String strTake;
        Function1<RunId, Boolean> function1;
        RunId runIdM7853boximpl3;
        RunId runIdM7853boximpl4;
        Set<AgentLoop> set3;
        RunId runIdM7853boximpl5;
        Set<AgentLoop> set4;
        RunId runIdM7853boximpl6;
        Set<AgentLoop> set5;
        RunId runIdM7853boximpl7;
        Set<AgentLoop> set6;
        RunSpec runSpec3 = runSpec;
        if (continuation instanceof C14201) {
            c14201 = (C14201) continuation;
            r3 = c14201.label & Integer.MIN_VALUE;
            if (r3 != 0) {
                c14201.label -= Integer.MIN_VALUE;
            } else {
                c14201 = new C14201(continuation);
            }
        } else {
            c14201 = new C14201(continuation);
        }
        C14201 c14202 = c14201;
        Object objRun = c14202.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c14202.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(objRun);
                if (runSpec.m7865getParent2FQPHZM() == null || runSpec.getProvenance().getOrigin() != RunOrigin.Child) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                String strM7865getParent2FQPHZM = runSpec.m7865getParent2FQPHZM();
                AgentLoop agentLoopInvoke = this.create.invoke(runSpec3, resourceScope);
                String strTake2 = StringsKt.take(runSpec.getGoal(), 200);
                synchronized (this.active) {
                    HashMap<RunId, Set<AgentLoop>> map = this.active;
                    RunId runIdM7853boximpl8 = strM7865getParent2FQPHZM != null ? RunId.m7853boximpl(strM7865getParent2FQPHZM) : null;
                    LinkedHashSet linkedHashSet = map.get(runIdM7853boximpl8);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        map.put(runIdM7853boximpl8, linkedHashSet);
                    }
                    linkedHashSet.add(agentLoopInvoke);
                    Unit unit = Unit.INSTANCE;
                }
                try {
                    this.store.save(new ChildRecord(runSpec.m7864getIda2qh2mg(), strM7865getParent2FQPHZM, ChildPhase.Running, (String) null, this.clock.invoke().longValue(), strTake2, 8, (DefaultConstructorMarker) null));
                    RunInbox runInbox = new RunInbox();
                    c14202.L$0 = runSpec3;
                    c14202.L$1 = str;
                    c14202.L$2 = strM7865getParent2FQPHZM;
                    c14202.L$3 = agentLoopInvoke;
                    c14202.L$4 = strTake2;
                    c14202.label = 1;
                    objRun = agentLoopInvoke.run(runSpec3, runInbox, c14202);
                    if (objRun == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    agentLoop2 = agentLoopInvoke;
                    str4 = strTake2;
                    str5 = str;
                    str6 = strM7865getParent2FQPHZM;
                    taskState = (TaskState) objRun;
                    if (taskState instanceof TaskState.Succeeded) {
                        reason = ((TaskState.Succeeded) taskState).getAnswer();
                    } else if (taskState instanceof TaskState.Failed) {
                        reason = ((TaskState.Failed) taskState).getReason();
                    } else if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                        reason = INTERRUPTED;
                    } else {
                        reason = "no result";
                    }
                    if (taskState instanceof TaskState.Failed) {
                        childPhase = ChildPhase.Failed;
                    } else if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                        childPhase = ChildPhase.Interrupted;
                    } else {
                        childPhase = ChildPhase.Completed;
                    }
                    childPhase2 = childPhase;
                    if (Intrinsics.areEqual(str5, "json")) {
                        Result.Companion companion = Result.INSTANCE;
                        ChildAgentRunner childAgentRunner = this;
                        objM9749constructorimpl = Result.m9749constructorimpl(Json.INSTANCE.parseToJsonElement(reason));
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            reason = reason + "\n(the child run's JSON did not pass validation; the original text is kept)";
                        }
                    }
                    strTake = StringsKt.take(reason, 4000);
                    this.store.save(new ChildRecord(runSpec3.m7864getIda2qh2mg(), str6, childPhase2, strTake, this.clock.invoke().longValue(), str4));
                    function1 = this.ownerAlive;
                    if (str6 != null) {
                        runIdM7853boximpl3 = RunId.m7853boximpl(str6);
                    } else {
                        runIdM7853boximpl3 = null;
                    }
                    if (!function1.invoke(runIdM7853boximpl3).booleanValue()) {
                        ChildResult childResult = new ChildResult(runSpec3.m7864getIda2qh2mg(), childPhase2, reason, null);
                        synchronized (this.active) {
                            HashMap<RunId, Set<AgentLoop>> map2 = this.active;
                            if (str6 != null) {
                                runIdM7853boximpl4 = RunId.m7853boximpl(str6);
                            } else {
                                runIdM7853boximpl4 = null;
                            }
                            set3 = map2.get(runIdM7853boximpl4);
                            if (set3 != null) {
                                Boxing.boxBoolean(set3.remove(agentLoop2));
                            }
                            HashMap<RunId, Set<AgentLoop>> map3 = this.active;
                            if (str6 != null) {
                                runIdM7853boximpl5 = RunId.m7853boximpl(str6);
                            } else {
                                runIdM7853boximpl5 = null;
                            }
                            set4 = map3.get(runIdM7853boximpl5);
                            if (set4 != null) {
                                this.active.remove(str6 != null ? RunId.m7853boximpl(str6) : null);
                            }
                            Unit unit2 = Unit.INSTANCE;
                            return childResult;
                        }
                    }
                    this.store.save(new ChildRecord(runSpec3.m7864getIda2qh2mg(), str6, ChildPhase.Unknown, strTake, this.clock.invoke().longValue(), str4));
                    ChildResult childResult2 = new ChildResult(runSpec3.m7864getIda2qh2mg(), ChildPhase.Unknown, reason, null);
                    synchronized (this.active) {
                        HashMap<RunId, Set<AgentLoop>> map4 = this.active;
                        if (str6 != null) {
                            runIdM7853boximpl6 = RunId.m7853boximpl(str6);
                        } else {
                            runIdM7853boximpl6 = null;
                        }
                        set5 = map4.get(runIdM7853boximpl6);
                        if (set5 != null) {
                            Boxing.boxBoolean(set5.remove(agentLoop2));
                        }
                        HashMap<RunId, Set<AgentLoop>> map5 = this.active;
                        if (str6 != null) {
                            runIdM7853boximpl7 = RunId.m7853boximpl(str6);
                        } else {
                            runIdM7853boximpl7 = null;
                        }
                        set6 = map5.get(runIdM7853boximpl7);
                        if (set6 != null) {
                            this.active.remove(str6 != null ? RunId.m7853boximpl(str6) : null);
                        }
                        Unit unit3 = Unit.INSTANCE;
                        return childResult2;
                    }
                } catch (CancellationException e) {
                    e = e;
                    agentLoop = agentLoopInvoke;
                    str2 = strM7865getParent2FQPHZM;
                    str3 = strTake2;
                    runSpec2 = runSpec3;
                    nonCancellable = NonCancellable.INSTANCE;
                    c14213 = new C14213(runSpec2, str2, str3, null);
                    c14202.L$0 = str2;
                    c14202.L$1 = agentLoop;
                    c14202.L$2 = e;
                    c14202.L$3 = null;
                    c14202.L$4 = null;
                    c14202.label = 2;
                    if (BuildersKt.withContext(nonCancellable, c14213, c14202) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = agentLoop;
                    r3 = str2;
                    throw e;
                    synchronized (this.active) {
                        HashMap<RunId, Set<AgentLoop>> map6 = this.active;
                        if (r3 != 0) {
                            runIdM7853boximpl = RunId.m7853boximpl(r3);
                        } else {
                            runIdM7853boximpl = null;
                        }
                        set = map6.get(runIdM7853boximpl);
                        if (set != null) {
                            Boxing.boxBoolean(set.remove(r2));
                        }
                        HashMap<RunId, Set<AgentLoop>> map7 = this.active;
                        if (r3 != 0) {
                            runIdM7853boximpl2 = RunId.m7853boximpl(r3);
                        } else {
                            runIdM7853boximpl2 = null;
                        }
                        set2 = map7.get(runIdM7853boximpl2);
                        if (set2 != null) {
                            this.active.remove(r3 != 0 ? RunId.m7853boximpl(r3) : null);
                        }
                        Unit unit4 = Unit.INSTANCE;
                        throw th;
                    }
                }
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CancellationException cancellationException = (CancellationException) c14202.L$2;
                ResultKt.throwOnFailure(objRun);
                throw cancellationException;
            }
            String str7 = (String) c14202.L$4;
            AgentLoop agentLoop3 = (AgentLoop) c14202.L$3;
            String str8 = (String) c14202.L$2;
            str5 = (String) c14202.L$1;
            RunSpec runSpec4 = (RunSpec) c14202.L$0;
            try {
                ResultKt.throwOnFailure(objRun);
                str4 = str7;
                runSpec3 = runSpec4;
                str6 = str8;
                agentLoop2 = agentLoop3;
                try {
                    taskState = (TaskState) objRun;
                    if (taskState instanceof TaskState.Succeeded) {
                        reason = ((TaskState.Succeeded) taskState).getAnswer();
                    } else if (taskState instanceof TaskState.Failed) {
                        reason = ((TaskState.Failed) taskState).getReason();
                    } else if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                        reason = INTERRUPTED;
                    } else {
                        reason = "no result";
                    }
                    if (taskState instanceof TaskState.Failed) {
                        childPhase = ChildPhase.Failed;
                    } else if (Intrinsics.areEqual(taskState, TaskState.Cancelled.INSTANCE)) {
                        childPhase = ChildPhase.Interrupted;
                    } else {
                        childPhase = ChildPhase.Completed;
                    }
                    childPhase2 = childPhase;
                    if (Intrinsics.areEqual(str5, "json")) {
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            ChildAgentRunner childAgentRunner2 = this;
                            objM9749constructorimpl = Result.m9749constructorimpl(Json.INSTANCE.parseToJsonElement(reason));
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            reason = reason + "\n(the child run's JSON did not pass validation; the original text is kept)";
                        }
                    }
                    strTake = StringsKt.take(reason, 4000);
                    this.store.save(new ChildRecord(runSpec3.m7864getIda2qh2mg(), str6, childPhase2, strTake, this.clock.invoke().longValue(), str4));
                    function1 = this.ownerAlive;
                    if (str6 != null) {
                        runIdM7853boximpl3 = RunId.m7853boximpl(str6);
                    } else {
                        runIdM7853boximpl3 = null;
                    }
                    if (!function1.invoke(runIdM7853boximpl3).booleanValue()) {
                        ChildResult childResult3 = new ChildResult(runSpec3.m7864getIda2qh2mg(), childPhase2, reason, null);
                        synchronized (this.active) {
                            HashMap<RunId, Set<AgentLoop>> map8 = this.active;
                            if (str6 != null) {
                                runIdM7853boximpl4 = RunId.m7853boximpl(str6);
                            } else {
                                runIdM7853boximpl4 = null;
                            }
                            set3 = map8.get(runIdM7853boximpl4);
                            if (set3 != null) {
                                Boxing.boxBoolean(set3.remove(agentLoop2));
                            }
                            HashMap<RunId, Set<AgentLoop>> map9 = this.active;
                            if (str6 != null) {
                                runIdM7853boximpl5 = RunId.m7853boximpl(str6);
                            } else {
                                runIdM7853boximpl5 = null;
                            }
                            set4 = map9.get(runIdM7853boximpl5);
                            if (set4 != null && set4.isEmpty()) {
                                this.active.remove(str6 != null ? RunId.m7853boximpl(str6) : null);
                            }
                            Unit unit5 = Unit.INSTANCE;
                        }
                        return childResult3;
                    }
                    this.store.save(new ChildRecord(runSpec3.m7864getIda2qh2mg(), str6, ChildPhase.Unknown, strTake, this.clock.invoke().longValue(), str4));
                    ChildResult childResult4 = new ChildResult(runSpec3.m7864getIda2qh2mg(), ChildPhase.Unknown, reason, null);
                    synchronized (this.active) {
                        HashMap<RunId, Set<AgentLoop>> map10 = this.active;
                        if (str6 != null) {
                            runIdM7853boximpl6 = RunId.m7853boximpl(str6);
                        } else {
                            runIdM7853boximpl6 = null;
                        }
                        set5 = map10.get(runIdM7853boximpl6);
                        if (set5 != null) {
                            Boxing.boxBoolean(set5.remove(agentLoop2));
                        }
                        HashMap<RunId, Set<AgentLoop>> map11 = this.active;
                        if (str6 != null) {
                            runIdM7853boximpl7 = RunId.m7853boximpl(str6);
                        } else {
                            runIdM7853boximpl7 = null;
                        }
                        set6 = map11.get(runIdM7853boximpl7);
                        if (set6 != null && set6.isEmpty()) {
                            this.active.remove(str6 != null ? RunId.m7853boximpl(str6) : null);
                        }
                        Unit unit6 = Unit.INSTANCE;
                    }
                    return childResult4;
                } catch (CancellationException e2) {
                    e = e2;
                    agentLoop = agentLoop2;
                    str2 = str6;
                    runSpec2 = runSpec3;
                    str3 = str4;
                    try {
                        nonCancellable = NonCancellable.INSTANCE;
                        c14213 = new C14213(runSpec2, str2, str3, null);
                        c14202.L$0 = str2;
                        c14202.L$1 = agentLoop;
                        c14202.L$2 = e;
                        c14202.L$3 = null;
                        c14202.L$4 = null;
                        c14202.label = 2;
                        if (BuildersKt.withContext(nonCancellable, c14213, c14202) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        r2 = agentLoop;
                        r3 = str2;
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        r2 = agentLoop;
                        r3 = str2;
                    }
                    synchronized (this.active) {
                        HashMap<RunId, Set<AgentLoop>> map12 = this.active;
                        if (r3 != 0) {
                            runIdM7853boximpl = RunId.m7853boximpl(r3);
                        } else {
                            runIdM7853boximpl = null;
                        }
                        set = map12.get(runIdM7853boximpl);
                        if (set != null) {
                            Boxing.boxBoolean(set.remove(r2));
                        }
                        HashMap<RunId, Set<AgentLoop>> map13 = this.active;
                        if (r3 != 0) {
                            runIdM7853boximpl2 = RunId.m7853boximpl(r3);
                        } else {
                            runIdM7853boximpl2 = null;
                        }
                        set2 = map13.get(runIdM7853boximpl2);
                        if (set2 != null) {
                            this.active.remove(r3 != 0 ? RunId.m7853boximpl(r3) : null);
                        }
                        Unit unit7 = Unit.INSTANCE;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r2 = agentLoop2;
                    r3 = str6;
                }
            } catch (CancellationException e3) {
                e = e3;
                agentLoop = agentLoop3;
                str2 = str8;
                runSpec2 = runSpec4;
                str3 = str7;
                nonCancellable = NonCancellable.INSTANCE;
                c14213 = new C14213(runSpec2, str2, str3, null);
                c14202.L$0 = str2;
                c14202.L$1 = agentLoop;
                c14202.L$2 = e;
                c14202.L$3 = null;
                c14202.L$4 = null;
                c14202.label = 2;
                if (BuildersKt.withContext(nonCancellable, c14213, c14202) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r2 = agentLoop;
                r3 = str2;
                throw e;
                synchronized (this.active) {
                    HashMap<RunId, Set<AgentLoop>> map14 = this.active;
                    if (r3 != 0) {
                        runIdM7853boximpl = RunId.m7853boximpl(r3);
                    } else {
                        runIdM7853boximpl = null;
                    }
                    set = map14.get(runIdM7853boximpl);
                    if (set != null) {
                        Boxing.boxBoolean(set.remove(r2));
                    }
                    HashMap<RunId, Set<AgentLoop>> map15 = this.active;
                    if (r3 != 0) {
                        runIdM7853boximpl2 = RunId.m7853boximpl(r3);
                    } else {
                        runIdM7853boximpl2 = null;
                    }
                    set2 = map15.get(runIdM7853boximpl2);
                    if (set2 != null) {
                        this.active.remove(r3 != 0 ? RunId.m7853boximpl(r3) : null);
                    }
                    Unit unit8 = Unit.INSTANCE;
                    throw th;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
        synchronized (this.active) {
            HashMap<RunId, Set<AgentLoop>> map16 = this.active;
            if (r3 != 0) {
                runIdM7853boximpl = RunId.m7853boximpl(r3);
            } else {
                runIdM7853boximpl = null;
            }
            set = map16.get(runIdM7853boximpl);
            if (set != null) {
                Boxing.boxBoolean(set.remove(r2));
            }
            HashMap<RunId, Set<AgentLoop>> map17 = this.active;
            if (r3 != 0) {
                runIdM7853boximpl2 = RunId.m7853boximpl(r3);
            } else {
                runIdM7853boximpl2 = null;
            }
            set2 = map17.get(runIdM7853boximpl2);
            if (set2 != null && set2.isEmpty()) {
                this.active.remove(r3 != 0 ? RunId.m7853boximpl(r3) : null);
            }
            Unit unit9 = Unit.INSTANCE;
        }
        throw th;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ChildAgentRunner$runChild$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ChildAgentRunner$runChild$3", f = "ChildRuns.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14213 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $goal;
        final /* synthetic */ String $parent;
        final /* synthetic */ RunSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14213(RunSpec runSpec, String str, String str2, Continuation<? super C14213> continuation) {
            super(2, continuation);
            this.$spec = runSpec;
            this.$parent = str;
            this.$goal = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildAgentRunner.this.new C14213(this.$spec, this.$parent, this.$goal, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14213) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChildAgentRunner.this.store.save(new ChildRecord(this.$spec.m7864getIda2qh2mg(), this.$parent, ChildPhase.Interrupted, ChildAgentRunner.INTERRUPTED, ((Number) ChildAgentRunner.this.clock.invoke()).longValue(), this.$goal));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: cancelAll-YFe6Kiw, reason: not valid java name */
    public final void m7843cancelAllYFe6Kiw(String parent) {
        List list;
        Intrinsics.checkNotNullParameter(parent, "parent");
        synchronized (this.active) {
            Set<AgentLoop> set = this.active.get(RunId.m7853boximpl(parent));
            list = set != null ? CollectionsKt.toList(set) : null;
        }
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AgentLoop) it.next()).cancel();
        }
    }
}
