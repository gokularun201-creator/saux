package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.voice.LiveAsrSocket;
import com.wangzan101.mika.voice.LiveAsrTransport;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/LiveAsrSocket;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.SttAdaptersKt$defaultFunAsrSession$1$1", f = "SttAdapters.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
final class SttAdaptersKt$defaultFunAsrSession$1$1 extends SuspendLambda implements Function1<Continuation<? super LiveAsrSocket>, Object> {
    final /* synthetic */ SpeechEngineSpec.FunAsr $spec;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SttAdaptersKt$defaultFunAsrSession$1$1(SpeechEngineSpec.FunAsr funAsr, Continuation<? super SttAdaptersKt$defaultFunAsrSession$1$1> continuation) {
        super(1, continuation);
        this.$spec = funAsr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SttAdaptersKt$defaultFunAsrSession$1$1(this.$spec, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super LiveAsrSocket> continuation) {
        return ((SttAdaptersKt$defaultFunAsrSession$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = LiveAsrTransport.connect$default(new LiveAsrTransport(null, 1, null), this.$spec.getUrl(), null, this, 2, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
