package com.wangzan101.mika.cap.phone.sms;

import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.settings.SmsLoginConsent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidSmsLogin$login$2$1$operation$1$1$1$receive$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    final /* synthetic */ CompletableDeferred<Unit> $cancelled;
    final /* synthetic */ SmsLoginConsent $consent;
    final /* synthetic */ String $packageName;
    final /* synthetic */ SmsLoginProfile $profile;
    final /* synthetic */ AndroidSmsLogin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSmsLogin$login$2$1$operation$1$1$1$receive$2(CompletableDeferred<Unit> completableDeferred, AndroidSmsLogin androidSmsLogin, String str, SmsLoginProfile smsLoginProfile, SmsLoginConsent smsLoginConsent) {
        super(0, Intrinsics.Kotlin.class, "authorized", "login$authorized(Lkotlinx/coroutines/CompletableDeferred;Lcom/wangzan101/mika/cap/phone/sms/AndroidSmsLogin;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;Lcom/wangzan101/mika/settings/SmsLoginConsent;)Z", 0);
        this.$cancelled = completableDeferred;
        this.this$0 = androidSmsLogin;
        this.$packageName = str;
        this.$profile = smsLoginProfile;
        this.$consent = smsLoginConsent;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(AndroidSmsLogin.login$authorized(this.$cancelled, this.this$0, this.$packageName, this.$profile, this.$consent));
    }
}
