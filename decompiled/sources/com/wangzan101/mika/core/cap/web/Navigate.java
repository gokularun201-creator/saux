package com.wangzan101.mika.core.cap.web;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.DwellStop;
import com.wangzan101.mika.core.screen.uistate.DwellStopKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSessionKt;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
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
import com.wangzan101.mika.ui.terminal.TerminalActivity;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\tH\u0002J\"\u0010(\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016J&\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010/\u001a\u000200H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/Navigate;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "entry", "Lcom/wangzan101/mika/core/tool/Entry;", "getEntry", "()Lcom/wangzan101/mika/core/tool/Entry;", "logged", "", "getLogged", "()Z", "wideTarget", "getWideTarget", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "externalLink", ImagesContract.URL, "pkg", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "log", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Navigate implements WebTool {
    private static final ToolDef def;
    public static final Navigate INSTANCE = new Navigate();
    private static final Verb verb = Verb.Navigate;
    private static final String label = "打开网页";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Opens;
    private static final boolean logged = true;
    private static final boolean wideTarget = true;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Navigate$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Navigate", f = "Navigation.kt", i = {0, 0, 0, 1, 1}, l = {54, 55}, m = "execute", n = {"ctx", ImagesContract.URL, "newTab", "ctx", ImagesContract.URL}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1"})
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
            return Navigate.this.execute(null, null, this);
        }
    }

    private Navigate() {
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
    public GateTarget getGateTarget() {
        return WebTool.DefaultImpls.getGateTarget(this);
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
    public boolean getWithScreens() {
        return WebTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return WebTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return WebTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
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
        String olVar = Prompts.INSTANCE.tool("web_navigate", new Pair[0]);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "boolean");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "Open in a new tab instead of the current one (default false).");
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_navigate", olVar, MapsKt.mapOf(TuplesKt.to(ImagesContract.URL, ToolDefKt.str$default("Full http:// or https:// address.", null, 2, null)), TuplesKt.to("newTab", jsonObjectBuilder.build())), CollectionsKt.listOf(ImagesContract.URL));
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
    public Entry getEntry() {
        return entry;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return wideTarget;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125  */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:60:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x019c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        boolean zBool;
        ToolContext toolContext2;
        String str;
        String str2;
        boolean z;
        ToolContext toolContext3;
        final NavResult navResult;
        ExternalLink externalLink;
        final DownloadInfo download;
        String netError;
        JsonObjectBuilder jsonObjectBuilder;
        String upgradedFrom;
        PageDwell dwell;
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
        Object objNavigate = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objNavigate);
                    String strStr$default = Args.str$default(args, ImagesContract.URL, 0, 4000, 2, null);
                    Intrinsics.checkNotNull(strStr$default);
                    String string = StringsKt.trim((CharSequence) strStr$default).toString();
                    zBool = args.bool("newTab", false);
                    ExternalLink externalLinkExternal = WebUrlPolicy.INSTANCE.external(string);
                    if (externalLinkExternal != null) {
                        return INSTANCE.externalLink(externalLinkExternal.getUrl(), externalLinkExternal.getPackageName());
                    }
                    String strCheckNavigable = WebUrlPolicy.INSTANCE.checkNavigable(string);
                    if (strCheckNavigable != null) {
                        throw new ArgError(ImagesContract.URL, strCheckNavigable);
                    }
                    PageDwell dwell2 = WebCapabilityKt.getDwell(toolContext);
                    if (dwell2 != null) {
                        WebPort web = WebCapabilityKt.getWeb(toolContext);
                        toolContext2 = toolContext;
                        anonymousClass1.L$0 = toolContext2;
                        anonymousClass1.L$1 = string;
                        anonymousClass1.Z$0 = zBool;
                        anonymousClass1.label = 1;
                        Object objBefore$default = PageDwell.before$default(dwell2, string, web, false, anonymousClass1, 4, null);
                        if (objBefore$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = string;
                        objNavigate = objBefore$default;
                        z = zBool;
                    } else {
                        toolContext2 = toolContext;
                        str = string;
                    }
                    WebPort web2 = WebCapabilityKt.getWeb(toolContext2);
                    Intrinsics.checkNotNull(web2);
                    anonymousClass1.L$0 = toolContext2;
                    anonymousClass1.L$1 = str;
                    anonymousClass1.label = 2;
                    objNavigate = web2.navigate(str, zBool, anonymousClass1);
                    if (objNavigate == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    toolContext3 = toolContext2;
                    navResult = (NavResult) objNavigate;
                    externalLink = navResult.getExternalLink();
                    if (externalLink != null) {
                        return INSTANCE.externalLink(externalLink.getUrl(), externalLink.getPackageName());
                    }
                    ScreenContextKt.getSession(toolContext3).setLastSnapshot(null);
                    if (navResult.getLoaded()) {
                        dwell.seen(navResult.getTab().getUrl());
                    }
                    download = navResult.getDownload();
                    if (download != null) {
                        return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Navigate$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Navigate.execute$lambda$8$lambda$7(navResult, download, (JsonObjectBuilder) obj);
                            }
                        });
                    }
                    netError = navResult.getNetError();
                    if (netError == null) {
                        return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Navigate$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Navigate.execute$lambda$15(navResult, (JsonObjectBuilder) obj);
                            }
                        });
                    }
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "error", "navigation_failed");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "netError", netError);
                    upgradedFrom = navResult.getUpgradedFrom();
                    if (upgradedFrom != null) {
                        str = upgradedFrom;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, str);
                    if (navResult.getUpgradedFrom() != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "triedHttps", Boxing.boxBoolean(true));
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, "message", Feedback.INSTANCE.format("navigation_failed", TuplesKt.to("code", netError)));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                    return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
                if (i == 1) {
                    z = anonymousClass1.Z$0;
                    str2 = (String) anonymousClass1.L$1;
                    ToolContext toolContext4 = (ToolContext) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objNavigate);
                    toolContext2 = toolContext4;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) anonymousClass1.L$1;
                    toolContext3 = (ToolContext) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objNavigate);
                }
                navResult = (NavResult) objNavigate;
                externalLink = navResult.getExternalLink();
                if (externalLink != null) {
                    return INSTANCE.externalLink(externalLink.getUrl(), externalLink.getPackageName());
                }
                ScreenContextKt.getSession(toolContext3).setLastSnapshot(null);
                if (navResult.getLoaded() && (dwell = WebCapabilityKt.getDwell(toolContext3)) != null) {
                    dwell.seen(navResult.getTab().getUrl());
                }
                download = navResult.getDownload();
                if (download != null) {
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Navigate$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Navigate.execute$lambda$8$lambda$7(navResult, download, (JsonObjectBuilder) obj);
                        }
                    });
                }
                netError = navResult.getNetError();
                if (netError == null) {
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Navigate$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Navigate.execute$lambda$15(navResult, (JsonObjectBuilder) obj);
                        }
                    });
                }
                jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", "navigation_failed");
                JsonElementBuildersKt.put(jsonObjectBuilder, "netError", netError);
                upgradedFrom = navResult.getUpgradedFrom();
                if (upgradedFrom != null) {
                    str = upgradedFrom;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, str);
                if (navResult.getUpgradedFrom() != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "triedHttps", Boxing.boxBoolean(true));
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "message", Feedback.INSTANCE.format("navigation_failed", TuplesKt.to("code", netError)));
                JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                zBool = z;
                str = str2;
                WebPort web3 = WebCapabilityKt.getWeb(toolContext2);
                Intrinsics.checkNotNull(web3);
                anonymousClass1.L$0 = toolContext2;
                anonymousClass1.L$1 = str;
                anonymousClass1.label = 2;
                objNavigate = web3.navigate(str, zBool, anonymousClass1);
                if (objNavigate == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext3 = toolContext2;
                navResult = (NavResult) objNavigate;
                externalLink = navResult.getExternalLink();
                if (externalLink != null) {
                    return INSTANCE.externalLink(externalLink.getUrl(), externalLink.getPackageName());
                }
                ScreenContextKt.getSession(toolContext3).setLastSnapshot(null);
                if (navResult.getLoaded()) {
                    dwell.seen(navResult.getTab().getUrl());
                }
                download = navResult.getDownload();
                if (download != null) {
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Navigate$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Navigate.execute$lambda$8$lambda$7(navResult, download, (JsonObjectBuilder) obj);
                        }
                    });
                }
                netError = navResult.getNetError();
                if (netError == null) {
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Navigate$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Navigate.execute$lambda$15(navResult, (JsonObjectBuilder) obj);
                        }
                    });
                }
                jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", "navigation_failed");
                JsonElementBuildersKt.put(jsonObjectBuilder, "netError", netError);
                upgradedFrom = navResult.getUpgradedFrom();
                if (upgradedFrom != null) {
                    str = upgradedFrom;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, str);
                if (navResult.getUpgradedFrom() != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "triedHttps", Boxing.boxBoolean(true));
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "message", Feedback.INSTANCE.format("navigation_failed", TuplesKt.to("code", netError)));
                JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            } catch (DwellStop e) {
                return DwellStopKt.dwellStopped(e);
            }
        } catch (WebDialogOpen unused) {
            return ToolResultsKt.failCode(WebPortKt.DIALOG_OPEN);
        } catch (WebTabCrashed unused2) {
            return ToolResultsKt.failCode(WebScreen.TAB_CRASHED);
        } catch (WebTabHandedOver unused3) {
            return ToolResultsKt.failCode(WebScreen.HANDED_OVER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$8$lambda$7(NavResult navResult, DownloadInfo downloadInfo, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "loaded", (Boolean) false);
        JsonElementBuildersKt.put(ok, "tabId", navResult.getTab().getTabId());
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "file", downloadInfo.getFile());
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, downloadInfo.getStatus());
        JsonElementBuildersKt.put(jsonObjectBuilder, "bytes", Long.valueOf(downloadInfo.getBytes()));
        String mime = downloadInfo.getMime();
        if (mime != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "mime", mime);
        }
        String error = downloadInfo.getError();
        if (error != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        }
        Unit unit = Unit.INSTANCE;
        ok.put("download", jsonObjectBuilder.build());
        JsonElementBuildersKt.put(ok, "hint", Feedback.INSTANCE.format("navigate_became_download", TuplesKt.to("file", JsonElementKt.JsonPrimitive(downloadInfo.getFile()).toString()), TuplesKt.to(NotificationCompat.CATEGORY_STATUS, downloadInfo.getStatus())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$15(NavResult navResult, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        PageDialog dialog = navResult.getDialog();
        if (dialog != null) {
            ok.put("dialog", ScreenSessionKt.dialogJson(dialog));
        }
        String upgradedFrom = navResult.getUpgradedFrom();
        if (upgradedFrom != null) {
            JsonElementBuildersKt.put(ok, "upgradedToHttps", (Boolean) true);
            JsonElementBuildersKt.put(ok, "requestedUrl", upgradedFrom);
        }
        JsonElementBuildersKt.put(ok, "tabId", navResult.getTab().getTabId());
        JsonElementBuildersKt.put(ok, ImagesContract.URL, navResult.getTab().getUrl());
        JsonElementBuildersKt.put(ok, TerminalActivity.EXTRA_TITLE, navResult.getTab().getTitle());
        Integer httpStatus = navResult.getHttpStatus();
        if (httpStatus != null) {
            JsonElementBuildersKt.put(ok, "httpStatus", Integer.valueOf(httpStatus.intValue()));
        }
        JsonElementBuildersKt.put(ok, "loaded", Boolean.valueOf(navResult.getLoaded()));
        JsonElementBuildersKt.put(ok, "newTab", Boolean.valueOf(navResult.getNewTab()));
        if (Intrinsics.areEqual((Object) navResult.getSettled(), (Object) false)) {
            JsonElementBuildersKt.put(ok, "settled", (Boolean) false);
        }
        if (navResult.getDialog() != null) {
            JsonElementBuildersKt.put(ok, "hint", Feedback.INSTANCE.get("page_dialog"));
        } else if (!navResult.getLoaded()) {
            JsonElementBuildersKt.put(ok, "hint", Feedback.INSTANCE.get("page_loading"));
        } else if (Intrinsics.areEqual((Object) navResult.getSettled(), (Object) false)) {
            JsonElementBuildersKt.put(ok, "hint", ToolResultsKt.getHINT_NOT_SETTLED());
        }
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, ImagesContract.URL);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        return CollectionsKt.listOfNotNull(NavigationKt.pageFact(getName(), r));
    }

    private final ToolExecution externalLink(String url, String pkg) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", "external_app_link");
        JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, url);
        if (pkg != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, pkg);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", Feedback.INSTANCE.get("external_app_link"));
        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", (Boolean) true);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
