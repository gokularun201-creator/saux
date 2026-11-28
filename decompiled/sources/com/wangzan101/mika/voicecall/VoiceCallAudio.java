package com.wangzan101.mika.voicecall;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: VoiceCallAudio.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0013\u001a\u00020\u0004H&J\b\u0010\u0014\u001a\u00020\u0004H&J\b\u0010\u0015\u001a\u00020\u000eH&J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u000eH&J\b\u0010\u001a\u001a\u00020\u0004H&J\u001e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u000eH&J\b\u0010!\u001a\u00020\u000eH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallAudio;", "", "micSilenced", "Lkotlinx/coroutines/flow/StateFlow;", "", "getMicSilenced", "()Lkotlinx/coroutines/flow/StateFlow;", "captureChunks", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "getCaptureChunks", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "onFocusLost", "Lkotlin/Function0;", "", "getOnFocusLost", "()Lkotlin/jvm/functions/Function0;", "setOnFocusLost", "(Lkotlin/jvm/functions/Function0;)V", "isTelephonyBusy", "requestCallAudio", "abandonCallAudio", "startCapture", "inputSource", "", "stopCapture", "startPlayback", "writePlayback", "pcm", "", "byteCount", "([BILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interruptPlayback", "stopPlayback", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceCallAudio {
    void abandonCallAudio();

    ReceiveChannel<short[]> getCaptureChunks();

    StateFlow<Boolean> getMicSilenced();

    Function0<Unit> getOnFocusLost();

    void interruptPlayback();

    boolean isTelephonyBusy();

    boolean requestCallAudio();

    void setOnFocusLost(Function0<Unit> function0);

    boolean startCapture(int inputSource);

    boolean startPlayback();

    void stopCapture();

    void stopPlayback();

    Object writePlayback(byte[] bArr, int i, Continuation<? super Unit> continuation);
}
