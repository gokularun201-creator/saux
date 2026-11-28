package com.wangzan101.mika.selfcheck;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AndroidSelfCheck$browser$built$1$1$1 extends FunctionReferenceImpl implements Function0<Long> {
    public static final AndroidSelfCheck$browser$built$1$1$1 INSTANCE = new AndroidSelfCheck$browser$built$1$1$1();

    AndroidSelfCheck$browser$built$1$1$1() {
        super(0, SystemClock.class, "uptimeMillis", "uptimeMillis()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(SystemClock.uptimeMillis());
    }
}
