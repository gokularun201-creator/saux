package com.wangzan101.mika.proactive;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ProactiveRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProactiveRuntime$grantLocked$r$3 extends FunctionReferenceImpl implements Function0<Unit> {
    ProactiveRuntime$grantLocked$r$3(Object obj) {
        super(0, obj, ProactiveRuntime.class, "enableComponent", "enableComponent()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((ProactiveRuntime) this.receiver).enableComponent();
    }
}
