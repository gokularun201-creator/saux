package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.KeyPoolManager;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: ProviderKeys.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002\u001a\u001a\u0010\u0005\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002\u001a\u001a\u0010\b\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002\u001a\u0014\u0010\n\u001a\u0004\u0018\u00010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002\u001a\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0002*\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002\u001a\u0014\u0010\r\u001a\u0004\u0018\u00010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002\u001a\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0002*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u001c\u0010\u0013\u001a\u00020\u0014*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\u0012\u0010\u0015\u001a\u00020\u0014*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002\u001a\u001c\u0010\u0016\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0000\u001a\u001a\u0010\u0017\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¨\u0006\u0018"}, d2 = {"providerKeys", "", "", "Lcom/wangzan101/mika/settings/ProviderStore;", "providerId", "addProviderKey", "", "newKey", "removeProviderKey", "keyToRemove", "activeApiKey", VoiceVendors.F_API_KEY, "configId", "providerKey", "allowanceKey", "provider", "Lcom/wangzan101/mika/settings/Provider;", "revision", "", "matchesAllowanceConnection", "", "hasKey", "setKey", "updateProviderKey", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderKeysKt {
    public static final List<String> providerKeys(ProviderStore providerStore, String providerId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        String strProviderKey = providerKey(providerStore, providerId);
        return strProviderKey == null ? CollectionsKt.emptyList() : KeyPoolManager.INSTANCE.getShared().parseKeys(strProviderKey);
    }

    public static final void addProviderKey(ProviderStore providerStore, String providerId, String newKey) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(newKey, "newKey");
        synchronized (providerStore) {
            setKey(providerStore, providerId, CollectionsKt.joinToString$default(CollectionsKt.distinct(CollectionsKt.plus((Collection) providerKeys(providerStore, providerId), (Iterable) KeyPoolManager.INSTANCE.getShared().parseKeys(newKey))), ", ", null, null, 0, null, null, 62, null));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void removeProviderKey(ProviderStore providerStore, String providerId, String keyToRemove) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(keyToRemove, "keyToRemove");
        synchronized (providerStore) {
            List<String> listProviderKeys = providerKeys(providerStore, providerId);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listProviderKeys) {
                if (!Intrinsics.areEqual((String) obj, keyToRemove)) {
                    arrayList.add(obj);
                }
            }
            setKey(providerStore, providerId, CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final String activeApiKey(ProviderStore providerStore, String providerId) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        String strProviderKey = providerKey(providerStore, providerId);
        if (strProviderKey == null) {
            return null;
        }
        KeyPoolManager.INSTANCE.getShared().register(providerId, strProviderKey);
        String activeKey = KeyPoolManager.INSTANCE.getShared().getActiveKey(providerId);
        return activeKey == null ? (String) CollectionsKt.firstOrNull((List) providerKeys(providerStore, providerId)) : activeKey;
    }

    public static final String apiKey(ProviderStore providerStore, String configId) {
        Object next;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(configId, "configId");
        Iterator<T> it = providerStore.get_configs$app_release().getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), configId));
        ProviderConfig providerConfig = (ProviderConfig) next;
        if (providerConfig != null) {
            return activeApiKey(providerStore, providerConfig.getProviderId());
        }
        return null;
    }

    public static final String providerKey(ProviderStore providerStore, String providerId) {
        String str;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        synchronized (providerStore) {
            str = providerStore.getKeys$app_release().get(providerId);
        }
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyCipher cipher = providerStore.getCipher();
            byte[] bArrDecode = ProviderPersistenceKt.decode(providerStore, str);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            objM9749constructorimpl = Result.m9749constructorimpl(new String(cipher.decrypt(bArrDecode), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public static final String allowanceKey(ProviderStore providerStore, Provider provider, long j) {
        String strProviderKey;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        synchronized (providerStore) {
            strProviderKey = matchesAllowanceConnection(providerStore, provider, j) ? providerKey(providerStore, provider.getId()) : null;
        }
        return strProviderKey;
    }

    public static final boolean matchesAllowanceConnection(ProviderStore providerStore, Provider provider, long j) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Provider provider2 = providerStore.provider(provider.getId());
        if (provider2 == null || !Intrinsics.areEqual(provider2.getBaseUrl(), provider.getBaseUrl()) || provider2.getKind() != provider.getKind() || !Intrinsics.areEqual(provider2.getSignIn(), provider.getSignIn())) {
            return false;
        }
        Long l = providerStore.get_providerKeyRevisions$app_release().getValue().get(provider.getId());
        return (l != null ? l.longValue() : 0L) == j;
    }

    public static final boolean hasKey(ProviderStore providerStore, String providerId) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        synchronized (providerStore) {
            zContainsKey = providerStore.getKeys$app_release().containsKey(providerId);
        }
        return zContainsKey;
    }

    public static final void setKey(ProviderStore providerStore, String providerId, String apiKey) throws IOException {
        Map<String, String> mapPlus;
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (apiKey.length() == 0) {
            mapPlus = MapsKt.minus(providerStore.getKeys$app_release(), providerId);
        } else {
            Map<String, String> keys$app_release = providerStore.getKeys$app_release();
            KeyCipher cipher = providerStore.getCipher();
            byte[] bytes = apiKey.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            mapPlus = MapsKt.plus(keys$app_release, TuplesKt.to(providerId, ProviderPersistenceKt.encode(providerStore, cipher.encrypt(bytes))));
        }
        providerStore.setKeys$app_release(mapPlus);
        ProviderPersistenceKt.writeAtomically(providerStore, providerStore.getKeyFile(), ProviderPersistenceKt.keysJson(providerStore));
        Map<String, Long> value = providerStore.get_providerKeyRevisions$app_release().getValue();
        MutableStateFlow<Map<String, Long>> mutableStateFlow = providerStore.get_providerKeyRevisions$app_release();
        Long l = value.get(providerId);
        mutableStateFlow.setValue(MapsKt.plus(value, TuplesKt.to(providerId, Long.valueOf((l != null ? l.longValue() : 0L) + 1))));
        KeyPoolManager.INSTANCE.getShared().register(providerId, apiKey);
    }

    public static final void updateProviderKey(ProviderStore providerStore, String providerId, String apiKey) {
        Intrinsics.checkNotNullParameter(providerStore, "<this>");
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        synchronized (providerStore) {
            if (providerStore.provider(providerId) != null) {
                setKey(providerStore, providerId, apiKey);
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
