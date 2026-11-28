package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActionEffect.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¨\u0006\u0005"}, d2 = {"distance", "", "a", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "b", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActionEffectKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int distance(UiElement uiElement, UiElement uiElement2) {
        if (uiElement.getBounds().size() != 4 || uiElement2.getBounds().size() != 4) {
            return 0;
        }
        int iIntValue = ((uiElement.getBounds().get(0).intValue() + uiElement.getBounds().get(2).intValue()) / 2) - ((uiElement2.getBounds().get(0).intValue() + uiElement2.getBounds().get(2).intValue()) / 2);
        int iIntValue2 = ((uiElement.getBounds().get(1).intValue() + uiElement.getBounds().get(3).intValue()) / 2) - ((uiElement2.getBounds().get(1).intValue() + uiElement2.getBounds().get(3).intValue()) / 2);
        return (int) Math.sqrt((iIntValue * iIntValue) + (iIntValue2 * iIntValue2));
    }
}
