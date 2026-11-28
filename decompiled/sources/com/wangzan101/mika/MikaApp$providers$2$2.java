package com.wangzan101.mika;

import com.wangzan101.mika.core.model.usage.UsageLedger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MikaApp$providers$2$2 extends FunctionReferenceImpl implements Function0<Long> {
    MikaApp$providers$2$2(Object obj) {
        super(0, obj, UsageLedger.class, "proactiveTokensToday", "proactiveTokensToday()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(((UsageLedger) this.receiver).proactiveTokensToday());
    }
}
