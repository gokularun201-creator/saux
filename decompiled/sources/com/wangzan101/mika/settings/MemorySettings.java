package com.wangzan101.mika.settings;

import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

/* JADX INFO: compiled from: MemorySettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0010J\b\u0010\u0011\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/settings/MemorySettings;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "_switches", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/settings/MemorySwitches;", "switches", "Lkotlinx/coroutines/flow/StateFlow;", "getSwitches", "()Lkotlinx/coroutines/flow/StateFlow;", "update", "", "transform", "Lkotlin/Function1;", "read", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemorySettings {

    @Deprecated
    public static final String LEARN_DEFAULT_APPLIED = "learnDefaultApplied";
    private final MutableStateFlow<MemorySwitches> _switches;
    private final File file;
    private final StateFlow<MemorySwitches> switches;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public MemorySettings(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        MutableStateFlow<MemorySwitches> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this._switches = MutableStateFlow;
        this.switches = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<MemorySwitches> getSwitches() {
        return this.switches;
    }

    public final synchronized void update(Function1<? super MemorySwitches, MemorySwitches> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        MemorySwitches memorySwitchesInvoke = transform.invoke(this._switches.getValue());
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = this.file;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "useMemory", Boolean.valueOf(memorySwitchesInvoke.getUseMemory()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "autoRemember", Boolean.valueOf(memorySwitchesInvoke.getAutoRemember()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "learnSkills", Boolean.valueOf(memorySwitchesInvoke.getLearnSkills()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "rememberTasks", Boolean.valueOf(memorySwitchesInvoke.getRememberTasks()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "inferMemories", Boolean.valueOf(memorySwitchesInvoke.getInferMemories()));
        JsonElementBuildersKt.put(jsonObjectBuilder, LEARN_DEFAULT_APPLIED, (Boolean) true);
        FilesKt.writeText$default(file, jsonObjectBuilder.build().toString(), null, 2, null);
        this._switches.setValue(memorySwitchesInvoke);
    }

    private final MemorySwitches read() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            MemorySettings memorySettings = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        JsonObject jsonObject = (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        if (jsonObject == null) {
            return new MemorySwitches(false, false, false, false, false, 31, null);
        }
        MemorySwitches memorySwitches = new MemorySwitches(false, false, false, false, false, 31, null);
        return new MemorySwitches(read$b(jsonObject, "useMemory", memorySwitches.getUseMemory()), read$b(jsonObject, "autoRemember", memorySwitches.getAutoRemember()), read$b(jsonObject, LEARN_DEFAULT_APPLIED, false) ? read$b(jsonObject, "learnSkills", memorySwitches.getLearnSkills()) : memorySwitches.getLearnSkills(), read$b(jsonObject, "rememberTasks", memorySwitches.getRememberTasks()), read$b(jsonObject, "inferMemories", memorySwitches.getInferMemories()));
    }

    private static final boolean read$b(JsonObject jsonObject, String str, boolean z) {
        Boolean booleanOrNull;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        return (jsonPrimitive == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive)) == null) ? z : booleanOrNull.booleanValue();
    }

    /* JADX INFO: compiled from: MemorySettings.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/settings/MemorySettings$Companion;", "", "<init>", "()V", "LEARN_DEFAULT_APPLIED", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
