package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.LiveSpeech$runSession$2$3$sender$1", f = "LiveAsr.kt", i = {0, 0, 0, 0, 0}, l = {229}, m = "invokeSuspend$send", n = {HelperHandoff.KEY_NEXT, "connection", "buffer", "$this_run", "count"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
final class LiveSpeech$runSession$2$3$sender$1$send$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    LiveSpeech$runSession$2$3$sender$1$send$1(Continuation<? super LiveSpeech$runSession$2$3$sender$1$send$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return LiveSpeech$runSession$2$3$sender$1.invokeSuspend$send(null, null, null, null, 0, this);
    }
}
