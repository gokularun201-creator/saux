package com.wangzan101.mika.task;

import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.core.agent.Conversation;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.agent.NoticeTurn;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RemoteHistory;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.remote.RemoteTask;
import com.wangzan101.mika.core.remote.RunRecordExport;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.core.run.trace.TraceArchive;
import com.wangzan101.mika.core.run.trace.TraceRow;
import com.wangzan101.mika.core.run.trace.TraceStore;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PhoneHistory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0002\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\"\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J/\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0019H\u0002J*\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J2\u0010#\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'H\u0002J$\u0010(\u001a\u00020)*\u00020*2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0015H\u0002J\u0012\u0010,\u001a\u00020\u00192\b\u0010-\u001a\u0004\u0018\u00010\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/task/PhoneHistory;", "Lcom/wangzan101/mika/core/remote/RemoteHistory;", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "runs", "Lcom/wangzan101/mika/record/RunStore;", "traces", "Lcom/wangzan101/mika/core/run/trace/TraceStore;", "allowed", "Lkotlin/Function0;", "", "live", "", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lcom/wangzan101/mika/record/RunStore;Lcom/wangzan101/mika/core/run/trace/TraceStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", PocketGuardManager.ENABLED, "getEnabled", "()Z", "Lkotlinx/serialization/json/JsonObject;", "offset", "", "limit", "turns", TaskService.EXTRA_CONVERSATION, "", "turn", "index", "Lcom/wangzan101/mika/core/agent/Turn;", "started", "", "(Ljava/lang/String;ILcom/wangzan101/mika/core/agent/Turn;Ljava/lang/Long;)Lkotlinx/serialization/json/JsonObject;", "belongs", "runId", "run", "body", "spanId", "traceRow", "row", "Lcom/wangzan101/mika/core/run/trace/TraceRow;", HelperHandoff.KEY_NEXT, "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "total", "redactText", "text", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneHistory implements RemoteHistory {

    @Deprecated
    public static final int EVENT_LIMIT = 12000;

    @Deprecated
    public static final int TEXT_LIMIT = 8000;
    private final Function0<Boolean> allowed;
    private final ConversationStore conversations;
    private final Function0<List<RemoteTask>> live;
    private final RunStore runs;
    private final TraceStore traces;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public PhoneHistory(ConversationStore conversations, RunStore runs, TraceStore traces, Function0<Boolean> allowed, Function0<? extends List<RemoteTask>> live) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(runs, "runs");
        Intrinsics.checkNotNullParameter(traces, "traces");
        Intrinsics.checkNotNullParameter(allowed, "allowed");
        Intrinsics.checkNotNullParameter(live, "live");
        this.conversations = conversations;
        this.runs = runs;
        this.traces = traces;
        this.allowed = allowed;
        this.live = live;
    }

    public /* synthetic */ PhoneHistory(ConversationStore conversationStore, RunStore runStore, TraceStore traceStore, Function0 function0, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conversationStore, runStore, traceStore, function0, (i & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.task.PhoneHistory$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollectionsKt.emptyList();
            }
        } : function1);
    }

    @Override // com.wangzan101.mika.core.remote.RemoteHistory
    public boolean getEnabled() {
        return this.allowed.invoke().booleanValue();
    }

    @Override // com.wangzan101.mika.core.remote.RemoteHistory
    public JsonObject conversations(int offset, final int limit) {
        List<RemoteTask> listInvoke = this.live.invoke();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listInvoke) {
            if (hashSet.add(((RemoteTask) obj).getConversation())) {
                arrayList.add(obj);
            }
        }
        List<RemoteTask> listAsReversed = CollectionsKt.asReversed(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAsReversed, 10));
        for (RemoteTask remoteTask : listAsReversed) {
            arrayList2.add(new ConversationSummary(remoteTask.getConversation(), remoteTask.getGoal(), remoteTask.getCreatedAtMs(), null, null, null, null, null, null, 0, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, null));
        }
        final List<ConversationSummary> listListPage = this.conversations.listPage(offset, limit + 1, arrayList2, true);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "conversations", new Function1() { // from class: com.wangzan101.mika.task.PhoneHistory$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PhoneHistory.conversations$lambda$5$lambda$4(listListPage, limit, (JsonArrayBuilder) obj2);
            }
        });
        jsonObjectBuilder.put("next_offset", listListPage.size() > limit ? JsonElementKt.JsonPrimitive(Integer.valueOf(offset + limit)) : JsonNull.INSTANCE);
        return jsonObjectBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit conversations$lambda$5$lambda$4(List list, int i, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (final ConversationSummary conversationSummary : CollectionsKt.take(list, i)) {
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.wangzan101.mika.task.PhoneHistory$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PhoneHistory.conversations$lambda$5$lambda$4$lambda$3(conversationSummary, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit conversations$lambda$5$lambda$4$lambda$3(ConversationSummary conversationSummary, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "id", conversationSummary.getId());
        JsonElementBuildersKt.put(addJsonObject, TerminalActivity.EXTRA_TITLE, StringsKt.take(conversationSummary.getTitle(), 8000));
        JsonElementBuildersKt.put(addJsonObject, "updated_at_ms", Long.valueOf(conversationSummary.getUpdatedAt()));
        JsonElementBuildersKt.put(addJsonObject, "archived", Boolean.valueOf(conversationSummary.getArchivedAt() != null));
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteHistory
    public JsonObject turns(String conversation, int offset, int limit) {
        Iterator it;
        String str;
        RunSummary runSummary;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        List<Turn> listTurns = this.conversations.turns(conversation);
        List<RemoteTask> listInvoke = this.live.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listInvoke) {
            RemoteTask remoteTask = (RemoteTask) obj;
            if (Intrinsics.areEqual(remoteTask.getConversation(), conversation)) {
                List<Turn> list = listTurns;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Turn turn = (Turn) it2.next();
                            if (Intrinsics.areEqual(turn.getRemoteTaskId(), remoteTask.getId()) || (remoteTask.getRunId() != null && Intrinsics.areEqual(turn.getRunId(), remoteTask.getRunId()))) {
                                break;
                            }
                        }
                    }
                }
                arrayList.add(obj);
                break;
            }
        }
        ArrayList arrayList2 = arrayList;
        if (listTurns.isEmpty() && arrayList2.isEmpty()) {
            return null;
        }
        List<RunSummary> list2 = this.runs.list();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj2 : list2) {
            linkedHashMap.put(((RunSummary) obj2).getId(), obj2);
        }
        List<Turn> list3 = listTurns;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        int i = 0;
        for (Object obj3 : list3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Turn turn2 = (Turn) obj3;
            String runId = turn2.getRunId();
            arrayList3.add(turn(conversation, i, turn2, (runId == null || (runSummary = (RunSummary) linkedHashMap.get(runId)) == null) ? null : Long.valueOf(runSummary.getStartedAtMs())));
            i = i2;
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = arrayList2;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it3 = arrayList5.iterator();
        int i3 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RemoteTask remoteTask2 = (RemoteTask) next;
            JsonObject jsonObjectDescribe = RemoteStatus.INSTANCE.describe(remoteTask2);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            String runId2 = remoteTask2.getRunId();
            if (runId2 != null) {
                it = it3;
                str = "run-" + runId2;
                if (str == null) {
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "task_id", str);
                JsonElementBuildersKt.put(jsonObjectBuilder, "turn_index", Integer.valueOf(listTurns.size() + i3));
                JsonElementBuildersKt.put(jsonObjectBuilder, "read_only", (Boolean) true);
                JsonElementBuildersKt.put(jsonObjectBuilder, "live", (Boolean) true);
                JsonElementBuildersKt.put(jsonObjectBuilder, "source_task_id", remoteTask2.getId());
                arrayList6.add(new JsonObject(MapsKt.plus(jsonObjectDescribe, jsonObjectBuilder.build())));
                i3 = i4;
                it3 = it;
            } else {
                it = it3;
            }
            str = "live-" + remoteTask2.getId();
            JsonElementBuildersKt.put(jsonObjectBuilder, "task_id", str);
            JsonElementBuildersKt.put(jsonObjectBuilder, "turn_index", Integer.valueOf(listTurns.size() + i3));
            JsonElementBuildersKt.put(jsonObjectBuilder, "read_only", (Boolean) true);
            JsonElementBuildersKt.put(jsonObjectBuilder, "live", (Boolean) true);
            JsonElementBuildersKt.put(jsonObjectBuilder, "source_task_id", remoteTask2.getId());
            arrayList6.add(new JsonObject(MapsKt.plus(jsonObjectDescribe, jsonObjectBuilder.build())));
            i3 = i4;
            it3 = it;
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList6);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(listPlus.size() - offset, 0);
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, TaskService.EXTRA_CONVERSATION, conversation);
        JsonElementBuildersKt.put(jsonObjectBuilder2, "total", Integer.valueOf(listPlus.size()));
        jsonObjectBuilder2.put("turns", new JsonArray(listPlus.subList(RangesKt.coerceAtLeast(iCoerceAtLeast - limit, 0), iCoerceAtLeast)));
        next(jsonObjectBuilder2, offset, limit, listPlus.size());
        return jsonObjectBuilder2.build();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x004b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private final boolean belongs(String conversation, String runId) {
        List<RemoteTask> listInvoke;
        List<Turn> listTurns = this.conversations.turns(conversation);
        if ((listTurns instanceof Collection) && listTurns.isEmpty()) {
            listInvoke = this.live.invoke();
            if (listInvoke instanceof Collection) {
                for (RemoteTask remoteTask : listInvoke) {
                    if (Intrinsics.areEqual(remoteTask.getConversation(), conversation)) {
                    }
                }
            } else {
                while (r2.hasNext()) {
                    if (Intrinsics.areEqual(remoteTask.getConversation(), conversation)) {
                    }
                }
            }
            return false;
        }
        Iterator<T> it = listTurns.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Turn) it.next()).getRunId(), runId)) {
            }
        }
        listInvoke = this.live.invoke();
        if ((listInvoke instanceof Collection) || !listInvoke.isEmpty()) {
            while (r2.hasNext()) {
                if (Intrinsics.areEqual(remoteTask.getConversation(), conversation) || !Intrinsics.areEqual(remoteTask.getRunId(), runId)) {
                }
            }
        }
        return false;
        return true;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteHistory
    public JsonObject run(String conversation, String runId, int offset, int limit) {
        Object next;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(runId, "runId");
        if (!belongs(conversation, runId)) {
            return null;
        }
        List<RunEvent> listEvents = this.runs.events(runId);
        Iterator<T> it = this.runs.list().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((RunSummary) next).getId(), runId));
        RunSummary runSummary = (RunSummary) next;
        TraceArchive traceArchiveArchive = this.traces.archive(runId);
        List<TraceRow> listRows = traceArchiveArchive != null ? traceArchiveArchive.rows() : null;
        if (listRows == null) {
            listRows = CollectionsKt.emptyList();
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "run_id", runId);
        JsonElementBuildersKt.put(jsonObjectBuilder, "record_available", Boolean.valueOf((runSummary == null && listEvents.isEmpty()) ? false : true));
        JsonElementBuildersKt.put(jsonObjectBuilder, "recording", Boolean.valueOf(this.traces.recording(runId)));
        JsonElementBuildersKt.put(jsonObjectBuilder, "trace_available", Boolean.valueOf(traceArchiveArchive != null));
        TraceRow traceRow = (TraceRow) CollectionsKt.firstOrNull((List) listRows);
        if (traceRow != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "trace_status", traceRow.getStatus());
        }
        List<RunEvent> listTake = CollectionsKt.take(CollectionsKt.drop(listEvents, offset), limit);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (RunEvent runEvent : listTake) {
            JsonObject jsonObject = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(RunEvent.INSTANCE.encode(runEvent)));
            String string = RunRecordExport.INSTANCE.redact(jsonObject).toString();
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            jsonObjectBuilder2.put("type", (JsonElement) MapsKt.getValue(jsonObject, "type"));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "at_ms", Long.valueOf(runEvent.getAtMs()));
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "step");
            if (jsonElement != null) {
                jsonObjectBuilder2.put("step", jsonElement);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder2, "detail", StringsKt.take(string, 12000));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "truncated", Boolean.valueOf(string.length() > 12000));
            arrayList.add(jsonObjectBuilder2.build());
        }
        jsonObjectBuilder.put("events", new JsonArray(arrayList));
        List listTake2 = CollectionsKt.take(CollectionsKt.drop(CollectionsKt.drop(listRows, 1), offset), limit);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake2, 10));
        Iterator it2 = listTake2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(traceRow((TraceRow) it2.next()));
        }
        jsonObjectBuilder.put("rows", new JsonArray(arrayList2));
        next(jsonObjectBuilder, offset, limit, Math.max(listEvents.size(), RangesKt.coerceAtLeast(listRows.size() - 1, 0)));
        return jsonObjectBuilder.build();
    }

    @Override // com.wangzan101.mika.core.remote.RemoteHistory
    public JsonObject body(String conversation, String runId, String spanId, int offset, int limit) {
        TraceArchive traceArchiveArchive;
        TraceArchive.Page pageBodyPage;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(spanId, "spanId");
        if (!belongs(conversation, runId) || (traceArchiveArchive = this.traces.archive(runId)) == null || (pageBodyPage = traceArchiveArchive.bodyPage(spanId, offset, limit)) == null) {
            return null;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", redactText(pageBodyPage.getText()));
        jsonObjectBuilder.put("next_offset", pageBodyPage.getHasMore() ? JsonElementKt.JsonPrimitive(Integer.valueOf(offset + pageBodyPage.getText().length())) : JsonNull.INSTANCE);
        return jsonObjectBuilder.build();
    }

    private final void next(JsonObjectBuilder jsonObjectBuilder, int i, int i2, int i3) {
        int i4 = i + i2;
        jsonObjectBuilder.put("next_offset", i4 < i3 ? JsonElementKt.JsonPrimitive(Integer.valueOf(i4)) : JsonNull.INSTANCE);
    }

    private final String redactText(String text) {
        Object objM9749constructorimpl;
        if (text == null) {
            return "";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PhoneHistory phoneHistory = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Json.INSTANCE.parseToJsonElement(text));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonElement jsonElement = (JsonElement) objM9749constructorimpl;
        return ((jsonElement instanceof JsonObject) || (jsonElement instanceof JsonArray)) ? RunRecordExport.INSTANCE.redact(jsonElement).toString() : Redactor.INSTANCE.text(text);
    }

    /* JADX INFO: compiled from: PhoneHistory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/task/PhoneHistory$Companion;", "", "<init>", "()V", "TEXT_LIMIT", "", "EVENT_LIMIT", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final JsonObject turn(String conversation, int index, Turn turn, Long started) {
        String str;
        String str2;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        String runId = turn.getRunId();
        if (runId == null || (str = "run-" + runId) == null) {
            str = "turn-" + conversation + "-" + index;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "task_id", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_CONVERSATION, conversation);
        JsonElementBuildersKt.put(jsonObjectBuilder, "turn_index", Integer.valueOf(index));
        boolean z = true;
        JsonElementBuildersKt.put(jsonObjectBuilder, "read_only", (Boolean) true);
        String runId2 = turn.getRunId();
        if (runId2 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "run_id", runId2);
        }
        String remoteTaskId = turn.getRemoteTaskId();
        if (remoteTaskId != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "source_task_id", remoteTaskId);
        }
        if (started != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "started_at_ms", Long.valueOf(started.longValue()));
        }
        String outcome = NoticeTurn.INSTANCE.isNotice(turn) ? "" : turn.getOutcome();
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, StringsKt.take(turn.getUserText(), 8000));
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_ANSWER, StringsKt.take(outcome, 8000));
        if (turn.getUserText().length() <= 8000 && outcome.length() <= 8000) {
            z = false;
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "text_truncated", Boolean.valueOf(z));
        if (Conversation.INSTANCE.replied(turn)) {
            str2 = "done";
        } else {
            str2 = Intrinsics.areEqual(turn.getStatus(), RemoteStatus.CANCELLED) ? RemoteStatus.CANCELLED : "failed";
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, str2);
        String strFailure = DeskTurn.INSTANCE.failure(turn);
        if (strFailure == null) {
            strFailure = turn.getOutcome();
            if (!Intrinsics.areEqual(turn.getStatus(), "failed")) {
                strFailure = null;
            }
        }
        if (strFailure != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, StringsKt.take(strFailure, 8000));
        }
        Boolean verified = turn.getVerified();
        if (verified != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "verified", Boolean.valueOf(verified.booleanValue()));
        }
        String note = turn.getNote();
        if (note != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "verification_note", StringsKt.take(note, 8000));
        }
        String result = turn.getResult();
        if (result != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "result", result);
        }
        return jsonObjectBuilder.build();
    }

    private final JsonObject traceRow(TraceRow row) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "id", row.getId());
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", row.getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "step", row.getStep());
        JsonElementBuildersKt.put(jsonObjectBuilder, "attempt", row.getAttempt());
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, row.getStatus());
        JsonElementBuildersKt.put(jsonObjectBuilder, "duration_ms", Long.valueOf(row.getDurationMs()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "input", row.getInput());
        JsonElementBuildersKt.put(jsonObjectBuilder, "cached", row.getCached());
        JsonElementBuildersKt.put(jsonObjectBuilder, "uncached", row.getUncached());
        JsonElementBuildersKt.put(jsonObjectBuilder, "output", row.getOutput());
        JsonElementBuildersKt.put(jsonObjectBuilder, "difference", redactText(row.getDifference()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "context_change", redactText(row.getContextChange()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "captured", Boolean.valueOf(row.getCaptured()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "tool_call_id", row.getToolCallId());
        return jsonObjectBuilder.build();
    }
}
