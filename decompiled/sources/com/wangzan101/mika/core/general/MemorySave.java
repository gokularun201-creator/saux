package com.wangzan101.mika.core.general;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.learn.memory.Change;
import com.wangzan101.mika.core.learn.memory.MemoryContext;
import com.wangzan101.mika.core.learn.memory.MemoryKind;
import com.wangzan101.mika.core.learn.memory.MemoryRejected;
import com.wangzan101.mika.core.learn.memory.MemorySource;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.RunSpec;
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
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MemoryTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001cJ\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/general/MemorySave;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SAVE_REQUEST", "Lkotlin/text/Regex;", "RECALL_QUESTION", "SAVE_NEGATION", "asksToRemember", "clause", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemorySave implements AgentTool {
    private static final Regex RECALL_QUESTION;
    private static final Regex SAVE_NEGATION;
    private static final Regex SAVE_REQUEST;
    private static final ToolDef def;
    public static final MemorySave INSTANCE = new MemorySave();
    private static final Verb verb = Verb.MemorySave;
    private static final String label = "写入记忆";
    private static final Risk risk = Risk.Read;

    private MemorySave() {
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

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return AgentTool.DefaultImpls.getOffScreen(this);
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

    static {
        String olVar = Prompts.INSTANCE.tool("memory_save", new Pair[0]);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "Optional, up to 8 search words incl. synonyms.");
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "string");
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("items", jsonObjectBuilder2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("memory_save", olVar, MapsKt.mapOf(TuplesKt.to("kind", ToolDefKt.str("fact = about the user, preference = what the user likes, procedure = how the user wants a kind of task done.", CollectionsKt.listOf((Object[]) new String[]{"fact", "preference", "procedure"}))), TuplesKt.to("content", ToolDefKt.str$default("One sentence in the third person, at most 200 characters, e.g. 用户点外卖不要香菜.", null, 2, null)), TuplesKt.to("quote", ToolDefKt.str$default("The user's exact words this is based on.", null, 2, null)), TuplesKt.to("keywords", jsonObjectBuilder.build())), CollectionsKt.listOf((Object[]) new String[]{"kind", "content", "quote"}));
        SAVE_REQUEST = new Regex("[记記](?:住|下|一下|一[条條]|一[笔筆]|[几幾][条條]|到|[进進]|入|[着著]|好|上|吧|[录錄](?:一下|下|到|[进進]|在))|[写寫][入进進到]|存[入进進到下一上吧]|存起[来來]|保存|儲存|[别別]忘|不要忘|(?:加|添加|放|收)[到进進入]\\S{0,8}?(?:记忆|記憶)|\\b(?:remember|memori[sz]e|save|store|note\\s+(?:that|this|it|down)|keep\\s+in\\s+mind|(?:add|write|put|commit)\\b[^,.;!?\\n]{0,40}?\\b(?:to|in|into)\\s+(?:your\\s+|the\\s+|my\\s+)?memor(?:y|ies))\\b", RegexOption.IGNORE_CASE);
        RECALL_QUESTION = new Regex("\\b(?:do|did)\\s+you\\s+(?:still\\s+|even\\s+)?remember\\b|\\bwhat\\s+(?:do|did|can)\\s+you\\s+remember\\b", RegexOption.IGNORE_CASE);
        SAVE_NEGATION = new Regex("(?<![能要用可])(?:不|别|別|勿|无需|無需|无须|無須|禁止)\\s*(?:要|用|再|去|必|该|該|应该|應該|许|許|准|可以|能)?\\s*(?:把[^,，。;；!！?？\\n]{0,12}?)?(?:给我|給我|帮我|幫我|替我)?\\s*(?:[记記](?![得忆憶性])|[写寫][入进進到下]|存(?![在款货貨量储儲])|保存|儲存)|\\b(?:do\\s+not|don'?t|never|no\\s+need\\s+to|not\\s+to|shouldn'?t|should\\s+not|mustn'?t|must\\s+not|won'?t|without)\\s+(?:ever\\s+|actually\\s+|please\\s+|you\\s+)?(?:remember|memori[sz]e|sav(?:e|ing)|stor(?:e|ing)|not(?:e|ing)|keep(?:ing)?|add(?:ing)?|writ(?:e|ing)|put(?:ting)?|commit(?:ting)?)\\b", RegexOption.IGNORE_CASE);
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
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return MemoryToolsKt.memoryOn(ctx);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws Throwable {
        MemoryKind next;
        final boolean z;
        RunProvenance provenance;
        RunOrigin origin;
        String strStr$default = Args.str$default(args, "kind", 0, 0, 6, null);
        Intrinsics.checkNotNull(strStr$default);
        Iterator<MemoryKind> it = MemoryKind.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(next.name(), strStr$default));
        MemoryKind memoryKind = next;
        if (memoryKind == null) {
            throw new ArgError("kind", "must be fact, preference or procedure");
        }
        String strStr$default2 = Args.str$default(args, "content", 0, 200, 2, null);
        Intrinsics.checkNotNull(strStr$default2);
        String strStr$default3 = Args.str$default(args, "quote", 0, 1000, 2, null);
        Intrinsics.checkNotNull(strStr$default3);
        List<String> listStrList = args.strList("keywords", 0, 8, 30);
        if (listStrList == null) {
            listStrList = CollectionsKt.emptyList();
        }
        UserUtterances utterances = toolContext.getConfig().getUtterances();
        Intrinsics.checkNotNull(utterances);
        if (!utterances.containsMemoryQuote(strStr$default3)) {
            return MemoryToolsKt.refused(toolContext, args, "quote_not_from_user", Feedback.INSTANCE.get("memory.quote_not_from_user"));
        }
        MemoryStore memory = toolContext.getConfig().getMemory();
        Intrinsics.checkNotNull(memory);
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(strStr$default2), (Iterable) listStrList);
        if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
            Iterator it2 = listPlus.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (!utterances.unsupportedMemorySpecifics((String) it2.next(), strStr$default3).isEmpty()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            if (!memory.getInferenceAllowed().invoke().booleanValue()) {
                return MemoryToolsKt.refused(toolContext, args, "content_not_from_user", Feedback.INSTANCE.get("memory.content_not_from_user"));
            }
            List<List<String>> listQuotedClauses$core = utterances.quotedClauses$core(strStr$default3);
            if (!(listQuotedClauses$core instanceof Collection) || !listQuotedClauses$core.isEmpty()) {
                Iterator<T> it3 = listQuotedClauses$core.iterator();
                loop1: while (true) {
                    if (it3.hasNext()) {
                        List list = (List) it3.next();
                        MemorySave memorySave = INSTANCE;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it4 = list.iterator();
                            while (it4.hasNext()) {
                                if (memorySave.asksToRemember((String) it4.next())) {
                                    break loop1;
                                }
                            }
                        }
                    }
                }
            }
            return MemoryToolsKt.refused(toolContext, args, "inference_not_requested", Feedback.INSTANCE.get("memory.inference_not_requested"));
        }
        String str = z ? MemoryContext.INFERRED : "user_said";
        String string = StringsKt.trim((CharSequence) strStr$default3).toString();
        String conversationId = toolContext.getConfig().getConversationId();
        long jLongValue = memory.getClock().invoke().longValue();
        RunSpec runSpec = toolContext.getConfig().getRunSpec();
        Object objM7691addBWLJW6A = memory.m7691addBWLJW6A(memoryKind, strStr$default2, listStrList, new MemorySource(str, string, conversationId, jLongValue, (runSpec == null || (provenance = runSpec.getProvenance()) == null || (origin = provenance.getOrigin()) == null) ? null : origin.name()));
        Change.Added added = (Change.Added) (Result.m9755isFailureimpl(objM7691addBWLJW6A) ? null : objM7691addBWLJW6A);
        if (added != null) {
            toolContext.noteSaved(added);
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM7691addBWLJW6A);
        if (thM9752exceptionOrNullimpl == null) {
            final Change.Added added2 = (Change.Added) objM7691addBWLJW6A;
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.MemorySave$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MemorySave.execute$lambda$8$lambda$7(added2, z, (JsonObjectBuilder) obj);
                }
            });
        }
        MemoryRejected memoryRejected = thM9752exceptionOrNullimpl instanceof MemoryRejected ? (MemoryRejected) thM9752exceptionOrNullimpl : null;
        String code = memoryRejected != null ? memoryRejected.getCode() : null;
        if (code == null) {
            throw thM9752exceptionOrNullimpl;
        }
        switch (code.hashCode()) {
            case -994872697:
                if (code.equals("too_long")) {
                    throw new ArgError("content", "must be 1-200 characters");
                }
                throw thM9752exceptionOrNullimpl;
            case -665462704:
                if (code.equals("unavailable")) {
                    return ToolResultsKt.fail("memory_unavailable", Feedback.INSTANCE.get("memory.unavailable"), false);
                }
                throw thM9752exceptionOrNullimpl;
            case 465391254:
                if (code.equals("sensitive")) {
                    return MemoryToolsKt.refused(toolContext, args, "sensitive", Feedback.INSTANCE.get("memory.sensitive"));
                }
                throw thM9752exceptionOrNullimpl;
            case 1418401549:
                if (code.equals("memory_full")) {
                    return ToolResultsKt.fail("memory_full", Feedback.INSTANCE.get("memory.full"), false);
                }
                throw thM9752exceptionOrNullimpl;
            default:
                throw thM9752exceptionOrNullimpl;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$8$lambda$7(Change.Added added, boolean z, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "id", added.getItem().getId());
        JsonElementBuildersKt.put(ok, "kind", added.getItem().getKind().name());
        JsonElementBuildersKt.put(ok, NotificationCompat.CATEGORY_STATUS, added.getItem().getStatus().name());
        if (z) {
            JsonElementBuildersKt.put(ok, MemoryContext.INFERRED, (Boolean) true);
            JsonElementBuildersKt.put(ok, AppsAfterTask.KEY_NOTE, Feedback.INSTANCE.get("memory.saved_as_inferred"));
        }
        return Unit.INSTANCE;
    }

    private final boolean asksToRemember(String clause) {
        String strReplace$default = StringsKt.replace$default(clause, Typography.rightSingleQuote, '\'', false, 4, (Object) null);
        return SAVE_REQUEST.containsMatchIn(RECALL_QUESTION.replace(strReplace$default, StringUtils.SPACE)) && !SAVE_NEGATION.containsMatchIn(strReplace$default);
    }
}
