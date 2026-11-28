package com.wangzan101.mika.core.learn.knowledge;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SiteMatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\nJB\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\f0\t\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\t2\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u0002H\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t0\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/SiteMatch;", "", "<init>", "()V", "score", "", "host", "", "domains", "", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/Integer;", "best", ExifInterface.GPS_DIRECTION_TRUE, "items", "Lkotlin/Function1;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SiteMatch {
    public static final SiteMatch INSTANCE = new SiteMatch();

    private SiteMatch() {
    }

    public final Integer score(String host, List<String> domains) {
        Integer num;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(domains, "domains");
        String lowerCase = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "www.");
        List<String> list = domains;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            arrayList.add(lowerCase2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            num = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String str = (String) next;
            if (Intrinsics.areEqual(strRemovePrefix, str) || StringsKt.endsWith$default(strRemovePrefix, "." + str, false, 2, (Object) null)) {
                arrayList2.add(next);
            }
        }
        Iterator it3 = arrayList2.iterator();
        if (it3.hasNext()) {
            Integer numValueOf = Integer.valueOf(((String) it3.next()).length());
            loop2: while (true) {
                num = numValueOf;
                do {
                    if (!it3.hasNext()) {
                        break loop2;
                    }
                    numValueOf = Integer.valueOf(((String) it3.next()).length());
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        return num;
    }

    public final <T> List<T> best(String host, List<? extends T> items, Function1<? super T, ? extends List<String>> domains) {
        Integer num;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(domains, "domains");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = items.iterator();
        while (true) {
            num = null;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            Integer numScore = INSTANCE.score(host, domains.invoke(next));
            Pair pair = numScore != null ? TuplesKt.to(next, Integer.valueOf(numScore.intValue())) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator<T> it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            Integer numValueOf = Integer.valueOf(((Number) ((Pair) it2.next()).getSecond()).intValue());
            loop1: while (true) {
                num = numValueOf;
                do {
                    if (!it2.hasNext()) {
                        break loop1;
                    }
                    numValueOf = Integer.valueOf(((Number) ((Pair) it2.next()).getSecond()).intValue());
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        Integer num2 = num;
        if (num2 == null) {
            return CollectionsKt.emptyList();
        }
        int iIntValue = num2.intValue();
        ArrayList arrayList3 = new ArrayList();
        for (T t : arrayList2) {
            if (((Number) ((Pair) t).getSecond()).intValue() == iIntValue) {
                arrayList3.add(t);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator<T> it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((Pair) it3.next()).getFirst());
        }
        return arrayList5;
    }
}
