package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Described.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\fJ\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/DescribedTarget;", "", "<init>", "()V", "match", "Lcom/wangzan101/mika/core/screen/uistate/DescribedMatch;", "elements", "", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "q", "Lcom/wangzan101/mika/core/screen/uistate/ElementQuery;", "usable", "", "e", "field", "neighbour", "", "labels", "norm", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DescribedTarget {
    public static final DescribedTarget INSTANCE = new DescribedTarget();

    private DescribedTarget() {
    }

    public final DescribedMatch match(List<UiElement> elements, ElementQuery q) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(q, "q");
        final String strNorm = norm(q.getText());
        if (strNorm.length() == 0) {
            return DescribedMatch.None.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = elements.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            UiElement uiElement = (UiElement) next;
            if (!q.getField() || uiElement.getEditable()) {
                if (q.getRole() == null || StringsKt.equals(uiElement.getRole(), StringsKt.trim((CharSequence) q.getRole()).toString(), true)) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        int i = 0;
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.DescribedTarget$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DescribedTarget.match$lambda$1(strNorm, (String) obj));
            }
        }, false), TuplesKt.to(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.DescribedTarget$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DescribedTarget.match$lambda$2(strNorm, (String) obj));
            }
        }, false), TuplesKt.to(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.DescribedTarget$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DescribedTarget.match$lambda$3(strNorm, (String) obj));
            }
        }, true)})) {
            int i2 = i + 1;
            Function1 function1 = (Function1) pair.component1();
            boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                UiElement uiElement2 = (UiElement) obj;
                List<String> listLabels = INSTANCE.labels(uiElement2, q.getField());
                if (!(listLabels instanceof Collection) || !listLabels.isEmpty()) {
                    Iterator<T> it2 = listLabels.iterator();
                    while (it2.hasNext()) {
                        if (((Boolean) function1.invoke(it2.next())).booleanValue()) {
                            if (zBooleanValue && !INSTANCE.usable(uiElement2, q.getField())) {
                                break;
                            }
                            arrayList3.add(obj);
                            break;
                        }
                    }
                }
            }
            ArrayList arrayList4 = arrayList3;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = arrayList4;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : arrayList5) {
                    if (INSTANCE.usable((UiElement) obj2, q.getField())) {
                        arrayList6.add(obj2);
                    }
                }
                ArrayList arrayList7 = arrayList6;
                if (arrayList7.size() == 1) {
                    return new DescribedMatch.Found((UiElement) arrayList7.get(0), i == 0);
                }
                if (arrayList7.isEmpty() && arrayList4.size() == 1) {
                    return new DescribedMatch.Found((UiElement) arrayList4.get(0), i == 0);
                }
                return new DescribedMatch.Ambiguous(CollectionsKt.plus((Collection) arrayList7, (Iterable) CollectionsKt.minus((Iterable) arrayList5, (Iterable) CollectionsKt.toSet(arrayList7))));
            }
            i = i2;
        }
        return DescribedMatch.None.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean match$lambda$1(String str, String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return Intrinsics.areEqual(s, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean match$lambda$2(String str, String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return StringsKt.startsWith$default(s, str, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean match$lambda$3(String str, String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return StringsKt.contains$default((CharSequence) s, (CharSequence) str, false, 2, (Object) null);
    }

    public final boolean usable(UiElement e, boolean field) {
        boolean editable;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.getStates().contains(UiStates.DISABLED)) {
            return false;
        }
        if (field) {
            editable = e.getEditable();
        } else {
            editable = e.getClickable() || e.getEditable();
        }
        return editable;
    }

    public final String neighbour(UiElement e, List<UiElement> elements) {
        Object next;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (uiElement != e && !StringsKt.isBlank(uiElement.getName())) {
                DescribedTarget describedTarget = INSTANCE;
                if (!Intrinsics.areEqual(describedTarget.norm(uiElement.getName()), describedTarget.norm(e.getName()))) {
                    arrayList.add(obj);
                }
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                UiElement uiElement2 = (UiElement) next;
                double dHypot = Math.hypot(uiElement2.getCenterX() - e.getCenterX(), uiElement2.getCenterY() - e.getCenterY());
                do {
                    Object next2 = it.next();
                    UiElement uiElement3 = (UiElement) next2;
                    double dHypot2 = Math.hypot(uiElement3.getCenterX() - e.getCenterX(), uiElement3.getCenterY() - e.getCenterY());
                    if (Double.compare(dHypot, dHypot2) > 0) {
                        next = next2;
                        dHypot = dHypot2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        UiElement uiElement4 = (UiElement) next;
        if (uiElement4 != null) {
            return uiElement4.getName();
        }
        return null;
    }

    private final List<String> labels(UiElement e, boolean field) {
        String[] strArr = new String[2];
        strArr[0] = e.getName();
        String placeholder = e.getPlaceholder();
        if (!field && !e.getEditable()) {
            placeholder = null;
        }
        strArr[1] = placeholder;
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) strArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOfNotNull, 10));
        Iterator it = listListOfNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(norm((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final String norm(String s) throws IOException {
        String str = s;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
