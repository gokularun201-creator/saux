package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.mcp.McpUsb;
import com.wangzan101.mika.core.remote.RemoteOwnership;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.SecureRandom;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpUsbSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eBM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0018\u001a\u00020\u0006J\u0006\u0010\u0019\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/settings/McpUsbSettings;", "", "dir", "Ljava/io/File;", "bootId", "Lkotlin/Function0;", "", "infoFile", "random", "Ljava/security/SecureRandom;", "migrateTaskOwner", "Lkotlin/Function1;", "", "<init>", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/security/SecureRandom;Lkotlin/jvm/functions/Function1;)V", "file", "_enabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", HelperHandoff.KEY_TOKEN, PocketGuardManager.ENABLED, "Lkotlinx/coroutines/flow/StateFlow;", "getEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "enable", "disable", "publish", "port", "", "unpublish", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpUsbSettings {

    @Deprecated
    public static final int MIN_TOKEN = 32;
    private final MutableStateFlow<Boolean> _enabled;
    private final Function0<String> bootId;
    private final File dir;
    private final StateFlow<Boolean> enabled;
    private final File file;
    private final Function0<File> infoFile;
    private final SecureRandom random;
    private volatile String token;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public McpUsbSettings(File dir, Function0<String> bootId, Function0<? extends File> infoFile, SecureRandom random, Function1<? super String, Unit> migrateTaskOwner) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(bootId, "bootId");
        Intrinsics.checkNotNullParameter(infoFile, "infoFile");
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(migrateTaskOwner, "migrateTaskOwner");
        this.dir = dir;
        this.bootId = bootId;
        this.infoFile = infoFile;
        this.random = random;
        this.file = new File(dir, McpUsb.INFO_FILE);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._enabled = MutableStateFlow;
        this.enabled = FlowKt.asStateFlow(MutableStateFlow);
        try {
            Result.Companion companion = Result.INSTANCE;
            McpUsbSettings mcpUsbSettings = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        JsonObject jsonObject = (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "boot") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) HelperHandoff.KEY_TOKEN) : null;
        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        String content2 = (jsonPrimitive2 == null || (content2 = jsonPrimitive2.getContent()) == null || content2.length() < 32) ? null : content2;
        if (content2 != null) {
            migrateTaskOwner.invoke(RemoteOwnership.INSTANCE.of(content2));
        }
        if (content != null && Intrinsics.areEqual(content, this.bootId.invoke()) && content2 != null) {
            this.token = content2;
            this._enabled.setValue(true);
            return;
        }
        this.file.delete();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            McpUsbSettings mcpUsbSettings2 = this;
            File fileInvoke = this.infoFile.invoke();
            objM9749constructorimpl2 = Result.m9749constructorimpl(fileInvoke != null ? Boolean.valueOf(fileInvoke.delete()) : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m9748boximpl(objM9749constructorimpl2);
    }

    public /* synthetic */ McpUsbSettings(File file, Function0 function0, Function0 function1, SecureRandom secureRandom, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, function0, function1, (i & 8) != 0 ? new SecureRandom() : secureRandom, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.settings.McpUsbSettings$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpUsbSettings._init_$lambda$0((String) obj);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final StateFlow<Boolean> getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: token, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final synchronized String enable() {
        String str = this.token;
        if (str != null) {
            return str;
        }
        Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
        byte[] bArr = new byte[32];
        this.random.nextBytes(bArr);
        String strEncodeToString = encoderWithoutPadding.encodeToString(bArr);
        this.dir.mkdirs();
        File file = new File(this.dir, this.file.getName() + ".tmp");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "boot", this.bootId.invoke());
        JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_TOKEN, strEncodeToString);
        FilesKt.writeText$default(file, jsonObjectBuilder.build().toString(), null, 2, null);
        Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        this.token = strEncodeToString;
        this._enabled.setValue(true);
        Intrinsics.checkNotNull(strEncodeToString);
        return strEncodeToString;
    }

    public final synchronized void disable() {
        this.token = null;
        this._enabled.setValue(false);
        this.file.delete();
        unpublish();
    }

    public final synchronized void publish(int port) {
        String str = this.token;
        if (str == null) {
            return;
        }
        File fileInvoke = this.infoFile.invoke();
        if (fileInvoke == null) {
            return;
        }
        File parentFile = fileInvoke.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(fileInvoke.getParentFile(), fileInvoke.getName() + ".tmp");
        FilesKt.writeText$default(file, McpUsb.INSTANCE.info(port, str, this.bootId.invoke()), null, 2, null);
        if (!file.renameTo(fileInvoke)) {
            fileInvoke.delete();
            if (!file.renameTo(fileInvoke)) {
                throw new IllegalStateException("rename failed".toString());
            }
        }
    }

    public final synchronized void unpublish() {
        try {
            Result.Companion companion = Result.INSTANCE;
            McpUsbSettings mcpUsbSettings = this;
            File fileInvoke = this.infoFile.invoke();
            Result.m9749constructorimpl(fileInvoke != null ? Boolean.valueOf(fileInvoke.delete()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: McpUsbSettings.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/settings/McpUsbSettings$Companion;", "", "<init>", "()V", "MIN_TOKEN", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
