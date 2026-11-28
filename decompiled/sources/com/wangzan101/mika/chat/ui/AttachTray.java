package com.wangzan101.mika.chat.ui;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AttachmentMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u001c\u0010\f\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\tJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/AttachTray;", "", "<init>", "()V", "LIMIT", "", "add", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "current", "items", "toggle", "Lcom/wangzan101/mika/chat/ui/AttachTray$Toggle;", "item", "order", "uri", "", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/Integer;", "canSend", "", "text", "importing", "Toggle", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttachTray {
    public static final int $stable = 0;
    public static final AttachTray INSTANCE = new AttachTray();
    public static final int LIMIT = 9;

    private AttachTray() {
    }

    public final Pair<List<PendingAttachment>, Integer> add(List<PendingAttachment> current, List<PendingAttachment> items) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(items, "items");
        List mutableList = CollectionsKt.toMutableList((Collection) current);
        int i = 0;
        for (PendingAttachment pendingAttachment : items) {
            List list = mutableList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((PendingAttachment) it.next()).getUri(), pendingAttachment.getUri())) {
                        }
                    }
                }
            }
            if (mutableList.size() >= 9) {
                i++;
            } else {
                mutableList.add(pendingAttachment);
            }
        }
        return TuplesKt.to(mutableList, Integer.valueOf(i));
    }

    public final Toggle toggle(List<PendingAttachment> current, PendingAttachment item) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(item, "item");
        List<PendingAttachment> list = current;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((PendingAttachment) it.next()).getUri(), item.getUri())) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!Intrinsics.areEqual(((PendingAttachment) obj).getUri(), item.getUri())) {
                            arrayList.add(obj);
                        }
                    }
                    return new Toggle(arrayList, false);
                }
            }
        }
        return current.size() >= 9 ? new Toggle(current, true) : new Toggle(CollectionsKt.plus((Collection<? extends PendingAttachment>) current, item), false);
    }

    /* JADX INFO: compiled from: AttachmentMessage.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/ui/AttachTray$Toggle;", "", "items", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "full", "", "<init>", "(Ljava/util/List;Z)V", "getItems", "()Ljava/util/List;", "getFull", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Toggle {
        public static final int $stable = 8;
        private final boolean full;
        private final List<PendingAttachment> items;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Toggle copy$default(Toggle toggle, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = toggle.items;
            }
            if ((i & 2) != 0) {
                z = toggle.full;
            }
            return toggle.copy(list, z);
        }

        public final List<PendingAttachment> component1() {
            return this.items;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getFull() {
            return this.full;
        }

        public final Toggle copy(List<PendingAttachment> items, boolean full) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Toggle(items, full);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toggle)) {
                return false;
            }
            Toggle toggle = (Toggle) other;
            return Intrinsics.areEqual(this.items, toggle.items) && this.full == toggle.full;
        }

        public int hashCode() {
            return (this.items.hashCode() * 31) + Boolean.hashCode(this.full);
        }

        public String toString() {
            return "Toggle(items=" + this.items + ", full=" + this.full + ")";
        }

        public Toggle(List<PendingAttachment> items, boolean z) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.full = z;
        }

        public final boolean getFull() {
            return this.full;
        }

        public final List<PendingAttachment> getItems() {
            return this.items;
        }
    }

    public final Integer order(List<PendingAttachment> current, String uri) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ArrayList arrayList = new ArrayList();
        for (Object obj : current) {
            if (((PendingAttachment) obj).getPhoto()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(((PendingAttachment) it.next()).getUri(), uri)) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Integer.valueOf(numValueOf.intValue() + 1);
        }
        return null;
    }

    public final boolean canSend(String text, List<PendingAttachment> items, boolean importing) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(items, "items");
        return ((StringsKt.isBlank(text) && items.isEmpty()) || importing) ? false : true;
    }
}
