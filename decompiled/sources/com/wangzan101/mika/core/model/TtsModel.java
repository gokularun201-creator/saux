package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TtsModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/model/TtsModel;", "", "name", "", "getName", "()Ljava/lang/String;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/TtsCapabilities;", "synthesize", "Lcom/wangzan101/mika/core/model/TtsResponse;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "(Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TtsModel {
    TtsCapabilities getCapabilities();

    String getName();

    Object synthesize(TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation);
}
