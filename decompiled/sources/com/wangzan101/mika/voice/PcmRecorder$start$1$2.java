package com.wangzan101.mika.voice;

import android.media.AudioRecord;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PcmRecorder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.PcmRecorder$start$1$2", f = "PcmRecorder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PcmRecorder$start$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $chunk;
    final /* synthetic */ AudioRecord $rec;
    int label;
    final /* synthetic */ PcmRecorder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PcmRecorder$start$1$2(PcmRecorder pcmRecorder, AudioRecord audioRecord, int i, Continuation<? super PcmRecorder$start$1$2> continuation) {
        super(2, continuation);
        this.this$0 = pcmRecorder;
        this.$rec = audioRecord;
        this.$chunk = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PcmRecorder$start$1$2(this.this$0, this.$rec, this.$chunk, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PcmRecorder$start$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.readLoop(this.$rec, this.$chunk);
        return Unit.INSTANCE;
    }
}
