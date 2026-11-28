package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelErrors;
import com.wangzan101.mika.core.net.ProxyFailure;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RetryPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/agent/RetryPolicy;", "", "maxRetries", "", "baseMs", "", "maxBackoffMs", "retryAfterCapMs", "taskWaitBudgetMs", "jitter", "Lkotlin/Function0;", "", "<init>", "(IJJJJLkotlin/jvm/functions/Function0;)V", "getMaxRetries", "()I", "getTaskWaitBudgetMs", "()J", "delayFor", "e", "", "retriesSoFar", "waitedInTaskMs", "(Ljava/lang/Throwable;IJI)Ljava/lang/Long;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RetryPolicy {
    private static final long MIN_RETRY_AFTER_MS = 1000;
    private final long baseMs;
    private final Function0<Double> jitter;
    private final long maxBackoffMs;
    private final int maxRetries;
    private final long retryAfterCapMs;
    private final long taskWaitBudgetMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RetryPolicy NONE = new RetryPolicy(0, 0, 0, 0, 0, null, 62, null);

    public RetryPolicy() {
        this(0, 0L, 0L, 0L, 0L, null, 63, null);
    }

    public RetryPolicy(int i, long j, long j2, long j3, long j4, Function0<Double> jitter) {
        Intrinsics.checkNotNullParameter(jitter, "jitter");
        this.maxRetries = i;
        this.baseMs = j;
        this.maxBackoffMs = j2;
        this.retryAfterCapMs = j3;
        this.taskWaitBudgetMs = j4;
        this.jitter = jitter;
        if (i < 0 || j <= 0 || j2 < j || j3 < 1000 || j4 < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final long getTaskWaitBudgetMs() {
        return this.taskWaitBudgetMs;
    }

    public /* synthetic */ RetryPolicy(int i, long j, long j2, long j3, long j4, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i, (i2 & 2) != 0 ? 1000L : j, (i2 & 4) != 0 ? 8000L : j2, (i2 & 8) != 0 ? 30000L : j3, (i2 & 16) != 0 ? 300000L : j4, (i2 & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.agent.RetryPolicy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Double.valueOf(RetryPolicy._init_$lambda$0());
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$0() {
        return Random.INSTANCE.nextDouble();
    }

    public static /* synthetic */ Long delayFor$default(RetryPolicy retryPolicy, Throwable th, int i, long j, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i3 & 8) != 0) {
            i2 = retryPolicy.maxRetries;
        }
        return retryPolicy.delayFor(th, i, j2, i2);
    }

    public final Long delayFor(Throwable e, int retriesSoFar, long waitedInTaskMs, int maxRetries) {
        long jCoerceIn;
        Long retryAfterMs;
        Intrinsics.checkNotNullParameter(e, "e");
        if (retriesSoFar >= maxRetries || !INSTANCE.m7515transient(e)) {
            return null;
        }
        ModelError.RateLimited rateLimited = e instanceof ModelError.RateLimited ? (ModelError.RateLimited) e : null;
        if (rateLimited == null || (retryAfterMs = rateLimited.getRetryAfterMs()) == null) {
            long jMin = Math.min(this.maxBackoffMs, this.baseMs << Math.min(retriesSoFar, 20)) / ((long) 2);
            jCoerceIn = jMin + ((long) (jMin * RangesKt.coerceIn(this.jitter.invoke().doubleValue(), 0.0d, 1.0d)));
        } else {
            jCoerceIn = RangesKt.coerceIn(retryAfterMs.longValue(), 1000L, this.retryAfterCapMs);
        }
        Long lValueOf = Long.valueOf(jCoerceIn);
        if (waitedInTaskMs + lValueOf.longValue() <= this.taskWaitBudgetMs) {
            return lValueOf;
        }
        return null;
    }

    /* JADX INFO: compiled from: RetryPolicy.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/agent/RetryPolicy$Companion;", "", "<init>", "()V", "MIN_RETRY_AFTER_MS", "", AppKnowledgeDrafter.NOTHING, "Lcom/wangzan101/mika/core/agent/RetryPolicy;", "getNONE", "()Lcom/wangzan101/mika/core/agent/RetryPolicy;", "transient", "", "e", "", "label", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RetryPolicy getNONE() {
            return RetryPolicy.NONE;
        }

        /* JADX INFO: renamed from: transient, reason: not valid java name */
        public final boolean m7515transient(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return ModelErrors.INSTANCE.m7748transient(e);
        }

        public final String label(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            if (e instanceof ModelError.RateLimited) {
                return "rate_limited";
            }
            if (e instanceof ModelError.Network) {
                return "network";
            }
            if (e instanceof ModelError.StreamCut) {
                return "stream_cut";
            }
            if (e instanceof ModelError.Server) {
                return "server_" + ((ModelError.Server) e).getStatus();
            }
            if (e instanceof ModelError.Proxy) {
                return ((ModelError.Proxy) e).getFailure() == ProxyFailure.Unreachable ? "proxy_unreachable" : "proxy_auth";
            }
            String simpleName = Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName();
            return simpleName == null ? "" : simpleName;
        }
    }
}
