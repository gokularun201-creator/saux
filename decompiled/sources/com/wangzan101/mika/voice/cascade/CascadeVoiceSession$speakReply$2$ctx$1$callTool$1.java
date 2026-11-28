package com.wangzan101.mika.voice.cascade;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CascadeVoiceSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$speakReply$2$ctx$1", f = "CascadeVoiceSession.kt", i = {0, 0}, l = {386}, m = "callTool", n = {"name", "id"}, s = {"L$0", "L$1"})
final class CascadeVoiceSession$speakReply$2$ctx$1$callTool$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CascadeVoiceSession$speakReply$2$ctx$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CascadeVoiceSession$speakReply$2$ctx$1$callTool$1(CascadeVoiceSession$speakReply$2$ctx$1 cascadeVoiceSession$speakReply$2$ctx$1, Continuation<? super CascadeVoiceSession$speakReply$2$ctx$1$callTool$1> continuation) {
        super(continuation);
        this.this$0 = cascadeVoiceSession$speakReply$2$ctx$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.callTool(null, null, this);
    }
}
