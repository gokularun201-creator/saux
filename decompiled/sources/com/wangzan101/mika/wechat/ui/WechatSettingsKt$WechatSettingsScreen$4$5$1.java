package com.wangzan101.mika.wechat.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.wechat.WechatRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: WechatSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WechatSettingsKt$WechatSettingsScreen$4$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<String> $actionError$delegate;
    final /* synthetic */ MutableState<Boolean> $bound$delegate;
    final /* synthetic */ String $expiredText;
    final /* synthetic */ MutableState<Boolean> $loginBusy$delegate;
    final /* synthetic */ MutableState<String> $loginContent$delegate;
    final /* synthetic */ MutableState<String> $loginError$delegate;
    final /* synthetic */ String $loginFailedText;
    final /* synthetic */ MutableIntState $loginGeneration$delegate;
    final /* synthetic */ MutableState<Job> $loginJob$delegate;
    final /* synthetic */ WechatRuntime $runtime;
    final /* synthetic */ CoroutineScope $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WechatSettingsKt$WechatSettingsScreen$4$5$1(CoroutineScope coroutineScope, MutableState<Job> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableIntState mutableIntState, WechatRuntime wechatRuntime, String str, String str2, MutableState<Boolean> mutableState6) {
        super(0, Intrinsics.Kotlin.class, "startLogin", "WechatSettingsScreen$startLogin(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Lcom/wangzan101/mika/wechat/WechatRuntime;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$scope = coroutineScope;
        this.$loginJob$delegate = mutableState;
        this.$actionError$delegate = mutableState2;
        this.$loginError$delegate = mutableState3;
        this.$loginContent$delegate = mutableState4;
        this.$loginBusy$delegate = mutableState5;
        this.$loginGeneration$delegate = mutableIntState;
        this.$runtime = wechatRuntime;
        this.$expiredText = str;
        this.$loginFailedText = str2;
        this.$bound$delegate = mutableState6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        WechatSettingsKt.WechatSettingsScreen$startLogin(this.$scope, this.$loginJob$delegate, this.$actionError$delegate, this.$loginError$delegate, this.$loginContent$delegate, this.$loginBusy$delegate, this.$loginGeneration$delegate, this.$runtime, this.$expiredText, this.$loginFailedText, this.$bound$delegate);
    }
}
