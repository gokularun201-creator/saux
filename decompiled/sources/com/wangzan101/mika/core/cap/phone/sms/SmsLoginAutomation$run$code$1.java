package com.wangzan101.mika.core.cap.phone.sms;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SmsLoginAutomation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsLoginAutomation$run$code$1", f = "SmsLoginAutomation.kt", i = {}, l = {45, 45}, m = "invokeSuspend", n = {}, s = {})
final class SmsLoginAutomation$run$code$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ SmsLoginAutomation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmsLoginAutomation$run$code$1(SmsLoginAutomation smsLoginAutomation, Continuation<? super SmsLoginAutomation$run$code$1> continuation) {
        super(1, continuation);
        this.this$0 = smsLoginAutomation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SmsLoginAutomation$run$code$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((SmsLoginAutomation$run$code$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean z = ((Boolean) obj).booleanValue();
            return Boxing.boxBoolean(z);
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        obj = SmsLoginAutomation.run$allowed(this.this$0, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (((Boolean) obj).booleanValue()) {
            this.label = 2;
            obj = this.this$0.device.request(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) obj).booleanValue()) {
            }
        }
        return Boxing.boxBoolean(z);
    }
}
