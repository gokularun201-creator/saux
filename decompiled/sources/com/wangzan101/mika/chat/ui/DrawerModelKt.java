package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.PageOrigin;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.Prerequisites;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.TextStyle;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DrawerModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t\u001a2\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001aj\u0010\u0010\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0006\u001aT\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002H\u0000\u001a \u0010&\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u001a \u0010(\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u001a,\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u001a\u000e\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020)\u001a \u0010/\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u001a\u001a\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t012\u0006\u00102\u001a\u000203\"\u000e\u00104\u001a\u000205X\u0082T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"drawerSelectableIds", "", "", "sections", "Lcom/wangzan101/mika/chat/ui/DrawerSections;", "archived", "", "Lcom/wangzan101/mika/chat/ui/DrawerConversation;", "archivedView", "", "drawerSearchCandidates", "Lcom/wangzan101/mika/chat/ConversationSummary;", McpCategory.ALL, "deleted", "filter", "Lcom/wangzan101/mika/chat/ui/SearchArchiveFilter;", "drawerSections", "current", "Lcom/wangzan101/mika/chat/ui/CurrentConversation;", "others", "otherTitle", "Lkotlin/Function1;", "canSwitch", MainScreenWatch.KEY_NOW, "", "zone", "Ljava/time/ZoneId;", "projects", "Lcom/wangzan101/mika/chat/Project;", "drawerEntry", "s", "currentId", "running", "time", "subtitle", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "projectName", "conversationTime", MainScreenWatch.KEY_AT, "archivePeriod", "Lcom/wangzan101/mika/chat/ui/ArchivePeriod;", "archiveGroups", "Lcom/wangzan101/mika/chat/ui/ArchiveGroup;", "rows", "archivePeriodLabel", "period", "archivedAgo", "readiness", "Lkotlin/Pair;", "check", "Lcom/wangzan101/mika/settings/Prerequisites$Check;", "MAX_RECENT", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DrawerModelKt {
    private static final int MAX_RECENT = 50;

    /* JADX INFO: compiled from: DrawerModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SearchArchiveFilter.values().length];
            try {
                iArr[SearchArchiveFilter.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SearchArchiveFilter.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SearchArchiveFilter.Archived.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ArchivePeriod.values().length];
            try {
                iArr2[ArchivePeriod.ThisWeek.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ArchivePeriod.ThisMonth.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ArchivePeriod.Earlier.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final Set<String> drawerSelectableIds(DrawerSections sections, List<DrawerConversation> archived, boolean z) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(archived, "archived");
        if (z) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = archived.iterator();
            while (it.hasNext()) {
                String id = ((DrawerConversation) it.next()).getId();
                if (id != null) {
                    arrayList.add(id);
                }
            }
            return CollectionsKt.toSet(arrayList);
        }
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) sections.getRunning(), (Iterable) sections.getPinned()), (Iterable) sections.getRecent());
        List<DrawerProjectGroup> projects = sections.getProjects();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = projects.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((DrawerProjectGroup) it2.next()).getRows());
        }
        List listPlus2 = CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = listPlus2.iterator();
        while (it3.hasNext()) {
            String id2 = ((DrawerConversation) it3.next()).getId();
            if (id2 != null) {
                arrayList3.add(id2);
            }
        }
        return CollectionsKt.toSet(arrayList3);
    }

    public static final List<ConversationSummary> drawerSearchCandidates(List<ConversationSummary> all, final Set<String> deleted, final SearchArchiveFilter filter) {
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(deleted, "deleted");
        Intrinsics.checkNotNullParameter(filter, "filter");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(all), new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerModelKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DrawerModelKt.drawerSearchCandidates$lambda$3(deleted, (ConversationSummary) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerModelKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DrawerModelKt.drawerSearchCandidates$lambda$4(filter, (ConversationSummary) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerModelKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DrawerModelKt.drawerSearchCandidates$lambda$5((ConversationSummary) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean drawerSearchCandidates$lambda$3(Set set, ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !set.contains(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean drawerSearchCandidates$lambda$4(SearchArchiveFilter searchArchiveFilter, ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i = WhenMappings.$EnumSwitchMapping$0[searchArchiveFilter.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (it.getArchivedAt() != null) {
                return true;
            }
        } else if (it.getArchivedAt() == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationSummary drawerSearchCandidates$lambda$5(ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((511 & 1) != 0 ? it.id : null, (511 & 2) != 0 ? it.title : ChatCopy.INSTANCE.plainTitle(it.getTitle()), (511 & 4) != 0 ? it.updatedAt : 0L, (511 & 8) != 0 ? it.pinnedAt : null, (511 & 16) != 0 ? it.page : null, (511 & 32) != 0 ? it.branchOf : null, (511 & 64) != 0 ? it.archivedAt : null, (511 & 128) != 0 ? it.restoredAt : null, (511 & 256) != 0 ? it.projectId : null, (511 & 512) != 0 ? it.turnCount : 0);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01ba  */
    public static final DrawerSections drawerSections(List<ConversationSummary> all, CurrentConversation current, List<String> others, Function1<? super String, String> otherTitle, boolean z, long j, ZoneId zone, List<Project> projects) {
        String strInvoke;
        String strTr;
        PageOrigin page;
        String strPlainTitle;
        PageOrigin page2;
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(others, "others");
        Intrinsics.checkNotNullParameter(otherTitle, "otherTitle");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(projects, "projects");
        List<ConversationSummary> list = all;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((ConversationSummary) obj).getId(), obj);
        }
        List<Project> list2 = projects;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Project project : list2) {
            Pair pair = TuplesKt.to(project.getId(), project.getName());
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (current.getRunning()) {
            String strDrawerSections$projectOf = drawerSections$projectOf(linkedHashMap, linkedHashMap2, current.getId());
            String id = current.getId();
            String title = current.getTitle();
            if (StringsKt.isBlank(title)) {
                title = UiTextKt.tr(R.string.chat_new, new Object[0]);
            }
            String str = title;
            String subtitle = current.getSubtitle();
            String strDrawerSections$timeOf = drawerSections$timeOf(linkedHashMap, j, zone, current.getId());
            boolean zDrawerSections$pinned = drawerSections$pinned(linkedHashMap, current.getId());
            ConversationSummary conversationSummary = (ConversationSummary) linkedHashMap.get(current.getId());
            String host = (conversationSummary == null || (page2 = conversationSummary.getPage()) == null) ? null : page2.getHost();
            ConversationSummary conversationSummary2 = (ConversationSummary) linkedHashMap.get(current.getId());
            listCreateListBuilder.add(new DrawerConversation(id, str, subtitle, true, true, true, strDrawerSections$timeOf, zDrawerSections$pinned, host, (conversationSummary2 != null ? conversationSummary2.getBranchOf() : null) != null, drawerSections$archived(linkedHashMap, current.getId()), drawerSections$saved(linkedHashMap, current.getId()), null, null, strDrawerSections$projectOf, strDrawerSections$projectOf != null ? (String) linkedHashMap2.get(strDrawerSections$projectOf) : null, 12288, null));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : others) {
            if (!Intrinsics.areEqual((String) obj2, current.getId())) {
                arrayList.add(obj2);
            }
        }
        for (String str2 : CollectionsKt.distinct(arrayList)) {
            ConversationSummary conversationSummary3 = (ConversationSummary) linkedHashMap.get(str2);
            if (conversationSummary3 == null || (strInvoke = conversationSummary3.getTitle()) == null) {
                strInvoke = otherTitle.invoke(str2);
            }
            if (strInvoke == null || (strPlainTitle = ChatCopy.INSTANCE.plainTitle(strInvoke)) == null) {
                strTr = UiTextKt.tr(R.string.drawer_running_task, new Object[0]);
            } else {
                String str3 = strPlainTitle;
                if (StringsKt.isBlank(str3)) {
                    str3 = null;
                }
                strTr = str3;
                if (strTr == null) {
                    strTr = UiTextKt.tr(R.string.drawer_running_task, new Object[0]);
                }
            }
            String str4 = strTr;
            String strDrawerSections$projectOf2 = drawerSections$projectOf(linkedHashMap, linkedHashMap2, str2);
            String strTr2 = UiTextKt.tr(R.string.drawer_running, new Object[0]);
            String strDrawerSections$timeOf2 = drawerSections$timeOf(linkedHashMap, j, zone, str2);
            boolean zDrawerSections$pinned2 = drawerSections$pinned(linkedHashMap, str2);
            ConversationSummary conversationSummary4 = (ConversationSummary) linkedHashMap.get(str2);
            String host2 = (conversationSummary4 == null || (page = conversationSummary4.getPage()) == null) ? null : page.getHost();
            ConversationSummary conversationSummary5 = (ConversationSummary) linkedHashMap.get(str2);
            listCreateListBuilder.add(new DrawerConversation(str2, str4, strTr2, true, false, z, strDrawerSections$timeOf2, zDrawerSections$pinned2, host2, (conversationSummary5 != null ? conversationSummary5.getBranchOf() : null) != null, drawerSections$archived(linkedHashMap, str2), drawerSections$saved(linkedHashMap, str2), null, null, strDrawerSections$projectOf2, strDrawerSections$projectOf2 != null ? (String) linkedHashMap2.get(strDrawerSections$projectOf2) : null, 12288, null));
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listBuild.iterator();
        while (it.hasNext()) {
            String id2 = ((DrawerConversation) it.next()).getId();
            if (id2 != null) {
                arrayList2.add(id2);
            }
        }
        Set set = CollectionsKt.toSet(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            ConversationSummary conversationSummary6 = (ConversationSummary) obj3;
            if (!set.contains(conversationSummary6.getId()) && (conversationSummary6.getArchivedAt() == null || Intrinsics.areEqual(conversationSummary6.getId(), current.getId()))) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : arrayList4) {
            ConversationSummary conversationSummary7 = (ConversationSummary) obj4;
            if (conversationSummary7.getProjectId() != null && linkedHashMap2.containsKey(conversationSummary7.getProjectId())) {
                arrayList5.add(obj4);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj5 : arrayList5) {
            String projectId = ((ConversationSummary) obj5).getProjectId();
            Intrinsics.checkNotNull(projectId);
            Object obj6 = linkedHashMap3.get(projectId);
            if (obj6 == null) {
                obj6 = (List) new ArrayList();
                linkedHashMap3.put(projectId, obj6);
            }
            ((List) obj6).add(obj5);
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Project project2 : list2) {
            List listEmptyList = (List) linkedHashMap3.get(project2.getId());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.chat.ui.DrawerModelKt$drawerSections$lambda$28$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(((ConversationSummary) t2).getPinnedAt() != null), Boolean.valueOf(((ConversationSummary) t).getPinnedAt() != null));
                }
            };
            final Comparator comparator2 = new Comparator() { // from class: com.wangzan101.mika.chat.ui.DrawerModelKt$drawerSections$lambda$28$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    if (iCompare != 0) {
                        return iCompare;
                    }
                    long pinnedAt = ((ConversationSummary) t2).getPinnedAt();
                    if (pinnedAt == null) {
                        pinnedAt = 0L;
                    }
                    Long l = pinnedAt;
                    long pinnedAt2 = ((ConversationSummary) t).getPinnedAt();
                    if (pinnedAt2 == null) {
                        pinnedAt2 = 0L;
                    }
                    return ComparisonsKt.compareValues(l, pinnedAt2);
                }
            };
            List listSortedWith = CollectionsKt.sortedWith(listEmptyList, new Comparator() { // from class: com.wangzan101.mika.chat.ui.DrawerModelKt$drawerSections$lambda$28$$inlined$thenByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator2.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Long.valueOf(((ConversationSummary) t2).getUpdatedAt()), Long.valueOf(((ConversationSummary) t).getUpdatedAt()));
                }
            });
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it2 = listSortedWith.iterator();
            while (it2.hasNext()) {
                ArrayList arrayList8 = arrayList7;
                arrayList8.add(drawerSections$entry(current, z, set, linkedHashMap2, linkedHashMap, j, zone, (ConversationSummary) it2.next()));
                arrayList7 = arrayList8;
                arrayList6 = arrayList6;
                project2 = project2;
                linkedHashMap3 = linkedHashMap3;
                set = set;
            }
            arrayList6.add(new DrawerProjectGroup(project2, arrayList7));
        }
        Set set2 = set;
        ArrayList arrayList9 = arrayList6;
        ArrayList arrayList10 = new ArrayList();
        for (Object obj7 : arrayList4) {
            ConversationSummary conversationSummary8 = (ConversationSummary) obj7;
            if (conversationSummary8.getProjectId() == null || !linkedHashMap2.containsKey(conversationSummary8.getProjectId())) {
                arrayList10.add(obj7);
            }
        }
        ArrayList arrayList11 = arrayList10;
        ArrayList arrayList12 = new ArrayList();
        for (Object obj8 : arrayList11) {
            if (((ConversationSummary) obj8).getPinnedAt() != null) {
                arrayList12.add(obj8);
            }
        }
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList12, new Comparator() { // from class: com.wangzan101.mika.chat.ui.DrawerModelKt$drawerSections$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((ConversationSummary) t2).getPinnedAt(), ((ConversationSummary) t).getPinnedAt());
            }
        });
        ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
        Iterator it3 = listSortedWith2.iterator();
        while (it3.hasNext()) {
            arrayList13.add(drawerSections$entry(current, z, set2, linkedHashMap2, linkedHashMap, j, zone, (ConversationSummary) it3.next()));
        }
        return new DrawerSections(listBuild, SequencesKt.toList(SequencesKt.map(SequencesKt.take(SequencesKt.filter(CollectionsKt.asSequence(arrayList11), new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerModelKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj9) {
                return Boolean.valueOf(DrawerModelKt.drawerSections$lambda$33((ConversationSummary) obj9));
            }
        }), 50), new DrawerModelKt$drawerSections$recent$2(current, z, set2, linkedHashMap2, linkedHashMap, j, zone))), arrayList13, arrayList9);
    }

    private static final String drawerSections$timeOf(Map<String, ConversationSummary> map, long j, ZoneId zoneId, String str) {
        ConversationSummary conversationSummary = map.get(str);
        String strConversationTime = null;
        if (conversationSummary != null) {
            if (conversationSummary.getUpdatedAt() == 0) {
                conversationSummary = null;
            }
            if (conversationSummary != null) {
                strConversationTime = conversationTime(conversationSummary.getUpdatedAt(), j, zoneId);
            }
        }
        return strConversationTime == null ? "" : strConversationTime;
    }

    private static final boolean drawerSections$pinned(Map<String, ConversationSummary> map, String str) {
        ConversationSummary conversationSummary = map.get(str);
        return (conversationSummary != null ? conversationSummary.getPinnedAt() : null) != null;
    }

    private static final boolean drawerSections$archived(Map<String, ConversationSummary> map, String str) {
        ConversationSummary conversationSummary = map.get(str);
        return (conversationSummary != null ? conversationSummary.getArchivedAt() : null) != null;
    }

    private static final boolean drawerSections$saved(Map<String, ConversationSummary> map, String str) {
        ConversationSummary conversationSummary = map.get(str);
        return (conversationSummary == null || conversationSummary.getUpdatedAt() == 0) ? false : true;
    }

    private static final String drawerSections$projectOf(Map<String, ConversationSummary> map, Map<String, String> map2, String str) {
        String projectId;
        ConversationSummary conversationSummary = map.get(str);
        if (conversationSummary == null || (projectId = conversationSummary.getProjectId()) == null || !map2.containsKey(projectId)) {
            return null;
        }
        return projectId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DrawerConversation drawerSections$entry(CurrentConversation currentConversation, boolean z, Set<String> set, Map<String, String> map, Map<String, ConversationSummary> map2, long j, ZoneId zoneId, ConversationSummary conversationSummary) {
        String id = currentConversation.getId();
        boolean zContains = set.contains(conversationSummary.getId());
        String strDrawerSections$timeOf = drawerSections$timeOf(map2, j, zoneId, conversationSummary.getId());
        String projectId = conversationSummary.getProjectId();
        return drawerEntry$default(conversationSummary, id, z, zContains, strDrawerSections$timeOf, null, null, projectId != null ? map.get(projectId) : null, 96, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean drawerSections$lambda$33(ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPinnedAt() == null;
    }

    public static /* synthetic */ DrawerConversation drawerEntry$default(ConversationSummary conversationSummary, String str, boolean z, boolean z2, String str2, String str3, ChatTarget chatTarget, String str4, int i, Object obj) {
        return drawerEntry(conversationSummary, str, z, z2, str2, (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? null : chatTarget, (i & 128) != 0 ? null : str4);
    }

    public static final DrawerConversation drawerEntry(ConversationSummary s, String str, boolean z, boolean z2, String time, String subtitle, ChatTarget chatTarget, String str2) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        boolean zAreEqual = Intrinsics.areEqual(s.getId(), str);
        String id = s.getId();
        String strPlainTitle = ChatCopy.INSTANCE.plainTitle(s.getTitle());
        boolean z3 = z || zAreEqual;
        boolean z4 = s.getPinnedAt() != null;
        PageOrigin page = s.getPage();
        return new DrawerConversation(id, strPlainTitle, subtitle, z2, zAreEqual, z3, time, z4, page != null ? page.getHost() : null, s.getBranchOf() != null, s.getArchivedAt() != null, s.getUpdatedAt() != 0, s.getArchivedAt(), chatTarget, s.getProjectId(), str2);
    }

    public static /* synthetic */ String conversationTime$default(long j, long j2, ZoneId zoneId, int i, Object obj) {
        if ((i & 4) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return conversationTime(j, j2, zoneId);
    }

    public static final String conversationTime(long j, long j2, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        ZonedDateTime zonedDateTimeAtZone = Instant.ofEpochMilli(j).atZone(zone);
        LocalDate localDate = Instant.ofEpochMilli(j2).atZone(zone).toLocalDate();
        LocalDate localDate2 = zonedDateTimeAtZone.toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate2, "toLocalDate(...)");
        long epochDay = localDate.toEpochDay() - localDate2.toEpochDay();
        if (epochDay <= 0) {
            String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(zonedDateTimeAtZone.getHour()), Integer.valueOf(zonedDateTimeAtZone.getMinute())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (epochDay == 1) {
            return UiTextKt.tr(R.string.drawer_yesterday, new Object[0]);
        }
        if (epochDay >= 7) {
            return localDate2.getYear() == localDate.getYear() ? UiTextKt.tr(R.string.date_month_day, Integer.valueOf(localDate2.getMonthValue()), localDate2.getMonth().getDisplayName(TextStyle.SHORT, UiTextKt.uiLocale()), Integer.valueOf(localDate2.getDayOfMonth())) : UiTextKt.tr(R.string.date_year_month_day, Integer.valueOf(localDate2.getYear()), Integer.valueOf(localDate2.getMonthValue()), localDate2.getMonth().getDisplayName(TextStyle.SHORT, UiTextKt.uiLocale()), Integer.valueOf(localDate2.getDayOfMonth()));
        }
        String displayName = zonedDateTimeAtZone.getDayOfWeek().getDisplayName(TextStyle.SHORT, UiTextKt.uiLocale());
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        return displayName;
    }

    public static /* synthetic */ ArchivePeriod archivePeriod$default(long j, long j2, ZoneId zoneId, int i, Object obj) {
        if ((i & 4) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return archivePeriod(j, j2, zoneId);
    }

    public static final ArchivePeriod archivePeriod(long j, long j2, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        LocalDate localDate = Instant.ofEpochMilli(j).atZone(zone).toLocalDate();
        LocalDate localDate2 = Instant.ofEpochMilli(j2).atZone(zone).toLocalDate();
        if (localDate.isBefore(localDate2.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)))) {
            return (localDate.getYear() == localDate2.getYear() && localDate.getMonth() == localDate2.getMonth()) ? ArchivePeriod.ThisMonth : ArchivePeriod.Earlier;
        }
        return ArchivePeriod.ThisWeek;
    }

    public static /* synthetic */ List archiveGroups$default(List list, long j, ZoneId zoneId, int i, Object obj) {
        if ((i & 4) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return archiveGroups(list, j, zoneId);
    }

    public static final List<ArchiveGroup> archiveGroups(List<DrawerConversation> rows, long j, ZoneId zone) {
        ArchivePeriod archivePeriod;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(zone, "zone");
        ArchivePeriod[] archivePeriodArrValues = ArchivePeriod.values();
        ArrayList arrayList = new ArrayList();
        for (ArchivePeriod archivePeriod2 : archivePeriodArrValues) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : rows) {
                Long archivedAt = ((DrawerConversation) obj).getArchivedAt();
                if (archivedAt == null || (archivePeriod = archivePeriod(archivedAt.longValue(), j, zone)) == null) {
                    archivePeriod = ArchivePeriod.Earlier;
                }
                if (archivePeriod == archivePeriod2) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            ArchiveGroup archiveGroup = arrayList3.isEmpty() ? null : new ArchiveGroup(archivePeriod2, arrayList3);
            if (archiveGroup != null) {
                arrayList.add(archiveGroup);
            }
        }
        return arrayList;
    }

    public static final String archivePeriodLabel(ArchivePeriod period) {
        int i;
        Intrinsics.checkNotNullParameter(period, "period");
        int i2 = WhenMappings.$EnumSwitchMapping$1[period.ordinal()];
        if (i2 == 1) {
            i = R.string.drawer_archive_this_week;
        } else if (i2 == 2) {
            i = R.string.drawer_archive_this_month;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.drawer_archive_earlier;
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public static /* synthetic */ String archivedAgo$default(long j, long j2, ZoneId zoneId, int i, Object obj) {
        if ((i & 4) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return archivedAgo(j, j2, zoneId);
    }

    public static final String archivedAgo(long j, long j2, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        int iCoerceAtLeast = (int) RangesKt.coerceAtLeast(Instant.ofEpochMilli(j2).atZone(zone).toLocalDate().toEpochDay() - Instant.ofEpochMilli(j).atZone(zone).toLocalDate().toEpochDay(), 0L);
        if (iCoerceAtLeast == 0) {
            return UiTextKt.tr(R.string.drawer_archived_today, new Object[0]);
        }
        return UiTextKt.trPlural(R.plurals.drawer_archived_days_ago, iCoerceAtLeast, Integer.valueOf(iCoerceAtLeast));
    }

    public static final Pair<String, Boolean> readiness(Prerequisites.Check check) {
        Intrinsics.checkNotNullParameter(check, "check");
        if (check.getCanStartTask()) {
            return !check.getPhoneReady() ? TuplesKt.to(UiTextKt.tr(R.string.drawer_phone_not_ready, new Object[0]), false) : TuplesKt.to(UiTextKt.tr(R.string.all_ready, new Object[0]), true);
        }
        return TuplesKt.to(UiTextKt.tr(R.string.chat_cannot_start, new Object[0]), false);
    }
}
