package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/model/Usage;", "", "inputTokens", "", "outputTokens", "cachedInputTokens", "reasoningTokens", "cacheReported", "", "<init>", "(IIIIZ)V", "getInputTokens", "()I", "getOutputTokens", "getCachedInputTokens", "getReasoningTokens", "getCacheReported", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Usage {
    private final boolean cacheReported;
    private final int cachedInputTokens;
    private final int inputTokens;
    private final int outputTokens;
    private final int reasoningTokens;

    public static /* synthetic */ Usage copy$default(Usage usage, int i, int i2, int i3, int i4, boolean z, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = usage.inputTokens;
        }
        if ((i5 & 2) != 0) {
            i2 = usage.outputTokens;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = usage.cachedInputTokens;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = usage.reasoningTokens;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            z = usage.cacheReported;
        }
        return usage.copy(i, i6, i7, i8, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getInputTokens() {
        return this.inputTokens;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOutputTokens() {
        return this.outputTokens;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCachedInputTokens() {
        return this.cachedInputTokens;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getReasoningTokens() {
        return this.reasoningTokens;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCacheReported() {
        return this.cacheReported;
    }

    public final Usage copy(int inputTokens, int outputTokens, int cachedInputTokens, int reasoningTokens, boolean cacheReported) {
        return new Usage(inputTokens, outputTokens, cachedInputTokens, reasoningTokens, cacheReported);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Usage)) {
            return false;
        }
        Usage usage = (Usage) other;
        return this.inputTokens == usage.inputTokens && this.outputTokens == usage.outputTokens && this.cachedInputTokens == usage.cachedInputTokens && this.reasoningTokens == usage.reasoningTokens && this.cacheReported == usage.cacheReported;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.inputTokens) * 31) + Integer.hashCode(this.outputTokens)) * 31) + Integer.hashCode(this.cachedInputTokens)) * 31) + Integer.hashCode(this.reasoningTokens)) * 31) + Boolean.hashCode(this.cacheReported);
    }

    public String toString() {
        return "Usage(inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cachedInputTokens=" + this.cachedInputTokens + ", reasoningTokens=" + this.reasoningTokens + ", cacheReported=" + this.cacheReported + ")";
    }

    public Usage(int i, int i2, int i3, int i4, boolean z) {
        this.inputTokens = i;
        this.outputTokens = i2;
        this.cachedInputTokens = i3;
        this.reasoningTokens = i4;
        this.cacheReported = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Usage(int i, int i2, int i3, int i4, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        int i6 = (i5 & 4) != 0 ? 0 : i3;
        this(i, i2, i6, (i5 & 8) != 0 ? 0 : i4, (i5 & 16) != 0 ? i6 > 0 : z);
    }

    public final int getCachedInputTokens() {
        return this.cachedInputTokens;
    }

    public final int getInputTokens() {
        return this.inputTokens;
    }

    public final int getOutputTokens() {
        return this.outputTokens;
    }

    public final int getReasoningTokens() {
        return this.reasoningTokens;
    }

    public final boolean getCacheReported() {
        return this.cacheReported;
    }
}
