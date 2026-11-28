package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RunToolStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunToolStageKt$assembleTools$deviceImports$1 extends FunctionReferenceImpl implements Function0<Long> {
    RunToolStageKt$assembleTools$deviceImports$1(Object obj) {
        super(0, obj, AndroidSandbox.class, "freeBytes", "freeBytes()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(((AndroidSandbox) this.receiver).freeBytes());
    }
}
