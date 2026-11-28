package com.wangzan101.mika.settings.ui.models;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupScreenKt$ModelSetupScreen$4$detailActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    ModelSetupScreenKt$ModelSetupScreen$4$detailActions$1$1(Object obj) {
        super(0, obj, ModelSetupPickOpsKt.class, "clearManualPick", "clearManualPick(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ModelSetupPickOpsKt.clearManualPick((ModelSetupViewModel) this.receiver);
    }
}
