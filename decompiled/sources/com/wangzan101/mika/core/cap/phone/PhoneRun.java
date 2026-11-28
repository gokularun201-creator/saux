package com.wangzan101.mika.core.cap.phone;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.SteerSignalKt;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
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
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.task.TaskService;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: PhoneRun.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001AB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ6\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010)J6\u0010*\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020'H\u0082@¢\u0006\u0002\u0010-J0\u0010.\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020%H\u0082@¢\u0006\u0002\u00102J\u001e\u00103\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u00104J2\u00105\u001a\u00020'2\u0006\u0010$\u001a\u00020%2\u0006\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u00010\u00112\u0006\u00109\u001a\u00020\rH\u0002J\u0010\u0010:\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u0011H\u0002J\u0016\u0010;\u001a\u0004\u0018\u00010\u0011*\u00020'2\u0006\u0010<\u001a\u00020\u0011H\u0002J\u001b\u0010=\u001a\u0004\u0018\u00010%*\u00020'2\u0006\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010>J\u001b\u0010?\u001a\u0004\u0018\u00010\r*\u00020'2\u0006\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010@R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006B"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneRun;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "composite", "", "getComposite", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCommands", "select", "Lcom/wangzan101/mika/core/cap/phone/PhoneRun$Target;", "sub", "Lcom/wangzan101/mika/core/tool/SubActions;", "index", "", "command", "Lkotlinx/serialization/json/JsonObject;", "editable", "(Lcom/wangzan101/mika/core/tool/SubActions;Lcom/wangzan101/mika/core/tool/ToolContext;ILkotlinx/serialization/json/JsonObject;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "name", "args", "(Lcom/wangzan101/mika/core/tool/SubActions;Lcom/wangzan101/mika/core/tool/ToolContext;ILjava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitText", "text", "present", "timeoutMs", "(Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/lang/String;ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasText", "(Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "row", "op", "ok", "error", "executed", "failed", "string", "key", "integer", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "boolean", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Boolean;", "Target", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneRun implements PhoneTool {
    private static final ToolDef def;
    public static final PhoneRun INSTANCE = new PhoneRun();
    private static final Verb verb = Verb.PhoneRun;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;
    private static final String label = "连续操作手机";

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneRun$awaitText$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneRun", f = "PhoneRun.kt", i = {0, 0, 0, 0}, l = {197, 199}, m = "awaitText", n = {"ctx", "text", "present", "timeoutMs"}, s = {"L$0", "L$1", "Z$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRun.this.awaitText(null, null, false, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneRun$hasText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneRun", f = "PhoneRun.kt", i = {0}, l = {203}, m = "hasText", n = {"text"}, s = {"L$0"})
    static final class C12781 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12781(Continuation<? super C12781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRun.this.hasText(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneRun$runCommands$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneRun", f = "PhoneRun.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10}, l = {69, 77, 80, TaskService.REQUEST_CLOSE_KEPT, 106, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 111, 116, 127, TarConstants.PREFIXLEN_XSTAR, 146}, m = "runCommands", n = {"ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "command", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "command", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "op", "index", "ctx", RootControl.KEY_COMMANDS, "sub", "steps", "stop", "finalScreen", "op", "index", RootControl.KEY_COMMANDS, "steps", "stop", "finalScreen"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "I$1", "L$0", "L$1", "L$2", "L$3"})
    static final class C12791 extends ContinuationImpl {
        int I$0;
        int I$1;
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

        C12791(Continuation<? super C12791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRun.this.runCommands(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneRun$select$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneRun", f = "PhoneRun.kt", i = {0, 0}, l = {174}, m = "select", n = {"text", "editable"}, s = {"L$0", "Z$0"})
    static final class C12801 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12801(Continuation<? super C12801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoneRun.this.select(null, null, 0, null, false, this);
        }
    }

    private PhoneRun() {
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

    static {
        String olVar = Prompts.INSTANCE.tool("phone_run", new Pair[0]);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder, "minItems", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxItems", (Number) 30);
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "Ordered commands. Each target is found again on the current screen before acting.");
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "object");
        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder4, "type", "string");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"launch", "tap", "type", "clear", "scroll", "swipe", "key", "back", "wait", "assert", "observe"});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        jsonObjectBuilder4.put("enum", new JsonArray(arrayList));
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder3.put("op", jsonObjectBuilder4.build());
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"targetText", "resourceId", InterfacesKt.DESCRIBED_ROLE, "text", "packageName", "direction", "whenText", "key"})) {
            JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder5, "type", "string");
            Unit unit2 = Unit.INSTANCE;
            jsonObjectBuilder3.put(str, jsonObjectBuilder5.build());
        }
        for (String str2 : CollectionsKt.listOf((Object[]) new String[]{"x", "y", "amount", "timeoutMs", "startX", "startY", "endX", "endY", "durationMs"})) {
            JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder6, "type", "integer");
            Unit unit3 = Unit.INSTANCE;
            jsonObjectBuilder3.put(str2, jsonObjectBuilder6.build());
        }
        JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder7, "type", "boolean");
        Unit unit4 = Unit.INSTANCE;
        jsonObjectBuilder3.put("present", jsonObjectBuilder7.build());
        JsonObjectBuilder jsonObjectBuilder8 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder8, "type", "boolean");
        Unit unit5 = Unit.INSTANCE;
        jsonObjectBuilder3.put("pressEnter", jsonObjectBuilder8.build());
        JsonObjectBuilder jsonObjectBuilder9 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder9, "type", "boolean");
        Unit unit6 = Unit.INSTANCE;
        jsonObjectBuilder3.put("cold", jsonObjectBuilder9.build());
        Unit unit7 = Unit.INSTANCE;
        jsonObjectBuilder2.put("properties", jsonObjectBuilder3.build());
        jsonObjectBuilder2.put("required", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive("op"))));
        JsonElementBuildersKt.put(jsonObjectBuilder2, "additionalProperties", (Boolean) false);
        Unit unit8 = Unit.INSTANCE;
        jsonObjectBuilder.put("items", jsonObjectBuilder2.build());
        Unit unit9 = Unit.INSTANCE;
        def = new ToolDef("phone_run", olVar, MapsKt.mapOf(TuplesKt.to(RootControl.KEY_COMMANDS, jsonObjectBuilder.build())), CollectionsKt.listOf(RootControl.KEY_COMMANDS));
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneRun$execute$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneRun$execute$2", f = "PhoneRun.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    static final class C12772 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12772(Args args, ToolContext toolContext, Continuation<? super C12772> continuation) {
            super(1, continuation);
            this.$a = args;
            this.$ctx = toolContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C12772(this.$a, this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return ((C12772) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = PhoneRun.INSTANCE.runCommands(this.$a, this.$ctx, this);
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
        return ScreenContextKt.getSession(toolContext).textOnly(new C12772(args, toolContext, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:256:0x10eb -> B:257:0x10f4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 51381. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public final java.lang.Object runCommands(com.wangzan101.mika.core.tool.Args r69, com.wangzan101.mika.core.tool.ToolContext r70, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.tool.ToolExecution> r71) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 5138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.phone.PhoneRun.runCommands(com.wangzan101.mika.core.tool.Args, com.wangzan101.mika.core.tool.ToolContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneRun$Target;", "", "ref", "", "snapshotId", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRef", "()Ljava/lang/String;", "getSnapshotId", "getError", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Target {
        private final String error;
        private final String ref;
        private final String snapshotId;

        public Target() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Target copy$default(Target target, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = target.ref;
            }
            if ((i & 2) != 0) {
                str2 = target.snapshotId;
            }
            if ((i & 4) != 0) {
                str3 = target.error;
            }
            return target.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRef() {
            return this.ref;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSnapshotId() {
            return this.snapshotId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getError() {
            return this.error;
        }

        public final Target copy(String ref, String snapshotId, String error) {
            return new Target(ref, snapshotId, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Target)) {
                return false;
            }
            Target target = (Target) other;
            return Intrinsics.areEqual(this.ref, target.ref) && Intrinsics.areEqual(this.snapshotId, target.snapshotId) && Intrinsics.areEqual(this.error, target.error);
        }

        public int hashCode() {
            String str = this.ref;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.snapshotId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.error;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Target(ref=" + this.ref + ", snapshotId=" + this.snapshotId + ", error=" + this.error + ")";
        }

        public Target(String str, String str2, String str3) {
            this.ref = str;
            this.snapshotId = str2;
            this.error = str3;
        }

        public /* synthetic */ Target(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public final String getError() {
            return this.error;
        }

        public final String getRef() {
            return this.ref;
        }

        public final String getSnapshotId() {
            return this.snapshotId;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object select(SubActions subActions, ToolContext toolContext, int i, JsonObject jsonObject, boolean z, Continuation<? super Target> continuation) {
        C12801 c12801;
        boolean z2;
        String str;
        String contentOrNull;
        ArrayList arrayListEmptyList;
        String contentOrNull2;
        if (continuation instanceof C12801) {
            c12801 = (C12801) continuation;
            if ((c12801.label & Integer.MIN_VALUE) != 0) {
                c12801.label -= Integer.MIN_VALUE;
            } else {
                c12801 = new C12801(continuation);
            }
        } else {
            c12801 = new C12801(continuation);
        }
        C12801 c12802 = c12801;
        Object objRun = c12802.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12802.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRun);
            String strString = string(jsonObject, "ref");
            String strString2 = string(jsonObject, "snapshotId");
            if (strString != null && strString2 != null) {
                return new Target(strString, strString2, null, 4, null);
            }
            String strString3 = string(jsonObject, "targetText");
            String strString4 = string(jsonObject, "resourceId");
            String strString5 = string(jsonObject, InterfacesKt.DESCRIBED_ROLE);
            if (strString3 == null && strString4 == null && strString5 == null) {
                if (z) {
                    return new Target(null, null, null, 7, null);
                }
                Integer numInteger = integer(jsonObject, "x");
                Integer numInteger2 = integer(jsonObject, "y");
                IntRange intRange = new IntRange(0, 999);
                if (numInteger != null && intRange.contains(numInteger.intValue())) {
                    IntRange intRange2 = new IntRange(0, 999);
                    if (numInteger2 != null && intRange2.contains(numInteger2.intValue())) {
                        return new Target(null, null, null, 7, null);
                    }
                }
                return new Target(null, null, "target_required", 3, null);
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            if (strString3 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", strString3);
            }
            if (strString4 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "resourceId", strString4);
            }
            if (strString5 != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, InterfacesKt.DESCRIBED_ROLE, strString5);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "limit", Boxing.boxInt(100));
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            c12802.L$0 = strString3;
            c12802.Z$0 = z;
            c12802.label = 1;
            objRun = run(subActions, toolContext, i, "phone_query", jsonObjectBuild, c12802);
            if (objRun == coroutine_suspended) {
                return coroutine_suspended;
            }
            z2 = z;
            str = strString3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = c12802.Z$0;
            str = (String) c12802.L$0;
            ResultKt.throwOnFailure(objRun);
        }
        ToolExecution toolExecution = (ToolExecution) objRun;
        if (!Intrinsics.areEqual(toolExecution.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
            return new Target(null, null, "query_failed", 3, null);
        }
        if (Intrinsics.areEqual(toolExecution.getContent().get((Object) "truncated"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
            return new Target(null, null, "ambiguous_target", 3, null);
        }
        Object obj = toolExecution.getContent().get((Object) "snapshotId");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return new Target(null, null, "no_snapshot", 3, null);
        }
        String str2 = z2 ? "editRef" : "actionRef";
        Object obj2 = toolExecution.getContent().get((Object) "matches");
        Iterable<JsonElement> iterableEmptyList = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : iterableEmptyList) {
            JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject2 != null) {
                arrayList.add(jsonObject2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            JsonObject jsonObject3 = (JsonObject) obj3;
            JsonElement jsonElement2 = (JsonElement) jsonObject3.get((Object) str2);
            if (jsonElement2 == null) {
                jsonElement2 = (JsonElement) jsonObject3.get((Object) "ref");
            }
            if ((jsonElement2 instanceof JsonPrimitive) && !Intrinsics.areEqual(jsonObject3.get((Object) PocketGuardManager.ENABLED), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (str != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : arrayList3) {
                Object obj5 = ((JsonObject) obj4).get((Object) "name");
                JsonPrimitive jsonPrimitive2 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                if (jsonPrimitive2 != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null && StringsKt.equals(contentOrNull2, str, true)) {
                    arrayList4.add(obj4);
                }
            }
            arrayListEmptyList = arrayList4;
        } else {
            arrayListEmptyList = null;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        if (arrayListEmptyList.isEmpty()) {
            arrayListEmptyList = null;
        }
        if (arrayListEmptyList != null) {
            arrayList3 = arrayListEmptyList;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj6 : arrayList3) {
            if (Intrinsics.areEqual(((JsonObject) obj6).get((Object) (z2 ? "editable" : "clickable")), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                arrayList5.add(obj6);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = arrayList6.isEmpty() ? null : arrayList6;
        if (arrayList7 != null) {
            arrayList3 = arrayList7;
        }
        if (arrayList3.size() != 1) {
            return new Target(null, null, arrayList3.isEmpty() ? "target_not_found" : "ambiguous_target", 3, null);
        }
        JsonElement jsonElement3 = (JsonElement) ((JsonObject) CollectionsKt.single(arrayList3)).get((Object) str2);
        if (jsonElement3 == null) {
            jsonElement3 = (JsonElement) ((JsonObject) CollectionsKt.single(arrayList3)).get((Object) "ref");
        }
        Intrinsics.checkNotNull(jsonElement3, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
        return new Target(((JsonPrimitive) jsonElement3).getContent(), contentOrNull, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object run(SubActions subActions, ToolContext toolContext, int i, String str, JsonObject jsonObject, Continuation<? super ToolExecution> continuation) {
        return subActions.run(new Part.ToolCall(toolContext.getCallId() + "." + (i + 1) + "." + str, str, jsonObject.toString(), (String) null, 8, (DefaultConstructorMarker) null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitText(ToolContext toolContext, String str, boolean z, int i, Continuation<? super Boolean> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        ToolContext toolContext2;
        String str2;
        boolean z2;
        Object obj;
        int i2;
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
        Object objWaitOrSteer = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i2 = anonymousClass1.I$0;
                boolean z3 = anonymousClass1.Z$0;
                str2 = (String) anonymousClass1.L$1;
                ToolContext toolContext3 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWaitOrSteer);
                z2 = z3;
                toolContext2 = toolContext3;
                obj = objWaitOrSteer;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWaitOrSteer);
            }
        }
        ResultKt.throwOnFailure(objWaitOrSteer);
        anonymousClass1.L$0 = toolContext;
        anonymousClass1.L$1 = str;
        anonymousClass1.Z$0 = z;
        anonymousClass1.I$0 = i;
        anonymousClass1.label = 1;
        Object objHasText = hasText(toolContext, str, anonymousClass1);
        if (objHasText == coroutine_suspended) {
            return coroutine_suspended;
        }
        toolContext2 = toolContext;
        str2 = str;
        z2 = z;
        obj = objHasText;
        i2 = i;
        if (((Boolean) obj).booleanValue() == z2) {
            return Boxing.boxBoolean(true);
        }
        if (i2 == 0) {
            return Boxing.boxBoolean(false);
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(toolContext2, z2, str2, i2, null);
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass2, anonymousClass1);
        return objWaitOrSteer == coroutine_suspended ? coroutine_suspended : objWaitOrSteer;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneRun$awaitText$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneRun.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneRun$awaitText$2", f = "PhoneRun.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ boolean $present;
        final /* synthetic */ String $text;
        final /* synthetic */ int $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ToolContext toolContext, boolean z, String str, int i, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$ctx = toolContext;
            this.$present = z;
            this.$text = str;
            this.$timeoutMs = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, this.$present, this.$text, this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenPort screen = ScreenContextKt.getScreen(this.$ctx);
                String str = this.$present ? "appear" : "disappear";
                this.label = 1;
                obj = screen.waitFor(str, this.$text, this.$timeoutMs, this);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object hasText(ToolContext toolContext, String str, Continuation<? super Boolean> continuation) throws Exception {
        C12781 c12781;
        if (continuation instanceof C12781) {
            c12781 = (C12781) continuation;
            if ((c12781.label & Integer.MIN_VALUE) != 0) {
                c12781.label -= Integer.MIN_VALUE;
            } else {
                c12781 = new C12781(continuation);
            }
        } else {
            c12781 = new C12781(continuation);
        }
        Object objPeek = c12781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12781.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPeek);
            ScreenSession session = ScreenContextKt.getSession(toolContext);
            c12781.L$0 = str;
            c12781.label = 1;
            objPeek = session.peek(c12781);
            if (objPeek == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c12781.L$0;
            ResultKt.throwOnFailure(objPeek);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objPeek;
        return screenSnapshot == null ? Boxing.boxBoolean(false) : Boxing.boxBoolean(!Intrinsics.areEqual(PhoneAutomationEngine.INSTANCE.find(screenSnapshot, new PhoneAutomationEngine.Query(str, null, null, 6, null), 1).get((Object) "total"), JsonElementKt.JsonPrimitive(Boxing.boxInt(0))));
    }

    private final String string(JsonObject jsonObject, String str) {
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

    private final Integer integer(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    /* JADX INFO: renamed from: boolean, reason: not valid java name */
    private final Boolean m7559boolean(JsonObject jsonObject, String str) {
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) str);
        if (Intrinsics.areEqual(jsonElement, JsonElementKt.JsonPrimitive((Boolean) true))) {
            return true;
        }
        return Intrinsics.areEqual(jsonElement, JsonElementKt.JsonPrimitive((Boolean) false)) ? false : null;
    }

    private final JsonObject row(int index, String op, boolean ok, String error, boolean executed) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "n", Integer.valueOf(index + 1));
        JsonElementBuildersKt.put(jsonObjectBuilder, "op", op);
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boolean.valueOf(ok));
        if (!executed) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "executed", (Boolean) false);
        }
        if (error != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        }
        return jsonObjectBuilder.build();
    }

    private final ToolExecution failed(String error) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
