package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.SiteCommand;
import com.wangzan101.mika.core.learn.knowledge.SiteCommandFile;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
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
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ReadScriptTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/RunSiteCommand;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentUrl", "(Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunSiteCommand implements WebTool {
    private static final ToolDef def;
    public static final RunSiteCommand INSTANCE = new RunSiteCommand();
    private static final Verb verb = Verb.SiteCommand;
    private static final String label = "运行站点命令";
    private static final Risk risk = Risk.Read;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.RunSiteCommand$currentUrl$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.RunSiteCommand", f = "ReadScriptTool.kt", i = {0}, l = {112}, m = "currentUrl", n = {"ctx"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return RunSiteCommand.this.currentUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.RunSiteCommand$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReadScriptTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.RunSiteCommand", f = "ReadScriptTool.kt", i = {0, 0, 0, 0}, l = {TaskService.REQUEST_CLOSE_KEPT, 107}, m = "execute", n = {"ctx", "name", "args", "timeout"}, s = {"L$0", "L$1", "L$2", "I$0"})
    static final class C13151 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13151(Continuation<? super C13151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunSiteCommand.this.execute(null, null, this);
        }
    }

    private RunSiteCommand() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return WebTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return WebTool.DefaultImpls.approvalRisk(this, jsonObject);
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
        String olVar = Prompts.INSTANCE.tool("web_run_site_command", TuplesKt.to("result_max", 20000));
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "object");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "Arguments the command declares, name to value (omit when it takes none).");
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_run_site_command", olVar, MapsKt.mapOf(TuplesKt.to("name", ToolDefKt.str$default("Command name, as listed for the current site.", null, 2, null)), TuplesKt.to("args", jsonObjectBuilder.build()), TuplesKt.to("timeoutMs", ReadScriptToolKt.timeoutProp())), CollectionsKt.listOf("name"));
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

    @Override // com.wangzan101.mika.core.cap.web.WebTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        GuideCatalog skills;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (WebCapabilityKt.getWeb(ctx) == null || (skills = ctx.getConfig().getSkills()) == null || !skills.hasSiteCommands()) ? false : true;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        C13151 c13151;
        JsonObject jsonObject;
        int iIntValue;
        JsonObject jsonObject2;
        String str;
        ToolContext toolContext2;
        Object next;
        String str2;
        if (continuation instanceof C13151) {
            c13151 = (C13151) continuation;
            if ((c13151.label & Integer.MIN_VALUE) != 0) {
                c13151.label -= Integer.MIN_VALUE;
            } else {
                c13151 = new C13151(continuation);
            }
        } else {
            c13151 = new C13151(continuation);
        }
        C13151 c13152 = c13151;
        Object script = c13152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13152.label;
        if (i != 0) {
            if (i == 1) {
                int i2 = c13152.I$0;
                JsonObject jsonObject3 = (JsonObject) c13152.L$2;
                String str3 = (String) c13152.L$1;
                ToolContext toolContext3 = (ToolContext) c13152.L$0;
                ResultKt.throwOnFailure(script);
                iIntValue = i2;
                str = str3;
                toolContext2 = toolContext3;
                jsonObject2 = jsonObject3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(script);
            }
        }
        ResultKt.throwOnFailure(script);
        String strStr$default = Args.str$default(args, "name", 0, 40, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        String string = StringsKt.trim((CharSequence) strStr$default).toString();
        JsonElement jsonElement = (JsonElement) args.getO().get("args");
        if (jsonElement == null || (jsonElement instanceof JsonNull)) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        } else {
            if (!(jsonElement instanceof JsonObject)) {
                throw new ArgError("args", "must be an object");
            }
            jsonObject = (JsonObject) jsonElement;
        }
        Integer numM7932int = args.m7932int("timeoutMs", 1000, 30000);
        iIntValue = numM7932int != null ? numM7932int.intValue() : 10000;
        c13152.L$0 = toolContext;
        c13152.L$1 = string;
        c13152.L$2 = jsonObject;
        c13152.I$0 = iIntValue;
        c13152.label = 1;
        Object objCurrentUrl = currentUrl(toolContext, c13152);
        if (objCurrentUrl == coroutine_suspended) {
            return coroutine_suspended;
        }
        jsonObject2 = jsonObject;
        script = objCurrentUrl;
        str = string;
        toolContext2 = toolContext;
        String str4 = (String) script;
        if (str4 == null) {
            return ToolResultsKt.failCode("no_tab_open");
        }
        String strOf = UrlHost.INSTANCE.of(str4);
        if (strOf == null) {
            return ToolResultsKt.fail$default("unknown_command", "The current page (" + str4 + ") is not on a site with commands.", false, 4, null);
        }
        GuideCatalog skills = toolContext2.getConfig().getSkills();
        List<SiteCommand> listSiteCommands = skills != null ? skills.siteCommands(strOf) : null;
        if (listSiteCommands == null) {
            listSiteCommands = CollectionsKt.emptyList();
        }
        List<SiteCommand> list = listSiteCommands;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SiteCommand) next).getDecl().getName(), str));
        SiteCommand siteCommand = (SiteCommand) next;
        if (siteCommand == null) {
            if (listSiteCommands.isEmpty()) {
                str2 = strOf + " has no site commands; read the page with web_read_page or web_evaluate_js.";
            } else {
                str2 = strOf + " has no command '" + str + "'. Its commands: " + CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.web.RunSiteCommand$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunSiteCommand.execute$lambda$2((SiteCommand) obj);
                    }
                }, 31, null) + ".";
            }
            return ToolResultsKt.fail$default("unknown_command", str2, false, 4, null);
        }
        String strCheckArgs = SiteCommandFile.INSTANCE.checkArgs(siteCommand.getDecl(), jsonObject2);
        if (strCheckArgs != null) {
            throw new ArgError("args", strCheckArgs);
        }
        String body = siteCommand.getBody();
        String str5 = "站点命令 " + siteCommand.getSite() + "/" + siteCommand.getDecl().getName() + " 的结果";
        c13152.L$0 = null;
        c13152.L$1 = null;
        c13152.L$2 = null;
        c13152.label = 2;
        script = ReadScriptToolKt.readScript(toolContext2, body, jsonObject2, iIntValue, str5, c13152);
        return script == coroutine_suspended ? coroutine_suspended : script;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$2(SiteCommand it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDecl().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object currentUrl(ToolContext toolContext, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        List listEmptyList;
        Object next;
        WebInfo web;
        String url;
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
        Object objTabs = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objTabs);
                WebPort web2 = WebCapabilityKt.getWeb(toolContext);
                Intrinsics.checkNotNull(web2);
                anonymousClass1.L$0 = toolContext;
                anonymousClass1.label = 1;
                objTabs = web2.tabs(anonymousClass1);
                if (objTabs == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objTabs);
            }
            listEmptyList = (List) objTabs;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Iterator it = listEmptyList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((TabInfo) next).getCurrent());
        TabInfo tabInfo = (TabInfo) next;
        if (tabInfo != null && (url = tabInfo.getUrl()) != null) {
            if (StringsKt.isBlank(url)) {
                url = null;
            }
            if (url != null) {
                return url;
            }
        }
        ScreenSnapshot lastSnapshot = ScreenContextKt.getLastSnapshot(toolContext);
        if (lastSnapshot == null || (web = lastSnapshot.getWeb()) == null) {
            return null;
        }
        return web.getUrl();
    }
}
