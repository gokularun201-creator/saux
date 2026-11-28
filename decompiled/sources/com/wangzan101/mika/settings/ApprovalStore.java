package com.wangzan101.mika.settings;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ApprovalStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/settings/ApprovalStore;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "_autonomous", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "autonomous", "Lkotlinx/coroutines/flow/StateFlow;", "getAutonomous", "()Lkotlinx/coroutines/flow/StateFlow;", "setAutonomous", "", "on", "save", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApprovalStore {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _autonomous;
    private final StateFlow<Boolean> autonomous;
    private final File file;

    public ApprovalStore(File file) {
        Object objM9749constructorimpl;
        Boolean booleanOrNull;
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        try {
            Result.Companion companion = Result.INSTANCE;
            ApprovalStore approvalStore = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        JsonObject jsonObject = (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "autonomous") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf((jsonPrimitive == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive)) == null) ? false : booleanOrNull.booleanValue()));
        this._autonomous = MutableStateFlow;
        this.autonomous = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<Boolean> getAutonomous() {
        return this.autonomous;
    }

    public final synchronized void setAutonomous(boolean on) {
        this._autonomous.setValue(Boolean.valueOf(on));
        save();
    }

    private final synchronized void save() {
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "autonomous", this._autonomous.getValue());
        FilesKt.writeText$default(file, jsonObjectBuilder.build().toString(), null, 2, null);
        Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }
}
