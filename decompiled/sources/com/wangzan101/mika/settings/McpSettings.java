package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.SecureRandom;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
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

/* JADX INFO: compiled from: McpSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000eJ\u000e\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000eJ\u0006\u0010\"\u001a\u00020\u0011J\u0006\u0010#\u001a\u00020\u0011J\b\u0010$\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/settings/McpSettings;", "", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "random", "Ljava/security/SecureRandom;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Ljava/security/SecureRandom;)V", "file", "tokenFile", "_enabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_historyEnabled", "cachedToken", "", "port", "", "getPort", "()I", "portValue", "setPort", "", PocketGuardManager.ENABLED, "Lkotlinx/coroutines/flow/StateFlow;", "getEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "historyEnabled", "getHistoryEnabled", "setHistoryEnabled", "on", "setEnabled", HelperHandoff.KEY_TOKEN, "regenerate", "save", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpSettings {
    public static final int DEFAULT_PORT = 8765;
    private static final int MIN_TOKEN = 32;
    private final MutableStateFlow<Boolean> _enabled;
    private final MutableStateFlow<Boolean> _historyEnabled;
    private volatile String cachedToken;
    private final KeyCipher cipher;
    private final File dir;
    private final StateFlow<Boolean> enabled;
    private final File file;
    private final StateFlow<Boolean> historyEnabled;
    private volatile int portValue;
    private final SecureRandom random;
    private final File tokenFile;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final IntRange PORT_RANGE = new IntRange(1024, 65535);

    /* JADX WARN: Code duplicated, block: B:57:0x00ee  */
    public McpSettings(File dir, KeyCipher cipher, SecureRandom random) {
        Object objM9749constructorimpl;
        int iIntValue;
        Integer intOrNull;
        Boolean booleanOrNull;
        Boolean booleanOrNull2;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(random, "random");
        this.dir = dir;
        this.cipher = cipher;
        this.random = random;
        this.file = new File(dir, "mcp.json");
        this.tokenFile = new File(dir, "mcp-token.bin");
        Integer num = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            McpSettings mcpSettings = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null));
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        JsonObject jsonObject = (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) PocketGuardManager.ENABLED) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        boolean zBooleanValue = false;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf((jsonPrimitive == null || (booleanOrNull2 = JsonElementKt.getBooleanOrNull(jsonPrimitive)) == null) ? false : booleanOrNull2.booleanValue()));
        this._enabled = MutableStateFlow;
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "historyEnabled") : null;
        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        if (jsonPrimitive2 != null && (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive2)) != null) {
            zBooleanValue = booleanOrNull.booleanValue();
        }
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.valueOf(zBooleanValue));
        this._historyEnabled = MutableStateFlow2;
        JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "port") : null;
        JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        if (jsonPrimitive3 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive3)) == null) {
            iIntValue = DEFAULT_PORT;
        } else {
            int iIntValue2 = intOrNull.intValue();
            IntRange intRange = PORT_RANGE;
            int first = intRange.getFirst();
            if (iIntValue2 <= intRange.getLast() && first <= iIntValue2) {
                num = intOrNull;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = DEFAULT_PORT;
            }
        }
        this.portValue = iIntValue;
        this.enabled = FlowKt.asStateFlow(MutableStateFlow);
        this.historyEnabled = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public /* synthetic */ McpSettings(File file, KeyCipher keyCipher, SecureRandom secureRandom, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? new SecureRandom() : secureRandom);
    }

    /* JADX INFO: renamed from: getPort, reason: from getter */
    public final int getPortValue() {
        return this.portValue;
    }

    public final synchronized void setPort(int port) {
        IntRange intRange = PORT_RANGE;
        int first = intRange.getFirst();
        if (port > intRange.getLast() || first > port) {
            throw new IllegalArgumentException(("port must be in " + intRange).toString());
        }
        if (port == this.portValue) {
            return;
        }
        this.portValue = port;
        save();
    }

    public final StateFlow<Boolean> getEnabled() {
        return this.enabled;
    }

    public final StateFlow<Boolean> getHistoryEnabled() {
        return this.historyEnabled;
    }

    public final synchronized void setHistoryEnabled(boolean on) {
        this._historyEnabled.setValue(Boolean.valueOf(on));
        save();
    }

    public final synchronized void setEnabled(boolean on) {
        this._enabled.setValue(Boolean.valueOf(on));
        save();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:16:0x003a, B:19:0x0041, B:21:0x0045, B:25:0x0050, B:26:0x0053, B:15:0x0030, B:8:0x0008, B:10:0x0015, B:12:0x002a), top: B:32:0x0001, inners: #1 }] */
    public final synchronized String token() {
        Object objM9749constructorimpl;
        String strRegenerate;
        String str = this.cachedToken;
        if (str != null) {
            return str;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            McpSettings mcpSettings = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.tokenFile.isFile() ? new String(this.cipher.decrypt(FilesKt.readBytes(this.tokenFile)), Charsets.UTF_8) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str2 = (String) objM9749constructorimpl;
        if (str2 == null) {
            strRegenerate = regenerate();
        } else {
            strRegenerate = str2.length() >= 32 ? str2 : null;
            if (strRegenerate != null) {
                this.cachedToken = strRegenerate;
            } else {
                strRegenerate = regenerate();
            }
        }
        return strRegenerate;
    }

    public final synchronized String regenerate() {
        String strEncodeToString;
        byte[] bArr = new byte[32];
        this.random.nextBytes(bArr);
        strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr);
        this.dir.mkdirs();
        File file = new File(this.dir, this.tokenFile.getName() + ".tmp");
        KeyCipher keyCipher = this.cipher;
        Intrinsics.checkNotNull(strEncodeToString);
        byte[] bytes = strEncodeToString.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        FilesKt.writeBytes(file, keyCipher.encrypt(bytes));
        Files.move(file.toPath(), this.tokenFile.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        this.cachedToken = strEncodeToString;
        return strEncodeToString;
    }

    private final synchronized void save() {
        this.dir.mkdirs();
        File file = new File(this.dir, this.file.getName() + ".tmp");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, this._enabled.getValue());
        JsonElementBuildersKt.put(jsonObjectBuilder, "port", Integer.valueOf(getPortValue()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "historyEnabled", this._historyEnabled.getValue());
        FilesKt.writeText$default(file, jsonObjectBuilder.build().toString(), null, 2, null);
        Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    /* JADX INFO: compiled from: McpSettings.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/settings/McpSettings$Companion;", "", "<init>", "()V", "DEFAULT_PORT", "", "PORT_RANGE", "Lkotlin/ranges/IntRange;", "getPORT_RANGE", "()Lkotlin/ranges/IntRange;", "MIN_TOKEN", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IntRange getPORT_RANGE() {
            return McpSettings.PORT_RANGE;
        }
    }
}
