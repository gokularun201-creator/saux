package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.core.action.Risk;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.plugin.PluginManifest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/SandboxTool;", "Lcom/wangzan101/mika/core/tool/AgentTool;", PluginManifest.KIND_CAPABILITY, "", "getCapability", "()Ljava/lang/String;", "offScreen", "", "getOffScreen", "()Z", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "offered", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SandboxTool extends AgentTool {
    @Override // com.wangzan101.mika.core.tool.AgentTool
    boolean available(ToolContext ctx);

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    String getCapability();

    @Override // com.wangzan101.mika.core.tool.AgentTool
    boolean getOffScreen();

    @Override // com.wangzan101.mika.core.tool.AgentTool
    boolean offered(ToolContext ctx);

    /* JADX INFO: compiled from: SandboxGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getOffScreen(SandboxTool sandboxTool) {
            return true;
        }

        public static String aimAt(SandboxTool sandboxTool, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return AgentTool.DefaultImpls.aimAt(sandboxTool, o);
        }

        public static Risk approvalRisk(SandboxTool sandboxTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk(sandboxTool, args);
        }

        public static ToolDef def(SandboxTool sandboxTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.def(sandboxTool, ctx);
        }

        public static Risk getApprovalRisk(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getApprovalRisk(sandboxTool);
        }

        public static boolean getBatchable(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getBatchable(sandboxTool);
        }

        public static boolean getComposite(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getComposite(sandboxTool);
        }

        public static Concurrency getConcurrency(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getConcurrency(sandboxTool);
        }

        public static String getDescription(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getDescription(sandboxTool);
        }

        public static Entry getEntry(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getEntry(sandboxTool);
        }

        public static GateTarget getGateTarget(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getGateTarget(sandboxTool);
        }

        public static String getLabel(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getLabel(sandboxTool);
        }

        public static boolean getLogged(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getLogged(sandboxTool);
        }

        public static String getName(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getName(sandboxTool);
        }

        public static String getParams(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getParams(sandboxTool);
        }

        public static String getPromptFile(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getPromptFile(sandboxTool);
        }

        public static boolean getReportsEffect(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getReportsEffect(sandboxTool);
        }

        public static boolean getRoutable(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getRoutable(sandboxTool);
        }

        public static boolean getSandboxCallable(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getSandboxCallable(sandboxTool);
        }

        public static boolean getShowsScreenAfter(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getShowsScreenAfter(sandboxTool);
        }

        public static boolean getWideTarget(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getWideTarget(sandboxTool);
        }

        public static boolean getWithScreens(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getWithScreens(sandboxTool);
        }

        public static boolean getYieldsToSteer(SandboxTool sandboxTool) {
            return AgentTool.DefaultImpls.getYieldsToSteer(sandboxTool);
        }

        public static String logTarget(SandboxTool sandboxTool, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget(sandboxTool, o, r, ctx);
        }

        public static String logTyped(SandboxTool sandboxTool, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped(sandboxTool, o, r);
        }

        public static List<Observation> observations(SandboxTool sandboxTool, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations(sandboxTool, o, r, log);
        }

        public static boolean readOnly(SandboxTool sandboxTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.readOnly(sandboxTool, args);
        }

        public static String getCapability(SandboxTool sandboxTool) {
            return SandboxGroupKt.SANDBOX;
        }

        public static boolean available(SandboxTool sandboxTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return SandboxCapabilityKt.getSandboxRunner(ctx) != null;
        }

        public static boolean offered(SandboxTool sandboxTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return SandboxCapabilityKt.sandboxAvailable(ctx);
        }
    }
}
