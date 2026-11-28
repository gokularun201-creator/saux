package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeEntry;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.decision.DecisionChoice;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RouteMatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0015\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/RouteMatcher;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "store", "Lcom/wangzan101/mika/core/learn/replay/RouteStore;", "knowledge", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "decision", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "onDecision", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/learn/replay/RouteStore;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;Lcom/wangzan101/mika/core/model/decision/DecisionModel;Lkotlin/jvm/functions/Function1;)V", "getStore", "()Lcom/wangzan101/mika/core/learn/replay/RouteStore;", "candidates", "", "Lcom/wangzan101/mika/core/learn/replay/Route;", TaskService.EXTRA_GOAL, "limit", "", "choose", "Lcom/wangzan101/mika/core/learn/replay/RouteChoice;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteMatcher {
    public static final double MIN_SIMILARITY = 0.3d;
    public static final long TIMEOUT_MS = 20000;
    private final DecisionModel decision;
    private final KnowledgeStore knowledge;
    private final ChatModel model;
    private final Function1<String, Unit> onDecision;
    private final RouteStore store;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex SLOT = new Regex("\\{\\d+\\}");
    private static final Regex SLOT_N = new Regex("\\{(\\d+)\\}");
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RouteMatcher.PROMPT_delegate$lambda$14();
        }
    });

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.replay.RouteMatcher$choose$1, reason: invalid class name */
    /* JADX INFO: compiled from: RouteMatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.replay.RouteMatcher", f = "RouteMatcher.kt", i = {0, 0, 0, 1, 1}, l = {62, TarConstants.SPARSELEN_GNU}, m = "choose", n = {TaskService.EXTRA_GOAL, "list", "routesById", TaskService.EXTRA_GOAL, "list"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteMatcher.this.choose(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RouteMatcher(ChatModel model, RouteStore store, KnowledgeStore knowledgeStore, DecisionModel decisionModel, Function1<? super String, Unit> onDecision) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onDecision, "onDecision");
        this.model = model;
        this.store = store;
        this.knowledge = knowledgeStore;
        this.decision = decisionModel;
        this.onDecision = onDecision;
    }

    public final RouteStore getStore() {
        return this.store;
    }

    public /* synthetic */ RouteMatcher(ChatModel chatModel, RouteStore routeStore, KnowledgeStore knowledgeStore, DecisionModel decisionModel, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, routeStore, knowledgeStore, (i & 8) != 0 ? null : decisionModel, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RouteMatcher._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List candidates$default(RouteMatcher routeMatcher, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 5;
        }
        return routeMatcher.candidates(str, i);
    }

    public final List<Route> candidates(String goal, int limit) throws IOException {
        Set setEmptySet;
        List listMatchTask$default;
        Intrinsics.checkNotNullParameter(goal, "goal");
        KnowledgeStore knowledgeStore = this.knowledge;
        if (knowledgeStore == null || (listMatchTask$default = KnowledgeStore.matchTask$default(knowledgeStore, goal, Integer.MAX_VALUE, null, 4, null)) == null) {
            setEmptySet = null;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = listMatchTask$default.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, ((KnowledgeEntry) it.next()).getPackages());
            }
            setEmptySet = CollectionsKt.toSet(arrayList);
        }
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        Set<String> setBigrams$core = INSTANCE.bigrams$core(goal);
        List<Route> listAll = this.store.all();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listAll) {
            if (!((Route) obj).getDisabled()) {
                arrayList2.add(obj);
            }
        }
        ArrayList<Route> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Route route : arrayList3) {
            Companion companion = INSTANCE;
            arrayList4.add(TuplesKt.to(route, Double.valueOf(companion.jaccard$core(setBigrams$core, companion.bigrams$core(SLOT.replace(route.getTemplate(), "\u0000"))))));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : arrayList4) {
            Pair pair = (Pair) obj2;
            Route route2 = (Route) pair.component1();
            if (((Number) pair.component2()).doubleValue() < 0.3d) {
                List<String> packages = route2.getPackages();
                if (!(packages instanceof Collection) || !packages.isEmpty()) {
                    Iterator<T> it2 = packages.iterator();
                    while (it2.hasNext()) {
                        if (setEmptySet.contains((String) it2.next())) {
                        }
                    }
                }
            }
            arrayList5.add(obj2);
        }
        List listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList5, new Comparator() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$candidates$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Double) ((Pair) t2).getSecond(), (Double) ((Pair) t).getSecond());
            }
        }), limit);
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it3 = listTake.iterator();
        while (it3.hasNext()) {
            arrayList6.add((Route) ((Pair) it3.next()).getFirst());
        }
        return arrayList6;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0240  */
    /* JADX WARN: Code duplicated, block: B:103:0x0246 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x0247  */
    /* JADX WARN: Code duplicated, block: B:107:0x0260  */
    /* JADX WARN: Code duplicated, block: B:121:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:99:0x023f A[RETURN] */
    public final Object choose(String str, Continuation<? super RouteChoice> continuation) {
        AnonymousClass1 anonymousClass1;
        List<Route> listCandidates$default;
        String str2;
        Map map;
        List<Route> list;
        DecisionChoice decisionChoice;
        String str3;
        List<Route> list2;
        boolean z;
        Double applicable;
        ModelReply modelReply;
        ArrayList arrayList;
        String str4 = str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithTimeoutOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        map = (Map) anonymousClass2.L$2;
                        list = (List) anonymousClass2.L$1;
                        str2 = (String) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure(objWithTimeoutOrNull);
                        } catch (Exception unused) {
                            str4 = str2;
                            str2 = str4;
                            decisionChoice = null;
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = (List) anonymousClass2.L$1;
                        str3 = (String) anonymousClass2.L$0;
                        ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    }
                    modelReply = (ModelReply) objWithTimeoutOrNull;
                    if (modelReply == null) {
                        return null;
                    }
                    Companion companion = INSTANCE;
                    List<Part> parts = modelReply.getParts();
                    arrayList = new ArrayList();
                    for (Object obj : parts) {
                        if (obj instanceof Part.Text) {
                            arrayList.add(obj);
                        }
                    }
                    return companion.parse$core(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RouteMatcher.choose$lambda$13((Part.Text) obj2);
                        }
                    }, 30, null), list2, str3);
                }
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                listCandidates$default = candidates$default(this, str4, 0, 2, null);
                if (listCandidates$default.isEmpty()) {
                    return null;
                }
                if (this.decision != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Route route : listCandidates$default) {
                        List<String> listExtract = RouteSlots.INSTANCE.extract(route, str4);
                        RouteChoice routeChoiceValidated$core = listExtract != null ? INSTANCE.validated$core(route, listExtract, str4) : null;
                        if (routeChoiceValidated$core != null) {
                            arrayList2.add(routeChoiceValidated$core);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList4 = arrayList3;
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                        int i2 = 0;
                        for (Object obj2 : arrayList4) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            arrayList5.add(TuplesKt.to("route_" + i2, (RouteChoice) obj2));
                            i2 = i3;
                        }
                        Map map2 = MapsKt.toMap(arrayList5);
                        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
                        for (Map.Entry entry : map2.entrySet()) {
                            linkedHashMap.put(entry.getKey(), ((RouteChoice) entry.getValue()).getRoute().getTemplate());
                        }
                        try {
                            RouteMatcher$choose$picked$1 routeMatcher$choose$picked$1 = new RouteMatcher$choose$picked$1(this, MapsKt.plus(linkedHashMap, TuplesKt.to("skip", "Do not reuse a route; let the main model plan this request.")), str, map2, null);
                            anonymousClass2.L$0 = str4;
                            anonymousClass2.L$1 = listCandidates$default;
                            anonymousClass2.L$2 = map2;
                            anonymousClass2.label = 1;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(10000L, routeMatcher$choose$picked$1, anonymousClass2);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str2 = str4;
                            map = map2;
                            list = listCandidates$default;
                        } catch (Exception unused2) {
                            map = map2;
                            list = listCandidates$default;
                            str2 = str4;
                            decisionChoice = null;
                        }
                    }
                    RouteMatcher$choose$reply$1 routeMatcher$choose$reply$1 = new RouteMatcher$choose$reply$1(this, CollectionsKt.joinToString$default(CollectionsKt.withIndex(listCandidates$default), StringUtils.LF, "用户原话:" + str2 + "\n\n做法模板:\n", null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return RouteMatcher.choose$lambda$12((IndexedValue) obj3);
                        }
                    }, 28, null), null);
                    anonymousClass2.L$0 = str2;
                    anonymousClass2.L$1 = listCandidates$default;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(20000L, routeMatcher$choose$reply$1, anonymousClass2);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str3 = str2;
                    list2 = listCandidates$default;
                    modelReply = (ModelReply) objWithTimeoutOrNull;
                    if (modelReply == null) {
                        return null;
                    }
                    Companion companion2 = INSTANCE;
                    List<Part> parts2 = modelReply.getParts();
                    arrayList = new ArrayList();
                    while (r1.hasNext()) {
                        if (obj instanceof Part.Text) {
                            arrayList.add(obj);
                        }
                    }
                    return companion2.parse$core(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return RouteMatcher.choose$lambda$13((Part.Text) obj3);
                        }
                    }, 30, null), list2, str3);
                }
                str2 = str4;
                RouteMatcher$choose$reply$1 routeMatcher$choose$reply$2 = new RouteMatcher$choose$reply$1(this, CollectionsKt.joinToString$default(CollectionsKt.withIndex(listCandidates$default), StringUtils.LF, "用户原话:" + str2 + "\n\n做法模板:\n", null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RouteMatcher.choose$lambda$12((IndexedValue) obj3);
                    }
                }, 28, null), null);
                anonymousClass2.L$0 = str2;
                anonymousClass2.L$1 = listCandidates$default;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(20000L, routeMatcher$choose$reply$2, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                list2 = listCandidates$default;
                modelReply = (ModelReply) objWithTimeoutOrNull;
                if (modelReply == null) {
                    return null;
                }
                Companion companion3 = INSTANCE;
                List<Part> parts3 = modelReply.getParts();
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    if (obj instanceof Part.Text) {
                        arrayList.add(obj);
                    }
                }
                return companion3.parse$core(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RouteMatcher.choose$lambda$13((Part.Text) obj3);
                    }
                }, 30, null), list2, str3);
                decisionChoice = (DecisionChoice) objWithTimeoutOrNull;
                if (decisionChoice == null || Math.abs(decisionChoice.getProbability()) > Double.MAX_VALUE) {
                    z = false;
                } else {
                    double probability = decisionChoice.getProbability();
                    if (0.85d > probability || probability > 1.0d) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (z) {
                    if (Intrinsics.areEqual(decisionChoice != null ? decisionChoice.getChoice() : null, "skip")) {
                        this.onDecision.invoke("skipped");
                        return null;
                    }
                }
                if (z && decisionChoice != null && map.containsKey(decisionChoice.getChoice()) && (applicable = decisionChoice.getApplicable()) != null) {
                    double dDoubleValue = applicable.doubleValue();
                    if (Math.abs(dDoubleValue) <= Double.MAX_VALUE && 0.85d <= dDoubleValue && dDoubleValue <= 1.0d) {
                        this.onDecision.invoke(UiStates.SELECTED);
                        return MapsKt.getValue(map, decisionChoice.getChoice());
                    }
                }
                this.onDecision.invoke("fallback");
                listCandidates$default = list;
                RouteMatcher$choose$reply$1 routeMatcher$choose$reply$3 = new RouteMatcher$choose$reply$1(this, CollectionsKt.joinToString$default(CollectionsKt.withIndex(listCandidates$default), StringUtils.LF, "用户原话:" + str2 + "\n\n做法模板:\n", null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RouteMatcher.choose$lambda$12((IndexedValue) obj3);
                    }
                }, 28, null), null);
                anonymousClass2.L$0 = str2;
                anonymousClass2.L$1 = listCandidates$default;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(20000L, routeMatcher$choose$reply$3, anonymousClass2);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str2;
                list2 = listCandidates$default;
                modelReply = (ModelReply) objWithTimeoutOrNull;
                if (modelReply == null) {
                    return null;
                }
                Companion companion4 = INSTANCE;
                List<Part> parts4 = modelReply.getParts();
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    if (obj instanceof Part.Text) {
                        arrayList.add(obj);
                    }
                }
                return companion4.parse$core(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return RouteMatcher.choose$lambda$13((Part.Text) obj3);
                    }
                }, 30, null), list2, str3);
            } catch (CancellationException e) {
                throw e;
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused3) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence choose$lambda$12(IndexedValue indexedValue) {
        Intrinsics.checkNotNullParameter(indexedValue, "<destruct>");
        return (indexedValue.getIndex() + 1) + ". " + ((Route) indexedValue.component2()).getTemplate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence choose$lambda$13(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: RouteMatcher.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002J-\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001dJ-\u0010\u001e\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001f\u001a\u00020\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\u0006\u0010\u001c\u001a\u00020\fH\u0000¢\u0006\u0002\b!J\u001b\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0#2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0002\b$J)\u0010%\u001a\u00020\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0#H\u0000¢\u0006\u0002\b(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/RouteMatcher$Companion;", "", "<init>", "()V", "MIN_SIMILARITY", "", "TIMEOUT_MS", "", "SLOT", "Lkotlin/text/Regex;", "SLOT_N", "squash", "", "s", "occurrences", "", "v", "PROMPT", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", "parse", "Lcom/wangzan101/mika/core/learn/replay/RouteChoice;", "text", "list", "", "Lcom/wangzan101/mika/core/learn/replay/Route;", TaskService.EXTRA_GOAL, "parse$core", "validated", "route", "slots", "validated$core", "bigrams", "", "bigrams$core", "jaccard", "a", "b", "jaccard$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final int occurrences(String s, String v) {
            String str = s;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, v, 0, false, 6, (Object) null);
            int i = 0;
            while (iIndexOf$default >= 0) {
                iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, v, iIndexOf$default + 1, false, 4, (Object) null);
                i++;
            }
            return i;
        }

        public final String getPROMPT() {
            return (String) RouteMatcher.PROMPT$delegate.getValue();
        }

        public final RouteChoice parse$core(String text, List<Route> list, String goal) {
            JsonObject jsonObject;
            JsonElement jsonElement;
            Integer intOrNull;
            Route route;
            String contentOrNull;
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(goal, "goal");
            String str = text;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, AbstractJsonLexerKt.BEGIN_OBJ, 0, false, 6, (Object) null);
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, AbstractJsonLexerKt.END_OBJ, 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0 && iLastIndexOf$default > iIndexOf$default) {
                try {
                    Json.Companion companion = Json.INSTANCE;
                    String strSubstring = text.substring(iIndexOf$default, iLastIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    JsonElement toJsonElement = companion.parseToJsonElement(strSubstring);
                    jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                } catch (Exception unused) {
                }
                if (jsonObject != null && (jsonElement = (JsonElement) jsonObject.get((Object) "route")) != null && !(jsonElement instanceof JsonNull)) {
                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null || (route = (Route) CollectionsKt.getOrNull(list, intOrNull.intValue() - 1)) == null) {
                        return null;
                    }
                    Object obj = jsonObject.get((Object) "slots");
                    JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                    if (jsonArray == null) {
                        jsonArray = new JsonArray(CollectionsKt.emptyList());
                    }
                    JsonArray jsonArray2 = jsonArray;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
                    for (JsonElement jsonElement2 : jsonArray2) {
                        JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                        if (jsonPrimitive2 != null) {
                            if (!jsonPrimitive2.getIsString()) {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                                arrayList.add(contentOrNull);
                            }
                        }
                        return null;
                    }
                    return validated$core(route, arrayList, goal);
                }
            }
            return null;
        }

        public final RouteChoice validated$core(Route route, final List<String> slots, String goal) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(slots, "slots");
            Intrinsics.checkNotNullParameter(goal, "goal");
            if (slots.size() != route.getSlots()) {
                return null;
            }
            List<String> list = slots;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str : list) {
                    if (StringsKt.isBlank(str) || RouteMatcher.INSTANCE.occurrences(goal, str) != 1) {
                        return null;
                    }
                }
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            String strReplace = RouteMatcher.SLOT_N.replace(route.getTemplate(), new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteMatcher$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RouteMatcher.Companion.validated$lambda$5(slots, booleanRef, (MatchResult) obj);
                }
            });
            if (booleanRef.element || !Intrinsics.areEqual(squash(strReplace), squash(goal))) {
                return null;
            }
            return new RouteChoice(route, slots);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence validated$lambda$5(List list, Ref.BooleanRef booleanRef, MatchResult m) {
            Intrinsics.checkNotNullParameter(m, "m");
            String str = (String) CollectionsKt.getOrNull(list, Integer.parseInt(m.getGroupValues().get(1)) - 1);
            if (str == null) {
                Companion companion = RouteMatcher.INSTANCE;
                booleanRef.element = true;
                str = "";
            }
            return str;
        }

        public final Set<String> bigrams$core(String s) throws IOException {
            Intrinsics.checkNotNullParameter(s, "s");
            String lowerCase = s.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str = lowerCase;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            List listWindowed$default = StringsKt.windowed$default(sb.toString(), 2, 0, false, 6, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listWindowed$default) {
                if (!StringsKt.contains$default((CharSequence) obj, (char) 0, false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.toSet(arrayList);
        }

        public final double jaccard$core(Set<String> a, Set<String> b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            if (a.isEmpty() || b.isEmpty()) {
                return 0.0d;
            }
            Set<String> set = a;
            Set<String> set2 = b;
            return ((double) CollectionsKt.intersect(set, set2).size()) / ((double) CollectionsKt.union(set, set2).size());
        }

        private final String squash(String s) throws IOException {
            String str = s;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$14() {
        return Prompts.INSTANCE.role("route_match");
    }
}
