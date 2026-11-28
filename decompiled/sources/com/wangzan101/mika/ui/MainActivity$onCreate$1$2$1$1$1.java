package com.wangzan101.mika.ui;

import com.wangzan101.mika.settings.ui.Fix;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MainActivity$onCreate$1$2$1$1$1 extends FunctionReferenceImpl implements Function1<Fix, Unit> {
    MainActivity$onCreate$1$2$1$1$1(Object obj) {
        super(1, obj, MainActivity.class, "perform", "perform(Lcom/wangzan101/mika/settings/ui/Fix;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Fix fix) {
        invoke2(fix);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Fix p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MainActivity) this.receiver).perform(p0);
    }
}
