package com.wangzan101.mika.task;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FollowUpQueue.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013JB\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u0016J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0013J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001c\u001a\u00020\u0013J\u000e\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0013J\u0016\u0010 \u001a\u00020\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/task/FollowUpQueue;", "", "store", "Lcom/wangzan101/mika/task/FollowUpQueueStore;", "<init>", "(Lcom/wangzan101/mika/task/FollowUpQueueStore;)V", "_changes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "changes", "Lkotlinx/coroutines/flow/StateFlow;", "getChanges", "()Lkotlinx/coroutines/flow/StateFlow;", "add", "", "item", "cancel", "id", "", "claimNext", "isFree", "Lkotlin/Function1;", "onlyConversation", "alreadyStarted", "remove", "dropConversation", "", TerminalActivity.EXTRA_CONVERSATION, "pendingFor", "containsId", "contains", "publish", "items", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FollowUpQueue {
    public static final int $stable = 8;
    private final MutableStateFlow<List<QueuedFollowUp>> _changes;
    private final StateFlow<List<QueuedFollowUp>> changes;
    private final FollowUpQueueStore store;

    /* JADX WARN: Multi-variable type inference failed */
    public FollowUpQueue() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean claimNext$lambda$4(QueuedFollowUp it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public FollowUpQueue(FollowUpQueueStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        MutableStateFlow<List<QueuedFollowUp>> MutableStateFlow = StateFlowKt.MutableStateFlow(store.load());
        this._changes = MutableStateFlow;
        this.changes = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ FollowUpQueue(MemoryFollowUpQueueStore memoryFollowUpQueueStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new MemoryFollowUpQueueStore(null, 1, null) : memoryFollowUpQueueStore);
    }

    public final StateFlow<List<QueuedFollowUp>> getChanges() {
        return this.changes;
    }

    public final synchronized boolean add(QueuedFollowUp item) {
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(item, "item");
        List<QueuedFollowUp> value = this._changes.getValue();
        List<QueuedFollowUp> list = value;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((QueuedFollowUp) it.next()).getId(), item.getId())) {
                        List<QueuedFollowUp> list2 = value;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (Iterator it2 = list2.iterator(); it2.hasNext(); it2 = it2) {
                            QueuedFollowUp queuedFollowUpCopy = (QueuedFollowUp) it2.next();
                            if (Intrinsics.areEqual(queuedFollowUpCopy.getId(), item.getId())) {
                                queuedFollowUpCopy = item.copy((479 & 1) != 0 ? item.id : null, (479 & 2) != 0 ? item.conversationId : null, (479 & 4) != 0 ? item.text : null, (479 & 8) != 0 ? item.createdAt : 0L, (479 & 16) != 0 ? item.source : null, (479 & 32) != 0 ? item.claimed : false, (479 & 64) != 0 ? item.provenance : null, (479 & 128) != 0 ? item.channelPeer : null, (479 & 256) != 0 ? item.channelMessageId : null);
                            }
                            arrayList.add(queuedFollowUpCopy);
                            arrayList = arrayList;
                        }
                        arrayListPlus = arrayList;
                        break;
                    }
                }
            }
        }
        arrayListPlus = CollectionsKt.plus((Collection<? extends QueuedFollowUp>) value, item.copy((479 & 1) != 0 ? item.id : null, (479 & 2) != 0 ? item.conversationId : null, (479 & 4) != 0 ? item.text : null, (479 & 8) != 0 ? item.createdAt : 0L, (479 & 16) != 0 ? item.source : null, (479 & 32) != 0 ? item.claimed : false, (479 & 64) != 0 ? item.provenance : null, (479 & 128) != 0 ? item.channelPeer : null, (479 & 256) != 0 ? item.channelMessageId : null));
        return publish(arrayListPlus);
    }

    public final synchronized QueuedFollowUp cancel(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this._changes.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            QueuedFollowUp queuedFollowUp = (QueuedFollowUp) next;
            if (Intrinsics.areEqual(queuedFollowUp.getId(), id) && !queuedFollowUp.getClaimed()) {
                break;
            }
        }
        QueuedFollowUp queuedFollowUp2 = (QueuedFollowUp) next;
        if (queuedFollowUp2 == null) {
            return null;
        }
        List<QueuedFollowUp> value = this._changes.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (!Intrinsics.areEqual(((QueuedFollowUp) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        return publish(arrayList) ? queuedFollowUp2 : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List claimNext$default(FollowUpQueue followUpQueue, Function1 function1, String str, Function1 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            function2 = new Function1() { // from class: com.wangzan101.mika.task.FollowUpQueue$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(FollowUpQueue.claimNext$lambda$4((QueuedFollowUp) obj2));
                }
            };
        }
        return followUpQueue.claimNext(function1, str, function2);
    }

    public final synchronized List<QueuedFollowUp> claimNext(Function1<? super String, Boolean> isFree, String onlyConversation, Function1<? super QueuedFollowUp, Boolean> alreadyStarted) {
        Intrinsics.checkNotNullParameter(isFree, "isFree");
        Intrinsics.checkNotNullParameter(alreadyStarted, "alreadyStarted");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (QueuedFollowUp queuedFollowUp : this._changes.getValue()) {
            if (!queuedFollowUp.getClaimed() && !alreadyStarted.invoke(queuedFollowUp).booleanValue() && (onlyConversation == null || Intrinsics.areEqual(queuedFollowUp.getConversationId(), onlyConversation))) {
                if (!linkedHashSet.add(queuedFollowUp.getConversationId())) {
                    continue;
                } else if (isFree.invoke(queuedFollowUp.getConversationId()).booleanValue()) {
                    arrayList.add(queuedFollowUp);
                    if (onlyConversation != null) {
                        break;
                    }
                } else {
                    linkedHashSet.remove(queuedFollowUp.getConversationId());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((QueuedFollowUp) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList3);
        MutableStateFlow<List<QueuedFollowUp>> mutableStateFlow = this._changes;
        List<QueuedFollowUp> value = mutableStateFlow.getValue();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        for (QueuedFollowUp queuedFollowUpCopy : value) {
            if (set.contains(queuedFollowUpCopy.getId())) {
                queuedFollowUpCopy = queuedFollowUpCopy.copy((479 & 1) != 0 ? queuedFollowUpCopy.id : null, (479 & 2) != 0 ? queuedFollowUpCopy.conversationId : null, (479 & 4) != 0 ? queuedFollowUpCopy.text : null, (479 & 8) != 0 ? queuedFollowUpCopy.createdAt : 0L, (479 & 16) != 0 ? queuedFollowUpCopy.source : null, (479 & 32) != 0 ? queuedFollowUpCopy.claimed : true, (479 & 64) != 0 ? queuedFollowUpCopy.provenance : null, (479 & 128) != 0 ? queuedFollowUpCopy.channelPeer : null, (479 & 256) != 0 ? queuedFollowUpCopy.channelMessageId : null);
            }
            arrayList4.add(queuedFollowUpCopy);
        }
        mutableStateFlow.setValue(arrayList4);
        return arrayList;
    }

    public final synchronized boolean remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<QueuedFollowUp> value = this._changes.getValue();
        List<QueuedFollowUp> list = value;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((QueuedFollowUp) it.next()).getId(), id)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : value) {
                        if (!Intrinsics.areEqual(((QueuedFollowUp) obj).getId(), id)) {
                            arrayList.add(obj);
                        }
                    }
                    return publish(arrayList);
                }
            }
        }
        return false;
    }

    public final synchronized void dropConversation(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        List<QueuedFollowUp> value = this._changes.getValue();
        List<QueuedFollowUp> list = value;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((QueuedFollowUp) it.next()).getConversationId(), conversationId)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : value) {
                        if (!Intrinsics.areEqual(((QueuedFollowUp) obj).getConversationId(), conversationId)) {
                            arrayList.add(obj);
                        }
                    }
                    publish(arrayList);
                    return;
                }
            }
        }
    }

    public final synchronized List<QueuedFollowUp> pendingFor(String conversationId) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        List<QueuedFollowUp> value = this._changes.getValue();
        arrayList = new ArrayList();
        for (Object obj : value) {
            QueuedFollowUp queuedFollowUp = (QueuedFollowUp) obj;
            if (Intrinsics.areEqual(queuedFollowUp.getConversationId(), conversationId) && !queuedFollowUp.getClaimed()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final synchronized boolean containsId(String id) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        List<QueuedFollowUp> value = this._changes.getValue();
        z = false;
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((QueuedFollowUp) it.next()).getId(), id)) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    public final synchronized boolean contains(String conversationId) {
        boolean z;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        List<QueuedFollowUp> value = this._changes.getValue();
        z = false;
        if (!(value instanceof Collection) || !value.isEmpty()) {
            for (QueuedFollowUp queuedFollowUp : value) {
                if (Intrinsics.areEqual(queuedFollowUp.getConversationId(), conversationId) && !queuedFollowUp.getClaimed()) {
                    z = true;
                    break;
                }
            }
        }
        return z;
    }

    private final boolean publish(List<QueuedFollowUp> items) {
        Object objM9749constructorimpl;
        List<QueuedFollowUp> list = CollectionsKt.toList(items);
        try {
            Result.Companion companion = Result.INSTANCE;
            FollowUpQueue followUpQueue = this;
            this.store.save(list);
            this._changes.setValue(list);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9756isSuccessimpl(objM9749constructorimpl);
    }
}
