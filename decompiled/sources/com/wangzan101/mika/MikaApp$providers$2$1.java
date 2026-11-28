package com.wangzan101.mika;

import com.wangzan101.mika.core.model.usage.UsageLedger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MikaApp$providers$2$1 extends FunctionReferenceImpl implements Function1<String, Long> {
    MikaApp$providers$2$1(Object obj) {
        super(1, obj, UsageLedger.class, "providerTokensToday", "providerTokensToday(Ljava/lang/String;)J", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Long invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Long.valueOf(((UsageLedger) this.receiver).providerTokensToday(p0));
    }
}
