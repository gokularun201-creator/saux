package com.wangzan101.mika.cap.phone.sms;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$receive$2$arrived$1", f = "AndroidSmsLogin.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSmsLogin$receive$2$arrived$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ CompletableDeferred<Unit> $cancelled;
    final /* synthetic */ CompletableDeferred<Unit> $pending;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSmsLogin$receive$2$arrived$1(CompletableDeferred<Unit> completableDeferred, CompletableDeferred<Unit> completableDeferred2, Continuation<? super AndroidSmsLogin$receive$2$arrived$1> continuation) {
        super(2, continuation);
        this.$pending = completableDeferred;
        this.$cancelled = completableDeferred2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSmsLogin$receive$2$arrived$1(this.$pending, this.$cancelled, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((AndroidSmsLogin$receive$2$arrived$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CompletableDeferred<Unit> completableDeferred = this.$pending;
            CompletableDeferred<Unit> completableDeferred2 = this.$cancelled;
            SelectImplementation selectImplementation = new SelectImplementation(get$context());
            SelectImplementation selectImplementation2 = selectImplementation;
            selectImplementation2.invoke(completableDeferred.getOnAwait(), new AndroidSmsLogin$receive$2$arrived$1$1$1(null));
            selectImplementation2.invoke(completableDeferred2.getOnAwait(), new AndroidSmsLogin$receive$2$arrived$1$1$2(null));
            this.label = 1;
            obj = selectImplementation.doSelect(this);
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
