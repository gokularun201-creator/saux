package com.wangzan101.mika.wechat;

import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WechatImageFiles.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\u0004\u0012\u00020\u00030\nH¦@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatImageFiles;", "", "receive", "", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "images", "", "Lcom/wangzan101/mika/wechat/WechatImageSource;", "accept", "Lkotlin/Function1;", "Lcom/wangzan101/mika/wechat/SavedWechatImage;", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "", "image", "Lcom/wangzan101/mika/core/run/Delivery$Image;", "(Lcom/wangzan101/mika/core/run/Delivery$Image;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface WechatImageFiles {
    Object read(Delivery.Image image, Continuation<? super byte[]> continuation);

    Object receive(ChannelPeer channelPeer, List<? extends WechatImageSource> list, Function1<? super List<SavedWechatImage>, Boolean> function1, Continuation<? super Boolean> continuation);
}
