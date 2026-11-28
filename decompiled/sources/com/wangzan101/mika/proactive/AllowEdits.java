package com.wangzan101.mika.proactive;

import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoticeAllowStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/proactive/AllowEdits;", "", "<init>", "()V", "set", "", "store", "Lcom/wangzan101/mika/proactive/NoticeAllowStore;", "revokes", "Lcom/wangzan101/mika/proactive/AllowRevokes;", "pkg", "", "allowed", "replay", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AllowEdits {
    public static final int $stable = 0;
    public static final AllowEdits INSTANCE = new AllowEdits();

    private AllowEdits() {
    }

    public final boolean set(NoticeAllowStore store, AllowRevokes revokes, String pkg, boolean allowed) {
        Set<String> setMinus;
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(revokes, "revokes");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        boolean allowed2 = store.setAllowed(pkg, allowed);
        Set<String> allowRevoked = revokes.getAllowRevoked();
        if (!allowed && !allowed2) {
            setMinus = SetsKt.plus(allowRevoked, pkg);
        } else {
            setMinus = allowed2 ? SetsKt.minus(allowRevoked, pkg) : allowRevoked;
        }
        if (!Intrinsics.areEqual(setMinus, allowRevoked)) {
            revokes.setAllowRevoked(setMinus);
        }
        return allowed2;
    }

    public final void replay(NoticeAllowStore store, AllowRevokes revokes) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(revokes, "revokes");
        Set<String> allowRevoked = revokes.getAllowRevoked();
        if (allowRevoked.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : allowRevoked) {
            if (!store.setAllowed((String) obj, false)) {
                arrayList.add(obj);
            }
        }
        Set<String> set = CollectionsKt.toSet(arrayList);
        if (Intrinsics.areEqual(set, allowRevoked)) {
            return;
        }
        revokes.setAllowRevoked(set);
    }
}
