package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenEvent;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.codec.language.bm.Languages;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneEventTool;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "label", "", "getLabel", "()Ljava/lang/String;", "yieldsToSteer", "", "getYieldsToSteer", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneEventTool implements PhoneTool {
    public static final PhoneEventTool INSTANCE = new PhoneEventTool();
    private static final Verb verb = Verb.PhoneEvent;
    private static final Risk risk = Risk.Read;
    private static final String label = "等待界面事件";
    private static final boolean yieldsToSteer = true;
    private static final ToolDef def = new ToolDef("phone_event", Prompts.INSTANCE.tool("phone_event", new Pair[0]), MapsKt.mapOf(TuplesKt.to("kind", ToolDefKt.str("window, content, notification, or any.", CollectionsKt.listOf((Object[]) new String[]{"window", "content", "notification", Languages.ANY}))), TuplesKt.to("mode", ToolDefKt.str("once returns the next event; watch collects events during the timeout.", CollectionsKt.listOf((Object[]) new String[]{"once", "watch"}))), TuplesKt.to("packageName", ToolDefKt.str$default("Optional package name filter.", null, 2, null)), TuplesKt.to("timeoutMs", ToolDefKt.m7936int("Maximum wait in milliseconds, 1-30000 (default 10000).", 1, 30000)), TuplesKt.to("maxEvents", ToolDefKt.m7936int("Maximum events in watch mode, 1-100 (default 30).", 1, 100))), CollectionsKt.listOf("kind"));

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneEventTool$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneEventTool", f = "PhoneAdvancedTools.kt", i = {}, l = {TarConstants.PREFIXLEN_XSTAR, 141}, m = "execute", n = {}, s = {})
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
            return PhoneEventTool.this.execute(null, null, this);
        }
    }

    private PhoneEventTool() {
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

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return yieldsToSteer;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0115  */
    /* JADX WARN: Code duplicated, block: B:34:0x0136  */
    /* JADX WARN: Code duplicated, block: B:38:0x015c  */
    /* JADX WARN: Code duplicated, block: B:46:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        boolean z;
        String str;
        String str2;
        Object objNextEvent;
        List list;
        JsonObjectBuilder jsonObjectBuilder;
        ArrayList arrayList;
        String text;
        ScreenEvent screenEvent;
        JsonObjectBuilder jsonObjectBuilder2;
        boolean z2;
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
        Object objWatchEvents = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWatchEvents);
                objNextEvent = objWatchEvents;
                z = true;
                str2 = "ok";
                screenEvent = (ScreenEvent) objNextEvent;
                jsonObjectBuilder2 = new JsonObjectBuilder();
                if (screenEvent != null) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder2, str2, Boxing.boxBoolean(z2));
                if (screenEvent == null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "error", "timeout");
                } else {
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "type", screenEvent.getType());
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "packageName", screenEvent.getPackageName());
                    Untrusted untrusted = Untrusted.INSTANCE;
                    String text2 = screenEvent.getText();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "text", untrusted.wrapWithin(text2 != null ? text2 : "", 2000));
                }
                return new ToolExecution(jsonObjectBuilder2.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            ResultKt.throwOnFailure(objWatchEvents);
            z = true;
            str = "ok";
            list = (List) objWatchEvents;
            jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, str, Boxing.boxBoolean(list.isEmpty() ^ z));
            JsonElementBuildersKt.put(jsonObjectBuilder, "count", Boxing.boxInt(list.size()));
            List<ScreenEvent> list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (ScreenEvent screenEvent2 : list2) {
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "type", screenEvent2.getType());
                JsonElementBuildersKt.put(jsonObjectBuilder3, "packageName", screenEvent2.getPackageName());
                Untrusted untrusted2 = Untrusted.INSTANCE;
                text = screenEvent2.getText();
                if (text == null) {
                    text = "";
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, "text", untrusted2.wrapWithin(text, 2000));
                arrayList.add(jsonObjectBuilder3.build());
            }
            jsonObjectBuilder.put("events", new JsonArray(arrayList));
            if (list.isEmpty()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", "timeout");
            }
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        ResultKt.throwOnFailure(objWatchEvents);
        z = true;
        str = "ok";
        String strStr$default = Args.str$default(args, "kind", 0, 0, 6, null);
        Intrinsics.checkNotNull(strStr$default);
        String strStr$default2 = Args.str$default(args, "packageName", 0, 200, 2, null);
        Integer numM7932int = args.m7932int("timeoutMs", 1, 30000);
        long jIntValue = numM7932int != null ? numM7932int.intValue() : 10000;
        if (Intrinsics.areEqual(Args.str$default(args, "mode", 0, 0, 6, null), "watch")) {
            ScreenPort screen = ScreenContextKt.getScreen(toolContext);
            Integer numM7932int2 = args.m7932int("maxEvents", 1, 100);
            int iIntValue = numM7932int2 != null ? numM7932int2.intValue() : 30;
            anonymousClass2.label = 1;
            objWatchEvents = screen.watchEvents(strStr$default, strStr$default2, jIntValue, iIntValue, anonymousClass2);
            if (objWatchEvents == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = (List) objWatchEvents;
            jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, str, Boxing.boxBoolean(list.isEmpty() ^ z));
            JsonElementBuildersKt.put(jsonObjectBuilder, "count", Boxing.boxInt(list.size()));
            List<ScreenEvent> list3 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            while (r3.hasNext()) {
                JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder4, "type", screenEvent2.getType());
                JsonElementBuildersKt.put(jsonObjectBuilder4, "packageName", screenEvent2.getPackageName());
                Untrusted untrusted3 = Untrusted.INSTANCE;
                text = screenEvent2.getText();
                if (text == null) {
                    text = "";
                }
                JsonElementBuildersKt.put(jsonObjectBuilder4, "text", untrusted3.wrapWithin(text, 2000));
                arrayList.add(jsonObjectBuilder4.build());
            }
            jsonObjectBuilder.put("events", new JsonArray(arrayList));
            if (list.isEmpty()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", "timeout");
            }
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        ScreenPort screen2 = ScreenContextKt.getScreen(toolContext);
        anonymousClass2.label = 2;
        str2 = str;
        objNextEvent = screen2.nextEvent(strStr$default, strStr$default2, jIntValue, anonymousClass2);
        if (objNextEvent == coroutine_suspended) {
            return coroutine_suspended;
        }
        screenEvent = (ScreenEvent) objNextEvent;
        jsonObjectBuilder2 = new JsonObjectBuilder();
        if (screenEvent != null) {
            z2 = z;
        } else {
            z2 = false;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder2, str2, Boxing.boxBoolean(z2));
        if (screenEvent == null) {
            JsonElementBuildersKt.put(jsonObjectBuilder2, "error", "timeout");
        } else {
            JsonElementBuildersKt.put(jsonObjectBuilder2, "type", screenEvent.getType());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "packageName", screenEvent.getPackageName());
            Untrusted untrusted4 = Untrusted.INSTANCE;
            String text3 = screenEvent.getText();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "text", untrusted4.wrapWithin(text3 != null ? text3 : "", 2000));
        }
        return new ToolExecution(jsonObjectBuilder2.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
