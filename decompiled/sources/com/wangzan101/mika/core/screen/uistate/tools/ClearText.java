package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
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
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: TextTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0096@¢\u0006\u0002\u0010*J\"\u0010+\u001a\u0004\u0018\u00010\u00112\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020%2\u0006\u0010(\u001a\u00020)H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u001b\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/tools/ClearText;", "Lcom/wangzan101/mika/core/screen/uistate/tools/ScreenTool;", "f", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClearText extends ScreenTool {
    private final boolean batchable;

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final String label;
    private final boolean logged;
    private final boolean reportsEffect;
    private final Risk risk;
    private final boolean routable;
    private final boolean showsScreenAfter;
    private final Verb verb;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.ClearText$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.ClearText", f = "TextTools.kt", i = {0}, l = {171, 174, 175}, m = "execute", n = {"ctx"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return ClearText.this.execute(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearText(ScreenFamily f) {
        super(f, "clear_text");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.ClearText;
        this.batchable = true;
        this.routable = f.getRoutable();
        this.label = "清空输入框";
        this.risk = Risk.Write;
        this.showsScreenAfter = true;
        this.reportsEffect = true;
        this.logged = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.tools.ClearText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ClearText.def_delegate$lambda$0(this.f$0);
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
    public static final ToolDef def_delegate$lambda$0(ClearText clearText) {
        return new ToolDef(clearText.getName(), clearText.describe(new Pair[0]), MapsKt.plus(MapsKt.mapOf(TuplesKt.to("ref", ToolDefKt.str$default(ToolDefKt.REF, null, 2, null)), TuplesKt.to("snapshotId", ToolDefKt.str$default(ToolDefKt.SNAP, null, 2, null))), TextToolsKt.POINT_ARGS), null, 8, null);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ToolContext toolContext2;
        FieldAim fieldAim;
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
        Object objAim = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAim);
            anonymousClass1.L$0 = toolContext;
            anonymousClass1.label = 1;
            objAim = TextToolsKt.aim(args, toolContext, anonymousClass1);
            if (objAim == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(objAim);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext3 = (ToolContext) anonymousClass1.L$2;
                fieldAim = (FieldAim) anonymousClass1.L$1;
                toolContext2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAim);
                return TextToolsKt.located(toolContext2, fieldAim, ScreenContextKt.action(toolContext3, (ActionResult) objAim));
            }
            toolContext = (ToolContext) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAim);
        }
        Pair pair = (Pair) objAim;
        FieldAim fieldAim2 = (FieldAim) pair.component1();
        ToolExecution toolExecution = (ToolExecution) pair.component2();
        if (toolExecution != null) {
            return toolExecution;
        }
        if (!(fieldAim2 instanceof FieldAim.Point)) {
            Intrinsics.checkNotNull(fieldAim2, "null cannot be cast to non-null type com.wangzan101.mika.core.screen.uistate.tools.FieldAim.Ref");
            Pair<String, String> ref = ((FieldAim.Ref) fieldAim2).getRef();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(toolContext, null);
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 3;
            objAim = ScreenContextKt.withPortRef(toolContext, ref, anonymousClass3, anonymousClass1);
            return objAim == coroutine_suspended ? coroutine_suspended : objAim;
        }
        ScreenPort screen = ScreenContextKt.getScreen(toolContext);
        FieldAim.Point point = (FieldAim.Point) fieldAim2;
        int x = point.getX();
        int y = point.getY();
        anonymousClass1.L$0 = toolContext;
        anonymousClass1.L$1 = fieldAim2;
        anonymousClass1.L$2 = toolContext;
        anonymousClass1.label = 2;
        objAim = screen.clearAt(x, y, anonymousClass1);
        if (objAim == coroutine_suspended) {
            return coroutine_suspended;
        }
        toolContext2 = toolContext;
        fieldAim = fieldAim2;
        toolContext3 = toolContext2;
        return TextToolsKt.located(toolContext2, fieldAim, ScreenContextKt.action(toolContext3, (ActionResult) objAim));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.ClearText$execute$3, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "r", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.ClearText$execute$3", f = "TextTools.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ToolContext toolContext, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$ctx, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends String> pair, Continuation<? super ToolExecution> continuation) {
            return invoke2((Pair<String, String>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass3) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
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
                ScreenPort screen = ScreenContextKt.getScreen(toolContext2);
                String str = pair != null ? (String) pair.getFirst() : null;
                String str2 = pair != null ? (String) pair.getSecond() : null;
                this.L$0 = toolContext2;
                this.label = 1;
                obj = screen.clearText(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext = toolContext2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext = (ToolContext) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return ScreenContextKt.action(toolContext, (ActionResult) obj);
        }
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strRefTarget = TapKt.refTarget(o, r, ScreenContextKt.getLastSnapshot(ctx));
        return strRefTarget == null ? TextToolsKt.pointTarget(o) : strRefTarget;
    }
}
