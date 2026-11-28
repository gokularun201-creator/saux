package com.wangzan101.mika.voice.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModelLists.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ \u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelRefresher;", "", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "resolver", "Lcom/wangzan101/mika/voice/model/VoiceAccountResolver;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;Lcom/wangzan101/mika/voice/model/VoiceAccountResolver;)V", "refresh", "Lcom/wangzan101/mika/voice/model/VoiceListRefresh;", "serviceId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addManual", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "id", "cap", "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "selectedIds", "", "snapshot", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceModelRefresher {
    public static final int $stable = 8;
    private final VoiceCatalogStore catalog;
    private final VoiceAccountResolver resolver;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.VoiceModelRefresher$refresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceModelLists.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.model.VoiceModelRefresher", f = "VoiceModelLists.kt", i = {0, 0}, l = {139}, m = "refresh", n = {"serviceId", "vendor"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceModelRefresher.this.refresh(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel addManual$lambda$6(VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public VoiceModelRefresher(VoiceCatalogStore catalog, VoiceAccountResolver resolver) {
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.catalog = catalog;
        this.resolver = resolver;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object refresh(String str, Continuation<? super VoiceListRefresh> continuation) {
        AnonymousClass1 anonymousClass1;
        VoiceVendor voiceVendorForService;
        VoiceModelLister lister;
        Object next;
        Object list;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                voiceVendorForService = VoiceVendors.INSTANCE.forService(str);
                if (voiceVendorForService != null && (lister = voiceVendorForService.getLister()) != null) {
                    VoiceCatalogSnapshot value = this.catalog.getState().getValue();
                    Iterator<T> it = value.getServices().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((VoiceService) next).getId(), str));
                    VoiceService voiceService = (VoiceService) next;
                    if (voiceService == null) {
                        return new VoiceListRefresh.Failed(new VoiceModelError.IncompleteConfig("Voice service is not registered"));
                    }
                    List<VoiceModel> models = value.getModels();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : models) {
                        if (Intrinsics.areEqual(((VoiceModel) obj2).getServiceId(), str)) {
                            arrayList.add(obj2);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    VoiceCredentials credentials = this.resolver.resolve(voiceService).getCredentials();
                    anonymousClass1.L$0 = str;
                    anonymousClass1.L$1 = voiceVendorForService;
                    anonymousClass1.label = 1;
                    list = lister.list(voiceService, credentials, arrayList2, anonymousClass1);
                    if (list == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return VoiceListRefresh.NoList.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            VoiceVendor voiceVendor = (VoiceVendor) anonymousClass1.L$1;
            String str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            voiceVendorForService = voiceVendor;
            str = str2;
            list = obj;
            VoiceListing voiceListing = (VoiceListing) list;
            VoiceCatalogSnapshot value2 = this.catalog.getState().getValue();
            VoiceModelLists voiceModelLists = VoiceModelLists.INSTANCE;
            List<VoiceModel> models2 = value2.getModels();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : models2) {
                if (Intrinsics.areEqual(((VoiceModel) obj3).getServiceId(), str)) {
                    arrayList3.add(obj3);
                }
            }
            List<VoiceModel> listMerge = voiceModelLists.merge(arrayList3, str, voiceListing, selectedIds(value2, str), voiceVendorForService.models(str), voiceVendorForService.getRetarget());
            this.catalog.replaceModels(str, listMerge);
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it2 = listMerge.iterator();
            while (it2.hasNext()) {
                TtsBinding tts = ((VoiceModel) it2.next()).getTts();
                if (tts != null) {
                    arrayList4.add(tts);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                CollectionsKt.addAll(arrayList5, ((TtsBinding) it3.next()).getVoices());
            }
            return new VoiceListRefresh.Done(listMerge.size(), CollectionsKt.distinct(arrayList5).size());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new VoiceListRefresh.Failed(VoiceModelError.INSTANCE.from(e2));
        }
    }

    public final VoiceModelRef addManual(String serviceId, String id, VoiceCapability cap) {
        Function1<VoiceModel, VoiceModel> retarget;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(cap, "cap");
        List<VoiceModel> models = this.catalog.getState().getValue().getModels();
        ArrayList arrayList = new ArrayList();
        for (Object obj : models) {
            if (Intrinsics.areEqual(((VoiceModel) obj).getServiceId(), serviceId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        VoiceVendor voiceVendorForService = VoiceVendors.INSTANCE.forService(serviceId);
        VoiceModelLists voiceModelLists = VoiceModelLists.INSTANCE;
        List<VoiceModel> listModels = voiceVendorForService != null ? voiceVendorForService.models(serviceId) : null;
        if (listModels == null) {
            listModels = CollectionsKt.emptyList();
        }
        List<VoiceModel> list = listModels;
        if (voiceVendorForService == null || (retarget = voiceVendorForService.getRetarget()) == null) {
            retarget = new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceModelRefresher$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VoiceModelRefresher.addManual$lambda$6((VoiceModel) obj2);
                }
            };
        }
        VoiceModel voiceModelManual = voiceModelLists.manual(arrayList2, serviceId, id, cap, list, retarget);
        if (voiceModelManual == null) {
            return null;
        }
        this.catalog.upsertModel(voiceModelManual);
        return new VoiceModelRef(serviceId, voiceModelManual.getId(), cap);
    }

    private final Set<String> selectedIds(VoiceCatalogSnapshot snapshot, String serviceId) {
        VoiceSelections selections = snapshot.getSelections();
        VoiceModelRef[] voiceModelRefArr = new VoiceModelRef[6];
        SttSelection stt = selections.getStt();
        SttSelection.Model model = stt instanceof SttSelection.Model ? (SttSelection.Model) stt : null;
        voiceModelRefArr[0] = model != null ? model.getRef() : null;
        voiceModelRefArr[1] = selections.getTts();
        voiceModelRefArr[2] = selections.getRealtime();
        voiceModelRefArr[3] = selections.getCallRealtime();
        voiceModelRefArr[4] = selections.getCallStt();
        voiceModelRefArr[5] = selections.getCallTts();
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) voiceModelRefArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (Intrinsics.areEqual(((VoiceModelRef) obj).getServiceId(), serviceId)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((VoiceModelRef) it.next()).getModelId());
        }
        return hashSet;
    }
}
