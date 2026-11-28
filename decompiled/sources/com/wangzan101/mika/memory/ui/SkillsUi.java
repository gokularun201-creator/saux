package com.wangzan101.mika.memory.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraft;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeStage;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeTrial;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.SkillRevision;
import com.wangzan101.mika.core.learn.skills.SkillStatus;
import com.wangzan101.mika.i18n.UiTextKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MemoryViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/memory/ui/SkillsUi;", "", "drafts", "", "Lcom/wangzan101/mika/memory/ui/SkillRow;", "installed", "appKnowledge", "Lcom/wangzan101/mika/memory/ui/AppKnowledgeRow;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDrafts", "()Ljava/util/List;", "getInstalled", "getAppKnowledge", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SkillsUi {
    private final List<AppKnowledgeRow> appKnowledge;
    private final List<SkillRow> drafts;
    private final List<SkillRow> installed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public SkillsUi() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SkillsUi copy$default(SkillsUi skillsUi, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = skillsUi.drafts;
        }
        if ((i & 2) != 0) {
            list2 = skillsUi.installed;
        }
        if ((i & 4) != 0) {
            list3 = skillsUi.appKnowledge;
        }
        return skillsUi.copy(list, list2, list3);
    }

    public final List<SkillRow> component1() {
        return this.drafts;
    }

    public final List<SkillRow> component2() {
        return this.installed;
    }

    public final List<AppKnowledgeRow> component3() {
        return this.appKnowledge;
    }

    public final SkillsUi copy(List<SkillRow> drafts, List<SkillRow> installed, List<AppKnowledgeRow> appKnowledge) {
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        Intrinsics.checkNotNullParameter(installed, "installed");
        Intrinsics.checkNotNullParameter(appKnowledge, "appKnowledge");
        return new SkillsUi(drafts, installed, appKnowledge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkillsUi)) {
            return false;
        }
        SkillsUi skillsUi = (SkillsUi) other;
        return Intrinsics.areEqual(this.drafts, skillsUi.drafts) && Intrinsics.areEqual(this.installed, skillsUi.installed) && Intrinsics.areEqual(this.appKnowledge, skillsUi.appKnowledge);
    }

    public int hashCode() {
        return (((this.drafts.hashCode() * 31) + this.installed.hashCode()) * 31) + this.appKnowledge.hashCode();
    }

    public String toString() {
        return "SkillsUi(drafts=" + this.drafts + ", installed=" + this.installed + ", appKnowledge=" + this.appKnowledge + ")";
    }

    public SkillsUi(List<SkillRow> drafts, List<SkillRow> installed, List<AppKnowledgeRow> appKnowledge) {
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        Intrinsics.checkNotNullParameter(installed, "installed");
        Intrinsics.checkNotNullParameter(appKnowledge, "appKnowledge");
        this.drafts = drafts;
        this.installed = installed;
        this.appKnowledge = appKnowledge;
    }

    public /* synthetic */ SkillsUi(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final List<SkillRow> getDrafts() {
        return this.drafts;
    }

    public final List<SkillRow> getInstalled() {
        return this.installed;
    }

    /* JADX INFO: compiled from: MemoryViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rJ\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0002¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/memory/ui/SkillsUi$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/memory/ui/SkillsUi;", "skills", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "appDrafts", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraftStore;", "row", "Lcom/wangzan101/mika/memory/ui/SkillRow;", "id", "", "s", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "changedLines", "", "old", "new", "outcomeLabel", "o", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ SkillsUi of$default(Companion companion, PersonalSkills personalSkills, AppKnowledgeDraftStore appKnowledgeDraftStore, int i, Object obj) {
            if ((i & 2) != 0) {
                appKnowledgeDraftStore = null;
            }
            return companion.of(personalSkills, appKnowledgeDraftStore);
        }

        public final SkillsUi of(PersonalSkills skills, AppKnowledgeDraftStore appDrafts) {
            AppKnowledgeRow appKnowledgeRowCopy$default;
            AppKnowledgeDraft appKnowledgeDraft;
            String markdown;
            PersonalSkill personalSkill;
            Intrinsics.checkNotNullParameter(skills, "skills");
            List<PersonalSkill> list = skills.list();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((PersonalSkill) obj).getName(), obj);
            }
            Map<String, PersonalSkill> mapDrafts = skills.drafts();
            ArrayList arrayList = new ArrayList(mapDrafts.size());
            Iterator<Map.Entry<String, PersonalSkill>> it = mapDrafts.entrySet().iterator();
            while (true) {
                List<String> listChangedLines = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, PersonalSkill> next = it.next();
                String key = next.getKey();
                PersonalSkill value = next.getValue();
                SkillRow skillRowRow$default = row$default(SkillsUi.INSTANCE, key, value, null, 4, null);
                String replacesDraftOf = value.getReplacesDraftOf();
                if (replacesDraftOf != null && (personalSkill = (PersonalSkill) linkedHashMap.get(replacesDraftOf)) != null) {
                    listChangedLines = SkillsUi.INSTANCE.changedLines(personalSkill.getMarkdown(), value.getMarkdown());
                }
                arrayList.add(skillRowRow$default.copy((3583 & 1) != 0 ? skillRowRow$default.id : null, (3583 & 2) != 0 ? skillRowRow$default.name : null, (3583 & 4) != 0 ? skillRowRow$default.display : null, (3583 & 8) != 0 ? skillRowRow$default.description : null, (3583 & 16) != 0 ? skillRowRow$default.markdown : null, (3583 & 32) != 0 ? skillRowRow$default.suspended : false, (3583 & 64) != 0 ? skillRowRow$default.trial : false, (3583 & 128) != 0 ? skillRowRow$default.canRestore : false, (3583 & 256) != 0 ? skillRowRow$default.recent : null, (3583 & 512) != 0 ? skillRowRow$default.changedLines : listChangedLines == null ? CollectionsKt.emptyList() : listChangedLines, (3583 & 1024) != 0 ? skillRowRow$default.userCreated : false, (3583 & 2048) != 0 ? skillRowRow$default.imported : false));
            }
            ArrayList arrayList2 = arrayList;
            List<AppKnowledgeDraft> listAll = appDrafts != null ? appDrafts.all() : null;
            if (listAll == null) {
                listAll = CollectionsKt.emptyList();
            }
            List<AppKnowledgeDraft> list2 = listAll;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            for (Object obj2 : list2) {
                linkedHashMap2.put(((AppKnowledgeDraft) obj2).getId(), obj2);
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list2) {
                if (((AppKnowledgeDraft) obj3).getStage() != AppKnowledgeStage.Archived) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList<AppKnowledgeDraft> arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            for (AppKnowledgeDraft appKnowledgeDraft2 : arrayList4) {
                String id = appKnowledgeDraft2.getId();
                String display = appKnowledgeDraft2.getDisplay();
                if (StringsKt.isBlank(display)) {
                    display = appKnowledgeDraft2.getAppName();
                }
                AppKnowledgeRow appKnowledgeRow = new AppKnowledgeRow(id, display, appKnowledgeDraft2.getMarkdown(), appKnowledgeDraft2.getStage(), false, null, false, 112, null);
                if (appKnowledgeDraft2.getStage() != AppKnowledgeStage.Draft) {
                    AppKnowledgeDraft appKnowledgeDraftInUse = AppKnowledgeTrial.INSTANCE.inUse(listAll, appKnowledgeDraft2.getAppName());
                    appKnowledgeRowCopy$default = AppKnowledgeRow.copy$default(appKnowledgeRow, null, null, null, null, false, null, !Intrinsics.areEqual(appKnowledgeDraftInUse != null ? appKnowledgeDraftInUse.getId() : null, appKnowledgeDraft2.getId()), 63, null);
                } else {
                    boolean z = appKnowledgeDraft2.getRevises() != null;
                    Companion companion = SkillsUi.INSTANCE;
                    String revises = appKnowledgeDraft2.getRevises();
                    String strFacts = (revises == null || (appKnowledgeDraft = (AppKnowledgeDraft) linkedHashMap2.get(revises)) == null || (markdown = appKnowledgeDraft.getMarkdown()) == null) ? null : AppKnowledgeDrafter.INSTANCE.facts(markdown);
                    if (strFacts == null) {
                        strFacts = "";
                    }
                    appKnowledgeRowCopy$default = AppKnowledgeRow.copy$default(appKnowledgeRow, null, null, null, null, z, companion.changedLines(strFacts, appKnowledgeDraft2.getMarkdown()), false, 79, null);
                }
                arrayList5.add(appKnowledgeRowCopy$default);
            }
            ArrayList arrayList6 = arrayList5;
            List<PersonalSkill> listSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.wangzan101.mika.memory.ui.SkillsUi$Companion$of$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(((PersonalSkill) t).getStatus() == SkillStatus.suspended), Boolean.valueOf(((PersonalSkill) t2).getStatus() == SkillStatus.suspended));
                }
            });
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            for (PersonalSkill personalSkill2 : listSortedWith) {
                arrayList7.add(SkillsUi.INSTANCE.row(personalSkill2.getName(), personalSkill2, skills));
            }
            return new SkillsUi(arrayList2, arrayList7, arrayList6);
        }

        static /* synthetic */ SkillRow row$default(Companion companion, String str, PersonalSkill personalSkill, PersonalSkills personalSkills, int i, Object obj) {
            if ((i & 4) != 0) {
                personalSkills = null;
            }
            return companion.row(str, personalSkill, personalSkills);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0034  */
        private final SkillRow row(String id, PersonalSkill s, PersonalSkills skills) {
            List<SkillRevision> listRevisions;
            Map<String, Object> first = FrontMatter.INSTANCE.parse(s.getMarkdown()).getFirst();
            String name = s.getName();
            Object obj = first.get("display");
            String name2 = obj instanceof String ? (String) obj : null;
            if (name2 == null) {
                name2 = s.getName();
            } else {
                if (StringsKt.isBlank(name2)) {
                    name2 = null;
                }
                if (name2 == null) {
                    name2 = s.getName();
                }
            }
            String str = name2;
            Object obj2 = first.get("description");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            String str3 = str2 == null ? "" : str2;
            String markdown = s.getMarkdown();
            boolean z = s.getStatus() == SkillStatus.suspended;
            boolean z2 = s.getStatus() == SkillStatus.trial;
            boolean z3 = (skills == null || (listRevisions = skills.revisions(s.getName())) == null || !(listRevisions.isEmpty() ^ true)) ? false : true;
            List listTakeLast = CollectionsKt.takeLast(s.getOutcomes(), 3);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10));
            Iterator it = listTakeLast.iterator();
            while (it.hasNext()) {
                arrayList.add(outcomeLabel((String) it.next()));
            }
            return new SkillRow(id, name, str, str3, markdown, z, z2, z3, arrayList, null, s.getCreatedByUser(), s.getImported(), 512, null);
        }

        public final List<String> changedLines(String old, String str) {
            Intrinsics.checkNotNullParameter(old, "old");
            Intrinsics.checkNotNullParameter(str, "new");
            List<String> listLines = StringsKt.lines(old);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
            Iterator<T> it = listLines.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trimEnd((CharSequence) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            List<String> listLines2 = StringsKt.lines(str);
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines2, 10));
            Iterator<T> it2 = listLines2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(StringsKt.trimEnd((CharSequence) it2.next()).toString());
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : arrayList4) {
                if (!StringsKt.isBlank((String) obj2)) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : arrayList6) {
                if (!arrayList3.contains((String) obj3)) {
                    arrayList7.add(obj3);
                }
            }
            ArrayList arrayList8 = arrayList7;
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
            Iterator it3 = arrayList8.iterator();
            while (it3.hasNext()) {
                arrayList9.add("+ " + ((String) it3.next()));
            }
            ArrayList arrayList10 = arrayList9;
            ArrayList arrayList11 = new ArrayList();
            for (Object obj4 : arrayList3) {
                if (!arrayList6.contains((String) obj4)) {
                    arrayList11.add(obj4);
                }
            }
            ArrayList arrayList12 = arrayList11;
            ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList12, 10));
            Iterator it4 = arrayList12.iterator();
            while (it4.hasNext()) {
                arrayList13.add("- " + ((String) it4.next()));
            }
            return CollectionsKt.plus((Collection) arrayList10, (Iterable) arrayList13);
        }

        private final String outcomeLabel(String o) {
            int iHashCode = o.hashCode();
            if (iHashCode != -1994383672) {
                if (iHashCode != -468155295) {
                    if (iHashCode == 1822848967 && o.equals("verifier_rejected")) {
                        return UiTextKt.tr(R.string.verify_returned, new Object[0]);
                    }
                } else if (o.equals("unverified")) {
                    return UiTextKt.tr(R.string.verify_unverified, new Object[0]);
                }
            } else if (o.equals("verified")) {
                return UiTextKt.tr(R.string.verify_passed, new Object[0]);
            }
            return UiTextKt.tr(R.string.capsule_failed, new Object[0]);
        }
    }

    public final List<AppKnowledgeRow> getAppKnowledge() {
        return this.appKnowledge;
    }
}
