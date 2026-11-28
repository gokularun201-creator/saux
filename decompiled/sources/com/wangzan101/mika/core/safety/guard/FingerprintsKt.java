package com.wangzan101.mika.core.safety.guard;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Fingerprints.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\u0010\u000e\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u000f"}, d2 = {"DIAGNOSTIC_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "getDIAGNOSTIC_VERBS", "()Ljava/util/Set;", "PAGE_READ_VERBS", "getPAGE_READ_VERBS", "resultFingerprint", "", "content", "Lkotlinx/serialization/json/JsonObject;", "elementsHash", "elements", "Lkotlinx/serialization/json/JsonArray;", "(Lkotlinx/serialization/json/JsonArray;)Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FingerprintsKt {
    private static final Set<Verb> DIAGNOSTIC_VERBS;
    private static final Set<Verb> PAGE_READ_VERBS;

    static {
        Set<Verb> of = SetsKt.setOf((Object[]) new Verb[]{Verb.Observe, Verb.ListElements, Verb.Screenshot, Verb.Describe, Verb.Diagnose, Verb.ViewPastScreens});
        DIAGNOSTIC_VERBS = of;
        PAGE_READ_VERBS = SetsKt.plus((Set) of, (Iterable) SetsKt.setOf((Object[]) new Verb[]{Verb.ReadPage, Verb.EvaluateJs, Verb.SiteCommand}));
    }

    public static final Set<Verb> getDIAGNOSTIC_VERBS() {
        return DIAGNOSTIC_VERBS;
    }

    public static final Set<Verb> getPAGE_READ_VERBS() {
        return PAGE_READ_VERBS;
    }

    public static final long resultFingerprint(JsonObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        byte[] bytes = new JsonObject(MapsKt.minus((Map<? extends String, ? extends V>) MapsKt.minus((Map<? extends String, ? extends V>) MapsKt.minus(content, "snapshotId"), "guard"), "advice")).toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        long j = -3750763034362895579L;
        for (byte b : bytes) {
            j = (j ^ (((long) b) & 255)) * 1099511628211L;
        }
        return j;
    }

    public static final Long elementsHash(JsonArray jsonArray) {
        if (jsonArray == null) {
            return null;
        }
        JsonArray jsonArray2 = jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
        for (JsonObject jsonObject : jsonArray2) {
            JsonObject jsonObject2 = jsonObject instanceof JsonObject ? (JsonObject) jsonObject : null;
            if (jsonObject2 != null) {
                jsonObject = new JsonObject(MapsKt.minus(jsonObject2, "ref"));
            }
            arrayList.add(jsonObject);
        }
        byte[] bytes = new JsonArray(arrayList).toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        long j = -3750763034362895579L;
        for (byte b : bytes) {
            j = (j ^ (((long) b) & 255)) * 1099511628211L;
        }
        return Long.valueOf(j);
    }
}
