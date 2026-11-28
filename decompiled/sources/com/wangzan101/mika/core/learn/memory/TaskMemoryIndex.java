package com.wangzan101.mika.core.learn.memory;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TaskMemoryIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/TaskMemoryIndex;", "", "items", "", "Lcom/wangzan101/mika/core/learn/memory/TaskMemory;", "<init>", "(Ljava/util/List;)V", "search", SearchIntents.EXTRA_QUERY, "", KnowledgeIndex.APP, "since", "", "limit", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;I)Ljava/util/List;", "Hit", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskMemoryIndex {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<TaskMemory> items;

    public TaskMemoryIndex(List<TaskMemory> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    /* JADX INFO: compiled from: TaskMemoryIndex.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\fHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/TaskMemoryIndex$Hit;", "", "id", "", TaskService.EXTRA_GOAL, "conclusion", "apps", "", "sites", "createdAt", "", "steps", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;JI)V", "getId", "()Ljava/lang/String;", "getGoal", "getConclusion", "getApps", "()Ljava/util/List;", "getSites", "getCreatedAt", "()J", "getSteps", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Hit {
        private final List<String> apps;
        private final String conclusion;
        private final long createdAt;
        private final String goal;
        private final String id;
        private final List<String> sites;
        private final int steps;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGoal() {
            return this.goal;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getConclusion() {
            return this.conclusion;
        }

        public final List<String> component4() {
            return this.apps;
        }

        public final List<String> component5() {
            return this.sites;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getSteps() {
            return this.steps;
        }

        public final Hit copy(String id, String goal, String conclusion, List<String> apps, List<String> sites, long createdAt, int steps) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(conclusion, "conclusion");
            Intrinsics.checkNotNullParameter(apps, "apps");
            Intrinsics.checkNotNullParameter(sites, "sites");
            return new Hit(id, goal, conclusion, apps, sites, createdAt, steps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hit)) {
                return false;
            }
            Hit hit = (Hit) other;
            return Intrinsics.areEqual(this.id, hit.id) && Intrinsics.areEqual(this.goal, hit.goal) && Intrinsics.areEqual(this.conclusion, hit.conclusion) && Intrinsics.areEqual(this.apps, hit.apps) && Intrinsics.areEqual(this.sites, hit.sites) && this.createdAt == hit.createdAt && this.steps == hit.steps;
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.goal.hashCode()) * 31) + this.conclusion.hashCode()) * 31) + this.apps.hashCode()) * 31) + this.sites.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Integer.hashCode(this.steps);
        }

        public String toString() {
            return "Hit(id=" + this.id + ", goal=" + this.goal + ", conclusion=" + this.conclusion + ", apps=" + this.apps + ", sites=" + this.sites + ", createdAt=" + this.createdAt + ", steps=" + this.steps + ")";
        }

        public Hit(String id, String goal, String conclusion, List<String> apps, List<String> sites, long j, int i) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(goal, "goal");
            Intrinsics.checkNotNullParameter(conclusion, "conclusion");
            Intrinsics.checkNotNullParameter(apps, "apps");
            Intrinsics.checkNotNullParameter(sites, "sites");
            this.id = id;
            this.goal = goal;
            this.conclusion = conclusion;
            this.apps = apps;
            this.sites = sites;
            this.createdAt = j;
            this.steps = i;
        }

        public final String getId() {
            return this.id;
        }

        public final String getGoal() {
            return this.goal;
        }

        public final String getConclusion() {
            return this.conclusion;
        }

        public final List<String> getApps() {
            return this.apps;
        }

        public final List<String> getSites() {
            return this.sites;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final int getSteps() {
            return this.steps;
        }
    }

    public final List<TaskMemory> search(String query, String app, final Long since, int limit) {
        String string;
        Intrinsics.checkNotNullParameter(query, "query");
        final String string2 = StringsKt.trim((CharSequence) query).toString();
        final String str = null;
        if (app != null && (string = StringsKt.trim((CharSequence) app).toString()) != null && string.length() > 0) {
            str = string;
        }
        return SequencesKt.toList(SequencesKt.take(SequencesKt.sortedWith(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(this.items), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.TaskMemoryIndex$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskMemoryIndex.search$lambda$1(since, (TaskMemory) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.TaskMemoryIndex$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskMemoryIndex.search$lambda$2(str, (TaskMemory) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.TaskMemoryIndex$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TaskMemoryIndex.search$lambda$4(string2, (TaskMemory) obj));
            }
        }), new Comparator() { // from class: com.wangzan101.mika.core.learn.memory.TaskMemoryIndex$search$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((TaskMemory) t2).getCreatedAt()), Long.valueOf(((TaskMemory) t).getCreatedAt()));
            }
        }), limit));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean search$lambda$1(Long l, TaskMemory it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return l == null || it.getCreatedAt() >= l.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean search$lambda$2(String str, TaskMemory it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return str == null || it.getApps().contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean search$lambda$4(String str, TaskMemory it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str2 = str;
        if (str2.length() == 0 || StringsKt.contains((CharSequence) it.getGoal(), (CharSequence) str2, true) || StringsKt.contains((CharSequence) it.getConclusion(), (CharSequence) str2, true)) {
            return true;
        }
        List<TaskMemoryStep> steps = it.getSteps();
        if (!(steps instanceof Collection) || !steps.isEmpty()) {
            Iterator<T> it2 = steps.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains((CharSequence) ((TaskMemoryStep) it2.next()).getLabel(), (CharSequence) str2, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: TaskMemoryIndex.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/TaskMemoryIndex$Companion;", "", "<init>", "()V", "hit", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryIndex$Hit;", "m", "Lcom/wangzan101/mika/core/learn/memory/TaskMemory;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Hit hit(TaskMemory m) {
            Intrinsics.checkNotNullParameter(m, "m");
            return new Hit(m.getId(), m.getGoal(), m.getConclusion(), m.getApps(), m.getSites(), m.getCreatedAt(), m.getSteps().size());
        }
    }
}
