package com.wangzan101.mika.core.general;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.learn.memory.Change;
import com.wangzan101.mika.core.learn.memory.MemoryContext;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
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
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: MemoryTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002J\u0010\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010 \u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/general/MemoryEdit;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "quotesExactId", "quote", "id", "UPDATE_WORDS", "UPDATE_WORDS_EN", "DELETE_WORDS", "DELETE_WORDS_EN", "NOT", "NOT_EN", "UPDATE_REQUEST", "Lkotlin/text/Regex;", "DELETE_REQUEST", "UPDATE_NEGATION", "DELETE_NEGATION", "HYPOTHETICAL", "ASKING_HOW", "onlyAsking", "message", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryEdit implements AgentTool {
    private static final Regex ASKING_HOW;
    private static final Regex DELETE_NEGATION;
    private static final Regex DELETE_REQUEST;
    private static final String DELETE_WORDS = "删|刪|忘掉|忘记|忘記|去掉|移除|清掉|清除";
    private static final String DELETE_WORDS_EN = "delete|forget|remove|erase|drop";
    private static final Regex HYPOTHETICAL;
    private static final String NOT = "(?<![能要用可])(?:不|别|別|无需|無需|无须|無須|不用|不必|不要|不能|不准|禁止)\\s*(?:要|用|再|去)?\\s*";
    private static final String NOT_EN = "\\b(?:do\\s+not|don't|dont|never|no\\s+need\\s+to)\\s+";
    private static final Regex UPDATE_NEGATION;
    private static final Regex UPDATE_REQUEST;
    private static final String UPDATE_WORDS = "修改|改(?![天日期变變革善观觀口])|更新|更正|编辑|編輯|精简|精簡|缩短|縮短|简化|簡化|压缩|壓縮|合并|合併|整理|重写|重寫|换成|換成|替换|替換|调整|調整|润色|潤色";
    private static final String UPDATE_WORDS_EN = "update|change|edit|correct|rewrite|reword|rephrase|shorten|simplify|merge|replace|trim|tidy";
    private static final ToolDef def;
    public static final MemoryEdit INSTANCE = new MemoryEdit();
    private static final Verb verb = Verb.MemoryEdit;
    private static final String label = "修改记忆";
    private static final Risk risk = Risk.Read;

    private MemoryEdit() {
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
        String olVar = Prompts.INSTANCE.tool("memory_edit", new Pair[0]);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "array");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", "For update: optional replacement search words, up to 8.");
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "string");
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("items", jsonObjectBuilder2.build());
        Unit unit2 = Unit.INSTANCE;
        def = new ToolDef("memory_edit", olVar, MapsKt.mapOf(TuplesKt.to("op", ToolDefKt.str("update = replace content and optionally keywords; delete = forget the entry.", CollectionsKt.listOf((Object[]) new String[]{"update", "delete"}))), TuplesKt.to("id", ToolDefKt.str$default("Exact stable id returned by memory_search. Never guess an id or choose between multiple plausible entries.", null, 2, null)), TuplesKt.to("content", ToolDefKt.str$default("For update: the replacement sentence, at most 200 characters.", null, 2, null)), TuplesKt.to("quote", ToolDefKt.str$default("The current user message explicitly requesting this update or deletion.", null, 2, null)), TuplesKt.to("keywords", jsonObjectBuilder.build())), CollectionsKt.listOf((Object[]) new String[]{"op", "id", "quote"}));
        UPDATE_REQUEST = new Regex("修改|改(?![天日期变變革善观觀口])|更新|更正|编辑|編輯|精简|精簡|缩短|縮短|简化|簡化|压缩|壓縮|合并|合併|整理|重写|重寫|换成|換成|替换|替換|调整|調整|润色|潤色|\\b(?:update|change|edit|correct|rewrite|reword|rephrase|shorten|simplify|merge|replace|trim|tidy)\\b", RegexOption.IGNORE_CASE);
        DELETE_REQUEST = new Regex("删|刪|忘掉|忘记|忘記|去掉|移除|清掉|清除|别记|別記|不要记|不要記|取消记忆|取消記憶|\\b(?:delete|forget|remove|erase|drop)\\b", RegexOption.IGNORE_CASE);
        UPDATE_NEGATION = new Regex("(?<![能要用可])(?:不|别|別|无需|無需|无须|無須|不用|不必|不要|不能|不准|禁止)\\s*(?:要|用|再|去)?\\s*(?:修改|改(?![天日期变變革善观觀口])|更新|更正|编辑|編輯|精简|精簡|缩短|縮短|简化|簡化|压缩|壓縮|合并|合併|整理|重写|重寫|换成|換成|替换|替換|调整|調整|润色|潤色)|\\b(?:do\\s+not|don't|dont|never|no\\s+need\\s+to)\\s+(?:update|change|edit|correct|rewrite|reword|rephrase|shorten|simplify|merge|replace|trim|tidy)\\b", RegexOption.IGNORE_CASE);
        DELETE_NEGATION = new Regex("(?<![能要用可])(?:不|别|別|无需|無需|无须|無須|不用|不必|不要|不能|不准|禁止)\\s*(?:要|用|再|去)?\\s*(?:删|刪|忘掉|忘记|忘記|去掉|移除|清掉|清除)|\\b(?:do\\s+not|don't|dont|never|no\\s+need\\s+to)\\s+(?:delete|forget|remove|erase|drop)\\b", RegexOption.IGNORE_CASE);
        HYPOTHETICAL = new Regex("(?:如果|假如|要是|假设|假設|假使)我(?:说|說|让|讓|叫|要)|\\bif\\s+i\\s+(?:said|asked|told|were\\s+to)\\b", RegexOption.IGNORE_CASE);
        ASKING_HOW = new Regex("你会(?:怎么|怎样|如何)|你會(?:怎麼|怎樣|如何)|会(?:发生什么|怎么样)|會(?:發生什麼|怎麼樣)|\\b(?:what|how)\\s+would\\s+you\\b|\\bwhat\\s+would\\s+happen\\b", RegexOption.IGNORE_CASE);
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

    /* JADX WARN: Code duplicated, block: B:107:0x024e  */
    /* JADX WARN: Code duplicated, block: B:114:0x028e  */
    /* JADX WARN: Code duplicated, block: B:116:0x029a  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:131:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:137:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:140:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:143:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:145:0x0303  */
    /* JADX WARN: Code duplicated, block: B:146:0x0313  */
    /* JADX WARN: Code duplicated, block: B:148:0x031b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0328  */
    /* JADX WARN: Code duplicated, block: B:151:0x0330  */
    /* JADX WARN: Code duplicated, block: B:153:0x0340  */
    /* JADX WARN: Code duplicated, block: B:156:0x0349  */
    /* JADX WARN: Code duplicated, block: B:158:0x0353  */
    /* JADX WARN: Code duplicated, block: B:159:0x0354  */
    /* JADX WARN: Code duplicated, block: B:175:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:? A[LOOP:3: B:37:0x00f8->B:176:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws Throwable {
        String str;
        Pair pair;
        Iterator<T> it;
        List<String> listMemorySearchCandidates;
        Object next;
        String str2;
        String str3;
        String str4;
        Object objM7692forgetIoAF18A;
        Object obj;
        Change change;
        Throwable thM9752exceptionOrNullimpl;
        MemoryRejected memoryRejected;
        String code;
        RunSpec runSpec;
        String strName;
        RunProvenance provenance;
        RunOrigin origin;
        MemorySource source;
        final String strStr$default = Args.str$default(args, "op", 0, 0, 6, null);
        Intrinsics.checkNotNull(strStr$default);
        final String strStr$default2 = Args.str$default(args, "id", 0, 200, 2, null);
        Intrinsics.checkNotNull(strStr$default2);
        String strStr$default3 = Args.str$default(args, "quote", 0, 1000, 2, null);
        Intrinsics.checkNotNull(strStr$default3);
        String strStr$default4 = Args.str$default(args, "content", 0, 200, 2, null);
        List<String> listStrList = args.strList("keywords", 0, 8, 30);
        String str5 = "content";
        if (Intrinsics.areEqual(strStr$default, "update") && strStr$default4 == null) {
            throw new ArgError("content", "required for update");
        }
        UserUtterances utterances = toolContext.getConfig().getUtterances();
        Intrinsics.checkNotNull(utterances);
        List<String> listMatchingCurrentMessages$core = utterances.matchingCurrentMessages$core(strStr$default3);
        if (listMatchingCurrentMessages$core.isEmpty()) {
            return MemoryToolsKt.refused(toolContext, args, "quote_not_from_user", Feedback.INSTANCE.get("memory.edit_quote_not_from_user"));
        }
        if (Intrinsics.areEqual(strStr$default, "update")) {
            str = "must be update or delete";
            pair = TuplesKt.to(UPDATE_REQUEST, UPDATE_NEGATION);
        } else {
            str = "must be update or delete";
            if (!Intrinsics.areEqual(strStr$default, "delete")) {
                throw new ArgError("op", str);
            }
            pair = TuplesKt.to(DELETE_REQUEST, DELETE_NEGATION);
        }
        Regex regex = (Regex) pair.component1();
        Regex regex2 = (Regex) pair.component2();
        String str6 = strStr$default3;
        if (regex.containsMatchIn(str6)) {
            List<String> list = listMatchingCurrentMessages$core;
            boolean z = list instanceof Collection;
            if (z && list.isEmpty()) {
                String str7 = str5;
                if (z) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (onlyAsking((String) it.next())) {
                        }
                    }
                } else {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (onlyAsking((String) it.next())) {
                        }
                    }
                }
                listMemorySearchCandidates = toolContext.memorySearchCandidates();
                if (listMemorySearchCandidates != null) {
                }
                return ToolResultsKt.fail("not_found", Feedback.INSTANCE.get("memory.not_found"), true);
            }
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                String str8 = str5;
                if (!regex2.containsMatchIn((CharSequence) it2.next())) {
                    str5 = str8;
                }
            }
            String str9 = str5;
            if (z || !list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (onlyAsking((String) it.next())) {
                    }
                }
            }
            listMemorySearchCandidates = toolContext.memorySearchCandidates();
            if (listMemorySearchCandidates != null || !listMemorySearchCandidates.contains(strStr$default2)) {
                return ToolResultsKt.fail("not_found", Feedback.INSTANCE.get("memory.not_found"), true);
            }
            String str10 = "memory.ambiguous_target";
            String str11 = "ambiguous_target";
            if (listMemorySearchCandidates.size() > 1 && !quotesExactId(strStr$default3, strStr$default2)) {
                return ToolResultsKt.fail("ambiguous_target", Feedback.INSTANCE.get("memory.ambiguous_target"), false);
            }
            MemoryStore memory = toolContext.getConfig().getMemory();
            Intrinsics.checkNotNull(memory);
            Iterator<T> it3 = memory.getItems().getValue().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.areEqual(((MemoryItem) next).getId(), strStr$default2));
            MemoryItem memoryItem = (MemoryItem) next;
            if (Intrinsics.areEqual(strStr$default, "update")) {
                Intrinsics.checkNotNull(strStr$default4);
                List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(strStr$default4), (Iterable) (listStrList == null ? CollectionsKt.emptyList() : listStrList));
                List<String> listPlus2 = memoryItem != null ? CollectionsKt.plus((Collection) CollectionsKt.listOf(memoryItem.getContent()), (Iterable) memoryItem.getKeywords()) : null;
                if (listPlus2 == null) {
                    listPlus2 = CollectionsKt.emptyList();
                }
                List list2 = listPlus;
                boolean z2 = list2 instanceof Collection;
                if (!z2 || !list2.isEmpty()) {
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        String str12 = str10;
                        if (!utterances.unsupportedEditSpecifics((String) it4.next(), strStr$default3, listPlus2).isEmpty()) {
                            return MemoryToolsKt.refused(toolContext, args, "content_not_from_user", Feedback.INSTANCE.get("memory.edit_content_not_from_user"));
                        }
                        str10 = str12;
                    }
                }
                str2 = str10;
                if (!z2 || !list2.isEmpty()) {
                    Iterator it5 = list2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            if (!utterances.unsupportedSpecifics((String) it5.next(), strStr$default3).isEmpty()) {
                                String type = (memoryItem == null || (source = memoryItem.getSource()) == null) ? null : source.getType();
                                str3 = MemoryContext.INFERRED;
                                if (!Intrinsics.areEqual(type, MemoryContext.INFERRED)) {
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
                str4 = str3;
                if (Intrinsics.areEqual(strStr$default, "update")) {
                    Intrinsics.checkNotNull(strStr$default4);
                    String string = StringsKt.trim((CharSequence) str6).toString();
                    String conversationId = toolContext.getConfig().getConversationId();
                    long jLongValue = memory.getClock().invoke().longValue();
                    runSpec = toolContext.getConfig().getRunSpec();
                    if (runSpec != null || (provenance = runSpec.getProvenance()) == null || (origin = provenance.getOrigin()) == null) {
                        strName = null;
                    } else {
                        strName = origin.name();
                    }
                    objM7692forgetIoAF18A = memory.m7693updateBWLJW6A(strStr$default2, strStr$default4, listStrList, new MemorySource(str4, string, conversationId, jLongValue, strName));
                } else {
                    if (Intrinsics.areEqual(strStr$default, "delete")) {
                        throw new ArgError("op", str);
                    }
                    objM7692forgetIoAF18A = memory.m7692forgetIoAF18A(strStr$default2);
                }
                if (Result.m9755isFailureimpl(objM7692forgetIoAF18A)) {
                    obj = null;
                } else {
                    obj = objM7692forgetIoAF18A;
                }
                change = (Change) obj;
                if (change != null) {
                    toolContext.noteSaved(change);
                }
                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM7692forgetIoAF18A);
                if (thM9752exceptionOrNullimpl == null) {
                    final Change change2 = (Change) objM7692forgetIoAF18A;
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.MemoryEdit$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return MemoryEdit.execute$lambda$9$lambda$8(strStr$default, strStr$default2, change2, (JsonObjectBuilder) obj2);
                        }
                    });
                }
                if (thM9752exceptionOrNullimpl instanceof MemoryRejected) {
                    memoryRejected = (MemoryRejected) thM9752exceptionOrNullimpl;
                } else {
                    memoryRejected = null;
                }
                code = memoryRejected != null ? memoryRejected.getCode() : null;
                if (code != null) {
                    throw thM9752exceptionOrNullimpl;
                }
                switch (code.hashCode()) {
                    case -994872697:
                        if (code.equals("too_long")) {
                            throw new ArgError(str9, "must be 1-200 characters");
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
                    case 929498319:
                        if (code.equals("duplicate_id")) {
                            return ToolResultsKt.fail(str11, Feedback.INSTANCE.get(str2), false);
                        }
                        throw thM9752exceptionOrNullimpl;
                    case 1615526678:
                        if (code.equals("not_found")) {
                            return ToolResultsKt.fail("not_found", Feedback.INSTANCE.get("memory.not_found"), true);
                        }
                        throw thM9752exceptionOrNullimpl;
                    default:
                        throw thM9752exceptionOrNullimpl;
                }
            }
            str2 = "memory.ambiguous_target";
            str11 = "ambiguous_target";
            str3 = "user_said";
            str4 = str3;
            if (Intrinsics.areEqual(strStr$default, "update")) {
                Intrinsics.checkNotNull(strStr$default4);
                String string2 = StringsKt.trim((CharSequence) str6).toString();
                String conversationId2 = toolContext.getConfig().getConversationId();
                long jLongValue2 = memory.getClock().invoke().longValue();
                runSpec = toolContext.getConfig().getRunSpec();
                if (runSpec != null) {
                    strName = null;
                } else {
                    strName = null;
                }
                objM7692forgetIoAF18A = memory.m7693updateBWLJW6A(strStr$default2, strStr$default4, listStrList, new MemorySource(str4, string2, conversationId2, jLongValue2, strName));
            } else {
                if (Intrinsics.areEqual(strStr$default, "delete")) {
                    throw new ArgError("op", str);
                }
                objM7692forgetIoAF18A = memory.m7692forgetIoAF18A(strStr$default2);
            }
            if (Result.m9755isFailureimpl(objM7692forgetIoAF18A)) {
                obj = null;
            } else {
                obj = objM7692forgetIoAF18A;
            }
            change = (Change) obj;
            if (change != null) {
                toolContext.noteSaved(change);
            }
            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM7692forgetIoAF18A);
            if (thM9752exceptionOrNullimpl == null) {
                final Change change3 = (Change) objM7692forgetIoAF18A;
                return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.MemoryEdit$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return MemoryEdit.execute$lambda$9$lambda$8(strStr$default, strStr$default2, change3, (JsonObjectBuilder) obj2);
                    }
                });
            }
            if (thM9752exceptionOrNullimpl instanceof MemoryRejected) {
                memoryRejected = (MemoryRejected) thM9752exceptionOrNullimpl;
            } else {
                memoryRejected = null;
            }
            code = memoryRejected != null ? memoryRejected.getCode() : null;
            if (code != null) {
                throw thM9752exceptionOrNullimpl;
            }
            switch (code.hashCode()) {
                case -994872697:
                    if (code.equals("too_long")) {
                        throw thM9752exceptionOrNullimpl;
                    }
                    throw new ArgError(str9, "must be 1-200 characters");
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
                case 929498319:
                    if (code.equals("duplicate_id")) {
                        return ToolResultsKt.fail(str11, Feedback.INSTANCE.get(str2), false);
                    }
                    throw thM9752exceptionOrNullimpl;
                case 1615526678:
                    if (code.equals("not_found")) {
                        return ToolResultsKt.fail("not_found", Feedback.INSTANCE.get("memory.not_found"), true);
                    }
                    throw thM9752exceptionOrNullimpl;
                default:
                    throw thM9752exceptionOrNullimpl;
            }
        }
        return MemoryToolsKt.refused(toolContext, args, "edit_not_requested", Feedback.INSTANCE.get("memory.edit_not_requested"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$9$lambda$8(String str, String str2, Change change, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "op", str);
        JsonElementBuildersKt.put(ok, "id", str2);
        if (change instanceof Change.Updated) {
            Change.Updated updated = (Change.Updated) change;
            JsonElementBuildersKt.put(ok, "kind", updated.getItem().getKind().name());
            JsonElementBuildersKt.put(ok, NotificationCompat.CATEGORY_STATUS, updated.getItem().getStatus().name());
        } else if (change instanceof Change.Forgot) {
            JsonElementBuildersKt.put(ok, "deleted", (Boolean) true);
        } else {
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final boolean quotesExactId(String quote, String id) {
        return new Regex("(?<![A-Za-z0-9_-])" + Regex.INSTANCE.escape(id) + "(?![A-Za-z0-9_-])").containsMatchIn(quote);
    }

    private final boolean onlyAsking(String message) {
        String str = message;
        return HYPOTHETICAL.containsMatchIn(str) && ASKING_HOW.containsMatchIn(str);
    }
}
