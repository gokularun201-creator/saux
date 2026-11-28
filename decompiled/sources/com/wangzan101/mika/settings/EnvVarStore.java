package com.wangzan101.mika.settings;

import android.content.Context;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: EnvVarStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\u0012J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0002J\u001c\u0010\u0018\u001a\u00020\u00122\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/settings/EnvVarStore;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "file", "cached", "", "", "_changes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "changes", "Lkotlinx/coroutines/flow/StateFlow;", "getChanges", "()Lkotlinx/coroutines/flow/StateFlow;", McpCategory.ALL, "set", "", "k", "v", "remove", "clear", "read", "write", "m", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnvVarStore {
    private static final String FILE = "env-vars.json";
    private static volatile EnvVarStore instance;
    private final MutableStateFlow<Map<String, String>> _changes;
    private volatile Map<String, String> cached;
    private final File dir;
    private final File file;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Json Json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.settings.EnvVarStore$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return EnvVarStore.Json$lambda$9((JsonBuilder) obj);
        }
    }, 1, null);

    public EnvVarStore(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.dir = dir;
        this.file = new File(dir, FILE);
        this._changes = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    }

    public final StateFlow<Map<String, String>> getChanges() {
        return FlowKt.asStateFlow(this._changes);
    }

    public final synchronized Map<String, String> all() {
        Object objM9749constructorimpl;
        Map<String, String> map = this.cached;
        if (map != null) {
            return map;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            EnvVarStore envVarStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(read());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = mapEmptyMap;
        }
        Map<String, String> map2 = (Map) objM9749constructorimpl;
        this.cached = map2;
        this._changes.setValue(map2);
        return map2;
    }

    public final void set(String k, String v) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        synchronized (this) {
            Map<String, String> mutableMap = MapsKt.toMutableMap(all());
            if (v.length() == 0) {
                mutableMap.remove(k);
            } else {
                mutableMap.put(k, v);
            }
            write(mutableMap);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void remove(String k) {
        Intrinsics.checkNotNullParameter(k, "k");
        synchronized (this) {
            Map<String, String> mutableMap = MapsKt.toMutableMap(all());
            mutableMap.remove(k);
            write(mutableMap);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void clear() {
        synchronized (this) {
            write(MapsKt.emptyMap());
            Unit unit = Unit.INSTANCE;
        }
    }

    private final Map<String, String> read() {
        String contentOrNull;
        if (!this.file.isFile()) {
            return MapsKt.emptyMap();
        }
        JsonElement toJsonElement = Json.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
        JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        if (jsonObject == null) {
            return MapsKt.emptyMap();
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            Pair pair = (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? null : TuplesKt.to(str, contentOrNull);
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    private final void write(Map<String, String> m) throws IOException {
        this.dir.mkdirs();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry<String, String> entry : m.entrySet()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, entry.getKey(), entry.getValue());
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        File file = new File(this.dir, "env-vars.json.tmp");
        FilesKt.writeText$default(file, jsonObjectBuild.toString(), null, 2, null);
        Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        this.cached = m;
        this._changes.setValue(m);
    }

    /* JADX INFO: compiled from: EnvVarStore.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/settings/EnvVarStore$Companion;", "", "<init>", "()V", "FILE", "", "Json", "Lkotlinx/serialization/json/Json;", "instance", "Lcom/wangzan101/mika/settings/EnvVarStore;", "get", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EnvVarStore get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            EnvVarStore envVarStore = EnvVarStore.instance;
            if (envVarStore == null) {
                synchronized (this) {
                    envVarStore = EnvVarStore.instance;
                    if (envVarStore == null) {
                        envVarStore = new EnvVarStore(new File(context.getApplicationContext().getFilesDir(), "settings"));
                        Companion companion = EnvVarStore.INSTANCE;
                        EnvVarStore.instance = envVarStore;
                    }
                }
            }
            return envVarStore;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Json$lambda$9(JsonBuilder Json2) {
        Intrinsics.checkNotNullParameter(Json2, "$this$Json");
        Json2.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
