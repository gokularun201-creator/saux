package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallActionResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallVoiceSetup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CallVoiceSetupKt$CallVoiceScreen$1$16$1 extends FunctionReferenceImpl implements Function1<Function1<? super Continuation<? super CallActionResult>, ? extends Object>, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ String $failureText;
    final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
    final /* synthetic */ CoroutineScope $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallVoiceSetupKt$CallVoiceScreen$1$16$1(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<CallActionResult> mutableState2, String str) {
        super(1, Intrinsics.Kotlin.class, "run", "CallVoiceScreen$run(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        this.$scope = coroutineScope;
        this.$busy$delegate = mutableState;
        this.$feedback$delegate = mutableState2;
        this.$failureText = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1) {
        invoke2(function1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function1<? super Continuation<? super CallActionResult>, ? extends Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        CallVoiceSetupKt.CallVoiceScreen$run(this.$scope, this.$busy$delegate, this.$feedback$delegate, this.$failureText, p0);
    }
}
