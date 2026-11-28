package com.wangzan101.mika.core.cap.audio;

import com.wangzan101.mika.core.model.SavedAudio;
import com.wangzan101.mika.core.model.StoredAudio;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AudioPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/cap/audio/AudioPort;", "", "modelName", "", "getModelName", "()Ljava/lang/String;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/TtsCapabilities;", "synthesize", "Lcom/wangzan101/mika/core/model/TtsResponse;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "(Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "Lcom/wangzan101/mika/core/model/StoredAudio;", "response", "nameHint", "text", "(Lcom/wangzan101/mika/core/model/TtsResponse;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToMusic", "Lcom/wangzan101/mika/core/model/SavedAudio;", "path", "name", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speak", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AudioPort {
    TtsCapabilities getCapabilities();

    String getModelName();

    Object saveToMusic(String str, String str2, Continuation<? super SavedAudio> continuation);

    Object speak(TtsRequest ttsRequest, Continuation<? super Unit> continuation);

    Object store(TtsResponse ttsResponse, String str, String str2, Continuation<? super StoredAudio> continuation);

    Object synthesize(TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation);
}
