package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.vision.VisionService;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010 R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010!\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u000b¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/ViewImage;", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "concurrency", "Lcom/wangzan101/mika/core/tool/Concurrency;", "getConcurrency", "()Lcom/wangzan101/mika/core/tool/Concurrency;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "offered", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ROLE", "getROLE", "ROLE$delegate", "Lkotlin/Lazy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewImage implements SandboxTool {
    public static final ViewImage INSTANCE = new ViewImage();
    private static final Verb verb = Verb.ViewImage;
    private static final String label = "看图";
    private static final Risk risk = Risk.Read;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef("view_image", Prompts.INSTANCE.tool("view_image", new Pair[0]), MapsKt.mapOf(TuplesKt.to("path", ToolDefKt.str$default("Sandbox path of the image, absolute or relative to /workspace.", null, 2, null)), TuplesKt.to("question", ToolDefKt.str$default("What to look for in the image, 1-300 characters.", null, 2, null))), CollectionsKt.listOf("path"));

    /* JADX INFO: renamed from: ROLE$delegate, reason: from kotlin metadata */
    private static final Lazy ROLE = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.cap.sandbox.ViewImage$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ViewImage.ROLE_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.sandbox.ViewImage$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.ViewImage", f = "SandboxGroup.kt", i = {0, 0, 1}, l = {208, 214}, m = "execute", n = {"a", "ctx", "read"}, s = {"L$0", "L$1", "L$0"})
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
            return ViewImage.this.execute(null, null, this);
        }
    }

    private ViewImage() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return SandboxTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return SandboxTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext toolContext) {
        return SandboxTool.DefaultImpls.available(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return SandboxTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return SandboxTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return SandboxTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return SandboxTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return SandboxTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return SandboxTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return SandboxTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return SandboxTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return SandboxTool.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return SandboxTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return SandboxTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return SandboxTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return SandboxTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return SandboxTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return SandboxTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return SandboxTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return SandboxTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return SandboxTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return SandboxTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return SandboxTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return SandboxTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return SandboxTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return SandboxTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return SandboxTool.DefaultImpls.readOnly(this, jsonObject);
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
    public Concurrency getConcurrency() {
        return concurrency;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.cap.sandbox.SandboxTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return SandboxCapabilityKt.sandboxAvailable(ctx) && ctx.getConfig().getVision() != null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        Args args2;
        ToolContext toolContext2;
        String string;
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
        Object objRun = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRun);
                SandboxTools sandboxRunner = SandboxCapabilityKt.getSandboxRunner(toolContext);
                Intrinsics.checkNotNull(sandboxRunner);
                ViewImage$execute$read$1 viewImage$execute$read$1 = new ViewImage$execute$read$1(args, null);
                anonymousClass1.L$0 = args;
                anonymousClass1.L$1 = toolContext;
                anonymousClass1.label = 1;
                objRun = sandboxRunner.run(viewImage$execute$read$1, anonymousClass1);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                args2 = args;
                toolContext2 = toolContext;
            } else {
                if (i == 1) {
                    toolContext2 = (ToolContext) anonymousClass1.L$1;
                    Args args3 = (Args) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objRun);
                    args2 = args3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    toolExecution = (ToolExecution) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objRun);
                }
                return new ToolExecution(new JsonObject(MapsKt.plus(toolExecution.getContent(), TuplesKt.to("seen", JsonElementKt.JsonPrimitive((String) objRun)))), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            ToolExecution toolExecution2 = (ToolExecution) objRun;
            byte[] image = toolExecution2.getImage();
            if (image == null) {
                return toolExecution2;
            }
            VisionService vision = toolContext2.getConfig().getVision();
            if (vision == null) {
                return ToolResultsKt.fail$default("vision_unavailable", "No vision model is configured; read the image another way.", false, 4, null);
            }
            String strStr$default = Args.str$default(args2, "question", 0, 300, 2, null);
            if (strStr$default == null || (string = StringsKt.trim((CharSequence) strStr$default).toString()) == null) {
                string = "Describe this image and transcribe any text in it.";
            } else {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string == null) {
                    string = "Describe this image and transcribe any text in it.";
                }
            }
            String role = getROLE();
            List<byte[]> listListOf = CollectionsKt.listOf(image);
            anonymousClass1.L$0 = toolExecution2;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
            Object objAsk = vision.ask(role, string, listListOf, anonymousClass1);
            if (objAsk == coroutine_suspended) {
                return coroutine_suspended;
            }
            objRun = objAsk;
            toolExecution = toolExecution2;
            return new ToolExecution(new JsonObject(MapsKt.plus(toolExecution.getContent(), TuplesKt.to("seen", JsonElementKt.JsonPrimitive((String) objRun)))), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        } catch (ModelError e) {
            return ToolResultsKt.fail$default("vision_failed", "The vision model could not read the image: " + e.getMessage(), false, 4, null);
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ROLE_delegate$lambda$1() {
        return Prompts.INSTANCE.role("view_image");
    }

    private final String getROLE() {
        return (String) ROLE.getValue();
    }
}
