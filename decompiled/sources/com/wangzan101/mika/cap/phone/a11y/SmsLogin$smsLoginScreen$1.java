package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.SmsLogin", f = "SmsLogin.kt", i = {0, 0, 0}, l = {113}, m = "smsLoginScreen$app_release", n = {"pkg", "resourceId", "scope"}, s = {"L$0", "L$1", "L$2"})
final class SmsLogin$smsLoginScreen$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SmsLogin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmsLogin$smsLoginScreen$1(SmsLogin smsLogin, Continuation<? super SmsLogin$smsLoginScreen$1> continuation) {
        super(continuation);
        this.this$0 = smsLogin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.smsLoginScreen$app_release(null, null, null, this);
    }
}
