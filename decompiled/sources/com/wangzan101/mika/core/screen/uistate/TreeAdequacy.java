package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TreeQuality.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014H\u0002J\u0016\u0010\u001a\u001a\u00020\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002J$\u0010\u001c\u001a\u00020\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/TreeAdequacy;", "", "<init>", "()V", "ENOUGH_NAMED", "", "RICH_NAMED", "BLIND_AREA", "", "NAMED_INSIDE", "MISSING_LINES", "APPLICATION", "", "ofTree", "Lcom/wangzan101/mika/core/screen/uistate/TreeCheck;", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "withText", "tree", "missing", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "blindArea", "", "named", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "area", "b", "inside", "e", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TreeAdequacy {
    private static final String APPLICATION = "application";
    private static final double BLIND_AREA = 0.2d;
    private static final int ENOUGH_NAMED = 6;
    public static final TreeAdequacy INSTANCE = new TreeAdequacy();
    private static final int MISSING_LINES = 3;
    private static final int NAMED_INSIDE = 3;
    private static final int RICH_NAMED = 20;

    private TreeAdequacy() {
    }

    public final TreeCheck ofTree(ScreenSnapshot s) {
        String placeholder;
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getProtected()) {
            return new TreeCheck(TreeQuality.Protected, null, 2, null);
        }
        if (s.getUnreadableApp() != null) {
            List<UiElement> elements = s.getElements();
            if (!(elements instanceof Collection) || !elements.isEmpty()) {
                Iterator<T> it = elements.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!((UiElement) it.next()).getMeaningful());
            }
            return new TreeCheck(TreeQuality.Unusable, "unreadable_window");
        }
        if (!s.getHasWindow() && s.getWeb() == null) {
            return new TreeCheck(TreeQuality.Adequate, null, 2, null);
        }
        if (s.getElements().isEmpty()) {
            return new TreeCheck(TreeQuality.Unusable, "empty_elements");
        }
        List<UiElement> elements2 = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements2) {
            if (!StringsKt.isBlank(((UiElement) obj).getName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<UiElement> elements3 = s.getElements();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : elements3) {
            UiElement uiElement = (UiElement) obj2;
            if (uiElement.getClickable() || uiElement.getEditable()) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList<UiElement> arrayList5 = arrayList4;
        int i = 0;
        if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
            for (UiElement uiElement2 : arrayList5) {
                if (!StringsKt.isBlank(uiElement2.getName()) || ((placeholder = uiElement2.getPlaceholder()) != null && !StringsKt.isBlank(placeholder))) {
                    i++;
                    if (i < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        if (arrayList2.size() < 20 && !arrayList4.isEmpty() && (i == 0 || (arrayList4.size() >= 4 && i * 3 <= arrayList4.size()))) {
            return new TreeCheck(arrayList2.isEmpty() ? TreeQuality.Unusable : TreeQuality.Partial, "unlabeled_controls");
        }
        if (arrayList2.isEmpty()) {
            return new TreeCheck(TreeQuality.Unusable, "no_text");
        }
        if (arrayList2.size() < 6 || blindArea(s, arrayList2)) {
            return new TreeCheck(null, null, 2, null);
        }
        return new TreeCheck(TreeQuality.Adequate, null, 2, null);
    }

    public final TreeCheck withText(TreeCheck tree, List<VisibleTextLine> missing) {
        Intrinsics.checkNotNullParameter(tree, "tree");
        if (tree.getQuality() != null || missing == null) {
            return tree;
        }
        return missing.size() >= 3 ? new TreeCheck(TreeQuality.Partial, "text_outside_tree") : new TreeCheck(TreeQuality.Adequate, null, 2, null);
    }

    private final boolean blindArea(ScreenSnapshot s, List<UiElement> named) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        List<UiWindowTree> windows = s.getWindows();
        ArrayList arrayList = new ArrayList();
        for (Object obj : windows) {
            if (Intrinsics.areEqual(((UiWindowTree) obj).getType(), APPLICATION)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((UiWindowTree) it.next()).getNodes().iterator();
            while (it2.hasNext()) {
                blindArea$visit(booleanRef, named, (UiTreeNode) it2.next());
            }
        }
        return booleanRef.element;
    }

    private static final boolean blindArea$visit(Ref.BooleanRef booleanRef, List<UiElement> list, UiTreeNode uiTreeNode) {
        String description;
        String hintText;
        String text = uiTreeNode.getText();
        int i = 0;
        boolean z = ((text == null || StringsKt.isBlank(text)) && ((description = uiTreeNode.getDescription()) == null || StringsKt.isBlank(description)) && ((hintText = uiTreeNode.getHintText()) == null || StringsKt.isBlank(hintText))) ? false : true;
        Iterator<UiTreeNode> it = uiTreeNode.getChildren().iterator();
        while (it.hasNext()) {
            if (blindArea$visit(booleanRef, list, it.next())) {
                z = true;
            }
        }
        if (!z && !booleanRef.element && INSTANCE.area(uiTreeNode.getBounds()) >= BLIND_AREA) {
            List<UiElement> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (INSTANCE.inside(((UiElement) it2.next()).getBounds(), uiTreeNode.getBounds()) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i < 3) {
                booleanRef.element = true;
            }
        }
        return z;
    }

    private final double area(List<Integer> b) {
        if (b.size() != 4) {
            return 0.0d;
        }
        return (((double) RangesKt.coerceAtLeast(b.get(2).intValue() - b.get(0).intValue(), 0)) * ((double) RangesKt.coerceAtLeast(b.get(3).intValue() - b.get(1).intValue(), 0))) / 998001.0d;
    }

    private final boolean inside(List<Integer> e, List<Integer> b) {
        if (e.size() != 4 || b.size() != 4) {
            return false;
        }
        int iIntValue = (e.get(0).intValue() + e.get(2).intValue()) / 2;
        int iIntValue2 = (e.get(1).intValue() + e.get(3).intValue()) / 2;
        int iIntValue3 = b.get(0).intValue();
        if (iIntValue > b.get(2).intValue() || iIntValue3 > iIntValue) {
            return false;
        }
        return iIntValue2 <= b.get(3).intValue() && b.get(1).intValue() <= iIntValue2;
    }
}
