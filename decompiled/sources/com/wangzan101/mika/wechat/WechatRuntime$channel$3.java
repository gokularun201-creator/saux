package com.wangzan101.mika.wechat;

import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: WechatRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WechatRuntime$channel$3 extends FunctionReferenceImpl implements Function3<ChannelPeer, Delivery.Notice, Continuation<? super Unit>, Object>, SuspendFunction {
    WechatRuntime$channel$3(Object obj) {
        super(3, obj, WechatRuntime.class, "reportImageFailure", "reportImageFailure(Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery$Notice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(ChannelPeer channelPeer, Delivery.Notice notice, Continuation<? super Unit> continuation) {
        return ((WechatRuntime) this.receiver).reportImageFailure(channelPeer, notice, continuation);
    }
}
