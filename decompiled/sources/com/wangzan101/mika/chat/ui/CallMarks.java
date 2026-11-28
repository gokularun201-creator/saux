package com.wangzan101.mika.chat.ui;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatCallMarks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB/\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u000eR \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/chat/ui/CallMarks;", "", "before", "", "", "", "Lcom/wangzan101/mika/chat/ui/CallMark;", "tail", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "getTail", "()Ljava/util/List;", "index", "isEmpty", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallMarks {
    private final Map<Integer, List<CallMark>> before;
    private final List<CallMark> tail;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final CallMarks None = new CallMarks(MapsKt.emptyMap(), CollectionsKt.emptyList());

    /* JADX WARN: Multi-variable type inference failed */
    public CallMarks(Map<Integer, ? extends List<? extends CallMark>> before, List<? extends CallMark> tail) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(tail, "tail");
        this.before = before;
        this.tail = tail;
    }

    public final List<CallMark> getTail() {
        return this.tail;
    }

    public final List<CallMark> before(int index) {
        List<CallMark> list = this.before.get(Integer.valueOf(index));
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final boolean isEmpty() {
        return this.before.isEmpty() && this.tail.isEmpty();
    }

    /* JADX INFO: compiled from: ChatCallMarks.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/CallMarks$Companion;", "", "<init>", "()V", "None", "Lcom/wangzan101/mika/chat/ui/CallMarks;", "getNone", "()Lcom/wangzan101/mika/chat/ui/CallMarks;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CallMarks getNone() {
            return CallMarks.None;
        }
    }
}
