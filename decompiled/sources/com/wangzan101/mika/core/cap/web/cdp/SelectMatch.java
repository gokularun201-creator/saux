package com.wangzan101.mika.core.cap.web.cdp;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CdpInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/cdp/SelectMatch;", "", "<init>", "()V", "indexOf", "", "options", "", "Lcom/wangzan101/mika/core/cap/web/cdp/SelectOption;", "wanted", "", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/Integer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectMatch {
    public static final SelectMatch INSTANCE = new SelectMatch();

    private SelectMatch() {
    }

    public final Integer indexOf(List<SelectOption> options, String wanted) {
        int i;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(wanted, "wanted");
        String string = StringsKt.trim((CharSequence) wanted).toString();
        Iterator<SelectOption> it = options.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getValue(), wanted)) {
                break;
            }
            i3++;
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return Integer.valueOf(numValueOf.intValue());
        }
        Iterator<SelectOption> it2 = options.iterator();
        int i4 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i4 = -1;
                break;
            }
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) it2.next().getText()).toString(), string)) {
                break;
            }
            i4++;
        }
        Integer numValueOf2 = Integer.valueOf(i4);
        if (numValueOf2.intValue() < 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            return Integer.valueOf(numValueOf2.intValue());
        }
        for (SelectOption selectOption : options) {
            if (StringsKt.equals(StringsKt.trim((CharSequence) selectOption.getText()).toString(), string, true) || StringsKt.equals(selectOption.getValue(), string, true)) {
                i = i2;
                break;
            }
            i2++;
        }
        Integer numValueOf3 = Integer.valueOf(i);
        if (numValueOf3.intValue() >= 0) {
            return numValueOf3;
        }
        return null;
    }
}
