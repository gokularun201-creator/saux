package com.wangzan101.mika.core.cap.root;

import com.wangzan101.mika.core.action.ActionRisk;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.Trust;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.OutputClip;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.plugin.PluginManifest;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RootGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u001e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020 H\u0096@¢\u0006\u0002\u0010)J\u0018\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0005H\u0002J\u0018\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0002J\"\u00101\u001a\u0004\u0018\u00010\u00052\u0006\u00102\u001a\u00020$2\u0006\u0010+\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/cap/root/RootRunCommand;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", PluginManifest.KIND_CAPABILITY, "", "getCapability", "()Ljava/lang/String;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "getLabel", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "wideTarget", "getWideTarget", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "approvalRisk", "Lcom/wangzan101/mika/core/action/Risk;", "args", "Lkotlinx/serialization/json/JsonObject;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "done", "r", "Lcom/wangzan101/mika/core/cap/root/RootRun$Done;", "command", "fail", "error", "message", "logTarget", "o", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootRunCommand implements AgentTool {
    private static final ToolDef def;
    public static final RootRunCommand INSTANCE = new RootRunCommand();
    private static final Verb verb = Verb.RootCommand;
    private static final String label = "root 命令";
    private static final Risk risk = Risk.Write;
    private static final boolean offScreen = true;
    private static final boolean logged = true;
    private static final boolean wideTarget = true;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.root.RootRunCommand$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: RootGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.root.RootRunCommand", f = "RootGroup.kt", i = {0}, l = {69}, m = "execute", n = {"command"}, s = {"L$0"})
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
            return RootRunCommand.this.execute(null, null, this);
        }
    }

    private RootRunCommand() {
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

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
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
        return "root";
    }

    static {
        String olVar = Prompts.INSTANCE.tool("root_run_command", new Pair[0]);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "The Android shell command to run as root, 1-4000 characters.");
        JsonElementBuildersKt.put(jsonObjectBuilder, "minLength", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxLength", (Number) 4000);
        Unit unit = Unit.INSTANCE;
        def = new ToolDef("root_run_command", olVar, MapsKt.mapOf(TuplesKt.to("command", jsonObjectBuilder.build()), TuplesKt.to("timeoutSec", ToolDefKt.m7936int("Time limit in seconds, 1-300 (default 30). The command is stopped when it runs out.", 1, 300))), CollectionsKt.listOf("command"));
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
    public boolean getOffScreen() {
        return offScreen;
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

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return RootCapabilityKt.getRootPort(ctx) != null;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject args) {
        String contentOrNull;
        Intrinsics.checkNotNullParameter(args, "args");
        Object obj = args.get("command");
        String string = null;
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            string = StringsKt.trim((CharSequence) contentOrNull).toString();
        }
        if (string == null) {
            string = "";
        }
        return (string.length() <= 0 || RootCommandClass.INSTANCE.classify(string) != RootCommandClass.Kind.ReadOnly) ? new com.wangzan101.mika.core.action.Risk(ActionRisk.Irreversible, false, null, 6, null) : new com.wangzan101.mika.core.action.Risk(ActionRisk.Read, false, null, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strStr$default = Args.str$default(args, "command", 0, 4000, 2, null);
            Intrinsics.checkNotNull(strStr$default);
            Integer numM7932int = args.m7932int("timeoutSec", 1, 300);
            int iIntValue = numM7932int != null ? numM7932int.intValue() : 30;
            RootPort rootPort = RootCapabilityKt.getRootPort(toolContext);
            Intrinsics.checkNotNull(rootPort);
            anonymousClass1.L$0 = strStr$default;
            anonymousClass1.label = 1;
            Object objRun = rootPort.run(strStr$default, ((long) iIntValue) * 1000, anonymousClass1);
            if (objRun == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objRun;
            str = strStr$default;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        RootRun rootRun = (RootRun) obj;
        if (rootRun instanceof RootRun.Done) {
            return done((RootRun.Done) rootRun, str);
        }
        if (Intrinsics.areEqual(rootRun, RootRun.Denied.INSTANCE)) {
            return fail("root_denied", Feedback.INSTANCE.get("root.denied"));
        }
        if (Intrinsics.areEqual(rootRun, RootRun.NoAnswer.INSTANCE)) {
            return fail("root_no_answer", Feedback.INSTANCE.get("root.no_answer"));
        }
        if (Intrinsics.areEqual(rootRun, RootRun.Unavailable.INSTANCE)) {
            return fail("root_unavailable", Feedback.INSTANCE.get("root.unavailable"));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ToolExecution done(RootRun.Done r, String command) {
        Pair pairClip$default = OutputClip.clip$default(OutputClip.INSTANCE, r.getStdout(), 0, 0, 6, null);
        String str = (String) pairClip$default.component1();
        boolean zBooleanValue = ((Boolean) pairClip$default.component2()).booleanValue();
        Pair<String, Boolean> pairClip = OutputClip.INSTANCE.clip(r.getStderr(), 1000, 3000);
        String strComponent1 = pairClip.component1();
        boolean zBooleanValue2 = pairClip.component2().booleanValue();
        String[] strArr = new String[2];
        String str2 = Feedback.INSTANCE.get("root.timed_out");
        if (!r.getTimedOut()) {
            str2 = null;
        }
        boolean z = false;
        strArr[0] = str2;
        strArr[1] = (zBooleanValue || zBooleanValue2 || r.getDroppedBytes() > 0) ? Feedback.INSTANCE.get("root.truncated") : null;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (r.getExitCode() == 0 && !r.getTimedOut()) {
            z = true;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boolean.valueOf(z));
        JsonElementBuildersKt.put(jsonObjectBuilder, "exitCode", Integer.valueOf(r.getExitCode()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "timedOut", Boolean.valueOf(r.getTimedOut()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "durationMs", Long.valueOf(r.getDurationMs()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "stdout", Untrusted.INSTANCE.wrap(str));
        JsonElementBuildersKt.put(jsonObjectBuilder, "stderr", Untrusted.INSTANCE.wrap(strComponent1));
        if (r.getDroppedBytes() > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "droppedBytes", Long.valueOf(r.getDroppedBytes()));
        }
        if (!listListOfNotNull.isEmpty()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "hint", CollectionsKt.joinToString$default(listListOfNotNull, StringUtils.SPACE, null, null, 0, null, null, 62, null));
        }
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, CollectionsKt.listOf(new Observation(ObsKind.Output, "退出码 " + r.getExitCode() + ":\n" + str, "root", Place.INSTANCE.command("root_run_command「" + StringsKt.take(command, 200) + "」"), null, null, Trust.Untrusted, command, null, 0, 0L, 0, 3888, null)), null, 0L, null, null, 15870, null);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return EvidenceLogKt.argStr(o, "command");
    }

    private final ToolExecution fail(String error, String message) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", message);
        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", (Boolean) false);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
