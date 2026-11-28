package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.workspace.DeviceFileEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFileBrowser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class DeviceFileBrowserKt$DeviceFileBrowserScreen$4$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<String> $activeQuery$delegate;
    final /* synthetic */ MutableState<Boolean> $append$delegate;
    final /* synthetic */ MutableState<List<DeviceBreadcrumb>> $crumbs$delegate;
    final /* synthetic */ MutableState<String> $cursor$delegate;
    final /* synthetic */ MutableState<List<DeviceFileEntry>> $entries$delegate;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ Function0<Unit> $onClose;
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MutableIntState $request$delegate;
    final /* synthetic */ MutableState<Boolean> $showHistory$delegate;
    final /* synthetic */ MutableState<Boolean> $truncated$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceFileBrowserKt$DeviceFileBrowserScreen$4$1$1$1(Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<List<DeviceFileEntry>> mutableState5, MutableState<String> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8, MutableIntState mutableIntState, MutableState<List<DeviceBreadcrumb>> mutableState9) {
        super(0, Intrinsics.Kotlin.class, "handleBack", "DeviceFileBrowserScreen$handleBack(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$onClose = function0;
        this.$showHistory$delegate = mutableState;
        this.$activeQuery$delegate = mutableState2;
        this.$query$delegate = mutableState3;
        this.$loading$delegate = mutableState4;
        this.$entries$delegate = mutableState5;
        this.$cursor$delegate = mutableState6;
        this.$append$delegate = mutableState7;
        this.$truncated$delegate = mutableState8;
        this.$request$delegate = mutableIntState;
        this.$crumbs$delegate = mutableState9;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DeviceFileBrowserKt.DeviceFileBrowserScreen$handleBack(this.$onClose, this.$showHistory$delegate, this.$activeQuery$delegate, this.$query$delegate, this.$loading$delegate, this.$entries$delegate, this.$cursor$delegate, this.$append$delegate, this.$truncated$delegate, this.$request$delegate, this.$crumbs$delegate);
    }
}
