package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.calls.CallMediaCounters;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: TokenBudgetLimits.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/TokenBudgetLimits;", "", "<init>", "()V", "MIN", "", "MAX", "PRESETS", "", "getPRESETS", "()Ljava/util/List;", "valid", "", "value", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenBudgetLimits {
    public static final long MAX = 100000000;
    public static final long MIN = 10000;
    public static final TokenBudgetLimits INSTANCE = new TokenBudgetLimits();
    private static final List<Long> PRESETS = CollectionsKt.listOf((Object[]) new Long[]{500000L, 1000000L, 5000000L, Long.valueOf(CallMediaCounters.TEN_MS_NANOS)});

    public final boolean valid(long value) {
        return 10000 <= value && value < 100000001;
    }

    private TokenBudgetLimits() {
    }

    public final List<Long> getPRESETS() {
        return PRESETS;
    }
}
