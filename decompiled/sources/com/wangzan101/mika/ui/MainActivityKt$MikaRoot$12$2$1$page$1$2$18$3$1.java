package com.wangzan101.mika.ui;

import com.wangzan101.mika.about.AutomaticUpdates;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    MainActivityKt$MikaRoot$12$2$1$page$1$2$18$3$1(Object obj) {
        super(1, obj, AutomaticUpdates.class, "setEnabled", "setEnabled(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((AutomaticUpdates) this.receiver).setEnabled(z);
    }
}
