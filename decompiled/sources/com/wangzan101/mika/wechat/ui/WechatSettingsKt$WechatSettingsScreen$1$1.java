package com.wangzan101.mika.wechat.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.wechat.WechatRuntime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WechatSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$1$1", f = "WechatSettings.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class WechatSettingsKt$WechatSettingsScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $bound$delegate;
    final /* synthetic */ WechatRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WechatSettingsKt$WechatSettingsScreen$1$1(WechatRuntime wechatRuntime, MutableState<Boolean> mutableState, Continuation<? super WechatSettingsKt$WechatSettingsScreen$1$1> continuation) {
        super(2, continuation);
        this.$runtime = wechatRuntime;
        this.$bound$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WechatSettingsKt$WechatSettingsScreen$1$1(this.$runtime, this.$bound$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WechatSettingsKt$WechatSettingsScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        WechatSettingsKt.WechatSettingsScreen$lambda$5(this.$bound$delegate, this.$runtime.getStore().account() != null);
        return Unit.INSTANCE;
    }
}
