package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DoubaoSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$runSession$2$1$sender$1", f = "DoubaoSpeech.kt", i = {0, 0, 0, 0}, l = {145}, m = "invokeSuspend$sendAudio", n = {"nextPacketNanos", "connection", "pcm", "last"}, s = {"L$0", "L$1", "L$2", "Z$0"})
final class DoubaoSpeech$runSession$2$1$sender$1$sendAudio$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    DoubaoSpeech$runSession$2$1$sender$1$sendAudio$1(Continuation<? super DoubaoSpeech$runSession$2$1$sender$1$sendAudio$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DoubaoSpeech$runSession$2$1$sender$1.invokeSuspend$sendAudio(null, null, null, false, this);
    }
}
