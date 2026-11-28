package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.net.ProxyFailure;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ModelPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/agent/FailoverPolicy;", "", "<init>", "()V", "canFailover", "", "e", "", "cooldownMs", "", "failures", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FailoverPolicy {
    public static final FailoverPolicy INSTANCE = new FailoverPolicy();

    private FailoverPolicy() {
    }

    public final boolean canFailover(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof ModelError.RateLimited) || (e instanceof ModelError.Network) || (e instanceof ModelError.StreamCut)) {
            return true;
        }
        if (e instanceof ModelError.Proxy) {
            if (((ModelError.Proxy) e).getFailure() == ProxyFailure.Unreachable) {
                return true;
            }
        } else if (e instanceof ModelError.Server) {
            ModelError.Server server = (ModelError.Server) e;
            if (server.getStatus() >= 500 || server.getStatus() == 429) {
                return true;
            }
        } else if ((e instanceof ModelError.Auth) || (e instanceof ModelError.QuotaExceeded) || (e instanceof ModelError.ModelNotFound) || (e instanceof ModelError.ModelNotAvailable) || (e instanceof ModelError.ToolsUnsupported) || (e instanceof ModelError.ChatGptLimitReached) || (e instanceof ModelError.ChatGptNotEligible) || (e instanceof ModelError.SignInExpired) || (e instanceof ModelError.AccountPlanNotAllowed) || (e instanceof ModelError.DailyBudgetExceeded)) {
            return true;
        }
        return false;
    }

    public final long cooldownMs(Throwable e, int failures) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ModelError.RateLimited) {
            Long retryAfterMs = ((ModelError.RateLimited) e).getRetryAfterMs();
            return RangesKt.coerceIn(retryAfterMs != null ? retryAfterMs.longValue() : 30000L, 5000L, 1800000L);
        }
        if ((e instanceof ModelError.Auth) || (e instanceof ModelError.QuotaExceeded) || (e instanceof ModelError.SignInExpired) || (e instanceof ModelError.ChatGptLimitReached) || (e instanceof ModelError.ChatGptNotEligible) || (e instanceof ModelError.AccountPlanNotAllowed) || (e instanceof ModelError.DailyBudgetExceeded)) {
            return 300000L;
        }
        return RangesKt.coerceAtMost(30000 << RangesKt.coerceIn(failures - 1, 0, 5), 600000L);
    }
}
