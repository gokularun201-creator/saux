package com.wangzan101.mika.core.screen.vision;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Locator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.screen.vision.Locator", f = "Locator.kt", i = {}, l = {212}, m = "visionBlocker$core", n = {}, s = {})
final class Locator$visionBlocker$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Locator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Locator$visionBlocker$1(Locator locator, Continuation<? super Locator$visionBlocker$1> continuation) {
        super(continuation);
        this.this$0 = locator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.visionBlocker$core(this);
    }
}
