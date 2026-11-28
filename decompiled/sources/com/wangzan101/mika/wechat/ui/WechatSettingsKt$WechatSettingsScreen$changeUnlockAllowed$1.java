package com.wangzan101.mika.wechat.ui;

import androidx.compose.runtime.MutableState;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WechatSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1", f = "WechatSettings.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
final class WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $actionBusy$delegate;
    final /* synthetic */ MutableState<String> $actionError$delegate;
    final /* synthetic */ String $actionFailedText;
    final /* synthetic */ boolean $allowed;
    final /* synthetic */ WechatRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1(String str, WechatRuntime wechatRuntime, boolean z, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Continuation<? super WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1> continuation) {
        super(2, continuation);
        this.$actionFailedText = str;
        this.$runtime = wechatRuntime;
        this.$allowed = z;
        this.$actionError$delegate = mutableState;
        this.$actionBusy$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1(this.$actionFailedText, this.$runtime, this.$allowed, this.$actionError$delegate, this.$actionBusy$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$runtime, this.$allowed, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Exception unused) {
                WechatSettingsKt.WechatSettingsScreen$lambda$26(this.$actionError$delegate, this.$actionFailedText);
            }
            WechatSettingsKt.WechatSettingsScreen$lambda$23(this.$actionBusy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            WechatSettingsKt.WechatSettingsScreen$lambda$23(this.$actionBusy$delegate, false);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WechatSettings.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1$1", f = "WechatSettings.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $allowed;
        final /* synthetic */ WechatRuntime $runtime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WechatRuntime wechatRuntime, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$runtime = wechatRuntime;
            this.$allowed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$runtime, this.$allowed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$runtime.setUnlockAllowed(this.$allowed);
            return Unit.INSTANCE;
        }
    }
}
