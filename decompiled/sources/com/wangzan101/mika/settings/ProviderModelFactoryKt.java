package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.agent.GroupPool;
import com.wangzan101.mika.core.agent.PoolMember;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.AnthropicModel;
import com.wangzan101.mika.core.model.BearerToken;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ClientHeaders;
import com.wangzan101.mika.core.model.GeminiModel;
import com.wangzan101.mika.core.model.GroupMember;
import com.wangzan101.mika.core.model.KeyPoolManager;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.MemberKey;
import com.wangzan101.mika.core.model.ModelEndpoint;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.model.OpenAiCompatModel;
import com.wangzan101.mika.core.model.OpenAiServiceTier;
import com.wangzan101.mika.core.model.ResponsesModel;
import com.wangzan101.mika.core.model.usage.MeteredModelKt;
import com.wangzan101.mika.core.model.usage.UsagePurpose;
import com.wangzan101.mika.core.model.usage.UsageSource;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: ProviderModelFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002\u001a%\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\r\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a(\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0000\u001a\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0013\u001a\u001c\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0001H\u0000\u001a-\u0010\u001b\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010\u001e\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 \u001a=\u0010!\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0#\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130#0\"*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b$\u0010%\u001a5\u0010&\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0#\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130#0\"*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b'\u0010(\u001a!\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0#*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b*\u0010+\u001a!\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0#*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b-\u0010+\u001a\f\u0010.\u001a\u0004\u0018\u00010\u0013*\u00020\u0002\u001a\u0014\u0010/\u001a\u000200*\u00020\u00022\u0006\u00101\u001a\u000202H\u0000\u001a1\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001304*\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u00132\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0004\b6\u00107\u001a\u001e\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001304*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006\u001a0\u00109\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00012\b\u0010:\u001a\u0004\u0018\u00010\u00132\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020>H\u0000¨\u0006?"}, d2 = {"configFor", "Lcom/wangzan101/mika/settings/ProviderConfig;", "Lcom/wangzan101/mika/settings/ProviderStore;", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "untestedMainProvider", "Lcom/wangzan101/mika/settings/Provider;", "modelFor", "Lcom/wangzan101/mika/core/model/ChatModel;", "session", "Lcom/wangzan101/mika/core/model/ModelSession;", "modelFor-p1OjvMs", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/model/ModelRole;Ljava/lang/String;)Lcom/wangzan101/mika/core/model/ChatModel;", "groupModelFor", ProviderStore.USE_GROUP, "Lcom/wangzan101/mika/core/model/ModelGroup;", "groupModelFor-D4KmMAc", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/model/ModelRole;Lcom/wangzan101/mika/core/model/ModelGroup;Ljava/lang/String;)Lcom/wangzan101/mika/core/model/ChatModel;", "memberReasoningEffort", "", "cfg", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "effort", "configById", "configId", "asRole", "asMain", "modelForRoleConfig", "modelForRoleConfig-D4KmMAc", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/model/ModelRole;Ljava/lang/String;Ljava/lang/String;)Lcom/wangzan101/mika/core/model/ChatModel;", "modelForConfig", "modelForConfig-p1OjvMs", "(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;Ljava/lang/String;)Lcom/wangzan101/mika/core/model/ChatModel;", "fallbackChain", "Lkotlin/Pair;", "", "fallbackChain-p1OjvMs", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/model/ModelRole;Ljava/lang/String;)Lkotlin/Pair;", "mainFallbackChain", "mainFallbackChain-gxaFmzQ", "(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;)Lkotlin/Pair;", "visionFallbackChain", "visionFallbackChain-gxaFmzQ", "(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;)Ljava/util/List;", "lightFallbackChain", "lightFallbackChain-gxaFmzQ", "mainProviderId", "checkDailyBudget", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/model/usage/UsageSource;", "headers", "", "sessionHeader", "headers-p1OjvMs", "(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "clientHeaders", "buildModel", VoiceVendors.F_API_KEY, "endpoint", "Lcom/wangzan101/mika/core/model/ModelEndpoint;", "setup", "Lcom/wangzan101/mika/settings/ClientSetup;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderModelFactoryKt {

    /* JADX INFO: compiled from: ProviderModelFactory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProviderConfig.Kind.values().length];
            try {
                iArr[ProviderConfig.Kind.OpenAiCompat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProviderConfig.Kind.Anthropic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProviderConfig.Kind.Gemini.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProviderConfig.Kind.OpenAiResponses.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProviderConfig.Kind.ChatGpt.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProviderConfig.Kind.Xai.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    public static final ProviderConfig configFor(ProviderStore providerStore, ModelRole role) {
        Object next;
        boolean z;
        Map<String, Boolean> visionOverrides;
        List<GroupMember> enabledMembers;
        GroupMember groupMember;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        RoleChoices value = providerStore.get_roles$app_release().getValue();
        String strResolveConfig = value.resolveConfig(role);
        Boolean bool = null;
        if (strResolveConfig == null) {
            ModelGroup modelGroupGroupFor = ProviderRoleOpsKt.groupFor(providerStore, role);
            strResolveConfig = (modelGroupGroupFor == null || (enabledMembers = modelGroupGroupFor.getEnabledMembers()) == null || (groupMember = (GroupMember) CollectionsKt.firstOrNull((List) enabledMembers)) == null) ? null : groupMember.getConfigId();
            if (strResolveConfig == null) {
                return null;
            }
        }
        Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), strResolveConfig));
        ProviderConfig providerConfig = (ProviderConfig) next;
        if (providerConfig == null) {
            return null;
        }
        if (role != ModelRole.Vision) {
            ModelOptions modelOptions = ModelOptions.INSTANCE;
            boolean vision = providerConfig.getCapabilities().getVision();
            Provider provider = providerStore.provider(providerConfig.getProviderId());
            if (provider != null && (visionOverrides = provider.getVisionOverrides()) != null) {
                bool = visionOverrides.get(providerConfig.getModel());
            }
            if (modelOptions.seesImages(vision, bool, Intrinsics.areEqual(value.resolveConfig(ModelRole.Vision), providerConfig.getId()))) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        boolean z2 = z;
        if (z2 == providerConfig.getCapabilities().getVision()) {
            return providerConfig;
        }
        Capabilities capabilities = providerConfig.getCapabilities();
        return ProviderConfig.copy$default(providerConfig, null, null, null, null, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : false, (255 & 2) != 0 ? capabilities.vision : z2, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null), null, null, 111, null);
    }

    public static final Provider untestedMainProvider(ProviderStore providerStore) {
        List<ProviderConfig> listListOf;
        List<GroupMember> enabledMembers;
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        ProviderConfig providerConfigConfigFor = configFor(providerStore, ModelRole.Main);
        if (providerConfigConfigFor == null) {
            return null;
        }
        ModelGroup modelGroupGroupFor = ProviderRoleOpsKt.groupFor(providerStore, ModelRole.Main);
        if (modelGroupGroupFor == null || (enabledMembers = modelGroupGroupFor.getEnabledMembers()) == null) {
            listListOf = CollectionsKt.listOf(providerConfigConfigFor);
        } else {
            ArrayList arrayList = new ArrayList();
            for (GroupMember groupMember : enabledMembers) {
                Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), groupMember.getConfigId()));
                ProviderConfig providerConfig = (ProviderConfig) next;
                if (providerConfig != null) {
                    arrayList.add(providerConfig);
                }
            }
            listListOf = arrayList;
        }
        for (ProviderConfig providerConfig2 : listListOf) {
            Provider provider = providerStore.provider(providerConfig2.getProviderId());
            if (provider == null || !provider.untested(providerConfig2.getModel())) {
                provider = null;
            }
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: modelFor-p1OjvMs$default, reason: not valid java name */
    public static /* synthetic */ ChatModel m8367modelForp1OjvMs$default(ProviderStore providerStore, ModelRole modelRole, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8366modelForp1OjvMs(providerStore, modelRole, str);
    }

    /* JADX INFO: renamed from: modelFor-p1OjvMs, reason: not valid java name */
    public static final ChatModel m8366modelForp1OjvMs(ProviderStore modelFor, ModelRole role, String session) {
        Intrinsics.checkNotNullParameter(modelFor, "$this$modelFor");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(session, "session");
        ModelGroup modelGroupGroupFor = ProviderRoleOpsKt.groupFor(modelFor, role);
        return modelGroupGroupFor != null ? m8360groupModelForD4KmMAc(modelFor, role, modelGroupGroupFor, session) : ProviderServicesKt.m8387meteredForNEczqlc(modelFor, role, session, UsagePurpose.INSTANCE.of(role), new ProviderModelFactoryKt$modelFor$2(modelFor));
    }

    /* JADX INFO: renamed from: groupModelFor-D4KmMAc, reason: not valid java name */
    public static final ChatModel m8360groupModelForD4KmMAc(ProviderStore groupModelFor, ModelRole role, ModelGroup group, String session) {
        Object next;
        Provider provider;
        Intrinsics.checkNotNullParameter(groupModelFor, "$this$groupModelFor");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(session, "session");
        List<GroupMember> members = group.getMembers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : members) {
            if (((GroupMember) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            PoolMember poolMember = null;
            poolMember = null;
            if (!it.hasNext()) {
                break;
            }
            GroupMember groupMember = (GroupMember) it.next();
            Iterator<T> it2 = groupModelFor.get_configs$app_release().getValue().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), groupMember.getConfigId()));
            ProviderConfig providerConfig = (ProviderConfig) next;
            if (providerConfig != null && (provider = groupModelFor.provider(providerConfig.getProviderId())) != null) {
                String reasoningEffort = groupMember.getReasoningEffort();
                if (reasoningEffort == null) {
                    reasoningEffort = groupModelFor.get_roles$app_release().getValue().reasoningEffort(role);
                }
                ChatModel chatModelM8389meteredWithJ1UB90A$default = ProviderServicesKt.m8389meteredWithJ1UB90A$default(groupModelFor, providerConfig, role, session, UsagePurpose.INSTANCE.of(role), new ProviderModelFactoryKt$groupModelFor$members$2$model$1(groupModelFor), null, null, memberReasoningEffort(groupModelFor, providerConfig, provider, reasoningEffort), 96, null);
                MemberKey memberKey = new MemberKey(provider.getId(), providerConfig.getModel());
                int priority = groupMember.getPriority();
                Integer numValueOf = Integer.valueOf(groupMember.getWeight());
                Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
                poolMember = new PoolMember(memberKey, chatModelM8389meteredWithJ1UB90A$default, priority, num != null ? num.intValue() : 1, groupMember.getCostRank(), provider.getName());
            }
            PoolMember poolMember2 = poolMember;
            if (poolMember2 != null) {
                arrayList2.add(poolMember2);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.isEmpty()) {
            return null;
        }
        return new GroupPool(group, arrayList3, groupModelFor.getHealth(), groupModelFor.getSticky(), group.getId() + "/" + session, groupModelFor.getWeights().forGroup(group.getId()), null, null, 192, null);
    }

    public static final String memberReasoningEffort(ProviderStore providerStore, ProviderConfig cfg, Provider p, String str) {
        ReasoningOptions reasoningOptionsOf;
        List<String> levels;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Intrinsics.checkNotNullParameter(p, "p");
        if (str == null || (reasoningOptionsOf = ReasoningOptions.INSTANCE.of(cfg, ProviderServicesKt.listedOf(providerStore, cfg))) == null || (levels = reasoningOptionsOf.getLevels()) == null || !levels.contains(str)) {
            return null;
        }
        return str;
    }

    public static final ProviderConfig configById(ProviderStore providerStore, String configId) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(configId, "configId");
        Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((ProviderConfig) next).getId(), configId)) {
                return (ProviderConfig) next;
            }
        }
        next = null;
        return (ProviderConfig) next;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0060  */
    public static final ProviderConfig asRole(ProviderStore providerStore, ProviderConfig cfg, ModelRole role) {
        boolean z;
        Map<String, Boolean> visionOverrides;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Intrinsics.checkNotNullParameter(role, "role");
        if (role != ModelRole.Vision) {
            ModelOptions modelOptions = ModelOptions.INSTANCE;
            boolean vision = cfg.getCapabilities().getVision();
            Provider provider = providerStore.provider(cfg.getProviderId());
            if (modelOptions.seesImages(vision, (provider == null || (visionOverrides = provider.getVisionOverrides()) == null) ? null : visionOverrides.get(cfg.getModel()), Intrinsics.areEqual(providerStore.get_roles$app_release().getValue().resolve(ModelRole.Vision), cfg.getId()))) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        boolean z2 = z;
        if (z2 == cfg.getCapabilities().getVision()) {
            return cfg;
        }
        Capabilities capabilities = cfg.getCapabilities();
        return ProviderConfig.copy$default(cfg, null, null, null, null, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : false, (255 & 2) != 0 ? capabilities.vision : z2, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null), null, null, 111, null);
    }

    public static final ProviderConfig asMain(ProviderStore providerStore, ProviderConfig cfg) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        return asRole(providerStore, cfg, ModelRole.Main);
    }

    /* JADX INFO: renamed from: modelForRoleConfig-D4KmMAc$default, reason: not valid java name */
    public static /* synthetic */ ChatModel m8371modelForRoleConfigD4KmMAc$default(ProviderStore providerStore, ModelRole modelRole, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8370modelForRoleConfigD4KmMAc(providerStore, modelRole, str, str2);
    }

    /* JADX INFO: renamed from: modelForRoleConfig-D4KmMAc, reason: not valid java name */
    public static final ChatModel m8370modelForRoleConfigD4KmMAc(ProviderStore modelForRoleConfig, ModelRole role, String configId, String session) {
        String name;
        ProviderConfig providerConfigCopy$default;
        ReasoningOptions reasoningOptionsOf;
        List<String> levels;
        Map<String, ModelContextSettings> contextSettings;
        Intrinsics.checkNotNullParameter(modelForRoleConfig, "$this$modelForRoleConfig");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(configId, "configId");
        Intrinsics.checkNotNullParameter(session, "session");
        ProviderConfig providerConfigConfigById = configById(modelForRoleConfig, configId);
        OpenAiServiceTier openAiServiceTierRequestedServiceTier$app_release = null;
        if (providerConfigConfigById == null) {
            return null;
        }
        if (!modelForRoleConfig.canUseForChat$app_release(providerConfigConfigById) && !modelForRoleConfig.get_roles$app_release().getValue().getReferenced().contains(configId)) {
            return null;
        }
        Provider provider = modelForRoleConfig.provider(providerConfigConfigById.getProviderId());
        String providerId = providerConfigConfigById.getProviderId();
        if (provider == null || (name = provider.getName()) == null) {
            name = providerConfigConfigById.getName();
        }
        UsageSource usageSource = new UsageSource(providerId, name, providerConfigConfigById.getModel(), UsagePurpose.INSTANCE.of(role), false, 16, null);
        ListedModel listedModelListedOf = ProviderServicesKt.listedOf(modelForRoleConfig, providerConfigConfigById);
        ModelContextSettings modelContextSettings = (provider == null || (contextSettings = provider.getContextSettings()) == null) ? null : contextSettings.get(providerConfigConfigById.getModel());
        ProviderConfig providerConfigAsRole = asRole(modelForRoleConfig, providerConfigConfigById, role);
        if (modelContextSettings == null) {
            Capabilities capabilities = providerConfigAsRole.getCapabilities();
            providerConfigCopy$default = ProviderConfig.copy$default(providerConfigAsRole, null, null, null, null, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : false, (255 & 2) != 0 ? capabilities.vision : false, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : 16), null, null, 111, null);
        } else {
            Capabilities capabilities2 = providerConfigAsRole.getCapabilities();
            Integer windowTokens = modelContextSettings.getWindowTokens();
            providerConfigCopy$default = ProviderConfig.copy$default(providerConfigAsRole, null, null, null, null, capabilities2.copy((255 & 1) != 0 ? capabilities2.toolCalls : false, (255 & 2) != 0 ? capabilities2.vision : false, (255 & 4) != 0 ? capabilities2.contextTokens : windowTokens != null ? windowTokens.intValue() : providerConfigAsRole.getCapabilities().getContextTokens(), (255 & 8) != 0 ? capabilities2.reasoning : false, (255 & 16) != 0 ? capabilities2.groundingVerified : false, (255 & 32) != 0 ? capabilities2.promptCaching : null, (255 & 64) != 0 ? capabilities2.maxImages : 0, (255 & 128) != 0 ? capabilities2.compactionTriggerTokens : modelContextSettings.getTriggerTokens(), (255 & 256) != 0 ? capabilities2.compactionEveryRounds : 16), null, null, 111, null);
        }
        String strReasoningEffort = modelForRoleConfig.get_roles$app_release().getValue().reasoningEffort(role);
        String str = (strReasoningEffort == null || (reasoningOptionsOf = ReasoningOptions.INSTANCE.of(providerConfigCopy$default, listedModelListedOf)) == null || (levels = reasoningOptionsOf.getLevels()) == null || !levels.contains(strReasoningEffort)) ? null : strReasoningEffort;
        Function4<ProviderConfig, String, ModelEndpoint, ClientSetup, ChatModel> modelFactory$app_release = modelForRoleConfig.getModelFactory$app_release();
        String strApiKey = ProviderKeysKt.apiKey(modelForRoleConfig, providerConfigConfigById.getId());
        ModelEndpoint endpoint = listedModelListedOf != null ? listedModelListedOf.getEndpoint() : null;
        Map<String, String> mapM8361headersp1OjvMs = m8361headersp1OjvMs(modelForRoleConfig, provider != null ? provider.getSessionHeader() : null, session);
        List<String> thinkingTypes = listedModelListedOf != null ? listedModelListedOf.getThinkingTypes() : null;
        Integer readTimeoutSeconds = modelContextSettings != null ? modelContextSettings.getReadTimeoutSeconds() : null;
        if (provider != null) {
            openAiServiceTierRequestedServiceTier$app_release = provider.requestedServiceTier$app_release(providerConfigConfigById.getModel(), listedModelListedOf != null ? listedModelListedOf.getEndpoint() : null);
        }
        return MeteredModelKt.metered$default(modelFactory$app_release.invoke(providerConfigCopy$default, strApiKey, endpoint, new ClientSetup(mapM8361headersp1OjvMs, null, str, thinkingTypes, readTimeoutSeconds, openAiServiceTierRequestedServiceTier$app_release, 2, null)), usageSource, modelForRoleConfig.getUsage(), null, new ProviderModelFactoryKt$modelForRoleConfig$1(modelForRoleConfig), 4, null);
    }

    /* JADX INFO: renamed from: modelForConfig-p1OjvMs$default, reason: not valid java name */
    public static /* synthetic */ ChatModel m8369modelForConfigp1OjvMs$default(ProviderStore providerStore, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8368modelForConfigp1OjvMs(providerStore, str, str2);
    }

    /* JADX INFO: renamed from: modelForConfig-p1OjvMs, reason: not valid java name */
    public static final ChatModel m8368modelForConfigp1OjvMs(ProviderStore modelForConfig, String configId, String session) {
        Intrinsics.checkNotNullParameter(modelForConfig, "$this$modelForConfig");
        Intrinsics.checkNotNullParameter(configId, "configId");
        Intrinsics.checkNotNullParameter(session, "session");
        return m8370modelForRoleConfigD4KmMAc(modelForConfig, ModelRole.Main, configId, session);
    }

    /* JADX INFO: renamed from: fallbackChain-p1OjvMs$default, reason: not valid java name */
    public static /* synthetic */ Pair m8359fallbackChainp1OjvMs$default(ProviderStore providerStore, ModelRole modelRole, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8358fallbackChainp1OjvMs(providerStore, modelRole, str);
    }

    /* JADX INFO: renamed from: fallbackChain-p1OjvMs, reason: not valid java name */
    public static final Pair<List<ChatModel>, List<String>> m8358fallbackChainp1OjvMs(ProviderStore fallbackChain, ModelRole role, String session) {
        ProviderConfig providerConfigConfigById;
        ChatModel chatModelM8370modelForRoleConfigD4KmMAc;
        Intrinsics.checkNotNullParameter(fallbackChain, "$this$fallbackChain");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(session, "session");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strResolve = fallbackChain.get_roles$app_release().getValue().resolve(role);
        for (String str : fallbackChain.get_roles$app_release().getValue().fallbacks(role)) {
            if (!Intrinsics.areEqual(str, strResolve) && (providerConfigConfigById = configById(fallbackChain, str)) != null && (chatModelM8370modelForRoleConfigD4KmMAc = m8370modelForRoleConfigD4KmMAc(fallbackChain, role, str, session)) != null) {
                arrayList.add(chatModelM8370modelForRoleConfigD4KmMAc);
                arrayList2.add(providerConfigConfigById.getProviderId());
            }
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: mainFallbackChain-gxaFmzQ$default, reason: not valid java name */
    public static /* synthetic */ Pair m8365mainFallbackChaingxaFmzQ$default(ProviderStore providerStore, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8364mainFallbackChaingxaFmzQ(providerStore, str);
    }

    /* JADX INFO: renamed from: mainFallbackChain-gxaFmzQ, reason: not valid java name */
    public static final Pair<List<ChatModel>, List<String>> m8364mainFallbackChaingxaFmzQ(ProviderStore mainFallbackChain, String session) {
        Intrinsics.checkNotNullParameter(mainFallbackChain, "$this$mainFallbackChain");
        Intrinsics.checkNotNullParameter(session, "session");
        return m8358fallbackChainp1OjvMs(mainFallbackChain, ModelRole.Main, session);
    }

    /* JADX INFO: renamed from: visionFallbackChain-gxaFmzQ$default, reason: not valid java name */
    public static /* synthetic */ List m8373visionFallbackChaingxaFmzQ$default(ProviderStore providerStore, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8372visionFallbackChaingxaFmzQ(providerStore, str);
    }

    /* JADX INFO: renamed from: visionFallbackChain-gxaFmzQ, reason: not valid java name */
    public static final List<ChatModel> m8372visionFallbackChaingxaFmzQ(ProviderStore visionFallbackChain, String session) {
        Intrinsics.checkNotNullParameter(visionFallbackChain, "$this$visionFallbackChain");
        Intrinsics.checkNotNullParameter(session, "session");
        return m8358fallbackChainp1OjvMs(visionFallbackChain, ModelRole.Vision, session).getFirst();
    }

    /* JADX INFO: renamed from: lightFallbackChain-gxaFmzQ$default, reason: not valid java name */
    public static /* synthetic */ List m8363lightFallbackChaingxaFmzQ$default(ProviderStore providerStore, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ModelSession.INSTANCE.m7756freshONFMWcQ();
        }
        return m8362lightFallbackChaingxaFmzQ(providerStore, str);
    }

    /* JADX INFO: renamed from: lightFallbackChain-gxaFmzQ, reason: not valid java name */
    public static final List<ChatModel> m8362lightFallbackChaingxaFmzQ(ProviderStore lightFallbackChain, String session) {
        Intrinsics.checkNotNullParameter(lightFallbackChain, "$this$lightFallbackChain");
        Intrinsics.checkNotNullParameter(session, "session");
        return m8358fallbackChainp1OjvMs(lightFallbackChain, ModelRole.Light, session).getFirst();
    }

    public static final String mainProviderId(ProviderStore providerStore) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        ProviderConfig providerConfigConfigFor = configFor(providerStore, ModelRole.Main);
        if (providerConfigConfigFor != null) {
            return providerConfigConfigFor.getProviderId();
        }
        return null;
    }

    public static final void checkDailyBudget(ProviderStore providerStore, UsageSource source) throws ModelError.DailyBudgetExceeded {
        Long dailyTokenBudget;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        Provider provider = providerStore.provider(source.getProviderId());
        if (provider == null || (dailyTokenBudget = provider.getDailyTokenBudget()) == null) {
            return;
        }
        long jLongValue = dailyTokenBudget.longValue();
        long jLongValue2 = providerStore.getDailyUsage$app_release().invoke(source.getProviderId()).longValue();
        if (jLongValue2 >= jLongValue) {
            throw new ModelError.DailyBudgetExceeded(provider.getName(), jLongValue, jLongValue2, source.getProviderId());
        }
    }

    /* JADX INFO: renamed from: headers-p1OjvMs, reason: not valid java name */
    public static final Map<String, String> m8361headersp1OjvMs(ProviderStore headers, String str, String session) {
        Intrinsics.checkNotNullParameter(headers, "$this$headers");
        Intrinsics.checkNotNullParameter(session, "session");
        return ClientHeaders.INSTANCE.m7734ofp1OjvMs(headers.getUserAgent(), str, session);
    }

    public static final Map<String, String> clientHeaders(ProviderStore providerStore, Provider p) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        return m8361headersp1OjvMs(providerStore, p.getSessionHeader(), ModelSession.INSTANCE.m7756freshONFMWcQ());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    public static final ChatModel buildModel(final ProviderStore providerStore, final ProviderConfig cfg, String str, ModelEndpoint modelEndpoint, ClientSetup setup) {
        String str2;
        OkHttpClient okHttpClient;
        Provider provider;
        String baseUrl;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Intrinsics.checkNotNullParameter(setup, "setup");
        Pair<ProviderConfig.Kind, String> pairAdapterFor$app_release = ProviderStore.INSTANCE.adapterFor$app_release(cfg, modelEndpoint);
        ProviderConfig.Kind kindComponent1 = pairAdapterFor$app_release.component1();
        String strComponent2 = pairAdapterFor$app_release.component2();
        if (cfg.getKind() != ProviderConfig.Kind.Xai || (provider = providerStore.provider(cfg.getProviderId())) == null || (baseUrl = provider.getBaseUrl()) == null) {
            str2 = strComponent2;
        } else {
            if (StringsKt.isBlank(baseUrl)) {
                baseUrl = null;
            }
            if (baseUrl == null) {
                str2 = strComponent2;
            } else {
                str2 = baseUrl;
            }
        }
        OkHttpClient http$app_release = ProviderStore.INSTANCE.getHttp$app_release();
        Integer readTimeoutSeconds = setup.getReadTimeoutSeconds();
        if (readTimeoutSeconds != null) {
            int iIntValue = readTimeoutSeconds.intValue();
            IntRange model_read_timeout_seconds = ProviderTypesKt.getMODEL_READ_TIMEOUT_SECONDS();
            int first = model_read_timeout_seconds.getFirst();
            if (iIntValue > model_read_timeout_seconds.getLast() || first > iIntValue) {
                readTimeoutSeconds = null;
            }
            if (readTimeoutSeconds != null) {
                OkHttpClient okHttpClientBuild = http$app_release.newBuilder().readTimeout(readTimeoutSeconds.intValue(), TimeUnit.SECONDS).build();
                if (okHttpClientBuild != null) {
                    okHttpClient = okHttpClientBuild;
                } else {
                    okHttpClient = http$app_release;
                }
            } else {
                okHttpClient = http$app_release;
            }
        } else {
            okHttpClient = http$app_release;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[kindComponent1.ordinal()]) {
            case 1:
                return new OpenAiCompatModel(str2, str, cfg.getModel(), cfg.getCapabilities(), okHttpClient, modelEndpoint != null ? modelEndpoint.getReasoningField() : null, setup.getHeaders(), setup.getReasoningEffort(), new Function0() { // from class: com.wangzan101.mika.settings.ProviderModelFactoryKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProviderModelFactoryKt.buildModel$lambda$16(providerStore, cfg);
                    }
                }, new Function3() { // from class: com.wangzan101.mika.settings.ProviderModelFactoryKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ProviderModelFactoryKt.buildModel$lambda$17(cfg, (String) obj, (Long) obj2, ((Integer) obj3).intValue());
                    }
                });
            case 2:
                return new AnthropicModel(str2, str == null ? "" : str, cfg.getModel(), cfg.getCapabilities(), okHttpClient, setup.getMaxOutputTokens(), setup.getHeaders(), setup.getReasoningEffort(), setup.getThinkingTypes());
            case 3:
                return new GeminiModel(str2, str == null ? "" : str, cfg.getModel(), cfg.getCapabilities(), okHttpClient, setup.getHeaders(), setup.getMaxOutputTokens(), setup.getReasoningEffort(), new Function0() { // from class: com.wangzan101.mika.settings.ProviderModelFactoryKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProviderModelFactoryKt.buildModel$lambda$18(providerStore, cfg);
                    }
                }, new Function3() { // from class: com.wangzan101.mika.settings.ProviderModelFactoryKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ProviderModelFactoryKt.buildModel$lambda$19(cfg, (String) obj, (Long) obj2, ((Integer) obj3).intValue());
                    }
                });
            case 4:
                return new ResponsesModel(str2, BearerToken.INSTANCE.fixed(str), cfg.getModel(), cfg.getCapabilities(), okHttpClient, false, setup.getHeaders(), setup.getReasoningEffort(), null, setup.getServiceTier(), 288, null);
            case 5:
                return new ResponsesModel(str2, ProviderAccountsKt.tokensFor(providerStore, cfg.getProviderId()), cfg.getModel(), cfg.getCapabilities(), okHttpClient, true, setup.getHeaders(), setup.getReasoningEffort(), null, setup.getServiceTier(), 256, null);
            case 6:
                return new ResponsesModel(str2, ProviderAccountsKt.accountTokensFor(providerStore, cfg.getProviderId()), cfg.getModel(), cfg.getCapabilities(), okHttpClient, false, setup.getHeaders(), setup.getReasoningEffort(), ProviderStore.XAI_ACCOUNT, null, 544, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildModel$lambda$16(ProviderStore providerStore, ProviderConfig providerConfig) {
        return ProviderKeysKt.activeApiKey(providerStore, providerConfig.getProviderId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildModel$lambda$17(ProviderConfig providerConfig, String key, Long l, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        KeyPoolManager.INSTANCE.getShared().markRejected(providerConfig.getProviderId(), key, i, l);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildModel$lambda$18(ProviderStore providerStore, ProviderConfig providerConfig) {
        return ProviderKeysKt.activeApiKey(providerStore, providerConfig.getProviderId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildModel$lambda$19(ProviderConfig providerConfig, String key, Long l, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        KeyPoolManager.INSTANCE.getShared().markRejected(providerConfig.getProviderId(), key, i, l);
        return Unit.INSTANCE;
    }
}
