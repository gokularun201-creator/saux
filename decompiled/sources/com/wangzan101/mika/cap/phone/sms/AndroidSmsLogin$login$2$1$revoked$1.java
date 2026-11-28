package com.wangzan101.mika.cap.phone.sms;

import com.wangzan101.mika.core.cap.phone.sms.SmsLoginStatus;
import com.wangzan101.mika.settings.SmsLoginConsent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1$revoked$1", f = "AndroidSmsLogin.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSmsLogin$login$2$1$revoked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SmsLoginStatus>, Object> {
    final /* synthetic */ CompletableDeferred<Unit> $cancelled;
    final /* synthetic */ SmsLoginConsent $consent;
    int label;
    final /* synthetic */ AndroidSmsLogin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSmsLogin$login$2$1$revoked$1(AndroidSmsLogin androidSmsLogin, CompletableDeferred<Unit> completableDeferred, SmsLoginConsent smsLoginConsent, Continuation<? super AndroidSmsLogin$login$2$1$revoked$1> continuation) {
        super(2, continuation);
        this.this$0 = androidSmsLogin;
        this.$cancelled = completableDeferred;
        this.$consent = smsLoginConsent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSmsLogin$login$2$1$revoked$1(this.this$0, this.$cancelled, this.$consent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SmsLoginStatus> continuation) {
        return ((AndroidSmsLogin$login$2$1$revoked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1$revoked$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSmsLogin.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/settings/SmsLoginConsent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1$revoked$1$1", f = "AndroidSmsLogin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<SmsLoginConsent, Continuation<? super Boolean>, Object> {
        final /* synthetic */ SmsLoginConsent $consent;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SmsLoginConsent smsLoginConsent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$consent = smsLoginConsent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$consent, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SmsLoginConsent smsLoginConsent, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(smsLoginConsent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SmsLoginConsent smsLoginConsent = (SmsLoginConsent) this.L$0;
            return Boxing.boxBoolean((smsLoginConsent.getEnabled() && smsLoginConsent.getRevision() == this.$consent.getRevision()) ? false : true);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (FlowKt.first(this.this$0.runtime.getSettings().getState(), new AnonymousClass1(this.$consent, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$cancelled.complete(Unit.INSTANCE);
        return SmsLoginStatus.REVOKED;
    }
}
