package com.wangzan101.mika.core.assembly;

import com.wangzan101.mika.core.cap.devicefiles.DeviceFileTool;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilesCapabilityKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxCapabilityKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxTools;
import com.wangzan101.mika.core.cap.web.ReadScriptKt;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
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
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.plugin.PluginManifest;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: DeviceFileTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/assembly/SearchDeviceFiles;", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFileTool;", PluginManifest.KIND_CAPABILITY, "", "<init>", "(Ljava/lang/String;)V", "getCapability", "()Ljava/lang/String;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "getLabel", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class SearchDeviceFiles implements DeviceFileTool {
    private final String capability;
    private final ToolDef def;
    private final String label;
    private final Risk risk;
    private final Verb verb;

    public SearchDeviceFiles(String capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        this.capability = capability;
        this.verb = Verb.SearchDeviceFiles;
        this.label = "搜索设备文件";
        this.risk = Risk.Read;
        String olVar = Prompts.INSTANCE.tool("search_device_files", new Pair[0]);
        Integer numValueOf = Integer.valueOf(ReadScriptKt.READ_SLEEP_MAX_MS);
        this.def = new ToolDef("search_device_files", olVar, MapsKt.mapOf(TuplesKt.to("path", ToolDefKt.str$default("Directory to search.", null, 2, null)), TuplesKt.to("name", ToolDefKt.str$default("Case-insensitive filename substring.", null, 2, null)), TuplesKt.to("extension", ToolDefKt.str$default("File extension, with or without a leading dot.", null, 2, null)), TuplesKt.to("modified_after", ToolDefKt.str$default("Inclusive Unix timestamp in milliseconds.", null, 2, null)), TuplesKt.to("modified_before", ToolDefKt.str$default("Inclusive Unix timestamp in milliseconds.", null, 2, null)), TuplesKt.to("max_depth", ToolDefKt.m7936int("Maximum directory depth, 0-10 (default 3).", 0, 10)), TuplesKt.to("max_entries", ToolDefKt.m7936int("Maximum visited entries, 1-5000 (default 1000).", 1, numValueOf)), TuplesKt.to("timeout_ms", ToolDefKt.m7936int("Time budget in milliseconds, 1-5000 (default 2000).", 1, numValueOf))), CollectionsKt.listOf("path"));
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return DeviceFileTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return DeviceFileTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return DeviceFileTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return DeviceFileTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return DeviceFileTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.cap.devicefiles.DeviceFileTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return this.capability;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return DeviceFileTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return DeviceFileTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return DeviceFileTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return DeviceFileTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return DeviceFileTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return DeviceFileTool.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return DeviceFileTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.cap.devicefiles.DeviceFileTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return DeviceFileTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return DeviceFileTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return DeviceFileTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return DeviceFileTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return DeviceFileTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return DeviceFileTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return DeviceFileTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return DeviceFileTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return DeviceFileTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return DeviceFileTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return DeviceFileTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return DeviceFileTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return DeviceFileTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return DeviceFileTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return DeviceFileTool.DefaultImpls.readOnly(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.cap.devicefiles.DeviceFileTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (DeviceFileTool.DefaultImpls.available(this, ctx)) {
            return true;
        }
        SandboxTools sandboxRunner = SandboxCapabilityKt.getSandboxRunner(ctx);
        return sandboxRunner != null && sandboxRunner.getFoldersAvailable();
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return this.label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return this.risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return this.def;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.assembly.SearchDeviceFiles$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceFileTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.assembly.SearchDeviceFiles$execute$2", f = "DeviceFileTools.kt", i = {}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT, 64}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Args args, ToolContext toolContext, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$a = args;
            this.$ctx = toolContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$a, this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x012a  */
        /* JADX WARN: Code duplicated, block: B:46:0x014a A[LOOP:0: B:44:0x0144->B:46:0x014a, LOOP_END] */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ca, code lost:
        
            if (r0 != null) goto L40;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) throws com.wangzan101.mika.core.workspace.SandboxError, com.wangzan101.mika.core.tool.ArgError {
            /*
                Method dump skipped, instruction units count: 423
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.assembly.SearchDeviceFiles.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        private static final Long invokeSuspend$timestamp(Args args, String str) throws SandboxError {
            String strStr$default = Args.str$default(args, str, 0, 19, 2, null);
            if (strStr$default == null) {
                return null;
            }
            Long longOrNull = StringsKt.toLongOrNull(strStr$default);
            if (longOrNull != null) {
                Long l = longOrNull.longValue() >= 0 ? longOrNull : null;
                if (l != null) {
                    return Long.valueOf(l.longValue());
                }
            }
            throw new SandboxError("invalid", "Invalid timestamp.", true);
        }
    }

    public static java.util.List<DeviceFileStorageCompat.MediaEntry> queryStorageCompat(android.content.Context context, String nameSubstring, int maxResults) {
        return DeviceFileStorageCompat.queryExternalFiles(context, nameSubstring, maxResults);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        return DeviceFilesCapabilityKt.guardDeviceFiles(new AnonymousClass2(args, toolContext, null), continuation);
    }
}
