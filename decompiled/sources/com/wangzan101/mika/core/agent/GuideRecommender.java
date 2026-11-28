package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: GuideRecommender.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/agent/GuideRecommender;", "", "<init>", "()V", "id", "", "info", "Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;", "line", "index", "catalog", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "task", "viewedPersonal", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "content", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GuideRecommender {
    public static final GuideRecommender INSTANCE = new GuideRecommender();

    private GuideRecommender() {
    }

    public final String id(GuideInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return info.getKind() + ":" + info.getName();
    }

    public final String line(GuideInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return "- " + id(info) + "(" + info.getDisplay() + "):" + info.getDescription();
    }

    public final String index(GuideCatalog catalog, String task) {
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(task, "task");
        List listFind$default = GuideCatalog.find$default(catalog, task, null, 3, 60, null, 18, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFind$default) {
            if (GuideCatalogKt.getKNOWLEDGE_KINDS().contains(((GuideInfo) obj).getKind())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<GuideInfo> items = catalog.getItems();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : items) {
            if (GuideCatalogKt.getSKILL_KINDS().contains(((GuideInfo) obj2).getKind())) {
                arrayList3.add(obj2);
            }
        }
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(GuideRecommenderKt.KNOWLEDGE_INDEX_HEADER, arrayList2), TuplesKt.to(GuideRecommenderKt.SKILL_INDEX_HEADER, CollectionsKt.sortedWith(arrayList3, ComparisonsKt.compareBy(new Function1() { // from class: com.wangzan101.mika.core.agent.GuideRecommender$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return GuideRecommender.index$lambda$2((GuideInfo) obj3);
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.agent.GuideRecommender$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return GuideRecommender.index$lambda$3((GuideInfo) obj3);
            }
        })))});
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : listListOf) {
            if (!((Collection) ((Pair) obj3).getSecond()).isEmpty()) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = arrayList4;
        if (arrayList5.isEmpty()) {
            arrayList5 = null;
        }
        if (arrayList5 != null) {
            return CollectionsKt.joinToString$default(arrayList5, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.GuideRecommender$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return GuideRecommender.index$lambda$6((Pair) obj4);
                }
            }, 30, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable index$lambda$2(GuideInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!Intrinsics.areEqual(it.getKind(), KnowledgeIndex.SKILL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable index$lambda$3(GuideInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence index$lambda$6(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return ((String) pair.component1()) + StringUtils.LF + CollectionsKt.joinToString$default((List) pair.component2(), StringUtils.LF, null, null, 0, null, new GuideRecommender$index$3$1(INSTANCE), 30, null);
    }

    public final String viewedPersonal(Verb verb, JsonObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (verb != Verb.SkillRead || !Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return null;
        }
        Object obj = content.get("kind");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, GuideCatalogKt.PERSONAL_KIND)) {
            return null;
        }
        Object obj2 = content.get("name");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive2 != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive2);
        }
        return null;
    }
}
