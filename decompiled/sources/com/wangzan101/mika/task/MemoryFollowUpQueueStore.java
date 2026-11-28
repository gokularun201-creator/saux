package com.wangzan101.mika.task;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FollowUpQueue.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/task/MemoryFollowUpQueueStore;", "Lcom/wangzan101/mika/task/FollowUpQueueStore;", "initial", "", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "<init>", "(Ljava/util/List;)V", "items", "load", "save", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryFollowUpQueueStore implements FollowUpQueueStore {
    public static final int $stable = 8;
    private List<QueuedFollowUp> items;

    /* JADX WARN: Multi-variable type inference failed */
    public MemoryFollowUpQueueStore() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MemoryFollowUpQueueStore(List<QueuedFollowUp> initial) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.items = CollectionsKt.toList(initial);
    }

    public /* synthetic */ MemoryFollowUpQueueStore(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }

    @Override // com.wangzan101.mika.task.FollowUpQueueStore
    public synchronized List<QueuedFollowUp> load() {
        return this.items;
    }

    @Override // com.wangzan101.mika.task.FollowUpQueueStore
    public synchronized void save(List<QueuedFollowUp> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = CollectionsKt.toList(items);
    }
}
