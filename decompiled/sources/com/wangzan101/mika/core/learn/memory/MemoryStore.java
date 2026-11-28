package com.wangzan101.mika.core.learn.memory;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MemoryStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 N2\u00020\u0001:\u0001NBE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010!\u001a\u00020\fJ\u0010\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002J9\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\u0006\u0010.\u001a\u00020/¢\u0006\u0004\b0\u00101J=\u00102\u001a\b\u0012\u0004\u0012\u0002030(2\u0006\u00104\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00182\b\u0010.\u001a\u0004\u0018\u00010/¢\u0006\u0004\b5\u00106J\u001b\u00107\u001a\b\u0012\u0004\u0012\u0002080(2\u0006\u00104\u001a\u00020\b¢\u0006\u0004\b9\u0010:J\u000e\u0010;\u001a\u00020\f2\u0006\u0010<\u001a\u00020\bJ\u000e\u0010=\u001a\u00020\f2\u0006\u00104\u001a\u00020\bJ\u0016\u0010>\u001a\u00020?2\u0006\u00104\u001a\u00020\b2\u0006\u0010@\u001a\u00020\fJ\u0014\u0010A\u001a\u00020?2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0018J\u0006\u0010B\u001a\u00020?J(\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010,\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u0010E\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0002J\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u0018H\u0002J\u0016\u0010G\u001a\u00020?2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J+\u0010I\u001a\u0002HJ\"\b\b\u0000\u0010J*\u00020%2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002HJ0LH\u0002¢\u0006\u0002\u0010MR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R*\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020%0$j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020%`&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "", "persistence", "Lcom/wangzan101/mika/core/learn/memory/MemoryPersistence;", "clock", "Lkotlin/Function0;", "", "ids", "", "limit", "", "inferenceAllowed", "", "<init>", "(Lcom/wangzan101/mika/core/learn/memory/MemoryPersistence;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function0;)V", "getClock", "()Lkotlin/jvm/functions/Function0;", "getLimit", "()I", "getInferenceAllowed", "lock", "loaded", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "items", "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "available", "getAvailable", "()Z", "reloadIfNeeded", "tryLoad", "undos", "Ljava/util/LinkedHashMap;", "Lcom/wangzan101/mika/core/learn/memory/Change;", "Lkotlin/collections/LinkedHashMap;", "add", "Lkotlin/Result;", "Lcom/wangzan101/mika/core/learn/memory/Change$Added;", "kind", "Lcom/wangzan101/mika/core/learn/memory/MemoryKind;", "content", "keywords", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/learn/memory/MemorySource;", "add-BWLJW6A", "(Lcom/wangzan101/mika/core/learn/memory/MemoryKind;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/learn/memory/MemorySource;)Ljava/lang/Object;", "update", "Lcom/wangzan101/mika/core/learn/memory/Change$Updated;", "id", "update-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/learn/memory/MemorySource;)Ljava/lang/Object;", "forget", "Lcom/wangzan101/mika/core/learn/memory/Change$Forgot;", "forget-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "undo", HelperHandoff.KEY_TOKEN, "approve", "setPinned", "", "pinned", "markUsed", "clearAll", "check", "Lcom/wangzan101/mika/core/learn/memory/MemoryRejected;", "clean", "cleanKeywords", "commit", HelperHandoff.KEY_NEXT, "remember", "C", "make", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Lcom/wangzan101/mika/core/learn/memory/Change;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryStore {
    public static final int MAX_CONTENT = 200;
    public static final int MAX_KEYWORDS = 8;
    public static final int UNDO_KEEP = 50;
    private final MutableStateFlow<List<MemoryItem>> _items;
    private final Function0<Long> clock;
    private final Function0<String> ids;
    private final Function0<Boolean> inferenceAllowed;
    private final StateFlow<List<MemoryItem>> items;
    private final int limit;
    private volatile boolean loaded;
    private final Object lock;
    private final MemoryPersistence persistence;
    private final LinkedHashMap<String, Change> undos;
    private static final Regex WHITESPACE = new Regex("\\s+");

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    public MemoryStore(MemoryPersistence persistence, Function0<Long> clock, Function0<String> ids, int i, Function0<Boolean> inferenceAllowed) {
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(inferenceAllowed, "inferenceAllowed");
        this.persistence = persistence;
        this.clock = clock;
        this.ids = ids;
        this.limit = i;
        this.inferenceAllowed = inferenceAllowed;
        this.lock = new Object();
        List<MemoryItem> listTryLoad = tryLoad();
        MutableStateFlow<List<MemoryItem>> MutableStateFlow = StateFlowKt.MutableStateFlow(listTryLoad == null ? CollectionsKt.emptyList() : listTryLoad);
        this._items = MutableStateFlow;
        this.items = FlowKt.asStateFlow(MutableStateFlow);
        this.undos = new LinkedHashMap<>();
    }

    public final Function0<Long> getClock() {
        return this.clock;
    }

    public final int getLimit() {
        return this.limit;
    }

    public /* synthetic */ MemoryStore(MemoryPersistence memoryPersistence, Function0 function0, Function0 function1, int i, Function0 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(memoryPersistence, function0, function1, (i2 & 8) != 0 ? 500 : i, (i2 & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.learn.memory.MemoryStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MemoryStore._init_$lambda$0());
            }
        } : function2);
    }

    public final Function0<Boolean> getInferenceAllowed() {
        return this.inferenceAllowed;
    }

    public final StateFlow<List<MemoryItem>> getItems() {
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
            List<MemoryItem> listTryLoad = tryLoad();
            if (listTryLoad == null) {
                return false;
            }
            this._items.setValue(listTryLoad);
            return true;
        }
    }

    private final List<MemoryItem> tryLoad() {
        try {
            List<MemoryItem> listLoad = this.persistence.load();
            this.loaded = true;
            return listLoad;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: add-BWLJW6A, reason: not valid java name */
    public final Object m7691addBWLJW6A(MemoryKind kind, String content, List<String> keywords, MemorySource source) throws Throwable {
        Object obj;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(source, "source");
        Object obj2 = this.lock;
        synchronized (obj2) {
            try {
                if (!reloadIfNeeded()) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("unavailable")));
                }
                String strClean = clean(content);
                List<String> listCleanKeywords = cleanKeywords(keywords);
                MemoryRejected memoryRejectedCheck = check(strClean, listCleanKeywords, source);
                if (memoryRejectedCheck != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9749constructorimpl(ResultKt.createFailure(memoryRejectedCheck));
                }
                if (this._items.getValue().size() >= this.limit) {
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("memory_full")));
                }
                long jLongValue = this.clock.invoke().longValue();
                String strInvoke = this.ids.invoke();
                List<MemoryItem> value = this._items.getValue();
                if (!(value instanceof Collection) || !value.isEmpty()) {
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((MemoryItem) it.next()).getId(), strInvoke)) {
                            Result.Companion companion4 = Result.INSTANCE;
                            return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("duplicate_id")));
                        }
                    }
                }
                obj = obj2;
                try {
                    final MemoryItem memoryItem = new MemoryItem(strInvoke, kind, strClean, (List) listCleanKeywords, source, kind == MemoryKind.procedure ? MemoryStatus.pending : MemoryStatus.active, false, jLongValue, jLongValue, (Long) null, 0, (String) null, 3648, (DefaultConstructorMarker) null);
                    commit(CollectionsKt.plus((Collection<? extends MemoryItem>) this._items.getValue(), memoryItem));
                    Result.Companion companion5 = Result.INSTANCE;
                    Object objM9749constructorimpl = Result.m9749constructorimpl(remember(new Function1() { // from class: com.wangzan101.mika.core.learn.memory.MemoryStore$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return MemoryStore.add_BWLJW6A$lambda$6$lambda$5(memoryItem, (String) obj3);
                        }
                    }));
                    return objM9749constructorimpl;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Change.Added add_BWLJW6A$lambda$6$lambda$5(MemoryItem memoryItem, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Change.Added(memoryItem, it);
    }

    /* JADX INFO: renamed from: update-BWLJW6A, reason: not valid java name */
    public final Object m7693updateBWLJW6A(String id, String content, List<String> keywords, MemorySource source) {
        List<String> keywords2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(content, "content");
        synchronized (this.lock) {
            if (!reloadIfNeeded()) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("unavailable")));
            }
            List<MemoryItem> value = this._items.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (Intrinsics.areEqual(((MemoryItem) obj).getId(), id)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            boolean z = true;
            if (arrayList2.size() > 1) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("duplicate_id")));
            }
            final MemoryItem memoryItem = (MemoryItem) CollectionsKt.singleOrNull((List) arrayList2);
            if (memoryItem == null) {
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("not_found")));
            }
            String strClean = clean(content);
            if (keywords == null || (keywords2 = cleanKeywords(keywords)) == null) {
                keywords2 = memoryItem.getKeywords();
            }
            List<String> list = keywords2;
            MemorySource source2 = source == null ? memoryItem.getSource() : source;
            MemoryRejected memoryRejectedCheck = check(strClean, list, source2);
            if (memoryRejectedCheck != null) {
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(memoryRejectedCheck));
            }
            if (memoryItem.getKind() != MemoryKind.procedure || source == null || Intrinsics.areEqual(source.getType(), "manual")) {
                z = false;
            }
            final MemoryItem memoryItemCopy = memoryItem.copy((4063 & 1) != 0 ? memoryItem.id : null, (4063 & 2) != 0 ? memoryItem.kind : null, (4063 & 4) != 0 ? memoryItem.content : strClean, (4063 & 8) != 0 ? memoryItem.keywords : list, (4063 & 16) != 0 ? memoryItem.source : source2, (4063 & 32) != 0 ? memoryItem.status : z ? MemoryStatus.pending : memoryItem.getStatus(), (4063 & 64) != 0 ? memoryItem.pinned : false, (4063 & 128) != 0 ? memoryItem.createdAt : 0L, (4063 & 256) != 0 ? memoryItem.updatedAt : this.clock.invoke().longValue(), (4063 & 512) != 0 ? memoryItem.lastUsedAt : null, (4063 & 1024) != 0 ? memoryItem.useCount : 0, (4063 & 2048) != 0 ? memoryItem.replaces : !Intrinsics.areEqual(strClean, memoryItem.getContent()) ? memoryItem.getContent() : memoryItem.getReplaces());
            List<MemoryItem> value2 = this._items.getValue();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
            for (MemoryItem memoryItem2 : value2) {
                if (Intrinsics.areEqual(memoryItem2.getId(), id)) {
                    memoryItem2 = memoryItemCopy;
                }
                arrayList3.add(memoryItem2);
            }
            commit(arrayList3);
            Result.Companion companion5 = Result.INSTANCE;
            return Result.m9749constructorimpl(remember(new Function1() { // from class: com.wangzan101.mika.core.learn.memory.MemoryStore$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MemoryStore.update_BWLJW6A$lambda$11$lambda$10(memoryItemCopy, memoryItem, (String) obj2);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Change.Updated update_BWLJW6A$lambda$11$lambda$10(MemoryItem memoryItem, MemoryItem memoryItem2, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Change.Updated(memoryItem, memoryItem2, it);
    }

    /* JADX INFO: renamed from: forget-IoAF18A, reason: not valid java name */
    public final Object m7692forgetIoAF18A(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            if (!reloadIfNeeded()) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("unavailable")));
            }
            List<MemoryItem> value = this._items.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value) {
                if (Intrinsics.areEqual(((MemoryItem) obj).getId(), id)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() > 1) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("duplicate_id")));
            }
            final MemoryItem memoryItem = (MemoryItem) CollectionsKt.singleOrNull((List) arrayList2);
            if (memoryItem == null) {
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(new MemoryRejected("not_found")));
            }
            List<MemoryItem> value2 = this._items.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : value2) {
                if (!Intrinsics.areEqual(((MemoryItem) obj2).getId(), id)) {
                    arrayList3.add(obj2);
                }
            }
            commit(arrayList3);
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m9749constructorimpl(remember(new Function1() { // from class: com.wangzan101.mika.core.learn.memory.MemoryStore$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return MemoryStore.forget_IoAF18A$lambda$15$lambda$14(memoryItem, (String) obj3);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Change.Forgot forget_IoAF18A$lambda$15$lambda$14(MemoryItem memoryItem, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Change.Forgot(memoryItem, it);
    }

    public final boolean undo(String token) {
        ArrayList arrayListPlus;
        Object next;
        Intrinsics.checkNotNullParameter(token, "token");
        synchronized (this.lock) {
            Change change = this.undos.get(token);
            if (change == null) {
                return false;
            }
            List<MemoryItem> value = this._items.getValue();
            if (!(change instanceof Change.Added)) {
                if (change instanceof Change.Updated) {
                    Iterator<T> it = value.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((MemoryItem) next).getId(), ((Change.Updated) change).getItem().getId()));
                    MemoryItem memoryItem = (MemoryItem) next;
                    if (memoryItem != null && Intrinsics.areEqual(memoryItem.getContent(), ((Change.Updated) change).getItem().getContent()) && Intrinsics.areEqual(memoryItem.getKeywords(), ((Change.Updated) change).getItem().getKeywords()) && Intrinsics.areEqual(memoryItem.getSource(), ((Change.Updated) change).getItem().getSource())) {
                        MemoryItem before = ((Change.Updated) change).getBefore();
                        int useCount = memoryItem.getUseCount();
                        MemoryItem memoryItemCopy = before.copy((4063 & 1) != 0 ? before.id : null, (4063 & 2) != 0 ? before.kind : null, (4063 & 4) != 0 ? before.content : null, (4063 & 8) != 0 ? before.keywords : null, (4063 & 16) != 0 ? before.source : null, (4063 & 32) != 0 ? before.status : null, (4063 & 64) != 0 ? before.pinned : memoryItem.getPinned(), (4063 & 128) != 0 ? before.createdAt : 0L, (4063 & 256) != 0 ? before.updatedAt : 0L, (4063 & 512) != 0 ? before.lastUsedAt : memoryItem.getLastUsedAt(), (4063 & 1024) != 0 ? before.useCount : useCount, (4063 & 2048) != 0 ? before.replaces : null);
                        List<MemoryItem> list = value;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (MemoryItem memoryItem2 : list) {
                            if (Intrinsics.areEqual(memoryItem2.getId(), memoryItemCopy.getId())) {
                                memoryItem2 = memoryItemCopy;
                            }
                            arrayList.add(memoryItem2);
                        }
                        arrayListPlus = arrayList;
                    }
                    return false;
                }
                if (!(change instanceof Change.Forgot)) {
                    throw new NoWhenBranchMatchedException();
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : value) {
                    if (!Intrinsics.areEqual(((MemoryItem) obj).getId(), ((Change.Forgot) change).getBefore().getId())) {
                        arrayList2.add(obj);
                    }
                }
                arrayListPlus = CollectionsKt.plus((Collection<? extends MemoryItem>) arrayList2, ((Change.Forgot) change).getBefore());
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : value) {
                    if (!Intrinsics.areEqual(((MemoryItem) obj2).getId(), ((Change.Added) change).getItem().getId())) {
                        arrayList3.add(obj2);
                    }
                }
                arrayListPlus = arrayList3;
            }
            commit(arrayListPlus);
            this.undos.remove(token);
            return true;
        }
    }

    public final boolean approve(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            if (!this.loaded) {
                return false;
            }
            List<MemoryItem> value = this._items.getValue();
            List<MemoryItem> list = value;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (MemoryItem memoryItem : list) {
                    if (Intrinsics.areEqual(memoryItem.getId(), id) && memoryItem.getStatus() == MemoryStatus.pending) {
                        List<MemoryItem> list2 = value;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (MemoryItem memoryItemCopy : list2) {
                            if (Intrinsics.areEqual(memoryItemCopy.getId(), id)) {
                                memoryItemCopy = memoryItemCopy.copy((4063 & 1) != 0 ? memoryItemCopy.id : null, (4063 & 2) != 0 ? memoryItemCopy.kind : null, (4063 & 4) != 0 ? memoryItemCopy.content : null, (4063 & 8) != 0 ? memoryItemCopy.keywords : null, (4063 & 16) != 0 ? memoryItemCopy.source : null, (4063 & 32) != 0 ? memoryItemCopy.status : MemoryStatus.active, (4063 & 64) != 0 ? memoryItemCopy.pinned : false, (4063 & 128) != 0 ? memoryItemCopy.createdAt : 0L, (4063 & 256) != 0 ? memoryItemCopy.updatedAt : 0L, (4063 & 512) != 0 ? memoryItemCopy.lastUsedAt : null, (4063 & 1024) != 0 ? memoryItemCopy.useCount : 0, (4063 & 2048) != 0 ? memoryItemCopy.replaces : null);
                            }
                            arrayList.add(memoryItemCopy);
                        }
                        commit(arrayList);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public final void setPinned(String id, boolean pinned) {
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            if (this.loaded) {
                List<MemoryItem> value = this._items.getValue();
                List<MemoryItem> list = value;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((MemoryItem) it.next()).getId(), id)) {
                            List<MemoryItem> list2 = value;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            for (MemoryItem memoryItemCopy : list2) {
                                if (Intrinsics.areEqual(memoryItemCopy.getId(), id)) {
                                    memoryItemCopy = memoryItemCopy.copy((4063 & 1) != 0 ? memoryItemCopy.id : null, (4063 & 2) != 0 ? memoryItemCopy.kind : null, (4063 & 4) != 0 ? memoryItemCopy.content : null, (4063 & 8) != 0 ? memoryItemCopy.keywords : null, (4063 & 16) != 0 ? memoryItemCopy.source : null, (4063 & 32) != 0 ? memoryItemCopy.status : null, (4063 & 64) != 0 ? memoryItemCopy.pinned : pinned, (4063 & 128) != 0 ? memoryItemCopy.createdAt : 0L, (4063 & 256) != 0 ? memoryItemCopy.updatedAt : 0L, (4063 & 512) != 0 ? memoryItemCopy.lastUsedAt : null, (4063 & 1024) != 0 ? memoryItemCopy.useCount : 0, (4063 & 2048) != 0 ? memoryItemCopy.replaces : null);
                                }
                                arrayList.add(memoryItemCopy);
                            }
                            commit(arrayList);
                            Unit unit = Unit.INSTANCE;
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void markUsed(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        synchronized (this.lock) {
            if (!ids.isEmpty() && this.loaded) {
                Set set = CollectionsKt.toSet(ids);
                long jLongValue = this.clock.invoke().longValue();
                List<MemoryItem> value = this._items.getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
                for (MemoryItem memoryItemCopy : value) {
                    if (set.contains(memoryItemCopy.getId())) {
                        memoryItemCopy = memoryItemCopy.copy((4063 & 1) != 0 ? memoryItemCopy.id : null, (4063 & 2) != 0 ? memoryItemCopy.kind : null, (4063 & 4) != 0 ? memoryItemCopy.content : null, (4063 & 8) != 0 ? memoryItemCopy.keywords : null, (4063 & 16) != 0 ? memoryItemCopy.source : null, (4063 & 32) != 0 ? memoryItemCopy.status : null, (4063 & 64) != 0 ? memoryItemCopy.pinned : false, (4063 & 128) != 0 ? memoryItemCopy.createdAt : 0L, (4063 & 256) != 0 ? memoryItemCopy.updatedAt : 0L, (4063 & 512) != 0 ? memoryItemCopy.lastUsedAt : Long.valueOf(jLongValue), (4063 & 1024) != 0 ? memoryItemCopy.useCount : memoryItemCopy.getUseCount() + 1, (4063 & 2048) != 0 ? memoryItemCopy.replaces : null);
                    }
                    arrayList.add(memoryItemCopy);
                }
                commit(arrayList);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void clearAll() {
        synchronized (this.lock) {
            this.undos.clear();
            this.loaded = true;
            commit(CollectionsKt.emptyList());
            Unit unit = Unit.INSTANCE;
        }
    }

    private final MemoryRejected check(String content, List<String> keywords, MemorySource source) {
        if (content.length() == 0 || content.length() > 200) {
            return new MemoryRejected("too_long");
        }
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(content), (Iterable) keywords), (Iterable) CollectionsKt.listOfNotNull(source.getQuote()));
        if ((listPlus instanceof Collection) && listPlus.isEmpty()) {
            return null;
        }
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            if (SensitiveFilter.INSTANCE.hit((String) it.next()) != null) {
                return new MemoryRejected("sensitive");
            }
        }
        return null;
    }

    private final String clean(String content) {
        return WHITESPACE.replace(StringsKt.trim((CharSequence) content).toString(), StringUtils.SPACE);
    }

    private final List<String> cleanKeywords(List<String> keywords) {
        List<String> list = keywords;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(clean((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.take(CollectionsKt.distinct(arrayList2), 8);
    }

    private final void commit(List<MemoryItem> next) {
        if (!this.loaded) {
            throw new IllegalStateException("memory not loaded".toString());
        }
        this.persistence.save(next);
        this._items.setValue(next);
    }

    private final <C extends Change> C remember(Function1<? super String, ? extends C> make) {
        C cInvoke = make.invoke(this.ids.invoke());
        this.undos.put(cInvoke.getUndoToken(), cInvoke);
        while (this.undos.size() > 50) {
            LinkedHashMap<String, Change> linkedHashMap = this.undos;
            Set<String> setKeySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap.remove(CollectionsKt.first(setKeySet));
        }
        return cInvoke;
    }
}
