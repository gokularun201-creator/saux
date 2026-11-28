package com.wangzan101.mika.core.screen.user;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.TreeAdequacy;
import com.wangzan101.mika.core.screen.uistate.TreeQuality;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.VisibleText;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserScreenText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJD\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\rH\u0002J$\u0010\u0017\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002J\u0016\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/screen/user/UserScreenText;", "", "<init>", "()V", "MAX_LINES", "", "MAX_CHARS", "needsOcr", "", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "lines", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/screen/user/ScreenLine;", OptionalModuleUtils.OCR, "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "top", "bottom", "joinsChildren", "e", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", McpCategory.ALL, "inside", "a", "b", "area", "", "ROW", "clip", "", "t", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenText {
    public static final UserScreenText INSTANCE = new UserScreenText();
    public static final int MAX_CHARS = 200;
    public static final int MAX_LINES = 120;
    private static final int ROW = 12;

    private UserScreenText() {
    }

    public final boolean needsOcr(ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        TreeQuality quality = TreeAdequacy.INSTANCE.ofTree(s).getQuality();
        return (quality == TreeQuality.Adequate || quality == TreeQuality.Protected) ? false : true;
    }

    public static /* synthetic */ Pair lines$default(UserScreenText userScreenText, ScreenSnapshot screenSnapshot, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 999;
        }
        return userScreenText.lines(screenSnapshot, list, i, i2);
    }

    public final Pair<List<ScreenLine>, Boolean> lines(ScreenSnapshot s, List<VisibleTextLine> ocr, int top, int bottom) {
        boolean z;
        Intrinsics.checkNotNullParameter(s, "s");
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (!uiElement.getSecret() && !StringsKt.isBlank(uiElement.getName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!INSTANCE.joinsChildren((UiElement) obj2, arrayList2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList<UiElement> arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        for (UiElement uiElement2 : arrayList4) {
            arrayList5.add(new ScreenLine(INSTANCE.clip(uiElement2.getName()), ScreenPortKt.normalize(uiElement2.getCenterX(), s.getWidth()), ScreenPortKt.normalize(uiElement2.getCenterY(), s.getHeight())));
        }
        ArrayList arrayList6 = arrayList5;
        List<VisibleTextLine> listMissing = ocr != null ? VisibleText.INSTANCE.missing(s, VisibleText.INSTANCE.legible(ocr)) : null;
        if (listMissing == null) {
            listMissing = CollectionsKt.emptyList();
        }
        List<VisibleTextLine> list = listMissing;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            VisibleTextLine visibleTextLine = (VisibleTextLine) it.next();
            arrayList7.add(new ScreenLine(INSTANCE.clip(visibleTextLine.getText()), (visibleTextLine.getBounds().get(0).intValue() + visibleTextLine.getBounds().get(2).intValue()) / 2, (visibleTextLine.getBounds().get(1).intValue() + visibleTextLine.getBounds().get(3).intValue()) / 2));
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : arrayList7) {
            int y = ((ScreenLine) obj3).getY();
            if (top <= y && y <= bottom) {
                arrayList8.add(obj3);
            }
        }
        ArrayList arrayList9 = arrayList8;
        List listPlus = CollectionsKt.plus((Collection) arrayList6, (Iterable) arrayList9);
        HashSet hashSet = new HashSet();
        ArrayList arrayList10 = new ArrayList();
        for (Object obj4 : listPlus) {
            ScreenLine screenLine = (ScreenLine) obj4;
            if (hashSet.add(new Triple(screenLine.getText(), Integer.valueOf(screenLine.getX() / 20), Integer.valueOf(screenLine.getY() / 20)))) {
                arrayList10.add(obj4);
            }
        }
        List listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList10, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.screen.user.UserScreenText$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                return UserScreenText.lines$lambda$8((ScreenLine) obj5);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.screen.user.UserScreenText$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj5) {
                return UserScreenText.lines$lambda$9((ScreenLine) obj5);
            }
        })), 120);
        if ((arrayList9 instanceof Collection) && arrayList9.isEmpty()) {
            z = false;
        } else {
            Iterator it2 = arrayList9.iterator();
            while (it2.hasNext()) {
                if (listTake.contains((ScreenLine) it2.next())) {
                }
            }
            z = false;
        }
        return TuplesKt.to(listTake, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable lines$lambda$8(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getY() / 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable lines$lambda$9(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getX());
    }

    private final boolean joinsChildren(UiElement e, List<UiElement> all) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement != e) {
                UserScreenText userScreenText = INSTANCE;
                if (userScreenText.inside(uiElement.getBounds(), e.getBounds()) && userScreenText.area(uiElement.getBounds()) < userScreenText.area(e.getBounds())) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return false;
        }
        String name = e.getName();
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(StringsKt.trim((CharSequence) ((UiElement) it.next()).getName()).toString());
        }
        Iterator it2 = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.wangzan101.mika.core.screen.user.UserScreenText$joinsChildren$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((String) t2).length()), Integer.valueOf(((String) t).length()));
            }
        }).iterator();
        String strReplace$default = name;
        while (it2.hasNext()) {
            strReplace$default = StringsKt.replace$default(strReplace$default, (String) it2.next(), "", false, 4, (Object) null);
        }
        String str = strReplace$default;
        for (int i = 0; i < str.length(); i++) {
            if (Character.isLetterOrDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private final boolean inside(List<Integer> a, List<Integer> b) {
        return a.size() == 4 && b.size() == 4 && a.get(0).intValue() >= b.get(0).intValue() && a.get(1).intValue() >= b.get(1).intValue() && a.get(2).intValue() <= b.get(2).intValue() && a.get(3).intValue() <= b.get(3).intValue();
    }

    private final long area(List<Integer> b) {
        if (b.size() == 4) {
            return ((long) (b.get(2).intValue() - b.get(0).intValue())) * ((long) (b.get(3).intValue() - b.get(1).intValue()));
        }
        return 0L;
    }

    private final String clip(String t) {
        String string = StringsKt.trim((CharSequence) StringsKt.replace$default(t, '\n', ' ', false, 4, (Object) null)).toString();
        if (string.length() <= 200) {
            return string;
        }
        return StringsKt.take(string, 200) + "…";
    }
}
