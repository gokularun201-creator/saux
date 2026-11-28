package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.device.access.AppCategory;
import com.wangzan101.mika.core.device.access.AppClassification;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AppAccessStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0014\u001a\u00020\bH\u0016J\n\u0010\u0015\u001a\u00060\u0016j\u0002`\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eJ\u0006\u0010\u001d\u001a\u00020\u0019J\u0016\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000eJ\u001a\u0010 \u001a\u00020\u00192\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020#0\"J\u0014\u0010$\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0&J\u0006\u0010'\u001a\u00020\u0019J\u001c\u0010(\u001a\u00020\u00192\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0*H\u0002J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\bH\u0002J\b\u0010-\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/wangzan101/mika/settings/AppAccessStore;", "Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/device/access/AppAccessState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "", "sensitiveUi", "getSensitiveUi", "()Z", "sensitiveCount", "", "current", "protectUi", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "setBlocked", "", "pkg", "", "blocked", "allowAll", "setShareAllowed", "allowed", "classify", "values", "", "Lcom/wangzan101/mika/core/device/access/AppClassification;", "blockPackages", "packages", "", "reset", "update", "change", "Lkotlin/Function1;", "persist", HelperHandoff.KEY_NEXT, "load", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppAccessStore implements AppAccessPolicy {
    public static final int $stable = 8;
    private final File file;
    private final MutableStateFlow<AppAccessState> mutable;
    private int sensitiveCount;
    private volatile boolean sensitiveUi;
    private final StateFlow<AppAccessState> state;

    public AppAccessStore(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        MutableStateFlow<AppAccessState> MutableStateFlow = StateFlowKt.MutableStateFlow(load());
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<AppAccessState> getState() {
        return this.state;
    }

    public final boolean getSensitiveUi() {
        return this.sensitiveUi;
    }

    @Override // com.wangzan101.mika.core.device.access.AppAccessPolicy
    public AppAccessState current() {
        return this.mutable.getValue();
    }

    public final synchronized AutoCloseable protectUi() {
        final Ref.BooleanRef booleanRef;
        this.sensitiveCount++;
        this.sensitiveUi = true;
        booleanRef = new Ref.BooleanRef();
        return new AutoCloseable() { // from class: com.wangzan101.mika.settings.AppAccessStore$$ExternalSyntheticLambda2
            @Override // java.lang.AutoCloseable
            public final void close() {
                AppAccessStore.protectUi$lambda$1(this.f$0, booleanRef);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void protectUi$lambda$1(AppAccessStore appAccessStore, Ref.BooleanRef booleanRef) {
        synchronized (appAccessStore) {
            if (!booleanRef.element) {
                boolean z = true;
                booleanRef.element = true;
                int i = appAccessStore.sensitiveCount - 1;
                appAccessStore.sensitiveCount = i;
                if (i <= 0) {
                    z = false;
                }
                appAccessStore.sensitiveUi = z;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final synchronized void setBlocked(final String pkg, final boolean blocked) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        update(new Function1() { // from class: com.wangzan101.mika.settings.AppAccessStore$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.setBlocked$lambda$2(blocked, pkg, (AppAccessState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState setBlocked$lambda$2(boolean z, String str, AppAccessState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AppAccessState.copy$default(it, z ? SetsKt.plus(it.getBlocked(), str) : SetsKt.minus(it.getBlocked(), str), SetsKt.minus(it.getShareAllowed(), str), null, false, 0L, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState allowAll$lambda$3(AppAccessState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AppAccessState.copy$default(it, SetsKt.emptySet(), SetsKt.emptySet(), null, false, 0L, 28, null);
    }

    public final synchronized void allowAll() {
        update(new Function1() { // from class: com.wangzan101.mika.settings.AppAccessStore$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.allowAll$lambda$3((AppAccessState) obj);
            }
        });
    }

    public final synchronized void setShareAllowed(final String pkg, final boolean allowed) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        update(new Function1() { // from class: com.wangzan101.mika.settings.AppAccessStore$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.setShareAllowed$lambda$4(allowed, pkg, (AppAccessState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState setShareAllowed$lambda$4(boolean z, String str, AppAccessState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AppAccessState.copy$default(it, null, z ? SetsKt.plus(it.getShareAllowed(), str) : SetsKt.minus(it.getShareAllowed(), str), null, false, 0L, 29, null);
    }

    public final synchronized void classify(final Map<String, AppClassification> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        update(new Function1() { // from class: com.wangzan101.mika.settings.AppAccessStore$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.classify$lambda$6(values, (AppAccessState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState classify$lambda$6(Map map, AppAccessState s) {
        AppClassification appClassification;
        Intrinsics.checkNotNullParameter(s, "s");
        Map<String, AppClassification> classifications = s.getClassifications();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (((AppClassification) entry.getValue()).getManual() || (appClassification = s.getClassifications().get(str)) == null || !appClassification.getManual()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return AppAccessState.copy$default(s, null, null, MapsKt.plus(classifications, linkedHashMap), false, 0L, 27, null);
    }

    public final synchronized void blockPackages(final Set<String> packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        update(new Function1() { // from class: com.wangzan101.mika.settings.AppAccessStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.blockPackages$lambda$7(packages, (AppAccessState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessState blockPackages$lambda$7(Set set, AppAccessState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Set set2 = set;
        return AppAccessState.copy$default(it, SetsKt.plus((Set) it.getBlocked(), (Iterable) set2), SetsKt.minus((Set) it.getShareAllowed(), (Iterable) set2), null, false, 0L, 28, null);
    }

    public final synchronized void reset() {
        persist(new AppAccessState(null, null, null, false, current().getRevision() + 1, 15, null));
    }

    private final void update(Function1<? super AppAccessState, AppAccessState> change) throws IOException {
        if (!current().getAvailable()) {
            throw new IllegalStateException("Application access settings must be reset before editing.".toString());
        }
        persist(AppAccessState.copy$default(change.invoke(current()), null, null, null, false, current().getRevision() + 1, 15, null));
    }

    private final void persist(final AppAccessState next) throws IOException {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "version", (Number) 1);
        List listSorted = CollectionsKt.sorted(next.getBlocked());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        Iterator it = listSorted.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        jsonObjectBuilder.put("blocked", new JsonArray(arrayList));
        List listSorted2 = CollectionsKt.sorted(next.getShareAllowed());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted2, 10));
        Iterator it2 = listSorted2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(JsonElementKt.JsonPrimitive((String) it2.next()));
        }
        jsonObjectBuilder.put("shareAllowed", new JsonArray(arrayList2));
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "classifications", new Function1() { // from class: com.wangzan101.mika.settings.AppAccessStore$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppAccessStore.persist$lambda$13$lambda$12(next, (JsonObjectBuilder) obj);
            }
        });
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        FilesKt.writeText$default(file, jsonObjectBuild.toString(), null, 2, null);
        Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        this.mutable.setValue(next);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit persist$lambda$13$lambda$12(AppAccessState appAccessState, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry entry : MapsKt.toSortedMap(appAccessState.getClassifications()).entrySet()) {
            String str = (String) entry.getKey();
            final AppClassification appClassification = (AppClassification) entry.getValue();
            Intrinsics.checkNotNull(str);
            JsonElementBuildersKt.putJsonObject(putJsonObject, str, new Function1() { // from class: com.wangzan101.mika.settings.AppAccessStore$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppAccessStore.persist$lambda$13$lambda$12$lambda$11$lambda$10(appClassification, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit persist$lambda$13$lambda$12$lambda$11$lambda$10(AppClassification appClassification, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "category", appClassification.getCategory().name());
        JsonElementBuildersKt.put(putJsonObject, HelperHandoff.KEY_REASON, appClassification.getReason());
        JsonElementBuildersKt.put(putJsonObject, "manual", Boolean.valueOf(appClassification.getManual()));
        return Unit.INSTANCE;
    }

    private final AppAccessState load() {
        Object objM9749constructorimpl;
        JsonPrimitive jsonPrimitive;
        if (!this.file.exists()) {
            return new AppAccessState(null, null, null, false, 0L, 31, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AppAccessStore appAccessStore = this;
            JsonObject jsonObject = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null)));
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "version");
            if (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || JsonElementKt.getInt(jsonPrimitive) != 1) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            JsonObject jsonObject2 = JsonElementKt.getJsonObject((JsonElement) MapsKt.getValue(jsonObject, "classifications"));
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject2.size()));
            for (Object obj : jsonObject2.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                JsonObject jsonObject3 = JsonElementKt.getJsonObject((JsonElement) ((Map.Entry) obj).getValue());
                linkedHashMap.put(key, new AppClassification(AppCategory.valueOf(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "category")).getContent()), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, HelperHandoff.KEY_REASON)).getContent(), JsonElementKt.getBoolean(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "manual")))));
            }
            objM9749constructorimpl = Result.m9749constructorimpl(new AppAccessState(load$lambda$16$strings(jsonObject, "blocked"), load$lambda$16$strings(jsonObject, "shareAllowed"), linkedHashMap, false, 0L, 24, null));
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                objM9749constructorimpl = new AppAccessState(null, null, null, false, 0L, 23, null);
            }
            return (AppAccessState) objM9749constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    private static final Set<String> load$lambda$16$strings(JsonObject jsonObject, String str) {
        JsonArray jsonArray = JsonElementKt.getJsonArray((JsonElement) MapsKt.getValue(jsonObject, str));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.getJsonPrimitive(it.next()).getContent());
        }
        return CollectionsKt.toSet(arrayList);
    }
}
