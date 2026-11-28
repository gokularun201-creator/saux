package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.plugin.PluginManifest;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: AgentTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00103\u001a\u000204H\u0016J\u0012\u0010;\u001a\u0004\u0018\u00010\u00072\u0006\u0010<\u001a\u00020\u001aH\u0016J\u0010\u0010=\u001a\u00020\u000b2\u0006\u00103\u001a\u000204H\u0016J\u0010\u0010>\u001a\u00020\u000b2\u0006\u00103\u001a\u000204H\u0016J\u001e\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u00103\u001a\u000204H¦@¢\u0006\u0002\u0010CJ\"\u0010L\u001a\u0004\u0018\u00010\u00072\u0006\u0010<\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020@2\u0006\u00103\u001a\u000204H\u0016J\u001a\u0010N\u001a\u0004\u0018\u00010\u00072\u0006\u0010<\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020@H\u0016J&\u0010O\u001a\b\u0012\u0004\u0012\u00020Q0P2\u0006\u0010<\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020@2\u0006\u0010R\u001a\u00020SH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0012\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\rR\u0016\u0010)\u001a\u0004\u0018\u00010*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\rR\u0014\u0010/\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\rR\u0014\u00101\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\tR\u0014\u00105\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\tR\u0014\u00107\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\tR\u0014\u00109\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\tR\u0014\u0010D\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\rR\u0014\u0010F\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\rR\u0014\u0010H\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010\rR\u0014\u0010J\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\r¨\u0006T"}, d2 = {"Lcom/wangzan101/mika/core/tool/AgentTool;", "Lcom/wangzan101/mika/core/tool/ToolInfo;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", PluginManifest.KIND_CAPABILITY, "", "getCapability", "()Ljava/lang/String;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "getLabel", "offScreen", "getOffScreen", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "readOnly", "args", "Lkotlinx/serialization/json/JsonObject;", "approvalRisk", "Lcom/wangzan101/mika/core/action/Risk;", "getApprovalRisk", "()Lcom/wangzan101/mika/core/action/Risk;", "concurrency", "Lcom/wangzan101/mika/core/tool/Concurrency;", "getConcurrency", "()Lcom/wangzan101/mika/core/tool/Concurrency;", "gateTarget", "Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "getGateTarget", "()Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "composite", "getComposite", "entry", "Lcom/wangzan101/mika/core/tool/Entry;", "getEntry", "()Lcom/wangzan101/mika/core/tool/Entry;", "withScreens", "getWithScreens", "yieldsToSteer", "getYieldsToSteer", "name", "getName", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "promptFile", "getPromptFile", "description", "getDescription", "params", "getParams", "aimAt", "o", "available", "offered", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showsScreenAfter", "getShowsScreenAfter", "reportsEffect", "getReportsEffect", "logged", "getLogged", "wideTarget", "getWideTarget", "logTarget", "r", "logTyped", "observations", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "log", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AgentTool extends ToolInfo {
    String aimAt(JsonObject o);

    com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject args);

    boolean available(ToolContext ctx);

    ToolDef def(ToolContext ctx);

    Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation);

    com.wangzan101.mika.core.action.Risk getApprovalRisk();

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    boolean getBatchable();

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    String getCapability();

    boolean getComposite();

    Concurrency getConcurrency();

    ToolDef getDef();

    String getDescription();

    Entry getEntry();

    GateTarget getGateTarget();

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    String getLabel();

    boolean getLogged();

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    String getName();

    boolean getOffScreen();

    String getParams();

    String getPromptFile();

    boolean getReportsEffect();

    Risk getRisk();

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    boolean getRoutable();

    boolean getShowsScreenAfter();

    boolean getWideTarget();

    boolean getWithScreens();

    boolean getYieldsToSteer();

    String logTarget(JsonObject o, ToolExecution r, ToolContext ctx);

    String logTyped(JsonObject o, ToolExecution r);

    List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log);

    boolean offered(ToolContext ctx);

    boolean readOnly(JsonObject args);

    /* JADX INFO: compiled from: AgentTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean available(AgentTool agentTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return true;
        }

        public static com.wangzan101.mika.core.action.Risk getApprovalRisk(AgentTool agentTool) {
            return null;
        }

        public static boolean getBatchable(AgentTool agentTool) {
            return false;
        }

        public static String getCapability(AgentTool agentTool) {
            return null;
        }

        public static boolean getComposite(AgentTool agentTool) {
            return false;
        }

        public static Entry getEntry(AgentTool agentTool) {
            return null;
        }

        public static GateTarget getGateTarget(AgentTool agentTool) {
            return null;
        }

        public static String getLabel(AgentTool agentTool) {
            return null;
        }

        public static boolean getLogged(AgentTool agentTool) {
            return false;
        }

        public static boolean getOffScreen(AgentTool agentTool) {
            return false;
        }

        public static boolean getReportsEffect(AgentTool agentTool) {
            return false;
        }

        public static boolean getRoutable(AgentTool agentTool) {
            return false;
        }

        public static boolean getShowsScreenAfter(AgentTool agentTool) {
            return false;
        }

        public static boolean getWideTarget(AgentTool agentTool) {
            return false;
        }

        public static boolean getWithScreens(AgentTool agentTool) {
            return false;
        }

        public static boolean getYieldsToSteer(AgentTool agentTool) {
            return false;
        }

        public static String logTarget(AgentTool agentTool, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return null;
        }

        public static String logTyped(AgentTool agentTool, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return null;
        }

        public static boolean getSandboxCallable(AgentTool agentTool) {
            return ToolInfo.DefaultImpls.getSandboxCallable(agentTool);
        }

        public static boolean readOnly(AgentTool agentTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentToolKt.getReadOnly(agentTool);
        }

        public static com.wangzan101.mika.core.action.Risk approvalRisk(AgentTool agentTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return agentTool.getApprovalRisk();
        }

        public static Concurrency getConcurrency(AgentTool agentTool) {
            return Concurrency.Serial;
        }

        public static String getName(AgentTool agentTool) {
            return agentTool.getDef().getName();
        }

        public static ToolDef def(AgentTool agentTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return agentTool.getDef();
        }

        public static String getPromptFile(AgentTool agentTool) {
            return agentTool.getName();
        }

        public static String getDescription(AgentTool agentTool) {
            return agentTool.getDef().getDescription();
        }

        public static String getParams(AgentTool agentTool) {
            return agentTool.getDef().spec().getParametersJsonSchema();
        }

        public static String aimAt(AgentTool agentTool, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return agentTool.getCapability();
        }

        public static boolean offered(AgentTool agentTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return agentTool.available(ctx);
        }

        public static List<Observation> observations(AgentTool agentTool, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return CollectionsKt.emptyList();
        }
    }
}
