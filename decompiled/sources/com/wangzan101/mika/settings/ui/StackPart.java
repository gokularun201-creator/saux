package com.wangzan101.mika.settings.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/settings/ui/StackPart;", "", "slot", "", "tokens", "", "<init>", "(Ljava/lang/Integer;J)V", "getSlot", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTokens", "()J", "component1", "component2", "copy", "(Ljava/lang/Integer;J)Lcom/wangzan101/mika/settings/ui/StackPart;", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class StackPart {
    private final Integer slot;
    private final long tokens;

    public static /* synthetic */ StackPart copy$default(StackPart stackPart, Integer num, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            num = stackPart.slot;
        }
        if ((i & 2) != 0) {
            j = stackPart.tokens;
        }
        return stackPart.copy(num, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSlot() {
        return this.slot;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTokens() {
        return this.tokens;
    }

    public final StackPart copy(Integer slot, long tokens) {
        return new StackPart(slot, tokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StackPart)) {
            return false;
        }
        StackPart stackPart = (StackPart) other;
        return Intrinsics.areEqual(this.slot, stackPart.slot) && this.tokens == stackPart.tokens;
    }

    public int hashCode() {
        Integer num = this.slot;
        return ((num == null ? 0 : num.hashCode()) * 31) + Long.hashCode(this.tokens);
    }

    public String toString() {
        return "StackPart(slot=" + this.slot + ", tokens=" + this.tokens + ")";
    }

    public StackPart(Integer num, long j) {
        this.slot = num;
        this.tokens = j;
    }

    public final Integer getSlot() {
        return this.slot;
    }

    public final long getTokens() {
        return this.tokens;
    }
}
