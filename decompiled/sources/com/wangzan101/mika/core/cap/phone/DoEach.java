package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.agent.EachCursor;
import com.wangzan101.mika.core.agent.EachRunner;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: DoEach.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aJ\"\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\"H\u0002J\u0016\u0010%\u001a\u0004\u0018\u00010\"*\u00020&2\u0006\u0010'\u001a\u00020\"H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/DoEach;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "composite", "", "getComposite", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "resolveItem", "Lkotlinx/serialization/json/JsonElement;", "step", "item", "Lcom/wangzan101/mika/core/agent/EachCursor$Item;", "snapshotId", "", "failed", "error", "s", "Lkotlinx/serialization/json/JsonObject;", "key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoEach implements PhoneTool {
    private static final ToolDef def;
    public static final DoEach INSTANCE = new DoEach();
    private static final Verb verb = Verb.DoEach;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.DoEach$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: DoEach.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.DoEach", f = "DoEach.kt", i = {}, l = {97}, m = "run", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoEach.this.run(null, null, this);
        }
    }

    private DoEach() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return PhoneTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return PhoneTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext toolContext) {
        return PhoneTool.DefaultImpls.available(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return PhoneTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return PhoneTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return PhoneTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.cap.phone.PhoneTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return PhoneTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return PhoneTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return PhoneTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return PhoneTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return PhoneTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return PhoneTool.DefaultImpls.getLabel(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return PhoneTool.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return PhoneTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return PhoneTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return PhoneTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return PhoneTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return PhoneTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return PhoneTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.cap.phone.PhoneTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return PhoneTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return PhoneTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return PhoneTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return PhoneTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return PhoneTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return PhoneTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return PhoneTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return PhoneTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return PhoneTool.DefaultImpls.readOnly(this, jsonObject);
    }

    static {
        String olVar = Prompts.INSTANCE.tool("do_each", new Pair[0]);
        Pair[] pairArr = new Pair[5];
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "object");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "How to recognize one list item on the current screen.");
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder3, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder3, "description", "Accessibility role each item has (e.g. Button, ViewGroup).");
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder2.put(InterfacesKt.DESCRIBED_ROLE, jsonObjectBuilder3.build());
        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder4, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder4, "description", "Substring every item's label contains.");
        Unit unit2 = Unit.INSTANCE;
        jsonObjectBuilder2.put("text", jsonObjectBuilder4.build());
        JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder5, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder5, "description", "Substring of the items' resource id.");
        Unit unit3 = Unit.INSTANCE;
        jsonObjectBuilder2.put("resourceId", jsonObjectBuilder5.build());
        Unit unit4 = Unit.INSTANCE;
        jsonObjectBuilder.put("properties", jsonObjectBuilder2.build());
        JsonElementBuildersKt.put(jsonObjectBuilder, "additionalProperties", (Boolean) false);
        Unit unit5 = Unit.INSTANCE;
        pairArr[0] = TuplesKt.to("item", jsonObjectBuilder.build());
        JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder6, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder6, "minItems", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder6, "maxItems", (Number) 30);
        JsonElementBuildersKt.put(jsonObjectBuilder6, "description", "Steps to run for ONE item, in order. Use \"@item\" as targetText to act on the current item. End with the step that returns to the list (usually back) when each body opens an item.");
        JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder7, "type", "object");
        JsonObjectBuilder jsonObjectBuilder8 = new JsonObjectBuilder();
        JsonObjectBuilder jsonObjectBuilder9 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder9, "type", "string");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"tap", "type", "clear", "scroll", "swipe", "key", "back", "wait", "assert", "observe"});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        jsonObjectBuilder9.put("enum", new JsonArray(arrayList));
        Unit unit6 = Unit.INSTANCE;
        jsonObjectBuilder8.put("op", jsonObjectBuilder9.build());
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"targetText", "resourceId", InterfacesKt.DESCRIBED_ROLE, "text", "packageName", "direction", "whenText", "key"})) {
            JsonObjectBuilder jsonObjectBuilder10 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder10, "type", "string");
            Unit unit7 = Unit.INSTANCE;
            jsonObjectBuilder8.put(str, jsonObjectBuilder10.build());
        }
        for (String str2 : CollectionsKt.listOf((Object[]) new String[]{"x", "y", "amount", "timeoutMs", "startX", "startY", "endX", "endY", "durationMs"})) {
            JsonObjectBuilder jsonObjectBuilder11 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder11, "type", "integer");
            Unit unit8 = Unit.INSTANCE;
            jsonObjectBuilder8.put(str2, jsonObjectBuilder11.build());
        }
        JsonObjectBuilder jsonObjectBuilder12 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder12, "type", "boolean");
        Unit unit9 = Unit.INSTANCE;
        jsonObjectBuilder8.put("present", jsonObjectBuilder12.build());
        JsonObjectBuilder jsonObjectBuilder13 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder13, "type", "boolean");
        Unit unit10 = Unit.INSTANCE;
        jsonObjectBuilder8.put("pressEnter", jsonObjectBuilder13.build());
        Unit unit11 = Unit.INSTANCE;
        jsonObjectBuilder7.put("properties", jsonObjectBuilder8.build());
        jsonObjectBuilder7.put("required", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive("op"))));
        JsonElementBuildersKt.put(jsonObjectBuilder7, "additionalProperties", (Boolean) false);
        Unit unit12 = Unit.INSTANCE;
        jsonObjectBuilder6.put("items", jsonObjectBuilder7.build());
        Unit unit13 = Unit.INSTANCE;
        pairArr[1] = TuplesKt.to("body", jsonObjectBuilder6.build());
        JsonObjectBuilder jsonObjectBuilder14 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder14, "type", "string");
        jsonObjectBuilder14.put("enum", new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive("stop"), JsonElementKt.JsonPrimitive("skip")})));
        JsonElementBuildersKt.put(jsonObjectBuilder14, "description", "When one item's body fails: stop (default; report and leave the rest) or skip (mark done and continue).");
        Unit unit14 = Unit.INSTANCE;
        pairArr[2] = TuplesKt.to("on_error", jsonObjectBuilder14.build());
        JsonObjectBuilder jsonObjectBuilder15 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder15, "type", "string");
        jsonObjectBuilder15.put("enum", new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive("scroll"), JsonElementKt.JsonPrimitive(ProviderStore.USE_NONE)})));
        JsonElementBuildersKt.put(jsonObjectBuilder15, "description", "How to find more items when the visible ones are done: scroll (default) or none.");
        Unit unit15 = Unit.INSTANCE;
        pairArr[3] = TuplesKt.to("reveal", jsonObjectBuilder15.build());
        JsonObjectBuilder jsonObjectBuilder16 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder16, "type", "integer");
        JsonElementBuildersKt.put(jsonObjectBuilder16, "minimum", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder16, "maximum", (Number) 50);
        JsonElementBuildersKt.put(jsonObjectBuilder16, "description", "Safety cap on items processed per call (default 20).");
        Unit unit16 = Unit.INSTANCE;
        pairArr[4] = TuplesKt.to("max_items", jsonObjectBuilder16.build());
        def = new ToolDef("do_each", olVar, MapsKt.mapOf(pairArr), CollectionsKt.listOf((Object[]) new String[]{"item", "body"}));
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.DoEach$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: DoEach.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.DoEach$execute$2", f = "DoEach.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Args args, ToolContext toolContext, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$a = args;
            this.$ctx = toolContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$a, this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ArgError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = DoEach.INSTANCE.run(this.$a, this.$ctx, this);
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

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(toolContext).textOnly(new AnonymousClass2(args, toolContext, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        EachRunner.OnError onError;
        boolean z;
        String str;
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
        Object objRun = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRun);
            Object obj = args.getO().get("item");
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject == null) {
                throw new ArgError("item", "must be an object");
            }
            String strS = s(jsonObject, InterfacesKt.DESCRIBED_ROLE);
            String strS2 = s(jsonObject, "text");
            String strS3 = s(jsonObject, "resourceId");
            if (strS == null && strS2 == null && strS3 == null) {
                throw new ArgError("item", "need role, text or resourceId");
            }
            Object obj2 = args.getO().get("body");
            JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArray == null) {
                throw new ArgError("body", "must be an array");
            }
            if (jsonArray.isEmpty() || jsonArray.size() > 30) {
                throw new ArgError("body", "must have 1-30 steps");
            }
            String strStr$default = Args.str$default(args, "on_error", 0, 0, 6, null);
            if (strStr$default == null) {
                strStr$default = "stop";
            }
            if (Intrinsics.areEqual(strStr$default, "stop")) {
                onError = EachRunner.OnError.Stop;
            } else {
                if (!Intrinsics.areEqual(strStr$default, "skip")) {
                    throw new ArgError("on_error", "must be stop or skip");
                }
                onError = EachRunner.OnError.Skip;
            }
            String strStr$default2 = Args.str$default(args, "reveal", 0, 0, 6, null);
            if (strStr$default2 == null) {
                strStr$default2 = "scroll";
            }
            if (Intrinsics.areEqual(strStr$default2, "scroll")) {
                z = true;
            } else {
                if (!Intrinsics.areEqual(strStr$default2, ProviderStore.USE_NONE)) {
                    throw new ArgError("reveal", "must be scroll or none");
                }
                z = false;
            }
            Integer numM7932int = args.m7932int("max_items", 1, 50);
            int iIntValue = numM7932int != null ? numM7932int.intValue() : 20;
            SubActions sub = toolContext.getSub();
            if (sub == null) {
                return failed("actions_unavailable");
            }
            EachRunner eachRunner = new EachRunner(strS, strS2, onError);
            Ref.IntRef intRef = new Ref.IntRef();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DoEach$run$summary$1 doEach$run$summary$1 = new DoEach$run$summary$1(objectRef, strS2, strS3, strS, toolContext, null);
            DoEach$run$summary$2 doEach$run$summary$2 = new DoEach$run$summary$2(z, sub, toolContext, intRef, null);
            DoEach$run$summary$3 doEach$run$summary$3 = new DoEach$run$summary$3(jsonArray, sub, toolContext, intRef, objectRef, null);
            anonymousClass2.label = 1;
            objRun = eachRunner.run(doEach$run$summary$1, doEach$run$summary$2, doEach$run$summary$3, iIntValue, anonymousClass2);
            if (objRun == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRun);
        }
        EachRunner.Summary summary = (EachRunner.Summary) objRun;
        String stoppedAt = summary.getStoppedAt();
        if (stoppedAt == null) {
            str = null;
        } else {
            str = Intrinsics.areEqual(stoppedAt, "__guard__") ? "max_items_reached" : "item_failed";
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(stoppedAt == null));
        JsonElementBuildersKt.put(jsonObjectBuilder, "done", Boxing.boxInt(summary.getDone()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "failed", Boxing.boxInt(summary.getFailed()));
        if (stoppedAt != null) {
            String str2 = Intrinsics.areEqual(stoppedAt, "__guard__") ? null : stoppedAt;
            if (str2 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedAt", str2);
            }
        }
        if (str != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, str);
        }
        List<EachRunner.Outcome> perItem = summary.getPerItem();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(perItem, 10));
        for (EachRunner.Outcome outcome : perItem) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "item", outcome.getContentKey());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "ok", Boxing.boxBoolean(outcome.getOk()));
            arrayList.add(jsonObjectBuilder2.build());
        }
        jsonObjectBuilder.put("perItem", new JsonArray(arrayList));
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    public final JsonElement resolveItem(JsonElement step, EachCursor.Item item, String snapshotId) {
        String content;
        JsonObject jsonObject = step instanceof JsonObject ? (JsonObject) step : null;
        if (jsonObject == null) {
            return step;
        }
        Object obj = jsonObject.get((Object) "targetText");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            content = null;
        } else {
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                content = jsonPrimitive.getContent();
            } else {
                content = null;
            }
        }
        if (!Intrinsics.areEqual(content, "@item")) {
            return jsonObject;
        }
        String ref = item.getRef();
        String str = StringsKt.isBlank(ref) ? null : ref;
        if (str == null || snapshotId == null) {
            return jsonObject;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (!Intrinsics.areEqual(key, "targetText")) {
                jsonObjectBuilder.put(key, value);
            }
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "ref", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "snapshotId", snapshotId);
        return jsonObjectBuilder.build();
    }

    private final String s(JsonObject jsonObject, String str) {
        String content;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || StringsKt.isBlank(content)) {
            return null;
        }
        return content;
    }

    private final ToolExecution failed(String error) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
