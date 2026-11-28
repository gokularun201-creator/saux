package com.wangzan101.mika.proactive;

import android.icu.text.DateFormat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProactiveLearnScreenKt$ProactiveLearnScreen$ui$2$1 extends FunctionReferenceImpl implements Function1<Long, String> {
    final /* synthetic */ DateFormat $dayFormat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveLearnScreenKt$ProactiveLearnScreen$ui$2$1(DateFormat dateFormat) {
        super(1, Intrinsics.Kotlin.class, "dayText", "ProactiveLearnScreen$dayText(Landroid/icu/text/DateFormat;J)Ljava/lang/String;", 0);
        this.$dayFormat = dateFormat;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Long l) {
        return invoke(l.longValue());
    }

    public final String invoke(long j) {
        return ProactiveLearnScreenKt.ProactiveLearnScreen$dayText(this.$dayFormat, j);
    }
}
