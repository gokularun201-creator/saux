package com.wangzan101.mika.core.self;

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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SelfTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/self/SelfTool;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "offScreen", "", "getOffScreen", "()Z", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SelfTool extends AgentTool {
    @Override // com.wangzan101.mika.core.tool.AgentTool
    boolean available(ToolContext ctx);

    @Override // com.wangzan101.mika.core.tool.AgentTool
    boolean getOffScreen();

    /* JADX INFO: compiled from: SelfTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getOffScreen(SelfTool selfTool) {
            return true;
        }

        public static String aimAt(SelfTool selfTool, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return AgentTool.DefaultImpls.aimAt(selfTool, o);
        }

        public static Risk approvalRisk(SelfTool selfTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk(selfTool, args);
        }

        public static ToolDef def(SelfTool selfTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.def(selfTool, ctx);
        }

        public static Risk getApprovalRisk(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getApprovalRisk(selfTool);
        }

        public static boolean getBatchable(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getBatchable(selfTool);
        }

        public static String getCapability(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getCapability(selfTool);
        }

        public static boolean getComposite(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getComposite(selfTool);
        }

        public static Concurrency getConcurrency(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getConcurrency(selfTool);
        }

        public static String getDescription(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getDescription(selfTool);
        }

        public static Entry getEntry(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getEntry(selfTool);
        }

        public static GateTarget getGateTarget(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getGateTarget(selfTool);
        }

        public static String getLabel(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getLabel(selfTool);
        }

        public static boolean getLogged(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getLogged(selfTool);
        }

        public static String getName(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getName(selfTool);
        }

        public static String getParams(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getParams(selfTool);
        }

        public static String getPromptFile(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getPromptFile(selfTool);
        }

        public static boolean getReportsEffect(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getReportsEffect(selfTool);
        }

        public static boolean getRoutable(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getRoutable(selfTool);
        }

        public static boolean getSandboxCallable(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getSandboxCallable(selfTool);
        }

        public static boolean getShowsScreenAfter(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getShowsScreenAfter(selfTool);
        }

        public static boolean getWideTarget(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getWideTarget(selfTool);
        }

        public static boolean getWithScreens(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getWithScreens(selfTool);
        }

        public static boolean getYieldsToSteer(SelfTool selfTool) {
            return AgentTool.DefaultImpls.getYieldsToSteer(selfTool);
        }

        public static String logTarget(SelfTool selfTool, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget(selfTool, o, r, ctx);
        }

        public static String logTyped(SelfTool selfTool, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped(selfTool, o, r);
        }

        public static List<Observation> observations(SelfTool selfTool, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations(selfTool, o, r, log);
        }

        public static boolean offered(SelfTool selfTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.offered(selfTool, ctx);
        }

        public static boolean readOnly(SelfTool selfTool, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.readOnly(selfTool, args);
        }

        public static boolean available(SelfTool selfTool, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return ctx.getConfig().getSelf() != null;
        }
    }
}
