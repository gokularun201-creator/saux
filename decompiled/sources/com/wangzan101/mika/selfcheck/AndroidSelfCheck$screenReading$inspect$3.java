package com.wangzan101.mika.selfcheck;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidSelfCheck$screenReading$inspect$3 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    AndroidSelfCheck$screenReading$inspect$3(Object obj) {
        super(1, obj, AndroidSelfCheck.class, "systemPackage", "systemPackage(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((AndroidSelfCheck) this.receiver).systemPackage(p0));
    }
}
