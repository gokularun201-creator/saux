package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.SmsLogin$smsLoginOutcome$2$lines$1", f = "SmsLogin.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
final class SmsLogin$smsLoginOutcome$2$lines$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends VisibleTextLine>>, Object> {
    int label;
    final /* synthetic */ SmsLogin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmsLogin$smsLoginOutcome$2$lines$1(SmsLogin smsLogin, Continuation<? super SmsLogin$smsLoginOutcome$2$lines$1> continuation) {
        super(2, continuation);
        this.this$0 = smsLogin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SmsLogin$smsLoginOutcome$2$lines$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends VisibleTextLine>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<VisibleTextLine>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<VisibleTextLine>> continuation) {
        return ((SmsLogin$smsLoginOutcome$2$lines$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.screen.readVisibleText(this);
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
