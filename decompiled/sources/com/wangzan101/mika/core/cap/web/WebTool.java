package com.wangzan101.mika.core.cap.web;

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

/* JADX INFO: compiled from: WebTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/WebTool;", "Lcom/wangzan101/mika/core/tool/AgentTool;", PluginManifest.KIND_CAPABILITY, "", "getCapability", "()Ljava/lang/String;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WebTool extends AgentTool {
    @Override // com.wangzan101.mika.core.tool.AgentTool
    boolean available(ToolContext ctx);

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    String getCapability();

    /* JADX INFO: compiled from: WebTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String aimAt(WebTool webTool, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return AgentTool.DefaultImpls.aimAt(webTool, o);
        }

        public static Risk approvalRisk(WebTool webTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk(webTool, args);
        }

        public static ToolDef def(WebTool webTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.def(webTool, ctx);
        }

        public static Risk getApprovalRisk(WebTool webTool) {
            return AgentTool.DefaultImpls.getApprovalRisk(webTool);
        }

        public static boolean getBatchable(WebTool webTool) {
            return AgentTool.DefaultImpls.getBatchable(webTool);
        }

        public static boolean getComposite(WebTool webTool) {
            return AgentTool.DefaultImpls.getComposite(webTool);
        }

        public static Concurrency getConcurrency(WebTool webTool) {
            return AgentTool.DefaultImpls.getConcurrency(webTool);
        }

        public static String getDescription(WebTool webTool) {
            return AgentTool.DefaultImpls.getDescription(webTool);
        }

        public static Entry getEntry(WebTool webTool) {
            return AgentTool.DefaultImpls.getEntry(webTool);
        }

        public static GateTarget getGateTarget(WebTool webTool) {
            return AgentTool.DefaultImpls.getGateTarget(webTool);
        }

        public static String getLabel(WebTool webTool) {
            return AgentTool.DefaultImpls.getLabel(webTool);
        }

        public static boolean getLogged(WebTool webTool) {
            return AgentTool.DefaultImpls.getLogged(webTool);
        }

        public static String getName(WebTool webTool) {
            return AgentTool.DefaultImpls.getName(webTool);
        }

        public static boolean getOffScreen(WebTool webTool) {
            return AgentTool.DefaultImpls.getOffScreen(webTool);
        }

        public static String getParams(WebTool webTool) {
            return AgentTool.DefaultImpls.getParams(webTool);
        }

        public static String getPromptFile(WebTool webTool) {
            return AgentTool.DefaultImpls.getPromptFile(webTool);
        }

        public static boolean getReportsEffect(WebTool webTool) {
            return AgentTool.DefaultImpls.getReportsEffect(webTool);
        }

        public static boolean getRoutable(WebTool webTool) {
            return AgentTool.DefaultImpls.getRoutable(webTool);
        }

        public static boolean getSandboxCallable(WebTool webTool) {
            return AgentTool.DefaultImpls.getSandboxCallable(webTool);
        }

        public static boolean getShowsScreenAfter(WebTool webTool) {
            return AgentTool.DefaultImpls.getShowsScreenAfter(webTool);
        }

        public static boolean getWideTarget(WebTool webTool) {
            return AgentTool.DefaultImpls.getWideTarget(webTool);
        }

        public static boolean getWithScreens(WebTool webTool) {
            return AgentTool.DefaultImpls.getWithScreens(webTool);
        }

        public static boolean getYieldsToSteer(WebTool webTool) {
            return AgentTool.DefaultImpls.getYieldsToSteer(webTool);
        }

        public static String logTarget(WebTool webTool, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget(webTool, o, r, ctx);
        }

        public static String logTyped(WebTool webTool, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped(webTool, o, r);
        }

        public static List<Observation> observations(WebTool webTool, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations(webTool, o, r, log);
        }

        public static boolean offered(WebTool webTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.offered(webTool, ctx);
        }

        public static boolean readOnly(WebTool webTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.readOnly(webTool, args);
        }

        public static String getCapability(WebTool webTool) {
            return "web";
        }

        public static boolean available(WebTool webTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return WebCapabilityKt.getWeb(ctx) != null;
        }
    }
}
