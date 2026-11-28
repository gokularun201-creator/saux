package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.action.ActionExecutor;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.replay.ReplayOutcome;
import com.wangzan101.mika.core.learn.replay.Replayer;
import com.wangzan101.mika.core.learn.replay.Route;
import com.wangzan101.mika.core.learn.replay.RouteChoice;
import com.wangzan101.mika.core.learn.replay.RouteMatcher;
import com.wangzan101.mika.core.learn.replay.RouteStep;
import com.wangzan101.mika.core.learn.replay.RouteStore;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.screen.map.ScreenGraph;
import com.wangzan101.mika.core.screen.map.ScreenMapStore;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.knowledge.FileRouteStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RouteReplay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 62\u00020\u0001:\u00016Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u001a\u001a\u00020\tJ>\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0086@¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0086@¢\u0006\u0002\u00101J*\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\u001c2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0007H\u0082@¢\u0006\u0002\u00105R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u00067"}, d2 = {"Lcom/wangzan101/mika/core/agent/RouteReplay;", "", FileRouteStore.DIR, "Lcom/wangzan101/mika/core/learn/replay/RouteMatcher;", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "gate", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "show", "Lcom/wangzan101/mika/core/agent/TaskState$Running;", "emit", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "clock", "Lkotlin/Function0;", "", "screenMaps", "Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;", "<init>", "(Lcom/wangzan101/mika/core/learn/replay/RouteMatcher;Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;)V", "Lkotlin/jvm/functions/Function1;", "replayed", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/learn/replay/Route;", "Lcom/wangzan101/mika/core/learn/replay/ReplayOutcome;", "reset", "dumpTool", "", "getDumpTool", "()Ljava/lang/String;", "run", "Lcom/wangzan101/mika/core/screen/observation/Place;", "task", "history", "", "Lcom/wangzan101/mika/core/model/Message;", "executor", "Lcom/wangzan101/mika/core/action/ActionExecutor;", "ctx", "Lcom/wangzan101/mika/core/agent/ContextBuilder;", "track", "Lcom/wangzan101/mika/core/agent/StepTrack;", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/action/ActionExecutor;Lcom/wangzan101/mika/core/agent/ContextBuilder;Lcom/wangzan101/mika/core/agent/StepTrack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noteResult", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "outcome", "Lcom/wangzan101/mika/core/agent/RunOutcome;", "(Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/core/agent/RunOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "id", "change", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteReplay {
    public static final String REPLAY_NOTE = "按以往的做法操作";
    public static final int ROUTE_MISSES_TO_DISABLE = 2;
    private final Function0<Long> clock;
    private final Function1<RunEvent, Unit> emit;
    private final Function1<Continuation<? super Unit>, Object> gate;
    private Pair<Route, ? extends ReplayOutcome> replayed;
    private final RouteMatcher routes;
    private final ScreenMapStore screenMaps;
    private final Function1<TaskState.Running, Unit> show;
    private final ToolDispatcher tools;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.RouteReplay$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: RouteReplay.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.RouteReplay", f = "RouteReplay.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4}, l = {58, 84, 86, 111, 124}, m = "run", n = {"history", "executor", "ctx", "track", "history", "ctx", "track", "choice", "history", "ctx", "track", "choice", "out", "history", "ctx", "track", "head", "history", "track", "looked"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return RouteReplay.this.run(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.RouteReplay$update$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteReplay.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.RouteReplay", f = "RouteReplay.kt", i = {}, l = {144}, m = "update", n = {}, s = {})
    static final class C12511 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12511(Continuation<? super C12511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteReplay.this.update(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RouteReplay(RouteMatcher routes, ToolDispatcher tools, Function1<? super Continuation<? super Unit>, ? extends Object> gate, Function1<? super TaskState.Running, Unit> show, Function1<? super RunEvent, Unit> emit, Function0<Long> clock, ScreenMapStore screenMapStore) {
        Intrinsics.checkNotNullParameter(routes, "routes");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(show, "show");
        Intrinsics.checkNotNullParameter(emit, "emit");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.routes = routes;
        this.tools = tools;
        this.gate = gate;
        this.show = show;
        this.emit = emit;
        this.clock = clock;
        this.screenMaps = screenMapStore;
    }

    public /* synthetic */ RouteReplay(RouteMatcher routeMatcher, ToolDispatcher toolDispatcher, Function1 function1, Function1 function2, Function1 function3, Function0 function0, ScreenMapStore screenMapStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(routeMatcher, toolDispatcher, function1, function2, function3, function0, (i & 64) != 0 ? null : screenMapStore);
    }

    public final void reset() {
        this.replayed = null;
    }

    private final String getDumpTool() {
        String strNameOf = this.tools.getIndex().nameOf(Verb.ListElements, this.tools.getSurface());
        Intrinsics.checkNotNull(strNameOf);
        return strNameOf;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0389  */
    /* JADX WARN: Code duplicated, block: B:104:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:106:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:108:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:120:0x047b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x047c  */
    /* JADX WARN: Code duplicated, block: B:124:0x049b  */
    /* JADX WARN: Code duplicated, block: B:125:0x049c  */
    /* JADX WARN: Code duplicated, block: B:135:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:136:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:139:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:141:0x0530  */
    /* JADX WARN: Code duplicated, block: B:142:0x0535  */
    /* JADX WARN: Code duplicated, block: B:144:0x0538  */
    /* JADX WARN: Code duplicated, block: B:148:0x0555 A[LOOP:0: B:146:0x054f->B:148:0x0555, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x059b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:152:0x059c  */
    /* JADX WARN: Code duplicated, block: B:155:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:157:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:160:0x062d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0632  */
    /* JADX WARN: Code duplicated, block: B:164:0x0635  */
    /* JADX WARN: Code duplicated, block: B:204:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x0135  */
    /* JADX WARN: Code duplicated, block: B:64:0x0193 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0194  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:79:0x024d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x027a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0288  */
    /* JADX WARN: Code duplicated, block: B:84:0x0290  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:92:0x0300  */
    /* JADX WARN: Code duplicated, block: B:95:0x0342  */
    /* JADX WARN: Code duplicated, block: B:96:0x0357  */
    /* JADX WARN: Code duplicated, block: B:98:0x035a  */
    /* JADX WARN: Code duplicated, block: B:99:0x035d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [T, com.wangzan101.mika.core.agent.TaskState$Running] */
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
    public final Object run(String str, List<Message> list, ActionExecutor actionExecutor, ContextBuilder contextBuilder, StepTrack stepTrack, Continuation<? super Place> continuation) {
        AnonymousClass1 anonymousClass1;
        List<Message> list2;
        ActionExecutor actionExecutor2;
        ContextBuilder contextBuilder2;
        StepTrack stepTrack2;
        List<Message> list3;
        ContextBuilder contextBuilder3;
        RouteChoice routeChoice;
        ContextBuilder contextBuilder4;
        StepTrack stepTrack3;
        ActionExecutor actionExecutor3;
        String str2;
        ScreenGraph screenGraph;
        List<Message> list4;
        Object objRun;
        RouteChoice routeChoice2;
        List<Message> list5;
        ScreenMapStore screenMapStore;
        ScreenGraph screenGraphLoad;
        final ReplayOutcome replayOutcome;
        String id;
        Function1<? super Route, Route> function1;
        ContextBuilder contextBuilder5;
        StepTrack stepTrack4;
        ReplayOutcome replayOutcome2;
        List<RouteStep> steps;
        ArrayList arrayList;
        int i;
        String strJoinToString$default;
        String str3;
        String str4;
        String str5;
        ReplayOutcome.Diverged diverged;
        String error;
        String str6;
        String str7;
        String screenMap;
        String str8;
        String str9;
        String str10;
        StepTrack stepTrack5;
        ContextBuilder contextBuilder6;
        AnonymousClass1 anonymousClass2;
        List<Message> list6;
        StepTrack stepTrack6;
        List<Message> list7;
        ContextBuilder contextBuilder7;
        ToolExecution toolExecution;
        JsonObject content;
        Object obj;
        Object obj2;
        StepTrack stepTrack7;
        List<Observation> listEmptyList;
        ArrayList arrayList2;
        Iterator<T> it;
        Object objImageNow;
        ToolExecution toolExecution2;
        StepTrack stepTrack8;
        List<Message> list8;
        Pair pair;
        final RouteReplay routeReplay = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = routeReplay.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = routeReplay.new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            try {
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(objWithContext);
                        try {
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            RouteReplay$run$choice$1 routeReplay$run$choice$1 = new RouteReplay$run$choice$1(routeReplay, str, null);
                            list2 = list;
                            try {
                                anonymousClass1.L$0 = list2;
                                actionExecutor2 = actionExecutor;
                                try {
                                    anonymousClass1.L$1 = actionExecutor2;
                                    contextBuilder2 = contextBuilder;
                                    try {
                                        anonymousClass1.L$2 = contextBuilder2;
                                        stepTrack2 = stepTrack;
                                        try {
                                            anonymousClass1.L$3 = stepTrack2;
                                            anonymousClass1.label = 1;
                                            objWithContext = BuildersKt.withContext(io2, routeReplay$run$choice$1, anonymousClass1);
                                            if (objWithContext == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            list3 = list2;
                                            contextBuilder3 = contextBuilder2;
                                        } catch (Exception unused) {
                                            routeChoice = null;
                                            contextBuilder4 = contextBuilder2;
                                            list3 = list2;
                                        }
                                    } catch (Exception unused2) {
                                        stepTrack2 = stepTrack;
                                        routeChoice = null;
                                        contextBuilder4 = contextBuilder2;
                                        list3 = list2;
                                        stepTrack3 = stepTrack2;
                                        actionExecutor3 = actionExecutor2;
                                        if (routeChoice == null) {
                                            return null;
                                        }
                                        int size = routeChoice.getRoute().getSteps().size();
                                        str2 = (String) CollectionsKt.firstOrNull((List) routeChoice.getRoute().getPackages());
                                        if (str2 != null) {
                                            screenMapStore = routeReplay.screenMaps;
                                            if (screenMapStore != null) {
                                                screenGraphLoad = screenMapStore.load(str2);
                                            } else {
                                                screenGraphLoad = null;
                                            }
                                            screenGraph = screenGraphLoad;
                                        } else {
                                            screenGraph = null;
                                        }
                                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                        objectRef.element = new TaskState.Running(0, REPLAY_NOTE, null, new RunProgress.Replay(1, size), null, null, null, null, 244, null);
                                        routeReplay.show.invoke(objectRef.element);
                                        list4 = list3;
                                        Replayer replayer = new Replayer(routeReplay.tools, actionExecutor3, routeReplay.gate, new RunSink() { // from class: com.wangzan101.mika.core.agent.RouteReplay$run$replayer$1
                                            @Override // com.wangzan101.mika.core.run.record.RunSink
                                            public void media(int mediaId, byte[] png) {
                                                Intrinsics.checkNotNullParameter(png, "png");
                                            }

                                            /* JADX WARN: Type inference failed for: r14v3, types: [T, com.wangzan101.mika.core.agent.TaskState$Running] */
                                            @Override // com.wangzan101.mika.core.run.record.RunSink
                                            public void event(RunEvent e) {
                                                Intrinsics.checkNotNullParameter(e, "e");
                                                this.this$0.emit.invoke(e);
                                                if (e instanceof RunEvent.Replay) {
                                                    RunEvent.Replay replay = (RunEvent.Replay) e;
                                                    if (!replay.getMatched() || replay.getStep() >= replay.getTotal()) {
                                                        return;
                                                    }
                                                    Ref.ObjectRef<TaskState.Running> objectRef2 = objectRef;
                                                    TaskState.Running running = objectRef2.element;
                                                    objectRef2.element = running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : new RunProgress.Replay(replay.getStep() + 1, replay.getTotal()), (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null);
                                                    this.this$0.show.invoke(objectRef.element);
                                                }
                                            }
                                        }, routeReplay.clock, screenGraph);
                                        anonymousClass1.L$0 = list4;
                                        anonymousClass1.L$1 = contextBuilder4;
                                        anonymousClass1.L$2 = stepTrack3;
                                        anonymousClass1.L$3 = routeChoice;
                                        anonymousClass1.label = 2;
                                        objRun = replayer.run(routeChoice, anonymousClass1);
                                        if (objRun == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        routeChoice2 = routeChoice;
                                        list5 = list4;
                                        objWithContext = objRun;
                                        replayOutcome = (ReplayOutcome) objWithContext;
                                        routeReplay.replayed = TuplesKt.to(routeChoice2.getRoute(), replayOutcome);
                                        id = routeChoice2.getRoute().getId();
                                        function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.RouteReplay$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                return RouteReplay.run$lambda$1(replayOutcome, routeReplay, (Route) obj3);
                                            }
                                        };
                                        anonymousClass1.L$0 = list5;
                                        anonymousClass1.L$1 = contextBuilder4;
                                        anonymousClass1.L$2 = stepTrack3;
                                        anonymousClass1.L$3 = routeChoice2;
                                        anonymousClass1.L$4 = replayOutcome;
                                        anonymousClass1.label = 3;
                                        if (routeReplay.update(id, function1, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        contextBuilder5 = contextBuilder4;
                                        stepTrack4 = stepTrack3;
                                        replayOutcome2 = replayOutcome;
                                        steps = routeChoice2.getRoute().getSteps();
                                        List listTake = CollectionsKt.take(steps, replayOutcome2.getDone());
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                                        i = 0;
                                        for (Object obj3 : listTake) {
                                            int i3 = i + 1;
                                            if (i < 0) {
                                                CollectionsKt.throwIndexOverflow();
                                            }
                                            arrayList.add(i3 + ". " + Replayer.INSTANCE.describe((RouteStep) obj3, routeChoice2.getSlots()));
                                            i = i3;
                                        }
                                        strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
                                        if (replayOutcome2 instanceof ReplayOutcome.Completed) {
                                            str5 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", strJoinToString$default));
                                            anonymousClass1 = anonymousClass1;
                                            stepTrack4 = stepTrack4;
                                            list5 = list5;
                                            contextBuilder5 = contextBuilder5;
                                        } else {
                                            if (replayOutcome2 instanceof ReplayOutcome.Diverged) {
                                                diverged = (ReplayOutcome.Diverged) replayOutcome2;
                                                error = diverged.getError();
                                                if (error != null) {
                                                    str6 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", error));
                                                } else {
                                                    str6 = null;
                                                }
                                                if (str6 == null) {
                                                    str6 = "";
                                                }
                                                if (diverged.getExecuted()) {
                                                    str7 = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                                } else {
                                                    str7 = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                                }
                                                screenMap = diverged.getScreenMap();
                                                if (screenMap != null) {
                                                    str8 = Feedback.INSTANCE.format("replay.screen_map", TuplesKt.to("map", screenMap));
                                                } else {
                                                    str8 = null;
                                                }
                                                if (str8 == null) {
                                                    str9 = "";
                                                } else {
                                                    str9 = str8;
                                                }
                                                Feedback feedback = Feedback.INSTANCE;
                                                Pair<String, ? extends Object>[] pairArr = new Pair[4];
                                                pairArr[0] = TuplesKt.to("done", Boxing.boxInt(diverged.getDone()));
                                                pairArr[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                                str10 = strJoinToString$default;
                                                if (str10.length() == 0) {
                                                    str10 = Feedback.INSTANCE.get("replay.no_steps");
                                                }
                                                pairArr[2] = TuplesKt.to("steps", str10);
                                                pairArr[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, str7 + str9);
                                                str4 = feedback.format("replay.progress", pairArr);
                                            } else {
                                                stepTrack4 = stepTrack4;
                                                list5 = list5;
                                                contextBuilder5 = contextBuilder5;
                                                if (!(replayOutcome2 instanceof ReplayOutcome.StoppedForConfirmation)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                Feedback feedback2 = Feedback.INSTANCE;
                                                Pair<String, ? extends Object>[] pairArr2 = new Pair[4];
                                                ReplayOutcome.StoppedForConfirmation stoppedForConfirmation = (ReplayOutcome.StoppedForConfirmation) replayOutcome2;
                                                pairArr2[0] = TuplesKt.to("done", Boxing.boxInt(stoppedForConfirmation.getDone()));
                                                pairArr2[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                                str3 = strJoinToString$default;
                                                if (str3.length() == 0) {
                                                    str3 = Feedback.INSTANCE.get("replay.no_steps");
                                                }
                                                pairArr2[2] = TuplesKt.to("steps", str3);
                                                pairArr2[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(stoppedForConfirmation.getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(stoppedForConfirmation.getDone()), routeChoice2.getSlots()))));
                                                str4 = feedback2.format("replay.progress", pairArr2);
                                            }
                                            str5 = str4;
                                            routeReplay = this;
                                        }
                                        ToolDispatcher toolDispatcher = routeReplay.tools;
                                        Part.ToolCall toolCall = new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                                        Integer numBoxInt = Boxing.boxInt(0);
                                        anonymousClass2 = anonymousClass1;
                                        list6 = list5;
                                        anonymousClass2.L$0 = list6;
                                        contextBuilder6 = contextBuilder5;
                                        anonymousClass2.L$1 = contextBuilder6;
                                        stepTrack5 = stepTrack4;
                                        anonymousClass2.L$2 = stepTrack5;
                                        anonymousClass2.L$3 = str5;
                                        anonymousClass2.L$4 = null;
                                        anonymousClass2.label = 4;
                                        objWithContext = toolDispatcher.executeRead(toolCall, numBoxInt, anonymousClass2);
                                        coroutine_suspended = coroutine_suspended;
                                        if (objWithContext == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        stepTrack6 = stepTrack5;
                                        list7 = list6;
                                        contextBuilder7 = contextBuilder6;
                                        if (Intrinsics.areEqual(((ToolExecution) objWithContext).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                            objWithContext = null;
                                        }
                                        toolExecution = (ToolExecution) objWithContext;
                                        if (toolExecution != null) {
                                            content = toolExecution.getContent();
                                        } else {
                                            content = null;
                                        }
                                        if (content != null) {
                                            List<Message> list9 = list7;
                                            obj2 = coroutine_suspended;
                                            stepTrack7 = stepTrack6;
                                            list9.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                            Role role = Role.Tool;
                                            String string = content.toString();
                                            if (toolExecution != null) {
                                                listEmptyList = toolExecution.getObservations();
                                            } else {
                                                listEmptyList = null;
                                            }
                                            if (listEmptyList == null) {
                                                listEmptyList = CollectionsKt.emptyList();
                                            }
                                            List<Observation> list10 = listEmptyList;
                                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list10, 10));
                                            it = list10.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                            }
                                            list9.add(new Message(role, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string, false, arrayList2)), Author.Mika, false, 8, null));
                                            ToolDispatcher toolDispatcher2 = routeReplay.tools;
                                            anonymousClass2.L$0 = list7;
                                            anonymousClass2.L$1 = stepTrack7;
                                            anonymousClass2.L$2 = toolExecution;
                                            obj = null;
                                            anonymousClass2.L$3 = null;
                                            anonymousClass2.L$4 = null;
                                            anonymousClass2.label = 5;
                                            objImageNow = toolDispatcher2.imageNow(anonymousClass2);
                                            if (objImageNow == obj2) {
                                                return obj2;
                                            }
                                            toolExecution2 = toolExecution;
                                            objWithContext = objImageNow;
                                            stepTrack8 = stepTrack7;
                                            list8 = list7;
                                            pair = (Pair) objWithContext;
                                            if (pair != null) {
                                                list8.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay.tools.modelImage((byte[]) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()))}), Author.Mika, false, 8, null));
                                                Unit unit = Unit.INSTANCE;
                                            }
                                            toolExecution = toolExecution2;
                                            stepTrack6 = stepTrack8;
                                        } else {
                                            obj = null;
                                            list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                        stepTrack6.markRecovery();
                                        if (toolExecution != null) {
                                        }
                                    }
                                } catch (Exception unused3) {
                                    contextBuilder2 = contextBuilder;
                                    stepTrack2 = stepTrack;
                                    routeChoice = null;
                                    contextBuilder4 = contextBuilder2;
                                    list3 = list2;
                                    stepTrack3 = stepTrack2;
                                    actionExecutor3 = actionExecutor2;
                                    if (routeChoice == null) {
                                        return null;
                                    }
                                    int size2 = routeChoice.getRoute().getSteps().size();
                                    str2 = (String) CollectionsKt.firstOrNull((List) routeChoice.getRoute().getPackages());
                                    if (str2 != null) {
                                        screenMapStore = routeReplay.screenMaps;
                                        if (screenMapStore != null) {
                                            screenGraphLoad = screenMapStore.load(str2);
                                        } else {
                                            screenGraphLoad = null;
                                        }
                                        screenGraph = screenGraphLoad;
                                    } else {
                                        screenGraph = null;
                                    }
                                    final Ref.ObjectRef<TaskState.Running> objectRef2 = new Ref.ObjectRef();
                                    objectRef2.element = new TaskState.Running(0, REPLAY_NOTE, null, new RunProgress.Replay(1, size2), null, null, null, null, 244, null);
                                    routeReplay.show.invoke(objectRef2.element);
                                    list4 = list3;
                                    Replayer replayer2 = new Replayer(routeReplay.tools, actionExecutor3, routeReplay.gate, new RunSink() { // from class: com.wangzan101.mika.core.agent.RouteReplay$run$replayer$1
                                        @Override // com.wangzan101.mika.core.run.record.RunSink
                                        public void media(int mediaId, byte[] png) {
                                            Intrinsics.checkNotNullParameter(png, "png");
                                        }

                                        /* JADX WARN: Type inference failed for: r14v3, types: [T, com.wangzan101.mika.core.agent.TaskState$Running] */
                                        @Override // com.wangzan101.mika.core.run.record.RunSink
                                        public void event(RunEvent e) {
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            this.this$0.emit.invoke(e);
                                            if (e instanceof RunEvent.Replay) {
                                                RunEvent.Replay replay = (RunEvent.Replay) e;
                                                if (!replay.getMatched() || replay.getStep() >= replay.getTotal()) {
                                                    return;
                                                }
                                                Ref.ObjectRef<TaskState.Running> objectRef3 = objectRef2;
                                                TaskState.Running running = objectRef3.element;
                                                objectRef3.element = running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : new RunProgress.Replay(replay.getStep() + 1, replay.getTotal()), (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null);
                                                this.this$0.show.invoke(objectRef2.element);
                                            }
                                        }
                                    }, routeReplay.clock, screenGraph);
                                    anonymousClass1.L$0 = list4;
                                    anonymousClass1.L$1 = contextBuilder4;
                                    anonymousClass1.L$2 = stepTrack3;
                                    anonymousClass1.L$3 = routeChoice;
                                    anonymousClass1.label = 2;
                                    objRun = replayer2.run(routeChoice, anonymousClass1);
                                    if (objRun == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    routeChoice2 = routeChoice;
                                    list5 = list4;
                                    objWithContext = objRun;
                                    replayOutcome = (ReplayOutcome) objWithContext;
                                    routeReplay.replayed = TuplesKt.to(routeChoice2.getRoute(), replayOutcome);
                                    id = routeChoice2.getRoute().getId();
                                    function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.RouteReplay$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            return RouteReplay.run$lambda$1(replayOutcome, routeReplay, (Route) obj4);
                                        }
                                    };
                                    anonymousClass1.L$0 = list5;
                                    anonymousClass1.L$1 = contextBuilder4;
                                    anonymousClass1.L$2 = stepTrack3;
                                    anonymousClass1.L$3 = routeChoice2;
                                    anonymousClass1.L$4 = replayOutcome;
                                    anonymousClass1.label = 3;
                                    if (routeReplay.update(id, function1, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    contextBuilder5 = contextBuilder4;
                                    stepTrack4 = stepTrack3;
                                    replayOutcome2 = replayOutcome;
                                    steps = routeChoice2.getRoute().getSteps();
                                    List listTake2 = CollectionsKt.take(steps, replayOutcome2.getDone());
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake2, 10));
                                    i = 0;
                                    while (r5.hasNext()) {
                                        int i4 = i + 1;
                                        if (i < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        arrayList.add(i4 + ". " + Replayer.INSTANCE.describe((RouteStep) obj3, routeChoice2.getSlots()));
                                        i = i4;
                                    }
                                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
                                    if (replayOutcome2 instanceof ReplayOutcome.Completed) {
                                        str5 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", strJoinToString$default));
                                        anonymousClass1 = anonymousClass1;
                                        stepTrack4 = stepTrack4;
                                        list5 = list5;
                                        contextBuilder5 = contextBuilder5;
                                    } else {
                                        if (replayOutcome2 instanceof ReplayOutcome.Diverged) {
                                            diverged = (ReplayOutcome.Diverged) replayOutcome2;
                                            error = diverged.getError();
                                            if (error != null) {
                                                str6 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", error));
                                            } else {
                                                str6 = null;
                                            }
                                            if (str6 == null) {
                                                str6 = "";
                                            }
                                            if (diverged.getExecuted()) {
                                                str7 = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                            } else {
                                                str7 = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                            }
                                            screenMap = diverged.getScreenMap();
                                            if (screenMap != null) {
                                                str8 = Feedback.INSTANCE.format("replay.screen_map", TuplesKt.to("map", screenMap));
                                            } else {
                                                str8 = null;
                                            }
                                            if (str8 == null) {
                                                str9 = "";
                                            } else {
                                                str9 = str8;
                                            }
                                            Feedback feedback3 = Feedback.INSTANCE;
                                            Pair<String, ? extends Object>[] pairArr3 = new Pair[4];
                                            pairArr3[0] = TuplesKt.to("done", Boxing.boxInt(diverged.getDone()));
                                            pairArr3[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                            str10 = strJoinToString$default;
                                            if (str10.length() == 0) {
                                                str10 = Feedback.INSTANCE.get("replay.no_steps");
                                            }
                                            pairArr3[2] = TuplesKt.to("steps", str10);
                                            pairArr3[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, str7 + str9);
                                            str4 = feedback3.format("replay.progress", pairArr3);
                                        } else {
                                            stepTrack4 = stepTrack4;
                                            list5 = list5;
                                            contextBuilder5 = contextBuilder5;
                                            if (!(replayOutcome2 instanceof ReplayOutcome.StoppedForConfirmation)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            Feedback feedback4 = Feedback.INSTANCE;
                                            Pair<String, ? extends Object>[] pairArr4 = new Pair[4];
                                            ReplayOutcome.StoppedForConfirmation stoppedForConfirmation2 = (ReplayOutcome.StoppedForConfirmation) replayOutcome2;
                                            pairArr4[0] = TuplesKt.to("done", Boxing.boxInt(stoppedForConfirmation2.getDone()));
                                            pairArr4[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                            str3 = strJoinToString$default;
                                            if (str3.length() == 0) {
                                                str3 = Feedback.INSTANCE.get("replay.no_steps");
                                            }
                                            pairArr4[2] = TuplesKt.to("steps", str3);
                                            pairArr4[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(stoppedForConfirmation2.getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(stoppedForConfirmation2.getDone()), routeChoice2.getSlots()))));
                                            str4 = feedback4.format("replay.progress", pairArr4);
                                        }
                                        str5 = str4;
                                        routeReplay = this;
                                    }
                                    ToolDispatcher toolDispatcher3 = routeReplay.tools;
                                    Part.ToolCall toolCall2 = new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                                    Integer numBoxInt2 = Boxing.boxInt(0);
                                    anonymousClass2 = anonymousClass1;
                                    list6 = list5;
                                    anonymousClass2.L$0 = list6;
                                    contextBuilder6 = contextBuilder5;
                                    anonymousClass2.L$1 = contextBuilder6;
                                    stepTrack5 = stepTrack4;
                                    anonymousClass2.L$2 = stepTrack5;
                                    anonymousClass2.L$3 = str5;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 4;
                                    objWithContext = toolDispatcher3.executeRead(toolCall2, numBoxInt2, anonymousClass2);
                                    coroutine_suspended = coroutine_suspended;
                                    if (objWithContext == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    stepTrack6 = stepTrack5;
                                    list7 = list6;
                                    contextBuilder7 = contextBuilder6;
                                    if (Intrinsics.areEqual(((ToolExecution) objWithContext).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                        objWithContext = null;
                                    }
                                    toolExecution = (ToolExecution) objWithContext;
                                    if (toolExecution != null) {
                                        content = toolExecution.getContent();
                                    } else {
                                        content = null;
                                    }
                                    if (content != null) {
                                        List<Message> list11 = list7;
                                        obj2 = coroutine_suspended;
                                        stepTrack7 = stepTrack6;
                                        list11.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                        Role role2 = Role.Tool;
                                        String string2 = content.toString();
                                        if (toolExecution != null) {
                                            listEmptyList = toolExecution.getObservations();
                                        } else {
                                            listEmptyList = null;
                                        }
                                        if (listEmptyList == null) {
                                            listEmptyList = CollectionsKt.emptyList();
                                        }
                                        List<Observation> list12 = listEmptyList;
                                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
                                        it = list12.iterator();
                                        while (it.hasNext()) {
                                            arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                        }
                                        list11.add(new Message(role2, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string2, false, arrayList2)), Author.Mika, false, 8, null));
                                        ToolDispatcher toolDispatcher4 = routeReplay.tools;
                                        anonymousClass2.L$0 = list7;
                                        anonymousClass2.L$1 = stepTrack7;
                                        anonymousClass2.L$2 = toolExecution;
                                        obj = null;
                                        anonymousClass2.L$3 = null;
                                        anonymousClass2.L$4 = null;
                                        anonymousClass2.label = 5;
                                        objImageNow = toolDispatcher4.imageNow(anonymousClass2);
                                        if (objImageNow == obj2) {
                                            return obj2;
                                        }
                                        toolExecution2 = toolExecution;
                                        objWithContext = objImageNow;
                                        stepTrack8 = stepTrack7;
                                        list8 = list7;
                                        pair = (Pair) objWithContext;
                                        if (pair != null) {
                                            list8.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay.tools.modelImage((byte[]) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()))}), Author.Mika, false, 8, null));
                                            Unit unit3 = Unit.INSTANCE;
                                        }
                                        toolExecution = toolExecution2;
                                        stepTrack6 = stepTrack8;
                                    } else {
                                        obj = null;
                                        list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                        Unit unit4 = Unit.INSTANCE;
                                    }
                                    stepTrack6.markRecovery();
                                    if (toolExecution != null) {
                                    }
                                }
                            } catch (Exception unused4) {
                                actionExecutor2 = actionExecutor;
                                contextBuilder2 = contextBuilder;
                                stepTrack2 = stepTrack;
                                routeChoice = null;
                                contextBuilder4 = contextBuilder2;
                                list3 = list2;
                                stepTrack3 = stepTrack2;
                                actionExecutor3 = actionExecutor2;
                                if (routeChoice == null) {
                                    return null;
                                }
                                int size3 = routeChoice.getRoute().getSteps().size();
                                str2 = (String) CollectionsKt.firstOrNull((List) routeChoice.getRoute().getPackages());
                                if (str2 != null) {
                                    screenMapStore = routeReplay.screenMaps;
                                    if (screenMapStore != null) {
                                        screenGraphLoad = screenMapStore.load(str2);
                                    } else {
                                        screenGraphLoad = null;
                                    }
                                    screenGraph = screenGraphLoad;
                                } else {
                                    screenGraph = null;
                                }
                                final Ref.ObjectRef<TaskState.Running> objectRef3 = new Ref.ObjectRef();
                                objectRef3.element = new TaskState.Running(0, REPLAY_NOTE, null, new RunProgress.Replay(1, size3), null, null, null, null, 244, null);
                                routeReplay.show.invoke(objectRef3.element);
                                list4 = list3;
                                Replayer replayer3 = new Replayer(routeReplay.tools, actionExecutor3, routeReplay.gate, new RunSink() { // from class: com.wangzan101.mika.core.agent.RouteReplay$run$replayer$1
                                    @Override // com.wangzan101.mika.core.run.record.RunSink
                                    public void media(int mediaId, byte[] png) {
                                        Intrinsics.checkNotNullParameter(png, "png");
                                    }

                                    /* JADX WARN: Type inference failed for: r14v3, types: [T, com.wangzan101.mika.core.agent.TaskState$Running] */
                                    @Override // com.wangzan101.mika.core.run.record.RunSink
                                    public void event(RunEvent e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        this.this$0.emit.invoke(e);
                                        if (e instanceof RunEvent.Replay) {
                                            RunEvent.Replay replay = (RunEvent.Replay) e;
                                            if (!replay.getMatched() || replay.getStep() >= replay.getTotal()) {
                                                return;
                                            }
                                            Ref.ObjectRef<TaskState.Running> objectRef4 = objectRef3;
                                            TaskState.Running running = objectRef4.element;
                                            objectRef4.element = running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : new RunProgress.Replay(replay.getStep() + 1, replay.getTotal()), (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null);
                                            this.this$0.show.invoke(objectRef3.element);
                                        }
                                    }
                                }, routeReplay.clock, screenGraph);
                                anonymousClass1.L$0 = list4;
                                anonymousClass1.L$1 = contextBuilder4;
                                anonymousClass1.L$2 = stepTrack3;
                                anonymousClass1.L$3 = routeChoice;
                                anonymousClass1.label = 2;
                                objRun = replayer3.run(routeChoice, anonymousClass1);
                                if (objRun == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                routeChoice2 = routeChoice;
                                list5 = list4;
                                objWithContext = objRun;
                                replayOutcome = (ReplayOutcome) objWithContext;
                                routeReplay.replayed = TuplesKt.to(routeChoice2.getRoute(), replayOutcome);
                                id = routeChoice2.getRoute().getId();
                                function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.RouteReplay$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        return RouteReplay.run$lambda$1(replayOutcome, routeReplay, (Route) obj4);
                                    }
                                };
                                anonymousClass1.L$0 = list5;
                                anonymousClass1.L$1 = contextBuilder4;
                                anonymousClass1.L$2 = stepTrack3;
                                anonymousClass1.L$3 = routeChoice2;
                                anonymousClass1.L$4 = replayOutcome;
                                anonymousClass1.label = 3;
                                if (routeReplay.update(id, function1, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                contextBuilder5 = contextBuilder4;
                                stepTrack4 = stepTrack3;
                                replayOutcome2 = replayOutcome;
                                steps = routeChoice2.getRoute().getSteps();
                                List listTake3 = CollectionsKt.take(steps, replayOutcome2.getDone());
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake3, 10));
                                i = 0;
                                while (r5.hasNext()) {
                                    int i5 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    arrayList.add(i5 + ". " + Replayer.INSTANCE.describe((RouteStep) obj3, routeChoice2.getSlots()));
                                    i = i5;
                                }
                                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
                                if (replayOutcome2 instanceof ReplayOutcome.Completed) {
                                    str5 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", strJoinToString$default));
                                    anonymousClass1 = anonymousClass1;
                                    stepTrack4 = stepTrack4;
                                    list5 = list5;
                                    contextBuilder5 = contextBuilder5;
                                } else {
                                    if (replayOutcome2 instanceof ReplayOutcome.Diverged) {
                                        diverged = (ReplayOutcome.Diverged) replayOutcome2;
                                        error = diverged.getError();
                                        if (error != null) {
                                            str6 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", error));
                                        } else {
                                            str6 = null;
                                        }
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        if (diverged.getExecuted()) {
                                            str7 = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                        } else {
                                            str7 = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                        }
                                        screenMap = diverged.getScreenMap();
                                        if (screenMap != null) {
                                            str8 = Feedback.INSTANCE.format("replay.screen_map", TuplesKt.to("map", screenMap));
                                        } else {
                                            str8 = null;
                                        }
                                        if (str8 == null) {
                                            str9 = "";
                                        } else {
                                            str9 = str8;
                                        }
                                        Feedback feedback5 = Feedback.INSTANCE;
                                        Pair<String, ? extends Object>[] pairArr5 = new Pair[4];
                                        pairArr5[0] = TuplesKt.to("done", Boxing.boxInt(diverged.getDone()));
                                        pairArr5[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                        str10 = strJoinToString$default;
                                        if (str10.length() == 0) {
                                            str10 = Feedback.INSTANCE.get("replay.no_steps");
                                        }
                                        pairArr5[2] = TuplesKt.to("steps", str10);
                                        pairArr5[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, str7 + str9);
                                        str4 = feedback5.format("replay.progress", pairArr5);
                                    } else {
                                        stepTrack4 = stepTrack4;
                                        list5 = list5;
                                        contextBuilder5 = contextBuilder5;
                                        if (!(replayOutcome2 instanceof ReplayOutcome.StoppedForConfirmation)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Feedback feedback6 = Feedback.INSTANCE;
                                        Pair<String, ? extends Object>[] pairArr6 = new Pair[4];
                                        ReplayOutcome.StoppedForConfirmation stoppedForConfirmation3 = (ReplayOutcome.StoppedForConfirmation) replayOutcome2;
                                        pairArr6[0] = TuplesKt.to("done", Boxing.boxInt(stoppedForConfirmation3.getDone()));
                                        pairArr6[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                        str3 = strJoinToString$default;
                                        if (str3.length() == 0) {
                                            str3 = Feedback.INSTANCE.get("replay.no_steps");
                                        }
                                        pairArr6[2] = TuplesKt.to("steps", str3);
                                        pairArr6[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(stoppedForConfirmation3.getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(stoppedForConfirmation3.getDone()), routeChoice2.getSlots()))));
                                        str4 = feedback6.format("replay.progress", pairArr6);
                                    }
                                    str5 = str4;
                                    routeReplay = this;
                                }
                                ToolDispatcher toolDispatcher5 = routeReplay.tools;
                                Part.ToolCall toolCall3 = new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                                Integer numBoxInt3 = Boxing.boxInt(0);
                                anonymousClass2 = anonymousClass1;
                                list6 = list5;
                                anonymousClass2.L$0 = list6;
                                contextBuilder6 = contextBuilder5;
                                anonymousClass2.L$1 = contextBuilder6;
                                stepTrack5 = stepTrack4;
                                anonymousClass2.L$2 = stepTrack5;
                                anonymousClass2.L$3 = str5;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 4;
                                objWithContext = toolDispatcher5.executeRead(toolCall3, numBoxInt3, anonymousClass2);
                                coroutine_suspended = coroutine_suspended;
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                stepTrack6 = stepTrack5;
                                list7 = list6;
                                contextBuilder7 = contextBuilder6;
                                if (Intrinsics.areEqual(((ToolExecution) objWithContext).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                    objWithContext = null;
                                }
                                toolExecution = (ToolExecution) objWithContext;
                                if (toolExecution != null) {
                                    content = toolExecution.getContent();
                                } else {
                                    content = null;
                                }
                                if (content != null) {
                                    List<Message> list13 = list7;
                                    obj2 = coroutine_suspended;
                                    stepTrack7 = stepTrack6;
                                    list13.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                    Role role3 = Role.Tool;
                                    String string3 = content.toString();
                                    if (toolExecution != null) {
                                        listEmptyList = toolExecution.getObservations();
                                    } else {
                                        listEmptyList = null;
                                    }
                                    if (listEmptyList == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    List<Observation> list14 = listEmptyList;
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list14, 10));
                                    it = list14.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                    }
                                    list13.add(new Message(role3, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string3, false, arrayList2)), Author.Mika, false, 8, null));
                                    ToolDispatcher toolDispatcher6 = routeReplay.tools;
                                    anonymousClass2.L$0 = list7;
                                    anonymousClass2.L$1 = stepTrack7;
                                    anonymousClass2.L$2 = toolExecution;
                                    obj = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 5;
                                    objImageNow = toolDispatcher6.imageNow(anonymousClass2);
                                    if (objImageNow == obj2) {
                                        return obj2;
                                    }
                                    toolExecution2 = toolExecution;
                                    objWithContext = objImageNow;
                                    stepTrack8 = stepTrack7;
                                    list8 = list7;
                                    pair = (Pair) objWithContext;
                                    if (pair != null) {
                                        list8.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay.tools.modelImage((byte[]) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()))}), Author.Mika, false, 8, null));
                                        Unit unit5 = Unit.INSTANCE;
                                    }
                                    toolExecution = toolExecution2;
                                    stepTrack6 = stepTrack8;
                                } else {
                                    obj = null;
                                    list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                    Unit unit6 = Unit.INSTANCE;
                                }
                                stepTrack6.markRecovery();
                                if (toolExecution != null) {
                                }
                            }
                        } catch (Exception unused5) {
                            list2 = list;
                        }
                    } else {
                        if (i2 == 1) {
                            StepTrack stepTrack9 = (StepTrack) anonymousClass1.L$3;
                            contextBuilder3 = (ContextBuilder) anonymousClass1.L$2;
                            actionExecutor2 = (ActionExecutor) anonymousClass1.L$1;
                            list3 = (List) anonymousClass1.L$0;
                            try {
                                ResultKt.throwOnFailure(objWithContext);
                                stepTrack2 = stepTrack9;
                            } catch (Exception unused6) {
                                stepTrack2 = stepTrack9;
                                List<Message> list15 = list3;
                                contextBuilder2 = contextBuilder3;
                                list2 = list15;
                                routeChoice = null;
                                contextBuilder4 = contextBuilder2;
                                list3 = list2;
                                stepTrack3 = stepTrack2;
                                actionExecutor3 = actionExecutor2;
                                if (routeChoice == null) {
                                    return null;
                                }
                                int size4 = routeChoice.getRoute().getSteps().size();
                                str2 = (String) CollectionsKt.firstOrNull((List) routeChoice.getRoute().getPackages());
                                if (str2 != null) {
                                    screenMapStore = routeReplay.screenMaps;
                                    if (screenMapStore != null) {
                                        screenGraphLoad = screenMapStore.load(str2);
                                    } else {
                                        screenGraphLoad = null;
                                    }
                                    screenGraph = screenGraphLoad;
                                } else {
                                    screenGraph = null;
                                }
                                final Ref.ObjectRef<TaskState.Running> objectRef4 = new Ref.ObjectRef();
                                objectRef4.element = new TaskState.Running(0, REPLAY_NOTE, null, new RunProgress.Replay(1, size4), null, null, null, null, 244, null);
                                routeReplay.show.invoke(objectRef4.element);
                                list4 = list3;
                                Replayer replayer4 = new Replayer(routeReplay.tools, actionExecutor3, routeReplay.gate, new RunSink() { // from class: com.wangzan101.mika.core.agent.RouteReplay$run$replayer$1
                                    @Override // com.wangzan101.mika.core.run.record.RunSink
                                    public void media(int mediaId, byte[] png) {
                                        Intrinsics.checkNotNullParameter(png, "png");
                                    }

                                    /* JADX WARN: Type inference failed for: r14v3, types: [T, com.wangzan101.mika.core.agent.TaskState$Running] */
                                    @Override // com.wangzan101.mika.core.run.record.RunSink
                                    public void event(RunEvent e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        this.this$0.emit.invoke(e);
                                        if (e instanceof RunEvent.Replay) {
                                            RunEvent.Replay replay = (RunEvent.Replay) e;
                                            if (!replay.getMatched() || replay.getStep() >= replay.getTotal()) {
                                                return;
                                            }
                                            Ref.ObjectRef<TaskState.Running> objectRef5 = objectRef4;
                                            TaskState.Running running = objectRef5.element;
                                            objectRef5.element = running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : new RunProgress.Replay(replay.getStep() + 1, replay.getTotal()), (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null);
                                            this.this$0.show.invoke(objectRef4.element);
                                        }
                                    }
                                }, routeReplay.clock, screenGraph);
                                anonymousClass1.L$0 = list4;
                                anonymousClass1.L$1 = contextBuilder4;
                                anonymousClass1.L$2 = stepTrack3;
                                anonymousClass1.L$3 = routeChoice;
                                anonymousClass1.label = 2;
                                objRun = replayer4.run(routeChoice, anonymousClass1);
                                if (objRun == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                routeChoice2 = routeChoice;
                                list5 = list4;
                                objWithContext = objRun;
                                replayOutcome = (ReplayOutcome) objWithContext;
                                routeReplay.replayed = TuplesKt.to(routeChoice2.getRoute(), replayOutcome);
                                id = routeChoice2.getRoute().getId();
                                function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.RouteReplay$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        return RouteReplay.run$lambda$1(replayOutcome, routeReplay, (Route) obj4);
                                    }
                                };
                                anonymousClass1.L$0 = list5;
                                anonymousClass1.L$1 = contextBuilder4;
                                anonymousClass1.L$2 = stepTrack3;
                                anonymousClass1.L$3 = routeChoice2;
                                anonymousClass1.L$4 = replayOutcome;
                                anonymousClass1.label = 3;
                                if (routeReplay.update(id, function1, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                contextBuilder5 = contextBuilder4;
                                stepTrack4 = stepTrack3;
                                replayOutcome2 = replayOutcome;
                                steps = routeChoice2.getRoute().getSteps();
                                List listTake4 = CollectionsKt.take(steps, replayOutcome2.getDone());
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake4, 10));
                                i = 0;
                                while (r5.hasNext()) {
                                    int i6 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    arrayList.add(i6 + ". " + Replayer.INSTANCE.describe((RouteStep) obj3, routeChoice2.getSlots()));
                                    i = i6;
                                }
                                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
                                if (replayOutcome2 instanceof ReplayOutcome.Completed) {
                                    str5 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", strJoinToString$default));
                                    anonymousClass1 = anonymousClass1;
                                    stepTrack4 = stepTrack4;
                                    list5 = list5;
                                    contextBuilder5 = contextBuilder5;
                                } else {
                                    if (replayOutcome2 instanceof ReplayOutcome.Diverged) {
                                        diverged = (ReplayOutcome.Diverged) replayOutcome2;
                                        error = diverged.getError();
                                        if (error != null) {
                                            str6 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", error));
                                        } else {
                                            str6 = null;
                                        }
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        if (diverged.getExecuted()) {
                                            str7 = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                        } else {
                                            str7 = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                        }
                                        screenMap = diverged.getScreenMap();
                                        if (screenMap != null) {
                                            str8 = Feedback.INSTANCE.format("replay.screen_map", TuplesKt.to("map", screenMap));
                                        } else {
                                            str8 = null;
                                        }
                                        if (str8 == null) {
                                            str9 = "";
                                        } else {
                                            str9 = str8;
                                        }
                                        Feedback feedback7 = Feedback.INSTANCE;
                                        Pair<String, ? extends Object>[] pairArr7 = new Pair[4];
                                        pairArr7[0] = TuplesKt.to("done", Boxing.boxInt(diverged.getDone()));
                                        pairArr7[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                        str10 = strJoinToString$default;
                                        if (str10.length() == 0) {
                                            str10 = Feedback.INSTANCE.get("replay.no_steps");
                                        }
                                        pairArr7[2] = TuplesKt.to("steps", str10);
                                        pairArr7[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, str7 + str9);
                                        str4 = feedback7.format("replay.progress", pairArr7);
                                    } else {
                                        stepTrack4 = stepTrack4;
                                        list5 = list5;
                                        contextBuilder5 = contextBuilder5;
                                        if (!(replayOutcome2 instanceof ReplayOutcome.StoppedForConfirmation)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Feedback feedback8 = Feedback.INSTANCE;
                                        Pair<String, ? extends Object>[] pairArr8 = new Pair[4];
                                        ReplayOutcome.StoppedForConfirmation stoppedForConfirmation4 = (ReplayOutcome.StoppedForConfirmation) replayOutcome2;
                                        pairArr8[0] = TuplesKt.to("done", Boxing.boxInt(stoppedForConfirmation4.getDone()));
                                        pairArr8[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                        str3 = strJoinToString$default;
                                        if (str3.length() == 0) {
                                            str3 = Feedback.INSTANCE.get("replay.no_steps");
                                        }
                                        pairArr8[2] = TuplesKt.to("steps", str3);
                                        pairArr8[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(stoppedForConfirmation4.getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(stoppedForConfirmation4.getDone()), routeChoice2.getSlots()))));
                                        str4 = feedback8.format("replay.progress", pairArr8);
                                    }
                                    str5 = str4;
                                    routeReplay = this;
                                }
                                ToolDispatcher toolDispatcher7 = routeReplay.tools;
                                Part.ToolCall toolCall4 = new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                                Integer numBoxInt4 = Boxing.boxInt(0);
                                anonymousClass2 = anonymousClass1;
                                list6 = list5;
                                anonymousClass2.L$0 = list6;
                                contextBuilder6 = contextBuilder5;
                                anonymousClass2.L$1 = contextBuilder6;
                                stepTrack5 = stepTrack4;
                                anonymousClass2.L$2 = stepTrack5;
                                anonymousClass2.L$3 = str5;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 4;
                                objWithContext = toolDispatcher7.executeRead(toolCall4, numBoxInt4, anonymousClass2);
                                coroutine_suspended = coroutine_suspended;
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                stepTrack6 = stepTrack5;
                                list7 = list6;
                                contextBuilder7 = contextBuilder6;
                                if (Intrinsics.areEqual(((ToolExecution) objWithContext).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                    objWithContext = null;
                                }
                                toolExecution = (ToolExecution) objWithContext;
                                if (toolExecution != null) {
                                    content = toolExecution.getContent();
                                } else {
                                    content = null;
                                }
                                if (content != null) {
                                    List<Message> list16 = list7;
                                    obj2 = coroutine_suspended;
                                    stepTrack7 = stepTrack6;
                                    list16.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                    Role role4 = Role.Tool;
                                    String string4 = content.toString();
                                    if (toolExecution != null) {
                                        listEmptyList = toolExecution.getObservations();
                                    } else {
                                        listEmptyList = null;
                                    }
                                    if (listEmptyList == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    List<Observation> list17 = listEmptyList;
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list17, 10));
                                    it = list17.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                    }
                                    list16.add(new Message(role4, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string4, false, arrayList2)), Author.Mika, false, 8, null));
                                    ToolDispatcher toolDispatcher8 = routeReplay.tools;
                                    anonymousClass2.L$0 = list7;
                                    anonymousClass2.L$1 = stepTrack7;
                                    anonymousClass2.L$2 = toolExecution;
                                    obj = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 5;
                                    objImageNow = toolDispatcher8.imageNow(anonymousClass2);
                                    if (objImageNow == obj2) {
                                        return obj2;
                                    }
                                    toolExecution2 = toolExecution;
                                    objWithContext = objImageNow;
                                    stepTrack8 = stepTrack7;
                                    list8 = list7;
                                    pair = (Pair) objWithContext;
                                    if (pair != null) {
                                        list8.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay.tools.modelImage((byte[]) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()))}), Author.Mika, false, 8, null));
                                        Unit unit7 = Unit.INSTANCE;
                                    }
                                    toolExecution = toolExecution2;
                                    stepTrack6 = stepTrack8;
                                } else {
                                    obj = null;
                                    list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                    Unit unit8 = Unit.INSTANCE;
                                }
                                stepTrack6.markRecovery();
                                if (toolExecution != null) {
                                }
                            }
                        } else {
                            if (i2 == 2) {
                                RouteChoice routeChoice3 = (RouteChoice) anonymousClass1.L$3;
                                stepTrack3 = (StepTrack) anonymousClass1.L$2;
                                ContextBuilder contextBuilder8 = (ContextBuilder) anonymousClass1.L$1;
                                list5 = (List) anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                routeChoice2 = routeChoice3;
                                contextBuilder4 = contextBuilder8;
                                replayOutcome = (ReplayOutcome) objWithContext;
                                routeReplay.replayed = TuplesKt.to(routeChoice2.getRoute(), replayOutcome);
                                id = routeChoice2.getRoute().getId();
                                function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.RouteReplay$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj4) {
                                        return RouteReplay.run$lambda$1(replayOutcome, routeReplay, (Route) obj4);
                                    }
                                };
                                anonymousClass1.L$0 = list5;
                                anonymousClass1.L$1 = contextBuilder4;
                                anonymousClass1.L$2 = stepTrack3;
                                anonymousClass1.L$3 = routeChoice2;
                                anonymousClass1.L$4 = replayOutcome;
                                anonymousClass1.label = 3;
                                if (routeReplay.update(id, function1, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                contextBuilder5 = contextBuilder4;
                                stepTrack4 = stepTrack3;
                                replayOutcome2 = replayOutcome;
                                steps = routeChoice2.getRoute().getSteps();
                                List listTake5 = CollectionsKt.take(steps, replayOutcome2.getDone());
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake5, 10));
                                i = 0;
                                while (r5.hasNext()) {
                                    int i7 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    arrayList.add(i7 + ". " + Replayer.INSTANCE.describe((RouteStep) obj3, routeChoice2.getSlots()));
                                    i = i7;
                                }
                                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
                                if (replayOutcome2 instanceof ReplayOutcome.Completed) {
                                    str5 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", strJoinToString$default));
                                    anonymousClass1 = anonymousClass1;
                                    stepTrack4 = stepTrack4;
                                    list5 = list5;
                                    contextBuilder5 = contextBuilder5;
                                } else {
                                    if (replayOutcome2 instanceof ReplayOutcome.Diverged) {
                                        diverged = (ReplayOutcome.Diverged) replayOutcome2;
                                        error = diverged.getError();
                                        if (error != null) {
                                            str6 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", error));
                                        } else {
                                            str6 = null;
                                        }
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        if (diverged.getExecuted()) {
                                            str7 = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                        } else {
                                            str7 = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                        }
                                        screenMap = diverged.getScreenMap();
                                        if (screenMap != null) {
                                            str8 = Feedback.INSTANCE.format("replay.screen_map", TuplesKt.to("map", screenMap));
                                        } else {
                                            str8 = null;
                                        }
                                        if (str8 == null) {
                                            str9 = "";
                                        } else {
                                            str9 = str8;
                                        }
                                        Feedback feedback9 = Feedback.INSTANCE;
                                        Pair<String, ? extends Object>[] pairArr9 = new Pair[4];
                                        pairArr9[0] = TuplesKt.to("done", Boxing.boxInt(diverged.getDone()));
                                        pairArr9[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                        str10 = strJoinToString$default;
                                        if (str10.length() == 0) {
                                            str10 = Feedback.INSTANCE.get("replay.no_steps");
                                        }
                                        pairArr9[2] = TuplesKt.to("steps", str10);
                                        pairArr9[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, str7 + str9);
                                        str4 = feedback9.format("replay.progress", pairArr9);
                                    } else {
                                        stepTrack4 = stepTrack4;
                                        list5 = list5;
                                        contextBuilder5 = contextBuilder5;
                                        if (!(replayOutcome2 instanceof ReplayOutcome.StoppedForConfirmation)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Feedback feedback10 = Feedback.INSTANCE;
                                        Pair<String, ? extends Object>[] pairArr10 = new Pair[4];
                                        ReplayOutcome.StoppedForConfirmation stoppedForConfirmation5 = (ReplayOutcome.StoppedForConfirmation) replayOutcome2;
                                        pairArr10[0] = TuplesKt.to("done", Boxing.boxInt(stoppedForConfirmation5.getDone()));
                                        pairArr10[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                        str3 = strJoinToString$default;
                                        if (str3.length() == 0) {
                                            str3 = Feedback.INSTANCE.get("replay.no_steps");
                                        }
                                        pairArr10[2] = TuplesKt.to("steps", str3);
                                        pairArr10[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(stoppedForConfirmation5.getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(stoppedForConfirmation5.getDone()), routeChoice2.getSlots()))));
                                        str4 = feedback10.format("replay.progress", pairArr10);
                                    }
                                    str5 = str4;
                                    routeReplay = this;
                                }
                                ToolDispatcher toolDispatcher9 = routeReplay.tools;
                                Part.ToolCall toolCall5 = new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                                Integer numBoxInt5 = Boxing.boxInt(0);
                                anonymousClass2 = anonymousClass1;
                                list6 = list5;
                                anonymousClass2.L$0 = list6;
                                contextBuilder6 = contextBuilder5;
                                anonymousClass2.L$1 = contextBuilder6;
                                stepTrack5 = stepTrack4;
                                anonymousClass2.L$2 = stepTrack5;
                                anonymousClass2.L$3 = str5;
                                anonymousClass2.L$4 = null;
                                anonymousClass2.label = 4;
                                objWithContext = toolDispatcher9.executeRead(toolCall5, numBoxInt5, anonymousClass2);
                                coroutine_suspended = coroutine_suspended;
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                stepTrack6 = stepTrack5;
                                list7 = list6;
                                contextBuilder7 = contextBuilder6;
                                if (Intrinsics.areEqual(((ToolExecution) objWithContext).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                    objWithContext = null;
                                }
                                toolExecution = (ToolExecution) objWithContext;
                                if (toolExecution != null) {
                                    content = toolExecution.getContent();
                                } else {
                                    content = null;
                                }
                                if (content != null) {
                                    List<Message> list18 = list7;
                                    obj2 = coroutine_suspended;
                                    stepTrack7 = stepTrack6;
                                    list18.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                    Role role5 = Role.Tool;
                                    String string5 = content.toString();
                                    if (toolExecution != null) {
                                        listEmptyList = toolExecution.getObservations();
                                    } else {
                                        listEmptyList = null;
                                    }
                                    if (listEmptyList == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    List<Observation> list19 = listEmptyList;
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list19, 10));
                                    it = list19.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                    }
                                    list18.add(new Message(role5, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string5, false, arrayList2)), Author.Mika, false, 8, null));
                                    ToolDispatcher toolDispatcher10 = routeReplay.tools;
                                    anonymousClass2.L$0 = list7;
                                    anonymousClass2.L$1 = stepTrack7;
                                    anonymousClass2.L$2 = toolExecution;
                                    obj = null;
                                    anonymousClass2.L$3 = null;
                                    anonymousClass2.L$4 = null;
                                    anonymousClass2.label = 5;
                                    objImageNow = toolDispatcher10.imageNow(anonymousClass2);
                                    if (objImageNow == obj2) {
                                        return obj2;
                                    }
                                    toolExecution2 = toolExecution;
                                    objWithContext = objImageNow;
                                    stepTrack8 = stepTrack7;
                                    list8 = list7;
                                } else {
                                    obj = null;
                                    list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                    Unit unit9 = Unit.INSTANCE;
                                }
                                stepTrack6.markRecovery();
                                if (toolExecution != null) {
                                }
                            }
                            if (i2 == 3) {
                                replayOutcome2 = (ReplayOutcome) anonymousClass1.L$4;
                                routeChoice2 = (RouteChoice) anonymousClass1.L$3;
                                StepTrack stepTrack10 = (StepTrack) anonymousClass1.L$2;
                                contextBuilder5 = (ContextBuilder) anonymousClass1.L$1;
                                List<Message> list20 = (List) anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                stepTrack4 = stepTrack10;
                                list5 = list20;
                                steps = routeChoice2.getRoute().getSteps();
                                List listTake6 = CollectionsKt.take(steps, replayOutcome2.getDone());
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake6, 10));
                                i = 0;
                                while (r5.hasNext()) {
                                    int i8 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    arrayList.add(i8 + ". " + Replayer.INSTANCE.describe((RouteStep) obj3, routeChoice2.getSlots()));
                                    i = i8;
                                }
                                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
                                if (replayOutcome2 instanceof ReplayOutcome.Completed) {
                                    str5 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", strJoinToString$default));
                                    anonymousClass1 = anonymousClass1;
                                    stepTrack4 = stepTrack4;
                                    list5 = list5;
                                    contextBuilder5 = contextBuilder5;
                                } else {
                                    if (replayOutcome2 instanceof ReplayOutcome.Diverged) {
                                        diverged = (ReplayOutcome.Diverged) replayOutcome2;
                                        error = diverged.getError();
                                        if (error != null) {
                                            str6 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", error));
                                        } else {
                                            str6 = null;
                                        }
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        if (diverged.getExecuted()) {
                                            str7 = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                        } else {
                                            str7 = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                                        }
                                        screenMap = diverged.getScreenMap();
                                        if (screenMap != null) {
                                            str8 = Feedback.INSTANCE.format("replay.screen_map", TuplesKt.to("map", screenMap));
                                        } else {
                                            str8 = null;
                                        }
                                        if (str8 == null) {
                                            str9 = "";
                                        } else {
                                            str9 = str8;
                                        }
                                        Feedback feedback11 = Feedback.INSTANCE;
                                        Pair<String, ? extends Object>[] pairArr11 = new Pair[4];
                                        pairArr11[0] = TuplesKt.to("done", Boxing.boxInt(diverged.getDone()));
                                        pairArr11[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                        str10 = strJoinToString$default;
                                        if (str10.length() == 0) {
                                            str10 = Feedback.INSTANCE.get("replay.no_steps");
                                        }
                                        pairArr11[2] = TuplesKt.to("steps", str10);
                                        pairArr11[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, str7 + str9);
                                        str4 = feedback11.format("replay.progress", pairArr11);
                                    } else {
                                        stepTrack4 = stepTrack4;
                                        list5 = list5;
                                        contextBuilder5 = contextBuilder5;
                                        if (!(replayOutcome2 instanceof ReplayOutcome.StoppedForConfirmation)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Feedback feedback12 = Feedback.INSTANCE;
                                        Pair<String, ? extends Object>[] pairArr12 = new Pair[4];
                                        ReplayOutcome.StoppedForConfirmation stoppedForConfirmation6 = (ReplayOutcome.StoppedForConfirmation) replayOutcome2;
                                        pairArr12[0] = TuplesKt.to("done", Boxing.boxInt(stoppedForConfirmation6.getDone()));
                                        pairArr12[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                        str3 = strJoinToString$default;
                                        if (str3.length() == 0) {
                                            str3 = Feedback.INSTANCE.get("replay.no_steps");
                                        }
                                        pairArr12[2] = TuplesKt.to("steps", str3);
                                        pairArr12[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(stoppedForConfirmation6.getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(stoppedForConfirmation6.getDone()), routeChoice2.getSlots()))));
                                        str4 = feedback12.format("replay.progress", pairArr12);
                                    }
                                    str5 = str4;
                                    routeReplay = this;
                                }
                                try {
                                    ToolDispatcher toolDispatcher11 = routeReplay.tools;
                                    Part.ToolCall toolCall6 = new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                                    Integer numBoxInt6 = Boxing.boxInt(0);
                                    anonymousClass2 = anonymousClass1;
                                    list6 = list5;
                                    try {
                                        anonymousClass2.L$0 = list6;
                                        contextBuilder6 = contextBuilder5;
                                        try {
                                            anonymousClass2.L$1 = contextBuilder6;
                                            stepTrack5 = stepTrack4;
                                            try {
                                                anonymousClass2.L$2 = stepTrack5;
                                                anonymousClass2.L$3 = str5;
                                                anonymousClass2.L$4 = null;
                                                anonymousClass2.label = 4;
                                                objWithContext = toolDispatcher11.executeRead(toolCall6, numBoxInt6, anonymousClass2);
                                                coroutine_suspended = coroutine_suspended;
                                                if (objWithContext == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                stepTrack6 = stepTrack5;
                                                list7 = list6;
                                                contextBuilder7 = contextBuilder6;
                                                if (Intrinsics.areEqual(((ToolExecution) objWithContext).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                                    objWithContext = null;
                                                }
                                                toolExecution = (ToolExecution) objWithContext;
                                                if (toolExecution != null) {
                                                    content = toolExecution.getContent();
                                                } else {
                                                    content = null;
                                                }
                                                if (content != null) {
                                                    List<Message> list110 = list7;
                                                    obj2 = coroutine_suspended;
                                                    stepTrack7 = stepTrack6;
                                                    list110.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                                    Role role6 = Role.Tool;
                                                    String string6 = content.toString();
                                                    if (toolExecution != null) {
                                                        listEmptyList = toolExecution.getObservations();
                                                    } else {
                                                        listEmptyList = null;
                                                    }
                                                    if (listEmptyList == null) {
                                                        listEmptyList = CollectionsKt.emptyList();
                                                    }
                                                    List<Observation> list111 = listEmptyList;
                                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list111, 10));
                                                    it = list111.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                                    }
                                                    list110.add(new Message(role6, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string6, false, arrayList2)), Author.Mika, false, 8, null));
                                                    ToolDispatcher toolDispatcher12 = routeReplay.tools;
                                                    anonymousClass2.L$0 = list7;
                                                    anonymousClass2.L$1 = stepTrack7;
                                                    anonymousClass2.L$2 = toolExecution;
                                                    obj = null;
                                                    anonymousClass2.L$3 = null;
                                                    anonymousClass2.L$4 = null;
                                                    anonymousClass2.label = 5;
                                                    objImageNow = toolDispatcher12.imageNow(anonymousClass2);
                                                    if (objImageNow == obj2) {
                                                        return obj2;
                                                    }
                                                    toolExecution2 = toolExecution;
                                                    objWithContext = objImageNow;
                                                    stepTrack8 = stepTrack7;
                                                    list8 = list7;
                                                } else {
                                                    obj = null;
                                                    list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                                    Unit unit10 = Unit.INSTANCE;
                                                }
                                                stepTrack6.markRecovery();
                                                if (toolExecution != null) {
                                                }
                                            } catch (Exception unused7) {
                                                stepTrack6 = stepTrack5;
                                                list7 = list6;
                                                contextBuilder7 = contextBuilder6;
                                                toolExecution = null;
                                                if (toolExecution != null) {
                                                    content = toolExecution.getContent();
                                                } else {
                                                    content = null;
                                                }
                                                if (content != null) {
                                                    List<Message> list112 = list7;
                                                    obj2 = coroutine_suspended;
                                                    stepTrack7 = stepTrack6;
                                                    list112.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                                    Role role7 = Role.Tool;
                                                    String string7 = content.toString();
                                                    if (toolExecution != null) {
                                                        listEmptyList = toolExecution.getObservations();
                                                    } else {
                                                        listEmptyList = null;
                                                    }
                                                    if (listEmptyList == null) {
                                                        listEmptyList = CollectionsKt.emptyList();
                                                    }
                                                    List<Observation> list113 = listEmptyList;
                                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list113, 10));
                                                    it = list113.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                                    }
                                                    list112.add(new Message(role7, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string7, false, arrayList2)), Author.Mika, false, 8, null));
                                                    ToolDispatcher toolDispatcher13 = routeReplay.tools;
                                                    anonymousClass2.L$0 = list7;
                                                    anonymousClass2.L$1 = stepTrack7;
                                                    anonymousClass2.L$2 = toolExecution;
                                                    obj = null;
                                                    anonymousClass2.L$3 = null;
                                                    anonymousClass2.L$4 = null;
                                                    anonymousClass2.label = 5;
                                                    objImageNow = toolDispatcher13.imageNow(anonymousClass2);
                                                    if (objImageNow == obj2) {
                                                        return obj2;
                                                    }
                                                    toolExecution2 = toolExecution;
                                                    objWithContext = objImageNow;
                                                    stepTrack8 = stepTrack7;
                                                    list8 = list7;
                                                    pair = (Pair) objWithContext;
                                                    if (pair != null) {
                                                        list8.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay.tools.modelImage((byte[]) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()))}), Author.Mika, false, 8, null));
                                                        Unit unit11 = Unit.INSTANCE;
                                                    }
                                                    toolExecution = toolExecution2;
                                                    stepTrack6 = stepTrack8;
                                                } else {
                                                    obj = null;
                                                    list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                                    Unit unit12 = Unit.INSTANCE;
                                                }
                                                stepTrack6.markRecovery();
                                                if (toolExecution != null) {
                                                }
                                            }
                                        } catch (Exception unused8) {
                                            stepTrack5 = stepTrack4;
                                        }
                                    } catch (Exception unused9) {
                                        stepTrack5 = stepTrack4;
                                        contextBuilder6 = contextBuilder5;
                                    }
                                } catch (Exception unused10) {
                                    stepTrack5 = stepTrack4;
                                    contextBuilder6 = contextBuilder5;
                                    anonymousClass2 = anonymousClass1;
                                    list6 = list5;
                                }
                            } else {
                                if (i2 == 4) {
                                    str5 = (String) anonymousClass1.L$3;
                                    stepTrack6 = (StepTrack) anonymousClass1.L$2;
                                    contextBuilder7 = (ContextBuilder) anonymousClass1.L$1;
                                    list7 = (List) anonymousClass1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(objWithContext);
                                        anonymousClass2 = anonymousClass1;
                                        coroutine_suspended = coroutine_suspended;
                                        try {
                                            if (Intrinsics.areEqual(((ToolExecution) objWithContext).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                                objWithContext = null;
                                            }
                                            toolExecution = (ToolExecution) objWithContext;
                                        } catch (Exception unused11) {
                                            toolExecution = null;
                                        }
                                    } catch (Exception unused12) {
                                        anonymousClass2 = anonymousClass1;
                                        coroutine_suspended = coroutine_suspended;
                                        toolExecution = null;
                                        if (toolExecution != null) {
                                            content = toolExecution.getContent();
                                        } else {
                                            content = null;
                                        }
                                        if (content != null) {
                                            List<Message> list114 = list7;
                                            obj2 = coroutine_suspended;
                                            stepTrack7 = stepTrack6;
                                            list114.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                            Role role8 = Role.Tool;
                                            String string8 = content.toString();
                                            if (toolExecution != null) {
                                                listEmptyList = toolExecution.getObservations();
                                            } else {
                                                listEmptyList = null;
                                            }
                                            if (listEmptyList == null) {
                                                listEmptyList = CollectionsKt.emptyList();
                                            }
                                            List<Observation> list115 = listEmptyList;
                                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list115, 10));
                                            it = list115.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                            }
                                            list114.add(new Message(role8, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string8, false, arrayList2)), Author.Mika, false, 8, null));
                                            ToolDispatcher toolDispatcher14 = routeReplay.tools;
                                            anonymousClass2.L$0 = list7;
                                            anonymousClass2.L$1 = stepTrack7;
                                            anonymousClass2.L$2 = toolExecution;
                                            obj = null;
                                            anonymousClass2.L$3 = null;
                                            anonymousClass2.L$4 = null;
                                            anonymousClass2.label = 5;
                                            objImageNow = toolDispatcher14.imageNow(anonymousClass2);
                                            if (objImageNow == obj2) {
                                                return obj2;
                                            }
                                            toolExecution2 = toolExecution;
                                            objWithContext = objImageNow;
                                            stepTrack8 = stepTrack7;
                                            list8 = list7;
                                            pair = (Pair) objWithContext;
                                            if (pair != null) {
                                                list8.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay.tools.modelImage((byte[]) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()))}), Author.Mika, false, 8, null));
                                                Unit unit13 = Unit.INSTANCE;
                                            }
                                            toolExecution = toolExecution2;
                                            stepTrack6 = stepTrack8;
                                        } else {
                                            obj = null;
                                            list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                            Unit unit14 = Unit.INSTANCE;
                                        }
                                        stepTrack6.markRecovery();
                                        return toolExecution != null ? toolExecution.getPlace() : obj;
                                    }
                                    if (toolExecution != null) {
                                        content = toolExecution.getContent();
                                    } else {
                                        content = null;
                                    }
                                    if (content != null) {
                                        List<Message> list116 = list7;
                                        obj2 = coroutine_suspended;
                                        stepTrack7 = stepTrack6;
                                        list116.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                                        Role role9 = Role.Tool;
                                        String string9 = content.toString();
                                        if (toolExecution != null) {
                                            listEmptyList = toolExecution.getObservations();
                                        } else {
                                            listEmptyList = null;
                                        }
                                        if (listEmptyList == null) {
                                            listEmptyList = CollectionsKt.emptyList();
                                        }
                                        List<Observation> list117 = listEmptyList;
                                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list117, 10));
                                        it = list117.iterator();
                                        while (it.hasNext()) {
                                            arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                                        }
                                        list116.add(new Message(role9, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string9, false, arrayList2)), Author.Mika, false, 8, null));
                                        ToolDispatcher toolDispatcher15 = routeReplay.tools;
                                        anonymousClass2.L$0 = list7;
                                        anonymousClass2.L$1 = stepTrack7;
                                        anonymousClass2.L$2 = toolExecution;
                                        obj = null;
                                        anonymousClass2.L$3 = null;
                                        anonymousClass2.L$4 = null;
                                        anonymousClass2.label = 5;
                                        objImageNow = toolDispatcher15.imageNow(anonymousClass2);
                                        if (objImageNow == obj2) {
                                            return obj2;
                                        }
                                        toolExecution2 = toolExecution;
                                        objWithContext = objImageNow;
                                        stepTrack8 = stepTrack7;
                                        list8 = list7;
                                    } else {
                                        obj = null;
                                        list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                        Unit unit15 = Unit.INSTANCE;
                                    }
                                    stepTrack6.markRecovery();
                                    if (toolExecution != null) {
                                    }
                                }
                                if (i2 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                toolExecution2 = (ToolExecution) anonymousClass1.L$2;
                                stepTrack8 = (StepTrack) anonymousClass1.L$1;
                                list8 = (List) anonymousClass1.L$0;
                                ResultKt.throwOnFailure(objWithContext);
                                obj = null;
                            }
                        }
                        pair = (Pair) objWithContext;
                        if (pair != null) {
                            list8.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay.tools.modelImage((byte[]) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()))}), Author.Mika, false, 8, null));
                            Unit unit16 = Unit.INSTANCE;
                        }
                        toolExecution = toolExecution2;
                        stepTrack6 = stepTrack8;
                        stepTrack6.markRecovery();
                        if (toolExecution != null) {
                        }
                    }
                    routeChoice = (RouteChoice) objWithContext;
                    contextBuilder4 = contextBuilder3;
                } catch (Exception unused13) {
                    List<Message> list118 = list3;
                    contextBuilder2 = contextBuilder3;
                    list2 = list118;
                    routeChoice = null;
                    contextBuilder4 = contextBuilder2;
                    list3 = list2;
                }
                stepTrack3 = stepTrack2;
                actionExecutor3 = actionExecutor2;
                if (routeChoice == null) {
                    return null;
                }
                int size5 = routeChoice.getRoute().getSteps().size();
                str2 = (String) CollectionsKt.firstOrNull((List) routeChoice.getRoute().getPackages());
                if (str2 != null) {
                    screenMapStore = routeReplay.screenMaps;
                    if (screenMapStore != null) {
                        screenGraphLoad = screenMapStore.load(str2);
                    } else {
                        screenGraphLoad = null;
                    }
                    screenGraph = screenGraphLoad;
                } else {
                    screenGraph = null;
                }
                final Ref.ObjectRef<TaskState.Running> objectRef5 = new Ref.ObjectRef();
                objectRef5.element = new TaskState.Running(0, REPLAY_NOTE, null, new RunProgress.Replay(1, size5), null, null, null, null, 244, null);
                routeReplay.show.invoke(objectRef5.element);
                list4 = list3;
                Replayer replayer5 = new Replayer(routeReplay.tools, actionExecutor3, routeReplay.gate, new RunSink() { // from class: com.wangzan101.mika.core.agent.RouteReplay$run$replayer$1
                    @Override // com.wangzan101.mika.core.run.record.RunSink
                    public void media(int mediaId, byte[] png) {
                        Intrinsics.checkNotNullParameter(png, "png");
                    }

                    /* JADX WARN: Type inference failed for: r14v3, types: [T, com.wangzan101.mika.core.agent.TaskState$Running] */
                    @Override // com.wangzan101.mika.core.run.record.RunSink
                    public void event(RunEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.this$0.emit.invoke(e);
                        if (e instanceof RunEvent.Replay) {
                            RunEvent.Replay replay = (RunEvent.Replay) e;
                            if (!replay.getMatched() || replay.getStep() >= replay.getTotal()) {
                                return;
                            }
                            Ref.ObjectRef<TaskState.Running> objectRef6 = objectRef5;
                            TaskState.Running running = objectRef6.element;
                            objectRef6.element = running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : new RunProgress.Replay(replay.getStep() + 1, replay.getTotal()), (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null);
                            this.this$0.show.invoke(objectRef5.element);
                        }
                    }
                }, routeReplay.clock, screenGraph);
                anonymousClass1.L$0 = list4;
                anonymousClass1.L$1 = contextBuilder4;
                anonymousClass1.L$2 = stepTrack3;
                anonymousClass1.L$3 = routeChoice;
                anonymousClass1.label = 2;
                objRun = replayer5.run(routeChoice, anonymousClass1);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                routeChoice2 = routeChoice;
                list5 = list4;
                objWithContext = objRun;
                replayOutcome = (ReplayOutcome) objWithContext;
                routeReplay.replayed = TuplesKt.to(routeChoice2.getRoute(), replayOutcome);
                id = routeChoice2.getRoute().getId();
                function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.RouteReplay$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return RouteReplay.run$lambda$1(replayOutcome, routeReplay, (Route) obj4);
                    }
                };
                anonymousClass1.L$0 = list5;
                anonymousClass1.L$1 = contextBuilder4;
                anonymousClass1.L$2 = stepTrack3;
                anonymousClass1.L$3 = routeChoice2;
                anonymousClass1.L$4 = replayOutcome;
                anonymousClass1.label = 3;
                if (routeReplay.update(id, function1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                contextBuilder5 = contextBuilder4;
                stepTrack4 = stepTrack3;
                replayOutcome2 = replayOutcome;
                steps = routeChoice2.getRoute().getSteps();
                List listTake7 = CollectionsKt.take(steps, replayOutcome2.getDone());
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake7, 10));
                i = 0;
                while (r5.hasNext()) {
                    int i9 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(i9 + ". " + Replayer.INSTANCE.describe((RouteStep) obj3, routeChoice2.getSlots()));
                    i = i9;
                }
                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
                if (replayOutcome2 instanceof ReplayOutcome.Completed) {
                    str5 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", strJoinToString$default));
                    anonymousClass1 = anonymousClass1;
                    stepTrack4 = stepTrack4;
                    list5 = list5;
                    contextBuilder5 = contextBuilder5;
                } else {
                    if (replayOutcome2 instanceof ReplayOutcome.Diverged) {
                        diverged = (ReplayOutcome.Diverged) replayOutcome2;
                        error = diverged.getError();
                        if (error != null) {
                            str6 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", error));
                        } else {
                            str6 = null;
                        }
                        if (str6 == null) {
                            str6 = "";
                        }
                        if (diverged.getExecuted()) {
                            str7 = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                        } else {
                            str7 = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(diverged.getDone() + 1)), TuplesKt.to("expected", diverged.getExpected()), TuplesKt.to("seen", diverged.getSeen()), TuplesKt.to("error", str6));
                        }
                        screenMap = diverged.getScreenMap();
                        if (screenMap != null) {
                            str8 = Feedback.INSTANCE.format("replay.screen_map", TuplesKt.to("map", screenMap));
                        } else {
                            str8 = null;
                        }
                        if (str8 == null) {
                            str9 = "";
                        } else {
                            str9 = str8;
                        }
                        Feedback feedback13 = Feedback.INSTANCE;
                        Pair<String, ? extends Object>[] pairArr13 = new Pair[4];
                        pairArr13[0] = TuplesKt.to("done", Boxing.boxInt(diverged.getDone()));
                        pairArr13[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                        str10 = strJoinToString$default;
                        if (str10.length() == 0) {
                            str10 = Feedback.INSTANCE.get("replay.no_steps");
                        }
                        pairArr13[2] = TuplesKt.to("steps", str10);
                        pairArr13[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, str7 + str9);
                        str4 = feedback13.format("replay.progress", pairArr13);
                    } else {
                        stepTrack4 = stepTrack4;
                        list5 = list5;
                        contextBuilder5 = contextBuilder5;
                        if (!(replayOutcome2 instanceof ReplayOutcome.StoppedForConfirmation)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Feedback feedback14 = Feedback.INSTANCE;
                        Pair<String, ? extends Object>[] pairArr14 = new Pair[4];
                        ReplayOutcome.StoppedForConfirmation stoppedForConfirmation7 = (ReplayOutcome.StoppedForConfirmation) replayOutcome2;
                        pairArr14[0] = TuplesKt.to("done", Boxing.boxInt(stoppedForConfirmation7.getDone()));
                        pairArr14[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                        str3 = strJoinToString$default;
                        if (str3.length() == 0) {
                            str3 = Feedback.INSTANCE.get("replay.no_steps");
                        }
                        pairArr14[2] = TuplesKt.to("steps", str3);
                        pairArr14[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(stoppedForConfirmation7.getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(stoppedForConfirmation7.getDone()), routeChoice2.getSlots()))));
                        str4 = feedback14.format("replay.progress", pairArr14);
                    }
                    str5 = str4;
                    routeReplay = this;
                }
                ToolDispatcher toolDispatcher16 = routeReplay.tools;
                Part.ToolCall toolCall7 = new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                Integer numBoxInt7 = Boxing.boxInt(0);
                anonymousClass2 = anonymousClass1;
                list6 = list5;
                anonymousClass2.L$0 = list6;
                contextBuilder6 = contextBuilder5;
                anonymousClass2.L$1 = contextBuilder6;
                stepTrack5 = stepTrack4;
                anonymousClass2.L$2 = stepTrack5;
                anonymousClass2.L$3 = str5;
                anonymousClass2.L$4 = null;
                anonymousClass2.label = 4;
                objWithContext = toolDispatcher16.executeRead(toolCall7, numBoxInt7, anonymousClass2);
                coroutine_suspended = coroutine_suspended;
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                stepTrack6 = stepTrack5;
                list7 = list6;
                contextBuilder7 = contextBuilder6;
                if (Intrinsics.areEqual(((ToolExecution) objWithContext).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    objWithContext = null;
                }
                toolExecution = (ToolExecution) objWithContext;
                if (toolExecution != null) {
                    content = toolExecution.getContent();
                } else {
                    content = null;
                }
                if (content != null) {
                    List<Message> list119 = list7;
                    obj2 = coroutine_suspended;
                    stepTrack7 = stepTrack6;
                    list119.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika, false, 8, null));
                    Role role10 = Role.Tool;
                    String string10 = content.toString();
                    if (toolExecution != null) {
                        listEmptyList = toolExecution.getObservations();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List<Observation> list1110 = listEmptyList;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list1110, 10));
                    it = list1110.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(ObservationKt.getTag((Observation) it.next()));
                    }
                    list119.add(new Message(role10, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string10, false, arrayList2)), Author.Mika, false, 8, null));
                    ToolDispatcher toolDispatcher17 = routeReplay.tools;
                    anonymousClass2.L$0 = list7;
                    anonymousClass2.L$1 = stepTrack7;
                    anonymousClass2.L$2 = toolExecution;
                    obj = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.label = 5;
                    objImageNow = toolDispatcher17.imageNow(anonymousClass2);
                    if (objImageNow == obj2) {
                        return obj2;
                    }
                    toolExecution2 = toolExecution;
                    objWithContext = objImageNow;
                    stepTrack8 = stepTrack7;
                    list8 = list7;
                    pair = (Pair) objWithContext;
                    if (pair != null) {
                        list8.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay.tools.modelImage((byte[]) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()))}), Author.Mika, false, 8, null));
                        Unit unit17 = Unit.INSTANCE;
                    }
                    toolExecution = toolExecution2;
                    stepTrack6 = stepTrack8;
                } else {
                    obj = null;
                    list7.add(contextBuilder7.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", str5), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                    Unit unit18 = Unit.INSTANCE;
                }
                stepTrack6.markRecovery();
                if (toolExecution != null) {
                }
            } catch (CancellationException e) {
                throw e;
            }
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Route run$lambda$1(ReplayOutcome replayOutcome, RouteReplay routeReplay, Route r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (!(replayOutcome instanceof ReplayOutcome.Diverged)) {
            return r.copy((1983 & 1) != 0 ? r.id : null, (1983 & 2) != 0 ? r.template : null, (1983 & 4) != 0 ? r.slots : 0, (1983 & 8) != 0 ? r.packages : null, (1983 & 16) != 0 ? r.appVersions : null, (1983 & 32) != 0 ? r.steps : null, (1983 & 64) != 0 ? r.successes : 0, (1983 & 128) != 0 ? r.consecutiveMisses : 0, (1983 & 256) != 0 ? r.missStep : null, (1983 & 512) != 0 ? r.disabled : false, (1983 & 1024) != 0 ? r.lastUsedMs : routeReplay.clock.invoke().longValue());
        }
        Integer missStep = r.getMissStep();
        ReplayOutcome.Diverged diverged = (ReplayOutcome.Diverged) replayOutcome;
        int consecutiveMisses = (missStep != null && missStep.intValue() == diverged.getDone()) ? r.getConsecutiveMisses() + 1 : 1;
        return r.copy((1983 & 1) != 0 ? r.id : null, (1983 & 2) != 0 ? r.template : null, (1983 & 4) != 0 ? r.slots : 0, (1983 & 8) != 0 ? r.packages : null, (1983 & 16) != 0 ? r.appVersions : null, (1983 & 32) != 0 ? r.steps : null, (1983 & 64) != 0 ? r.successes : 0, (1983 & 128) != 0 ? r.consecutiveMisses : consecutiveMisses, (1983 & 256) != 0 ? r.missStep : Integer.valueOf(diverged.getDone()), (1983 & 512) != 0 ? r.disabled : r.getDisabled() || consecutiveMisses >= 2, (1983 & 1024) != 0 ? r.lastUsedMs : routeReplay.clock.invoke().longValue());
    }

    public final Object noteResult(TaskState taskState, RunOutcome runOutcome, Continuation<? super Unit> continuation) {
        Pair<Route, ? extends ReplayOutcome> pair = this.replayed;
        if (pair == null) {
            return Unit.INSTANCE;
        }
        Route routeComponent1 = pair.component1();
        if (!(pair.component2() instanceof ReplayOutcome.Completed) || !LearnGate.INSTANCE.done(taskState, runOutcome)) {
            return Unit.INSTANCE;
        }
        Object objUpdate = update(routeComponent1.getId(), new Function1() { // from class: com.wangzan101.mika.core.agent.RouteReplay$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RouteReplay.noteResult$lambda$10((Route) obj);
            }
        }, continuation);
        return objUpdate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdate : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Route noteResult$lambda$10(Route it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((1983 & 1) != 0 ? it.id : null, (1983 & 2) != 0 ? it.template : null, (1983 & 4) != 0 ? it.slots : 0, (1983 & 8) != 0 ? it.packages : null, (1983 & 16) != 0 ? it.appVersions : null, (1983 & 32) != 0 ? it.steps : null, (1983 & 64) != 0 ? it.successes : it.getSuccesses() + 1, (1983 & 128) != 0 ? it.consecutiveMisses : 0, (1983 & 256) != 0 ? it.missStep : null, (1983 & 512) != 0 ? it.disabled : false, (1983 & 1024) != 0 ? it.lastUsedMs : 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object update(String str, Function1<? super Route, Route> function1, Continuation<? super Unit> continuation) {
        C12511 c12511;
        if (continuation instanceof C12511) {
            c12511 = (C12511) continuation;
            if ((c12511.label & Integer.MIN_VALUE) != 0) {
                c12511.label -= Integer.MIN_VALUE;
            } else {
                c12511 = new C12511(continuation);
            }
        } else {
            c12511 = new C12511(continuation);
        }
        Object obj = c12511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12511.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RouteStore store = this.routes.getStore();
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(store, str, function1, null);
                c12511.label = 1;
                if (BuildersKt.withContext(io2, anonymousClass2, c12511) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.RouteReplay$update$2, reason: invalid class name */
    /* JADX INFO: compiled from: RouteReplay.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.RouteReplay$update$2", f = "RouteReplay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Route, Route> $change;
        final /* synthetic */ String $id;
        final /* synthetic */ RouteStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(RouteStore routeStore, String str, Function1<? super Route, Route> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$store = routeStore;
            this.$id = str;
            this.$change = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$store, this.$id, this.$change, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$store.update(this.$id, this.$change);
            return Unit.INSTANCE;
        }
    }
}
