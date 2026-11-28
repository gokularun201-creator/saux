package com.wangzan101.mika.settings.ui.models;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupScreenKt$ModelSetupScreen$actions$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    ModelSetupScreenKt$ModelSetupScreen$actions$1$1(Object obj) {
        super(1, obj, ModelSetupFormOpsKt.class, "selectPreset", "selectPreset(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Ljava/lang/String;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ModelSetupFormOpsKt.selectPreset((ModelSetupViewModel) this.receiver, p0);
    }
}
