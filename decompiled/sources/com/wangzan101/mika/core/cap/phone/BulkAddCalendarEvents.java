package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: SystemActionTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J\"\u0010%\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0016J&\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-H\u0016J\u0012\u0010.\u001a\u0004\u0018\u00010\t2\u0006\u0010/\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/BulkAddCalendarEvents;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "entry", "Lcom/wangzan101/mika/core/tool/Entry;", "getEntry", "()Lcom/wangzan101/mika/core/tool/Entry;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "log", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", "eventId", "uri", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BulkAddCalendarEvents implements PhoneTool {
    private static final ToolDef def;
    public static final BulkAddCalendarEvents INSTANCE = new BulkAddCalendarEvents();
    private static final Verb verb = Verb.BulkAddCalendarEvents;
    private static final String label = "批量添加日程";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Alone;
    private static final boolean offScreen = true;
    private static final boolean logged = true;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.BulkAddCalendarEvents$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemActionTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.BulkAddCalendarEvents", f = "SystemActionTools.kt", i = {0, 0, 0}, l = {238}, m = "execute", n = {"ctx", "events", "res"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BulkAddCalendarEvents.this.execute(null, null, this);
        }
    }

    private BulkAddCalendarEvents() {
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
    public GateTarget getGateTarget() {
        return PhoneTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return PhoneTool.DefaultImpls.getName(this);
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
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return PhoneTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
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
        String olVar = Prompts.INSTANCE.tool("phone_calendar_bulk_insert", new Pair[0]);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "Events to insert, 1-100 items. All items are validated before anything is written.");
        JsonElementBuildersKt.put(jsonObjectBuilder, "minItems", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxItems", (Number) 100);
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "object");
        jsonObjectBuilder2.put("properties", new JsonObject(AddCalendarEvent.INSTANCE.getDef().getProps()));
        List<String> required = AddCalendarEvent.INSTANCE.getDef().getRequired();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(required, 10));
        Iterator<T> it = required.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        jsonObjectBuilder2.put("required", new JsonArray(arrayList));
        JsonElementBuildersKt.put(jsonObjectBuilder2, "additionalProperties", (Boolean) false);
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("items", jsonObjectBuilder2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("phone_calendar_bulk_insert", olVar, MapsKt.mapOf(TuplesKt.to("events", jsonObjectBuilder.build())), CollectionsKt.listOf("events"));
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
    public boolean getOffScreen() {
        return offScreen;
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28, types: [T, com.wangzan101.mika.core.screen.uistate.SystemActionResult] */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        final ArrayList arrayList;
        Ref.ObjectRef objectRef;
        final Ref.ObjectRef objectRef2;
        T t;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = args.getO().get("events");
            JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArray == null) {
                throw new ArgError("events", "must be an array");
            }
            int size = jsonArray.size();
            if (1 > size || size >= 101) {
                throw new ArgError("events", "must have 1-100 items");
            }
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            JsonArray jsonArray2 = jsonArray;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
            int i2 = 0;
            for (JsonElement jsonElement : jsonArray2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement jsonElement2 = jsonElement;
                JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (jsonObject == null) {
                    throw new ArgError("events[" + i2 + "]", "must be an object");
                }
                try {
                    Args args2 = new Args(AddCalendarEvent.INSTANCE.getDef(), jsonObject);
                    Intrinsics.checkNotNull(zoneIdSystemDefault);
                    arrayList2.add(SystemActionToolsKt.calendarEvent(args2, zoneIdSystemDefault, true));
                    i2 = i3;
                } catch (ArgError e) {
                    String str = "events[" + i2 + "]";
                    String message = e.getMessage();
                    if (message == null) {
                        message = "invalid event";
                    }
                    throw new ArgError(str, message);
                }
            }
            arrayList = arrayList2;
            toolContext2.setRefusedPay(null);
            objectRef = new Ref.ObjectRef();
            ScreenPort screen = PhoneCapabilityKt.getPhone(toolContext).getScreen();
            anonymousClass1.L$0 = toolContext2;
            anonymousClass1.L$1 = arrayList;
            anonymousClass1.L$2 = objectRef;
            anonymousClass1.L$3 = objectRef;
            anonymousClass1.label = 1;
            Object objBulkCalendarInsert = screen.bulkCalendarInsert(arrayList, anonymousClass1);
            if (objBulkCalendarInsert == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = objectRef;
            t = objBulkCalendarInsert;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) anonymousClass1.L$3;
            objectRef2 = (Ref.ObjectRef) anonymousClass1.L$2;
            arrayList = (List) anonymousClass1.L$1;
            ToolContext toolContext3 = (ToolContext) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            objectRef = objectRef3;
            toolContext2 = toolContext3;
            t = obj;
        }
        objectRef.element = t;
        if (((SystemActionResult) objectRef2.element).getResult() instanceof ActionResult.Ok) {
            if (((SystemActionResult) objectRef2.element).getEventUris().size() != arrayList.size()) {
                objectRef2.element = new SystemActionResult(new ActionResult.Failed("calendar_write_unconfirmed", null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                break;
            }
            List<String> eventUris = ((SystemActionResult) objectRef2.element).getEventUris();
            if (!(eventUris instanceof Collection) || !eventUris.isEmpty()) {
                Iterator<T> it = eventUris.iterator();
                while (it.hasNext()) {
                    if (INSTANCE.eventId((String) it.next()) == null) {
                        objectRef2.element = new SystemActionResult(new ActionResult.Failed("calendar_write_unconfirmed", null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                        break;
                    }
                }
            }
        }
        return SystemActionToolsKt.systemResult(toolContext2, (SystemActionResult) objectRef2.element, new Function1() { // from class: com.wangzan101.mika.core.cap.phone.BulkAddCalendarEvents$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return BulkAddCalendarEvents.execute$lambda$6(arrayList, objectRef2, (JsonObjectBuilder) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit execute$lambda$6(List list, Ref.ObjectRef objectRef, JsonObjectBuilder systemResult) {
        Intrinsics.checkNotNullParameter(systemResult, "$this$systemResult");
        JsonElementBuildersKt.put(systemResult, "inserted", Integer.valueOf(list.size()));
        List<String> eventUris = ((SystemActionResult) objectRef.element).getEventUris();
        BulkAddCalendarEvents bulkAddCalendarEvents = INSTANCE;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = eventUris.iterator();
        while (it.hasNext()) {
            String strEventId = bulkAddCalendarEvents.eventId((String) it.next());
            if (strEventId != null) {
                arrayList.add(strEventId);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(JsonElementKt.JsonPrimitive((String) it2.next()));
        }
        systemResult.put("eventIds", new JsonArray(arrayList3));
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Object obj = o.get("events");
        String contentOrNull = null;
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return null;
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) jsonArray);
        JsonObject jsonObject = objFirstOrNull instanceof JsonObject ? (JsonObject) objFirstOrNull : null;
        if (jsonObject != null && (jsonElement = (JsonElement) jsonObject.get((Object) TerminalActivity.EXTRA_TITLE)) != null) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null) {
                contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
            }
        }
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{jsonArray.size() + " 条", contentOrNull}), " · ", null, null, 0, null, null, 62, null);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        String contentOrNull;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return CollectionsKt.emptyList();
        }
        Object obj = r.getContent().get("inserted");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.listOf(new Observation(ObsKind.Fact, "日历提供方已确认保存 " + contentOrNull + " 条日程", "phone", null, null, null, null, null, null, 0, 0L, 0, 4088, null));
    }

    private final String eventId(String uri) {
        String strSubstringAfterLast$default;
        Long longOrNull;
        if (!StringsKt.startsWith$default(uri, "content://", false, 2, (Object) null)) {
            uri = null;
        }
        if (uri == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(uri, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null)) == null || (longOrNull = StringsKt.toLongOrNull(strSubstringAfterLast$default)) == null || longOrNull.longValue() <= 0) {
            return null;
        }
        return strSubstringAfterLast$default;
    }
}
