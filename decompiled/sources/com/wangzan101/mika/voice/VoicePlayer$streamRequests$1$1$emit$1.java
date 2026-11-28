package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.model.TtsAudioPart;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VoicePlayer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer$streamRequests$1$1", f = "VoicePlayer.kt", i = {}, l = {164}, m = "emit", n = {}, s = {})
final class VoicePlayer$streamRequests$1$1$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VoicePlayer.C18031.C02911<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VoicePlayer$streamRequests$1$1$emit$1(VoicePlayer.C18031.C02911<? super T> c02911, Continuation<? super VoicePlayer$streamRequests$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c02911;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((TtsAudioPart) null, (Continuation<? super Unit>) this);
    }
}
