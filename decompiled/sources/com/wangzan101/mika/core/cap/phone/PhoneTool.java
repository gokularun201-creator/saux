package com.wangzan101.mika.core.cap.phone;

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

/* JADX INFO: compiled from: PhoneGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "Lcom/wangzan101/mika/core/tool/AgentTool;", PluginManifest.KIND_CAPABILITY, "", "getCapability", "()Ljava/lang/String;", "sandboxCallable", "", "getSandboxCallable", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoneTool extends AgentTool {
    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    String getCapability();

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    boolean getSandboxCallable();

    /* JADX INFO: compiled from: PhoneGroup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getSandboxCallable(PhoneTool phoneTool) {
            return true;
        }

        public static String aimAt(PhoneTool phoneTool, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return AgentTool.DefaultImpls.aimAt(phoneTool, o);
        }

        public static Risk approvalRisk(PhoneTool phoneTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk(phoneTool, args);
        }

        public static boolean available(PhoneTool phoneTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.available(phoneTool, ctx);
        }

        public static ToolDef def(PhoneTool phoneTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.def(phoneTool, ctx);
        }

        public static Risk getApprovalRisk(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getApprovalRisk(phoneTool);
        }

        public static boolean getBatchable(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getBatchable(phoneTool);
        }

        public static boolean getComposite(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getComposite(phoneTool);
        }

        public static Concurrency getConcurrency(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getConcurrency(phoneTool);
        }

        public static String getDescription(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getDescription(phoneTool);
        }

        public static Entry getEntry(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getEntry(phoneTool);
        }

        public static GateTarget getGateTarget(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getGateTarget(phoneTool);
        }

        public static String getLabel(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getLabel(phoneTool);
        }

        public static boolean getLogged(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getLogged(phoneTool);
        }

        public static String getName(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getName(phoneTool);
        }

        public static boolean getOffScreen(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getOffScreen(phoneTool);
        }

        public static String getParams(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getParams(phoneTool);
        }

        public static String getPromptFile(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getPromptFile(phoneTool);
        }

        public static boolean getReportsEffect(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getReportsEffect(phoneTool);
        }

        public static boolean getRoutable(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getRoutable(phoneTool);
        }

        public static boolean getShowsScreenAfter(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getShowsScreenAfter(phoneTool);
        }

        public static boolean getWideTarget(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getWideTarget(phoneTool);
        }

        public static boolean getWithScreens(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getWithScreens(phoneTool);
        }

        public static boolean getYieldsToSteer(PhoneTool phoneTool) {
            return AgentTool.DefaultImpls.getYieldsToSteer(phoneTool);
        }

        public static String logTarget(PhoneTool phoneTool, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget(phoneTool, o, r, ctx);
        }

        public static String logTyped(PhoneTool phoneTool, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped(phoneTool, o, r);
        }

        public static List<Observation> observations(PhoneTool phoneTool, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations(phoneTool, o, r, log);
        }

        public static boolean offered(PhoneTool phoneTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.offered(phoneTool, ctx);
        }

        public static boolean readOnly(PhoneTool phoneTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.readOnly(phoneTool, args);
        }

        public static String getCapability(PhoneTool phoneTool) {
            return "phone";
        }
    }
}
