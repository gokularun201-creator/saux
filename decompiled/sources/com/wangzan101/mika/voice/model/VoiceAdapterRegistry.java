package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.adapters.AndroidSystemSttAdapter;
import com.wangzan101.mika.voice.model.adapters.AndroidSystemTtsAdapter;
import com.wangzan101.mika.voice.model.adapters.BailianSttAdapter;
import com.wangzan101.mika.voice.model.adapters.DoubaoSttAdapter;
import com.wangzan101.mika.voice.model.adapters.FunAsrSttAdapter;
import com.wangzan101.mika.voice.model.adapters.GeminiTtsAdapter;
import com.wangzan101.mika.voice.model.adapters.OpenAiRealtimeAdapter;
import com.wangzan101.mika.voice.model.adapters.OpenAiSpeechTtsAdapter;
import com.wangzan101.mika.voice.model.adapters.ProviderSttAdapter;
import com.wangzan101.mika.voice.model.adapters.RealtimeAdapter;
import com.wangzan101.mika.voice.model.adapters.SttAdapter;
import com.wangzan101.mika.voice.model.adapters.TtsAdapter;
import com.wangzan101.mika.voice.model.adapters.VendorSttAdapter;
import com.wangzan101.mika.voice.model.adapters.VendorTtsAdapter;
import com.wangzan101.mika.voice.model.adapters.VolcDuplexRealtimeAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VoiceAdapterRegistry.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceAdapterRegistry;", "", "sttAdapters", "", "Lcom/wangzan101/mika/voice/model/adapters/SttAdapter;", "ttsAdapters", "Lcom/wangzan101/mika/voice/model/adapters/TtsAdapter;", "realtimeAdapters", "Lcom/wangzan101/mika/voice/model/adapters/RealtimeAdapter;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "stt", "", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "tts", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "realtime", "Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceAdapterRegistry {
    public static final int $stable = 8;
    private final Map<RealtimeProtocol, RealtimeAdapter> realtime;
    private final Map<SttProtocol, SttAdapter> stt;
    private final Map<TtsProtocol, TtsAdapter> tts;

    public VoiceAdapterRegistry() {
        this(null, null, null, 7, null);
    }

    public VoiceAdapterRegistry(List<? extends SttAdapter> sttAdapters, List<? extends TtsAdapter> ttsAdapters, List<? extends RealtimeAdapter> realtimeAdapters) {
        Intrinsics.checkNotNullParameter(sttAdapters, "sttAdapters");
        Intrinsics.checkNotNullParameter(ttsAdapters, "ttsAdapters");
        Intrinsics.checkNotNullParameter(realtimeAdapters, "realtimeAdapters");
        List<? extends SttAdapter> list = sttAdapters;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((SttAdapter) obj).getProtocol(), obj);
        }
        this.stt = linkedHashMap;
        List<? extends TtsAdapter> list2 = ttsAdapters;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj2 : list2) {
            linkedHashMap2.put(((TtsAdapter) obj2).getProtocol(), obj2);
        }
        this.tts = linkedHashMap2;
        List<? extends RealtimeAdapter> list3 = realtimeAdapters;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
        for (Object obj3 : list3) {
            linkedHashMap3.put(((RealtimeAdapter) obj3).getProtocol(), obj3);
        }
        this.realtime = linkedHashMap3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ VoiceAdapterRegistry(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        int i2 = 2;
        Function4 function4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        Object[] objArr12 = 0;
        Object[] objArr13 = 0;
        Object[] objArr14 = 0;
        Object[] objArr15 = 0;
        int i3 = 1;
        if ((i & 1) != 0) {
            List listListOf = CollectionsKt.listOf((Object[]) new SttAdapter[]{new AndroidSystemSttAdapter(null, 1, null), new ProviderSttAdapter(SttProtocol.AudioTranscriptions, function4, i2, objArr15 == true ? 1 : 0), new ProviderSttAdapter(SttProtocol.ChatInputAudio, objArr14 == true ? 1 : 0, i2, objArr13 == true ? 1 : 0), new ProviderSttAdapter(SttProtocol.GeminiInline, objArr12 == true ? 1 : 0, i2, objArr11 == true ? 1 : 0), new DoubaoSttAdapter(null, 1, null), new FunAsrSttAdapter(null, 1, null), new BailianSttAdapter(objArr10 == true ? 1 : 0, i3, objArr9 == true ? 1 : 0)});
            Set<SttProtocol> protocols = VendorSttAdapter.INSTANCE.getPROTOCOLS();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(protocols, 10));
            Iterator<T> it = protocols.iterator();
            while (it.hasNext()) {
                arrayList.add(new VendorSttAdapter((SttProtocol) it.next(), objArr8 == true ? 1 : 0, i2, objArr7 == true ? 1 : 0));
            }
            list = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
        }
        if ((i & 2) != 0) {
            List listListOf2 = CollectionsKt.listOf((Object[]) new TtsAdapter[]{new OpenAiSpeechTtsAdapter(objArr6 == true ? 1 : 0, i3, objArr5 == true ? 1 : 0), new GeminiTtsAdapter(objArr4 == true ? 1 : 0, i3, objArr3 == true ? 1 : 0), new AndroidSystemTtsAdapter(objArr2 == true ? 1 : 0, i3, objArr == true ? 1 : 0)});
            Set<TtsProtocol> protocols2 = VendorTtsAdapter.INSTANCE.getPROTOCOLS();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(protocols2, 10));
            Iterator<T> it2 = protocols2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new VendorTtsAdapter((TtsProtocol) it2.next()));
            }
            list2 = CollectionsKt.plus((Collection) listListOf2, (Iterable) arrayList2);
        }
        this(list, list2, (i & 4) != 0 ? CollectionsKt.listOf((Object[]) new RealtimeAdapter[]{new VolcDuplexRealtimeAdapter(null, 1, null), new OpenAiRealtimeAdapter(null, 1, null)}) : list3);
    }

    public final SttAdapter stt(ResolvedVoiceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        SttBinding stt = model.getModel().getStt();
        if (stt == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.STT, null, 2, null);
        }
        SttAdapter sttAdapter = this.stt.get(stt.getProtocol());
        if (sttAdapter != null) {
            return sttAdapter;
        }
        throw new VoiceModelError.Unsupported(VoiceCapability.STT, stt.getProtocol().name());
    }

    public final TtsAdapter tts(ResolvedVoiceModel model) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(model, "model");
        TtsBinding tts = model.getModel().getTts();
        if (tts == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.TTS, null, 2, null);
        }
        TtsAdapter ttsAdapter = this.tts.get(tts.getProtocol());
        if (ttsAdapter != null) {
            return ttsAdapter;
        }
        throw new VoiceModelError.Unsupported(VoiceCapability.TTS, tts.getProtocol().name());
    }

    public final RealtimeAdapter realtime(ResolvedVoiceModel model) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(model, "model");
        RealtimeBinding realtime = model.getModel().getRealtime();
        if (realtime == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.REALTIME, null, 2, null);
        }
        RealtimeAdapter realtimeAdapter = this.realtime.get(realtime.getProtocol());
        if (realtimeAdapter != null) {
            return realtimeAdapter;
        }
        throw new VoiceModelError.Unsupported(VoiceCapability.REALTIME, realtime.getProtocol().name());
    }
}
