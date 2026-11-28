package com.wangzan101.mika.capsule;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CapsuleOverlays.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CapsuleOverlaysKt$CardOverlay$1$1$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    CapsuleOverlaysKt$CardOverlay$1$1$2$1(Object obj) {
        super(0, obj, CapsuleGesturesKt.class, AppsAfterTask.KEY_CLOSED, "closed(Lcom/wangzan101/mika/capsule/CapsuleController;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CapsuleGesturesKt.closed((CapsuleController) this.receiver);
    }
}
