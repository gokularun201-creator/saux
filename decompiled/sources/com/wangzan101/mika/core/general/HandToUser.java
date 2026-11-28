package com.wangzan101.mika.core.general;

import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: OutcomeTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/general/HandToUser;", "Lcom/wangzan101/mika/core/general/SurfaceAware;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "withScreens", "", "getWithScreens", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HandToUser implements SurfaceAware {
    public static final HandToUser INSTANCE = new HandToUser();
    private static final Verb verb = Verb.HandToUser;
    private static final String label = "请你接手";
    private static final Risk risk = Risk.Write;
    private static final boolean withScreens = true;
    private static final ToolDef def = new ToolDef("hand_to_user", Prompts.INSTANCE.tool("hand_to_user", new Pair[0]), MapsKt.mapOf(TuplesKt.to(HelperHandoff.KEY_REASON, ToolDefKt.str("Why the user is needed.", ToolsKt.getTAKEOVER_REASONS())), TuplesKt.to("message", ToolDefKt.str$default("Tell the user what to do and where the task stopped. For payment: the item, spec, quantity, the amount shown on screen and the address.", null, 2, null)), TuplesKt.to("item", ToolDefKt.str$default("For payment: the item, spec and quantity, as shown on screen.", null, 2, null)), TuplesKt.to("amount", ToolDefKt.str$default("For payment: the amount the user will pay, with currency, as shown on screen.", null, 2, null)), TuplesKt.to("address", ToolDefKt.str$default("For payment: the delivery address shown on screen, if any.", null, 2, null))), CollectionsKt.listOf((Object[]) new String[]{HelperHandoff.KEY_REASON, "message"}));

    private HandToUser() {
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

    @Override // com.wangzan101.mika.core.general.SurfaceAware, com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return SurfaceAware.DefaultImpls.def(this, toolContext);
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
    public boolean getWithScreens() {
        return withScreens;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        String str;
        String amount;
        String strCapField;
        checkSurface(args, toolContext);
        String strStr$default = Args.str$default(args, HelperHandoff.KEY_REASON, 0, 0, 6, null);
        Intrinsics.checkNotNull(strStr$default);
        String str2 = ToolsKt.getTAKEOVER_REASON_ALIASES().get(strStr$default);
        String str3 = str2 == null ? strStr$default : str2;
        if (!ToolsKt.getTAKEOVER_REASONS().contains(str3)) {
            throw new ArgError(HelperHandoff.KEY_REASON, "must be one of " + CollectionsKt.joinToString$default(ToolsKt.getTAKEOVER_REASONS(), "|", null, null, 0, null, null, 62, null));
        }
        String strStr$default2 = Args.str$default(args, "message", 0, 1000, 2, null);
        Intrinsics.checkNotNull(strStr$default2);
        ConfirmationRequest refusedPay = toolContext.getRefusedPay();
        if (!Intrinsics.areEqual(str3, AgentLoop.PAYMENT)) {
            refusedPay = null;
        }
        if (refusedPay != null) {
            toolContext.setRefusedPay(null);
        }
        String strStr$default3 = Args.str$default(args, "item", 0, 10000, 2, null);
        if (strStr$default3 != null && (content = ToolContextKt.capField(strStr$default3)) != null) {
            str = content;
        } else if (refusedPay != null) {
            String content = refusedPay.getContent();
            str = content;
        } else {
            str = null;
        }
        String strStr$default4 = Args.str$default(args, "amount", 0, 10000, 2, null);
        if (strStr$default4 == null || (strCapField = ToolContextKt.capField(strStr$default4)) == null) {
            amount = refusedPay != null ? refusedPay.getAmount() : null;
        } else {
            amount = strCapField;
        }
        String strStr$default5 = Args.str$default(args, "address", 0, 10000, 2, null);
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.HandToUser$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HandToUser.execute$lambda$3((JsonObjectBuilder) obj);
            }
        }), null, null, new Outcome.Takeover(str3, strStr$default2, str, amount, strStr$default5 != null ? ToolContextKt.capField(strStr$default5) : null), null, null, null, null, null, null, null, 0L, null, null, 16374, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "handedOver", (Boolean) true);
        return Unit.INSTANCE;
    }
}
