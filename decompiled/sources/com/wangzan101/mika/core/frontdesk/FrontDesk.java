package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FrontDesk.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010(\u001a\u00060)j\u0002`*2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003J\u000e\u0010/\u001a\u0002002\u0006\u0010-\u001a\u00020\u0003J\u0016\u00101\u001a\u0002002\u0006\u0010-\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0003J\u000e\u00103\u001a\u0002002\u0006\u0010-\u001a\u00020\u0003J\u0014\u00104\u001a\u00020,2\f\u00105\u001a\b\u0012\u0004\u0012\u0002060\u001bJ \u00107\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u00108\u001a\u000200H\u0002J \u00109\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010:\u001a\u00020;H\u0002J\u0012\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010:\u001a\u00020;H\u0002J\u0016\u0010>\u001a\u00020,2\u0006\u00108\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010?J\u0016\u0010@\u001a\u00020,2\u0006\u00108\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010?J\u0012\u0010A\u001a\u0004\u0018\u00010\u00032\u0006\u0010:\u001a\u00020;H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0017j\b\u0012\u0004\u0012\u00020\u0003`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0#¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%¨\u0006B"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/FrontDesk;", "", TerminalActivity.EXTRA_CONVERSATION, "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tasks", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskPort;", "ledger", "Lcom/wangzan101/mika/core/frontdesk/DeskLedger;", "policy", "Lcom/wangzan101/mika/core/frontdesk/ReportPolicy;", "sink", "Lcom/wangzan101/mika/core/frontdesk/DeskSink;", "clock", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lcom/wangzan101/mika/core/frontdesk/DeskTaskPort;Lcom/wangzan101/mika/core/frontdesk/DeskLedger;Lcom/wangzan101/mika/core/frontdesk/ReportPolicy;Lcom/wangzan101/mika/core/frontdesk/DeskSink;Lkotlin/jvm/functions/Function0;)V", "reports", "Lkotlinx/coroutines/channels/Channel;", "Lcom/wangzan101/mika/core/frontdesk/DeskReport;", "tracked", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "views", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "current", "Lcom/wangzan101/mika/core/frontdesk/DeskSurface;", "surface", "getSurface", "()Lcom/wangzan101/mika/core/frontdesk/DeskSurface;", "attached", "Lkotlinx/coroutines/flow/StateFlow;", "getAttached", "()Lkotlinx/coroutines/flow/StateFlow;", "active", "getActive", HelperHandoff.METHOD_ATTACH, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "track", "", "taskId", TerminalActivity.EXTRA_TITLE, "tracks", "", TaskService.EXTRA_ANSWER, "words", "cancel", "restore", "entries", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskEntry;", "follow", "report", "updateView", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "needOf", "Lcom/wangzan101/mika/core/frontdesk/DeskNeed;", "deliver", "(Lcom/wangzan101/mika/core/frontdesk/DeskReport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "record", "lineOf", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrontDesk {
    private final StateFlow<List<DeskTaskView>> active;
    private final StateFlow<DeskSurface> attached;
    private final Function0<Long> clock;
    private final String conversationId;
    private final MutableStateFlow<DeskSurface> current;
    private final DeskLedger ledger;
    private final ReportPolicy policy;
    private final Channel<DeskReport> reports;
    private final CoroutineScope scope;
    private final DeskSink sink;
    private final DeskTaskPort tasks;
    private final HashSet<String> tracked;
    private final MutableStateFlow<List<DeskTaskView>> views;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.FrontDesk$deliver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FrontDesk.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.FrontDesk", f = "FrontDesk.kt", i = {1, 1, 1, 2, 2, 2}, l = {190, 194, 194, 201}, m = "deliver", n = {"report", "interrupted", "target", "report", "interrupted", "target"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C13631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13631(Continuation<? super C13631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrontDesk.this.deliver(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.FrontDesk$record$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FrontDesk.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.FrontDesk", f = "FrontDesk.kt", i = {}, l = {209}, m = "record", n = {}, s = {})
    static final class C13651 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13651(Continuation<? super C13651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FrontDesk.this.record(null, this);
        }
    }

    public FrontDesk(String conversationId, CoroutineScope scope, DeskTaskPort tasks, DeskLedger ledger, ReportPolicy policy, DeskSink sink, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(ledger, "ledger");
        Intrinsics.checkNotNullParameter(policy, "policy");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.conversationId = conversationId;
        this.scope = scope;
        this.tasks = tasks;
        this.ledger = ledger;
        this.policy = policy;
        this.sink = sink;
        this.clock = clock;
        this.reports = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.tracked = new HashSet<>();
        MutableStateFlow<List<DeskTaskView>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.views = MutableStateFlow;
        MutableStateFlow<DeskSurface> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.current = MutableStateFlow2;
        this.attached = FlowKt.asStateFlow(MutableStateFlow2);
        this.active = FlowKt.asStateFlow(MutableStateFlow);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.FrontDesk$1, reason: invalid class name */
    /* JADX INFO: compiled from: FrontDesk.kt */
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

    public /* synthetic */ FrontDesk(String str, CoroutineScope coroutineScope, DeskTaskPort deskTaskPort, DeskLedger deskLedger, ReportPolicy reportPolicy, DeskSink deskSink, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, coroutineScope, deskTaskPort, deskLedger, reportPolicy, deskSink, (i & 64) != 0 ? AnonymousClass1.INSTANCE : function0);
    }

    private final DeskSurface getSurface() {
        return this.current.getValue();
    }

    public final StateFlow<DeskSurface> getAttached() {
        return this.attached;
    }

    public final StateFlow<List<DeskTaskView>> getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.FrontDesk$2, reason: invalid class name */
    /* JADX INFO: compiled from: FrontDesk.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.FrontDesk$2", f = "FrontDesk.kt", i = {}, l = {86, 86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FrontDesk.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0041 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0042  */
        /* JADX WARN: Code duplicated, block: B:18:0x004d  */
        /* JADX WARN: Code duplicated, block: B:20:0x0062 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0063  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:7:0x0015). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r8)
            L15:
                r8 = r1
                goto L34
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1f:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L45
            L27:
                kotlin.ResultKt.throwOnFailure(r8)
                com.wangzan101.mika.core.frontdesk.FrontDesk r8 = com.wangzan101.mika.core.frontdesk.FrontDesk.this
                kotlinx.coroutines.channels.Channel r8 = com.wangzan101.mika.core.frontdesk.FrontDesk.access$getReports$p(r8)
                kotlinx.coroutines.channels.ChannelIterator r8 = r8.iterator()
            L34:
                r1 = r7
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r7.L$0 = r8
                r7.label = r3
                java.lang.Object r1 = r8.hasNext(r1)
                if (r1 != r0) goto L42
                return r0
            L42:
                r6 = r1
                r1 = r8
                r8 = r6
            L45:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L63
                java.lang.Object r8 = r1.next()
                com.wangzan101.mika.core.frontdesk.DeskReport r8 = (com.wangzan101.mika.core.frontdesk.DeskReport) r8
                com.wangzan101.mika.core.frontdesk.FrontDesk r4 = com.wangzan101.mika.core.frontdesk.FrontDesk.this
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r7.L$0 = r1
                r7.label = r2
                java.lang.Object r8 = com.wangzan101.mika.core.frontdesk.FrontDesk.access$deliver(r4, r8, r5)
                if (r8 != r0) goto L15
                return r0
            L63:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.frontdesk.FrontDesk.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final AutoCloseable attach(final DeskSurface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.current.setValue(surface);
        return new AutoCloseable() { // from class: com.wangzan101.mika.core.frontdesk.FrontDesk$$ExternalSyntheticLambda0
            @Override // java.lang.AutoCloseable
            public final void close() {
                FrontDesk.attach$lambda$0(this.f$0, surface);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$0(FrontDesk frontDesk, DeskSurface deskSurface) {
        frontDesk.current.compareAndSet(deskSurface, null);
    }

    public final void track(String taskId, String title) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(title, "title");
        follow(taskId, title, true);
    }

    public final boolean tracks(String taskId) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        synchronized (this.tracked) {
            zContains = this.tracked.contains(taskId);
        }
        return zContains;
    }

    public final boolean answer(String taskId, String words) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(words, "words");
        return tracks(taskId) && this.tasks.answer(taskId, words);
    }

    public final boolean cancel(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return tracks(taskId) && this.tasks.cancel(taskId);
    }

    public final void restore(List<DeskTaskEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        for (DeskTaskEntry deskTaskEntry : entries) {
            if (this.ledger.get(deskTaskEntry.getTaskId()) == null) {
                DeskLedger.add$default(this.ledger, deskTaskEntry, null, 2, null);
            }
            follow(deskTaskEntry.getTaskId(), deskTaskEntry.getTitle(), false);
        }
    }

    private final void follow(String taskId, String title, boolean report) {
        StateFlow<TaskState> stateFlowState = this.tasks.state(taskId);
        if (stateFlowState == null) {
            return;
        }
        synchronized (this.tracked) {
            if (this.tracked.add(taskId)) {
                Unit unit = Unit.INSTANCE;
                TaskState value = stateFlowState.getValue();
                updateView(taskId, title, value);
                if (report || !(value instanceof TaskState.Terminal)) {
                    BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C13642(report, value, stateFlowState, taskId, this, title, null), 3, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.FrontDesk$follow$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FrontDesk.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.FrontDesk$follow$2", f = "FrontDesk.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    static final class C13642 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TaskState $current;
        final /* synthetic */ boolean $report;
        final /* synthetic */ StateFlow<TaskState> $states;
        final /* synthetic */ String $taskId;
        final /* synthetic */ String $title;
        int label;
        final /* synthetic */ FrontDesk this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C13642(boolean z, TaskState taskState, StateFlow<? extends TaskState> stateFlow, String str, FrontDesk frontDesk, String str2, Continuation<? super C13642> continuation) {
            super(2, continuation);
            this.$report = z;
            this.$current = taskState;
            this.$states = stateFlow;
            this.$taskId = str;
            this.this$0 = frontDesk;
            this.$title = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13642(this.$report, this.$current, this.$states, this.$taskId, this.this$0, this.$title, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13642) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = this.$report ? 0 : this.$current;
                Flow flowTransformWhile = FlowKt.transformWhile(this.$states, new AnonymousClass1(null));
                final String str = this.$taskId;
                final FrontDesk frontDesk = this.this$0;
                final String str2 = this.$title;
                this.label = 1;
                if (flowTransformWhile.collect(new FlowCollector() { // from class: com.wangzan101.mika.core.frontdesk.FrontDesk.follow.2.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((TaskState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Object emit(TaskState taskState, Continuation<? super Unit> continuation) {
                        DeskEvent deskEventClassify = DeskEvents.INSTANCE.classify(str, objectRef.element, taskState);
                        objectRef.element = taskState;
                        frontDesk.updateView(str, str2, taskState);
                        if (deskEventClassify != null && frontDesk.policy.shouldReport(deskEventClassify)) {
                            frontDesk.reports.mo11252trySendJP2dKIU(new DeskReport(deskEventClassify, str2));
                        }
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
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.FrontDesk$follow$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: FrontDesk.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wangzan101/mika/core/agent/TaskState;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.FrontDesk$follow$2$1", f = "FrontDesk.kt", i = {0}, l = {134}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super TaskState>, TaskState, Continuation<? super Boolean>, Object> {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super TaskState> flowCollector, TaskState taskState, Continuation<? super Boolean> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = flowCollector;
                anonymousClass1.L$1 = taskState;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7 A[PHI: r1
  0x00d7: PHI (r1v35 java.lang.Long) = (r1v16 java.lang.Long), (r1v36 java.lang.Long) binds: [B:54:0x00e6, B:50:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    public final void updateView(String taskId, String title, TaskState state) {
        Object next;
        Long lValueOf;
        Long l;
        String str;
        String words;
        long updatedAt;
        ArrayList arrayListPlus;
        long jLongValue = this.clock.invoke().longValue();
        MutableStateFlow<List<DeskTaskView>> mutableStateFlow = this.views;
        while (true) {
            List<DeskTaskView> value = mutableStateFlow.getValue();
            List<DeskTaskView> list = value;
            DeskTaskPhase deskTaskPhaseDeskPhaseOf = (Intrinsics.areEqual(state, TaskState.Idle.INSTANCE) && this.tasks.queuePosition(taskId) == null) ? DeskTaskPhase.Running : FrontDeskKt.deskPhaseOf(state);
            String strLineOf = lineOf(state);
            List<DeskTaskView> list2 = list;
            Iterator<T> it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((DeskTaskView) next).getTaskId(), taskId));
            DeskTaskView deskTaskView = (DeskTaskView) next;
            List<String> recent = deskTaskView != null ? deskTaskView.getRecent() : null;
            if (recent == null) {
                recent = CollectionsKt.emptyList();
            }
            boolean z = deskTaskPhaseDeskPhaseOf == DeskTaskPhase.Running || deskTaskPhaseDeskPhaseOf == DeskTaskPhase.NeedsYou;
            if (strLineOf != null && z) {
                recent = CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends String>) CollectionsKt.minus(recent, strLineOf), strLineOf), 3);
            }
            List<String> list3 = recent;
            List<DeskStep> steps = deskTaskView != null ? deskTaskView.getSteps() : null;
            if (steps == null) {
                steps = CollectionsKt.emptyList();
            }
            if (strLineOf != null && z) {
                DeskStep deskStep = (DeskStep) CollectionsKt.lastOrNull((List) steps);
                if (!Intrinsics.areEqual(deskStep != null ? deskStep.getText() : null, strLineOf)) {
                    steps = CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends DeskStep>) steps, new DeskStep(strLineOf, jLongValue)), 60);
                }
            }
            List<DeskStep> list4 = steps;
            if (deskTaskView == null || (lValueOf = deskTaskView.getStartedAt()) == null) {
                lValueOf = Long.valueOf(jLongValue);
                lValueOf.longValue();
                if (deskTaskPhaseDeskPhaseOf != DeskTaskPhase.Queued) {
                    l = lValueOf;
                } else {
                    l = null;
                }
            } else {
                l = lValueOf;
            }
            boolean z2 = (deskTaskView != null && deskTaskView.getState() == deskTaskPhaseDeskPhaseOf && Intrinsics.areEqual(deskTaskView.getLine(), strLineOf)) ? false : true;
            if (deskTaskView == null || (goal = deskTaskView.getGoal()) == null) {
                DeskTaskEntry deskTaskEntry = this.ledger.get(taskId);
                if (deskTaskEntry == null || (words = deskTaskEntry.getWords()) == null) {
                    str = null;
                } else {
                    String str2 = words;
                    if (StringsKt.isBlank(str2)) {
                        str2 = null;
                    }
                    String goal = str2;
                    str = goal;
                }
            } else {
                str = goal;
            }
            DeskNeed deskNeedNeedOf = needOf(state);
            if (z2) {
                updatedAt = jLongValue;
            } else {
                Intrinsics.checkNotNull(deskTaskView);
                updatedAt = deskTaskView.getUpdatedAt();
            }
            MutableStateFlow<List<DeskTaskView>> mutableStateFlow2 = mutableStateFlow;
            long j = jLongValue;
            DeskTaskView deskTaskView2 = new DeskTaskView(taskId, title, deskTaskPhaseDeskPhaseOf, strLineOf, null, list3, str, l, list4, deskNeedNeedOf, updatedAt);
            if (deskTaskView == null) {
                arrayListPlus = CollectionsKt.plus((Collection<? extends DeskTaskView>) list, deskTaskView2);
            } else {
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (DeskTaskView deskTaskView3 : list2) {
                    if (Intrinsics.areEqual(deskTaskView3.getTaskId(), taskId)) {
                        deskTaskView3 = deskTaskView2;
                    }
                    arrayList.add(deskTaskView3);
                }
                arrayListPlus = arrayList;
            }
            List<DeskTaskView> list5 = arrayListPlus;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            for (DeskTaskView deskTaskView4 : list5) {
                arrayList2.add(deskTaskView4.copy((2031 & 1) != 0 ? deskTaskView4.taskId : null, (2031 & 2) != 0 ? deskTaskView4.title : null, (2031 & 4) != 0 ? deskTaskView4.state : null, (2031 & 8) != 0 ? deskTaskView4.line : null, (2031 & 16) != 0 ? deskTaskView4.position : deskTaskView4.getState() == DeskTaskPhase.Queued ? this.tasks.queuePosition(deskTaskView4.getTaskId()) : null, (2031 & 32) != 0 ? deskTaskView4.recent : null, (2031 & 64) != 0 ? deskTaskView4.goal : null, (2031 & 128) != 0 ? deskTaskView4.startedAt : null, (2031 & 256) != 0 ? deskTaskView4.steps : null, (2031 & 512) != 0 ? deskTaskView4.need : null, (2031 & 1024) != 0 ? deskTaskView4.updatedAt : 0L));
            }
            if (mutableStateFlow2.compareAndSet(value, arrayList2)) {
                return;
            }
            mutableStateFlow = mutableStateFlow2;
            jLongValue = j;
        }
    }

    private final DeskNeed needOf(TaskState state) {
        if (state instanceof TaskState.WaitingInput) {
            TaskState.WaitingInput waitingInput = (TaskState.WaitingInput) state;
            String string = StringsKt.trim((CharSequence) waitingInput.getPrompt()).toString();
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            String str = string;
            List<String> options = waitingInput.getOptions();
            return new DeskNeed(str, (options == null || options.isEmpty()) ? null : options, null, 4, null);
        }
        if (state instanceof TaskState.WaitingConfirmation) {
            return new DeskNeed(null, null, ActionKind.Confirm, 2, null);
        }
        if (state instanceof TaskState.WaitingTakeover) {
            String string2 = StringsKt.trim((CharSequence) ((TaskState.WaitingTakeover) state).getMessage()).toString();
            return new DeskNeed(StringsKt.isBlank(string2) ? null : string2, null, ActionKind.Takeover, 2, null);
        }
        if (!(state instanceof TaskState.Held)) {
            return null;
        }
        TaskState.Held held = (TaskState.Held) state;
        if (!held.getReason().getNeedsYou()) {
            return null;
        }
        String string3 = StringsKt.trim((CharSequence) held.getReason().getWhy()).toString();
        return new DeskNeed(StringsKt.isBlank(string3) ? null : string3, null, ActionKind.Prerequisite, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[Catch: Exception -> 0x00b9, CancellationException -> 0x00cd, TryCatch #3 {CancellationException -> 0x00cd, Exception -> 0x00b9, blocks: (B:18:0x0049, B:46:0x00b5, B:41:0x009e, B:43:0x00a6, B:21:0x005a), top: B:60:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.wangzan101.mika.core.frontdesk.FrontDesk] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.wangzan101.mika.core.frontdesk.FrontDesk] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.wangzan101.mika.core.frontdesk.FrontDesk] */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.wangzan101.mika.core.frontdesk.FrontDesk] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.wangzan101.mika.core.frontdesk.DeskReport] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2, types: [T] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.wangzan101.mika.core.frontdesk.DeskReport, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.wangzan101.mika.core.frontdesk.DeskSurface, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.wangzan101.mika.core.frontdesk.DeskReport, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.wangzan101.mika.core.frontdesk.DeskReport] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00a4 -> B:46:0x00b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00b2 -> B:46:0x00b5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:54:0x00cb
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final java.lang.Object deliver(com.wangzan101.mika.core.frontdesk.DeskReport r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.frontdesk.FrontDesk.deliver(com.wangzan101.mika.core.frontdesk.DeskReport, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object record(DeskReport deskReport, Continuation<? super Unit> continuation) {
        C13651 c13651;
        if (continuation instanceof C13651) {
            c13651 = (C13651) continuation;
            if ((c13651.label & Integer.MIN_VALUE) != 0) {
                c13651.label -= Integer.MIN_VALUE;
            } else {
                c13651 = new C13651(continuation);
            }
        } else {
            c13651 = new C13651(continuation);
        }
        Object obj = c13651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13651.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeskSink deskSink = this.sink;
                String str = this.conversationId;
                c13651.label = 1;
                if (deskSink.record(str, deskReport, c13651) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    private final String lineOf(TaskState state) {
        if (state instanceof TaskState.Running) {
            return DeskLinesKt.deskLine(((TaskState.Running) state).getNarration());
        }
        if (state instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) state;
            if (!held.getReason().getQueued()) {
                return DeskLinesKt.deskLine(held.getReason().getWhy());
            }
        } else {
            if (state instanceof TaskState.WaitingInput) {
                return DeskLinesKt.deskLine(((TaskState.WaitingInput) state).getPrompt());
            }
            if (state instanceof TaskState.WaitingTakeover) {
                return DeskLinesKt.deskLine(((TaskState.WaitingTakeover) state).getMessage());
            }
            if (state instanceof TaskState.Succeeded) {
                return DeskLinesKt.deskLine(((TaskState.Succeeded) state).getAnswer());
            }
            if (state instanceof TaskState.Failed) {
                return DeskLinesKt.deskLine(((TaskState.Failed) state).getReason());
            }
        }
        return null;
    }
}
