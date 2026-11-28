package com.wangzan101.mika.proactive;

import com.wangzan101.mika.settings.FeatureFlags;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ProactiveRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProactiveRuntime$learn$1 extends FunctionReferenceImpl implements Function0<Long> {
    ProactiveRuntime$learn$1(Object obj) {
        super(0, obj, FeatureFlags.class, "proactiveDailyTokenBudget", "proactiveDailyTokenBudget()J", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Long invoke() {
        return Long.valueOf(((FeatureFlags) this.receiver).proactiveDailyTokenBudget());
    }
}
