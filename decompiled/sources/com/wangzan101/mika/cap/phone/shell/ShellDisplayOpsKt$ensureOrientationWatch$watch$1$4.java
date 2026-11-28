package com.wangzan101.mika.cap.phone.shell;

import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ShellDisplayOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ShellDisplayOpsKt$ensureOrientationWatch$watch$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    ShellDisplayOpsKt$ensureOrientationWatch$watch$1$4(Object obj) {
        super(0, obj, ShellDisplayOpsKt.class, "syncDisplayOrientations", "syncDisplayOrientations(Lcom/wangzan101/mika/cap/phone/shell/ShellService;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() throws IllegalAccessException, InvocationTargetException {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws IllegalAccessException, InvocationTargetException {
        ShellDisplayOpsKt.syncDisplayOrientations((ShellService) this.receiver);
    }
}
