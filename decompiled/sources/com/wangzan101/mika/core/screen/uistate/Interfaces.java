package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.cap.web.WebPortKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.learn.replay.Anchors;
import com.wangzan101.mika.core.learn.replay.Selector;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.run.record.PlaybackCapture;
import com.wangzan101.mika.core.run.record.PlaybackMark;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.vision.LocateResult;
import com.wangzan101.mika.core.screen.vision.Locator;
import com.wangzan101.mika.core.screen.visual.Shots;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.AgentToolKt;
import com.wangzan101.mika.core.tool.ArgsKt;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.SurfaceLayer;
import com.wangzan101.mika.core.tool.ToolConfig;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Until;
import com.wangzan101.mika.core.tool.UntilOutcome;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Interfaces.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\b\u0000\u0018\u0000 \u007f2\u00020\u0001:\u0003\u007f\u0080\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\"J\u0012\u0010)\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u0006H\u0016J\u0012\u00102\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0014\u00103\u001a\u0004\u0018\u00010\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u00104\u001a\u0004\u0018\u0001052\u0006\u0010\u001f\u001a\u00020 2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0016JY\u0010:\u001a\u0002052\u0006\u0010\u001f\u001a\u00020 2\u0006\u00106\u001a\u0002072\u0006\u0010;\u001a\u00020\u000621\u0010<\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b>\u0012\b\b?\u0012\u0004\b\b(@\u0012\n\u0012\b\u0012\u0004\u0012\u0002050A\u0012\u0006\u0012\u0004\u0018\u00010B0=H\u0096@¢\u0006\u0002\u0010CJ\u001e\u0010D\u001a\u00020E2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010F\u001a\u000207H\u0082@¢\u0006\u0002\u0010GJ\b\u0010H\u001a\u00020\u001eH\u0016J6\u0010I\u001a\u0002052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010F\u001a\u0002072\u0006\u0010J\u001a\u00020E2\u0006\u0010K\u001a\u0002052\u0006\u0010;\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010LJ@\u0010M\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010O\u0012\f\u0012\n\u0012\u0004\u0012\u00020P\u0018\u00010\u00030N2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020R2\u0006\u0010F\u001a\u0002072\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J\"\u0010U\u001a\u0004\u0018\u00010V2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000207H\u0086@¢\u0006\u0002\u0010GJ.\u0010W\u001a\u00020V2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010X\u001a\u00020Y2\u0006\u00106\u001a\u0002072\u0006\u0010Z\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010[J\u0018\u0010\\\u001a\u00020]2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000207J\u0019\u0010^\u001a\u0004\u0018\u00010_2\b\u0010`\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010aJ\u001a\u0010b\u001a\u0004\u0018\u00010T2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000207J\u001a\u0010c\u001a\u0002072\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u00106\u001a\u000207H\u0016J\u0016\u0010d\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010e\u0012\u0004\u0012\u00020f\u0018\u00010NJ\u0006\u0010g\u001a\u00020\u0006J\u0010\u0010h\u001a\u0004\u0018\u00010fH\u0086@¢\u0006\u0002\u0010iJ\u0010\u0010j\u001a\u0004\u0018\u00010f2\u0006\u0010!\u001a\u00020TJ\u0010\u0010k\u001a\u0004\u0018\u00010TH\u0086@¢\u0006\u0002\u0010iJ\u0016\u0010l\u001a\u00020\u001e2\u0006\u0010m\u001a\u00020_H\u0096@¢\u0006\u0002\u0010nJ\u0014\u0010o\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H\u0096@¢\u0006\u0002\u0010iJ2\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020s2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020_0\f2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0096@¢\u0006\u0002\u0010vJ\u001c\u0010w\u001a\u0010\u0012\u0004\u0012\u00020x\u0012\u0004\u0012\u00020P\u0018\u00010NH\u0096@¢\u0006\u0002\u0010iJ\u0010\u0010y\u001a\u0004\u0018\u00010zH\u0096@¢\u0006\u0002\u0010iJ\u0016\u0010{\u001a\u00020\u001e2\f\u0010|\u001a\b\u0012\u0004\u0012\u00020\r0}H\u0016J\u0010\u0010~\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010iR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010-\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006\u0081\u0001"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/Interfaces;", "Lcom/wangzan101/mika/core/tool/SurfaceLayer;", "surfaces", "", "Lcom/wangzan101/mika/core/screen/uistate/Surface;", "stableRefs", "", "config", "Lcom/wangzan101/mika/core/tool/ToolConfig;", "shots", "Lcom/wangzan101/mika/core/screen/visual/Shots;", "lastRead", "Lkotlin/Function0;", "", "<init>", "(Ljava/util/List;ZLcom/wangzan101/mika/core/tool/ToolConfig;Lcom/wangzan101/mika/core/screen/visual/Shots;Lkotlin/jvm/functions/Function0;)V", "getShots", "()Lcom/wangzan101/mika/core/screen/visual/Shots;", "focus", "Lcom/wangzan101/mika/core/screen/uistate/SurfaceFocus;", "getFocus", "()Lcom/wangzan101/mika/core/screen/uistate/SurfaceFocus;", "sessions", "", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;", "getSessions", "()Ljava/util/Map;", "gateView", "Lcom/wangzan101/mika/core/screen/uistate/GateView;", "checkAppAccess", "", "tool", "Lcom/wangzan101/mika/core/tool/AgentTool;", "after", "(Lcom/wangzan101/mika/core/tool/AgentTool;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "session", "getSession", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;", "current", "getCurrent", "()Ljava/lang/String;", "enter", "id", "leave", "succeeded", "captureTargets", "getCaptureTargets", "()Z", "setCaptureTargets", "(Z)V", "sessionFor", "surfaceOf", "misaimed", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "args", "Lkotlinx/serialization/json/JsonObject;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "around", "inlineScreen", "body", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "reportsEffect", "Lkotlin/coroutines/Continuation;", "", "(Lcom/wangzan101/mika/core/tool/AgentTool;Lkotlinx/serialization/json/JsonObject;ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepare", "Lcom/wangzan101/mika/core/screen/uistate/Interfaces$Prep;", "o", "(Lcom/wangzan101/mika/core/tool/AgentTool;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "skip", RunFacts.LEGACY_FINISH, "prep", "raw", "(Lcom/wangzan101/mika/core/tool/AgentTool;Lkotlinx/serialization/json/JsonObject;Lcom/wangzan101/mika/core/screen/uistate/Interfaces$Prep;Lcom/wangzan101/mika/core/tool/ToolExecution;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "effectTarget", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "before", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "described", "Lcom/wangzan101/mika/core/screen/uistate/Described;", "bySight", "locator", "Lcom/wangzan101/mika/core/screen/vision/Locator;", "shown", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;Lcom/wangzan101/mika/core/screen/vision/Locator;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "actionTarget", "Lcom/wangzan101/mika/core/screen/uistate/ActionTarget;", "snapshotAgeMs", "", "snapshotId", "(Ljava/lang/String;)Ljava/lang/Long;", "snapshotFor", "portRecord", "lastActionTarget", "Lcom/wangzan101/mika/core/learn/replay/Selector;", "Lcom/wangzan101/mika/core/learn/replay/Anchors;", "lastActionProtected", "actionAfter", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anchorsAfter", "peek", "settle", "timeoutMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleText", "waitUntil", "Lcom/wangzan101/mika/core/tool/UntilOutcome;", "until", "Lcom/wangzan101/mika/core/tool/Until;", "clock", "interrupted", "(Lcom/wangzan101/mika/core/tool/Until;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageNow", "", "viewNow", "Lcom/wangzan101/mika/core/tool/ToolDispatcher$Glance;", "setVisible", "ids", "", "mode", "Companion", "Prep", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Interfaces implements SurfaceLayer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean captureTargets;
    private final ToolConfig config;
    private final SurfaceFocus focus;
    private final GateView gateView;
    private final Map<String, ScreenSession> sessions;
    private final Shots shots;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$actionAfter$1, reason: invalid class name */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.Interfaces", f = "Interfaces.kt", i = {}, l = {348}, m = "actionAfter", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.actionAfter(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$around$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.Interfaces", f = "Interfaces.kt", i = {1, 1, 1, 3, 3, 3, 3, 4}, l = {152, TarConstants.PREFIXLEN, TarConstants.LF_OFFSET, 158, 159, 159}, m = "around", n = {"tool", "args", "inlineScreen", "tool", "args", "body", "inlineScreen", "inlineScreen"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "Z$0"})
    static final class C14651 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14651(Continuation<? super C14651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.around(null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$bySight$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.Interfaces", f = "Interfaces.kt", i = {0, 0, 0}, l = {302}, m = "bySight", n = {"session", "args", "shown"}, s = {"L$0", "L$1", "L$2"})
    static final class C14661 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14661(Continuation<? super C14661> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.bySight(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$described$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.Interfaces", f = "Interfaces.kt", i = {0, 0, 0, 0, 0}, l = {BZip2Constants.MAX_ALPHA_SIZE, 290}, m = "described", n = {"args", "verb", "session", "text", InterfacesKt.DESCRIBED_ROLE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C14671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C14671(Continuation<? super C14671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.described(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$finish$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.Interfaces", f = "Interfaces.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {192, 194, 199, 213}, m = RunFacts.LEGACY_FINISH, n = {"tool", "o", "prep", "session", "result", "readsAtAction", "ok", "tool", "o", "prep", "session", "result", "readsAtAction", "ok", "tool", "prep", "session", "result", ProviderStore.PROBE_ID, "ok", "prep", "result", "ok"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "Z$0"})
    static final class C14681 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14681(Continuation<? super C14681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.finish(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$prepare$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.Interfaces", f = "Interfaces.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {166, 169}, m = "prepare", n = {"tool", "o", "session", "tool", "o", "session", ProviderStore.PROBE_ID, "aimed"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C14691 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C14691(Continuation<? super C14691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.prepare(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$settle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.Interfaces", f = "Interfaces.kt", i = {}, l = {359}, m = "settle", n = {}, s = {})
    static final class C14701 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14701(Continuation<? super C14701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.settle(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$visibleText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.Interfaces", f = "Interfaces.kt", i = {}, l = {363}, m = "visibleText", n = {}, s = {})
    static final class C14711 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14711(Continuation<? super C14711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interfaces.this.visibleText(this);
        }
    }

    public Interfaces(List<Surface> surfaces, boolean z, ToolConfig config, Shots shots, Function0<String> lastRead) {
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(shots, "shots");
        Intrinsics.checkNotNullParameter(lastRead, "lastRead");
        this.config = config;
        this.shots = shots;
        SurfaceFocus surfaceFocus = new SurfaceFocus(surfaces);
        this.focus = surfaceFocus;
        List<Surface> surfaces2 = surfaceFocus.getSurfaces();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(surfaces2, 10)), 16));
        for (Surface surface : surfaces2) {
            Pair pair = TuplesKt.to(surface.getId(), new ScreenSession(surface, z, this.config.getVisionEnabled(), this.config.getRecordFrames(), lastRead, this.shots, this.config.getVision(), this.config.getAdaptiveVision()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.sessions = linkedHashMap;
        this.gateView = new GateView();
    }

    public final Shots getShots() {
        return this.shots;
    }

    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/Interfaces$Companion;", "", "<init>", "()V", HelperHandoff.METHOD_ATTACH, "Lcom/wangzan101/mika/core/screen/uistate/Interfaces;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "surfaces", "", "Lcom/wangzan101/mika/core/screen/uistate/Surface;", "stableRefs", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Interfaces attach(final ToolContext ctx, List<Surface> surfaces, boolean stableRefs) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(surfaces, "surfaces");
            Interfaces interfaces = new Interfaces(surfaces, stableRefs || ctx.getConfig().getInlineScreen() || ctx.getConfig().getAdaptiveVision(), ctx.getConfig(), ctx.getShots(), new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.Interfaces$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Interfaces.Companion.attach$lambda$0(ctx);
                }
            });
            ctx.set(ScreenContextKt.getINTERFACES(), interfaces);
            return interfaces;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String attach$lambda$0(ToolContext toolContext) {
            return toolContext.getEvidence().getRecentReads().lastOrNull();
        }
    }

    public final SurfaceFocus getFocus() {
        return this.focus;
    }

    public final Map<String, ScreenSession> getSessions() {
        return this.sessions;
    }

    public static /* synthetic */ Object checkAppAccess$default(Interfaces interfaces, AgentTool agentTool, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return interfaces.checkAppAccess(agentTool, z, continuation);
    }

    public final Object checkAppAccess(AgentTool agentTool, boolean z, Continuation<? super Unit> continuation) {
        if (agentTool != null && !agentTool.getOffScreen() && this.sessions.containsKey(agentTool.getCapability()) && agentTool.getVerb() != Verb.ListApps) {
            Object objCheckAppAccess = sessionFor(agentTool).checkAppAccess(z || !InterfacesKt.APP_TARGET_VERBS.contains(agentTool.getVerb()), continuation);
            return objCheckAppAccess == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheckAppAccess : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final ScreenSession getSession() {
        return (ScreenSession) MapsKt.getValue(this.sessions, this.focus.getCurrent().getId());
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public String getCurrent() {
        return this.focus.getCurrent().getId();
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public void enter(String id) {
        this.focus.enter(id);
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public void leave(boolean succeeded) {
        this.focus.leave(succeeded);
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public boolean getCaptureTargets() {
        return this.captureTargets;
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public void setCaptureTargets(boolean z) {
        this.captureTargets = z;
    }

    private final ScreenSession sessionFor(AgentTool tool) {
        String capability;
        ScreenSession screenSession;
        return (tool == null || (capability = tool.getCapability()) == null || (screenSession = this.sessions.get(capability)) == null) ? getSession() : screenSession;
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public String surfaceOf(AgentTool tool) {
        String capability;
        if (tool == null || (capability = tool.getCapability()) == null || !this.sessions.containsKey(capability)) {
            return null;
        }
        return capability;
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public ToolExecution misaimed(AgentTool tool, JsonObject args, ToolIndex tools) {
        ScreenSession screenSession;
        String strArgStr;
        Object next;
        Object next2;
        Character chFirstOrNull;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tools, "tools");
        String capability = tool.getCapability();
        if (capability == null || (screenSession = this.sessions.get(capability)) == null || (strArgStr = EvidenceLogKt.argStr(args, "snapshotId")) == null || screenSession.owns(strArgStr)) {
            return null;
        }
        Iterator<T> it = this.sessions.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ScreenSession) next).owns(strArgStr));
        ScreenSession screenSession2 = (ScreenSession) next;
        if (screenSession2 == null) {
            Iterator<T> it2 = this.sessions.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                ScreenSession screenSession3 = (ScreenSession) next2;
                if (StringsKt.startsWith$default(strArgStr, screenSession3.getSurface().getFamily().getSnapshotPrefix(), false, 2, (Object) null) && (chFirstOrNull = StringsKt.firstOrNull(StringsKt.drop(strArgStr, screenSession3.getSurface().getFamily().getSnapshotPrefix().length()))) != null && Character.isDigit(chFirstOrNull.charValue())) {
                    break;
                }
            }
            screenSession2 = (ScreenSession) next2;
            if (screenSession2 == null) {
                return null;
            }
        }
        if (screenSession2 == screenSession) {
            return null;
        }
        String id = screenSession2.getSurface().getId();
        Feedback feedback = Feedback.INSTANCE;
        Pair<String, ? extends Object>[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("id", strArgStr);
        pairArr[1] = TuplesKt.to("owner", id);
        pairArr[2] = TuplesKt.to("tool", tool.getName());
        pairArr[3] = TuplesKt.to("surface", screenSession.getSurface().getId());
        String strCounterpart = tools.counterpart(tool.getName(), id);
        if (strCounterpart != null || (strCounterpart = tools.nameOf(Verb.Observe, id)) != null) {
            id = strCounterpart;
        }
        pairArr[4] = TuplesKt.to("instead", id);
        String strNameOf = tools.nameOf(Verb.Observe, screenSession.getSurface().getId());
        if (strNameOf == null) {
            strNameOf = tool.getName();
        }
        pairArr[5] = TuplesKt.to("observe", strNameOf);
        return ToolResultsKt.fail$default("wrong_surface", feedback.format("wrong_surface", pairArr), false, 4, null);
    }

    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R)\u0010\u0006\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/Interfaces$Prep;", "", "session", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;", ProviderStore.PROBE_ID, "Lcom/wangzan101/mika/core/screen/uistate/ScreenSession$EffectProbe;", "aimed", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "", "", "playback", "Lcom/wangzan101/mika/core/run/record/PlaybackCapture;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;Lcom/wangzan101/mika/core/screen/uistate/ScreenSession$EffectProbe;Lkotlin/Pair;Lcom/wangzan101/mika/core/run/record/PlaybackCapture;)V", "getSession", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSession;", "getProbe", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenSession$EffectProbe;", "getAimed", "()Lkotlin/Pair;", "getPlayback", "()Lcom/wangzan101/mika/core/run/record/PlaybackCapture;", "reportsEffect", "", "getReportsEffect", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Prep {
        private final Pair<UiElement, List<Integer>> aimed;
        private final PlaybackCapture playback;
        private final ScreenSession.EffectProbe probe;
        private final ScreenSession session;

        /* JADX WARN: Multi-variable type inference failed */
        public Prep(ScreenSession session, ScreenSession.EffectProbe effectProbe, Pair<UiElement, ? extends List<Integer>> pair, PlaybackCapture playbackCapture) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.session = session;
            this.probe = effectProbe;
            this.aimed = pair;
            this.playback = playbackCapture;
        }

        public /* synthetic */ Prep(ScreenSession screenSession, ScreenSession.EffectProbe effectProbe, Pair pair, PlaybackCapture playbackCapture, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(screenSession, effectProbe, pair, (i & 8) != 0 ? null : playbackCapture);
        }

        public final ScreenSession getSession() {
            return this.session;
        }

        public final ScreenSession.EffectProbe getProbe() {
            return this.probe;
        }

        public final Pair<UiElement, List<Integer>> getAimed() {
            return this.aimed;
        }

        public final PlaybackCapture getPlayback() {
            return this.playback;
        }

        public final boolean getReportsEffect() {
            return this.probe != null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ef A[PHI: r5
  0x00ef: PHI (r5v16 java.lang.Object) = (r5v15 java.lang.Object), (r5v1 java.lang.Object) binds: [B:30:0x00ec, B:15:0x0075] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0120  */
    /* JADX WARN: Code duplicated, block: B:42:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x013b A[PHI: r5
  0x013b: PHI (r5v22 java.lang.Object) = (r5v21 java.lang.Object), (r5v1 java.lang.Object) binds: [B:41:0x0138, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public Object around(AgentTool agentTool, JsonObject jsonObject, boolean z, Function2<? super Boolean, ? super Continuation<? super ToolExecution>, ? extends Object> function2, Continuation<? super ToolExecution> continuation) throws Exception {
        C14651 c14651;
        boolean z2;
        Prep prep;
        Object objInvoke;
        AgentTool agentTool2;
        JsonObject jsonObject2;
        boolean z3;
        Prep prep2;
        Interfaces interfaces = this;
        AgentTool agentTool3 = agentTool;
        JsonObject jsonObject3 = jsonObject;
        boolean z4 = z;
        Function2<? super Boolean, ? super Continuation<? super ToolExecution>, ? extends Object> function3 = function2;
        if (continuation instanceof C14651) {
            c14651 = (C14651) continuation;
            if ((c14651.label & Integer.MIN_VALUE) != 0) {
                c14651.label -= Integer.MIN_VALUE;
            } else {
                c14651 = interfaces.new C14651(continuation);
            }
        } else {
            c14651 = interfaces.new C14651(continuation);
        }
        C14651 c14652 = c14651;
        Object objInvoke2 = c14652.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14652.label) {
            case 0:
                ResultKt.throwOnFailure(objInvoke2);
                if (!agentTool.getOffScreen() && agentTool.getVerb() != Verb.ListApps) {
                    if (InterfacesKt.APP_TARGET_VERBS.contains(agentTool.getVerb())) {
                        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                        c14652.L$0 = agentTool3;
                        c14652.L$1 = jsonObject3;
                        c14652.Z$0 = z4;
                        c14652.label = 2;
                        objInvoke2 = function3.invoke(boolBoxBoolean, c14652);
                        if (objInvoke2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z2 = z4;
                        Prep prep3 = new Prep(getSession(), null, null, null, 8, null);
                        c14652.L$0 = null;
                        c14652.L$1 = null;
                        c14652.label = 3;
                        objInvoke2 = finish(agentTool3, jsonObject3, prep3, (ToolExecution) objInvoke2, z2, c14652);
                        if (objInvoke2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objInvoke2;
                    }
                    c14652.L$0 = agentTool3;
                    c14652.L$1 = jsonObject3;
                    c14652.L$2 = function3;
                    c14652.Z$0 = z4;
                    c14652.label = 4;
                    objInvoke2 = interfaces.prepare(agentTool3, jsonObject3, c14652);
                    if (objInvoke2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    prep = (Prep) objInvoke2;
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(prep.getReportsEffect());
                    c14652.L$0 = interfaces;
                    c14652.L$1 = agentTool3;
                    c14652.L$2 = jsonObject3;
                    c14652.L$3 = prep;
                    c14652.Z$0 = z4;
                    c14652.label = 5;
                    objInvoke = function3.invoke(boolBoxBoolean2, c14652);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    agentTool2 = agentTool3;
                    jsonObject2 = jsonObject3;
                    z3 = z4;
                    prep2 = prep;
                    objInvoke2 = objInvoke;
                    c14652.L$0 = null;
                    c14652.L$1 = null;
                    c14652.L$2 = null;
                    c14652.L$3 = null;
                    c14652.label = 6;
                    objInvoke2 = interfaces.finish(agentTool2, jsonObject2, prep2, (ToolExecution) objInvoke2, z3, c14652);
                    if (objInvoke2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objInvoke2;
                }
                Boolean boolBoxBoolean3 = Boxing.boxBoolean(false);
                c14652.label = 1;
                objInvoke2 = function3.invoke(boolBoxBoolean3, c14652);
                return objInvoke2 == coroutine_suspended ? coroutine_suspended : objInvoke2;
            case 1:
                ResultKt.throwOnFailure(objInvoke2);
            case 2:
                boolean z5 = c14652.Z$0;
                jsonObject3 = (JsonObject) c14652.L$1;
                AgentTool agentTool4 = (AgentTool) c14652.L$0;
                ResultKt.throwOnFailure(objInvoke2);
                z2 = z5;
                agentTool3 = agentTool4;
                Prep prep4 = new Prep(getSession(), null, null, null, 8, null);
                c14652.L$0 = null;
                c14652.L$1 = null;
                c14652.label = 3;
                objInvoke2 = finish(agentTool3, jsonObject3, prep4, (ToolExecution) objInvoke2, z2, c14652);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke2;
            case 3:
                ResultKt.throwOnFailure(objInvoke2);
                return objInvoke2;
            case 4:
                boolean z6 = c14652.Z$0;
                Function2<? super Boolean, ? super Continuation<? super ToolExecution>, ? extends Object> function4 = (Function2) c14652.L$2;
                JsonObject jsonObject4 = (JsonObject) c14652.L$1;
                AgentTool agentTool5 = (AgentTool) c14652.L$0;
                ResultKt.throwOnFailure(objInvoke2);
                z4 = z6;
                agentTool3 = agentTool5;
                function3 = function4;
                jsonObject3 = jsonObject4;
                prep = (Prep) objInvoke2;
                Boolean boolBoxBoolean4 = Boxing.boxBoolean(prep.getReportsEffect());
                c14652.L$0 = interfaces;
                c14652.L$1 = agentTool3;
                c14652.L$2 = jsonObject3;
                c14652.L$3 = prep;
                c14652.Z$0 = z4;
                c14652.label = 5;
                objInvoke = function3.invoke(boolBoxBoolean4, c14652);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentTool2 = agentTool3;
                jsonObject2 = jsonObject3;
                z3 = z4;
                prep2 = prep;
                objInvoke2 = objInvoke;
                c14652.L$0 = null;
                c14652.L$1 = null;
                c14652.L$2 = null;
                c14652.L$3 = null;
                c14652.label = 6;
                objInvoke2 = interfaces.finish(agentTool2, jsonObject2, prep2, (ToolExecution) objInvoke2, z3, c14652);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke2;
            case 5:
                boolean z7 = c14652.Z$0;
                Prep prep5 = (Prep) c14652.L$3;
                JsonObject jsonObject5 = (JsonObject) c14652.L$2;
                AgentTool agentTool6 = (AgentTool) c14652.L$1;
                Interfaces interfaces2 = (Interfaces) c14652.L$0;
                ResultKt.throwOnFailure(objInvoke2);
                z3 = z7;
                prep2 = prep5;
                jsonObject2 = jsonObject5;
                agentTool2 = agentTool6;
                interfaces = interfaces2;
                c14652.L$0 = null;
                c14652.L$1 = null;
                c14652.L$2 = null;
                c14652.L$3 = null;
                c14652.label = 6;
                objInvoke2 = interfaces.finish(agentTool2, jsonObject2, prep2, (ToolExecution) objInvoke2, z3, c14652);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke2;
            case 6:
                ResultKt.throwOnFailure(objInvoke2);
                return objInvoke2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0108  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object prepare(AgentTool agentTool, JsonObject jsonObject, Continuation<? super Prep> continuation) {
        C14691 c14691;
        ScreenSession screenSession;
        JsonObject jsonObject2;
        ScreenSession.EffectProbe effectProbe;
        AgentTool agentTool2;
        ScreenSession screenSession2;
        Pair<UiElement, List<Integer>> pairEffectTarget;
        Object objPlaybackFrame;
        ScreenSession screenSession3;
        JsonObject jsonObject3;
        AgentTool agentTool3;
        Pair<UiElement, List<Integer>> pair;
        ScreenSnapshot screenSnapshotSnapshotFor;
        UiElement first;
        List<UiElement> elements;
        Object next;
        if (continuation instanceof C14691) {
            c14691 = (C14691) continuation;
            if ((c14691.label & Integer.MIN_VALUE) != 0) {
                c14691.label -= Integer.MIN_VALUE;
            } else {
                c14691 = new C14691(continuation);
            }
        } else {
            c14691 = new C14691(continuation);
        }
        Object obj = c14691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14691.label;
        PlaybackCapture playbackCapture = null;
        if (i != 0) {
            if (i == 1) {
                screenSession2 = (ScreenSession) c14691.L$2;
                jsonObject = (JsonObject) c14691.L$1;
                agentTool2 = (AgentTool) c14691.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pair = (Pair) c14691.L$4;
                effectProbe = (ScreenSession.EffectProbe) c14691.L$3;
                screenSession3 = (ScreenSession) c14691.L$2;
                jsonObject3 = (JsonObject) c14691.L$1;
                agentTool3 = (AgentTool) c14691.L$0;
                ResultKt.throwOnFailure(obj);
            }
            byte[] bArr = (byte[]) obj;
            JsonObject jsonObjectGateArgs = this.gateView.gateArgs(screenSession3, agentTool3.getVerb(), jsonObject3);
            screenSnapshotSnapshotFor = this.gateView.snapshotFor(screenSession3, jsonObject3);
            if (screenSnapshotSnapshotFor == null) {
                if (effectProbe != null) {
                    screenSnapshotSnapshotFor = effectProbe.getBefore();
                } else {
                    screenSnapshotSnapshotFor = null;
                }
            }
            if (pair != null || (first = pair.getFirst()) == null) {
                if (screenSnapshotSnapshotFor != null || (elements = screenSnapshotSnapshotFor.getElements()) == null) {
                    first = null;
                } else {
                    Iterator<T> it = elements.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((UiElement) next).getRef(), EvidenceLogKt.argStr(jsonObject3, "ref")));
                    first = (UiElement) next;
                }
            }
            PlaybackCapture playbackCapture2 = new PlaybackCapture(bArr, null, PlaybackMark.INSTANCE.of(agentTool3.getVerb(), jsonObjectGateArgs, first, screenSnapshotSnapshotFor));
            pairEffectTarget = pair;
            playbackCapture = playbackCapture2;
            screenSession = screenSession3;
            return new Prep(screenSession, effectProbe, pairEffectTarget, playbackCapture);
        }
        ResultKt.throwOnFailure(obj);
        ScreenSession session = getSession();
        this.gateView.setCapture((getCaptureTargets() && agentTool.getRoutable()) ? this.gateView.captureTarget(session, agentTool.getVerb(), jsonObject) : null);
        if (agentTool.getReportsEffect()) {
            String strArgStr = EvidenceLogKt.argStr(jsonObject, "snapshotId");
            c14691.L$0 = agentTool;
            c14691.L$1 = jsonObject;
            c14691.L$2 = session;
            c14691.label = 1;
            Object objProbe = session.probe(strArgStr, c14691);
            if (objProbe == coroutine_suspended) {
                return coroutine_suspended;
            }
            agentTool2 = agentTool;
            screenSession2 = session;
            obj = objProbe;
        } else {
            screenSession = session;
            jsonObject2 = jsonObject;
            effectProbe = null;
        }
        if (effectProbe != null) {
            pairEffectTarget = effectTarget(screenSession, agentTool.getVerb(), jsonObject2, effectProbe.getBefore());
        } else {
            pairEffectTarget = null;
        }
        if (this.config.getRecordFrames() && AgentToolKt.getWritesScreen(agentTool)) {
            c14691.L$0 = agentTool;
            c14691.L$1 = jsonObject2;
            c14691.L$2 = screenSession;
            c14691.L$3 = effectProbe;
            c14691.L$4 = pairEffectTarget;
            c14691.label = 2;
            objPlaybackFrame = screenSession.playbackFrame(c14691);
            if (objPlaybackFrame == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSession3 = screenSession;
            jsonObject3 = jsonObject2;
            obj = objPlaybackFrame;
            agentTool3 = agentTool;
            pair = pairEffectTarget;
            byte[] bArr2 = (byte[]) obj;
            JsonObject jsonObjectGateArgs2 = this.gateView.gateArgs(screenSession3, agentTool3.getVerb(), jsonObject3);
            screenSnapshotSnapshotFor = this.gateView.snapshotFor(screenSession3, jsonObject3);
            if (screenSnapshotSnapshotFor == null) {
                if (effectProbe != null) {
                    screenSnapshotSnapshotFor = effectProbe.getBefore();
                } else {
                    screenSnapshotSnapshotFor = null;
                }
            }
            if (pair != null) {
                if (screenSnapshotSnapshotFor != null) {
                    first = null;
                } else {
                    first = null;
                }
            } else if (screenSnapshotSnapshotFor != null) {
                first = null;
            } else {
                first = null;
            }
            PlaybackCapture playbackCapture3 = new PlaybackCapture(bArr2, null, PlaybackMark.INSTANCE.of(agentTool3.getVerb(), jsonObjectGateArgs2, first, screenSnapshotSnapshotFor));
            pairEffectTarget = pair;
            playbackCapture = playbackCapture3;
            screenSession = screenSession3;
        }
        return new Prep(screenSession, effectProbe, pairEffectTarget, playbackCapture);
        ScreenSession.EffectProbe effectProbe2 = (ScreenSession.EffectProbe) obj;
        AgentTool agentTool4 = agentTool2;
        screenSession = screenSession2;
        agentTool = agentTool4;
        jsonObject2 = jsonObject;
        effectProbe = effectProbe2;
        if (effectProbe != null) {
            pairEffectTarget = effectTarget(screenSession, agentTool.getVerb(), jsonObject2, effectProbe.getBefore());
        } else {
            pairEffectTarget = null;
        }
        if (this.config.getRecordFrames()) {
            c14691.L$0 = agentTool;
            c14691.L$1 = jsonObject2;
            c14691.L$2 = screenSession;
            c14691.L$3 = effectProbe;
            c14691.L$4 = pairEffectTarget;
            c14691.label = 2;
            objPlaybackFrame = screenSession.playbackFrame(c14691);
            if (objPlaybackFrame == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSession3 = screenSession;
            jsonObject3 = jsonObject2;
            obj = objPlaybackFrame;
            agentTool3 = agentTool;
            pair = pairEffectTarget;
            byte[] bArr3 = (byte[]) obj;
            JsonObject jsonObjectGateArgs3 = this.gateView.gateArgs(screenSession3, agentTool3.getVerb(), jsonObject3);
            screenSnapshotSnapshotFor = this.gateView.snapshotFor(screenSession3, jsonObject3);
            if (screenSnapshotSnapshotFor == null) {
                if (effectProbe != null) {
                    screenSnapshotSnapshotFor = effectProbe.getBefore();
                } else {
                    screenSnapshotSnapshotFor = null;
                }
            }
            if (pair != null) {
                if (screenSnapshotSnapshotFor != null) {
                    first = null;
                } else {
                    first = null;
                }
            } else if (screenSnapshotSnapshotFor != null) {
                first = null;
            } else {
                first = null;
            }
            PlaybackCapture playbackCapture4 = new PlaybackCapture(bArr3, null, PlaybackMark.INSTANCE.of(agentTool3.getVerb(), jsonObjectGateArgs3, first, screenSnapshotSnapshotFor));
            pairEffectTarget = pair;
            playbackCapture = playbackCapture4;
            screenSession = screenSession3;
        }
        return new Prep(screenSession, effectProbe, pairEffectTarget, playbackCapture);
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public void skip() {
        this.gateView.setCapture(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:107:0x034e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0359  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x021e  */
    /* JADX WARN: Code duplicated, block: B:70:0x023c  */
    /* JADX WARN: Code duplicated, block: B:72:0x024c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0257  */
    /* JADX WARN: Code duplicated, block: B:74:0x0259  */
    /* JADX WARN: Code duplicated, block: B:76:0x025f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0265  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0271  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:88:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:94:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0304  */
    /* JADX WARN: Code duplicated, block: B:98:0x0311  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, com.wangzan101.mika.core.tool.ToolExecution] */
    /* JADX WARN: Type inference failed for: r3v36, types: [T, com.wangzan101.mika.core.tool.ToolExecution] */
    public final Object finish(AgentTool agentTool, JsonObject jsonObject, Prep prep, ToolExecution toolExecution, boolean z, Continuation<? super ToolExecution> continuation) throws Exception {
        C14681 c14681;
        ScreenSession session;
        int reads;
        Ref.ObjectRef objectRef;
        boolean zAreEqual;
        AgentTool agentTool2;
        JsonObject jsonObject2;
        Prep prep2;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        int i;
        T t;
        ScreenSession screenSession;
        int i2;
        boolean z2;
        AgentTool agentTool3;
        JsonObject jsonObject3;
        Prep prep3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        Prep prep4;
        int i3;
        T t2;
        AgentTool agentTool4;
        JsonObject jsonObject4;
        ScreenSession screenSession2;
        ScreenSession.EffectProbe probe;
        ScreenSession.EffectProbe effectProbe;
        ScreenSession screenSession3;
        Ref.ObjectRef objectRef6;
        AgentTool agentTool5;
        Prep prep5;
        ScreenSession screenSession4;
        Ref.ObjectRef objectRef7;
        Ref.ObjectRef objectRef8;
        ScreenSession.EffectProbe effectProbe2;
        boolean z3;
        T t3;
        ToolExecution toolExecution2;
        PlaybackCapture playback;
        byte[] before;
        byte[] frame;
        long j;
        long j2;
        ToolExecution toolExecution3;
        Prep prep6;
        Ref.ObjectRef objectRef9;
        Object obj;
        boolean z4;
        ScreenSnapshot before2;
        String packageName;
        Pair pair;
        String strOf;
        PlaybackMark mark;
        PlaybackCapture playback2;
        if (continuation instanceof C14681) {
            c14681 = (C14681) continuation;
            if ((c14681.label & Integer.MIN_VALUE) != 0) {
                c14681.label -= Integer.MIN_VALUE;
            } else {
                c14681 = new C14681(continuation);
            }
        } else {
            c14681 = new C14681(continuation);
        }
        Object obj2 = c14681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c14681.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj2);
            session = prep.getSession();
            session.probeDone();
            reads = session.getReads();
            objectRef = new Ref.ObjectRef();
            objectRef.element = toolExecution;
            zAreEqual = Intrinsics.areEqual(((ToolExecution) objectRef.element).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
            if (z && agentTool.getShowsScreenAfter() && zAreEqual) {
                ToolExecution toolExecution4 = (ToolExecution) objectRef.element;
                agentTool2 = agentTool;
                c14681.L$0 = agentTool2;
                jsonObject2 = jsonObject;
                c14681.L$1 = jsonObject2;
                prep2 = prep;
                c14681.L$2 = prep2;
                c14681.L$3 = session;
                c14681.L$4 = objectRef;
                c14681.L$5 = objectRef;
                c14681.I$0 = reads;
                c14681.Z$0 = zAreEqual;
                c14681.label = 1;
                Object objWithScreen = session.withScreen(toolExecution4, c14681);
                if (objWithScreen == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef3 = objectRef;
                i = reads;
                t = objWithScreen;
            } else {
                agentTool2 = agentTool;
                jsonObject2 = jsonObject;
                prep2 = prep;
                objectRef2 = objectRef;
            }
            screenSession = session;
            if (agentTool2.getShowsScreenAfter() || !zAreEqual || this.config.getAdaptiveVision() || !((ToolExecution) objectRef2.element).getImages().isEmpty() || ((ToolExecution) objectRef2.element).getContent().containsKey((Object) "screen")) {
                i2 = reads;
                z2 = zAreEqual;
                agentTool3 = agentTool2;
                jsonObject3 = jsonObject2;
                prep3 = prep2;
                objectRef4 = objectRef2;
            } else {
                ToolExecution toolExecution5 = (ToolExecution) objectRef2.element;
                c14681.L$0 = agentTool2;
                c14681.L$1 = jsonObject2;
                c14681.L$2 = prep2;
                c14681.L$3 = screenSession;
                c14681.L$4 = objectRef2;
                c14681.L$5 = objectRef2;
                c14681.I$0 = reads;
                c14681.Z$0 = zAreEqual;
                c14681.label = 2;
                Object objWithFrame = screenSession.withFrame(toolExecution5, c14681);
                if (objWithFrame == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef5 = objectRef2;
                prep4 = prep2;
                i3 = reads;
                t2 = objWithFrame;
                JsonObject jsonObject5 = jsonObject2;
                agentTool4 = agentTool2;
                jsonObject4 = jsonObject5;
                objectRef2.element = t2;
                z2 = zAreEqual;
                objectRef4 = objectRef5;
                jsonObject3 = jsonObject4;
                i2 = i3;
                prep3 = prep4;
                agentTool3 = agentTool4;
            }
            screenSession2 = screenSession;
            probe = prep3.getProbe();
            Pair<UiElement, List<Integer>> aimed = prep3.getAimed();
            if (z2) {
            }
            effectProbe = probe;
            screenSession3 = screenSession2;
            objectRef6 = objectRef4;
            agentTool5 = agentTool3;
            prep5 = prep3;
            if (z2) {
                if (before2.getWeb() != null) {
                    strOf = UrlHost.INSTANCE.of(before2.getWeb().getUrl());
                    if (strOf != null) {
                        pair = TuplesKt.to("actionSite", JsonElementKt.JsonPrimitive(strOf));
                    } else {
                        pair = null;
                    }
                } else {
                    packageName = before2.getPackageName();
                    if (packageName == null) {
                        packageName = before2.getUnreadableApp();
                    }
                    if (packageName != null) {
                        pair = TuplesKt.to("actionApp", JsonElementKt.JsonPrimitive(packageName));
                    } else {
                        pair = null;
                    }
                }
                if (pair != null) {
                    objectRef6.element = ToolExecution.with$default((ToolExecution) objectRef6.element, null, null, null, null, new JsonObject(MapsKt.plus(((ToolExecution) objectRef6.element).getRecord(), pair)), null, null, null, null, 0L, null, null, 4079, null);
                }
            }
            if (AgentToolKt.getWritesScreen(agentTool5)) {
                screenSession3.clearLocated();
            }
            if (this.config.getRecordFrames()) {
                toolExecution2 = (ToolExecution) objectRef6.element;
                playback = prep5.getPlayback();
                if (playback != null) {
                    before = playback.getBefore();
                } else {
                    before = null;
                }
                frame = ((ToolExecution) objectRef6.element).getFrame();
                j = 0;
                if (frame == null) {
                }
                j2 = 0;
                toolExecution3 = toolExecution2;
                prep6 = prep5;
                objectRef9 = objectRef6;
                if (z2) {
                    mark = null;
                } else {
                    mark = null;
                }
                objectRef6.element = ToolExecution.with$default(toolExecution3, null, null, null, null, null, null, null, null, null, j2, null, new PlaybackCapture(before, frame, mark), 2047, null);
                objectRef6 = objectRef9;
            }
            return objectRef6.element;
        }
        if (i4 == 1) {
            zAreEqual = c14681.Z$0;
            i = c14681.I$0;
            objectRef = (Ref.ObjectRef) c14681.L$5;
            objectRef3 = (Ref.ObjectRef) c14681.L$4;
            session = (ScreenSession) c14681.L$3;
            Prep prep7 = (Prep) c14681.L$2;
            jsonObject2 = (JsonObject) c14681.L$1;
            AgentTool agentTool6 = (AgentTool) c14681.L$0;
            ResultKt.throwOnFailure(obj2);
            prep2 = prep7;
            agentTool2 = agentTool6;
            t = obj2;
        } else {
            if (i4 == 2) {
                zAreEqual = c14681.Z$0;
                i3 = c14681.I$0;
                objectRef2 = (Ref.ObjectRef) c14681.L$5;
                objectRef5 = (Ref.ObjectRef) c14681.L$4;
                screenSession = (ScreenSession) c14681.L$3;
                prep4 = (Prep) c14681.L$2;
                jsonObject4 = (JsonObject) c14681.L$1;
                agentTool4 = (AgentTool) c14681.L$0;
                ResultKt.throwOnFailure(obj2);
                t2 = obj2;
                objectRef2.element = t2;
                z2 = zAreEqual;
                objectRef4 = objectRef5;
                jsonObject3 = jsonObject4;
                i2 = i3;
                prep3 = prep4;
                agentTool3 = agentTool4;
                screenSession2 = screenSession;
                probe = prep3.getProbe();
                Pair<UiElement, List<Integer>> aimed2 = prep3.getAimed();
                if (z2 || probe == null || aimed2 == null) {
                    effectProbe = probe;
                    screenSession3 = screenSession2;
                    objectRef6 = objectRef4;
                    agentTool5 = agentTool3;
                    prep5 = prep3;
                } else {
                    String strArgStr = agentTool3.getVerb() == Verb.TypeText ? EvidenceLogKt.argStr(jsonObject3, "text") : null;
                    ToolExecution toolExecution6 = (ToolExecution) objectRef4.element;
                    Verb verb = agentTool3.getVerb();
                    UiElement first = aimed2.getFirst();
                    List<Integer> second = aimed2.getSecond();
                    c14681.L$0 = agentTool3;
                    c14681.L$1 = prep3;
                    c14681.L$2 = screenSession2;
                    c14681.L$3 = objectRef4;
                    c14681.L$4 = probe;
                    c14681.L$5 = objectRef4;
                    c14681.Z$0 = z2;
                    c14681.label = 3;
                    AgentTool agentTool7 = agentTool3;
                    Prep prep8 = prep3;
                    Object objWithEffect = screenSession2.withEffect(toolExecution6, probe, verb, i2, first, second, strArgStr, c14681);
                    if (objWithEffect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    screenSession4 = screenSession2;
                    objectRef7 = objectRef4;
                    objectRef8 = objectRef7;
                    effectProbe2 = probe;
                    agentTool5 = agentTool7;
                    prep5 = prep8;
                    z3 = z2;
                    t3 = objWithEffect;
                    objectRef7.element = t3;
                    z2 = z3;
                    effectProbe = effectProbe2;
                    screenSession3 = screenSession4;
                    objectRef6 = objectRef8;
                }
                if (z2) {
                    if (before2.getWeb() != null) {
                        strOf = UrlHost.INSTANCE.of(before2.getWeb().getUrl());
                        if (strOf != null) {
                            pair = TuplesKt.to("actionSite", JsonElementKt.JsonPrimitive(strOf));
                        } else {
                            pair = null;
                        }
                    } else {
                        packageName = before2.getPackageName();
                        if (packageName == null) {
                            packageName = before2.getUnreadableApp();
                        }
                        if (packageName != null) {
                            pair = TuplesKt.to("actionApp", JsonElementKt.JsonPrimitive(packageName));
                        } else {
                            pair = null;
                        }
                    }
                    if (pair != null) {
                        objectRef6.element = ToolExecution.with$default((ToolExecution) objectRef6.element, null, null, null, null, new JsonObject(MapsKt.plus(((ToolExecution) objectRef6.element).getRecord(), pair)), null, null, null, null, 0L, null, null, 4079, null);
                    }
                }
                if (AgentToolKt.getWritesScreen(agentTool5)) {
                    screenSession3.clearLocated();
                }
                if (this.config.getRecordFrames()) {
                    toolExecution2 = (ToolExecution) objectRef6.element;
                    playback = prep5.getPlayback();
                    if (playback != null) {
                        before = playback.getBefore();
                    } else {
                        before = null;
                    }
                    frame = ((ToolExecution) objectRef6.element).getFrame();
                    j = 0;
                    if (frame == null) {
                    }
                    j2 = 0;
                    toolExecution3 = toolExecution2;
                    prep6 = prep5;
                    objectRef9 = objectRef6;
                    if (z2) {
                        mark = null;
                    } else {
                        mark = null;
                    }
                    objectRef6.element = ToolExecution.with$default(toolExecution3, null, null, null, null, null, null, null, null, null, j2, null, new PlaybackCapture(before, frame, mark), 2047, null);
                    objectRef6 = objectRef9;
                }
                return objectRef6.element;
            }
            if (i4 == 3) {
                z3 = c14681.Z$0;
                objectRef7 = (Ref.ObjectRef) c14681.L$5;
                effectProbe2 = (ScreenSession.EffectProbe) c14681.L$4;
                objectRef8 = (Ref.ObjectRef) c14681.L$3;
                screenSession4 = (ScreenSession) c14681.L$2;
                prep5 = (Prep) c14681.L$1;
                agentTool5 = (AgentTool) c14681.L$0;
                ResultKt.throwOnFailure(obj2);
                t3 = obj2;
                objectRef7.element = t3;
                z2 = z3;
                effectProbe = effectProbe2;
                screenSession3 = screenSession4;
                objectRef6 = objectRef8;
                if (z2 && agentTool5.getVerb() != Verb.LaunchApp && agentTool5.getVerb() != Verb.Navigate && effectProbe != null && (before2 = effectProbe.getBefore()) != null) {
                    if (before2.getWeb() != null) {
                        strOf = UrlHost.INSTANCE.of(before2.getWeb().getUrl());
                        if (strOf != null) {
                            pair = TuplesKt.to("actionSite", JsonElementKt.JsonPrimitive(strOf));
                        } else {
                            pair = null;
                        }
                    } else {
                        packageName = before2.getPackageName();
                        if (packageName == null) {
                            packageName = before2.getUnreadableApp();
                        }
                        if (packageName != null) {
                            pair = TuplesKt.to("actionApp", JsonElementKt.JsonPrimitive(packageName));
                        } else {
                            pair = null;
                        }
                    }
                    if (pair != null) {
                        objectRef6.element = ToolExecution.with$default((ToolExecution) objectRef6.element, null, null, null, null, new JsonObject(MapsKt.plus(((ToolExecution) objectRef6.element).getRecord(), pair)), null, null, null, null, 0L, null, null, 4079, null);
                    }
                }
                if (AgentToolKt.getWritesScreen(agentTool5) && !Intrinsics.areEqual(((ToolExecution) objectRef6.element).getContent().get((Object) "error"), JsonElementKt.JsonPrimitive("invalid_arguments"))) {
                    screenSession3.clearLocated();
                }
                if (this.config.getRecordFrames() && AgentToolKt.getWritesScreen(agentTool5) && !Intrinsics.areEqual(((ToolExecution) objectRef6.element).getContent().get((Object) "error"), JsonElementKt.JsonPrimitive("invalid_arguments"))) {
                    toolExecution2 = (ToolExecution) objectRef6.element;
                    playback = prep5.getPlayback();
                    if (playback != null) {
                        before = playback.getBefore();
                    } else {
                        before = null;
                    }
                    frame = ((ToolExecution) objectRef6.element).getFrame();
                    j = 0;
                    if (frame == null || (frame = ((ToolExecution) objectRef6.element).getImage()) != null) {
                        j2 = 0;
                        toolExecution3 = toolExecution2;
                        prep6 = prep5;
                        objectRef9 = objectRef6;
                    } else {
                        c14681.L$0 = prep5;
                        c14681.L$1 = objectRef6;
                        c14681.L$2 = objectRef6;
                        c14681.L$3 = toolExecution2;
                        c14681.L$4 = before;
                        c14681.L$5 = null;
                        c14681.Z$0 = z2;
                        c14681.J$0 = 0L;
                        c14681.label = 4;
                        Object objPlaybackFrame = screenSession3.playbackFrame(c14681);
                        if (objPlaybackFrame == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        prep6 = prep5;
                        objectRef9 = objectRef6;
                        boolean z5 = z2;
                        obj = objPlaybackFrame;
                        z4 = z5;
                    }
                    if (z2 || (playback2 = prep6.getPlayback()) == null) {
                        mark = null;
                    } else {
                        mark = playback2.getMark();
                    }
                    objectRef6.element = ToolExecution.with$default(toolExecution3, null, null, null, null, null, null, null, null, null, j2, null, new PlaybackCapture(before, frame, mark), 2047, null);
                    objectRef6 = objectRef9;
                }
                return objectRef6.element;
            }
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c14681.J$0;
            z4 = c14681.Z$0;
            before = (byte[]) c14681.L$4;
            toolExecution2 = (ToolExecution) c14681.L$3;
            objectRef6 = (Ref.ObjectRef) c14681.L$2;
            objectRef9 = (Ref.ObjectRef) c14681.L$1;
            prep6 = (Prep) c14681.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = obj2;
        }
        byte[] bArr = (byte[]) obj;
        j2 = j;
        toolExecution3 = toolExecution2;
        z2 = z4;
        frame = bArr;
        if (z2) {
            mark = null;
        } else {
            mark = null;
        }
        objectRef6.element = ToolExecution.with$default(toolExecution3, null, null, null, null, null, null, null, null, null, j2, null, new PlaybackCapture(before, frame, mark), 2047, null);
        objectRef6 = objectRef9;
        return objectRef6.element;
        objectRef.element = t;
        reads = i;
        objectRef2 = objectRef3;
        screenSession = session;
        if (agentTool2.getShowsScreenAfter()) {
        }
        i2 = reads;
        z2 = zAreEqual;
        agentTool3 = agentTool2;
        jsonObject3 = jsonObject2;
        prep3 = prep2;
        objectRef4 = objectRef2;
        screenSession2 = screenSession;
        probe = prep3.getProbe();
        Pair<UiElement, List<Integer>> aimed3 = prep3.getAimed();
        if (z2) {
        }
        effectProbe = probe;
        screenSession3 = screenSession2;
        objectRef6 = objectRef4;
        agentTool5 = agentTool3;
        prep5 = prep3;
        if (z2) {
            if (before2.getWeb() != null) {
                strOf = UrlHost.INSTANCE.of(before2.getWeb().getUrl());
                if (strOf != null) {
                    pair = TuplesKt.to("actionSite", JsonElementKt.JsonPrimitive(strOf));
                } else {
                    pair = null;
                }
            } else {
                packageName = before2.getPackageName();
                if (packageName == null) {
                    packageName = before2.getUnreadableApp();
                }
                if (packageName != null) {
                    pair = TuplesKt.to("actionApp", JsonElementKt.JsonPrimitive(packageName));
                } else {
                    pair = null;
                }
            }
            if (pair != null) {
                objectRef6.element = ToolExecution.with$default((ToolExecution) objectRef6.element, null, null, null, null, new JsonObject(MapsKt.plus(((ToolExecution) objectRef6.element).getRecord(), pair)), null, null, null, null, 0L, null, null, 4079, null);
            }
        }
        if (AgentToolKt.getWritesScreen(agentTool5)) {
            screenSession3.clearLocated();
        }
        if (this.config.getRecordFrames()) {
            toolExecution2 = (ToolExecution) objectRef6.element;
            playback = prep5.getPlayback();
            if (playback != null) {
                before = playback.getBefore();
            } else {
                before = null;
            }
            frame = ((ToolExecution) objectRef6.element).getFrame();
            j = 0;
            if (frame == null) {
            }
            j2 = 0;
            toolExecution3 = toolExecution2;
            prep6 = prep5;
            objectRef9 = objectRef6;
            if (z2) {
                mark = null;
            } else {
                mark = null;
            }
            objectRef6.element = ToolExecution.with$default(toolExecution3, null, null, null, null, null, null, null, null, null, j2, null, new PlaybackCapture(before, frame, mark), 2047, null);
            objectRef6 = objectRef9;
        }
        return objectRef6.element;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    private final Pair<UiElement, List<Integer>> effectTarget(ScreenSession session, Verb verb, JsonObject o, ScreenSnapshot before) {
        List<UiElement> elements;
        Object next;
        UiElement uiElement;
        Pair pair;
        List<Integer> bounds;
        List<UiElement> elements2;
        Object next2;
        String strArgStr = EvidenceLogKt.argStr(o, "ref");
        List<Integer> listListOf = null;
        if (strArgStr == null || ArgsKt.getLOCATED_REF().matches(strArgStr)) {
            strArgStr = null;
        }
        if (strArgStr != null) {
            ScreenSnapshot screenSnapshotSnapshotFor = this.gateView.snapshotFor(session, o);
            if (screenSnapshotSnapshotFor == null || (elements2 = screenSnapshotSnapshotFor.getElements()) == null) {
                uiElement = null;
            } else {
                Iterator<T> it = elements2.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!Intrinsics.areEqual(((UiElement) next2).getRef(), strArgStr));
                uiElement = (UiElement) next2;
            }
        } else if ((verb != Verb.TypeText && verb != Verb.ClearText) || before == null || (elements = before.getElements()) == null) {
            uiElement = null;
        } else {
            Iterator<T> it2 = elements.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                UiElement uiElement2 = (UiElement) next;
                if (uiElement2.getFocused() && uiElement2.getEditable()) {
                    break;
                }
            }
            uiElement = (UiElement) next;
        }
        JsonObject jsonObjectGateArgs = this.gateView.gateArgs(session, verb, o);
        Integer numEffectTarget$num = effectTarget$num(jsonObjectGateArgs, "x");
        if (numEffectTarget$num != null) {
            int iIntValue = numEffectTarget$num.intValue();
            Integer numEffectTarget$num2 = effectTarget$num(jsonObjectGateArgs, "y");
            if (numEffectTarget$num2 != null) {
                pair = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(numEffectTarget$num2.intValue()));
            } else {
                pair = null;
            }
        } else {
            pair = null;
        }
        if (uiElement != null && (bounds = uiElement.getBounds()) != null) {
            if (bounds.size() != 4) {
                bounds = null;
            }
            if (bounds != null) {
                listListOf = bounds;
            } else if (pair != null) {
                int iIntValue2 = ((Number) pair.component1()).intValue();
                int iIntValue3 = ((Number) pair.component2()).intValue();
                listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(RangesKt.coerceAtLeast(iIntValue2 - 60, 0)), Integer.valueOf(RangesKt.coerceAtLeast(iIntValue3 - 60, 0)), Integer.valueOf(RangesKt.coerceAtMost(iIntValue2 + 60, 999)), Integer.valueOf(RangesKt.coerceAtMost(iIntValue3 + 60, 999))});
            }
        } else if (pair != null) {
            int iIntValue4 = ((Number) pair.component1()).intValue();
            int iIntValue5 = ((Number) pair.component2()).intValue();
            listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(RangesKt.coerceAtLeast(iIntValue4 - 60, 0)), Integer.valueOf(RangesKt.coerceAtLeast(iIntValue5 - 60, 0)), Integer.valueOf(RangesKt.coerceAtMost(iIntValue4 + 60, 999)), Integer.valueOf(RangesKt.coerceAtMost(iIntValue5 + 60, 999))});
        }
        return TuplesKt.to(uiElement, listListOf);
    }

    private static final Integer effectTarget$num(JsonObject jsonObject, String str) {
        String content;
        Double doubleOrNull;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(content)) == null) {
            return null;
        }
        return Integer.valueOf((int) doubleOrNull.doubleValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object described(AgentTool agentTool, JsonObject jsonObject, Continuation<? super Described> continuation) throws Exception {
        C14671 c14671;
        final Verb verb;
        ScreenSession screenSession;
        String strArgStr;
        Object next;
        String str;
        JsonObject jsonObject2;
        String str2;
        String string;
        final ScreenSnapshot screenSnapshot;
        String str3;
        JsonObject jsonObject3 = jsonObject;
        if (continuation instanceof C14671) {
            c14671 = (C14671) continuation;
            if ((c14671.label & Integer.MIN_VALUE) != 0) {
                c14671.label -= Integer.MIN_VALUE;
            } else {
                c14671 = new C14671(continuation);
            }
        } else {
            c14671 = new C14671(continuation);
        }
        C14671 c14672 = c14671;
        Object objSnapshot = c14672.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14672.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    str2 = (String) c14672.L$4;
                    strArgStr = (String) c14672.L$3;
                    screenSession = (ScreenSession) c14672.L$2;
                    verb = (Verb) c14672.L$1;
                    jsonObject2 = (JsonObject) c14672.L$0;
                    try {
                        ResultKt.throwOnFailure(objSnapshot);
                    } catch (Exception e) {
                        e = e;
                        str = str2;
                        jsonObject3 = jsonObject2;
                        AppAccessFallbackKt.rethrowAppAccess(e);
                        jsonObject2 = jsonObject3;
                        screenSnapshot = null;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objSnapshot);
                }
                return (Described) objSnapshot;
            }
            ResultKt.throwOnFailure(objSnapshot);
            verb = agentTool != null ? agentTool.getVerb() : null;
            if (verb != Verb.Tap && verb != Verb.TypeText) {
                return null;
            }
            String capability = agentTool.getCapability();
            if (capability == null || (screenSession = this.sessions.get(capability)) == null) {
                return null;
            }
            strArgStr = EvidenceLogKt.argStr(jsonObject3, InterfacesKt.DESCRIBED_ELEMENT);
            if (strArgStr == null) {
                if (jsonObject3.containsKey((Object) InterfacesKt.DESCRIBED_ROLE)) {
                    return new Described.Failed(ToolResultsKt.fail$default("invalid_arguments", "role: only used together with element", false, 4, null));
                }
                return null;
            }
            Iterator it = InterfacesKt.DESCRIBED_CONFLICTS.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!jsonObject3.containsKey(next));
            String str4 = (String) next;
            if (str4 != null) {
                return new Described.Failed(ToolResultsKt.fail$default("invalid_arguments", "element: give either element or " + str4 + ", not both", false, 4, null));
            }
            String strArgStr2 = EvidenceLogKt.argStr(jsonObject3, InterfacesKt.DESCRIBED_ROLE);
            if (strArgStr2 == null || (string = StringsKt.trim((CharSequence) strArgStr2).toString()) == null) {
                str = null;
            } else {
                String str5 = string;
                if (str5.length() == 0) {
                    str5 = null;
                }
                str = str5;
            }
            try {
                c14672.L$0 = jsonObject3;
                c14672.L$1 = verb;
                c14672.L$2 = screenSession;
                c14672.L$3 = strArgStr;
                c14672.L$4 = str;
                c14672.label = 1;
                objSnapshot = screenSession.snapshot(true, c14672);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jsonObject2 = jsonObject3;
                str2 = str;
            } catch (Exception e2) {
                e = e2;
                AppAccessFallbackKt.rethrowAppAccess(e);
                jsonObject2 = jsonObject3;
                screenSnapshot = null;
            }
            screenSnapshot = (ScreenSnapshot) objSnapshot;
            str = str2;
            ScreenSession screenSession2 = screenSession;
            if (screenSnapshot == null) {
                return new Described.Failed(ToolResultsKt.fail$default("screen_unavailable", Feedback.INSTANCE.get("screen_unavailable"), false, 4, null));
            }
            WebInfo web = screenSnapshot.getWeb();
            if ((web != null ? web.getDialog() : null) != null) {
                screenSession2.clearPrimed();
                return new Described.Failed(ToolResultsKt.failCode(WebPortKt.DIALOG_OPEN));
            }
            String olVar = screenSession2.getSurface().getFamily().tool("observe");
            String strTake = StringsKt.take(StringsKt.trim((CharSequence) strArgStr).toString(), 80);
            DescribedMatch describedMatchMatch = DescribedTarget.INSTANCE.match(screenSnapshot.getElements(), new ElementQuery(strArgStr, str, verb == Verb.TypeText));
            boolean z = describedMatchMatch instanceof DescribedMatch.Found;
            if (!z) {
                screenSession2.clearPrimed();
            }
            if (!z) {
                if (describedMatchMatch instanceof DescribedMatch.Ambiguous) {
                    DescribedMatch.Ambiguous ambiguous = (DescribedMatch.Ambiguous) describedMatchMatch;
                    return new Described.Failed(ToolResultsKt.fail$default("element_ambiguous", Feedback.INSTANCE.format("described.ambiguous", TuplesKt.to("text", strTake), TuplesKt.to("count", Boxing.boxInt(ambiguous.getCandidates().size())), TuplesKt.to("snapshot", screenSnapshot.getSnapshotId()), TuplesKt.to("candidates", CollectionsKt.joinToString$default(CollectionsKt.take(ambiguous.getCandidates(), 6), "; ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.Interfaces$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Interfaces.described$lambda$26(screenSnapshot, verb, (UiElement) obj);
                        }
                    }, 30, null))), false, 4, null));
                }
                if (!Intrinsics.areEqual(describedMatchMatch, DescribedMatch.None.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                Locator locator = screenSession2.getLocator();
                DescribedMatch describedMatchMatch2 = DescribedTarget.INSTANCE.match(screenSnapshot.getElements(), new ElementQuery(strArgStr, str, false, 4, null));
                DescribedMatch.Found found = describedMatchMatch2 instanceof DescribedMatch.Found ? (DescribedMatch.Found) describedMatchMatch2 : null;
                boolean z2 = (found == null || !found.getExact() || StringsKt.endsWith(found.getElement().getRole(), "Button", true)) ? false : true;
                if (verb != Verb.TypeText || locator == null || (!screenSession2.treeBlind(screenSnapshot) && !z2)) {
                    Feedback feedback = Feedback.INSTANCE;
                    Pair<String, ? extends Object>[] pairArr = new Pair[3];
                    pairArr[0] = TuplesKt.to("text", strTake);
                    if (str == null || (str3 = " with role " + str) == null) {
                        str3 = "";
                    }
                    pairArr[1] = TuplesKt.to(InterfacesKt.DESCRIBED_ROLE, str3);
                    pairArr[2] = TuplesKt.to("observe", olVar);
                    return new Described.Failed(ToolResultsKt.fail$default("element_not_found", feedback.format("described.none", pairArr), false, 4, null));
                }
                c14672.L$0 = null;
                c14672.L$1 = null;
                c14672.L$2 = null;
                c14672.L$3 = null;
                c14672.L$4 = null;
                c14672.label = 2;
                objSnapshot = bySight(screenSession2, locator, jsonObject2, strTake, c14672);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (Described) objSnapshot;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, JsonElement> entry : jsonObject2.entrySet()) {
                String key = entry.getKey();
                if (!Intrinsics.areEqual(key, InterfacesKt.DESCRIBED_ELEMENT) && !Intrinsics.areEqual(key, InterfacesKt.DESCRIBED_ROLE)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            DescribedMatch.Found found2 = (DescribedMatch.Found) describedMatchMatch;
            return new Described.Resolved(new JsonObject(MapsKt.plus(linkedHashMap, MapsKt.mapOf(TuplesKt.to("ref", JsonElementKt.JsonPrimitive(found2.getElement().getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(screenSnapshot.getSnapshotId()))))), found2.getElement(), found2.getExact() ? null : new JsonObject(MapsKt.mapOf(TuplesKt.to("resolvedFrom", JsonElementKt.JsonPrimitive(strTake)), TuplesKt.to("matched", JsonElementKt.JsonPrimitive(StringsKt.take(found2.getElement().getName(), 80))), TuplesKt.to("matchedRef", JsonElementKt.JsonPrimitive(found2.getElement().getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(screenSnapshot.getSnapshotId())))));
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence described$lambda$26(ScreenSnapshot screenSnapshot, Verb verb, UiElement e) {
        String str;
        Intrinsics.checkNotNullParameter(e, "e");
        String strNeighbour = DescribedTarget.INSTANCE.neighbour(e, screenSnapshot.getElements());
        if (strNeighbour != null) {
            str = " near 「" + StringsKt.take(strNeighbour, 30) + "」";
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String str2 = DescribedTarget.INSTANCE.usable(e, verb == Verb.TypeText) ? "" : " (not actionable)";
        return e.getRef() + StringUtils.SPACE + e.getRole() + " 「" + StringsKt.take(e.getName(), 40) + "」 at " + e.getBounds() + str + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object bySight(ScreenSession screenSession, Locator locator, JsonObject jsonObject, String str, Continuation<? super Described> continuation) throws IOException {
        C14661 c14661;
        if (continuation instanceof C14661) {
            c14661 = (C14661) continuation;
            if ((c14661.label & Integer.MIN_VALUE) != 0) {
                c14661.label -= Integer.MIN_VALUE;
            } else {
                c14661 = new C14661(continuation);
            }
        } else {
            c14661 = new C14661(continuation);
        }
        Object objLocate = c14661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14661.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLocate);
            c14661.L$0 = screenSession;
            c14661.L$1 = jsonObject;
            c14661.L$2 = str;
            c14661.label = 1;
            objLocate = locator.locate(str, null, c14661);
            if (objLocate == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c14661.L$2;
            jsonObject = (JsonObject) c14661.L$1;
            screenSession = (ScreenSession) c14661.L$0;
            ResultKt.throwOnFailure(objLocate);
        }
        LocateResult locateResult = (LocateResult) objLocate;
        if (locateResult instanceof LocateResult.NotFound) {
            Feedback feedback = Feedback.INSTANCE;
            Pair<String, ? extends Object>[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("text", str);
            LocateResult.NotFound notFound = (LocateResult.NotFound) locateResult;
            pairArr[1] = TuplesKt.to(HelperHandoff.KEY_REASON, notFound.getReason());
            pairArr[2] = TuplesKt.to(HelperHandoff.KEY_NEXT, InterfacesKt.SIGHT_MISSED.contains(notFound.getReason()) ? Feedback.INSTANCE.get("described.not_seen.retry") : notFound.getMessage());
            return new Described.Failed(ToolResultsKt.fail$default("element_not_found", feedback.format("described.not_seen", pairArr), false, 4, null));
        }
        if (!(locateResult instanceof LocateResult.Found)) {
            throw new NoWhenBranchMatchedException();
        }
        LocateResult.Found found = (LocateResult.Found) locateResult;
        screenSession.getLocatedInfo().put(found.getRef(), new Located(str, null, found.getSeen(), found.getUnverified()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            if (!Intrinsics.areEqual(key, InterfacesKt.DESCRIBED_ELEMENT) && !Intrinsics.areEqual(key, InterfacesKt.DESCRIBED_ROLE)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        JsonObject jsonObject2 = new JsonObject(MapsKt.plus(linkedHashMap, MapsKt.mapOf(TuplesKt.to("ref", JsonElementKt.JsonPrimitive(found.getRef())), TuplesKt.to("snapshotId", JsonElementKt.JsonPrimitive(found.getSnapshotId())))));
        Pair[] pairArr2 = new Pair[3];
        pairArr2[0] = TuplesKt.to("resolvedFrom", JsonElementKt.JsonPrimitive(str));
        pairArr2[1] = TuplesKt.to("foundBySight", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
        String seen = found.getSeen();
        pairArr2[2] = seen != null ? TuplesKt.to("seen", JsonElementKt.JsonPrimitive(seen)) : null;
        return new Described.Resolved(jsonObject2, null, new JsonObject(MapsKt.toMap(CollectionsKt.listOfNotNull((Object[]) pairArr2))));
    }

    public final ActionTarget actionTarget(AgentTool tool, JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        ScreenSession screenSessionSessionFor = sessionFor(tool);
        Verb verb = tool != null ? tool.getVerb() : null;
        JsonObject jsonObjectGateArgs = this.gateView.gateArgs(screenSessionSessionFor, verb, args);
        return new ActionTarget(jsonObjectGateArgs, this.gateView.snapshotFor(screenSessionSessionFor, jsonObjectGateArgs), this.gateView.visionSourced(screenSessionSessionFor, verb, args), this.gateView.confirmedSeen(screenSessionSessionFor, verb, args), snapshotAgeMs(EvidenceLogKt.argStr(args, "snapshotId")), new C14641(this));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$actionTarget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C14641 extends FunctionReferenceImpl implements Function1<Continuation<? super ScreenSnapshot>, Object>, SuspendFunction {
        C14641(Object obj) {
            super(1, obj, Interfaces.class, "peek", "peek(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenSnapshot> continuation) {
            return ((Interfaces) this.receiver).peek(continuation);
        }
    }

    private final Long snapshotAgeMs(String snapshotId) {
        Long lValueOf;
        ScreenSnapshot next;
        Long l;
        Iterator<T> it = this.sessions.values().iterator();
        do {
            lValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            ScreenSession screenSession = (ScreenSession) it.next();
            Iterator<ScreenSnapshot> it2 = screenSession.getRecentSnapshots().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(next.getSnapshotId(), snapshotId));
            ScreenSnapshot screenSnapshot = next;
            if (screenSnapshot != null && (l = screenSession.getReadAt().get(screenSnapshot.getSnapshotId())) != null) {
                lValueOf = Long.valueOf(System.currentTimeMillis() - l.longValue());
            }
        } while (lValueOf == null);
        return lValueOf;
    }

    public final ScreenSnapshot snapshotFor(AgentTool tool, JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.gateView.snapshotFor(sessionFor(tool), args);
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public JsonObject portRecord(AgentTool tool, JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.gateView.portRecord(sessionFor(tool), args);
    }

    public final Pair<Selector, Anchors> lastActionTarget() {
        GateView.Capture capture = this.gateView.getCapture();
        if (capture != null) {
            return TuplesKt.to(capture.getTarget(), capture.getBefore());
        }
        return null;
    }

    public final boolean lastActionProtected() {
        ScreenSnapshot snapshot;
        GateView.Capture capture = this.gateView.getCapture();
        return (capture == null || (snapshot = capture.getSnapshot()) == null || !snapshot.getProtected()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object actionAfter(Continuation<? super Anchors> continuation) {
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
        Object objPeek = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            if (this.gateView.getCapture() == null) {
                return null;
            }
            anonymousClass1.label = 1;
            objPeek = peek(anonymousClass1);
            if (objPeek == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPeek);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        if (screenSnapshot != null) {
            return anchorsAfter(screenSnapshot);
        }
        return null;
    }

    public final Anchors anchorsAfter(ScreenSnapshot after) {
        Intrinsics.checkNotNullParameter(after, "after");
        return this.gateView.anchorsAfter(after);
    }

    public final Object peek(Continuation<? super ScreenSnapshot> continuation) {
        return getSession().peek(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public Object settle(long j, Continuation<? super Unit> continuation) throws Exception {
        C14701 c14701;
        if (continuation instanceof C14701) {
            c14701 = (C14701) continuation;
            if ((c14701.label & Integer.MIN_VALUE) != 0) {
                c14701.label -= Integer.MIN_VALUE;
            } else {
                c14701 = new C14701(continuation);
            }
        } else {
            c14701 = new C14701(continuation);
        }
        Object objWaitStable = c14701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14701.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWaitStable);
                ScreenPort screen = getSession().getScreen();
                c14701.label = 1;
                objWaitStable = screen.waitStable(j, c14701);
                if (objWaitStable == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWaitStable);
            }
            Boxing.boxBoolean(((Boolean) objWaitStable).booleanValue());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            AppAccessFallbackKt.rethrowAppAccess(e2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public Object visibleText(Continuation<? super List<String>> continuation) {
        C14711 c14711;
        ArrayList arrayList;
        List<UiElement> elements;
        if (continuation instanceof C14711) {
            c14711 = (C14711) continuation;
            if ((c14711.label & Integer.MIN_VALUE) != 0) {
                c14711.label -= Integer.MIN_VALUE;
            } else {
                c14711 = new C14711(continuation);
            }
        } else {
            c14711 = new C14711(continuation);
        }
        Object objPeek = c14711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14711.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            c14711.label = 1;
            objPeek = peek(c14711);
            if (objPeek == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPeek);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        if (screenSnapshot == null || (elements = screenSnapshot.getElements()) == null) {
            arrayList = null;
        } else {
            List<UiElement> list = elements;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((UiElement) it.next()).getName());
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.Interfaces$waitUntil$2, reason: invalid class name */
    /* JADX INFO: compiled from: Interfaces.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Continuation<? super ScreenSnapshot>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(1, obj, Interfaces.class, "peek", "peek(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ScreenSnapshot> continuation) {
            return ((Interfaces) this.receiver).peek(continuation);
        }
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public Object waitUntil(Until until, Function0<Long> function0, Function0<Boolean> function1, Continuation<? super UntilOutcome> continuation) {
        return new UntilWait(getSession().getScreen(), new AnonymousClass2(this), function0, function1).run(until, continuation);
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public Object imageNow(Continuation<? super Pair<byte[], Integer>> continuation) {
        return getSession().currentFrame(continuation);
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public Object viewNow(Continuation<? super ToolDispatcher.Glance> continuation) {
        return getSession().currentView(continuation);
    }

    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public void setVisible(Set<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Iterator<T> it = this.sessions.values().iterator();
        while (it.hasNext()) {
            ((ScreenSession) it.next()).setVisible(ids);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[RETURN] */
    @Override // com.wangzan101.mika.core.tool.SurfaceLayer
    public Object mode(Continuation<? super String> continuation) {
        Function1<Continuation<? super String>, Object> mode;
        Iterator<T> it = this.focus.getSurfaces().iterator();
        while (it.hasNext()) {
            mode = ((Surface) it.next()).getMode();
            if (mode != null) {
                if (mode != null) {
                    return mode.invoke(continuation);
                }
                return null;
            }
        }
        mode = null;
        if (mode != null) {
            return mode.invoke(continuation);
        }
        return null;
    }
}
