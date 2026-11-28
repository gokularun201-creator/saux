package com.wangzan101.mika.cap.sandbox;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Attachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.Attachments", f = "Attachments.kt", i = {0, 0, 0}, l = {113}, m = "importOne$app_release", n = {"base", "onCopied", "logFailure"}, s = {"L$0", "L$1", "L$2"})
final class Attachments$importOne$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Attachments this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Attachments$importOne$1(Attachments attachments, Continuation<? super Attachments$importOne$1> continuation) {
        super(continuation);
        this.this$0 = attachments;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.importOne$app_release(null, null, null, null, null, null, null, null, null, this);
    }
}
