package com.wangzan101.mika.device.ui;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceAccessSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class DeviceAccessSectionKt$DeviceAccessSection$3$5$1$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<Boolean> $editing$delegate;
    final /* synthetic */ MutableState<String> $repeat$delegate;
    final /* synthetic */ MutableState<String> $value$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceAccessSectionKt$DeviceAccessSection$3$5$1$1$2(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
        super(0, Intrinsics.Kotlin.class, "closeEditor", "DeviceAccessSection$closeEditor(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$value$delegate = mutableState;
        this.$repeat$delegate = mutableState2;
        this.$editing$delegate = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DeviceAccessSectionKt.DeviceAccessSection$closeEditor(this.$value$delegate, this.$repeat$delegate, this.$editing$delegate);
    }
}
