package com.wangzan101.mika.core.run;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0014\u0010\u000f\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/run/Channel;", "", "id", "", "getId", "()Ljava/lang/String;", "supportsImages", "", "getSupportsImages", "()Z", "confirms", "getConfirms", "isAlive", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", RootControl.KEY_START, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "sink", "Lcom/wangzan101/mika/core/run/ChannelInputSink;", "acknowledge", "", "messageId", "send", "Lcom/wangzan101/mika/core/run/SendOutcome;", "delivery", "Lcom/wangzan101/mika/core/run/Delivery;", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Channel {

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void acknowledge(Channel channel, String messageId) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
        }

        public static boolean getSupportsImages(Channel channel) {
            return false;
        }

        public static boolean isAlive(Channel channel, ChannelPeer peer) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            return true;
        }
    }

    void acknowledge(String messageId);

    boolean getConfirms();

    String getId();

    boolean getSupportsImages();

    boolean isAlive(ChannelPeer peer);

    Object send(ChannelPeer channelPeer, Delivery delivery, Continuation<? super SendOutcome> continuation);

    AutoCloseable start(ChannelInputSink sink);
}
