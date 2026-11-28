package com.wangzan101.mika.core.frontdesk;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DeskBackground.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.DeskBackgroundKt$deskBackground$1", f = "DeskBackground.kt", i = {0}, l = {32}, m = "render", n = {"board"}, s = {"L$0"})
final class DeskBackgroundKt$deskBackground$1$render$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeskBackgroundKt.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeskBackgroundKt$deskBackground$1$render$1(DeskBackgroundKt.AnonymousClass1 anonymousClass1, Continuation<? super DeskBackgroundKt$deskBackground$1$render$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.render(null, this);
    }
}
