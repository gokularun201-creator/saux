package com.wangzan101.mika.core.general;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.agent.BatchRunnerKt;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import com.wangzan101.mika.core.learn.memory.SensitiveFilter;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.SkillDrafter;
import com.wangzan101.mika.core.learn.skills.SkillStatus;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SkillSave.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/general/SkillSave;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "problemText", "problem", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillSave implements AgentTool {
    public static final SkillSave INSTANCE = new SkillSave();
    private static final Verb verb = Verb.SkillSave;
    private static final String label = "保存技能";
    private static final Risk risk = Risk.Read;
    private static final ToolDef def = new ToolDef("skill_save", Prompts.INSTANCE.tool("skill_save", new Pair[0]), MapsKt.mapOf(TuplesKt.to("markdown", ToolDefKt.str$default("The whole skill document: front matter (name, display, description, aliases) and the five sections, at most 4000 characters.", null, 2, null)), TuplesKt.to("quote", ToolDefKt.str$default("The user's exact words from this task asking for this skill to be created or changed.", null, 2, null)), TuplesKt.to("version", ToolDefKt.str$default("Only when changing an existing personal skill: the version skill_read returned for it.", null, 2, null))), CollectionsKt.listOf((Object[]) new String[]{"markdown", "quote"}));

    private SkillSave() {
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
        return (ctx.getConfig().getPersonalSkills() == null || ctx.getConfig().getSkills() == null || ctx.getConfig().getUtterances() == null) ? false : true;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        String strStr$default = Args.str$default(args, "markdown", 0, 8000, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        String strStr$default2 = Args.str$default(args, "quote", 0, 1000, 2, null);
        Intrinsics.checkNotNull(strStr$default2);
        String strStr$default3 = Args.str$default(args, "version", 0, 64, 2, null);
        String string = strStr$default3 != null ? StringsKt.trim((CharSequence) strStr$default3).toString() : null;
        PersonalSkills personalSkills = toolContext.getConfig().getPersonalSkills();
        Intrinsics.checkNotNull(personalSkills);
        GuideCatalog skills = toolContext.getConfig().getSkills();
        Intrinsics.checkNotNull(skills);
        UserUtterances utterances = toolContext.getConfig().getUtterances();
        Intrinsics.checkNotNull(utterances);
        if (!utterances.contains(strStr$default2)) {
            return ToolResultsKt.fail$default("quote_not_from_user", Feedback.INSTANCE.get("skill.quote_not_from_user"), false, 4, null);
        }
        if (SensitiveFilter.INSTANCE.hit(strStr$default) != null) {
            return ToolResultsKt.fail("sensitive", Feedback.INSTANCE.get("skill.sensitive"), false);
        }
        PersonalSkills.Companion companion = PersonalSkills.INSTANCE;
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"updates", "learned_from"});
        String strReplace$default = StringsKt.replace$default(SkillDrafter.INSTANCE.stripFence(strStr$default), "\r\n", StringUtils.LF, false, 4, (Object) null);
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            strReplace$default = PersonalSkills.INSTANCE.withoutField(strReplace$default, (String) it.next());
        }
        String strWithField = companion.withField(strReplace$default, TaskService.EXTRA_SOURCE, "user");
        String strValidate = SkillDrafter.INSTANCE.validate(strWithField, SetsKt.plus(toolContext.getTools().getNames(), BatchRunnerKt.DO_STEPS_TOOL), ToolIndex.nameOf$default(toolContext.getTools(), Verb.RunBundledScript, null, 2, null), skills.runnableScripts());
        if (strValidate != null) {
            return ToolResultsKt.fail$default(strValidate, INSTANCE.problemText(strValidate), false, 4, null);
        }
        Object obj = FrontMatter.INSTANCE.parse(strWithField).getFirst().get("name");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        final String str = (String) obj;
        List<GuideInfo> items = skills.getItems();
        if (!(items instanceof Collection) || !items.isEmpty()) {
            for (GuideInfo guideInfo : items) {
                if (!Intrinsics.areEqual(guideInfo.getKind(), GuideCatalogKt.PERSONAL_KIND) && Intrinsics.areEqual(guideInfo.getName(), str)) {
                    return ToolResultsKt.fail$default("builtin_name", Feedback.INSTANCE.format("skill.builtin_name", TuplesKt.to("name", str)), false, 4, null);
                }
            }
        }
        List<PersonalSkill> listPending = personalSkills.pending();
        if (!(listPending instanceof Collection) || !listPending.isEmpty()) {
            Iterator<T> it2 = listPending.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((PersonalSkill) it2.next()).getName(), str)) {
                    return ToolResultsKt.fail$default("draft_pending", Feedback.INSTANCE.format("skill.draft_pending", TuplesKt.to("name", str)), false, 4, null);
                }
            }
        }
        final PersonalSkill personalSkill = personalSkills.get(str);
        if (personalSkill != null) {
            String strVersion = PersonalSkills.INSTANCE.version(personalSkill.getMarkdown());
            if (string == null) {
                return ToolResultsKt.fail$default("exists", Feedback.INSTANCE.format("skill.exists", TuplesKt.to("name", str)), false, 4, null);
            }
            if (!Intrinsics.areEqual(string, strVersion)) {
                return ToolResultsKt.fail$default("changed_since_read", Feedback.INSTANCE.format("skill.changed_since_read", TuplesKt.to("name", str)), false, 4, null);
            }
        }
        try {
            personalSkills.put(new PersonalSkill(str, strWithField, SkillStatus.trial, personalSkill != null ? personalSkill.getLearnedFrom() : null, null, personalSkill != null ? personalSkill.getCreatedAt() : System.currentTimeMillis(), CollectionsKt.emptyList(), null, "user", 128, null));
            final PersonalSkill personalSkill2 = personalSkills.get(str);
            if (!Intrinsics.areEqual(personalSkill2 != null ? personalSkill2.getMarkdown() : null, strWithField)) {
                return ToolResultsKt.fail("save_failed", Feedback.INSTANCE.get("skill.save_failed"), false);
            }
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.SkillSave$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SkillSave.execute$lambda$4(str, personalSkill, personalSkill2, (JsonObjectBuilder) obj2);
                }
            });
        } catch (Exception unused) {
            return ToolResultsKt.fail("save_failed", Feedback.INSTANCE.get("skill.save_failed"), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$4(String str, PersonalSkill personalSkill, PersonalSkill personalSkill2, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "name", str);
        JsonElementBuildersKt.put(ok, "action", personalSkill != null ? "updated" : "created");
        JsonElementBuildersKt.put(ok, NotificationCompat.CATEGORY_STATUS, personalSkill2.getStatus().name());
        JsonElementBuildersKt.put(ok, "version", PersonalSkills.INSTANCE.version(personalSkill2.getMarkdown()));
        JsonElementBuildersKt.put(ok, AppsAfterTask.KEY_NOTE, Feedback.INSTANCE.get("skill.saved"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String problemText(String problem) {
        switch (problem.hashCode()) {
            case -1319267219:
                if (problem.equals("unknown_tool")) {
                    return Feedback.INSTANCE.get("skill.unknown_tool");
                }
                break;
            case -1244365708:
                if (problem.equals("unrunnable_script")) {
                    return Feedback.INSTANCE.get("skill.unrunnable_script");
                }
                break;
            case -994872697:
                if (problem.equals("too_long")) {
                    return Feedback.INSTANCE.format("skill.too_long", TuplesKt.to("max", 4000));
                }
                break;
            case 358316707:
                if (problem.equals("missing_description")) {
                    return Feedback.INSTANCE.get("skill.missing_description");
                }
                break;
            case 527033299:
                if (problem.equals("invalid_name")) {
                    return Feedback.INSTANCE.get("skill.invalid_name");
                }
                break;
            case 854647052:
                if (problem.equals("missing_section")) {
                    return Feedback.INSTANCE.format("skill.missing_section", TuplesKt.to("sections", CollectionsKt.joinToString$default(SkillDrafter.INSTANCE.getSECTIONS(), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.general.SkillSave$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SkillSave.problemText$lambda$5((String) obj);
                        }
                    }, 30, null)));
                }
                break;
        }
        return Feedback.INSTANCE.get("skill.sensitive");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence problemText$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "## " + it;
    }
}
