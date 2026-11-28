package com.wangzan101.mika.plugin;

import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.skills.PluginSkills;
import com.wangzan101.mika.core.learn.skills.PluginSkillsKt;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PluginSkillsProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eBA\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004H\u0016J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0006\u0010\u0014\u001a\u00020\u0001J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004H\u0002J\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\nH\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginSkillsProvider;", "Lcom/wangzan101/mika/core/learn/skills/PluginSkills;", "plugins", "Lkotlin/Function0;", "", "Lcom/wangzan101/mika/plugin/PluginRecord;", "root", "Ljava/io/File;", "log", "Lkotlin/Function2;", "", "", "", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/io/File;Lkotlin/jvm/functions/Function2;)V", "entries", "Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;", "read", "info", "file", "snapshot", "load", "Lcom/wangzan101/mika/plugin/PluginSkillsProvider$SkillRef;", "ref", "record", "pluginDir", KnowledgeIndex.SKILL, "Lcom/wangzan101/mika/plugin/PluginSkillDecl;", "readFile", "SkillRef", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginSkillsProvider implements PluginSkills {

    @Deprecated
    public static final String SKILL_FILE = "SKILL.md";
    private final Function2<String, Throwable, Unit> log;
    private final Function0<List<PluginRecord>> plugins;
    private final File root;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public PluginSkillsProvider(Function0<? extends List<PluginRecord>> plugins, File root, Function2<? super String, ? super Throwable, Unit> log) {
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(log, "log");
        this.plugins = plugins;
        this.root = root;
        this.log = log;
    }

    public /* synthetic */ PluginSkillsProvider(Function0 function0, File file, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, file, (i & 4) != 0 ? new Function2() { // from class: com.wangzan101.mika.plugin.PluginSkillsProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PluginSkillsProvider._init_$lambda$0((String) obj, (Throwable) obj2);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: PluginSkillsProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginSkillsProvider$SkillRef;", "", "pluginId", "", "info", "Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;", "markdown", "Ljava/io/File;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;Ljava/io/File;)V", "getPluginId", "()Ljava/lang/String;", "getInfo", "()Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;", "getMarkdown", "()Ljava/io/File;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class SkillRef {
        private final GuideInfo info;
        private final File markdown;
        private final String pluginId;

        public SkillRef(String pluginId, GuideInfo info, File markdown) {
            Intrinsics.checkNotNullParameter(pluginId, "pluginId");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            this.pluginId = pluginId;
            this.info = info;
            this.markdown = markdown;
        }

        public final GuideInfo getInfo() {
            return this.info;
        }

        public final File getMarkdown() {
            return this.markdown;
        }

        public final String getPluginId() {
            return this.pluginId;
        }
    }

    @Override // com.wangzan101.mika.core.learn.skills.PluginSkills
    public List<GuideInfo> entries() {
        List<SkillRef> listLoad = load();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLoad, 10));
        Iterator<T> it = listLoad.iterator();
        while (it.hasNext()) {
            arrayList.add(((SkillRef) it.next()).getInfo());
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.learn.skills.PluginSkills
    public String read(GuideInfo info, String file) {
        Object next;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(file, "file");
        Iterator<T> it = load().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SkillRef) next).getInfo().getName(), info.getName()));
        SkillRef skillRef = (SkillRef) next;
        if (skillRef != null) {
            return readFile(skillRef, file);
        }
        return null;
    }

    public final PluginSkills snapshot() {
        final List<SkillRef> listLoad = load();
        return new PluginSkills() { // from class: com.wangzan101.mika.plugin.PluginSkillsProvider.snapshot.1
            @Override // com.wangzan101.mika.core.learn.skills.PluginSkills
            public List<GuideInfo> entries() {
                List<SkillRef> list = listLoad;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((SkillRef) it.next()).getInfo());
                }
                return arrayList;
            }

            @Override // com.wangzan101.mika.core.learn.skills.PluginSkills
            public String read(GuideInfo info, String file) {
                Object next;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(file, "file");
                Iterator<T> it = listLoad.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((SkillRef) next).getInfo().getName(), info.getName()));
                SkillRef skillRef = (SkillRef) next;
                if (skillRef != null) {
                    return this.readFile(skillRef, file);
                }
                return null;
            }
        };
    }

    private final List<SkillRef> load() {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        ArrayList arrayList = new ArrayList();
        List<PluginRecord> listInvoke = this.plugins.invoke();
        ArrayList<PluginRecord> arrayList2 = new ArrayList();
        for (Object obj : listInvoke) {
            if (((PluginRecord) obj).getEnabled()) {
                arrayList2.add(obj);
            }
        }
        for (PluginRecord pluginRecord : arrayList2) {
            File file = new File(this.root, pluginRecord.getId());
            try {
                Result.Companion companion = Result.INSTANCE;
                PluginSkillsProvider pluginSkillsProvider = this;
                objM9749constructorimpl = Result.m9749constructorimpl(PluginManifest.INSTANCE.parse(FilesKt.readText$default(new File(file, "manifest.json"), null, 1, null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                this.log.invoke("could not read manifest of " + pluginRecord.getId(), thM9752exceptionOrNullimpl);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            PluginManifest pluginManifest = (PluginManifest) objM9749constructorimpl;
            if (pluginManifest != null) {
                for (PluginSkillDecl pluginSkillDecl : pluginManifest.getSkills()) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        PluginSkillsProvider pluginSkillsProvider2 = this;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ref(pluginRecord, file, pluginSkillDecl));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                    if (thM9752exceptionOrNullimpl2 != null) {
                        this.log.invoke("could not load skill " + pluginRecord.getId() + "/" + pluginSkillDecl.getName(), thM9752exceptionOrNullimpl2);
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                        objM9749constructorimpl2 = null;
                    }
                    SkillRef skillRef = (SkillRef) objM9749constructorimpl2;
                    if (skillRef != null) {
                        arrayList.add(skillRef);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0115  */
    /* JADX WARN: Code duplicated, block: B:30:0x011d  */
    private final SkillRef ref(PluginRecord record, File pluginDir, PluginSkillDecl skill) throws IOException {
        String strRef$one;
        if (!PluginManifest.INSTANCE.getSKILL_NAME().matches(skill.getName())) {
            return null;
        }
        if (!Intrinsics.areEqual(skill.getPath(), "skills/" + skill.getName()) || StringsKt.contains$default((CharSequence) skill.getPath(), (CharSequence) "..", false, 2, (Object) null)) {
            return null;
        }
        File canonicalFile = pluginDir.getCanonicalFile();
        File canonicalFile2 = new File(canonicalFile, skill.getPath()).getCanonicalFile();
        String path = canonicalFile2.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        if (!StringsKt.startsWith$default(path, canonicalFile.getPath() + File.separator, false, 2, (Object) null)) {
            return null;
        }
        File file = new File(canonicalFile2, "SKILL.md");
        if (!file.isFile()) {
            return null;
        }
        String path2 = file.getCanonicalFile().getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        if (!StringsKt.startsWith$default(path2, canonicalFile2.getPath() + File.separator, false, 2, (Object) null)) {
            return null;
        }
        Pair<Map<String, Object>, String> pair = FrontMatter.INSTANCE.parse(FilesKt.readText$default(file, null, 1, null));
        Map<String, Object> mapComponent1 = pair.component1();
        if (StringsKt.isBlank(pair.component2())) {
            return null;
        }
        List<String> listRef$many = ref$many(mapComponent1, "apps");
        List<String> listRef$many2 = ref$many(mapComponent1, "domains");
        String id = record.getId();
        String str = record.getId() + "/" + skill.getName();
        String display = skill.getDisplay();
        if (display == null) {
            strRef$one = ref$one(mapComponent1, "display");
            if (strRef$one == null) {
                strRef$one = skill.getName();
            }
        } else {
            strRef$one = display.length() > 0 ? display : null;
            if (strRef$one == null) {
                strRef$one = ref$one(mapComponent1, "display");
                if (strRef$one == null) {
                    strRef$one = skill.getName();
                }
            }
        }
        String str2 = strRef$one;
        String strRef$one2 = ref$one(mapComponent1, "description");
        if (strRef$one2 == null) {
            strRef$one2 = "";
        }
        List<String> list = listRef$many2;
        return new SkillRef(id, new GuideInfo(PluginSkillsKt.PLUGIN_KIND, str, str2, strRef$one2, ref$many(mapComponent1, "aliases"), CollectionsKt.plus((Collection) listRef$many, (Iterable) list), CollectionsKt.listOf("SKILL.md"), listRef$many, CollectionsKt.plus((Collection) ref$many(mapComponent1, "sites"), (Iterable) list)), file);
    }

    private static final String ref$one(Map<String, ? extends Object> map, String str) {
        Object obj = map.get(str);
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 == null || str2.length() <= 0) {
            return null;
        }
        return str2;
    }

    private static final List<String> ref$many(Map<String, ? extends Object> map, String str) {
        Object obj = map.get(str);
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return CollectionsKt.listOfNotNull(ref$one(map, str));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof String) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String readFile(SkillRef ref, String file) {
        Object objM9749constructorimpl;
        if (!Intrinsics.areEqual(file, "SKILL.md")) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginSkillsProvider pluginSkillsProvider = this;
            String second = FrontMatter.INSTANCE.parse(FilesKt.readText$default(ref.getMarkdown(), null, 1, null)).getSecond();
            if (StringsKt.isBlank(second)) {
                second = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(second);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            this.log.invoke("could not read " + ref.getInfo().getName(), thM9752exceptionOrNullimpl);
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    /* JADX INFO: compiled from: PluginSkillsProvider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginSkillsProvider$Companion;", "", "<init>", "()V", "SKILL_FILE", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
