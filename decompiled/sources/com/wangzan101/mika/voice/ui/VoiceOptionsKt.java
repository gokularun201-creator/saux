package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.voice.model.ProviderVoiceOffers;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.RealtimeProtocol;
import com.wangzan101.mika.voice.model.SttBinding;
import com.wangzan101.mika.voice.model.SttProtocol;
import com.wangzan101.mika.voice.model.SttSelectionController;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.TtsSelectionController;
import com.wangzan101.mika.voice.model.VoiceAccount;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceCatalogSnapshot;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import com.wangzan101.mika.voice.model.VoiceService;
import com.wangzan101.mika.voice.model.VoiceVerification;
import com.wangzan101.mika.voice.model.VoiceVerificationRecord;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VoiceOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001\u001a\u0014\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0001*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u000e"}, d2 = {"voiceOptions", "", "Lcom/wangzan101/mika/voice/ui/VoiceOption;", PluginManifest.KIND_CAPABILITY, "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "snapshot", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "providers", "Lcom/wangzan101/mika/settings/Provider;", "supports", "", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "traits", "Lcom/wangzan101/mika/voice/ui/VoiceTrait;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceOptionsKt {

    /* JADX INFO: compiled from: VoiceOptions.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[SttProtocol.values().length];
            try {
                iArr[SttProtocol.AndroidSystem.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SttProtocol.DoubaoStreaming.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SttProtocol.FunAsrStreaming.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SttProtocol.BailianStreaming.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SttProtocol.AudioTranscriptions.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SttProtocol.ChatInputAudio.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SttProtocol.GeminiInline.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SttProtocol.ElevenLabsUpload.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SttProtocol.DeepgramUpload.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SttProtocol.AzureShortAudio.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SttProtocol.TencentSentence.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SttProtocol.XfyunDictation.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TtsProtocol.values().length];
            try {
                iArr2[TtsProtocol.AndroidSystem.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[TtsProtocol.OpenAiSpeech.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[TtsProtocol.GeminiTts.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RealtimeProtocol.values().length];
            try {
                iArr3[RealtimeProtocol.VolcDuplex.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[RealtimeProtocol.OpenAiRealtime.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[VoiceCapability.values().length];
            try {
                iArr4[VoiceCapability.STT.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[VoiceCapability.TTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[VoiceCapability.REALTIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public static final List<VoiceOption> voiceOptions(VoiceCapability capability, VoiceCatalogSnapshot snapshot, List<Provider> providers) {
        VoiceOption voiceOption;
        Object next;
        VoiceSource.Device service;
        VoiceSource.ChatAccount chatAccount;
        boolean z;
        String name;
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(providers, "providers");
        List<Provider> list = providers;
        int i = 10;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((Provider) obj).getId(), obj);
        }
        List<VoiceModel> models = snapshot.getModels();
        ArrayList<VoiceModel> arrayList = new ArrayList();
        for (Object obj2 : models) {
            if (supports((VoiceModel) obj2, capability)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (VoiceModel voiceModel : arrayList) {
            Iterator<T> it = snapshot.getServices().iterator();
            do {
                voiceOption = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((VoiceService) next).getId(), voiceModel.getServiceId()));
            VoiceService voiceService = (VoiceService) next;
            if (voiceService != null) {
                VoiceModelRef voiceModelRef = new VoiceModelRef(voiceModel.getServiceId(), voiceModel.getId(), capability);
                VoiceAccount account = voiceService.getAccount();
                if (account instanceof VoiceAccount.ExistingProvider) {
                    Provider provider = (Provider) linkedHashMap.get(((VoiceAccount.ExistingProvider) account).getProviderId());
                    if (provider == null || (name = provider.getName()) == null) {
                        name = voiceService.getName();
                    }
                    chatAccount = new VoiceSource.ChatAccount(name);
                } else {
                    if (Intrinsics.areEqual(voiceModelRef, SttSelectionController.INSTANCE.getSYSTEM_STT_REF()) || Intrinsics.areEqual(voiceModelRef, TtsSelectionController.INSTANCE.getSYSTEM_TTS_REF())) {
                        service = VoiceSource.Device.INSTANCE;
                    } else {
                        service = new VoiceSource.Service(voiceService.getName());
                    }
                    chatAccount = service;
                }
                List<VoiceVerificationRecord> verifications = snapshot.getVerifications();
                if (!(verifications instanceof Collection) || !verifications.isEmpty()) {
                    Iterator<T> it2 = verifications.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        VoiceVerificationRecord voiceVerificationRecord = (VoiceVerificationRecord) it2.next();
                        if (Intrinsics.areEqual(voiceVerificationRecord.getRef(), voiceModelRef) && voiceVerificationRecord.getScope().length() == 0 && voiceVerificationRecord.getStatus() == VoiceVerification.Verified) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                voiceOption = new VoiceOption(voiceModelRef, voiceModel, chatAccount, traits(voiceModel, capability), z, null, null, 96, null);
            }
            if (voiceOption != null) {
                arrayList2.add(voiceOption);
            }
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList();
        for (Provider provider2 : list) {
            List<VoiceModel> listOffers = ProviderVoiceOffers.INSTANCE.offers(provider2);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : listOffers) {
                VoiceModel voiceModel2 = (VoiceModel) obj3;
                if (supports(voiceModel2, capability)) {
                    ArrayList arrayList6 = arrayList3;
                    if (!(arrayList6 instanceof Collection) || !arrayList6.isEmpty()) {
                        Iterator it3 = arrayList6.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                VoiceOption voiceOption2 = (VoiceOption) it3.next();
                                if (Intrinsics.areEqual(voiceOption2.getRef().getServiceId(), voiceModel2.getServiceId()) && Intrinsics.areEqual(voiceOption2.getRef().getModelId(), voiceModel2.getId())) {
                                    break;
                                }
                            }
                        }
                    }
                    arrayList5.add(obj3);
                    break;
                }
            }
            ArrayList<VoiceModel> arrayList7 = arrayList5;
            ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, i));
            for (VoiceModel voiceModel3 : arrayList7) {
                arrayList8.add(new VoiceOption(new VoiceModelRef(voiceModel3.getServiceId(), voiceModel3.getId(), capability), voiceModel3, new VoiceSource.ChatAccount(provider2.getName()), traits(voiceModel3, capability), false, provider2, voiceModel3));
            }
            CollectionsKt.addAll(arrayList4, arrayList8);
            i = 10;
        }
        return CollectionsKt.sortedWith(CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4), new Comparator() { // from class: com.wangzan101.mika.voice.ui.VoiceOptionsKt$voiceOptions$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(!Intrinsics.areEqual(((VoiceOption) t).getSource(), VoiceSource.Device.INSTANCE) ? 1 : 0), Integer.valueOf(!Intrinsics.areEqual(((VoiceOption) t2).getSource(), VoiceSource.Device.INSTANCE) ? 1 : 0));
            }
        });
    }

    private static final boolean supports(VoiceModel voiceModel, VoiceCapability voiceCapability) {
        return voiceModel.getCapabilities().contains(voiceCapability);
    }

    public static final List<VoiceTrait> traits(VoiceModel voiceModel, VoiceCapability capability) {
        Intrinsics.checkNotNullParameter(voiceModel, "<this>");
        Intrinsics.checkNotNullParameter(capability, "capability");
        int i = WhenMappings.$EnumSwitchMapping$3[capability.ordinal()];
        if (i == 1) {
            SttBinding stt = voiceModel.getStt();
            SttProtocol protocol = stt != null ? stt.getProtocol() : null;
            switch (protocol != null ? WhenMappings.$EnumSwitchMapping$0[protocol.ordinal()] : -1) {
                case -1:
                    return CollectionsKt.emptyList();
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    return CollectionsKt.listOf((Object[]) new VoiceTrait[]{VoiceTrait.Live, VoiceTrait.Free});
                case 2:
                case 3:
                case 4:
                    return CollectionsKt.listOf(VoiceTrait.Live);
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    return CollectionsKt.listOf(VoiceTrait.AfterSpeech);
            }
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            RealtimeBinding realtime = voiceModel.getRealtime();
            RealtimeProtocol protocol2 = realtime != null ? realtime.getProtocol() : null;
            int i2 = protocol2 == null ? -1 : WhenMappings.$EnumSwitchMapping$2[protocol2.ordinal()];
            if (i2 == -1) {
                return CollectionsKt.emptyList();
            }
            if (i2 == 1) {
                return CollectionsKt.listOf(VoiceTrait.Interruptible);
            }
            if (i2 == 2) {
                return CollectionsKt.listOf((Object[]) new VoiceTrait[]{VoiceTrait.Interruptible, VoiceTrait.PhoneOnly});
            }
            throw new NoWhenBranchMatchedException();
        }
        TtsBinding tts = voiceModel.getTts();
        TtsProtocol protocol3 = tts != null ? tts.getProtocol() : null;
        int i3 = protocol3 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[protocol3.ordinal()];
        if (i3 == -1) {
            return CollectionsKt.emptyList();
        }
        if (i3 == 1) {
            return CollectionsKt.listOf(VoiceTrait.Free);
        }
        if (i3 == 2) {
            return CollectionsKt.listOf(VoiceTrait.StreamingRead);
        }
        if (i3 == 3) {
            return CollectionsKt.listOf(VoiceTrait.WholeRead);
        }
        return CollectionsKt.listOf(VoiceTrait.WholeRead);
    }
}
