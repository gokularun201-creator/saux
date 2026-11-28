package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: RunToolStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunToolStageKt$assembleTools$tools$10$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    RunToolStageKt$assembleTools$tools$10$2(Object obj) {
        super(0, obj, RootControl.class, "commandsAllowed", "commandsAllowed()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((RootControl) this.receiver).commandsAllowed());
    }
}
