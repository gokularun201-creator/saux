package com.wangzan101.mika.core.self;

import com.wangzan101.mika.core.action.ActionRisk;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.AskPort;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SelfTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010#J\"\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/self/MikaLoginSite;", "Lcom/wangzan101/mika/core/self/SelfTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "approvalRisk", "Lcom/wangzan101/mika/core/action/Risk;", "getApprovalRisk", "()Lcom/wangzan101/mika/core/action/Risk;", "logged", "", "getLogged", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaLoginSite implements SelfTool {
    public static final MikaLoginSite INSTANCE = new MikaLoginSite();
    private static final Verb verb = Verb.SelfLogin;
    private static final String label = "请你登录网站";
    private static final Risk risk = Risk.External;
    private static final com.wangzan101.mika.core.action.Risk approvalRisk = new com.wangzan101.mika.core.action.Risk(ActionRisk.External, false, null, 6, null);
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("mika_login_site", Prompts.INSTANCE.tool("mika_login_site", new Pair[0]), MapsKt.mapOf(TuplesKt.to("host", ToolDefKt.str$default("Site host to sign in to, e.g. example.com.", null, 2, null))), CollectionsKt.listOf("host"));

    /* JADX INFO: renamed from: com.wangzan101.mika.core.self.MikaLoginSite$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelfTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.self.MikaLoginSite", f = "SelfTools.kt", i = {0, 0, 0, 1, 1, 1}, l = {316, 322, 324}, m = "execute", n = {"ctx", "host", "port", "host", "port", "consent"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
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
            return MikaLoginSite.this.execute(null, null, this);
        }
    }

    private MikaLoginSite() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return SelfTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return SelfTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return SelfTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return SelfTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return SelfTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return SelfTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return SelfTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return SelfTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return SelfTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return SelfTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return SelfTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.self.SelfTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return SelfTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return SelfTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return SelfTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return SelfTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return SelfTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return SelfTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return SelfTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return SelfTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return SelfTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return SelfTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return SelfTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return SelfTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return SelfTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return SelfTool.DefaultImpls.readOnly(this, jsonObject);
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
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return approvalRisk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.self.SelfTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getConfig().getSelfOperate() != null;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0128  */
    /* JADX WARN: Code duplicated, block: B:46:0x0131  */
    /* JADX WARN: Code duplicated, block: B:48:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        SelfPort selfPortOperate;
        ToolContext toolContext2;
        String str;
        String str2;
        SelfConsent selfConsent;
        SelfPort selfPort;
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
        Object objLoginSite = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                selfPortOperate = (SelfPort) anonymousClass1.L$2;
                String str3 = (String) anonymousClass1.L$1;
                ToolContext toolContext3 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objLoginSite);
                str = str3;
                toolContext2 = toolContext3;
            } else if (i == 2) {
                selfConsent = (SelfConsent) anonymousClass1.L$2;
                selfPort = (SelfPort) anonymousClass1.L$1;
                str2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objLoginSite);
                if (!Intrinsics.areEqual((String) objLoginSite, selfConsent.getAllow())) {
                    return ToolResultsKt.fail$default("declined", "The user did not approve opening the sign-in page.", false, 4, null);
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
                objLoginSite = selfPort.loginSite(str2, anonymousClass1);
                if (objLoginSite == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLoginSite);
            }
            return new ToolExecution(SelfPortKt.toJson((SelfResult) objLoginSite), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        ResultKt.throwOnFailure(objLoginSite);
        String strStr$default = Args.str$default(args, "host", 0, 300, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        String strHostOf = SelfUrlPolicy.INSTANCE.hostOf(StringsKt.trim((CharSequence) strStr$default).toString());
        if (strHostOf == null) {
            return ToolResultsKt.fail$default("invalid_host", "host must be a site host such as example.com", false, 4, null);
        }
        selfPortOperate = SelfToolsKt.operate(toolContext);
        toolContext2 = toolContext;
        anonymousClass1.L$0 = toolContext2;
        anonymousClass1.L$1 = strHostOf;
        anonymousClass1.L$2 = selfPortOperate;
        anonymousClass1.label = 1;
        Object objBrowserState = selfPortOperate.browserState(anonymousClass1);
        if (objBrowserState == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = strHostOf;
        objLoginSite = objBrowserState;
        SelfBrowserState selfBrowserState = (SelfBrowserState) objLoginSite;
        if (selfBrowserState.getLoaned()) {
            return ToolResultsKt.fail$default("page_in_use", "That page is borrowed by a task right now; do not take it over.", false, 4, null);
        }
        if (toolContext2.getSelfBrowserOps() >= 5) {
            return ToolResultsKt.fail$default("rate_limited", "At most 5 browser actions per task.", false, 4, null);
        }
        AskPort ask = toolContext2.getAsk();
        if (ask == null) {
            return ToolResultsKt.fail$default("needs_user", "No one can be asked to approve the sign-in page; nothing was opened.", false, 4, null);
        }
        SelfConsent selfConsentLoginConsent = selfPortOperate.loginConsent(str, selfBrowserState.getPageOpen());
        toolContext2.setSelfBrowserOps(toolContext2.getSelfBrowserOps() + 1);
        String prompt = selfConsentLoginConsent.getPrompt();
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{selfConsentLoginConsent.getAllow(), selfConsentLoginConsent.getDeny()});
        anonymousClass1.L$0 = str;
        anonymousClass1.L$1 = selfPortOperate;
        anonymousClass1.L$2 = selfConsentLoginConsent;
        anonymousClass1.label = 2;
        Object objAwaitAnswer = ask.awaitAnswer(prompt, listListOf, anonymousClass1);
        if (objAwaitAnswer == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str;
        SelfPort selfPort2 = selfPortOperate;
        selfConsent = selfConsentLoginConsent;
        objLoginSite = objAwaitAnswer;
        selfPort = selfPort2;
        if (!Intrinsics.areEqual((String) objLoginSite, selfConsent.getAllow())) {
            return ToolResultsKt.fail$default("declined", "The user did not approve opening the sign-in page.", false, 4, null);
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 3;
        objLoginSite = selfPort.loginSite(str2, anonymousClass1);
        if (objLoginSite == coroutine_suspended) {
            return coroutine_suspended;
        }
        return new ToolExecution(SelfPortKt.toJson((SelfResult) objLoginSite), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, "host");
    }
}
