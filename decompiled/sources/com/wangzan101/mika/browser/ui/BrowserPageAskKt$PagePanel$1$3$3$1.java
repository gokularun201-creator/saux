package com.wangzan101.mika.browser.ui;

import com.wangzan101.mika.capsule.CardActions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BrowserPageAsk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class BrowserPageAskKt$PagePanel$1$3$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    BrowserPageAskKt$PagePanel$1$3$3$1(Object obj) {
        super(0, obj, CardActions.class, "collapse", "collapse()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((CardActions) this.receiver).collapse();
    }
}
