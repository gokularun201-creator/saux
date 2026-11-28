package com.wangzan101.mika.core.general;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.safety.gate.IrrevAction;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Outcome;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolContextKt;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: RequestConfirmation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/general/RequestConfirmation;", "Lcom/wangzan101/mika/core/general/SurfaceAware;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "APP_NOTE", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestConfirmation implements SurfaceAware {
    public static final RequestConfirmation INSTANCE = new RequestConfirmation();
    private static final Verb verb = Verb.RequestConfirmation;
    private static final String label = "请你同意";
    private static final Risk risk = Risk.Read;
    private static final String APP_NOTE = "Where the action happens, as on screen now";
    private static final ToolDef def = new ToolDef("request_confirmation", Prompts.INSTANCE.tool("request_confirmation", new Pair[0]), MapsKt.mapOf(TuplesKt.to("action", ToolDefKt.str("Kind of action that spends the money (order for placing an order or booking).", ToolsKt.getCONFIRM_ACTIONS())), TuplesKt.to("target", ToolDefKt.str$default("Who or where the money goes (shop, seller, service), as shown on screen. At most 200 characters.", null, 2, null)), TuplesKt.to("content", ToolDefKt.str$default("What is bought: item, spec, quantity. At most 200 characters.", null, 2, null)), TuplesKt.to("amount", ToolDefKt.str$default("Amount and currency the user will pay, as shown on screen.", null, 2, null)), TuplesKt.to(KnowledgeIndex.APP, ToolDefKt.str$default(APP_NOTE, null, 2, null))), CollectionsKt.listOf((Object[]) new String[]{"action", "target", "content", "amount", KnowledgeIndex.APP}));

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.RequestConfirmation$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: RequestConfirmation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.RequestConfirmation", f = "RequestConfirmation.kt", i = {0, 0}, l = {74}, m = "execute", n = {"ctx", "req"}, s = {"L$0", "L$1"})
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
            return RequestConfirmation.this.execute(null, null, this);
        }
    }

    private RequestConfirmation() {
    }

    @Override // com.wangzan101.mika.core.general.SurfaceAware, com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return SurfaceAware.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return SurfaceAware.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext toolContext) {
        return SurfaceAware.DefaultImpls.available(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.general.SurfaceAware
    public void checkSurface(Args args, ToolContext toolContext) throws ArgError {
        SurfaceAware.DefaultImpls.checkSurface(this, args, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return SurfaceAware.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return SurfaceAware.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return SurfaceAware.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return SurfaceAware.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return SurfaceAware.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return SurfaceAware.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return SurfaceAware.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return SurfaceAware.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return SurfaceAware.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return SurfaceAware.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return SurfaceAware.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return SurfaceAware.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return SurfaceAware.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return SurfaceAware.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return SurfaceAware.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return SurfaceAware.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return SurfaceAware.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return SurfaceAware.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return SurfaceAware.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return SurfaceAware.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return SurfaceAware.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return SurfaceAware.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return SurfaceAware.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return SurfaceAware.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return SurfaceAware.DefaultImpls.readOnly(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.general.SurfaceAware, com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ToolDef toolDefDef = SurfaceAware.DefaultImpls.def(this, ctx);
        List<Surface> surfaces = ScreenContextKt.getFocus(ctx).getSurfaces();
        return new ToolDef(toolDefDef.getName(), toolDefDef.getDescription(), MapsKt.plus(toolDefDef.getProps(), TuplesKt.to(KnowledgeIndex.APP, ToolDefKt.str$default("Where the action happens, as on screen now: " + (surfaces.size() == 1 ? ((Surface) CollectionsKt.single((List) surfaces)).getTargetNote() : CollectionsKt.joinToString$default(surfaces, "; ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.general.RequestConfirmation$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RequestConfirmation.def$lambda$0((Surface) obj);
            }
        }, 30, null)) + ".", null, 2, null))), toolDefDef.getRequired());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence def$lambda$0(Surface it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "on the " + it.getId() + " screen, " + it.getTargetNote();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        IrrevAction next;
        ConfirmationRequest confirmationRequest;
        Object objPeek;
        String packageName;
        ToolContext toolContext2 = toolContext;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        String packageName2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            checkSurface(args, toolContext);
            String strStr$default = Args.str$default(args, "action", 0, 0, 6, null);
            Intrinsics.checkNotNull(strStr$default);
            String string = StringsKt.trim((CharSequence) strStr$default).toString();
            Iterator<IrrevAction> it = IrrevAction.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.name(), string));
            IrrevAction irrevAction = next;
            if (irrevAction == null) {
                throw new ArgError("action", "must be one of " + CollectionsKt.joinToString$default(ToolsKt.getCONFIRM_ACTIONS(), "|", null, null, 0, null, null, 62, null));
            }
            int i2 = 0;
            if (irrevAction == IrrevAction.pay) {
                String strStr$default2 = Args.str$default(args, "target", 0, 10000, 2, null);
                Intrinsics.checkNotNull(strStr$default2);
                String strCapField = ToolContextKt.capField(strStr$default2);
                String strStr$default3 = Args.str$default(args, "content", 0, 10000, 2, null);
                Intrinsics.checkNotNull(strStr$default3);
                String strCapField2 = ToolContextKt.capField(strStr$default3);
                String strStr$default4 = Args.str$default(args, "amount", 0, 10000, 2, null);
                String strCapField3 = strStr$default4 != null ? ToolContextKt.capField(strStr$default4) : null;
                String strStr$default5 = Args.str$default(args, KnowledgeIndex.APP, 0, 0, 6, null);
                Intrinsics.checkNotNull(strStr$default5);
                toolContext2.setRefusedPay(new ConfirmationRequest(irrevAction, strCapField, strCapField2, strCapField3, StringsKt.trim((CharSequence) strStr$default5).toString()));
                return ToolResultsKt.fail$default("payment_requires_takeover", ToolResultsKt.getHINT_PAYMENT_TAKEOVER(), false, 4, null);
            }
            String strStr$default6 = Args.str$default(args, "amount", 0, 0, 6, null);
            if (strStr$default6 != null) {
                String str = strStr$default6;
                while (true) {
                    if (i2 < str.length()) {
                        if (Character.isDigit(str.charAt(i2))) {
                            String strStr$default7 = Args.str$default(args, KnowledgeIndex.APP, 0, 0, 6, null);
                            Intrinsics.checkNotNull(strStr$default7);
                            String strConfirmTarget = ScreenContextKt.confirmTarget(toolContext2, StringsKt.trim((CharSequence) strStr$default7).toString());
                            String strStr$default8 = Args.str$default(args, "target", 0, 10000, 2, null);
                            Intrinsics.checkNotNull(strStr$default8);
                            String strCapField4 = ToolContextKt.capField(strStr$default8);
                            String strStr$default9 = Args.str$default(args, "content", 0, 10000, 2, null);
                            Intrinsics.checkNotNull(strStr$default9);
                            String strCapField5 = ToolContextKt.capField(strStr$default9);
                            String strStr$default10 = Args.str$default(args, "amount", 0, 10000, 2, null);
                            confirmationRequest = new ConfirmationRequest(irrevAction, strCapField4, strCapField5, strStr$default10 != null ? ToolContextKt.capField(strStr$default10) : null, strConfirmTarget);
                            ScreenSession session = ScreenContextKt.getSession(toolContext);
                            anonymousClass1.L$0 = toolContext2;
                            anonymousClass1.L$1 = confirmationRequest;
                            anonymousClass1.label = 1;
                            objPeek = session.peek(anonymousClass1);
                            if (objPeek != coroutine_suspended) {
                                break;
                            }
                            return coroutine_suspended;
                        }
                        i2++;
                    }
                }
            }
            throw new ArgError("amount", "required: the total the user will pay, as shown on screen. An action that spends no money needs no approval: do it directly");
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ConfirmationRequest confirmationRequest2 = (ConfirmationRequest) anonymousClass1.L$1;
        ToolContext toolContext3 = (ToolContext) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        confirmationRequest = confirmationRequest2;
        toolContext2 = toolContext3;
        objPeek = obj;
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        if (screenSnapshot == null || (packageName = screenSnapshot.getPackageName()) == null) {
            ScreenSnapshot lastSnapshot = ScreenContextKt.getLastSnapshot(toolContext2);
            if (lastSnapshot != null) {
                packageName2 = lastSnapshot.getPackageName();
            }
        } else {
            packageName2 = packageName;
        }
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.RequestConfirmation$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RequestConfirmation.execute$lambda$4((JsonObjectBuilder) obj2);
            }
        }), null, null, new Outcome.Confirm(confirmationRequest, packageName2), null, null, null, null, null, null, null, 0L, null, null, 16374, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$4(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "asked", (Boolean) true);
        return Unit.INSTANCE;
    }
}
