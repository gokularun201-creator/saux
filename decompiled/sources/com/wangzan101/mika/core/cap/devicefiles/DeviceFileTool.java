package com.wangzan101.mika.core.cap.devicefiles;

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

/* JADX INFO: compiled from: DeviceFilesCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFileTool;", "Lcom/wangzan101/mika/core/tool/AgentTool;", PluginManifest.KIND_CAPABILITY, "", "getCapability", "()Ljava/lang/String;", "offScreen", "", "getOffScreen", "()Z", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeviceFileTool extends AgentTool {
    @Override // com.wangzan101.mika.core.tool.AgentTool
    boolean available(ToolContext ctx);

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    String getCapability();

    @Override // com.wangzan101.mika.core.tool.AgentTool
    boolean getOffScreen();

    /* JADX INFO: compiled from: DeviceFilesCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getOffScreen(DeviceFileTool deviceFileTool) {
            return true;
        }

        public static String aimAt(DeviceFileTool deviceFileTool, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return AgentTool.DefaultImpls.aimAt(deviceFileTool, o);
        }

        public static Risk approvalRisk(DeviceFileTool deviceFileTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk(deviceFileTool, args);
        }

        public static ToolDef def(DeviceFileTool deviceFileTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.def(deviceFileTool, ctx);
        }

        public static Risk getApprovalRisk(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getApprovalRisk(deviceFileTool);
        }

        public static boolean getBatchable(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getBatchable(deviceFileTool);
        }

        public static boolean getComposite(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getComposite(deviceFileTool);
        }

        public static Concurrency getConcurrency(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getConcurrency(deviceFileTool);
        }

        public static String getDescription(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getDescription(deviceFileTool);
        }

        public static Entry getEntry(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getEntry(deviceFileTool);
        }

        public static GateTarget getGateTarget(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getGateTarget(deviceFileTool);
        }

        public static String getLabel(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getLabel(deviceFileTool);
        }

        public static boolean getLogged(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getLogged(deviceFileTool);
        }

        public static String getName(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getName(deviceFileTool);
        }

        public static String getParams(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getParams(deviceFileTool);
        }

        public static String getPromptFile(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getPromptFile(deviceFileTool);
        }

        public static boolean getReportsEffect(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getReportsEffect(deviceFileTool);
        }

        public static boolean getRoutable(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getRoutable(deviceFileTool);
        }

        public static boolean getSandboxCallable(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getSandboxCallable(deviceFileTool);
        }

        public static boolean getShowsScreenAfter(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getShowsScreenAfter(deviceFileTool);
        }

        public static boolean getWideTarget(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getWideTarget(deviceFileTool);
        }

        public static boolean getWithScreens(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getWithScreens(deviceFileTool);
        }

        public static boolean getYieldsToSteer(DeviceFileTool deviceFileTool) {
            return AgentTool.DefaultImpls.getYieldsToSteer(deviceFileTool);
        }

        public static String logTarget(DeviceFileTool deviceFileTool, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget(deviceFileTool, o, r, ctx);
        }

        public static String logTyped(DeviceFileTool deviceFileTool, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped(deviceFileTool, o, r);
        }

        public static List<Observation> observations(DeviceFileTool deviceFileTool, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations(deviceFileTool, o, r, log);
        }

        public static boolean offered(DeviceFileTool deviceFileTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.offered(deviceFileTool, ctx);
        }

        public static boolean readOnly(DeviceFileTool deviceFileTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.readOnly(deviceFileTool, args);
        }

        public static String getCapability(DeviceFileTool deviceFileTool) {
            return DeviceFilesCapabilityKt.DEVICE_FILES;
        }

        public static boolean available(DeviceFileTool deviceFileTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return ctx.get(DeviceFilesCapability.INSTANCE.getKEY()) != null;
        }
    }
}
