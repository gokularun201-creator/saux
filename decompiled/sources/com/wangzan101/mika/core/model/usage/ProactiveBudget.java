package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ProactiveBudget.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J \u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J \u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0015\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ProactiveBudget;", "", "<init>", "()V", "DEFAULT_DAILY_LIMIT", "", "CALL_LIMIT_FLOOR", "TOKENS_PER_CALL_ALLOWANCE", "TRIAGE_SHARE_PERCENT", "callLimit", "tokenLimit", "triageShare", "limit", "exhausted", "Lcom/wangzan101/mika/core/model/usage/ProactiveBudget$Limit;", "tokensToday", "callsToday", "triageExhausted", "limitOf", "stored", "(Ljava/lang/Long;)J", "allowed", "", "usedToday", "check", "", "Limit", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProactiveBudget {
    public static final long CALL_LIMIT_FLOOR = 200;
    public static final long DEFAULT_DAILY_LIMIT = 200000;
    public static final ProactiveBudget INSTANCE = new ProactiveBudget();
    public static final long TOKENS_PER_CALL_ALLOWANCE = 250;
    public static final long TRIAGE_SHARE_PERCENT = 80;

    /* JADX INFO: compiled from: ProactiveBudget.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/ProactiveBudget$Limit;", "", "<init>", "(Ljava/lang/String;I)V", "Tokens", "Calls", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Limit {
        Tokens,
        Calls;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Limit> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean allowed(long usedToday, long limit) {
        return usedToday < limit;
    }

    private ProactiveBudget() {
    }

    public final long callLimit(long tokenLimit) {
        return Math.max(200L, tokenLimit / 250);
    }

    public final long triageShare(long limit) {
        return (limit * 80) / ((long) 100);
    }

    public final Limit exhausted(long tokensToday, long callsToday, long tokenLimit) {
        if (!allowed(tokensToday, tokenLimit)) {
            return Limit.Tokens;
        }
        if (allowed(callsToday, callLimit(tokenLimit))) {
            return null;
        }
        return Limit.Calls;
    }

    public final Limit triageExhausted(long tokensToday, long callsToday, long tokenLimit) {
        if (!allowed(tokensToday, triageShare(tokenLimit))) {
            return Limit.Tokens;
        }
        if (allowed(callsToday, triageShare(callLimit(tokenLimit)))) {
            return null;
        }
        return Limit.Calls;
    }

    public final long limitOf(Long stored) {
        if (stored != null) {
            if (!TokenBudgetLimits.INSTANCE.valid(stored.longValue())) {
                stored = null;
            }
            if (stored != null) {
                return stored.longValue();
            }
        }
        return DEFAULT_DAILY_LIMIT;
    }

    public static /* synthetic */ void check$default(ProactiveBudget proactiveBudget, long j, long j2, long j3, int i, Object obj) throws ModelError.ProactiveBudgetExceeded {
        if ((i & 4) != 0) {
            j3 = 0;
        }
        proactiveBudget.check(j, j2, j3);
    }

    public final void check(long usedToday, long limit, long callsToday) throws ModelError.ProactiveBudgetExceeded {
        if (!allowed(usedToday, limit)) {
            throw new ModelError.ProactiveBudgetExceeded(limit, usedToday, false, 4, null);
        }
        long jCallLimit = callLimit(limit);
        if (!allowed(callsToday, jCallLimit)) {
            throw new ModelError.ProactiveBudgetExceeded(jCallLimit, callsToday, true);
        }
    }
}
