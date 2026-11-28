package com.wangzan101.mika.ui.terminal;

import com.wangzan101.mika.core.eval.RunFacts;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TerminalActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class TerminalActivity$onCreate$1$2$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    TerminalActivity$onCreate$1$2$1$1(Object obj) {
        super(0, obj, TerminalActivity.class, RunFacts.LEGACY_FINISH, "finish()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((TerminalActivity) this.receiver).finish();
    }
}
