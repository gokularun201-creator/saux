package com.wangzan101.mika.takeover;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: Takeover.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0001J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0001J\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0001R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/takeover/TakeoverQueue;", "", "<init>", "()V", "waiting", "", "Lcom/wangzan101/mika/takeover/Takeover;", "_changes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "changes", "Lkotlinx/coroutines/flow/StateFlow;", "getChanges", "()Lkotlinx/coroutines/flow/StateFlow;", "join", "", "owner", "leave", "isFirst", "", "ahead", "behind", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TakeoverQueue {
    public static final int $stable = 8;
    private final MutableStateFlow<Integer> _changes;
    private final StateFlow<Integer> changes;
    private final List<Takeover> waiting = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean leave$lambda$3$lambda$1(Takeover takeover, Takeover it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it == takeover;
    }

    public TakeoverQueue() {
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._changes = MutableStateFlow;
        this.changes = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<Integer> getChanges() {
        return this.changes;
    }

    public final synchronized void join(Takeover owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        List<Takeover> list = this.waiting;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Takeover) it.next()) == owner) {
                }
            }
        }
        this.waiting.add(owner);
        MutableStateFlow<Integer> mutableStateFlow = this._changes;
        mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
    }

    public final void leave(final Takeover owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        synchronized (this) {
            boolean z = CollectionsKt.firstOrNull((List) this.waiting) == owner;
            if (CollectionsKt.removeAll((List) this.waiting, new Function1() { // from class: com.wangzan101.mika.takeover.TakeoverQueue$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(TakeoverQueue.leave$lambda$3$lambda$1(owner, (Takeover) obj));
                }
            })) {
                MutableStateFlow<Integer> mutableStateFlow = this._changes;
                mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
                Takeover takeover = (Takeover) CollectionsKt.firstOrNull((List) this.waiting);
                if (takeover == null || !z) {
                    takeover = null;
                }
                if (takeover != null) {
                    takeover.reachedFront$app_release();
                }
            }
        }
    }

    public final synchronized boolean isFirst(Object owner) {
        int i;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<Takeover> it = this.waiting.iterator();
        i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next() == owner) {
                break;
            }
            i++;
        }
        return i <= 0;
    }

    public final synchronized int ahead(Object owner) {
        int i;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<Takeover> it = this.waiting.iterator();
        i = 0;
        while (it.hasNext()) {
            if (it.next() != owner) {
                i++;
            }
        }
        i = -1;
        return i;
    }

    public final synchronized int behind(Object owner) {
        int size;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<Takeover> it = this.waiting.iterator();
        size = 0;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next() == owner) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            size = (this.waiting.size() - 1) - i;
        }
        return size;
    }
}
