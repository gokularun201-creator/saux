package com.wangzan101.mika.cap.phone.a11y;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: ScreenCapture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ScreenCapture$awaitFrameAfter$3 extends FunctionReferenceImpl implements Function2<Long, Continuation<? super Unit>, Object>, SuspendFunction {
    public static final ScreenCapture$awaitFrameAfter$3 INSTANCE = new ScreenCapture$awaitFrameAfter$3();

    ScreenCapture$awaitFrameAfter$3() {
        super(2, DelayKt.class, "delay", "delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    public final Object invoke(long j, Continuation<? super Unit> continuation) {
        return DelayKt.delay(j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
        return invoke(l.longValue(), continuation);
    }
}
