package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u0018\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011J\u0018\u0010\u001b\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u0017J\u000e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/RouteAnchors;", "", "<init>", "()V", "MAX", "", "MAX_LEN", "VOLATILE", "Lkotlin/text/Regex;", "LIST_ROLES", "", "", "stable", "", "text", "container", "e", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "inside", "c", "texts", "", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "before", "Lcom/wangzan101/mika/core/learn/replay/Anchors;", "target", "after", "storedName", "selector", "Lcom/wangzan101/mika/core/learn/replay/Selector;", "elementAt", "x", "y", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteAnchors {
    public static final int MAX = 3;
    private static final int MAX_LEN = 12;
    public static final RouteAnchors INSTANCE = new RouteAnchors();
    private static final Regex VOLATILE = new Regex("[0-9０-９¥￥$€£%]");
    private static final Set<String> LIST_ROLES = SetsKt.setOf((Object[]) new String[]{"list", "grid", "recycler", "scroll"});

    private RouteAnchors() {
    }

    public final boolean stable(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt.trim((CharSequence) text).toString();
        int length = string.length();
        return 1 <= length && length < 13 && !VOLATILE.containsMatchIn(string);
    }

    private final boolean container(UiElement e) {
        if (!e.getScrollable()) {
            Set<String> set = LIST_ROLES;
            String lowerCase = e.getRole().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!set.contains(lowerCase)) {
                return false;
            }
        }
        return true;
    }

    private final boolean inside(UiElement e, UiElement c) {
        return e != c && e.getBounds().size() == 4 && c.getBounds().size() == 4 && e.getBounds().get(0).intValue() >= c.getBounds().get(0).intValue() && e.getBounds().get(1).intValue() >= c.getBounds().get(1).intValue() && e.getBounds().get(2).intValue() <= c.getBounds().get(2).intValue() && e.getBounds().get(3).intValue() <= c.getBounds().get(3).intValue();
    }

    public final List<String> texts(ScreenSnapshot s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (container((UiElement) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<UiElement> elements2 = s.getElements();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : elements2) {
            UiElement uiElement = (UiElement) obj2;
            if (!uiElement.getEditable() && !INSTANCE.container(uiElement)) {
                ArrayList arrayList4 = arrayList2;
                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                    Iterator it = arrayList4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (INSTANCE.inside(uiElement, (UiElement) it.next())) {
                            }
                        }
                    }
                }
                if (INSTANCE.stable(uiElement.getName())) {
                    arrayList3.add(obj2);
                }
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.wangzan101.mika.core.learn.replay.RouteAnchors$texts$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Boolean.valueOf(((UiElement) t).getResourceId() == null), Boolean.valueOf(((UiElement) t2).getResourceId() == null));
            }
        });
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            arrayList5.add(StringsKt.trim((CharSequence) ((UiElement) it2.next()).getName()).toString());
        }
        return CollectionsKt.distinct(arrayList5);
    }

    public final Anchors before(ScreenSnapshot s, UiElement target) {
        String name;
        String string = null;
        if (s == null) {
            return new Anchors(null, CollectionsKt.emptyList());
        }
        if (target != null && (name = target.getName()) != null) {
            string = StringsKt.trim((CharSequence) name).toString();
        }
        String packageName = s.getPackageName();
        List<String> listTexts = texts(s);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listTexts) {
            if (!Intrinsics.areEqual((String) obj, string)) {
                arrayList.add(obj);
            }
        }
        return new Anchors(packageName, CollectionsKt.take(arrayList, 3));
    }

    public final Anchors after(ScreenSnapshot before, ScreenSnapshot after) {
        List<String> listTexts;
        Intrinsics.checkNotNullParameter(after, "after");
        Set set = (before == null || (listTexts = texts(before)) == null) ? null : CollectionsKt.toSet(listTexts);
        if (set == null) {
            set = SetsKt.emptySet();
        }
        String packageName = after.getPackageName();
        List<String> listTexts2 = texts(after);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listTexts2) {
            if (!set.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return new Anchors(packageName, CollectionsKt.take(arrayList, 3));
    }

    public final String storedName(UiElement e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getEditable()) {
            return (e.getHint() && stable(e.getName())) ? StringsKt.trim((CharSequence) e.getName()).toString() : "";
        }
        return stable(e.getName()) ? StringsKt.trim((CharSequence) e.getName()).toString() : "";
    }

    public final Selector selector(ScreenSnapshot s, UiElement e) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(e, "e");
        String strStoredName = storedName(e);
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (((UiElement) obj) == e) {
                break;
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = arrayList;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList2.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (selector$same(e, strStoredName, (UiElement) it.next()) && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = i3;
        }
        String role = e.getRole();
        String resourceId = e.getResourceId();
        List<Integer> bounds = e.getBounds();
        List<UiElement> elements2 = s.getElements();
        if ((elements2 instanceof Collection) && elements2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it2 = elements2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (selector$same(e, strStoredName, (UiElement) it2.next()) && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return new Selector(role, strStoredName, resourceId, bounds, i, i2 == 1);
    }

    private static final boolean selector$same(UiElement uiElement, String str, UiElement uiElement2) {
        return Intrinsics.areEqual(uiElement2.getRole(), uiElement.getRole()) && Intrinsics.areEqual(uiElement2.getResourceId(), uiElement.getResourceId()) && (str.length() == 0 || Intrinsics.areEqual(StringsKt.trim((CharSequence) uiElement2.getName()).toString(), StringsKt.trim((CharSequence) uiElement.getName()).toString()));
    }

    public final UiElement elementAt(ScreenSnapshot s, int x, int y) {
        Intrinsics.checkNotNullParameter(s, "s");
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement.getBounds().size() == 4) {
                int iIntValue = uiElement.getBounds().get(0).intValue();
                if (x <= uiElement.getBounds().get(2).intValue() && iIntValue <= x) {
                    int iIntValue2 = uiElement.getBounds().get(1).intValue();
                    if (y <= uiElement.getBounds().get(3).intValue() && iIntValue2 <= y) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.wangzan101.mika.core.learn.replay.RouteAnchors$elementAt$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                UiElement uiElement2 = (UiElement) t;
                UiElement uiElement3 = (UiElement) t2;
                return ComparisonsKt.compareValues(Long.valueOf(((long) (uiElement2.getBounds().get(2).intValue() - uiElement2.getBounds().get(0).intValue())) * ((long) (uiElement2.getBounds().get(3).intValue() - uiElement2.getBounds().get(1).intValue()))), Long.valueOf(((long) (uiElement3.getBounds().get(2).intValue() - uiElement3.getBounds().get(0).intValue())) * ((long) (uiElement3.getBounds().get(3).intValue() - uiElement3.getBounds().get(1).intValue()))));
            }
        };
        return (UiElement) CollectionsKt.minWithOrNull(arrayList, new Comparator() { // from class: com.wangzan101.mika.core.learn.replay.RouteAnchors$elementAt$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Boolean.valueOf(!((UiElement) t).getClickable()), Boolean.valueOf(!((UiElement) t2).getClickable()));
            }
        });
    }
}
