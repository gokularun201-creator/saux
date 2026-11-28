package com.wangzan101.mika.capsule;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.TransformOrigin;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CapsuleOverlays.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CapsuleOverlaysKt$CardOverlay$1$1$1$1 extends FunctionReferenceImpl implements Function1<Size, TransformOrigin> {
    CapsuleOverlaysKt$CardOverlay$1$1$1$1(Object obj) {
        super(1, obj, CapsuleGesturesKt.class, "cardOrigin", "cardOrigin-d16Qtg0(Lcom/wangzan101/mika/capsule/CapsuleController;J)J", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ TransformOrigin invoke(Size size) {
        return TransformOrigin.m4220boximpl(m7182invokemJabgFs(size.getPackedValue()));
    }

    /* JADX INFO: renamed from: invoke-mJabgFs, reason: not valid java name */
    public final long m7182invokemJabgFs(long j) {
        return CapsuleGesturesKt.m7167cardOrigind16Qtg0((CapsuleController) this.receiver, j);
    }
}
