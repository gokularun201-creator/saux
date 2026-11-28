package com.wangzan101.mika.cap.phone.sms;

import com.wangzan101.mika.core.cap.phone.sms.SmsLoginStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1$1$2", f = "AndroidSmsLogin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSmsLogin$login$2$1$1$2 extends SuspendLambda implements Function2<SmsLoginStatus, Continuation<? super SmsLoginStatus>, Object> {
    /* synthetic */ Object L$0;
    int label;

    AndroidSmsLogin$login$2$1$1$2(Continuation<? super AndroidSmsLogin$login$2$1$1$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidSmsLogin$login$2$1$1$2 androidSmsLogin$login$2$1$1$2 = new AndroidSmsLogin$login$2$1$1$2(continuation);
        androidSmsLogin$login$2$1$1$2.L$0 = obj;
        return androidSmsLogin$login$2$1$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SmsLoginStatus smsLoginStatus, Continuation<? super SmsLoginStatus> continuation) {
        return ((AndroidSmsLogin$login$2$1$1$2) create(smsLoginStatus, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return (SmsLoginStatus) this.L$0;
    }
}
