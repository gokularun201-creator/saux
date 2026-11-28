package com.wangzan101.mika.proactive;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ProactiveRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProactiveRuntime$grantLocked$r$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    ProactiveRuntime$grantLocked$r$2(Object obj) {
        super(0, obj, ProactiveRuntime.class, "authorized", "authorized()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((ProactiveRuntime) this.receiver).authorized());
    }
}
