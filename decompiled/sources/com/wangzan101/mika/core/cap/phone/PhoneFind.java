package com.wangzan101.mika.core.cap.phone;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.UntilOutcome;
import com.wangzan101.mika.core.tool.Verb;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneFind;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "composite", "", "getComposite", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneFind implements PhoneTool {
    public static final PhoneFind INSTANCE = new PhoneFind();
    private static final Verb verb = Verb.PhoneFind;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;
    private static final String label = "滚动查找";
    private static final ToolDef def = new ToolDef("phone_find", Prompts.INSTANCE.tool("phone_find", new Pair[0]), MapsKt.mapOf(TuplesKt.to("text", ToolDefKt.str$default("Text or accessibility description to find.", null, 2, null)), TuplesKt.to("resourceId", ToolDefKt.str$default("Full or partial Android resource ID.", null, 2, null)), TuplesKt.to(InterfacesKt.DESCRIBED_ROLE, ToolDefKt.str$default("Full or partial role or class.", null, 2, null)), TuplesKt.to("direction", ToolDefKt.str("Where the target is: up or down.", CollectionsKt.listOf((Object[]) new String[]{"up", "down"}))), TuplesKt.to("maxScrolls", ToolDefKt.m7936int("Maximum scrolls before returning, 1-200 (default 30).", 1, 200))), CollectionsKt.listOf("direction"));

    private PhoneFind() {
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

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneFind$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneFind$execute$2", f = "PhoneAdvancedTools.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {58, 72}, m = "invokeSuspend", n = {SearchIntents.EXTRA_QUERY, "direction", "sub", KnowledgeIndex.APP, "previous", "scrolled", HelperHandoff.KEY_REASON, "result", "limit", "unchanged", "i", SearchIntents.EXTRA_QUERY, "direction", "sub", KnowledgeIndex.APP, "previous", "scrolled", HelperHandoff.KEY_REASON, "result", "limit", "unchanged", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2"})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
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

        /* JADX WARN: Code duplicated, block: B:34:0x0179 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x017a  */
        /* JADX WARN: Code duplicated, block: B:38:0x01a5 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:40:0x01ab  */
        /* JADX WARN: Code duplicated, block: B:45:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:48:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:60:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:61:0x0200  */
        /* JADX WARN: Code duplicated, block: B:66:0x020e  */
        /* JADX WARN: Code duplicated, block: B:68:0x0211  */
        /* JADX WARN: Code duplicated, block: B:69:0x0214  */
        /* JADX WARN: Code duplicated, block: B:72:0x0233  */
        /* JADX WARN: Code duplicated, block: B:74:0x0236  */
        /* JADX WARN: Code duplicated, block: B:75:0x023b  */
        /* JADX WARN: Code duplicated, block: B:81:0x0250  */
        /* JADX WARN: Code duplicated, block: B:83:0x0254  */
        /* JADX WARN: Code duplicated, block: B:84:0x025a  */
        /* JADX WARN: Code duplicated, block: B:86:0x0260  */
        /* JADX WARN: Code duplicated, block: B:88:0x02d2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:89:0x02d3  */
        /* JADX WARN: Code duplicated, block: B:99:0x0311  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v6, types: [T, kotlinx.serialization.json.JsonObject] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x02d3 -> B:90:0x02d8). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ArgError {
            PhoneAutomationEngine.Query query;
            String strStr$default;
            int i;
            Ref.IntRef intRef;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            String str;
            String str2;
            Ref.ObjectRef objectRef3;
            Ref.ObjectRef objectRef4;
            Integer num;
            String str3;
            Ref.IntRef intRef2;
            int i2;
            SubActions subActions;
            int i3;
            Ref.IntRef intRef3;
            String str4;
            Integer num2;
            SubActions subActions2;
            String str5;
            PhoneAutomationEngine.Query query2;
            Object objObserve$default;
            int i4;
            ScreenSnapshot lastSnapshot;
            String packageName;
            Object obj2;
            Object obj3;
            JsonPrimitive jsonPrimitive;
            int iIntValue;
            Integer numBoxInt;
            int iHashCode;
            int i5;
            Integer numBoxInt2;
            Object objRun;
            Object obj4;
            Integer num3;
            Ref.ObjectRef objectRef5;
            Integer intOrNull;
            T t;
            AnonymousClass2 anonymousClass2 = this;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = anonymousClass2.label;
            String str6 = "ok";
            if (i6 != 0) {
                if (i6 == 1) {
                    i4 = anonymousClass2.I$2;
                    int i7 = anonymousClass2.I$1;
                    int i8 = anonymousClass2.I$0;
                    Ref.ObjectRef objectRef6 = (Ref.ObjectRef) anonymousClass2.L$7;
                    Ref.ObjectRef objectRef7 = (Ref.ObjectRef) anonymousClass2.L$6;
                    Ref.IntRef intRef4 = (Ref.IntRef) anonymousClass2.L$5;
                    num2 = (Integer) anonymousClass2.L$4;
                    str4 = (String) anonymousClass2.L$3;
                    SubActions subActions3 = (SubActions) anonymousClass2.L$2;
                    String str7 = (String) anonymousClass2.L$1;
                    PhoneAutomationEngine.Query query3 = (PhoneAutomationEngine.Query) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = "direction";
                    objObserve$default = obj;
                    i3 = i7;
                    query2 = query3;
                    objectRef4 = objectRef6;
                    str5 = str7;
                    intRef3 = intRef4;
                    i2 = i8;
                    objectRef3 = objectRef7;
                    subActions2 = subActions3;
                    str = str6;
                    if (Intrinsics.areEqual(((ToolExecution) objObserve$default).getContent().get((Object) str6), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))) || (lastSnapshot = ScreenContextKt.getSession(anonymousClass2.$ctx).getLastSnapshot()) == null) {
                        objectRef3.element = "read_failed";
                    } else {
                        packageName = lastSnapshot.getPackageName();
                        if (packageName == null) {
                            packageName = lastSnapshot.getUnreadableApp();
                        }
                        if (!lastSnapshot.getProtected() || !lastSnapshot.getHasWindow() || packageName == null) {
                            objectRef3.element = "screen_needs_review";
                        } else if (str4 != null) {
                            if (Intrinsics.areEqual(str4, packageName)) {
                                packageName = str4;
                                obj2 = coroutine_suspended;
                                objectRef4.element = PhoneAutomationEngine.INSTANCE.find(lastSnapshot, query2, 100);
                                obj3 = ((JsonObject) objectRef4.element).get((Object) "total");
                                if (obj3 instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) obj3;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive != null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = intOrNull.intValue();
                                }
                                if (iIntValue > 0) {
                                    objectRef3.element = "found";
                                } else {
                                    numBoxInt = Boxing.boxInt(lastSnapshot.getWindows().hashCode());
                                    numBoxInt.intValue();
                                    if (lastSnapshot.getWindows().isEmpty()) {
                                        numBoxInt = null;
                                    }
                                    if (numBoxInt != null) {
                                        iHashCode = numBoxInt.intValue();
                                    } else {
                                        iHashCode = lastSnapshot.getElements().hashCode();
                                    }
                                    if (num2 == null && iHashCode == num2.intValue()) {
                                        i3++;
                                        i5 = 2;
                                    } else {
                                        i5 = 2;
                                        i3 = 0;
                                    }
                                    if (i3 >= i5) {
                                        objectRef3.element = "content_unchanged";
                                    } else {
                                        numBoxInt2 = Boxing.boxInt(iHashCode);
                                        if (i4 != i2) {
                                            String str8 = anonymousClass2.$ctx.getCallId() + ".scroll" + (i4 + 1);
                                            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                                            JsonElementBuildersKt.put(jsonObjectBuilder, str2, str5);
                                            JsonElementBuildersKt.put(jsonObjectBuilder, "amount", Boxing.boxInt(3));
                                            Unit unit = Unit.INSTANCE;
                                            anonymousClass2.L$0 = query2;
                                            anonymousClass2.L$1 = str5;
                                            anonymousClass2.L$2 = subActions2;
                                            anonymousClass2.L$3 = packageName;
                                            anonymousClass2.L$4 = numBoxInt2;
                                            anonymousClass2.L$5 = intRef3;
                                            anonymousClass2.L$6 = objectRef3;
                                            anonymousClass2.L$7 = objectRef4;
                                            anonymousClass2.I$0 = i2;
                                            anonymousClass2.I$1 = i3;
                                            anonymousClass2.I$2 = i4;
                                            anonymousClass2.label = 2;
                                            objRun = subActions2.run(new Part.ToolCall(str8, "phone_scroll", jsonObjectBuilder.build().toString(), (String) null, 8, (DefaultConstructorMarker) null), anonymousClass2);
                                            obj4 = obj2;
                                            if (objRun == obj4) {
                                                return obj4;
                                            }
                                            Ref.ObjectRef objectRef8 = objectRef4;
                                            num3 = numBoxInt2;
                                            objectRef5 = objectRef8;
                                        }
                                    }
                                }
                            } else {
                                objectRef3.element = UntilOutcome.APP_SWITCHED;
                            }
                        } else {
                            obj2 = coroutine_suspended;
                            objectRef4.element = PhoneAutomationEngine.INSTANCE.find(lastSnapshot, query2, 100);
                            obj3 = ((JsonObject) objectRef4.element).get((Object) "total");
                            if (obj3 instanceof JsonPrimitive) {
                                jsonPrimitive = (JsonPrimitive) obj3;
                            } else {
                                jsonPrimitive = null;
                            }
                            if (jsonPrimitive != null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = 0;
                            }
                            if (iIntValue > 0) {
                                objectRef3.element = "found";
                            } else {
                                numBoxInt = Boxing.boxInt(lastSnapshot.getWindows().hashCode());
                                numBoxInt.intValue();
                                if (lastSnapshot.getWindows().isEmpty()) {
                                    numBoxInt = null;
                                }
                                if (numBoxInt != null) {
                                    iHashCode = numBoxInt.intValue();
                                } else {
                                    iHashCode = lastSnapshot.getElements().hashCode();
                                }
                                if (num2 == null) {
                                    i5 = 2;
                                    i3 = 0;
                                } else {
                                    i3++;
                                    i5 = 2;
                                }
                                if (i3 >= i5) {
                                    objectRef3.element = "content_unchanged";
                                } else {
                                    numBoxInt2 = Boxing.boxInt(iHashCode);
                                    if (i4 != i2) {
                                        String str9 = anonymousClass2.$ctx.getCallId() + ".scroll" + (i4 + 1);
                                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                                        JsonElementBuildersKt.put(jsonObjectBuilder2, str2, str5);
                                        JsonElementBuildersKt.put(jsonObjectBuilder2, "amount", Boxing.boxInt(3));
                                        Unit unit2 = Unit.INSTANCE;
                                        anonymousClass2.L$0 = query2;
                                        anonymousClass2.L$1 = str5;
                                        anonymousClass2.L$2 = subActions2;
                                        anonymousClass2.L$3 = packageName;
                                        anonymousClass2.L$4 = numBoxInt2;
                                        anonymousClass2.L$5 = intRef3;
                                        anonymousClass2.L$6 = objectRef3;
                                        anonymousClass2.L$7 = objectRef4;
                                        anonymousClass2.I$0 = i2;
                                        anonymousClass2.I$1 = i3;
                                        anonymousClass2.I$2 = i4;
                                        anonymousClass2.label = 2;
                                        objRun = subActions2.run(new Part.ToolCall(str9, "phone_scroll", jsonObjectBuilder2.build().toString(), (String) null, 8, (DefaultConstructorMarker) null), anonymousClass2);
                                        obj4 = obj2;
                                        if (objRun == obj4) {
                                            return obj4;
                                        }
                                        Ref.ObjectRef objectRef9 = objectRef4;
                                        num3 = numBoxInt2;
                                        objectRef5 = objectRef9;
                                    }
                                }
                            }
                        }
                        objectRef = objectRef3;
                        intRef = intRef3;
                        objectRef2 = objectRef4;
                    }
                    objectRef = objectRef3;
                    intRef = intRef3;
                    objectRef2 = objectRef4;
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = anonymousClass2.I$2;
                    int i9 = anonymousClass2.I$1;
                    int i10 = anonymousClass2.I$0;
                    Ref.ObjectRef objectRef10 = (Ref.ObjectRef) anonymousClass2.L$7;
                    objectRef3 = (Ref.ObjectRef) anonymousClass2.L$6;
                    intRef3 = (Ref.IntRef) anonymousClass2.L$5;
                    num3 = (Integer) anonymousClass2.L$4;
                    String str10 = (String) anonymousClass2.L$3;
                    subActions2 = (SubActions) anonymousClass2.L$2;
                    str5 = (String) anonymousClass2.L$1;
                    query2 = (PhoneAutomationEngine.Query) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = "direction";
                    str = "ok";
                    packageName = str10;
                    i3 = i9;
                    i2 = i10;
                    objRun = obj;
                    obj4 = coroutine_suspended;
                    objectRef5 = objectRef10;
                }
                ToolExecution toolExecution = (ToolExecution) objRun;
                str = str;
                Ref.ObjectRef objectRef11 = objectRef5;
                if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) str), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    Object obj5 = toolExecution.getContent().get((Object) "error");
                    JsonPrimitive jsonPrimitive2 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                    if (jsonPrimitive2 != null) {
                        String contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                        t = contentOrNull;
                        if (contentOrNull == null) {
                            t = "scroll_failed";
                        }
                    } else {
                        t = "scroll_failed";
                    }
                    objectRef3.element = t;
                } else {
                    intRef3.element++;
                    if (i4 != i2) {
                        int i11 = i4 + 1;
                        query = query2;
                        strStr$default = str5;
                        subActions = subActions2;
                        num = num3;
                        objectRef4 = objectRef11;
                        i = i11;
                        coroutine_suspended = obj4;
                        intRef2 = intRef3;
                        str3 = packageName;
                        str6 = str;
                        anonymousClass2 = this;
                        anonymousClass2.L$0 = query;
                        anonymousClass2.L$1 = strStr$default;
                        anonymousClass2.L$2 = subActions;
                        anonymousClass2.L$3 = str3;
                        anonymousClass2.L$4 = num;
                        anonymousClass2.L$5 = intRef2;
                        anonymousClass2.L$6 = objectRef3;
                        anonymousClass2.L$7 = objectRef4;
                        anonymousClass2.I$0 = i2;
                        anonymousClass2.I$1 = i3;
                        anonymousClass2.I$2 = i;
                        anonymousClass2.label = 1;
                        objObserve$default = ScreenSession.observe$default(ScreenContextKt.getSession(anonymousClass2.$ctx), false, false, false, anonymousClass2, 2, null);
                        if (objObserve$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str11 = strStr$default;
                        query2 = query;
                        i4 = i;
                        subActions2 = subActions;
                        str5 = str11;
                        String str12 = str3;
                        intRef3 = intRef2;
                        num2 = num;
                        str4 = str12;
                        str = str6;
                        if (Intrinsics.areEqual(((ToolExecution) objObserve$default).getContent().get((Object) str6), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            objectRef3.element = "read_failed";
                        } else {
                            packageName = lastSnapshot.getPackageName();
                            if (packageName == null) {
                                packageName = lastSnapshot.getUnreadableApp();
                            }
                            if (!lastSnapshot.getProtected()) {
                            }
                            objectRef3.element = "screen_needs_review";
                            objectRef = objectRef3;
                            intRef = intRef3;
                            objectRef2 = objectRef4;
                        }
                        objectRef = objectRef3;
                        intRef = intRef3;
                        objectRef2 = objectRef4;
                    }
                }
                objectRef2 = objectRef11;
                objectRef = objectRef3;
                intRef = intRef3;
            } else {
                ResultKt.throwOnFailure(obj);
                query = new PhoneAutomationEngine.Query(Args.str$default(anonymousClass2.$a, "text", 0, 200, 2, null), Args.str$default(anonymousClass2.$a, "resourceId", 0, 200, 2, null), Args.str$default(anonymousClass2.$a, InterfacesKt.DESCRIBED_ROLE, 0, 100, 2, null));
                if (query.getText() == null && query.getResourceId() == null && query.getRole() == null) {
                    throw new ArgError("text", "give a target");
                }
                strStr$default = Args.str$default(anonymousClass2.$a, "direction", 0, 0, 6, null);
                Intrinsics.checkNotNull(strStr$default);
                i = 0;
                if (!SetsKt.setOf((Object[]) new String[]{"up", "down"}).contains(strStr$default)) {
                    throw new ArgError("direction", "must be up or down");
                }
                SubActions sub = anonymousClass2.$ctx.getSub();
                if (sub == null) {
                    return PhoneAdvancedToolsKt.fail("actions_unavailable");
                }
                Integer numM7932int = anonymousClass2.$a.m7932int("maxScrolls", 1, 200);
                int iIntValue2 = numM7932int != null ? numM7932int.intValue() : 30;
                intRef = new Ref.IntRef();
                objectRef = new Ref.ObjectRef();
                objectRef.element = "scroll_limit";
                objectRef2 = new Ref.ObjectRef();
                if (iIntValue2 >= 0) {
                    str2 = "direction";
                    objectRef3 = objectRef;
                    objectRef4 = objectRef2;
                    num = null;
                    str3 = null;
                    intRef2 = intRef;
                    i2 = iIntValue2;
                    subActions = sub;
                    i3 = 0;
                    anonymousClass2.L$0 = query;
                    anonymousClass2.L$1 = strStr$default;
                    anonymousClass2.L$2 = subActions;
                    anonymousClass2.L$3 = str3;
                    anonymousClass2.L$4 = num;
                    anonymousClass2.L$5 = intRef2;
                    anonymousClass2.L$6 = objectRef3;
                    anonymousClass2.L$7 = objectRef4;
                    anonymousClass2.I$0 = i2;
                    anonymousClass2.I$1 = i3;
                    anonymousClass2.I$2 = i;
                    anonymousClass2.label = 1;
                    objObserve$default = ScreenSession.observe$default(ScreenContextKt.getSession(anonymousClass2.$ctx), false, false, false, anonymousClass2, 2, null);
                    if (objObserve$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str13 = strStr$default;
                    query2 = query;
                    i4 = i;
                    subActions2 = subActions;
                    str5 = str13;
                    String str14 = str3;
                    intRef3 = intRef2;
                    num2 = num;
                    str4 = str14;
                    str = str6;
                    if (Intrinsics.areEqual(((ToolExecution) objObserve$default).getContent().get((Object) str6), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                        objectRef3.element = "read_failed";
                    } else {
                        packageName = lastSnapshot.getPackageName();
                        if (packageName == null) {
                            packageName = lastSnapshot.getUnreadableApp();
                        }
                        if (!lastSnapshot.getProtected()) {
                        }
                        objectRef3.element = "screen_needs_review";
                        objectRef = objectRef3;
                        intRef = intRef3;
                        objectRef2 = objectRef4;
                    }
                    objectRef = objectRef3;
                    intRef = intRef3;
                    objectRef2 = objectRef4;
                } else {
                    str = "ok";
                }
            }
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, str, Boxing.boxBoolean(Intrinsics.areEqual(objectRef.element, "found")));
            JsonElementBuildersKt.put(jsonObjectBuilder3, "found", Boxing.boxBoolean(Intrinsics.areEqual(objectRef.element, "found")));
            JsonElementBuildersKt.put(jsonObjectBuilder3, "stoppedBecause", (String) objectRef.element);
            JsonElementBuildersKt.put(jsonObjectBuilder3, "scrolls", Boxing.boxInt(intRef.element));
            JsonObject jsonObject = (JsonObject) objectRef2.element;
            if (jsonObject != null) {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    jsonObjectBuilder3.put(entry.getKey(), entry.getValue());
                }
            }
            return new ToolExecution(jsonObjectBuilder3.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(toolContext).textOnly(new AnonymousClass2(args, toolContext, null), continuation);
    }
}
