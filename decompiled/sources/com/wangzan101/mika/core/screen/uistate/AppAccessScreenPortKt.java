package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppAccessScreenPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"accessPackages", "", "", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppAccessScreenPortKt {
    public static final List<String> accessPackages(ScreenSnapshot screenSnapshot) {
        Intrinsics.checkNotNullParameter(screenSnapshot, "<this>");
        List<UiWindowTree> windows = screenSnapshot.getWindows();
        ArrayList arrayList = new ArrayList();
        for (Object obj : windows) {
            if (Intrinsics.areEqual(((UiWindowTree) obj).getType(), "application")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            if (screenSnapshot.getHasWindow()) {
                return null;
            }
            return CollectionsKt.listOfNotNull(screenSnapshot.getUnreadableApp());
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(((UiWindowTree) it.next()).getPackageName());
        }
        return arrayList4;
    }
}
