package com.wangzan101.mika.wechat;

import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.cap.wechat.WechatAccount;
import com.wangzan101.mika.core.cap.wechat.WechatOwnerPort;
import com.wangzan101.mika.core.cap.wechat.WechatOwnerResult;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.run.Channel;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.DeliveryRecord;
import com.wangzan101.mika.core.run.DeliveryState;
import com.wangzan101.mika.core.run.Outbox;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: WechatOwnerSender.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000eJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/wechat/AndroidWechatOwnerPort;", "Lcom/wangzan101/mika/core/cap/wechat/WechatOwnerPort;", "store", "Lcom/wangzan101/mika/wechat/WechatStore;", "channel", "Lcom/wangzan101/mika/core/run/Channel;", "outbox", "Lcom/wangzan101/mika/core/run/Outbox;", "runKey", "", "<init>", "(Lcom/wangzan101/mika/wechat/WechatStore;Lcom/wangzan101/mika/core/run/Channel;Lcom/wangzan101/mika/core/run/Outbox;Ljava/lang/String;)V", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "(Lcom/wangzan101/mika/MikaApp;Ljava/lang/String;)V", "expectedAccount", "Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;", "expectedPeer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "send", "Lcom/wangzan101/mika/core/cap/wechat/WechatOwnerResult;", "text", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidWechatOwnerPort implements WechatOwnerPort {
    private final Channel channel;
    private final WechatAccount expectedAccount;
    private final ChannelPeer expectedPeer;
    private final Outbox outbox;
    private final String runKey;
    private final WechatStore store;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WechatOwnerSender.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeliveryState.values().length];
            try {
                iArr[DeliveryState.Delivered.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeliveryState.Uncertain.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.AndroidWechatOwnerPort$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: WechatOwnerSender.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.AndroidWechatOwnerPort", f = "WechatOwnerSender.kt", i = {}, l = {40}, m = "send", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWechatOwnerPort.this.send(null, this);
        }
    }

    public AndroidWechatOwnerPort(WechatStore store, Channel channel, Outbox outbox, String runKey) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(outbox, "outbox");
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        this.store = store;
        this.channel = channel;
        this.outbox = outbox;
        this.runKey = runKey;
        this.expectedAccount = store.account();
        this.expectedPeer = store.boundOwnerPeer();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidWechatOwnerPort(MikaApp app, String runKey) {
        this(app.getWechat().getStore(), app.getWechat().getChannel(), app.getOutbox(), runKey);
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(runKey, "runKey");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.wechat.WechatOwnerPort
    public Object send(String str, Continuation<? super WechatOwnerResult> continuation) throws NoSuchAlgorithmException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objDeliver = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDeliver);
            WechatAccount wechatAccount = this.expectedAccount;
            ChannelPeer channelPeer = this.expectedPeer;
            if (wechatAccount == null || channelPeer == null) {
                return new WechatOwnerResult(WechatOwnerResult.Status.Unavailable, "No WeChat chat is bound to the owner; nothing was sent.");
            }
            if (!Intrinsics.areEqual(this.store.account(), wechatAccount) || !Intrinsics.areEqual(this.store.boundOwnerPeer(), channelPeer)) {
                return new WechatOwnerResult(WechatOwnerResult.Status.Unavailable, "The WeChat binding changed or was paused during this run; nothing was sent.");
            }
            String str2 = "owner-send:" + this.runKey + ":" + Companion.sha256(channelPeer.getThreadId() + str);
            Outbox outbox = this.outbox;
            Channel channel = this.channel;
            Delivery.Result result = new Delivery.Result(str2, channelPeer.getThreadId(), str, false, null, 24, null);
            anonymousClass1.label = 1;
            objDeliver = outbox.deliver(channel, channelPeer, result, anonymousClass1);
            if (objDeliver == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDeliver);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[((DeliveryRecord) objDeliver).getState().ordinal()];
        if (i2 == 1) {
            return new WechatOwnerResult(WechatOwnerResult.Status.Delivered, null, 2, null);
        }
        if (i2 == 2) {
            return new WechatOwnerResult(WechatOwnerResult.Status.Uncertain, "The message was handed to the channel but delivery was not confirmed; it was not resent.");
        }
        return new WechatOwnerResult(WechatOwnerResult.Status.Failed, "The WeChat channel did not accept the message.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WechatOwnerSender.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/wechat/AndroidWechatOwnerPort$Companion;", "", "<init>", "()V", "sha256", "", "text", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String sha256(String text) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(text, "text");
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = text.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return StringsKt.take(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.wechat.AndroidWechatOwnerPort$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AndroidWechatOwnerPort.Companion.sha256$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null), 16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence sha256$lambda$0(byte b) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }
}
