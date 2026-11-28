package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ScreenText;", "", "<init>", "()V", "render", "", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "maxChars", "", "footer", "n", "line", "e", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenText {
    public static final ScreenText INSTANCE = new ScreenText();

    private ScreenText() {
    }

    public static /* synthetic */ String render$default(ScreenText screenText, ScreenSnapshot screenSnapshot, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 6000;
        }
        return screenText.render(screenSnapshot, i);
    }

    public final String render(ScreenSnapshot s, int maxChars) {
        Intrinsics.checkNotNullParameter(s, "s");
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (((UiElement) obj).getMeaningful()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(INSTANCE.line((UiElement) it.next(), s));
        }
        ArrayList<String> arrayList4 = arrayList3;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : arrayList4) {
            int size = (arrayList4.size() - i) - 1;
            if (sb.length() + str.length() + 1 + (size > 0 ? footer(size).length() + 1 : 0) > maxChars) {
                break;
            }
            sb.append(str).append('\n');
            i++;
        }
        int size2 = arrayList4.size() - i;
        if (size2 > 0) {
            sb.append(footer(size2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strTrimEnd = StringsKt.trimEnd(string, '\n');
        return strTrimEnd.length() > maxChars ? StringsKt.take(strTrimEnd, maxChars) : strTrimEnd;
    }

    private final String footer(int n) {
        return "…" + n + " more nodes not shown; scroll or narrow the range";
    }

    private final String line(UiElement e, ScreenSnapshot s) {
        String str;
        if (StringsKt.isBlank(e.getName())) {
            str = "";
        } else {
            str = " \"" + StringsKt.replace$default(e.getName(), '\n', ' ', false, 4, (Object) null) + "\"";
        }
        return e.getRef() + StringUtils.SPACE + e.getRole() + str + (e.getHint() ? " hint" : "") + " (" + ScreenPortKt.normalize(e.getCenterX(), s.getWidth()) + "," + ScreenPortKt.normalize(e.getCenterY(), s.getHeight()) + ")";
    }
}
