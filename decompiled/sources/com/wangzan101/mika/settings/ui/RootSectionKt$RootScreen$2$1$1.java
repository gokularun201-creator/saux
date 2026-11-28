package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RootSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RootSectionKt$RootScreen$2$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    RootSectionKt$RootScreen$2$1$1(Object obj) {
        super(0, obj, RootControl.class, "requestStart", "requestStart()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((RootControl) this.receiver).requestStart();
    }
}
