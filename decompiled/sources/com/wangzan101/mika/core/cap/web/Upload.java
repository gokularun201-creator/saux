package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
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
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.core.workspace.WorkspacePathCheck;
import com.wangzan101.mika.voice.model.VoiceVendors;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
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
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: Upload.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\tH\u0002J\"\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/Upload;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "gateTarget", "Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "getGateTarget", "()Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "logged", "", "getLogged", "()Z", "wideTarget", "getWideTarget", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workspaceShaped", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Upload implements WebTool {
    private static final ToolDef def;
    public static final Upload INSTANCE = new Upload();
    private static final Verb verb = Verb.Upload;
    private static final String label = "上传文件";
    private static final Risk risk = Risk.External;
    private static final GateTarget gateTarget = GateTarget.FileControl;
    private static final boolean logged = true;
    private static final boolean wideTarget = true;

    /* JADX INFO: compiled from: Upload.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkspacePathCheck.values().length];
            try {
                iArr[WorkspacePathCheck.Outside.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkspacePathCheck.NotFound.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkspacePathCheck.Ok.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Upload$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Upload.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Upload", f = "Upload.kt", i = {}, l = {VoiceCallTone.TONE_MS}, m = "execute", n = {}, s = {})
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
            return Upload.this.execute(null, null, this);
        }
    }

    private Upload() {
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
        String olVar = Prompts.INSTANCE.tool("web_upload", TuplesKt.to("max_files", 10), TuplesKt.to(VoiceVendors.F_WORKSPACE, WebLimitsKt.WORKSPACE_PREFIX));
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "1-10 workspace paths, e.g. /workspace/inbox/photo.jpg.");
        JsonElementBuildersKt.put(jsonObjectBuilder, "minItems", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxItems", (Number) 10);
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "string");
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("items", jsonObjectBuilder2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("web_upload", olVar, MapsKt.mapOf(TuplesKt.to("ref", ToolDefKt.str$default("ref of the file control from the latest web_observe/web_list_elements.", null, 2, null)), TuplesKt.to("snapshotId", ToolDefKt.str$default("snapshotId of that web_observe/web_list_elements result.", null, 2, null)), TuplesKt.to("paths", jsonObjectBuilder.build())), CollectionsKt.listOf((Object[]) new String[]{"ref", "snapshotId", "paths"}));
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
    public GateTarget getGateTarget() {
        return gateTarget;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        ScreenSnapshot screenSnapshotPrevious;
        UiElement uiElement;
        List<UiElement> elements;
        Object next;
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
        Object objUpload = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objUpload);
            Pair pairRef$default = Args.ref$default(args, false, 1, null);
            Intrinsics.checkNotNull(pairRef$default);
            List listStrList$default = Args.strList$default(args, "paths", 1, 10, 0, 8, null);
            Intrinsics.checkNotNull(listStrList$default);
            List list = listStrList$default;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
            }
            ArrayList<String> arrayList2 = arrayList;
            ArrayDeque<ScreenSnapshot> recentSnapshots = ScreenContextKt.getSession(toolContext).getRecentSnapshots();
            ListIterator<ScreenSnapshot> listIterator = recentSnapshots.listIterator(recentSnapshots.size());
            do {
                if (!listIterator.hasPrevious()) {
                    screenSnapshotPrevious = null;
                    break;
                }
                screenSnapshotPrevious = listIterator.previous();
            } while (!Intrinsics.areEqual(screenSnapshotPrevious.getSnapshotId(), pairRef$default.getSecond()));
            ScreenSnapshot screenSnapshot = screenSnapshotPrevious;
            if (screenSnapshot == null || (elements = screenSnapshot.getElements()) == null) {
                uiElement = null;
            } else {
                Iterator<T> it2 = elements.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((UiElement) next).getRef(), pairRef$default.getFirst()));
                uiElement = (UiElement) next;
            }
            if (uiElement != null && !Intrinsics.areEqual(uiElement.getRole(), "file")) {
                throw new ArgError("ref", pairRef$default.getFirst() + " is a " + uiElement.getRole() + ", not a file control; pass the ref of the file input (role file)");
            }
            Function1<String, WorkspacePathCheck> workspacePath = WebCapabilityKt.getWorkspacePath(toolContext);
            if (workspacePath == null) {
                workspacePath = new Function1() { // from class: com.wangzan101.mika.core.cap.web.Upload$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Upload.execute$lambda$4((String) obj);
                    }
                };
            }
            for (String str : arrayList2) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[(!workspaceShaped(str) ? WorkspacePathCheck.Outside : workspacePath.invoke(str)).ordinal()];
                if (i2 == 1) {
                    return ToolResultsKt.fail$default(WorkspaceFileGate.OUTSIDE, Feedback.INSTANCE.format("upload.outside", TuplesKt.to("path", str), TuplesKt.to(VoiceVendors.F_WORKSPACE, WebLimitsKt.WORKSPACE_PREFIX)), false, 4, null);
                }
                if (i2 == 2) {
                    return ToolResultsKt.fail$default(WorkspaceFileGate.FILE_NOT_FOUND, Feedback.INSTANCE.format("upload.not_found", TuplesKt.to("path", str)), false, 4, null);
                }
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            WebPort web = WebCapabilityKt.getWeb(toolContext);
            Intrinsics.checkNotNull(web);
            String str2 = (String) pairRef$default.getFirst();
            String str3 = (String) pairRef$default.getSecond();
            anonymousClass1.L$0 = toolContext;
            anonymousClass1.label = 1;
            objUpload = web.upload(str2, str3, arrayList2, anonymousClass1);
            if (objUpload == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            toolContext = (ToolContext) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objUpload);
        }
        return ScreenContextKt.action(toolContext, (ActionResult) objUpload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspacePathCheck execute$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WorkspacePathCheck.Outside;
    }

    private final boolean workspaceShaped(String p) {
        if (!StringsKt.startsWith$default(p, WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) p, (CharSequence) "//", false, 2, (Object) null)) {
            return false;
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(p, (CharSequence) WebLimitsKt.WORKSPACE_PREFIX), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
            for (String str : listSplit$default) {
                if (Intrinsics.areEqual(str, ".") || Intrinsics.areEqual(str, "..") || str.length() == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logTarget$lambda$6(JsonElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        JsonPrimitive jsonPrimitive = it instanceof JsonPrimitive ? (JsonPrimitive) it : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        if (contentOrNull == null) {
            contentOrNull = "";
        }
        return contentOrNull;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Object obj = o.get("paths");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            return CollectionsKt.joinToString$default(jsonArray, ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.web.Upload$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Upload.logTarget$lambda$6((JsonElement) obj2);
                }
            }, 30, null);
        }
        return null;
    }
}
