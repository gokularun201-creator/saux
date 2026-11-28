package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u0007J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\rJ@\u0010\u000e\u001a\u0004\u0018\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/eval/AppCapabilities;", "", "<init>", "()V", "COMPONENT", "Lkotlin/text/Regex;", "SYSTEM_PACKAGE", "", "packagesIn", "", "output", RootControl.KEY_COMMANDS, "i", "Lcom/wangzan101/mika/core/eval/AppIntent;", "choose", "candidates", "launched", "own", "written", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppCapabilities {
    private static final String SYSTEM_PACKAGE = "android";
    public static final AppCapabilities INSTANCE = new AppCapabilities();
    private static final Regex COMPONENT = new Regex("^\\s*([A-Za-z][A-Za-z0-9_]*(?:\\.[A-Za-z0-9_]+)+)/\\S+");

    private AppCapabilities() {
    }

    public final List<String> packagesIn(String output) {
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(output, "output");
        List<String> listLines = StringsKt.lines(output);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLines.iterator();
        while (it.hasNext()) {
            String str = null;
            MatchResult matchResultFind$default = Regex.find$default(COMPONENT, (String) it.next(), 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                str = groupValues.get(1);
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!Intrinsics.areEqual((String) obj, "android")) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.distinct(arrayList2);
    }

    public final List<String> commands(AppIntent i) {
        String str;
        Intrinsics.checkNotNullParameter(i, "i");
        String action = i.getAction();
        String category = i.getCategory();
        if (category == null || (str = " -c " + category) == null) {
            str = "";
        }
        String str2 = "-a " + action + str;
        return CollectionsKt.listOf((Object[]) new String[]{"cmd package resolve-activity --brief " + str2, "cmd package query-activities --brief " + str2});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String choose$default(AppCapabilities appCapabilities, List list, List list2, String str, List list3, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        return appCapabilities.choose(list, list2, str, list3);
    }

    public final String choose(List<String> candidates, List<String> launched, String own, List<String> written) {
        Object next;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(launched, "launched");
        Intrinsics.checkNotNullParameter(written, "written");
        ArrayList arrayList = new ArrayList();
        for (Object obj : launched) {
            String str = (String) obj;
            if (!Intrinsics.areEqual(str, own) && !Intrinsics.areEqual(str, "android")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator<T> it = candidates.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!arrayList2.contains((String) next));
        String str2 = (String) next;
        if (str2 != null) {
            return str2;
        }
        String str3 = (String) CollectionsKt.firstOrNull((List) candidates);
        if (str3 != null) {
            return str3;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : written) {
            String str4 = (String) obj2;
            if (!Intrinsics.areEqual(str4, own) && !Intrinsics.areEqual(str4, "android")) {
                arrayList3.add(obj2);
            }
        }
        return (String) CollectionsKt.singleOrNull(CollectionsKt.distinct(arrayList3));
    }
}
