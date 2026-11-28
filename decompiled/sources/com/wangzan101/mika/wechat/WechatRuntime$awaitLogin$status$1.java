package com.wangzan101.mika.wechat;

import com.wangzan101.mika.core.cap.wechat.WechatQrStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WechatRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/wechat/WechatQrStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.wechat.WechatRuntime$awaitLogin$status$1", f = "WechatRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WechatRuntime$awaitLogin$status$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WechatQrStatus>, Object> {
    final /* synthetic */ String $qrcode;
    int label;
    final /* synthetic */ WechatRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WechatRuntime$awaitLogin$status$1(WechatRuntime wechatRuntime, String str, Continuation<? super WechatRuntime$awaitLogin$status$1> continuation) {
        super(2, continuation);
        this.this$0 = wechatRuntime;
        this.$qrcode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WechatRuntime$awaitLogin$status$1(this.this$0, this.$qrcode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WechatQrStatus> continuation) {
        return ((WechatRuntime$awaitLogin$status$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.api.pollLogin(this.$qrcode);
    }
}
