package com.wangzan101.mika.voicecall;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VoiceCallService.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/voicecall/VoiceCallState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallService$raceSessionEnd$1$fromNotification$1$1", f = "VoiceCallService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCallService$raceSessionEnd$1$fromNotification$1$1 extends SuspendLambda implements Function2<VoiceCallState, Continuation<? super Boolean>, Object> {
    int label;

    VoiceCallService$raceSessionEnd$1$fromNotification$1$1(Continuation<? super VoiceCallService$raceSessionEnd$1$fromNotification$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceCallService$raceSessionEnd$1$fromNotification$1$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(VoiceCallState voiceCallState, Continuation<? super Boolean> continuation) {
        return ((VoiceCallService$raceSessionEnd$1$fromNotification$1$1) create(voiceCallState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(false);
    }
}
