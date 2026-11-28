package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.wangzan101.mika.core.model.ImageAspect;
import com.wangzan101.mika.core.model.ImageCapabilities;
import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ImageModelSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ!\u0010\u001d\u001a\u00020\u000e2\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001f¢\u0006\u0002\b H\u0002J\b\u0010!\u001a\u00020\bH\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/settings/ImageModelSettings;", "", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/settings/ImageSettingsState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "setEnabled", "", "on", "", "setChoice", "choice", "Lcom/wangzan101/mika/settings/ImageChoice;", "setMaxPerTask", "n", "", "setSaveEnabled", "setAskBeforeSave", "setAskBeforeGenerate", "setSupportsEdit", "capabilities", "Lcom/wangzan101/mika/core/model/ImageCapabilities;", "update", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "read", "encode", "Lkotlinx/serialization/json/JsonObject;", "decode", "obj", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageModelSettings {
    private static final String KEY = "image_settings";
    private final MutableStateFlow<ImageSettingsState> _state;
    private final SharedPreferences prefs;
    private final StateFlow<ImageSettingsState> state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ImageModelSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageProtocol.values().length];
            try {
                iArr[ImageProtocol.OpenAiImages.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageProtocol.GeminiImage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ImageModelSettings(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
        MutableStateFlow<ImageSettingsState> MutableStateFlow = StateFlowKt.MutableStateFlow(read());
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<ImageSettingsState> getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageSettingsState setEnabled$lambda$0(boolean z, ImageSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return ImageSettingsState.copy$default(update, z, null, 0, false, false, false, false, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    public final void setEnabled(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.ImageModelSettings$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageModelSettings.setEnabled$lambda$0(on, (ImageSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageSettingsState setChoice$lambda$1(ImageChoice imageChoice, ImageSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return ImageSettingsState.copy$default(update, false, imageChoice, 0, false, false, false, false, 125, null);
    }

    public final void setChoice(final ImageChoice choice) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.ImageModelSettings$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageModelSettings.setChoice$lambda$1(choice, (ImageSettingsState) obj);
            }
        });
    }

    public final void setMaxPerTask(final int n) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.ImageModelSettings$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageModelSettings.setMaxPerTask$lambda$2(n, (ImageSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageSettingsState setMaxPerTask$lambda$2(int i, ImageSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return ImageSettingsState.copy$default(update, false, null, RangesKt.coerceIn(i, 1, 50), false, false, false, false, 123, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageSettingsState setSaveEnabled$lambda$3(boolean z, ImageSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return ImageSettingsState.copy$default(update, false, null, 0, z, false, false, false, 119, null);
    }

    public final void setSaveEnabled(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.ImageModelSettings$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageModelSettings.setSaveEnabled$lambda$3(on, (ImageSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageSettingsState setAskBeforeSave$lambda$4(boolean z, ImageSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return ImageSettingsState.copy$default(update, false, null, 0, false, z, false, false, 111, null);
    }

    public final void setAskBeforeSave(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.ImageModelSettings$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageModelSettings.setAskBeforeSave$lambda$4(on, (ImageSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageSettingsState setAskBeforeGenerate$lambda$5(boolean z, ImageSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return ImageSettingsState.copy$default(update, false, null, 0, false, false, z, false, 95, null);
    }

    public final void setAskBeforeGenerate(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.ImageModelSettings$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageModelSettings.setAskBeforeGenerate$lambda$5(on, (ImageSettingsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageSettingsState setSupportsEdit$lambda$6(boolean z, ImageSettingsState update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return ImageSettingsState.copy$default(update, false, null, 0, false, false, false, z, 63, null);
    }

    public final void setSupportsEdit(final boolean on) {
        update(new Function1() { // from class: com.wangzan101.mika.settings.ImageModelSettings$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageModelSettings.setSupportsEdit$lambda$6(on, (ImageSettingsState) obj);
            }
        });
    }

    public final ImageCapabilities capabilities() {
        ImageCapabilities imageCapabilities;
        ImageChoice choice = this._state.getValue().getChoice();
        if (choice == null) {
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[choice.getProtocol().ordinal()];
        if (i == 1) {
            imageCapabilities = new ImageCapabilities(true, 4, 4, SetsKt.setOf((Object[]) new ImageAspect[]{ImageAspect.Square, ImageAspect.Portrait, ImageAspect.Landscape}));
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            imageCapabilities = new ImageCapabilities(true, 4, 4, CollectionsKt.toSet(ImageAspect.getEntries()));
        }
        ImageCapabilities imageCapabilities2 = imageCapabilities;
        return this._state.getValue().getSupportsEdit() ? imageCapabilities2 : ImageCapabilities.copy$default(imageCapabilities2, false, 0, 0, null, 12, null);
    }

    private final void update(Function1<? super ImageSettingsState, ImageSettingsState> block) {
        ImageSettingsState imageSettingsStateInvoke = block.invoke(this._state.getValue());
        this.prefs.edit().putString(KEY, encode(imageSettingsStateInvoke).toString()).apply();
        this._state.setValue(imageSettingsStateInvoke);
    }

    private final ImageSettingsState read() {
        Object objM9749constructorimpl;
        String string = this.prefs.getString(KEY, null);
        if (string == null) {
            return new ImageSettingsState(false, null, 0, false, false, false, false, 127, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ImageModelSettings imageModelSettings = this;
            objM9749constructorimpl = Result.m9749constructorimpl(decode(JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(string))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        ImageSettingsState imageSettingsState = (ImageSettingsState) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        return imageSettingsState == null ? new ImageSettingsState(false, null, 0, false, false, false, false, 127, null) : imageSettingsState;
    }

    private static final boolean decode$bool(JsonObject jsonObject, String str, boolean z) {
        Boolean booleanOrNull;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        return (jsonPrimitive == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive)) == null) ? z : booleanOrNull.booleanValue();
    }

    private final ImageSettingsState decode(JsonObject obj) {
        Integer intOrNull;
        String str;
        Object obj2 = obj.get("providerId");
        JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
        Object obj3 = obj.get(ProviderStore.USE_MODEL);
        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
        String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        ImageProtocol.Companion companion = ImageProtocol.INSTANCE;
        Object obj4 = obj.get("protocol");
        JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        ImageProtocol imageProtocolOf = companion.of(jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null);
        String str2 = contentOrNull;
        ImageChoice imageChoice = (str2 == null || StringsKt.isBlank(str2) || (str = contentOrNull2) == null || StringsKt.isBlank(str) || imageProtocolOf == null) ? null : new ImageChoice(contentOrNull, contentOrNull2, imageProtocolOf);
        boolean zDecode$bool = decode$bool(obj, PocketGuardManager.ENABLED, false);
        Object obj5 = obj.get("maxPerTask");
        JsonPrimitive jsonPrimitive4 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
        return new ImageSettingsState(zDecode$bool, imageChoice, RangesKt.coerceIn((jsonPrimitive4 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive4)) == null) ? 8 : intOrNull.intValue(), 1, 50), decode$bool(obj, "saveEnabled", false), decode$bool(obj, "askBeforeSave", true), decode$bool(obj, "askBeforeGenerate", false), decode$bool(obj, "supportsEdit", true));
    }

    /* JADX INFO: compiled from: ImageModelSettings.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/settings/ImageModelSettings$Companion;", "", "<init>", "()V", "KEY", "", "get", "Lcom/wangzan101/mika/settings/ImageModelSettings;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ImageModelSettings get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(FeatureFlags.PREFS, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new ImageModelSettings(sharedPreferences);
        }
    }

    private final JsonObject encode(ImageSettingsState state) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, Boolean.valueOf(state.getEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "maxPerTask", Integer.valueOf(state.getMaxPerTask()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "saveEnabled", Boolean.valueOf(state.getSaveEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "askBeforeSave", Boolean.valueOf(state.getAskBeforeSave()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "askBeforeGenerate", Boolean.valueOf(state.getAskBeforeGenerate()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "supportsEdit", Boolean.valueOf(state.getSupportsEdit()));
        ImageChoice choice = state.getChoice();
        if (choice != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "providerId", choice.getProviderId());
            JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, choice.getModel());
            JsonElementBuildersKt.put(jsonObjectBuilder, "protocol", choice.getProtocol().getWire());
        }
        return jsonObjectBuilder.build();
    }
}
