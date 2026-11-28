package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.settings.ModelContextSettings;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ModelSetupScreenKt$ModelSetupScreen$actions$15$1 extends FunctionReferenceImpl implements Function2<String, ModelContextSettings, Boolean> {
    ModelSetupScreenKt$ModelSetupScreen$actions$15$1(Object obj) {
        super(2, obj, ModelSetupPickOpsKt.class, "setModelContext", "setModelContext(Lcom/wangzan101/mika/settings/ui/models/ModelSetupViewModel;Ljava/lang/String;Lcom/wangzan101/mika/settings/ModelContextSettings;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(String p0, ModelContextSettings p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(ModelSetupPickOpsKt.setModelContext((ModelSetupViewModel) this.receiver, p0, p1));
    }
}
