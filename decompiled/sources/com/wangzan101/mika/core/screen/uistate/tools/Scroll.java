package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: ScrollTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J\"\u0010/\u001a\u0004\u0018\u00010\u00112\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u001b\u0010\"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/tools/Scroll;", "Lcom/wangzan101/mika/core/screen/uistate/tools/ScreenTool;", "f", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "gateTarget", "Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "getGateTarget", "()Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Scroll extends ScreenTool {
    private final boolean batchable;

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final GateTarget gateTarget;
    private final String label;
    private final boolean logged;
    private final boolean reportsEffect;
    private final Risk risk;
    private final boolean routable;
    private final boolean showsScreenAfter;
    private final Verb verb;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.Scroll$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScrollTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.Scroll", f = "ScrollTools.kt", i = {0, 1}, l = {60, LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "execute", n = {"dir", "dir"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Scroll.this.execute(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Scroll(ScreenFamily f) {
        super(f, "scroll");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Scroll;
        this.batchable = true;
        this.routable = f.getRoutable();
        this.label = "滚动";
        this.risk = Risk.External;
        this.gateTarget = GateTarget.Swipe;
        this.showsScreenAfter = true;
        this.reportsEffect = true;
        this.logged = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Scroll$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Scroll.def_delegate$lambda$0(this.f$0);
            }
        });
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return this.batchable;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return this.routable;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return this.label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return this.risk;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return this.gateTarget;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return this.showsScreenAfter;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return this.reportsEffect;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return this.logged;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolDef def_delegate$lambda$0(Scroll scroll) {
        return new ToolDef(scroll.getName(), scroll.describe(new Pair[0]), MapsKt.mapOf(TuplesKt.to("direction", ToolDefKt.str("Where the content you want to see is: down = further down the page, up = further up.", CollectionsKt.listOf((Object[]) new String[]{"up", "down", "left", "right"}))), TuplesKt.to("amount", ToolDefKt.m7936int("How far, 1-20 (default 3).", 1, 20)), TuplesKt.to("x", ToolDefKt.m7936int(ToolDefKt.COORD, 0, 999)), TuplesKt.to("y", ToolDefKt.m7936int(ToolDefKt.COORD, 0, 999))), CollectionsKt.listOf("direction"));
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d3  */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v6 */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        int i;
        String str;
        boolean z;
        String str2;
        Object objSwipeNormalized;
        String str3;
        boolean z2;
        String str4;
        ToolContext toolContext2;
        ?? r18;
        ToolExecution toolExecution;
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
        Object objScroll = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        String str5 = "right";
        if (i2 == 0) {
            ResultKt.throwOnFailure(objScroll);
            String strStr$default = Args.str$default(args, "direction", 0, 0, 6, null);
            Intrinsics.checkNotNull(strStr$default);
            if (!CollectionsKt.listOf((Object[]) new String[]{"up", "down", "left", "right"}).contains(strStr$default)) {
                throw new ArgError("direction", "must be up, down, left or right");
            }
            Integer numM7932int = args.m7932int("amount", 1, 20);
            int iIntValue = numM7932int != null ? numM7932int.intValue() : 3;
            Integer numCoord = args.coord("x");
            Integer numCoord2 = args.coord("y");
            if ((numCoord == null) != (numCoord2 == null)) {
                throw new ArgError("x", "give both x and y or neither");
            }
            int iIntValue2 = numCoord != null ? numCoord.intValue() : 500;
            int iIntValue3 = numCoord2 != null ? numCoord2.intValue() : 500;
            int iMin = Math.min(650, iIntValue * 100);
            if (Intrinsics.areEqual(strStr$default, "left")) {
                i = iMin;
            } else {
                i = Intrinsics.areEqual(strStr$default, "right") ? -iMin : 0;
            }
            if (!Intrinsics.areEqual(strStr$default, "up")) {
                iMin = Intrinsics.areEqual(strStr$default, "down") ? -iMin : 0;
            }
            if (Intrinsics.areEqual(getFamily().getId(), "phone")) {
                z2 = true;
                if (SetsKt.setOf((Object[]) new String[]{"up", "down"}).contains(strStr$default) && numCoord == null && iIntValue == 3) {
                    ScreenPort screen = ScreenContextKt.getScreen(toolContext);
                    boolean zAreEqual = Intrinsics.areEqual(strStr$default, "down");
                    anonymousClass2.L$0 = strStr$default;
                    anonymousClass2.L$1 = toolContext;
                    anonymousClass2.label = 1;
                    objScroll = screen.scroll(null, null, zAreEqual, anonymousClass2);
                    if (objScroll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = strStr$default;
                    toolContext2 = toolContext;
                    ToolExecution toolExecutionAction = ScreenContextKt.action(toolContext2, (ActionResult) objScroll);
                    str3 = str4;
                    r18 = z2;
                    str2 = "up";
                    toolExecution = toolExecutionAction;
                    str = "down";
                }
            }
            double d = iIntValue2;
            double d2 = ((double) i) / 2.0d;
            int iExecute$bound = execute$bound(d - d2);
            double d3 = iIntValue3;
            double d4 = ((double) iMin) / 2.0d;
            int iExecute$bound2 = execute$bound(d3 - d4);
            int iExecute$bound3 = execute$bound(d + d2);
            int iExecute$bound4 = execute$bound(d3 + d4);
            anonymousClass2.L$0 = strStr$default;
            anonymousClass2.label = 2;
            str = "down";
            z = true;
            str2 = "up";
            objSwipeNormalized = ScrollToolsKt.swipeNormalized(toolContext, iExecute$bound, iExecute$bound2, iExecute$bound3, iExecute$bound4, (32 & 32) != 0 ? 400L : 0L, anonymousClass2);
            if (objSwipeNormalized == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = strStr$default;
            toolExecution = (ToolExecution) objSwipeNormalized;
            r18 = z;
        } else if (i2 == 1) {
            toolContext2 = (ToolContext) anonymousClass2.L$1;
            str4 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objScroll);
            z2 = true;
            ToolExecution toolExecutionAction2 = ScreenContextKt.action(toolContext2, (ActionResult) objScroll);
            str3 = str4;
            r18 = z2;
            str2 = "up";
            toolExecution = toolExecutionAction2;
            str = "down";
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str6 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objScroll);
            objSwipeNormalized = objScroll;
            str3 = str6;
            z = true;
            str = "down";
            str2 = "up";
            toolExecution = (ToolExecution) objSwipeNormalized;
            r18 = z;
        }
        if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(r18)))) {
            return toolExecution;
        }
        int iHashCode = str3.hashCode();
        if (iHashCode != 3739) {
            if (iHashCode != 3089570) {
                if (iHashCode != 3317767 || !str3.equals("left")) {
                    str5 = "left";
                }
            } else if (str3.equals(str)) {
                str5 = str2;
            } else {
                str5 = "left";
            }
        } else if (str3.equals(str2)) {
            str5 = str;
        } else {
            str5 = "left";
        }
        JsonObject content = toolExecution.getContent();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("direction", JsonElementKt.JsonPrimitive(str3));
        pairArr[r18] = TuplesKt.to("fingerMoved", JsonElementKt.JsonPrimitive(str5));
        return new ToolExecution(new JsonObject(MapsKt.plus(content, MapsKt.mapOf(pairArr))), null, toolExecution.getChanged(), null, null, null, null, null, null, null, null, 0L, null, null, 16378, null);
    }

    private static final int execute$bound(double d) {
        return Math.max(50, Math.min(949, MathKt.roundToInt(d)));
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, "direction");
    }
}
