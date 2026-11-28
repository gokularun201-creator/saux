package com.wangzan101.mika.wechat.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.wechat.WechatRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WechatSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WechatSettingsKt$WechatSettingsScreen$4$4$3$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    final /* synthetic */ MutableState<Boolean> $actionBusy$delegate;
    final /* synthetic */ MutableState<String> $actionError$delegate;
    final /* synthetic */ String $actionFailedText;
    final /* synthetic */ MutableState<Boolean> $loginBusy$delegate;
    final /* synthetic */ WechatRuntime $runtime;
    final /* synthetic */ CoroutineScope $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WechatSettingsKt$WechatSettingsScreen$4$4$3$1$1(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, String str, WechatRuntime wechatRuntime) {
        super(1, Intrinsics.Kotlin.class, "changeUnlockAllowed", "WechatSettingsScreen$changeUnlockAllowed(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Lcom/wangzan101/mika/wechat/WechatRuntime;Z)V", 0);
        this.$scope = coroutineScope;
        this.$actionBusy$delegate = mutableState;
        this.$loginBusy$delegate = mutableState2;
        this.$actionError$delegate = mutableState3;
        this.$actionFailedText = str;
        this.$runtime = wechatRuntime;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        WechatSettingsKt.WechatSettingsScreen$changeUnlockAllowed(this.$scope, this.$actionBusy$delegate, this.$loginBusy$delegate, this.$actionError$delegate, this.$actionFailedText, this.$runtime, z);
    }
}
