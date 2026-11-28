package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$12$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<Boolean> $checklistOpen$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$12$1(MutableState<Boolean> mutableState) {
        super(0, Intrinsics.Kotlin.class, "openDeviceSettings", "CallSettingsWorkspace$openDeviceSettings(Landroidx/compose/runtime/MutableState;)V", 0);
        this.$checklistOpen$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CallSettingsScreenKt.CallSettingsWorkspace$lambda$86(this.$checklistOpen$delegate, true);
    }
}
