package com.wangzan101.mika.browser;

import com.wangzan101.mika.core.screen.uistate.UiStates;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SearchEngineStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/browser/SearchEngineStore;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "_choices", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/browser/SearchEngineChoices;", "choices", "Lkotlinx/coroutines/flow/StateFlow;", "getChoices", "()Lkotlinx/coroutines/flow/StateFlow;", "set", "", "engine", "Lcom/wangzan101/mika/browser/SearchEngineSpec;", "addCustom", "Lcom/wangzan101/mika/browser/CustomSearchEngine;", "removeCustom", "id", "", "load", "save", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchEngineStore {

    @Deprecated
    public static final String FILE = "browser_search_engines.json";
    private final MutableStateFlow<SearchEngineChoices> _choices;
    private final StateFlow<SearchEngineChoices> choices;
    private final File file;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public SearchEngineStore(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.file = new File(dir, FILE);
        MutableStateFlow<SearchEngineChoices> MutableStateFlow = StateFlowKt.MutableStateFlow(load());
        this._choices = MutableStateFlow;
        this.choices = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<SearchEngineChoices> getChoices() {
        return this.choices;
    }

    public final synchronized void set(SearchEngineSpec engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        SearchEngineChoices value = this._choices.getValue();
        if (Intrinsics.areEqual(value.getSelected().getId(), engine.getId())) {
            return;
        }
        this._choices.setValue(SearchEngineChoices.copy$default(value, engine, null, 2, null));
        save(this._choices.getValue());
    }

    public final synchronized void addCustom(CustomSearchEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        SearchEngineChoices value = this._choices.getValue();
        List<CustomSearchEngine> custom = value.getCustom();
        if (!(custom instanceof Collection) || !custom.isEmpty()) {
            Iterator<T> it = custom.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((CustomSearchEngine) it.next()).getId(), engine.getId())) {
                    return;
                }
            }
        }
        this._choices.setValue(new SearchEngineChoices(engine, CollectionsKt.plus((Collection<? extends CustomSearchEngine>) value.getCustom(), engine)));
        save(this._choices.getValue());
    }

    public final synchronized void removeCustom(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SearchEngineChoices value = this._choices.getValue();
        List<CustomSearchEngine> custom = value.getCustom();
        ArrayList arrayList = new ArrayList();
        for (Object obj : custom) {
            if (!Intrinsics.areEqual(((CustomSearchEngine) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() == value.getCustom().size()) {
            return;
        }
        this._choices.setValue(new SearchEngineChoices(Intrinsics.areEqual(value.getSelected().getId(), id) ? SearchEngine.Bing : value.getSelected(), arrayList2));
        save(this._choices.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:90:0x0132  */
    private final SearchEngineChoices load() {
        Object objM9749constructorimpl;
        ArrayList arrayListEmptyList;
        String content;
        Object next;
        SearchEngine searchEngine;
        SearchEngineChoices searchEngineChoices;
        String content2;
        String content3;
        String content4;
        CustomSearchEngine customSearchEngineCreate$app_release;
        if (!this.file.isFile()) {
            return new SearchEngineChoices(SearchEngine.Bing, CollectionsKt.emptyList());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SearchEngineStore searchEngineStore = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            if (jsonObject == null) {
                searchEngineChoices = null;
            } else {
                Object obj = jsonObject.get((Object) "custom");
                JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (jsonArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (JsonElement jsonElement : jsonArray) {
                        JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                        if (jsonObject2 == null) {
                            customSearchEngineCreate$app_release = null;
                        } else {
                            Object obj2 = jsonObject2.get((Object) "id");
                            JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                            if (jsonPrimitive == null) {
                                customSearchEngineCreate$app_release = null;
                            } else {
                                if (!jsonPrimitive.getIsString()) {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive == null || (content2 = jsonPrimitive.getContent()) == null) {
                                    customSearchEngineCreate$app_release = null;
                                } else {
                                    Object obj3 = jsonObject2.get((Object) "name");
                                    JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                    if (jsonPrimitive2 == null) {
                                        customSearchEngineCreate$app_release = null;
                                    } else {
                                        if (!jsonPrimitive2.getIsString()) {
                                            jsonPrimitive2 = null;
                                        }
                                        if (jsonPrimitive2 == null || (content3 = jsonPrimitive2.getContent()) == null) {
                                            customSearchEngineCreate$app_release = null;
                                        } else {
                                            Object obj4 = jsonObject2.get((Object) "template");
                                            JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                            if (jsonPrimitive3 == null) {
                                                customSearchEngineCreate$app_release = null;
                                            } else {
                                                if (!jsonPrimitive3.getIsString()) {
                                                    jsonPrimitive3 = null;
                                                }
                                                if (jsonPrimitive3 == null || (content4 = jsonPrimitive3.getContent()) == null) {
                                                    customSearchEngineCreate$app_release = null;
                                                } else {
                                                    customSearchEngineCreate$app_release = CustomSearchEngine.INSTANCE.create$app_release(content2, content3, content4);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (customSearchEngineCreate$app_release != null) {
                            arrayList.add(customSearchEngineCreate$app_release);
                        }
                    }
                    arrayListEmptyList = arrayList;
                } else {
                    arrayListEmptyList = null;
                }
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : arrayListEmptyList) {
                    if (hashSet.add(((CustomSearchEngine) obj5).getId())) {
                        arrayList2.add(obj5);
                    }
                }
                ArrayList arrayList3 = arrayList2;
                Object obj6 = jsonObject.get((Object) UiStates.SELECTED);
                JsonPrimitive jsonPrimitive4 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                if (jsonPrimitive4 == null) {
                    content = null;
                } else {
                    if (!jsonPrimitive4.getIsString()) {
                        jsonPrimitive4 = null;
                    }
                    if (jsonPrimitive4 != null) {
                        content = jsonPrimitive4.getContent();
                    } else {
                        content = null;
                    }
                }
                Iterator it = arrayList3.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((CustomSearchEngine) next).getId(), content));
                CustomSearchEngine customSearchEngine = (CustomSearchEngine) next;
                if (customSearchEngine != null) {
                    searchEngine = customSearchEngine;
                } else {
                    SearchEngine searchEngineFromId = SearchEngine.INSTANCE.fromId(content);
                    if (searchEngineFromId == null) {
                        searchEngineFromId = SearchEngine.Bing;
                    }
                    searchEngine = searchEngineFromId;
                }
                searchEngineChoices = new SearchEngineChoices(searchEngine, arrayList3);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(searchEngineChoices);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        SearchEngineChoices searchEngineChoices2 = (SearchEngineChoices) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        return searchEngineChoices2 == null ? new SearchEngineChoices(SearchEngine.Bing, CollectionsKt.emptyList()) : searchEngineChoices2;
    }

    private final void save(SearchEngineChoices choices) {
        try {
            Result.Companion companion = Result.INSTANCE;
            SearchEngineStore searchEngineStore = this;
            File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, UiStates.SELECTED, choices.getSelected().getId());
            List<CustomSearchEngine> custom = choices.getCustom();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(custom, 10));
            for (CustomSearchEngine customSearchEngine : custom) {
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "id", customSearchEngine.getId());
                JsonElementBuildersKt.put(jsonObjectBuilder2, "name", customSearchEngine.getDisplayName());
                JsonElementBuildersKt.put(jsonObjectBuilder2, "template", customSearchEngine.getTemplate());
                arrayList.add(jsonObjectBuilder2.build());
            }
            jsonObjectBuilder.put("custom", new JsonArray(arrayList));
            String string = jsonObjectBuilder.build().toString();
            File file = new File(this.file.getParentFile(), "browser_search_engines.json.tmp");
            FilesKt.writeText$default(file, string, null, 2, null);
            if (!file.renameTo(this.file)) {
                FilesKt.writeText$default(this.file, string, null, 2, null);
                file.delete();
            }
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: SearchEngineStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/browser/SearchEngineStore$Companion;", "", "<init>", "()V", "FILE", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
