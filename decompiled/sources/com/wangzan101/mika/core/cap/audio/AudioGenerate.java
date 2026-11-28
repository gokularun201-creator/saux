package com.wangzan101.mika.core.cap.audio;

import com.wangzan101.mika.core.model.StoredAudio;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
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
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AudioTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0016J\u001e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010#\u001a\u00020$H\u0096@¢\u0006\u0002\u0010)J\"\u0010*\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020&2\u0006\u0010#\u001a\u00020$H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u0013X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006."}, d2 = {"Lcom/wangzan101/mika/core/cap/audio/AudioGenerate;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", PluginManifest.KIND_CAPABILITY, "", "getCapability", "()Ljava/lang/String;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "getLabel", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "wideTarget", "getWideTarget", "entry", "Lcom/wangzan101/mika/core/tool/Entry;", "getEntry", "()Lcom/wangzan101/mika/core/tool/Entry;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioGenerate implements AgentTool {
    public static final AudioGenerate INSTANCE = new AudioGenerate();
    private static final Verb verb = Verb.AudioGenerate;
    private static final String label = "生成语音";
    private static final Risk risk = Risk.Write;
    private static final boolean offScreen = true;
    private static final boolean logged = true;
    private static final boolean wideTarget = true;
    private static final Entry entry = Entry.Opens;
    private static final ToolDef def = new ToolDef("audio_generate", Prompts.INSTANCE.tool("audio_generate", new Pair[0]), MapsKt.mapOf(TuplesKt.to("text", ToolDefKt.str$default("The script to speak, 1-4000 characters.", null, 2, null)), TuplesKt.to("voice", ToolDefKt.str$default("Optional voice name; leave out to use the configured voice.", null, 2, null)), TuplesKt.to("speed", ToolDefKt.num("Optional speaking speed, 0.25-4.0; leave out for the service default.", Double.valueOf(0.25d), Double.valueOf(4.0d))), TuplesKt.to("format", ToolDefKt.str("Output format: wav or mp3 (default wav).", CollectionsKt.listOf((Object[]) new String[]{"wav", "mp3"}))), TuplesKt.to("name", ToolDefKt.str$default("Optional file name to suggest, without a path.", null, 2, null))), CollectionsKt.listOf("text"));

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.audio.AudioGenerate$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AudioTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.audio.AudioGenerate", f = "AudioTools.kt", i = {0, 0, 0, 0, 1, 1}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT, 68}, m = "execute", n = {"a", "port", "text", "format", "port", "format"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioGenerate.this.execute(null, null, this);
        }
    }

    private AudioGenerate() {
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
    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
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
    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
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

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return AudioCapabilityKt.AUDIO;
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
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
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return wideTarget;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return entry;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        AudioCapability audioCapability = (AudioCapability) ctx.get(AudioCapability.INSTANCE.getKEY());
        return (audioCapability != null ? audioCapability.getPort() : null) != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        AudioPort port;
        String string;
        Float fBoxFloat;
        Args args2;
        final AudioPort audioPort;
        final String str;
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
        Object objSynthesize = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objSynthesize);
                    AudioCapability audioCapability = (AudioCapability) toolContext.get(AudioCapability.INSTANCE.getKEY());
                    if (audioCapability != null && (port = audioCapability.getPort()) != null) {
                        String strStr$default = Args.str$default(args, "text", 0, port.getCapabilities().getMaxChars(), 2, null);
                        Intrinsics.checkNotNull(strStr$default);
                        string = StringsKt.trim((CharSequence) strStr$default).toString();
                        String strStr$default2 = Args.str$default(args, "format", 0, 0, 6, null);
                        if (strStr$default2 == null) {
                            strStr$default2 = "wav";
                        }
                        String lowerCase = strStr$default2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (!port.getCapabilities().getFormats().contains(lowerCase)) {
                            throw new ArgError("format", "this voice model does not produce " + lowerCase);
                        }
                        Double dNumber = args.number("speed");
                        if (dNumber != null) {
                            double dDoubleValue = dNumber.doubleValue();
                            if (0.25d > dDoubleValue || dDoubleValue > 4.0d) {
                                throw new ArgError("speed", "must be between 0.25 and 4.0");
                            }
                            fBoxFloat = Boxing.boxFloat((float) dDoubleValue);
                        } else {
                            fBoxFloat = null;
                        }
                        TtsRequest ttsRequest = new TtsRequest(string, Args.str$default(args, "voice", 0, 0, 6, null), fBoxFloat, lowerCase);
                        anonymousClass2.L$0 = args;
                        anonymousClass2.L$1 = port;
                        anonymousClass2.L$2 = string;
                        anonymousClass2.L$3 = lowerCase;
                        anonymousClass2.label = 1;
                        objSynthesize = port.synthesize(ttsRequest, anonymousClass2);
                        if (objSynthesize == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        args2 = args;
                        audioPort = port;
                        str = lowerCase;
                    }
                    return ToolResultsKt.fail$default("audio_unavailable", "No voice model is configured.", false, 4, null);
                }
                if (i == 1) {
                    str = (String) anonymousClass2.L$3;
                    String str2 = (String) anonymousClass2.L$2;
                    AudioPort audioPort2 = (AudioPort) anonymousClass2.L$1;
                    Args args3 = (Args) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objSynthesize);
                    string = str2;
                    audioPort = audioPort2;
                    args2 = args3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) anonymousClass2.L$1;
                    audioPort = (AudioPort) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objSynthesize);
                }
                final StoredAudio storedAudio = (StoredAudio) objSynthesize;
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.audio.AudioGenerate$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AudioGenerate.execute$lambda$1(audioPort, storedAudio, str, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                TtsResponse ttsResponse = (TtsResponse) objSynthesize;
                String strStr$default3 = Args.str$default(args2, "name", 0, 120, 2, null);
                anonymousClass2.L$0 = audioPort;
                anonymousClass2.L$1 = str;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.label = 2;
                objSynthesize = audioPort.store(ttsResponse, strStr$default3, string, anonymousClass2);
                if (objSynthesize == coroutine_suspended) {
                    return coroutine_suspended;
                }
                final StoredAudio storedAudio2 = (StoredAudio) objSynthesize;
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.cap.audio.AudioGenerate$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AudioGenerate.execute$lambda$1(audioPort, storedAudio2, str, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                return AudioToolsKt.failure(th);
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th2) {
            return AudioToolsKt.failure(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$1(AudioPort audioPort, StoredAudio storedAudio, String str, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, ProviderStore.USE_MODEL, audioPort.getModelName());
        JsonElementBuildersKt.put(okObj, "path", storedAudio.getPath());
        JsonElementBuildersKt.put(okObj, "mime", storedAudio.getMime());
        JsonElementBuildersKt.put(okObj, "bytes", Integer.valueOf(storedAudio.getBytes()));
        JsonElementBuildersKt.put(okObj, "format", str);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        String content;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Object obj = o.get("text");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
            return null;
        }
        return StringsKt.take(content, 200);
    }
}
