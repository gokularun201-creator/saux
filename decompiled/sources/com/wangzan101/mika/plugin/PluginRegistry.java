package com.wangzan101.mika.plugin;

import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.core.learn.skills.PluginSkills;
import com.wangzan101.mika.core.tool.PluginToolSpec;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: PluginRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 62\u00020\u0001:\u000256B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010!\u001a\u00020\u001eJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0010\u0010#\u001a\u0004\u0018\u00010\u00162\u0006\u0010$\u001a\u00020\u0007J\u0010\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010$\u001a\u00020\u0007J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0015J\u0006\u0010)\u001a\u00020\u000bJ\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u0016J\u0016\u0010-\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00072\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020/2\u0006\u0010$\u001a\u00020\u0007J\u0010\u00101\u001a\u0004\u0018\u00010\u00032\u0006\u0010$\u001a\u00020\u0007J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0016\u00103\u001a\u00020\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u00067"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginRegistry;", "", "filesDir", "Ljava/io/File;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "appVersion", "", "log", "Lkotlin/Function2;", "", "", "<init>", "(Ljava/io/File;Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "root", "file", "json", "Lkotlinx/serialization/json/Json;", "lock", "_plugins", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/plugin/PluginRecord;", "plugins", "Lkotlinx/coroutines/flow/StateFlow;", "getPlugins", "()Lkotlinx/coroutines/flow/StateFlow;", "skills", "Lcom/wangzan101/mika/plugin/PluginSkillsProvider;", "skillsProvider", "Lcom/wangzan101/mika/core/learn/skills/PluginSkills;", "getSkillsProvider", "()Lcom/wangzan101/mika/core/learn/skills/PluginSkills;", "skillsSnapshot", "enabledPlugins", "record", "id", "manifest", "Lcom/wangzan101/mika/plugin/PluginManifest;", "toolSpecs", "Lcom/wangzan101/mika/core/tool/PluginToolSpec;", "reload", "reloadAsync", "Lkotlinx/coroutines/Job;", "install", "setEnabled", PocketGuardManager.ENABLED, "", "uninstall", "pluginDir", "readRegistry", "writeRegistry", "records", "RegistryFile", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginRegistry {

    @Deprecated
    public static final String REGISTRY = "registry.json";

    @Deprecated
    public static final String STAGING = ".staging";

    @Deprecated
    public static final String TRASH = ".trash";
    private final MutableStateFlow<List<PluginRecord>> _plugins;
    private final String appVersion;
    private final File file;
    private final File filesDir;
    private final Json json;
    private final Object lock;
    private final Function2<String, Throwable, Unit> log;
    private final StateFlow<List<PluginRecord>> plugins;
    private final File root;
    private final CoroutineScope scope;
    private final PluginSkillsProvider skills;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public PluginRegistry(File filesDir, CoroutineScope scope, String appVersion, Function2<? super String, ? super Throwable, Unit> log) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(log, "log");
        this.filesDir = filesDir;
        this.scope = scope;
        this.appVersion = appVersion;
        this.log = log;
        File file = new File(filesDir, "plugins");
        this.root = file;
        this.file = new File(file, REGISTRY);
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.plugin.PluginRegistry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PluginRegistry.json$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        this.lock = new Object();
        MutableStateFlow<List<PluginRecord>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._plugins = MutableStateFlow;
        this.plugins = FlowKt.asStateFlow(MutableStateFlow);
        this.skills = new PluginSkillsProvider(new Function0() { // from class: com.wangzan101.mika.plugin.PluginRegistry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PluginRegistry.skills$lambda$2(this.f$0);
            }
        }, file, log);
        reload();
    }

    public /* synthetic */ PluginRegistry(File file, CoroutineScope coroutineScope, String str, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, coroutineScope, (i & 4) != 0 ? BuildConfig.VERSION_NAME : str, (i & 8) != 0 ? new Function2() { // from class: com.wangzan101.mika.plugin.PluginRegistry$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PluginRegistry._init_$lambda$0((String) obj, (Throwable) obj2);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setPrettyPrint(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final StateFlow<List<PluginRecord>> getPlugins() {
        return this.plugins;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List skills$lambda$2(PluginRegistry pluginRegistry) {
        return pluginRegistry._plugins.getValue();
    }

    public final PluginSkills getSkillsProvider() {
        return this.skills;
    }

    public final PluginSkills skillsSnapshot() {
        return this.skills.snapshot();
    }

    public final List<PluginRecord> enabledPlugins() {
        List<PluginRecord> value = this._plugins.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((PluginRecord) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final PluginRecord record(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this._plugins.getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((PluginRecord) next).getId(), id)) {
                return (PluginRecord) next;
            }
        }
        next = null;
        return (PluginRecord) next;
    }

    public final PluginManifest manifest(String id) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!PluginManifest.INSTANCE.getID().matches(id)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginRegistry pluginRegistry = this;
            objM9749constructorimpl = Result.m9749constructorimpl(PluginManifest.INSTANCE.parse(FilesKt.readText$default(new File(new File(this.root, id), "manifest.json"), null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            this.log.invoke("could not read manifest of " + id, thM9752exceptionOrNullimpl);
        }
        return (PluginManifest) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final List<PluginToolSpec> toolSpecs() {
        List listEmptyList;
        List<PluginRecord> listEnabledPlugins = enabledPlugins();
        ArrayList arrayList = new ArrayList();
        for (PluginRecord pluginRecord : listEnabledPlugins) {
            PluginManifest pluginManifestManifest = manifest(pluginRecord.getId());
            if (pluginManifestManifest == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                File filePluginDir = pluginDir(pluginRecord.getId());
                if (filePluginDir == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    List<PluginToolDecl> tools = pluginManifestManifest.getTools();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(tools, 10));
                    for (PluginToolDecl pluginToolDecl : tools) {
                        String str = "plugin_" + StringsKt.replace$default(pluginRecord.getId(), '.', '_', false, 4, (Object) null) + "_" + pluginToolDecl.getName();
                        String description = pluginToolDecl.getDescription();
                        String script = pluginToolDecl.getScript();
                        if (script == null) {
                            script = "";
                        }
                        JsonObject inputSchema = pluginToolDecl.getInputSchema();
                        if (inputSchema == null) {
                            inputSchema = new JsonObject(MapsKt.emptyMap());
                        }
                        arrayList2.add(new PluginToolSpec(str, description, script, filePluginDir, inputSchema, pluginToolDecl.getTimeoutSec(), PluginRegistryKt.toRisk(pluginToolDecl.getRisk())));
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (hashSet.add(((PluginToolSpec) obj).getName())) {
                            arrayList3.add(obj);
                        }
                    }
                    listEmptyList = arrayList3;
                }
            }
            CollectionsKt.addAll(arrayList, listEmptyList);
        }
        return arrayList;
    }

    public final void reload() {
        ArrayList arrayListEmptyList;
        Object objM9749constructorimpl;
        synchronized (this.lock) {
            this.root.mkdirs();
            List<PluginRecord> registry = readRegistry();
            List<PluginRecord> list = registry;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((PluginRecord) obj).getId(), obj);
            }
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = this.root.listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList2 = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isDirectory() && !Intrinsics.areEqual(file.getName(), STAGING) && !Intrinsics.areEqual(file.getName(), TRASH)) {
                        arrayList2.add(file);
                    }
                }
                arrayListEmptyList = arrayList2;
            } else {
                arrayListEmptyList = null;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            for (File file2 : CollectionsKt.sortedWith(arrayListEmptyList, new Comparator() { // from class: com.wangzan101.mika.plugin.PluginRegistry$reload$lambda$17$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                }
            })) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PluginRegistry pluginRegistry = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(PluginManifest.INSTANCE.parse(FilesKt.readText$default(new File(file2, "manifest.json"), null, 1, null)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    this.log.invoke("could not read " + file2.getName() + "/manifest.json", thM9752exceptionOrNullimpl);
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                PluginManifest pluginManifest = (PluginManifest) objM9749constructorimpl;
                if (pluginManifest != null) {
                    if (!Intrinsics.areEqual(pluginManifest.getId(), file2.getName())) {
                        this.log.invoke("ignoring " + file2.getName() + ": manifest id is " + pluginManifest.getId(), null);
                    } else if (pluginManifest.validate(this.appVersion).isEmpty()) {
                        PluginRecord pluginRecord = (PluginRecord) linkedHashMap.get(pluginManifest.getId());
                        ArrayList arrayList3 = arrayList;
                        String id = pluginManifest.getId();
                        String name = pluginManifest.getName();
                        String version = pluginManifest.getVersion();
                        boolean enabled = pluginRecord != null ? pluginRecord.getEnabled() : true;
                        long installedAt = pluginRecord != null ? pluginRecord.getInstalledAt() : file2.lastModified();
                        List<PluginSkillDecl> skills = pluginManifest.getSkills();
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(skills, 10));
                        Iterator<T> it = skills.iterator();
                        while (it.hasNext()) {
                            arrayList4.add(((PluginSkillDecl) it.next()).getName());
                        }
                        arrayList3.add(new PluginRecord(id, name, version, enabled, installedAt, arrayList4, pluginManifest.getDescription(), pluginManifest.getPermissions()));
                    }
                }
            }
            List<PluginRecord> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.plugin.PluginRegistry$reload$lambda$17$$inlined$sortedBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String lowerCase = ((PluginRecord) t).getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = ((PluginRecord) t2).getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            });
            this._plugins.setValue(listSortedWith);
            if (!Intrinsics.areEqual(listSortedWith, registry)) {
                writeRegistry(listSortedWith);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.plugin.PluginRegistry$reloadAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: PluginRegistry.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.plugin.PluginRegistry$reloadAsync$1", f = "PluginRegistry.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PluginRegistry.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PluginRegistry.this.reload();
            return Unit.INSTANCE;
        }
    }

    public final Job reloadAsync() {
        return BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final void install(PluginRecord record) {
        Object next;
        Intrinsics.checkNotNullParameter(record, "record");
        synchronized (this.lock) {
            Iterator<T> it = this._plugins.getValue().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((PluginRecord) next).getId(), record.getId()));
            PluginRecord pluginRecord = (PluginRecord) next;
            PluginRecord pluginRecordCopy = record.copy((231 & 1) != 0 ? record.id : null, (231 & 2) != 0 ? record.name : null, (231 & 4) != 0 ? record.version : null, (231 & 8) != 0 ? record.enabled : pluginRecord != null ? pluginRecord.getEnabled() : true, (231 & 16) != 0 ? record.installedAt : pluginRecord != null ? pluginRecord.getInstalledAt() : record.getInstalledAt(), (231 & 32) != 0 ? record.skillNames : null, (231 & 64) != 0 ? record.description : null, (231 & 128) != 0 ? record.permissions : null);
            List<PluginRecord> value = this._plugins.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (!Intrinsics.areEqual(((PluginRecord) obj).getId(), pluginRecordCopy.getId())) {
                    arrayList.add(obj);
                }
            }
            List<PluginRecord> listSortedWith = CollectionsKt.sortedWith(CollectionsKt.plus((Collection<? extends PluginRecord>) arrayList, pluginRecordCopy), new Comparator() { // from class: com.wangzan101.mika.plugin.PluginRegistry$install$lambda$21$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String lowerCase = ((PluginRecord) t).getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = ((PluginRecord) t2).getName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            });
            this._plugins.setValue(listSortedWith);
            writeRegistry(listSortedWith);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setEnabled(String id, boolean enabled) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            List<PluginRecord> value = this._plugins.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (PluginRecord pluginRecordCopy : value) {
                if (Intrinsics.areEqual(pluginRecordCopy.getId(), id)) {
                    pluginRecordCopy = pluginRecordCopy.copy((231 & 1) != 0 ? pluginRecordCopy.id : null, (231 & 2) != 0 ? pluginRecordCopy.name : null, (231 & 4) != 0 ? pluginRecordCopy.version : null, (231 & 8) != 0 ? pluginRecordCopy.enabled : enabled, (231 & 16) != 0 ? pluginRecordCopy.installedAt : 0L, (231 & 32) != 0 ? pluginRecordCopy.skillNames : null, (231 & 64) != 0 ? pluginRecordCopy.description : null, (231 & 128) != 0 ? pluginRecordCopy.permissions : null);
                }
                arrayList.add(pluginRecordCopy);
            }
            ArrayList arrayList2 = arrayList;
            this._plugins.setValue(arrayList2);
            writeRegistry(arrayList2);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean uninstall(String id) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            z = false;
            if (PluginManifest.INSTANCE.getID().matches(id)) {
                List<PluginRecord> value = this._plugins.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    if (!Intrinsics.areEqual(((PluginRecord) obj).getId(), id)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.size() != this._plugins.getValue().size()) {
                    FilesKt.deleteRecursively(new File(this.root, id));
                    this._plugins.setValue(arrayList2);
                    writeRegistry(arrayList2);
                    z = true;
                }
            }
        }
        return z;
    }

    public final File pluginDir(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (PluginManifest.INSTANCE.getID().matches(id)) {
            List<PluginRecord> value = this._plugins.getValue();
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((PluginRecord) it.next()).getId(), id)) {
                        return new File(this.root, id);
                    }
                }
            }
        }
        return null;
    }

    private final List<PluginRecord> readRegistry() {
        Object objM9749constructorimpl;
        if (!this.file.isFile()) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginRegistry pluginRegistry = this;
            Json json = this.json;
            String text$default = FilesKt.readText$default(this.file, null, 1, null);
            json.getSerializersModule();
            objM9749constructorimpl = Result.m9749constructorimpl(((RegistryFile) json.decodeFromString(RegistryFile.INSTANCE.serializer(), text$default)).getPlugins());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            this.log.invoke("could not read registry.json", thM9752exceptionOrNullimpl);
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return (List) objM9749constructorimpl;
    }

    private final void writeRegistry(List<PluginRecord> records) {
        this.root.mkdirs();
        File file = new File(this.root, "registry.json.tmp");
        Json json = this.json;
        RegistryFile registryFile = new RegistryFile(0, records, 1, (DefaultConstructorMarker) null);
        json.getSerializersModule();
        FilesKt.writeText$default(file, json.encodeToString(RegistryFile.INSTANCE.serializer(), registryFile), null, 2, null);
        if (file.renameTo(this.file)) {
            return;
        }
        this.file.delete();
        if (!file.renameTo(this.file)) {
            throw new IllegalStateException("cannot write registry.json".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PluginRegistry.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginRegistry$RegistryFile;", "", "schema", "", "plugins", "", "Lcom/wangzan101/mika/plugin/PluginRecord;", "<init>", "(ILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSchema", "()I", "getPlugins", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    static final /* data */ class RegistryFile {
        private final List<PluginRecord> plugins;
        private final int schema;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.plugin.PluginRegistry$RegistryFile$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PluginRegistry.RegistryFile._childSerializers$_anonymous_();
            }
        })};

        /* JADX WARN: Multi-variable type inference failed */
        public RegistryFile() {
            this(0, (List) null, 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(PluginRecord$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RegistryFile copy$default(RegistryFile registryFile, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = registryFile.schema;
            }
            if ((i2 & 2) != 0) {
                list = registryFile.plugins;
            }
            return registryFile.copy(i, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSchema() {
            return this.schema;
        }

        public final List<PluginRecord> component2() {
            return this.plugins;
        }

        public final RegistryFile copy(int schema, List<PluginRecord> plugins) {
            Intrinsics.checkNotNullParameter(plugins, "plugins");
            return new RegistryFile(schema, plugins);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegistryFile)) {
                return false;
            }
            RegistryFile registryFile = (RegistryFile) other;
            return this.schema == registryFile.schema && Intrinsics.areEqual(this.plugins, registryFile.plugins);
        }

        public int hashCode() {
            return (Integer.hashCode(this.schema) * 31) + this.plugins.hashCode();
        }

        public String toString() {
            return "RegistryFile(schema=" + this.schema + ", plugins=" + this.plugins + ")";
        }

        /* JADX INFO: compiled from: PluginRegistry.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginRegistry$RegistryFile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/plugin/PluginRegistry$RegistryFile;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<RegistryFile> serializer() {
                return PluginRegistry$RegistryFile$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ RegistryFile(int i, int i2, List list, SerializationConstructorMarker serializationConstructorMarker) {
            this.schema = (i & 1) == 0 ? 1 : i2;
            if ((i & 2) == 0) {
                this.plugins = CollectionsKt.emptyList();
            } else {
                this.plugins = list;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_release(RegistryFile self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.schema != 1) {
                output.encodeIntElement(serialDesc, 0, self.schema);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.plugins, CollectionsKt.emptyList())) {
                return;
            }
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.plugins);
        }

        public RegistryFile(int i, List<PluginRecord> plugins) {
            Intrinsics.checkNotNullParameter(plugins, "plugins");
            this.schema = i;
            this.plugins = plugins;
        }

        public /* synthetic */ RegistryFile(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final List<PluginRecord> getPlugins() {
            return this.plugins;
        }

        public final int getSchema() {
            return this.schema;
        }
    }

    /* JADX INFO: compiled from: PluginRegistry.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginRegistry$Companion;", "", "<init>", "()V", "REGISTRY", "", "STAGING", "TRASH", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
