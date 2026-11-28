package com.wangzan101.mika.settings;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.ApiKeyText;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.GeminiImageModel;
import com.wangzan101.mika.core.model.GeminiTtsModel;
import com.wangzan101.mika.core.model.ImageCapabilities;
import com.wangzan101.mika.core.model.ImageModel;
import com.wangzan101.mika.core.model.KeyPoolManager;
import com.wangzan101.mika.core.model.ListFailure;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelEndpoint;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelListResult;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.model.OpenAiImagesModel;
import com.wangzan101.mika.core.model.OpenAiServiceTier;
import com.wangzan101.mika.core.model.OpenAiSpeechModel;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.chatgpt.ChatGptTokens;
import com.wangzan101.mika.core.model.oauth.AccountTokens;
import com.wangzan101.mika.core.model.usage.DeepSeekPriceTable;
import com.wangzan101.mika.core.model.usage.MeteredModelKt;
import com.wangzan101.mika.core.model.usage.ProactiveBudget;
import com.wangzan101.mika.core.model.usage.UsagePurpose;
import com.wangzan101.mika.core.model.usage.UsageSource;
import com.wangzan101.mika.core.proactive.ProactiveCall;
import com.wangzan101.mika.core.proactive.TargetedModel;
import com.wangzan101.mika.core.proactive.TriageTarget;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.search.GoogleGroundingSearch;
import com.wangzan101.mika.core.search.WebSearch;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ProviderServices.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\f\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u0002\u001a%\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e\u001a\u001a\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010*\u00020\u0002H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0012H\u0000\u001aA\u0010\u0015\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001ay\u0010\u001f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001a\b\u0002\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0014\u0010'\u001a\u00020\u001c*\u00020\u00022\u0006\u0010(\u001a\u00020\u001bH\u0000\u001a\u001c\u0010)\u001a\u00020\u001c*\u00020\u00022\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\"H\u0000\u001a\f\u0010+\u001a\u0004\u0018\u00010$*\u00020\u0002\u001a\u000e\u0010,\u001a\u0004\u0018\u00010-*\u00020\u0002H\u0000\u001a\n\u0010.\u001a\u00020/*\u00020\u0002\u001a\u001d\u00100\u001a\u0004\u0018\u000101*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b2\u00103\u001a\u001c\u00104\u001a\u0004\u0018\u000105*\u00020\u00022\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209\u001a\u001c\u0010:\u001a\u0004\u0018\u00010;*\u00020\u00022\u0006\u00106\u001a\u00020<2\u0006\u00108\u001a\u00020=\u001aZ\u0010>\u001a\u00020?*\u00020\u00022\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020$2\b\u0010C\u001a\u0004\u0018\u00010$2\b\u0010D\u001a\u0004\u0018\u00010$2\u0006\u0010E\u001a\u00020$2\b\u0010F\u001a\u0004\u0018\u00010G2\u0006\u0010H\u001a\u00020I2\b\b\u0002\u0010J\u001a\u00020$H\u0086@¢\u0006\u0002\u0010K\u001a\u0016\u0010L\u001a\u0004\u0018\u00010M*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0012H\u0000\u001a8\u0010N\u001a\u00020O*\u00020\u00022\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020$2\b\u0010C\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0002\u0010P\u001a\u001a\u0010N\u001a\u00020O*\u00020\u00022\u0006\u0010Q\u001a\u00020RH\u0086@¢\u0006\u0002\u0010S¨\u0006T"}, d2 = {"proactiveModel", "Lcom/wangzan101/mika/core/model/ChatModel;", "Lcom/wangzan101/mika/settings/ProviderStore;", "session", "Lcom/wangzan101/mika/core/model/ModelSession;", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/proactive/ProactiveCall;", "proactiveModel-uxwQnJQ", "(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;Lcom/wangzan101/mika/core/proactive/ProactiveCall;)Lcom/wangzan101/mika/core/model/ChatModel;", "proactiveTarget", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", "proactiveTargeted", "Lcom/wangzan101/mika/core/proactive/TargetedModel;", "proactiveTargeted-p1OjvMs", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/proactive/ProactiveCall;Ljava/lang/String;)Lcom/wangzan101/mika/core/proactive/TargetedModel;", "proactiveConfig", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/ModelRole;", "Lcom/wangzan101/mika/settings/ProviderConfig;", "targetOf", "cfg", "meteredFor", InterfacesKt.DESCRIBED_ROLE, "purpose", "Lcom/wangzan101/mika/core/model/usage/UsagePurpose;", "beforeCall", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/model/usage/UsageSource;", "", "meteredFor-NEczqlc", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/model/ModelRole;Ljava/lang/String;Lcom/wangzan101/mika/core/model/usage/UsagePurpose;Lkotlin/jvm/functions/Function1;)Lcom/wangzan101/mika/core/model/ChatModel;", "meteredWith", "beforeRetry", "Lkotlin/Function2;", "", "effortOverride", "", "meteredWith-J1UB90A", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/settings/ProviderConfig;Lcom/wangzan101/mika/core/model/ModelRole;Ljava/lang/String;Lcom/wangzan101/mika/core/model/usage/UsagePurpose;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/proactive/ProactiveCall;Lkotlin/jvm/functions/Function2;Ljava/lang/String;)Lcom/wangzan101/mika/core/model/ChatModel;", "checkProactiveBudget", TaskService.EXTRA_SOURCE, "checkProactiveRetry", "started", "geminiDeveloperApiKey", "resolveGrounding", "Lcom/wangzan101/mika/settings/ProviderStore$GroundingTarget;", "groundingStatus", "Lcom/wangzan101/mika/settings/GroundingStatus;", "googleGroundingSearch", "Lcom/wangzan101/mika/core/search/WebSearch;", "googleGroundingSearch-gxaFmzQ", "(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;)Lcom/wangzan101/mika/core/search/WebSearch;", "ttsModel", "Lcom/wangzan101/mika/core/model/TtsModel;", "choice", "Lcom/wangzan101/mika/settings/VoiceChoice;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "imageModel", "Lcom/wangzan101/mika/core/model/ImageModel;", "Lcom/wangzan101/mika/settings/ImageChoice;", "Lcom/wangzan101/mika/core/model/ImageCapabilities;", ProviderStore.PROBE_ID, "Lcom/wangzan101/mika/settings/ProbeResult;", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "baseUrl", VoiceVendors.F_API_KEY, "sessionHeader", ProviderStore.USE_MODEL, "endpoint", "Lcom/wangzan101/mika/core/model/ModelEndpoint;", "caps", "Lcom/wangzan101/mika/core/model/Capabilities;", "providerId", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/ModelEndpoint;Lcom/wangzan101/mika/core/model/Capabilities;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listedOf", "Lcom/wangzan101/mika/core/model/ListedModel;", "listModels", "Lcom/wangzan101/mika/core/model/ModelListResult;", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/settings/ProviderConfig$Kind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/settings/Provider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderServicesKt {

    /* JADX INFO: compiled from: ProviderServices.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ProviderConfig.Kind.values().length];
            try {
                iArr[ProviderConfig.Kind.Gemini.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TtsProtocol.values().length];
            try {
                iArr2[TtsProtocol.OpenAiSpeech.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[TtsProtocol.GeminiTts.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TtsProtocol.AndroidSystem.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ImageProtocol.values().length];
            try {
                iArr3[ImageProtocol.OpenAiImages.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[ImageProtocol.GeminiImage.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ProviderServicesKt$listModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderServices.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ProviderServicesKt", f = "ProviderServices.kt", i = {1, 1, 2, 2}, l = {TarConstants.VERSION_OFFSET, 266, 266, 275}, m = "listModels", n = {"$this$listModels", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "$this$listModels", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderServicesKt.listModels(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ProviderServicesKt$probe$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderServices.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ProviderServicesKt", f = "ProviderServices.kt", i = {}, l = {238}, m = ProviderStore.PROBE_ID, n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderServicesKt.probe(null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: proactiveModel-uxwQnJQ$default, reason: not valid java name */
    public static /* synthetic */ ChatModel m8391proactiveModeluxwQnJQ$default(ProviderStore providerStore, String str, ProactiveCall proactiveCall, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        if ((i & 2) != 0) {
            proactiveCall = ProactiveCall.Triage;
        }
        return m8390proactiveModeluxwQnJQ(providerStore, str, proactiveCall);
    }

    /* JADX INFO: renamed from: proactiveModel-uxwQnJQ, reason: not valid java name */
    public static final ChatModel m8390proactiveModeluxwQnJQ(ProviderStore proactiveModel, String session, ProactiveCall call) {
        Intrinsics.checkNotNullParameter(proactiveModel, "$this$proactiveModel");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(call, "call");
        TargetedModel targetedModelM8392proactiveTargetedp1OjvMs = m8392proactiveTargetedp1OjvMs(proactiveModel, call, session);
        if (targetedModelM8392proactiveTargetedp1OjvMs != null) {
            return targetedModelM8392proactiveTargetedp1OjvMs.getModel();
        }
        return null;
    }

    public static final TriageTarget proactiveTarget(ProviderStore providerStore) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Pair<ModelRole, ProviderConfig> pairProactiveConfig = proactiveConfig(providerStore);
        if (pairProactiveConfig != null) {
            return targetOf(providerStore, pairProactiveConfig.component2());
        }
        return null;
    }

    /* JADX INFO: renamed from: proactiveTargeted-p1OjvMs$default, reason: not valid java name */
    public static /* synthetic */ TargetedModel m8393proactiveTargetedp1OjvMs$default(ProviderStore providerStore, ProactiveCall proactiveCall, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8392proactiveTargetedp1OjvMs(providerStore, proactiveCall, str);
    }

    /* JADX INFO: renamed from: proactiveTargeted-p1OjvMs, reason: not valid java name */
    public static final TargetedModel m8392proactiveTargetedp1OjvMs(ProviderStore proactiveTargeted, ProactiveCall call, String session) {
        Intrinsics.checkNotNullParameter(proactiveTargeted, "$this$proactiveTargeted");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(session, "session");
        Pair<ModelRole, ProviderConfig> pairProactiveConfig = proactiveConfig(proactiveTargeted);
        if (pairProactiveConfig == null) {
            return null;
        }
        ModelRole modelRoleComponent1 = pairProactiveConfig.component1();
        ProviderConfig providerConfigComponent2 = pairProactiveConfig.component2();
        return new TargetedModel(targetOf(proactiveTargeted, providerConfigComponent2), m8389meteredWithJ1UB90A$default(proactiveTargeted, providerConfigComponent2, modelRoleComponent1, session, UsagePurpose.Proactive, new ProviderServicesKt$proactiveTargeted$1$1(proactiveTargeted), call, new ProviderServicesKt$proactiveTargeted$1$2(proactiveTargeted), null, 128, null));
    }

    public static final Pair<ModelRole, ProviderConfig> proactiveConfig(ProviderStore providerStore) {
        Pair<ModelRole, ProviderConfig> pair;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        ProviderConfig providerConfigConfigFor = ProviderModelFactoryKt.configFor(providerStore, ModelRole.Light);
        if (providerConfigConfigFor != null && (pair = TuplesKt.to(ModelRole.Light, providerConfigConfigFor)) != null) {
            return pair;
        }
        ProviderConfig providerConfigConfigFor2 = ProviderModelFactoryKt.configFor(providerStore, ModelRole.Main);
        if (providerConfigConfigFor2 != null) {
            return TuplesKt.to(ModelRole.Main, providerConfigConfigFor2);
        }
        return null;
    }

    public static final TriageTarget targetOf(ProviderStore providerStore, ProviderConfig cfg) {
        String name;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        String providerId = cfg.getProviderId();
        Provider provider = providerStore.provider(cfg.getProviderId());
        if (provider == null || (name = provider.getName()) == null) {
            name = cfg.getName();
        }
        return new TriageTarget(providerId, name, cfg.getModel());
    }

    /* JADX INFO: renamed from: meteredFor-NEczqlc, reason: not valid java name */
    public static final ChatModel m8387meteredForNEczqlc(ProviderStore meteredFor, ModelRole role, String session, UsagePurpose purpose, Function1<? super UsageSource, Unit> beforeCall) {
        Intrinsics.checkNotNullParameter(meteredFor, "$this$meteredFor");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(beforeCall, "beforeCall");
        ProviderConfig providerConfigConfigFor = ProviderModelFactoryKt.configFor(meteredFor, role);
        if (providerConfigConfigFor != null) {
            return m8389meteredWithJ1UB90A$default(meteredFor, providerConfigConfigFor, role, session, purpose, beforeCall, null, null, null, 224, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: meteredWith-J1UB90A$default, reason: not valid java name */
    public static /* synthetic */ ChatModel m8389meteredWithJ1UB90A$default(ProviderStore providerStore, ProviderConfig providerConfig, ModelRole modelRole, String str, UsagePurpose usagePurpose, Function1 function1, ProactiveCall proactiveCall, Function2 function2, String str2, int i, Object obj) {
        return m8388meteredWithJ1UB90A(providerStore, providerConfig, modelRole, str, usagePurpose, function1, (i & 32) != 0 ? ProactiveCall.Triage : proactiveCall, (i & 64) != 0 ? new Function2() { // from class: com.wangzan101.mika.settings.ProviderServicesKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return ProviderServicesKt.meteredWith_J1UB90A$lambda$5((UsageSource) obj2, ((Integer) obj3).intValue());
            }
        } : function2, (i & 128) != 0 ? null : str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit meteredWith_J1UB90A$lambda$5(UsageSource usageSource, int i) {
        Intrinsics.checkNotNullParameter(usageSource, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Integer] */
    /* JADX INFO: renamed from: meteredWith-J1UB90A, reason: not valid java name */
    public static final ChatModel m8388meteredWithJ1UB90A(ProviderStore meteredWith, ProviderConfig cfg, ModelRole role, String session, UsagePurpose purpose, Function1<? super UsageSource, Unit> beforeCall, ProactiveCall call, Function2<? super UsageSource, ? super Integer, Unit> beforeRetry, String str) {
        String name;
        ProviderConfig providerConfigCopy$default;
        ListedModel listedModel;
        OpenAiServiceTier openAiServiceTierRequestedServiceTier$app_release;
        Pair<String, Integer> pairOf;
        Map<String, ModelContextSettings> contextSettings;
        Intrinsics.checkNotNullParameter(meteredWith, "$this$meteredWith");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(beforeCall, "beforeCall");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(beforeRetry, "beforeRetry");
        Provider provider = meteredWith.provider(cfg.getProviderId());
        ListedModel listedModelListedOf = listedOf(meteredWith, cfg);
        String providerId = cfg.getProviderId();
        if (provider == null || (name = provider.getName()) == null) {
            name = cfg.getName();
        }
        UsageSource usageSource = new UsageSource(providerId, name, cfg.getModel(), purpose, DeepSeekPriceTable.INSTANCE.isOfficialEndpoint(ProviderStore.INSTANCE.adapterFor$app_release(cfg, listedModelListedOf != null ? listedModelListedOf.getEndpoint() : null).getSecond()));
        ModelContextSettings modelContextSettings = (provider == null || (contextSettings = provider.getContextSettings()) == null) ? null : contextSettings.get(cfg.getModel());
        if (modelContextSettings == null) {
            Capabilities capabilities = cfg.getCapabilities();
            providerConfigCopy$default = ProviderConfig.copy$default(cfg, null, null, null, null, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : false, (255 & 2) != 0 ? capabilities.vision : false, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : 16), null, null, 111, null);
        } else {
            Capabilities capabilities2 = cfg.getCapabilities();
            Integer windowTokens = modelContextSettings.getWindowTokens();
            providerConfigCopy$default = ProviderConfig.copy$default(cfg, null, null, null, null, capabilities2.copy((255 & 1) != 0 ? capabilities2.toolCalls : false, (255 & 2) != 0 ? capabilities2.vision : false, (255 & 4) != 0 ? capabilities2.contextTokens : windowTokens != null ? windowTokens.intValue() : cfg.getCapabilities().getContextTokens(), (255 & 8) != 0 ? capabilities2.reasoning : false, (255 & 16) != 0 ? capabilities2.groundingVerified : false, (255 & 32) != 0 ? capabilities2.promptCaching : null, (255 & 64) != 0 ? capabilities2.maxImages : 0, (255 & 128) != 0 ? capabilities2.compactionTriggerTokens : modelContextSettings.getTriggerTokens(), (255 & 256) != 0 ? capabilities2.compactionEveryRounds : 16), null, null, 111, null);
        }
        String strReasoningEffort = str == null ? meteredWith.get_roles$app_release().getValue().reasoningEffort(role) : str;
        if (purpose == UsagePurpose.Proactive) {
            listedModel = listedModelListedOf;
            pairOf = ProactiveModelSetup.INSTANCE.of(ProviderStore.INSTANCE.adapterFor$app_release(cfg, listedModel != null ? listedModel.getEndpoint() : null).getFirst(), ReasoningOptions.INSTANCE.of(cfg, listedModel), strReasoningEffort, call);
            openAiServiceTierRequestedServiceTier$app_release = null;
        } else {
            listedModel = listedModelListedOf;
            openAiServiceTierRequestedServiceTier$app_release = null;
            pairOf = TuplesKt.to(strReasoningEffort, null);
        }
        String strComponent1 = pairOf.component1();
        Integer numComponent2 = pairOf.component2();
        Function4 modelFactory$app_release = meteredWith.getModelFactory$app_release();
        String strApiKey = ProviderKeysKt.apiKey(meteredWith, cfg.getId());
        Object endpoint = listedModel != null ? listedModel.getEndpoint() : openAiServiceTierRequestedServiceTier$app_release;
        Map<String, String> mapM8361headersp1OjvMs = ProviderModelFactoryKt.m8361headersp1OjvMs(meteredWith, provider != null ? provider.getSessionHeader() : openAiServiceTierRequestedServiceTier$app_release, session);
        ?? thinkingTypes = listedModel != null ? listedModel.getThinkingTypes() : openAiServiceTierRequestedServiceTier$app_release;
        Object readTimeoutSeconds = modelContextSettings != null ? modelContextSettings.getReadTimeoutSeconds() : openAiServiceTierRequestedServiceTier$app_release;
        if (provider != null) {
            String model = cfg.getModel();
            ModelEndpoint endpoint2 = openAiServiceTierRequestedServiceTier$app_release;
            if (listedModel != null) {
                endpoint2 = listedModel.getEndpoint();
            }
            openAiServiceTierRequestedServiceTier$app_release = provider.requestedServiceTier$app_release(model, endpoint2);
        }
        return MeteredModelKt.metered((ChatModel) modelFactory$app_release.invoke(providerConfigCopy$default, strApiKey, endpoint, new ClientSetup(mapM8361headersp1OjvMs, numComponent2, strComponent1, thinkingTypes, readTimeoutSeconds, openAiServiceTierRequestedServiceTier$app_release)), usageSource, meteredWith.getUsage(), beforeRetry, beforeCall);
    }

    public static final void checkProactiveBudget(ProviderStore providerStore, UsageSource source) throws ModelError.ProactiveBudgetExceeded {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        ProactiveBudget.INSTANCE.check(providerStore.getProactiveUsage$app_release().invoke().longValue(), providerStore.getProactiveLimit$app_release().invoke().longValue(), providerStore.getProactiveCalls$app_release().invoke().longValue());
    }

    public static final void checkProactiveRetry(ProviderStore providerStore, UsageSource source, int i) throws ModelError.ProactiveBudgetExceeded {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        ProactiveBudget.INSTANCE.check(providerStore.getProactiveUsage$app_release().invoke().longValue(), providerStore.getProactiveLimit$app_release().invoke().longValue(), ((long) i) + providerStore.getProactiveCalls$app_release().invoke().longValue());
    }

    public static final String geminiDeveloperApiKey(ProviderStore providerStore) {
        String strGeminiDeveloperApiKey$lambda$11$validKey;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        synchronized (providerStore) {
            ProviderConfig providerConfigConfigFor = ProviderModelFactoryKt.configFor(providerStore, ModelRole.Main);
            String str = null;
            if ((providerConfigConfigFor != null ? providerConfigConfigFor.getKind() : null) == ProviderConfig.Kind.Gemini && (strGeminiDeveloperApiKey$lambda$11$validKey = geminiDeveloperApiKey$lambda$11$validKey(providerStore, providerConfigConfigFor.getProviderId())) != null) {
                return strGeminiDeveloperApiKey$lambda$11$validKey;
            }
            Iterator it = SequencesKt.filter(CollectionsKt.asSequence(providerStore.get_providers$app_release().getValue()), new Function1() { // from class: com.wangzan101.mika.settings.ProviderServicesKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(ProviderServicesKt.geminiDeveloperApiKey$lambda$11$lambda$9((Provider) obj));
                }
            }).iterator();
            while (it.hasNext()) {
                String strGeminiDeveloperApiKey$lambda$11$validKey2 = geminiDeveloperApiKey$lambda$11$validKey(providerStore, ((Provider) it.next()).getId());
                if (strGeminiDeveloperApiKey$lambda$11$validKey2 != null) {
                    str = strGeminiDeveloperApiKey$lambda$11$validKey2;
                    break;
                }
            }
            return str;
        }
    }

    private static final String geminiDeveloperApiKey$lambda$11$validKey(ProviderStore providerStore, String str) {
        String string;
        String strProviderKey = ProviderKeysKt.providerKey(providerStore, str);
        if (strProviderKey == null || (string = StringsKt.trim((CharSequence) strProviderKey).toString()) == null) {
            return null;
        }
        String str2 = string;
        if (StringsKt.isBlank(str2) || !ApiKeyText.INSTANCE.isHeaderLegal(string)) {
            return null;
        }
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                return null;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean geminiDeveloperApiKey$lambda$11$lambda$9(Provider it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKind() == ProviderConfig.Kind.Gemini;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    public static final ProviderStore.GroundingTarget resolveGrounding(ProviderStore providerStore) {
        String strDisplayName;
        String name;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        ProviderConfig providerConfigConfigFor = ProviderModelFactoryKt.configFor(providerStore, ModelRole.Main);
        if (providerConfigConfigFor == null) {
            return null;
        }
        Provider provider = providerStore.provider(providerConfigConfigFor.getProviderId());
        if (provider == null || (name = provider.getName()) == null) {
            strDisplayName = ProviderConnection.INSTANCE.displayName(providerConfigConfigFor);
        } else {
            String str = name;
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            strDisplayName = str;
            if (strDisplayName == null) {
                strDisplayName = ProviderConnection.INSTANCE.displayName(providerConfigConfigFor);
            }
        }
        String str2 = strDisplayName;
        ListedModel listedModelListedOf = listedOf(providerStore, providerConfigConfigFor);
        Pair<ProviderConfig.Kind, String> pairAdapterFor$app_release = ProviderStore.INSTANCE.adapterFor$app_release(providerConfigConfigFor, listedModelListedOf != null ? listedModelListedOf.getEndpoint() : null);
        ProviderConfig.Kind kindComponent1 = pairAdapterFor$app_release.component1();
        String strComponent2 = pairAdapterFor$app_release.component2();
        if (WhenMappings.$EnumSwitchMapping$0[kindComponent1.ordinal()] == 1) {
            String strApiKey = ProviderKeysKt.apiKey(providerStore, providerConfigConfigFor.getId());
            String string = strApiKey != null ? StringsKt.trim((CharSequence) strApiKey).toString() : null;
            if (string == null) {
                string = "";
            }
            String str3 = string;
            String string2 = StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.trim((CharSequence) providerConfigConfigFor.getModel()).toString(), (CharSequence) "models/")).toString();
            String string3 = StringsKt.trim((CharSequence) strComponent2).toString();
            boolean z = string3.length() > 0 && string2.length() > 0 && HttpUrl.INSTANCE.parse(new StringBuilder().append(StringsKt.trimEnd(string3, IOUtils.DIR_SEPARATOR_UNIX)).append("/v1beta/models/").append(string2).append(":generateContent").toString()) != null;
            if (StringsKt.isBlank(str3) || !ApiKeyText.INSTANCE.isHeaderLegal(str3) || !z) {
                return new ProviderStore.GroundingTarget.Unsupported(str2);
            }
            return new ProviderStore.GroundingTarget.Gemini(str2, string3, str3, providerConfigConfigFor.getModel(), provider != null ? provider.getSessionHeader() : null);
        }
        return new ProviderStore.GroundingTarget.Unsupported(str2);
    }

    public static final GroundingStatus groundingStatus(ProviderStore providerStore) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        ProviderStore.GroundingTarget groundingTargetResolveGrounding = resolveGrounding(providerStore);
        if (groundingTargetResolveGrounding == null) {
            return new GroundingStatus(false, null);
        }
        if (groundingTargetResolveGrounding instanceof ProviderStore.GroundingTarget.Unsupported) {
            return new GroundingStatus(false, ((ProviderStore.GroundingTarget.Unsupported) groundingTargetResolveGrounding).getProviderName());
        }
        if (groundingTargetResolveGrounding instanceof ProviderStore.GroundingTarget.Gemini) {
            return new GroundingStatus(true, ((ProviderStore.GroundingTarget.Gemini) groundingTargetResolveGrounding).getProviderName());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: googleGroundingSearch-gxaFmzQ$default, reason: not valid java name */
    public static /* synthetic */ WebSearch m8386googleGroundingSearchgxaFmzQ$default(ProviderStore providerStore, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8385googleGroundingSearchgxaFmzQ(providerStore, str);
    }

    /* JADX INFO: renamed from: googleGroundingSearch-gxaFmzQ, reason: not valid java name */
    public static final WebSearch m8385googleGroundingSearchgxaFmzQ(ProviderStore googleGroundingSearch, String session) {
        Intrinsics.checkNotNullParameter(googleGroundingSearch, "$this$googleGroundingSearch");
        Intrinsics.checkNotNullParameter(session, "session");
        ProviderStore.GroundingTarget groundingTargetResolveGrounding = resolveGrounding(googleGroundingSearch);
        if (groundingTargetResolveGrounding == null || (groundingTargetResolveGrounding instanceof ProviderStore.GroundingTarget.Unsupported)) {
            return null;
        }
        if (!(groundingTargetResolveGrounding instanceof ProviderStore.GroundingTarget.Gemini)) {
            throw new NoWhenBranchMatchedException();
        }
        ProviderStore.GroundingTarget.Gemini gemini = (ProviderStore.GroundingTarget.Gemini) groundingTargetResolveGrounding;
        return GoogleGroundingSearch.INSTANCE.forGemini(gemini.getBaseUrl(), gemini.getApiKey(), gemini.getModel(), ProviderStore.INSTANCE.getHttp$app_release(), ProviderModelFactoryKt.m8361headersp1OjvMs(googleGroundingSearch, gemini.getSessionHeader(), session));
    }

    public static final TtsModel ttsModel(ProviderStore providerStore, VoiceChoice choice, TtsCapabilities capabilities) {
        String str;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(choice, "choice");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Provider provider = providerStore.provider(choice.getProviderId());
        if (provider == null) {
            return null;
        }
        String string = StringsKt.trim((CharSequence) choice.getModel()).toString();
        if (HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) provider.getBaseUrl()).toString()) == null) {
            return null;
        }
        OkHttpClient okHttpClientBuild = ProviderStore.INSTANCE.getModelHttp().newBuilder().readTimeout(120L, TimeUnit.SECONDS).build();
        Map<String, String> mapM8361headersp1OjvMs = ProviderModelFactoryKt.m8361headersp1OjvMs(providerStore, provider.getSessionHeader(), ModelSession.INSTANCE.m7756freshONFMWcQ());
        String strActiveApiKey = ProviderKeysKt.activeApiKey(providerStore, provider.getId());
        if (strActiveApiKey == null) {
            String strProviderKey = ProviderKeysKt.providerKey(providerStore, provider.getId());
            str = strProviderKey != null ? (String) CollectionsKt.firstOrNull((List) KeyPoolManager.INSTANCE.getShared().parseKeys(strProviderKey)) : null;
        } else {
            str = strActiveApiKey;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[choice.getProtocol().ordinal()];
        if (i == 1) {
            return new OpenAiSpeechModel(provider.getBaseUrl(), str, string, capabilities, okHttpClientBuild, mapM8361headersp1OjvMs);
        }
        if (i != 2) {
            if (i == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        String baseUrl = provider.getBaseUrl();
        if (str == null) {
            str = "";
        }
        return new GeminiTtsModel(baseUrl, str, string, capabilities, okHttpClientBuild, mapM8361headersp1OjvMs);
    }

    public static final ImageModel imageModel(ProviderStore providerStore, ImageChoice choice, ImageCapabilities capabilities) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(choice, "choice");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Provider provider = providerStore.provider(choice.getProviderId());
        if (provider == null || StringsKt.isBlank(choice.getModel())) {
            return null;
        }
        OkHttpClient okHttpClientBuild = ProviderStore.INSTANCE.getModelHttp().newBuilder().readTimeout(180L, TimeUnit.SECONDS).build();
        Map<String, String> mapM8361headersp1OjvMs = ProviderModelFactoryKt.m8361headersp1OjvMs(providerStore, provider.getSessionHeader(), ModelSession.INSTANCE.m7756freshONFMWcQ());
        String strProviderKey = ProviderKeysKt.providerKey(providerStore, provider.getId());
        int i = WhenMappings.$EnumSwitchMapping$2[choice.getProtocol().ordinal()];
        if (i == 1) {
            return new OpenAiImagesModel(provider.getBaseUrl(), strProviderKey, choice.getModel(), capabilities, okHttpClientBuild, mapM8361headersp1OjvMs);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String baseUrl = provider.getBaseUrl();
        if (strProviderKey == null) {
            strProviderKey = "";
        }
        return new GeminiImageModel(baseUrl, strProviderKey, choice.getModel(), capabilities, okHttpClientBuild, mapM8361headersp1OjvMs);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object probe(ProviderStore providerStore, ProviderConfig.Kind kind, String str, String str2, String str3, String str4, ModelEndpoint modelEndpoint, Capabilities capabilities, String str5, Continuation<? super ProbeResult> continuation) {
        AnonymousClass1 anonymousClass1;
        ProbeResult probeResult;
        String str6 = str2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objComplete = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objComplete);
                if (str6 != null) {
                    String str7 = (String) CollectionsKt.firstOrNull((List) KeyPoolManager.INSTANCE.getShared().parseKeys(str6));
                    if (str7 != null) {
                        str6 = str7;
                    }
                } else {
                    str6 = null;
                }
                ChatModel chatModelInvoke = providerStore.getModelFactory$app_release().invoke(new ProviderConfig(ProviderStore.PROBE_ID, kind, str, str4, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : true, (255 & 2) != 0 ? capabilities.vision : false, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null), null, str5, 32, null), str6, modelEndpoint, new ClientSetup(ProviderModelFactoryKt.m8361headersp1OjvMs(providerStore, str3, ModelSession.INSTANCE.m7756freshONFMWcQ()), Boxing.boxInt(1024), null, null, null, null, 60, null));
                List<Message> listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(ProviderStore.PROBE_TEXT)), Author.Mika, false, 8, null));
                List<ToolSpec> listListOf2 = CollectionsKt.listOf(ProviderStore.INSTANCE.getPROBE_TOOL$app_release());
                anonymousClass1.label = 1;
                objComplete = chatModelInvoke.complete(ProviderStore.PROBE_SYSTEM, listListOf, listListOf2, anonymousClass1);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objComplete);
            }
            List<Part> parts = ((ModelReply) objComplete).getParts();
            if (!(parts instanceof Collection) || !parts.isEmpty()) {
                Iterator<T> it = parts.iterator();
                while (it.hasNext()) {
                    if (((Part) it.next()) instanceof Part.ToolCall) {
                        probeResult = ProbeResult.ToolCalled.INSTANCE;
                        return probeResult;
                    }
                }
            }
            probeResult = ProbeResult.NoToolCall.INSTANCE;
            return probeResult;
        } catch (ModelError e) {
            return new ProbeResult.Failed(e);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "";
            }
            return new ProbeResult.Failed(new ModelError.BadResponse(message, e3));
        }
    }

    public static final ListedModel listedOf(ProviderStore providerStore, ProviderConfig cfg) {
        List<ListedModel> models;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Provider provider = providerStore.provider(cfg.getProviderId());
        Object obj = null;
        if (provider == null || (models = provider.getModels()) == null) {
            return null;
        }
        for (Object obj2 : models) {
            if (Intrinsics.areEqual(((ListedModel) obj2).getId(), cfg.getModel())) {
                obj = obj2;
                break;
            }
        }
        return (ListedModel) obj;
    }

    public static /* synthetic */ Object listModels$default(ProviderStore providerStore, ProviderConfig.Kind kind, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return listModels(providerStore, kind, str, str2, str3, continuation);
    }

    public static final Object listModels(ProviderStore providerStore, ProviderConfig.Kind kind, String str, String str2, String str3, Continuation<? super ModelListResult> continuation) {
        if (str2 != null) {
            String str4 = (String) CollectionsKt.firstOrNull((List) KeyPoolManager.INSTANCE.getShared().parseKeys(str2));
            if (str4 != null) {
                str2 = str4;
            }
        } else {
            str2 = null;
        }
        return providerStore.getModelLister$app_release().invoke(kind, str, str2, ProviderModelFactoryKt.m8361headersp1OjvMs(providerStore, str3, ModelSession.INSTANCE.m7756freshONFMWcQ()), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object listModels(ProviderStore providerStore, Provider provider, Continuation<? super ModelListResult> continuation) {
        AnonymousClass2 anonymousClass2;
        Provider provider2;
        String baseUrl;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        AnonymousClass2 anonymousClass3 = anonymousClass2;
        Object objListModels = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass3.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objListModels);
                if (provider.getKind() != ProviderConfig.Kind.ChatGpt && provider.getKind() != ProviderConfig.Kind.Xai) {
                    String strActiveApiKey = ProviderKeysKt.activeApiKey(providerStore, provider.getId());
                    if (strActiveApiKey == null) {
                        String strProviderKey = ProviderKeysKt.providerKey(providerStore, provider.getId());
                        strActiveApiKey = strProviderKey != null ? (String) CollectionsKt.firstOrNull((List) KeyPoolManager.INSTANCE.getShared().parseKeys(strProviderKey)) : null;
                    }
                    ProviderConfig.Kind kind = provider.getKind();
                    String baseUrl2 = provider.getBaseUrl();
                    String sessionHeader = provider.getSessionHeader();
                    anonymousClass3.label = 1;
                    objListModels = listModels(providerStore, kind, baseUrl2, strActiveApiKey, sessionHeader, anonymousClass3);
                    return objListModels == coroutine_suspended ? coroutine_suspended : objListModels;
                }
                if (provider.getKind() == ProviderConfig.Kind.ChatGpt) {
                    ChatGptTokens chatGptTokens = ProviderAccountsKt.tokensFor(providerStore, provider.getId());
                    anonymousClass3.L$0 = providerStore;
                    anonymousClass3.L$1 = provider;
                    anonymousClass3.label = 2;
                    objListModels = chatGptTokens.get(false, anonymousClass3);
                    if (objListModels == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    AccountTokens accountTokensAccountTokensFor = ProviderAccountsKt.accountTokensFor(providerStore, provider.getId());
                    anonymousClass3.L$0 = providerStore;
                    anonymousClass3.L$1 = provider;
                    anonymousClass3.label = 3;
                    objListModels = accountTokensAccountTokensFor.get(false, anonymousClass3);
                    if (objListModels == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                String str = (String) objListModels;
                ProviderStore providerStore2 = providerStore;
                provider2 = providerStore2.provider(provider.getId());
                if (provider2 != null) {
                    baseUrl = provider.getBaseUrl();
                } else {
                    baseUrl = provider.getBaseUrl();
                }
                String str2 = baseUrl;
                ProviderConfig.Kind kind2 = provider.getKind();
                String sessionHeader2 = provider.getSessionHeader();
                anonymousClass3.L$0 = null;
                anonymousClass3.L$1 = null;
                anonymousClass3.label = 4;
                objListModels = listModels(providerStore2, kind2, str2, str, sessionHeader2, anonymousClass3);
                if (objListModels == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(objListModels);
                }
                if (i == 2) {
                    provider = (Provider) anonymousClass3.L$1;
                    providerStore = (ProviderStore) anonymousClass3.L$0;
                    ResultKt.throwOnFailure(objListModels);
                } else if (i == 3) {
                    provider = (Provider) anonymousClass3.L$1;
                    providerStore = (ProviderStore) anonymousClass3.L$0;
                    ResultKt.throwOnFailure(objListModels);
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objListModels);
                }
                String str3 = (String) objListModels;
                ProviderStore providerStore3 = providerStore;
                provider2 = providerStore3.provider(provider.getId());
                if (provider2 != null || (baseUrl = provider2.getBaseUrl()) == null) {
                    baseUrl = provider.getBaseUrl();
                }
                String str4 = baseUrl;
                ProviderConfig.Kind kind3 = provider.getKind();
                String sessionHeader3 = provider.getSessionHeader();
                anonymousClass3.L$0 = null;
                anonymousClass3.L$1 = null;
                anonymousClass3.label = 4;
                objListModels = listModels(providerStore3, kind3, str4, str3, sessionHeader3, anonymousClass3);
                if (objListModels == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return objListModels;
        } catch (ModelError.SignInExpired unused) {
            return new ModelListResult.Failed(ListFailure.Auth, null, 2, null);
        } catch (ModelError e) {
            return new ModelListResult.Failed(((e instanceof ModelError.Network) || (e instanceof ModelError.Proxy)) ? ListFailure.INSTANCE.of(e) : ListFailure.Server, null, 2, null);
        } catch (CancellationException e2) {
            throw e2;
        }
    }
}
