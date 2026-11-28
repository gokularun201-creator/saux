package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: ProviderVoiceOffers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000f\u001a\u00020\u0010J&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/voice/model/ProviderVoiceOffers;", "", "<init>", "()V", "serviceId", "", "providerId", "offers", "", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "provider", "Lcom/wangzan101/mika/settings/Provider;", "pending", "Lcom/wangzan101/mika/voice/model/ProviderVoiceOffer;", "providers", "snapshot", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "adopt", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "offer", PluginManifest.KIND_CAPABILITY, "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "OPENAI_HOST", "GEMINI_HOST", "OPENAI_KINDS", "", "Lcom/wangzan101/mika/settings/ProviderConfig$Kind;", "OPENAI_STT", "OPENAI_TTS", "OPENAI_REALTIME", "GEMINI_STT", "GEMINI_TTS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderVoiceOffers {
    private static final String GEMINI_HOST = "generativelanguage.googleapis.com";
    private static final String GEMINI_STT = "gemini-2.5-flash";
    private static final String GEMINI_TTS = "gemini-2.5-flash-preview-tts";
    private static final String OPENAI_HOST = "api.openai.com";
    private static final String OPENAI_REALTIME = "gpt-realtime";
    private static final String OPENAI_STT = "gpt-4o-transcribe";
    private static final String OPENAI_TTS = "gpt-4o-mini-tts";
    public static final ProviderVoiceOffers INSTANCE = new ProviderVoiceOffers();
    private static final Set<ProviderConfig.Kind> OPENAI_KINDS = SetsKt.setOf((Object[]) new ProviderConfig.Kind[]{ProviderConfig.Kind.OpenAiCompat, ProviderConfig.Kind.OpenAiResponses});
    public static final int $stable = 8;

    private ProviderVoiceOffers() {
    }

    public final String serviceId(String providerId) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        return "provider:" + providerId;
    }

    public final List<VoiceModel> offers(Provider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(provider.getBaseUrl());
        if (httpUrl != null && httpUrl.getIsHttps()) {
            String strServiceId = serviceId(provider.getId());
            if (Intrinsics.areEqual(httpUrl.host(), OPENAI_HOST) && OPENAI_KINDS.contains(provider.getKind())) {
                return CollectionsKt.listOf((Object[]) new VoiceModel[]{new VoiceModel(strServiceId, OPENAI_STT, OPENAI_STT, new SttBinding(SttProtocol.AudioTranscriptions, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null), new VoiceModel(strServiceId, OPENAI_TTS, OPENAI_TTS, (SttBinding) null, new TtsBinding(TtsProtocol.OpenAiSpeech, (String) null, (String) null, (String) null, (List) null, (Map) null, 62, (DefaultConstructorMarker) null), (RealtimeBinding) null, (VoiceModelOrigin) null, false, 232, (DefaultConstructorMarker) null), new VoiceModel(strServiceId, "gpt-realtime", "gpt-realtime", (SttBinding) null, (TtsBinding) null, new RealtimeBinding(RealtimeProtocol.OpenAiRealtime, (String) null, (String) null, 6, (DefaultConstructorMarker) null), (VoiceModelOrigin) null, false, 216, (DefaultConstructorMarker) null)});
            }
            if (Intrinsics.areEqual(httpUrl.host(), GEMINI_HOST) && provider.getKind() == ProviderConfig.Kind.Gemini) {
                return CollectionsKt.listOf((Object[]) new VoiceModel[]{new VoiceModel(strServiceId, GEMINI_STT, GEMINI_STT, new SttBinding(SttProtocol.GeminiInline, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null), new VoiceModel(strServiceId, GEMINI_TTS, GEMINI_TTS, (SttBinding) null, new TtsBinding(TtsProtocol.GeminiTts, (String) null, (String) null, (String) null, (List) null, (Map) null, 62, (DefaultConstructorMarker) null), (RealtimeBinding) null, (VoiceModelOrigin) null, false, 232, (DefaultConstructorMarker) null)});
            }
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.emptyList();
    }

    public final List<ProviderVoiceOffer> pending(List<Provider> providers, VoiceCatalogSnapshot snapshot) {
        Object next;
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        ArrayList arrayList = new ArrayList();
        for (Provider provider : providers) {
            List<VoiceModel> listOffers = INSTANCE.offers(provider);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listOffers) {
                VoiceModel voiceModel = (VoiceModel) obj;
                Iterator<T> it = snapshot.getModels().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    VoiceModel voiceModel2 = (VoiceModel) next;
                    if (Intrinsics.areEqual(voiceModel2.getServiceId(), voiceModel.getServiceId()) && Intrinsics.areEqual(voiceModel2.getId(), voiceModel.getId())) {
                        break;
                    }
                }
                VoiceModel voiceModel3 = (VoiceModel) next;
                if (voiceModel3 == null || !voiceModel3.getCapabilities().containsAll(voiceModel.getCapabilities())) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new ProviderVoiceOffer(provider, (VoiceModel) it2.next()));
            }
            CollectionsKt.addAll(arrayList, arrayList4);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    public final VoiceModelRef adopt(VoiceCatalogStore catalog, Provider provider, VoiceModel offer, VoiceCapability capability) {
        Object next;
        VoiceModel voiceModelCopy;
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(offer, "offer");
        Intrinsics.checkNotNullParameter(capability, "capability");
        if (!offer.getCapabilities().contains(capability)) {
            throw new IllegalArgumentException(("Offer does not provide " + capability).toString());
        }
        String strServiceId = serviceId(provider.getId());
        VoiceCatalogSnapshot value = catalog.getState().getValue();
        List<VoiceService> services = value.getServices();
        if ((services instanceof Collection) && services.isEmpty()) {
            catalog.upsertService(new VoiceService(strServiceId, provider.getName(), new VoiceAccount.ExistingProvider(provider.getId())));
            break;
        }
        Iterator<T> it = services.iterator();
        do {
            if (!it.hasNext()) {
                catalog.upsertService(new VoiceService(strServiceId, provider.getName(), new VoiceAccount.ExistingProvider(provider.getId())));
                break;
            }
        } while (!Intrinsics.areEqual(((VoiceService) it.next()).getId(), strServiceId));
        Iterator<T> it2 = value.getModels().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            VoiceModel voiceModel = (VoiceModel) next;
            if (Intrinsics.areEqual(voiceModel.getServiceId(), strServiceId) && Intrinsics.areEqual(voiceModel.getId(), offer.getId())) {
                break;
            }
        }
        VoiceModel voiceModel2 = (VoiceModel) next;
        if (voiceModel2 != null) {
            SttBinding stt = voiceModel2.getStt();
            if (stt == null) {
                stt = offer.getStt();
            }
            SttBinding sttBinding = stt;
            TtsBinding tts = voiceModel2.getTts();
            if (tts == null) {
                tts = offer.getTts();
            }
            TtsBinding ttsBinding = tts;
            RealtimeBinding realtime = voiceModel2.getRealtime();
            if (realtime == null) {
                realtime = offer.getRealtime();
            }
            voiceModelCopy = voiceModel2.copy((254 & 1) != 0 ? voiceModel2.serviceId : null, (254 & 2) != 0 ? voiceModel2.id : null, (254 & 4) != 0 ? voiceModel2.displayName : null, (254 & 8) != 0 ? voiceModel2.stt : sttBinding, (254 & 16) != 0 ? voiceModel2.tts : ttsBinding, (254 & 32) != 0 ? voiceModel2.realtime : realtime, (254 & 64) != 0 ? voiceModel2.origin : null, (254 & 128) != 0 ? voiceModel2.guessed : false);
            if (voiceModelCopy == null) {
                voiceModelCopy = offer.copy((254 & 1) != 0 ? offer.serviceId : strServiceId, (254 & 2) != 0 ? offer.id : null, (254 & 4) != 0 ? offer.displayName : null, (254 & 8) != 0 ? offer.stt : null, (254 & 16) != 0 ? offer.tts : null, (254 & 32) != 0 ? offer.realtime : null, (254 & 64) != 0 ? offer.origin : null, (254 & 128) != 0 ? offer.guessed : false);
            }
        } else {
            voiceModelCopy = offer.copy((254 & 1) != 0 ? offer.serviceId : strServiceId, (254 & 2) != 0 ? offer.id : null, (254 & 4) != 0 ? offer.displayName : null, (254 & 8) != 0 ? offer.stt : null, (254 & 16) != 0 ? offer.tts : null, (254 & 32) != 0 ? offer.realtime : null, (254 & 64) != 0 ? offer.origin : null, (254 & 128) != 0 ? offer.guessed : false);
        }
        if (!Intrinsics.areEqual(voiceModelCopy, voiceModel2)) {
            catalog.upsertModel(voiceModelCopy);
        }
        return new VoiceModelRef(strServiceId, offer.getId(), capability);
    }
}
