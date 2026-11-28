package com.wangzan101.mika.task;

import com.wangzan101.mika.chat.SharedFile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskRun.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class TaskRun$sandbox$2$1 extends FunctionReferenceImpl implements Function1<SharedFile, Unit> {
    TaskRun$sandbox$2$1(Object obj) {
        super(1, obj, TaskRun.class, "addShared", "addShared(Lcom/wangzan101/mika/chat/SharedFile;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SharedFile sharedFile) {
        invoke2(sharedFile);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SharedFile p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((TaskRun) this.receiver).addShared(p0);
    }
}
