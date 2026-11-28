package com.wangzan101.mika.task;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunPhoneStageKt$connectPhone$screen$1 extends FunctionReferenceImpl implements Function2<String, Integer, Unit> {
    RunPhoneStageKt$connectPhone$screen$1(Object obj) {
        super(2, obj, AppMuter.class, "beforeOpen", "beforeOpen(Ljava/lang/String;Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
        invoke2(str, num);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Integer num) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AppMuter) this.receiver).beforeOpen(p0, num);
    }
}
