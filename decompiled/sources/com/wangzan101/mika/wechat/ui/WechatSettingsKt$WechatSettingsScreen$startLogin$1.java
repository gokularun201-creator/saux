package com.wangzan101.mika.wechat.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.cap.wechat.WechatAccount;
import com.wangzan101.mika.core.cap.wechat.WechatQrStart;
import com.wangzan101.mika.ui.QrCodeImageKt;
import com.wangzan101.mika.wechat.WechatRuntime;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: WechatSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$startLogin$1", f = "WechatSettings.kt", i = {}, l = {127, 136}, m = "invokeSuspend", n = {}, s = {})
final class WechatSettingsKt$WechatSettingsScreen$startLogin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $bound$delegate;
    final /* synthetic */ String $expiredText;
    final /* synthetic */ int $generation;
    final /* synthetic */ MutableState<Boolean> $loginBusy$delegate;
    final /* synthetic */ MutableState<String> $loginContent$delegate;
    final /* synthetic */ MutableState<String> $loginError$delegate;
    final /* synthetic */ String $loginFailedText;
    final /* synthetic */ MutableIntState $loginGeneration$delegate;
    final /* synthetic */ MutableState<Job> $loginJob$delegate;
    final /* synthetic */ WechatRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WechatSettingsKt$WechatSettingsScreen$startLogin$1(WechatRuntime wechatRuntime, int i, String str, String str2, MutableIntState mutableIntState, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Job> mutableState5, Continuation<? super WechatSettingsKt$WechatSettingsScreen$startLogin$1> continuation) {
        super(2, continuation);
        this.$runtime = wechatRuntime;
        this.$generation = i;
        this.$expiredText = str;
        this.$loginFailedText = str2;
        this.$loginGeneration$delegate = mutableIntState;
        this.$loginContent$delegate = mutableState;
        this.$loginBusy$delegate = mutableState2;
        this.$loginError$delegate = mutableState3;
        this.$bound$delegate = mutableState4;
        this.$loginJob$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WechatSettingsKt$WechatSettingsScreen$startLogin$1(this.$runtime, this.$generation, this.$expiredText, this.$loginFailedText, this.$loginGeneration$delegate, this.$loginContent$delegate, this.$loginBusy$delegate, this.$loginError$delegate, this.$bound$delegate, this.$loginJob$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WechatSettingsKt$WechatSettingsScreen$startLogin$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0091 A[Catch: all -> 0x0021, CancellationException -> 0x0024, Exception -> 0x00c6, TryCatch #1 {Exception -> 0x00c6, blocks: (B:6:0x0010, B:40:0x0085, B:42:0x0091, B:44:0x0098, B:45:0x00a0, B:10:0x001d, B:20:0x0038, B:22:0x0040, B:26:0x004b, B:28:0x0051, B:34:0x0060, B:36:0x006d, B:37:0x0077, B:49:0x00ba, B:50:0x00c5, B:17:0x002a), top: B:64:0x000a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098 A[Catch: all -> 0x0021, CancellationException -> 0x0024, Exception -> 0x00c6, TryCatch #1 {Exception -> 0x00c6, blocks: (B:6:0x0010, B:40:0x0085, B:42:0x0091, B:44:0x0098, B:45:0x00a0, B:10:0x001d, B:20:0x0038, B:22:0x0040, B:26:0x004b, B:28:0x0051, B:34:0x0060, B:36:0x006d, B:37:0x0077, B:49:0x00ba, B:50:0x00c5, B:17:0x002a), top: B:64:0x000a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0 A[Catch: all -> 0x0021, CancellationException -> 0x0024, Exception -> 0x00c6, TRY_LEAVE, TryCatch #1 {Exception -> 0x00c6, blocks: (B:6:0x0010, B:40:0x0085, B:42:0x0091, B:44:0x0098, B:45:0x00a0, B:10:0x001d, B:20:0x0038, B:22:0x0040, B:26:0x004b, B:28:0x0051, B:34:0x0060, B:36:0x006d, B:37:0x0077, B:49:0x00ba, B:50:0x00c5, B:17:0x002a), top: B:64:0x000a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        WechatAccount wechatAccount;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        wechatAccount = (WechatAccount) obj;
                        if (WechatSettingsKt.WechatSettingsScreen$lambda$16(this.$loginGeneration$delegate) == this.$generation) {
                            this.$loginContent$delegate.setValue(null);
                            if (wechatAccount == null) {
                                WechatSettingsKt.WechatSettingsScreen$lambda$5(this.$bound$delegate, true);
                            } else {
                                this.$loginError$delegate.setValue(this.$expiredText);
                            }
                        }
                        if (WechatSettingsKt.WechatSettingsScreen$lambda$16(this.$loginGeneration$delegate) == this.$generation) {
                            WechatSettingsKt.WechatSettingsScreen$lambda$11(this.$loginBusy$delegate, false);
                            this.$loginJob$delegate.setValue(null);
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.$runtime.startLogin(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    WechatQrStart wechatQrStart = (WechatQrStart) obj;
                    String qrcode = wechatQrStart.getQrcode();
                    if (qrcode == null || StringsKt.isBlank(qrcode)) {
                        qrcode = null;
                    }
                    String qrContent = wechatQrStart.getQrContent();
                    if (qrContent == null || StringsKt.isBlank(qrContent)) {
                        qrContent = null;
                    }
                    if (qrcode == null || qrContent == null) {
                        throw new IllegalStateException("Incomplete QR login response".toString());
                    }
                    QrCodeImageKt.encodeQr(qrContent);
                    if (WechatSettingsKt.WechatSettingsScreen$lambda$16(this.$loginGeneration$delegate) == this.$generation) {
                        this.$loginContent$delegate.setValue(qrContent);
                        WechatSettingsKt.WechatSettingsScreen$lambda$11(this.$loginBusy$delegate, false);
                    }
                    this.label = 2;
                    obj = this.$runtime.awaitLogin(qrcode, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    wechatAccount = (WechatAccount) obj;
                    if (WechatSettingsKt.WechatSettingsScreen$lambda$16(this.$loginGeneration$delegate) == this.$generation) {
                        this.$loginContent$delegate.setValue(null);
                        if (wechatAccount == null) {
                            WechatSettingsKt.WechatSettingsScreen$lambda$5(this.$bound$delegate, true);
                        } else {
                            this.$loginError$delegate.setValue(this.$expiredText);
                        }
                    }
                    if (WechatSettingsKt.WechatSettingsScreen$lambda$16(this.$loginGeneration$delegate) == this.$generation) {
                        WechatSettingsKt.WechatSettingsScreen$lambda$11(this.$loginBusy$delegate, false);
                        this.$loginJob$delegate.setValue(null);
                    }
                    return Unit.INSTANCE;
                } catch (Exception unused) {
                    if (WechatSettingsKt.WechatSettingsScreen$lambda$16(this.$loginGeneration$delegate) == this.$generation) {
                        this.$loginContent$delegate.setValue(null);
                        this.$loginError$delegate.setValue(this.$loginFailedText);
                    }
                    if (WechatSettingsKt.WechatSettingsScreen$lambda$16(this.$loginGeneration$delegate) == this.$generation) {
                    }
                }
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            if (WechatSettingsKt.WechatSettingsScreen$lambda$16(this.$loginGeneration$delegate) == this.$generation) {
                WechatSettingsKt.WechatSettingsScreen$lambda$11(this.$loginBusy$delegate, false);
                this.$loginJob$delegate.setValue(null);
            }
            throw th;
        }
    }
}
