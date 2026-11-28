package com.wangzan101.mika.cap.phone.a11y;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextEditMenu.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003JS\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\f0\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u00070\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ContextEditMenu;", "", "pasteLabel", "", "<init>", "(Ljava/lang/String;)V", "isPaste", "", "resourceId", InterfacesKt.DESCRIBED_ROLE, "label", "freshPaste", ExifInterface.GPS_DIRECTION_TRUE, "before", "", "nearby", "", "Lkotlin/Function1;", "containers", "(Ljava/util/Set;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/util/Set;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextEditMenu {
    public static final int $stable = 0;
    private final String pasteLabel;

    public ContextEditMenu(String pasteLabel) {
        Intrinsics.checkNotNullParameter(pasteLabel, "pasteLabel");
        this.pasteLabel = pasteLabel;
    }

    public final boolean isPaste(String resourceId, String role, String label) {
        return Intrinsics.areEqual(resourceId, "android:id/paste") || (Intrinsics.areEqual(role, "Button") && Intrinsics.areEqual(label, this.pasteLabel));
    }

    public static /* synthetic */ Object freshPaste$default(ContextEditMenu contextEditMenu, Set set, List list, Function1 function1, Set set2, int i, Object obj) {
        if ((i & 8) != 0) {
            set2 = SetsKt.emptySet();
        }
        return contextEditMenu.freshPaste(set, list, function1, set2);
    }

    public final <T> T freshPaste(Set<? extends T> before, List<? extends T> nearby, Function1<? super T, Boolean> isPaste, Set<? extends T> containers) {
        int i;
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(nearby, "nearby");
        Intrinsics.checkNotNullParameter(isPaste, "isPaste");
        Intrinsics.checkNotNullParameter(containers, "containers");
        ArrayList arrayList = new ArrayList();
        for (T t : nearby) {
            if (!containers.contains(t)) {
                arrayList.add(t);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (T t2 : arrayList2) {
            if (!before.contains(t2)) {
                arrayList3.add(t2);
            }
        }
        Object obj = (Object) CollectionsKt.singleOrNull((List) arrayList3);
        if (obj == null) {
            return null;
        }
        if (!isPaste.invoke(obj).booleanValue()) {
            obj = (Object) null;
        }
        if (obj == null) {
            return null;
        }
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = arrayList2.iterator();
            i = 0;
            while (it.hasNext()) {
                if (isPaste.invoke(it.next()).booleanValue() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i == 1) {
            return (T) obj;
        }
        return null;
    }
}
