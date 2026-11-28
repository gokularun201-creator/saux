package com.wangzan101.mika.core.cap.mcp;

import com.wangzan101.mika.core.action.ActionRisk;
import com.wangzan101.mika.core.action.Risk;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.plugin.PluginManifest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0096@¢\u0006\u0002\u0010:R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00170\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00170\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u00020 X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020/X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u00020/X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00101¨\u0006;"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpClientTool;", "Lcom/wangzan101/mika/core/tool/AgentTool;", PluginManifest.KIND_CAPABILITY, "", "endpoint", "Lcom/wangzan101/mika/core/cap/mcp/McpEndpoint;", "descriptor", "Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;", "name", "budget", "Lcom/wangzan101/mika/core/cap/mcp/McpBudget;", "resultStore", "Lcom/wangzan101/mika/core/cap/mcp/McpResultStore;", "previewChars", "", "trust", "Lcom/wangzan101/mika/core/cap/mcp/McpTrust;", "displayName", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpEndpoint;Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpBudget;Lcom/wangzan101/mika/core/cap/mcp/McpResultStore;ILcom/wangzan101/mika/core/cap/mcp/McpTrust;Ljava/lang/String;)V", "getCapability", "()Ljava/lang/String;", "schema", "Lkotlinx/serialization/json/JsonObject;", "approval", "Lcom/wangzan101/mika/core/action/Risk;", "props", "", "required", "", "declaredProps", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "approvalRisk", "getApprovalRisk", "()Lcom/wangzan101/mika/core/action/Risk;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class McpClientTool implements AgentTool {
    private final Risk approval;
    private final Risk approvalRisk;
    private final McpBudget budget;
    private final String capability;
    private final Map<String, JsonObject> declaredProps;
    private final ToolDef def;
    private final McpToolDescriptor descriptor;
    private final String displayName;
    private final McpEndpoint endpoint;
    private final boolean logged;
    private final boolean offScreen;
    private final int previewChars;
    private final Map<String, JsonObject> props;
    private final List<String> required;
    private final McpResultStore resultStore;
    private final com.wangzan101.mika.core.tool.Risk risk;
    private final JsonObject schema;
    private final Verb verb;

    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ActionRisk.values().length];
            try {
                iArr[ActionRisk.Read.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActionRisk.Change.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    public McpClientTool(String capability, McpEndpoint endpoint, McpToolDescriptor descriptor, String name, McpBudget budget, McpResultStore mcpResultStore, int i, McpTrust trust, String displayName) {
        String content;
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(budget, "budget");
        Intrinsics.checkNotNullParameter(trust, "trust");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.capability = capability;
        this.endpoint = endpoint;
        this.descriptor = descriptor;
        this.budget = budget;
        this.resultStore = mcpResultStore;
        this.previewChars = i;
        this.displayName = displayName;
        JsonObject inputSchema = descriptor.getInputSchema();
        this.schema = inputSchema;
        this.approval = McpClientKt.mcpApprovalRisk(descriptor.getAnnotations(), trust);
        Object obj = inputSchema.get("properties");
        JsonObject jsonObjectEmptyMap = obj instanceof JsonObject ? (JsonObject) obj : null;
        jsonObjectEmptyMap = jsonObjectEmptyMap == null ? MapsKt.emptyMap() : jsonObjectEmptyMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObjectEmptyMap.size()));
        for (Map.Entry entry : jsonObjectEmptyMap.entrySet()) {
            Object key = entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject == null) {
                jsonObject = new JsonObject(MapsKt.emptyMap());
            }
            linkedHashMap.put(key, jsonObject);
        }
        this.props = linkedHashMap;
        Object obj2 = this.schema.get((Object) "required");
        Iterable<JsonElement> iterableEmptyList = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        iterableEmptyList = iterableEmptyList == null ? CollectionsKt.emptyList() : iterableEmptyList;
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement2 : iterableEmptyList) {
            JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            if (jsonPrimitive == null) {
                content = null;
            } else {
                jsonPrimitive = (!jsonPrimitive.getIsString() || StringsKt.isBlank(jsonPrimitive.getContent())) ? null : jsonPrimitive;
                if (jsonPrimitive != null) {
                    content = jsonPrimitive.getContent();
                } else {
                    content = null;
                }
            }
            if (content != null) {
                arrayList.add(content);
            }
        }
        ArrayList arrayList2 = arrayList;
        this.required = arrayList2;
        Map<String, JsonObject> map = this.props;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (!this.props.containsKey((String) obj3)) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = arrayList3;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList4, 10)), 16));
        for (Object obj4 : arrayList4) {
            linkedHashMap2.put(obj4, new JsonObject(MapsKt.emptyMap()));
        }
        Map<String, JsonObject> mapPlus = MapsKt.plus(map, linkedHashMap2);
        this.declaredProps = mapPlus;
        this.def = new ToolDef(name, this.descriptor.getDescription(), mapPlus, this.required);
        this.verb = Verb.Interact;
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.approval.getLevel().ordinal()];
        this.risk = i2 != 1 ? i2 != 2 ? com.wangzan101.mika.core.tool.Risk.External : com.wangzan101.mika.core.tool.Risk.Write : com.wangzan101.mika.core.tool.Risk.Read;
        this.approvalRisk = this.approval;
        this.offScreen = true;
        this.logged = getRisk() != com.wangzan101.mika.core.tool.Risk.Read;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk approvalRisk(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext toolContext) {
        return AgentTool.DefaultImpls.available(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return AgentTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return AgentTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return AgentTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return AgentTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return AgentTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return AgentTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return AgentTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return AgentTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.readOnly(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return this.capability;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return this.def;
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.tool.Risk getRisk() {
        return this.risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getApprovalRisk() {
        return this.approvalRisk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return this.offScreen;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return this.logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        return McpClientKt.mcpExecution(getCapability(), toolContext, this.displayName, this.endpoint.getServerId(), this.descriptor.getName(), this.budget, this.descriptor.getEstimatedCostUnits(), this.resultStore, this.previewChars, new AnonymousClass2(args, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpClientTool$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/mcp/McpResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpClientTool$execute$2", f = "McpClient.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super McpResult>, Object> {
        final /* synthetic */ Args $a;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Args args, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$a = args;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return McpClientTool.this.new AnonymousClass2(this.$a, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super McpResult> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JsonObject o = (McpClientTool.this.getDef().getOwnReason() || !this.$a.getO().containsKey((Object) HelperHandoff.KEY_REASON)) ? this.$a.getO() : new JsonObject(MapsKt.minus(this.$a.getO(), HelperHandoff.KEY_REASON));
                this.label = 1;
                obj = McpClientTool.this.endpoint.call(McpClientTool.this.descriptor.getName(), o, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }
}
