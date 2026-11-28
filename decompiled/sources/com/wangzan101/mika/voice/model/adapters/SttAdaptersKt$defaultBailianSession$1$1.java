package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.voice.LiveAsrSocket;
import com.wangzan101.mika.voice.LiveAsrTransport;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/LiveAsrSocket;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.SttAdaptersKt$defaultBailianSession$1$1", f = "SttAdapters.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
final class SttAdaptersKt$defaultBailianSession$1$1 extends SuspendLambda implements Function1<Continuation<? super LiveAsrSocket>, Object> {
    final /* synthetic */ String $endpoint;
    final /* synthetic */ String $key;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SttAdaptersKt$defaultBailianSession$1$1(String str, String str2, Continuation<? super SttAdaptersKt$defaultBailianSession$1$1> continuation) {
        super(1, continuation);
        this.$endpoint = str;
        this.$key = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SttAdaptersKt$defaultBailianSession$1$1(this.$endpoint, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super LiveAsrSocket> continuation) {
        return ((SttAdaptersKt$defaultBailianSession$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LiveAsrTransport liveAsrTransport = new LiveAsrTransport(null, 1, null);
            String str = this.$endpoint;
            String str2 = this.$key;
            this.label = 1;
            obj = liveAsrTransport.connect(str, MapsKt.mapOf(TuplesKt.to("Authorization", "Bearer " + str2)), this);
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
