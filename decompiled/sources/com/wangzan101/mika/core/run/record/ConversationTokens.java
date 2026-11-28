package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationTokens.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/run/record/ConversationTokens;", "", "tokens", "", "turns", "", "missing", "<init>", "(JII)V", "getTokens", "()J", "getTurns", "()I", "getMissing", "partial", "", "getPartial", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConversationTokens {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int missing;
    private final long tokens;
    private final int turns;

    public static /* synthetic */ ConversationTokens copy$default(ConversationTokens conversationTokens, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = conversationTokens.tokens;
        }
        if ((i3 & 2) != 0) {
            i = conversationTokens.turns;
        }
        if ((i3 & 4) != 0) {
            i2 = conversationTokens.missing;
        }
        return conversationTokens.copy(j, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTokens() {
        return this.tokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTurns() {
        return this.turns;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMissing() {
        return this.missing;
    }

    public final ConversationTokens copy(long tokens, int turns, int missing) {
        return new ConversationTokens(tokens, turns, missing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationTokens)) {
            return false;
        }
        ConversationTokens conversationTokens = (ConversationTokens) other;
        return this.tokens == conversationTokens.tokens && this.turns == conversationTokens.turns && this.missing == conversationTokens.missing;
    }

    public int hashCode() {
        return (((Long.hashCode(this.tokens) * 31) + Integer.hashCode(this.turns)) * 31) + Integer.hashCode(this.missing);
    }

    public String toString() {
        return "ConversationTokens(tokens=" + this.tokens + ", turns=" + this.turns + ", missing=" + this.missing + ")";
    }

    public ConversationTokens(long j, int i, int i2) {
        this.tokens = j;
        this.turns = i;
        this.missing = i2;
    }

    public final int getMissing() {
        return this.missing;
    }

    public final long getTokens() {
        return this.tokens;
    }

    public final int getTurns() {
        return this.turns;
    }

    public final boolean getPartial() {
        return this.missing > 0;
    }

    /* JADX INFO: compiled from: ConversationTokens.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ*\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/run/record/ConversationTokens$Companion;", "", "<init>", "()V", "turn", "", "m", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "includeSideCalls", "", "(Lcom/wangzan101/mika/core/run/record/RunMetrics;Z)Ljava/lang/Long;", "of", "Lcom/wangzan101/mika/core/run/record/ConversationTokens;", "runIds", "", "", "metrics", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ Long turn$default(Companion companion, RunMetrics runMetrics, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.turn(runMetrics, z);
        }

        public final Long turn(RunMetrics m, boolean includeSideCalls) {
            if (m == null) {
                return null;
            }
            Long allInputTokens = m.getAllInputTokens();
            Long allOutputTokens = m.getAllOutputTokens();
            Long lValueOf = Long.valueOf((!includeSideCalls || allInputTokens == null || allOutputTokens == null) ? m.getTokens() : allInputTokens.longValue() + allOutputTokens.longValue());
            if (lValueOf.longValue() > 0) {
                return lValueOf;
            }
            return null;
        }

        public final ConversationTokens of(List<String> runIds, Map<String, RunMetrics> metrics) {
            Intrinsics.checkNotNullParameter(runIds, "runIds");
            Intrinsics.checkNotNullParameter(metrics, "metrics");
            List listDistinct = CollectionsKt.distinct(runIds);
            Iterator it = listDistinct.iterator();
            int i = 0;
            long tokens = 0;
            while (it.hasNext()) {
                RunMetrics runMetrics = metrics.get((String) it.next());
                if (runMetrics != null) {
                    tokens += runMetrics.getTokens();
                    if (runMetrics.getCallsWithoutUsage() > 0) {
                    }
                }
                i++;
            }
            if (tokens <= 0) {
                return null;
            }
            return new ConversationTokens(tokens, listDistinct.size(), i);
        }
    }
}
