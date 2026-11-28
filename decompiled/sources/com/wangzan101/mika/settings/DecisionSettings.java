package com.wangzan101.mika.settings;

import android.content.Context;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.model.decision.DecisionConfig;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.model.decision.DecisionProtocol;
import com.wangzan101.mika.core.model.decision.GoogleDecisionModel;
import com.wangzan101.mika.core.model.decision.SystemOneDecisionModel;
import com.wangzan101.mika.core.model.usage.UsageLedger;
import com.wangzan101.mika.core.model.usage.UsagePurpose;
import com.wangzan101.mika.core.model.usage.UsageSink;
import com.wangzan101.mika.core.model.usage.UsageSource;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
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

/* JADX INFO: compiled from: DecisionSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nJ\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\nH\u0002J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\nJ\u0016\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\nJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\nJ\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u001d\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\nH\u0000¢\u0006\u0002\b\"J\u0016\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/settings/DecisionSettings;", "", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "usage", "Lcom/wangzan101/mika/core/model/usage/UsageSink;", "geminiKeyProvider", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lcom/wangzan101/mika/core/model/usage/UsageSink;Lkotlin/jvm/functions/Function0;)V", "file", "mutable", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/model/decision/DecisionConfig;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", VoiceVendors.F_API_KEY, "storedGeminiApiKey", "effectiveApiKey", "config", "explicitKey", "canSave", "", "canTest", "save", "", "createModel", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "testModel", "testModel$app_release", "read", "Lkotlin/Pair;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DecisionSettings {
    private static volatile DecisionSettings instance;
    private final KeyCipher cipher;
    private final File dir;
    private final File file;
    private final Function0<String> geminiKeyProvider;
    private final MutableStateFlow<DecisionConfig> mutable;
    private final StateFlow<DecisionConfig> state;
    private final UsageSink usage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: DecisionSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DecisionProtocol.values().length];
            try {
                iArr[DecisionProtocol.Google.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DecisionProtocol.SystemOne.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DecisionSettings(File dir, KeyCipher cipher, UsageSink usage, Function0<String> geminiKeyProvider) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(usage, "usage");
        Intrinsics.checkNotNullParameter(geminiKeyProvider, "geminiKeyProvider");
        this.dir = dir;
        this.cipher = cipher;
        this.usage = usage;
        this.geminiKeyProvider = geminiKeyProvider;
        this.file = new File(dir, "decision-model.bin");
        try {
            Result.Companion companion = Result.INSTANCE;
            DecisionSettings decisionSettings = this;
            Pair<DecisionConfig, String> pair = read();
            objM9749constructorimpl = Result.m9749constructorimpl(pair != null ? pair.getFirst() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        DecisionConfig decisionConfig = (DecisionConfig) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        MutableStateFlow<DecisionConfig> MutableStateFlow = StateFlowKt.MutableStateFlow(decisionConfig == null ? new DecisionConfig(false, (String) null, (String) null, (DecisionProtocol) null, 15, (DefaultConstructorMarker) null) : decisionConfig);
        this.mutable = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ DecisionSettings(File file, KeyCipher keyCipher, AnonymousClass1 anonymousClass1, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? new UsageSink() { // from class: com.wangzan101.mika.settings.DecisionSettings.1
            @Override // com.wangzan101.mika.core.model.usage.UsageSink
            public final void record(UsageSource usageSource, Usage usage) {
                Intrinsics.checkNotNullParameter(usageSource, "<unused var>");
            }

            @Override // com.wangzan101.mika.core.model.usage.UsageSink
            public void record(UsageSource usageSource, Usage usage, int i2) {
                UsageSink.DefaultImpls.record(this, usageSource, usage, i2);
            }
        } : anonymousClass1, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.DecisionSettings.2
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : anonymousClass2);
    }

    public final StateFlow<DecisionConfig> getState() {
        return this.state;
    }

    public final synchronized String apiKey() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DecisionSettings decisionSettings = this;
            Pair<DecisionConfig, String> pair = read();
            String second = null;
            if (pair != null) {
                if (!Intrinsics.areEqual(pair.getFirst(), this.state.getValue())) {
                    pair = null;
                }
                if (pair != null) {
                    second = pair.getSecond();
                }
            }
            if (second == null) {
                second = "";
            }
            objM9749constructorimpl = Result.m9749constructorimpl(second);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = "";
        }
        return (String) objM9749constructorimpl;
    }

    public final String storedGeminiApiKey() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DecisionSettings decisionSettings = this;
            String strInvoke = this.geminiKeyProvider.invoke();
            String string = strInvoke != null ? StringsKt.trim((CharSequence) strInvoke).toString() : null;
            if (string == null) {
                string = "";
            }
            objM9749constructorimpl = Result.m9749constructorimpl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? "" : objM9749constructorimpl);
    }

    private final String effectiveApiKey(DecisionConfig config, String explicitKey) {
        String string = StringsKt.trim((CharSequence) explicitKey).toString();
        if (string.length() > 0) {
            return string;
        }
        return config.getProtocol() == DecisionProtocol.Google ? storedGeminiApiKey() : "";
    }

    public final boolean canSave(DecisionConfig config, String apiKey) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return INSTANCE.valid(config, effectiveApiKey(config, apiKey));
    }

    public final boolean canTest(DecisionConfig config, String apiKey) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return INSTANCE.valid(DecisionConfig.copy$default(config, true, null, null, null, 14, null), effectiveApiKey(config, apiKey));
    }

    public final synchronized void save(DecisionConfig config, String apiKey) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        DecisionConfig decisionConfigCopy$default = DecisionConfig.copy$default(config, false, StringsKt.trim((CharSequence) config.getEndpoint()).toString(), StringsKt.trim((CharSequence) config.getModel()).toString(), null, 9, null);
        String string = StringsKt.trim((CharSequence) apiKey).toString();
        if (!canSave(decisionConfigCopy$default, string)) {
            throw new IllegalArgumentException("Invalid decision model configuration".toString());
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, Boolean.valueOf(decisionConfigCopy$default.getEnabled()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "endpoint", decisionConfigCopy$default.getEndpoint());
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, decisionConfigCopy$default.getModel());
        JsonElementBuildersKt.put(jsonObjectBuilder, "protocol", decisionConfigCopy$default.getProtocol().name());
        JsonElementBuildersKt.put(jsonObjectBuilder, VoiceVendors.F_API_KEY, string);
        byte[] bytes = jsonObjectBuilder.build().toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        this.dir.mkdirs();
        File file = new File(this.dir, this.file.getName() + ".tmp");
        try {
            FilesKt.writeBytes(file, this.cipher.encrypt(bytes));
            Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            this.mutable.setValue(decisionConfigCopy$default);
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            file.delete();
        } catch (Throwable th) {
            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
            file.delete();
            throw th;
        }
    }

    public final synchronized DecisionModel createModel() {
        Object objM9749constructorimpl;
        DecisionConfig value = this.state.getValue();
        Object obj = null;
        if (!value.getEnabled()) {
            return null;
        }
        String strApiKey = apiKey();
        if (!canSave(value, strApiKey)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            DecisionSettings decisionSettings = this;
            objM9749constructorimpl = Result.m9749constructorimpl(testModel$app_release(value, strApiKey));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (DecisionModel) obj;
    }

    public final DecisionModel testModel$app_release(DecisionConfig config, String apiKey) {
        DecisionProtocol decisionProtocolInferredProtocol;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        String strEffectiveApiKey = effectiveApiKey(config, apiKey);
        if (config.getProtocol() == DecisionProtocol.Google) {
            decisionProtocolInferredProtocol = DecisionProtocol.Google;
        } else {
            decisionProtocolInferredProtocol = DecisionConfig.INSTANCE.inferredProtocol(config.getEndpoint(), config.getModel());
        }
        DecisionConfig decisionConfigCopy$default = DecisionConfig.copy$default(config, true, null, null, decisionProtocolInferredProtocol, 6, null);
        if (!INSTANCE.valid(decisionConfigCopy$default, strEffectiveApiKey)) {
            throw new IllegalArgumentException("Invalid decision model configuration".toString());
        }
        String string = StringsKt.trim((CharSequence) decisionConfigCopy$default.getEndpoint()).toString();
        String string2 = StringsKt.trim((CharSequence) decisionConfigCopy$default.getModel()).toString();
        int i = WhenMappings.$EnumSwitchMapping$0[decisionProtocolInferredProtocol.ordinal()];
        if (i == 1) {
            final UsageSource usageSource = new UsageSource("google-decision", "Google", string2, UsagePurpose.Other, false, 16, null);
            return new GoogleDecisionModel(string, strEffectiveApiKey, string2, null, new Function2() { // from class: com.wangzan101.mika.settings.DecisionSettings$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DecisionSettings.testModel$lambda$8(this.f$0, usageSource, (Usage) obj, ((Integer) obj2).intValue());
                }
            }, 8, null);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        final UsageSource usageSource2 = new UsageSource("jev-decision", "Jev", string2, UsagePurpose.Other, false, 16, null);
        return new SystemOneDecisionModel(string, strEffectiveApiKey, string2, null, new Function2() { // from class: com.wangzan101.mika.settings.DecisionSettings$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DecisionSettings.testModel$lambda$9(this.f$0, usageSource2, (Usage) obj, ((Integer) obj2).intValue());
            }
        }, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit testModel$lambda$8(DecisionSettings decisionSettings, UsageSource usageSource, Usage usage, int i) {
        decisionSettings.usage.record(usageSource, usage, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit testModel$lambda$9(DecisionSettings decisionSettings, UsageSource usageSource, Usage usage, int i) {
        decisionSettings.usage.record(usageSource, usage, i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0096 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:6:0x0016, B:8:0x0040, B:10:0x005a, B:13:0x0060, B:18:0x006a, B:20:0x0070, B:21:0x007a, B:23:0x0080, B:26:0x0092, B:29:0x009c, B:31:0x00ad, B:34:0x00ba, B:35:0x00c5, B:28:0x0096, B:36:0x00c6, B:37:0x00d1), top: B:41:0x0016 }] */
    private final Pair<DecisionConfig, String> read() {
        DecisionProtocol decisionProtocolInferredProtocol;
        String content;
        DecisionProtocol decisionProtocol = null;
        if (!this.file.isFile()) {
            return null;
        }
        byte[] bArrDecrypt = this.cipher.decrypt(FilesKt.readBytes(this.file));
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(new String(bArrDecrypt, Charsets.UTF_8));
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            JsonObject jsonObject = (JsonObject) toJsonElement;
            Object value = MapsKt.getValue(jsonObject, PocketGuardManager.ENABLED);
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
            Boolean booleanOrNull = JsonElementKt.getBooleanOrNull((JsonPrimitive) value);
            if (booleanOrNull == null) {
                throw new IllegalStateException("Invalid enabled state".toString());
            }
            boolean zBooleanValue = booleanOrNull.booleanValue();
            String str = read$string(jsonObject, "endpoint");
            String str2 = read$string(jsonObject, ProviderStore.USE_MODEL);
            Object obj = jsonObject.get((Object) "protocol");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null) {
                decisionProtocolInferredProtocol = DecisionConfig.INSTANCE.inferredProtocol(str, str2);
            } else {
                if (!jsonPrimitive.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) {
                    decisionProtocolInferredProtocol = DecisionConfig.INSTANCE.inferredProtocol(str, str2);
                } else {
                    for (DecisionProtocol decisionProtocol2 : DecisionProtocol.getEntries()) {
                        if (Intrinsics.areEqual(decisionProtocol2.name(), content)) {
                            decisionProtocol = decisionProtocol2;
                            break;
                        }
                    }
                    decisionProtocolInferredProtocol = decisionProtocol;
                    if (decisionProtocolInferredProtocol == null) {
                        decisionProtocolInferredProtocol = DecisionConfig.INSTANCE.inferredProtocol(str, str2);
                    }
                }
            }
            DecisionConfig decisionConfig = new DecisionConfig(zBooleanValue, str, str2, decisionProtocolInferredProtocol);
            String str3 = read$string(jsonObject, VoiceVendors.F_API_KEY);
            if (!canSave(decisionConfig, str3)) {
                throw new IllegalStateException("Invalid decision model configuration".toString());
            }
            Pair<DecisionConfig, String> pair = TuplesKt.to(decisionConfig, str3);
            ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
            return pair;
        } catch (Throwable th) {
            ArraysKt.fill$default(bArrDecrypt, (byte) 0, 0, 0, 6, (Object) null);
            throw th;
        }
    }

    private static final String read$string(JsonObject jsonObject, String str) {
        Object value = MapsKt.getValue(jsonObject, str);
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
        return ((JsonPrimitive) value).getContent();
    }

    /* JADX INFO: compiled from: DecisionSettings.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/settings/DecisionSettings$Companion;", "", "<init>", "()V", "instance", "Lcom/wangzan101/mika/settings/DecisionSettings;", "get", "context", "Landroid/content/Context;", "valid", "", "config", "Lcom/wangzan101/mika/core/model/decision/DecisionConfig;", VoiceVendors.F_API_KEY, "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DecisionSettings get(Context context) {
            UsageLedger usage;
            Intrinsics.checkNotNullParameter(context, "context");
            DecisionSettings decisionSettings = DecisionSettings.instance;
            if (decisionSettings == null) {
                synchronized (this) {
                    final Context applicationContext = context.getApplicationContext();
                    decisionSettings = DecisionSettings.instance;
                    if (decisionSettings == null) {
                        File file = new File(applicationContext.getFilesDir(), "settings");
                        KeyCipher keyCipherKeystoreKeyCipher = KeyCipherKt.KeystoreKeyCipher("mika-decision-key");
                        MikaApp mikaApp = applicationContext instanceof MikaApp ? (MikaApp) applicationContext : null;
                        decisionSettings = new DecisionSettings(file, keyCipherKeystoreKeyCipher, (mikaApp == null || (usage = mikaApp.getUsage()) == null) ? new UsageSink() { // from class: com.wangzan101.mika.settings.DecisionSettings$Companion$get$1$1
                            @Override // com.wangzan101.mika.core.model.usage.UsageSink
                            public final void record(UsageSource usageSource, Usage usage2) {
                                Intrinsics.checkNotNullParameter(usageSource, "<unused var>");
                            }

                            @Override // com.wangzan101.mika.core.model.usage.UsageSink
                            public void record(UsageSource usageSource, Usage usage2, int i) {
                                UsageSink.DefaultImpls.record(this, usageSource, usage2, i);
                            }
                        } : usage, new Function0() { // from class: com.wangzan101.mika.settings.DecisionSettings$Companion$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return DecisionSettings.Companion.get$lambda$2$lambda$0(applicationContext);
                            }
                        });
                        Companion companion = DecisionSettings.INSTANCE;
                        DecisionSettings.instance = decisionSettings;
                    }
                }
            }
            return decisionSettings;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String get$lambda$2$lambda$0(Context context) {
            ProviderStore.Companion companion = ProviderStore.INSTANCE;
            Intrinsics.checkNotNull(context);
            return ProviderServicesKt.geminiDeveloperApiKey(companion.get(context));
        }

        public final boolean valid(DecisionConfig config, String apiKey) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            if (!DecisionConfig.INSTANCE.isValidEndpoint(StringsKt.trim((CharSequence) config.getEndpoint()).toString())) {
                return false;
            }
            if ((config.getProtocol() == DecisionProtocol.Google && DecisionConfig.INSTANCE.isAiPlatformEndpoint(config.getEndpoint())) || StringsKt.isBlank(config.getModel())) {
                return false;
            }
            String model = config.getModel();
            for (int i = 0; i < model.length(); i++) {
                if (Character.isISOControl(model.charAt(i))) {
                    return false;
                }
            }
            String str = apiKey;
            String string = StringsKt.trim((CharSequence) str).toString();
            for (int i2 = 0; i2 < string.length(); i2++) {
                char cCharAt = string.charAt(i2);
                if ('!' > cCharAt || cCharAt >= 127) {
                    return false;
                }
            }
            return (config.getEnabled() && StringsKt.isBlank(str)) ? false : true;
        }
    }
}
