package com.wangzan101.mika.calls.ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CallTaskScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CallTaskScreenKt$CallTaskScreen$questions$1$2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public static final CallTaskScreenKt$CallTaskScreen$questions$1$2 INSTANCE = new CallTaskScreenKt$CallTaskScreen$questions$1$2();

    CallTaskScreenKt$CallTaskScreen$questions$1$2() {
        super(1, StringsKt.class, "isNotEmpty", "isNotEmpty(Ljava/lang/CharSequence;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.length() > 0);
    }
}
