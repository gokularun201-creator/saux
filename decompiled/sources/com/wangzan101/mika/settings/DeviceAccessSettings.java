package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.device.CredentialKind;
import com.wangzan101.mika.core.device.DeviceAccessStore;
import com.wangzan101.mika.core.device.DeviceCredential;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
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

/* JADX INFO: compiled from: DeviceAccessSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011J\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011J\u0016\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\u001bJ\n\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010&\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010'\u001a\u00020\u0011H\u0016J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%H\u0016J\n\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020*H\u0002J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u001a\u0010.\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/settings/DeviceAccessSettings;", "Lcom/wangzan101/mika/core/device/DeviceAccessStore;", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;)V", "file", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/settings/DeviceAccessConfig;", "config", "Lkotlinx/coroutines/flow/StateFlow;", "getConfig", "()Lkotlinx/coroutines/flow/StateFlow;", PocketGuardManager.ENABLED, "", "getEnabled", "()Z", "localEnabled", "getLocalEnabled", "credentialConfigured", "getCredentialConfigured", "attemptBlocked", "getAttemptBlocked", "setEnabled", "", "on", "setLocalEnabled", "setCredential", "kind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "value", "", "clearCredential", "credential", "Lcom/wangzan101/mika/core/device/DeviceCredential;", "beginAttempt", "beginLocalAttempt", "completeAttempt", "read", "Lkotlinx/serialization/json/JsonObject;", "configOf", "o", "update", "save", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceAccessSettings implements DeviceAccessStore {
    public static final int $stable = 8;
    private final KeyCipher cipher;
    private final StateFlow<DeviceAccessConfig> config;
    private final File dir;
    private final File file;
    private final MutableStateFlow<DeviceAccessConfig> mutable;

    public DeviceAccessSettings(File dir, KeyCipher cipher) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.dir = dir;
        this.cipher = cipher;
        this.file = new File(dir, "device-access.bin");
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceAccessSettings deviceAccessSettings = this;
            JsonObject jsonObject = read();
            objM9749constructorimpl = Result.m9749constructorimpl(jsonObject != null ? configOf(jsonObject) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        DeviceAccessConfig deviceAccessConfig = (DeviceAccessConfig) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        MutableStateFlow<DeviceAccessConfig> MutableStateFlow = StateFlowKt.MutableStateFlow(deviceAccessConfig == null ? new DeviceAccessConfig(false, false, null, false, false, null, 63, null) : deviceAccessConfig);
        this.mutable = MutableStateFlow;
        this.config = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<DeviceAccessConfig> getConfig() {
        return this.config;
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessStore
    public boolean getEnabled() {
        return this.config.getValue().getEnabled();
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessStore
    public boolean getLocalEnabled() {
        return this.config.getValue().getLocalEnabled();
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessStore
    public boolean getCredentialConfigured() {
        return this.config.getValue().getKind() != null;
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessStore
    public boolean getAttemptBlocked() {
        return this.config.getValue().getBlocked();
    }

    public final synchronized void setEnabled(boolean on) {
        try {
            update(DeviceAccessConfig.copy$default(this.config.getValue(), on, false, null, false, false, null, 62, null));
        } catch (Exception e) {
            if (!on) {
                this.mutable.setValue(DeviceAccessConfig.copy$default(this.config.getValue(), false, false, null, false, false, null, 62, null));
                this.file.delete();
            }
            throw e;
        }
    }

    public final synchronized void setLocalEnabled(boolean on) {
        try {
            update(DeviceAccessConfig.copy$default(this.config.getValue(), false, on, null, false, false, null, 61, null));
        } catch (Exception e) {
            if (!on) {
                this.mutable.setValue(DeviceAccessConfig.copy$default(this.config.getValue(), false, false, null, false, false, null, 61, null));
                this.file.delete();
            }
            throw e;
        }
    }

    public final synchronized void setCredential(CredentialKind kind, String value) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(value, "value");
        char[] charArray = value.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        try {
            if (!DeviceCredential.INSTANCE.valid(kind, charArray)) {
                throw new IllegalArgumentException("Unsupported credential format".toString());
            }
            ArraysKt.fill$default(charArray, (char) 0, 0, 0, 6, (Object) null);
            DeviceAccessConfig value2 = this.config.getValue();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            save(DeviceAccessConfig.copy$default(value2, false, false, kind, false, false, string, 3, null), value);
        } catch (Throwable th) {
            ArraysKt.fill$default(charArray, (char) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    public final synchronized void clearCredential() {
        save(DeviceAccessConfig.copy$default(this.config.getValue(), false, false, null, false, false, "", 3, null), null);
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessStore
    public synchronized DeviceCredential credential() {
        Object objM9749constructorimpl;
        DeviceCredential deviceCredential;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceAccessSettings deviceAccessSettings = this;
            JsonObject jsonObject = read();
            if (jsonObject == null) {
                return null;
            }
            DeviceAccessConfig deviceAccessConfigConfigOf = configOf(jsonObject);
            if (!Intrinsics.areEqual(deviceAccessConfigConfigOf, this.config.getValue())) {
                return null;
            }
            CredentialKind kind = deviceAccessConfigConfigOf.getKind();
            if (kind != null) {
                Object value = MapsKt.getValue(jsonObject, "credential");
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
                char[] charArray = ((JsonPrimitive) value).getContent().toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                deviceCredential = new DeviceCredential(kind, charArray, deviceAccessConfigConfigOf.getRevision());
            } else {
                deviceCredential = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(deviceCredential);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (DeviceCredential) obj;
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessStore
    public synchronized boolean beginAttempt(DeviceCredential credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        if (getEnabled() && !getAttemptBlocked() && Intrinsics.areEqual(this.config.getValue().getRevision(), credential.getRevision()) && this.config.getValue().getKind() == credential.getKind()) {
            update(DeviceAccessConfig.copy$default(this.config.getValue(), false, false, null, true, false, null, 55, null));
            return true;
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessStore
    public synchronized boolean beginLocalAttempt() {
        if (getLocalEnabled() && !this.config.getValue().getLocalBlocked() && this.config.getValue().getKind() != null) {
            update(DeviceAccessConfig.copy$default(this.config.getValue(), false, false, null, false, true, null, 47, null));
            return true;
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessStore
    public synchronized void completeAttempt(DeviceCredential credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        if (Intrinsics.areEqual(this.config.getValue().getRevision(), credential.getRevision())) {
            update(DeviceAccessConfig.copy$default(this.config.getValue(), false, false, null, false, false, null, 39, null));
        }
    }

    private final JsonObject read() {
        if (!this.file.isFile()) {
            return null;
        }
        byte[] bArrDecrypt = this.cipher.decrypt(FilesKt.readBytes(this.file));
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(new String(bArrDecrypt, Charsets.UTF_8));
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            return (JsonObject) toJsonElement;
        } finally {
            ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if (com.wangzan101.mika.core.device.DeviceCredential.INSTANCE.valid(r5, r6) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.wangzan101.mika.settings.DeviceAccessConfig configOf(kotlinx.serialization.json.JsonObject r13) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.settings.DeviceAccessSettings.configOf(kotlinx.serialization.json.JsonObject):com.wangzan101.mika.settings.DeviceAccessConfig");
    }

    private final void update(DeviceAccessConfig config) {
        DeviceCredential deviceCredentialCredential = credential();
        try {
            if (config.getKind() != null && deviceCredentialCredential == null) {
                throw new IllegalStateException("Credential unavailable; configure it again on the phone".toString());
            }
            save(config, deviceCredentialCredential != null ? new String(deviceCredentialCredential.getValue()) : null);
            if (deviceCredentialCredential != null) {
                deviceCredentialCredential.close();
            }
        } catch (Throwable th) {
            if (deviceCredentialCredential != null) {
                deviceCredentialCredential.close();
            }
            throw th;
        }
    }

    private final void save(DeviceAccessConfig config, String value) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, Boolean.valueOf(config.getEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "local_enabled", Boolean.valueOf(config.getLocalEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "blocked", Boolean.valueOf(config.getBlocked()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "local_blocked", Boolean.valueOf(config.getLocalBlocked()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "revision", config.getRevision());
        CredentialKind kind = config.getKind();
        if (kind != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "kind", kind.name());
            JsonElementBuildersKt.put(jsonObjectBuilder, "credential", value);
        }
        byte[] bytes = jsonObjectBuilder.build().toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        this.dir.mkdirs();
        File file = new File(this.dir, this.file.getName() + ".tmp");
        try {
            FilesKt.writeBytes(file, this.cipher.encrypt(bytes));
            Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            this.mutable.setValue(config);
        } finally {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            file.delete();
        }
    }
}
