package com.wangzan101.mika.wechat;

import android.util.Log;
import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.core.agent.AttachmentLines;
import com.wangzan101.mika.core.cap.wechat.WechatAccount;
import com.wangzan101.mika.core.cap.wechat.WechatApi;
import com.wangzan101.mika.core.cap.wechat.WechatApiException;
import com.wangzan101.mika.core.cap.wechat.WechatCdnMedia;
import com.wangzan101.mika.core.cap.wechat.WechatImage;
import com.wangzan101.mika.core.cap.wechat.WechatQuotedItem;
import com.wangzan101.mika.core.cap.wechat.WechatReference;
import com.wangzan101.mika.core.cap.wechat.WechatUploadedImage;
import com.wangzan101.mika.core.cap.wechat.WechatUserContent;
import com.wangzan101.mika.core.run.Channel;
import com.wangzan101.mika.core.run.ChannelInput;
import com.wangzan101.mika.core.run.ChannelInputSink;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.SendOutcome;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: WechatChannel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001GB\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000f\u0012,\b\u0002\u0010\u0010\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u0012H\u0016J\u0014\u0010(\u001a\u00060)j\u0002`*2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\bH\u0016J\u001e\u0010-\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00122\u0006\u0010/\u001a\u000200H\u0096@¢\u0006\u0002\u00101J&\u00102\u001a\u00020.2\u0006\u00103\u001a\u0002042\u0006\u0010'\u001a\u00020\u00122\u0006\u0010/\u001a\u000205H\u0082@¢\u0006\u0002\u00106J\u0010\u00107\u001a\u0004\u0018\u000108H\u0086@¢\u0006\u0002\u00109J(\u0010:\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;2\u0006\u0010=\u001a\u00020>2\u0006\u0010'\u001a\u00020\u00122\u0006\u00103\u001a\u000204H\u0002J\u0018\u0010?\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\u0006\u0010@\u001a\u00020#H\u0002J\u0012\u0010A\u001a\u0004\u0018\u00010\b2\u0006\u0010B\u001a\u00020\bH\u0002J&\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020E2\u0006\u00103\u001a\u0002042\u0006\u0010@\u001a\u00020#H\u0082@¢\u0006\u0002\u0010FR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0010\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001dX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatChannel;", "Lcom/wangzan101/mika/core/run/Channel;", "store", "Lcom/wangzan101/mika/wechat/WechatStore;", "api", "Lcom/wangzan101/mika/core/cap/wechat/WechatApi;", "activeAsk", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/run/Delivery$Ask;", "log", "", "imageFiles", "Lcom/wangzan101/mika/wechat/WechatImageFiles;", "imageFailureText", "Lkotlin/Function0;", "reportImageFailure", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "Lcom/wangzan101/mika/core/run/Delivery$Notice;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lcom/wangzan101/mika/wechat/WechatStore;Lcom/wangzan101/mika/core/cap/wechat/WechatApi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/wechat/WechatImageFiles;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", "id", "getId", "()Ljava/lang/String;", "confirms", "", "getConfirms", "()Z", "supportsImages", "getSupportsImages", "sink", "Lcom/wangzan101/mika/core/run/ChannelInputSink;", "pollLock", "Lkotlinx/coroutines/sync/Mutex;", "isAlive", "peer", RootControl.KEY_START, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "acknowledge", "messageId", "send", "Lcom/wangzan101/mika/core/run/SendOutcome;", "delivery", "Lcom/wangzan101/mika/core/run/Delivery;", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendImage", "account", "Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;", "Lcom/wangzan101/mika/core/run/Delivery$Image;", "(Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;Lcom/wangzan101/mika/core/run/ChannelPeer;Lcom/wangzan101/mika/core/run/Delivery$Image;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollOnce", "Lcom/wangzan101/mika/core/cap/wechat/WechatUpdates;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveImages", "", "Lcom/wangzan101/mika/wechat/WechatImageSource;", "content", "Lcom/wangzan101/mika/core/cap/wechat/WechatUserContent;", "current", "input", "activeInputAskId", "threadId", "dispatchPending", "pending", "Lcom/wangzan101/mika/wechat/PendingWechatMessage;", "(Lcom/wangzan101/mika/wechat/PendingWechatMessage;Lcom/wangzan101/mika/core/cap/wechat/WechatAccount;Lcom/wangzan101/mika/core/run/ChannelInputSink;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatChannel implements Channel {
    public static final String ID = "wechat";
    private static final String TAG = "MikaWechat";
    private final Function1<String, Delivery.Ask> activeAsk;
    private final WechatApi api;
    private final boolean confirms;
    private final String id;
    private final Function0<String> imageFailureText;
    private final WechatImageFiles imageFiles;
    private final Function1<String, Unit> log;
    private final Mutex pollLock;
    private final Function3<ChannelPeer, Delivery.Notice, Continuation<? super Unit>, Object> reportImageFailure;
    private volatile ChannelInputSink sink;
    private final WechatStore store;
    private final boolean supportsImages;
    public static final int $stable = 8;
    private static final Regex LEGACY_IMAGE_PATH = new Regex("/workspace/inbox/wechat-\\d+(?: \\(\\d+\\))?\\.(?:png|jpe?g|gif|webp)");

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatChannel$dispatchPending$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WechatChannel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatChannel", f = "WechatChannel.kt", i = {0, 0, 0, 1, 1, 1}, l = {182, 182, 187}, m = "dispatchPending", n = {"pending", "account", "input", "pending", "account", "input"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C18761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C18761(Continuation<? super C18761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WechatChannel.this.dispatchPending(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatChannel$pollOnce$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WechatChannel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatChannel", f = "WechatChannel.kt", i = {0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {204, 106, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 130, TarConstants.CHKSUM_OFFSET}, m = "pollOnce", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "account", "input", "$this$withLock_u24default$iv", "account", "input", "$this$withLock_u24default$iv", "account", "input", "updates", "messageId", "peer", "$this$withLock_u24default$iv", "account", "input", "updates"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3"})
    static final class C18771 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C18771(Continuation<? super C18771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WechatChannel.this.pollOnce(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WechatChannel(WechatStore store, WechatApi api, Function1<? super String, Delivery.Ask> activeAsk, Function1<? super String, Unit> log, WechatImageFiles wechatImageFiles, Function0<String> imageFailureText, Function3<? super ChannelPeer, ? super Delivery.Notice, ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(activeAsk, "activeAsk");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(imageFailureText, "imageFailureText");
        this.store = store;
        this.api = api;
        this.activeAsk = activeAsk;
        this.log = log;
        this.imageFiles = wechatImageFiles;
        this.imageFailureText = imageFailureText;
        this.reportImageFailure = function3;
        this.id = ID;
        this.supportsImages = true;
        this.pollLock = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ WechatChannel(WechatStore wechatStore, WechatApi wechatApi, Function1 function1, Function1 function2, WechatImageFiles wechatImageFiles, Function0 function0, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(wechatStore, wechatApi, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.wechat.WechatChannel.1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        } : function1, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.wechat.WechatChannel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatChannel._init_$lambda$0((String) obj);
            }
        } : function2, (i & 16) != 0 ? null : wechatImageFiles, (i & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.wechat.WechatChannel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WechatChannel._init_$lambda$1();
            }
        } : function0, (i & 64) != 0 ? null : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.i(TAG, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$1() {
        return "The images could not be received. No task was started. Please resend fewer or smaller images.";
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
    public boolean getSupportsImages() {
        return this.supportsImages;
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public boolean isAlive(ChannelPeer peer) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        return WechatStore.accepts$default(this.store, peer, null, 2, null);
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public AutoCloseable start(final ChannelInputSink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.sink = sink;
        return new AutoCloseable() { // from class: com.wangzan101.mika.wechat.WechatChannel$$ExternalSyntheticLambda2
            @Override // java.lang.AutoCloseable
            public final void close() {
                WechatChannel.start$lambda$2(this.f$0, sink);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$2(WechatChannel wechatChannel, ChannelInputSink channelInputSink) {
        if (wechatChannel.sink == channelInputSink) {
            wechatChannel.sink = null;
        }
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public void acknowledge(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        WechatStore.acknowledge$default(this.store, messageId, null, 2, null);
    }

    @Override // com.wangzan101.mika.core.run.Channel
    public Object send(ChannelPeer channelPeer, Delivery delivery, Continuation<? super SendOutcome> continuation) {
        String text;
        if (!Intrinsics.areEqual(channelPeer.getChannelId(), getId()) || !isAlive(channelPeer)) {
            return SendOutcome.Failed;
        }
        WechatAccount wechatAccountAccount = this.store.account();
        if (wechatAccountAccount == null) {
            return SendOutcome.Failed;
        }
        boolean z = delivery instanceof Delivery.Image;
        if (z) {
            return sendImage(wechatAccountAccount, channelPeer, (Delivery.Image) delivery, continuation);
        }
        if (delivery instanceof Delivery.Ask) {
            text = ((Delivery.Ask) delivery).getText();
        } else if (delivery instanceof Delivery.Result) {
            text = ((Delivery.Result) delivery).getText();
        } else if (delivery instanceof Delivery.Notice) {
            text = ((Delivery.Notice) delivery).getText();
        } else {
            if (!(delivery instanceof Delivery.Progress)) {
                if (!z) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("handled above".toString());
            }
            text = ((Delivery.Progress) delivery).getText();
        }
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(channelPeer, wechatAccountAccount, delivery, text, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatChannel$send$2, reason: invalid class name */
    /* JADX INFO: compiled from: WechatChannel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/run/SendOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatChannel$send$2", f = "WechatChannel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SendOutcome>, Object> {
        final /* synthetic */ WechatAccount $account;
        final /* synthetic */ Delivery $delivery;
        final /* synthetic */ ChannelPeer $peer;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ChannelPeer channelPeer, WechatAccount wechatAccount, Delivery delivery, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$peer = channelPeer;
            this.$account = wechatAccount;
            this.$delivery = delivery;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WechatChannel.this.new AnonymousClass2(this.$peer, this.$account, this.$delivery, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SendOutcome> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SendOutcome sendOutcome;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            long jNanoTime = System.nanoTime();
            try {
                if (!WechatChannel.this.store.accepts(this.$peer, this.$account)) {
                    return SendOutcome.Failed;
                }
                WechatChannel.this.api.sendText(this.$account, this.$peer.getPeerId(), this.$delivery.getId(), this.$text, WechatChannel.this.store.contextToken(this.$peer.getPeerId()));
                sendOutcome = SendOutcome.Delivered;
                WechatChannel.this.log.invoke(Reflection.getOrCreateKotlinClass(this.$delivery.getClass()).getSimpleName() + " send " + sendOutcome + " in " + ((System.nanoTime() - jNanoTime) / ((long) 1000000)) + " ms");
                return sendOutcome;
            } catch (WechatApiException unused) {
                sendOutcome = SendOutcome.Failed;
            } catch (IOException unused2) {
                sendOutcome = SendOutcome.Uncertain;
            } catch (CancellationException e) {
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.WechatChannel$sendImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WechatChannel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/run/SendOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.WechatChannel$sendImage$2", f = "WechatChannel.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX, 87, 93}, m = "invokeSuspend", n = {}, s = {})
    static final class C18782 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SendOutcome>, Object> {
        final /* synthetic */ WechatAccount $account;
        final /* synthetic */ Delivery.Image $delivery;
        final /* synthetic */ ChannelPeer $peer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18782(Delivery.Image image, ChannelPeer channelPeer, WechatAccount wechatAccount, Continuation<? super C18782> continuation) {
            super(2, continuation);
            this.$delivery = image;
            this.$peer = channelPeer;
            this.$account = wechatAccount;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WechatChannel.this.new C18782(this.$delivery, this.$peer, this.$account, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SendOutcome> continuation) {
            return ((C18782) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x008a  */
        /* JADX WARN: Code duplicated, block: B:37:0x008d A[Catch: CancellationException -> 0x0016, IOException -> 0x00c0, WechatApiException -> 0x00c3, TRY_ENTER, TryCatch #3 {WechatApiException -> 0x00c3, IOException -> 0x00c0, CancellationException -> 0x0016, blocks: (B:7:0x0011, B:40:0x00bd, B:37:0x008d), top: B:49:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00bc A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WechatUploadedImage wechatUploadedImage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        WechatImageFiles wechatImageFiles = WechatChannel.this.imageFiles;
                        if (wechatImageFiles == null) {
                            return SendOutcome.Failed;
                        }
                        this.label = 1;
                        obj = wechatImageFiles.read(this.$delivery, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            wechatUploadedImage = (WechatUploadedImage) obj;
                            if (!WechatChannel.this.store.accepts(this.$peer, this.$account)) {
                                return SendOutcome.Failed;
                            }
                            this.label = 3;
                            if (WechatChannel.this.api.sendImage(this.$account, this.$peer.getPeerId(), this.$delivery.getId(), wechatUploadedImage, WechatChannel.this.store.contextToken(this.$peer.getPeerId()), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return SendOutcome.Delivered;
                    }
                    byte[] bArr = (byte[]) obj;
                    if (!WechatChannel.this.store.accepts(this.$peer, this.$account)) {
                        return SendOutcome.Failed;
                    }
                    this.label = 2;
                    obj = WechatChannel.this.api.uploadImage(this.$account, this.$peer.getPeerId(), bArr, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    wechatUploadedImage = (WechatUploadedImage) obj;
                    if (!WechatChannel.this.store.accepts(this.$peer, this.$account)) {
                        return SendOutcome.Failed;
                    }
                    this.label = 3;
                    if (WechatChannel.this.api.sendImage(this.$account, this.$peer.getPeerId(), this.$delivery.getId(), wechatUploadedImage, WechatChannel.this.store.contextToken(this.$peer.getPeerId()), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return SendOutcome.Delivered;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    return SendOutcome.Failed;
                }
            } catch (WechatApiException unused2) {
                return SendOutcome.Failed;
            } catch (IOException unused3) {
                return SendOutcome.Uncertain;
            } catch (CancellationException e2) {
                throw e2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendImage(WechatAccount wechatAccount, ChannelPeer channelPeer, Delivery.Image image, Continuation<? super SendOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C18782(image, channelPeer, wechatAccount, null), continuation);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x035c -> B:168:0x035f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x0362 -> B:168:0x035f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x0373 -> B:177:0x037c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9611. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object pollOnce(kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.cap.wechat.WechatUpdates> r31) {
        /*
            Method dump skipped, instruction units count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.wechat.WechatChannel.pollOnce(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pollOnce$lambda$10$lambda$9$lambda$6(WechatChannel wechatChannel, WechatAccount wechatAccount, ChannelInputSink channelInputSink, String str, ChannelPeer channelPeer, String str2, WechatUserContent wechatUserContent, List list) {
        List stored = list;
        Intrinsics.checkNotNullParameter(stored, "stored");
        if (!wechatChannel.current(wechatAccount, channelInputSink)) {
            return false;
        }
        if (str != null && !Intrinsics.areEqual(wechatChannel.activeInputAskId(channelPeer.getThreadId()), str)) {
            wechatChannel.store.acknowledge(str2, wechatAccount);
            return false;
        }
        AttachmentLines attachmentLines = AttachmentLines.INSTANCE;
        String text = wechatUserContent.getText();
        List<SavedWechatImage> list2 = stored;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (SavedWechatImage savedWechatImage : list2) {
            arrayList.add(TuplesKt.to(savedWechatImage.getPath(), Long.valueOf(savedWechatImage.getBytes())));
        }
        String strComposeBytes = attachmentLines.composeBytes(text, arrayList);
        WechatStore wechatStore = wechatChannel.store;
        Boolean boolValueOf = Boolean.valueOf(str != null);
        if (wechatUserContent.getImages().isEmpty()) {
            stored = CollectionsKt.emptyList();
        }
        return wechatStore.journal(str2, channelPeer, strComposeBytes, (16 & 8) != 0 ? null : str, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? null : wechatAccount, (16 & 64) != 0 ? null : boolValueOf, (16 & 128) != 0 ? null : stored);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    private final List<WechatImageSource> resolveImages(WechatUserContent content, ChannelPeer peer, WechatAccount account) {
        String strTargetId;
        List<SavedWechatImage> listSourceImages;
        if (!content.getReferences().isEmpty()) {
            List<WechatReference> references = content.getReferences();
            ArrayList arrayList = new ArrayList();
            for (WechatReference wechatReference : references) {
                WechatQuotedItem item = wechatReference.getItem();
                WechatImage imageItem = item != null ? item.getImageItem() : null;
                WechatCdnMedia media = imageItem != null ? imageItem.getMedia() : null;
                if (item != null && item.getType() != 0 && item.getType() != 2) {
                    listSourceImages = CollectionsKt.emptyList();
                } else if (imageItem != null) {
                    String fullUrl = media != null ? media.getFullUrl() : null;
                    if (fullUrl == null || StringsKt.isBlank(fullUrl)) {
                        String encryptQueryParam = media != null ? media.getEncryptQueryParam() : null;
                        if (encryptQueryParam == null || StringsKt.isBlank(encryptQueryParam)) {
                            strTargetId = wechatReference.targetId();
                            if (strTargetId != null) {
                            }
                            return null;
                        }
                    }
                    listSourceImages = CollectionsKt.listOf(new DownloadWechatImage(imageItem));
                } else {
                    strTargetId = wechatReference.targetId();
                    if (strTargetId != null || (listSourceImages = this.store.sourceImages(peer, account, strTargetId)) == null) {
                        return null;
                    }
                }
                CollectionsKt.addAll(arrayList, listSourceImages);
            }
            return arrayList;
        }
        List<WechatImage> images = content.getImages();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(images, 10));
        Iterator<T> it = images.iterator();
        while (it.hasNext()) {
            arrayList2.add(new DownloadWechatImage((WechatImage) it.next()));
        }
        return arrayList2;
    }

    private final boolean current(WechatAccount account, ChannelInputSink input) {
        return Intrinsics.areEqual(this.store.account(), account) && this.sink == input && this.store.enabled();
    }

    private final String activeInputAskId(String threadId) {
        Delivery.Ask askInvoke = this.activeAsk.invoke(threadId);
        if (askInvoke == null) {
            return null;
        }
        if (askInvoke.getKind() != Delivery.Ask.Kind.Input) {
            askInvoke = null;
        }
        if (askInvoke != null) {
            return askInvoke.getAskId();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:56:0x0155 A[EDGE_INSN: B:56:0x0155->B:42:0x010d BREAK  A[LOOP:0: B:51:0x0138->B:66:?]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final Object dispatchPending(PendingWechatMessage pendingWechatMessage, WechatAccount wechatAccount, ChannelInputSink channelInputSink, Continuation<? super Unit> continuation) {
        C18761 c18761;
        PendingWechatMessage pendingWechatMessage2 = pendingWechatMessage;
        WechatAccount wechatAccount2 = wechatAccount;
        ChannelInputSink channelInputSink2 = channelInputSink;
        if (continuation instanceof C18761) {
            c18761 = (C18761) continuation;
            if ((c18761.label & Integer.MIN_VALUE) != 0) {
                c18761.label -= Integer.MIN_VALUE;
            } else {
                c18761 = new C18761(continuation);
            }
        } else {
            c18761 = new C18761(continuation);
        }
        Object obj = c18761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18761.label;
        boolean zBooleanValue = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!current(wechatAccount2, channelInputSink2) || !this.store.accepts(pendingWechatMessage.getPeer(), wechatAccount2)) {
                return Unit.INSTANCE;
            }
            if (pendingWechatMessage.getImageFailure()) {
                Delivery.Notice notice = new Delivery.Notice("wechat:image-failed:" + pendingWechatMessage.getPeer().getThreadId() + ":" + pendingWechatMessage.getMessageId(), pendingWechatMessage.getPeer().getThreadId(), pendingWechatMessage.getText());
                Function3<ChannelPeer, Delivery.Notice, Continuation<? super Unit>, Object> function3 = this.reportImageFailure;
                if (function3 != null) {
                    ChannelPeer peer = pendingWechatMessage.getPeer();
                    c18761.L$0 = pendingWechatMessage2;
                    c18761.L$1 = wechatAccount2;
                    c18761.L$2 = channelInputSink2;
                    c18761.label = 1;
                    if (function3.invoke(peer, notice, c18761) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    c18761.L$0 = pendingWechatMessage2;
                    c18761.L$1 = wechatAccount2;
                    c18761.L$2 = channelInputSink2;
                    c18761.label = 2;
                    if (send(pendingWechatMessage.getPeer(), notice, c18761) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                Boolean requireMatchingAsk = pendingWechatMessage.getRequireMatchingAsk();
                if (requireMatchingAsk == null) {
                    if (pendingWechatMessage.getReplyToAskId() == null) {
                        zBooleanValue = false;
                        break;
                    }
                    List<Pair<String, String>> files = AttachmentLines.INSTANCE.parse(pendingWechatMessage.getText()).getFiles();
                    if (!(files instanceof Collection) || !files.isEmpty()) {
                        Iterator<T> it = files.iterator();
                        do {
                            if (!it.hasNext()) {
                                zBooleanValue = false;
                                break;
                            }
                        } while (!LEGACY_IMAGE_PATH.matches((String) ((Pair) it.next()).component1()));
                    } else {
                        zBooleanValue = false;
                        break;
                    }
                } else {
                    zBooleanValue = requireMatchingAsk.booleanValue();
                }
                ChannelInput text = new ChannelInput.Text(pendingWechatMessage.getPeer(), pendingWechatMessage.getMessageId(), pendingWechatMessage.getText(), pendingWechatMessage.getReplyToAskId(), zBooleanValue);
                c18761.label = 3;
                if (channelInputSink2.receive(text, c18761) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        } else if (i == 1) {
            ChannelInputSink channelInputSink3 = (ChannelInputSink) c18761.L$2;
            wechatAccount2 = (WechatAccount) c18761.L$1;
            PendingWechatMessage pendingWechatMessage3 = (PendingWechatMessage) c18761.L$0;
            ResultKt.throwOnFailure(obj);
            channelInputSink2 = channelInputSink3;
            pendingWechatMessage2 = pendingWechatMessage3;
            Unit unit2 = Unit.INSTANCE;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ChannelInputSink channelInputSink4 = (ChannelInputSink) c18761.L$2;
            wechatAccount2 = (WechatAccount) c18761.L$1;
            PendingWechatMessage pendingWechatMessage4 = (PendingWechatMessage) c18761.L$0;
            ResultKt.throwOnFailure(obj);
            channelInputSink2 = channelInputSink4;
            pendingWechatMessage2 = pendingWechatMessage4;
        }
        if (current(wechatAccount2, channelInputSink2)) {
            this.store.acknowledge(pendingWechatMessage2.getMessageId(), wechatAccount2);
        }
        return Unit.INSTANCE;
    }
}
