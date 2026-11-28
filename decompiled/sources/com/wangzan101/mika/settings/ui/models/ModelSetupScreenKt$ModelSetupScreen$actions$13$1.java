package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.ModelRole;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupScreenKt$ModelSetupScreen$actions$13$1 extends FunctionReferenceImpl implements Function2<ModelRole, Integer, Unit> {
    ModelSetupScreenKt$ModelSetupScreen$actions$13$1(Object obj) {
        super(2, obj, ModelSetupPickOpsKt.class, "clearFallback", "clearFallback(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/core/model/ModelRole;I)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(ModelRole modelRole, Integer num) {
        invoke(modelRole, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ModelRole p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ModelSetupPickOpsKt.clearFallback((ModelSetupViewModel) this.receiver, p0, i);
    }
}
