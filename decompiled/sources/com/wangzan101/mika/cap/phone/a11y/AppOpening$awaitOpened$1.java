package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AppOpening.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening", f = "AppOpening.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 3, 3, 3, 4, 6, 6, 7}, l = {208, 209, 215, 225, 228, 233, 245, 248}, m = "awaitOpened$app_release", n = {"packageName", "before", "hint", "user", "sharing", "launchedAt", "beforeTree", "deadline", "packageName", "before", "hint", "user", "sharing", "launchedAt", "beforeTree", "before", "beforeTree", "packageName", "before", "first", "choice", "packageName", "hint", "cover"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "J$0", "J$1", "L$0", "J$0", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$0"})
final class AppOpening$awaitOpened$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppOpening this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppOpening$awaitOpened$1(AppOpening appOpening, Continuation<? super AppOpening$awaitOpened$1> continuation) {
        super(continuation);
        this.this$0 = appOpening;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitOpened$app_release(null, null, null, false, null, 0L, this);
    }
}
