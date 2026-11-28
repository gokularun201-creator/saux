package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ChatCards.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class NeedOps$Companion$of$7 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    NeedOps$Companion$of$7(Object obj) {
        super(1, obj, ChatViewModel.class, "approve", "approve(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((ChatViewModel) this.receiver).approve(i);
    }
}
