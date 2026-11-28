package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CallPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CallPolicy$previousAppOpMode$baseline$1 extends FunctionReferenceImpl implements Function1<String, String> {
    public static final CallPolicy$previousAppOpMode$baseline$1 INSTANCE = new CallPolicy$previousAppOpMode$baseline$1();

    CallPolicy$previousAppOpMode$baseline$1() {
        super(1, StringsKt.class, "trim", "trim(Ljava/lang/String;)Ljava/lang/String;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return StringsKt.trim((CharSequence) p0).toString();
    }
}
