package com.wangzan101.mika.core.learn.knowledge;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.LinkPolicy;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: KnowledgeIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u0014\u0010\u001f\u001a\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\rJ\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\r2\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'JJ\u0010(\u001a\u0004\u0018\u00010!2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010)\u001a\u00020'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010+2\u0006\u0010,\u001a\u00020\u00052\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020/0.H\u0002J2\u00100\u001a\b\u0012\u0004\u0012\u0002010\r2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010)\u001a\u00020'2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020/0.H\u0002JF\u00102\u001a\u00020/2\u0006\u0010&\u001a\u00020'2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\r2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050+2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020/0.H\u0002J\u001b\u00104\u001a\u00020/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000506H\u0007¢\u0006\u0002\u00107R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeIndex;", "", "<init>", "()V", "RESOURCE", "", "BODY_LIMIT", "", "DESCRIPTION_LIMIT", "APP", "SITE", "SKILL", "KINDS", "", "getKINDS", "()Ljava/util/List;", "dirOf", "kind", "fileOf", "json", "Lkotlinx/serialization/json/Json;", "DOMAIN", "Lkotlin/text/Regex;", "REF", "KEYS", "", "getKEYS", "()Ljava/util/Set;", "PACES", "getPACES", "ENTRY_REF", "encode", "entries", "Lcom/wangzan101/mika/core/learn/knowledge/IndexEntry;", "decode", "text", "build", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeIndex$Result;", "root", "Ljava/io/File;", "parse", "dir", "m", "", "body", NotificationCompat.CATEGORY_ERROR, "Lkotlin/Function1;", "", RootControl.KEY_COMMANDS, "Lcom/wangzan101/mika/core/learn/knowledge/SiteCommandDecl;", "crossCheck", "bodies", "main", "args", "", "([Ljava/lang/String;)V", "Result", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KnowledgeIndex {
    public static final int BODY_LIMIT = 2500;
    public static final int DESCRIPTION_LIMIT = 60;
    public static final String RESOURCE = "knowledge/index.json";
    public static final KnowledgeIndex INSTANCE = new KnowledgeIndex();
    public static final String APP = "app";
    public static final String SITE = "site";
    public static final String SKILL = "skill";
    private static final List<String> KINDS = CollectionsKt.listOf((Object[]) new String[]{APP, SITE, SKILL});
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return KnowledgeIndex.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Regex DOMAIN = new Regex("[a-z0-9]+(?:-[a-z0-9]+)*(?:\\.[a-z0-9]+(?:-[a-z0-9]+)*)+");
    private static final Regex REF = new Regex("references/[A-Za-z0-9_./-]*[A-Za-z0-9_/-]");
    private static final Set<String> KEYS = SetsKt.setOf((Object[]) new String[]{"name", "display", "description", "packages", "domains", "aliases", "terms", "apps", "sites", AbstractCircuitBreaker.PROPERTY_NAME, "mode", "pace", "links", "package_aliases", "assistant", "assistant_entries", "assistant_wait_ms"});
    private static final Set<String> PACES = SetsKt.setOf("careful");
    private static final Regex ENTRY_REF = new Regex("\\b(app|site|skill):([a-z0-9](?:[a-z0-9.-]*[a-z0-9])?)");

    private KnowledgeIndex() {
    }

    public final List<String> getKINDS() {
        return KINDS;
    }

    public final String dirOf(String kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (Intrinsics.areEqual(kind, APP)) {
            return "knowledge/apps";
        }
        return Intrinsics.areEqual(kind, SITE) ? "knowledge/sites" : "skills";
    }

    public final String fileOf(String kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (Intrinsics.areEqual(kind, APP)) {
            return "APP.md";
        }
        return Intrinsics.areEqual(kind, SITE) ? "SITE.md" : "SKILL.md";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(false);
        Json.setPrettyPrint(true);
        Json.setPrettyPrintIndent(StringUtils.SPACE);
        return Unit.INSTANCE;
    }

    public final Set<String> getKEYS() {
        return KEYS;
    }

    public final Set<String> getPACES() {
        return PACES;
    }

    public final String encode(List<IndexEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Json json2 = json;
        json2.getSerializersModule();
        return json2.encodeToString(new ArrayListSerializer(IndexEntry.INSTANCE.serializer()), entries) + StringUtils.LF;
    }

    public final List<IndexEntry> decode(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Json json2 = json;
        json2.getSerializersModule();
        return (List) json2.decodeFromString(new ArrayListSerializer(IndexEntry.INSTANCE.serializer()), text);
    }

    /* JADX INFO: compiled from: KnowledgeIndex.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeIndex$Result;", "", "entries", "", "Lcom/wangzan101/mika/core/learn/knowledge/IndexEntry;", "errors", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getEntries", "()Ljava/util/List;", "getErrors", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final List<IndexEntry> entries;
        private final List<String> errors;

        public Result(List<IndexEntry> entries, List<String> errors) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.entries = entries;
            this.errors = errors;
        }

        public final List<IndexEntry> getEntries() {
            return this.entries;
        }

        public final List<String> getErrors() {
            return this.errors;
        }
    }

    public final Result build(File root) {
        Intrinsics.checkNotNullParameter(root, "root");
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> it = KINDS.iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                break;
            }
            final String next = it.next();
            File[] fileArrListFiles = new File(root, dirOf(next)).listFiles(new FileFilter() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda9
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return file.isDirectory();
                }
            });
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file : ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$build$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                }
            })) {
                final String str = dirOf(next) + "/" + file.getName();
                File file2 = new File(file, fileOf(next));
                if (file2.isFile()) {
                    Pair<Map<String, Object>, String> pair = FrontMatter.INSTANCE.parse(FilesKt.readText$default(file2, null, i, null));
                    Map<String, ? extends Object> map = (Map) pair.component1();
                    String strComponent2 = pair.component2();
                    Intrinsics.checkNotNull(file);
                    IndexEntry indexEntry = parse(next, file, map, strComponent2, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KnowledgeIndex.build$lambda$3(arrayList, str, next, (String) obj);
                        }
                    });
                    if (indexEntry != null) {
                        arrayList2.add(indexEntry);
                        linkedHashMap.put(indexEntry, strComponent2);
                    }
                    i = 1;
                } else {
                    arrayList.add(str + ": 缺少 " + fileOf(next));
                }
            }
        }
        crossCheck(root, arrayList2, linkedHashMap, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowledgeIndex.build$lambda$4(arrayList, (String) obj);
            }
        });
        Iterator<String> it2 = KINDS.iterator();
        while (it2.hasNext()) {
            File[] fileArrListFiles2 = new File(root, dirOf(it2.next())).listFiles(new FileFilter() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda12
                @Override // java.io.FileFilter
                public final boolean accept(File file3) {
                    return file3.isDirectory();
                }
            });
            if (fileArrListFiles2 == null) {
                fileArrListFiles2 = new File[0];
            }
            for (File file3 : fileArrListFiles2) {
                Intrinsics.checkNotNull(file3);
                for (File file4 : SequencesKt.filter(FilesKt.walkTopDown(file3), new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(KnowledgeIndex.build$lambda$8$lambda$6((File) obj));
                    }
                })) {
                    String text$default = FilesKt.readText$default(file4, null, 1, null);
                    String invariantSeparatorsPath = FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(file4, root));
                    if (StringsKt.contains$default((CharSequence) text$default, (CharSequence) "/Users/", false, 2, (Object) null)) {
                        arrayList.add(invariantSeparatorsPath + ": 出现了本机路径");
                    }
                }
            }
        }
        return new Result(CollectionsKt.sortedWith(arrayList2, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowledgeIndex.build$lambda$9((IndexEntry) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KnowledgeIndex.build$lambda$10((IndexEntry) obj);
            }
        })), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$3(List list, String str, String str2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        list.add(str + "/" + INSTANCE.fileOf(str2) + ": " + it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$4(List list, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        list.add(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean build$lambda$8$lambda$6(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile() && !Intrinsics.areEqual(it.getName(), "LICENSE.md");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable build$lambda$10(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable build$lambda$9(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(KINDS.indexOf(it.getKind()));
    }

    private final IndexEntry parse(final String kind, final File dir, Map<String, ? extends Object> m, String body, Function1<? super String, Unit> err) {
        String str;
        String str2;
        char c;
        Pair pair;
        if (m.isEmpty()) {
            err.invoke("缺少头部(--- 包起来的元数据)");
            return null;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Set<String> setKeySet = m.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!KEYS.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            parse$e(intRef, err, "头部有不认得的键 " + ((String) it.next()));
        }
        if (!Intrinsics.areEqual(kind, SKILL) && m.containsKey("terms")) {
            parse$e(intRef, err, "terms 只有技能能写;App 和网站用 aliases");
        }
        String str3 = parse$one(m, "name");
        if (str3 == null) {
            parse$e(intRef, err, "缺少 name");
            str = "";
        } else {
            str = str3;
        }
        if (!Intrinsics.areEqual(str, dir.getName())) {
            parse$e(intRef, err, "name(" + str + ")必须与目录名(" + dir.getName() + ")一致");
        }
        if (Intrinsics.areEqual(kind, SITE)) {
            if (!DOMAIN.matches(str)) {
                parse$e(intRef, err, "站点目录名必须是它的主域名(小写)");
            }
        } else if (!PersonalSkills.INSTANCE.getNAME().matches(str)) {
            parse$e(intRef, err, "名字只能用小写字母、数字和连字符");
        }
        String str4 = parse$one(m, "description");
        if (str4 == null) {
            parse$e(intRef, err, "缺少 description");
            str2 = "";
        } else {
            str2 = str4;
        }
        if (str2.codePointCount(0, str2.length()) > 60) {
            parse$e(intRef, err, "description 超过 60 字");
        }
        if (parse$one(m, "display") == null) {
            parse$e(intRef, err, "缺少 display");
        }
        if (StringsKt.isBlank(body)) {
            parse$e(intRef, err, "正文为空");
        }
        if (!Intrinsics.areEqual(kind, SKILL) && body.length() > 2500) {
            parse$e(intRef, err, "正文 " + body.length() + " 字,超过 2500;大段资料放附件");
        }
        List<String> list = parse$many(m, "packages");
        List<String> list2 = parse$many(m, "domains");
        String str5 = str2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            String lowerCase = ((String) it2.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList2.add(StringsKt.removePrefix(lowerCase, (CharSequence) "www."));
        }
        ArrayList arrayList3 = arrayList2;
        if (Intrinsics.areEqual(kind, APP)) {
            if (list.isEmpty()) {
                parse$e(intRef, err, "缺少 packages");
            }
            if (parse$one(m, AbstractCircuitBreaker.PROPERTY_NAME) == null) {
                parse$e(intRef, err, "缺少 open");
            }
        } else if (Intrinsics.areEqual(kind, SITE)) {
            if (arrayList3.isEmpty()) {
                parse$e(intRef, err, "缺少 domains");
            }
            if (!arrayList3.contains(str)) {
                parse$e(intRef, err, "目录名(" + str + ")要在 domains 里");
            }
            if (!CollectionsKt.contains(SetsKt.setOf((Object[]) new String[]{"desktop", "mobile"}), parse$one(m, "mode"))) {
                parse$e(intRef, err, "mode 只能是 desktop/mobile");
            }
        }
        String str6 = "pace";
        if (m.containsKey("pace")) {
            if (Intrinsics.areEqual(kind, SKILL)) {
                parse$e(intRef, err, "pace 只有 App 和网站能写");
            } else {
                Set<String> set = PACES;
                if (!CollectionsKt.contains(set, parse$one(m, "pace"))) {
                    parse$e(intRef, err, "pace 只能是 " + CollectionsKt.joinToString$default(set, "/", null, null, 0, null, null, 62, null));
                }
            }
        }
        List<String> list3 = parse$many(m, "links");
        Iterator it3 = list3.iterator();
        while (true) {
            c = '|';
            if (!it3.hasNext()) {
                break;
            }
            String str7 = (String) it3.next();
            Iterator it4 = it3;
            String str8 = str6;
            List listSplit$default = StringsKt.split$default((CharSequence) str7, new char[]{'|'}, false, 0, 6, (Object) null);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it5 = listSplit$default.iterator();
            while (it5.hasNext()) {
                arrayList5.add(StringsKt.trim((CharSequence) it5.next()).toString());
            }
            ArrayList arrayList6 = arrayList5;
            int size = arrayList6.size();
            if (2 > size || size >= 4) {
                parse$e(intRef, err, "links 每条写作「名称 | uri」或「名称 | uri | 包名」:" + str7);
            } else {
                ArrayList arrayList7 = arrayList6;
                if (!(arrayList7 instanceof Collection) || !arrayList7.isEmpty()) {
                    Iterator it6 = arrayList7.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            if (((String) it6.next()).length() == 0) {
                                parse$e(intRef, err, "links 每条写作「名称 | uri」或「名称 | uri | 包名」:" + str7);
                            }
                        }
                    }
                }
                String strCheck = LinkPolicy.INSTANCE.check(null, (String) arrayList6.get(1), (String) CollectionsKt.getOrNull(arrayList6, 2));
                if (strCheck != null) {
                    parse$e(intRef, err, "links 里的 " + arrayList6.get(1) + " 不能用:" + strCheck);
                }
            }
            arrayList3 = arrayList4;
            it3 = it4;
            str6 = str8;
        }
        String str9 = str6;
        ArrayList arrayList8 = arrayList3;
        List<String> list4 = parse$many(m, "package_aliases");
        ArrayList arrayList9 = new ArrayList();
        Iterator it7 = list4.iterator();
        while (it7.hasNext()) {
            String str10 = (String) it7.next();
            Iterator it8 = it7;
            List listSplit$default2 = StringsKt.split$default((CharSequence) str10, new char[]{c}, false, 0, 6, (Object) null);
            String str11 = str;
            ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it9 = listSplit$default2.iterator();
            while (it9.hasNext()) {
                arrayList10.add(StringsKt.trim((CharSequence) it9.next()).toString());
            }
            ArrayList arrayList11 = arrayList10;
            if (arrayList11.size() == 2 && list.contains(arrayList11.get(1))) {
                pair = TuplesKt.to(arrayList11.get(0), arrayList11.get(1));
            } else {
                parse$e(intRef, err, "package_aliases 每条写作「别名 | 包名」,包名要在 packages 里:" + str10);
                pair = null;
            }
            if (pair != null) {
                arrayList9.add(pair);
            }
            str = str11;
            it7 = it8;
            c = '|';
        }
        String str12 = str;
        Map map = MapsKt.toMap(arrayList9);
        List<SiteCommandDecl> listCommands = commands(kind, dir, new KnowledgeIndex$parse$commands$1(intRef, err));
        if (intRef.element > 0) {
            return null;
        }
        List list5 = SequencesKt.toList(SequencesKt.sorted(SequencesKt.map(SequencesKt.filter(FilesKt.walkTopDown(dir), new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(KnowledgeIndex.parse$lambda$25(kind, (File) obj2));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KnowledgeIndex.parse$lambda$26(dir, (File) obj2);
            }
        })));
        String str13 = parse$one(m, "display");
        Intrinsics.checkNotNull(str13);
        return new IndexEntry(kind, str12, str13, str5, list, arrayList8, parse$many(m, "aliases"), parse$many(m, "terms"), parse$many(m, "apps"), parse$many(m, "sites"), parse$one(m, AbstractCircuitBreaker.PROPERTY_NAME), parse$one(m, "mode"), parse$one(m, str9), list3, map, list5, listCommands);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void parse$e(Ref.IntRef intRef, Function1<? super String, Unit> function1, String str) {
        intRef.element++;
        function1.invoke(str);
    }

    private static final String parse$one(Map<String, ? extends Object> map, String str) {
        String string;
        Object obj = map.get(str);
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 == null || (string = StringsKt.trim((CharSequence) str2).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    private static final List<String> parse$many(Map<String, ? extends Object> map, String str) {
        Object obj = map.get(str);
        if (!(obj instanceof List)) {
            if (!(obj instanceof String)) {
                return CollectionsKt.emptyList();
            }
            List listListOf = CollectionsKt.listOf(StringsKt.trim((CharSequence) obj).toString());
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listListOf) {
                if (((String) obj2).length() > 0) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : (Iterable) obj) {
            if (obj3 instanceof String) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : arrayList4) {
            if (((String) obj4).length() > 0) {
                arrayList5.add(obj4);
            }
        }
        return arrayList5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parse$lambda$25(String str, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile() && !Intrinsics.areEqual(it.getName(), INSTANCE.fileOf(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parse$lambda$26(File file, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(it, file));
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0081 A[SYNTHETIC] */
    private final List<SiteCommandDecl> commands(String kind, File dir, Function1<? super String, Unit> err) {
        Set setEmptySet;
        SiteCommandDecl decl;
        File file = new File(dir, "scripts");
        File file2 = new File(file, "manifest.json");
        if (!file2.isFile()) {
            file2 = null;
        }
        if (file2 != null) {
            List<ScriptEntry> list = ScriptManifest.INSTANCE.parse(FilesKt.readText$default(file2, null, 1, null));
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ScriptEntry) it.next()).getFile());
            }
            setEmptySet = CollectionsKt.toSet(arrayList);
        } else {
            setEmptySet = null;
        }
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda8
            @Override // java.io.FileFilter
            public final boolean accept(File file3) {
                return KnowledgeIndex.commands$lambda$30(file3);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        List<File> listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$commands$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
            }
        });
        ArrayList arrayList2 = new ArrayList();
        for (File file3 : listSortedWith) {
            String str = "scripts/" + file3.getName();
            Intrinsics.checkNotNull(file3);
            String text$default = FilesKt.readText$default(file3, null, 1, null);
            boolean zIsCommand = SiteCommandFile.INSTANCE.isCommand(text$default);
            if (setEmptySet.contains(str)) {
                if (zIsCommand) {
                    err.invoke(str + " 既列在 scripts/manifest.json 里,又写了站点命令头部");
                }
            } else if (zIsCommand) {
                if (Intrinsics.areEqual(kind, SITE)) {
                    SiteCommandFile.Parsed parsed = SiteCommandFile.INSTANCE.parse(str, text$default);
                    Iterator<T> it2 = parsed.getErrors().iterator();
                    while (it2.hasNext()) {
                        err.invoke(str + ": " + ((String) it2.next()));
                    }
                    decl = parsed.getDecl();
                } else {
                    err.invoke(str + ": 站点命令只能写在站点知识里");
                }
                if (decl != null) {
                    arrayList2.add(decl);
                }
            } else if (Intrinsics.areEqual(kind, SITE)) {
                err.invoke(str + " 不在 scripts/manifest.json 里,也没有站点命令头部(/* mika-command)");
            }
            decl = null;
            if (decl != null) {
                arrayList2.add(decl);
            }
        }
        ArrayList arrayList3 = arrayList2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList3) {
            String name = ((SiteCommandDecl) obj).getName();
            Object obj2 = linkedHashMap.get(name);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(name, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((List) entry.getValue()).size() > 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it3 = linkedHashMap2.keySet().iterator();
        while (it3.hasNext()) {
            err.invoke("站点命令 " + ((String) it3.next()) + " 重复");
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean commands$lambda$30(File file) {
        if (!file.isFile()) {
            return false;
        }
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.endsWith$default(name, ".js", false, 2, (Object) null);
    }

    private static final String crossCheck$where(IndexEntry indexEntry) {
        return INSTANCE.dirOf(indexEntry.getKind()) + "/" + indexEntry.getName();
    }

    private final void crossCheck(final File root, List<IndexEntry> entries, Map<IndexEntry, String> bodies, Function1<? super String, Unit> err) {
        int i;
        int i2;
        Object obj;
        final IndexEntry indexEntry;
        List<IndexEntry> list = entries;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : list) {
            String name = ((IndexEntry) obj2).getName();
            Object obj3 = linkedHashMap.get(name);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(name, obj3);
            }
            ((List) obj3).add(obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((List) entry.getValue()).size() > 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            err.invoke("名字 " + ((String) entry2.getKey()) + " 重复:" + CollectionsKt.joinToString$default((List) entry2.getValue(), null, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return KnowledgeIndex.crossCheck$lambda$42$lambda$41((IndexEntry) obj4);
                }
            }, 31, null));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : list) {
            if (Intrinsics.areEqual(((IndexEntry) obj4).getKind(), APP)) {
                arrayList.add(obj4);
            }
        }
        ArrayList arrayList2 = arrayList;
        int i3 = 10;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj5 : arrayList2) {
            linkedHashMap3.put(((IndexEntry) obj5).getName(), obj5);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj6 : list) {
            if (Intrinsics.areEqual(((IndexEntry) obj6).getKind(), SITE)) {
                arrayList3.add(obj6);
            }
        }
        ArrayList arrayList4 = arrayList3;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList4, 10)), 16));
        for (Object obj7 : arrayList4) {
            linkedHashMap4.put(((IndexEntry) obj7).getName(), obj7);
        }
        Collection<IndexEntry> collectionValues = linkedHashMap3.values();
        ArrayList<Pair> arrayList5 = new ArrayList();
        for (IndexEntry indexEntry2 : collectionValues) {
            List<String> packages = indexEntry2.getPackages();
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(packages, 10));
            Iterator<T> it = packages.iterator();
            while (it.hasNext()) {
                arrayList6.add(TuplesKt.to((String) it.next(), indexEntry2));
            }
            CollectionsKt.addAll(arrayList5, arrayList6);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        for (Pair pair : arrayList5) {
            String str = (String) pair.getFirst();
            Object obj8 = linkedHashMap5.get(str);
            if (obj8 == null) {
                obj8 = (List) new ArrayList();
                linkedHashMap5.put(str, obj8);
            }
            ((List) obj8).add((IndexEntry) pair.getSecond());
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap5.entrySet()) {
            if (((List) entry3.getValue()).size() > 1) {
                linkedHashMap6.put(entry3.getKey(), entry3.getValue());
            }
        }
        for (Map.Entry entry4 : linkedHashMap6.entrySet()) {
            err.invoke("包名 " + ((String) entry4.getKey()) + " 被多个 App 声明:" + CollectionsKt.joinToString$default((List) entry4.getValue(), null, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj9) {
                    return KnowledgeIndex.crossCheck$lambda$53$lambda$52((IndexEntry) obj9);
                }
            }, 31, null));
        }
        Collection<IndexEntry> collectionValues2 = linkedHashMap4.values();
        ArrayList<Pair> arrayList7 = new ArrayList();
        for (IndexEntry indexEntry3 : collectionValues2) {
            List<String> domains = indexEntry3.getDomains();
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(domains, 10));
            Iterator<T> it2 = domains.iterator();
            while (it2.hasNext()) {
                arrayList8.add(TuplesKt.to((String) it2.next(), indexEntry3));
            }
            CollectionsKt.addAll(arrayList7, arrayList8);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        for (Pair pair2 : arrayList7) {
            String str2 = (String) pair2.getFirst();
            Object obj9 = linkedHashMap7.get(str2);
            if (obj9 == null) {
                obj9 = (List) new ArrayList();
                linkedHashMap7.put(str2, obj9);
            }
            ((List) obj9).add((IndexEntry) pair2.getSecond());
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        for (Map.Entry entry5 : linkedHashMap7.entrySet()) {
            if (((List) entry5.getValue()).size() > 1) {
                linkedHashMap8.put(entry5.getKey(), entry5.getValue());
            }
        }
        for (Map.Entry entry6 : linkedHashMap8.entrySet()) {
            err.invoke("域名 " + ((String) entry6.getKey()) + " 被多个站点声明:" + CollectionsKt.joinToString$default((List) entry6.getValue(), null, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj10) {
                    return KnowledgeIndex.crossCheck$lambda$60$lambda$59((IndexEntry) obj10);
                }
            }, 31, null));
        }
        for (IndexEntry indexEntry4 : entries) {
            List<String> sites = indexEntry4.getSites();
            ArrayList arrayList9 = new ArrayList();
            for (Object obj10 : sites) {
                if (!linkedHashMap4.containsKey((String) obj10)) {
                    arrayList9.add(obj10);
                }
            }
            Iterator it3 = arrayList9.iterator();
            while (it3.hasNext()) {
                err.invoke(crossCheck$where(indexEntry4) + ": sites 里的 " + ((String) it3.next()) + " 不存在");
            }
            List<String> apps = indexEntry4.getApps();
            ArrayList arrayList10 = new ArrayList();
            for (Object obj11 : apps) {
                if (!linkedHashMap3.containsKey((String) obj11)) {
                    arrayList10.add(obj11);
                }
            }
            Iterator it4 = arrayList10.iterator();
            while (it4.hasNext()) {
                err.invoke(crossCheck$where(indexEntry4) + ": apps 里的 " + ((String) it4.next()) + " 不存在");
            }
            if (Intrinsics.areEqual(indexEntry4.getKind(), APP)) {
                List<String> sites2 = indexEntry4.getSites();
                ArrayList arrayList11 = new ArrayList();
                Iterator<T> it5 = sites2.iterator();
                while (it5.hasNext()) {
                    IndexEntry indexEntry5 = (IndexEntry) linkedHashMap4.get((String) it5.next());
                    if (indexEntry5 != null) {
                        arrayList11.add(indexEntry5);
                    }
                }
                ArrayList arrayList12 = new ArrayList();
                for (Object obj12 : arrayList11) {
                    if (!((IndexEntry) obj12).getApps().contains(indexEntry4.getName())) {
                        arrayList12.add(obj12);
                    }
                }
                Iterator it6 = arrayList12.iterator();
                while (it6.hasNext()) {
                    err.invoke(crossCheck$where((IndexEntry) it6.next()) + ": apps 里缺少 " + indexEntry4.getName() + "(" + crossCheck$where(indexEntry4) + " 关联了它)");
                }
            }
            if (Intrinsics.areEqual(indexEntry4.getKind(), SITE)) {
                List<String> apps2 = indexEntry4.getApps();
                ArrayList arrayList13 = new ArrayList();
                Iterator<T> it7 = apps2.iterator();
                while (it7.hasNext()) {
                    IndexEntry indexEntry6 = (IndexEntry) linkedHashMap3.get((String) it7.next());
                    if (indexEntry6 != null) {
                        arrayList13.add(indexEntry6);
                    }
                }
                ArrayList arrayList14 = new ArrayList();
                for (Object obj13 : arrayList13) {
                    if (!((IndexEntry) obj13).getSites().contains(indexEntry4.getName())) {
                        arrayList14.add(obj13);
                    }
                }
                Iterator it8 = arrayList14.iterator();
                while (it8.hasNext()) {
                    err.invoke(crossCheck$where((IndexEntry) it8.next()) + ": sites 里缺少 " + indexEntry4.getName() + "(" + crossCheck$where(indexEntry4) + " 关联了它)");
                }
            }
            i3 = 10;
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, i3)), 16));
        for (Object obj14 : list) {
            IndexEntry indexEntry7 = (IndexEntry) obj14;
            linkedHashMap9.put(TuplesKt.to(indexEntry7.getKind(), indexEntry7.getName()), obj14);
        }
        Iterator<IndexEntry> it9 = entries.iterator();
        while (it9.hasNext()) {
            IndexEntry next = it9.next();
            File file = new File(root, crossCheck$where(next));
            List listListOf = CollectionsKt.listOf(TuplesKt.to(fileOf(next.getKind()), MapsKt.getValue(bodies, next)));
            List<String> files = next.getFiles();
            ArrayList arrayList15 = new ArrayList();
            Iterator<T> it10 = files.iterator();
            while (true) {
                i = 2;
                i2 = 0;
                obj = null;
                if (!it10.hasNext()) {
                    break;
                }
                Object next2 = it10.next();
                Iterator<IndexEntry> it11 = it9;
                if (StringsKt.endsWith$default((String) next2, ".md", false, 2, (Object) null)) {
                    arrayList15.add(next2);
                }
                it9 = it11;
            }
            Iterator<IndexEntry> it12 = it9;
            ArrayList<String> arrayList16 = arrayList15;
            ArrayList arrayList17 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList16, 10));
            for (String str3 : arrayList16) {
                arrayList17.add(TuplesKt.to(str3, FilesKt.readText$default(new File(file, str3), null, 1, null)));
            }
            Iterator it13 = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList17).iterator();
            while (it13.hasNext()) {
                Pair pair3 = (Pair) it13.next();
                String str4 = (String) pair3.component1();
                Iterator<String> it14 = StringsKt.lines((String) pair3.component2()).iterator();
                while (it14.hasNext()) {
                    String next3 = it14.next();
                    List list2 = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(ENTRY_REF, next3, i2, i, obj), new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj15) {
                            return KnowledgeIndex.crossCheck$lambda$74((MatchResult) obj15);
                        }
                    }));
                    ArrayList<Pair> arrayList18 = new ArrayList();
                    for (Object obj15 : list2) {
                        if (!linkedHashMap9.containsKey((Pair) obj15)) {
                            arrayList18.add(obj15);
                        }
                    }
                    for (Pair pair4 : arrayList18) {
                        err.invoke(crossCheck$where(next) + "/" + str4 + ": 提到的 " + ((String) pair4.component1()) + ":" + ((String) pair4.component2()) + " 不存在");
                        it13 = it13;
                        it14 = it14;
                    }
                    Iterator it15 = it13;
                    Iterator<String> it16 = it14;
                    Pair pair5 = (Pair) CollectionsKt.singleOrNull(list2);
                    if (pair5 == null || (indexEntry = (IndexEntry) linkedHashMap9.get(pair5)) == null) {
                        indexEntry = next;
                    }
                    int i4 = 2;
                    Iterator it17 = SequencesKt.filter(SequencesKt.map(Regex.findAll$default(REF, next3, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj16) {
                            return KnowledgeIndex.crossCheck$lambda$78((MatchResult) obj16);
                        }
                    }), new Function1() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj16) {
                            return Boolean.valueOf(KnowledgeIndex.crossCheck$lambda$79(root, indexEntry, (String) obj16));
                        }
                    }).iterator();
                    while (it17.hasNext()) {
                        err.invoke(crossCheck$where(next) + "/" + str4 + ": 附件 " + ((String) it17.next()) + " 不存在于 " + crossCheck$where(indexEntry));
                        i4 = 2;
                    }
                    i = i4;
                    i2 = 0;
                    it13 = it15;
                    it14 = it16;
                    obj = null;
                }
            }
            File file2 = new File(file, "scripts/manifest.json");
            if (!file2.isFile()) {
                file2 = null;
            }
            if (file2 != null) {
                List<ScriptEntry> list3 = ScriptManifest.INSTANCE.parse(FilesKt.readText$default(file2, null, 1, null));
                ArrayList arrayList19 = new ArrayList();
                for (Object obj16 : list3) {
                    ScriptEntry scriptEntry = (ScriptEntry) obj16;
                    if (scriptEntry.getRunnable() && !new File(file, scriptEntry.getFile()).isFile()) {
                        arrayList19.add(obj16);
                    }
                }
                Iterator it18 = arrayList19.iterator();
                while (it18.hasNext()) {
                    err.invoke(crossCheck$where(next) + ": 清单里标为可运行的 " + ((ScriptEntry) it18.next()).getFile() + " 不存在");
                }
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            it9 = it12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence crossCheck$lambda$42$lambda$41(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return crossCheck$where(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence crossCheck$lambda$53$lambda$52(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return crossCheck$where(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence crossCheck$lambda$60$lambda$59(IndexEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return crossCheck$where(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair crossCheck$lambda$74(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(it.getGroupValues().get(1), it.getGroupValues().get(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String crossCheck$lambda$78(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean crossCheck$lambda$79(File file, IndexEntry indexEntry, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !new File(new File(file, crossCheck$where(indexEntry)), it).exists();
    }

    @JvmStatic
    public static final void main(String[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        KnowledgeIndex knowledgeIndex = INSTANCE;
        Result resultBuild = knowledgeIndex.build(new File(args[0]));
        if (!resultBuild.getErrors().isEmpty()) {
            System.err.println("内置知识校验没通过(" + resultBuild.getErrors().size() + " 处):");
            Iterator<T> it = resultBuild.getErrors().iterator();
            while (it.hasNext()) {
                System.err.println("  " + ((String) it.next()));
            }
            System.exit(1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        File file = new File(args[1]);
        file.getParentFile().mkdirs();
        FilesKt.writeText$default(file, knowledgeIndex.encode(resultBuild.getEntries()), null, 2, null);
        final List<IndexEntry> entries = resultBuild.getEntries();
        System.out.println((Object) ("knowledge index: " + GroupingKt.eachCount(new Grouping<IndexEntry, String>() { // from class: com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex$main$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<IndexEntry> sourceIterator() {
                return entries.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(IndexEntry element) {
                return element.getKind();
            }
        })));
    }
}
