package com.wangzan101.mika.capsule;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleThreadOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CapsuleThreadOpsKt$rebuildThread$built$1$1 extends FunctionReferenceImpl implements Function1<String, String> {
    CapsuleThreadOpsKt$rebuildThread$built$1$1(Object obj) {
        super(1, obj, CapsuleOverlaysKt.class, "appLabel", "appLabel(Lcom/wangzan101/mika/capsule/CapsuleController;Ljava/lang/String;)Ljava/lang/String;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return CapsuleOverlaysKt.appLabel((CapsuleController) this.receiver, p0);
    }
}
