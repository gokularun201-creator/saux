package com.wangzan101.mika.settings.ui.models;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupScreenKt$ModelSetupScreen$actions$7$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    ModelSetupScreenKt$ModelSetupScreen$actions$7$1(Object obj) {
        super(1, obj, ModelSetupFormOpsKt.class, "setManual", "setManual(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Z)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ModelSetupFormOpsKt.setManual((ModelSetupViewModel) this.receiver, z);
    }
}
