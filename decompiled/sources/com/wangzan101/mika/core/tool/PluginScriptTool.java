package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.cap.web.WebDownloads;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PluginTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/tool/PluginScriptTool;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "spec", "Lcom/wangzan101/mika/core/tool/PluginToolSpec;", "runner", "Lcom/wangzan101/mika/core/tool/ScriptRunner;", "argsDir", "Ljava/io/File;", "<init>", "(Lcom/wangzan101/mika/core/tool/PluginToolSpec;Lcom/wangzan101/mika/core/tool/ScriptRunner;Ljava/io/File;)V", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "offScreen", "", "getOffScreen", "()Z", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginScriptTool implements AgentTool {
    private final File argsDir;
    private final ToolDef def;
    private final ScriptRunner runner;
    private final PluginToolSpec spec;
    private final Verb verb;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.tool.PluginScriptTool$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PluginTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.tool.PluginScriptTool", f = "PluginTool.kt", i = {0}, l = {74}, m = "execute", n = {"argsFile"}, s = {"L$0"})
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
            return PluginScriptTool.this.execute(null, null, this);
        }
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return true;
    }

    public PluginScriptTool(PluginToolSpec spec, ScriptRunner runner, File argsDir) {
        LinkedHashMap linkedHashMapEmptyMap;
        ArrayList arrayListEmptyList;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(argsDir, "argsDir");
        this.spec = spec;
        this.runner = runner;
        this.argsDir = argsDir;
        Object obj = spec.getInputSchema().get("properties");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null || (setEntrySet = jsonObject.entrySet()) == null) {
            linkedHashMapEmptyMap = MapsKt.emptyMap();
        } else {
            Set<Map.Entry<String, JsonElement>> set = setEntrySet;
            linkedHashMapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject2 == null) {
                    jsonObject2 = new JsonObject(MapsKt.emptyMap());
                }
                Pair pair = TuplesKt.to(str, jsonObject2);
                linkedHashMapEmptyMap.put(pair.getFirst(), pair.getSecond());
            }
        }
        Object obj2 = spec.getInputSchema().get("required");
        JsonArray jsonArray = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement2 : jsonArray) {
                JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                if (contentOrNull != null) {
                    arrayList.add(contentOrNull);
                }
            }
            arrayListEmptyList = arrayList;
        }
        this.def = new ToolDef(spec.getName(), spec.getDescription(), linkedHashMapEmptyMap, arrayListEmptyList);
        this.verb = Verb.PluginScript;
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
    public boolean available(ToolContext toolContext) {
        return AgentTool.DefaultImpls.available(this, toolContext);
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

    public /* synthetic */ PluginScriptTool(PluginToolSpec pluginToolSpec, ScriptRunner scriptRunner, File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pluginToolSpec, scriptRunner, (i & 4) != 0 ? new File(System.getProperty("java.io.tmpdir"), "mika-plugin-args") : file);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return this.def;
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return this.spec.getRisk();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        File file;
        Object objM9749constructorimpl;
        String contentOrNull;
        String contentOrNull2;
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
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.argsDir.mkdirs();
            File file2 = new File(this.argsDir, "args-" + System.nanoTime() + ".json");
            FilesKt.writeText$default(file2, args.getO().toString(), null, 2, null);
            try {
                ScriptRunner scriptRunner = this.runner;
                File file3 = new File(this.spec.getScriptDir(), this.spec.getScriptPath());
                Map<String, String> mapEmptyMap = MapsKt.emptyMap();
                long timeoutSec = ((long) this.spec.getTimeoutSec()) * 1000;
                anonymousClass2.L$0 = file2;
                anonymousClass2.label = 1;
                Object objRun = scriptRunner.run(file3, file2, mapEmptyMap, timeoutSec, anonymousClass2);
                if (objRun == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = file2;
                obj = objRun;
            } catch (Throwable th) {
                th = th;
                file = file2;
                file.delete();
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                file.delete();
                throw th;
            }
        }
        ScriptResult scriptResult = (ScriptResult) obj;
        file.delete();
        if (scriptResult.getTimedOut()) {
            return ToolResultsKt.fail$default(WebDownloads.TIMED_OUT, "script did not finish within " + this.spec.getTimeoutSec() + "s", false, 4, null);
        }
        if (scriptResult.getExitCode() != 0) {
            String stderr = scriptResult.getStderr();
            if (StringsKt.isBlank(stderr)) {
                stderr = scriptResult.getStdout();
            }
            return ToolResultsKt.fail$default("script_failed", StringsKt.take(stderr, 2000), false, 4, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginScriptTool pluginScriptTool = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(scriptResult.getStdout());
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
        if (jsonObject == null) {
            return ToolResultsKt.fail$default("bad_output", "script returned non-JSON output: " + StringsKt.take(scriptResult.getStdout(), 200), false, 4, null);
        }
        if (Intrinsics.areEqual(jsonObject.get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
            Object obj2 = jsonObject.get((Object) "error");
            JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                contentOrNull = "script_error";
            }
            Object obj3 = jsonObject.get((Object) "message");
            JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
            if (jsonPrimitive2 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                contentOrNull2 = contentOrNull;
            }
            return ToolResultsKt.fail$default(contentOrNull, contentOrNull2, false, 4, null);
        }
        return new ToolExecution(jsonObject, null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
