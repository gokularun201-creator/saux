package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.run.Channel;
import com.wangzan101.mika.core.run.ChannelInput;
import com.wangzan101.mika.core.run.ChannelInputSink;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.SendOutcome;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalChannel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B1\u0012(\u0010\u0002\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0016\u001a\u00060\u0017j\u0002`\u00182\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u0010!R2\u0010\u0002\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/task/LocalChannel;", "Lcom/wangzan101/mika/core/run/Channel;", "deliverLocal", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "Lcom/wangzan101/mika/core/run/Delivery;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/run/SendOutcome;", "", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", "id", "", "getId", "()Ljava/lang/String;", "confirms", "", "getConfirms", "()Z", "sink", "Lcom/wangzan101/mika/core/run/ChannelInputSink;", RootControl.KEY_START, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "send", "peer", "delivery", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receive", "", "input", "Lcom/wangzan101/mika/core/run/ChannelInput;", "(Lcom/wangzan101/mika/core/run/ChannelInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalChannel implements Channel {
    public static final String ID = "local";
    private final boolean confirms;
    private final Function3<ChannelPeer, Delivery, Continuation<? super SendOutcome>, Object> deliverLocal;
    private final String id;
    private ChannelInputSink sink;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public LocalChannel(Function3<? super ChannelPeer, ? super Delivery, ? super Continuation<? super SendOutcome>, ? extends Object> deliverLocal) {
        Intrinsics.checkNotNullParameter(deliverLocal, "deliverLocal");
        this.deliverLocal = deliverLocal;
        this.id = "local";
        this.confirms = true;
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public void acknowledge(String str) {
        Channel.DefaultImpls.acknowledge(this, str);
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public boolean getSupportsImages() {
        return Channel.DefaultImpls.getSupportsImages(this);
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public boolean isAlive(ChannelPeer channelPeer) {
        return Channel.DefaultImpls.isAlive(this, channelPeer);
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public String getId() {
        return this.id;
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public boolean getConfirms() {
        return this.confirms;
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public AutoCloseable start(final ChannelInputSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.sink = sink;
        return new AutoCloseable() { // from class: com.wangzan101.mika.task.LocalChannel$$ExternalSyntheticLambda0
            @Override // java.lang.AutoCloseable
            public final void close() {
                LocalChannel.start$lambda$0(this.f$0, sink);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(LocalChannel localChannel, ChannelInputSink channelInputSink) {
        if (localChannel.sink == channelInputSink) {
            localChannel.sink = null;
        }
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public Object send(ChannelPeer channelPeer, Delivery delivery, Continuation<? super SendOutcome> continuation) {
        return delivery instanceof Delivery.Image ? SendOutcome.Failed : this.deliverLocal.invoke(channelPeer, delivery, continuation);
    }

    public final Object receive(ChannelInput channelInput, Continuation<? super Unit> continuation) {
        Object objReceive;
        ChannelInputSink channelInputSink = this.sink;
        return (channelInputSink == null || (objReceive = channelInputSink.receive(channelInput, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objReceive;
    }
}
