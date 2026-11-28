package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.GroupMember;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.OpenAiServiceTier;
import com.wangzan101.mika.core.model.usage.TokenBudgetLimits;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: ProviderRoleOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a$\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f\u001a\u0014\u0010\r\u001a\u00020\u000e*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\f\u0010\u000f\u001a\u00020\u000e*\u00020\u0002H\u0000\u001a\u001a\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b\u001a$\u0010\u0011\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u001a\u001c\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u001a\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\b\u001a\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0017*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001a\u0010\u001a\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001a\u0010\u001a\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u001c\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0017\u001a\u0012\u0010\u001d\u001a\u00020\u000e*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\b\u001a$\u0010\u001e\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f\u001a\u0012\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0 *\u00020\u0002H\u0000\u001a\f\u0010!\u001a\u00020\u000e*\u00020\u0002H\u0000\u001a\u001c\u0010\"\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\b\u001a\u001a\u0010$\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010%\u001a\u00020&\u001a$\u0010'\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010)\u001a!\u0010*\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010,¢\u0006\u0002\u0010-\u001a\u0014\u0010.\u001a\u00020\u0001*\u00020\u00022\u0006\u0010/\u001a\u000200H\u0000\u001a\"\u00101\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0001\u001a@\u00103\u001a\u00020\u0001*\u00020\u00022\f\u00104\u001a\b\u0012\u0004\u0012\u000200052\f\u00106\u001a\b\u0012\u0004\u0012\u000207052\u0006\u00108\u001a\u0002092\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001705H\u0000\u001a\u0012\u0010;\u001a\u00020\u000e*\u00020\u00022\u0006\u0010<\u001a\u00020\u0001¨\u0006="}, d2 = {"choose", "", "Lcom/wangzan101/mika/settings/ProviderStore;", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/core/model/ModelRole;", "choice", "Lcom/wangzan101/mika/settings/RoleChoice;", "ensureConfigId", "", "providerId", ProviderStore.USE_MODEL, "caps", "Lcom/wangzan101/mika/core/model/Capabilities;", "dropRoleFromFallbacks", "", "dropMainFromFallbacks", "isMainModel", "setFallback", "slot", "", "configId", "setMainFallback", ProviderStore.USE_GROUP, "Lcom/wangzan101/mika/core/model/ModelGroup;", "id", "groupFor", "groupUsable", "groupId", "saveGroup", "deleteGroup", "ensureConfig", "usableGroupIds", "", "repairGroupRoles", "setReasoningEffort", "effort", "setModelContext", "settings", "Lcom/wangzan101/mika/settings/ModelContextSettings;", "setModelServiceTier", "tier", "Lcom/wangzan101/mika/core/model/OpenAiServiceTier;", "setDailyTokenBudget", "limit", "", "(Lcom/wangzan101/mika/settings/ProviderStore;Ljava/lang/String;Ljava/lang/Long;)Z", "saveProviderSettings", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Provider;", "setModelVision", "sees", "saveRoleSelection", "providers", "", "configs", "Lcom/wangzan101/mika/settings/ProviderConfig;", "roles", "Lcom/wangzan101/mika/settings/RoleChoices;", "groups", "setVisionGroundingVerified", "verified", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderRoleOpsKt {

    /* JADX INFO: compiled from: ProviderRoleOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModelRole.values().length];
            try {
                iArr[ModelRole.Main.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ModelRole.Vision.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ModelRole.Light.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean choose(ProviderStore providerStore, ModelRole role, RoleChoice choice) {
        ProviderConfig providerConfigConfigById;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(choice, "choice");
        synchronized (providerStore) {
            if ((choice instanceof RoleChoice.Model) && ((providerConfigConfigById = ProviderModelFactoryKt.configById(providerStore, ((RoleChoice.Model) choice).getConfigId())) == null || !providerStore.canUseForChat$app_release(providerConfigConfigById))) {
                return false;
            }
            if ((choice instanceof RoleChoice.Group) && !groupUsable(providerStore, ((RoleChoice.Group) choice).getGroupId(), role)) {
                return false;
            }
            RoleChoices roleChoicesWith = providerStore.get_roles$app_release().getValue().with(role, choice);
            if (roleChoicesWith == null) {
                return false;
            }
            if (choice instanceof RoleChoice.Model) {
                MutableStateFlow<List<ProviderConfig>> mutableStateFlow = providerStore.get_configs$app_release();
                List<ProviderConfig> value = providerStore.get_configs$app_release().getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
                for (ProviderConfig providerConfigCopy$default : value) {
                    if (Intrinsics.areEqual(providerConfigCopy$default.getId(), ((RoleChoice.Model) choice).getConfigId()) && role == ModelRole.Main) {
                        Capabilities capabilities = providerConfigCopy$default.getCapabilities();
                        providerConfigCopy$default = ProviderConfig.copy$default(providerConfigCopy$default, null, null, null, null, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : true, (255 & 2) != 0 ? capabilities.vision : false, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null), null, null, 111, null);
                    }
                    arrayList.add(providerConfigCopy$default);
                }
                mutableStateFlow.setValue(arrayList);
            }
            providerStore.get_roles$app_release().setValue(roleChoicesWith);
            dropMainFromFallbacks(providerStore);
            ProviderPersistenceKt.prune(providerStore);
            ProviderPersistenceKt.writeConfig(providerStore);
            return true;
        }
    }

    public static final String ensureConfigId(ProviderStore providerStore, String providerId, String model, Capabilities caps) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(caps, "caps");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(providerId);
            if (provider == null) {
                return null;
            }
            String string = StringsKt.trim((CharSequence) model).toString();
            if (string.length() == 0) {
                return null;
            }
            Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ProviderConfig providerConfig = (ProviderConfig) next;
                if (Intrinsics.areEqual(providerConfig.getProviderId(), provider.getId()) && Intrinsics.areEqual(providerConfig.getModel(), string)) {
                    break;
                }
            }
            ProviderConfig providerConfig2 = (ProviderConfig) next;
            if (providerConfig2 != null) {
                if (!providerConfig2.getCapabilities().getToolCalls()) {
                    MutableStateFlow<List<ProviderConfig>> mutableStateFlow = providerStore.get_configs$app_release();
                    List<ProviderConfig> value = providerStore.get_configs$app_release().getValue();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
                    for (ProviderConfig providerConfigCopy$default : value) {
                        if (Intrinsics.areEqual(providerConfigCopy$default.getId(), providerConfig2.getId())) {
                            Capabilities capabilities = providerConfigCopy$default.getCapabilities();
                            providerConfigCopy$default = ProviderConfig.copy$default(providerConfigCopy$default, null, null, null, null, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : true, (255 & 2) != 0 ? capabilities.vision : false, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : false, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null), null, null, 111, null);
                        }
                        arrayList.add(providerConfigCopy$default);
                    }
                    mutableStateFlow.setValue(arrayList);
                    ProviderPersistenceKt.writeConfig(providerStore);
                }
                return providerConfig2.getId();
            }
            String strInvoke = providerStore.getNewId$app_release().invoke();
            ProviderConnectionsKt.save(providerStore, new ProviderConfig(strInvoke, provider.getKind(), provider.getBaseUrl(), string, caps.copy((255 & 1) != 0 ? caps.toolCalls : true, (255 & 2) != 0 ? caps.vision : false, (255 & 4) != 0 ? caps.contextTokens : 0, (255 & 8) != 0 ? caps.reasoning : false, (255 & 16) != 0 ? caps.groundingVerified : false, (255 & 32) != 0 ? caps.promptCaching : null, (255 & 64) != 0 ? caps.maxImages : 0, (255 & 128) != 0 ? caps.compactionTriggerTokens : null, (255 & 256) != 0 ? caps.compactionEveryRounds : null), provider.getName(), provider.getId()), null);
            return strInvoke;
        }
    }

    public static final void dropRoleFromFallbacks(ProviderStore providerStore, ModelRole role) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        String strResolve = providerStore.get_roles$app_release().getValue().resolve(role);
        if (strResolve == null) {
            return;
        }
        List<String> listFallbacks = providerStore.get_roles$app_release().getValue().fallbacks(role);
        if (listFallbacks.contains(strResolve)) {
            MutableStateFlow<RoleChoices> mutableStateFlow = providerStore.get_roles$app_release();
            RoleChoices value = providerStore.get_roles$app_release().getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFallbacks) {
                if (!Intrinsics.areEqual((String) obj, strResolve)) {
                    arrayList.add(obj);
                }
            }
            mutableStateFlow.setValue(value.withFallbacks(role, arrayList));
        }
    }

    public static final void dropMainFromFallbacks(ProviderStore providerStore) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        dropRoleFromFallbacks(providerStore, ModelRole.Main);
    }

    public static final boolean isMainModel(ProviderStore providerStore, String providerId, String model) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        ProviderConfig providerConfigConfigFor = ProviderModelFactoryKt.configFor(providerStore, ModelRole.Main);
        return providerConfigConfigFor != null && Intrinsics.areEqual(providerConfigConfigFor.getProviderId(), providerId) && Intrinsics.areEqual(providerConfigConfigFor.getModel(), model);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e A[Catch: all -> 0x00dc, TRY_ENTER, TryCatch #0 {, blocks: (B:11:0x0017, B:13:0x001d, B:18:0x0026, B:21:0x0038, B:23:0x0041, B:44:0x00b2, B:48:0x00ba, B:27:0x004e, B:29:0x0054, B:30:0x0062, B:32:0x0068, B:34:0x0075, B:35:0x0079, B:37:0x0090, B:39:0x0099, B:41:0x00a5, B:43:0x00ab), top: B:58:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 A[Catch: all -> 0x00dc, TryCatch #0 {, blocks: (B:11:0x0017, B:13:0x001d, B:18:0x0026, B:21:0x0038, B:23:0x0041, B:44:0x00b2, B:48:0x00ba, B:27:0x004e, B:29:0x0054, B:30:0x0062, B:32:0x0068, B:34:0x0075, B:35:0x0079, B:37:0x0090, B:39:0x0099, B:41:0x00a5, B:43:0x00ab), top: B:58:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0068 A[Catch: all -> 0x00dc, TryCatch #0 {, blocks: (B:11:0x0017, B:13:0x001d, B:18:0x0026, B:21:0x0038, B:23:0x0041, B:44:0x00b2, B:48:0x00ba, B:27:0x004e, B:29:0x0054, B:30:0x0062, B:32:0x0068, B:34:0x0075, B:35:0x0079, B:37:0x0090, B:39:0x0099, B:41:0x00a5, B:43:0x00ab), top: B:58:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ab A[Catch: all -> 0x00dc, TryCatch #0 {, blocks: (B:11:0x0017, B:13:0x001d, B:18:0x0026, B:21:0x0038, B:23:0x0041, B:44:0x00b2, B:48:0x00ba, B:27:0x004e, B:29:0x0054, B:30:0x0062, B:32:0x0068, B:34:0x0075, B:35:0x0079, B:37:0x0090, B:39:0x0099, B:41:0x00a5, B:43:0x00ab), top: B:58:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba A[Catch: all -> 0x00dc, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:11:0x0017, B:13:0x001d, B:18:0x0026, B:21:0x0038, B:23:0x0041, B:44:0x00b2, B:48:0x00ba, B:27:0x004e, B:29:0x0054, B:30:0x0062, B:32:0x0068, B:34:0x0075, B:35:0x0079, B:37:0x0090, B:39:0x0099, B:41:0x00a5, B:43:0x00ab), top: B:58:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00da A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:60:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0062 A[SYNTHETIC] */
    public static final boolean setFallback(ProviderStore providerStore, ModelRole role, int i, String str) {
        List<String> listFallbacks;
        List<String> listPlus;
        List<String> mutableList;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        synchronized (providerStore) {
            if (i < 0 || i >= 8) {
                return false;
            }
            if (str != null) {
                ProviderConfig providerConfigConfigById = ProviderModelFactoryKt.configById(providerStore, str);
                if (providerConfigConfigById == null || !providerStore.canUseForChat$app_release(providerConfigConfigById)) {
                    return false;
                }
                listFallbacks = providerStore.get_roles$app_release().getValue().fallbacks(role);
                if (str == null) {
                    if (i >= 0 || i >= listFallbacks.size()) {
                        return true;
                    }
                    listPlus = CollectionsKt.toMutableList((Collection) listFallbacks);
                    listPlus.remove(i);
                } else {
                    if (listFallbacks.contains(str)) {
                        if (i < 0 && i < listFallbacks.size()) {
                            mutableList = CollectionsKt.toMutableList((Collection) listFallbacks);
                            mutableList.set(i, str);
                        } else {
                            if (listFallbacks.size() < 8) {
                                return false;
                            }
                            listPlus = CollectionsKt.plus((Collection<? extends String>) listFallbacks, str);
                        }
                    } else {
                        arrayList = new ArrayList();
                        for (Object obj : listFallbacks) {
                            if (!Intrinsics.areEqual((String) obj, str)) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = arrayList;
                        mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
                        mutableList.add(Math.min(i, arrayList2.size()), str);
                    }
                    listPlus = mutableList;
                }
                if (Intrinsics.areEqual(listPlus, listFallbacks)) {
                    return true;
                }
                providerStore.get_roles$app_release().setValue(providerStore.get_roles$app_release().getValue().withFallbacks(role, listPlus));
                dropRoleFromFallbacks(providerStore, role);
                ProviderPersistenceKt.prune(providerStore);
                ProviderPersistenceKt.writeConfig(providerStore);
                return true;
            }
            listFallbacks = providerStore.get_roles$app_release().getValue().fallbacks(role);
            if (str == null) {
                if (i >= 0) {
                }
                return true;
            }
            if (listFallbacks.contains(str)) {
                if (i < 0) {
                }
                if (listFallbacks.size() < 8) {
                    return false;
                }
                listPlus = CollectionsKt.plus((Collection<? extends String>) listFallbacks, str);
            } else {
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (!Intrinsics.areEqual((String) obj, str)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList3 = arrayList;
                mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
                mutableList.add(Math.min(i, arrayList3.size()), str);
            }
            listPlus = mutableList;
            if (Intrinsics.areEqual(listPlus, listFallbacks)) {
                return true;
            }
            providerStore.get_roles$app_release().setValue(providerStore.get_roles$app_release().getValue().withFallbacks(role, listPlus));
            dropRoleFromFallbacks(providerStore, role);
            ProviderPersistenceKt.prune(providerStore);
            ProviderPersistenceKt.writeConfig(providerStore);
            return true;
            throw th;
        }
    }

    public static final boolean setMainFallback(ProviderStore providerStore, int i, String str) {
        boolean fallback;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        synchronized (providerStore) {
            fallback = setFallback(providerStore, ModelRole.Main, i, str);
        }
        return fallback;
    }

    public static final ModelGroup group(ProviderStore providerStore, String id) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = providerStore.get_groups$app_release().getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((ModelGroup) next).getId(), id)) {
                return (ModelGroup) next;
            }
        }
        next = null;
        return (ModelGroup) next;
    }

    public static final ModelGroup groupFor(ProviderStore providerStore, ModelRole role) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        String strResolveGroup = providerStore.get_roles$app_release().getValue().resolveGroup(role);
        if (strResolveGroup != null) {
            return group(providerStore, strResolveGroup);
        }
        return null;
    }

    public static final boolean groupUsable(final ProviderStore providerStore, String groupId, ModelRole role) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(role, "role");
        ModelGroup modelGroupGroup = group(providerStore, groupId);
        return modelGroupGroup != null && modelGroupGroup.usableFor(role, new Function1() { // from class: com.wangzan101.mika.settings.ProviderRoleOpsKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRoleOpsKt.groupUsable$lambda$15(providerStore, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Capabilities groupUsable$lambda$15(ProviderStore providerStore, String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), id));
        ProviderConfig providerConfig = (ProviderConfig) next;
        if (providerConfig != null) {
            return providerConfig.getCapabilities();
        }
        return null;
    }

    public static final boolean groupUsable(final ProviderStore providerStore, ModelGroup group, ModelRole role) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(role, "role");
        return group.usableFor(role, new Function1() { // from class: com.wangzan101.mika.settings.ProviderRoleOpsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderRoleOpsKt.groupUsable$lambda$17(providerStore, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Capabilities groupUsable$lambda$17(ProviderStore providerStore, String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), id));
        ProviderConfig providerConfig = (ProviderConfig) next;
        if (providerConfig != null) {
            return providerConfig.getCapabilities();
        }
        return null;
    }

    public static final boolean saveGroup(final ProviderStore providerStore, ModelGroup group) {
        HashSet hashSet;
        ProviderConfig providerConfigConfigById;
        List<ModelGroup> listPlus;
        List<GroupMember> members;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(group, "group");
        synchronized (providerStore) {
            List<GroupMember> members2 = group.getMembers();
            int i = 0;
            if (!(members2 instanceof Collection) || !members2.isEmpty()) {
                for (GroupMember groupMember : members2) {
                    List<ProviderConfig> value = providerStore.get_configs$app_release().getValue();
                    if (!(value instanceof Collection) || !value.isEmpty()) {
                        Iterator<T> it = value.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (!Intrinsics.areEqual(((ProviderConfig) it.next()).getId(), groupMember.getConfigId()));
                    }
                    return false;
                }
            }
            ModelGroup modelGroupGroup = group(providerStore, group.getId());
            if (modelGroupGroup == null || (members = modelGroupGroup.getMembers()) == null) {
                hashSet = null;
            } else {
                HashSet hashSet2 = new HashSet();
                Iterator<T> it2 = members.iterator();
                while (it2.hasNext()) {
                    hashSet2.add(((GroupMember) it2.next()).getConfigId());
                }
                hashSet = hashSet2;
            }
            HashSet hashSetEmptySet = hashSet;
            if (hashSetEmptySet == null) {
                hashSetEmptySet = SetsKt.emptySet();
            }
            List<GroupMember> members3 = group.getMembers();
            if (!(members3 instanceof Collection) || !members3.isEmpty()) {
                for (GroupMember groupMember2 : members3) {
                    if (!hashSetEmptySet.contains(groupMember2.getConfigId()) && ((providerConfigConfigById = ProviderModelFactoryKt.configById(providerStore, groupMember2.getConfigId())) == null || !providerStore.canUseForChat$app_release(providerConfigConfigById))) {
                        return false;
                    }
                }
            }
            EnumEntries<ModelRole> entries = ModelRole.getEntries();
            ArrayList arrayList = new ArrayList();
            for (ModelRole modelRole : entries) {
                RoleChoice roleChoice = providerStore.get_roles$app_release().getValue().get(modelRole);
                RoleChoice.Group group2 = roleChoice instanceof RoleChoice.Group ? (RoleChoice.Group) roleChoice : null;
                if (Intrinsics.areEqual(group2 != null ? group2.getGroupId() : null, group.getId())) {
                    arrayList.add(modelRole);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    if (!group.usableFor((ModelRole) it3.next(), new Function1() { // from class: com.wangzan101.mika.settings.ProviderRoleOpsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProviderRoleOpsKt.saveGroup$lambda$29$lambda$25$lambda$24(providerStore, (String) obj);
                        }
                    })) {
                        return false;
                    }
                }
            }
            Iterator<ModelGroup> it4 = providerStore.get_groups$app_release().getValue().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    i = -1;
                    break;
                }
                if (Intrinsics.areEqual(it4.next().getId(), group.getId())) {
                    break;
                }
                i++;
            }
            MutableStateFlow<List<ModelGroup>> mutableStateFlow = providerStore.get_groups$app_release();
            if (i >= 0) {
                listPlus = CollectionsKt.toMutableList((Collection) providerStore.get_groups$app_release().getValue());
                listPlus.set(i, group);
            } else {
                listPlus = CollectionsKt.plus((Collection<? extends ModelGroup>) providerStore.get_groups$app_release().getValue(), group);
            }
            mutableStateFlow.setValue(listPlus);
            repairGroupRoles(providerStore);
            MutableStateFlow<RoleChoices> mutableStateFlow2 = providerStore.get_roles$app_release();
            RoleChoices value2 = providerStore.get_roles$app_release().getValue();
            List<ProviderConfig> value3 = providerStore.get_configs$app_release().getValue();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value3, 10));
            Iterator<T> it5 = value3.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((ProviderConfig) it5.next()).getId());
            }
            mutableStateFlow2.setValue(value2.keepOnly(CollectionsKt.toSet(arrayList3), usableGroupIds(providerStore)));
            ProviderPersistenceKt.prune(providerStore);
            ProviderPersistenceKt.writeConfig(providerStore);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Capabilities saveGroup$lambda$29$lambda$25$lambda$24(ProviderStore providerStore, String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), id));
        ProviderConfig providerConfig = (ProviderConfig) next;
        if (providerConfig != null) {
            return providerConfig.getCapabilities();
        }
        return null;
    }

    public static final void deleteGroup(ProviderStore providerStore, String groupId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        synchronized (providerStore) {
            MutableStateFlow<List<ModelGroup>> mutableStateFlow = providerStore.get_groups$app_release();
            List<ModelGroup> value = providerStore.get_groups$app_release().getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (!Intrinsics.areEqual(((ModelGroup) obj).getId(), groupId)) {
                    arrayList.add(obj);
                }
            }
            mutableStateFlow.setValue(arrayList);
            MutableStateFlow<RoleChoices> mutableStateFlow2 = providerStore.get_roles$app_release();
            RoleChoices value2 = providerStore.get_roles$app_release().getValue();
            List<ProviderConfig> value3 = providerStore.get_configs$app_release().getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value3, 10));
            Iterator<T> it = value3.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ProviderConfig) it.next()).getId());
            }
            mutableStateFlow2.setValue(value2.keepOnly(CollectionsKt.toSet(arrayList2), usableGroupIds(providerStore)));
            ProviderPersistenceKt.prune(providerStore);
            ProviderPersistenceKt.writeConfig(providerStore);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final String ensureConfig(ProviderStore providerStore, String providerId, String model, Capabilities caps) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(caps, "caps");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(providerId);
            if (provider == null) {
                return null;
            }
            if (StringsKt.isBlank(model)) {
                return null;
            }
            Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ProviderConfig providerConfig = (ProviderConfig) next;
                if (Intrinsics.areEqual(providerConfig.getProviderId(), provider.getId()) && Intrinsics.areEqual(providerConfig.getModel(), model)) {
                    break;
                }
            }
            ProviderConfig providerConfig2 = (ProviderConfig) next;
            if (providerConfig2 != null) {
                return providerConfig2.getId();
            }
            String strInvoke = providerStore.getNewId$app_release().invoke();
            ProviderConnectionsKt.save(providerStore, new ProviderConfig(strInvoke, provider.getKind(), provider.getBaseUrl(), model, caps, provider.getName(), provider.getId()), null);
            return strInvoke;
        }
    }

    public static final Set<String> usableGroupIds(ProviderStore providerStore) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        List<ModelGroup> value = providerStore.get_groups$app_release().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            List<GroupMember> enabledMembers = ((ModelGroup) obj).getEnabledMembers();
            if (!(enabledMembers instanceof Collection) || !enabledMembers.isEmpty()) {
                for (GroupMember groupMember : enabledMembers) {
                    List<ProviderConfig> value2 = providerStore.get_configs$app_release().getValue();
                    if (!(value2 instanceof Collection) || !value2.isEmpty()) {
                        Iterator<T> it = value2.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((ProviderConfig) it.next()).getId(), groupMember.getConfigId())) {
                                arrayList.add(obj);
                                break;
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ModelGroup) it2.next()).getId());
        }
        return CollectionsKt.toSet(arrayList3);
    }

    public static final void repairGroupRoles(ProviderStore providerStore) {
        ModelRole next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        RoleChoices value = providerStore.get_roles$app_release().getValue();
        Iterator<ModelRole> it = ModelRole.getEntries().iterator();
        while (true) {
            RoleChoices roleChoices = value;
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    RoleChoice roleChoice = roleChoices.get(next);
                    if (!(roleChoice instanceof RoleChoice.Group) || groupUsable(providerStore, ((RoleChoice.Group) roleChoice).getGroupId(), next)) {
                    }
                } else {
                    providerStore.get_roles$app_release().setValue(roleChoices);
                    return;
                }
            }
            int i = WhenMappings.$EnumSwitchMapping$0[next.ordinal()];
            if (i == 1) {
                value = RoleChoices.copy$default(roleChoices, null, null, null, null, null, null, null, null, 252, null);
            } else if (i == 2) {
                value = RoleChoices.copy$default(roleChoices, null, null, RoleChoice.Off.INSTANCE, null, null, null, null, null, 251, null);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                value = RoleChoices.copy$default(roleChoices, null, null, null, RoleChoice.SameAsMain.INSTANCE, null, null, null, null, 247, null);
            }
        }
    }

    public static final boolean setReasoningEffort(ProviderStore providerStore, ModelRole role, String str) {
        ArrayList arrayListListOfNotNull;
        List<GroupMember> enabledMembers;
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(role, "role");
        synchronized (providerStore) {
            if (!(providerStore.get_roles$app_release().getValue().get(role) instanceof RoleChoice.Model) && !(providerStore.get_roles$app_release().getValue().get(role) instanceof RoleChoice.Group)) {
                return false;
            }
            ModelGroup modelGroupGroupFor = groupFor(providerStore, role);
            if (modelGroupGroupFor == null || (enabledMembers = modelGroupGroupFor.getEnabledMembers()) == null) {
                arrayListListOfNotNull = CollectionsKt.listOfNotNull(ProviderModelFactoryKt.configFor(providerStore, role));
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
                arrayListListOfNotNull = arrayList;
            }
            if (arrayListListOfNotNull.isEmpty()) {
                return false;
            }
            if (str != null) {
                List list = arrayListListOfNotNull;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            ProviderConfig providerConfig2 = (ProviderConfig) it2.next();
                            ReasoningOptions reasoningOptionsOf = ReasoningOptions.INSTANCE.of(providerConfig2, ProviderServicesKt.listedOf(providerStore, providerConfig2));
                            if (reasoningOptionsOf != null && reasoningOptionsOf.getLevels().contains(str)) {
                                break;
                            }
                        }
                    }
                }
                return false;
            }
            providerStore.get_roles$app_release().setValue(RoleChoices.copy$default(providerStore.get_roles$app_release().getValue(), null, null, null, null, null, null, null, str == null ? MapsKt.minus(providerStore.get_roles$app_release().getValue().getReasoningEfforts(), role) : MapsKt.plus(providerStore.get_roles$app_release().getValue().getReasoningEfforts(), TuplesKt.to(role, str)), 127, null));
            ProviderPersistenceKt.writeConfig(providerStore);
            return true;
        }
    }

    public static final boolean setModelContext(ProviderStore providerStore, String configId, ModelContextSettings settings) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(configId, "configId");
        Intrinsics.checkNotNullParameter(settings, "settings");
        synchronized (providerStore) {
            Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), configId));
            ProviderConfig providerConfig = (ProviderConfig) next;
            if (providerConfig == null) {
                return false;
            }
            Provider provider = providerStore.provider(providerConfig.getProviderId());
            if (provider == null) {
                return false;
            }
            if (settings.validFor(providerConfig.getCapabilities().getContextTokens())) {
                return saveProviderSettings(providerStore, provider.copy((32015 & 1) != 0 ? provider.id : null, (32015 & 2) != 0 ? provider.name : null, (32015 & 4) != 0 ? provider.kind : null, (32015 & 8) != 0 ? provider.baseUrl : null, (32015 & 16) != 0 ? provider.models : null, (32015 & 32) != 0 ? provider.sessionHeader : null, (32015 & 64) != 0 ? provider.verifiedModels : null, (32015 & 128) != 0 ? provider.typedModels : null, (32015 & 256) != 0 ? provider.signIn : null, (32015 & 512) != 0 ? provider.savedUntested : false, (32015 & 1024) != 0 ? provider.contextSettings : Intrinsics.areEqual(settings, new ModelContextSettings(null, null, null, 7, null)) ? MapsKt.minus(provider.getContextSettings(), providerConfig.getModel()) : MapsKt.plus(provider.getContextSettings(), TuplesKt.to(providerConfig.getModel(), settings)), (32015 & 2048) != 0 ? provider.visionOverrides : null, (32015 & 4096) != 0 ? provider.dailyTokenBudget : null, (32015 & 8192) != 0 ? provider.serviceTiers : null, (32015 & 16384) != 0 ? provider.ttsModels : null));
            }
            return false;
        }
    }

    public static final boolean setModelServiceTier(ProviderStore providerStore, String providerId, String model, OpenAiServiceTier openAiServiceTier) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(providerId);
            if (provider == null) {
                return false;
            }
            if (!StringsKt.isBlank(model) && Provider.supportsServiceTier$default(provider, model, null, 2, null)) {
                return saveProviderSettings(providerStore, provider.copy((32015 & 1) != 0 ? provider.id : null, (32015 & 2) != 0 ? provider.name : null, (32015 & 4) != 0 ? provider.kind : null, (32015 & 8) != 0 ? provider.baseUrl : null, (32015 & 16) != 0 ? provider.models : null, (32015 & 32) != 0 ? provider.sessionHeader : null, (32015 & 64) != 0 ? provider.verifiedModels : null, (32015 & 128) != 0 ? provider.typedModels : null, (32015 & 256) != 0 ? provider.signIn : null, (32015 & 512) != 0 ? provider.savedUntested : false, (32015 & 1024) != 0 ? provider.contextSettings : null, (32015 & 2048) != 0 ? provider.visionOverrides : null, (32015 & 4096) != 0 ? provider.dailyTokenBudget : null, (32015 & 8192) != 0 ? provider.serviceTiers : openAiServiceTier == null ? MapsKt.minus(provider.getServiceTiers(), model) : MapsKt.plus(provider.getServiceTiers(), TuplesKt.to(model, openAiServiceTier)), (32015 & 16384) != 0 ? provider.ttsModels : null));
            }
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    public static final boolean setDailyTokenBudget(ProviderStore providerStore, String providerId, Long l) {
        Provider provider;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        synchronized (providerStore) {
            if (l != null) {
                if (!TokenBudgetLimits.INSTANCE.valid(l.longValue())) {
                    return false;
                }
                provider = providerStore.provider(providerId);
                if (provider == null) {
                    return false;
                }
                return saveProviderSettings(providerStore, provider.copy((32015 & 1) != 0 ? provider.id : null, (32015 & 2) != 0 ? provider.name : null, (32015 & 4) != 0 ? provider.kind : null, (32015 & 8) != 0 ? provider.baseUrl : null, (32015 & 16) != 0 ? provider.models : null, (32015 & 32) != 0 ? provider.sessionHeader : null, (32015 & 64) != 0 ? provider.verifiedModels : null, (32015 & 128) != 0 ? provider.typedModels : null, (32015 & 256) != 0 ? provider.signIn : null, (32015 & 512) != 0 ? provider.savedUntested : false, (32015 & 1024) != 0 ? provider.contextSettings : null, (32015 & 2048) != 0 ? provider.visionOverrides : null, (32015 & 4096) != 0 ? provider.dailyTokenBudget : l, (32015 & 8192) != 0 ? provider.serviceTiers : null, (32015 & 16384) != 0 ? provider.ttsModels : null));
            }
            provider = providerStore.provider(providerId);
            if (provider == null) {
                return false;
            }
            return saveProviderSettings(providerStore, provider.copy((32015 & 1) != 0 ? provider.id : null, (32015 & 2) != 0 ? provider.name : null, (32015 & 4) != 0 ? provider.kind : null, (32015 & 8) != 0 ? provider.baseUrl : null, (32015 & 16) != 0 ? provider.models : null, (32015 & 32) != 0 ? provider.sessionHeader : null, (32015 & 64) != 0 ? provider.verifiedModels : null, (32015 & 128) != 0 ? provider.typedModels : null, (32015 & 256) != 0 ? provider.signIn : null, (32015 & 512) != 0 ? provider.savedUntested : false, (32015 & 1024) != 0 ? provider.contextSettings : null, (32015 & 2048) != 0 ? provider.visionOverrides : null, (32015 & 4096) != 0 ? provider.dailyTokenBudget : l, (32015 & 8192) != 0 ? provider.serviceTiers : null, (32015 & 16384) != 0 ? provider.ttsModels : null));
            throw th;
        }
    }

    public static final boolean saveProviderSettings(ProviderStore providerStore, Provider p) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(p, "p");
        List<Provider> value = providerStore.get_providers$app_release().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        for (Provider provider : value) {
            if (Intrinsics.areEqual(provider.getId(), p.getId())) {
                provider = p;
            }
            arrayList.add(provider);
        }
        ArrayList arrayList2 = arrayList;
        try {
            ProviderPersistenceKt.writeAtomically(providerStore, providerStore.getConfigFile(), ProviderPersistenceKt.configJson$default(providerStore, arrayList2, null, null, null, 14, null));
            providerStore.get_providers$app_release().setValue(arrayList2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final boolean setModelVision(ProviderStore providerStore, String providerId, String str, boolean z) {
        ArrayList arrayList;
        String model = str;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(providerId);
            if (provider == null) {
                return false;
            }
            MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
            List<Provider> value = providerStore.get_providers$app_release().getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (Provider providerCopy : value) {
                if (Intrinsics.areEqual(providerCopy.getId(), provider.getId())) {
                    providerCopy = provider.copy((32015 & 1) != 0 ? provider.id : null, (32015 & 2) != 0 ? provider.name : null, (32015 & 4) != 0 ? provider.kind : null, (32015 & 8) != 0 ? provider.baseUrl : null, (32015 & 16) != 0 ? provider.models : null, (32015 & 32) != 0 ? provider.sessionHeader : null, (32015 & 64) != 0 ? provider.verifiedModels : null, (32015 & 128) != 0 ? provider.typedModels : null, (32015 & 256) != 0 ? provider.signIn : null, (32015 & 512) != 0 ? provider.savedUntested : false, (32015 & 1024) != 0 ? provider.contextSettings : null, (32015 & 2048) != 0 ? provider.visionOverrides : MapsKt.plus(provider.getVisionOverrides(), TuplesKt.to(model, Boolean.valueOf(z))), (32015 & 4096) != 0 ? provider.dailyTokenBudget : null, (32015 & 8192) != 0 ? provider.serviceTiers : null, (32015 & 16384) != 0 ? provider.ttsModels : null);
                    arrayList = arrayList2;
                } else {
                    arrayList = arrayList2;
                }
                arrayList.add(providerCopy);
                mutableStateFlow = mutableStateFlow;
                arrayList2 = arrayList;
                model = str;
            }
            mutableStateFlow.setValue(arrayList2);
            ProviderPersistenceKt.writeConfig(providerStore);
            return true;
        }
    }

    public static /* synthetic */ boolean saveRoleSelection$default(ProviderStore providerStore, List list, List list2, RoleChoices roleChoices, List list3, int i, Object obj) {
        if ((i & 8) != 0) {
            list3 = providerStore.get_groups$app_release().getValue();
        }
        return saveRoleSelection(providerStore, list, list2, roleChoices, list3);
    }

    public static final boolean saveRoleSelection(ProviderStore providerStore, List<Provider> providers, List<ProviderConfig> configs, RoleChoices roles, List<ModelGroup> groups) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(configs, "configs");
        Intrinsics.checkNotNullParameter(roles, "roles");
        Intrinsics.checkNotNullParameter(groups, "groups");
        try {
            ProviderPersistenceKt.writeAtomically(providerStore, providerStore.getConfigFile(), ProviderPersistenceKt.configJson(providerStore, providers, configs, roles, groups));
            providerStore.get_providers$app_release().setValue(providers);
            providerStore.get_configs$app_release().setValue(configs);
            providerStore.get_groups$app_release().setValue(groups);
            providerStore.get_roles$app_release().setValue(roles);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public static final void setVisionGroundingVerified(ProviderStore providerStore, boolean z) {
        List<GroupMember> enabledMembers;
        Set set;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        synchronized (providerStore) {
            String strResolveConfig = providerStore.get_roles$app_release().getValue().resolveConfig(ModelRole.Vision);
            if (strResolveConfig == null || (set = SetsKt.setOf(strResolveConfig)) == null) {
                ModelGroup modelGroupGroupFor = groupFor(providerStore, ModelRole.Vision);
                if (modelGroupGroupFor == null || (enabledMembers = modelGroupGroupFor.getEnabledMembers()) == null) {
                    return;
                }
                List<GroupMember> list = enabledMembers;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GroupMember) it.next()).getConfigId());
                }
                set = CollectionsKt.toSet(arrayList);
            }
            MutableStateFlow<List<ProviderConfig>> mutableStateFlow = providerStore.get_configs$app_release();
            List<ProviderConfig> value = providerStore.get_configs$app_release().getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (ProviderConfig providerConfigCopy$default : value) {
                if (set.contains(providerConfigCopy$default.getId())) {
                    Capabilities capabilities = providerConfigCopy$default.getCapabilities();
                    providerConfigCopy$default = ProviderConfig.copy$default(providerConfigCopy$default, null, null, null, null, capabilities.copy((255 & 1) != 0 ? capabilities.toolCalls : false, (255 & 2) != 0 ? capabilities.vision : false, (255 & 4) != 0 ? capabilities.contextTokens : 0, (255 & 8) != 0 ? capabilities.reasoning : false, (255 & 16) != 0 ? capabilities.groundingVerified : z, (255 & 32) != 0 ? capabilities.promptCaching : null, (255 & 64) != 0 ? capabilities.maxImages : 0, (255 & 128) != 0 ? capabilities.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities.compactionEveryRounds : null), null, null, 111, null);
                }
                arrayList2.add(providerConfigCopy$default);
            }
            mutableStateFlow.setValue(arrayList2);
            ProviderPersistenceKt.writeConfig(providerStore);
            Unit unit = Unit.INSTANCE;
        }
    }
}
