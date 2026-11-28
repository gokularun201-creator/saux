package com.wangzan101.mika.personal.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import com.wangzan101.mika.personal.PersonalRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class PersonalAgentScreenKt$PersonalAgentScreen$4$7$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $draft$delegate;
    final /* synthetic */ MutableState<Boolean> $followLatest$delegate;
    final /* synthetic */ SoftwareKeyboardController $keyboard;
    final /* synthetic */ PersonalRuntime $runtime;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $sendError$delegate;
    final /* synthetic */ String $sendFailed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalAgentScreenKt$PersonalAgentScreen$4$7$1(SoftwareKeyboardController softwareKeyboardController, CoroutineScope coroutineScope, MutableState<String> mutableState, MutableState<Boolean> mutableState2, PersonalRuntime personalRuntime, Context context, String str, MutableState<String> mutableState3) {
        super(0, Intrinsics.Kotlin.class, "send", "PersonalAgentScreen$send(Landroidx/compose/ui/platform/SoftwareKeyboardController;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lcom/wangzan101/mika/personal/PersonalRuntime;Landroid/content/Context;Ljava/lang/String;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$keyboard = softwareKeyboardController;
        this.$scope = coroutineScope;
        this.$draft$delegate = mutableState;
        this.$followLatest$delegate = mutableState2;
        this.$runtime = personalRuntime;
        this.$context = context;
        this.$sendFailed = str;
        this.$sendError$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        PersonalAgentScreenKt.PersonalAgentScreen$send(this.$keyboard, this.$scope, this.$draft$delegate, this.$followLatest$delegate, this.$runtime, this.$context, this.$sendFailed, this.$sendError$delegate);
    }
}
