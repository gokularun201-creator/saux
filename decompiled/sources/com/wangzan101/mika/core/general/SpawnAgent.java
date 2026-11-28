package com.wangzan101.mika.core.general;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.Attendance;
import com.wangzan101.mika.core.run.ChildPhase;
import com.wangzan101.mika.core.run.ChildResult;
import com.wangzan101.mika.core.run.ChildRunHost;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Trust;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ArgError;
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
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SpawnAgent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\"JJ\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010%2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010.J\"\u0010/\u001a\u00020\u001f2\u0018\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001f0201H\u0002J\u0010\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u00020%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00065"}, d2 = {"Lcom/wangzan101/mika/core/general/SpawnAgent;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "DEFAULT_STEPS", "", "MAX_STEPS", "DEFAULT_RESULT_CHARS", "MAX_RESULT_CHARS", "MIN_RESULT_CHARS", "MAX_BATCH", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "offScreen", "", "getOffScreen", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runOne", TaskService.EXTRA_GOAL, "", "parent", "Lcom/wangzan101/mika/core/run/RunSpec;", "host", "Lcom/wangzan101/mika/core/run/ChildRunHost;", "format", "steps", "limit", "parallelChild", "(Ljava/lang/String;Lcom/wangzan101/mika/core/run/RunSpec;Lcom/wangzan101/mika/core/run/ChildRunHost;Ljava/lang/String;IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "merge", "results", "", "Lkotlin/Pair;", "failure", "message", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpawnAgent implements AgentTool {
    public static final int DEFAULT_RESULT_CHARS = 4000;
    public static final int DEFAULT_STEPS = 15;
    public static final int MAX_BATCH = 20;
    public static final int MAX_RESULT_CHARS = 8000;
    public static final int MAX_STEPS = 40;
    public static final int MIN_RESULT_CHARS = 500;
    public static final SpawnAgent INSTANCE = new SpawnAgent();
    private static final Verb verb = Verb.SpawnAgent;
    private static final Risk risk = Risk.Write;
    private static final boolean offScreen = true;
    private static final ToolDef def = new ToolDef("spawn_agent", Prompts.INSTANCE.tool("spawn_agent", TuplesKt.to("steps", 15), TuplesKt.to("maxSteps", 40), TuplesKt.to("chars", 4000), TuplesKt.to("maxChars", 8000)), MapsKt.mapOf(TuplesKt.to(TaskService.EXTRA_GOAL, ToolDefKt.str$default("One bounded research question, for a single child agent. Use tasks instead to run several at once.", null, 2, null)), TuplesKt.to("tasks", ToolDefKt.strArray("Run several child agents at the same time, one goal per item. They all run in parallel and this call returns when every one is done; use it whenever the answers do not depend on each other. Up to 20 items.", 20)), TuplesKt.to("format", ToolDefKt.str("Optional output format.", CollectionsKt.listOf((Object[]) new String[]{"text", "json"}))), TuplesKt.to("maxSteps", ToolDefKt.int$default("Optional step budget for the child, 1-40 (default 15); larger values are lowered to 40.", 1, null, 4, null)), TuplesKt.to("maxResultChars", ToolDefKt.int$default("Optional length limit of the returned result in characters, 500-8000 (default 4000); values outside are moved into range.", 1, null, 4, null))), CollectionsKt.emptyList());

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.SpawnAgent$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpawnAgent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.SpawnAgent", f = "SpawnAgent.kt", i = {}, l = {72, 74}, m = "execute", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpawnAgent.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.SpawnAgent$runOne$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SpawnAgent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.SpawnAgent", f = "SpawnAgent.kt", i = {0, 0, 0}, l = {102}, m = "runOne", n = {TaskService.EXTRA_GOAL, "steps", "limit"}, s = {"L$0", "I$0", "I$1"})
    static final class C13711 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13711(Continuation<? super C13711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpawnAgent.this.runOne(null, null, null, null, 0, 0, false, this);
        }
    }

    private SpawnAgent() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.approvalRisk(this, jsonObject);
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

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return AgentTool.DefaultImpls.getCapability(this);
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
    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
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
    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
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
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return AgentTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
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

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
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
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (ctx.getConfig().getChildHost() == null || ctx.getConfig().getRunSpec() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objCoroutineScope = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objCoroutineScope);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCoroutineScope);
            return merge((List) objCoroutineScope);
        }
        ResultKt.throwOnFailure(objCoroutineScope);
        RunSpec runSpec = toolContext.getConfig().getRunSpec();
        if (runSpec == null) {
            throw new IllegalStateException("no parent RunSpec".toString());
        }
        ChildRunHost childHost = toolContext.getConfig().getChildHost();
        if (childHost == null) {
            throw new IllegalStateException("no child host".toString());
        }
        String strStr$default = Args.str$default(args, "format", 0, 0, 6, null);
        Integer numM7932int = args.m7932int("maxSteps", Integer.MIN_VALUE, Integer.MAX_VALUE);
        int iCoerceIn = RangesKt.coerceIn(numM7932int != null ? numM7932int.intValue() : 15, 1, 40);
        Integer numM7932int2 = args.m7932int("maxResultChars", Integer.MIN_VALUE, Integer.MAX_VALUE);
        int iCoerceIn2 = RangesKt.coerceIn(numM7932int2 != null ? numM7932int2.intValue() : 4000, 500, 8000);
        List<String> listStrList = args.strList("tasks", 1, 20, 4000);
        if (listStrList == null) {
            listStrList = CollectionsKt.listOfNotNull(Args.str$default(args, TaskService.EXTRA_GOAL, 0, 4000, 2, null));
            if (listStrList.isEmpty()) {
                listStrList = null;
            }
            if (listStrList == null) {
                return failure("给一个 goal,或用 tasks 一次派几个");
            }
        }
        List<String> list = listStrList;
        if (list.size() == 1) {
            String str = list.get(0);
            anonymousClass2.label = 1;
            objCoroutineScope = runOne$default(this, str, runSpec, childHost, strStr$default, iCoerceIn, iCoerceIn2, false, anonymousClass2, 64, null);
            return objCoroutineScope == coroutine_suspended ? coroutine_suspended : objCoroutineScope;
        }
        SpawnAgent$execute$results$1 spawnAgent$execute$results$1 = new SpawnAgent$execute$results$1(list, runSpec, childHost, strStr$default, iCoerceIn, iCoerceIn2, null);
        anonymousClass2.label = 2;
        objCoroutineScope = CoroutineScopeKt.coroutineScope(spawnAgent$execute$results$1, anonymousClass2);
        if (objCoroutineScope == coroutine_suspended) {
            return coroutine_suspended;
        }
        return merge((List) objCoroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object runOne(String str, RunSpec runSpec, ChildRunHost childRunHost, String str2, int i, int i2, boolean z, Continuation<? super ToolExecution> continuation) {
        C13711 c13711;
        int i3;
        String str3;
        int i4;
        if (continuation instanceof C13711) {
            c13711 = (C13711) continuation;
            if ((c13711.label & Integer.MIN_VALUE) != 0) {
                c13711.label -= Integer.MIN_VALUE;
            } else {
                c13711 = new C13711(continuation);
            }
        } else {
            c13711 = new C13711(continuation);
        }
        Object objSpawn = c13711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c13711.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objSpawn);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            RunSpec runSpec2 = new RunSpec(RunId.m7854constructorimpl(string), str, runSpec.getThreadId(), null, new RunProvenance(RunOrigin.Child, Attendance.Unattended), SetsKt.setOf((Object[]) new String[]{"web", SandboxGroupKt.SANDBOX}), true, runSpec.m7864getIda2qh2mg(), Boxing.boxInt(i), null, z, 520, null);
            c13711.L$0 = str;
            c13711.I$0 = i;
            i3 = i2;
            c13711.I$1 = i3;
            c13711.label = 1;
            objSpawn = childRunHost.spawn(runSpec2, str2, c13711);
            if (objSpawn == coroutine_suspended) {
                return coroutine_suspended;
            }
            str3 = str;
            i4 = i;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = c13711.I$1;
            i4 = c13711.I$0;
            str3 = (String) c13711.L$0;
            ResultKt.throwOnFailure(objSpawn);
            i3 = i6;
        }
        ChildResult childResult = (ChildResult) objSpawn;
        String strTake = StringsKt.take(childResult.getText(), i3);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(childResult.getPhase() == ChildPhase.Completed));
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, StringsKt.take(str3, 200));
        JsonElementBuildersKt.put(jsonObjectBuilder, "childRunId", childResult.m7849getIda2qh2mg());
        String lowerCase = childResult.getPhase().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, lowerCase);
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxSteps", Boxing.boxInt(i4));
        JsonElementBuildersKt.put(jsonObjectBuilder, "result", Untrusted.INSTANCE.wrap(strTake));
        if (childResult.getText().length() > i3) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(jsonObjectBuilder, "fullLength", Boxing.boxInt(childResult.getText().length()));
        }
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, CollectionsKt.listOf(new Observation(ObsKind.Reply, strTake, "child", null, null, null, Trust.Untrusted, null, null, 0, 0L, 0, 4024, null)), null, 0L, null, null, 15870, null);
    }

    static /* synthetic */ Object runOne$default(SpawnAgent spawnAgent, String str, RunSpec runSpec, ChildRunHost childRunHost, String str2, int i, int i2, boolean z, Continuation continuation, int i3, Object obj) {
        return spawnAgent.runOne(str, runSpec, childRunHost, str2, i, i2, (i3 & 64) != 0 ? false : z, continuation);
    }

    private final ToolExecution merge(List<Pair<String, ToolExecution>> results) {
        List<Pair<String, ToolExecution>> list = results;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(((ToolExecution) ((Pair) it.next()).component2()).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                    z = false;
                    break;
                }
            }
        }
        boolean z2 = z;
        String strJoinToString$default = CollectionsKt.joinToString$default(list, "\n\n", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.general.SpawnAgent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpawnAgent.merge$lambda$3((Pair) obj);
            }
        }, 30, null);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boolean.valueOf(z2));
        JsonElementBuildersKt.put(jsonObjectBuilder, "ranInParallel", Integer.valueOf(results.size()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "result", Untrusted.INSTANCE.wrap(strJoinToString$default));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new JsonObject(MapsKt.minus(((ToolExecution) ((Pair) it2.next()).component2()).getContent(), "result")));
        }
        jsonObjectBuilder.put("results", new JsonArray(arrayList));
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            Observation observation = (Observation) CollectionsKt.firstOrNull((List) ((ToolExecution) ((Pair) it3.next()).getSecond()).getObservations());
            if (observation != null) {
                arrayList2.add(observation);
            }
        }
        return new ToolExecution(jsonObjectBuild, null, null, null, null, null, null, null, null, arrayList2, null, 0L, null, null, 15870, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence merge$lambda$3(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String str = (String) pair.component1();
        ToolExecution toolExecution = (ToolExecution) pair.component2();
        String strTake = StringsKt.take(str, 200);
        Observation observation = (Observation) CollectionsKt.firstOrNull((List) toolExecution.getObservations());
        String text = observation != null ? observation.getText() : null;
        if (text == null) {
            text = "";
        }
        return "### " + strTake + StringUtils.LF + text;
    }

    private final ToolExecution failure(String message) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", message);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
