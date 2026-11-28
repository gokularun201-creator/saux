package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.model.decision.DecisionChoice;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.knowledge.FileRouteStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: RouteMatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/decision/DecisionChoice;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.learn.replay.RouteMatcher$choose$picked$1", f = "RouteMatcher.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
final class RouteMatcher$choose$picked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DecisionChoice>, Object> {
    final /* synthetic */ String $goal;
    final /* synthetic */ Map<String, String> $options;
    final /* synthetic */ Map<String, RouteChoice> $routesById;
    int label;
    final /* synthetic */ RouteMatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RouteMatcher$choose$picked$1(RouteMatcher routeMatcher, Map<String, String> map, String str, Map<String, RouteChoice> map2, Continuation<? super RouteMatcher$choose$picked$1> continuation) {
        super(2, continuation);
        this.this$0 = routeMatcher;
        this.$options = map;
        this.$goal = str;
        this.$routesById = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RouteMatcher$choose$picked$1(this.this$0, this.$options, this.$goal, this.$routesById, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DecisionChoice> continuation) {
        return ((RouteMatcher$choose$picked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DecisionModel decisionModel = this.this$0.decision;
            String str = this.$goal;
            Map<String, RouteChoice> map = this.$routesById;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "currentRequest", str);
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            for (Map.Entry<String, RouteChoice> entry : map.entrySet()) {
                String key = entry.getKey();
                RouteChoice value = entry.getValue();
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "template", value.getRoute().getTemplate());
                List<String> slots = value.getSlots();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(slots, 10));
                Iterator<T> it = slots.iterator();
                while (it.hasNext()) {
                    arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
                }
                jsonObjectBuilder3.put("boundParameters", new JsonArray(arrayList));
                List<RouteStep> steps = value.getRoute().getSteps();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(steps, 10));
                Iterator<T> it2 = steps.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(JsonElementKt.JsonPrimitive(((RouteStep) it2.next()).getTool()));
                }
                jsonObjectBuilder3.put("tools", new JsonArray(arrayList2));
                Unit unit = Unit.INSTANCE;
                jsonObjectBuilder2.put(key, jsonObjectBuilder3.build());
            }
            Unit unit2 = Unit.INSTANCE;
            jsonObjectBuilder.put(FileRouteStore.DIR, jsonObjectBuilder2.build());
            this.label = 1;
            obj = decisionModel.choose(jsonObjectBuilder.build(), Prompts.INSTANCE.role("route_decision"), this.$options, "Does at least one supplied route fulfill the entire currentRequest without adding an action, dropping a constraint, or changing its meaning?", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
