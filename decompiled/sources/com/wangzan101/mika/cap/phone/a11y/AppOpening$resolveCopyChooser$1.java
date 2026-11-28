package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.ui.NavAnim;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: AppOpening.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.AppOpening", f = "AppOpening.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5}, l = {LZMA2Options.NICE_LEN_MAX, 274, 276, NavAnim.MS, 286, 287}, m = "resolveCopyChooser$app_release", n = {"packageName", "before", "hint", "shown", "targets", "user", "tried", "deadline", "packageName", "before", "hint", "shown", "targets", "user", "tried", "packageName", "before", "hint", "targets", "user", "tried", "packageName", "before", "hint", "shown", "targets", "user", "tried", "packageName", "before", "hint", "shown", "user", "tried", "until", "packageName", "before", "hint", "shown", "user", "tried", "until"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "J$0"})
final class AppOpening$resolveCopyChooser$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppOpening this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppOpening$resolveCopyChooser$1(AppOpening appOpening, Continuation<? super AppOpening$resolveCopyChooser$1> continuation) {
        super(continuation);
        this.this$0 = appOpening;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.resolveCopyChooser$app_release(null, 0, null, null, this);
    }
}
