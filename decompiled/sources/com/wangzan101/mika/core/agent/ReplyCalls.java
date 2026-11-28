package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ReplyCalls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0018R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/agent/ReplyCalls;", "", "parts", "", "Lcom/wangzan101/mika/core/model/Part;", "accept", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/agent/CompletionPlanBlock$Extracted;", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "calls", "Lcom/wangzan101/mika/core/model/Part$ToolCall;", "actions", "getActions", "()Ljava/util/List;", "action", "getAction", "()Lcom/wangzan101/mika/core/model/Part$ToolCall;", "isEmpty", "()Z", "reports", "", "", "Lcom/wangzan101/mika/core/model/Part$ToolResult;", "results", "Lcom/wangzan101/mika/core/model/Message;", "executed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplyCalls {
    private final Part.ToolCall action;
    private final List<Part.ToolCall> actions;
    private final List<Part.ToolCall> calls;
    private final boolean isEmpty;
    private final Map<String, Part.ToolResult> reports;

    public ReplyCalls(List<? extends Part> parts, Function1<? super CompletionPlanBlock.Extracted, Boolean> accept) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(accept, "accept");
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (obj instanceof Part.ToolCall) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        this.calls = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!Intrinsics.areEqual(((Part.ToolCall) obj2).getName(), TaskService.CHANNEL_PROGRESS)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        this.actions = arrayList4;
        this.action = (Part.ToolCall) CollectionsKt.firstOrNull((List) arrayList4);
        this.isEmpty = this.calls.isEmpty();
        List<Part.ToolCall> list = this.calls;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : list) {
            if (Intrinsics.areEqual(((Part.ToolCall) obj3).getName(), TaskService.CHANNEL_PROGRESS)) {
                arrayList5.add(obj3);
            }
        }
        ArrayList<Part.ToolCall> arrayList6 = arrayList5;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList6, 10)), 16));
        for (Part.ToolCall toolCall : arrayList6) {
            boolean zBooleanValue = accept.invoke(CompletionPlanBlock.INSTANCE.fromCall(toolCall.getArgsJson())).booleanValue();
            String id = toolCall.getId();
            String id2 = toolCall.getId();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boolean.valueOf(zBooleanValue));
            if (!zBooleanValue) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", "invalid_task_progress");
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", Feedback.INSTANCE.get("progress_call_format"));
            Unit unit = Unit.INSTANCE;
            Pair pair = TuplesKt.to(id, new Part.ToolResult(id2, jsonObjectBuilder.build().toString(), !zBooleanValue, (List) null, 8, (DefaultConstructorMarker) null));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.reports = linkedHashMap;
    }

    public final List<Part.ToolCall> getActions() {
        return this.actions;
    }

    public final Part.ToolCall getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: isEmpty, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    public static /* synthetic */ Message results$default(ReplyCalls replyCalls, Part.ToolResult toolResult, int i, Object obj) {
        if ((i & 1) != 0) {
            toolResult = null;
        }
        return replyCalls.results(toolResult);
    }

    public final Message results(Part.ToolResult executed) {
        Part.ToolResult toolResult;
        List<Part.ToolCall> list = this.calls;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Part.ToolCall toolCall : list) {
            if (executed == null || !Intrinsics.areEqual(toolCall.getId(), executed.getCallId())) {
                toolResult = this.reports.get(toolCall.getId());
                if (toolResult == null) {
                    String id = toolCall.getId();
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "error", "parallel_tool_call_skipped");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "message", Feedback.INSTANCE.get("parallel_call_skipped"));
                    toolResult = new Part.ToolResult(id, jsonObjectBuilder.build().toString(), true, (List) null, 8, (DefaultConstructorMarker) null);
                }
            } else {
                toolResult = executed;
            }
            arrayList.add(toolResult);
        }
        return new Message(Role.Tool, arrayList, Author.Mika, false, 8, null);
    }
}
