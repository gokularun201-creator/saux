package com.wangzan101.mika.core.calls;

import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.action.ActionRisk;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.safety.gate.IrrevAction;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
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
import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: PhoneCallsCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u001e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010(J&\u0010)\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010+0*2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\fR\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/calls/CallAgentTool;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "action", "", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/tool/Verb;)V", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", PluginManifest.KIND_CAPABILITY, "getCapability", "()Ljava/lang/String;", "offScreen", "", "getOffScreen", "()Z", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "logged", "getLogged", "label", "getLabel", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "approvalRisk", "Lcom/wangzan101/mika/core/action/Risk;", "args", "Lkotlinx/serialization/json/JsonObject;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dialArgs", "Lkotlin/Triple;", "Lcom/wangzan101/mika/core/calls/PhoneCallTask;", "callId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CallAgentTool implements AgentTool {
    private final String action;
    private final String capability;
    private final ToolDef def;
    private final String label;
    private final boolean logged;
    private final boolean offScreen;
    private final Risk risk;
    private final Verb verb;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.calls.CallAgentTool$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneCallsCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.calls.CallAgentTool", f = "PhoneCallsCapability.kt", i = {}, l = {84, DesktopProfile.WINDOW_CHROME_PX, 86, 87, 88}, m = "execute", n = {}, s = {})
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
            return CallAgentTool.this.execute(null, null, this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:58:0x0133  */
    public CallAgentTool(String action, Verb verb) {
        String str;
        Map mapMapOf;
        List listListOf;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(verb, "verb");
        this.action = action;
        this.verb = verb;
        this.capability = "calls";
        this.offScreen = true;
        this.risk = Intrinsics.areEqual(action, "state") ? Risk.Read : Risk.Write;
        this.logged = !Intrinsics.areEqual(action, "state");
        switch (action) {
            case "answer":
                str = "AI 接听";
                break;
            case "hangup":
                str = "挂断电话";
                break;
            case "dial":
                str = "拨打电话";
                break;
            case "state":
                str = "通话状态";
                break;
            default:
                str = "人工接管";
                break;
        }
        this.label = str;
        String str2 = "phone_call_" + action;
        String olVar = Prompts.INSTANCE.tool("phone_call_" + action, new Pair[0]);
        int iHashCode = action.hashCode();
        if (iHashCode != -1412808770) {
            if (iHashCode != -1224574323) {
                if (iHashCode == 3083120 && action.equals("dial")) {
                    mapMapOf = MapsKt.mapOf(TuplesKt.to("number", ToolDefKt.str$default("Explicitly requested telephone number. No emergency, USSD or MMI codes.", null, 2, null)), TuplesKt.to("simId", ToolDefKt.str$default("SIM id returned by phone_call_state; choose explicitly when there is no unambiguous default.", null, 2, null)), TuplesKt.to("task", PhoneCallTaskKt.getPhoneCallTaskSchema()));
                }
            } else if (action.equals(ConversationCall.END_HANGUP)) {
                mapMapOf = MapsKt.mapOf(TuplesKt.to(PhoneCallPortKt.CALL_ID_FIELD, ToolDefKt.str$default("Exact call_id returned by phone_call_state for this call.", null, 2, null)));
            }
            mapMapOf = MapsKt.emptyMap();
        } else if (action.equals(TaskService.EXTRA_ANSWER)) {
            mapMapOf = MapsKt.mapOf(TuplesKt.to(PhoneCallPortKt.CALL_ID_FIELD, ToolDefKt.str$default("Exact call_id returned by phone_call_state for this call.", null, 2, null)));
        } else {
            mapMapOf = MapsKt.emptyMap();
        }
        int iHashCode2 = action.hashCode();
        if (iHashCode2 != -1412808770) {
            if (iHashCode2 != -1224574323) {
                if (iHashCode2 == 3083120 && action.equals("dial")) {
                    listListOf = CollectionsKt.listOf("number");
                }
            } else if (action.equals(ConversationCall.END_HANGUP)) {
                listListOf = CollectionsKt.listOf(PhoneCallPortKt.CALL_ID_FIELD);
            }
            listListOf = CollectionsKt.emptyList();
        } else if (action.equals(TaskService.EXTRA_ANSWER)) {
            listListOf = CollectionsKt.listOf(PhoneCallPortKt.CALL_ID_FIELD);
        } else {
            listListOf = CollectionsKt.emptyList();
        }
        this.def = new ToolDef(str2, olVar, mapMapOf, listListOf);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return AgentTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return AgentTool.DefaultImpls.getApprovalRisk(this);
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

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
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
    public boolean getOffScreen() {
        return this.offScreen;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return this.risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return this.logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return this.label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return this.def;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.get(PhoneCallsCapability.INSTANCE.getKEY()) != null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010d A[Catch: ArgError -> 0x0130, TRY_LEAVE, TryCatch #0 {ArgError -> 0x0130, blocks: (B:3:0x0008, B:10:0x0028, B:13:0x0032, B:15:0x0060, B:17:0x0079, B:18:0x0086, B:19:0x0091, B:21:0x0097, B:23:0x009f, B:24:0x00a2, B:25:0x00b9, B:27:0x00c5, B:28:0x00d2, B:31:0x00de, B:32:0x00fb, B:38:0x010d, B:35:0x0104), top: B:46:0x0008 }] */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject args) {
        ConfirmationRequest confirmationRequest;
        Intrinsics.checkNotNullParameter(args, "args");
        ConfirmationRequest confirmationRequest2 = null;
        try {
            Args args2 = new Args(getDef(), args);
            String str = this.action;
            int iHashCode = str.hashCode();
            if (iHashCode != -1412808770) {
                if (iHashCode != -1224574323) {
                    if (iHashCode == 3083120 && str.equals("dial")) {
                        Triple<String, String, PhoneCallTask> tripleDialArgs = dialArgs(args2);
                        String strComponent1 = tripleDialArgs.component1();
                        String strComponent2 = tripleDialArgs.component2();
                        PhoneCallTask phoneCallTaskComponent3 = tripleDialArgs.component3();
                        StringBuilder sb = new StringBuilder();
                        sb.append(getLabel()).append(' ').append(strComponent1);
                        if (phoneCallTaskComponent3 != null) {
                            sb.append("\n本次目标：").append(phoneCallTaskComponent3.getGoal());
                            if (phoneCallTaskComponent3.getConstraints().length() > 0) {
                                sb.append("\n本次边界：").append(phoneCallTaskComponent3.getConstraints());
                            }
                            int i = 0;
                            for (Object obj : phoneCallTaskComponent3.getQuestions()) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                sb.append("\n必问 ").append(i2).append("：").append((String) obj);
                                i = i2;
                            }
                            if (phoneCallTaskComponent3.getContext().length() > 0) {
                                sb.append("\n本次背景：").append(phoneCallTaskComponent3.getContext());
                            }
                        }
                        String string = sb.toString();
                        IrrevAction irrevAction = IrrevAction.other;
                        if (strComponent2 == null) {
                            strComponent2 = "（仅一张可用时自动选择）";
                        }
                        confirmationRequest = new ConfirmationRequest(irrevAction, "SIM " + strComponent2, string, null, getCapability());
                        confirmationRequest2 = confirmationRequest;
                    }
                } else if (str.equals(ConversationCall.END_HANGUP)) {
                    confirmationRequest = new ConfirmationRequest(IrrevAction.other, "通话 " + callId(args2), getLabel(), null, getCapability());
                    confirmationRequest2 = confirmationRequest;
                }
            } else if (str.equals(TaskService.EXTRA_ANSWER)) {
                confirmationRequest = new ConfirmationRequest(IrrevAction.other, "通话 " + callId(args2), getLabel(), null, getCapability());
                confirmationRequest2 = confirmationRequest;
            }
        } catch (ArgError unused) {
        }
        ConfirmationRequest confirmationRequest3 = confirmationRequest2;
        return confirmationRequest3 == null ? new com.wangzan101.mika.core.action.Risk(ActionRisk.Read, false, null, 6, null) : new com.wangzan101.mika.core.action.Risk(ActionRisk.Irreversible, false, confirmationRequest3, 2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        JsonObject jsonObject;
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
        Object objTakeover = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objTakeover);
            Object obj = toolContext.get(PhoneCallsCapability.INSTANCE.getKEY());
            Intrinsics.checkNotNull(obj);
            PhoneCallsCapability phoneCallsCapability = (PhoneCallsCapability) obj;
            PhoneCallPort port = phoneCallsCapability.getPort();
            String str = this.action;
            switch (str) {
                case "answer":
                    String strCallId = callId(args);
                    anonymousClass2.label = 3;
                    objTakeover = port.answer(strCallId, anonymousClass2);
                    if (objTakeover == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jsonObject = (JsonObject) objTakeover;
                    break;
                case "hangup":
                    String strCallId2 = callId(args);
                    anonymousClass2.label = 4;
                    objTakeover = port.hangup(strCallId2, anonymousClass2);
                    if (objTakeover == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jsonObject = (JsonObject) objTakeover;
                    break;
                case "dial":
                    Triple<String, String, PhoneCallTask> tripleDialArgs = dialArgs(args);
                    String strComponent1 = tripleDialArgs.component1();
                    String strComponent2 = tripleDialArgs.component2();
                    PhoneCallTask phoneCallTaskComponent3 = tripleDialArgs.component3();
                    String ownerConversationId = phoneCallsCapability.getOwnerConversationId();
                    anonymousClass2.label = 2;
                    objTakeover = port.dial(strComponent1, strComponent2, phoneCallTaskComponent3, ownerConversationId, anonymousClass2);
                    if (objTakeover == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jsonObject = (JsonObject) objTakeover;
                    break;
                case "state":
                    anonymousClass2.label = 1;
                    objTakeover = port.state(anonymousClass2);
                    if (objTakeover == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jsonObject = (JsonObject) objTakeover;
                    break;
                default:
                    if (str.equals(TaskService.EXTRA_ANSWER)) {
                        String strCallId3 = callId(args);
                        anonymousClass2.label = 3;
                        objTakeover = port.answer(strCallId3, anonymousClass2);
                        if (objTakeover == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        jsonObject = (JsonObject) objTakeover;
                        break;
                    }
                    anonymousClass2.label = 5;
                    objTakeover = port.takeover(anonymousClass2);
                    if (objTakeover == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jsonObject = (JsonObject) objTakeover;
                    break;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(objTakeover);
            jsonObject = (JsonObject) objTakeover;
        } else if (i == 2) {
            ResultKt.throwOnFailure(objTakeover);
            jsonObject = (JsonObject) objTakeover;
        } else if (i == 3) {
            ResultKt.throwOnFailure(objTakeover);
            jsonObject = (JsonObject) objTakeover;
        } else if (i == 4) {
            ResultKt.throwOnFailure(objTakeover);
            jsonObject = (JsonObject) objTakeover;
        } else {
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objTakeover);
            jsonObject = (JsonObject) objTakeover;
        }
        return new ToolExecution(jsonObject, null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    private final Triple<String, String, PhoneCallTask> dialArgs(Args a) throws ArgError {
        String str = a.str("number", 3, 32);
        Intrinsics.checkNotNull(str);
        return new Triple<>(str, Args.str$default(a, "simId", 0, 200, 2, null), PhoneCallTaskKt.parsePhoneCallTask((JsonElement) a.getO().get("task")));
    }

    private final String callId(Args a) {
        String strStr$default = Args.str$default(a, PhoneCallPortKt.CALL_ID_FIELD, 0, 64, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        return strStr$default;
    }
}
