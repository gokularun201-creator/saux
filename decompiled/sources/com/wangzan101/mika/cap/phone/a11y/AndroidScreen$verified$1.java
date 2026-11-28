package com.wangzan101.mika.cap.phone.a11y;

import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 1, 1, 2, 2, 2, 3, 3, 3}, l = {544, 552, 570, 571, 572}, m = "verified$app_release", n = {"relocatedTo", "fallback", "action", "retryWhenUnchanged", "relocatedTo", "w", "relocatedTo", "w", "changed", "relocatedTo", Scopes.PROFILE, "changed"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
final class AndroidScreen$verified$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AndroidScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidScreen$verified$1(AndroidScreen androidScreen, Continuation<? super AndroidScreen$verified$1> continuation) {
        super(continuation);
        this.this$0 = androidScreen;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.verified$app_release(null, null, false, null, this);
    }
}
