package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceAccountManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceAccountManager;", "", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "owned", "Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;Lcom/wangzan101/mika/voice/model/VoiceCredentialStore;)V", "saveVoiceAccount", "Lcom/wangzan101/mika/voice/model/VoiceService;", NotificationCompat.CATEGORY_SERVICE, "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "providerVoiceUsage", "", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "providerId", "", "deleteProviderWithVoiceUsage", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceAccountManager {
    public static final int $stable = 8;
    private final VoiceCatalogStore catalog;
    private final VoiceCredentialStore owned;

    public VoiceAccountManager(VoiceCatalogStore catalog, VoiceCredentialStore owned) {
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(owned, "owned");
        this.catalog = catalog;
        this.owned = owned;
    }

    public static /* synthetic */ VoiceService saveVoiceAccount$default(VoiceAccountManager voiceAccountManager, VoiceService voiceService, VoiceCredentials voiceCredentials, int i, Object obj) {
        if ((i & 2) != 0) {
            voiceCredentials = null;
        }
        return voiceAccountManager.saveVoiceAccount(voiceService, voiceCredentials);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f4  */
    public final synchronized VoiceService saveVoiceAccount(VoiceService service, VoiceCredentials credentials) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(service, "service");
        if (StringsKt.isBlank(service.getId()) || StringsKt.isBlank(service.getName())) {
            throw new IllegalArgumentException("Voice service identity is incomplete".toString());
        }
        VoiceAccount account = service.getAccount();
        if (account instanceof VoiceAccount.ExistingProvider) {
            if (StringsKt.isBlank(((VoiceAccount.ExistingProvider) account).getProviderId())) {
                throw new IllegalArgumentException("Voice provider account is incomplete".toString());
            }
        } else if (account instanceof VoiceAccount.VoiceOwned) {
            if (StringsKt.isBlank(((VoiceAccount.VoiceOwned) account).getSecretId())) {
                throw new IllegalArgumentException("Voice owned account is incomplete".toString());
            }
        } else if (!Intrinsics.areEqual(account, VoiceAccount.None.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterator<T> it = this.catalog.getState().getValue().getServices().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((VoiceService) next).getId(), service.getId()));
        VoiceService voiceService = (VoiceService) next;
        VoiceAccount account2 = voiceService != null ? voiceService.getAccount() : null;
        boolean z = true;
        boolean z2 = !Intrinsics.areEqual(account2, service.getAccount());
        if ((service.getAccount() instanceof VoiceAccount.VoiceOwned) && credentials != null && credentials.getConfigured()) {
            String strConfigurationToken = this.owned.configurationToken(((VoiceAccount.VoiceOwned) service.getAccount()).getSecretId());
            this.owned.save(((VoiceAccount.VoiceOwned) service.getAccount()).getSecretId(), credentials);
            if (Intrinsics.areEqual(this.owned.configurationToken(((VoiceAccount.VoiceOwned) service.getAccount()).getSecretId()), strConfigurationToken)) {
                z = z2;
            }
        } else {
            z = z2;
        }
        if (z) {
            this.catalog.invalidateVerification(service.getId());
        }
        this.catalog.upsertService(service);
        Iterator<T> it2 = this.catalog.getState().getValue().getServices().iterator();
        while (it2.hasNext()) {
            next2 = it2.next();
            if (Intrinsics.areEqual(((VoiceService) next2).getId(), service.getId())) {
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
        return (VoiceService) next2;
    }

    public final List<VoiceModelRef> providerVoiceUsage(String providerId) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        VoiceCatalogSnapshot value = this.catalog.getState().getValue();
        List<VoiceService> services = value.getServices();
        ArrayList arrayList = new ArrayList();
        for (Object obj : services) {
            VoiceAccount account = ((VoiceService) obj).getAccount();
            VoiceAccount.ExistingProvider existingProvider = account instanceof VoiceAccount.ExistingProvider ? (VoiceAccount.ExistingProvider) account : null;
            if (Intrinsics.areEqual(existingProvider != null ? existingProvider.getProviderId() : null, providerId)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((VoiceService) it.next()).getId());
        }
        HashSet hashSet2 = hashSet;
        List<VoiceModel> models = value.getModels();
        ArrayList<VoiceModel> arrayList2 = new ArrayList();
        for (Object obj2 : models) {
            if (hashSet2.contains(((VoiceModel) obj2).getServiceId())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (VoiceModel voiceModel : arrayList2) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            if (voiceModel.getStt() != null) {
                listCreateListBuilder.add(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.STT));
            }
            if (voiceModel.getTts() != null) {
                listCreateListBuilder.add(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.TTS));
            }
            if (voiceModel.getRealtime() != null) {
                listCreateListBuilder.add(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.REALTIME));
            }
            CollectionsKt.addAll(arrayList3, CollectionsKt.build(listCreateListBuilder));
        }
        return arrayList3;
    }

    public final synchronized List<VoiceModelRef> deleteProviderWithVoiceUsage(String providerId) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        VoiceCatalogSnapshot value = this.catalog.getState().getValue();
        List<VoiceService> services = value.getServices();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : services) {
            VoiceAccount account = ((VoiceService) obj).getAccount();
            VoiceAccount.ExistingProvider existingProvider = account instanceof VoiceAccount.ExistingProvider ? (VoiceAccount.ExistingProvider) account : null;
            if (Intrinsics.areEqual(existingProvider != null ? existingProvider.getProviderId() : null, providerId)) {
                arrayList2.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            hashSet.add(((VoiceService) it.next()).getId());
        }
        HashSet hashSet2 = hashSet;
        List<VoiceModel> models = value.getModels();
        ArrayList<VoiceModel> arrayList3 = new ArrayList();
        for (Object obj2 : models) {
            if (hashSet2.contains(((VoiceModel) obj2).getServiceId())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (VoiceModel voiceModel : arrayList3) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            if (voiceModel.getStt() != null) {
                listCreateListBuilder.add(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.STT));
            }
            if (voiceModel.getTts() != null) {
                listCreateListBuilder.add(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.TTS));
            }
            if (voiceModel.getRealtime() != null) {
                listCreateListBuilder.add(new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), VoiceCapability.REALTIME));
            }
            CollectionsKt.addAll(arrayList4, CollectionsKt.build(listCreateListBuilder));
        }
        arrayList = arrayList4;
        this.catalog.deleteServices(hashSet2);
        return arrayList;
    }
}
