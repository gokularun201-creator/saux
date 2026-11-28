package com.wangzan101.mika.core.device;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: DeviceAccessJson.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toJson", "Lkotlinx/serialization/json/JsonObject;", "Lcom/wangzan101/mika/core/device/DeviceAccessResult;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeviceAccessJsonKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$4$lambda$3$lambda$2(DeviceState deviceState, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "interactive", Boolean.valueOf(deviceState.getInteractive()));
        JsonElementBuildersKt.put(putJsonObject, "keyguard_showing", Boolean.valueOf(deviceState.getKeyguardShowing()));
        JsonElementBuildersKt.put(putJsonObject, "device_locked", Boolean.valueOf(deviceState.getDeviceLocked()));
        JsonElementBuildersKt.put(putJsonObject, "secure", Boolean.valueOf(deviceState.getSecure()));
        JsonElementBuildersKt.put(putJsonObject, "helper_available", Boolean.valueOf(deviceState.getHelperAvailable()));
        JsonElementBuildersKt.put(putJsonObject, "user_unlocked", Boolean.valueOf(deviceState.getUserUnlocked()));
        JsonElementBuildersKt.put(putJsonObject, "ready", Boolean.valueOf(deviceState.getReady()));
        return Unit.INSTANCE;
    }

    public static final JsonObject toJson(DeviceAccessResult deviceAccessResult) {
        Intrinsics.checkNotNullParameter(deviceAccessResult, "<this>");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, deviceAccessResult.getStatus());
        JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, Boolean.valueOf(deviceAccessResult.getEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "credential_configured", Boolean.valueOf(deviceAccessResult.getCredentialConfigured()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "attempt_blocked", Boolean.valueOf(deviceAccessResult.getAttemptBlocked()));
        CredentialKind storedKind = deviceAccessResult.getStoredKind();
        if (storedKind != null) {
            String lowerCase = storedKind.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            JsonElementBuildersKt.put(jsonObjectBuilder, "stored_kind", lowerCase);
        }
        CredentialKind detectedKind = deviceAccessResult.getDetectedKind();
        if (detectedKind != null) {
            String lowerCase2 = detectedKind.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            JsonElementBuildersKt.put(jsonObjectBuilder, "detected_kind", lowerCase2);
        }
        if (!deviceAccessResult.getKeyguardDiagnostics().isEmpty()) {
            List<String> keyguardDiagnostics = deviceAccessResult.getKeyguardDiagnostics();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(keyguardDiagnostics, 10));
            Iterator<T> it = keyguardDiagnostics.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("keyguard_diagnostics", new JsonArray(arrayList));
        }
        if (Intrinsics.areEqual(deviceAccessResult.getStatus(), "credential_kind_mismatch")) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", "Re-enter the credential on the phone using the current lock-screen method (PIN or password).");
        }
        final DeviceState state = deviceAccessResult.getState();
        if (state != null) {
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "device", new Function1() { // from class: com.wangzan101.mika.core.device.DeviceAccessJsonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceAccessJsonKt.toJson$lambda$4$lambda$3$lambda$2(state, (JsonObjectBuilder) obj);
                }
            });
        }
        return jsonObjectBuilder.build();
    }
}
