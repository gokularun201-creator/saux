package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunPrepStagesKt$assembleWeb$web$1$stack$1 extends FunctionReferenceImpl implements Function1<WebStack, Unit> {
    public static final RunPrepStagesKt$assembleWeb$web$1$stack$1 INSTANCE = new RunPrepStagesKt$assembleWeb$web$1$stack$1();

    RunPrepStagesKt$assembleWeb$web$1$stack$1() {
        super(1, WebStack.class, AppAfterTask.CLOSE, "close()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(WebStack webStack) {
        invoke2(webStack);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(WebStack p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.close();
    }
}
