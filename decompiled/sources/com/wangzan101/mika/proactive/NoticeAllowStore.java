package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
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

/* JADX INFO: compiled from: NoticeAllowStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0007J\u0016\u0010\u001a\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/proactive/NoticeAllowStore;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "value", "", "readable", "getReadable", "()Z", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "current", "dirty", "getDirty", "setAllowed", "pkg", "allowed", "clear", "persist", HelperHandoff.KEY_NEXT, "load", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeAllowStore {
    public static final int $stable = 8;
    private volatile boolean dirty;
    private final File file;
    private final MutableStateFlow<Set<String>> mutable;
    private volatile boolean readable;
    private final StateFlow<Set<String>> state;

    public NoticeAllowStore(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.readable = true;
        MutableStateFlow<Set<String>> MutableStateFlow = StateFlowKt.MutableStateFlow(load());
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final boolean getReadable() {
        return this.readable;
    }

    public final StateFlow<Set<String>> getState() {
        return this.state;
    }

    public final Set<String> current() {
        return this.mutable.getValue();
    }

    public final boolean getDirty() {
        return this.dirty;
    }

    public final synchronized boolean setAllowed(String pkg, boolean allowed) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Set<String> setCurrent = current();
        Set<String> setPlus = allowed ? SetsKt.plus(setCurrent, pkg) : SetsKt.minus(setCurrent, pkg);
        if (Intrinsics.areEqual(setPlus, setCurrent) && !this.dirty) {
            return true;
        }
        if (persist(setPlus)) {
            return true;
        }
        if (!allowed) {
            this.mutable.setValue(setPlus);
            this.dirty = true;
            return false;
        }
        return Intrinsics.areEqual(setPlus, setCurrent);
    }

    public final synchronized boolean clear() {
        if (persist(SetsKt.emptySet())) {
            return true;
        }
        this.mutable.setValue(SetsKt.emptySet());
        this.dirty = true;
        return false;
    }

    private final boolean persist(Set<String> next) {
        try {
            File parentFile = this.file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "version", (Number) 1);
            List listSorted = CollectionsKt.sorted(next);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
            Iterator it = listSorted.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("allowed", new JsonArray(arrayList));
            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
            File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                FileOutputStream fileOutputStream2 = fileOutputStream;
                byte[] bytes = jsonObjectBuild.toString().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                fileOutputStream2.write(bytes);
                fileOutputStream2.getFD().sync();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                this.readable = true;
                this.dirty = false;
                this.mutable.setValue(next);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException | SecurityException unused) {
            return false;
        }
    }

    private final Set<String> load() {
        Object objM9749constructorimpl;
        JsonPrimitive jsonPrimitive;
        if (!this.file.exists()) {
            return SetsKt.emptySet();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            NoticeAllowStore noticeAllowStore = this;
            JsonObject jsonObject = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null)));
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "version");
            if (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || JsonElementKt.getInt(jsonPrimitive) != 1) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            JsonArray jsonArray = JsonElementKt.getJsonArray((JsonElement) MapsKt.getValue(jsonObject, "allowed"));
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.getJsonPrimitive(it.next()).getContent());
            }
            objM9749constructorimpl = Result.m9749constructorimpl(CollectionsKt.toSet(arrayList));
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                this.readable = false;
                objM9749constructorimpl = SetsKt.emptySet();
            }
            return (Set) objM9749constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }
}
