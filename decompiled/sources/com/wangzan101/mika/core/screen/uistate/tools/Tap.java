package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.Located;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSessionKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.ArgsKt;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.SkinSpec;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Tap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J.\u0010/\u001a\u0002002\u0006\u0010,\u001a\u00020-2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u00105J.\u00106\u001a\u00020)2\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-H\u0082@¢\u0006\u0002\u00109J \u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u001b\u0010\"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u0006>"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/tools/Tap;", "Lcom/wangzan101/mika/core/screen/uistate/tools/ScreenTool;", "f", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "gateTarget", "Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "getGateTarget", "()Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapAt", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "x", "", "y", "twice", "(Lcom/wangzan101/mika/core/tool/ToolContext;IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapLocated", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tap extends ScreenTool {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.Tap$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Tap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.Tap", f = "Tap.kt", i = {2, 2, 2, 2}, l = {77, 78, SkinSpec.DEFAULT_SCRIM, 83}, m = "execute", n = {"ctx", "x", "y", "twice"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Tap.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.Tap$tapLocated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Tap.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.Tap", f = "Tap.kt", i = {0, 0, 0, 1, 1}, l = {91, 94}, m = "tapLocated", n = {"ref", "ctx", "twice", "info", "target"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1"})
    static final class C14941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14941(Continuation<? super C14941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Tap.this.tapLocated(null, null, false, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tap(ScreenFamily f) {
        super(f, "tap");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Tap;
        this.batchable = true;
        this.routable = f.getRoutable();
        this.label = "点击";
        this.risk = Risk.External;
        this.gateTarget = GateTarget.Tap;
        this.showsScreenAfter = true;
        this.reportsEffect = true;
        this.logged = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Tap$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Tap.def_delegate$lambda$0(this.f$0);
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
    public static final ToolDef def_delegate$lambda$0(Tap tap) {
        return new ToolDef(tap.getName(), tap.describe(new Pair[0]), MapsKt.mapOf(TuplesKt.to("ref", ToolDefKt.str$default(ToolDefKt.REF, null, 2, null)), TuplesKt.to("snapshotId", ToolDefKt.str$default(ToolDefKt.SNAP, null, 2, null)), TuplesKt.to("x", ToolDefKt.m7936int(ToolDefKt.COORD, 0, 999)), TuplesKt.to("y", ToolDefKt.m7936int(ToolDefKt.COORD, 0, 999)), TuplesKt.to("target", ToolDefKt.str$default("Short label of what is being tapped (coordinate taps).", null, 2, null)), TuplesKt.to(InterfacesKt.DESCRIBED_ELEMENT, ToolDefKt.str$default(TapKt.DESCRIBE_TAP, null, 2, null)), TuplesKt.to(InterfacesKt.DESCRIBED_ROLE, ToolDefKt.str$default(TapKt.DESCRIBE_ROLE, null, 2, null)), TuplesKt.to("clicks", ToolDefKt.m7936int("1 taps once (default), 2 double-taps.", 1, 2))), null, 8, null);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0180  */
    /* JADX WARN: Code duplicated, block: B:66:0x0195 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0196  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.wangzan101.mika.core.screen.uistate.tools.Tap] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        Integer num;
        boolean z;
        Object obj;
        ToolContext toolContext2;
        Integer num2;
        ?? r3;
        Object objTapAt;
        ToolContext toolContext3;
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
        Object objWithPortRef = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithPortRef);
            Pair<String, String> pairRef = args.ref(true);
            Integer numCoord = args.coord("x");
            Integer numCoord2 = args.coord("y");
            Integer numM7932int = args.m7932int("clicks", 1, 2);
            int iIntValue = numM7932int != null ? numM7932int.intValue() : 1;
            num = numCoord;
            z = true;
            String strStr$default = Args.str$default(args, "target", 0, 80, 2, null);
            if (Args.str$default(args, InterfacesKt.DESCRIBED_ELEMENT, 0, 0, 6, null) != null) {
                throw new ArgError(InterfacesKt.DESCRIBED_ELEMENT, "could not be resolved to an element here; use ref+snapshotId");
            }
            if (pairRef == null && ScreenContextKt.getDescribed(toolContext) && strStr$default == null) {
                throw new ArgError("target", "required for a coordinate tap after " + getFamily().tool("describe") + ": say what you are tapping");
            }
            if (pairRef != null) {
                if (num != null || numCoord2 != null) {
                    throw new ArgError("x", "give either ref+snapshotId or x+y, not both");
                }
            } else {
                if (num == null) {
                    throw new ArgError("x", "required with y when no ref is given");
                }
                if (numCoord2 == null) {
                    throw new ArgError("y", "required with x when no ref is given");
                }
            }
            boolean z2 = iIntValue == 2;
            if (pairRef != null) {
                if (!ArgsKt.getLOCATED_REF().matches(pairRef.getFirst())) {
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(toolContext, z2, null);
                    anonymousClass2.label = 2;
                    objWithPortRef = ScreenContextKt.withPortRef(toolContext, pairRef, anonymousClass3, anonymousClass2);
                    return objWithPortRef == coroutine_suspended ? coroutine_suspended : objWithPortRef;
                }
                String first = pairRef.getFirst();
                String second = pairRef.getSecond();
                anonymousClass2.label = 1;
                objWithPortRef = tapLocated(first, second, z2, toolContext, anonymousClass2);
                return objWithPortRef == coroutine_suspended ? coroutine_suspended : objWithPortRef;
            }
            anonymousClass2.L$0 = toolContext;
            anonymousClass2.L$1 = num;
            anonymousClass2.L$2 = numCoord2;
            anonymousClass2.I$0 = z2 ? 1 : 0;
            anonymousClass2.label = 3;
            Object objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(toolContext, anonymousClass2);
            if (objLastOrSnapshot == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objLastOrSnapshot;
            toolContext2 = toolContext;
            num2 = numCoord2;
            r3 = z2;
            ScreenSnapshot screenSnapshot = (ScreenSnapshot) obj;
            Intrinsics.checkNotNull(num);
            int px = ScreenSessionKt.toPx(num.intValue(), screenSnapshot.getWidth());
            Intrinsics.checkNotNull(num2);
            int px2 = ScreenSessionKt.toPx(num2.intValue(), screenSnapshot.getHeight());
            if (r3 == 0) {
                z = false;
            }
            anonymousClass2.L$0 = toolContext2;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.label = 4;
            objTapAt = tapAt(toolContext2, px, px2, z, anonymousClass2);
            if (objTapAt == coroutine_suspended) {
                return coroutine_suspended;
            }
            toolContext3 = toolContext2;
            objWithPortRef = objTapAt;
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithPortRef);
            }
            if (i == 2) {
                ResultKt.throwOnFailure(objWithPortRef);
            }
            if (i == 3) {
                int i2 = anonymousClass2.I$0;
                num2 = (Integer) anonymousClass2.L$2;
                Integer num3 = (Integer) anonymousClass2.L$1;
                ToolContext toolContext4 = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithPortRef);
                num = num3;
                z = true;
                r3 = i2;
                obj = objWithPortRef;
                toolContext2 = toolContext4;
                ScreenSnapshot screenSnapshot2 = (ScreenSnapshot) obj;
                Intrinsics.checkNotNull(num);
                int px3 = ScreenSessionKt.toPx(num.intValue(), screenSnapshot2.getWidth());
                Intrinsics.checkNotNull(num2);
                int px4 = ScreenSessionKt.toPx(num2.intValue(), screenSnapshot2.getHeight());
                if (r3 == 0) {
                    z = false;
                }
                anonymousClass2.L$0 = toolContext2;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 4;
                objTapAt = tapAt(toolContext2, px3, px4, z, anonymousClass2);
                if (objTapAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext3 = toolContext2;
                objWithPortRef = objTapAt;
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext3 = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithPortRef);
            }
        }
        return ScreenContextKt.action(toolContext3, (ActionResult) objWithPortRef);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.Tap$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: Tap.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "r", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.Tap$execute$2", f = "Tap.kt", i = {}, l = {79, 79}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ boolean $twice;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ToolContext toolContext, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$twice = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$ctx, this.$twice, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends String> pair, Continuation<? super ToolExecution> continuation) {
            return invoke2((Pair<String, String>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass2) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ToolContext toolContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Pair pair = (Pair) this.L$0;
                ToolContext toolContext2 = this.$ctx;
                if (this.$twice) {
                    ScreenPort screen = ScreenContextKt.getScreen(toolContext2);
                    Intrinsics.checkNotNull(pair);
                    this.L$0 = toolContext2;
                    this.label = 1;
                    obj = screen.doubleTapRef((String) pair.getFirst(), (String) pair.getSecond(), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    ScreenPort screen2 = ScreenContextKt.getScreen(toolContext2);
                    Intrinsics.checkNotNull(pair);
                    this.L$0 = toolContext2;
                    this.label = 2;
                    obj = screen2.tapRef((String) pair.getFirst(), (String) pair.getSecond(), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                toolContext = toolContext2;
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext = (ToolContext) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return ScreenContextKt.action(toolContext, (ActionResult) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object tapAt(ToolContext toolContext, int i, int i2, boolean z, Continuation<? super ActionResult> continuation) {
        ScreenPort screen = ScreenContextKt.getScreen(toolContext);
        return z ? screen.doubleTapXY(i, i2, continuation) : screen.tapXY(i, i2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object tapLocated(String str, String str2, boolean z, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        C14941 c14941;
        boolean z2;
        Object objLocatedPixel;
        Located located;
        ToolContext toolContext2;
        String str3;
        ToolExecution toolExecutionAction;
        String str4 = str;
        ToolContext toolContext3 = toolContext;
        if (continuation instanceof C14941) {
            c14941 = (C14941) continuation;
            if ((c14941.label & Integer.MIN_VALUE) != 0) {
                c14941.label -= Integer.MIN_VALUE;
            } else {
                c14941 = new C14941(continuation);
            }
        } else {
            c14941 = new C14941(continuation);
        }
        Object objTapAt = c14941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14941.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTapAt);
            c14941.L$0 = str4;
            c14941.L$1 = toolContext3;
            z2 = z;
            c14941.Z$0 = z2;
            c14941.label = 1;
            objLocatedPixel = TapKt.locatedPixel(toolContext3, str4, str2, c14941);
            if (objLocatedPixel == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                boolean z3 = c14941.Z$0;
                toolContext3 = (ToolContext) c14941.L$1;
                String str5 = (String) c14941.L$0;
                ResultKt.throwOnFailure(objTapAt);
                z2 = z3;
                str4 = str5;
                objLocatedPixel = objTapAt;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext2 = (ToolContext) c14941.L$2;
                str3 = (String) c14941.L$1;
                located = (Located) c14941.L$0;
                ResultKt.throwOnFailure(objTapAt);
            }
            toolExecutionAction = ScreenContextKt.action(toolContext2, (ActionResult) objTapAt);
            if (str3 != null || !Intrinsics.areEqual(toolExecutionAction.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                return toolExecutionAction;
            }
            String[] strArr = new String[2];
            String str6 = Feedback.INSTANCE.get("located.unverified");
            if (!located.getUnverified()) {
                str6 = null;
            }
            strArr[0] = str6;
            Object obj = toolExecutionAction.getContent().get((Object) "hint");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            strArr[1] = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
            List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
            return new ToolExecution(new JsonObject(MapsKt.plus(toolExecutionAction.getContent(), MapsKt.plus(MapsKt.plus(MapsKt.mapOf(TuplesKt.to("located", JsonElementKt.JsonPrimitive(str3))), located.getUnverified() ? MapsKt.mapOf(TuplesKt.to("unverifiedPoint", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) : MapsKt.emptyMap()), !listListOfNotNull.isEmpty() ? MapsKt.mapOf(TuplesKt.to("hint", JsonElementKt.JsonPrimitive(CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.SPACE, null, null, 0, null, null, 62, null)))) : MapsKt.emptyMap()))), null, toolExecutionAction.getChanged(), null, null, null, null, null, null, null, null, 0L, null, null, 16378, null);
        }
        Pair pair = (Pair) objLocatedPixel;
        if (pair == null) {
            return ToolResultsKt.refExpired(Feedback.INSTANCE.get("located_stale"), "located_stale");
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        Located located2 = ScreenContextKt.getLocatedInfo(toolContext3).get(str4);
        String target = located2 != null ? located2.getTarget() : null;
        c14941.L$0 = located2;
        c14941.L$1 = target;
        c14941.L$2 = toolContext3;
        c14941.label = 2;
        objTapAt = tapAt(toolContext3, iIntValue, iIntValue2, z2, c14941);
        if (objTapAt == coroutine_suspended) {
            return coroutine_suspended;
        }
        located = located2;
        toolContext2 = toolContext3;
        str3 = target;
        toolExecutionAction = ScreenContextKt.action(toolContext2, (ActionResult) objTapAt);
        if (str3 != null) {
        }
        return toolExecutionAction;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strRefTarget = TapKt.refTarget(o, r, ScreenContextKt.getLastSnapshot(ctx));
        if (strRefTarget != null) {
            return strRefTarget;
        }
        String strArgStr = EvidenceLogKt.argStr(o, "target");
        if (strArgStr != null) {
            return strArgStr;
        }
        return o.get("x") + "," + o.get("y");
    }
}
