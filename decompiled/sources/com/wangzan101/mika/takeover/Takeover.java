package com.wangzan101.mika.takeover;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.tool.HandBack;
import com.wangzan101.mika.core.tool.HandBackOutcome;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: Takeover.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 O2\u00020\u0001:\u0003MNOBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u000201J\u001a\u00102\u001a\u00020\u001b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0002\u00104J\u001a\u00105\u001a\u00020\u001b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0002\u00104J\u001a\u00106\u001a\u00020\u001b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0002\u00104J\u0006\u00107\u001a\u00020\u001bJ\u0006\u00108\u001a\u00020\u001bJ\u001a\u0010<\u001a\u00020\u001b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0002\u00104J\u001a\u0010=\u001a\u00020\u001b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0002\u00104J\u000e\u0010>\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010?J\u0017\u0010@\u001a\u00020\u001b2\b\u00103\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0002\u0010AJ \u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020D2\b\u00103\u001a\u0004\u0018\u00010$H\u0082@¢\u0006\u0002\u0010EJ\u0016\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020DH\u0082@¢\u0006\u0002\u0010HJ\r\u0010I\u001a\u00020\nH\u0000¢\u0006\u0002\bJJ\u0010\u0010K\u001a\u00020\n2\u0006\u00100\u001a\u00020!H\u0002J\b\u0010L\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020$@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u00109\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006P"}, d2 = {"Lcom/wangzan101/mika/takeover/Takeover;", "", "port", "Lcom/wangzan101/mika/takeover/TakeoverPort;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "queue", "Lcom/wangzan101/mika/takeover/TakeoverQueue;", "remind", "Lkotlin/Function0;", "", MainScreenWatch.KEY_NOW, "", "<init>", "(Lcom/wangzan101/mika/takeover/TakeoverPort;Lkotlinx/coroutines/CoroutineScope;Lcom/wangzan101/mika/takeover/TakeoverQueue;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "_stage", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "stage", "Lkotlinx/coroutines/flow/StateFlow;", "getStage", "()Lkotlinx/coroutines/flow/StateFlow;", "_problem", "Lcom/wangzan101/mika/takeover/Takeover$Problem;", "problem", "getProblem", "handedOver", "", "getHandedOver", "()Z", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "current", "Lcom/wangzan101/mika/core/agent/TaskState$WaitingTakeover;", "answered", "value", "", "waitKey", "getWaitKey", "()I", "handedWeb", "handed", "handedPackage", "", "handedAt", "timer", "Lkotlinx/coroutines/Job;", "onState", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "handOver", "key", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handBack", "finishedMyself", "unmute", "muteBack", "handedOverPackage", "getHandedOverPackage", "()Ljava/lang/String;", "skip", "putAside", "cancel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keyMatches", "(Ljava/lang/Integer;)Z", "giveBack", "result", "Lcom/wangzan101/mika/core/tool/HandBack;", "(Lcom/wangzan101/mika/core/tool/HandBack;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "giveBackLocked", "given", "(Lcom/wangzan101/mika/core/tool/HandBack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reachedFront", "reachedFront$app_release", "armTimer", "stopTimer", "Stage", "Problem", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Takeover {
    private static final int MAIN_DISPLAY = 0;
    public static final long TAKEOVER_WAIT_TIMEOUT_MS = 900000;
    private final MutableStateFlow<Problem> _problem;
    private final MutableStateFlow<Stage> _stage;
    private volatile TaskState.WaitingTakeover answered;
    private volatile TaskState.WaitingTakeover current;
    private int handed;
    private long handedAt;
    private String handedPackage;
    private boolean handedWeb;
    private final Mutex mutex;
    private final Function0<Long> now;
    private final TakeoverPort port;
    private final StateFlow<Problem> problem;
    private final TakeoverQueue queue;
    private final Function0<Unit> remind;
    private final CoroutineScope scope;
    private final StateFlow<Stage> stage;
    private Job timer;
    private volatile int waitKey;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/takeover/Takeover$Problem;", "", "<init>", "(Ljava/lang/String;I)V", "MoveToMainFailed", "MoveBackFailed", "WebBusy", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Problem {
        MoveToMainFailed,
        MoveBackFailed,
        WebBusy;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Problem> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/takeover/Takeover$Stage;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Waiting", "HandedOver", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Stage {
        None,
        Waiting,
        HandedOver;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Stage> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.takeover.Takeover$cancel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.takeover.Takeover", f = "Takeover.kt", i = {0, 1}, l = {350, 255}, m = "cancel", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class C16911 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C16911(Continuation<? super C16911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Takeover.this.cancel(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.takeover.Takeover$giveBack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.takeover.Takeover", f = "Takeover.kt", i = {0, 0, 0, 1}, l = {350, 271}, m = "giveBack", n = {"result", "key", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class C16921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C16921(Continuation<? super C16921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Takeover.this.giveBack(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.takeover.Takeover$giveBackLocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.takeover.Takeover", f = "Takeover.kt", i = {0, 0, 1, 2, 3, 3, 4}, l = {281, 287, 291, 293, 293, StatusLine.HTTP_PERM_REDIRECT}, m = "giveBackLocked", n = {"result", "done", "result", "result", "result", "id", "result"}, s = {"L$0", "I$0", "L$0", "L$0", "L$0", "I$0", "L$0"})
    static final class C16931 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16931(Continuation<? super C16931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Takeover.this.giveBackLocked(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.takeover.Takeover$handOver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.takeover.Takeover", f = "Takeover.kt", i = {0, 0, 1, 2, 3, 4, 4, 5}, l = {350, 169, 185, 185, 187, 193}, m = "handOver", n = {"key", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "id", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$0", "L$0", "L$0", "I$0", "L$0"})
    static final class C16941 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16941(Continuation<? super C16941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Takeover.this.handOver(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.takeover.Takeover$putAside$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.takeover.Takeover", f = "Takeover.kt", i = {0, 0, 1}, l = {350, 244}, m = "putAside", n = {"key", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C16951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C16951(Continuation<? super C16951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Takeover.this.putAside(null, this);
        }
    }

    public Takeover(TakeoverPort port, CoroutineScope scope, TakeoverQueue takeoverQueue, Function0<Unit> remind, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(remind, "remind");
        Intrinsics.checkNotNullParameter(now, "now");
        this.port = port;
        this.scope = scope;
        this.queue = takeoverQueue;
        this.remind = remind;
        this.now = now;
        MutableStateFlow<Stage> MutableStateFlow = StateFlowKt.MutableStateFlow(Stage.None);
        this._stage = MutableStateFlow;
        this.stage = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Problem> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._problem = MutableStateFlow2;
        this.problem = FlowKt.asStateFlow(MutableStateFlow2);
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.handed = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.takeover.Takeover$2, reason: invalid class name */
    /* JADX INFO: compiled from: Takeover.kt */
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

    public /* synthetic */ Takeover(TakeoverPort takeoverPort, CoroutineScope coroutineScope, TakeoverQueue takeoverQueue, Function0 function0, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(takeoverPort, coroutineScope, (i & 4) != 0 ? null : takeoverQueue, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.takeover.Takeover$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 16) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2);
    }

    public final StateFlow<Stage> getStage() {
        return this.stage;
    }

    public final StateFlow<Problem> getProblem() {
        return this.problem;
    }

    public final boolean getHandedOver() {
        return this._stage.getValue() == Stage.HandedOver;
    }

    public final int getWaitKey() {
        return this.waitKey;
    }

    public final void onState(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof TaskState.WaitingTakeover)) {
            stopTimer();
            if (this._stage.getValue() == Stage.HandedOver) {
                this.port.stopWatching();
            }
            this.current = null;
            this.answered = null;
            this.handedWeb = false;
            TakeoverQueue takeoverQueue = this.queue;
            if (takeoverQueue != null) {
                takeoverQueue.leave(this);
            }
            this.handed = -1;
            this.handedPackage = null;
            this._stage.setValue(Stage.None);
            this._problem.setValue(null);
            return;
        }
        if (state == this.answered || this._stage.getValue() != Stage.None) {
            return;
        }
        TaskState.WaitingTakeover waitingTakeover = (TaskState.WaitingTakeover) state;
        this.current = waitingTakeover;
        TakeoverQueue takeoverQueue2 = this.queue;
        if (takeoverQueue2 != null) {
            takeoverQueue2.join(this);
        }
        this.waitKey++;
        this._problem.setValue(null);
        this._stage.setValue(Stage.Waiting);
        TakeoverQueue takeoverQueue3 = this.queue;
        if (takeoverQueue3 == null || takeoverQueue3.isFirst(this)) {
            armTimer(waitingTakeover);
        }
    }

    public static /* synthetic */ Object handOver$default(Takeover takeover, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return takeover.handOver(num, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b6 A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:13:0x0037, B:102:0x01b2, B:104:0x01b6, B:105:0x01bc, B:107:0x01c0, B:109:0x01da, B:110:0x01e4), top: B:125:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:109:0x01da A[Catch: all -> 0x003c, TryCatch #3 {all -> 0x003c, blocks: (B:13:0x0037, B:102:0x01b2, B:104:0x01b6, B:105:0x01bc, B:107:0x01c0, B:109:0x01da, B:110:0x01e4), top: B:125:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ec A[Catch: all -> 0x0069, TRY_ENTER, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5 A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0105 A[Catch: all -> 0x0069, TRY_ENTER, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x010f A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0120 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0123 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0132 A[Catch: all -> 0x0069, TRY_ENTER, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0154 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:23:0x0052, B:86:0x0162, B:26:0x005b, B:76:0x0140, B:80:0x014b, B:82:0x014f, B:83:0x0154, B:29:0x0064, B:58:0x00d9, B:60:0x00e5, B:63:0x0105, B:65:0x010f, B:67:0x0120, B:69:0x0125, B:68:0x0123, B:73:0x0132, B:113:0x01ec, B:114:0x01f1), top: B:122:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0161 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x016d A[Catch: all -> 0x01fa, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x01fa, blocks: (B:89:0x016d, B:37:0x008d, B:39:0x0097, B:42:0x009f, B:44:0x00a3, B:46:0x00a9, B:49:0x00b1, B:51:0x00be, B:54:0x00c6, B:115:0x01f2), top: B:123:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:91:0x017c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x017d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0188 A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:18:0x0045, B:93:0x0180, B:95:0x0188, B:98:0x019e), top: B:124:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x019e A[Catch: all -> 0x004a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:18:0x0045, B:93:0x0180, B:95:0x0188, B:98:0x019e), top: B:124:0x0045 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Object handOver(Integer num, Continuation<? super Boolean> continuation) throws Throwable {
        C16941 c16941;
        ?? r0;
        Mutex mutex;
        TakeoverQueue takeoverQueue;
        TaskState.WaitingTakeover waitingTakeover;
        String reason;
        Object objShowWeb;
        Mutex mutex2;
        Boolean bool;
        Problem problem;
        Integer num2;
        int iIntValue;
        Mutex mutex3;
        int i;
        Object objMoveToMain;
        Mutex mutex4;
        Takeover takeover;
        ?? r1;
        String str;
        String strTargetPackage;
        if (continuation instanceof C16941) {
            c16941 = (C16941) continuation;
            if ((c16941.label & Integer.MIN_VALUE) != 0) {
                c16941.label -= Integer.MIN_VALUE;
            } else {
                c16941 = new C16941(continuation);
            }
        } else {
            c16941 = new C16941(continuation);
        }
        Object objAgentTopTask = c16941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c16941.label) {
                case 0:
                    ResultKt.throwOnFailure(objAgentTopTask);
                    mutex = this.mutex;
                    c16941.L$0 = num;
                    c16941.L$1 = mutex;
                    c16941.label = 1;
                    if (mutex.lock(null, c16941) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    try {
                        if (this._stage.getValue() == Stage.Waiting && keyMatches(num)) {
                            takeoverQueue = this.queue;
                            if (takeoverQueue == null && !takeoverQueue.isFirst(this)) {
                                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                                mutex.unlock(null);
                                return boolBoxBoolean;
                            }
                            this._stage.setValue(Stage.HandedOver);
                            TakeoverPort takeoverPort = this.port;
                            waitingTakeover = this.current;
                            if (waitingTakeover != null || (reason = waitingTakeover.getReason()) == null) {
                                reason = "other";
                            }
                            int i2 = this.waitKey;
                            c16941.L$0 = mutex;
                            c16941.L$1 = null;
                            c16941.label = 2;
                            objShowWeb = takeoverPort.showWeb(reason, i2, c16941);
                            if (objShowWeb == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Mutex mutex5 = mutex;
                            objAgentTopTask = objShowWeb;
                            mutex2 = mutex5;
                            bool = (Boolean) objAgentTopTask;
                            if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
                                this.handedWeb = true;
                                stopTimer();
                                this.handedAt = this.now.invoke().longValue();
                                this._problem.setValue(null);
                                Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
                                mutex2.unlock(null);
                                return boolBoxBoolean2;
                            }
                            if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
                                this._stage.setValue(Stage.Waiting);
                                MutableStateFlow<Problem> mutableStateFlow = this._problem;
                                if (this.port.webBusy()) {
                                    problem = Problem.WebBusy;
                                } else {
                                    problem = Problem.MoveToMainFailed;
                                }
                                mutableStateFlow.setValue(problem);
                                Boolean boolBoxBoolean3 = Boxing.boxBoolean(false);
                                mutex2.unlock(null);
                                return boolBoxBoolean3;
                            }
                            if (bool != null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            TakeoverPort takeoverPort2 = this.port;
                            c16941.L$0 = mutex2;
                            c16941.label = 3;
                            objAgentTopTask = takeoverPort2.agentTopTask(c16941);
                            if (objAgentTopTask == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Number) objAgentTopTask).intValue() >= 0) {
                                objAgentTopTask = null;
                            }
                            num2 = (Integer) objAgentTopTask;
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                TakeoverPort takeoverPort3 = this.port;
                                c16941.L$0 = mutex2;
                                c16941.label = 4;
                                objAgentTopTask = takeoverPort3.targetTask(c16941);
                                if (objAgentTopTask == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                iIntValue = ((Number) objAgentTopTask).intValue();
                            }
                            int i3 = iIntValue;
                            mutex3 = mutex2;
                            i = i3;
                            if (i >= 0) {
                                TakeoverPort takeoverPort4 = this.port;
                                c16941.L$0 = mutex3;
                                c16941.I$0 = i;
                                c16941.label = 5;
                                objMoveToMain = takeoverPort4.moveToMain(i, c16941);
                                if (objMoveToMain == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutex4 = mutex3;
                                objAgentTopTask = objMoveToMain;
                                if (!((Boolean) objAgentTopTask).booleanValue()) {
                                    this._stage.setValue(Stage.Waiting);
                                    this._problem.setValue(Problem.MoveToMainFailed);
                                    Boolean boolBoxBoolean4 = Boxing.boxBoolean(false);
                                    mutex4.unlock(null);
                                    return boolBoxBoolean4;
                                }
                                this.handed = i;
                                TakeoverPort takeoverPort5 = this.port;
                                c16941.L$0 = mutex4;
                                c16941.L$1 = this;
                                c16941.label = 6;
                                objAgentTopTask = takeoverPort5.packageOf(i, c16941);
                                if (objAgentTopTask == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                takeover = this;
                                r1 = mutex4;
                                strTargetPackage = (String) objAgentTopTask;
                                if (strTargetPackage == null) {
                                    strTargetPackage = this.port.targetPackage();
                                }
                                takeover.handedPackage = strTargetPackage;
                                r0 = r1;
                            } else {
                                r0 = mutex3;
                            }
                            stopTimer();
                            this.handedAt = this.now.invoke().longValue();
                            this._problem.setValue(null);
                            str = this.handedPackage;
                            if (str != null) {
                                this.port.setSound(str, true);
                                this.port.watchInput(str);
                            }
                            Boolean boolBoxBoolean5 = Boxing.boxBoolean(true);
                            r0.unlock(null);
                            return boolBoxBoolean5;
                        }
                        Boolean boolBoxBoolean6 = Boxing.boxBoolean(false);
                        mutex.unlock(null);
                        return boolBoxBoolean6;
                    } catch (Throwable th) {
                        th = th;
                        r0 = mutex;
                        r0.unlock(null);
                        throw th;
                    }
                case 1:
                    Mutex mutex6 = (Mutex) c16941.L$1;
                    Integer num3 = (Integer) c16941.L$0;
                    ResultKt.throwOnFailure(objAgentTopTask);
                    mutex = mutex6;
                    num = num3;
                    if (this._stage.getValue() == Stage.Waiting) {
                        takeoverQueue = this.queue;
                        if (takeoverQueue == null) {
                            break;
                        }
                        this._stage.setValue(Stage.HandedOver);
                        TakeoverPort takeoverPort6 = this.port;
                        waitingTakeover = this.current;
                        if (waitingTakeover != null) {
                            reason = "other";
                        } else {
                            reason = "other";
                        }
                        int i4 = this.waitKey;
                        c16941.L$0 = mutex;
                        c16941.L$1 = null;
                        c16941.label = 2;
                        objShowWeb = takeoverPort6.showWeb(reason, i4, c16941);
                        if (objShowWeb == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Mutex mutex7 = mutex;
                        objAgentTopTask = objShowWeb;
                        mutex2 = mutex7;
                        bool = (Boolean) objAgentTopTask;
                        if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
                            this.handedWeb = true;
                            stopTimer();
                            this.handedAt = this.now.invoke().longValue();
                            this._problem.setValue(null);
                            Boolean boolBoxBoolean7 = Boxing.boxBoolean(true);
                            mutex2.unlock(null);
                            return boolBoxBoolean7;
                        }
                        if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
                            this._stage.setValue(Stage.Waiting);
                            MutableStateFlow<Problem> mutableStateFlow2 = this._problem;
                            if (this.port.webBusy()) {
                                problem = Problem.WebBusy;
                            } else {
                                problem = Problem.MoveToMainFailed;
                            }
                            mutableStateFlow2.setValue(problem);
                            Boolean boolBoxBoolean8 = Boxing.boxBoolean(false);
                            mutex2.unlock(null);
                            return boolBoxBoolean8;
                        }
                        if (bool != null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        TakeoverPort takeoverPort7 = this.port;
                        c16941.L$0 = mutex2;
                        c16941.label = 3;
                        objAgentTopTask = takeoverPort7.agentTopTask(c16941);
                        if (objAgentTopTask == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Number) objAgentTopTask).intValue() >= 0) {
                            objAgentTopTask = null;
                        }
                        num2 = (Integer) objAgentTopTask;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else {
                            TakeoverPort takeoverPort8 = this.port;
                            c16941.L$0 = mutex2;
                            c16941.label = 4;
                            objAgentTopTask = takeoverPort8.targetTask(c16941);
                            if (objAgentTopTask == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            iIntValue = ((Number) objAgentTopTask).intValue();
                        }
                        int i5 = iIntValue;
                        mutex3 = mutex2;
                        i = i5;
                        if (i >= 0) {
                            TakeoverPort takeoverPort9 = this.port;
                            c16941.L$0 = mutex3;
                            c16941.I$0 = i;
                            c16941.label = 5;
                            objMoveToMain = takeoverPort9.moveToMain(i, c16941);
                            if (objMoveToMain == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            mutex4 = mutex3;
                            objAgentTopTask = objMoveToMain;
                            if (!((Boolean) objAgentTopTask).booleanValue()) {
                                this._stage.setValue(Stage.Waiting);
                                this._problem.setValue(Problem.MoveToMainFailed);
                                Boolean boolBoxBoolean9 = Boxing.boxBoolean(false);
                                mutex4.unlock(null);
                                return boolBoxBoolean9;
                            }
                            this.handed = i;
                            TakeoverPort takeoverPort10 = this.port;
                            c16941.L$0 = mutex4;
                            c16941.L$1 = this;
                            c16941.label = 6;
                            objAgentTopTask = takeoverPort10.packageOf(i, c16941);
                            if (objAgentTopTask == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            takeover = this;
                            r1 = mutex4;
                            strTargetPackage = (String) objAgentTopTask;
                            if (strTargetPackage == null) {
                                strTargetPackage = this.port.targetPackage();
                            }
                            takeover.handedPackage = strTargetPackage;
                            r0 = r1;
                        } else {
                            r0 = mutex3;
                        }
                        stopTimer();
                        this.handedAt = this.now.invoke().longValue();
                        this._problem.setValue(null);
                        str = this.handedPackage;
                        if (str != null) {
                            this.port.setSound(str, true);
                            this.port.watchInput(str);
                        }
                        Boolean boolBoxBoolean10 = Boxing.boxBoolean(true);
                        r0.unlock(null);
                        return boolBoxBoolean10;
                    }
                    Boolean boolBoxBoolean11 = Boxing.boxBoolean(false);
                    mutex.unlock(null);
                    return boolBoxBoolean11;
                case 2:
                    mutex2 = (Mutex) c16941.L$0;
                    ResultKt.throwOnFailure(objAgentTopTask);
                    bool = (Boolean) objAgentTopTask;
                    if (Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
                        this.handedWeb = true;
                        stopTimer();
                        this.handedAt = this.now.invoke().longValue();
                        this._problem.setValue(null);
                        Boolean boolBoxBoolean12 = Boxing.boxBoolean(true);
                        mutex2.unlock(null);
                        return boolBoxBoolean12;
                    }
                    if (Intrinsics.areEqual(bool, Boxing.boxBoolean(false))) {
                        this._stage.setValue(Stage.Waiting);
                        MutableStateFlow<Problem> mutableStateFlow3 = this._problem;
                        if (this.port.webBusy()) {
                            problem = Problem.WebBusy;
                        } else {
                            problem = Problem.MoveToMainFailed;
                        }
                        mutableStateFlow3.setValue(problem);
                        Boolean boolBoxBoolean13 = Boxing.boxBoolean(false);
                        mutex2.unlock(null);
                        return boolBoxBoolean13;
                    }
                    if (bool != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    TakeoverPort takeoverPort11 = this.port;
                    c16941.L$0 = mutex2;
                    c16941.label = 3;
                    objAgentTopTask = takeoverPort11.agentTopTask(c16941);
                    if (objAgentTopTask == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Number) objAgentTopTask).intValue() >= 0) {
                        objAgentTopTask = null;
                    }
                    num2 = (Integer) objAgentTopTask;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        TakeoverPort takeoverPort12 = this.port;
                        c16941.L$0 = mutex2;
                        c16941.label = 4;
                        objAgentTopTask = takeoverPort12.targetTask(c16941);
                        if (objAgentTopTask == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iIntValue = ((Number) objAgentTopTask).intValue();
                    }
                    int i6 = iIntValue;
                    mutex3 = mutex2;
                    i = i6;
                    if (i >= 0) {
                        TakeoverPort takeoverPort13 = this.port;
                        c16941.L$0 = mutex3;
                        c16941.I$0 = i;
                        c16941.label = 5;
                        objMoveToMain = takeoverPort13.moveToMain(i, c16941);
                        if (objMoveToMain == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex4 = mutex3;
                        objAgentTopTask = objMoveToMain;
                        if (!((Boolean) objAgentTopTask).booleanValue()) {
                            this._stage.setValue(Stage.Waiting);
                            this._problem.setValue(Problem.MoveToMainFailed);
                            Boolean boolBoxBoolean14 = Boxing.boxBoolean(false);
                            mutex4.unlock(null);
                            return boolBoxBoolean14;
                        }
                        this.handed = i;
                        TakeoverPort takeoverPort14 = this.port;
                        c16941.L$0 = mutex4;
                        c16941.L$1 = this;
                        c16941.label = 6;
                        objAgentTopTask = takeoverPort14.packageOf(i, c16941);
                        if (objAgentTopTask == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        takeover = this;
                        r1 = mutex4;
                        strTargetPackage = (String) objAgentTopTask;
                        if (strTargetPackage == null) {
                            strTargetPackage = this.port.targetPackage();
                        }
                        takeover.handedPackage = strTargetPackage;
                        r0 = r1;
                    } else {
                        r0 = mutex3;
                    }
                    stopTimer();
                    this.handedAt = this.now.invoke().longValue();
                    this._problem.setValue(null);
                    str = this.handedPackage;
                    if (str != null) {
                        this.port.setSound(str, true);
                        this.port.watchInput(str);
                    }
                    Boolean boolBoxBoolean15 = Boxing.boxBoolean(true);
                    r0.unlock(null);
                    return boolBoxBoolean15;
                case 3:
                    mutex2 = (Mutex) c16941.L$0;
                    ResultKt.throwOnFailure(objAgentTopTask);
                    if (((Number) objAgentTopTask).intValue() >= 0) {
                        objAgentTopTask = null;
                    }
                    num2 = (Integer) objAgentTopTask;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        TakeoverPort takeoverPort15 = this.port;
                        c16941.L$0 = mutex2;
                        c16941.label = 4;
                        objAgentTopTask = takeoverPort15.targetTask(c16941);
                        if (objAgentTopTask == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iIntValue = ((Number) objAgentTopTask).intValue();
                    }
                    int i7 = iIntValue;
                    mutex3 = mutex2;
                    i = i7;
                    if (i >= 0) {
                        TakeoverPort takeoverPort16 = this.port;
                        c16941.L$0 = mutex3;
                        c16941.I$0 = i;
                        c16941.label = 5;
                        objMoveToMain = takeoverPort16.moveToMain(i, c16941);
                        if (objMoveToMain == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex4 = mutex3;
                        objAgentTopTask = objMoveToMain;
                        if (!((Boolean) objAgentTopTask).booleanValue()) {
                            this._stage.setValue(Stage.Waiting);
                            this._problem.setValue(Problem.MoveToMainFailed);
                            Boolean boolBoxBoolean16 = Boxing.boxBoolean(false);
                            mutex4.unlock(null);
                            return boolBoxBoolean16;
                        }
                        this.handed = i;
                        TakeoverPort takeoverPort17 = this.port;
                        c16941.L$0 = mutex4;
                        c16941.L$1 = this;
                        c16941.label = 6;
                        objAgentTopTask = takeoverPort17.packageOf(i, c16941);
                        if (objAgentTopTask == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        takeover = this;
                        r1 = mutex4;
                        strTargetPackage = (String) objAgentTopTask;
                        if (strTargetPackage == null) {
                            strTargetPackage = this.port.targetPackage();
                        }
                        takeover.handedPackage = strTargetPackage;
                        r0 = r1;
                    } else {
                        r0 = mutex3;
                    }
                    stopTimer();
                    this.handedAt = this.now.invoke().longValue();
                    this._problem.setValue(null);
                    str = this.handedPackage;
                    if (str != null) {
                        this.port.setSound(str, true);
                        this.port.watchInput(str);
                    }
                    Boolean boolBoxBoolean17 = Boxing.boxBoolean(true);
                    r0.unlock(null);
                    return boolBoxBoolean17;
                case 4:
                    mutex2 = (Mutex) c16941.L$0;
                    ResultKt.throwOnFailure(objAgentTopTask);
                    iIntValue = ((Number) objAgentTopTask).intValue();
                    int i8 = iIntValue;
                    mutex3 = mutex2;
                    i = i8;
                    if (i >= 0) {
                        TakeoverPort takeoverPort18 = this.port;
                        c16941.L$0 = mutex3;
                        c16941.I$0 = i;
                        c16941.label = 5;
                        objMoveToMain = takeoverPort18.moveToMain(i, c16941);
                        if (objMoveToMain == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex4 = mutex3;
                        objAgentTopTask = objMoveToMain;
                        if (!((Boolean) objAgentTopTask).booleanValue()) {
                            this._stage.setValue(Stage.Waiting);
                            this._problem.setValue(Problem.MoveToMainFailed);
                            Boolean boolBoxBoolean18 = Boxing.boxBoolean(false);
                            mutex4.unlock(null);
                            return boolBoxBoolean18;
                        }
                        this.handed = i;
                        TakeoverPort takeoverPort19 = this.port;
                        c16941.L$0 = mutex4;
                        c16941.L$1 = this;
                        c16941.label = 6;
                        objAgentTopTask = takeoverPort19.packageOf(i, c16941);
                        if (objAgentTopTask == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        takeover = this;
                        r1 = mutex4;
                        strTargetPackage = (String) objAgentTopTask;
                        if (strTargetPackage == null) {
                            strTargetPackage = this.port.targetPackage();
                        }
                        takeover.handedPackage = strTargetPackage;
                        r0 = r1;
                    } else {
                        r0 = mutex3;
                    }
                    stopTimer();
                    this.handedAt = this.now.invoke().longValue();
                    this._problem.setValue(null);
                    str = this.handedPackage;
                    if (str != null) {
                        this.port.setSound(str, true);
                        this.port.watchInput(str);
                    }
                    Boolean boolBoxBoolean19 = Boxing.boxBoolean(true);
                    r0.unlock(null);
                    return boolBoxBoolean19;
                case 5:
                    i = c16941.I$0;
                    mutex4 = (Mutex) c16941.L$0;
                    try {
                        ResultKt.throwOnFailure(objAgentTopTask);
                        if (!((Boolean) objAgentTopTask).booleanValue()) {
                            this._stage.setValue(Stage.Waiting);
                            this._problem.setValue(Problem.MoveToMainFailed);
                            Boolean boolBoxBoolean110 = Boxing.boxBoolean(false);
                            mutex4.unlock(null);
                            return boolBoxBoolean110;
                        }
                        this.handed = i;
                        TakeoverPort takeoverPort110 = this.port;
                        c16941.L$0 = mutex4;
                        c16941.L$1 = this;
                        c16941.label = 6;
                        objAgentTopTask = takeoverPort110.packageOf(i, c16941);
                        if (objAgentTopTask == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        takeover = this;
                        r1 = mutex4;
                        strTargetPackage = (String) objAgentTopTask;
                        if (strTargetPackage == null) {
                            strTargetPackage = this.port.targetPackage();
                        }
                        takeover.handedPackage = strTargetPackage;
                        r0 = r1;
                        stopTimer();
                        this.handedAt = this.now.invoke().longValue();
                        this._problem.setValue(null);
                        str = this.handedPackage;
                        if (str != null) {
                            this.port.setSound(str, true);
                            this.port.watchInput(str);
                        }
                        Boolean boolBoxBoolean111 = Boxing.boxBoolean(true);
                        r0.unlock(null);
                        return boolBoxBoolean111;
                    } catch (Throwable th2) {
                        th = th2;
                        r0 = mutex4;
                        r0.unlock(null);
                        throw th;
                    }
                case 6:
                    takeover = (Takeover) c16941.L$1;
                    r0 = (Mutex) c16941.L$0;
                    try {
                        ResultKt.throwOnFailure(objAgentTopTask);
                        r1 = r0;
                        strTargetPackage = (String) objAgentTopTask;
                        if (strTargetPackage == null) {
                            strTargetPackage = this.port.targetPackage();
                        }
                        takeover.handedPackage = strTargetPackage;
                        r0 = r1;
                        stopTimer();
                        this.handedAt = this.now.invoke().longValue();
                        this._problem.setValue(null);
                        str = this.handedPackage;
                        if (str != null) {
                            this.port.setSound(str, true);
                            this.port.watchInput(str);
                        }
                        Boolean boolBoxBoolean112 = Boxing.boxBoolean(true);
                        r0.unlock(null);
                        return boolBoxBoolean112;
                    } catch (Throwable th3) {
                        th = th3;
                        r0.unlock(null);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            th = th4;
            r0 = num;
        }
    }

    public static /* synthetic */ Object handBack$default(Takeover takeover, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return takeover.handBack(num, continuation);
    }

    public final Object handBack(Integer num, Continuation<? super Boolean> continuation) {
        return giveBack(new HandBack(HandBackOutcome.complete, false, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null), num, continuation);
    }

    public static /* synthetic */ Object finishedMyself$default(Takeover takeover, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return takeover.finishedMyself(num, continuation);
    }

    public final Object finishedMyself(Integer num, Continuation<? super Boolean> continuation) {
        return giveBack(new HandBack(HandBackOutcome.complete, true, null, null, null, null, null, 124, null), num, continuation);
    }

    public final synchronized boolean unmute() {
        if (this._stage.getValue() == Stage.HandedOver && !this.handedWeb) {
            String str = this.handedPackage;
            if (str == null) {
                return false;
            }
            this.port.unmute(str);
            return true;
        }
        return false;
    }

    public final synchronized boolean muteBack() {
        if (this._stage.getValue() == Stage.HandedOver && !this.handedWeb) {
            String str = this.handedPackage;
            if (str == null) {
                return false;
            }
            this.port.muteAgain(str);
            return true;
        }
        return false;
    }

    public final String getHandedOverPackage() {
        String str = this.handedPackage;
        if (this._stage.getValue() != Stage.HandedOver || this.handedWeb) {
            return null;
        }
        return str;
    }

    public static /* synthetic */ Object skip$default(Takeover takeover, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return takeover.skip(num, continuation);
    }

    public final Object skip(Integer num, Continuation<? super Boolean> continuation) {
        return giveBack(new HandBack(HandBackOutcome.skipped, false, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null), num, continuation);
    }

    public static /* synthetic */ Object putAside$default(Takeover takeover, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return takeover.putAside(num, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:34:0x0083, B:36:0x0090, B:37:0x0093), top: B:48:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object putAside(Integer num, Continuation<? super Boolean> continuation) throws Throwable {
        C16951 c16951;
        Mutex mutex;
        Mutex mutex2;
        TaskState.WaitingTakeover waitingTakeover;
        if (continuation instanceof C16951) {
            c16951 = (C16951) continuation;
            if ((c16951.label & Integer.MIN_VALUE) != 0) {
                c16951.label -= Integer.MIN_VALUE;
            } else {
                c16951 = new C16951(continuation);
            }
        } else {
            c16951 = new C16951(continuation);
        }
        Object obj = c16951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16951.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.mutex;
                c16951.L$0 = num;
                c16951.L$1 = mutex;
                c16951.label = 1;
                if (mutex.lock(null, c16951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c16951.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        this.handedWeb = false;
                        this._stage.setValue(Stage.Waiting);
                        waitingTakeover = this.current;
                        if (waitingTakeover != null) {
                            armTimer(waitingTakeover);
                        }
                        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                        mutex2.unlock(null);
                        return boolBoxBoolean;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) c16951.L$1;
                Integer num2 = (Integer) c16951.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                num = num2;
            }
            if (this._stage.getValue() == Stage.HandedOver && this.handedWeb && keyMatches(num)) {
                TakeoverPort takeoverPort = this.port;
                c16951.L$0 = mutex;
                c16951.L$1 = null;
                c16951.label = 2;
                if (takeoverPort.returnWeb(false, c16951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                this.handedWeb = false;
                this._stage.setValue(Stage.Waiting);
                waitingTakeover = this.current;
                if (waitingTakeover != null) {
                    armTimer(waitingTakeover);
                }
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(true);
                mutex2.unlock(null);
                return boolBoxBoolean2;
            }
            Boolean boolBoxBoolean3 = Boxing.boxBoolean(false);
            mutex.unlock(null);
            return boolBoxBoolean3;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007a A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:29:0x006c, B:31:0x0070, B:33:0x007a, B:34:0x007f, B:36:0x0094, B:37:0x0097), top: B:46:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002f, B:29:0x006c, B:31:0x0070, B:33:0x007a, B:34:0x007f, B:36:0x0094, B:37:0x0097), top: B:46:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object cancel(Continuation<? super Unit> continuation) throws Throwable {
        C16911 c16911;
        Mutex mutex;
        Mutex mutex2;
        TakeoverQueue takeoverQueue;
        if (continuation instanceof C16911) {
            c16911 = (C16911) continuation;
            if ((c16911.label & Integer.MIN_VALUE) != 0) {
                c16911.label -= Integer.MIN_VALUE;
            } else {
                c16911 = new C16911(continuation);
            }
        } else {
            c16911 = new C16911(continuation);
        }
        Object obj = c16911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16911.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.mutex;
                c16911.L$0 = mutex;
                c16911.label = 1;
                if (mutex.lock(null, c16911) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c16911.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        this.handedWeb = false;
                        if (this._stage.getValue() == Stage.HandedOver) {
                            this.port.stopWatching();
                        }
                        this.handed = -1;
                        this.handedPackage = null;
                        this._stage.setValue(Stage.None);
                        this._problem.setValue(null);
                        takeoverQueue = this.queue;
                        if (takeoverQueue != null) {
                            takeoverQueue.leave(this);
                        }
                        this.port.cancel();
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return unit;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) c16911.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            stopTimer();
            if (this.handedWeb) {
                TakeoverPort takeoverPort = this.port;
                c16911.L$0 = mutex;
                c16911.label = 2;
                if (takeoverPort.returnWeb(false, c16911) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                this.handedWeb = false;
            } else {
                mutex2 = mutex;
            }
            if (this._stage.getValue() == Stage.HandedOver) {
                this.port.stopWatching();
            }
            this.handed = -1;
            this.handedPackage = null;
            this._stage.setValue(Stage.None);
            this._problem.setValue(null);
            takeoverQueue = this.queue;
            if (takeoverQueue != null) {
                takeoverQueue.leave(this);
            }
            this.port.cancel();
            Unit unit2 = Unit.INSTANCE;
            mutex2.unlock(null);
            return unit2;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    private final boolean keyMatches(Integer key) {
        if (key != null) {
            if (key.intValue() != this.waitKey) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object giveBack(HandBack handBack, Integer num, Continuation<? super Boolean> continuation) throws Throwable {
        C16921 c16921;
        HandBack handBack2;
        Mutex mutex;
        Mutex mutex2;
        boolean zBooleanValue;
        if (continuation instanceof C16921) {
            c16921 = (C16921) continuation;
            if ((c16921.label & Integer.MIN_VALUE) != 0) {
                c16921.label -= Integer.MIN_VALUE;
            } else {
                c16921 = new C16921(continuation);
            }
        } else {
            c16921 = new C16921(continuation);
        }
        Object objGiveBackLocked = c16921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c16921.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objGiveBackLocked);
                Mutex mutex3 = this.mutex;
                c16921.L$0 = handBack;
                c16921.L$1 = num;
                c16921.L$2 = mutex3;
                c16921.label = 1;
                if (mutex3.lock(null, c16921) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                handBack2 = handBack;
                mutex = mutex3;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c16921.L$0;
                    try {
                        ResultKt.throwOnFailure(objGiveBackLocked);
                        mutex = mutex2;
                        zBooleanValue = ((Boolean) objGiveBackLocked).booleanValue();
                        Boolean boolBoxBoolean = Boxing.boxBoolean(zBooleanValue);
                        mutex.unlock(null);
                        return boolBoxBoolean;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                mutex = (Mutex) c16921.L$2;
                num = (Integer) c16921.L$1;
                handBack2 = (HandBack) c16921.L$0;
                ResultKt.throwOnFailure(objGiveBackLocked);
            }
            if (keyMatches(num)) {
                c16921.L$0 = mutex;
                c16921.L$1 = null;
                c16921.L$2 = null;
                c16921.label = 2;
                objGiveBackLocked = giveBackLocked(handBack2, c16921);
                if (objGiveBackLocked == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                mutex = mutex2;
                zBooleanValue = ((Boolean) objGiveBackLocked).booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(zBooleanValue);
            mutex.unlock(null);
            return boolBoxBoolean2;
        } catch (Throwable th2) {
            Mutex mutex4 = mutex;
            th = th2;
            mutex2 = mutex4;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:77:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ff  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.wangzan101.mika.takeover.TakeoverPort] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01e8 -> B:87:0x01e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x01ff -> B:75:0x01a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object giveBackLocked(com.wangzan101.mika.core.tool.HandBack r22, kotlin.coroutines.Continuation<? super java.lang.Boolean> r23) {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.takeover.Takeover.giveBackLocked(com.wangzan101.mika.core.tool.HandBack, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void reachedFront$app_release() {
        TaskState.WaitingTakeover waitingTakeover = this.current;
        if (this._stage.getValue() == Stage.Waiting && waitingTakeover != null && this.timer == null) {
            armTimer(waitingTakeover);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.takeover.Takeover$armTimer$1, reason: invalid class name */
    /* JADX INFO: compiled from: Takeover.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.takeover.Takeover$armTimer$1", f = "Takeover.kt", i = {1}, l = {322, 350}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TaskState.WaitingTakeover $state;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TaskState.WaitingTakeover waitingTakeover, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$state = waitingTakeover;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Takeover.this.new AnonymousClass1(this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0042 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x005e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x006b A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:17:0x005f, B:19:0x006b), top: B:31:0x005f }] */
        /* JADX WARN: Code duplicated, block: B:25:0x0079  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005c -> B:31:0x005f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L27
                if (r1 != r2) goto L1f
                java.lang.Object r1 = r8.L$2
                com.wangzan101.mika.core.agent.TaskState$WaitingTakeover r1 = (com.wangzan101.mika.core.agent.TaskState.WaitingTakeover) r1
                java.lang.Object r5 = r8.L$1
                com.wangzan101.mika.takeover.Takeover r5 = (com.wangzan101.mika.takeover.Takeover) r5
                java.lang.Object r6 = r8.L$0
                kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
                kotlin.ResultKt.throwOnFailure(r9)
                goto L5f
            L1f:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L27:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L43
            L2b:
                kotlin.ResultKt.throwOnFailure(r9)
            L2e:
                r9 = r8
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                r8.L$0 = r4
                r8.L$1 = r4
                r8.L$2 = r4
                r8.label = r3
                r5 = 900000(0xdbba0, double:4.44659E-318)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r5, r9)
                if (r9 != r0) goto L43
                return r0
            L43:
                com.wangzan101.mika.takeover.Takeover r9 = com.wangzan101.mika.takeover.Takeover.this
                kotlinx.coroutines.sync.Mutex r6 = com.wangzan101.mika.takeover.Takeover.access$getMutex$p(r9)
                com.wangzan101.mika.takeover.Takeover r5 = com.wangzan101.mika.takeover.Takeover.this
                com.wangzan101.mika.core.agent.TaskState$WaitingTakeover r1 = r8.$state
                r9 = r8
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                r8.L$0 = r6
                r8.L$1 = r5
                r8.L$2 = r1
                r8.label = r2
                java.lang.Object r9 = r6.lock(r4, r9)
                if (r9 != r0) goto L5f
                return r0
            L5f:
                kotlinx.coroutines.flow.MutableStateFlow r9 = com.wangzan101.mika.takeover.Takeover.access$get_stage$p(r5)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Throwable -> L86
                com.wangzan101.mika.takeover.Takeover$Stage r7 = com.wangzan101.mika.takeover.Takeover.Stage.Waiting     // Catch: java.lang.Throwable -> L86
                if (r9 != r7) goto L73
                com.wangzan101.mika.core.agent.TaskState$WaitingTakeover r9 = com.wangzan101.mika.takeover.Takeover.access$getCurrent$p(r5)     // Catch: java.lang.Throwable -> L86
                if (r9 != r1) goto L73
                r9 = r3
                goto L74
            L73:
                r9 = 0
            L74:
                r6.unlock(r4)
                if (r9 == 0) goto L83
                com.wangzan101.mika.takeover.Takeover r9 = com.wangzan101.mika.takeover.Takeover.this
                kotlin.jvm.functions.Function0 r9 = com.wangzan101.mika.takeover.Takeover.access$getRemind$p(r9)
                r9.invoke()
                goto L2e
            L83:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L86:
                r8 = move-exception
                r6.unlock(r4)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.takeover.Takeover.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final void armTimer(TaskState.WaitingTakeover state) {
        Job job = this.timer;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timer = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(state, null), 3, null);
    }

    private final void stopTimer() {
        Job job = this.timer;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timer = null;
    }
}
