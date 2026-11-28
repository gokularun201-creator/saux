package com.wangzan101.mika.voice.model.adapters;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.voice.vendors.UtteranceRecognizer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: VendorAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "wav", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.VendorSttAdapter$start$1$1$1", f = "VendorAdapters.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
final class VendorSttAdapter$start$1$1$1 extends SuspendLambda implements Function2<byte[], Continuation<? super String>, Object> {
    final /* synthetic */ UtteranceRecognizer $recognizer;
    final /* synthetic */ String $tag;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VendorSttAdapter$start$1$1$1(UtteranceRecognizer utteranceRecognizer, String str, Continuation<? super VendorSttAdapter$start$1$1$1> continuation) {
        super(2, continuation);
        this.$recognizer = utteranceRecognizer;
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VendorSttAdapter$start$1$1$1 vendorSttAdapter$start$1$1$1 = new VendorSttAdapter$start$1$1$1(this.$recognizer, this.$tag, continuation);
        vendorSttAdapter$start$1$1$1.L$0 = obj;
        return vendorSttAdapter$start$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(byte[] bArr, Continuation<? super String> continuation) {
        return ((VendorSttAdapter$start$1$1$1) create(bArr, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            byte[] bArr = (byte[]) this.L$0;
            this.label = 1;
            obj = this.$recognizer.recognize(bArr, this.$tag, this);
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
