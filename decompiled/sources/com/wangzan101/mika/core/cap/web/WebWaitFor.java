package com.wangzan101.mika.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ArgError;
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
import kotlin.Metadata;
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
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PageReads.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/WebWaitFor;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "yieldsToSteer", "", "getYieldsToSteer", "()Z", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebWaitFor implements WebTool {
    private static final ToolDef def;
    public static final WebWaitFor INSTANCE = new WebWaitFor();
    private static final Verb verb = Verb.WaitFor;
    private static final String label = "等网页变化";
    private static final boolean yieldsToSteer = true;
    private static final Risk risk = Risk.Read;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.WebWaitFor$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageReads.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.WebWaitFor", f = "PageReads.kt", i = {0, 0}, l = {230}, m = "execute", n = {"cond", "seconds"}, s = {"L$0", "D$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebWaitFor.this.execute(null, null, this);
        }
    }

    private WebWaitFor() {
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
    public boolean getComposite() {
        return WebTool.DefaultImpls.getComposite(this);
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
        String olVar = Prompts.INSTANCE.tool("web_wait_for", TuplesKt.to("max_seconds", 15));
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "number");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "0.5-15 seconds (default 5).");
        JsonElementBuildersKt.put(jsonObjectBuilder, "minimum", Double.valueOf(0.5d));
        JsonElementBuildersKt.put(jsonObjectBuilder, "maximum", (Number) 15);
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_wait_for", olVar, MapsKt.mapOf(TuplesKt.to("condition", ToolDefKt.str("What to wait for.", CollectionsKt.listOf((Object[]) new String[]{"text_present", "text_absent", "url_contains", "network_idle"}))), TuplesKt.to("value", ToolDefKt.str$default("The text or url fragment; required except for network_idle.", null, 2, null)), TuplesKt.to("seconds", jsonObjectBuilder.build())), CollectionsKt.listOf("condition"));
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
    public boolean getYieldsToSteer() {
        return yieldsToSteer;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        final String str;
        final double d;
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
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strStr$default = Args.str$default(args, "condition", 0, 0, 6, null);
                Intrinsics.checkNotNull(strStr$default);
                WaitKind waitKindOf = WaitKind.INSTANCE.of(strStr$default);
                if (waitKindOf == null) {
                    throw new ArgError("condition", "must be one of " + CollectionsKt.joinToString$default(WaitKind.getEntries(), "|", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.web.WebWaitFor$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WebWaitFor.execute$lambda$1((WaitKind) obj2);
                        }
                    }, 30, null));
                }
                String strStr$default2 = Args.str$default(args, "value", 0, 500, 2, null);
                if (waitKindOf != WaitKind.NETWORK_IDLE && strStr$default2 == null) {
                    throw new ArgError("value", "required for " + strStr$default);
                }
                Double dNumber = args.number("seconds");
                double dDoubleValue = dNumber != null ? dNumber.doubleValue() : 5.0d;
                if (dDoubleValue < 0.5d || dDoubleValue > 15.0d) {
                    throw new ArgError("seconds", "must be between 0.5 and 15");
                }
                WebPort web = WebCapabilityKt.getWeb(toolContext);
                Intrinsics.checkNotNull(web);
                anonymousClass2.L$0 = strStr$default;
                anonymousClass2.D$0 = dDoubleValue;
                anonymousClass2.label = 1;
                Object objWaitFor = web.waitFor(waitKindOf, strStr$default2, (long) (((double) 1000) * dDoubleValue), anonymousClass2);
                if (objWaitFor == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = strStr$default;
                obj = objWaitFor;
                d = dDoubleValue;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d = anonymousClass2.D$0;
                str = (String) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
            }
            final WaitOutcome waitOutcome = (WaitOutcome) obj;
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.WebWaitFor$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WebWaitFor.execute$lambda$3(str, waitOutcome, d, (JsonObjectBuilder) obj2);
                }
            });
        } catch (DevtoolsUnavailable unused) {
            return ToolResultsKt.failCode(WebPortKt.DEVTOOLS_UNAVAILABLE);
        } catch (WebDialogOpen unused2) {
            return ToolResultsKt.failCode(WebPortKt.DIALOG_OPEN);
        } catch (WebTabCrashed unused3) {
            return ToolResultsKt.failCode(WebScreen.TAB_CRASHED);
        } catch (WebTabHandedOver unused4) {
            return ToolResultsKt.failCode(WebScreen.HANDED_OVER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$1(WaitKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getWire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(String str, WaitOutcome waitOutcome, double d, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "condition", str);
        JsonElementBuildersKt.put(ok, "met", Boolean.valueOf(waitOutcome.getMet()));
        JsonElementBuildersKt.put(ok, "waitedMs", Long.valueOf(waitOutcome.getWaitedMs()));
        String url = waitOutcome.getUrl();
        if (url != null) {
            JsonElementBuildersKt.put(ok, ImagesContract.URL, Redactor.network$default(Redactor.INSTANCE, url, null, null, 6, null).getUrl());
        }
        if (!waitOutcome.getMet()) {
            JsonElementBuildersKt.put(ok, "hint", Feedback.INSTANCE.format("wait_not_met", TuplesKt.to("seconds", Double.valueOf(d))));
        }
        return Unit.INSTANCE;
    }
}
