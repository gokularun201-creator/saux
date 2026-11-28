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
/* synthetic */ class ModelSetupScreenKt$ModelSetupScreen$actions$14$1 extends FunctionReferenceImpl implements Function2<ModelRole, String, Unit> {
    ModelSetupScreenKt$ModelSetupScreen$actions$14$1(Object obj) {
        super(2, obj, ModelSetupPickOpsKt.class, "setReasoningEffort", "setReasoningEffort(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Lcom/wangzan101/mika/core/model/ModelRole;Ljava/lang/String;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(ModelRole modelRole, String str) {
        invoke2(modelRole, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ModelRole p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ModelSetupPickOpsKt.setReasoningEffort((ModelSetupViewModel) this.receiver, p0, str);
    }
}
