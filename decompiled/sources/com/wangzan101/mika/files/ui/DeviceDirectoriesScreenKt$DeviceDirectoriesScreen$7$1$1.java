package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.settings.DeviceDirectory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceDirectoriesScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ MutableState<Boolean> $adding$delegate;
    final /* synthetic */ MutableState<DeviceDirectory> $editing$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeviceDirectoriesScreenKt$DeviceDirectoriesScreen$7$1$1(MutableState<Boolean> mutableState, MutableState<DeviceDirectory> mutableState2) {
        super(0, Intrinsics.Kotlin.class, AppAfterTask.CLOSE, "DeviceDirectoriesScreen$close(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$adding$delegate = mutableState;
        this.$editing$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DeviceDirectoriesScreenKt.DeviceDirectoriesScreen$close(this.$adding$delegate, this.$editing$delegate);
    }
}
