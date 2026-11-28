package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.settings.ImageModelSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ImageModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ImageModelScreenKt$ImageModelScreen$1$4$4$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    ImageModelScreenKt$ImageModelScreen$1$4$4$1$1(Object obj) {
        super(1, obj, ImageModelSettings.class, "setAskBeforeGenerate", "setAskBeforeGenerate(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((ImageModelSettings) this.receiver).setAskBeforeGenerate(z);
    }
}
