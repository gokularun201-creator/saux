package com.wangzan101.mika.core.cap.web;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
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
import java.io.IOException;
import java.util.ArrayList;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PageReads.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/Capture;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Capture implements WebTool {
    private static final ToolDef def;
    public static final Capture INSTANCE = new Capture();
    private static final Verb verb = Verb.Capture;
    private static final String label = "查看网页收到的数据";
    private static final Risk risk = Risk.Read;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Capture$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageReads.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Capture", f = "PageReads.kt", i = {0, 0}, l = {172, 190}, m = "execute", n = {"id", "max"}, s = {"L$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return Capture.this.execute(null, null, this);
        }
    }

    private Capture() {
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
        String olVar = Prompts.INSTANCE.tool("web_capture", TuplesKt.to("list_max", 50));
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "boolean");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "Only requests sent since the last tap/type/navigate on the page (default false).");
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("web_capture", olVar, MapsKt.mapOf(TuplesKt.to("id", ToolDefKt.str$default("id from a previous list, to get that response with its body.", null, 2, null)), TuplesKt.to("urlContains", ToolDefKt.str$default("Only responses whose url contains this text.", null, 2, null)), TuplesKt.to("method", ToolDefKt.str$default("Only this HTTP method, e.g. GET or POST.", null, 2, null)), TuplesKt.to("sinceLastAction", jsonObjectBuilder.build()), TuplesKt.to("maxChars", ToolDefKt.m7936int("Body characters to return, 1-60000 (default 20000).", 1, 60000))), null, 8, null);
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

    /* JADX WARN: Code duplicated, block: B:31:0x00a2 A[Catch: WebDialogOpen -> 0x0133, WebTabHandedOver -> 0x013a, WebTabCrashed -> 0x0141, DevtoolsUnavailable -> 0x0148, TryCatch #2 {DevtoolsUnavailable -> 0x0148, WebDialogOpen -> 0x0133, WebTabCrashed -> 0x0141, WebTabHandedOver -> 0x013a, blocks: (B:12:0x0035, B:41:0x0121, B:17:0x0048, B:29:0x009c, B:31:0x00a2, B:33:0x00b7, B:35:0x00d1, B:36:0x0106, B:25:0x008d, B:38:0x0118), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7 A[Catch: WebDialogOpen -> 0x0133, WebTabHandedOver -> 0x013a, WebTabCrashed -> 0x0141, DevtoolsUnavailable -> 0x0148, TryCatch #2 {DevtoolsUnavailable -> 0x0148, WebDialogOpen -> 0x0133, WebTabCrashed -> 0x0141, WebTabHandedOver -> 0x013a, blocks: (B:12:0x0035, B:41:0x0121, B:17:0x0048, B:29:0x009c, B:31:0x00a2, B:33:0x00b7, B:35:0x00d1, B:36:0x0106, B:25:0x008d, B:38:0x0118), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d1 A[Catch: WebDialogOpen -> 0x0133, WebTabHandedOver -> 0x013a, WebTabCrashed -> 0x0141, DevtoolsUnavailable -> 0x0148, TryCatch #2 {DevtoolsUnavailable -> 0x0148, WebDialogOpen -> 0x0133, WebTabCrashed -> 0x0141, WebTabHandedOver -> 0x013a, blocks: (B:12:0x0035, B:41:0x0121, B:17:0x0048, B:29:0x009c, B:31:0x00a2, B:33:0x00b7, B:35:0x00d1, B:36:0x0106, B:25:0x008d, B:38:0x0118), top: B:51:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        final int i;
        String str;
        final CapturedResponse capturedResponse;
        Observation observationWebRead$default;
        Redactor.Network networkNetwork$default;
        final String body;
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
        Object objCaptures = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objCaptures);
                    final List list = (List) objCaptures;
                    final List listTakeLast = CollectionsKt.takeLast(list, 50);
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Capture$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Capture.execute$lambda$10(listTakeLast, list, (JsonObjectBuilder) obj);
                        }
                    });
                }
                i = anonymousClass2.I$0;
                str = (String) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objCaptures);
                capturedResponse = (CapturedResponse) objCaptures;
                observationWebRead$default = null;
                if (capturedResponse == null) {
                    return ToolResultsKt.fail$default("capture_not_found", Feedback.INSTANCE.format("capture_not_found", TuplesKt.to("id", str)), false, 4, null);
                }
                networkNetwork$default = Redactor.network$default(Redactor.INSTANCE, capturedResponse.getUrl(), capturedResponse.getBody(), null, 4, null);
                body = networkNetwork$default.getBody();
                if (body != null) {
                    observationWebRead$default = PageReadsKt.webRead$default("网络响应(" + networkNetwork$default.getUrl() + ",HTTP " + capturedResponse.getStatus() + ")\n" + StringsKt.take(body, i), networkNetwork$default.getUrl(), null, 4, null);
                }
                return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Capture$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Capture.execute$lambda$7(capturedResponse, body, i, (JsonObjectBuilder) obj);
                    }
                }).observing(observationWebRead$default);
            }
            ResultKt.throwOnFailure(objCaptures);
            String strStr$default = Args.str$default(args, "id", 0, 200, 2, null);
            String strStr$default2 = Args.str$default(args, "urlContains", 0, 500, 2, null);
            String strStr$default3 = Args.str$default(args, "method", 0, 20, 2, null);
            boolean zBool = args.bool("sinceLastAction", false);
            Integer numM7932int = args.m7932int("maxChars", 1, 60000);
            int iIntValue = numM7932int != null ? numM7932int.intValue() : 20000;
            WebPort web = WebCapabilityKt.getWeb(toolContext);
            Intrinsics.checkNotNull(web);
            if (strStr$default != null) {
                anonymousClass2.L$0 = strStr$default;
                anonymousClass2.I$0 = iIntValue;
                anonymousClass2.label = 1;
                objCaptures = web.capture(strStr$default, anonymousClass2);
                if (objCaptures == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = iIntValue;
                str = strStr$default;
                capturedResponse = (CapturedResponse) objCaptures;
                observationWebRead$default = null;
                if (capturedResponse == null) {
                    return ToolResultsKt.fail$default("capture_not_found", Feedback.INSTANCE.format("capture_not_found", TuplesKt.to("id", str)), false, 4, null);
                }
                networkNetwork$default = Redactor.network$default(Redactor.INSTANCE, capturedResponse.getUrl(), capturedResponse.getBody(), null, 4, null);
                body = networkNetwork$default.getBody();
                if (body != null) {
                    observationWebRead$default = PageReadsKt.webRead$default("网络响应(" + networkNetwork$default.getUrl() + ",HTTP " + capturedResponse.getStatus() + ")\n" + StringsKt.take(body, i), networkNetwork$default.getUrl(), null, 4, null);
                }
                return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Capture$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Capture.execute$lambda$7(capturedResponse, body, i, (JsonObjectBuilder) obj);
                    }
                }).observing(observationWebRead$default);
            }
            anonymousClass2.label = 2;
            objCaptures = web.captures(strStr$default2, strStr$default3, zBool, anonymousClass2);
            if (objCaptures == coroutine_suspended) {
                return coroutine_suspended;
            }
            final List list2 = (List) objCaptures;
            final List listTakeLast2 = CollectionsKt.takeLast(list2, 50);
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.Capture$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Capture.execute$lambda$10(listTakeLast2, list2, (JsonObjectBuilder) obj);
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

    private static final void execute$fields(JsonObjectBuilder jsonObjectBuilder, CapturedResponse capturedResponse) {
        JsonElementBuildersKt.put(jsonObjectBuilder, "id", capturedResponse.getId());
        JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, Redactor.network$default(Redactor.INSTANCE, capturedResponse.getUrl(), null, null, 6, null).getUrl());
        JsonElementBuildersKt.put(jsonObjectBuilder, "method", capturedResponse.getMethod());
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", capturedResponse.getType());
        JsonElementBuildersKt.put(jsonObjectBuilder, "state", capturedResponse.getState().getWire());
        Integer status = capturedResponse.getStatus();
        if (status != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, Integer.valueOf(status.intValue()));
        }
        String mime = capturedResponse.getMime();
        if (mime != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "mime", mime);
        }
        Long size = capturedResponse.getSize();
        if (size != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "size", Long.valueOf(size.longValue()));
        }
        if (capturedResponse.getFromCache()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "fromCache", (Boolean) true);
        }
        String error = capturedResponse.getError();
        if (error != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$7(CapturedResponse capturedResponse, String str, int i, JsonObjectBuilder ok) throws IOException {
        String str2;
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        execute$fields(ok, capturedResponse);
        if (str != null) {
            boolean z = true;
            boolean z2 = str.length() > i;
            Untrusted untrusted = Untrusted.INSTANCE;
            if (z2) {
                str2 = StringsKt.take(str, i) + "\n…[truncated: " + (str.length() - i) + " more characters]";
            } else {
                str2 = str;
            }
            JsonElementBuildersKt.put(ok, "body", untrusted.wrap(str2));
            if (!z2 && !capturedResponse.getBodyTruncated()) {
                z = false;
            }
            JsonElementBuildersKt.put(ok, "truncated", Boolean.valueOf(z));
            String strApiRisk = WebBarrier.INSTANCE.apiRisk(str);
            if (strApiRisk != null) {
                JsonElementBuildersKt.put(ok, "riskControl", strApiRisk);
                JsonElementBuildersKt.put(ok, "hint", Feedback.INSTANCE.get("capture.risk_control"));
            }
        } else {
            String bodyNote = capturedResponse.getBodyNote();
            if (bodyNote == null) {
                bodyNote = "unavailable";
            }
            JsonElementBuildersKt.put(ok, "bodyNote", bodyNote);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$10(List list, List list2, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        List<CapturedResponse> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (CapturedResponse capturedResponse : list3) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            execute$fields(jsonObjectBuilder, capturedResponse);
            arrayList.add(jsonObjectBuilder.build());
        }
        ok.put("responses", new JsonArray(arrayList));
        JsonElementBuildersKt.put(ok, "total", Integer.valueOf(list2.size()));
        if (!list.isEmpty()) {
            JsonElementBuildersKt.put(ok, AppsAfterTask.KEY_NOTE, ToolResultsKt.getCAPTURE_UNTRUSTED());
        }
        return Unit.INSTANCE;
    }
}
