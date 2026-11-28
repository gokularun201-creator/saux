package com.wangzan101.mika.cap.sandbox;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.selfcheck.DeviceFacts;
import com.wangzan101.mika.i18n.UiTextKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SandboxState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\b\u0010'\u001a\u0004\u0018\u00010(J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020(J\u001f\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b-J\u001d\u0010\u0012\u001a\u00020*2\u0006\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u000200H\u0000¢\u0006\u0002\b1J\u0015\u00102\u001a\u00020*2\u0006\u00103\u001a\u00020\tH\u0000¢\u0006\u0002\b4J\u0017\u00105\u001a\u00020*2\b\u00106\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b7J\r\u00108\u001a\u00020*H\u0000¢\u0006\u0002\b9J\r\u0010:\u001a\u00020*H\u0000¢\u0006\u0002\b;J\u0006\u0010<\u001a\u00020*J\b\u0010=\u001a\u00020\u0016H\u0002J\u0014\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020@0?H\u0002J\u0014\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020@0?H\u0002J\u0018\u0010B\u001a\u00020*2\u0006\u0010C\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020DH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0013\u0010\"\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0013\u0010%\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006F"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SandboxState;", "", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "settingsFile", "Ljava/io/File;", "abis", "Lkotlin/Function0;", "", "", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Ljava/io/File;Lkotlin/jvm/functions/Function0;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "recordFile", "getRecordFile", "()Ljava/io/File;", "installing", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus$Installing;", "_status", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", NotificationCompat.CATEGORY_STATUS, "Lkotlinx/coroutines/flow/StateFlow;", "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "", "networkAllowed", "getNetworkAllowed", "()Z", "setNetworkAllowed", "(Z)V", "isolationIssue", "getIsolationIssue", "()Ljava/lang/String;", "installedVersion", "getInstalledVersion", "completedStep", "Lcom/wangzan101/mika/cap/sandbox/InstallStep;", "markStep", "", "s", "version", "markStep$app_release", "step", "percent", "", "installing$app_release", "markBroken", HelperHandoff.KEY_REASON, "markBroken$app_release", "recordIsolation", "issue", "recordIsolation$app_release", "resetting", "resetting$app_release", "cleared", "cleared$app_release", "refresh", "read", "record", "", "Lkotlinx/serialization/json/JsonElement;", "settings", "putSetting", "key", "Lkotlinx/serialization/json/JsonPrimitive;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxState {
    private final MutableStateFlow<SandboxStatus> _status;
    private final Function0<List<String>> abis;
    private final SandboxDirs dirs;
    private SandboxStatus.Installing installing;
    private final File settingsFile;
    private final StateFlow<SandboxStatus> status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxState(SandboxDirs dirs, File settingsFile, Function0<? extends List<String>> abis) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(settingsFile, "settingsFile");
        Intrinsics.checkNotNullParameter(abis, "abis");
        this.dirs = dirs;
        this.settingsFile = settingsFile;
        this.abis = abis;
        MutableStateFlow<SandboxStatus> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this._status = MutableStateFlow;
        this.status = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SandboxState(Context context) {
        this(new SandboxDirs(context), new File(context.getFilesDir(), "sandbox-settings.json"), new Function0() { // from class: com.wangzan101.mika.cap.sandbox.SandboxState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SandboxState._init_$lambda$0();
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$0() {
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        return ArraysKt.toList(SUPPORTED_ABIS);
    }

    private final File getRecordFile() {
        return new File(this.dirs.getRoot(), "state.json");
    }

    public final StateFlow<SandboxStatus> getStatus() {
        return this.status;
    }

    public final boolean getNetworkAllowed() {
        JsonPrimitive jsonPrimitive;
        Boolean booleanOrNull;
        JsonElement jsonElement = settings().get("networkAllowed");
        if (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive)) == null) {
            return true;
        }
        return booleanOrNull.booleanValue();
    }

    public final void setNetworkAllowed(boolean z) {
        putSetting("networkAllowed", JsonElementKt.JsonPrimitive(Boolean.valueOf(z)));
        refresh();
    }

    public final String getIsolationIssue() {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = record().get("isolationIssue");
        if (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) {
            return null;
        }
        return JsonElementKt.getContentOrNull(jsonPrimitive);
    }

    public final String getInstalledVersion() {
        JsonPrimitive jsonPrimitive;
        JsonElement jsonElement = record().get("version");
        if (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) {
            return null;
        }
        return JsonElementKt.getContentOrNull(jsonPrimitive);
    }

    public final synchronized InstallStep completedStep() {
        InstallStep installStep;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonElement jsonElement = record().get("completedStep");
        installStep = null;
        if (jsonElement != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
            for (InstallStep installStep2 : InstallStep.getEntries()) {
                if (Intrinsics.areEqual(installStep2.name(), contentOrNull)) {
                    installStep = installStep2;
                    break;
                }
            }
            installStep = installStep;
        }
        return installStep;
    }

    public final synchronized void markStep(InstallStep s) {
        Intrinsics.checkNotNullParameter(s, "s");
        markStep$app_release(s, null);
    }

    public final synchronized void markStep$app_release(InstallStep s, String version) {
        Intrinsics.checkNotNullParameter(s, "s");
        Map mutableMap = MapsKt.toMutableMap(record());
        mutableMap.put("completedStep", JsonElementKt.JsonPrimitive(s.name()));
        mutableMap.remove("broken");
        if (s == InstallStep.Done) {
            if (version != null) {
                mutableMap.put("version", JsonElementKt.JsonPrimitive(version));
            }
            mutableMap.put("doneAt", JsonElementKt.JsonPrimitive(Long.valueOf(System.currentTimeMillis())));
            this.installing = null;
        }
        INSTANCE.writeJson(getRecordFile(), new JsonObject(mutableMap));
        refresh();
    }

    public final synchronized void installing$app_release(String step, int percent) {
        Intrinsics.checkNotNullParameter(step, "step");
        this.installing = new SandboxStatus.Installing(percent, step);
        refresh();
    }

    public final synchronized void markBroken$app_release(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.installing = null;
        INSTANCE.writeJson(getRecordFile(), new JsonObject(MapsKt.plus(record(), TuplesKt.to("broken", JsonElementKt.JsonPrimitive(reason)))));
        refresh();
    }

    public final synchronized void recordIsolation$app_release(String issue) {
        Map mutableMap = MapsKt.toMutableMap(record());
        if (issue == null) {
            mutableMap.remove("isolationIssue");
        } else {
            mutableMap.put("isolationIssue", JsonElementKt.JsonPrimitive(issue));
        }
        INSTANCE.writeJson(getRecordFile(), new JsonObject(mutableMap));
    }

    public final synchronized void resetting$app_release() {
        Files.deleteIfExists(getRecordFile().toPath());
        installing$app_release(UiTextKt.tr(R.string.sandbox_resetting, new Object[0]), 0);
    }

    public final synchronized void cleared$app_release() {
        this.installing = null;
        refresh();
    }

    public final synchronized void refresh() {
        this._status.setValue(read());
    }

    private final SandboxStatus read() {
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        if (!this.abis.invoke().contains(DeviceFacts.ARM64)) {
            return new SandboxStatus.Unsupported(UiTextKt.tr(R.string.install_unsupported, new Object[0]));
        }
        SandboxStatus.Installing installing = this.installing;
        if (installing != null) {
            return installing;
        }
        Map<String, JsonElement> mapRecord = record();
        JsonElement jsonElement = mapRecord.get("completedStep");
        String contentOrNull = null;
        String contentOrNull2 = (jsonElement == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive2);
        JsonElement jsonElement2 = mapRecord.get("broken");
        if (jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null) {
            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        boolean zExists = Files.exists(new File(this.dirs.getRootfs(), "bin/sh").toPath(), LinkOption.NOFOLLOW_LINKS);
        if (Intrinsics.areEqual(contentOrNull2, "Done") && zExists) {
            return new SandboxStatus.Ready(getNetworkAllowed());
        }
        if (Intrinsics.areEqual(contentOrNull2, "Done")) {
            return new SandboxStatus.Broken(UiTextKt.tr(R.string.sandbox_incomplete, new Object[0]));
        }
        if (contentOrNull != null) {
            return new SandboxStatus.Broken(contentOrNull);
        }
        if (contentOrNull2 != null) {
            return new SandboxStatus.Broken(UiTextKt.tr(R.string.sandbox_not_finished, new Object[0]));
        }
        return SandboxStatus.NotInstalled.INSTANCE;
    }

    private final Map<String, JsonElement> record() {
        return INSTANCE.readJson(getRecordFile());
    }

    private final Map<String, JsonElement> settings() {
        return INSTANCE.readJson(this.settingsFile);
    }

    private final synchronized void putSetting(String key, JsonPrimitive value) {
        INSTANCE.writeJson(this.settingsFile, new JsonObject(MapsKt.plus(settings(), TuplesKt.to(key, value))));
    }

    /* JADX INFO: compiled from: SandboxState.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SandboxState$Companion;", "", "<init>", "()V", "get", "Lcom/wangzan101/mika/cap/sandbox/SandboxState;", "context", "Landroid/content/Context;", "readJson", "", "", "Lkotlinx/serialization/json/JsonElement;", "f", "Ljava/io/File;", "writeJson", "", "o", "Lkotlinx/serialization/json/JsonObject;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SandboxState get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return SandboxOwner.INSTANCE.of(context).getSandboxState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, JsonElement> readJson(File f) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(f, null, 1, null))));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            JsonObject jsonObject = (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            return jsonObject != null ? jsonObject : MapsKt.emptyMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void writeJson(File f, JsonObject o) throws IOException {
            File parentFile = f.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file = new File(f.getPath() + ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                FileOutputStream fileOutputStream2 = fileOutputStream;
                byte[] bytes = o.toString().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                fileOutputStream2.write(bytes);
                fileOutputStream2.getFD().sync();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                Files.move(file.toPath(), f.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }
}
