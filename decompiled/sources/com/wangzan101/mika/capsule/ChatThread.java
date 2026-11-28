package com.wangzan101.mika.capsule;

import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CapsuleThread.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/capsule/ChatThread;", "", "items", "", "Lcom/wangzan101/mika/capsule/ThreadItem;", "hasEarlier", "", TerminalActivity.EXTRA_TITLE, "", "<init>", "(Ljava/util/List;ZLjava/lang/String;)V", "getItems", "()Ljava/util/List;", "getHasEarlier", "()Z", "getTitle", "()Ljava/lang/String;", "anchor", "", "getAnchor", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatThread {
    public static final int $stable = 8;
    private final boolean hasEarlier;
    private final List<ThreadItem> items;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatThread copy$default(ChatThread chatThread, List list, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = chatThread.items;
        }
        if ((i & 2) != 0) {
            z = chatThread.hasEarlier;
        }
        if ((i & 4) != 0) {
            str = chatThread.title;
        }
        return chatThread.copy(list, z, str);
    }

    public final List<ThreadItem> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasEarlier() {
        return this.hasEarlier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final ChatThread copy(List<? extends ThreadItem> items, boolean hasEarlier, String title) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new ChatThread(items, hasEarlier, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatThread)) {
            return false;
        }
        ChatThread chatThread = (ChatThread) other;
        return Intrinsics.areEqual(this.items, chatThread.items) && this.hasEarlier == chatThread.hasEarlier && Intrinsics.areEqual(this.title, chatThread.title);
    }

    public int hashCode() {
        int iHashCode = ((this.items.hashCode() * 31) + Boolean.hashCode(this.hasEarlier)) * 31;
        String str = this.title;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ChatThread(items=" + this.items + ", hasEarlier=" + this.hasEarlier + ", title=" + this.title + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatThread(List<? extends ThreadItem> items, boolean z, String str) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.hasEarlier = z;
        this.title = str;
    }

    public /* synthetic */ ChatThread(List list, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str);
    }

    public final boolean getHasEarlier() {
        return this.hasEarlier;
    }

    public final List<ThreadItem> getItems() {
        return this.items;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getAnchor() {
        int iNextIndex;
        List<ThreadItem> list = this.items;
        ListIterator<ThreadItem> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (listIterator.previous() instanceof ThreadItem.User) {
                iNextIndex = listIterator.nextIndex();
                return RangesKt.coerceAtLeast(iNextIndex, 0);
            }
        }
        iNextIndex = -1;
        return RangesKt.coerceAtLeast(iNextIndex, 0);
    }
}
