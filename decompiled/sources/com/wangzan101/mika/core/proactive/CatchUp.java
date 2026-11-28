package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CatchUp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/CatchUp;", "", "<init>", "()V", "select", "", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "active", "enabledAtMs", "", "lastLockedAtMs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CatchUp {
    public static final CatchUp INSTANCE = new CatchUp();

    private CatchUp() {
    }

    public final List<NoticeRecord> select(List<NoticeRecord> active, long enabledAtMs, long lastLockedAtMs) {
        Intrinsics.checkNotNullParameter(active, "active");
        long jMax = Math.max(enabledAtMs, lastLockedAtMs);
        ArrayList arrayList = new ArrayList();
        for (Object obj : active) {
            if (((NoticeRecord) obj).getPostedAtMs() > jMax) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.proactive.CatchUp$select$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoticeRecord) t).getPostedAtMs()), Long.valueOf(((NoticeRecord) t2).getPostedAtMs()));
            }
        });
    }
}
