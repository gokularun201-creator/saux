package com.wangzan101.mika.capsule;

import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleOverlays.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CapsuleOverlaysKt$CardOverlay$1$1$4$2$1 extends FunctionReferenceImpl implements Function1<Rect, Unit> {
    CapsuleOverlaysKt$CardOverlay$1$1$4$2$1(Object obj) {
        super(1, obj, CapsuleLayoutKt.class, "onHandle", "onHandle(Lcom/wangzan101/mika/capsule/CapsuleController;Landroid/graphics/Rect;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Rect rect) {
        invoke2(rect);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Rect p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        CapsuleLayoutKt.onHandle((CapsuleController) this.receiver, p0);
    }
}
