package com.wangzan101.mika.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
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
import java.util.ArrayList;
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
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ \u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J&\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/cap/web/Tabs;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "logged", "", "getLogged", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "log", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabs implements WebTool {
    public static final Tabs INSTANCE = new Tabs();
    private static final Verb verb = Verb.Tabs;
    private static final String label = "切换网页标签";
    private static final Risk risk = Risk.Write;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("web_tabs", Prompts.INSTANCE.tool("web_tabs", new Pair[0]), MapsKt.mapOf(TuplesKt.to("action", ToolDefKt.str("What to do.", CollectionsKt.listOf((Object[]) new String[]{"list", "switch", AppAfterTask.CLOSE}))), TuplesKt.to("tabId", ToolDefKt.str$default("Tab to switch to or close; required for switch and close.", null, 2, null))), CollectionsKt.listOf("action"));

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Tabs$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Tabs", f = "Navigation.kt", i = {1, 1, 2, 2}, l = {133, 142, 150}, m = "execute", n = {"ctx", "id", "ctx", "id"}, s = {"L$0", "L$1", "L$0", "L$1"})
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
            return Tabs.this.execute(null, null, this);
        }
    }

    private Tabs() {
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
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        final String strStr$default;
        final TabInfo tabInfo;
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
        Object objSwitchTab = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objSwitchTab);
                    final List list = (List) objSwitchTab;
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Tabs$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Tabs.execute$lambda$2(list, (JsonObjectBuilder) obj);
                        }
                    });
                }
                if (i == 2) {
                    String str = (String) anonymousClass1.L$1;
                    ToolContext toolContext3 = (ToolContext) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objSwitchTab);
                    strStr$default = str;
                    toolContext2 = toolContext3;
                    tabInfo = (TabInfo) objSwitchTab;
                    if (tabInfo == null) {
                        return ToolResultsKt.fail$default("tab_not_found", Feedback.INSTANCE.format("tab_not_found", TuplesKt.to("id", strStr$default)), false, 4, null);
                    }
                    ScreenContextKt.getSession(toolContext2).setLastSnapshot(null);
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Tabs$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Tabs.execute$lambda$3(tabInfo, (JsonObjectBuilder) obj);
                        }
                    });
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) anonymousClass1.L$1;
                ToolContext toolContext4 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSwitchTab);
                strStr$default = str2;
                toolContext2 = toolContext4;
                if (!((Boolean) objSwitchTab).booleanValue()) {
                    return ToolResultsKt.fail$default("tab_not_found", Feedback.INSTANCE.format("tab_not_found", TuplesKt.to("id", strStr$default)), false, 4, null);
                }
                ScreenContextKt.getSession(toolContext2).setLastSnapshot(null);
                return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Tabs$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Tabs.execute$lambda$4(strStr$default, (JsonObjectBuilder) obj);
                    }
                });
            }
            ResultKt.throwOnFailure(objSwitchTab);
            String strStr$default2 = Args.str$default(args, "action", 0, 0, 6, null);
            Intrinsics.checkNotNull(strStr$default2);
            strStr$default = Args.str$default(args, "tabId", 0, 200, 2, null);
            WebPort web = WebCapabilityKt.getWeb(toolContext);
            Intrinsics.checkNotNull(web);
            int iHashCode = strStr$default2.hashCode();
            if (iHashCode != -889473228) {
                if (iHashCode != 3322014) {
                    if (iHashCode == 94756344 && strStr$default2.equals(AppAfterTask.CLOSE)) {
                        if (strStr$default == null) {
                            throw new ArgError("tabId", "required for close");
                        }
                        anonymousClass1.L$0 = toolContext2;
                        anonymousClass1.L$1 = strStr$default;
                        anonymousClass1.label = 3;
                        objSwitchTab = web.closeTab(strStr$default, anonymousClass1);
                        if (objSwitchTab == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!((Boolean) objSwitchTab).booleanValue()) {
                            return ToolResultsKt.fail$default("tab_not_found", Feedback.INSTANCE.format("tab_not_found", TuplesKt.to("id", strStr$default)), false, 4, null);
                        }
                        ScreenContextKt.getSession(toolContext2).setLastSnapshot(null);
                        return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Tabs$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Tabs.execute$lambda$4(strStr$default, (JsonObjectBuilder) obj);
                            }
                        });
                    }
                } else if (strStr$default2.equals("list")) {
                    anonymousClass1.label = 1;
                    objSwitchTab = web.tabs(anonymousClass1);
                    if (objSwitchTab == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    final List list2 = (List) objSwitchTab;
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Tabs$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Tabs.execute$lambda$2(list2, (JsonObjectBuilder) obj);
                        }
                    });
                }
            } else if (strStr$default2.equals("switch")) {
                if (strStr$default == null) {
                    throw new ArgError("tabId", "required for switch");
                }
                anonymousClass1.L$0 = toolContext2;
                anonymousClass1.L$1 = strStr$default;
                anonymousClass1.label = 2;
                objSwitchTab = web.switchTab(strStr$default, anonymousClass1);
                if (objSwitchTab == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tabInfo = (TabInfo) objSwitchTab;
                if (tabInfo == null) {
                    return ToolResultsKt.fail$default("tab_not_found", Feedback.INSTANCE.format("tab_not_found", TuplesKt.to("id", strStr$default)), false, 4, null);
                }
                ScreenContextKt.getSession(toolContext2).setLastSnapshot(null);
                return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Tabs$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Tabs.execute$lambda$3(tabInfo, (JsonObjectBuilder) obj);
                    }
                });
            }
            throw new ArgError("action", "must be list, switch or close");
        } catch (WebTabHandedOver unused) {
            return ToolResultsKt.failCode(WebScreen.HANDED_OVER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$2(List list, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        List<TabInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (TabInfo tabInfo : list2) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "tabId", tabInfo.getTabId());
            JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, tabInfo.getTitle());
            JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, tabInfo.getUrl());
            JsonElementBuildersKt.put(jsonObjectBuilder, "current", Boolean.valueOf(tabInfo.getCurrent()));
            arrayList.add(jsonObjectBuilder.build());
        }
        ok.put("tabs", new JsonArray(arrayList));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(TabInfo tabInfo, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "tabId", tabInfo.getTabId());
        JsonElementBuildersKt.put(ok, TerminalActivity.EXTRA_TITLE, tabInfo.getTitle());
        JsonElementBuildersKt.put(ok, ImagesContract.URL, tabInfo.getUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$4(String str, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, AppsAfterTask.KEY_CLOSED, str);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{EvidenceLogKt.argStr(o, "action"), EvidenceLogKt.argStr(o, "tabId")}), StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        List<JsonObject> listListOf;
        String str;
        String contentOrNull;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return CollectionsKt.emptyList();
        }
        Object obj = r.getContent().get("tabs");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            listListOf = CollectionsKt.listOf(r.getContent());
        } else {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null) {
                    arrayList.add(jsonObject);
                }
            }
            listListOf = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (JsonObject jsonObject2 : listListOf) {
            Object obj2 = jsonObject2.get((Object) TerminalActivity.EXTRA_TITLE);
            JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                str = null;
            } else {
                Object obj3 = jsonObject2.get((Object) "tabId");
                JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                Object obj4 = jsonObject2.get((Object) ImagesContract.URL);
                JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                str = "标签 " + contentOrNull2 + ":网址 " + (jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null) + ",网页标题「" + contentOrNull + "」";
            }
            if (str != null) {
                arrayList2.add(str);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty()) {
            arrayList3 = null;
        }
        return CollectionsKt.listOfNotNull(arrayList3 != null ? NavigationKt.webFact(CollectionsKt.joinToString$default(arrayList3, StringUtils.LF, INSTANCE.getName() + ":\n", null, 0, null, null, 60, null)) : null);
    }
}
