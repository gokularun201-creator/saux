package com.wangzan101.mika.core.model.usage;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RunUsageTally.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0003J\u0006\u0010\u001d\u001a\u00020\u0017J\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/RunUsageTally;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "tokenBudget", "", "deepSeekCost", "Lcom/wangzan101/mika/core/model/usage/DeepSeekRunCost;", "<init>", "(Ljava/lang/Long;Lcom/wangzan101/mika/core/model/usage/DeepSeekRunCost;)V", "getTokenBudget", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDeepSeekCost", "()Lcom/wangzan101/mika/core/model/usage/DeepSeekRunCost;", "logicalCalls", "Ljava/util/concurrent/atomic/AtomicInteger;", "calls", "unreported", "httpUnreported", "input", "Ljava/util/concurrent/atomic/AtomicLong;", "output", "cached", "add", "", "usage", "Lcom/wangzan101/mika/core/model/Usage;", "httpAttempts", "", "totalTokens", "checkBudget", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/core/run/record/RunEvent$ModelCalls;", "atMs", "cost", "Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunUsageTally extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AtomicLong cached;
    private final AtomicInteger calls;
    private final DeepSeekRunCost deepSeekCost;
    private final AtomicInteger httpUnreported;
    private final AtomicLong input;
    private final AtomicInteger logicalCalls;
    private final AtomicLong output;
    private final Long tokenBudget;
    private final AtomicInteger unreported;

    /* JADX WARN: Multi-variable type inference failed */
    public RunUsageTally() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.usage.RunUsageTally$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RunUsageTally.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/RunUsageTally$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/wangzan101/mika/core/model/usage/RunUsageTally;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<RunUsageTally> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public RunUsageTally(Long l, DeepSeekRunCost deepSeekRunCost) {
        super(INSTANCE);
        this.tokenBudget = l;
        this.deepSeekCost = deepSeekRunCost;
        if (l != null && l.longValue() <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.logicalCalls = new AtomicInteger();
        this.calls = new AtomicInteger();
        this.unreported = new AtomicInteger();
        this.httpUnreported = new AtomicInteger();
        this.input = new AtomicLong();
        this.output = new AtomicLong();
        this.cached = new AtomicLong();
    }

    public /* synthetic */ RunUsageTally(Long l, DeepSeekRunCost deepSeekRunCost, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : deepSeekRunCost);
    }

    public final DeepSeekRunCost getDeepSeekCost() {
        return this.deepSeekCost;
    }

    public final Long getTokenBudget() {
        return this.tokenBudget;
    }

    public final void add(Usage usage, int httpAttempts) {
        this.logicalCalls.incrementAndGet();
        if (usage == null) {
            this.unreported.incrementAndGet();
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(httpAttempts, 0);
        this.calls.addAndGet(iCoerceAtLeast);
        this.httpUnreported.addAndGet(RangesKt.coerceAtLeast(iCoerceAtLeast - (usage == null ? 0 : 1), 0));
        if (usage == null) {
            return;
        }
        this.input.addAndGet(usage.getInputTokens());
        this.output.addAndGet(usage.getOutputTokens());
        this.cached.addAndGet(usage.getCachedInputTokens());
    }

    public final long totalTokens() {
        return this.input.get() + this.output.get();
    }

    public final void checkBudget() {
        Long l = this.tokenBudget;
        if (l != null) {
            long jLongValue = l.longValue();
            long j = totalTokens();
            if (j >= jLongValue) {
                throw new ModelError.TaskBudgetExceeded(jLongValue, j);
            }
        }
    }

    public static /* synthetic */ RunEvent.ModelCalls event$default(RunUsageTally runUsageTally, long j, DeepSeekCost deepSeekCost, int i, Object obj) {
        if ((i & 2) != 0) {
            deepSeekCost = null;
        }
        return runUsageTally.event(j, deepSeekCost);
    }

    public final RunEvent.ModelCalls event(long atMs, DeepSeekCost cost) {
        return new RunEvent.ModelCalls(atMs, this.logicalCalls.get(), this.unreported.get(), this.input.get(), this.output.get(), this.cached.get(), Integer.valueOf(this.calls.get()), Integer.valueOf(this.httpUnreported.get()), cost);
    }
}
