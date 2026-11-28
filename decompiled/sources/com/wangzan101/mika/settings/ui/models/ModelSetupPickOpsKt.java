package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.OpenAiServiceTier;
import com.wangzan101.mika.core.net.ProxyFailure;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ModelContextSettings;
import com.wangzan101.mika.settings.ModelOption;
import com.wangzan101.mika.settings.ModelOptions;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderConnectionsKt;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderRoleOpsKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RoleChoice;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechSettings;
import com.wangzan101.mika.voice.TranscribeMethod;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.VoiceAccount;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ModelSetupPickOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u001a\u001a\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r\u001a!\u0010\u000e\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011\u001a\"\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\n\u001a$\u0010\u0015\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u001a2\u0010\u0018\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a\u001a2\u0010\u001b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a\u001a2\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a\u001ae\u0010\u001e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2,\u0010\u001f\u001a(\b\u0001\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\"\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010 H\u0000¢\u0006\u0002\u0010$\u001a:\u0010%\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a\u001a\u001c\u0010(\u001a\u00020\n*\u00020\u00022\u0006\u0010)\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u0004H\u0000\u001a:\u0010*\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a\u001am\u0010+\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2,\u0010\u001f\u001a(\b\u0001\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\"\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010 H\u0000¢\u0006\u0002\u0010,\u001a\u0083\u0001\u0010-\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2.\b\u0002\u0010\u001f\u001a(\b\u0001\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\"\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010 2\u001a\u0010/\u001a\u0016\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000400H\u0000¢\u0006\u0002\u00101\u001a\u001a\u00102\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'\u001a\u0012\u00102\u001a\u00020\u0001*\u00020\u00022\u0006\u0010&\u001a\u00020'\u001a\u001a\u00103\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00104\u001a\u000205\u001a\u001a\u00106\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0004\u001a\u001a\u00108\u001a\u00020\n*\u00020\u00022\u0006\u00109\u001a\u00020:H\u0086@¢\u0006\u0002\u0010;\u001a\u001a\u0010<\u001a\u00020\u0001*\u00020\u00022\u0006\u00107\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010=\u001a$\u0010>\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010?\u001a\u0012\u0010@\u001a\u00020\u0001*\u00020\u00022\u0006\u00104\u001a\u00020A\u001a\"\u0010B\u001a\u00020\u0001*\u00020\u00022\u0006\u0010C\u001a\u00020D2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a\u001a*\u0010E\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a\u001a\u0014\u0010F\u001a\u00020\u0004*\u00020\u00022\u0006\u0010G\u001a\u00020HH\u0000\u001a\n\u0010I\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010J\u001a\u00020\u0001*\u00020\u0002\u001a\u001a\u0010K\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004\u001a2\u0010L\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010)\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010M\u001a\b\u0012\u0004\u0012\u00020O0NH\u0000¨\u0006P"}, d2 = {"useAsMain", "", "Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;", "providerId", "", "setReasoningEffort", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "effort", "setModelContext", "", "configId", "settings", "Lcom/wangzan101/mika/settings/ModelContextSettings;", "setDailyTokenBudget", "limit", "", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Ljava/lang/String;Ljava/lang/Long;)Z", "setModelVision", ProviderStore.USE_MODEL, "sees", "setModelServiceTier", "tier", "Lcom/wangzan101/mika/core/model/OpenAiServiceTier;", "useFromProvider", "onDone", "Lkotlin/Function0;", "pick", "onPicked", "pickManual", "pickRole", "verify", "Lkotlin/Function3;", "Lcom/wangzan101/mika/settings/Provider;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/core/model/ModelRole;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "pickFallback", "slot", "", "listed", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "pickFallbackManual", "saveFallback", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/core/model/ModelRole;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "saveModelSelection", "clearNote", "save", "Lkotlin/Function2;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;)V", "clearFallback", "choose", "choice", "Lcom/wangzan101/mika/settings/RoleChoice;", "chooseGroup", "groupId", "saveGroup", ProviderStore.USE_GROUP, "Lcom/wangzan101/mika/core/model/ModelGroup;", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/core/model/ModelGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGroup", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureConfig", "(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pickSpeech", "Lcom/wangzan101/mika/voice/SpeechChoice;", "pickSttModel", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "pickSpeechModel", "proxyReason", "e", "Lcom/wangzan101/mika/core/model/ModelError$Proxy;", "clearSpeechProbe", "clearManualPick", "retestModel", "use", "options", "", "Lcom/wangzan101/mika/settings/ModelOption;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ModelSetupPickOpsKt {
    public static final void useAsMain(ModelSetupViewModel modelSetupViewModel, String providerId) {
        String str;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Provider provider = modelSetupViewModel.getStore().provider(providerId);
        if (provider == null) {
            return;
        }
        List listOfProvider$default = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider, modelSetupViewModel.getStore().list(), false, 4, null);
        String strDefaultMain$default = ModelOptions.defaultMain$default(ModelOptions.INSTANCE, listOfProvider$default, null, 2, null);
        if (strDefaultMain$default == null) {
            ModelOption modelOption = (ModelOption) CollectionsKt.firstOrNull(listOfProvider$default);
            String id = modelOption != null ? modelOption.getId() : null;
            if (id == null) {
                return;
            } else {
                str = id;
            }
        } else {
            str = strDefaultMain$default;
        }
        pick$default(modelSetupViewModel, ModelRole.Main, providerId, str, null, 8, null);
    }

    public static final void setReasoningEffort(ModelSetupViewModel modelSetupViewModel, ModelRole role, String str) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        ProviderRoleOpsKt.setReasoningEffort(modelSetupViewModel.getStore(), role, str);
        modelSetupViewModel.sync$app_release();
    }

    public static final boolean setModelContext(ModelSetupViewModel modelSetupViewModel, String configId, ModelContextSettings settings) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(configId, "configId");
        Intrinsics.checkNotNullParameter(settings, "settings");
        boolean modelContext = ProviderRoleOpsKt.setModelContext(modelSetupViewModel.getStore(), configId, settings);
        modelSetupViewModel.sync$app_release();
        return modelContext;
    }

    public static final boolean setDailyTokenBudget(ModelSetupViewModel modelSetupViewModel, String providerId, Long l) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        boolean dailyTokenBudget = ProviderRoleOpsKt.setDailyTokenBudget(modelSetupViewModel.getStore(), providerId, l);
        modelSetupViewModel.sync$app_release();
        return dailyTokenBudget;
    }

    public static final void setModelVision(ModelSetupViewModel modelSetupViewModel, String providerId, String model, boolean z) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        ProviderRoleOpsKt.setModelVision(modelSetupViewModel.getStore(), providerId, model, z);
        modelSetupViewModel.sync$app_release();
    }

    public static final boolean setModelServiceTier(ModelSetupViewModel modelSetupViewModel, String providerId, String model, OpenAiServiceTier openAiServiceTier) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        boolean modelServiceTier = ProviderRoleOpsKt.setModelServiceTier(modelSetupViewModel.getStore(), providerId, model, openAiServiceTier);
        modelSetupViewModel.sync$app_release();
        return modelServiceTier;
    }

    public static /* synthetic */ void useFromProvider$default(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        useFromProvider(modelSetupViewModel, modelRole, str, str2, function0);
    }

    public static final void useFromProvider(final ModelSetupViewModel modelSetupViewModel, final ModelRole role, String providerId, String model, Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        saveModelSelection(modelSetupViewModel, providerId, model, role == ModelRole.Main, onDone, role == ModelRole.Main ? new C16782(modelSetupViewModel, null) : new AnonymousClass3(modelSetupViewModel, role, null), new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ModelSetupPickOpsKt.useFromProvider$lambda$2(modelSetupViewModel, role, (Provider) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$useFromProvider$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "name"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$useFromProvider$2", f = "ModelSetupPickOps.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    static final class C16782 extends SuspendLambda implements Function3<Provider, String, Continuation<? super String>, Object> {
        final /* synthetic */ ModelSetupViewModel $this_useFromProvider;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16782(ModelSetupViewModel modelSetupViewModel, Continuation<? super C16782> continuation) {
            super(3, continuation);
            this.$this_useFromProvider = modelSetupViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Provider provider, String str, Continuation<? super String> continuation) {
            C16782 c16782 = new C16782(this.$this_useFromProvider, continuation);
            c16782.L$0 = provider;
            c16782.L$1 = str;
            return c16782.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Provider provider = (Provider) this.L$0;
                String str = (String) this.L$1;
                this.L$0 = null;
                this.label = 1;
                obj = ModelSetupFormOpsKt.verifyMain(this.$this_useFromProvider, provider, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$useFromProvider$3, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "name"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$useFromProvider$3", f = "ModelSetupPickOps.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<Provider, String, Continuation<? super String>, Object> {
        final /* synthetic */ ModelRole $role;
        final /* synthetic */ ModelSetupViewModel $this_useFromProvider;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.$this_useFromProvider = modelSetupViewModel;
            this.$role = modelRole;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Provider provider, String str, Continuation<? super String> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_useFromProvider, this.$role, continuation);
            anonymousClass3.L$0 = provider;
            anonymousClass3.L$1 = str;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Provider provider = (Provider) this.L$0;
                String str = (String) this.L$1;
                if (ModelSetupPickOpsKt.listed(this.$this_useFromProvider, provider, str)) {
                    return null;
                }
                this.L$0 = null;
                this.label = 1;
                obj = ModelSetupFormOpsKt.verifyTyped(this.$this_useFromProvider, provider, str, this.$role, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (String) obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String useFromProvider$lambda$2(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, Provider provider, String name) {
        Object next;
        Capabilities capabilitiesBaseOf;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator it = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider, modelSetupViewModel.getStore().list(), false, 4, null).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ModelOption) next).getId(), name));
        ModelOption modelOption = (ModelOption) next;
        if (modelOption == null || (capabilitiesBaseOf = modelOption.getCapabilities()) == null) {
            capabilitiesBaseOf = ModelOptions.INSTANCE.baseOf(provider);
        }
        if (modelSetupViewModel.getStore().use(modelRole, provider.getId(), name, capabilitiesBaseOf)) {
            return null;
        }
        return UiTextKt.tr(R.string.model_context_save_failed, new Object[0]);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$pick$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "name"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$pick$2", f = "ModelSetupPickOps.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    static final class C16712 extends SuspendLambda implements Function3<Provider, String, Continuation<? super String>, Object> {
        final /* synthetic */ ModelSetupViewModel $this_pick;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16712(ModelSetupViewModel modelSetupViewModel, Continuation<? super C16712> continuation) {
            super(3, continuation);
            this.$this_pick = modelSetupViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Provider provider, String str, Continuation<? super String> continuation) {
            C16712 c16712 = new C16712(this.$this_pick, continuation);
            c16712.L$0 = provider;
            c16712.L$1 = str;
            return c16712.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Provider provider = (Provider) this.L$0;
                String str = (String) this.L$1;
                this.L$0 = null;
                this.label = 1;
                obj = ModelSetupFormOpsKt.verifyMain(this.$this_pick, provider, str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public static /* synthetic */ void pick$default(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        pick(modelSetupViewModel, modelRole, str, str2, function0);
    }

    public static final void pick(ModelSetupViewModel modelSetupViewModel, ModelRole role, String providerId, String model, Function0<Unit> onPicked) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        pickRole(modelSetupViewModel, role, providerId, model, onPicked, role == ModelRole.Main ? new C16712(modelSetupViewModel, null) : null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$pickManual$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "name"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$pickManual$2", f = "ModelSetupPickOps.kt", i = {}, l = {114, 114}, m = "invokeSuspend", n = {}, s = {})
    static final class C16742 extends SuspendLambda implements Function3<Provider, String, Continuation<? super String>, Object> {
        final /* synthetic */ ModelRole $role;
        final /* synthetic */ ModelSetupViewModel $this_pickManual;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16742(ModelRole modelRole, ModelSetupViewModel modelSetupViewModel, Continuation<? super C16742> continuation) {
            super(3, continuation);
            this.$role = modelRole;
            this.$this_pickManual = modelSetupViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Provider provider, String str, Continuation<? super String> continuation) {
            C16742 c16742 = new C16742(this.$role, this.$this_pickManual, continuation);
            c16742.L$0 = provider;
            c16742.L$1 = str;
            return c16742.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Provider provider = (Provider) this.L$0;
                String str = (String) this.L$1;
                if (this.$role == ModelRole.Main) {
                    this.L$0 = null;
                    this.label = 1;
                    obj = ModelSetupFormOpsKt.verifyMain(this.$this_pickManual, provider, str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.L$0 = null;
                    this.label = 2;
                    obj = ModelSetupFormOpsKt.verifyTyped(this.$this_pickManual, provider, str, this.$role, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (String) obj;
        }
    }

    public static /* synthetic */ void pickManual$default(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        pickManual(modelSetupViewModel, modelRole, str, str2, function0);
    }

    public static final void pickManual(ModelSetupViewModel modelSetupViewModel, ModelRole role, String providerId, String model, Function0<Unit> onPicked) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        pickRole(modelSetupViewModel, role, providerId, model, onPicked, new C16742(role, modelSetupViewModel, null));
    }

    public static final void pickRole(final ModelSetupViewModel modelSetupViewModel, final ModelRole role, String providerId, String model, Function0<Unit> onPicked, Function3<? super Provider, ? super String, ? super Continuation<? super String>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        saveModelSelection(modelSetupViewModel, providerId, model, role == ModelRole.Main, onPicked, function3, new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ModelSetupPickOpsKt.pickRole$lambda$5(modelSetupViewModel, role, (Provider) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String pickRole$lambda$5(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, Provider provider, String name) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(name, "name");
        if (use(modelSetupViewModel, modelRole, provider, name, ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider, modelSetupViewModel.getStore().list(), false, 4, null))) {
            return null;
        }
        return UiTextKt.tr(R.string.model_context_save_failed, new Object[0]);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$pickFallback$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "name"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$pickFallback$2", f = "ModelSetupPickOps.kt", i = {}, l = {TarConstants.PREFIXLEN_XSTAR}, m = "invokeSuspend", n = {}, s = {})
    static final class C16722 extends SuspendLambda implements Function3<Provider, String, Continuation<? super String>, Object> {
        final /* synthetic */ ModelSetupViewModel $this_pickFallback;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16722(ModelSetupViewModel modelSetupViewModel, Continuation<? super C16722> continuation) {
            super(3, continuation);
            this.$this_pickFallback = modelSetupViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Provider provider, String str, Continuation<? super String> continuation) {
            C16722 c16722 = new C16722(this.$this_pickFallback, continuation);
            c16722.L$0 = provider;
            c16722.L$1 = str;
            return c16722.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Provider provider = (Provider) this.L$0;
                String str = (String) this.L$1;
                if (!provider.getSavedUntested() && ModelSetupPickOpsKt.listed(this.$this_pickFallback, provider, str)) {
                    return null;
                }
                this.L$0 = null;
                this.label = 1;
                obj = ModelSetupFormOpsKt.verifyTyped(this.$this_pickFallback, provider, str, ModelRole.Main, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (String) obj;
        }
    }

    public static /* synthetic */ void pickFallback$default(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, int i, String str, String str2, Function0 function0, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        pickFallback(modelSetupViewModel, modelRole, i, str, str2, function0);
    }

    public static final void pickFallback(ModelSetupViewModel modelSetupViewModel, ModelRole role, int i, String providerId, String model, Function0<Unit> onPicked) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        saveFallback(modelSetupViewModel, role, i, providerId, model, onPicked, role == ModelRole.Main ? new C16722(modelSetupViewModel, null) : null);
    }

    public static final boolean listed(ModelSetupViewModel modelSetupViewModel, Provider p, String model) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(model, "model");
        List<ListedModel> models = p.getModels();
        if (models == null) {
            models = CollectionsKt.emptyList();
        }
        List<ListedModel> list = models;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (ListedModel listedModel : list) {
            if (Intrinsics.areEqual(listedModel.getId(), model) && listedModel.getUsable()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$pickFallbackManual$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "name"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$pickFallbackManual$2", f = "ModelSetupPickOps.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class C16732 extends SuspendLambda implements Function3<Provider, String, Continuation<? super String>, Object> {
        final /* synthetic */ ModelRole $role;
        final /* synthetic */ ModelSetupViewModel $this_pickFallbackManual;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16732(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, Continuation<? super C16732> continuation) {
            super(3, continuation);
            this.$this_pickFallbackManual = modelSetupViewModel;
            this.$role = modelRole;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Provider provider, String str, Continuation<? super String> continuation) {
            C16732 c16732 = new C16732(this.$this_pickFallbackManual, this.$role, continuation);
            c16732.L$0 = provider;
            c16732.L$1 = str;
            return c16732.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Provider provider = (Provider) this.L$0;
                String str = (String) this.L$1;
                this.L$0 = null;
                this.label = 1;
                obj = ModelSetupFormOpsKt.verifyTyped(this.$this_pickFallbackManual, provider, str, this.$role, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public static /* synthetic */ void pickFallbackManual$default(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, int i, String str, String str2, Function0 function0, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        pickFallbackManual(modelSetupViewModel, modelRole, i, str, str2, function0);
    }

    public static final void pickFallbackManual(ModelSetupViewModel modelSetupViewModel, ModelRole role, int i, String providerId, String model, Function0<Unit> onPicked) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        saveFallback(modelSetupViewModel, role, i, providerId, model, onPicked, new C16732(modelSetupViewModel, role, null));
    }

    public static final void saveFallback(final ModelSetupViewModel modelSetupViewModel, final ModelRole role, final int i, String providerId, String model, Function0<Unit> onPicked, Function3<? super Provider, ? super String, ? super Continuation<? super String>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        saveModelSelection(modelSetupViewModel, providerId, model, true, onPicked, function3, new Function2() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ModelSetupPickOpsKt.saveFallback$lambda$11(modelSetupViewModel, role, i, (Provider) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String saveFallback$lambda$11(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, int i, Provider provider, String name) {
        Object next;
        Capabilities capabilitiesBaseOf;
        int i2;
        Object obj;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(name, "name");
        ProviderConfig providerConfigConfigFor = ProviderModelFactoryKt.configFor(modelSetupViewModel.getStore(), modelRole);
        if (providerConfigConfigFor != null && Intrinsics.areEqual(providerConfigConfigFor.getProviderId(), provider.getId()) && Intrinsics.areEqual(providerConfigConfigFor.getModel(), name)) {
            return UiTextKt.tr(modelRole == ModelRole.Main ? R.string.main_fallback_is_main : R.string.main_fallback_failed, new Object[0]);
        }
        Iterator it = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider, modelSetupViewModel.getStore().list(), false, 4, null).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ModelOption) next).getId(), name));
        ModelOption modelOption = (ModelOption) next;
        if (modelOption == null || (capabilitiesBaseOf = modelOption.getCapabilities()) == null) {
            capabilitiesBaseOf = ModelOptions.INSTANCE.baseOf(provider);
        }
        Capabilities capabilities = capabilitiesBaseOf;
        if (modelRole == ModelRole.Vision) {
            i2 = 509;
            obj = null;
            z = false;
            z2 = true;
        } else {
            i2 = 510;
            obj = null;
            z = true;
            z2 = false;
        }
        String strEnsureConfigId = ProviderRoleOpsKt.ensureConfigId(modelSetupViewModel.getStore(), provider.getId(), name, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : z, (255 & 2) != 0 ? capabilities.vision : z2, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null));
        if (strEnsureConfigId == null || !ProviderRoleOpsKt.setFallback(modelSetupViewModel.getStore(), modelRole, i, strEnsureConfigId)) {
            return UiTextKt.tr(R.string.main_fallback_failed, new Object[0]);
        }
        return null;
    }

    public static /* synthetic */ void saveModelSelection$default(ModelSetupViewModel modelSetupViewModel, String str, String str2, boolean z, Function0 function0, Function3 function3, Function2 function2, int i, Object obj) {
        if ((i & 16) != 0) {
            function3 = null;
        }
        saveModelSelection(modelSetupViewModel, str, str2, z, function0, function3, function2);
    }

    public static final void saveModelSelection(ModelSetupViewModel modelSetupViewModel, String providerId, String model, boolean z, Function0<Unit> onPicked, Function3<? super Provider, ? super String, ? super Continuation<? super String>, ? extends Object> function3, Function2<? super Provider, ? super String, String> save) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        Intrinsics.checkNotNullParameter(save, "save");
        String string = StringsKt.trim((CharSequence) model).toString();
        if (string.length() == 0 || Intrinsics.areEqual(modelSetupViewModel.get_state$app_release().getValue().getManualPick().get(providerId), ListState.Running.INSTANCE)) {
            return;
        }
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : MapsKt.plus(modelSetupUi.getManualPick(), TuplesKt.to(providerId, ListState.Running.INSTANCE)), (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16772(modelSetupViewModel, providerId, function3, string, onPicked, save, z, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$saveModelSelection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$saveModelSelection$2", f = "ModelSetupPickOps.kt", i = {}, l = {178, 179}, m = "invokeSuspend", n = {}, s = {})
    static final class C16772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $clearNote;
        final /* synthetic */ String $name;
        final /* synthetic */ Function0<Unit> $onPicked;
        final /* synthetic */ String $providerId;
        final /* synthetic */ Function2<Provider, String, String> $save;
        final /* synthetic */ ModelSetupViewModel $this_saveModelSelection;
        final /* synthetic */ Function3<Provider, String, Continuation<? super String>, Object> $verify;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C16772(ModelSetupViewModel modelSetupViewModel, String str, Function3<? super Provider, ? super String, ? super Continuation<? super String>, ? extends Object> function3, String str2, Function0<Unit> function0, Function2<? super Provider, ? super String, String> function2, boolean z, Continuation<? super C16772> continuation) {
            super(2, continuation);
            this.$this_saveModelSelection = modelSetupViewModel;
            this.$providerId = str;
            this.$verify = function3;
            this.$name = str2;
            this.$onPicked = function0;
            this.$save = function2;
            this.$clearNote = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16772(this.$this_saveModelSelection, this.$providerId, this.$verify, this.$name, this.$onPicked, this.$save, this.$clearNote, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0058 A[Catch: CancellationException -> 0x0026, Exception -> 0x0080, TryCatch #2 {CancellationException -> 0x0026, Exception -> 0x0080, blocks: (B:6:0x0012, B:29:0x007d, B:10:0x0020, B:23:0x0052, B:26:0x0058, B:15:0x002c, B:17:0x003a, B:18:0x0043, B:20:0x0047), top: B:53:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:28:0x007c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x009d  */
        /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:39:0x00bb A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:41:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:45:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:49:0x010d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strTr;
            MutableStateFlow<ModelSetupUi> mutableStateFlow;
            ModelSetupViewModel modelSetupViewModel;
            String str;
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Map mapPlus;
            Map map;
            String probeNote;
            String pickToProbe;
            Object objInvoke;
            Object objWithContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Provider provider = this.$this_saveModelSelection.getStore().provider(this.$providerId);
                    if (provider == null) {
                        strTr = UiTextKt.tr(R.string.model_context_save_failed, new Object[0]);
                    } else {
                        Function3<Provider, String, Continuation<? super String>, Object> function3 = this.$verify;
                        if (function3 != null) {
                            String str2 = this.$name;
                            this.label = 1;
                            objInvoke = function3.invoke(provider, str2, this);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            strTr = null;
                        }
                    }
                    if (strTr == null) {
                        this.label = 2;
                        objWithContext = BuildersKt.withContext(this.$this_saveModelSelection.getIo(), new ModelSetupPickOpsKt$saveModelSelection$2$problem$1(this.$this_saveModelSelection, this.$providerId, this.$save, this.$name, null), this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        strTr = (String) objWithContext;
                    }
                    mutableStateFlow = this.$this_saveModelSelection.get_state$app_release();
                    modelSetupViewModel = this.$this_saveModelSelection;
                    str = this.$providerId;
                    boolean z = this.$clearNote;
                    do {
                        value = mutableStateFlow.getValue();
                        modelSetupUi = value;
                        if (strTr == null) {
                            mapPlus = MapsKt.minus(modelSetupUi.getManualPick(), str);
                        } else {
                            mapPlus = MapsKt.plus(modelSetupUi.getManualPick(), TuplesKt.to(str, new ListState.Failed(strTr)));
                        }
                        map = mapPlus;
                        if (strTr == null) {
                            probeNote = modelSetupUi.getProbeNote();
                        } else {
                            probeNote = modelSetupUi.getProbeNote();
                        }
                        if (strTr == null) {
                            pickToProbe = modelSetupUi.getPickToProbe();
                        } else {
                            pickToProbe = modelSetupUi.getPickToProbe();
                        }
                    } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : probeNote, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : pickToProbe, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : map, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
                    if (strTr == null) {
                        this.$onPicked.invoke();
                    }
                    return Unit.INSTANCE;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                }
                strTr = (String) objWithContext;
                mutableStateFlow = this.$this_saveModelSelection.get_state$app_release();
                modelSetupViewModel = this.$this_saveModelSelection;
                str = this.$providerId;
                boolean z2 = this.$clearNote;
                do {
                    value = mutableStateFlow.getValue();
                    modelSetupUi = value;
                    if (strTr == null) {
                        mapPlus = MapsKt.minus(modelSetupUi.getManualPick(), str);
                    } else {
                        mapPlus = MapsKt.plus(modelSetupUi.getManualPick(), TuplesKt.to(str, new ListState.Failed(strTr)));
                    }
                    map = mapPlus;
                    if (strTr == null || !z2) {
                        probeNote = modelSetupUi.getProbeNote();
                    } else {
                        probeNote = null;
                    }
                    if (strTr == null || !z2) {
                        pickToProbe = modelSetupUi.getPickToProbe();
                    } else {
                        pickToProbe = null;
                    }
                } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : probeNote, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : pickToProbe, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : map, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
                if (strTr == null) {
                    this.$onPicked.invoke();
                }
                return Unit.INSTANCE;
                strTr = (String) objInvoke;
                if (strTr == null) {
                    this.label = 2;
                    objWithContext = BuildersKt.withContext(this.$this_saveModelSelection.getIo(), new ModelSetupPickOpsKt$saveModelSelection$2$problem$1(this.$this_saveModelSelection, this.$providerId, this.$save, this.$name, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    strTr = (String) objWithContext;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                strTr = UiTextKt.tr(R.string.model_context_save_failed, new Object[0]);
            }
            mutableStateFlow = this.$this_saveModelSelection.get_state$app_release();
            modelSetupViewModel = this.$this_saveModelSelection;
            str = this.$providerId;
            boolean z3 = this.$clearNote;
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
                if (strTr == null) {
                    mapPlus = MapsKt.minus(modelSetupUi.getManualPick(), str);
                } else {
                    mapPlus = MapsKt.plus(modelSetupUi.getManualPick(), TuplesKt.to(str, new ListState.Failed(strTr)));
                }
                map = mapPlus;
                if (strTr == null) {
                    probeNote = modelSetupUi.getProbeNote();
                } else {
                    probeNote = modelSetupUi.getProbeNote();
                }
                if (strTr == null) {
                    pickToProbe = modelSetupUi.getPickToProbe();
                } else {
                    pickToProbe = modelSetupUi.getPickToProbe();
                }
            } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : probeNote, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : pickToProbe, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : map, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
            if (strTr == null) {
                this.$onPicked.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$clearFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$clearFallback$1", f = "ModelSetupPickOps.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    static final class C16691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ModelRole $role;
        final /* synthetic */ int $slot;
        final /* synthetic */ ModelSetupViewModel $this_clearFallback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16691(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, int i, Continuation<? super C16691> continuation) {
            super(2, continuation);
            this.$this_clearFallback = modelSetupViewModel;
            this.$role = modelRole;
            this.$slot = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16691(this.$this_clearFallback, this.$role, this.$slot, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$clearFallback$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupPickOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$clearFallback$1$1", f = "ModelSetupPickOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ ModelRole $role;
            final /* synthetic */ int $slot;
            final /* synthetic */ ModelSetupViewModel $this_clearFallback;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02571(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, int i, Continuation<? super C02571> continuation) {
                super(2, continuation);
                this.$this_clearFallback = modelSetupViewModel;
                this.$role = modelRole;
                this.$slot = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02571(this.$this_clearFallback, this.$role, this.$slot, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((C02571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(ProviderRoleOpsKt.setFallback(this.$this_clearFallback.getStore(), this.$role, this.$slot, null));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(this.$this_clearFallback.getIo(), new C02571(this.$this_clearFallback, this.$role, this.$slot, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$this_clearFallback.sync$app_release();
            return Unit.INSTANCE;
        }
    }

    public static final void clearFallback(ModelSetupViewModel modelSetupViewModel, ModelRole role, int i) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16691(modelSetupViewModel, role, i, null), 3, null);
    }

    public static final void clearFallback(ModelSetupViewModel modelSetupViewModel, int i) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        clearFallback(modelSetupViewModel, ModelRole.Main, i);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$choose$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$choose$1", f = "ModelSetupPickOps.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RoleChoice $choice;
        final /* synthetic */ ModelRole $role;
        final /* synthetic */ ModelSetupViewModel $this_choose;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, RoleChoice roleChoice, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_choose = modelSetupViewModel;
            this.$role = modelRole;
            this.$choice = roleChoice;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_choose, this.$role, this.$choice, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$choose$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupPickOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$choose$1$1", f = "ModelSetupPickOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ RoleChoice $choice;
            final /* synthetic */ ModelRole $role;
            final /* synthetic */ ModelSetupViewModel $this_choose;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02551(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, RoleChoice roleChoice, Continuation<? super C02551> continuation) {
                super(2, continuation);
                this.$this_choose = modelSetupViewModel;
                this.$role = modelRole;
                this.$choice = roleChoice;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02551(this.$this_choose, this.$role, this.$choice, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((C02551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(ProviderRoleOpsKt.choose(this.$this_choose.getStore(), this.$role, this.$choice));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(this.$this_choose.getIo(), new C02551(this.$this_choose, this.$role, this.$choice, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$this_choose.sync$app_release();
            return Unit.INSTANCE;
        }
    }

    public static final void choose(ModelSetupViewModel modelSetupViewModel, ModelRole role, RoleChoice choice) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(choice, "choice");
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new AnonymousClass1(modelSetupViewModel, role, choice, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$chooseGroup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$chooseGroup$1", f = "ModelSetupPickOps.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
    static final class C16681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $groupId;
        final /* synthetic */ ModelRole $role;
        final /* synthetic */ ModelSetupViewModel $this_chooseGroup;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16681(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, String str, Continuation<? super C16681> continuation) {
            super(2, continuation);
            this.$this_chooseGroup = modelSetupViewModel;
            this.$role = modelRole;
            this.$groupId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16681(this.$this_chooseGroup, this.$role, this.$groupId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$chooseGroup$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ModelSetupPickOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$chooseGroup$1$1", f = "ModelSetupPickOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $groupId;
            final /* synthetic */ ModelRole $role;
            final /* synthetic */ ModelSetupViewModel $this_chooseGroup;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02561(ModelSetupViewModel modelSetupViewModel, ModelRole modelRole, String str, Continuation<? super C02561> continuation) {
                super(2, continuation);
                this.$this_chooseGroup = modelSetupViewModel;
                this.$role = modelRole;
                this.$groupId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02561(this.$this_chooseGroup, this.$role, this.$groupId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((C02561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(ProviderRoleOpsKt.choose(this.$this_chooseGroup.getStore(), this.$role, new RoleChoice.Group(this.$groupId)));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(this.$this_chooseGroup.getIo(), new C02561(this.$this_chooseGroup, this.$role, this.$groupId, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$this_chooseGroup.sync$app_release();
            return Unit.INSTANCE;
        }
    }

    public static final void chooseGroup(ModelSetupViewModel modelSetupViewModel, ModelRole role, String groupId) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16681(modelSetupViewModel, role, groupId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$saveGroup$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$saveGroup$2", f = "ModelSetupPickOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ ModelGroup $group;
        final /* synthetic */ ModelSetupViewModel $this_saveGroup;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16762(ModelSetupViewModel modelSetupViewModel, ModelGroup modelGroup, Continuation<? super C16762> continuation) {
            super(2, continuation);
            this.$this_saveGroup = modelSetupViewModel;
            this.$group = modelGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16762(this.$this_saveGroup, this.$group, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C16762) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(ProviderRoleOpsKt.saveGroup(this.$this_saveGroup.getStore(), this.$group));
        }
    }

    public static final Object saveGroup(ModelSetupViewModel modelSetupViewModel, ModelGroup modelGroup, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(modelSetupViewModel.getIo(), new C16762(modelSetupViewModel, modelGroup, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$deleteGroup$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$deleteGroup$2", f = "ModelSetupPickOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $groupId;
        final /* synthetic */ ModelSetupViewModel $this_deleteGroup;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_deleteGroup = modelSetupViewModel;
            this.$groupId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_deleteGroup, this.$groupId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProviderRoleOpsKt.deleteGroup(this.$this_deleteGroup.getStore(), this.$groupId);
            return Unit.INSTANCE;
        }
    }

    public static final Object deleteGroup(ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(modelSetupViewModel.getIo(), new AnonymousClass2(modelSetupViewModel, str, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$ensureConfig$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$ensureConfig$2", f = "ModelSetupPickOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16702 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $model;
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_ensureConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16702(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super C16702> continuation) {
            super(2, continuation);
            this.$this_ensureConfig = modelSetupViewModel;
            this.$providerId = str;
            this.$model = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16702(this.$this_ensureConfig, this.$providerId, this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C16702) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Capabilities capabilitiesBaseOf;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Provider provider = this.$this_ensureConfig.getStore().provider(this.$providerId);
            Object obj2 = null;
            if (provider == null) {
                return null;
            }
            List listOfProvider$default = ModelOptions.ofProvider$default(ModelOptions.INSTANCE, provider, this.$this_ensureConfig.getStore().list(), false, 4, null);
            String str = this.$model;
            for (Object obj3 : listOfProvider$default) {
                if (Intrinsics.areEqual(((ModelOption) obj3).getId(), str)) {
                    obj2 = obj3;
                    break;
                }
            }
            ModelOption modelOption = (ModelOption) obj2;
            if (modelOption == null || (capabilitiesBaseOf = modelOption.getCapabilities()) == null) {
                capabilitiesBaseOf = ModelOptions.INSTANCE.baseOf(provider);
            }
            return ProviderRoleOpsKt.ensureConfig(this.$this_ensureConfig.getStore(), this.$providerId, this.$model, capabilitiesBaseOf);
        }
    }

    public static final Object ensureConfig(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super String> continuation) {
        return BuildersKt.withContext(modelSetupViewModel.getIo(), new C16702(modelSetupViewModel, str, str2, null), continuation);
    }

    public static final void pickSpeech(ModelSetupViewModel modelSetupViewModel, SpeechChoice choice) {
        SpeechSettings speech;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(choice, "choice");
        if (choice instanceof SpeechChoice.Provider) {
            return;
        }
        SttSelectionController stt = modelSetupViewModel.getStt();
        if (stt != null && stt.getMigrated()) {
            if (!Intrinsics.areEqual(choice, SpeechChoice.Auto.INSTANCE) && !Intrinsics.areEqual(choice, SpeechChoice.System.INSTANCE) && !Intrinsics.areEqual(choice, SpeechChoice.Off.INSTANCE)) {
                return;
            }
            if (!Intrinsics.areEqual(choice, SpeechChoice.Off.INSTANCE) && (speech = modelSetupViewModel.getSpeech()) != null) {
                speech.retrySystem();
            }
            modelSetupViewModel.getStt().select(choice);
        } else {
            SpeechSettings speech2 = modelSetupViewModel.getSpeech();
            if (speech2 != null) {
                speech2.set(choice);
            }
        }
        modelSetupViewModel.get_speechProbe$app_release().setValue(MapsKt.emptyMap());
        modelSetupViewModel.sync$app_release();
    }

    public static /* synthetic */ void pickSttModel$default(ModelSetupViewModel modelSetupViewModel, VoiceModelRef voiceModelRef, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        pickSttModel(modelSetupViewModel, voiceModelRef, function0);
    }

    public static final void pickSttModel(ModelSetupViewModel modelSetupViewModel, VoiceModelRef ref, Function0<Unit> onPicked) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        SttSelectionController stt = modelSetupViewModel.getStt();
        if (stt != null) {
            if (!stt.getMigrated()) {
                stt = null;
            }
            if (stt == null) {
                return;
            }
            stt.select(ref);
            modelSetupViewModel.get_speechProbe$app_release().setValue(MapsKt.emptyMap());
            modelSetupViewModel.sync$app_release();
            onPicked.invoke();
        }
    }

    public static /* synthetic */ void pickSpeechModel$default(ModelSetupViewModel modelSetupViewModel, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        pickSpeechModel(modelSetupViewModel, str, str2, function0);
    }

    public static final void pickSpeechModel(ModelSetupViewModel modelSetupViewModel, String providerId, String model, Function0<Unit> onPicked) {
        Provider provider;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        String string = StringsKt.trim((CharSequence) model).toString();
        if (string.length() != 0 && modelSetupViewModel.get_state$app_release().getValue().getSpeechTesting() == null) {
            SttSelectionController stt = modelSetupViewModel.getStt();
            if (stt == null || !stt.getMigrated()) {
                stt = null;
            }
            if (stt != null) {
                VoiceCatalogSnapshot value = stt.getCatalog$app_release().getState().getValue();
                List<VoiceModel> models = value.getModels();
                ArrayList arrayList = new ArrayList();
                for (Object obj : models) {
                    VoiceModel voiceModel = (VoiceModel) obj;
                    if (Intrinsics.areEqual(voiceModel.getId(), string) && voiceModel.getStt() != null) {
                        List<VoiceService> services = value.getServices();
                        if (!(services instanceof Collection) || !services.isEmpty()) {
                            for (VoiceService voiceService : services) {
                                if (Intrinsics.areEqual(voiceService.getId(), voiceModel.getServiceId())) {
                                    if (!Intrinsics.areEqual(voiceService.getId(), "provider:" + providerId)) {
                                        VoiceAccount account = voiceService.getAccount();
                                        VoiceAccount.ExistingProvider existingProvider = account instanceof VoiceAccount.ExistingProvider ? (VoiceAccount.ExistingProvider) account : null;
                                        if (Intrinsics.areEqual(existingProvider != null ? existingProvider.getProviderId() : null, providerId)) {
                                        }
                                    }
                                    arrayList.add(obj);
                                    break;
                                }
                            }
                        }
                    }
                }
                ArrayList<VoiceModel> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (VoiceModel voiceModel2 : arrayList2) {
                    arrayList3.add(new VoiceModelRef(voiceModel2.getServiceId(), voiceModel2.getId(), VoiceCapability.STT));
                }
                ArrayList arrayList4 = arrayList3;
                if (arrayList4.size() == 1) {
                    pickSttModel(modelSetupViewModel, (VoiceModelRef) CollectionsKt.single((List) arrayList4), onPicked);
                    return;
                }
                return;
            }
            SpeechSettings speech = modelSetupViewModel.getSpeech();
            if (speech == null || (provider = modelSetupViewModel.getStore().provider(providerId)) == null) {
                return;
            }
            speech.set(new SpeechChoice.Provider(provider.getId(), string, provider.getKind() == ProviderConfig.Kind.Gemini ? TranscribeMethod.GeminiInline : TranscribeMethod.AudioTranscriptions));
            modelSetupViewModel.sync$app_release();
            onPicked.invoke();
        }
    }

    public static final String proxyReason(ModelSetupViewModel modelSetupViewModel, ModelError.Proxy e) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(e, "e");
        return UiTextKt.tr(e.getFailure() == ProxyFailure.AuthFailed ? R.string.net_proxy_auth_failed : R.string.net_proxy_unreachable, new Object[0]);
    }

    public static final void clearSpeechProbe(ModelSetupViewModel modelSetupViewModel) {
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        modelSetupViewModel.get_speechProbe$app_release().setValue(MapsKt.emptyMap());
    }

    public static final void clearManualPick(ModelSetupViewModel modelSetupViewModel) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
            Map<String, ListState> manualPick = modelSetupUi.getManualPick();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ListState> entry : manualPick.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue(), ListState.Running.INSTANCE)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : linkedHashMap, (33423356 & 1048576) != 0 ? modelSetupUi.retest : null, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
    }

    public static final void retestModel(ModelSetupViewModel modelSetupViewModel, String providerId, String model) {
        ModelSetupUi value;
        ModelSetupUi modelSetupUi;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Provider provider = modelSetupViewModel.getStore().provider(providerId);
        if (provider == null) {
            return;
        }
        Pair pair = TuplesKt.to(providerId, model);
        if (!modelSetupViewModel.get_state$app_release().getValue().usedChatModels(provider).contains(model) || Intrinsics.areEqual(modelSetupViewModel.get_state$app_release().getValue().getRetest().get(pair), ListState.Running.INSTANCE)) {
            return;
        }
        MutableStateFlow<ModelSetupUi> mutableStateFlow = modelSetupViewModel.get_state$app_release();
        do {
            value = mutableStateFlow.getValue();
            modelSetupUi = value;
        } while (!mutableStateFlow.compareAndSet(value, modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : MapsKt.plus(modelSetupUi.getRetest(), TuplesKt.to(pair, ListState.Running.INSTANCE)), (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null)));
        BuildersKt__Builders_commonKt.launch$default(modelSetupViewModel.getScope(), null, null, new C16752(modelSetupViewModel, provider, model, providerId, pair, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$retestModel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelSetupPickOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$retestModel$2", f = "ModelSetupPickOps.kt", i = {1}, l = {318, 325}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
    static final class C16752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<String, String> $key;
        final /* synthetic */ String $model;
        final /* synthetic */ Provider $provider;
        final /* synthetic */ String $providerId;
        final /* synthetic */ ModelSetupViewModel $this_retestModel;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16752(ModelSetupViewModel modelSetupViewModel, Provider provider, String str, String str2, Pair<String, String> pair, Continuation<? super C16752> continuation) {
            super(2, continuation);
            this.$this_retestModel = modelSetupViewModel;
            this.$provider = provider;
            this.$model = str;
            this.$providerId = str2;
            this.$key = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C16752(this.$this_retestModel, this.$provider, this.$model, this.$providerId, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C16752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:32:0x00af  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objProbeSaved;
            String strTr;
            String str;
            MutableStateFlow<ModelSetupUi> mutableStateFlow;
            ModelSetupViewModel modelSetupViewModel;
            Pair<String, String> pair;
            ModelSetupUi value;
            ModelSetupUi modelSetupUi;
            Map<Pair<String, String>, ListState> retest;
            Map mapPlus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                objProbeSaved = ModelSetupFormOpsKt.probeSaved(this.$this_retestModel, this.$provider, this.$model, this);
                if (objProbeSaved == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objProbeSaved = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                strTr = str;
                mutableStateFlow = this.$this_retestModel.get_state$app_release();
                modelSetupViewModel = this.$this_retestModel;
                pair = this.$key;
                do {
                    value = mutableStateFlow.getValue();
                    modelSetupUi = value;
                    retest = modelSetupUi.getRetest();
                    if (strTr == null) {
                        mapPlus = MapsKt.minus(retest, pair);
                    } else {
                        mapPlus = MapsKt.plus(retest, TuplesKt.to(pair, new ListState.Failed(strTr)));
                    }
                } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : mapPlus, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
                return Unit.INSTANCE;
            }
            ModelSetupViewModel.ProbeOutcome probeOutcome = (ModelSetupViewModel.ProbeOutcome) objProbeSaved;
            if (probeOutcome instanceof ModelSetupViewModel.ProbeOutcome.Failed) {
                strTr = ((ModelSetupViewModel.ProbeOutcome.Failed) probeOutcome).getMessage();
            } else {
                strTr = ((probeOutcome instanceof ModelSetupViewModel.ProbeOutcome.NoToolCall) && ProviderRoleOpsKt.isMainModel(this.$this_retestModel.getStore(), this.$providerId, this.$model)) ? UiTextKt.tr(R.string.model_probe_no_tools_pick, this.$model) : null;
            }
            if (strTr == null) {
                this.L$0 = strTr;
                this.label = 2;
                if (BuildersKt.withContext(this.$this_retestModel.getIo(), new AnonymousClass1(this.$this_retestModel, this.$providerId, this.$model, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = strTr;
                strTr = str;
            }
            mutableStateFlow = this.$this_retestModel.get_state$app_release();
            modelSetupViewModel = this.$this_retestModel;
            pair = this.$key;
            do {
                value = mutableStateFlow.getValue();
                modelSetupUi = value;
                retest = modelSetupUi.getRetest();
                if (strTr == null) {
                    mapPlus = MapsKt.minus(retest, pair);
                } else {
                    mapPlus = MapsKt.plus(retest, TuplesKt.to(pair, new ListState.Failed(strTr)));
                }
            } while (!mutableStateFlow.compareAndSet(value, modelSetupViewModel.snapshot$app_release(modelSetupUi.copy((33423356 & 1) != 0 ? modelSetupUi.form : null, (33423356 & 2) != 0 ? modelSetupUi.formOpen : false, (33423356 & 4) != 0 ? modelSetupUi.providers : null, (33423356 & 8) != 0 ? modelSetupUi.configs : null, (33423356 & 16) != 0 ? modelSetupUi.roles : null, (33423356 & 32) != 0 ? modelSetupUi.groups : null, (33423356 & 64) != 0 ? modelSetupUi.keyed : null, (33423356 & 128) != 0 ? modelSetupUi.providerKeyMap : null, (33423356 & 256) != 0 ? modelSetupUi.listing : null, (33423356 & 512) != 0 ? modelSetupUi.chatGptAccount : null, (33423356 & 1024) != 0 ? modelSetupUi.chatGptSignIn : null, (33423356 & 2048) != 0 ? modelSetupUi.chatGptWelcome : false, (33423356 & 4096) != 0 ? modelSetupUi.chatGptRevokeUnconfirmed : false, (33423356 & 8192) != 0 ? modelSetupUi.xaiAccount : null, (33423356 & 16384) != 0 ? modelSetupUi.openRouterAccount : null, (33423356 & 32768) != 0 ? modelSetupUi.accountSignIn : null, (33423356 & 65536) != 0 ? modelSetupUi.signedInProvider : null, (33423356 & 131072) != 0 ? modelSetupUi.probeNote : null, (33423356 & 262144) != 0 ? modelSetupUi.pickToProbe : null, (33423356 & 524288) != 0 ? modelSetupUi.manualPick : null, (33423356 & 1048576) != 0 ? modelSetupUi.retest : mapPlus, (33423356 & 2097152) != 0 ? modelSetupUi.speech : null, (33423356 & 4194304) != 0 ? modelSetupUi.systemSpeech : null, (33423356 & 8388608) != 0 ? modelSetupUi.sttCatalog : null, (33423356 & 16777216) != 0 ? modelSetupUi.speechTesting : null))));
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$retestModel$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ModelSetupPickOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$retestModel$2$1", f = "ModelSetupPickOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $model;
            final /* synthetic */ String $providerId;
            final /* synthetic */ ModelSetupViewModel $this_retestModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ModelSetupViewModel modelSetupViewModel, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_retestModel = modelSetupViewModel;
                this.$providerId = str;
                this.$model = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_retestModel, this.$providerId, this.$model, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProviderConnectionsKt.markVerified(this.$this_retestModel.getStore(), this.$providerId, this.$model);
                return Unit.INSTANCE;
            }
        }
    }

    public static final boolean use(ModelSetupViewModel modelSetupViewModel, ModelRole role, Provider p, String model, List<ModelOption> options) {
        Object next;
        Capabilities capabilitiesBaseOf;
        Intrinsics.checkNotNullParameter(modelSetupViewModel, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(options, "options");
        Iterator<T> it = options.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ModelOption) next).getId(), model));
        ModelOption modelOption = (ModelOption) next;
        if (modelOption == null || (capabilitiesBaseOf = modelOption.getCapabilities()) == null) {
            capabilitiesBaseOf = ModelOptions.INSTANCE.baseOf(p);
        }
        return modelSetupViewModel.getStore().use(role, p.getId(), model, capabilitiesBaseOf);
    }
}
