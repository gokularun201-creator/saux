package com.wangzan101.mika.settings;

import com.wangzan101.mika.cap.phone.setup.PairingChannel;
import com.wangzan101.mika.core.remote.RelayGateway;
import com.wangzan101.mika.core.remote.RelayPairing;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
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

/* JADX INFO: compiled from: RelaySettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u0013J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J \u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/settings/RelaySettings;", "", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;)V", "file", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/settings/RelayConfig;", "config", "Lkotlinx/coroutines/flow/StateFlow;", "getConfig", "()Lkotlinx/coroutines/flow/StateFlow;", PairingChannel.LEGACY, "Lcom/wangzan101/mika/core/remote/RelayPairing;", "save", "", "setEnabled", "on", "", "setDeviceAccess", "clear", "o", "Lkotlinx/serialization/json/JsonObject;", "read", "write", PocketGuardManager.ENABLED, "deviceAccess", "string", "", "name", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelaySettings {
    public static final int $stable = 8;
    private final KeyCipher cipher;
    private final StateFlow<RelayConfig> config;
    private final File dir;
    private final File file;
    private final MutableStateFlow<RelayConfig> mutable;

    public RelaySettings(File dir, KeyCipher cipher) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        this.dir = dir;
        this.cipher = cipher;
        this.file = new File(dir, "remote-relay.bin");
        try {
            Result.Companion companion = Result.INSTANCE;
            RelaySettings relaySettings = this;
            JsonObject jsonObject = read();
            objM9749constructorimpl = Result.m9749constructorimpl(jsonObject != null ? config(jsonObject) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        RelayConfig relayConfig = (RelayConfig) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        MutableStateFlow<RelayConfig> MutableStateFlow = StateFlowKt.MutableStateFlow(relayConfig == null ? new RelayConfig(false, null, false, 7, null) : relayConfig);
        this.mutable = MutableStateFlow;
        this.config = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<RelayConfig> getConfig() {
        return this.config;
    }

    public final synchronized RelayPairing pairing() {
        Object objM9749constructorimpl;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            RelaySettings relaySettings = this;
            JsonObject jsonObject = read();
            if (jsonObject == null) {
                return null;
            }
            if (!Intrinsics.areEqual(config(jsonObject), this.config.getValue())) {
                return null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(new RelayPairing(string(jsonObject, "gateway"), string(jsonObject, "deviceToken")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (RelayPairing) obj;
    }

    public final synchronized void save(RelayPairing pairing) {
        Intrinsics.checkNotNullParameter(pairing, "pairing");
        write(pairing, false, false);
    }

    public final synchronized void setEnabled(boolean on) {
        try {
            RelayPairing relayPairingPairing = pairing();
            if (relayPairingPairing != null) {
                write(relayPairingPairing, on, this.config.getValue().getDeviceAccess());
            } else {
                if (on) {
                    throw new IllegalStateException("Pair the gateway first".toString());
                }
                clear();
            }
        } catch (Exception e) {
            if (!on) {
                this.mutable.setValue(new RelayConfig(false, null, false, 7, null));
                this.file.delete();
            }
            throw e;
        }
    }

    public final synchronized void setDeviceAccess(boolean on) {
        try {
            RelayPairing relayPairingPairing = pairing();
            if (relayPairingPairing == null) {
                throw new IllegalStateException("Pair the gateway first".toString());
            }
            write(relayPairingPairing, this.config.getValue().getEnabled(), on);
        } catch (Exception e) {
            if (!on) {
                MutableStateFlow<RelayConfig> mutableStateFlow = this.mutable;
                mutableStateFlow.setValue(RelayConfig.copy$default(mutableStateFlow.getValue(), false, null, false, 3, null));
            }
            throw e;
        }
    }

    public final synchronized void clear() {
        if (this.file.exists() && !this.file.delete()) {
            throw new IllegalStateException("Cannot remove pairing".toString());
        }
        this.mutable.setValue(new RelayConfig(false, null, false, 7, null));
    }

    private final RelayConfig config(JsonObject o) {
        String url = RelayGateway.Companion.parse$default(RelayGateway.INSTANCE, string(o, "gateway"), false, 2, null).getUrl();
        if (!new Regex("[A-Za-z0-9_-]{43}").matches(string(o, "deviceToken"))) {
            throw new IllegalStateException("Check failed.");
        }
        Object obj = o.get(PocketGuardManager.ENABLED);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        boolean zAreEqual = jsonPrimitive != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) true) : false;
        Object obj2 = o.get("deviceAccess");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        return new RelayConfig(zAreEqual, url, jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) true) : false);
    }

    private final JsonObject read() {
        if (!this.file.exists()) {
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

    private final String string(JsonObject o, String name) {
        Object value = MapsKt.getValue(o, name);
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
        return ((JsonPrimitive) value).getContent();
    }

    private final void write(RelayPairing pairing, boolean enabled, boolean deviceAccess) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, Boolean.valueOf(enabled));
        JsonElementBuildersKt.put(jsonObjectBuilder, "gateway", pairing.getGateway());
        JsonElementBuildersKt.put(jsonObjectBuilder, "deviceAccess", Boolean.valueOf(deviceAccess));
        JsonElementBuildersKt.put(jsonObjectBuilder, "deviceToken", pairing.getDeviceToken());
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        RelayConfig relayConfigConfig = config(jsonObjectBuild);
        byte[] bytes = jsonObjectBuild.toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        this.dir.mkdirs();
        File file = new File(this.dir, this.file.getName() + ".tmp");
        try {
            FilesKt.writeBytes(file, this.cipher.encrypt(bytes));
            Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            this.mutable.setValue(relayConfigConfig);
        } finally {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            file.delete();
        }
    }
}
