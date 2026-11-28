package com.wangzan101.mika.core.screen.uistate.tools;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.Verification;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.UntilOutcome;
import com.wangzan101.mika.core.tool.Verb;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TextTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.JD\u0010/\u001a\u00020)2\u0006\u0010,\u001a\u00020-2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u000b2\u001c\u00102\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020504\u0012\u0006\u0012\u0004\u0018\u00010603H\u0082@¢\u0006\u0002\u00107J\"\u00108\u001a\u0004\u0018\u00010\u00112\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0016J\u001a\u0010<\u001a\u0004\u0018\u00010\u00112\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020)H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\rR\u001b\u0010\"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%¨\u0006="}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/tools/TypeText;", "Lcom/wangzan101/mika/core/screen/uistate/tools/ScreenTool;", "f", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "gateTarget", "Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "getGateTarget", "()Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeInto", "text", "enter", "type", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "", "(Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "logTyped", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypeText extends ScreenTool {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.TypeText$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.TypeText", f = "TextTools.kt", i = {0, 0, 0}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 111, 112}, m = "execute", n = {"ctx", "text", "enter"}, s = {"L$0", "L$1", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TypeText.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.TypeText$typeInto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.TypeText", f = "TextTools.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {118, 130}, m = "typeInto", n = {"ctx", "text", "screen", "enter", "ctx", "text", "typed", "v", "switched", "enter", "pressEnter"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0"})
    static final class C14951 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14951(Continuation<? super C14951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TypeText.this.typeInto(null, null, false, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeText(ScreenFamily f) {
        super(f, "type_text");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.TypeText;
        this.batchable = true;
        this.routable = f.getRoutable();
        this.label = "输入文字";
        this.risk = Risk.External;
        this.gateTarget = GateTarget.Enter;
        this.showsScreenAfter = true;
        this.reportsEffect = true;
        this.logged = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.tools.TypeText$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TypeText.def_delegate$lambda$1(this.f$0);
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
    public static final ToolDef def_delegate$lambda$1(TypeText typeText) {
        String name = typeText.getName();
        String strDescribe = typeText.describe(new Pair[0]);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "Text to enter, 1-10000 characters.");
        JsonElementBuildersKt.put(jsonObjectBuilder, "minLength", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxLength", (Number) 10000);
        Unit unit = Unit.INSTANCE;
        return new ToolDef(name, strDescribe, MapsKt.plus(MapsKt.mapOf(TuplesKt.to("text", jsonObjectBuilder.build()), TuplesKt.to("pressEnter", ToolDefKt.bool("Press Enter after typing (default false).")), TuplesKt.to("ref", ToolDefKt.str$default(ToolDefKt.REF, null, 2, null)), TuplesKt.to("snapshotId", ToolDefKt.str$default(ToolDefKt.SNAP, null, 2, null)), TuplesKt.to(InterfacesKt.DESCRIBED_ELEMENT, ToolDefKt.str$default("Instead of ref+snapshotId: the input field's label, accessible name or placeholder, as shown on the screen. It must match exactly one input field on the screen right now.", null, 2, null)), TuplesKt.to(InterfacesKt.DESCRIBED_ROLE, ToolDefKt.str$default(TapKt.DESCRIBE_ROLE, null, 2, null))), TextToolsKt.POINT_ARGS), CollectionsKt.listOf("text"));
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        Object objAim;
        String str;
        boolean z;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithPortRef = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithPortRef);
            if (Args.str$default(args, InterfacesKt.DESCRIBED_ELEMENT, 0, 0, 6, null) != null) {
                throw new ArgError(InterfacesKt.DESCRIBED_ELEMENT, "could not be resolved to an input field here; use ref+snapshotId");
            }
            String strStr$default = Args.str$default(args, "text", 0, 10000, 2, null);
            Intrinsics.checkNotNull(strStr$default);
            boolean zBool = args.bool("pressEnter", false);
            anonymousClass2.L$0 = toolContext;
            anonymousClass2.L$1 = strStr$default;
            anonymousClass2.Z$0 = zBool;
            anonymousClass2.label = 1;
            objAim = TextToolsKt.aim(args, toolContext, anonymousClass2);
            if (objAim == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strStr$default;
            z = zBool;
            toolContext2 = toolContext;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(objWithPortRef);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fieldAim = (FieldAim) anonymousClass2.L$1;
                toolContext3 = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithPortRef);
                return TextToolsKt.located(toolContext3, fieldAim, (ToolExecution) objWithPortRef);
            }
            boolean z2 = anonymousClass2.Z$0;
            String str2 = (String) anonymousClass2.L$1;
            ToolContext toolContext4 = (ToolContext) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objWithPortRef);
            z = z2;
            str = str2;
            objAim = objWithPortRef;
            toolContext2 = toolContext4;
        }
        Pair pair = (Pair) objAim;
        fieldAim = (FieldAim) pair.component1();
        ToolExecution toolExecution = (ToolExecution) pair.component2();
        if (toolExecution != null) {
            return toolExecution;
        }
        if (!(fieldAim instanceof FieldAim.Point)) {
            Intrinsics.checkNotNull(fieldAim, "null cannot be cast to non-null type com.wangzan101.mika.core.screen.uistate.tools.FieldAim.Ref");
            Pair<String, String> ref = ((FieldAim.Ref) fieldAim).getRef();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(toolContext2, str, z, null);
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.label = 3;
            objWithPortRef = ScreenContextKt.withPortRef(toolContext2, ref, anonymousClass4, anonymousClass2);
            return objWithPortRef == coroutine_suspended ? coroutine_suspended : objWithPortRef;
        }
        Function1<? super Continuation<? super ActionResult>, ? extends Object> anonymousClass3 = new AnonymousClass3(toolContext2, fieldAim, str, null);
        anonymousClass2.L$0 = toolContext2;
        anonymousClass2.L$1 = fieldAim;
        anonymousClass2.label = 2;
        Object objTypeInto = typeInto(toolContext2, str, z, anonymousClass3, anonymousClass2);
        if (objTypeInto == coroutine_suspended) {
            return coroutine_suspended;
        }
        toolContext3 = toolContext2;
        objWithPortRef = objTypeInto;
        return TextToolsKt.located(toolContext3, fieldAim, (ToolExecution) objWithPortRef);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.TypeText$execute$3, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.TypeText$execute$3", f = "TextTools.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ FieldAim $target;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ToolContext toolContext, FieldAim fieldAim, String str, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$ctx = toolContext;
            this.$target = fieldAim;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$ctx, this.$target, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionResult> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ScreenContextKt.getScreen(this.$ctx).typeAt(((FieldAim.Point) this.$target).getX(), ((FieldAim.Point) this.$target).getY(), this.$text, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.TypeText$execute$4, reason: invalid class name */
    /* JADX INFO: compiled from: TextTools.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "ref", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.TypeText$execute$4", f = "TextTools.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ boolean $enter;
        final /* synthetic */ String $text;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(ToolContext toolContext, String str, boolean z, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$text = str;
            this.$enter = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = TypeText.this.new AnonymousClass4(this.$ctx, this.$text, this.$enter, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends String> pair, Continuation<? super ToolExecution> continuation) {
            return invoke2((Pair<String, String>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass4) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.TypeText$execute$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: TextTools.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.TypeText$execute$4$1", f = "TextTools.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ActionResult>, Object> {
            final /* synthetic */ ToolContext $ctx;
            final /* synthetic */ Pair<String, String> $ref;
            final /* synthetic */ String $text;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ToolContext toolContext, Pair<String, String> pair, String str, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$ctx = toolContext;
                this.$ref = pair;
                this.$text = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$ctx, this.$ref, this.$text, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super ActionResult> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScreenPort screen = ScreenContextKt.getScreen(this.$ctx);
                    Pair<String, String> pair = this.$ref;
                    String first = pair != null ? pair.getFirst() : null;
                    Pair<String, String> pair2 = this.$ref;
                    String second = pair2 != null ? pair2.getSecond() : null;
                    this.label = 1;
                    obj = screen.typeText(first, second, this.$text, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Pair pair = (Pair) this.L$0;
                this.label = 1;
                obj = TypeText.this.typeInto(this.$ctx, this.$text, this.$enter, new AnonymousClass1(this.$ctx, pair, this.$text, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0136  */
    /* JADX WARN: Code duplicated, block: B:43:0x013b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0148  */
    /* JADX WARN: Code duplicated, block: B:48:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object typeInto(ToolContext toolContext, String str, boolean z, Function1<? super Continuation<? super ActionResult>, ? extends Object> function1, Continuation<? super ToolExecution> continuation) {
        C14951 c14951;
        ScreenPort screen;
        ToolContext toolContext2;
        String str2;
        boolean z2;
        Object objInvoke;
        ActionResult actionResult;
        Verification verification;
        int i;
        final String str3;
        final String str4;
        String str5;
        Verification verification2;
        int i2;
        ToolContext toolContext3;
        String str6;
        boolean z3;
        ActionResult actionResult2;
        final boolean z4;
        ActionResult actionResult3;
        if (continuation instanceof C14951) {
            c14951 = (C14951) continuation;
            if ((c14951.label & Integer.MIN_VALUE) != 0) {
                c14951.label -= Integer.MIN_VALUE;
            } else {
                c14951 = new C14951(continuation);
            }
        } else {
            c14951 = new C14951(continuation);
        }
        Object obj = c14951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c14951.label;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z5 = c14951.Z$0;
                screen = (ScreenPort) c14951.L$2;
                String str7 = (String) c14951.L$1;
                ToolContext toolContext4 = (ToolContext) c14951.L$0;
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
                toolContext2 = toolContext4;
                z2 = z5;
                str2 = str7;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = c14951.I$0;
                z3 = c14951.Z$0;
                str5 = (String) c14951.L$4;
                verification2 = (Verification) c14951.L$3;
                actionResult2 = (ActionResult) c14951.L$2;
                str6 = (String) c14951.L$1;
                toolContext3 = (ToolContext) c14951.L$0;
                ResultKt.throwOnFailure(obj);
            }
            actionResult3 = (ActionResult) obj;
            if (!(actionResult3 instanceof ActionResult.Ok)) {
                return ScreenContextKt.action(toolContext3, actionResult3);
            }
            i = i2;
            verification = verification2;
            str3 = str6;
            str4 = str5;
            actionResult = actionResult2;
            z2 = z3;
            if (i != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            final ActionResult actionResult4 = actionResult;
            final Verification verification3 = verification;
            final boolean z6 = z2;
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.TypeText$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TypeText.typeInto$lambda$11(str3, z4, actionResult4, verification3, z6, str4, (JsonObjectBuilder) obj2);
                }
            }), null, ((ActionResult.Ok) actionResult).getChanged(), null, null, null, null, null, null, null, null, 0L, null, null, 16378, null);
        }
        ResultKt.throwOnFailure(obj);
        screen = ScreenContextKt.getScreen(toolContext);
        toolContext2 = toolContext;
        c14951.L$0 = toolContext2;
        str2 = str;
        c14951.L$1 = str2;
        c14951.L$2 = screen;
        z2 = z;
        c14951.Z$0 = z2;
        c14951.label = 1;
        objInvoke = function1.invoke(c14951);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        actionResult = (ActionResult) objInvoke;
        if (!(actionResult instanceof ActionResult.Ok)) {
            return ScreenContextKt.action(toolContext2, actionResult);
        }
        ActionResult.Ok ok = (ActionResult.Ok) actionResult;
        verification = ok.getVerification();
        if (verification != Verification.MISMATCH) {
            String appSwitched = ok.getAppSwitched();
            i = (z2 && verification != Verification.UNKNOWN && appSwitched == null) ? 1 : 0;
            if (i != 0) {
                c14951.L$0 = toolContext2;
                c14951.L$1 = str2;
                c14951.L$2 = actionResult;
                c14951.L$3 = verification;
                c14951.L$4 = appSwitched;
                c14951.Z$0 = z2;
                c14951.I$0 = i;
                c14951.label = 2;
                Object objPressKey = screen.pressKey(66, c14951);
                if (objPressKey == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str5 = appSwitched;
                verification2 = verification;
                i2 = i;
                toolContext3 = toolContext2;
                obj = objPressKey;
                str6 = str2;
                z3 = z2;
                actionResult2 = actionResult;
                actionResult3 = (ActionResult) obj;
                if (!(actionResult3 instanceof ActionResult.Ok)) {
                    return ScreenContextKt.action(toolContext3, actionResult3);
                }
                i = i2;
                verification = verification2;
                str3 = str6;
                str4 = str5;
                actionResult = actionResult2;
                z2 = z3;
            } else {
                str3 = str2;
                str4 = appSwitched;
            }
            if (i != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            final ActionResult actionResult5 = actionResult;
            final Verification verification4 = verification;
            final boolean z7 = z2;
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.TypeText$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TypeText.typeInto$lambda$11(str3, z4, actionResult5, verification4, z7, str4, (JsonObjectBuilder) obj2);
                }
            }), null, ((ActionResult.Ok) actionResult).getChanged(), null, null, null, null, null, null, null, null, 0L, null, null, 16378, null);
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", "action_not_applied");
        JsonElementBuildersKt.put(jsonObjectBuilder, "verification", verification.getWire());
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", Feedback.INSTANCE.get("type.not_applied"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit typeInto$lambda$11(String str, boolean z, ActionResult actionResult, Verification verification, boolean z2, String str2, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "typed", Integer.valueOf(str.length()));
        JsonElementBuildersKt.put(okObj, "pressedEnter", Boolean.valueOf(z));
        ActionResult.Ok ok = (ActionResult.Ok) actionResult;
        JsonElementBuildersKt.put(okObj, "secret", Boolean.valueOf(ok.getSecret()));
        if (ok.getRelocated()) {
            JsonElementBuildersKt.put(okObj, "relocated", (Boolean) true);
        }
        String relocatedTo = ok.getRelocatedTo();
        String str3 = null;
        if (relocatedTo != null) {
            if (!ok.getRelocated()) {
                relocatedTo = null;
            }
            if (relocatedTo != null) {
                JsonElementBuildersKt.put(okObj, "relocatedTo", relocatedTo);
            }
        }
        if (verification != null) {
            JsonElementBuildersKt.put(okObj, "verification", verification.getWire());
        }
        if (z2 && !z) {
            JsonElementBuildersKt.put(okObj, "enterSkipped", (Boolean) true);
        }
        if (str2 != null) {
            JsonElementBuildersKt.put(okObj, UntilOutcome.APP_SWITCHED, str2);
        }
        String[] strArr = new String[3];
        strArr[0] = ok.getHint();
        Feedback feedback = Feedback.INSTANCE;
        String str4 = z2 ? feedback.format("type.unverified_enter", TuplesKt.to("unverified", Feedback.INSTANCE.get("type.unverified"))) : feedback.get("type.unverified");
        if (verification != Verification.UNKNOWN) {
            str4 = null;
        }
        strArr[1] = str4;
        if (str2 != null) {
            String strSwitchHint = ToolResultsKt.switchHint(str2, ok.getSwitchedByTarget());
            if (z2) {
                strSwitchHint = Feedback.INSTANCE.format("type.switched_enter", TuplesKt.to("switch", strSwitchHint));
            }
            str3 = strSwitchHint;
        }
        strArr[2] = str3;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
        if (!listListOfNotNull.isEmpty()) {
            JsonElementBuildersKt.put(okObj, "hint", CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.SPACE, null, null, 0, null, null, 62, null));
        }
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strRefTarget = TapKt.refTarget(o, r, ScreenContextKt.getLastSnapshot(ctx));
        return strRefTarget == null ? TextToolsKt.pointTarget(o) : strRefTarget;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject o, ToolExecution r) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        String strArgStr = EvidenceLogKt.argStr(o, "text");
        if (strArgStr == null) {
            return null;
        }
        if (!Intrinsics.areEqual(r.getContent().get("secret"), JsonElementKt.JsonPrimitive((Boolean) false))) {
            strArgStr = null;
        }
        if (strArgStr == null) {
            return null;
        }
        return "「" + StringsKt.take(strArgStr, 40) + "」";
    }
}
