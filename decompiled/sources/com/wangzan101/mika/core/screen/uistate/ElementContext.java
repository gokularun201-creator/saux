package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ElementContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ElementContext;", "", "<init>", "()V", "row", "", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "e", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ElementContext {
    public static final ElementContext INSTANCE = new ElementContext();

    private ElementContext() {
    }

    public final List<UiElement> row(UiElement e, ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(s, "s");
        if (e.getBounds().size() != 4) {
            return CollectionsKt.emptyList();
        }
        int iIntValue = (e.getBounds().get(1).intValue() + e.getBounds().get(3).intValue()) / 2;
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement != e && uiElement.getBounds().size() == 4) {
                int iIntValue2 = e.getBounds().get(1).intValue();
                int iIntValue3 = e.getBounds().get(3).intValue();
                int iIntValue4 = (uiElement.getBounds().get(1).intValue() + uiElement.getBounds().get(3).intValue()) / 2;
                if (iIntValue2 > iIntValue4 || iIntValue4 > iIntValue3) {
                    int iIntValue5 = uiElement.getBounds().get(1).intValue();
                    if (iIntValue > uiElement.getBounds().get(3).intValue() || iIntValue5 > iIntValue) {
                    }
                }
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
