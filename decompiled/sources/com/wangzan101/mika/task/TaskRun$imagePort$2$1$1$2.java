package com.wangzan101.mika.task;

import com.wangzan101.mika.core.cap.image.SavedImage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRun.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class TaskRun$imagePort$2$1$1$2 extends FunctionReferenceImpl implements Function1<SavedImage, Unit> {
    TaskRun$imagePort$2$1$1$2(Object obj) {
        super(1, obj, TaskRunState.class, "addSaved", "addSaved(Lcom/wangzan101/mika/core/cap/image/SavedImage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SavedImage savedImage) {
        invoke2(savedImage);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SavedImage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((TaskRunState) this.receiver).addSaved(p0);
    }
}
