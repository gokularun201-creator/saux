package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.WebInfo;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.List;
import kotlin.Metadata;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: WebScriptTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/WebScriptTool;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "composite", "", "getComposite", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebScriptTool implements WebTool {
    private static final ToolDef def;
    public static final WebScriptTool INSTANCE = new WebScriptTool();
    private static final Verb verb = Verb.Script;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.WebScriptTool$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebScriptTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.WebScriptTool", f = "WebScriptTool.kt", i = {0, 0}, l = {50}, m = "execute", n = {"ctx", "calls"}, s = {"L$0", "L$1"})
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
            return WebScriptTool.this.execute(null, null, this);
        }
    }

    private WebScriptTool() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return WebTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return WebTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.cap.web.WebTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext toolContext) {
        return WebTool.DefaultImpls.available(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return WebTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return WebTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return WebTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.cap.web.WebTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return WebTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return WebTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return WebTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return WebTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return WebTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return WebTool.DefaultImpls.getLabel(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return WebTool.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return WebTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return WebTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return WebTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return WebTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return WebTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return WebTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return WebTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return WebTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return WebTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return WebTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return WebTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return WebTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return WebTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return WebTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return WebTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return WebTool.DefaultImpls.readOnly(this, jsonObject);
    }

    static {
        String olVar = Prompts.INSTANCE.tool("web_script", TuplesKt.to("max_actions", 20), TuplesKt.to("max_reads", 40), TuplesKt.to("max_seconds", 60));
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder, "minLength", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxLength", (Number) 8000);
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "Body of an async function, e.g. `const s = await mika.snapshot(); return s.elements.filter(e => e.role === 'link').map(e => e.name);`");
        Unit unit = Unit.INSTANCE;
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "integer");
        JsonElementBuildersKt.put(jsonObjectBuilder2, "minimum", (Number) 1000);
        JsonElementBuildersKt.put(jsonObjectBuilder2, "maximum", (Number) 60000);
        JsonElementBuildersKt.put(jsonObjectBuilder2, "description", "Time limit for the whole script, 1000-60000 ms (default 30000).");
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("web_script", olVar, MapsKt.mapOf(TuplesKt.to("code", jsonObjectBuilder.build()), TuplesKt.to("timeoutMs", jsonObjectBuilder2.build())), CollectionsKt.listOf("code"));
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return composite;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ToolContext toolContext2;
        ScriptCalls scriptCalls;
        ToolContext toolContext3;
        ScriptRun.Failed failed;
        String message;
        String contentOrNull;
        JsonObject jsonObject;
        String url;
        WebInfo web;
        WebInfo web2;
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
        Object objRunScript = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRunScript);
            String strStr$default = Args.str$default(args, "code", 0, 8000, 2, null);
            Intrinsics.checkNotNull(strStr$default);
            String strCodeProblem = PageScriptProtocol.INSTANCE.codeProblem(strStr$default);
            if (strCodeProblem != null) {
                throw new ArgError("code", strCodeProblem);
            }
            Integer numM7932int = args.m7932int("timeoutMs", 1000, 60000);
            long jIntValue = numM7932int != null ? numM7932int.intValue() : 30000;
            ScriptCalls scriptCalls2 = new ScriptCalls(toolContext.getCallId(), toolContext.getSub(), toolContext.getTools());
            try {
                WebPort web3 = WebCapabilityKt.getWeb(toolContext);
                Intrinsics.checkNotNull(web3);
                ScriptCalls scriptCalls3 = scriptCalls2;
                toolContext2 = toolContext;
                try {
                    anonymousClass2.L$0 = toolContext2;
                    anonymousClass2.L$1 = scriptCalls2;
                    anonymousClass2.label = 1;
                    objRunScript = web3.runScript(strStr$default, jIntValue, scriptCalls3, anonymousClass2);
                    if (objRunScript == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    scriptCalls = scriptCalls2;
                    toolContext3 = toolContext2;
                } catch (ScriptAbort e) {
                    e = e;
                    scriptCalls = scriptCalls2;
                    String error = e.getError();
                    message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    failed = new ScriptRun.Failed(error, message, null, 4, null);
                    toolContext3 = toolContext2;
                } catch (WebDialogOpen unused) {
                    scriptCalls = scriptCalls2;
                    failed = new ScriptRun.Failed(WebPortKt.DIALOG_OPEN, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebPortKt.DIALOG_OPEN), null, 4, null);
                    toolContext3 = toolContext2;
                } catch (WebTabCrashed unused2) {
                    scriptCalls = scriptCalls2;
                    failed = new ScriptRun.Failed(WebScreen.TAB_CRASHED, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebScreen.TAB_CRASHED), null, 4, null);
                    toolContext3 = toolContext2;
                } catch (WebTabHandedOver unused3) {
                    scriptCalls = scriptCalls2;
                    failed = new ScriptRun.Failed(WebScreen.HANDED_OVER, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebScreen.HANDED_OVER), null, 4, null);
                    toolContext3 = toolContext2;
                }
            } catch (ScriptAbort e2) {
                e = e2;
                toolContext2 = toolContext;
            } catch (WebDialogOpen unused4) {
                toolContext2 = toolContext;
            } catch (WebTabCrashed unused5) {
                toolContext2 = toolContext;
            } catch (WebTabHandedOver unused6) {
                toolContext2 = toolContext;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            scriptCalls = (ScriptCalls) anonymousClass2.L$1;
            toolContext3 = (ToolContext) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(objRunScript);
            } catch (ScriptAbort e3) {
                e = e3;
                toolContext2 = toolContext3;
                String error2 = e.getError();
                message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                failed = new ScriptRun.Failed(error2, message, null, 4, null);
                toolContext3 = toolContext2;
            } catch (WebDialogOpen unused7) {
                toolContext2 = toolContext3;
                failed = new ScriptRun.Failed(WebPortKt.DIALOG_OPEN, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebPortKt.DIALOG_OPEN), null, 4, null);
                toolContext3 = toolContext2;
            } catch (WebTabCrashed unused8) {
                toolContext2 = toolContext3;
                failed = new ScriptRun.Failed(WebScreen.TAB_CRASHED, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebScreen.TAB_CRASHED), null, 4, null);
                toolContext3 = toolContext2;
            } catch (WebTabHandedOver unused9) {
                toolContext2 = toolContext3;
                failed = new ScriptRun.Failed(WebScreen.HANDED_OVER, (String) MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), WebScreen.HANDED_OVER), null, 4, null);
                toolContext3 = toolContext2;
            }
        }
        failed = (ScriptRun) objRunScript;
        JsonObject jsonObjectContent = scriptCalls.content(failed);
        Object obj = jsonObjectContent.get((Object) "result");
        Observation observationWebRead$default = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || Intrinsics.areEqual(contentOrNull, AbstractJsonLexerKt.NULL)) {
            contentOrNull = null;
        }
        if (contentOrNull != null) {
            ScreenSnapshot lastSnapshot = ScreenContextKt.getLastSnapshot(toolContext3);
            if (lastSnapshot == null || (web2 = lastSnapshot.getWeb()) == null || (url = web2.getUrl()) == null) {
                url = "当前网页";
            }
            String str = "页面脚本的结果(" + url + ")\n" + contentOrNull;
            ScreenSnapshot lastSnapshot2 = ScreenContextKt.getLastSnapshot(toolContext3);
            observationWebRead$default = PageReadsKt.webRead$default(str, (lastSnapshot2 == null || (web = lastSnapshot2.getWeb()) == null) ? null : web.getUrl(), null, 4, null);
        }
        if (contentOrNull == null) {
            jsonObject = jsonObjectContent;
        } else {
            jsonObject = new JsonObject(MapsKt.plus(MapsKt.plus(jsonObjectContent, TuplesKt.to("result", JsonElementKt.JsonPrimitive(Untrusted.INSTANCE.wrapWithin(contentOrNull, 20000)))), TuplesKt.to("truncated", JsonElementKt.JsonPrimitive(Boxing.boxBoolean(Intrinsics.areEqual(jsonObjectContent.get((Object) "truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))) || contentOrNull.length() > 19975)))));
        }
        return new ToolExecution(jsonObject, null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null).observing(observationWebRead$default);
    }
}
