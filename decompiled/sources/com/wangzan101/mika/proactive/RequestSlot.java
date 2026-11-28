package com.wangzan101.mika.proactive;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestSlot.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0001J\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0001J\u001c\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0001J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0001R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006j\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/proactive/RequestSlot;", "", "<init>", "()V", "holder", "wakers", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "", "Lkotlin/collections/LinkedHashMap;", "heldByOther", "", "who", "take", "release", "listen", "wake", "unlisten", "wakeOthers", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestSlot {
    public static final int $stable = 8;
    private Object holder;
    private final LinkedHashMap<Object, Function0<Unit>> wakers = new LinkedHashMap<>();

    public final boolean heldByOther(Object who) {
        Intrinsics.checkNotNullParameter(who, "who");
        Object obj = this.holder;
        return (obj == null || obj == who) ? false : true;
    }

    public final void take(Object who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (heldByOther(who)) {
            throw new IllegalStateException("another background request is in flight".toString());
        }
        this.holder = who;
    }

    public final void release(Object who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (this.holder == who) {
            this.holder = null;
        }
    }

    public final void listen(Object who, Function0<Unit> wake) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(wake, "wake");
        this.wakers.put(who, wake);
    }

    public final void unlisten(Object who) {
        Intrinsics.checkNotNullParameter(who, "who");
        this.wakers.remove(who);
    }

    public final void wakeOthers(Object who) {
        Intrinsics.checkNotNullParameter(who, "who");
        LinkedHashMap<Object, Function0<Unit>> linkedHashMap = this.wakers;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<Object, Function0<Unit>> entry : linkedHashMap.entrySet()) {
            if (entry.getKey() != who) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = CollectionsKt.toList(linkedHashMap2.values()).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }
}
