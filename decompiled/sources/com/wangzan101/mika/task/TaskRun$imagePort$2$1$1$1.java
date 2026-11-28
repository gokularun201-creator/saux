package com.wangzan101.mika.task;

import com.wangzan101.mika.core.chat.GeneratedPhoto;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRun.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class TaskRun$imagePort$2$1$1$1 extends FunctionReferenceImpl implements Function1<GeneratedPhoto, Unit> {
    TaskRun$imagePort$2$1$1$1(Object obj) {
        super(1, obj, TaskRunState.class, "addPhoto", "addPhoto(Lcom/wangzan101/mika/core/chat/GeneratedPhoto;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GeneratedPhoto generatedPhoto) {
        invoke2(generatedPhoto);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(GeneratedPhoto p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((TaskRunState) this.receiver).addPhoto(p0);
    }
}
