package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ScreenCapture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture", f = "ScreenCapture.kt", i = {}, l = {DrawerStylesKt.MENU_OUT_MS}, m = "awaitFrameAfter$app_release", n = {}, s = {})
final class ScreenCapture$awaitFrameAfter$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenCapture this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenCapture$awaitFrameAfter$1(ScreenCapture screenCapture, Continuation<? super ScreenCapture$awaitFrameAfter$1> continuation) {
        super(continuation);
        this.this$0 = screenCapture;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.awaitFrameAfter$app_release(0L, this);
    }
}
