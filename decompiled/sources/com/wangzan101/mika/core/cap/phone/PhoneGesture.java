package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.cap.web.ReadScriptKt;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSessionKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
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
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneGesture;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "label", "", "getLabel", "()Ljava/lang/String;", "showsScreenAfter", "", "getShowsScreenAfter", "()Z", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneGesture implements PhoneTool {
    private static final ToolDef def;
    public static final PhoneGesture INSTANCE = new PhoneGesture();
    private static final Verb verb = Verb.PhoneGesture;
    private static final Risk risk = Risk.Write;
    private static final String label = "多点手势";
    private static final boolean showsScreenAfter = true;
    private static final boolean reportsEffect = true;
    private static final boolean logged = true;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneGesture$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneGesture", f = "PhoneAdvancedTools.kt", i = {0, 0, 0}, l = {294, 306}, m = "execute", n = {"a", "ctx", "paths"}, s = {"L$0", "L$1", "L$2"})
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
            return PhoneGesture.this.execute(null, null, this);
        }
    }

    private PhoneGesture() {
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
    public boolean getComposite() {
        return PhoneTool.DefaultImpls.getComposite(this);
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

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return PhoneTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.cap.phone.PhoneTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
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
        String olVar = Prompts.INSTANCE.tool("phone_gesture", new Pair[0]);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder, "minItems", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxItems", (Number) 2);
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "One or two simultaneous finger paths. Each path is 2-32 [x,y] points in normalized 0-999 coordinates.");
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder2, "minItems", (Number) 2);
        JsonElementBuildersKt.put(jsonObjectBuilder2, "maxItems", (Number) 32);
        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder3, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder3, "minItems", (Number) 2);
        JsonElementBuildersKt.put(jsonObjectBuilder3, "maxItems", (Number) 2);
        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder4, "type", "integer");
        JsonElementBuildersKt.put(jsonObjectBuilder4, "minimum", (Number) 0);
        JsonElementBuildersKt.put(jsonObjectBuilder4, "maximum", (Number) 999);
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder3.put("items", jsonObjectBuilder4.build());
        Unit unit2 = Unit.INSTANCE;
        jsonObjectBuilder2.put("items", jsonObjectBuilder3.build());
        Unit unit3 = Unit.INSTANCE;
        jsonObjectBuilder.put("items", jsonObjectBuilder2.build());
        Unit unit4 = Unit.INSTANCE;
        def = new ToolDef("phone_gesture", olVar, MapsKt.mapOf(TuplesKt.to("paths", jsonObjectBuilder.build()), TuplesKt.to("durationMs", ToolDefKt.m7936int("Gesture duration, 50-5000 ms (default 500).", 50, Integer.valueOf(ReadScriptKt.READ_SLEEP_MAX_MS)))), CollectionsKt.listOf("paths"));
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return showsScreenAfter;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return reportsEffect;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        JsonArray jsonArray;
        Args args2;
        Object objLastOrSnapshot;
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
        Object objGesture = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        int i2 = 2;
        if (i != 0) {
            if (i == 1) {
                JsonArray jsonArray2 = (JsonArray) anonymousClass1.L$2;
                ToolContext toolContext3 = (ToolContext) anonymousClass1.L$1;
                args2 = (Args) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objGesture);
                jsonArray = jsonArray2;
                toolContext2 = toolContext3;
                objLastOrSnapshot = objGesture;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objGesture);
            }
            return ScreenContextKt.action(toolContext2, (ActionResult) objGesture);
        }
        ResultKt.throwOnFailure(objGesture);
        Object obj = args.getO().get("paths");
        jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            throw new ArgError("paths", "required");
        }
        int size = jsonArray.size();
        if (1 > size || size >= 3) {
            throw new ArgError("paths", "must contain 1 or 2 paths");
        }
        args2 = args;
        anonymousClass1.L$0 = args2;
        anonymousClass1.L$1 = toolContext2;
        anonymousClass1.L$2 = jsonArray;
        anonymousClass1.label = 1;
        objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(toolContext2, anonymousClass1);
        if (objLastOrSnapshot == coroutine_suspended) {
            return coroutine_suspended;
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objLastOrSnapshot;
        JsonArray jsonArray3 = jsonArray;
        int i3 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray3, 10));
        Iterator<JsonElement> it = jsonArray3.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            JsonElement next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement = next;
            JsonArray jsonArray4 = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
            if (jsonArray4 == null) {
                throw new ArgError("paths[" + i4 + "]", "must be an array");
            }
            int size2 = jsonArray4.size();
            if (i2 > size2 || size2 >= 33) {
                throw new ArgError("paths[" + i4 + "]", "must contain 2-32 points");
            }
            JsonArray jsonArray5 = jsonArray4;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray5, i3));
            Iterator<JsonElement> it2 = jsonArray5.iterator();
            int i6 = 0;
            while (it2.hasNext()) {
                JsonElement next2 = it2.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement jsonElement2 = next2;
                JsonArray jsonArray6 = jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null;
                if (jsonArray6 == null) {
                    throw new ArgError("paths[" + i4 + "][" + i6 + "]", "must be [x,y]");
                }
                Iterator<JsonElement> it3 = it;
                JsonArray jsonArray7 = jsonArray6;
                Iterator<JsonElement> it4 = it2;
                int i8 = i5;
                Object orNull = CollectionsKt.getOrNull(jsonArray7, 0);
                JsonPrimitive jsonPrimitive = orNull instanceof JsonPrimitive ? (JsonPrimitive) orNull : null;
                Integer intOrNull = jsonPrimitive != null ? JsonElementKt.getIntOrNull(jsonPrimitive) : null;
                Object orNull2 = CollectionsKt.getOrNull(jsonArray7, 1);
                JsonPrimitive jsonPrimitive2 = orNull2 instanceof JsonPrimitive ? (JsonPrimitive) orNull2 : null;
                Integer intOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getIntOrNull(jsonPrimitive2) : null;
                if (jsonArray6.size() == 2) {
                    Object obj2 = coroutine_suspended;
                    IntRange intRange = new IntRange(0, 999);
                    if (intOrNull != null && intRange.contains(intOrNull.intValue())) {
                        IntRange intRange2 = new IntRange(0, 999);
                        if (intOrNull2 != null && intRange2.contains(intOrNull2.intValue())) {
                            Intrinsics.checkNotNull(intOrNull);
                            Integer numBoxInt = Boxing.boxInt(ScreenSessionKt.toPx(intOrNull.intValue(), screenSnapshot.getWidth()));
                            Intrinsics.checkNotNull(intOrNull2);
                            arrayList2.add(TuplesKt.to(numBoxInt, Boxing.boxInt(ScreenSessionKt.toPx(intOrNull2.intValue(), screenSnapshot.getHeight()))));
                            it = it3;
                            i6 = i7;
                            it2 = it4;
                            i5 = i8;
                            coroutine_suspended = obj2;
                        }
                    }
                }
                throw new ArgError("paths[" + i4 + "][" + i6 + "]", "coordinates must be 0-999");
            }
            arrayList.add(arrayList2);
            i4 = i5;
            i2 = 2;
            i3 = 10;
        }
        Object obj3 = coroutine_suspended;
        ArrayList arrayList3 = arrayList;
        ScreenPort screen = ScreenContextKt.getScreen(toolContext2);
        Integer numM7932int = args2.m7932int("durationMs", 50, ReadScriptKt.READ_SLEEP_MAX_MS);
        int iIntValue = numM7932int != null ? numM7932int.intValue() : 500;
        anonymousClass1.L$0 = toolContext2;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        objGesture = screen.gesture(arrayList3, iIntValue, anonymousClass1);
        if (objGesture == obj3) {
            return obj3;
        }
        return ScreenContextKt.action(toolContext2, (ActionResult) objGesture);
    }
}
