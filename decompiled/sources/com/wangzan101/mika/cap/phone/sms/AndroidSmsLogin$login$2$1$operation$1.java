package com.wangzan101.mika.cap.phone.sms;

import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginAutomation;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginDevice;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginOutcome;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginStatus;
import com.wangzan101.mika.settings.SmsLoginConsent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1$operation$1", f = "AndroidSmsLogin.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSmsLogin$login$2$1$operation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SmsLoginStatus>, Object> {
    final /* synthetic */ ScreenAccessibility $a11y;
    final /* synthetic */ CompletableDeferred<Unit> $cancelled;
    final /* synthetic */ SmsLoginConsent $consent;
    final /* synthetic */ AndroidScreen $device;
    final /* synthetic */ String $packageName;
    final /* synthetic */ SmsLoginProfile $profile;
    int label;
    final /* synthetic */ AndroidSmsLogin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSmsLogin$login$2$1$operation$1(ScreenAccessibility screenAccessibility, AndroidSmsLogin androidSmsLogin, CompletableDeferred<Unit> completableDeferred, AndroidScreen androidScreen, SmsLoginProfile smsLoginProfile, SmsLoginConsent smsLoginConsent, String str, Continuation<? super AndroidSmsLogin$login$2$1$operation$1> continuation) {
        super(2, continuation);
        this.$a11y = screenAccessibility;
        this.this$0 = androidSmsLogin;
        this.$cancelled = completableDeferred;
        this.$device = androidScreen;
        this.$profile = smsLoginProfile;
        this.$consent = smsLoginConsent;
        this.$packageName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSmsLogin$login$2$1$operation$1(this.$a11y, this.this$0, this.$cancelled, this.$device, this.$profile, this.$consent, this.$packageName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SmsLoginStatus> continuation) {
        return ((AndroidSmsLogin$login$2$1$operation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1$operation$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSmsLogin.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1$operation$1$1", f = "AndroidSmsLogin.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super SmsLoginStatus>, Object> {
        final /* synthetic */ CompletableDeferred<Unit> $cancelled;
        final /* synthetic */ SmsLoginConsent $consent;
        final /* synthetic */ AndroidScreen $device;
        final /* synthetic */ String $packageName;
        final /* synthetic */ SmsLoginProfile $profile;
        int label;
        final /* synthetic */ AndroidSmsLogin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AndroidScreen androidScreen, SmsLoginProfile smsLoginProfile, AndroidSmsLogin androidSmsLogin, SmsLoginConsent smsLoginConsent, CompletableDeferred<Unit> completableDeferred, String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$device = androidScreen;
            this.$profile = smsLoginProfile;
            this.this$0 = androidSmsLogin;
            this.$consent = smsLoginConsent;
            this.$cancelled = completableDeferred;
            this.$packageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$device, this.$profile, this.this$0, this.$consent, this.$cancelled, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super SmsLoginStatus> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final AndroidScreen androidScreen = this.$device;
                final SmsLoginProfile smsLoginProfile = this.$profile;
                final AndroidSmsLogin androidSmsLogin = this.this$0;
                final SmsLoginConsent smsLoginConsent = this.$consent;
                final CompletableDeferred<Unit> completableDeferred = this.$cancelled;
                final String str = this.$packageName;
                this.label = 1;
                obj = new SmsLoginAutomation(new SmsLoginDevice() { // from class: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin.login.2.1.operation.1.1.1
                    @Override // com.wangzan101.mika.core.cap.phone.sms.SmsLoginDevice
                    public Object prepare(Continuation<? super Boolean> continuation) {
                        return androidScreen.prepareSmsLogin(smsLoginProfile, new AndroidSmsLogin$login$2$1$operation$1$1$1$prepare$2(androidSmsLogin, smsLoginConsent, completableDeferred, str, smsLoginProfile), continuation);
                    }

                    @Override // com.wangzan101.mika.core.cap.phone.sms.SmsLoginDevice
                    public Object receive(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super char[]> continuation) {
                        return androidSmsLogin.receive(smsLoginProfile.getScope(), completableDeferred, function1, new AndroidSmsLogin$login$2$1$operation$1$1$1$receive$2(completableDeferred, androidSmsLogin, str, smsLoginProfile, smsLoginConsent), continuation);
                    }

                    @Override // com.wangzan101.mika.core.cap.phone.sms.SmsLoginDevice
                    public Object request(Continuation<? super Boolean> continuation) {
                        return androidScreen.requestSmsLoginCode(smsLoginProfile, new AndroidSmsLogin$login$2$1$operation$1$1$1$request$2(androidSmsLogin, smsLoginConsent, completableDeferred, str, smsLoginProfile), continuation);
                    }

                    @Override // com.wangzan101.mika.core.cap.phone.sms.SmsLoginDevice
                    public Object fill(char[] cArr, Continuation<? super Boolean> continuation) {
                        return androidScreen.fillSmsLoginCode(smsLoginProfile, cArr, new AndroidSmsLogin$login$2$1$operation$1$1$1$fill$2(androidSmsLogin, smsLoginConsent, completableDeferred, str, smsLoginProfile), continuation);
                    }

                    @Override // com.wangzan101.mika.core.cap.phone.sms.SmsLoginDevice
                    public Object submit(char[] cArr, Continuation<? super Boolean> continuation) {
                        return androidScreen.submitSmsLogin(smsLoginProfile, cArr, new AndroidSmsLogin$login$2$1$operation$1$1$1$submit$2(androidSmsLogin, smsLoginConsent, completableDeferred, str, smsLoginProfile), continuation);
                    }

                    @Override // com.wangzan101.mika.core.cap.phone.sms.SmsLoginDevice
                    public Object outcome(char[] cArr, Continuation<? super SmsLoginOutcome> continuation) {
                        return androidScreen.smsLoginOutcome(smsLoginProfile, cArr, continuation);
                    }

                    @Override // com.wangzan101.mika.core.cap.phone.sms.SmsLoginDevice
                    public void resumeVerified(char[] code) {
                        Intrinsics.checkNotNullParameter(code, "code");
                        androidSmsLogin.privacy.resumeVerified(code);
                    }
                }, new AnonymousClass2(this.$cancelled, this.this$0, this.$packageName, this.$profile, this.$consent)).run(this);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1$operation$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidSmsLogin.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Boolean> {
            final /* synthetic */ CompletableDeferred<Unit> $cancelled;
            final /* synthetic */ SmsLoginConsent $consent;
            final /* synthetic */ String $packageName;
            final /* synthetic */ SmsLoginProfile $profile;
            final /* synthetic */ AndroidSmsLogin this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(CompletableDeferred<Unit> completableDeferred, AndroidSmsLogin androidSmsLogin, String str, SmsLoginProfile smsLoginProfile, SmsLoginConsent smsLoginConsent) {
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
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = SmsLoginProgressKt.withSmsListening(this.$a11y, this.this$0.access, this.$cancelled, new AnonymousClass1(this.$device, this.$profile, this.this$0, this.$consent, this.$cancelled, this.$packageName, null), this);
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
