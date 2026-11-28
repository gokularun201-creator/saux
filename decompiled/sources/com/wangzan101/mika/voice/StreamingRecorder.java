package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: compiled from: DoubaoSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/StreamingRecorder;", "Lcom/wangzan101/mika/voice/Recorder;", "chunks", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "getChunks", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StreamingRecorder extends Recorder {
    ReceiveChannel<short[]> getChunks();
}
