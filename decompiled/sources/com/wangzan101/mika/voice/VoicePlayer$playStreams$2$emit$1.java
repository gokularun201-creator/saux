package com.wangzan101.mika.voice;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: VoicePlayer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer$playStreams$2", f = "VoicePlayer.kt", i = {0, 0, 1, 1, 2, 3}, l = {137, 139, 142, 147}, m = "emit", n = {NotificationCompat.CATEGORY_EVENT, "part", NotificationCompat.CATEGORY_EVENT, "part", NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
final class VoicePlayer$playStreams$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VoicePlayer.C18012<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VoicePlayer$playStreams$2$emit$1(VoicePlayer.C18012<? super T> c18012, Continuation<? super VoicePlayer$playStreams$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = c18012;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((VoicePlayer.StreamEvent) null, (Continuation<? super Unit>) this);
    }
}
