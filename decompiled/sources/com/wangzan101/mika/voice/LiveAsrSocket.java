package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrSocket;", "", "incoming", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "getIncoming", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "sendText", "", "text", "sendAudio", "pcm", "", AppAfterTask.CLOSE, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LiveAsrSocket {
    void close();

    ReceiveChannel<String> getIncoming();

    void sendAudio(byte[] pcm);

    void sendText(String text);
}
