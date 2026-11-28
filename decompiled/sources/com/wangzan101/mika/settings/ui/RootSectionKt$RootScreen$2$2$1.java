package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RootSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RootSectionKt$RootScreen$2$2$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    RootSectionKt$RootScreen$2$2$1(Object obj) {
        super(1, obj, RootControl.class, "setCommands", "setCommands(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((RootControl) this.receiver).setCommands(z);
    }
}
