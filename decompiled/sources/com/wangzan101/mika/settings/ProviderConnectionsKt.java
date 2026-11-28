package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.GroupMember;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ProviderConnections.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a|\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u001a \u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u001a\u001a\u0010\u0019\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006\u001a\u001a\u0010\u001b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006\u001a\u0012\u0010\u001c\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0006\u001a0\u0010\u001d\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0000¨\u0006\u001e"}, d2 = {"save", "", "Lcom/wangzan101/mika/settings/ProviderStore;", "cfg", "Lcom/wangzan101/mika/settings/ProviderConfig;", VoiceVendors.F_API_KEY, "", "connect", "Lcom/wangzan101/mika/settings/Provider;", "name", "kind", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "baseUrl", "models", "", "Lcom/wangzan101/mika/core/model/ListedModel;", "sessionHeader", "verified", "", "signIn", "typed", "untested", "", "rememberModels", "providerId", "markVerified", ProviderStore.USE_MODEL, "markTyped", "removeProvider", "findOrAddProvider", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderConnectionsKt {
    public static final void save(ProviderStore providerStore, ProviderConfig cfg, String str) {
        List<ProviderConfig> listPlus;
        ProviderConfig providerConfig;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(cfg.getProviderId());
            if (provider == null) {
                provider = findOrAddProvider$default(providerStore, ProviderConnection.INSTANCE.displayName(cfg), cfg.getKind(), cfg.getBaseUrl(), null, 8, null);
            }
            ProviderConfig providerConfigCopy$default = ProviderConfig.copy$default(cfg, null, provider.getKind(), provider.getBaseUrl(), null, null, provider.getName(), provider.getId(), 25, null);
            List<ProviderConfig> value = providerStore.get_configs$app_release().getValue();
            Iterator<ProviderConfig> it = value.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it.next().getId(), cfg.getId())) {
                    break;
                } else {
                    i++;
                }
            }
            if (providerStore.get_roles$app_release().getValue().getReferenced().contains(providerConfigCopy$default.getId()) && !providerStore.canUseForChat$app_release(providerConfigCopy$default) && ((providerConfig = (ProviderConfig) CollectionsKt.getOrNull(value, i)) == null || !Intrinsics.areEqual(providerConfig.getProviderId(), provider.getId()) || !Intrinsics.areEqual(providerConfig.getModel(), providerConfigCopy$default.getModel()))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            MutableStateFlow<List<ProviderConfig>> mutableStateFlow = providerStore.get_configs$app_release();
            if (i >= 0) {
                listPlus = CollectionsKt.toMutableList((Collection) value);
                listPlus.set(i, providerConfigCopy$default);
            } else {
                listPlus = CollectionsKt.plus((Collection<? extends ProviderConfig>) value, providerConfigCopy$default);
            }
            mutableStateFlow.setValue(listPlus);
            if (str != null) {
                ProviderKeysKt.setKey(providerStore, provider.getId(), str);
            }
            ProviderPersistenceKt.writeConfig(providerStore);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Provider connect$default(ProviderStore providerStore, String str, ProviderConfig.Kind kind, String str2, String str3, List list, String str4, Set set, String str5, Set set2, boolean z, int i, Object obj) {
        String sessionHeader;
        if ((i & 32) != 0) {
            ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(str2);
            sessionHeader = providerPresetForBaseUrl != null ? providerPresetForBaseUrl.getSessionHeader() : null;
        } else {
            sessionHeader = str4;
        }
        return connect(providerStore, str, kind, str2, str3, list, sessionHeader, (i & 64) != 0 ? SetsKt.emptySet() : set, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? SetsKt.emptySet() : set2, (i & 512) != 0 ? false : z);
    }

    public static final Provider connect(ProviderStore providerStore, String name, ProviderConfig.Kind kind, String baseUrl, String str, List<ListedModel> models, String str2, Set<String> verified, String str3, Set<String> typed, boolean z) {
        Provider providerCopy;
        List<ListedModel> models2;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(verified, "verified");
        Intrinsics.checkNotNullParameter(typed, "typed");
        synchronized (providerStore) {
            Provider providerFindOrAddProvider = findOrAddProvider(providerStore, name, kind, baseUrl, str3);
            List<ListedModel> list = (z && models.isEmpty() && (models2 = providerFindOrAddProvider.getModels()) != null) ? models2 : models;
            providerCopy = providerFindOrAddProvider.copy((32015 & 1) != 0 ? providerFindOrAddProvider.id : null, (32015 & 2) != 0 ? providerFindOrAddProvider.name : null, (32015 & 4) != 0 ? providerFindOrAddProvider.kind : null, (32015 & 8) != 0 ? providerFindOrAddProvider.baseUrl : null, (32015 & 16) != 0 ? providerFindOrAddProvider.models : list, (32015 & 32) != 0 ? providerFindOrAddProvider.sessionHeader : str2, (32015 & 64) != 0 ? providerFindOrAddProvider.verifiedModels : SetsKt.plus((Set) providerFindOrAddProvider.getVerifiedModels(), (Iterable) verified), (32015 & 128) != 0 ? providerFindOrAddProvider.typedModels : SetsKt.plus((Set) providerFindOrAddProvider.getTypedModels(), (Iterable) typed), (32015 & 256) != 0 ? providerFindOrAddProvider.signIn : null, (32015 & 512) != 0 ? providerFindOrAddProvider.savedUntested : z && verified.isEmpty() && providerFindOrAddProvider.getVerifiedModels().isEmpty() && list.isEmpty(), (32015 & 1024) != 0 ? providerFindOrAddProvider.contextSettings : null, (32015 & 2048) != 0 ? providerFindOrAddProvider.visionOverrides : null, (32015 & 4096) != 0 ? providerFindOrAddProvider.dailyTokenBudget : null, (32015 & 8192) != 0 ? providerFindOrAddProvider.serviceTiers : null, (32015 & 16384) != 0 ? providerFindOrAddProvider.ttsModels : null);
            MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
            List<Provider> value = providerStore.get_providers$app_release().getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (Provider provider : value) {
                if (Intrinsics.areEqual(provider.getId(), providerCopy.getId())) {
                    provider = providerCopy;
                }
                arrayList.add(provider);
            }
            mutableStateFlow.setValue(arrayList);
            ProviderPersistenceKt.repairUnavailableReasoningEfforts(providerStore);
            if (str != null) {
                ProviderKeysKt.setKey(providerStore, providerCopy.getId(), str);
            }
            ProviderPersistenceKt.writeConfig(providerStore);
        }
        return providerCopy;
    }

    public static final void rememberModels(ProviderStore providerStore, String providerId, List<ListedModel> models) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(models, "models");
        synchronized (providerStore) {
            if (providerStore.provider(providerId) == null) {
                return;
            }
            MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
            List<Provider> value = providerStore.get_providers$app_release().getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (Provider providerCopy : value) {
                if (Intrinsics.areEqual(providerCopy.getId(), providerId)) {
                    providerCopy = providerCopy.copy((32015 & 1) != 0 ? providerCopy.id : null, (32015 & 2) != 0 ? providerCopy.name : null, (32015 & 4) != 0 ? providerCopy.kind : null, (32015 & 8) != 0 ? providerCopy.baseUrl : null, (32015 & 16) != 0 ? providerCopy.models : models, (32015 & 32) != 0 ? providerCopy.sessionHeader : null, (32015 & 64) != 0 ? providerCopy.verifiedModels : null, (32015 & 128) != 0 ? providerCopy.typedModels : null, (32015 & 256) != 0 ? providerCopy.signIn : null, (32015 & 512) != 0 ? providerCopy.savedUntested : false, (32015 & 1024) != 0 ? providerCopy.contextSettings : null, (32015 & 2048) != 0 ? providerCopy.visionOverrides : null, (32015 & 4096) != 0 ? providerCopy.dailyTokenBudget : null, (32015 & 8192) != 0 ? providerCopy.serviceTiers : null, (32015 & 16384) != 0 ? providerCopy.ttsModels : null);
                    arrayList = arrayList2;
                } else {
                    arrayList = arrayList2;
                }
                arrayList.add(providerCopy);
                arrayList2 = arrayList;
            }
            mutableStateFlow.setValue(arrayList2);
            ProviderPersistenceKt.repairUnavailableReasoningEfforts(providerStore);
            ProviderPersistenceKt.writeConfig(providerStore);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void markVerified(ProviderStore providerStore, String providerId, String model) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(providerId);
            if (provider == null) {
                return;
            }
            if (!provider.getVerifiedModels().contains(model) || provider.getSavedUntested()) {
                MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
                List<Provider> value = providerStore.get_providers$app_release().getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
                for (Provider providerCopy : value) {
                    if (Intrinsics.areEqual(providerCopy.getId(), providerId)) {
                        providerCopy = providerCopy.copy((32015 & 1) != 0 ? providerCopy.id : null, (32015 & 2) != 0 ? providerCopy.name : null, (32015 & 4) != 0 ? providerCopy.kind : null, (32015 & 8) != 0 ? providerCopy.baseUrl : null, (32015 & 16) != 0 ? providerCopy.models : null, (32015 & 32) != 0 ? providerCopy.sessionHeader : null, (32015 & 64) != 0 ? providerCopy.verifiedModels : SetsKt.plus(providerCopy.getVerifiedModels(), model), (32015 & 128) != 0 ? providerCopy.typedModels : null, (32015 & 256) != 0 ? providerCopy.signIn : null, (32015 & 512) != 0 ? providerCopy.savedUntested : false, (32015 & 1024) != 0 ? providerCopy.contextSettings : null, (32015 & 2048) != 0 ? providerCopy.visionOverrides : null, (32015 & 4096) != 0 ? providerCopy.dailyTokenBudget : null, (32015 & 8192) != 0 ? providerCopy.serviceTiers : null, (32015 & 16384) != 0 ? providerCopy.ttsModels : null);
                    }
                    arrayList.add(providerCopy);
                }
                mutableStateFlow.setValue(arrayList);
                ProviderPersistenceKt.writeConfig(providerStore);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static final void markTyped(ProviderStore providerStore, String providerId, String model) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(model, "model");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(providerId);
            if (provider == null) {
                return;
            }
            if (provider.getTypedModels().contains(model)) {
                return;
            }
            MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
            List<Provider> value = providerStore.get_providers$app_release().getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            for (Provider providerCopy : value) {
                if (Intrinsics.areEqual(providerCopy.getId(), providerId)) {
                    providerCopy = providerCopy.copy((32015 & 1) != 0 ? providerCopy.id : null, (32015 & 2) != 0 ? providerCopy.name : null, (32015 & 4) != 0 ? providerCopy.kind : null, (32015 & 8) != 0 ? providerCopy.baseUrl : null, (32015 & 16) != 0 ? providerCopy.models : null, (32015 & 32) != 0 ? providerCopy.sessionHeader : null, (32015 & 64) != 0 ? providerCopy.verifiedModels : null, (32015 & 128) != 0 ? providerCopy.typedModels : SetsKt.plus(providerCopy.getTypedModels(), model), (32015 & 256) != 0 ? providerCopy.signIn : null, (32015 & 512) != 0 ? providerCopy.savedUntested : false, (32015 & 1024) != 0 ? providerCopy.contextSettings : null, (32015 & 2048) != 0 ? providerCopy.visionOverrides : null, (32015 & 4096) != 0 ? providerCopy.dailyTokenBudget : null, (32015 & 8192) != 0 ? providerCopy.serviceTiers : null, (32015 & 16384) != 0 ? providerCopy.ttsModels : null);
                }
                arrayList.add(providerCopy);
            }
            mutableStateFlow.setValue(arrayList);
            ProviderPersistenceKt.writeConfig(providerStore);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void removeProvider(ProviderStore providerStore, String providerId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        synchronized (providerStore) {
            Provider provider = providerStore.provider(providerId);
            if ((provider != null ? provider.getKind() : null) == ProviderConfig.Kind.ChatGpt) {
                File chatGptHostFile = providerStore.getChatGptHostFile();
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "hostId", ProviderAccountsKt.chatGptRegistration(providerStore).getFirst());
                Unit unit = Unit.INSTANCE;
                ProviderPersistenceKt.writeAtomically(providerStore, chatGptHostFile, jsonObjectBuilder.build().toString());
            }
            MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
            List<Provider> value = providerStore.get_providers$app_release().getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (!Intrinsics.areEqual(((Provider) obj).getId(), providerId)) {
                    arrayList.add(obj);
                }
            }
            mutableStateFlow.setValue(arrayList);
            List<ProviderConfig> value2 = providerStore.get_configs$app_release().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : value2) {
                if (Intrinsics.areEqual(((ProviderConfig) obj2).getProviderId(), providerId)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((ProviderConfig) it.next()).getId());
            }
            Set set = CollectionsKt.toSet(arrayList4);
            MutableStateFlow<List<ProviderConfig>> mutableStateFlow2 = providerStore.get_configs$app_release();
            List<ProviderConfig> value3 = providerStore.get_configs$app_release().getValue();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : value3) {
                if (!Intrinsics.areEqual(((ProviderConfig) obj3).getProviderId(), providerId)) {
                    arrayList5.add(obj3);
                }
            }
            mutableStateFlow2.setValue(arrayList5);
            MutableStateFlow<List<ModelGroup>> mutableStateFlow3 = providerStore.get_groups$app_release();
            List<ModelGroup> value4 = providerStore.get_groups$app_release().getValue();
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value4, 10));
            for (ModelGroup modelGroup : value4) {
                List<GroupMember> members = modelGroup.getMembers();
                ArrayList arrayList7 = new ArrayList();
                for (Object obj4 : members) {
                    if (!set.contains(((GroupMember) obj4).getConfigId())) {
                        arrayList7.add(obj4);
                    }
                }
                arrayList6.add(ModelGroup.copy$default(modelGroup, null, null, null, arrayList7, false, false, null, 119, null));
            }
            ArrayList arrayList8 = new ArrayList();
            for (Object obj5 : arrayList6) {
                if (!((ModelGroup) obj5).getMembers().isEmpty()) {
                    arrayList8.add(obj5);
                }
            }
            mutableStateFlow3.setValue(arrayList8);
            ProviderRoleOpsKt.repairGroupRoles(providerStore);
            MutableStateFlow<RoleChoices> mutableStateFlow4 = providerStore.get_roles$app_release();
            RoleChoices value5 = providerStore.get_roles$app_release().getValue();
            List<ProviderConfig> value6 = providerStore.get_configs$app_release().getValue();
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value6, 10));
            Iterator<T> it2 = value6.iterator();
            while (it2.hasNext()) {
                arrayList9.add(((ProviderConfig) it2.next()).getId());
            }
            mutableStateFlow4.setValue(value5.keepOnly(CollectionsKt.toSet(arrayList9), ProviderRoleOpsKt.usableGroupIds(providerStore)));
            ProviderPersistenceKt.prune(providerStore);
            if (providerStore.getKeys$app_release().containsKey(providerId)) {
                ProviderKeysKt.setKey(providerStore, providerId, "");
            }
            MutableStateFlow<Map<String, Long>> mutableStateFlow5 = providerStore.get_providerKeyRevisions$app_release();
            mutableStateFlow5.setValue(MapsKt.minus(mutableStateFlow5.getValue(), providerId));
            ProviderPersistenceKt.writeConfig(providerStore);
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Provider findOrAddProvider$default(ProviderStore providerStore, String str, ProviderConfig.Kind kind, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return findOrAddProvider(providerStore, str, kind, str2, str3);
    }

    public static final Provider findOrAddProvider(ProviderStore providerStore, String name, ProviderConfig.Kind kind, String baseUrl, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        String strKeyOf = ProviderConnection.INSTANCE.keyOf(kind, baseUrl, name);
        Iterator<T> it = providerStore.get_providers$app_release().getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Provider provider = (Provider) next;
            if (Intrinsics.areEqual(provider.getKey(), strKeyOf) && Intrinsics.areEqual(provider.getSignIn(), str)) {
                break;
            }
        }
        Provider provider2 = (Provider) next;
        if (provider2 != null) {
            return provider2;
        }
        Provider provider3 = new Provider(providerStore.getNewId$app_release().invoke(), StringsKt.trim((CharSequence) name).toString(), kind, StringsKt.trim((CharSequence) baseUrl).toString(), null, null, null, null, str, false, null, null, null, null, null, 32496, null);
        providerStore.get_providers$app_release().setValue(CollectionsKt.plus((Collection<? extends Provider>) providerStore.get_providers$app_release().getValue(), provider3));
        return provider3;
    }
}
