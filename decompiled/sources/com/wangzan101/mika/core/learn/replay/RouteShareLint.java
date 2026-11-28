package com.wangzan101.mika.core.learn.replay;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.ToolInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: RouteShare.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/learn/replay/RouteShareLint;", "", "<init>", "()V", "check", "", "", "share", "Lcom/wangzan101/mika/core/learn/replay/RouteShare;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "touchedPackages", "", "json", "Lkotlinx/serialization/json/Json;", "jsonObject", "Lkotlinx/serialization/json/JsonObject;", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteShareLint {
    public static final RouteShareLint INSTANCE = new RouteShareLint();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.learn.replay.RouteShareLint$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RouteShareLint.json$lambda$2((JsonBuilder) obj);
        }
    }, 1, null);

    private RouteShareLint() {
    }

    public final List<String> check(RouteShare share, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(share, "share");
        Intrinsics.checkNotNullParameter(tools, "tools");
        ArrayList arrayList = new ArrayList();
        Route route = share.getRoute();
        if (StringsKt.isBlank(share.getTitle())) {
            arrayList.add("title is blank");
        }
        if (StringsKt.isBlank(route.getTemplate())) {
            arrayList.add("template is blank");
        }
        if (route.getSlots() < 0) {
            arrayList.add("negative slot count");
        }
        if (route.getDisabled()) {
            arrayList.add("route is disabled");
        }
        if (route.getSteps().size() > 60) {
            arrayList.add("too many steps: " + route.getSteps().size() + " > 60");
        }
        byte[] bytes = share.encode().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 65536) {
            arrayList.add("share exceeds 65536 bytes");
        }
        if (!Intrinsics.areEqual(RouteFingerprint.INSTANCE.of(route), share.getFingerprint())) {
            arrayList.add("fingerprint does not match content");
        }
        int i = 0;
        for (Object obj : route.getSteps()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RouteStep routeStep = (RouteStep) obj;
            ToolInfo toolInfo = tools.get(routeStep.getTool());
            if (toolInfo == null) {
                arrayList.add("step " + i2 + ": unknown tool " + routeStep.getTool());
            } else if (!toolInfo.getRoutable()) {
                arrayList.add("step " + i2 + ": " + routeStep.getTool() + " is not a replayable action");
            }
            if (INSTANCE.jsonObject(routeStep.getArgsJson()) == null) {
                arrayList.add("step " + i2 + ": args are not a JSON object");
            }
            i = i2;
        }
        return arrayList;
    }

    public final Set<String> touchedPackages(RouteShare share) {
        Intrinsics.checkNotNullParameter(share, "share");
        List<RouteStep> steps = share.getRoute().getSteps();
        ArrayList arrayList = new ArrayList();
        for (RouteStep routeStep : steps) {
            CollectionsKt.addAll(arrayList, CollectionsKt.listOfNotNull((Object[]) new String[]{routeStep.getBefore().getPackageName(), routeStep.getAfter().getPackageName()}));
        }
        return CollectionsKt.toSet(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$2(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    private final JsonObject jsonObject(String s) {
        try {
            Json.Companion companion = Json.INSTANCE;
            String str = s;
            if (StringsKt.isBlank(str)) {
                str = "{}";
            }
            JsonElement toJsonElement = companion.parseToJsonElement(str);
            if (toJsonElement instanceof JsonObject) {
                return (JsonObject) toJsonElement;
            }
            return null;
        } catch (SerializationException unused) {
            return null;
        }
    }
}
