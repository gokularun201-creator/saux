package com.wangzan101.mika.ui;

import com.wangzan101.mika.task.TaskCenterState;
import com.wangzan101.mika.task.TaskRun;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MainActivityKt$MikaRoot$12$2$1$3$1 extends FunctionReferenceImpl implements Function1<String, TaskRun> {
    MainActivityKt$MikaRoot$12$2$1$3$1(Object obj) {
        super(1, obj, TaskCenterState.class, "run", "run(Ljava/lang/String;)Lcom/wangzan101/mika/task/TaskRun;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final TaskRun invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((TaskCenterState) this.receiver).run(p0);
    }
}
