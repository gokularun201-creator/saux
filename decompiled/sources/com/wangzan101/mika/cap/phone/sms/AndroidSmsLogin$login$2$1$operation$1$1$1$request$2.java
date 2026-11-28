package com.wangzan101.mika.cap.phone.sms;

import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.settings.SmsLoginConsent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidSmsLogin$login$2$1$operation$1$1$1$request$2 extends FunctionReferenceImpl implements Function1<Function0<? extends Boolean>, Boolean> {
    final /* synthetic */ CompletableDeferred<Unit> $cancelled;
    final /* synthetic */ SmsLoginConsent $consent;
    final /* synthetic */ String $packageName;
    final /* synthetic */ SmsLoginProfile $profile;
    final /* synthetic */ AndroidSmsLogin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSmsLogin$login$2$1$operation$1$1$1$request$2(AndroidSmsLogin androidSmsLogin, SmsLoginConsent smsLoginConsent, CompletableDeferred<Unit> completableDeferred, String str, SmsLoginProfile smsLoginProfile) {
        super(1, Intrinsics.Kotlin.class, "dispatch", "login$dispatch(Lcom/wangzan101/mika/cap/phone/sms/AndroidSmsLogin;Lcom/wangzan101/mika/settings/SmsLoginConsent;Lkotlinx/coroutines/CompletableDeferred;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;Lkotlin/jvm/functions/Function0;)Z", 0);
        this.this$0 = androidSmsLogin;
        this.$consent = smsLoginConsent;
        this.$cancelled = completableDeferred;
        this.$packageName = str;
        this.$profile = smsLoginProfile;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(Function0<Boolean> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(AndroidSmsLogin.login$dispatch(this.this$0, this.$consent, this.$cancelled, this.$packageName, this.$profile, p0));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Function0<? extends Boolean> function0) {
        return invoke2((Function0<Boolean>) function0);
    }
}
