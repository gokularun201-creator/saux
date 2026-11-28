package com.wangzan101.mika.core.proactive;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DigestPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class DigestPool$dueMonth$known$2 extends FunctionReferenceImpl implements Function1<Long, Long> {
    DigestPool$dueMonth$known$2(Object obj) {
        super(1, obj, DigestPool.Companion.class, "weekOf", "weekOf(J)J", 0);
    }

    public final Long invoke(long j) {
        return Long.valueOf(((DigestPool.Companion) this.receiver).weekOf(j));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Long invoke(Long l) {
        return invoke(l.longValue());
    }
}
