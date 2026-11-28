package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.screen.uistate.DwellStopKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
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
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PhoneAutomationTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0002J\u0012\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020#H\u0002J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0011H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneCollect;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "composite", "", "getComposite", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collect", "pageLines", "", "content", "Lkotlinx/serialization/json/JsonObject;", "fromY", "", "toY", "boundsFromCenter", "Lkotlinx/serialization/json/JsonArray;", "obj", "failure", "error", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneCollect implements PhoneTool {
    public static final PhoneCollect INSTANCE = new PhoneCollect();
    private static final Verb verb = Verb.Collect;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;
    private static final String label = "采集多屏内容";
    private static final ToolDef def = new ToolDef("phone_collect", Prompts.INSTANCE.tool("phone_collect", new Pair[0]), MapsKt.mapOf(TuplesKt.to("direction", ToolDefKt.str("Direction of newer content: up or down.", CollectionsKt.listOf((Object[]) new String[]{"up", "down"}))), TuplesKt.to("pages", ToolDefKt.m7936int("Maximum screens to inspect, 1-30 (default 10).", 1, 30)), TuplesKt.to("maxItems", ToolDefKt.m7936int("Maximum lines to return, 1-1000 (default 300).", 1, 1000)), TuplesKt.to("fromY", ToolDefKt.m7936int("Top of the content area, normalized 0-999 (default 50).", 0, 999)), TuplesKt.to("toY", ToolDefKt.m7936int("Bottom of the content area, normalized 0-999 (default 950).", 0, 999))), CollectionsKt.listOf("direction"));

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneCollect$collect$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAutomationTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneCollect", f = "PhoneAutomationTools.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {78, 106}, m = "collect", n = {"ctx", "direction", "sub", "collected", KnowledgeIndex.APP, "inspected", "scrolled", "stopped", "finalScreen", "pages", "maxItems", "fromY", "toY", "noNewPages", "page", "ctx", "direction", "sub", "collected", KnowledgeIndex.APP, "inspected", "scrolled", "stopped", "finalScreen", "pages", "maxItems", "fromY", "toY", "noNewPages", "page"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneCollect.this.collect(null, null, this);
        }
    }

    private PhoneCollect() {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneCollect$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAutomationTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneCollect$execute$2", f = "PhoneAutomationTools.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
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
                obj = PhoneCollect.INSTANCE.collect(this.$a, this.$ctx, this);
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
    /* JADX WARN: Code duplicated, block: B:100:0x034c  */
    /* JADX WARN: Code duplicated, block: B:101:0x035b  */
    /* JADX WARN: Code duplicated, block: B:104:0x037d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0380  */
    /* JADX WARN: Code duplicated, block: B:108:0x038b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0390  */
    /* JADX WARN: Code duplicated, block: B:111:0x0393  */
    /* JADX WARN: Code duplicated, block: B:112:0x0398  */
    /* JADX WARN: Code duplicated, block: B:114:0x039c  */
    /* JADX WARN: Code duplicated, block: B:116:0x041d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x041e  */
    /* JADX WARN: Code duplicated, block: B:127:0x046a  */
    /* JADX WARN: Code duplicated, block: B:132:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:136:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:137:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:140:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:143:0x0536  */
    /* JADX WARN: Code duplicated, block: B:147:0x0543  */
    /* JADX WARN: Code duplicated, block: B:150:0x0562  */
    /* JADX WARN: Code duplicated, block: B:45:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:47:0x0249 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x024a  */
    /* JADX WARN: Code duplicated, block: B:51:0x027e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0288  */
    /* JADX WARN: Code duplicated, block: B:54:0x028c  */
    /* JADX WARN: Code duplicated, block: B:56:0x028f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0295  */
    /* JADX WARN: Code duplicated, block: B:61:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x02da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v6, types: [T, kotlinx.serialization.json.JsonObject] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x041e -> B:118:0x042e). Please report as a decompilation issue!!! */
    public final Object collect(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        AnonymousClass1 anonymousClass2;
        Object obj;
        String str;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        int i;
        String str2;
        Object obj2;
        Ref.ObjectRef objectRef;
        SubActions subActions;
        Ref.ObjectRef objectRef2;
        int i2;
        int i3;
        int i4;
        int i5;
        String str3;
        Ref.ObjectRef objectRef3;
        String str4;
        Ref.ObjectRef objectRef4;
        int i6;
        ToolContext toolContext2;
        Ref.IntRef intRef3;
        Object obj3;
        Object objRun;
        AnonymousClass1 anonymousClass3;
        Ref.ObjectRef objectRef5;
        int i7;
        int i8;
        int i9;
        int i10;
        ToolContext toolContext3;
        int i11;
        Ref.ObjectRef objectRef6;
        String str5;
        ?? content;
        String str6;
        String str7;
        Object obj4;
        JsonArray jsonArray;
        boolean z;
        ToolContext toolContext4;
        String str8;
        boolean z2;
        List<String> listPageLines;
        int size;
        T tPrependPage;
        int i12;
        ToolContext toolContext5;
        Ref.IntRef intRef4;
        String str9;
        Object objRun2;
        Object obj5;
        int i13;
        int i14;
        ToolContext toolContext6;
        int i15;
        Ref.ObjectRef objectRef7;
        String str10;
        Object obj6;
        JsonPrimitive jsonPrimitive;
        T t;
        String contentOrNull;
        int i16;
        int i17;
        int i18;
        ToolContext toolContext7;
        Object obj7;
        JsonObjectBuilder jsonObjectBuilder;
        boolean z3;
        boolean z4;
        JsonObject jsonObject;
        JsonElement jsonElement;
        T t2;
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
        AnonymousClass1 anonymousClass4 = anonymousClass1;
        Object obj8 = anonymousClass4.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i19 = anonymousClass4.label;
        if (i19 == 0) {
            ResultKt.throwOnFailure(obj8);
            String strStr$default = Args.str$default(args, "direction", 0, 0, 6, null);
            Intrinsics.checkNotNull(strStr$default);
            if (!SetsKt.setOf((Object[]) new String[]{"up", "down"}).contains(strStr$default)) {
                return failure("invalid_direction");
            }
            Integer numM7932int = args.m7932int("pages", 1, 30);
            int iIntValue = numM7932int != null ? numM7932int.intValue() : 10;
            Integer numM7932int2 = args.m7932int("maxItems", 1, 1000);
            int iIntValue2 = numM7932int2 != null ? numM7932int2.intValue() : 300;
            Integer numM7932int3 = args.m7932int("fromY", 0, 999);
            int iIntValue3 = numM7932int3 != null ? numM7932int3.intValue() : 50;
            Integer numM7932int4 = args.m7932int("toY", 0, 999);
            int iIntValue4 = numM7932int4 != null ? numM7932int4.intValue() : 950;
            if (iIntValue3 >= iIntValue4) {
                return failure("invalid_region");
            }
            SubActions sub = toolContext.getSub();
            if (sub == null) {
                return failure("actions_unavailable");
            }
            Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
            objectRef8.element = CollectionsKt.emptyList();
            Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
            Ref.IntRef intRef5 = new Ref.IntRef();
            Ref.IntRef intRef6 = new Ref.IntRef();
            Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
            objectRef10.element = DwellStopKt.PAGE_LIMIT;
            Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
            anonymousClass2 = anonymousClass4;
            obj = coroutine_suspended;
            str = "ok";
            intRef = intRef5;
            intRef2 = intRef6;
            i = 0;
            str2 = ScreenFamily.APP_PLACE;
            obj2 = "down";
            objectRef = objectRef10;
            subActions = sub;
            objectRef2 = objectRef8;
            i2 = iIntValue3;
            i3 = iIntValue4;
            i4 = iIntValue;
            i5 = iIntValue2;
            str3 = strStr$default;
            objectRef3 = objectRef11;
            str4 = "error";
            objectRef4 = objectRef9;
            i6 = 0;
            toolContext2 = toolContext;
            if (i < i4) {
                int i20 = i6;
                i16 = i3;
                i17 = i2;
                i18 = i;
                Part.ToolCall toolCall = new Part.ToolCall(toolContext2.getCallId() + ".read" + (i + 1), "phone_list_elements", "{}", (String) null, 8, (DefaultConstructorMarker) null);
                anonymousClass2.L$0 = toolContext2;
                anonymousClass2.L$1 = str3;
                anonymousClass2.L$2 = subActions;
                anonymousClass2.L$3 = objectRef2;
                anonymousClass2.L$4 = objectRef4;
                anonymousClass2.L$5 = intRef;
                anonymousClass2.L$6 = intRef2;
                anonymousClass2.L$7 = objectRef;
                anonymousClass2.L$8 = objectRef3;
                anonymousClass2.I$0 = i4;
                anonymousClass2.I$1 = i5;
                anonymousClass2.I$2 = i17;
                anonymousClass2.I$3 = i16;
                i7 = i20;
                anonymousClass2.I$4 = i7;
                toolContext7 = toolContext2;
                anonymousClass2.I$5 = i18;
                anonymousClass2.label = 1;
                objRun = subActions.run(toolCall, anonymousClass2);
                obj7 = obj;
                if (objRun == obj7) {
                    return obj7;
                }
                obj3 = obj7;
                intRef3 = intRef2;
                objectRef6 = objectRef;
                anonymousClass3 = anonymousClass2;
                str5 = str3;
                objectRef5 = objectRef3;
                i11 = i18;
                toolContext3 = toolContext7;
                i9 = i4;
                i10 = i16;
                i8 = i17;
                content = ((ToolExecution) objRun).getContent();
                SubActions subActions2 = subActions;
                str6 = str;
                AnonymousClass1 anonymousClass5 = anonymousClass3;
                str7 = str6;
                if (!Intrinsics.areEqual(content.get(str6), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    String str11 = str4;
                    obj6 = content.get(str11);
                    if (obj6 instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj6;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                        t = contentOrNull;
                        if (contentOrNull == null) {
                            t = "read_failed";
                        }
                    } else {
                        t = "read_failed";
                    }
                    objectRef6.element = t;
                    str8 = str11;
                } else {
                    obj4 = content.get("visibleText");
                    if (obj4 instanceof JsonArray) {
                        jsonArray = (JsonArray) obj4;
                    } else {
                        jsonArray = null;
                    }
                    if (jsonArray != null) {
                        z = true;
                        toolContext4 = toolContext3;
                        if (jsonArray.isEmpty() ^ true) {
                        }
                        if (!Intrinsics.areEqual(content.get("protected"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))) {
                        }
                        str8 = str4;
                        z2 = true;
                        objectRef6.element = "screen_needs_review";
                        objectRef = objectRef6;
                        objectRef3 = objectRef5;
                        intRef2 = intRef3;
                        str10 = str2;
                        List listTake = CollectionsKt.take((Iterable) objectRef2.element, i5);
                        String strJoinToString$default = CollectionsKt.joinToString$default(listTake, StringUtils.LF, null, null, 0, null, null, 62, null);
                        jsonObjectBuilder = new JsonObjectBuilder();
                        if (intRef.element > 0) {
                            z3 = z2;
                        } else {
                            z3 = false;
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
                        if (intRef.element == 0) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
                        JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake.size()));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
                        if (((List) objectRef2.element).size() <= i5) {
                            z4 = z2;
                        } else {
                            z4 = z2;
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default, 50000));
                        jsonObject = (JsonObject) objectRef3.element;
                        if (jsonObject != null) {
                            jsonObjectBuilder.put("snapshotId", jsonElement);
                            Unit unit = Unit.INSTANCE;
                        }
                        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    z = true;
                    toolContext4 = toolContext3;
                    if (!Intrinsics.areEqual(content.get("protected"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))) {
                    }
                    str8 = str4;
                    z2 = true;
                    objectRef6.element = "screen_needs_review";
                    objectRef = objectRef6;
                    objectRef3 = objectRef5;
                    intRef2 = intRef3;
                    str10 = str2;
                    List listTake2 = CollectionsKt.take((Iterable) objectRef2.element, i5);
                    String strJoinToString$default2 = CollectionsKt.joinToString$default(listTake2, StringUtils.LF, null, null, 0, null, null, 62, null);
                    jsonObjectBuilder = new JsonObjectBuilder();
                    if (intRef.element > 0) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
                    if (intRef.element == 0) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake2.size()));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
                    if (((List) objectRef2.element).size() <= i5) {
                        z4 = z2;
                    } else {
                        z4 = z2;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default2, 50000));
                    jsonObject = (JsonObject) objectRef3.element;
                    if (jsonObject != null) {
                        jsonObjectBuilder.put("snapshotId", jsonElement);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
                z2 = true;
                objectRef = objectRef6;
                objectRef3 = objectRef5;
                intRef2 = intRef3;
                str10 = str2;
                List listTake3 = CollectionsKt.take((Iterable) objectRef2.element, i5);
                String strJoinToString$default3 = CollectionsKt.joinToString$default(listTake3, StringUtils.LF, null, null, 0, null, null, 62, null);
                jsonObjectBuilder = new JsonObjectBuilder();
                if (intRef.element > 0) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
                if (intRef.element == 0) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
                JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
                JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
                JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake3.size()));
                JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
                if (((List) objectRef2.element).size() <= i5) {
                    z4 = z2;
                } else {
                    z4 = z2;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default3, 50000));
                jsonObject = (JsonObject) objectRef3.element;
                if (jsonObject != null) {
                    jsonObjectBuilder.put("snapshotId", jsonElement);
                    Unit unit3 = Unit.INSTANCE;
                }
                return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            str10 = str2;
            str8 = str4;
            str7 = str;
            z2 = true;
            List listTake4 = CollectionsKt.take((Iterable) objectRef2.element, i5);
            String strJoinToString$default4 = CollectionsKt.joinToString$default(listTake4, StringUtils.LF, null, null, 0, null, null, 62, null);
            jsonObjectBuilder = new JsonObjectBuilder();
            if (intRef.element > 0) {
                z3 = z2;
            } else {
                z3 = false;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
            if (intRef.element == 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
            JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
            JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
            JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake4.size()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
            if (((List) objectRef2.element).size() <= i5) {
                z4 = z2;
            } else {
                z4 = z2;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default4, 50000));
            jsonObject = (JsonObject) objectRef3.element;
            if (jsonObject != null) {
                jsonObjectBuilder.put("snapshotId", jsonElement);
                Unit unit4 = Unit.INSTANCE;
            }
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        if (i19 == 1) {
            int i21 = anonymousClass4.I$5;
            int i22 = anonymousClass4.I$4;
            i10 = anonymousClass4.I$3;
            int i23 = anonymousClass4.I$2;
            int i24 = anonymousClass4.I$1;
            int i25 = anonymousClass4.I$0;
            Ref.ObjectRef objectRef12 = (Ref.ObjectRef) anonymousClass4.L$8;
            Ref.ObjectRef objectRef13 = (Ref.ObjectRef) anonymousClass4.L$7;
            Ref.IntRef intRef7 = (Ref.IntRef) anonymousClass4.L$6;
            Ref.IntRef intRef8 = (Ref.IntRef) anonymousClass4.L$5;
            Ref.ObjectRef objectRef14 = (Ref.ObjectRef) anonymousClass4.L$4;
            Ref.ObjectRef objectRef15 = (Ref.ObjectRef) anonymousClass4.L$3;
            SubActions subActions3 = (SubActions) anonymousClass4.L$2;
            String str12 = (String) anonymousClass4.L$1;
            ToolContext toolContext8 = (ToolContext) anonymousClass4.L$0;
            ResultKt.throwOnFailure(obj8);
            intRef3 = intRef7;
            str5 = str12;
            obj3 = coroutine_suspended;
            objectRef5 = objectRef12;
            subActions = subActions3;
            str = "ok";
            intRef = intRef8;
            objRun = obj8;
            objectRef6 = objectRef13;
            toolContext3 = toolContext8;
            i11 = i21;
            obj2 = "down";
            objectRef2 = objectRef15;
            str4 = "error";
            objectRef4 = objectRef14;
            str2 = ScreenFamily.APP_PLACE;
            anonymousClass3 = anonymousClass4;
            i7 = i22;
            i8 = i23;
            i5 = i24;
            i9 = i25;
            content = ((ToolExecution) objRun).getContent();
            SubActions subActions4 = subActions;
            str6 = str;
            AnonymousClass1 anonymousClass6 = anonymousClass3;
            str7 = str6;
            if (!Intrinsics.areEqual(content.get(str6), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                String str13 = str4;
                obj6 = content.get(str13);
                if (obj6 instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj6;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                    t = contentOrNull;
                    if (contentOrNull == null) {
                        t = "read_failed";
                    }
                } else {
                    t = "read_failed";
                }
                objectRef6.element = t;
                str8 = str13;
            } else {
                obj4 = content.get("visibleText");
                if (obj4 instanceof JsonArray) {
                    jsonArray = (JsonArray) obj4;
                } else {
                    jsonArray = null;
                }
                if (jsonArray != null) {
                    z = true;
                    toolContext4 = toolContext3;
                    boolean z5 = jsonArray.isEmpty() ^ true;
                    if (!Intrinsics.areEqual(content.get("protected"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z))) || (!z5 && (Intrinsics.areEqual(content.get("readable"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))) || content.get("imageReason") != null))) {
                        str8 = str4;
                        z2 = true;
                        objectRef6.element = "screen_needs_review";
                    } else {
                        String str14 = str2;
                        Object obj9 = content.get(str14);
                        JsonPrimitive jsonPrimitive2 = obj9 instanceof JsonPrimitive ? (JsonPrimitive) obj9 : null;
                        T contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : 0;
                        if (i11 != 0) {
                            if (objectRef4.element == 0 || Intrinsics.areEqual(contentOrNull2, objectRef4.element)) {
                                listPageLines = pageLines(content, i8, i10);
                                str2 = str14;
                                size = ((List) objectRef2.element).size();
                                obj2 = obj2;
                                if (Intrinsics.areEqual(str5, obj2)) {
                                    tPrependPage = PhoneAutomationEngine.INSTANCE.appendPage((List) objectRef2.element, listPageLines);
                                } else {
                                    tPrependPage = PhoneAutomationEngine.INSTANCE.prependPage((List) objectRef2.element, listPageLines);
                                }
                                objectRef2.element = tPrependPage;
                                intRef.element++;
                                objectRef5.element = content;
                                if (((List) objectRef2.element).size() == size) {
                                    i12 = i7 + 1;
                                } else {
                                    i12 = 0;
                                }
                                if (((List) objectRef2.element).size() < i5) {
                                    objectRef6.element = "item_limit";
                                } else if (i12 < 2) {
                                    objectRef6.element = "no_new_content";
                                } else if (i11 != i9 - 1) {
                                    String str15 = toolContext4.getCallId() + ".scroll" + (i11 + 1);
                                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                                    JsonElementBuildersKt.put(jsonObjectBuilder2, "direction", str5);
                                    JsonElementBuildersKt.put(jsonObjectBuilder2, "amount", Boxing.boxInt(3));
                                    Unit unit5 = Unit.INSTANCE;
                                    Part.ToolCall toolCall2 = new Part.ToolCall(str15, "phone_scroll", jsonObjectBuilder2.build().toString(), (String) null, 8, (DefaultConstructorMarker) null);
                                    toolContext5 = toolContext4;
                                    anonymousClass6.L$0 = toolContext5;
                                    anonymousClass6.L$1 = str5;
                                    subActions = subActions4;
                                    anonymousClass6.L$2 = subActions;
                                    anonymousClass6.L$3 = objectRef2;
                                    anonymousClass6.L$4 = objectRef4;
                                    anonymousClass6.L$5 = intRef;
                                    intRef4 = intRef3;
                                    anonymousClass6.L$6 = intRef4;
                                    anonymousClass6.L$7 = objectRef6;
                                    anonymousClass6.L$8 = objectRef5;
                                    anonymousClass6.I$0 = i9;
                                    anonymousClass6.I$1 = i5;
                                    anonymousClass6.I$2 = i8;
                                    str9 = str5;
                                    anonymousClass6.I$3 = i10;
                                    anonymousClass6.I$4 = i12;
                                    anonymousClass6.I$5 = i11;
                                    anonymousClass6.label = 2;
                                    objRun2 = subActions.run(toolCall2, anonymousClass6);
                                    obj5 = obj3;
                                    if (objRun2 == obj5) {
                                        return obj5;
                                    }
                                    i13 = i12;
                                    i14 = i11;
                                    toolContext6 = toolContext5;
                                    anonymousClass4 = anonymousClass6;
                                    objectRef = objectRef6;
                                    obj8 = objRun2;
                                    i15 = i9;
                                    i2 = i8;
                                    i3 = i10;
                                    objectRef7 = objectRef5;
                                    intRef2 = intRef4;
                                }
                            } else {
                                objectRef6.element = UntilOutcome.APP_SWITCHED;
                            }
                            str8 = str4;
                        } else if (contentOrNull2 == 0) {
                            objectRef6.element = "no_app_open";
                        } else {
                            objectRef4.element = contentOrNull2;
                            listPageLines = pageLines(content, i8, i10);
                            str2 = str14;
                            size = ((List) objectRef2.element).size();
                            obj2 = obj2;
                            if (Intrinsics.areEqual(str5, obj2)) {
                                tPrependPage = PhoneAutomationEngine.INSTANCE.appendPage((List) objectRef2.element, listPageLines);
                            } else {
                                tPrependPage = PhoneAutomationEngine.INSTANCE.prependPage((List) objectRef2.element, listPageLines);
                            }
                            objectRef2.element = tPrependPage;
                            intRef.element++;
                            objectRef5.element = content;
                            if (((List) objectRef2.element).size() == size) {
                                i12 = i7 + 1;
                            } else {
                                i12 = 0;
                            }
                            if (((List) objectRef2.element).size() < i5) {
                                objectRef6.element = "item_limit";
                            } else if (i12 < 2) {
                                objectRef6.element = "no_new_content";
                            } else if (i11 != i9 - 1) {
                                String str16 = toolContext4.getCallId() + ".scroll" + (i11 + 1);
                                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(jsonObjectBuilder3, "direction", str5);
                                JsonElementBuildersKt.put(jsonObjectBuilder3, "amount", Boxing.boxInt(3));
                                Unit unit6 = Unit.INSTANCE;
                                Part.ToolCall toolCall3 = new Part.ToolCall(str16, "phone_scroll", jsonObjectBuilder3.build().toString(), (String) null, 8, (DefaultConstructorMarker) null);
                                toolContext5 = toolContext4;
                                anonymousClass6.L$0 = toolContext5;
                                anonymousClass6.L$1 = str5;
                                subActions = subActions4;
                                anonymousClass6.L$2 = subActions;
                                anonymousClass6.L$3 = objectRef2;
                                anonymousClass6.L$4 = objectRef4;
                                anonymousClass6.L$5 = intRef;
                                intRef4 = intRef3;
                                anonymousClass6.L$6 = intRef4;
                                anonymousClass6.L$7 = objectRef6;
                                anonymousClass6.L$8 = objectRef5;
                                anonymousClass6.I$0 = i9;
                                anonymousClass6.I$1 = i5;
                                anonymousClass6.I$2 = i8;
                                str9 = str5;
                                anonymousClass6.I$3 = i10;
                                anonymousClass6.I$4 = i12;
                                anonymousClass6.I$5 = i11;
                                anonymousClass6.label = 2;
                                objRun2 = subActions.run(toolCall3, anonymousClass6);
                                obj5 = obj3;
                                if (objRun2 == obj5) {
                                    return obj5;
                                }
                                i13 = i12;
                                i14 = i11;
                                toolContext6 = toolContext5;
                                anonymousClass4 = anonymousClass6;
                                objectRef = objectRef6;
                                obj8 = objRun2;
                                i15 = i9;
                                i2 = i8;
                                i3 = i10;
                                objectRef7 = objectRef5;
                                intRef2 = intRef4;
                            }
                            str8 = str4;
                        }
                        str2 = str14;
                        str8 = str4;
                    }
                    objectRef = objectRef6;
                    objectRef3 = objectRef5;
                    intRef2 = intRef3;
                    str10 = str2;
                    List listTake5 = CollectionsKt.take((Iterable) objectRef2.element, i5);
                    String strJoinToString$default5 = CollectionsKt.joinToString$default(listTake5, StringUtils.LF, null, null, 0, null, null, 62, null);
                    jsonObjectBuilder = new JsonObjectBuilder();
                    if (intRef.element > 0) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
                    if (intRef.element == 0) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake5.size()));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
                    if (((List) objectRef2.element).size() <= i5 || strJoinToString$default5.length() > 49000) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default5, 50000));
                    jsonObject = (JsonObject) objectRef3.element;
                    if (jsonObject != null && (jsonElement = (JsonElement) jsonObject.get((Object) "snapshotId")) != null) {
                        jsonObjectBuilder.put("snapshotId", jsonElement);
                        Unit unit7 = Unit.INSTANCE;
                    }
                    return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
                z = true;
                toolContext4 = toolContext3;
                if (!Intrinsics.areEqual(content.get("protected"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))) {
                }
                str8 = str4;
                z2 = true;
                objectRef6.element = "screen_needs_review";
                objectRef = objectRef6;
                objectRef3 = objectRef5;
                intRef2 = intRef3;
                str10 = str2;
                List listTake6 = CollectionsKt.take((Iterable) objectRef2.element, i5);
                String strJoinToString$default6 = CollectionsKt.joinToString$default(listTake6, StringUtils.LF, null, null, 0, null, null, 62, null);
                jsonObjectBuilder = new JsonObjectBuilder();
                if (intRef.element > 0) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
                if (intRef.element == 0) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
                JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
                JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
                JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake6.size()));
                JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
                if (((List) objectRef2.element).size() <= i5) {
                    z4 = z2;
                } else {
                    z4 = z2;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default6, 50000));
                jsonObject = (JsonObject) objectRef3.element;
                if (jsonObject != null) {
                    jsonObjectBuilder.put("snapshotId", jsonElement);
                    Unit unit8 = Unit.INSTANCE;
                }
                return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            z2 = true;
            objectRef = objectRef6;
            objectRef3 = objectRef5;
            intRef2 = intRef3;
            str10 = str2;
            List listTake7 = CollectionsKt.take((Iterable) objectRef2.element, i5);
            String strJoinToString$default7 = CollectionsKt.joinToString$default(listTake7, StringUtils.LF, null, null, 0, null, null, 62, null);
            jsonObjectBuilder = new JsonObjectBuilder();
            if (intRef.element > 0) {
                z3 = z2;
            } else {
                z3 = false;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
            if (intRef.element == 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
            JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
            JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
            JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake7.size()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
            if (((List) objectRef2.element).size() <= i5) {
                z4 = z2;
            } else {
                z4 = z2;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default7, 50000));
            jsonObject = (JsonObject) objectRef3.element;
            if (jsonObject != null) {
                jsonObjectBuilder.put("snapshotId", jsonElement);
                Unit unit9 = Unit.INSTANCE;
            }
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        if (i19 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i26 = anonymousClass4.I$5;
        int i27 = anonymousClass4.I$4;
        int i28 = anonymousClass4.I$3;
        int i29 = anonymousClass4.I$2;
        i5 = anonymousClass4.I$1;
        int i30 = anonymousClass4.I$0;
        objectRef7 = (Ref.ObjectRef) anonymousClass4.L$8;
        Ref.ObjectRef objectRef16 = (Ref.ObjectRef) anonymousClass4.L$7;
        Ref.IntRef intRef9 = (Ref.IntRef) anonymousClass4.L$6;
        Ref.IntRef intRef10 = (Ref.IntRef) anonymousClass4.L$5;
        Ref.ObjectRef objectRef17 = (Ref.ObjectRef) anonymousClass4.L$4;
        Ref.ObjectRef objectRef18 = (Ref.ObjectRef) anonymousClass4.L$3;
        SubActions subActions5 = (SubActions) anonymousClass4.L$2;
        String str17 = (String) anonymousClass4.L$1;
        toolContext6 = (ToolContext) anonymousClass4.L$0;
        ResultKt.throwOnFailure(obj8);
        obj5 = coroutine_suspended;
        str7 = "ok";
        intRef = intRef10;
        intRef2 = intRef9;
        obj2 = "down";
        objectRef2 = objectRef18;
        str4 = "error";
        objectRef4 = objectRef17;
        str2 = ScreenFamily.APP_PLACE;
        objectRef = objectRef16;
        subActions = subActions5;
        str9 = str17;
        i13 = i27;
        i14 = i26;
        i3 = i28;
        i15 = i30;
        i2 = i29;
        ToolExecution toolExecution = (ToolExecution) obj8;
        Object obj10 = obj5;
        ToolContext toolContext9 = toolContext6;
        str7 = str7;
        int i31 = i15;
        if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) str7), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
            str8 = str4;
            Object obj11 = toolExecution.getContent().get((Object) str8);
            JsonPrimitive jsonPrimitive3 = obj11 instanceof JsonPrimitive ? (JsonPrimitive) obj11 : null;
            if (jsonPrimitive3 != null) {
                String contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive3);
                t2 = contentOrNull3;
                if (contentOrNull3 == null) {
                    t2 = "scroll_failed";
                }
            } else {
                t2 = "scroll_failed";
            }
            objectRef.element = t2;
            objectRef3 = objectRef7;
            str10 = str2;
        } else {
            intRef2.element++;
            int i32 = i14 + 1;
            toolContext2 = toolContext9;
            str4 = str4;
            objectRef3 = objectRef7;
            i6 = i13;
            obj = obj10;
            i4 = i31;
            AnonymousClass1 anonymousClass7 = anonymousClass4;
            i = i32;
            anonymousClass2 = anonymousClass7;
            String str18 = str9;
            str = str7;
            str3 = str18;
            if (i < i4) {
                int i210 = i6;
                i16 = i3;
                i17 = i2;
                i18 = i;
                Part.ToolCall toolCall4 = new Part.ToolCall(toolContext2.getCallId() + ".read" + (i + 1), "phone_list_elements", "{}", (String) null, 8, (DefaultConstructorMarker) null);
                anonymousClass2.L$0 = toolContext2;
                anonymousClass2.L$1 = str3;
                anonymousClass2.L$2 = subActions;
                anonymousClass2.L$3 = objectRef2;
                anonymousClass2.L$4 = objectRef4;
                anonymousClass2.L$5 = intRef;
                anonymousClass2.L$6 = intRef2;
                anonymousClass2.L$7 = objectRef;
                anonymousClass2.L$8 = objectRef3;
                anonymousClass2.I$0 = i4;
                anonymousClass2.I$1 = i5;
                anonymousClass2.I$2 = i17;
                anonymousClass2.I$3 = i16;
                i7 = i210;
                anonymousClass2.I$4 = i7;
                toolContext7 = toolContext2;
                anonymousClass2.I$5 = i18;
                anonymousClass2.label = 1;
                objRun = subActions.run(toolCall4, anonymousClass2);
                obj7 = obj;
                if (objRun == obj7) {
                    return obj7;
                }
                obj3 = obj7;
                intRef3 = intRef2;
                objectRef6 = objectRef;
                anonymousClass3 = anonymousClass2;
                str5 = str3;
                objectRef5 = objectRef3;
                i11 = i18;
                toolContext3 = toolContext7;
                i9 = i4;
                i10 = i16;
                i8 = i17;
                content = ((ToolExecution) objRun).getContent();
                SubActions subActions6 = subActions;
                str6 = str;
                AnonymousClass1 anonymousClass8 = anonymousClass3;
                str7 = str6;
                if (!Intrinsics.areEqual(content.get(str6), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    String str19 = str4;
                    obj6 = content.get(str19);
                    if (obj6 instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj6;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                        t = contentOrNull;
                        if (contentOrNull == null) {
                            t = "read_failed";
                        }
                    } else {
                        t = "read_failed";
                    }
                    objectRef6.element = t;
                    str8 = str19;
                } else {
                    obj4 = content.get("visibleText");
                    if (obj4 instanceof JsonArray) {
                        jsonArray = (JsonArray) obj4;
                    } else {
                        jsonArray = null;
                    }
                    if (jsonArray != null) {
                        z = true;
                        toolContext4 = toolContext3;
                        if (jsonArray.isEmpty() ^ true) {
                        }
                        if (!Intrinsics.areEqual(content.get("protected"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))) {
                        }
                        str8 = str4;
                        z2 = true;
                        objectRef6.element = "screen_needs_review";
                        objectRef = objectRef6;
                        objectRef3 = objectRef5;
                        intRef2 = intRef3;
                        str10 = str2;
                        List listTake8 = CollectionsKt.take((Iterable) objectRef2.element, i5);
                        String strJoinToString$default8 = CollectionsKt.joinToString$default(listTake8, StringUtils.LF, null, null, 0, null, null, 62, null);
                        jsonObjectBuilder = new JsonObjectBuilder();
                        if (intRef.element > 0) {
                            z3 = z2;
                        } else {
                            z3 = false;
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
                        if (intRef.element == 0) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
                        JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake8.size()));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
                        if (((List) objectRef2.element).size() <= i5) {
                            z4 = z2;
                        } else {
                            z4 = z2;
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default8, 50000));
                        jsonObject = (JsonObject) objectRef3.element;
                        if (jsonObject != null) {
                            jsonObjectBuilder.put("snapshotId", jsonElement);
                            Unit unit10 = Unit.INSTANCE;
                        }
                        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    z = true;
                    toolContext4 = toolContext3;
                    if (!Intrinsics.areEqual(content.get("protected"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(z)))) {
                    }
                    str8 = str4;
                    z2 = true;
                    objectRef6.element = "screen_needs_review";
                    objectRef = objectRef6;
                    objectRef3 = objectRef5;
                    intRef2 = intRef3;
                    str10 = str2;
                    List listTake9 = CollectionsKt.take((Iterable) objectRef2.element, i5);
                    String strJoinToString$default9 = CollectionsKt.joinToString$default(listTake9, StringUtils.LF, null, null, 0, null, null, 62, null);
                    jsonObjectBuilder = new JsonObjectBuilder();
                    if (intRef.element > 0) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
                    if (intRef.element == 0) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake9.size()));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
                    if (((List) objectRef2.element).size() <= i5) {
                        z4 = z2;
                    } else {
                        z4 = z2;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default9, 50000));
                    jsonObject = (JsonObject) objectRef3.element;
                    if (jsonObject != null) {
                        jsonObjectBuilder.put("snapshotId", jsonElement);
                        Unit unit11 = Unit.INSTANCE;
                    }
                    return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
                z2 = true;
                objectRef = objectRef6;
                objectRef3 = objectRef5;
                intRef2 = intRef3;
                str10 = str2;
                List listTake10 = CollectionsKt.take((Iterable) objectRef2.element, i5);
                String strJoinToString$default10 = CollectionsKt.joinToString$default(listTake10, StringUtils.LF, null, null, 0, null, null, 62, null);
                jsonObjectBuilder = new JsonObjectBuilder();
                if (intRef.element > 0) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
                if (intRef.element == 0) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
                JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
                JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
                JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake10.size()));
                JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
                if (((List) objectRef2.element).size() <= i5) {
                    z4 = z2;
                } else {
                    z4 = z2;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default10, 50000));
                jsonObject = (JsonObject) objectRef3.element;
                if (jsonObject != null) {
                    jsonObjectBuilder.put("snapshotId", jsonElement);
                    Unit unit12 = Unit.INSTANCE;
                }
                return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            str10 = str2;
            str8 = str4;
            str7 = str;
        }
        z2 = true;
        List listTake11 = CollectionsKt.take((Iterable) objectRef2.element, i5);
        String strJoinToString$default11 = CollectionsKt.joinToString$default(listTake11, StringUtils.LF, null, null, 0, null, null, 62, null);
        jsonObjectBuilder = new JsonObjectBuilder();
        if (intRef.element > 0) {
            z3 = z2;
        } else {
            z3 = false;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, str7, Boxing.boxBoolean(z3));
        if (intRef.element == 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, str8, (String) objectRef.element);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, str10, (String) objectRef4.element);
        JsonElementBuildersKt.put(jsonObjectBuilder, "pagesInspected", Boxing.boxInt(intRef.element));
        JsonElementBuildersKt.put(jsonObjectBuilder, "scrolls", Boxing.boxInt(intRef2.element));
        JsonElementBuildersKt.put(jsonObjectBuilder, "items", Boxing.boxInt(listTake11.size()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "stoppedBecause", (String) objectRef.element);
        if (((List) objectRef2.element).size() <= i5) {
            z4 = z2;
        } else {
            z4 = z2;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(z4));
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(strJoinToString$default11, 50000));
        jsonObject = (JsonObject) objectRef3.element;
        if (jsonObject != null) {
            jsonObjectBuilder.put("snapshotId", jsonElement);
            Unit unit13 = Unit.INSTANCE;
        }
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: compiled from: PhoneAutomationTools.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J6\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"com/wangzan101/mika/core/cap/phone/PhoneCollect$pageLines$Line", "", "text", "", "top", "", "bottom", "left", "<init>", "(Ljava/lang/String;III)V", "getText", "()Ljava/lang/String;", "getTop", "()I", "getBottom", "getLeft", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;III)Lcom/wangzan101/mika/core/cap/phone/PhoneCollect$pageLines$Line;", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Line {
        private final int bottom;
        private final int left;
        private final String text;
        private final int top;

        public static /* synthetic */ Line copy$default(Line line, String str, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = line.text;
            }
            if ((i4 & 2) != 0) {
                i = line.top;
            }
            if ((i4 & 4) != 0) {
                i2 = line.bottom;
            }
            if ((i4 & 8) != 0) {
                i3 = line.left;
            }
            return line.copy(str, i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        public final Line copy(String text, int top, int bottom, int left) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Line(text, top, bottom, left);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Line)) {
                return false;
            }
            Line line = (Line) other;
            return Intrinsics.areEqual(this.text, line.text) && this.top == line.top && this.bottom == line.bottom && this.left == line.left;
        }

        public int hashCode() {
            return (((((this.text.hashCode() * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.bottom)) * 31) + Integer.hashCode(this.left);
        }

        public String toString() {
            return "Line(text=" + this.text + ", top=" + this.top + ", bottom=" + this.bottom + ", left=" + this.left + ")";
        }

        public Line(String text, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.top = i;
            this.bottom = i2;
            this.left = i3;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getLeft() {
            return this.left;
        }

        public final String getText() {
            return this.text;
        }

        public final int getTop() {
            return this.top;
        }
    }

    private final List<String> pageLines(JsonObject content, int fromY, int toY) {
        ArrayList arrayList = new ArrayList();
        Object obj = content.get("tree");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "nodes") : null;
                JsonArray jsonArray2 = jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null;
                if (jsonArray2 != null) {
                    for (JsonElement jsonElement3 : jsonArray2) {
                        JsonObject jsonObject2 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
                        if (jsonObject2 != null) {
                            pageLines$visit(fromY, toY, arrayList, jsonObject2);
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            Object obj2 = content.get("elements");
            JsonArray jsonArray3 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArray3 != null) {
                for (JsonElement jsonElement4 : jsonArray3) {
                    JsonObject jsonObject3 = jsonElement4 instanceof JsonObject ? (JsonObject) jsonElement4 : null;
                    if (jsonObject3 != null && !Intrinsics.areEqual(jsonObject3.get((Object) "secret"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                        Object obj3 = jsonObject3.get((Object) "name");
                        JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        pageLines$add(fromY, toY, arrayList, jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, INSTANCE.boundsFromCenter(jsonObject3));
                    }
                }
            }
        }
        Object obj4 = content.get("visibleText");
        JsonArray jsonArray4 = obj4 instanceof JsonArray ? (JsonArray) obj4 : null;
        if (jsonArray4 != null) {
            for (JsonElement jsonElement5 : jsonArray4) {
                JsonObject jsonObject4 = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
                if (jsonObject4 != null) {
                    Object obj5 = jsonObject4.get((Object) "text");
                    JsonPrimitive jsonPrimitive2 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                    String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                    Object obj6 = jsonObject4.get((Object) "bounds");
                    pageLines$add(fromY, toY, arrayList, contentOrNull, obj6 instanceof JsonArray ? (JsonArray) obj6 : null);
                }
            }
        }
        int i = 0;
        List listSortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new PropertyReference1Impl() { // from class: com.wangzan101.mika.core.cap.phone.PhoneCollect$pageLines$sorted$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj7) {
                return Integer.valueOf(((PhoneCollect.Line) obj7).getTop());
            }
        }, new PropertyReference1Impl() { // from class: com.wangzan101.mika.core.cap.phone.PhoneCollect$pageLines$sorted$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj7) {
                return Integer.valueOf(((PhoneCollect.Line) obj7).getLeft());
            }
        }));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj7 : listSortedWith) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Line line = (Line) obj7;
            Line line2 = (Line) CollectionsKt.getOrNull(listSortedWith, i - 1);
            if (line2 == null || !Intrinsics.areEqual(line2.getText(), line.getText()) || Math.min(line2.getBottom(), line.getBottom()) <= Math.max(line2.getTop(), line.getTop())) {
                arrayList2.add(obj7);
            }
            i = i2;
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((Line) it.next()).getText());
        }
        return arrayList4;
    }

    private static final void pageLines$add(int i, int i2, List<Line> list, String str, JsonArray jsonArray) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        String string;
        String strReplace = (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) ? null : new Regex("\\s+").replace(string, StringUtils.SPACE);
        if (strReplace == null) {
            strReplace = "";
        }
        if (strReplace.length() == 0) {
            return;
        }
        JsonElement jsonElement = jsonArray != null ? (JsonElement) CollectionsKt.getOrNull(jsonArray, 1) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        int iIntValue = 0;
        int iIntValue2 = (jsonPrimitive == null || (intOrNull3 = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) ? 0 : intOrNull3.intValue();
        JsonElement jsonElement2 = jsonArray != null ? (JsonElement) CollectionsKt.getOrNull(jsonArray, 3) : null;
        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        int iIntValue3 = (jsonPrimitive2 == null || (intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) ? 999 : intOrNull2.intValue();
        JsonElement jsonElement3 = jsonArray != null ? (JsonElement) CollectionsKt.getOrNull(jsonArray, 0) : null;
        JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        if (jsonPrimitive3 != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive3)) != null) {
            iIntValue = intOrNull.intValue();
        }
        if (iIntValue3 < i || iIntValue2 > i2) {
            return;
        }
        list.add(new Line(strReplace, iIntValue2, iIntValue3, iIntValue));
    }

    private static final void pageLines$visit(int i, int i2, List<Line> list, JsonObject jsonObject) {
        Object obj = jsonObject.get("bounds");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (!Intrinsics.areEqual(jsonObject.get("secret"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            Iterator it = CollectionsKt.listOf((Object[]) new String[]{"text", "description"}).iterator();
            while (it.hasNext()) {
                Object obj2 = jsonObject.get(it.next());
                JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                pageLines$add(i, i2, list, jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, jsonArray);
            }
        }
        Object obj3 = jsonObject.get("children");
        JsonArray jsonArray2 = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        if (jsonArray2 != null) {
            for (JsonElement jsonElement : jsonArray2) {
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject2 != null) {
                    pageLines$visit(i, i2, list, jsonObject2);
                }
            }
        }
    }

    private final JsonArray boundsFromCenter(JsonObject obj) {
        Object obj2 = obj.get("center");
        JsonObject jsonObject = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
        Object obj3 = obj.get("size");
        JsonArray jsonArray = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "x") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        Integer intOrNull = jsonPrimitive != null ? JsonElementKt.getIntOrNull(jsonPrimitive) : null;
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "y") : null;
        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        Integer intOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getIntOrNull(jsonPrimitive2) : null;
        JsonElement jsonElement3 = jsonArray != null ? (JsonElement) CollectionsKt.getOrNull(jsonArray, 0) : null;
        JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        Integer intOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getIntOrNull(jsonPrimitive3) : null;
        JsonElement jsonElement4 = jsonArray != null ? (JsonElement) CollectionsKt.getOrNull(jsonArray, 1) : null;
        JsonPrimitive jsonPrimitive4 = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
        Integer intOrNull4 = jsonPrimitive4 != null ? JsonElementKt.getIntOrNull(jsonPrimitive4) : null;
        if (intOrNull == null || intOrNull2 == null || intOrNull3 == null || intOrNull4 == null) {
            return null;
        }
        return new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive(Integer.valueOf(intOrNull.intValue() - (intOrNull3.intValue() / 2))), JsonElementKt.JsonPrimitive(Integer.valueOf(intOrNull2.intValue() - (intOrNull4.intValue() / 2))), JsonElementKt.JsonPrimitive(Integer.valueOf(intOrNull.intValue() + (intOrNull3.intValue() / 2))), JsonElementKt.JsonPrimitive(Integer.valueOf(intOrNull2.intValue() + (intOrNull4.intValue() / 2)))}));
    }

    private final ToolExecution failure(String error) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
