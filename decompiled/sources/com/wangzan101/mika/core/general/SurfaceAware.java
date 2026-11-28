package com.wangzan101.mika.core.general;

import com.wangzan101.mika.core.action.Risk;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SurfaceParam.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/general/SurfaceAware;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "aimAt", "", "o", "Lkotlinx/serialization/json/JsonObject;", "checkSurface", "", "a", "Lcom/wangzan101/mika/core/tool/Args;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SurfaceAware extends AgentTool {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String SURFACE_NOTE = "Which screen this is about. Default: the screen your latest screen tool acted on.";

    @Override // com.wangzan101.mika.core.tool.AgentTool
    String aimAt(JsonObject o);

    void checkSurface(Args a, ToolContext ctx);

    @Override // com.wangzan101.mika.core.tool.AgentTool
    ToolDef def(ToolContext ctx);

    /* JADX INFO: compiled from: SurfaceParam.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Risk approvalRisk(SurfaceAware surfaceAware, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.approvalRisk(surfaceAware, args);
        }

        public static boolean available(SurfaceAware surfaceAware, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.available(surfaceAware, ctx);
        }

        public static Risk getApprovalRisk(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getApprovalRisk(surfaceAware);
        }

        public static boolean getBatchable(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getBatchable(surfaceAware);
        }

        public static String getCapability(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getCapability(surfaceAware);
        }

        public static boolean getComposite(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getComposite(surfaceAware);
        }

        public static Concurrency getConcurrency(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getConcurrency(surfaceAware);
        }

        public static String getDescription(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getDescription(surfaceAware);
        }

        public static Entry getEntry(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getEntry(surfaceAware);
        }

        public static GateTarget getGateTarget(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getGateTarget(surfaceAware);
        }

        public static String getLabel(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getLabel(surfaceAware);
        }

        public static boolean getLogged(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getLogged(surfaceAware);
        }

        public static String getName(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getName(surfaceAware);
        }

        public static boolean getOffScreen(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getOffScreen(surfaceAware);
        }

        public static String getParams(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getParams(surfaceAware);
        }

        public static String getPromptFile(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getPromptFile(surfaceAware);
        }

        public static boolean getReportsEffect(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getReportsEffect(surfaceAware);
        }

        public static boolean getRoutable(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getRoutable(surfaceAware);
        }

        public static boolean getSandboxCallable(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getSandboxCallable(surfaceAware);
        }

        public static boolean getShowsScreenAfter(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getShowsScreenAfter(surfaceAware);
        }

        public static boolean getWideTarget(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getWideTarget(surfaceAware);
        }

        public static boolean getWithScreens(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getWithScreens(surfaceAware);
        }

        public static boolean getYieldsToSteer(SurfaceAware surfaceAware) {
            return AgentTool.DefaultImpls.getYieldsToSteer(surfaceAware);
        }

        public static String logTarget(SurfaceAware surfaceAware, JsonObject o, ToolExecution r, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.logTarget(surfaceAware, o, r, ctx);
        }

        public static String logTyped(SurfaceAware surfaceAware, JsonObject o, ToolExecution r) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            return AgentTool.DefaultImpls.logTyped(surfaceAware, o, r);
        }

        public static List<Observation> observations(SurfaceAware surfaceAware, JsonObject o, ToolExecution r, EvidenceLog log) {
            Intrinsics.checkNotNullParameter(o, "o");
            Intrinsics.checkNotNullParameter(r, "r");
            Intrinsics.checkNotNullParameter(log, "log");
            return AgentTool.DefaultImpls.observations(surfaceAware, o, r, log);
        }

        public static boolean offered(SurfaceAware surfaceAware, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            return AgentTool.DefaultImpls.offered(surfaceAware, ctx);
        }

        public static boolean readOnly(SurfaceAware surfaceAware, JsonObject args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return AgentTool.DefaultImpls.readOnly(surfaceAware, args);
        }

        public static ToolDef def(SurfaceAware surfaceAware, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            List<Surface> surfaces = ScreenContextKt.getFocus(ctx).getSurfaces();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(surfaces, 10));
            Iterator<T> it = surfaces.iterator();
            while (it.hasNext()) {
                arrayList.add(((Surface) it.next()).getId());
            }
            ArrayList arrayList2 = arrayList;
            return arrayList2.size() < 2 ? surfaceAware.getDef() : new ToolDef(surfaceAware.getDef().getName(), surfaceAware.getDef().getDescription(), MapsKt.plus(surfaceAware.getDef().getProps(), TuplesKt.to("surface", ToolDefKt.str("Which screen this is about. Default: the screen your latest screen tool acted on.", arrayList2))), surfaceAware.getDef().getRequired());
        }

        public static String aimAt(SurfaceAware surfaceAware, JsonObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            return EvidenceLogKt.argStr(o, "surface");
        }

        public static void checkSurface(SurfaceAware surfaceAware, Args a, ToolContext ctx) throws ArgError {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            String strStr$default = Args.str$default(a, "surface", 0, 0, 6, null);
            if (strStr$default != null && ScreenContextKt.getFocus(ctx).get(strStr$default) == null) {
                throw new ArgError("surface", "must be one of " + CollectionsKt.joinToString$default(ScreenContextKt.getFocus(ctx).getSurfaces(), "|", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.general.SurfaceAware$DefaultImpls$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SurfaceAware.DefaultImpls.checkSurface$lambda$1((Surface) obj);
                    }
                }, 30, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static CharSequence checkSurface$lambda$1(Surface it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }
    }

    /* JADX INFO: compiled from: SurfaceParam.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/general/SurfaceAware$Companion;", "", "<init>", "()V", "SURFACE_NOTE", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String SURFACE_NOTE = "Which screen this is about. Default: the screen your latest screen tool acted on.";

        private Companion() {
        }
    }
}
