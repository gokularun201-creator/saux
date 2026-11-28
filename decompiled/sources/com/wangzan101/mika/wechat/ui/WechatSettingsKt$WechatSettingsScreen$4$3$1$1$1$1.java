package com.wangzan101.mika.wechat.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: WechatSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class WechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<Boolean> $loginBusy$delegate;
    final /* synthetic */ MutableState<String> $loginContent$delegate;
    final /* synthetic */ MutableState<String> $loginError$delegate;
    final /* synthetic */ MutableIntState $loginGeneration$delegate;
    final /* synthetic */ MutableState<Job> $loginJob$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1(MutableIntState mutableIntState, MutableState<Job> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4) {
        super(0, Intrinsics.Kotlin.class, "cancelLogin", "WechatSettingsScreen$cancelLogin(Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$loginGeneration$delegate = mutableIntState;
        this.$loginJob$delegate = mutableState;
        this.$loginContent$delegate = mutableState2;
        this.$loginBusy$delegate = mutableState3;
        this.$loginError$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        WechatSettingsKt.WechatSettingsScreen$cancelLogin(this.$loginGeneration$delegate, this.$loginJob$delegate, this.$loginContent$delegate, this.$loginBusy$delegate, this.$loginError$delegate);
    }
}
