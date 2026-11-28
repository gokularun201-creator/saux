package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/agent/NewDataTracker;", "", "<init>", "()V", "seen", "", "", "value", "", "stale", "getStale", "()I", "after", "", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "exec", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "fingerprint", "o", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewDataTracker {
    public static final int LIMIT = 3;
    private final Set<Long> seen = new LinkedHashSet();
    private int stale;
    private static final Set<Verb> COLLECTION_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Query, Verb.Collect, Verb.PhoneExtract, Verb.ReadPage, Verb.EvaluateJs, Verb.SiteCommand, Verb.Scroll, Verb.Swipe});

    public final int getStale() {
        return this.stale;
    }

    public final boolean after(Verb verb, ToolExecution exec) {
        Intrinsics.checkNotNullParameter(exec, "exec");
        if (!CollectionsKt.contains(COLLECTION_VERBS, verb) || !Intrinsics.areEqual(exec.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return false;
        }
        List<Observation> observations = exec.getObservations();
        ArrayList arrayList = new ArrayList();
        for (Object obj : observations) {
            Observation observation = (Observation) obj;
            if (observation.getKind() != ObsKind.Fact && !StringsKt.isBlank(observation.getText())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return false;
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(Boolean.valueOf(this.seen.add(Long.valueOf(fingerprint((Observation) it.next())))));
        }
        ArrayList arrayList5 = arrayList4;
        if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                if (((Boolean) it2.next()).booleanValue()) {
                    this.stale = 0;
                    return false;
                }
            }
        }
        int i = this.stale + 1;
        this.stale = i;
        return i >= 3;
    }

    private final long fingerprint(Observation o) {
        PlaceKind kind;
        String[] strArr = new String[4];
        strArr[0] = o.getKind().getWire();
        Place place = o.getPlace();
        String wire = (place == null || (kind = place.getKind()) == null) ? null : kind.getWire();
        if (wire == null) {
            wire = "";
        }
        strArr[1] = wire;
        Place place2 = o.getPlace();
        String name = place2 != null ? place2.getName() : null;
        strArr[2] = name != null ? name : "";
        strArr[3] = o.getText();
        byte[] bytes = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) strArr), "\u0000", null, null, 0, null, null, 62, null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        long j = -3750763034362895579L;
        for (byte b : bytes) {
            j = (j ^ (((long) b) & 255)) * 1099511628211L;
        }
        return j;
    }
}
