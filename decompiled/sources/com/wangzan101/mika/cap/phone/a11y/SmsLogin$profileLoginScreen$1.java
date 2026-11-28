package com.wangzan101.mika.cap.phone.a11y;

import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.SmsLogin", f = "SmsLogin.kt", i = {0}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "profileLoginScreen$app_release", n = {PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0"})
final class SmsLogin$profileLoginScreen$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SmsLogin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmsLogin$profileLoginScreen$1(SmsLogin smsLogin, Continuation<? super SmsLogin$profileLoginScreen$1> continuation) {
        super(continuation);
        this.this$0 = smsLogin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.profileLoginScreen$app_release(null, this);
    }
}
