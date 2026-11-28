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
/* synthetic */ class DeviceFileBrowserKt$DeviceFileBrowserScreen$4$1$7$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<String> $activeQuery$delegate;
    final /* synthetic */ MutableState<Boolean> $append$delegate;
    final /* synthetic */ MutableState<String> $cursor$delegate;
    final /* synthetic */ MutableState<List<DeviceFileEntry>> $entries$delegate;
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MutableIntState $request$delegate;
    final /* synthetic */ MutableState<Boolean> $truncated$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceFileBrowserKt$DeviceFileBrowserScreen$4$1$7$1(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<List<DeviceFileEntry>> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableIntState mutableIntState) {
        super(0, Intrinsics.Kotlin.class, "clearSearch", "DeviceFileBrowserScreen$clearSearch(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;)V", 0);
        this.$query$delegate = mutableState;
        this.$activeQuery$delegate = mutableState2;
        this.$loading$delegate = mutableState3;
        this.$entries$delegate = mutableState4;
        this.$cursor$delegate = mutableState5;
        this.$append$delegate = mutableState6;
        this.$truncated$delegate = mutableState7;
        this.$request$delegate = mutableIntState;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DeviceFileBrowserKt.DeviceFileBrowserScreen$clearSearch(this.$query$delegate, this.$activeQuery$delegate, this.$loading$delegate, this.$entries$delegate, this.$cursor$delegate, this.$append$delegate, this.$truncated$delegate, this.$request$delegate);
    }
}
