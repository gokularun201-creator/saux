package com.wangzan101.mika.core.learn.skills;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SkillImport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\\\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillImport;", "", "<init>", "()V", "LOCAL_FIELDS", "", "", "shareable", "markdown", "prepare", "Lcom/wangzan101/mika/core/learn/skills/SkillImport$Result;", "raw", "store", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "builtinNames", "", "toolNames", "scriptTool", "runnableScripts", "id", MainScreenWatch.KEY_NOW, "", "Result", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillImport {
    public static final SkillImport INSTANCE = new SkillImport();
    private static final List<String> LOCAL_FIELDS = CollectionsKt.listOf((Object[]) new String[]{"updates", "learned_from", TaskService.EXTRA_SOURCE});

    private SkillImport() {
    }

    /* JADX INFO: compiled from: SkillImport.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillImport$Result;", "", "Ready", "Rejected", "Lcom/wangzan101/mika/core/learn/skills/SkillImport$Result$Ready;", "Lcom/wangzan101/mika/core/learn/skills/SkillImport$Result$Rejected;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Result {

        /* JADX INFO: compiled from: SkillImport.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillImport$Result$Ready;", "Lcom/wangzan101/mika/core/learn/skills/SkillImport$Result;", "id", "", KnowledgeIndex.SKILL, "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;)V", "getId", "()Ljava/lang/String;", "getSkill", "()Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ready implements Result {
            private final String id;
            private final PersonalSkill skill;

            public static /* synthetic */ Ready copy$default(Ready ready, String str, PersonalSkill personalSkill, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = ready.id;
                }
                if ((i & 2) != 0) {
                    personalSkill = ready.skill;
                }
                return ready.copy(str, personalSkill);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final PersonalSkill getSkill() {
                return this.skill;
            }

            public final Ready copy(String id, PersonalSkill skill) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(skill, "skill");
                return new Ready(id, skill);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ready)) {
                    return false;
                }
                Ready ready = (Ready) other;
                return Intrinsics.areEqual(this.id, ready.id) && Intrinsics.areEqual(this.skill, ready.skill);
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + this.skill.hashCode();
            }

            public String toString() {
                return "Ready(id=" + this.id + ", skill=" + this.skill + ")";
            }

            public Ready(String id, PersonalSkill skill) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(skill, "skill");
                this.id = id;
                this.skill = skill;
            }

            public final String getId() {
                return this.id;
            }

            public final PersonalSkill getSkill() {
                return this.skill;
            }
        }

        /* JADX INFO: compiled from: SkillImport.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillImport$Result$Rejected;", "Lcom/wangzan101/mika/core/learn/skills/SkillImport$Result;", "problem", "", "<init>", "(Ljava/lang/String;)V", "getProblem", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Rejected implements Result {
            private final String problem;

            public static /* synthetic */ Rejected copy$default(Rejected rejected, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = rejected.problem;
                }
                return rejected.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getProblem() {
                return this.problem;
            }

            public final Rejected copy(String problem) {
                Intrinsics.checkNotNullParameter(problem, "problem");
                return new Rejected(problem);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Rejected) && Intrinsics.areEqual(this.problem, ((Rejected) other).problem);
            }

            public int hashCode() {
                return this.problem.hashCode();
            }

            public String toString() {
                return "Rejected(problem=" + this.problem + ")";
            }

            public Rejected(String problem) {
                Intrinsics.checkNotNullParameter(problem, "problem");
                this.problem = problem;
            }

            public final String getProblem() {
                return this.problem;
            }
        }
    }

    public final String shareable(String markdown) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        List<String> list = LOCAL_FIELDS;
        String strReplace$default = StringsKt.replace$default(markdown, "\r\n", StringUtils.LF, false, 4, (Object) null);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            strReplace$default = PersonalSkills.INSTANCE.withoutField(strReplace$default, (String) it.next());
        }
        return strReplace$default;
    }

    public final Result prepare(String raw, PersonalSkills store, Set<String> builtinNames, Set<String> toolNames, String scriptTool, Set<String> runnableScripts, String id, long now) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(builtinNames, "builtinNames");
        Intrinsics.checkNotNullParameter(toolNames, "toolNames");
        Intrinsics.checkNotNullParameter(runnableScripts, "runnableScripts");
        Intrinsics.checkNotNullParameter(id, "id");
        if (raw.length() > 8000) {
            return new Result.Rejected("too_long");
        }
        String strWithField = PersonalSkills.INSTANCE.withField(shareable(SkillDrafter.INSTANCE.stripFence(raw)), TaskService.EXTRA_SOURCE, PersonalSkill.SOURCE_IMPORTED);
        String strValidate = SkillDrafter.INSTANCE.validate(strWithField, toolNames, scriptTool, runnableScripts);
        if (strValidate != null) {
            return new Result.Rejected(strValidate);
        }
        Object obj = FrontMatter.INSTANCE.parse(strWithField).getFirst().get("name");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        if (builtinNames.contains(str)) {
            return new Result.Rejected("builtin_name");
        }
        List<PersonalSkill> listPending = store.pending();
        if (!(listPending instanceof Collection) || !listPending.isEmpty()) {
            for (PersonalSkill personalSkill : listPending) {
                if (Intrinsics.areEqual(personalSkill.getName(), str) || Intrinsics.areEqual(personalSkill.getReplacesDraftOf(), str)) {
                    return new Result.Rejected("draft_pending");
                }
            }
        }
        PersonalSkill personalSkill2 = store.get(str);
        return new Result.Ready(id, new PersonalSkill(str, strWithField, SkillStatus.pending, null, personalSkill2 != null ? personalSkill2.getName() : null, now, CollectionsKt.emptyList(), personalSkill2 != null ? PersonalSkills.INSTANCE.fingerprint(personalSkill2.getMarkdown()) : null, PersonalSkill.SOURCE_IMPORTED));
    }
}
