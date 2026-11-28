package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.setup.RootShell;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RunToolStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunToolStageKt$assembleTools$tools$10$1 extends FunctionReferenceImpl implements Function0<String> {
    RunToolStageKt$assembleTools$tools$10$1(Object obj) {
        super(0, obj, RootShell.class, "su", "su()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((RootShell) this.receiver).su();
    }
}
