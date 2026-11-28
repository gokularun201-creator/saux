package com.wangzan101.mika.voicecall;

import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VoiceCallFeed.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013J\u0016\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bJ\u0014\u0010\u001e\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\bJ\u001e\u0010 \u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\"\u001a\u00020\u0013H\u0002J$\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J \u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u001bH\u0002J\u0016\u0010(\u001a\u00020\u00182\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallFeed;", "", "maxItems", "", "<init>", "(I)V", "_items", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem;", "items", "Lkotlinx/coroutines/flow/StateFlow;", "getItems", "()Lkotlinx/coroutines/flow/StateFlow;", "lock", "nextId", "", "ignored", "", "", "steps", "view", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "onUser", "", "text", "isFinal", "", "onAssistantDraft", "onAssistant", "onTasks", "views", "hasCard", "current", "taskId", "withTask", "said", "speaker", "Lcom/wangzan101/mika/voicecall/VoiceCallFeedItem$Speaker;", "partial", "publish", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallFeed {
    public static final int MAX_ITEMS = 80;
    private final MutableStateFlow<List<VoiceCallFeedItem>> _items;
    private Set<String> ignored;
    private final StateFlow<List<VoiceCallFeedItem>> items;
    private final Object lock;
    private final int maxItems;
    private long nextId;
    public static final int $stable = 8;
    private static final Set<DeskTaskPhase> ENDED = SetsKt.setOf((Object[]) new DeskTaskPhase[]{DeskTaskPhase.Done, DeskTaskPhase.Failed, DeskTaskPhase.Cancelled});

    public VoiceCallFeed() {
        this(0, 1, null);
    }

    public VoiceCallFeed(int i) {
        this.maxItems = i;
        MutableStateFlow<List<VoiceCallFeedItem>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._items = MutableStateFlow;
        this.items = MutableStateFlow;
        this.lock = new Object();
    }

    public /* synthetic */ VoiceCallFeed(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 80 : i);
    }

    public final StateFlow<List<VoiceCallFeedItem>> getItems() {
        return this.items;
    }

    private final List<String> steps(DeskTaskView view) {
        return CollectionsKt.distinct(CollectionsKt.plus((Collection) view.getRecent(), (Iterable) CollectionsKt.listOfNotNull(view.getLine())));
    }

    public final void onUser(String text, boolean isFinal) {
        Intrinsics.checkNotNullParameter(text, "text");
        said(VoiceCallFeedItem.Speaker.User, text, !isFinal);
    }

    public final void onAssistantDraft(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        said(VoiceCallFeedItem.Speaker.Mika, text, true);
    }

    public final void onAssistant(String text, boolean isFinal) {
        Intrinsics.checkNotNullParameter(text, "text");
        said(VoiceCallFeedItem.Speaker.Mika, text, false);
    }

    public final void onTasks(List<DeskTaskView> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        synchronized (this.lock) {
            Set<String> set = this.ignored;
            if (set == null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : views) {
                    if (ENDED.contains(((DeskTaskView) obj).getState())) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((DeskTaskView) it.next()).getTaskId());
                }
                set = CollectionsKt.toSet(arrayList3);
                this.ignored = set;
            }
            List<VoiceCallFeedItem> value = this._items.getValue();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : views) {
                DeskTaskView deskTaskView = (DeskTaskView) obj2;
                if (!set.contains(deskTaskView.getTaskId()) || hasCard(value, deskTaskView.getTaskId())) {
                    arrayList4.add(obj2);
                }
            }
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                value = withTask(value, (DeskTaskView) it2.next());
            }
            if (value != this._items.getValue()) {
                publish(value);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final boolean hasCard(List<? extends VoiceCallFeedItem> current, String taskId) {
        List<? extends VoiceCallFeedItem> list = current;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (VoiceCallFeedItem voiceCallFeedItem : list) {
            if ((voiceCallFeedItem instanceof VoiceCallFeedItem.Task) && Intrinsics.areEqual(((VoiceCallFeedItem.Task) voiceCallFeedItem).getTaskId(), taskId)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<VoiceCallFeedItem> withTask(List<? extends VoiceCallFeedItem> current, DeskTaskView view) {
        List<String> listSteps = steps(view);
        Iterator it = current.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            VoiceCallFeedItem voiceCallFeedItem = (VoiceCallFeedItem) it.next();
            if ((voiceCallFeedItem instanceof VoiceCallFeedItem.Task) && Intrinsics.areEqual(((VoiceCallFeedItem.Task) voiceCallFeedItem).getTaskId(), view.getTaskId())) {
                break;
            }
            i++;
        }
        if (i < 0) {
            long j = this.nextId;
            this.nextId = 1 + j;
            return CollectionsKt.plus((Collection<? extends VoiceCallFeedItem.Task>) current, new VoiceCallFeedItem.Task(j, view.getTaskId(), view.getTitle(), listSteps, view.getState()));
        }
        Object obj = current.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.wangzan101.mika.voicecall.VoiceCallFeedItem.Task");
        VoiceCallFeedItem.Task task = (VoiceCallFeedItem.Task) obj;
        List<String> steps = task.getSteps();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listSteps) {
            if (!task.getSteps().contains((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        List listPlus = CollectionsKt.plus((Collection) steps, (Iterable) arrayList);
        if (Intrinsics.areEqual(listPlus, task.getSteps()) && view.getState() == task.getPhase()) {
            return current;
        }
        List<VoiceCallFeedItem> mutableList = CollectionsKt.toMutableList((Collection) current);
        mutableList.set(i, VoiceCallFeedItem.Task.copy$default(task, 0L, null, null, listPlus, view.getState(), 7, null));
        return mutableList;
    }

    private final void said(VoiceCallFeedItem.Speaker speaker, String text, boolean partial) {
        int iNextIndex;
        List<? extends VoiceCallFeedItem> listPlus;
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() == 0) {
            return;
        }
        synchronized (this.lock) {
            List<VoiceCallFeedItem> value = this._items.getValue();
            ListIterator<VoiceCallFeedItem> listIterator = value.listIterator(value.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                VoiceCallFeedItem voiceCallFeedItemPrevious = listIterator.previous();
                if ((voiceCallFeedItemPrevious instanceof VoiceCallFeedItem.Said) && ((VoiceCallFeedItem.Said) voiceCallFeedItemPrevious).getSpeaker() == speaker && ((VoiceCallFeedItem.Said) voiceCallFeedItemPrevious).getPartial()) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            int i = iNextIndex;
            if (i >= 0) {
                VoiceCallFeedItem voiceCallFeedItem = value.get(i);
                Intrinsics.checkNotNull(voiceCallFeedItem, "null cannot be cast to non-null type com.wangzan101.mika.voicecall.VoiceCallFeedItem.Said");
                listPlus = CollectionsKt.toMutableList((Collection) value);
                listPlus.set(i, VoiceCallFeedItem.Said.copy$default((VoiceCallFeedItem.Said) voiceCallFeedItem, 0L, null, string, partial, 3, null));
            } else {
                long j = this.nextId;
                this.nextId = 1 + j;
                listPlus = CollectionsKt.plus((Collection<? extends VoiceCallFeedItem.Said>) value, new VoiceCallFeedItem.Said(j, speaker, string, partial));
            }
            publish(listPlus);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void publish(List<? extends VoiceCallFeedItem> items) {
        MutableStateFlow<List<VoiceCallFeedItem>> mutableStateFlow = this._items;
        int size = items.size();
        int i = this.maxItems;
        if (size > i) {
            items = CollectionsKt.takeLast(items, i);
        }
        mutableStateFlow.setValue((List<VoiceCallFeedItem>) items);
    }
}
