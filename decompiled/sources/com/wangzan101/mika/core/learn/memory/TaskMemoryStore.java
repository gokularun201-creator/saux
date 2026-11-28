package com.wangzan101.mika.core.learn.memory;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TaskMemoryStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001f\u001a\u00020\u0013J\u0010\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0002J\u000e\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0017J\u000e\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\bJ\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "", "persistence", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryPersistence;", "clock", "Lkotlin/Function0;", "", "ids", "", "limit", "", "<init>", "(Lcom/wangzan101/mika/core/learn/memory/TaskMemoryPersistence;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V", "getClock", "()Lkotlin/jvm/functions/Function0;", "getLimit", "()I", "lock", "loaded", "", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/core/learn/memory/TaskMemory;", "items", "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "available", "getAvailable", "()Z", "reloadIfNeeded", "tryLoad", "add", "task", "forget", "id", "clearAll", "", "commit", HelperHandoff.KEY_NEXT, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskMemoryStore {
    private final MutableStateFlow<List<TaskMemory>> _items;
    private final Function0<Long> clock;
    private final Function0<String> ids;
    private final StateFlow<List<TaskMemory>> items;
    private final int limit;
    private volatile boolean loaded;
    private final Object lock;
    private final TaskMemoryPersistence persistence;

    public TaskMemoryStore(TaskMemoryPersistence persistence, Function0<Long> clock, Function0<String> ids, int i) {
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.persistence = persistence;
        this.clock = clock;
        this.ids = ids;
        this.limit = i;
        this.lock = new Object();
        List<TaskMemory> listTryLoad = tryLoad();
        MutableStateFlow<List<TaskMemory>> MutableStateFlow = StateFlowKt.MutableStateFlow(listTryLoad == null ? CollectionsKt.emptyList() : listTryLoad);
        this._items = MutableStateFlow;
        this.items = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ TaskMemoryStore(TaskMemoryPersistence taskMemoryPersistence, Function0 function0, Function0 function1, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(taskMemoryPersistence, function0, function1, (i2 & 8) != 0 ? 200 : i);
    }

    public final Function0<Long> getClock() {
        return this.clock;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final StateFlow<List<TaskMemory>> getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: getAvailable, reason: from getter */
    public final boolean getLoaded() {
        return this.loaded;
    }

    public final boolean reloadIfNeeded() {
        synchronized (this.lock) {
            if (this.loaded) {
                return true;
            }
            List<TaskMemory> listTryLoad = tryLoad();
            if (listTryLoad == null) {
                return false;
            }
            this._items.setValue(listTryLoad);
            return true;
        }
    }

    private final List<TaskMemory> tryLoad() {
        try {
            List<TaskMemory> listLoad = this.persistence.load();
            this.loaded = true;
            return listLoad;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean add(TaskMemory task) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.lock) {
            if (!reloadIfNeeded()) {
                return false;
            }
            List<TaskMemory> value = this._items.getValue();
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((TaskMemory) it.next()).getId(), task.getId())) {
                        return false;
                    }
                }
            }
            commit(CollectionsKt.takeLast(CollectionsKt.sortedWith(CollectionsKt.plus((Collection<? extends TaskMemory>) this._items.getValue(), task), new Comparator() { // from class: com.wangzan101.mika.core.learn.memory.TaskMemoryStore$add$lambda$4$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((TaskMemory) t).getCreatedAt()), Long.valueOf(((TaskMemory) t2).getCreatedAt()));
                }
            }), this.limit));
            return true;
        }
    }

    public final boolean forget(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            if (!reloadIfNeeded()) {
                return false;
            }
            List<TaskMemory> value = this._items.getValue();
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((TaskMemory) it.next()).getId(), id)) {
                        List<TaskMemory> value2 = this._items.getValue();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : value2) {
                            if (!Intrinsics.areEqual(((TaskMemory) obj).getId(), id)) {
                                arrayList.add(obj);
                            }
                        }
                        commit(arrayList);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public final void clearAll() {
        synchronized (this.lock) {
            this.loaded = true;
            commit(CollectionsKt.emptyList());
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void commit(List<TaskMemory> next) {
        if (!this.loaded) {
            throw new IllegalStateException("task memory not loaded".toString());
        }
        this.persistence.save(next);
        this._items.setValue(next);
    }
}
