package com.wangzan101.mika.settings;

import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RecommendedTasks.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0003-./B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJH\u0010\u0017\u001a\u00020\u00182 \b\u0002\u0010\u0019\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001a0\u000b0\u00052\u001e\u0010\u001b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001a0\u000b0\u0005J\"\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u000eJ1\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020\u0006J\u0016\u0010%\u001a\u0004\u0018\u00010\u001d2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bJ\b\u0010&\u001a\u0004\u0018\u00010\u001dJ\n\u0010'\u001a\u0004\u0018\u00010\u001dH\u0002J\u0016\u0010(\u001a\u00020\u00182\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0018\u0010)\u001a\u0004\u0018\u00010\u001d2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010*\u001a\u00020+H\u0002J\u0016\u0010,\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u00060"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore;", "", "file", "Ljava/io/File;", "ids", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "_tasks", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/settings/RecommendedTask;", "_unreadable", "", "loaded", "attempted", "tasks", "Lkotlinx/coroutines/flow/StateFlow;", "getTasks", "()Lkotlinx/coroutines/flow/StateFlow;", BlobChunks.UNREADABLE, "getUnreadable", "ensureLoaded", "", "retired", "Lkotlin/Pair;", "seed", "add", "Lcom/wangzan101/mika/settings/RecommendedTaskError;", TerminalActivity.EXTRA_TITLE, PageDialog.PROMPT, "fillIn", "update", "id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/wangzan101/mika/settings/RecommendedTaskError;", "delete", "reorder", "discardUnreadable", "guard", "publish", "commit", "read", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read;", "write", "Read", "Normalized", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendedTaskStore {
    public static final String FILE = "recommended-tasks-v2.json";
    public static final int MAX_TASKS = 50;
    public static final int PROMPT_MAX = 8000;
    public static final int TITLE_MAX = 500;
    private final MutableStateFlow<List<RecommendedTask>> _tasks;
    private final MutableStateFlow<Boolean> _unreadable;
    private boolean attempted;
    private final File file;
    private final Function0<String> ids;
    private boolean loaded;
    private final StateFlow<List<RecommendedTask>> tasks;
    private final StateFlow<Boolean> unreadable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public RecommendedTaskStore(File file, Function0<String> ids) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.file = file;
        this.ids = ids;
        MutableStateFlow<List<RecommendedTask>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._tasks = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._unreadable = MutableStateFlow2;
        this.tasks = FlowKt.asStateFlow(MutableStateFlow);
        this.unreadable = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public /* synthetic */ RecommendedTaskStore(File file, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.RecommendedTaskStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RecommendedTaskStore._init_$lambda$0();
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0() {
        return UUID.randomUUID().toString();
    }

    public final StateFlow<List<RecommendedTask>> getTasks() {
        return this.tasks;
    }

    public final StateFlow<Boolean> getUnreadable() {
        return this.unreadable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ensureLoaded$default(RecommendedTaskStore recommendedTaskStore, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.settings.RecommendedTaskStore$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollectionsKt.emptyList();
                }
            };
        }
        recommendedTaskStore.ensureLoaded(function0, function1);
    }

    public final synchronized void ensureLoaded(Function0<? extends List<Pair<String, String>>> retired, Function0<? extends List<Pair<String, String>>> seed) {
        ArrayList tasks;
        Intrinsics.checkNotNullParameter(retired, "retired");
        Intrinsics.checkNotNullParameter(seed, "seed");
        if (!this.loaded && !this.attempted) {
            this.attempted = true;
            Read read = read();
            if (Intrinsics.areEqual(read, Read.Missing.INSTANCE)) {
                List<Pair<String, String>> listInvoke = seed.invoke();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listInvoke.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    Normalized normalizedNormalize = INSTANCE.normalize((String) pair.component1(), (String) pair.component2());
                    Normalized.Ok ok = normalizedNormalize instanceof Normalized.Ok ? (Normalized.Ok) normalizedNormalize : null;
                    RecommendedTask recommendedTask = ok != null ? new RecommendedTask(this.ids.invoke(), ok.getTitle(), ok.getPrompt(), false, 8, null) : null;
                    if (recommendedTask != null) {
                        arrayList.add(recommendedTask);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (write(arrayList2)) {
                    publish(arrayList2);
                }
            } else if (read instanceof Read.Ok) {
                Set set = CollectionsKt.toSet(retired.invoke());
                if (set.isEmpty()) {
                    tasks = ((Read.Ok) read).getTasks();
                } else {
                    List<RecommendedTask> tasks2 = ((Read.Ok) read).getTasks();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : tasks2) {
                        RecommendedTask recommendedTask2 = (RecommendedTask) obj;
                        if (!set.contains(TuplesKt.to(recommendedTask2.getTitle(), recommendedTask2.getPrompt()))) {
                            arrayList3.add(obj);
                        }
                    }
                    tasks = arrayList3;
                }
                publish(tasks);
            } else {
                if (!Intrinsics.areEqual(read, Read.Corrupt.INSTANCE) && !Intrinsics.areEqual(read, Read.Failed.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                this._tasks.setValue(CollectionsKt.emptyList());
                this._unreadable.setValue(true);
                this.loaded = true;
            }
        }
    }

    public static /* synthetic */ RecommendedTaskError add$default(RecommendedTaskStore recommendedTaskStore, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return recommendedTaskStore.add(str, str2, z);
    }

    public final synchronized RecommendedTaskError add(String title, String prompt, boolean fillIn) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        RecommendedTaskError recommendedTaskErrorGuard = guard();
        if (recommendedTaskErrorGuard != null) {
            return recommendedTaskErrorGuard;
        }
        Normalized normalizedNormalize = INSTANCE.normalize(title, prompt);
        if (normalizedNormalize instanceof Normalized.Invalid) {
            return ((Normalized.Invalid) normalizedNormalize).getError();
        }
        if (this._tasks.getValue().size() >= 50) {
            return RecommendedTaskError.TooMany;
        }
        Intrinsics.checkNotNull(normalizedNormalize, "null cannot be cast to non-null type com.wangzan101.mika.settings.RecommendedTaskStore.Normalized.Ok");
        Normalized.Ok ok = (Normalized.Ok) normalizedNormalize;
        if (!fillIn || TaskTemplate.INSTANCE.fields(ok.getPrompt()).size() <= 12) {
            return commit(CollectionsKt.plus((Collection<? extends RecommendedTask>) this._tasks.getValue(), new RecommendedTask(this.ids.invoke(), ok.getTitle(), ok.getPrompt(), fillIn)));
        }
        return RecommendedTaskError.TooManyFields;
    }

    public static /* synthetic */ RecommendedTaskError update$default(RecommendedTaskStore recommendedTaskStore, String str, String str2, String str3, Boolean bool, int i, Object obj) {
        if ((i & 8) != 0) {
            bool = null;
        }
        return recommendedTaskStore.update(str, str2, str3, bool);
    }

    public final synchronized RecommendedTaskError update(String id, String title, String prompt, Boolean fillIn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        RecommendedTaskError recommendedTaskErrorGuard = guard();
        if (recommendedTaskErrorGuard != null) {
            return recommendedTaskErrorGuard;
        }
        Normalized normalizedNormalize = INSTANCE.normalize(title, prompt);
        if (normalizedNormalize instanceof Normalized.Invalid) {
            return ((Normalized.Invalid) normalizedNormalize).getError();
        }
        Iterator<RecommendedTask> it = this._tasks.getValue().iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getId(), id)) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return null;
        }
        Intrinsics.checkNotNull(normalizedNormalize, "null cannot be cast to non-null type com.wangzan101.mika.settings.RecommendedTaskStore.Normalized.Ok");
        Normalized.Ok ok = (Normalized.Ok) normalizedNormalize;
        boolean zBooleanValue = fillIn != null ? fillIn.booleanValue() : this._tasks.getValue().get(i2).getFillIn();
        if (zBooleanValue && TaskTemplate.INSTANCE.fields(ok.getPrompt()).size() > 12) {
            return RecommendedTaskError.TooManyFields;
        }
        List<RecommendedTask> value = this._tasks.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        for (Object obj : value) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecommendedTask recommendedTaskCopy$default = (RecommendedTask) obj;
            if (i == i2) {
                recommendedTaskCopy$default = RecommendedTask.copy$default(recommendedTaskCopy$default, null, ok.getTitle(), ok.getPrompt(), zBooleanValue, 1, null);
            }
            arrayList.add(recommendedTaskCopy$default);
            i = i3;
        }
        return commit(arrayList);
    }

    public final synchronized RecommendedTaskError delete(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        RecommendedTaskError recommendedTaskErrorGuard = guard();
        if (recommendedTaskErrorGuard != null) {
            return recommendedTaskErrorGuard;
        }
        List<RecommendedTask> value = this._tasks.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((RecommendedTask) it.next()).getId(), id)) {
                    List<RecommendedTask> value2 = this._tasks.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : value2) {
                        if (!Intrinsics.areEqual(((RecommendedTask) obj).getId(), id)) {
                            arrayList.add(obj);
                        }
                    }
                    return commit(arrayList);
                }
            }
        }
        return null;
    }

    public final synchronized RecommendedTaskError reorder(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        RecommendedTaskError recommendedTaskErrorGuard = guard();
        if (recommendedTaskErrorGuard != null) {
            return recommendedTaskErrorGuard;
        }
        List<RecommendedTask> value = this._tasks.getValue();
        if (ids.size() == value.size()) {
            Set set = CollectionsKt.toSet(ids);
            List<RecommendedTask> list = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((RecommendedTask) it.next()).getId());
            }
            if (Intrinsics.areEqual(set, CollectionsKt.toSet(arrayList))) {
                List<RecommendedTask> list2 = value;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                for (Object obj : list2) {
                    linkedHashMap.put(((RecommendedTask) obj).getId(), obj);
                }
                List<String> list3 = ids;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((RecommendedTask) MapsKt.getValue(linkedHashMap, (String) it2.next()));
                }
                ArrayList arrayList3 = arrayList2;
                return Intrinsics.areEqual(arrayList3, value) ? null : commit(arrayList3);
            }
        }
        return RecommendedTaskError.SaveFailed;
    }

    public final synchronized RecommendedTaskError discardUnreadable() {
        if (!this._unreadable.getValue().booleanValue()) {
            return null;
        }
        return commit(CollectionsKt.emptyList());
    }

    private final RecommendedTaskError guard() {
        if (this._unreadable.getValue().booleanValue()) {
            return RecommendedTaskError.Unreadable;
        }
        if (this.loaded || !this.file.exists()) {
            return null;
        }
        return RecommendedTaskError.Unreadable;
    }

    private final void publish(List<RecommendedTask> tasks) {
        this._tasks.setValue(tasks);
        this._unreadable.setValue(false);
        this.loaded = true;
    }

    private final RecommendedTaskError commit(List<RecommendedTask> tasks) {
        if (!write(tasks)) {
            return RecommendedTaskError.SaveFailed;
        }
        publish(tasks);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    private final Read read() {
        Companion companion;
        String strText;
        String strText2;
        String strText3;
        RecommendedTask recommendedTask;
        if (!this.file.exists()) {
            return Read.Missing.INSTANCE;
        }
        if (!this.file.isFile()) {
            return Read.Failed.INSTANCE;
        }
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            JsonArray jsonArray = toJsonElement instanceof JsonArray ? (JsonArray) toJsonElement : null;
            if (jsonArray == null) {
                return Read.Corrupt.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject == null || (strText = (companion = INSTANCE).text(jsonObject, "id")) == null) {
                    recommendedTask = null;
                } else {
                    if (StringsKt.isBlank(strText)) {
                        strText = null;
                    }
                    if (strText == null || (strText2 = companion.text(jsonObject, TerminalActivity.EXTRA_TITLE)) == null) {
                        recommendedTask = null;
                    } else {
                        if (StringsKt.isBlank(strText2)) {
                            strText2 = null;
                        }
                        if (strText2 == null || (strText3 = companion.text(jsonObject, PageDialog.PROMPT)) == null) {
                            recommendedTask = null;
                        } else {
                            if (StringsKt.isBlank(strText3)) {
                                strText3 = null;
                            }
                            if (strText3 == null) {
                                recommendedTask = null;
                            } else {
                                Object obj = jsonObject.get((Object) "fillIn");
                                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                                recommendedTask = new RecommendedTask(strText, strText2, strText3, jsonPrimitive != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) true) : false);
                            }
                        }
                    }
                }
                if (recommendedTask != null) {
                    arrayList.add(recommendedTask);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (hashSet.add(((RecommendedTask) obj2).getId())) {
                    arrayList2.add(obj2);
                }
            }
            return new Read.Ok(arrayList2);
        } catch (IOException unused) {
            return Read.Failed.INSTANCE;
        } catch (SerializationException unused2) {
            return Read.Corrupt.INSTANCE;
        }
    }

    private final boolean write(List<RecommendedTask> tasks) {
        File parentFile = this.file.getParentFile();
        if (parentFile == null) {
            return false;
        }
        if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
            return false;
        }
        try {
            List<RecommendedTask> list = tasks;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (RecommendedTask recommendedTask : list) {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "id", recommendedTask.getId());
                JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, recommendedTask.getTitle());
                JsonElementBuildersKt.put(jsonObjectBuilder, PageDialog.PROMPT, recommendedTask.getPrompt());
                if (recommendedTask.getFillIn()) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "fillIn", (Boolean) true);
                }
                arrayList.add(jsonObjectBuilder.build());
            }
            String string = new JsonArray(arrayList).toString();
            File file = new File(parentFile, this.file.getName() + ".tmp");
            FilesKt.writeText$default(file, string, null, 2, null);
            if (!file.renameTo(this.file)) {
                FilesKt.writeText$default(this.file, string, null, 2, null);
                file.delete();
            }
            return this.file.isFile();
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: RecommendedTasks.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read;", "", "Missing", "Ok", "Corrupt", "Failed", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read$Corrupt;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read$Failed;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read$Missing;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read$Ok;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Read {

        /* JADX INFO: compiled from: RecommendedTasks.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read$Missing;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Missing implements Read {
            public static final int $stable = 0;
            public static final Missing INSTANCE = new Missing();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Missing)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1103103161;
            }

            public String toString() {
                return "Missing";
            }

            private Missing() {
            }
        }

        /* JADX INFO: compiled from: RecommendedTasks.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read$Ok;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read;", "tasks", "", "Lcom/wangzan101/mika/settings/RecommendedTask;", "<init>", "(Ljava/util/List;)V", "getTasks", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ok implements Read {
            public static final int $stable = 8;
            private final List<RecommendedTask> tasks;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Ok copy$default(Ok ok, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = ok.tasks;
                }
                return ok.copy(list);
            }

            public final List<RecommendedTask> component1() {
                return this.tasks;
            }

            public final Ok copy(List<RecommendedTask> tasks) {
                Intrinsics.checkNotNullParameter(tasks, "tasks");
                return new Ok(tasks);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ok) && Intrinsics.areEqual(this.tasks, ((Ok) other).tasks);
            }

            public int hashCode() {
                return this.tasks.hashCode();
            }

            public String toString() {
                return "Ok(tasks=" + this.tasks + ")";
            }

            public Ok(List<RecommendedTask> tasks) {
                Intrinsics.checkNotNullParameter(tasks, "tasks");
                this.tasks = tasks;
            }

            public final List<RecommendedTask> getTasks() {
                return this.tasks;
            }
        }

        /* JADX INFO: compiled from: RecommendedTasks.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read$Corrupt;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Corrupt implements Read {
            public static final int $stable = 0;
            public static final Corrupt INSTANCE = new Corrupt();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Corrupt)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 988834144;
            }

            public String toString() {
                return "Corrupt";
            }

            private Corrupt() {
            }
        }

        /* JADX INFO: compiled from: RecommendedTasks.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read$Failed;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Read;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements Read {
            public static final int $stable = 0;
            public static final Failed INSTANCE = new Failed();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failed)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 243128970;
            }

            public String toString() {
                return "Failed";
            }

            private Failed() {
            }
        }
    }

    /* JADX INFO: compiled from: RecommendedTasks.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Normalized;", "", "Ok", "Invalid", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Normalized$Invalid;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Normalized$Ok;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Normalized {

        /* JADX INFO: compiled from: RecommendedTasks.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Normalized$Ok;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Normalized;", TerminalActivity.EXTRA_TITLE, "", PageDialog.PROMPT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPrompt", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ok implements Normalized {
            public static final int $stable = 0;
            private final String prompt;
            private final String title;

            public static /* synthetic */ Ok copy$default(Ok ok, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = ok.title;
                }
                if ((i & 2) != 0) {
                    str2 = ok.prompt;
                }
                return ok.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPrompt() {
                return this.prompt;
            }

            public final Ok copy(String title, String prompt) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(prompt, "prompt");
                return new Ok(title, prompt);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ok)) {
                    return false;
                }
                Ok ok = (Ok) other;
                return Intrinsics.areEqual(this.title, ok.title) && Intrinsics.areEqual(this.prompt, ok.prompt);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.prompt.hashCode();
            }

            public String toString() {
                return "Ok(title=" + this.title + ", prompt=" + this.prompt + ")";
            }

            public Ok(String title, String prompt) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(prompt, "prompt");
                this.title = title;
                this.prompt = prompt;
            }

            public final String getPrompt() {
                return this.prompt;
            }

            public final String getTitle() {
                return this.title;
            }
        }

        /* JADX INFO: compiled from: RecommendedTasks.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Normalized$Invalid;", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Normalized;", "error", "Lcom/wangzan101/mika/settings/RecommendedTaskError;", "<init>", "(Lcom/wangzan101/mika/settings/RecommendedTaskError;)V", "getError", "()Lcom/wangzan101/mika/settings/RecommendedTaskError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Invalid implements Normalized {
            public static final int $stable = 0;
            private final RecommendedTaskError error;

            public static /* synthetic */ Invalid copy$default(Invalid invalid, RecommendedTaskError recommendedTaskError, int i, Object obj) {
                if ((i & 1) != 0) {
                    recommendedTaskError = invalid.error;
                }
                return invalid.copy(recommendedTaskError);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final RecommendedTaskError getError() {
                return this.error;
            }

            public final Invalid copy(RecommendedTaskError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Invalid(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Invalid) && this.error == ((Invalid) other).error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Invalid(error=" + this.error + ")";
            }

            public Invalid(RecommendedTaskError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final RecommendedTaskError getError() {
                return this.error;
            }
        }
    }

    /* JADX INFO: compiled from: RecommendedTasks.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/RecommendedTaskStore$Companion;", "", "<init>", "()V", "FILE", "", "TITLE_MAX", "", "PROMPT_MAX", "MAX_TASKS", "text", "o", "Lkotlinx/serialization/json/JsonObject;", "key", "normalize", "Lcom/wangzan101/mika/settings/RecommendedTaskStore$Normalized;", TerminalActivity.EXTRA_TITLE, PageDialog.PROMPT, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String text(JsonObject o, String key) {
            Object obj = o.get((Object) key);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null) {
                return null;
            }
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return jsonPrimitive.getContent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Normalized normalize(String title, String prompt) {
            String string = StringsKt.trim((CharSequence) title).toString();
            String string2 = StringsKt.trim((CharSequence) prompt).toString();
            if (string.length() == 0) {
                return new Normalized.Invalid(RecommendedTaskError.BlankTitle);
            }
            if (string2.length() == 0) {
                return new Normalized.Invalid(RecommendedTaskError.BlankPrompt);
            }
            if (string.codePointCount(0, string.length()) > 500 || string2.codePointCount(0, string2.length()) > 8000) {
                return new Normalized.Invalid(RecommendedTaskError.TooLong);
            }
            return new Normalized.Ok(string, string2);
        }
    }
}
