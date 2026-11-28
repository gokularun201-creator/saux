package com.wangzan101.mika.core.general;

import com.wangzan101.mika.core.learn.memory.ProfileChange;
import com.wangzan101.mika.core.learn.memory.ProfileEntry;
import com.wangzan101.mika.core.learn.memory.ProfileStore;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ProfileEdit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/general/ProfileEdit;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileEdit implements AgentTool {
    public static final ProfileEdit INSTANCE = new ProfileEdit();
    private static final Verb verb = Verb.ProfileEdit;
    private static final Risk risk = Risk.Read;
    private static final ToolDef def = new ToolDef("profile_edit", Prompts.INSTANCE.tool("profile_edit", new Pair[0]), MapsKt.mapOf(TuplesKt.to("op", ToolDefKt.str("add, replace, or delete", CollectionsKt.listOf((Object[]) new String[]{"add", "replace", "delete"}))), TuplesKt.to("text", ToolDefKt.str$default("For add: one sentence. For replace: new text for the matched segment.", null, 2, null)), TuplesKt.to("match", ToolDefKt.str$default("For replace or delete: unique exact segment of an existing profile sentence.", null, 2, null)), TuplesKt.to("quote", ToolDefKt.str$default("User's exact words in this run supporting this change.", null, 2, null))), CollectionsKt.listOf((Object[]) new String[]{"op", "quote"}));

    private ProfileEdit() {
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
        return (ctx.getConfig().getProfile() == null || ctx.getConfig().getUtterances() == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        final ProfileChange profileChangeDelete;
        String strStr$default = Args.str$default(args, "op", 0, 0, 6, null);
        Intrinsics.checkNotNull(strStr$default);
        String strStr$default2 = Args.str$default(args, "quote", 0, 1000, 2, null);
        Intrinsics.checkNotNull(strStr$default2);
        UserUtterances utterances = toolContext.getConfig().getUtterances();
        Intrinsics.checkNotNull(utterances);
        if (!utterances.contains(strStr$default2)) {
            return ToolResultsKt.fail$default("quote_not_from_user", "The quote must be exact user words from this run.", false, 4, null);
        }
        String strStr$default3 = Args.str$default(args, "text", 0, 160, 2, null);
        String strStr$default4 = Args.str$default(args, "match", 0, 160, 2, null);
        if (SetsKt.setOf((Object[]) new String[]{"add", "replace"}).contains(strStr$default) && strStr$default3 == null) {
            throw new ArgError("text", "required");
        }
        if (SetsKt.setOf((Object[]) new String[]{"replace", "delete"}).contains(strStr$default) && strStr$default4 == null) {
            throw new ArgError("match", "required");
        }
        if (strStr$default3 != null && !utterances.unsupportedSpecifics(strStr$default3, strStr$default2).isEmpty()) {
            return ToolResultsKt.fail$default("content_not_from_user", "The new profile text must be supported by the user's words.", false, 4, null);
        }
        ProfileStore profile = toolContext.getConfig().getProfile();
        Intrinsics.checkNotNull(profile);
        int iHashCode = strStr$default.hashCode();
        if (iHashCode == -1335458389) {
            if (strStr$default.equals("delete")) {
                Intrinsics.checkNotNull(strStr$default4);
                profileChangeDelete = profile.delete(strStr$default4);
                if (profileChangeDelete instanceof ProfileChange.Applied) {
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.ProfileEdit$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProfileEdit.execute$lambda$1(profileChangeDelete, (JsonObjectBuilder) obj);
                        }
                    });
                }
                if (!(profileChangeDelete instanceof ProfileChange.Rejected)) {
                    throw new NoWhenBranchMatchedException();
                }
                ProfileChange.Rejected rejected = (ProfileChange.Rejected) profileChangeDelete;
                return ToolResultsKt.fail$default(rejected.getCode(), "Profile change rejected. Existing entries: " + CollectionsKt.joinToString$default(rejected.getExisting(), " | ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.general.ProfileEdit$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProfileEdit.execute$lambda$2((ProfileEntry) obj);
                    }
                }, 30, null), false, 4, null);
            }
            throw new ArgError("op", "must be add, replace or delete");
        }
        if (iHashCode == 96417) {
            if (strStr$default.equals("add")) {
                Intrinsics.checkNotNull(strStr$default3);
                profileChangeDelete = profile.add(strStr$default3);
                if (profileChangeDelete instanceof ProfileChange.Applied) {
                    return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.ProfileEdit$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProfileEdit.execute$lambda$1(profileChangeDelete, (JsonObjectBuilder) obj);
                        }
                    });
                }
                if (!(profileChangeDelete instanceof ProfileChange.Rejected)) {
                    throw new NoWhenBranchMatchedException();
                }
                ProfileChange.Rejected rejected2 = (ProfileChange.Rejected) profileChangeDelete;
                return ToolResultsKt.fail$default(rejected2.getCode(), "Profile change rejected. Existing entries: " + CollectionsKt.joinToString$default(rejected2.getExisting(), " | ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.general.ProfileEdit$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProfileEdit.execute$lambda$2((ProfileEntry) obj);
                    }
                }, 30, null), false, 4, null);
            }
            throw new ArgError("op", "must be add, replace or delete");
        }
        if (iHashCode == 1094496948 && strStr$default.equals("replace")) {
            Intrinsics.checkNotNull(strStr$default4);
            Intrinsics.checkNotNull(strStr$default3);
            profileChangeDelete = profile.replace(strStr$default4, strStr$default3);
            if (profileChangeDelete instanceof ProfileChange.Applied) {
                return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.general.ProfileEdit$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProfileEdit.execute$lambda$1(profileChangeDelete, (JsonObjectBuilder) obj);
                    }
                });
            }
            if (!(profileChangeDelete instanceof ProfileChange.Rejected)) {
                throw new NoWhenBranchMatchedException();
            }
            ProfileChange.Rejected rejected3 = (ProfileChange.Rejected) profileChangeDelete;
            return ToolResultsKt.fail$default(rejected3.getCode(), "Profile change rejected. Existing entries: " + CollectionsKt.joinToString$default(rejected3.getExisting(), " | ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.general.ProfileEdit$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProfileEdit.execute$lambda$2((ProfileEntry) obj);
                }
            }, 30, null), false, 4, null);
        }
        throw new ArgError("op", "must be add, replace or delete");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$1(ProfileChange profileChange, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "applied", (Boolean) true);
        ProfileEntry entry = ((ProfileChange.Applied) profileChange).getEntry();
        if (entry != null) {
            JsonElementBuildersKt.put(ok, "id", entry.getId());
        }
        JsonElementBuildersKt.put(ok, "effective", "next_run");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$2(ProfileEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
