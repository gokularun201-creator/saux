package com.wangzan101.mika.core.learn.knowledge;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.cap.phone.a11y.SystemPickers;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.PluginSkills;
import com.wangzan101.mika.core.learn.skills.PluginSkillsKt;
import com.wangzan101.mika.core.learn.skills.SkillStatus;
import com.wangzan101.mika.core.learn.teach.TeachSkill;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: GuideCatalog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 D2\u00020\u0001:\u0002CDBM\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005H\u0002J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bJF\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00052\u0006\u0010\u001c\u001a\u00020\u000b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\"J\u001e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u00132\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0002J6\u0010&\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020\u000b2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\"J\u0018\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u000bH\u0002J \u0010-\u001a\u00020'2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0002J\u0010\u0010.\u001a\u0004\u0018\u00010\u000b2\u0006\u0010+\u001a\u00020\u0013J\u001a\u0010/\u001a\u0004\u0018\u00010\u000b2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u000bH\u0002J\u000e\u00100\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0013J\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020302J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0\"J\u0006\u00105\u001a\u00020\u0018J\u0014\u00106\u001a\b\u0012\u0004\u0012\u0002070\u00052\u0006\u00108\u001a\u00020\u000bJ\u0010\u00109\u001a\u0004\u0018\u00010\u000b2\u0006\u00108\u001a\u00020\u000bJ\u0010\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010\u0019\u001a\u00020\u000bJ\u0010\u0010<\u001a\u0004\u0018\u00010\u000b2\u0006\u0010=\u001a\u00020\u000bJ\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005J\u0012\u0010?\u001a\u0004\u0018\u0001032\u0006\u0010@\u001a\u00020\u000bH\u0002J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011¨\u0006E"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "", "loader", "Ljava/lang/ClassLoader;", "rows", "", "Lcom/wangzan101/mika/core/learn/knowledge/IndexEntry;", GuideCatalogKt.PERSONAL_KIND, "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "rewrite", "Lkotlin/Function1;", "", "plugins", "Lcom/wangzan101/mika/core/learn/skills/PluginSkills;", "<init>", "(Ljava/lang/ClassLoader;Ljava/util/List;Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/learn/skills/PluginSkills;)V", "getRows$core", "()Ljava/util/List;", "bundledItems", "Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;", "items", "getItems", "pluginEntries", "hasRoute", "", "name", "route", "find", SearchIntents.EXTRA_QUERY, "kind", "limit", "", "minScore", "among", "", "score", "s", "tokens", "view", "Lcom/wangzan101/mika/core/learn/knowledge/GuideView;", "file", AppsAfterTask.KEY_NOTE, "viewPersonal", "info", "path", "viewPlugin", "fullText", "read", "scriptSource", "scriptFiles", "", "", "runnableScripts", "hasSiteCommands", "siteCommands", "Lcom/wangzan101/mika/core/learn/knowledge/SiteCommand;", "host", "sitePace", "skillPlaces", "Lcom/wangzan101/mika/core/learn/knowledge/SkillPlaces;", "appPace", "packageName", "carefulApps", "resource", "rel", "personalEntries", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog$PersonalEntry;", "PersonalEntry", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GuideCatalog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<GuideInfo> bundledItems;
    private final ClassLoader loader;
    private final PersonalSkills personal;
    private final PluginSkills plugins;
    private final Function1<String, String> rewrite;
    private final List<IndexEntry> rows;

    public /* synthetic */ GuideCatalog(ClassLoader classLoader, List list, PersonalSkills personalSkills, Function1 function1, PluginSkills pluginSkills, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, list, personalSkills, function1, pluginSkills);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private GuideCatalog(ClassLoader classLoader, List<IndexEntry> list, PersonalSkills personalSkills, Function1<? super String, String> function1, PluginSkills pluginSkills) {
        this.loader = classLoader;
        this.rows = list;
        this.personal = personalSkills;
        this.rewrite = function1;
        this.plugins = pluginSkills;
        List<IndexEntry> list2 = list;
        Companion companion = INSTANCE;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.info((IndexEntry) it.next()));
        }
        this.bundledItems = arrayList;
    }

    public final List<IndexEntry> getRows$core() {
        return this.rows;
    }

    /* synthetic */ GuideCatalog(ClassLoader classLoader, List list, PersonalSkills personalSkills, Function1 function1, PluginSkills pluginSkills, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, list, (i & 4) != 0 ? null : personalSkills, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.GuideCatalog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GuideCatalog._init_$lambda$0((String) obj);
            }
        } : function1, (i & 16) != 0 ? null : pluginSkills);
    }

    public final List<GuideInfo> getItems() {
        List<PersonalEntry> listPersonalEntries = personalEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPersonalEntries, 10));
        Iterator<T> it = listPersonalEntries.iterator();
        while (it.hasNext()) {
            arrayList.add(((PersonalEntry) it.next()).getInfo());
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((GuideInfo) it2.next()).getName());
        }
        Set set = CollectionsKt.toSet(arrayList4);
        List<GuideInfo> list = this.bundledItems;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : list) {
            if (!set.contains(((GuideInfo) obj).getName())) {
                arrayList5.add(obj);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
        Iterator it3 = arrayList6.iterator();
        while (it3.hasNext()) {
            arrayList7.add(((GuideInfo) it3.next()).getName());
        }
        Set setPlus = SetsKt.plus(set, (Iterable) arrayList7);
        ArrayList arrayList8 = arrayList2;
        List<GuideInfo> listPluginEntries = pluginEntries();
        ArrayList arrayList9 = new ArrayList();
        for (Object obj2 : listPluginEntries) {
            if (!setPlus.contains(((GuideInfo) obj2).getName())) {
                arrayList9.add(obj2);
            }
        }
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList8, (Iterable) arrayList9), (Iterable) arrayList6);
    }

    private final List<GuideInfo> pluginEntries() {
        PluginSkills pluginSkills = this.plugins;
        List<GuideInfo> listEntries = pluginSkills != null ? pluginSkills.entries() : null;
        return listEntries == null ? CollectionsKt.emptyList() : listEntries;
    }

    public final boolean hasRoute(String name, String route) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(route, "route");
        if (!Intrinsics.areEqual(route, SystemPickers.SYSTEM_PACKAGE)) {
            if (Intrinsics.areEqual(route, LazyWebPort.UNAVAILABLE)) {
                List<GuideInfo> list = this.bundledItems;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (GuideInfo guideInfo : list) {
                        if (Intrinsics.areEqual(guideInfo.getName(), name)) {
                            if (Intrinsics.areEqual(guideInfo.getKind(), KnowledgeIndex.SITE)) {
                                return true;
                            }
                            if (Intrinsics.areEqual(guideInfo.getKind(), KnowledgeIndex.APP) && !guideInfo.getSites().isEmpty()) {
                                return true;
                            }
                        }
                    }
                }
            }
        } else {
            List<GuideInfo> list2 = this.bundledItems;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (GuideInfo guideInfo2 : list2) {
                    if (Intrinsics.areEqual(guideInfo2.getKind(), KnowledgeIndex.APP) && Intrinsics.areEqual(guideInfo2.getName(), name)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List find$default(GuideCatalog guideCatalog, String str, String str2, int i, int i2, Set set, int i3, Object obj) {
        String str3 = (i3 & 2) != 0 ? null : str2;
        if ((i3 & 4) != 0) {
            i = 10;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return guideCatalog.find(str, str3, i4, i2, (i3 & 16) != 0 ? null : set);
    }

    public final List<GuideInfo> find(String query, String kind, int limit, int minScore, Set<String> among) {
        Intrinsics.checkNotNullParameter(query, "query");
        String lowerCase = query.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<String> listSplit = new Regex("\\s+").split(lowerCase, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<GuideInfo> items = getItems();
        ArrayList<GuideInfo> arrayList3 = new ArrayList();
        for (Object obj2 : items) {
            GuideInfo guideInfo = (GuideInfo) obj2;
            if (kind == null || Intrinsics.areEqual(guideInfo.getKind(), kind)) {
                if (among == null || among.contains(guideInfo.getKind())) {
                    arrayList3.add(obj2);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (GuideInfo guideInfo2 : arrayList3) {
            Integer numValueOf = Integer.valueOf(score(guideInfo2, arrayList2));
            int iIntValue = numValueOf.intValue();
            if (iIntValue <= 0 || iIntValue < minScore) {
                numValueOf = null;
            }
            Pair pair = numValueOf != null ? TuplesKt.to(guideInfo2, Integer.valueOf(numValueOf.intValue())) : null;
            if (pair != null) {
                arrayList4.add(pair);
            }
        }
        List listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.wangzan101.mika.core.learn.knowledge.GuideCatalog$find$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Integer) ((Pair) t2).getSecond(), (Integer) ((Pair) t).getSecond());
            }
        }), limit);
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            arrayList5.add((GuideInfo) ((Pair) it.next()).getFirst());
        }
        return arrayList5;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:39:0x0110  */
    /* JADX WARN: Code duplicated, block: B:46:0x0126  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0155  */
    /* JADX WARN: Code duplicated, block: B:62:0x015f  */
    /* JADX WARN: Code duplicated, block: B:67:0x017e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:3: B:60:0x0159->B:82:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:4: B:50:0x0134->B:85:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private final int score(GuideInfo s, List<String> tokens) {
        int i;
        Iterator it;
        String str;
        String str2;
        ArrayList arrayList;
        boolean z;
        Iterator it2;
        Iterator it3;
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{s.getName(), s.getDisplay()}), (Iterable) s.getAliases());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it4 = listPlus.iterator();
        while (it4.hasNext()) {
            String lowerCase = ((String) it4.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList2.add(lowerCase);
        }
        ArrayList arrayList3 = arrayList2;
        List<String> terms = s.getTerms();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(terms, 10));
        Iterator<T> it5 = terms.iterator();
        while (it5.hasNext()) {
            String lowerCase2 = ((String) it5.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            arrayList4.add(lowerCase2);
        }
        ArrayList arrayList5 = arrayList4;
        String lowerCase3 = s.getDescription().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        List<String> list = tokens;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str3 : list) {
            ArrayList arrayList7 = arrayList3;
            boolean z2 = arrayList7 instanceof Collection;
            if (z2 && arrayList7.isEmpty()) {
                if (str3.length() != 1) {
                    if (!z2) {
                        it = arrayList7.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str4 = (String) it.next();
                                str = str4;
                                str2 = str3;
                                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                                }
                                i = 60;
                            } else {
                                arrayList = arrayList5;
                                z = arrayList instanceof Collection;
                                if (z) {
                                    it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                                i = 50;
                                            }
                                        } else if (!z) {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        } else {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                                i = 50;
                                            }
                                        } else if (!z) {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        } else {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        it = arrayList7.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str5 = (String) it.next();
                                str = str5;
                                str2 = str3;
                                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                                }
                                i = 60;
                            } else {
                                arrayList = arrayList5;
                                z = arrayList instanceof Collection;
                                if (z) {
                                    it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                                i = 50;
                                            }
                                        } else if (!z) {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        } else {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                                i = 50;
                                            }
                                        } else if (!z) {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        } else {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (!z2) {
                    it = arrayList7.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str6 = (String) it.next();
                            str = str6;
                            str2 = str3;
                            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                            }
                            i = 60;
                        } else {
                            arrayList = arrayList5;
                            z = arrayList instanceof Collection;
                            if (z) {
                                it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                            i = 50;
                                        }
                                    } else if (!z) {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 40;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    } else {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 40;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    }
                                }
                            } else {
                                it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                            i = 50;
                                        }
                                    } else if (!z) {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 40;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    } else {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 40;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    it = arrayList7.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str7 = (String) it.next();
                            str = str7;
                            str2 = str3;
                            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                            }
                            i = 60;
                        } else {
                            arrayList = arrayList5;
                            z = arrayList instanceof Collection;
                            if (z) {
                                it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                            i = 50;
                                        }
                                    } else if (!z) {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 40;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    } else {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 40;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    }
                                }
                            } else {
                                it2 = arrayList.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                            i = 50;
                                        }
                                    } else if (!z) {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 40;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    } else {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 40;
                                                }
                                            } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                Iterator it6 = arrayList7.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        if (Intrinsics.areEqual((String) it6.next(), str3)) {
                            i = 100;
                        }
                    } else if (str3.length() != 1 && str3.charAt(0) < 128) {
                        i = 0;
                    } else if (!z2 && arrayList7.isEmpty()) {
                        arrayList = arrayList5;
                        z = arrayList instanceof Collection;
                        if (z) {
                            it2 = arrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                        i = 50;
                                    }
                                } else if (!z) {
                                    it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 40;
                                            }
                                        } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                            i = 20;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                } else {
                                    it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 40;
                                            }
                                        } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                            i = 20;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                }
                            }
                        } else {
                            it2 = arrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                        i = 50;
                                    }
                                } else if (!z) {
                                    it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 40;
                                            }
                                        } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                            i = 20;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                } else {
                                    it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 40;
                                            }
                                        } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                            i = 20;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        it = arrayList7.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str8 = (String) it.next();
                                str = str8;
                                str2 = str3;
                                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null) || (str8.length() >= 2 && StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null))) {
                                    i = 60;
                                }
                            } else {
                                arrayList = arrayList5;
                                z = arrayList instanceof Collection;
                                if (z || !arrayList.isEmpty()) {
                                    it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (Intrinsics.areEqual((String) it2.next(), str3)) {
                                                i = 50;
                                            }
                                        } else if (!z && arrayList.isEmpty()) {
                                            if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 20;
                                            } else {
                                                i = 0;
                                            }
                                        } else {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                        i = 40;
                                                    }
                                                } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                                    i = 20;
                                                } else {
                                                    i = 0;
                                                }
                                            }
                                        }
                                    }
                                } else if (!z) {
                                    it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 40;
                                            }
                                        } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                            i = 20;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                } else {
                                    it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (StringsKt.contains$default((CharSequence) it3.next(), (CharSequence) str3, false, 2, (Object) null)) {
                                                i = 40;
                                            }
                                        } else if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str3, false, 2, (Object) null)) {
                                            i = 20;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            arrayList6.add(Integer.valueOf(i));
        }
        return CollectionsKt.sumOfInt(arrayList6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuideView view$default(GuideCatalog guideCatalog, String str, String str2, String str3, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = GuideCatalogKt.UNAVAILABLE_TOOLS_NOTE;
        }
        if ((i & 8) != 0) {
            set = null;
        }
        return guideCatalog.view(str, str2, str3, set);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0150  */
    public final GuideView view(String name, String file, String note, Set<String> among) {
        String str;
        String str2;
        String string;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(note, "note");
        String string2 = StringsKt.trim((CharSequence) name).toString();
        String strSubstringBefore = StringsKt.substringBefore(string2, AbstractJsonLexerKt.COLON, "");
        if (!KnowledgeIndex.INSTANCE.getKINDS().contains(strSubstringBefore) && !Intrinsics.areEqual(strSubstringBefore, GuideCatalogKt.PERSONAL_KIND) && !Intrinsics.areEqual(strSubstringBefore, PluginSkillsKt.PLUGIN_KIND)) {
            strSubstringBefore = null;
        }
        String strSubstringAfter$default = strSubstringBefore != null ? StringsKt.substringAfter$default(string2, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null) : string2;
        List<GuideInfo> items = getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            GuideInfo guideInfo = (GuideInfo) obj;
            if (Intrinsics.areEqual(guideInfo.getName(), strSubstringAfter$default) && (strSubstringBefore == null || Intrinsics.areEqual(guideInfo.getKind(), strSubstringBefore))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            GuideInfo guideInfo2 = (GuideInfo) obj2;
            if (among == null || among.contains(guideInfo2.getKind())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        boolean zAreEqual = Intrinsics.areEqual(among, GuideCatalogKt.getKNOWLEDGE_KINDS());
        int size = arrayList4.size();
        if (size == 0) {
            String str3 = zAreEqual ? "knowledge_not_found" : "skill_not_found";
            ArrayList arrayList5 = arrayList2;
            if (!arrayList5.isEmpty() && zAreEqual) {
                str = "'" + string2 + "' is a skill, not App or website knowledge; read it with skill_read.";
            } else if (!arrayList5.isEmpty()) {
                str = "'" + string2 + "' is App or website knowledge, not a skill; read it with knowledge_read.";
            } else if (zAreEqual) {
                str = "No App or website knowledge named '" + string2 + "'. Use knowledge_search to find it.";
            } else {
                str = "No skill named '" + string2 + "'. Use skill_search to find it.";
            }
            return new GuideView.Failed(str3, str);
        }
        if (size == 1) {
            GuideInfo guideInfo3 = (GuideInfo) CollectionsKt.single((List) arrayList4);
            String str4 = (String) CollectionsKt.first((List) guideInfo3.getFiles());
            if (file == null || (string = StringsKt.trim((CharSequence) file).toString()) == null) {
                str2 = str4;
            } else {
                str2 = string.length() > 0 ? string : null;
                if (str2 == null) {
                    str2 = str4;
                }
            }
            String strRemovePrefix = StringsKt.removePrefix(str2, (CharSequence) "./");
            if (Intrinsics.areEqual(guideInfo3.getKind(), GuideCatalogKt.PERSONAL_KIND)) {
                return viewPersonal(guideInfo3, strRemovePrefix);
            }
            if (Intrinsics.areEqual(guideInfo3.getKind(), PluginSkillsKt.PLUGIN_KIND)) {
                return viewPlugin(guideInfo3, strRemovePrefix, note);
            }
            if (!guideInfo3.getFiles().contains(strRemovePrefix)) {
                return new GuideView.Failed(WorkspaceFileGate.FILE_NOT_FOUND, "No file '" + strRemovePrefix + "' in " + guideInfo3.getKind() + ":" + guideInfo3.getName() + ". Available: " + CollectionsKt.joinToString$default(guideInfo3.getFiles(), null, null, null, 0, null, null, 63, null) + ".");
            }
            String strFullText = Intrinsics.areEqual(strRemovePrefix, str4) ? fullText(guideInfo3) : read(guideInfo3, strRemovePrefix);
            if (strFullText == null) {
                return new GuideView.Failed(WorkspaceFileGate.FILE_NOT_FOUND, "File '" + strRemovePrefix + "' could not be read.");
            }
            boolean z = strFullText.length() > 12000;
            return new GuideView.Found(guideInfo3, strRemovePrefix, note + StringUtils.LF + (z ? StringsKt.take(strFullText, 12000) + "\n…(truncated; use file_path to view the other files)" : strFullText), z, strFullText.length());
        }
        String str5 = zAreEqual ? "ambiguous_name" : "ambiguous_skill";
        ArrayList arrayList6 = arrayList4;
        return new GuideView.Failed(str5, "'" + string2 + "' exists as " + CollectionsKt.joinToString$default(arrayList6, null, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.GuideCatalog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return GuideCatalog.view$lambda$25((GuideInfo) obj3);
            }
        }, 31, null) + "; use " + CollectionsKt.joinToString$default(arrayList6, " or ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.GuideCatalog$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return GuideCatalog.view$lambda$26((GuideInfo) obj3);
            }
        }, 30, null) + ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence view$lambda$25(GuideInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence view$lambda$26(GuideInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKind() + ":" + it.getName();
    }

    private final GuideView viewPersonal(GuideInfo info, String path) {
        Object next;
        String body;
        if (!Intrinsics.areEqual(path, "SKILL.md")) {
            return new GuideView.Failed(WorkspaceFileGate.FILE_NOT_FOUND, "Personal skill " + info.getName() + " has only SKILL.md.");
        }
        Iterator<T> it = personalEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((PersonalEntry) next).getInfo().getName(), info.getName()));
        PersonalEntry personalEntry = (PersonalEntry) next;
        if (personalEntry == null || (body = personalEntry.getBody()) == null) {
            return new GuideView.Failed("personal_skill_invalid", "The user's personal skill '" + info.getName() + "' is damaged and cannot be read; do not rely on it. The user can fix or delete it in Memory & skills.");
        }
        boolean z = body.length() > 12000;
        return new GuideView.Found(info, "SKILL.md", z ? StringsKt.take(body, 12000) + "\n…(truncated)" : body, z, body.length());
    }

    private final GuideView viewPlugin(GuideInfo info, String path, String note) {
        String str;
        if (!info.getFiles().contains(path)) {
            return new GuideView.Failed(WorkspaceFileGate.FILE_NOT_FOUND, "No file '" + path + "' in plugin skill " + info.getName() + ". Available: " + CollectionsKt.joinToString$default(info.getFiles(), null, null, null, 0, null, null, 63, null) + ".");
        }
        PluginSkills pluginSkills = this.plugins;
        if (pluginSkills == null || (str = pluginSkills.read(info, path)) == null) {
            return new GuideView.Failed(WorkspaceFileGate.FILE_NOT_FOUND, "Plugin skill " + info.getName() + " could not be read; the plugin may have been disabled or removed.");
        }
        String str2 = "(third-party plugin skill: " + StringsKt.substringBefore$default(info.getName(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null) + ")\n" + note + StringUtils.LF + str;
        boolean z = str2.length() > 12000;
        return new GuideView.Found(info, path, z ? StringsKt.take(str2, 12000) + "\n…(truncated)" : str2, z, str2.length());
    }

    public final String fullText(GuideInfo info) {
        Object next;
        Intrinsics.checkNotNullParameter(info, "info");
        if (!Intrinsics.areEqual(info.getKind(), GuideCatalogKt.PERSONAL_KIND)) {
            if (!Intrinsics.areEqual(info.getKind(), PluginSkillsKt.PLUGIN_KIND)) {
                return read(info, KnowledgeIndex.INSTANCE.fileOf(info.getKind()));
            }
            PluginSkills pluginSkills = this.plugins;
            if (pluginSkills != null) {
                return pluginSkills.read(info, (String) CollectionsKt.first((List) info.getFiles()));
            }
            return null;
        }
        Iterator<T> it = personalEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((PersonalEntry) next).getInfo().getName(), info.getName()));
        PersonalEntry personalEntry = (PersonalEntry) next;
        if (personalEntry != null) {
            return personalEntry.getBody();
        }
        return null;
    }

    private final String read(GuideInfo info, String file) throws IOException {
        byte[] bArrResource = resource(KnowledgeIndex.INSTANCE.dirOf(info.getKind()) + "/" + info.getName() + "/" + file);
        if (bArrResource != null) {
            return FrontMatter.INSTANCE.parse(new String(bArrResource, Charsets.UTF_8)).getSecond();
        }
        return null;
    }

    public final String scriptSource(GuideInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (Intrinsics.areEqual(info.getKind(), PluginSkillsKt.PLUGIN_KIND)) {
            return "";
        }
        return StringsKt.substringAfterLast$default(KnowledgeIndex.INSTANCE.dirOf(info.getKind()), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null) + "/" + info.getName();
    }

    public final Map<String, byte[]> scriptFiles() throws IOException {
        SortedMap sortedMapSortedMapOf = MapsKt.sortedMapOf(new Pair[0]);
        for (GuideInfo guideInfo : this.bundledItems) {
            String str = KnowledgeIndex.INSTANCE.dirOf(guideInfo.getKind()) + "/" + guideInfo.getName();
            byte[] bArrResource = resource(str + "/scripts/manifest.json");
            if (bArrResource != null) {
                String strScriptSource = scriptSource(guideInfo);
                SortedMap sortedMap = sortedMapSortedMapOf;
                sortedMap.put(strScriptSource + "/scripts/manifest.json", bArrResource);
                for (ScriptEntry scriptEntry : ScriptManifest.INSTANCE.parse(new String(bArrResource, Charsets.UTF_8))) {
                    byte[] bArrResource2 = resource(str + "/" + scriptEntry.getFile());
                    if (bArrResource2 != null) {
                        sortedMap.put(strScriptSource + "/" + scriptEntry.getFile(), bArrResource2);
                    }
                }
            }
        }
        return sortedMapSortedMapOf;
    }

    public final Set<String> runnableScripts() throws IOException {
        TreeSet treeSetSortedSetOf = SetsKt.sortedSetOf(new String[0]);
        for (GuideInfo guideInfo : this.bundledItems) {
            byte[] bArrResource = resource(KnowledgeIndex.INSTANCE.dirOf(guideInfo.getKind()) + "/" + guideInfo.getName() + "/scripts/manifest.json");
            if (bArrResource != null) {
                for (ScriptEntry scriptEntry : ScriptManifest.INSTANCE.parse(new String(bArrResource, Charsets.UTF_8))) {
                    if (scriptEntry.getRunnable() && ScriptManifest.INSTANCE.interpreterFor(scriptEntry.getFile()) != null) {
                        treeSetSortedSetOf.add(scriptSource(guideInfo) + "/" + scriptEntry.getFile());
                    }
                }
            }
        }
        return treeSetSortedSetOf;
    }

    public final boolean hasSiteCommands() {
        List<IndexEntry> list = this.rows;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (IndexEntry indexEntry : list) {
            if (Intrinsics.areEqual(indexEntry.getKind(), KnowledgeIndex.SITE) && !indexEntry.getCommands().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List siteCommands$lambda$34(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDomains();
    }

    public final List<SiteCommand> siteCommands(String host) throws IOException {
        Intrinsics.checkNotNullParameter(host, "host");
        SiteMatch siteMatch = SiteMatch.INSTANCE;
        List<IndexEntry> list = this.rows;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((IndexEntry) obj).getKind(), KnowledgeIndex.SITE)) {
                arrayList.add(obj);
            }
        }
        IndexEntry indexEntry = (IndexEntry) CollectionsKt.firstOrNull(siteMatch.best(host, arrayList, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.GuideCatalog$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return GuideCatalog.siteCommands$lambda$34((IndexEntry) obj2);
            }
        }));
        if (indexEntry == null) {
            return CollectionsKt.emptyList();
        }
        String str = KnowledgeIndex.INSTANCE.dirOf(KnowledgeIndex.SITE) + "/" + indexEntry.getName();
        List<SiteCommandDecl> commands = indexEntry.getCommands();
        ArrayList arrayList2 = new ArrayList();
        for (SiteCommandDecl siteCommandDecl : commands) {
            byte[] bArrResource = resource(str + "/" + siteCommandDecl.getFile());
            SiteCommand siteCommand = bArrResource != null ? new SiteCommand(indexEntry.getName(), siteCommandDecl, SiteCommandFile.INSTANCE.parse(siteCommandDecl.getFile(), new String(bArrResource, Charsets.UTF_8)).getBody()) : null;
            if (siteCommand != null) {
                arrayList2.add(siteCommand);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List sitePace$lambda$38(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDomains();
    }

    public final String sitePace(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        SiteMatch siteMatch = SiteMatch.INSTANCE;
        List<IndexEntry> list = this.rows;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((IndexEntry) obj).getKind(), KnowledgeIndex.SITE)) {
                arrayList.add(obj);
            }
        }
        IndexEntry indexEntry = (IndexEntry) CollectionsKt.firstOrNull(siteMatch.best(host, arrayList, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.GuideCatalog$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return GuideCatalog.sitePace$lambda$38((IndexEntry) obj2);
            }
        }));
        if (indexEntry != null) {
            return indexEntry.getPace();
        }
        return null;
    }

    public final SkillPlaces skillPlaces(String name) {
        PersonalSkill personalSkill;
        Intrinsics.checkNotNullParameter(name, "name");
        PersonalSkills personalSkills = this.personal;
        if (personalSkills != null && (personalSkill = personalSkills.get(name)) != null) {
            if (personalSkill.getStatus() != SkillStatus.active && personalSkill.getStatus() != SkillStatus.trial) {
                personalSkill = null;
            }
            if (personalSkill != null) {
                Map<String, Object> first = FrontMatter.INSTANCE.parse(personalSkill.getMarkdown()).getFirst();
                List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) skillPlaces$many(first, "apps"), (Iterable) skillPlaces$many(first, "sites")), (Iterable) skillPlaces$many(first, "domains"));
                ArrayList arrayList = new ArrayList();
                Iterator it = listPlus.iterator();
                while (it.hasNext()) {
                    CollectionsKt.addAll(arrayList, skillPlaces$known(this, KnowledgeIndex.APP, (String) it.next()));
                }
                Set mutableSet = CollectionsKt.toMutableSet(arrayList);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = listPlus.iterator();
                while (it2.hasNext()) {
                    CollectionsKt.addAll(arrayList2, skillPlaces$known(this, KnowledgeIndex.SITE, (String) it2.next()));
                }
                Set mutableSet2 = CollectionsKt.toMutableSet(arrayList2);
                Set set = mutableSet;
                Set set2 = mutableSet2;
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = set2.iterator();
                while (it3.hasNext()) {
                    List<String> apps = ((IndexEntry) it3.next()).getApps();
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<T> it4 = apps.iterator();
                    while (it4.hasNext()) {
                        CollectionsKt.addAll(arrayList4, skillPlaces$known(this, KnowledgeIndex.APP, (String) it4.next()));
                    }
                    CollectionsKt.addAll(arrayList3, arrayList4);
                }
                CollectionsKt.addAll(set, arrayList3);
                Set set3 = mutableSet2;
                Set set4 = mutableSet;
                ArrayList arrayList5 = new ArrayList();
                Iterator it5 = set4.iterator();
                while (it5.hasNext()) {
                    List<String> sites = ((IndexEntry) it5.next()).getSites();
                    ArrayList arrayList6 = new ArrayList();
                    Iterator<T> it6 = sites.iterator();
                    while (it6.hasNext()) {
                        CollectionsKt.addAll(arrayList6, skillPlaces$known(this, KnowledgeIndex.SITE, (String) it6.next()));
                    }
                    CollectionsKt.addAll(arrayList5, arrayList6);
                }
                CollectionsKt.addAll(set3, arrayList5);
                ArrayList arrayList7 = new ArrayList();
                for (Object obj : listPlus) {
                    String str = (String) obj;
                    if (skillPlaces$known(this, KnowledgeIndex.APP, str).isEmpty() && skillPlaces$known(this, KnowledgeIndex.SITE, str).isEmpty()) {
                        arrayList7.add(obj);
                    }
                }
                ArrayList arrayList8 = new ArrayList();
                Iterator it7 = arrayList7.iterator();
                while (it7.hasNext()) {
                    String strSkillPlaces$raw = skillPlaces$raw((String) it7.next());
                    if (strSkillPlaces$raw != null) {
                        arrayList8.add(strSkillPlaces$raw);
                    }
                }
                ArrayList arrayList9 = arrayList8;
                ArrayList arrayList10 = new ArrayList();
                Iterator it8 = set4.iterator();
                while (it8.hasNext()) {
                    CollectionsKt.addAll(arrayList10, ((IndexEntry) it8.next()).getPackages());
                }
                ArrayList arrayList11 = arrayList9;
                Set setPlus = SetsKt.plus(CollectionsKt.toSet(arrayList10), (Iterable) arrayList11);
                ArrayList arrayList12 = new ArrayList();
                Iterator it9 = set2.iterator();
                while (it9.hasNext()) {
                    CollectionsKt.addAll(arrayList12, ((IndexEntry) it9.next()).getDomains());
                }
                return new SkillPlaces(setPlus, SetsKt.plus(CollectionsKt.toSet(arrayList12), (Iterable) arrayList11));
            }
        }
        return null;
    }

    private static final List<String> skillPlaces$many(Map<String, ? extends Object> map, String str) {
        Object obj = map.get(str);
        String str2 = null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            Object obj2 = map.get(str);
            String str3 = obj2 instanceof String ? (String) obj2 : null;
            if (str3 != null && str3.length() > 0) {
                str2 = str3;
            }
            return CollectionsKt.listOfNotNull(str2);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof String) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[LOOP:1: B:28:0x007e->B:48:?, LOOP_END, SYNTHETIC] */
    private static final List<IndexEntry> skillPlaces$known(GuideCatalog guideCatalog, String str, String str2) {
        List<String> domains;
        Iterator<T> it;
        List<IndexEntry> list = guideCatalog.rows;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IndexEntry indexEntry = (IndexEntry) obj;
            if (Intrinsics.areEqual(indexEntry.getKind(), str)) {
                if (!StringsKt.equals(indexEntry.getName(), str2, true)) {
                    List<String> aliases = indexEntry.getAliases();
                    if ((aliases instanceof Collection) && aliases.isEmpty()) {
                        if (!indexEntry.getPackages().contains(str2)) {
                            domains = indexEntry.getDomains();
                            if (domains instanceof Collection) {
                            }
                            it = domains.iterator();
                            while (it.hasNext()) {
                                if (StringsKt.equals((String) it.next(), str2, true)) {
                                }
                            }
                        }
                    } else {
                        Iterator<T> it2 = aliases.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (StringsKt.equals((String) it2.next(), str2, true)) {
                                }
                            } else if (!indexEntry.getPackages().contains(str2)) {
                                domains = indexEntry.getDomains();
                                if ((domains instanceof Collection) || !domains.isEmpty()) {
                                    it = domains.iterator();
                                    while (it.hasNext()) {
                                        if (StringsKt.equals((String) it.next(), str2, true)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList.add(obj);
                break;
            }
        }
        return arrayList;
    }

    private static final String skillPlaces$raw(String str) {
        String str2 = str;
        if (StringsKt.contains$default((CharSequence) str2, '.', false, 2, (Object) null)) {
            for (int i = 0; i < str2.length(); i++) {
                if (!CharsKt.isWhitespace(str2.charAt(i))) {
                }
            }
            return str;
        }
        return null;
    }

    public final String appPace(String packageName) {
        Object next;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Iterator<T> it = this.rows.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            IndexEntry indexEntry = (IndexEntry) next;
            if (Intrinsics.areEqual(indexEntry.getKind(), KnowledgeIndex.APP) && indexEntry.getPackages().contains(packageName)) {
                break;
            }
        }
        IndexEntry indexEntry2 = (IndexEntry) next;
        if (indexEntry2 != null) {
            return indexEntry2.getPace();
        }
        return null;
    }

    public final List<String> carefulApps() {
        List<IndexEntry> list = this.rows;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IndexEntry indexEntry = (IndexEntry) obj;
            if (Intrinsics.areEqual(indexEntry.getKind(), KnowledgeIndex.APP) && Intrinsics.areEqual(indexEntry.getPace(), "careful")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((IndexEntry) it.next()).getPackages());
        }
        return CollectionsKt.sorted(arrayList2);
    }

    private final byte[] resource(String rel) throws IOException {
        InputStream resourceAsStream = this.loader.getResourceAsStream(rel);
        if (resourceAsStream == null) {
            return null;
        }
        InputStream inputStream = resourceAsStream;
        try {
            byte[] bytes = ByteStreamsKt.readBytes(inputStream);
            CloseableKt.closeFinally(inputStream, null);
            return bytes;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: GuideCatalog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog$PersonalEntry;", "", "info", "Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;", "body", "", "<init>", "(Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;Ljava/lang/String;)V", "getInfo", "()Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;", "getBody", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class PersonalEntry {
        private final String body;
        private final GuideInfo info;

        public PersonalEntry(GuideInfo info, String str) {
            Intrinsics.checkNotNullParameter(info, "info");
            this.info = info;
            this.body = str;
        }

        public final String getBody() {
            return this.body;
        }

        public final GuideInfo getInfo() {
            return this.info;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    private final List<PersonalEntry> personalEntries() {
        PersonalSkills personalSkills = this.personal;
        List<PersonalSkill> list = personalSkills != null ? personalSkills.list() : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PersonalSkill personalSkill = (PersonalSkill) obj;
            if (personalSkill.getStatus() == SkillStatus.active || personalSkill.getStatus() == SkillStatus.trial) {
                arrayList.add(obj);
            }
        }
        ArrayList<PersonalSkill> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (PersonalSkill personalSkill2 : arrayList2) {
            Pair<Map<String, Object>, String> pair = FrontMatter.INSTANCE.parse(personalSkill2.getMarkdown());
            Pair pair2 = TuplesKt.to(pair.component1(), this.rewrite.invoke(pair.component2()));
            Map map = (Map) pair2.component1();
            String str = (String) pair2.component2();
            boolean z = Intrinsics.areEqual(personalEntries$lambda$67$one(map, "name"), personalSkill2.getName()) && !StringsKt.isBlank(str);
            boolean zIsDemonstrated = TeachSkill.INSTANCE.isDemonstrated(personalSkill2);
            String str2 = personalSkill2.getStatus() == SkillStatus.trial ? "[Unverified personal skill draft: use it only as a trial; the result must be checked.]\n" : "";
            String str3 = zIsDemonstrated ? "[Demonstrated, not trial-run. Mika has not successfully replayed this. Apply it only when the current screen matches the entrance and preconditions written below. If they do not match, stop using this skill and explore or ask. An entrance that was not used in the demonstration is not evidence that it does not exist.]\n" : "";
            String name = personalSkill2.getName();
            String strPersonalEntries$lambda$67$one = personalEntries$lambda$67$one(map, "display");
            if (strPersonalEntries$lambda$67$one == null) {
                strPersonalEntries$lambda$67$one = personalSkill2.getName();
            } else {
                if (strPersonalEntries$lambda$67$one.length() <= 0) {
                    strPersonalEntries$lambda$67$one = null;
                }
                if (strPersonalEntries$lambda$67$one == null) {
                    strPersonalEntries$lambda$67$one = personalSkill2.getName();
                }
            }
            String str4 = strPersonalEntries$lambda$67$one;
            String str5 = personalSkill2.getStatus() == SkillStatus.trial ? "[unverified: check the result when trying it] " : "";
            String str6 = zIsDemonstrated ? TeachSkill.INDEX_NOTE : "";
            String strPersonalEntries$lambda$67$one2 = personalEntries$lambda$67$one(map, "description");
            GuideInfo guideInfo = new GuideInfo(GuideCatalogKt.PERSONAL_KIND, name, str4, str5 + str6 + (strPersonalEntries$lambda$67$one2 != null ? strPersonalEntries$lambda$67$one2 : ""), personalEntries$lambda$67$many$63(map, "aliases"), CollectionsKt.plus((Collection) personalEntries$lambda$67$many$63(map, "apps"), (Iterable) personalEntries$lambda$67$many$63(map, "domains")), CollectionsKt.listOf("SKILL.md"), personalEntries$lambda$67$many$63(map, "apps"), CollectionsKt.plus((Collection) personalEntries$lambda$67$many$63(map, "sites"), (Iterable) personalEntries$lambda$67$many$63(map, "domains")));
            if (!z) {
                str = null;
            }
            arrayList3.add(new PersonalEntry(guideInfo, str != null ? str3 + str2 + str : null));
        }
        return arrayList3;
    }

    private static final String personalEntries$lambda$67$one(Map<String, ? extends Object> map, String str) {
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private static final List<String> personalEntries$lambda$67$many$63(Map<String, ? extends Object> map, String str) {
        Object obj = map.get(str);
        String str2 = null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            String strPersonalEntries$lambda$67$one = personalEntries$lambda$67$one(map, str);
            if (strPersonalEntries$lambda$67$one != null && strPersonalEntries$lambda$67$one.length() > 0) {
                str2 = strPersonalEntries$lambda$67$one;
            }
            return CollectionsKt.listOfNotNull(str2);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof String) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: GuideCatalog.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007J8\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog$Companion;", "", "<init>", "()V", "loadBundled", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "loader", "Ljava/lang/ClassLoader;", "withPersonal", "bundled", GuideCatalogKt.PERSONAL_KIND, "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "rewrite", "Lkotlin/Function1;", "", "plugins", "Lcom/wangzan101/mika/core/learn/skills/PluginSkills;", "withPlugins", "info", "Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;", "e", "Lcom/wangzan101/mika/core/learn/knowledge/IndexEntry;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String withPersonal$lambda$1(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String withPlugins$lambda$2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        private Companion() {
        }

        public static /* synthetic */ GuideCatalog loadBundled$default(Companion companion, ClassLoader classLoader, int i, Object obj) {
            if ((i & 1) != 0) {
                classLoader = GuideCatalog.class.getClassLoader();
            }
            return companion.loadBundled(classLoader);
        }

        public final GuideCatalog loadBundled(ClassLoader loader) throws IOException {
            Intrinsics.checkNotNullParameter(loader, "loader");
            InputStream resourceAsStream = loader.getResourceAsStream(KnowledgeIndex.RESOURCE);
            List<IndexEntry> listEmptyList = null;
            if (resourceAsStream != null) {
                InputStream inputStream = resourceAsStream;
                try {
                    List<IndexEntry> listDecode = KnowledgeIndex.INSTANCE.decode(new String(ByteStreamsKt.readBytes(inputStream), Charsets.UTF_8));
                    CloseableKt.closeFinally(inputStream, null);
                    listEmptyList = listDecode;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new GuideCatalog(loader, listEmptyList, null, null, null, 28, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GuideCatalog withPersonal$default(Companion companion, GuideCatalog guideCatalog, PersonalSkills personalSkills, Function1 function1, PluginSkills pluginSkills, int i, Object obj) {
            if ((i & 4) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.GuideCatalog$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return GuideCatalog.Companion.withPersonal$lambda$1((String) obj2);
                    }
                };
            }
            if ((i & 8) != 0) {
                pluginSkills = null;
            }
            return companion.withPersonal(guideCatalog, personalSkills, function1, pluginSkills);
        }

        public final GuideCatalog withPersonal(GuideCatalog bundled, PersonalSkills personal, Function1<? super String, String> rewrite, PluginSkills plugins) {
            Intrinsics.checkNotNullParameter(bundled, "bundled");
            Intrinsics.checkNotNullParameter(personal, "personal");
            Intrinsics.checkNotNullParameter(rewrite, "rewrite");
            return new GuideCatalog(bundled.loader, bundled.getRows$core(), personal, rewrite, plugins, null);
        }

        public final GuideCatalog withPlugins(GuideCatalog bundled, PluginSkills plugins) {
            Intrinsics.checkNotNullParameter(bundled, "bundled");
            Intrinsics.checkNotNullParameter(plugins, "plugins");
            return new GuideCatalog(bundled.loader, bundled.getRows$core(), null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.GuideCatalog$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GuideCatalog.Companion.withPlugins$lambda$2((String) obj);
                }
            }, plugins, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GuideInfo info(IndexEntry e) {
            return new GuideInfo(e.getKind(), e.getName(), e.getDisplay(), e.getDescription(), e.getAliases(), e.getTerms(), CollectionsKt.plus((Collection) CollectionsKt.listOf(KnowledgeIndex.INSTANCE.fileOf(e.getKind())), (Iterable) e.getFiles()), e.getApps(), e.getSites());
        }
    }
}
