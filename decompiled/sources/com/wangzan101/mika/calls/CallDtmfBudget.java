package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CallDtmfExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/calls/CallDtmfBudget;", "", "maxRequests", "", "maxDigits", "<init>", "(II)V", "requests", "digits", "reserve", "", "count", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallDtmfBudget {
    public static final int $stable = 8;
    private int digits;
    private final int maxDigits;
    private final int maxRequests;
    private int requests;

    /* JADX WARN: Illegal instructions before constructor call */
    public CallDtmfBudget() {
        int i = 0;
        this(i, i, 3, null);
    }

    public CallDtmfBudget(int i, int i2) {
        this.maxRequests = i;
        this.maxDigits = i2;
    }

    public /* synthetic */ CallDtmfBudget(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 24 : i, (i3 & 2) != 0 ? 96 : i2);
    }

    public final boolean reserve(int count) {
        int i;
        if (1 > count || count >= 33 || (i = this.requests) >= this.maxRequests) {
            return false;
        }
        int i2 = this.maxDigits;
        int i3 = this.digits;
        if (count > i2 - i3) {
            return false;
        }
        this.requests = i + 1;
        this.digits = i3 + count;
        return true;
    }
}
