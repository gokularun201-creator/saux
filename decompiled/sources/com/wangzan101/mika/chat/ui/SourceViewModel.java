package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.verify.AnswerSource;
import com.wangzan101.mika.record.RunStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SourceViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/chat/ui/SourceViewModel;", "", "store", "Lcom/wangzan101/mika/record/RunStore;", "runId", "", "legacyText", "appLabel", "Lkotlin/Function1;", "<init>", "(Lcom/wangzan101/mika/record/RunStore;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "load", "Lcom/wangzan101/mika/chat/ui/SourceUi;", "screen", "Ljava/io/File;", "id", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SourceViewModel {
    public static final int $stable = 8;
    private final Function1<String, String> appLabel;
    private final String legacyText;
    private final String runId;
    private final RunStore store;

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SourceViewModel(RunStore store, String str, String str2, Function1<? super String, String> appLabel) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        this.store = store;
        this.runId = str;
        this.legacyText = str2;
        this.appLabel = appLabel;
    }

    public /* synthetic */ SourceViewModel(RunStore runStore, String str, String str2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(runStore, str, str2, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.ui.SourceViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SourceViewModel._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String] */
    public final SourceUi load() {
        Object next;
        Object objPrevious;
        String place;
        ?? EmptyList;
        String str;
        String text;
        String str2 = this.runId;
        Object objListOf = null;
        List<RunEvent> listEvents = str2 != null ? this.store.events(str2) : null;
        if (listEvents == null) {
            listEvents = CollectionsKt.emptyList();
        }
        List<RunEvent> list = listEvents;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof RunEvent.Observed) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj2 : arrayList2) {
            linkedHashMap.put(Integer.valueOf(((RunEvent.Observed) obj2).getId()), obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof RunEvent.Sources) {
                arrayList3.add(obj3);
            }
        }
        RunEvent.Sources sources = (RunEvent.Sources) CollectionsKt.lastOrNull((List) arrayList3);
        List<AnswerSource> items = sources != null ? sources.getItems() : null;
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        if (!items.isEmpty()) {
            List<AnswerSource> list2 = items;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (AnswerSource answerSource : list2) {
                RunEvent.Observed observed = (RunEvent.Observed) linkedHashMap.get(Integer.valueOf(answerSource.getObsId()));
                int step = answerSource.getStep();
                String place2 = answerSource.getPlace();
                String strEvidencePlace = place2 != null ? SourceViewModelKt.evidencePlace(place2, this.appLabel) : null;
                String title = answerSource.getTitle();
                if (title != null) {
                    str = title;
                } else if (observed != null) {
                    title = observed.getTitle();
                    str = title;
                } else {
                    str = null;
                }
                arrayList4.add(new SourceEntry(step, strEvidencePlace, str, (observed == null || (text = observed.getText()) == null || StringsKt.isBlank(text)) ? null : text, CollectionsKt.distinct(answerSource.getMediaIds())));
            }
            EmptyList = arrayList4;
        } else {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : list) {
                if (obj4 instanceof RunEvent.Media) {
                    arrayList5.add(obj4);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj5 : arrayList5) {
                Integer numValueOf = Integer.valueOf(((RunEvent.Media) obj5).getStep());
                Object obj6 = linkedHashMap2.get(numValueOf);
                if (obj6 == null) {
                    obj6 = (List) new ArrayList();
                    linkedHashMap2.put(numValueOf, obj6);
                }
                ((List) obj6).add(obj5);
            }
            Iterator it = linkedHashMap2.entrySet().iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iIntValue = ((Number) ((Map.Entry) next).getKey()).intValue();
                    do {
                        Object next2 = it.next();
                        int iIntValue2 = ((Number) ((Map.Entry) next2).getKey()).intValue();
                        if (iIntValue < iIntValue2) {
                            next = next2;
                            iIntValue = iIntValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                int iIntValue3 = ((Number) entry.getKey()).intValue();
                List list3 = (List) entry.getValue();
                ListIterator listIterator = list3.listIterator(list3.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (((RunEvent.Media) objPrevious).getPlace() == null);
                RunEvent.Media media = (RunEvent.Media) objPrevious;
                if (media != null && (place = media.getPlace()) != null) {
                    objListOf = SourceViewModelKt.evidencePlace(place, this.appLabel);
                }
                ?? r6 = objListOf;
                List list4 = list3;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(Integer.valueOf(((RunEvent.Media) it2.next()).getMediaId()));
                }
                objListOf = CollectionsKt.listOf(new SourceEntry(iIntValue3, r6, null, null, CollectionsKt.distinct(arrayList6)));
            }
            EmptyList = objListOf == null ? CollectionsKt.emptyList() : objListOf;
        }
        return new SourceUi(this.legacyText, EmptyList);
    }

    public final File screen(int id) {
        String str = this.runId;
        if (str != null) {
            return this.store.screen(str, id);
        }
        return null;
    }
}
