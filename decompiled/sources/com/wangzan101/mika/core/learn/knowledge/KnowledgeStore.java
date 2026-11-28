package com.wangzan101.mika.core.learn.knowledge;

import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KnowledgeStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u0000 '2\u00020\u0001:\u0001'BA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0007J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0007J:\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u001a\b\u0002\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001a0\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001c\u001a\u00020\u0007J-\u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u0002¢\u0006\u0002\u0010 J(\u0010!\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00072\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u0002J\f\u0010%\u001a\u00020\"*\u00020&H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "", "bundled", "", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "notes", "", "", "learnedNotes", "Lcom/wangzan101/mika/core/learn/knowledge/LearnedNote;", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "entries", "builtIn", "name", "pick", "c", "byPackage", "pkg", "byDomain", "host", "matchTask", "text", "limit", "", "installed", "Lkotlin/Pair;", "packageFor", "nameOrAlias", "score", "e", "followers", "(Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Integer;", "containsTerm", "", "term", "others", "isAsciiAlnum", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KnowledgeStore {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String NOTES_HEADER = "## The user's own notes (written by the user; when they differ from the text above or the current screen, the current screen takes precedence)";
    private final List<KnowledgeEntry> bundled;
    private final List<KnowledgeEntry> entries;

    private final boolean isAsciiAlnum(char c) {
        return ('a' <= c && c < '{') || ('0' <= c && c < ':');
    }

    public KnowledgeStore(List<KnowledgeEntry> bundled, Map<String, String> notes, Map<String, LearnedNote> learnedNotes) {
        Intrinsics.checkNotNullParameter(bundled, "bundled");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(learnedNotes, "learnedNotes");
        this.bundled = bundled;
        List<KnowledgeEntry> list = bundled;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (KnowledgeEntry knowledgeEntryCopy : list) {
            String str = notes.get(knowledgeEntryCopy.getName());
            LearnedNote learnedNote = learnedNotes.get(knowledgeEntryCopy.getName());
            if (str != null || learnedNote != null) {
                String[] strArr = new String[3];
                strArr[0] = knowledgeEntryCopy.getBody();
                strArr[1] = str != null ? "## The user's own notes (written by the user; when they differ from the text above or the current screen, the current screen takes precedence)\n" + str : null;
                strArr[2] = learnedNote != null ? Feedback.INSTANCE.format(learnedNote.getTrial() ? "knowledge.learned_trial" : "knowledge.learned", TuplesKt.to("notes", learnedNote.getText())) : null;
                knowledgeEntryCopy = knowledgeEntryCopy.copy((7935 & 1) != 0 ? knowledgeEntryCopy.name : null, (7935 & 2) != 0 ? knowledgeEntryCopy.display : null, (7935 & 4) != 0 ? knowledgeEntryCopy.surface : null, (7935 & 8) != 0 ? knowledgeEntryCopy.packages : null, (7935 & 16) != 0 ? knowledgeEntryCopy.domains : null, (7935 & 32) != 0 ? knowledgeEntryCopy.aliases : null, (7935 & 64) != 0 ? knowledgeEntryCopy.open : null, (7935 & 128) != 0 ? knowledgeEntryCopy.description : null, (7935 & 256) != 0 ? knowledgeEntryCopy.body : CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "\n\n", null, null, 0, null, null, 62, null), (7935 & 512) != 0 ? knowledgeEntryCopy.packageAliases : null, (7935 & 1024) != 0 ? knowledgeEntryCopy.links : null, (7935 & 2048) != 0 ? knowledgeEntryCopy.related : null, (7935 & 4096) != 0 ? knowledgeEntryCopy.commands : null, (7935 & 8192) != 0 ? knowledgeEntryCopy.trial : learnedNote != null && learnedNote.getTrial());
            }
            arrayList.add(knowledgeEntryCopy);
        }
        this.entries = arrayList;
    }

    public /* synthetic */ KnowledgeStore(List list, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final String builtIn(String name) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<T> it = this.bundled.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            KnowledgeEntry knowledgeEntry = (KnowledgeEntry) next;
            if (Intrinsics.areEqual(knowledgeEntry.getName(), name) && knowledgeEntry.getBody() != null) {
                break;
            }
        }
        KnowledgeEntry knowledgeEntry2 = (KnowledgeEntry) next;
        if (knowledgeEntry2 != null) {
            return knowledgeEntry2.getBody();
        }
        return null;
    }

    private final KnowledgeEntry pick(List<KnowledgeEntry> c) {
        Object next;
        Iterator<T> it = c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((KnowledgeEntry) next).getBody() == null);
        KnowledgeEntry knowledgeEntry = (KnowledgeEntry) next;
        return knowledgeEntry == null ? (KnowledgeEntry) CollectionsKt.firstOrNull((List) c) : knowledgeEntry;
    }

    public final KnowledgeEntry byPackage(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        List<KnowledgeEntry> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((KnowledgeEntry) obj).getPackages().contains(pkg)) {
                arrayList.add(obj);
            }
        }
        return pick(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List byDomain$lambda$6(KnowledgeEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDomains();
    }

    public final KnowledgeEntry byDomain(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return pick(SiteMatch.INSTANCE.best(host, this.entries, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeStore$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowledgeStore.byDomain$lambda$6((KnowledgeEntry) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List matchTask$default(KnowledgeStore knowledgeStore, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return knowledgeStore.matchTask(str, i, list);
    }

    public final List<KnowledgeEntry> matchTask(String text, int limit, List<Pair<String, String>> installed) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(installed, "installed");
        String lowerCase = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<Pair<String, String>> list = installed;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Pair) it.next()).getFirst());
        }
        final Set set = CollectionsKt.toSet(arrayList);
        List list2 = KnowledgeStoreKt.APP_KINDS;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            String lowerCase2 = StringsKt.trim((CharSequence) ((Pair) it2.next()).getSecond()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            arrayList2.add(lowerCase2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((String) obj).length() >= 2) {
                arrayList3.add(obj);
            }
        }
        List<String> listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) list2, (Iterable) arrayList3));
        List<KnowledgeEntry> list3 = this.entries;
        ArrayList arrayList4 = new ArrayList();
        for (KnowledgeEntry knowledgeEntry : list3) {
            Integer numScore = score(knowledgeEntry, lowerCase, listDistinct);
            Pair pair = numScore != null ? TuplesKt.to(knowledgeEntry, Integer.valueOf(numScore.intValue())) : null;
            if (pair != null) {
                arrayList4.add(pair);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList4, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnowledgeStore.matchTask$lambda$12(set, (Pair) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnowledgeStore.matchTask$lambda$13((Pair) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeStore$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnowledgeStore.matchTask$lambda$14((Pair) obj2);
            }
        }));
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it3 = listSortedWith.iterator();
        while (it3.hasNext()) {
            arrayList5.add((KnowledgeEntry) ((Pair) it3.next()).getFirst());
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList5) {
            if (hashSet.add(((KnowledgeEntry) obj2).getService())) {
                arrayList6.add(obj2);
            }
        }
        return CollectionsKt.take(arrayList6, limit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable matchTask$lambda$12(Set set, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> packages = ((KnowledgeEntry) it.getFirst()).getPackages();
        boolean z = true;
        if (!(packages instanceof Collection) || !packages.isEmpty()) {
            Iterator<T> it2 = packages.iterator();
            while (it2.hasNext()) {
                if (set.contains((String) it2.next())) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable matchTask$lambda$13(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((KnowledgeEntry) it.getFirst()).getBody() == null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable matchTask$lambda$14(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(-((Number) it.getSecond()).intValue());
    }

    public final String packageFor(String nameOrAlias) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(nameOrAlias, "nameOrAlias");
        String lowerCase = StringsKt.trim((CharSequence) nameOrAlias).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Object obj = null;
        if (lowerCase.length() == 0) {
            return null;
        }
        List<KnowledgeEntry> list = this.entries;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!((KnowledgeEntry) obj2).getPackages().isEmpty()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            KnowledgeEntry knowledgeEntry = (KnowledgeEntry) obj3;
            List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{knowledgeEntry.getName(), knowledgeEntry.getDisplay()}), (Iterable) knowledgeEntry.getAliases());
            if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
                Iterator it = listPlus.iterator();
                while (it.hasNext()) {
                    String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                        arrayList2.add(obj3);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList3 = arrayList2;
        Iterator it2 = arrayList3.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((KnowledgeEntry) next).getBody() == null);
        KnowledgeEntry knowledgeEntry2 = (KnowledgeEntry) next;
        if (knowledgeEntry2 == null) {
            knowledgeEntry2 = (KnowledgeEntry) CollectionsKt.firstOrNull((List) arrayList3);
        }
        if (knowledgeEntry2 == null) {
            return null;
        }
        for (Object obj4 : knowledgeEntry2.getPackageAliases().entrySet()) {
            String lowerCase3 = ((String) ((Map.Entry) obj4).getKey()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase3, lowerCase)) {
                obj = obj4;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null || (str = (String) entry.getValue()) == null) {
            str = (String) CollectionsKt.first((List) knowledgeEntry2.getPackages());
        }
        return str;
    }

    private final Integer score(KnowledgeEntry e, String text, List<String> followers) {
        boolean zContainsTerm;
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{e.getDisplay(), e.getName()}), (Iterable) e.getAliases());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            String lowerCase = StringsKt.trim((CharSequence) it.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        ArrayList<String> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : followers) {
            String str = (String) obj;
            ArrayList arrayList4 = arrayList2;
            if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                Iterator it2 = arrayList4.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!StringsKt.endsWith$default((String) it2.next(), str, false, 2, (Object) null));
            }
            arrayList3.add(obj);
        }
        ArrayList arrayList5 = arrayList3;
        int iMax = -1;
        for (String str2 : arrayList2) {
            if (str2.length() >= 2 && !KnowledgeStoreKt.GENERIC.contains(str2)) {
                String str3 = str2;
                int i = 0;
                while (true) {
                    if (i < str3.length()) {
                        if (Character.isDigit(str3.charAt(i))) {
                            i++;
                        }
                    } else if (str2.length() < 3) {
                    }
                    if (KnowledgeStoreKt.GENERIC_ZH.contains(str2)) {
                        List list = KnowledgeStoreKt.NAMING_PREFIXES;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    zContainsTerm = false;
                                    break;
                                }
                                if (StringsKt.contains$default((CharSequence) text, (CharSequence) (((String) it3.next()) + str2), false, 2, (Object) null)) {
                                    zContainsTerm = true;
                                    break;
                                }
                            }
                        } else {
                            zContainsTerm = false;
                            break;
                        }
                    } else {
                        zContainsTerm = containsTerm(text, str2, arrayList5);
                    }
                    if (zContainsTerm) {
                        iMax = Math.max(iMax, str2.length());
                    }
                }
            }
        }
        Iterator<String> it4 = e.getDomains().iterator();
        int iMax2 = iMax;
        while (it4.hasNext()) {
            String lowerCase2 = StringsKt.trim((CharSequence) it4.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2.length() >= 3 && containsTerm$default(this, text, lowerCase2, null, 4, null)) {
                iMax2 = Math.max(iMax2, lowerCase2.length());
            }
        }
        Integer numValueOf = Integer.valueOf(iMax2);
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean containsTerm$default(KnowledgeStore knowledgeStore, String str, String str2, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return knowledgeStore.containsTerm(str, str2, list);
    }

    private final boolean containsTerm(String text, String term, List<String> others) {
        boolean z;
        int i = 0;
        while (true) {
            String str = text;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, term, i, false, 4, (Object) null);
            if (iIndexOf$default < 0) {
                return false;
            }
            Character orNull = StringsKt.getOrNull(str, iIndexOf$default - 1);
            Character orNull2 = StringsKt.getOrNull(str, term.length() + iIndexOf$default);
            String str2 = term;
            boolean z2 = (isAsciiAlnum(StringsKt.first(str2)) && orNull != null && isAsciiAlnum(orNull.charValue())) ? false : true;
            boolean z3 = (isAsciiAlnum(StringsKt.last(str2)) && orNull2 != null && isAsciiAlnum(orNull2.charValue())) ? false : true;
            List<String> list = others;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (StringsKt.startsWith$default(text, (String) it.next(), iIndexOf$default + term.length(), false, 4, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (z2 && z3 && !z) {
                return true;
            }
            i = iIndexOf$default + 1;
        }
    }

    /* JADX INFO: compiled from: KnowledgeStore.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nJ\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore$Companion;", "", "<init>", "()V", "NOTES_HEADER", "", "loadBundled", "", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "loader", "Ljava/lang/ClassLoader;", "loadNotes", "", "dir", "Ljava/io/File;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ List loadBundled$default(Companion companion, ClassLoader classLoader, int i, Object obj) {
            if ((i & 1) != 0) {
                classLoader = KnowledgeStore.class.getClassLoader();
            }
            return companion.loadBundled(classLoader);
        }

        public final List<KnowledgeEntry> loadBundled(ClassLoader loader) throws IOException {
            String str;
            String string;
            Intrinsics.checkNotNullParameter(loader, "loader");
            GuideCatalog guideCatalogLoadBundled = GuideCatalog.INSTANCE.loadBundled(loader);
            List<GuideInfo> items = guideCatalogLoadBundled.getItems();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(items, 10)), 16));
            for (Object obj : items) {
                GuideInfo guideInfo = (GuideInfo) obj;
                linkedHashMap.put(TuplesKt.to(guideInfo.getKind(), guideInfo.getName()), obj);
            }
            List<IndexEntry> rows$core = guideCatalogLoadBundled.getRows$core();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = rows$core.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                str = KnowledgeIndex.APP;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                IndexEntry indexEntry = (IndexEntry) next;
                if (Intrinsics.areEqual(indexEntry.getKind(), KnowledgeIndex.APP) || Intrinsics.areEqual(indexEntry.getKind(), KnowledgeIndex.SITE)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                IndexEntry indexEntry2 = (IndexEntry) it2.next();
                boolean zAreEqual = Intrinsics.areEqual(indexEntry2.getKind(), str);
                String name = indexEntry2.getName();
                String display = indexEntry2.getDisplay();
                Surface surface = zAreEqual ? Surface.Android : Surface.Web;
                List<String> packages = indexEntry2.getPackages();
                List<String> domains = indexEntry2.getDomains();
                List<String> aliases = indexEntry2.getAliases();
                String open = indexEntry2.getOpen();
                String description = indexEntry2.getDescription();
                String strFullText = guideCatalogLoadBundled.fullText((GuideInfo) MapsKt.getValue(linkedHashMap, TuplesKt.to(indexEntry2.getKind(), indexEntry2.getName())));
                String str2 = null;
                if (strFullText != null && (string = StringsKt.trim((CharSequence) strFullText).toString()) != null) {
                    String str3 = string;
                    str2 = str3.length() != 0 ? str3 : null;
                }
                String str4 = str2;
                Map<String, String> packageAliases = indexEntry2.getPackageAliases();
                List<String> links = indexEntry2.getLinks();
                GuideCatalog guideCatalog = guideCatalogLoadBundled;
                Iterator it3 = it2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(links, 10));
                Iterator it4 = links.iterator();
                while (it4.hasNext()) {
                    List listSplit$default = StringsKt.split$default((CharSequence) it4.next(), new char[]{'|'}, false, 0, 6, (Object) null);
                    Iterator it5 = it4;
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it6 = listSplit$default.iterator();
                    while (it6.hasNext()) {
                        arrayList5.add(StringsKt.trim((CharSequence) it6.next()).toString());
                    }
                    ArrayList arrayList6 = arrayList5;
                    arrayList4.add(new Link((String) arrayList6.get(0), (String) arrayList6.get(1), (String) CollectionsKt.getOrNull(arrayList6, 2)));
                    linkedHashMap = linkedHashMap2;
                    it4 = it5;
                    str = str;
                }
                LinkedHashMap linkedHashMap3 = linkedHashMap;
                String str5 = str;
                arrayList3.add(new KnowledgeEntry(name, display, surface, packages, domains, aliases, open, description, str4, packageAliases, arrayList4, zAreEqual ? indexEntry2.getSites() : indexEntry2.getApps(), indexEntry2.getCommands(), false, 8192, null));
                linkedHashMap = linkedHashMap3;
                guideCatalogLoadBundled = guideCatalog;
                it2 = it3;
                str = str5;
            }
            return arrayList3;
        }

        public final Map<String, String> loadNotes(File dir) {
            String text$default;
            String string;
            Intrinsics.checkNotNullParameter(dir, "dir");
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"apps", "sites"});
            ArrayList arrayList = new ArrayList();
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                File[] fileArrListFiles = new File(dir, (String) it.next()).listFiles(new FileFilter() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeStore$Companion$$ExternalSyntheticLambda0
                    @Override // java.io.FileFilter
                    public final boolean accept(File file) {
                        return file.isDirectory();
                    }
                });
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                List<File> listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeStore$Companion$loadNotes$lambda$12$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                    }
                });
                ArrayList arrayList2 = new ArrayList();
                for (File file : listSortedWith) {
                    File file2 = new File(file, "NOTES.md");
                    Pair pair = null;
                    if (!file2.isFile()) {
                        file2 = null;
                    }
                    if (file2 != null && (text$default = FilesKt.readText$default(file2, null, 1, null)) != null && (string = StringsKt.trim((CharSequence) text$default).toString()) != null) {
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string != null) {
                            pair = TuplesKt.to(file.getName(), string);
                        }
                    }
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                }
                CollectionsKt.addAll(arrayList, arrayList2);
            }
            return MapsKt.toMap(arrayList);
        }
    }
}
