package com.wangzan101.mika.core.model.oauth;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: XaiAuth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/oauth/DevicePoll;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.XaiAuth$signIn$tokens$1", f = "XaiAuth.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
final class XaiAuth$signIn$tokens$1 extends SuspendLambda implements Function2<String, Continuation<? super DevicePoll>, Object> {
    final /* synthetic */ DeviceCodeClient $client;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    XaiAuth$signIn$tokens$1(DeviceCodeClient deviceCodeClient, Continuation<? super XaiAuth$signIn$tokens$1> continuation) {
        super(2, continuation);
        this.$client = deviceCodeClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XaiAuth$signIn$tokens$1 xaiAuth$signIn$tokens$1 = new XaiAuth$signIn$tokens$1(this.$client, continuation);
        xaiAuth$signIn$tokens$1.L$0 = obj;
        return xaiAuth$signIn$tokens$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super DevicePoll> continuation) {
        return ((XaiAuth$signIn$tokens$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AccountSignInException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            obj = this.$client.poll(str, this);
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
