package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.GroupLimits;
import com.wangzan101.mika.core.model.GroupMember;
import com.wangzan101.mika.core.model.GroupStrategy;
import com.wangzan101.mika.core.model.KeyPoolManager;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelEndpoint;
import com.wangzan101.mika.core.model.ModelGroup;
import com.wangzan101.mika.core.model.ModelProtocol;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.OpenAiServiceTier;
import com.wangzan101.mika.core.model.PromptCaching;
import com.wangzan101.mika.core.model.usage.TokenBudgetLimits;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ProviderPersistence.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0016\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u000b\u001a\u00020\f*\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\u0010\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0000\u001a\f\u0010\u0013\u001a\u00020\u0001*\u00020\u0002H\u0000\u001aF\u0010\u0014\u001a\u00020\u0015*\u00020\u00022\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00052\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017H\u0000\u001a\f\u0010\u001b\u001a\u00020\u0015*\u00020\u0002H\u0000\u001a\u001c\u0010\u001c\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0015H\u0000\u001a\u001c\u0010 \u001a\n !*\u0004\u0018\u00010\u00150\u0015*\u00020\u00022\u0006\u0010\"\u001a\u00020#H\u0000\u001a\u001c\u0010$\u001a\n !*\u0004\u0018\u00010#0#*\u00020\u00022\u0006\u0010%\u001a\u00020\u0015H\u0000¨\u0006&"}, d2 = {"prune", "", "Lcom/wangzan101/mika/settings/ProviderStore;", "load", "migrateRoles", "Lcom/wangzan101/mika/settings/RoleChoices;", "old", "Lkotlinx/serialization/json/JsonObject;", "migrate", "repairUnavailableReasoningEfforts", "repairStaleContextDefaults", "providerOf", "Lcom/wangzan101/mika/settings/Provider;", "o", "configOf", "Lcom/wangzan101/mika/settings/ProviderConfig;", "groupOf", "Lcom/wangzan101/mika/core/model/ModelGroup;", "choicesOf", "writeConfig", "configJson", "", "providers", "", "configs", "roles", "groups", "keysJson", "writeAtomically", "f", "Ljava/io/File;", "text", "encode", "kotlin.jvm.PlatformType", "b", "", "decode", "s", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderPersistenceKt {
    public static final void prune(ProviderStore providerStore) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Set<String> referenced = providerStore.get_roles$app_release().getValue().getReferenced();
        List<ModelGroup> value = providerStore.get_groups$app_release().getValue();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            List<GroupMember> members = ((ModelGroup) it.next()).getMembers();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(members, 10));
            Iterator<T> it2 = members.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((GroupMember) it2.next()).getConfigId());
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        Set setPlus = SetsKt.plus((Set) referenced, (Iterable) arrayList);
        MutableStateFlow<List<ProviderConfig>> mutableStateFlow = providerStore.get_configs$app_release();
        List<ProviderConfig> value2 = providerStore.get_configs$app_release().getValue();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : value2) {
            if (setPlus.contains(((ProviderConfig) obj).getId())) {
                arrayList3.add(obj);
            }
        }
        mutableStateFlow.setValue(arrayList3);
    }

    public static final void load(ProviderStore providerStore) throws IOException {
        List<Provider> listEmptyList;
        List<ProviderConfig> listEmptyList2;
        List<ModelGroup> listEmptyList3;
        RoleChoices roleChoicesMigrateRoles;
        JsonArray jsonArray;
        Object objM9749constructorimpl;
        JsonArray jsonArray2;
        Object objM9749constructorimpl2;
        JsonArray jsonArray3;
        Object objM9749constructorimpl3;
        Object objM9749constructorimpl4;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        if (providerStore.getConfigFile().isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                JsonObject jsonObject = JsonElementKt.getJsonObject(providerStore.getJson().parseToJsonElement(FilesKt.readText$default(providerStore.getConfigFile(), null, 1, null)));
                MutableStateFlow<List<Provider>> mutableStateFlow = providerStore.get_providers$app_release();
                JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "services");
                if (jsonElement == null || (jsonArray3 = JsonElementKt.getJsonArray(jsonElement)) == null) {
                    listEmptyList = null;
                } else {
                    List<Provider> arrayList = new ArrayList<>();
                    for (JsonElement jsonElement2 : jsonArray3) {
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM9749constructorimpl3 = Result.m9749constructorimpl(providerOf(providerStore, JsonElementKt.getJsonObject(jsonElement2)));
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                            objM9749constructorimpl3 = null;
                        }
                        Provider provider = (Provider) objM9749constructorimpl3;
                        if (provider != null) {
                            arrayList.add(provider);
                        }
                    }
                    listEmptyList = arrayList;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                mutableStateFlow.setValue(listEmptyList);
                MutableStateFlow<List<ProviderConfig>> mutableStateFlow2 = providerStore.get_configs$app_release();
                JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) "providers");
                if (jsonElement3 == null || (jsonArray2 = JsonElementKt.getJsonArray(jsonElement3)) == null) {
                    listEmptyList2 = null;
                } else {
                    List<ProviderConfig> arrayList2 = new ArrayList<>();
                    for (JsonElement jsonElement4 : jsonArray2) {
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM9749constructorimpl2 = Result.m9749constructorimpl(configOf(providerStore, JsonElementKt.getJsonObject(jsonElement4)));
                        } catch (Throwable th2) {
                            Result.Companion companion5 = Result.INSTANCE;
                            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                            objM9749constructorimpl2 = null;
                        }
                        ProviderConfig providerConfig = (ProviderConfig) objM9749constructorimpl2;
                        if (providerConfig != null) {
                            arrayList2.add(providerConfig);
                        }
                    }
                    listEmptyList2 = arrayList2;
                }
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                mutableStateFlow2.setValue(listEmptyList2);
                MutableStateFlow<List<ModelGroup>> mutableStateFlow3 = providerStore.get_groups$app_release();
                JsonElement jsonElement5 = (JsonElement) jsonObject.get((Object) "groups");
                if (jsonElement5 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement5)) == null) {
                    listEmptyList3 = null;
                } else {
                    List<ModelGroup> arrayList3 = new ArrayList<>();
                    for (JsonElement jsonElement6 : jsonArray) {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(groupOf(providerStore, JsonElementKt.getJsonObject(jsonElement6)));
                        } catch (Throwable th3) {
                            Result.Companion companion7 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            objM9749constructorimpl = null;
                        }
                        ModelGroup modelGroup = (ModelGroup) objM9749constructorimpl;
                        if (modelGroup != null) {
                            arrayList3.add(modelGroup);
                        }
                    }
                    listEmptyList3 = arrayList3;
                }
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt.emptyList();
                }
                mutableStateFlow3.setValue(listEmptyList3);
                JsonElement jsonElement7 = (JsonElement) jsonObject.get((Object) "uses");
                JsonObject jsonObject2 = jsonElement7 != null ? JsonElementKt.getJsonObject(jsonElement7) : null;
                MutableStateFlow<RoleChoices> mutableStateFlow4 = providerStore.get_roles$app_release();
                if (jsonObject2 != null) {
                    roleChoicesMigrateRoles = choicesOf(providerStore, jsonObject2);
                } else {
                    JsonElement jsonElement8 = (JsonElement) jsonObject.get((Object) "roles");
                    roleChoicesMigrateRoles = migrateRoles(providerStore, jsonElement8 != null ? JsonElementKt.getJsonObject(jsonElement8) : null);
                }
                mutableStateFlow4.setValue(roleChoicesMigrateRoles);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th4));
            }
        }
        if (providerStore.getKeyFile().isFile()) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                JsonObject jsonObject3 = JsonElementKt.getJsonObject(providerStore.getJson().parseToJsonElement(FilesKt.readText$default(providerStore.getKeyFile(), null, 1, null)));
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject3.size()));
                for (Object obj : jsonObject3.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj).getKey(), JsonElementKt.getJsonPrimitive((JsonElement) ((Map.Entry) obj).getValue()).getContent());
                }
                providerStore.setKeys$app_release(linkedHashMap);
                Iterator<Map.Entry<String, String>> it = providerStore.getKeys$app_release().entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    String strProviderKey = ProviderKeysKt.providerKey(providerStore, key);
                    if (strProviderKey != null) {
                        KeyPoolManager.INSTANCE.getShared().register(key, strProviderKey);
                    }
                }
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th5));
            }
        }
        migrate(providerStore);
        repairStaleContextDefaults(providerStore);
        List<ProviderConfig> value = providerStore.get_configs$app_release().getValue();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it2 = value.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((ProviderConfig) it2.next()).getId());
        }
        Set<String> set = CollectionsKt.toSet(arrayList4);
        MutableStateFlow<List<ModelGroup>> mutableStateFlow5 = providerStore.get_groups$app_release();
        List<ModelGroup> value2 = providerStore.get_groups$app_release().getValue();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
        for (ModelGroup modelGroup2 : value2) {
            List<GroupMember> members = modelGroup2.getMembers();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : members) {
                if (set.contains(((GroupMember) obj2).getConfigId())) {
                    arrayList6.add(obj2);
                }
            }
            arrayList5.add(ModelGroup.copy$default(modelGroup2, null, null, null, arrayList6, false, false, null, 119, null));
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList5) {
            if (!((ModelGroup) obj3).getMembers().isEmpty()) {
                arrayList7.add(obj3);
            }
        }
        mutableStateFlow5.setValue(arrayList7);
        ProviderRoleOpsKt.repairGroupRoles(providerStore);
        providerStore.get_roles$app_release().setValue(providerStore.get_roles$app_release().getValue().keepOnly(set, ProviderRoleOpsKt.usableGroupIds(providerStore)));
        ProviderRoleOpsKt.dropMainFromFallbacks(providerStore);
        repairUnavailableReasoningEfforts(providerStore);
        prune(providerStore);
        if (providerStore.getConfigFile().isFile()) {
            String strConfigJson$default = configJson$default(providerStore, null, null, null, null, 15, null);
            try {
                Result.Companion companion11 = Result.INSTANCE;
                objM9749constructorimpl4 = Result.m9749constructorimpl(FilesKt.readText$default(providerStore.getConfigFile(), null, 1, null));
            } catch (Throwable th6) {
                Result.Companion companion12 = Result.INSTANCE;
                objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th6));
            }
            if (Intrinsics.areEqual(Result.m9755isFailureimpl(objM9749constructorimpl4) ? null : objM9749constructorimpl4, strConfigJson$default)) {
                return;
            }
            writeAtomically(providerStore, providerStore.getConfigFile(), strConfigJson$default);
        }
    }

    public static final RoleChoices migrateRoles(ProviderStore providerStore, JsonObject jsonObject) {
        String str;
        Capabilities capabilities;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        List<ProviderConfig> value = providerStore.get_configs$app_release().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProviderConfig) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        String strMigrateRoles$explicit = migrateRoles$explicit(jsonObject, set, ModelRole.Main);
        Object obj = null;
        if (strMigrateRoles$explicit != null) {
            str = strMigrateRoles$explicit;
        } else {
            ProviderConfig providerConfig = (ProviderConfig) CollectionsKt.firstOrNull((List) providerStore.get_configs$app_release().getValue());
            if (providerConfig != null) {
                strMigrateRoles$explicit = providerConfig.getId();
                str = strMigrateRoles$explicit;
            } else {
                str = null;
            }
        }
        for (Object obj2 : providerStore.get_configs$app_release().getValue()) {
            if (Intrinsics.areEqual(((ProviderConfig) obj2).getId(), str)) {
                obj = obj2;
                break;
            }
        }
        ProviderConfig providerConfig2 = (ProviderConfig) obj;
        boolean z = false;
        if (providerConfig2 != null && (capabilities = providerConfig2.getCapabilities()) != null && capabilities.getVision()) {
            z = true;
        }
        String strMigrateRoles$explicit2 = migrateRoles$explicit(jsonObject, set, ModelRole.Vision);
        RoleChoice model = strMigrateRoles$explicit2 != null ? new RoleChoice.Model(strMigrateRoles$explicit2) : z ? RoleChoice.SameAsMain.INSTANCE : RoleChoice.Off.INSTANCE;
        String strMigrateRoles$explicit3 = migrateRoles$explicit(jsonObject, set, ModelRole.Light);
        return new RoleChoices(str, null, model, strMigrateRoles$explicit3 != null ? new RoleChoice.Model(strMigrateRoles$explicit3) : RoleChoice.SameAsMain.INSTANCE, null, null, null, null, 242, null);
    }

    private static final String migrateRoles$explicit(JsonObject jsonObject, Set<String> set, ModelRole modelRole) {
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        String content;
        if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get((Object) modelRole.name())) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (content = jsonPrimitive.getContent()) == null || !set.contains(content)) {
            return null;
        }
        return content;
    }

    public static final void migrate(ProviderStore providerStore) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        List<Provider> value = providerStore.get_providers$app_release().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(((Provider) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<ProviderConfig> value2 = providerStore.get_configs$app_release().getValue();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : value2) {
            if (!set.contains(((ProviderConfig) obj).getProviderId())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (!arrayList3.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : arrayList3) {
                ProviderConfig providerConfig = (ProviderConfig) obj2;
                String strKeyOf = ProviderConnection.INSTANCE.keyOf(providerConfig.getKind(), providerConfig.getBaseUrl(), ProviderConnection.INSTANCE.displayName(providerConfig));
                Object obj3 = linkedHashMap2.get(strKeyOf);
                if (obj3 == null) {
                    obj3 = (List) new ArrayList();
                    linkedHashMap2.put(strKeyOf, obj3);
                }
                ((List) obj3).add(obj2);
            }
            for (List list : linkedHashMap2.values()) {
                ProviderConfig providerConfig2 = (ProviderConfig) CollectionsKt.first(list);
                Provider providerFindOrAddProvider$default = ProviderConnectionsKt.findOrAddProvider$default(providerStore, ProviderConnection.INSTANCE.displayName(providerConfig2), providerConfig2.getKind(), providerConfig2.getBaseUrl(), null, 8, null);
                List list2 = list;
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    linkedHashMap.put(((ProviderConfig) it2.next()).getId(), providerFindOrAddProvider$default);
                }
                if (!providerStore.getKeys$app_release().containsKey(providerFindOrAddProvider$default.getId())) {
                    Iterator it3 = list2.iterator();
                    do {
                        if (!it3.hasNext()) {
                            str = null;
                            break;
                        }
                        str = providerStore.getKeys$app_release().get(((ProviderConfig) it3.next()).getId());
                    } while (str == null);
                    if (str != null) {
                        providerStore.setKeys$app_release(MapsKt.plus(providerStore.getKeys$app_release(), TuplesKt.to(providerFindOrAddProvider$default.getId(), str)));
                    }
                }
            }
            writeAtomically(providerStore, providerStore.getKeyFile(), keysJson(providerStore));
            MutableStateFlow<List<ProviderConfig>> mutableStateFlow = providerStore.get_configs$app_release();
            List<ProviderConfig> value3 = providerStore.get_configs$app_release().getValue();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value3, 10));
            for (ProviderConfig providerConfig3 : value3) {
                Provider provider = (Provider) linkedHashMap.get(providerConfig3.getId());
                if (provider != null) {
                    ProviderConfig providerConfigCopy$default = ProviderConfig.copy$default(providerConfig3, null, provider.getKind(), provider.getBaseUrl(), null, null, provider.getName(), provider.getId(), 25, null);
                    if (providerConfigCopy$default != null) {
                        providerConfig3 = providerConfigCopy$default;
                    }
                }
                arrayList4.add(providerConfig3);
            }
            mutableStateFlow.setValue(arrayList4);
            writeConfig(providerStore);
        }
        List<Provider> value4 = providerStore.get_providers$app_release().getValue();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value4, 10));
        Iterator<T> it4 = value4.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((Provider) it4.next()).getId());
        }
        Set set2 = CollectionsKt.toSet(arrayList5);
        Set<String> setKeySet = providerStore.getKeys$app_release().keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return;
        }
        Iterator<T> it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            if (!set2.contains((String) it5.next())) {
                Map<String, String> keys$app_release = providerStore.getKeys$app_release();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry<String, String> entry : keys$app_release.entrySet()) {
                    if (set2.contains(entry.getKey())) {
                        linkedHashMap3.put(entry.getKey(), entry.getValue());
                    }
                }
                providerStore.setKeys$app_release(linkedHashMap3);
                writeAtomically(providerStore, providerStore.getKeyFile(), keysJson(providerStore));
                return;
            }
        }
    }

    public static final void repairUnavailableReasoningEfforts(ProviderStore providerStore) {
        ArrayList arrayListListOfNotNull;
        ListedModel listedModel;
        List<ListedModel> models;
        Object next;
        List<GroupMember> enabledMembers;
        Object next2;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Map<ModelRole, String> reasoningEfforts = providerStore.get_roles$app_release().getValue().getReasoningEfforts();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<ModelRole, String> entry : reasoningEfforts.entrySet()) {
            ModelRole key = entry.getKey();
            String value = entry.getValue();
            ModelGroup modelGroupGroupFor = ProviderRoleOpsKt.groupFor(providerStore, key);
            Pair pair = null;
            if (modelGroupGroupFor == null || (enabledMembers = modelGroupGroupFor.getEnabledMembers()) == null) {
                arrayListListOfNotNull = CollectionsKt.listOfNotNull(ProviderModelFactoryKt.configFor(providerStore, key));
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (GroupMember groupMember : enabledMembers) {
                    Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (!Intrinsics.areEqual(((ProviderConfig) next2).getId(), groupMember.getConfigId()));
                    ProviderConfig providerConfig = (ProviderConfig) next2;
                    if (providerConfig != null) {
                        arrayList2.add(providerConfig);
                    }
                }
                arrayListListOfNotNull = arrayList2;
            }
            if (!arrayListListOfNotNull.isEmpty()) {
                List<ProviderConfig> list = arrayListListOfNotNull;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (ProviderConfig providerConfig2 : list) {
                        Provider provider = providerStore.provider(providerConfig2.getProviderId());
                        if (provider == null || (models = provider.getModels()) == null) {
                            listedModel = null;
                        } else {
                            Iterator<T> it2 = models.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!Intrinsics.areEqual(((ListedModel) next).getId(), providerConfig2.getModel()));
                            listedModel = (ListedModel) next;
                        }
                        ReasoningOptions reasoningOptionsOf = ReasoningOptions.INSTANCE.of(providerConfig2, listedModel);
                        if (reasoningOptionsOf != null && reasoningOptionsOf.getLevels().contains(value)) {
                            pair = TuplesKt.to(key, value);
                            break;
                        }
                    }
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        providerStore.get_roles$app_release().setValue(RoleChoices.copy$default(providerStore.get_roles$app_release().getValue(), null, null, null, null, null, null, null, MapsKt.toMap(arrayList), 127, null));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    public static final void repairStaleContextDefaults(ProviderStore providerStore) {
        Integer numValueOf;
        Map<String, ModelContextSettings> contextSettings;
        ModelContextSettings modelContextSettings;
        Capabilities capabilities;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        List<ProviderConfig> value = providerStore.get_configs$app_release().getValue();
        ArrayList arrayList = new ArrayList();
        for (ProviderConfig providerConfig : value) {
            ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(providerConfig.getBaseUrl());
            Pair pair = null;
            if (providerPresetForBaseUrl == null || (capabilities = providerPresetForBaseUrl.getCapabilities()) == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(capabilities.getContextTokens());
                if (numValueOf.intValue() == 64000) {
                    numValueOf = null;
                }
            }
            if (numValueOf != null && providerConfig.getCapabilities().getContextTokens() == 64000) {
                Provider provider = providerStore.provider(providerConfig.getProviderId());
                if (((provider == null || (contextSettings = provider.getContextSettings()) == null || (modelContextSettings = contextSettings.get(providerConfig.getModel())) == null) ? null : modelContextSettings.getWindowTokens()) == null) {
                    pair = TuplesKt.to(providerConfig.getId(), numValueOf);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map map = MapsKt.toMap(arrayList);
        if (map.isEmpty()) {
            return;
        }
        MutableStateFlow<List<ProviderConfig>> mutableStateFlow = providerStore.get_configs$app_release();
        List<ProviderConfig> value2 = providerStore.get_configs$app_release().getValue();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
        for (ProviderConfig providerConfig2 : value2) {
            Integer num = (Integer) map.get(providerConfig2.getId());
            if (num != null) {
                int iIntValue = num.intValue();
                Capabilities capabilities2 = providerConfig2.getCapabilities();
                ProviderConfig providerConfigCopy$default = ProviderConfig.copy$default(providerConfig2, null, null, null, null, capabilities2.copy((255 & 1) != 0 ? capabilities2.toolCalls : false, (255 & 2) != 0 ? capabilities2.vision : false, (255 & 4) != 0 ? capabilities2.contextTokens : iIntValue, (255 & 8) != 0 ? capabilities2.reasoning : false, (255 & 16) != 0 ? capabilities2.groundingVerified : false, (255 & 32) != 0 ? capabilities2.promptCaching : null, (255 & 64) != 0 ? capabilities2.maxImages : 0, (255 & 128) != 0 ? capabilities2.compactionTriggerTokens : null, (255 & 256) != 0 ? capabilities2.compactionEveryRounds : null), null, null, 111, null);
                if (providerConfigCopy$default != null) {
                    providerConfig2 = providerConfigCopy$default;
                }
            }
            arrayList2.add(providerConfig2);
        }
        mutableStateFlow.setValue(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0364  */
    /* JADX WARN: Code duplicated, block: B:290:0x05df  */
    /* JADX WARN: Code duplicated, block: B:307:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x020c  */
    public static final Provider providerOf(ProviderStore providerStore, JsonObject o) {
        String str;
        Set setEmptySet;
        Set setEmptySet2;
        Map map;
        ArrayList arrayList;
        JsonArray jsonArray;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ModelEndpoint modelEndpoint;
        ArrayList arrayList4;
        ArrayList arrayList5;
        JsonArray jsonArray2;
        JsonArray jsonArray3;
        ModelEndpoint modelEndpoint2;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        JsonArray jsonArray4;
        JsonArray jsonArray5;
        JsonPrimitive jsonPrimitive4;
        JsonPrimitive jsonPrimitive5;
        JsonPrimitive jsonPrimitive6;
        JsonPrimitive jsonPrimitive7;
        JsonPrimitive jsonPrimitive8;
        JsonPrimitive jsonPrimitive9;
        Boolean booleanOrNull;
        String string;
        String content;
        JsonArray jsonArray6;
        Boolean booleanOrNull2;
        Iterator it;
        String str2;
        Set set;
        Integer num;
        ModelContextSettings modelContextSettings;
        Pair pair;
        JsonArray jsonArray7;
        OpenAiServiceTier next;
        JsonPrimitive jsonPrimitive10;
        JsonPrimitive jsonPrimitive11;
        ProviderStore providerStore2 = providerStore;
        Intrinsics.checkNotNullParameter(providerStore2, "<this>");
        Intrinsics.checkNotNullParameter(o, "o");
        String str3 = "id";
        String strStr$app_release = providerStore2.str$app_release(o, "id");
        String strStr$app_release2 = providerStore2.str$app_release(o, "name");
        ProviderConfig.Kind kindValueOf = ProviderConfig.Kind.valueOf(providerStore2.str$app_release(o, "kind"));
        String strStr$app_release3 = providerStore2.str$app_release(o, "baseUrl");
        JsonElement jsonElement = (JsonElement) o.get("sessionHeader");
        if (jsonElement == null || (jsonPrimitive11 = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (sessionHeader = jsonPrimitive11.getContent()) == null) {
            ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(providerStore2.str$app_release(o, "baseUrl"));
            if (providerPresetForBaseUrl != null) {
                String sessionHeader = providerPresetForBaseUrl.getSessionHeader();
                str = sessionHeader;
            } else {
                str = null;
            }
        } else {
            str = sessionHeader;
        }
        JsonElement jsonElement2 = (JsonElement) o.get("signIn");
        String content2 = (jsonElement2 == null || (jsonPrimitive10 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : jsonPrimitive10.getContent();
        Long lPositiveLong$app_release = providerStore2.positiveLong$app_release(o, "dailyTokenBudget");
        Long l = (lPositiveLong$app_release == null || !TokenBudgetLimits.INSTANCE.valid(lPositiveLong$app_release.longValue())) ? null : lPositiveLong$app_release;
        Object obj = o.get("serviceTiers");
        JsonObject jsonObjectEmptyMap = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObjectEmptyMap == null) {
            jsonObjectEmptyMap = MapsKt.emptyMap();
        }
        ArrayList arrayList6 = new ArrayList();
        for (Map.Entry entry : jsonObjectEmptyMap.entrySet()) {
            String str4 = (String) entry.getKey();
            JsonElement jsonElement3 = (JsonElement) entry.getValue();
            JsonPrimitive jsonPrimitive12 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
            String contentOrNull = jsonPrimitive12 != null ? JsonElementKt.getContentOrNull(jsonPrimitive12) : null;
            Iterator<OpenAiServiceTier> it2 = OpenAiServiceTier.getEntries().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(next.getRequestValue(), contentOrNull));
            OpenAiServiceTier openAiServiceTier = next;
            Pair pair2 = openAiServiceTier != null ? TuplesKt.to(str4, openAiServiceTier) : null;
            if (pair2 != null) {
                arrayList6.add(pair2);
            }
        }
        Map map2 = MapsKt.toMap(arrayList6);
        JsonElement jsonElement4 = (JsonElement) o.get("verifiedModels");
        if (jsonElement4 == null || (jsonArray7 = JsonElementKt.getJsonArray(jsonElement4)) == null) {
            setEmptySet = null;
        } else {
            JsonArray jsonArray8 = jsonArray7;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray8, 10));
            Iterator<JsonElement> it3 = jsonArray8.iterator();
            while (it3.hasNext()) {
                arrayList7.add(JsonElementKt.getJsonPrimitive(it3.next()).getContent());
            }
            setEmptySet = CollectionsKt.toSet(arrayList7);
        }
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        Set set2 = setEmptySet;
        Object obj2 = o.get("contextSettings");
        JsonObject jsonObjectEmptyMap2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
        if (jsonObjectEmptyMap2 == null) {
            jsonObjectEmptyMap2 = MapsKt.emptyMap();
        }
        ArrayList arrayList8 = new ArrayList();
        Iterator it4 = jsonObjectEmptyMap2.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it4.next();
            String str5 = (String) entry2.getKey();
            JsonElement jsonElement5 = (JsonElement) entry2.getValue();
            JsonObject jsonObject = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
            if (jsonObject == null) {
                it = it4;
                set = set2;
                str2 = content2;
            } else {
                Integer numPositiveInt$app_release = providerStore2.positiveInt$app_release(jsonObject, "windowTokens");
                it = it4;
                Integer numPositiveInt$app_release2 = providerStore2.positiveInt$app_release(jsonObject, "triggerTokens");
                str2 = content2;
                Integer numPositiveInt$app_release3 = providerStore2.positiveInt$app_release(jsonObject, "readTimeoutSeconds");
                if (numPositiveInt$app_release3 != null) {
                    int iIntValue = numPositiveInt$app_release3.intValue();
                    IntRange model_read_timeout_seconds = ProviderTypesKt.getMODEL_READ_TIMEOUT_SECONDS();
                    int first = model_read_timeout_seconds.getFirst();
                    set = set2;
                    if (iIntValue <= model_read_timeout_seconds.getLast() && first <= iIntValue) {
                        num = numPositiveInt$app_release3;
                    }
                    modelContextSettings = new ModelContextSettings(numPositiveInt$app_release, numPositiveInt$app_release2, num);
                    if (Intrinsics.areEqual(modelContextSettings, new ModelContextSettings(null, null, null, 7, null))) {
                        pair = TuplesKt.to(str5, modelContextSettings);
                    }
                    if (pair != null) {
                        arrayList8.add(pair);
                    }
                    it4 = it;
                    content2 = str2;
                    set2 = set;
                } else {
                    set = set2;
                }
                num = null;
                modelContextSettings = new ModelContextSettings(numPositiveInt$app_release, numPositiveInt$app_release2, num);
                if (Intrinsics.areEqual(modelContextSettings, new ModelContextSettings(null, null, null, 7, null))) {
                    pair = TuplesKt.to(str5, modelContextSettings);
                }
                if (pair != null) {
                    arrayList8.add(pair);
                }
                it4 = it;
                content2 = str2;
                set2 = set;
            }
            pair = null;
            if (pair != null) {
                arrayList8.add(pair);
            }
            it4 = it;
            content2 = str2;
            set2 = set;
        }
        Set set3 = set2;
        String str6 = content2;
        Map map3 = MapsKt.toMap(arrayList8);
        Object obj3 = o.get("visionOverrides");
        JsonObject jsonObjectEmptyMap3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (jsonObjectEmptyMap3 == null) {
            jsonObjectEmptyMap3 = MapsKt.emptyMap();
        }
        ArrayList arrayList9 = new ArrayList();
        for (Map.Entry entry3 : jsonObjectEmptyMap3.entrySet()) {
            String str7 = (String) entry3.getKey();
            JsonElement jsonElement6 = (JsonElement) entry3.getValue();
            JsonPrimitive jsonPrimitive13 = jsonElement6 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement6 : null;
            Pair pair3 = (jsonPrimitive13 == null || (booleanOrNull2 = JsonElementKt.getBooleanOrNull(jsonPrimitive13)) == null) ? null : TuplesKt.to(str7, Boolean.valueOf(booleanOrNull2.booleanValue()));
            if (pair3 != null) {
                arrayList9.add(pair3);
            }
        }
        Map map4 = MapsKt.toMap(arrayList9);
        JsonElement jsonElement7 = (JsonElement) o.get("typedModels");
        if (jsonElement7 == null || (jsonArray6 = JsonElementKt.getJsonArray(jsonElement7)) == null) {
            setEmptySet2 = null;
        } else {
            JsonArray jsonArray9 = jsonArray6;
            ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray9, 10));
            Iterator<JsonElement> it5 = jsonArray9.iterator();
            while (it5.hasNext()) {
                arrayList10.add(JsonElementKt.getJsonPrimitive(it5.next()).getContent());
            }
            ArrayList arrayList11 = new ArrayList();
            for (Object obj4 : arrayList10) {
                if (!StringsKt.isBlank((String) obj4)) {
                    arrayList11.add(obj4);
                }
            }
            setEmptySet2 = CollectionsKt.toSet(arrayList11);
        }
        if (setEmptySet2 == null) {
            setEmptySet2 = SetsKt.emptySet();
        }
        Set set4 = setEmptySet2;
        Object obj5 = o.get("ttsModels");
        Iterable<JsonElement> iterableEmptyList = obj5 instanceof JsonArray ? (JsonArray) obj5 : null;
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList12 = new ArrayList();
        for (JsonElement jsonElement8 : iterableEmptyList) {
            JsonPrimitive jsonPrimitive14 = jsonElement8 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement8 : null;
            if (jsonPrimitive14 == null) {
                string = null;
            } else {
                if (!jsonPrimitive14.getIsString()) {
                    jsonPrimitive14 = null;
                }
                if (jsonPrimitive14 == null || (content = jsonPrimitive14.getContent()) == null || (string = StringsKt.trim((CharSequence) content).toString()) == null || string.length() <= 0) {
                    string = null;
                }
            }
            if (string != null) {
                arrayList12.add(string);
            }
        }
        Set set5 = CollectionsKt.toSet(arrayList12);
        JsonElement jsonElement9 = (JsonElement) o.get("untested");
        boolean zBooleanValue = (jsonElement9 == null || (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement9)) == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive9)) == null) ? false : booleanOrNull.booleanValue();
        JsonElement jsonElement10 = (JsonElement) o.get("models");
        if (jsonElement10 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement10)) == null) {
            map = map4;
            arrayList = null;
        } else {
            JsonArray jsonArray10 = jsonArray;
            ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray10, 10));
            Iterator<JsonElement> it6 = jsonArray10.iterator();
            while (it6.hasNext()) {
                JsonObject jsonObject2 = JsonElementKt.getJsonObject(it6.next());
                String strStr$app_release4 = providerStore2.str$app_release(jsonObject2, str3);
                JsonElement jsonElement11 = (JsonElement) jsonObject2.get("displayName");
                String content3 = (jsonElement11 == null || (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement11)) == null) ? null : jsonPrimitive8.getContent();
                if (content3 == null) {
                    content3 = "";
                }
                String str8 = content3;
                JsonElement jsonElement12 = (JsonElement) jsonObject2.get("toolCalls");
                Boolean booleanOrNull3 = (jsonElement12 == null || (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement12)) == null) ? null : JsonElementKt.getBooleanOrNull(jsonPrimitive7);
                JsonElement jsonElement13 = (JsonElement) jsonObject2.get("vision");
                Boolean booleanOrNull4 = (jsonElement13 == null || (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement13)) == null) ? null : JsonElementKt.getBooleanOrNull(jsonPrimitive6);
                JsonElement jsonElement14 = (JsonElement) jsonObject2.get("contextTokens");
                Integer intOrNull = (jsonElement14 == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement14)) == null) ? null : JsonElementKt.getIntOrNull(jsonPrimitive5);
                JsonElement jsonElement15 = (JsonElement) jsonObject2.get("reasoning");
                Boolean booleanOrNull5 = (jsonElement15 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement15)) == null) ? null : JsonElementKt.getBooleanOrNull(jsonPrimitive4);
                JsonElement jsonElement16 = (JsonElement) jsonObject2.get("reasoningEfforts");
                if (jsonElement16 == null || (jsonArray5 = JsonElementKt.getJsonArray(jsonElement16)) == null) {
                    arrayList2 = null;
                } else {
                    JsonArray jsonArray11 = jsonArray5;
                    ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray11, 10));
                    Iterator<JsonElement> it7 = jsonArray11.iterator();
                    while (it7.hasNext()) {
                        arrayList14.add(JsonElementKt.getJsonPrimitive(it7.next()).getContent());
                    }
                    arrayList2 = arrayList14;
                }
                JsonElement jsonElement17 = (JsonElement) jsonObject2.get("thinkingTypes");
                if (jsonElement17 == null || (jsonArray4 = JsonElementKt.getJsonArray(jsonElement17)) == null) {
                    arrayList3 = null;
                } else {
                    JsonArray jsonArray12 = jsonArray4;
                    ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray12, 10));
                    Iterator<JsonElement> it8 = jsonArray12.iterator();
                    while (it8.hasNext()) {
                        arrayList15.add(JsonElementKt.getJsonPrimitive(it8.next()).getContent());
                    }
                    arrayList3 = arrayList15;
                }
                JsonElement jsonElement18 = (JsonElement) jsonObject2.get("chat");
                Boolean booleanOrNull6 = (jsonElement18 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement18)) == null) ? null : JsonElementKt.getBooleanOrNull(jsonPrimitive3);
                Object obj6 = jsonObject2.get("api");
                JsonObject jsonObject3 = obj6 instanceof JsonObject ? (JsonObject) obj6 : null;
                if (jsonObject3 != null) {
                    ModelProtocol.Companion companion = ModelProtocol.INSTANCE;
                    JsonElement jsonElement19 = (JsonElement) jsonObject3.get("protocol");
                    ModelProtocol modelProtocolOf = companion.of((jsonElement19 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement19)) == null) ? null : jsonPrimitive2.getContent());
                    if (modelProtocolOf != null) {
                        String strStr$app_release5 = providerStore2.str$app_release(jsonObject3, "baseUrl");
                        JsonElement jsonElement20 = (JsonElement) jsonObject3.get("reasoningField");
                        modelEndpoint2 = new ModelEndpoint(modelProtocolOf, strStr$app_release5, (jsonElement20 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement20)) == null) ? null : jsonPrimitive.getContent());
                    } else {
                        modelEndpoint2 = null;
                    }
                    modelEndpoint = modelEndpoint2;
                } else {
                    modelEndpoint = null;
                }
                JsonElement jsonElement21 = (JsonElement) jsonObject2.get("unsupportedApis");
                if (jsonElement21 == null || (jsonArray3 = JsonElementKt.getJsonArray(jsonElement21)) == null) {
                    arrayList4 = null;
                } else {
                    JsonArray jsonArray13 = jsonArray3;
                    ArrayList arrayList16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray13, 10));
                    Iterator<JsonElement> it9 = jsonArray13.iterator();
                    while (it9.hasNext()) {
                        arrayList16.add(JsonElementKt.getJsonPrimitive(it9.next()).getContent());
                    }
                    arrayList4 = arrayList16;
                }
                List listEmptyList = arrayList4 == null ? CollectionsKt.emptyList() : arrayList4;
                JsonElement jsonElement22 = (JsonElement) jsonObject2.get("protocols");
                if (jsonElement22 == null || (jsonArray2 = JsonElementKt.getJsonArray(jsonElement22)) == null) {
                    arrayList5 = null;
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    Iterator<JsonElement> it10 = jsonArray2.iterator();
                    while (it10.hasNext()) {
                        ModelProtocol modelProtocolOf2 = ModelProtocol.INSTANCE.of(JsonElementKt.getJsonPrimitive(it10.next()).getContent());
                        if (modelProtocolOf2 != null) {
                            arrayList17.add(modelProtocolOf2);
                        }
                    }
                    ArrayList arrayList18 = arrayList17;
                    if (arrayList18.isEmpty()) {
                        arrayList5 = null;
                    } else {
                        arrayList5 = arrayList18;
                    }
                }
                arrayList13.add(new ListedModel(strStr$app_release4, str8, booleanOrNull3, booleanOrNull4, intOrNull, booleanOrNull5, modelEndpoint, listEmptyList, booleanOrNull6, arrayList2, arrayList3, arrayList5));
                providerStore2 = providerStore;
                it6 = it6;
                str3 = str3;
                map4 = map4;
            }
            map = map4;
            arrayList = arrayList13;
        }
        return new Provider(strStr$app_release, strStr$app_release2, kindValueOf, strStr$app_release3, arrayList, str, set3, set4, str6, zBooleanValue, map3, map, l, map2, set5);
    }

    public static final ProviderConfig configOf(ProviderStore providerStore, JsonObject o) {
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        JsonPrimitive jsonPrimitive4;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(o, "o");
        String strStr$app_release = providerStore.str$app_release(o, "id");
        ProviderConfig.Kind kindValueOf = ProviderConfig.Kind.valueOf(providerStore.str$app_release(o, "kind"));
        String strStr$app_release2 = providerStore.str$app_release(o, "baseUrl");
        String strStr$app_release3 = providerStore.str$app_release(o, ProviderStore.USE_MODEL);
        Object obj = o.get("toolCalls");
        Intrinsics.checkNotNull(obj);
        boolean z = JsonElementKt.getBoolean(JsonElementKt.getJsonPrimitive((JsonElement) obj));
        Object obj2 = o.get("vision");
        Intrinsics.checkNotNull(obj2);
        boolean z2 = JsonElementKt.getBoolean(JsonElementKt.getJsonPrimitive((JsonElement) obj2));
        Object obj3 = o.get("contextTokens");
        Intrinsics.checkNotNull(obj3);
        int i = JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) obj3));
        Object obj4 = o.get("reasoning");
        Intrinsics.checkNotNull(obj4);
        boolean z3 = JsonElementKt.getBoolean(JsonElementKt.getJsonPrimitive((JsonElement) obj4));
        JsonElement jsonElement = (JsonElement) o.get("groundingVerified");
        boolean z4 = (jsonElement == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? false : JsonElementKt.getBoolean(jsonPrimitive4);
        PromptCaching.Companion companion = PromptCaching.INSTANCE;
        JsonElement jsonElement2 = (JsonElement) o.get("promptCaching");
        String content = null;
        Capabilities capabilities = new Capabilities(z, z2, i, z3, z4, companion.of((jsonElement2 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : jsonPrimitive3.getContent()), 0, null, null, 448, null);
        JsonElement jsonElement3 = (JsonElement) o.get("name");
        String content2 = (jsonElement3 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? null : jsonPrimitive2.getContent();
        String str = content2 == null ? "" : content2;
        JsonElement jsonElement4 = (JsonElement) o.get("providerId");
        if (jsonElement4 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement4)) != null) {
            content = jsonPrimitive.getContent();
        }
        return new ProviderConfig(strStr$app_release, kindValueOf, strStr$app_release2, strStr$app_release3, capabilities, str, content == null ? "" : content);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    public static final ModelGroup groupOf(ProviderStore providerStore, JsonObject o) {
        ArrayList arrayList;
        GroupLimits groupLimits;
        JsonArray jsonArray;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        String content;
        GroupMember groupMember;
        JsonPrimitive jsonPrimitive2;
        String content2;
        JsonPrimitive jsonPrimitive3;
        Boolean booleanOrNull;
        Integer intOrNull;
        Integer intOrNull2;
        JsonPrimitive jsonPrimitive4;
        Boolean booleanOrNull2;
        JsonPrimitive jsonPrimitive5;
        Boolean booleanOrNull3;
        JsonPrimitive jsonPrimitive6;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(o, "o");
        String strStr$app_release = providerStore.str$app_release(o, "id");
        String strStr$app_release2 = providerStore.str$app_release(o, "name");
        GroupStrategy.Companion companion = GroupStrategy.INSTANCE;
        JsonElement jsonElement2 = (JsonElement) o.get("strategy");
        GroupStrategy groupStrategyOf = companion.of((jsonElement2 == null || (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : jsonPrimitive6.getContent());
        JsonElement jsonElement3 = (JsonElement) o.get("sticky");
        boolean zBooleanValue = (jsonElement3 == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (booleanOrNull3 = JsonElementKt.getBooleanOrNull(jsonPrimitive5)) == null) ? true : booleanOrNull3.booleanValue();
        JsonElement jsonElement4 = (JsonElement) o.get("raceReadOnly");
        boolean zBooleanValue2 = (jsonElement4 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (booleanOrNull2 = JsonElementKt.getBooleanOrNull(jsonPrimitive4)) == null) ? false : booleanOrNull2.booleanValue();
        JsonElement jsonElement5 = (JsonElement) o.get("members");
        if (jsonElement5 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement5)) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (JsonElement jsonElement6 : jsonArray) {
                JsonObject jsonObject = jsonElement6 instanceof JsonObject ? (JsonObject) jsonElement6 : null;
                if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get((Object) "config")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (content = jsonPrimitive.getContent()) == null) {
                    groupMember = null;
                } else {
                    String str = !StringsKt.isBlank(content) ? content : null;
                    if (str == null) {
                        groupMember = null;
                    } else {
                        Object obj = jsonObject.get((Object) "priority");
                        JsonPrimitive jsonPrimitive7 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                        int iIntValue = (jsonPrimitive7 == null || (intOrNull2 = JsonElementKt.getIntOrNull(jsonPrimitive7)) == null) ? 0 : intOrNull2.intValue();
                        Object obj2 = jsonObject.get((Object) "weight");
                        JsonPrimitive jsonPrimitive8 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        int iCoerceIn = RangesKt.coerceIn((jsonPrimitive8 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive8)) == null) ? 1 : intOrNull.intValue(), 1, 100);
                        JsonElement jsonElement7 = (JsonElement) jsonObject.get((Object) PocketGuardManager.ENABLED);
                        boolean zBooleanValue3 = (jsonElement7 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement7)) == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive3)) == null) ? true : booleanOrNull.booleanValue();
                        JsonElement jsonElement8 = (JsonElement) jsonObject.get((Object) "reasoningEffort");
                        String str2 = (jsonElement8 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement8)) == null || (content2 = jsonPrimitive2.getContent()) == null || StringsKt.isBlank(content2)) ? null : content2;
                        Object obj3 = jsonObject.get((Object) "costRank");
                        JsonPrimitive jsonPrimitive9 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        groupMember = new GroupMember(str, iIntValue, iCoerceIn, zBooleanValue3, str2, jsonPrimitive9 != null ? JsonElementKt.getIntOrNull(jsonPrimitive9) : null);
                    }
                }
                if (groupMember != null) {
                    arrayList2.add(groupMember);
                }
            }
            arrayList = arrayList2;
        }
        List listEmptyList = arrayList == null ? CollectionsKt.emptyList() : arrayList;
        Object obj4 = o.get("limits");
        JsonObject jsonObject2 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
        if (jsonObject2 != null) {
            Object obj5 = jsonObject2.get((Object) "requestsPerMinute");
            JsonPrimitive jsonPrimitive10 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
            Integer intOrNull3 = jsonPrimitive10 != null ? JsonElementKt.getIntOrNull(jsonPrimitive10) : null;
            Object obj6 = jsonObject2.get((Object) "maxConcurrent");
            JsonPrimitive jsonPrimitive11 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
            Integer intOrNull4 = jsonPrimitive11 != null ? JsonElementKt.getIntOrNull(jsonPrimitive11) : null;
            Object obj7 = jsonObject2.get((Object) "dailyTokens");
            JsonPrimitive jsonPrimitive12 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
            Long longOrNull = jsonPrimitive12 != null ? JsonElementKt.getLongOrNull(jsonPrimitive12) : null;
            Object obj8 = jsonObject2.get((Object) "dailyCostMicros");
            JsonPrimitive jsonPrimitive13 = obj8 instanceof JsonPrimitive ? (JsonPrimitive) obj8 : null;
            groupLimits = new GroupLimits(intOrNull3, intOrNull4, longOrNull, jsonPrimitive13 != null ? JsonElementKt.getLongOrNull(jsonPrimitive13) : null);
        } else {
            groupLimits = new GroupLimits(null, null, null, null, 15, null);
        }
        return new ModelGroup(strStr$app_release, strStr$app_release2, groupStrategyOf, listEmptyList, zBooleanValue, zBooleanValue2, groupLimits);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final RoleChoice choicesOf$choice(ProviderStore providerStore, JsonObject jsonObject, ModelRole modelRole) {
        Object objM9749constructorimpl;
        JsonPrimitive jsonPrimitive;
        String content;
        JsonPrimitive jsonPrimitive2;
        String content2;
        JsonPrimitive jsonPrimitive3;
        RoleChoice group = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) modelRole.name());
            objM9749constructorimpl = Result.m9749constructorimpl(jsonElement != null ? JsonElementKt.getJsonObject(jsonElement) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject2 = (JsonObject) objM9749constructorimpl;
        if (jsonObject2 == null) {
            return null;
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject2.get((Object) "use");
        String content3 = (jsonElement2 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : jsonPrimitive3.getContent();
        if (content3 == null) {
            return null;
        }
        switch (content3.hashCode()) {
            case 3343801:
                if (content3.equals("main")) {
                    return RoleChoice.SameAsMain.INSTANCE;
                }
                return null;
            case 3387192:
                if (content3.equals(ProviderStore.USE_NONE)) {
                    return RoleChoice.Off.INSTANCE;
                }
                return null;
            case 98629247:
                if (!content3.equals(ProviderStore.USE_GROUP)) {
                    return null;
                }
                JsonElement jsonElement3 = (JsonElement) jsonObject2.get((Object) ProviderStore.USE_GROUP);
                if (jsonElement3 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) != null && (content = jsonPrimitive.getContent()) != null) {
                    group = new RoleChoice.Group(content);
                }
                return group;
            case 104069929:
                if (!content3.equals(ProviderStore.USE_MODEL)) {
                    return null;
                }
                JsonElement jsonElement4 = (JsonElement) jsonObject2.get((Object) "config");
                if (jsonElement4 != null && (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement4)) != null && (content2 = jsonPrimitive2.getContent()) != null) {
                    group = new RoleChoice.Model(content2);
                }
                return group;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x013f  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c6  */
    public static final RoleChoices choicesOf(ProviderStore providerStore, JsonObject o) {
        RoleChoices roleChoices;
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        Object objM9749constructorimpl4;
        String str;
        JsonObject jsonObject;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        List listTake;
        JsonArray jsonArray;
        Object objM9749constructorimpl5;
        List listTake2;
        JsonArray jsonArray2;
        Object objM9749constructorimpl6;
        List listTake3;
        JsonArray jsonArray3;
        Object objM9749constructorimpl7;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(o, "o");
        RoleChoices roleChoices2 = new RoleChoices(null, null, null, null, null, null, null, null, 255, null);
        Iterator<ModelRole> it = ModelRole.getEntries().iterator();
        loop0: while (true) {
            roleChoices = roleChoices2;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                ModelRole next = it.next();
                RoleChoice roleChoiceChoicesOf$choice = choicesOf$choice(providerStore, o, next);
                if (roleChoiceChoicesOf$choice == null || (roleChoices2 = roleChoices.with(next, roleChoiceChoicesOf$choice)) == null) {
                }
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            JsonElement jsonElement2 = (JsonElement) o.get("MainFallbacks");
            if (jsonElement2 == null || (jsonArray3 = JsonElementKt.getJsonArray(jsonElement2)) == null) {
                listTake3 = null;
                objM9749constructorimpl = Result.m9749constructorimpl(listTake3);
            } else {
                ArrayList arrayList = new ArrayList();
                for (JsonElement jsonElement3 : jsonArray3) {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl7 = Result.m9749constructorimpl(JsonElementKt.getJsonPrimitive(jsonElement3).getContent());
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl7 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl7)) {
                        objM9749constructorimpl7 = null;
                    }
                    String str2 = (String) objM9749constructorimpl7;
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                List listDistinct = CollectionsKt.distinct(arrayList);
                if (listDistinct != null) {
                    listTake3 = CollectionsKt.take(listDistinct, 8);
                } else {
                    listTake3 = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(listTake3);
            }
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        List listEmptyList = (List) objM9749constructorimpl;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        RoleChoices roleChoicesCopy$default = RoleChoices.copy$default(roleChoices, null, null, null, null, listEmptyList, null, null, null, 239, null);
        try {
            Result.Companion companion5 = Result.INSTANCE;
            JsonElement jsonElement4 = (JsonElement) o.get("VisionFallbacks");
            if (jsonElement4 == null || (jsonArray2 = JsonElementKt.getJsonArray(jsonElement4)) == null) {
                listTake2 = null;
                objM9749constructorimpl2 = Result.m9749constructorimpl(listTake2);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (JsonElement jsonElement5 : jsonArray2) {
                    try {
                        Result.Companion companion6 = Result.INSTANCE;
                        objM9749constructorimpl6 = Result.m9749constructorimpl(JsonElementKt.getJsonPrimitive(jsonElement5).getContent());
                    } catch (Throwable th3) {
                        Result.Companion companion7 = Result.INSTANCE;
                        objM9749constructorimpl6 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl6)) {
                        objM9749constructorimpl6 = null;
                    }
                    String str3 = (String) objM9749constructorimpl6;
                    if (str3 != null) {
                        arrayList2.add(str3);
                    }
                }
                List listDistinct2 = CollectionsKt.distinct(arrayList2);
                if (listDistinct2 != null) {
                    listTake2 = CollectionsKt.take(listDistinct2, 8);
                } else {
                    listTake2 = null;
                }
                objM9749constructorimpl2 = Result.m9749constructorimpl(listTake2);
            }
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        List listEmptyList2 = (List) objM9749constructorimpl2;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List list = listEmptyList2;
        try {
            Result.Companion companion9 = Result.INSTANCE;
            JsonElement jsonElement6 = (JsonElement) o.get("LightFallbacks");
            if (jsonElement6 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement6)) == null) {
                listTake = null;
                objM9749constructorimpl3 = Result.m9749constructorimpl(listTake);
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (JsonElement jsonElement7 : jsonArray) {
                    try {
                        Result.Companion companion10 = Result.INSTANCE;
                        objM9749constructorimpl5 = Result.m9749constructorimpl(JsonElementKt.getJsonPrimitive(jsonElement7).getContent());
                    } catch (Throwable th5) {
                        Result.Companion companion11 = Result.INSTANCE;
                        objM9749constructorimpl5 = Result.m9749constructorimpl(ResultKt.createFailure(th5));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl5)) {
                        objM9749constructorimpl5 = null;
                    }
                    String str4 = (String) objM9749constructorimpl5;
                    if (str4 != null) {
                        arrayList3.add(str4);
                    }
                }
                List listDistinct3 = CollectionsKt.distinct(arrayList3);
                if (listDistinct3 != null) {
                    listTake = CollectionsKt.take(listDistinct3, 8);
                } else {
                    listTake = null;
                }
                objM9749constructorimpl3 = Result.m9749constructorimpl(listTake);
            }
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.INSTANCE;
            objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
            objM9749constructorimpl3 = null;
        }
        List listEmptyList3 = (List) objM9749constructorimpl3;
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        RoleChoices roleChoicesCopy$default2 = RoleChoices.copy$default(roleChoicesCopy$default, null, null, null, null, null, list, listEmptyList3, null, 159, null);
        EnumEntries<ModelRole> entries = ModelRole.getEntries();
        ArrayList arrayList4 = new ArrayList();
        for (ModelRole modelRole : entries) {
            try {
                Result.Companion companion13 = Result.INSTANCE;
                JsonElement jsonElement8 = (JsonElement) o.get((Object) modelRole.name());
                objM9749constructorimpl4 = Result.m9749constructorimpl((jsonElement8 == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement8)) == null || (jsonElement = (JsonElement) jsonObject.get((Object) "reasoningEffort")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : jsonPrimitive.getContent());
            } catch (Throwable th7) {
                Result.Companion companion14 = Result.INSTANCE;
                objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th7));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                objM9749constructorimpl4 = null;
            }
            String str5 = (String) objM9749constructorimpl4;
            Pair pair = ((!(roleChoicesCopy$default2.get(modelRole) instanceof RoleChoice.Model) && !(roleChoicesCopy$default2.get(modelRole) instanceof RoleChoice.Group)) || (str = str5) == null || StringsKt.isBlank(str)) ? null : TuplesKt.to(modelRole, str5);
            if (pair != null) {
                arrayList4.add(pair);
            }
        }
        return RoleChoices.copy$default(roleChoicesCopy$default2, null, null, null, null, null, null, null, MapsKt.toMap(arrayList4), 127, null);
    }

    public static final void writeConfig(ProviderStore providerStore) throws IOException {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        writeAtomically(providerStore, providerStore.getConfigFile(), configJson$default(providerStore, null, null, null, null, 15, null));
    }

    public static /* synthetic */ String configJson$default(ProviderStore providerStore, List list, List list2, RoleChoices roleChoices, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = providerStore.get_providers$app_release().getValue();
        }
        if ((i & 2) != 0) {
            list2 = providerStore.get_configs$app_release().getValue();
        }
        if ((i & 4) != 0) {
            roleChoices = providerStore.get_roles$app_release().getValue();
        }
        if ((i & 8) != 0) {
            list3 = providerStore.get_groups$app_release().getValue();
        }
        return configJson(providerStore, list, list2, roleChoices, list3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Provider provider = (Provider) it.next();
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127(provider, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127(final Provider provider, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "id", provider.getId());
        JsonElementBuildersKt.put(addJsonObject, "name", provider.getName());
        JsonElementBuildersKt.put(addJsonObject, "kind", provider.getKind().name());
        JsonElementBuildersKt.put(addJsonObject, "baseUrl", provider.getBaseUrl());
        String sessionHeader = provider.getSessionHeader();
        if (sessionHeader != null) {
            JsonElementBuildersKt.put(addJsonObject, "sessionHeader", sessionHeader);
        }
        String signIn = provider.getSignIn();
        if (signIn != null) {
            JsonElementBuildersKt.put(addJsonObject, "signIn", signIn);
        }
        Long dailyTokenBudget = provider.getDailyTokenBudget();
        if (dailyTokenBudget != null) {
            JsonElementBuildersKt.put(addJsonObject, "dailyTokenBudget", Long.valueOf(dailyTokenBudget.longValue()));
        }
        if (!provider.getServiceTiers().isEmpty()) {
            JsonElementBuildersKt.putJsonObject(addJsonObject, "serviceTiers", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$90(provider, (JsonObjectBuilder) obj);
                }
            });
        }
        if (provider.getSavedUntested()) {
            JsonElementBuildersKt.put(addJsonObject, "untested", (Boolean) true);
        }
        if (!provider.getVerifiedModels().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(addJsonObject, "verifiedModels", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$92(provider, (JsonArrayBuilder) obj);
                }
            });
        }
        if (!provider.getContextSettings().isEmpty()) {
            JsonElementBuildersKt.putJsonObject(addJsonObject, "contextSettings", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$97(provider, (JsonObjectBuilder) obj);
                }
            });
        }
        if (!provider.getVisionOverrides().isEmpty()) {
            JsonElementBuildersKt.putJsonObject(addJsonObject, "visionOverrides", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$98(provider, (JsonObjectBuilder) obj);
                }
            });
        }
        if (!provider.getTypedModels().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(addJsonObject, "typedModels", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$100(provider, (JsonArrayBuilder) obj);
                }
            });
        }
        if (!provider.getTtsModels().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(addJsonObject, "ttsModels", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$102(provider, (JsonArrayBuilder) obj);
                }
            });
        }
        final List<ListedModel> models = provider.getModels();
        if (models != null) {
            JsonElementBuildersKt.putJsonArray(addJsonObject, "models", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125(models, (JsonArrayBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$90(Provider provider, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry<String, OpenAiServiceTier> entry : provider.getServiceTiers().entrySet()) {
            JsonElementBuildersKt.put(putJsonObject, entry.getKey(), entry.getValue().getRequestValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$92(Provider provider, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = provider.getVerifiedModels().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$97(Provider provider, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry<String, ModelContextSettings> entry : provider.getContextSettings().entrySet()) {
            String key = entry.getKey();
            final ModelContextSettings value = entry.getValue();
            JsonElementBuildersKt.putJsonObject(putJsonObject, key, new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$97$lambda$96(value, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$97$lambda$96(ModelContextSettings modelContextSettings, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        Integer windowTokens = modelContextSettings.getWindowTokens();
        if (windowTokens != null) {
            JsonElementBuildersKt.put(putJsonObject, "windowTokens", Integer.valueOf(windowTokens.intValue()));
        }
        Integer triggerTokens = modelContextSettings.getTriggerTokens();
        if (triggerTokens != null) {
            JsonElementBuildersKt.put(putJsonObject, "triggerTokens", Integer.valueOf(triggerTokens.intValue()));
        }
        Integer readTimeoutSeconds = modelContextSettings.getReadTimeoutSeconds();
        if (readTimeoutSeconds != null) {
            JsonElementBuildersKt.put(putJsonObject, "readTimeoutSeconds", Integer.valueOf(readTimeoutSeconds.intValue()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$98(Provider provider, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry<String, Boolean> entry : provider.getVisionOverrides().entrySet()) {
            JsonElementBuildersKt.put(putJsonObject, entry.getKey(), Boolean.valueOf(entry.getValue().booleanValue()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$100(Provider provider, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = provider.getTypedModels().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$102(Provider provider, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = provider.getTtsModels().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final ListedModel listedModel = (ListedModel) it.next();
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123(listedModel, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123(final ListedModel listedModel, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "id", listedModel.getId());
        if (listedModel.getDisplayName().length() > 0) {
            JsonElementBuildersKt.put(addJsonObject, "displayName", listedModel.getDisplayName());
        }
        Boolean toolCalls = listedModel.getToolCalls();
        if (toolCalls != null) {
            JsonElementBuildersKt.put(addJsonObject, "toolCalls", Boolean.valueOf(toolCalls.booleanValue()));
        }
        Boolean vision = listedModel.getVision();
        if (vision != null) {
            JsonElementBuildersKt.put(addJsonObject, "vision", Boolean.valueOf(vision.booleanValue()));
        }
        Integer contextTokens = listedModel.getContextTokens();
        if (contextTokens != null) {
            JsonElementBuildersKt.put(addJsonObject, "contextTokens", Integer.valueOf(contextTokens.intValue()));
        }
        Boolean reasoning = listedModel.getReasoning();
        if (reasoning != null) {
            JsonElementBuildersKt.put(addJsonObject, "reasoning", Boolean.valueOf(reasoning.booleanValue()));
        }
        final List<String> reasoningEfforts = listedModel.getReasoningEfforts();
        if (reasoningEfforts != null) {
            JsonElementBuildersKt.putJsonArray(addJsonObject, "reasoningEfforts", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$109$lambda$108(reasoningEfforts, (JsonArrayBuilder) obj);
                }
            });
        }
        final List<String> thinkingTypes = listedModel.getThinkingTypes();
        if (thinkingTypes != null) {
            JsonElementBuildersKt.putJsonArray(addJsonObject, "thinkingTypes", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$112$lambda$111(thinkingTypes, (JsonArrayBuilder) obj);
                }
            });
        }
        Boolean chat = listedModel.getChat();
        if (chat != null) {
            JsonElementBuildersKt.put(addJsonObject, "chat", Boolean.valueOf(chat.booleanValue()));
        }
        final ModelEndpoint endpoint = listedModel.getEndpoint();
        if (endpoint != null) {
            JsonElementBuildersKt.putJsonObject(addJsonObject, "api", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$116$lambda$115(endpoint, (JsonObjectBuilder) obj);
                }
            });
        }
        if (!listedModel.getUnsupportedApis().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(addJsonObject, "unsupportedApis", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$118(listedModel, (JsonArrayBuilder) obj);
                }
            });
        }
        final List<ModelProtocol> protocols = listedModel.getProtocols();
        if (protocols != null) {
            if (protocols.isEmpty()) {
                protocols = null;
            }
            if (protocols != null) {
                JsonElementBuildersKt.putJsonArray(addJsonObject, "protocols", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderPersistenceKt.configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$121(protocols, (JsonArrayBuilder) obj);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$109$lambda$108(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$112$lambda$111(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$116$lambda$115(ModelEndpoint modelEndpoint, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "protocol", modelEndpoint.getProtocol().getWire());
        JsonElementBuildersKt.put(putJsonObject, "baseUrl", modelEndpoint.getBaseUrl());
        String reasoningField = modelEndpoint.getReasoningField();
        if (reasoningField != null) {
            JsonElementBuildersKt.put(putJsonObject, "reasoningField", reasoningField);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$118(ListedModel listedModel, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = listedModel.getUnsupportedApis().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$129$lambda$128$lambda$127$lambda$126$lambda$125$lambda$124$lambda$123$lambda$122$lambda$121(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, ((ModelProtocol) it.next()).getWire());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$132(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final ProviderConfig providerConfig = (ProviderConfig) it.next();
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$132$lambda$131$lambda$130(providerConfig, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$132$lambda$131$lambda$130(ProviderConfig providerConfig, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "id", providerConfig.getId());
        JsonElementBuildersKt.put(addJsonObject, "providerId", providerConfig.getProviderId());
        JsonElementBuildersKt.put(addJsonObject, "name", providerConfig.getName());
        JsonElementBuildersKt.put(addJsonObject, "kind", providerConfig.getKind().name());
        JsonElementBuildersKt.put(addJsonObject, "baseUrl", providerConfig.getBaseUrl());
        JsonElementBuildersKt.put(addJsonObject, ProviderStore.USE_MODEL, providerConfig.getModel());
        JsonElementBuildersKt.put(addJsonObject, "toolCalls", Boolean.valueOf(providerConfig.getCapabilities().getToolCalls()));
        JsonElementBuildersKt.put(addJsonObject, "vision", Boolean.valueOf(providerConfig.getCapabilities().getVision()));
        JsonElementBuildersKt.put(addJsonObject, "contextTokens", Integer.valueOf(providerConfig.getCapabilities().getContextTokens()));
        JsonElementBuildersKt.put(addJsonObject, "reasoning", Boolean.valueOf(providerConfig.getCapabilities().getReasoning()));
        JsonElementBuildersKt.put(addJsonObject, "groundingVerified", Boolean.valueOf(providerConfig.getCapabilities().getGroundingVerified()));
        JsonElementBuildersKt.put(addJsonObject, "promptCaching", providerConfig.getCapabilities().getPromptCaching().getWire());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$145(List list, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final ModelGroup modelGroup = (ModelGroup) it.next();
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$145$lambda$144$lambda$143(modelGroup, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$145$lambda$144$lambda$143(final ModelGroup modelGroup, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "id", modelGroup.getId());
        JsonElementBuildersKt.put(addJsonObject, "name", modelGroup.getName());
        JsonElementBuildersKt.put(addJsonObject, "strategy", modelGroup.getStrategy().getWire());
        JsonElementBuildersKt.put(addJsonObject, "sticky", Boolean.valueOf(modelGroup.getSticky()));
        if (modelGroup.getRaceReadOnly()) {
            JsonElementBuildersKt.put(addJsonObject, "raceReadOnly", (Boolean) true);
        }
        JsonElementBuildersKt.putJsonArray(addJsonObject, "members", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderPersistenceKt.configJson$lambda$160$lambda$145$lambda$144$lambda$143$lambda$137(modelGroup, (JsonArrayBuilder) obj);
            }
        });
        final GroupLimits limits = modelGroup.getLimits();
        if (!Intrinsics.areEqual(limits, new GroupLimits(null, null, null, null, 15, null))) {
            JsonElementBuildersKt.putJsonObject(addJsonObject, "limits", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$145$lambda$144$lambda$143$lambda$142(limits, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$145$lambda$144$lambda$143$lambda$137(ModelGroup modelGroup, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (final GroupMember groupMember : modelGroup.getMembers()) {
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$145$lambda$144$lambda$143$lambda$137$lambda$136$lambda$135(groupMember, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$145$lambda$144$lambda$143$lambda$137$lambda$136$lambda$135(GroupMember groupMember, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "config", groupMember.getConfigId());
        JsonElementBuildersKt.put(addJsonObject, "priority", Integer.valueOf(groupMember.getPriority()));
        JsonElementBuildersKt.put(addJsonObject, "weight", Integer.valueOf(groupMember.getWeight()));
        if (!groupMember.getEnabled()) {
            JsonElementBuildersKt.put(addJsonObject, PocketGuardManager.ENABLED, (Boolean) false);
        }
        String reasoningEffort = groupMember.getReasoningEffort();
        if (reasoningEffort != null) {
            JsonElementBuildersKt.put(addJsonObject, "reasoningEffort", reasoningEffort);
        }
        Integer costRank = groupMember.getCostRank();
        if (costRank != null) {
            JsonElementBuildersKt.put(addJsonObject, "costRank", Integer.valueOf(costRank.intValue()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$145$lambda$144$lambda$143$lambda$142(GroupLimits groupLimits, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        Integer requestsPerMinute = groupLimits.getRequestsPerMinute();
        if (requestsPerMinute != null) {
            JsonElementBuildersKt.put(putJsonObject, "requestsPerMinute", Integer.valueOf(requestsPerMinute.intValue()));
        }
        Integer maxConcurrent = groupLimits.getMaxConcurrent();
        if (maxConcurrent != null) {
            JsonElementBuildersKt.put(putJsonObject, "maxConcurrent", Integer.valueOf(maxConcurrent.intValue()));
        }
        Long dailyTokens = groupLimits.getDailyTokens();
        if (dailyTokens != null) {
            JsonElementBuildersKt.put(putJsonObject, "dailyTokens", Long.valueOf(dailyTokens.longValue()));
        }
        Long dailyCostMicros = groupLimits.getDailyCostMicros();
        if (dailyCostMicros != null) {
            JsonElementBuildersKt.put(putJsonObject, "dailyCostMicros", Long.valueOf(dailyCostMicros.longValue()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$159(final RoleChoices roleChoices, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (final ModelRole modelRole : ModelRole.getEntries()) {
            final RoleChoice roleChoice = roleChoices.get(modelRole);
            if (roleChoice instanceof RoleChoice.Model) {
                JsonElementBuildersKt.putJsonObject(putJsonObject, modelRole.name(), new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderPersistenceKt.configJson$lambda$160$lambda$159$lambda$152$lambda$147(roleChoice, roleChoices, modelRole, (JsonObjectBuilder) obj);
                    }
                });
            } else if (roleChoice instanceof RoleChoice.Group) {
                JsonElementBuildersKt.putJsonObject(putJsonObject, modelRole.name(), new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderPersistenceKt.configJson$lambda$160$lambda$159$lambda$152$lambda$149(roleChoice, roleChoices, modelRole, (JsonObjectBuilder) obj);
                    }
                });
            } else if (Intrinsics.areEqual(roleChoice, RoleChoice.SameAsMain.INSTANCE)) {
                JsonElementBuildersKt.putJsonObject(putJsonObject, modelRole.name(), new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderPersistenceKt.configJson$lambda$160$lambda$159$lambda$152$lambda$150((JsonObjectBuilder) obj);
                    }
                });
            } else if (Intrinsics.areEqual(roleChoice, RoleChoice.Off.INSTANCE)) {
                JsonElementBuildersKt.putJsonObject(putJsonObject, modelRole.name(), new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProviderPersistenceKt.configJson$lambda$160$lambda$159$lambda$152$lambda$151((JsonObjectBuilder) obj);
                    }
                });
            } else {
                if (roleChoice != null) {
                    throw new NoWhenBranchMatchedException();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        if (!roleChoices.getMainFallbacks().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(putJsonObject, "MainFallbacks", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$159$lambda$154(roleChoices, (JsonArrayBuilder) obj);
                }
            });
        }
        if (!roleChoices.getVisionFallbacks().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(putJsonObject, "VisionFallbacks", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$159$lambda$156(roleChoices, (JsonArrayBuilder) obj);
                }
            });
        }
        if (!roleChoices.getLightFallbacks().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(putJsonObject, "LightFallbacks", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$159$lambda$158(roleChoices, (JsonArrayBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$159$lambda$152$lambda$147(RoleChoice roleChoice, RoleChoices roleChoices, ModelRole modelRole, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "use", ProviderStore.USE_MODEL);
        JsonElementBuildersKt.put(putJsonObject, "config", ((RoleChoice.Model) roleChoice).getConfigId());
        String str = roleChoices.getReasoningEfforts().get(modelRole);
        if (str != null) {
            JsonElementBuildersKt.put(putJsonObject, "reasoningEffort", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$159$lambda$152$lambda$149(RoleChoice roleChoice, RoleChoices roleChoices, ModelRole modelRole, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "use", ProviderStore.USE_GROUP);
        JsonElementBuildersKt.put(putJsonObject, ProviderStore.USE_GROUP, ((RoleChoice.Group) roleChoice).getGroupId());
        String str = roleChoices.getReasoningEfforts().get(modelRole);
        if (str != null) {
            JsonElementBuildersKt.put(putJsonObject, "reasoningEffort", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$159$lambda$152$lambda$150(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "use", "main");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$159$lambda$152$lambda$151(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "use", ProviderStore.USE_NONE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$159$lambda$154(RoleChoices roleChoices, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = roleChoices.getMainFallbacks().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$159$lambda$156(RoleChoices roleChoices, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = roleChoices.getVisionFallbacks().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configJson$lambda$160$lambda$159$lambda$158(RoleChoices roleChoices, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = roleChoices.getLightFallbacks().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    public static final void writeAtomically(ProviderStore providerStore, File f, String text) throws IOException {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(text, "text");
        File file = new File(f.getParentFile(), f.getName() + ".tmp");
        FilesKt.writeText$default(file, text, null, 2, null);
        Files.move(file.toPath(), f.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
    }

    public static final String encode(ProviderStore providerStore, byte[] b) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(b, "b");
        return Base64.getEncoder().encodeToString(b);
    }

    public static final byte[] decode(ProviderStore providerStore, String s) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        return Base64.getDecoder().decode(s);
    }

    public static final String configJson(ProviderStore providerStore, final List<Provider> providers, final List<ProviderConfig> configs, final RoleChoices roles, final List<ModelGroup> groups) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(configs, "configs");
        Intrinsics.checkNotNullParameter(roles, "roles");
        Intrinsics.checkNotNullParameter(groups, "groups");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "services", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderPersistenceKt.configJson$lambda$160$lambda$129(providers, (JsonArrayBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "providers", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderPersistenceKt.configJson$lambda$160$lambda$132(configs, (JsonArrayBuilder) obj);
            }
        });
        if (!groups.isEmpty()) {
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "groups", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProviderPersistenceKt.configJson$lambda$160$lambda$145(groups, (JsonArrayBuilder) obj);
                }
            });
        }
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "uses", new Function1() { // from class: com.wangzan101.mika.settings.ProviderPersistenceKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProviderPersistenceKt.configJson$lambda$160$lambda$159(roles, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }

    public static final String keysJson(ProviderStore providerStore) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry<String, String> entry : providerStore.getKeys$app_release().entrySet()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, entry.getKey(), entry.getValue());
        }
        return jsonObjectBuilder.build().toString();
    }
}
