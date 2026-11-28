package com.wangzan101.mika.task;

import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.run.Channel;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.Outbox;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ResultDelivery.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0086@¢\u0006\u0002\u0010\u0014J.\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0017R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/task/ResultDelivery;", "", "<init>", "()V", "IMAGE_EXTENSIONS", "", "", "prepare", "", "outbox", "Lcom/wangzan101/mika/core/run/Outbox;", "channel", "Lcom/wangzan101/mika/core/run/Channel;", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "result", "Lcom/wangzan101/mika/core/run/Delivery$Result;", "files", "", "Lcom/wangzan101/mika/chat/SharedFile;", "(Lcom/wangzan101/mika/core/run/Outbox;Lcom/wangzan101/mika/core/run/Channel;Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery$Result;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "send", "Lcom/wangzan101/mika/core/run/DeliveryState;", "(Lcom/wangzan101/mika/core/run/Outbox;Lcom/wangzan101/mika/core/run/Channel;Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery$Result;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResultDelivery {
    public static final ResultDelivery INSTANCE = new ResultDelivery();
    private static final Set<String> IMAGE_EXTENSIONS = SetsKt.setOf((Object[]) new String[]{"png", "jpg", "jpeg", "gif", "webp"});
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ResultDelivery$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResultDelivery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.ResultDelivery", f = "ResultDelivery.kt", i = {0, 0, 0, 0, 0, 1}, l = {32, 41}, m = "send", n = {"outbox", "channel", "peer", "result", "destination$iv$iv", "state"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResultDelivery.this.send(null, null, null, null, this);
        }
    }

    private ResultDelivery() {
    }

    public final Object prepare(Outbox outbox, Channel channel, ChannelPeer channelPeer, Delivery.Result result, List<SharedFile> list, Continuation<? super Unit> continuation) {
        ArrayList arrayListEmptyList;
        if (channel.getSupportsImages()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Set<String> set = IMAGE_EXTENSIONS;
                String lowerCase = StringsKt.substringAfterLast(((SharedFile) obj).getName(), '.', "").toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (set.contains(lowerCase)) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (hashSet.add(((SharedFile) obj2).getUri())) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            int i = 0;
            for (Object obj3 : arrayList3) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SharedFile sharedFile = (SharedFile) obj3;
                arrayList4.add(new Delivery.Image(result.getId() + ":image:" + i, result.getThreadId(), sharedFile.getUri(), sharedFile.getName(), sharedFile.getSize(), sharedFile.getSha256()));
                i = i2;
            }
            arrayListEmptyList = arrayList4;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        Object objPrepare = outbox.prepare(channelPeer, CollectionsKt.plus((Collection) CollectionsKt.listOf(result), arrayListEmptyList), continuation);
        return objPrepare == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPrepare : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0145  */
    /* JADX WARN: Code duplicated, block: B:45:0x0161 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0162 -> B:47:0x0167). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object send(com.wangzan101.mika.core.run.Outbox r17, com.wangzan101.mika.core.run.Channel r18, com.wangzan101.mika.core.run.ChannelPeer r19, com.wangzan101.mika.core.run.Delivery.Result r20, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.run.DeliveryState> r21) {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.ResultDelivery.send(com.wangzan101.mika.core.run.Outbox, com.wangzan101.mika.core.run.Channel, com.wangzan101.mika.core.run.ChannelPeer, com.wangzan101.mika.core.run.Delivery$Result, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
