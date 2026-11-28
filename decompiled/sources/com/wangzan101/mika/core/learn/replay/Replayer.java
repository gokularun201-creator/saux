package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.action.ActionExecutor;
import com.wangzan101.mika.core.cap.phone.LaunchApp;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.screen.map.ScreenGraph;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Replayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 22\u00020\u0001:\u00012BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J(\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0016\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J\u0016\u0010-\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00150#H\u0002J\u0010\u0010.\u001a\u00020$2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u000201H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/Replayer;", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "executor", "Lcom/wangzan101/mika/core/action/ActionExecutor;", "gate", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "sink", "Lcom/wangzan101/mika/core/run/record/RunSink;", "clock", "Lkotlin/Function0;", "", "graph", "Lcom/wangzan101/mika/core/screen/map/ScreenGraph;", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/action/ActionExecutor;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/run/record/RunSink;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/screen/map/ScreenGraph;)V", "Lkotlin/jvm/functions/Function1;", "seq", "", "run", "Lcom/wangzan101/mika/core/learn/replay/ReplayOutcome;", "choice", "Lcom/wangzan101/mika/core/learn/replay/RouteChoice;", "(Lcom/wangzan101/mika/core/learn/replay/RouteChoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "build", "Lkotlinx/serialization/json/JsonObject;", "step", "Lcom/wangzan101/mika/core/learn/replay/RouteStep;", "slots", "", "", "find", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "s", "sel", "Lcom/wangzan101/mika/core/learn/replay/Selector;", "cx", "", "b", "cy", ShellService.KEY_COPY_SUMMARY, "emit", "e", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Replayer {
    private static final double NEAR = 150.0d;
    private static final String PROTECTED_SEEN = "a protected page";
    private final Function0<Long> clock;
    private final ActionExecutor executor;
    private final Function1<Continuation<? super Unit>, Object> gate;
    private final ScreenGraph graph;
    private int seq;
    private final RunSink sink;
    private final ToolDispatcher tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> NOT_EXECUTED = SetsKt.setOf((Object[]) new String[]{"invalid_arguments", "unknown_tool", "invalid_link", "link_unresolved", "ref_expired", ScreenPortKt.APP_IN_USE_BY_OTHER_TASK, LaunchApp.WAIT_WOULD_DEADLOCK, LaunchApp.WAIT_TIMED_OUT, "app_in_use_by_user", "app_not_found", "no_app_open", "confirmation_required", "batch_stopped"});
    private static final Regex SLOT = new Regex("\\{(\\d+)\\}");

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.replay.Replayer$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.replay.Replayer", f = "Replayer.kt", i = {0}, l = {TarConstants.PREFIXLEN}, m = "read", n = {ArchiveStreamFactory.DUMP}, s = {"L$0"})
    static final class C13721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13721(Continuation<? super C13721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Replayer.this.read(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.replay.Replayer$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.replay.Replayer", f = "Replayer.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, l = {73, 76, 97, 119, 138}, m = "run", n = {"choice", "step", "verb", "total", "i", "choice", "step", "verb", "total", "i", "choice", "step", "verb", "seen", "total", "i", "choice", "step", "verb", "seen", "exec", "total", "i", "choice", "step", MainScreenWatch.KEY_NOW, "g", "expected", "total", "i"}, s = {"L$0", "L$2", "L$3", "I$0", "I$2", "L$0", "L$2", "L$3", "I$0", "I$2", "L$0", "L$2", "L$3", "L$4", "I$0", "I$2", "L$0", "L$2", "L$3", "L$4", "L$5", "I$0", "I$2", "L$0", "L$2", "L$3", "L$4", "L$5", "I$0", "I$2"})
    static final class C13731 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C13731(Continuation<? super C13731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Replayer.this.run(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Replayer(ToolDispatcher tools, ActionExecutor executor, Function1<? super Continuation<? super Unit>, ? extends Object> gate, RunSink sink, Function0<Long> clock, ScreenGraph screenGraph) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.tools = tools;
        this.executor = executor;
        this.gate = gate;
        this.sink = sink;
        this.clock = clock;
        this.graph = screenGraph;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.replay.Replayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: Replayer.kt */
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

    public /* synthetic */ Replayer(ToolDispatcher toolDispatcher, ActionExecutor actionExecutor, Function1 function1, RunSink runSink, AnonymousClass1 anonymousClass1, ScreenGraph screenGraph, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolDispatcher, actionExecutor, function1, runSink, (i & 16) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1, (i & 32) != 0 ? null : screenGraph);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x031c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0353 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0359  */
    /* JADX WARN: Code duplicated, block: B:107:0x038f  */
    /* JADX WARN: Code duplicated, block: B:110:0x03ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:114:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:116:0x0405  */
    /* JADX WARN: Code duplicated, block: B:118:0x0426 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x0427  */
    /* JADX WARN: Code duplicated, block: B:122:0x043e  */
    /* JADX WARN: Code duplicated, block: B:125:0x044d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0453  */
    /* JADX WARN: Code duplicated, block: B:128:0x0456  */
    /* JADX WARN: Code duplicated, block: B:131:0x045d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0465  */
    /* JADX WARN: Code duplicated, block: B:205:0x068e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0691  */
    /* JADX WARN: Code duplicated, block: B:208:0x0694  */
    /* JADX WARN: Code duplicated, block: B:209:0x069a  */
    /* JADX WARN: Code duplicated, block: B:211:0x069d  */
    /* JADX WARN: Code duplicated, block: B:212:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:214:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:217:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:223:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:225:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:228:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:231:0x0704  */
    /* JADX WARN: Code duplicated, block: B:234:0x070d  */
    /* JADX WARN: Code duplicated, block: B:236:0x0715  */
    /* JADX WARN: Code duplicated, block: B:238:0x0729  */
    /* JADX WARN: Code duplicated, block: B:242:0x0744  */
    /* JADX WARN: Code duplicated, block: B:244:0x074c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0761  */
    /* JADX WARN: Code duplicated, block: B:248:0x0769  */
    /* JADX WARN: Code duplicated, block: B:250:0x077d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0799  */
    /* JADX WARN: Code duplicated, block: B:256:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:258:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:260:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:267:0x0804  */
    /* JADX WARN: Code duplicated, block: B:280:0x028e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x011e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0136  */
    /* JADX WARN: Code duplicated, block: B:34:0x013d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0140  */
    /* JADX WARN: Code duplicated, block: B:41:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0165  */
    /* JADX WARN: Code duplicated, block: B:45:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0189  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:58:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x0203  */
    /* JADX WARN: Code duplicated, block: B:64:0x0222 A[LOOP:0: B:62:0x021c->B:64:0x0222, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0261  */
    /* JADX WARN: Code duplicated, block: B:70:0x026c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0277  */
    /* JADX WARN: Code duplicated, block: B:75:0x0287  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0293  */
    /* JADX WARN: Code duplicated, block: B:82:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:84:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:86:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:88:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:90:0x02df  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x02fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0700, code lost:
    
        if (r3.equals("guard_warning") != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x070a, code lost:
    
        if (r3.equals("confirmation_required") != false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x072f, code lost:
    
        if (r3.equals("confirmation_mismatch") != false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0731, code lost:
    
        run$event(r35, r2, r4, r8, false, "irreversible action, handed back to the model for confirmation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0743, code lost:
    
        return new com.wangzan101.mika.core.learn.replay.ReplayOutcome.StoppedForConfirmation(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0783, code lost:
    
        if (r3.equals("guard_stopped") != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0798, code lost:
    
        return run$diverged$default(r8, r1, r2, r35, r4, "the action guard raised a warning", r11, false, null, null, 896, null);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x05df -> B:185:0x05ea). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:201:0x065a -> B:200:0x0658). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object run(com.wangzan101.mika.core.learn.replay.RouteChoice r36, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.learn.replay.ReplayOutcome> r37) {
        /*
            Method dump skipped, instruction units count: 2088
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.learn.replay.Replayer.run(com.wangzan101.mika.core.learn.replay.RouteChoice, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void run$event(Replayer replayer, RouteChoice routeChoice, int i, int i2, boolean z, String str) {
        replayer.emit(new RunEvent.Replay(replayer.clock.invoke().longValue(), routeChoice.getRoute().getId(), i2 + 1, i, z, Redactor.INSTANCE.text(str)));
    }

    static /* synthetic */ ReplayOutcome run$diverged$default(int i, RouteStep routeStep, RouteChoice routeChoice, Replayer replayer, int i2, String str, String str2, boolean z, String str3, String str4, int i3, Object obj) {
        return run$diverged(i, routeStep, routeChoice, replayer, i2, str, str2, (i3 & 128) != 0 ? false : z, (i3 & 256) != 0 ? null : str3, (i3 & 512) != 0 ? null : str4);
    }

    private static final ReplayOutcome run$diverged(int i, RouteStep routeStep, RouteChoice routeChoice, Replayer replayer, int i2, String str, String str2, boolean z, String str3, String str4) {
        run$event(replayer, routeChoice, i2, i, false, str);
        return new ReplayOutcome.Diverged(i, INSTANCE.describe(routeStep, routeChoice.getSlots()) + " (" + str + ")", str2, z, str3, str4);
    }

    private static final String run$arg(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object read(Continuation<? super ScreenSnapshot> continuation) {
        C13721 c13721;
        String str;
        String contentOrNull;
        if (continuation instanceof C13721) {
            c13721 = (C13721) continuation;
            if ((c13721.label & Integer.MIN_VALUE) != 0) {
                c13721.label -= Integer.MIN_VALUE;
            } else {
                c13721 = new C13721(continuation);
            }
        } else {
            c13721 = new C13721(continuation);
        }
        Object obj = c13721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13721.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strNameOf = this.tools.getIndex().nameOf(Verb.ListElements, this.tools.getSurface());
                Intrinsics.checkNotNull(strNameOf);
                ToolDispatcher toolDispatcher = this.tools;
                int i2 = this.seq + 1;
                this.seq = i2;
                Part.ToolCall toolCall = new Part.ToolCall("replay-read-" + i2, strNameOf, "{}", (String) null, 8, (DefaultConstructorMarker) null);
                Integer numBoxInt = Boxing.boxInt(0);
                c13721.L$0 = strNameOf;
                c13721.label = 1;
                Object objExecuteRead = toolDispatcher.executeRead(toolCall, numBoxInt, c13721);
                if (objExecuteRead == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = strNameOf;
                obj = objExecuteRead;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c13721.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Object obj2 = ((ToolExecution) obj).getContent().get((Object) "snapshotId");
            JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                return null;
            }
            return ScreenContextKt.getInterfaces(this.tools).snapshotFor(this.tools.declared$core(str), new JsonObject(MapsKt.mapOf(TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(contentOrNull)))));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x009c A[SYNTHETIC] */
    private final JsonObject build(RouteStep step, List<String> slots) {
        JsonObject jsonObject;
        JsonPrimitive jsonPrimitive;
        String strFill$core;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(step.getArgsJson());
            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (Exception unused) {
        }
        if (jsonObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            JsonPrimitive value = entry.getValue();
            int iHashCode = key.hashCode();
            if (iHashCode != -1113817601) {
                if (iHashCode != -880905839) {
                    if (iHashCode != 112787 || !key.equals("ref")) {
                        if (value instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) value;
                            if (jsonPrimitive.getIsString()) {
                                strFill$core = INSTANCE.fill$core(jsonPrimitive.getContent(), slots);
                                if (strFill$core == null) {
                                    return null;
                                }
                                value = JsonElementKt.JsonPrimitive(strFill$core);
                            } else if (SLOT.containsMatchIn(value.toString())) {
                                return null;
                            }
                        } else if (SLOT.containsMatchIn(value.toString())) {
                            return null;
                        }
                        linkedHashMap.put(key, value);
                    }
                } else if (key.equals("target")) {
                    continue;
                } else {
                    if (value instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) value;
                        if (jsonPrimitive.getIsString()) {
                            strFill$core = INSTANCE.fill$core(jsonPrimitive.getContent(), slots);
                            if (strFill$core == null) {
                                return null;
                            }
                            value = JsonElementKt.JsonPrimitive(strFill$core);
                        } else if (SLOT.containsMatchIn(value.toString())) {
                            return null;
                        }
                    } else if (SLOT.containsMatchIn(value.toString())) {
                        return null;
                    }
                    linkedHashMap.put(key, value);
                }
            } else if (key.equals("snapshotId")) {
                continue;
            } else {
                if (value instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) value;
                    if (jsonPrimitive.getIsString()) {
                        strFill$core = INSTANCE.fill$core(jsonPrimitive.getContent(), slots);
                        if (strFill$core == null) {
                            return null;
                        }
                        value = JsonElementKt.JsonPrimitive(strFill$core);
                    } else if (SLOT.containsMatchIn(value.toString())) {
                        return null;
                    }
                } else if (SLOT.containsMatchIn(value.toString())) {
                    return null;
                }
                linkedHashMap.put(key, value);
            }
        }
        return new JsonObject(linkedHashMap);
    }

    private final UiElement find(ScreenSnapshot s, Selector sel, List<String> slots) {
        UiElement uiElement;
        int i;
        String strFill$core = INSTANCE.fill$core(sel.getName(), slots);
        if (strFill$core == null) {
            return null;
        }
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement2 = (UiElement) obj;
            if (Intrinsics.areEqual(uiElement2.getRole(), sel.getRole()) && Intrinsics.areEqual(uiElement2.getResourceId(), sel.getResourceId()) && (strFill$core.length() == 0 || Intrinsics.areEqual(StringsKt.trim((CharSequence) uiElement2.getName()).toString(), strFill$core))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() == 1) {
            return (UiElement) CollectionsKt.single((List) arrayList2);
        }
        if (arrayList2.isEmpty() || sel.getUniqueAtRecord() || sel.getBounds().size() != 4 || (uiElement = (UiElement) CollectionsKt.getOrNull(arrayList2, sel.getOrdinal())) == null) {
            return null;
        }
        if (!find$near(this, sel, uiElement)) {
            uiElement = null;
        }
        if (uiElement == null) {
            return null;
        }
        ArrayList arrayList3 = arrayList2;
        if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList3.iterator();
            i = 0;
            while (it.hasNext()) {
                if (find$near(this, sel, (UiElement) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i == 1) {
            return uiElement;
        }
        return null;
    }

    private static final boolean find$near(Replayer replayer, Selector selector, UiElement uiElement) {
        return uiElement.getBounds().size() == 4 && Math.hypot(replayer.cx(uiElement.getBounds()) - replayer.cx(selector.getBounds()), replayer.cy(uiElement.getBounds()) - replayer.cy(selector.getBounds())) <= 150.0d;
    }

    private final double cx(List<Integer> b) {
        return ((double) (b.get(0).intValue() + b.get(2).intValue())) / 2.0d;
    }

    private final double cy(List<Integer> b) {
        return ((double) (b.get(1).intValue() + b.get(3).intValue())) / 2.0d;
    }

    private final String summary(ScreenSnapshot s) {
        String packageName = s.getPackageName();
        if (packageName == null) {
            packageName = "unknown app";
        }
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        Iterator<T> it = elements.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) ((UiElement) it.next()).getName()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return packageName + ": " + CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.distinct(arrayList2), 8), ", ", null, null, 0, null, null, 62, null);
    }

    private final void emit(RunEvent e) {
        try {
            this.sink.event(e);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: compiled from: Replayer.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0000¢\u0006\u0002\b\u0010J\u001c\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/Replayer$Companion;", "", "<init>", "()V", "NOT_EXECUTED", "", "", "NEAR", "", "PROTECTED_SEEN", "SLOT", "Lkotlin/text/Regex;", "fill", "s", "slots", "", "fill$core", "describe", "step", "Lcom/wangzan101/mika/core/learn/replay/RouteStep;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String fill$core(String s, final List<String> slots) {
            Intrinsics.checkNotNullParameter(s, "s");
            Intrinsics.checkNotNullParameter(slots, "slots");
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            String strReplace = Replayer.SLOT.replace(s, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.Replayer$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Replayer.Companion.fill$lambda$1(slots, booleanRef, (MatchResult) obj);
                }
            });
            if (booleanRef.element) {
                return null;
            }
            return strReplace;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence fill$lambda$1(List list, Ref.BooleanRef booleanRef, MatchResult m) {
            Intrinsics.checkNotNullParameter(m, "m");
            String str = (String) CollectionsKt.getOrNull(list, Integer.parseInt(m.getGroupValues().get(1)) - 1);
            if (str == null) {
                Companion companion = Replayer.INSTANCE;
                booleanRef.element = true;
                str = "";
            }
            return str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0057  */
        public final String describe(RouteStep step, List<String> slots) {
            JsonObject jsonObject;
            String str;
            String contentOrNull;
            String strFill$core;
            String name;
            String strFill$core2;
            Intrinsics.checkNotNullParameter(step, "step");
            Intrinsics.checkNotNullParameter(slots, "slots");
            try {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(step.getArgsJson());
                jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            } catch (Exception unused) {
            }
            String[] strArr = new String[5];
            Selector target = step.getTarget();
            if (target == null || (name = target.getName()) == null || (strFill$core2 = Replayer.INSTANCE.fill$core(name, slots)) == null) {
                str = null;
            } else {
                if (strFill$core2.length() <= 0) {
                    strFill$core2 = null;
                }
                if (strFill$core2 != null) {
                    str = "「" + strFill$core2 + "」";
                } else {
                    str = null;
                }
            }
            strArr[0] = str;
            JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "text") : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            strArr[1] = (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (strFill$core = Replayer.INSTANCE.fill$core(contentOrNull, slots)) == null) ? null : "type 「" + strFill$core + "」";
            JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) MainScreenWatch.KEY_PACKAGE) : null;
            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            strArr[2] = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
            JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "direction") : null;
            JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
            strArr[3] = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
            JsonElement jsonElement4 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "key") : null;
            JsonPrimitive jsonPrimitive4 = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
            strArr[4] = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
            return strJoinToString$default.length() == 0 ? step.getTool() : step.getTool() + StringUtils.SPACE + strJoinToString$default;
        }
    }
}
